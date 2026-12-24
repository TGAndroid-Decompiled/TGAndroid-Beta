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
public final class q89 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public gqa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public o89 b;
    public vc6 c;
    public LinearLayout d;
    public aoa[] e;
    public wxb[] f;
    public fzb h;
    public fzb n;
    public gxa r;
    public jd9[] s;
    public int w;
    public l89 x;
    public String y;

    public q89() {
        super(null);
        this.e = new aoa[3];
        this.f = new wxb[2];
        this.s = new jd9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new m89(this, (byte) 0);
        this.K = new gqa(l89.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(bdd.l(editTextBoldCursor.getText().toString())) || bdd.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new s39(this, (byte) 3));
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
                        i = p0c.k6;
                    } else {
                        i = p0c.t6;
                    }
                    r1c.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void a0(int i, boolean z, cm7 cm7Var) {
        boolean z2;
        boolean z3;
        jd9[] jd9VarArr = this.s;
        wxb[] wxbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) a73.f).setDuration(250L);
                if (cm7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(cm7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                wxbVarArr[0].setVisibility(0);
                wxbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                wxbVarArr[0].setVisibility(8);
                wxbVarArr[1].setVisibility(0);
                wxbVarArr[1].setText(wi6.M0(2131743254, null) + "\n\n" + wi6.M0(2131743253, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                wxbVarArr[0].setVisibility(8);
                wxbVarArr[1].setVisibility(0);
                wxbVarArr[1].setText(wi6.M0(2131743249, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            jd9 jd9Var = jd9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            jd9Var.a(z2, z);
            jd9 jd9Var2 = jd9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            jd9Var2.a(z3, z);
            jd9 jd9Var3 = jd9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            jd9Var3.a(z4, z);
            Z(z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.b7));
        hashSet.add(Integer.valueOf(p0c.a7));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final void b0(Context context, String str) {
        m99 m99Var = new m99(context, wi6.M0(2131745032, null), str, wi6.M0(2131746096, null), true);
        m99Var.m1.setImageBitmap(usb.e(bm.M(60.0f), bm.M(60.0f), bm.z2(null, 2131624172)));
        showDialog(m99Var);
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q89.c0():void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        wxb[] wxbVarArr = this.f;
        gqa gqaVar = this.K;
        aoa[] aoaVarArr = this.e;
        jd9[] jd9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(wi6.M0(2131746196, null));
        this.simpleActionBar.setBackButtonImage(2131231248);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 6));
        this.r = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new vc6(context);
        ?? h9aVar = new h9a(context, this.c, this.resourceProvider, true);
        this.b = h9aVar;
        h9aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.y3(this.b, p0c.v0(null, p0c.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, n6f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final q89 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                q89 q89Var = this.b;
                switch (b) {
                    case 0:
                        q89Var.a0(l89.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        l89 l89Var = q89Var.x;
                        if (l89Var != null) {
                            int i3 = l89Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = q89Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = q89Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = q89Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = q89Var.x.d;
                                        } else if (i4 == 3) {
                                            str = q89Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = q89Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                q89Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q89Var.a[i4].setText(str);
                                            }
                                        } else {
                                            q89Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    q89Var.a0(i3, true, new cm7(q89Var, i3, (byte) 14));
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
            int f2 = l89.f(i3);
            jd9 jd9Var = new jd9(context, null);
            jd9VarArr[i3] = jd9Var;
            r1c.R(jd9Var, p0c.L0(true), r1c.M(p0c.X5), r1c.M(p0c.c6), null);
            jd9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                jd9 jd9Var2 = jd9VarArr[i3];
                String M0 = wi6.M0(2131743259, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                jd9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                jd9 jd9Var3 = jd9VarArr[i3];
                String M02 = wi6.M0(2131743256, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jd9Var3.c(M02, z2, true);
            } else {
                jd9 jd9Var4 = jd9VarArr[i3];
                String M03 = wi6.M0(2131743250, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                jd9Var4.c(M03, z, false);
            }
            this.c.addView(jd9VarArr[i3], n6f.o(-1, 50));
            jd9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        aoa aoaVar = new aoa(context, (nu9) null);
        aoaVarArr[0] = aoaVar;
        this.c.addView(aoaVar, n6f.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, n6f.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, n6f.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            r1c.A(this.a[i4], p0c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = p0c.A6;
            r1c.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            r1c.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(bm.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (wi6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            r1c.z(this.a[i4], p0c.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            r1c.F(this.a[i4], p0c.e6, p0c.f6, p0c.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new p89(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new p89(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new p89(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(wi6.M0(2131743261, null));
                                this.a[i4].setText(gqaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(wi6.M0(2131743264, null));
                            this.a[i4].setText(gqaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(wi6.M0(2131743251, null));
                        this.a[i4].setText(gqaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(wi6.M0(2131743263, null));
                    this.a[i4].setText(Integer.toString(gqaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(wi6.M0(2131743268, null));
                this.a[i4].setText(gqaVar.a.b);
            }
            EditTextBoldCursor editTextBoldCursor3 = this.a[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.a[i4].setPadding(0, 0, 0, 0);
            EditTextBoldCursor editTextBoldCursor4 = this.a[i4];
            if (i4 == 0) {
                f = 12.0f;
            } else {
                f = 0.0f;
            }
            frameLayout2.addView(editTextBoldCursor4, n6f.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new t6(this, (byte) 20));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            wxb wxbVar = new wxb(context);
            wxbVarArr[i7] = wxbVar;
            if (i7 == 0) {
                wxbVar.setText(wi6.M0(2131743265, null));
            } else {
                wxbVar.setText(wi6.M0(2131743254, null) + "\n\n" + wi6.M0(2131743253, null));
                wxbVarArr[i7].setVisibility(8);
            }
            this.c.addView(wxbVarArr[i7], n6f.o(-1, -2));
        }
        fzb fzbVar = new fzb(this.fragmentView.getContext());
        this.n = fzbVar;
        tx9 L0 = p0c.L0(true);
        int i8 = p0c.X5;
        n1c M = r1c.M(i8);
        int i9 = p0c.c6;
        n1c M2 = r1c.M(i9);
        fzbVar.setBackground(L0);
        r1c.j(fzbVar, L0, M, M2, null);
        this.n.b(wi6.M0(2131747027, null), false);
        TextView textView = this.n.getTextView();
        int i10 = p0c.k6;
        r1c.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final q89 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                q89 q89Var = this.b;
                switch (b) {
                    case 0:
                        q89Var.a0(l89.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        l89 l89Var = q89Var.x;
                        if (l89Var != null) {
                            int i32 = l89Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = q89Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = q89Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = q89Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = q89Var.x.d;
                                        } else if (i42 == 3) {
                                            str = q89Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = q89Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                q89Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q89Var.a[i42].setText(str);
                                            }
                                        } else {
                                            q89Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    q89Var.a0(i32, true, new cm7(q89Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, n6f.o(-1, -2));
        this.n.setVisibility(8);
        aoa aoaVar2 = new aoa(this.fragmentView.getContext(), (nu9) null);
        aoaVarArr[2] = aoaVar2;
        this.c.addView(aoaVar2, 1, n6f.o(-1, -2));
        aoaVarArr[2].setVisibility(8);
        fzb fzbVar2 = new fzb(context);
        this.h = fzbVar2;
        tx9 L02 = p0c.L0(true);
        n1c M3 = r1c.M(i8);
        n1c M4 = r1c.M(i9);
        fzbVar2.setBackground(L02);
        r1c.j(fzbVar2, L02, M3, M4, null);
        this.h.b(wi6.M0(2131745043, null), false);
        r1c.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, n6f.o(-1, -2));
        this.h.setOnClickListener(new b09(this, context, (byte) 3));
        aoa aoaVar3 = new aoa(context, (nu9) null);
        aoaVarArr[1] = aoaVar3;
        this.c.addView(aoaVar3, n6f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(gqaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = p0c.v0(null, p0c.m8, false)) != this.N) {
                this.N = v0;
                bm.y3(this.b, v0);
            }
            if (this.a != null) {
                p0c.t0(p0c.B6);
                p0c.t0(p0c.A6);
                p0c.t0(p0c.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            r1c.l(editTextBoldCursor, 34, p0c.B6, null);
                            r1c.v(this.a[i], p0c.A6, null);
                            r1c.z(this.a[i], p0c.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final h9a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        arrayList.add(new t1c(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new t1c(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.B6));
                arrayList.add(new t1c(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.F6));
                i2++;
            }
        } else {
            arrayList.add(new t1c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
            arrayList.add(new t1c((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.B6));
        }
        arrayList.add(new t1c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        int i3 = 0;
        while (true) {
            aoa[] aoaVarArr = this.e;
            if (i3 >= aoaVarArr.length) {
                break;
            }
            aoa aoaVar = aoaVarArr[i3];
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
        bm.Z2(getParentActivity(), this.classGuid);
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
                    i = p0c.k6;
                } else {
                    i = p0c.t6;
                }
                r1c.X(textView, i, null);
            }
            d0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            bm.I3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
