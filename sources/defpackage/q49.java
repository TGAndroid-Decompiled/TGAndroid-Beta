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
public final class q49 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public ema K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public o49 b;
    public da6 c;
    public LinearLayout d;
    public xja[] e;
    public atb[] f;
    public iub h;
    public iub n;
    public dta r;
    public k99[] s;
    public int w;
    public k49 x;
    public String y;

    public q49() {
        super(null);
        this.e = new xja[3];
        this.f = new atb[2];
        this.s = new k99[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new l49(this, (byte) 0);
        this.K = new ema(k49.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(d7d.l(editTextBoldCursor.getText().toString())) || d7d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new n49(this, (byte) 0));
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
                        i = svb.q6;
                    } else {
                        i = svb.z6;
                    }
                    qwb.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void a0(int i, boolean z, ej7 ej7Var) {
        boolean z2;
        boolean z3;
        k99[] k99VarArr = this.s;
        atb[] atbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) n63.f).setDuration(250L);
                if (ej7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(ej7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                atbVarArr[0].setVisibility(0);
                atbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                atbVarArr[0].setVisibility(8);
                atbVarArr[1].setVisibility(0);
                atbVarArr[1].setText(fg6.M0(2131743374, null) + "\n\n" + fg6.M0(2131743373, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                atbVarArr[0].setVisibility(8);
                atbVarArr[1].setVisibility(0);
                atbVarArr[1].setText(fg6.M0(2131743369, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            k99 k99Var = k99VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            k99Var.a(z2, z);
            k99 k99Var2 = k99VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            k99Var2.a(z3, z);
            k99 k99Var3 = k99VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            k99Var3.a(z4, z);
            Z(z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.h7));
        hashSet.add(Integer.valueOf(svb.g7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final void b0(Context context, String str) {
        m59 m59Var = new m59(context, fg6.M0(2131745121, null), str, fg6.M0(2131746179, null), true);
        m59Var.m1.setImageBitmap(ynb.e(ul.M(60.0f), ul.M(60.0f), ul.x2(null, 2131624171)));
        showDialog(m59Var);
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q49.c0():void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        atb[] atbVarArr = this.f;
        ema emaVar = this.K;
        xja[] xjaVarArr = this.e;
        k99[] k99VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fg6.M0(2131746279, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new da6(context);
        ?? q5aVar = new q5a(context, this.c, this.resourceProvider, true);
        this.b = q5aVar;
        q5aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        ul.w3(this.b, svb.x0(null, svb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final q49 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                q49 q49Var = this.b;
                switch (b) {
                    case 0:
                        q49Var.a0(k49.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        k49 k49Var = q49Var.x;
                        if (k49Var != null) {
                            int i3 = k49Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = q49Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = q49Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = q49Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = q49Var.x.d;
                                        } else if (i4 == 3) {
                                            str = q49Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = q49Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                q49Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q49Var.a[i4].setText(str);
                                            }
                                        } else {
                                            q49Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    q49Var.a0(i3, true, new ej7(q49Var, i3, (byte) 13));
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
            int f2 = k49.f(i3);
            k99 k99Var = new k99(context, null);
            k99VarArr[i3] = k99Var;
            qwb.R(k99Var, svb.M0(true), qwb.M(svb.d6), qwb.M(svb.i6), null);
            k99VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                k99 k99Var2 = k99VarArr[i3];
                String M0 = fg6.M0(2131743379, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                k99Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                k99 k99Var3 = k99VarArr[i3];
                String M02 = fg6.M0(2131743376, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                k99Var3.c(M02, z2, true);
            } else {
                k99 k99Var4 = k99VarArr[i3];
                String M03 = fg6.M0(2131743370, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                k99Var4.c(M03, z, false);
            }
            this.c.addView(k99VarArr[i3], n0f.o(-1, 50));
            k99VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        xja xjaVar = new xja(context, (to9) null);
        xjaVarArr[0] = xjaVar;
        this.c.addView(xjaVar, n0f.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(ul.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, n0f.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, n0f.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            qwb.A(this.a[i6], svb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = svb.G6;
            qwb.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            qwb.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(ul.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (fg6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            qwb.z(this.a[i6], svb.L6, null);
            this.a[i6].setTransformHintToHeader(true);
            qwb.F(this.a[i6], svb.k6, svb.l6, svb.p7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new p49(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new p49(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new p49(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(fg6.M0(2131743381, null));
                                this.a[i6].setText(emaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(fg6.M0(2131743384, null));
                            this.a[i6].setText(emaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(fg6.M0(2131743371, null));
                        this.a[i6].setText(emaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(fg6.M0(2131743383, null));
                    this.a[i6].setText(Integer.toString(emaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(fg6.M0(2131743388, null));
                this.a[i6].setText(emaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, n0f.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new t6(this, (byte) 18));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            atb atbVar = new atb(context);
            atbVarArr[i8] = atbVar;
            if (i8 == 0) {
                atbVar.setText(fg6.M0(2131743385, null));
            } else {
                atbVar.setText(fg6.M0(2131743374, null) + "\n\n" + fg6.M0(2131743373, null));
                atbVarArr[i8].setVisibility(8);
            }
            this.c.addView(atbVarArr[i8], n0f.o(-1, -2));
        }
        iub iubVar = new iub(this.fragmentView.getContext());
        this.n = iubVar;
        kg0 M04 = svb.M0(true);
        int i9 = svb.d6;
        mwb M = qwb.M(i9);
        int i10 = svb.i6;
        mwb M2 = qwb.M(i10);
        iubVar.setBackground(M04);
        qwb.j(iubVar, M04, M, M2, null);
        this.n.b(fg6.M0(2131747109, null), false);
        TextView textView = this.n.getTextView();
        int i11 = svb.q6;
        qwb.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final q49 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                q49 q49Var = this.b;
                switch (b) {
                    case 0:
                        q49Var.a0(k49.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        k49 k49Var = q49Var.x;
                        if (k49Var != null) {
                            int i32 = k49Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = q49Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = q49Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = q49Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = q49Var.x.d;
                                        } else if (i42 == 3) {
                                            str = q49Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = q49Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                q49Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q49Var.a[i42].setText(str);
                                            }
                                        } else {
                                            q49Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    q49Var.a0(i32, true, new ej7(q49Var, i32, (byte) 13));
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
        this.c.addView(this.n, 0, n0f.o(-1, -2));
        this.n.setVisibility(8);
        xja xjaVar2 = new xja(this.fragmentView.getContext(), (to9) null);
        xjaVarArr[2] = xjaVar2;
        this.c.addView(xjaVar2, 1, n0f.o(-1, -2));
        xjaVarArr[2].setVisibility(8);
        iub iubVar2 = new iub(context);
        this.h = iubVar2;
        kg0 M05 = svb.M0(true);
        mwb M3 = qwb.M(i9);
        mwb M4 = qwb.M(i10);
        iubVar2.setBackground(M05);
        qwb.j(iubVar2, M05, M3, M4, null);
        this.h.b(fg6.M0(2131745132, null), false);
        qwb.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, n0f.o(-1, -2));
        this.h.setOnClickListener(new x39(this, context, (byte) 1));
        xja xjaVar3 = new xja(context, (to9) null);
        xjaVarArr[1] = xjaVar3;
        this.c.addView(xjaVar3, n0f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(emaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int x0;
        try {
            int i = 0;
            if (this.b != null && (x0 = svb.x0(null, svb.s8, false)) != this.N) {
                this.N = x0;
                ul.w3(this.b, x0);
            }
            if (this.a != null) {
                svb.v0(svb.H6);
                svb.v0(svb.G6);
                svb.v0(svb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            qwb.l(editTextBoldCursor, 34, svb.H6, null);
                            qwb.v(this.a[i], svb.G6, null);
                            qwb.z(this.a[i], svb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final q5a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
        arrayList.add(new swb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new swb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.H6));
                arrayList.add(new swb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.L6));
                i2++;
            }
        } else {
            arrayList.add(new swb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
            arrayList.add(new swb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.H6));
        }
        arrayList.add(new swb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        int i3 = 0;
        while (true) {
            xja[] xjaVarArr = this.e;
            if (i3 >= xjaVarArr.length) {
                break;
            }
            xja xjaVar = xjaVarArr[i3];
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
        ul.X2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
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
                    i = svb.q6;
                } else {
                    i = svb.z6;
                }
                qwb.X(textView, i, null);
            }
            d0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            ul.G3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
