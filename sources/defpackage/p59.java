package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p59 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public tma K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public n59 b;
    public ib6 c;
    public LinearLayout d;
    public mka[] e;
    public rtb[] f;
    public avb h;
    public avb n;
    public tta r;
    public ga9[] s;
    public int w;
    public k59 x;
    public String y;

    public p59() {
        super(null);
        this.e = new mka[3];
        this.f = new rtb[2];
        this.s = new ga9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new l59(this, (byte) 0);
        this.K = new tma(k59.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(o7d.l(editTextBoldCursor.getText().toString())) || o7d.f(this.a[4].getText().toString()) == null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.G != z2) {
                ValueAnimator valueAnimator = this.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                } else if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.H = ofFloat;
                    ofFloat.setDuration(200L);
                    this.H.addUpdateListener(new e39(this, (byte) 2));
                }
                float f = 1.0f;
                if (z) {
                    float[] fArr = this.F;
                    fArr[0] = this.E;
                    if (!z2) {
                        f = 0.0f;
                    }
                    fArr[1] = f;
                    this.H.start();
                } else {
                    if (!z2) {
                        f = 0.0f;
                    }
                    this.E = f;
                    TextView textView = this.h.getTextView();
                    if (z2) {
                        i = jwb.q6;
                    } else {
                        i = jwb.z6;
                    }
                    hxb.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.h7));
        hashSet.add(Integer.valueOf(jwb.g7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b0(int i, boolean z, jh7 jh7Var) {
        boolean z2;
        boolean z3;
        ga9[] ga9VarArr = this.s;
        rtb[] rtbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) r63.f).setDuration(250L);
                if (jh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(jh7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                rtbVarArr[0].setVisibility(0);
                rtbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                rtbVarArr[0].setVisibility(8);
                rtbVarArr[1].setVisibility(0);
                rtbVarArr[1].setText(jh6.M0(2131743351, null) + "\n\n" + jh6.M0(2131743350, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                rtbVarArr[0].setVisibility(8);
                rtbVarArr[1].setVisibility(0);
                rtbVarArr[1].setText(jh6.M0(2131743346, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            ga9 ga9Var = ga9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            ga9Var.a(z2, z);
            ga9 ga9Var2 = ga9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            ga9Var2.a(z3, z);
            ga9 ga9Var3 = ga9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            ga9Var3.a(z4, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        k69 k69Var = new k69(context, jh6.M0(2131745098, null), str, jh6.M0(2131746162, null), true);
        k69Var.m1.setImageBitmap(qob.e(am.M(60.0f), am.M(60.0f), am.y2(null, 2131624171)));
        showDialog(k69Var);
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        rtb[] rtbVarArr = this.f;
        tma tmaVar = this.K;
        mka[] mkaVarArr = this.e;
        ga9[] ga9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(jh6.M0(2131746262, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new ib6(context);
        ?? c6aVar = new c6a(context, this.c, this.resourceProvider, true);
        this.b = c6aVar;
        c6aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        am.x3(this.b, jwb.x0(null, jwb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final p59 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                p59 p59Var = this.b;
                switch (b) {
                    case 0:
                        p59Var.b0(k59.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        k59 k59Var = p59Var.x;
                        if (k59Var != null) {
                            int i3 = k59Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = p59Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = p59Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = p59Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = p59Var.x.d;
                                        } else if (i4 == 3) {
                                            str = p59Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = p59Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                p59Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                p59Var.a[i4].setText(str);
                                            }
                                        } else {
                                            p59Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    p59Var.b0(i3, true, new jh7(p59Var, i3, (byte) 14));
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                }
            }
        };
        int i3 = 0;
        while (i3 < 3) {
            int f2 = k59.f(i3);
            ga9 ga9Var = new ga9(context, null);
            ga9VarArr[i3] = ga9Var;
            hxb.R(ga9Var, jwb.M0(true), hxb.M(jwb.d6), hxb.M(jwb.i6), null);
            ga9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                ga9 ga9Var2 = ga9VarArr[i3];
                String M0 = jh6.M0(2131743356, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ga9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                ga9 ga9Var3 = ga9VarArr[i3];
                String M02 = jh6.M0(2131743353, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ga9Var3.c(M02, z2, true);
            } else {
                ga9 ga9Var4 = ga9VarArr[i3];
                String M03 = jh6.M0(2131743347, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                ga9Var4.c(M03, z, false);
            }
            this.c.addView(ga9VarArr[i3], b1f.o(-1, 50));
            ga9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        mka mkaVar = new mka(context, (gp9) null);
        mkaVarArr[0] = mkaVar;
        this.c.addView(mkaVar, b1f.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(am.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, b1f.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, b1f.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            hxb.A(this.a[i6], jwb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = jwb.G6;
            hxb.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            hxb.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(am.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (jh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            hxb.z(this.a[i6], jwb.L6, null);
            this.a[i6].setTransformHintToHeader(true);
            hxb.F(this.a[i6], jwb.k6, jwb.l6, jwb.p7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new o59(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new o59(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new o59(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(jh6.M0(2131743358, null));
                                this.a[i6].setText(tmaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(jh6.M0(2131743361, null));
                            this.a[i6].setText(tmaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(jh6.M0(2131743348, null));
                        this.a[i6].setText(tmaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(jh6.M0(2131743360, null));
                    this.a[i6].setText(Integer.toString(tmaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(jh6.M0(2131743365, null));
                this.a[i6].setText(tmaVar.a.b);
            }
            EditTextBoldCursor editTextBoldCursor3 = this.a[i6];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.a[i6].setPadding(0, 0, 0, 0);
            EditTextBoldCursor editTextBoldCursor4 = this.a[i6];
            if (i6 == 0) {
                f = 12.0f;
            } else {
                f = 0.0f;
            }
            frameLayout2.addView(editTextBoldCursor4, b1f.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new t6(this, (byte) 20));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            rtb rtbVar = new rtb(context);
            rtbVarArr[i8] = rtbVar;
            if (i8 == 0) {
                rtbVar.setText(jh6.M0(2131743362, null));
            } else {
                rtbVar.setText(jh6.M0(2131743351, null) + "\n\n" + jh6.M0(2131743350, null));
                rtbVarArr[i8].setVisibility(8);
            }
            this.c.addView(rtbVarArr[i8], b1f.o(-1, -2));
        }
        avb avbVar = new avb(this.fragmentView.getContext());
        this.n = avbVar;
        pg0 M04 = jwb.M0(true);
        int i9 = jwb.d6;
        dxb M = hxb.M(i9);
        int i10 = jwb.i6;
        dxb M2 = hxb.M(i10);
        avbVar.setBackground(M04);
        hxb.j(avbVar, M04, M, M2, null);
        this.n.b(jh6.M0(2131747092, null), false);
        TextView textView = this.n.getTextView();
        int i11 = jwb.q6;
        hxb.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final p59 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                p59 p59Var = this.b;
                switch (b) {
                    case 0:
                        p59Var.b0(k59.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        k59 k59Var = p59Var.x;
                        if (k59Var != null) {
                            int i32 = k59Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = p59Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = p59Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = p59Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = p59Var.x.d;
                                        } else if (i42 == 3) {
                                            str = p59Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = p59Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                p59Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                p59Var.a[i42].setText(str);
                                            }
                                        } else {
                                            p59Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    p59Var.b0(i32, true, new jh7(p59Var, i32, (byte) 14));
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                }
            }
        });
        this.c.addView(this.n, 0, b1f.o(-1, -2));
        this.n.setVisibility(8);
        mka mkaVar2 = new mka(this.fragmentView.getContext(), (gp9) null);
        mkaVarArr[2] = mkaVar2;
        this.c.addView(mkaVar2, 1, b1f.o(-1, -2));
        mkaVarArr[2].setVisibility(8);
        avb avbVar2 = new avb(context);
        this.h = avbVar2;
        pg0 M05 = jwb.M0(true);
        dxb M3 = hxb.M(i9);
        dxb M4 = hxb.M(i10);
        avbVar2.setBackground(M05);
        hxb.j(avbVar2, M05, M3, M4, null);
        this.h.b(jh6.M0(2131745109, null), false);
        hxb.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, b1f.o(-1, -2));
        this.h.setOnClickListener(new gx8(this, context, (byte) 3));
        mka mkaVar3 = new mka(context, (gp9) null);
        mkaVarArr[1] = mkaVar3;
        this.c.addView(mkaVar3, b1f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(tmaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p59.d0():void");
    }

    public final void e0() {
        int x0;
        try {
            int i = 0;
            if (this.b != null && (x0 = jwb.x0(null, jwb.s8, false)) != this.N) {
                this.N = x0;
                am.x3(this.b, x0);
            }
            if (this.a != null) {
                jwb.v0(jwb.H6);
                jwb.v0(jwb.G6);
                jwb.v0(jwb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            hxb.l(editTextBoldCursor, 34, jwb.H6, null);
                            hxb.v(this.a[i], jwb.G6, null);
                            hxb.z(this.a[i], jwb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final c6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
        arrayList.add(new jxb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new jxb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.H6));
                arrayList.add(new jxb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.L6));
                i2++;
            }
        } else {
            arrayList.add(new jxb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G6));
            arrayList.add(new jxb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.H6));
        }
        arrayList.add(new jxb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        int i3 = 0;
        while (true) {
            mka[] mkaVarArr = this.e;
            if (i3 >= mkaVarArr.length) {
                break;
            }
            mka mkaVar = mkaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.I.removePrimaryClipChangedListener(this.M);
    }

    @Override
    public final void onResume() {
        super.onResume();
        am.Y2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        d0();
    }

    @Override
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        int i;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                TextView textView = this.h.getTextView();
                if (this.G) {
                    i = jwb.q6;
                } else {
                    i = jwb.z6;
                }
                hxb.X(textView, i, null);
            }
            e0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            am.H3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
