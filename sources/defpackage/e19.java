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
public final class e19 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public pia K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public c19 b;
    public w76 c;
    public LinearLayout d;
    public kga[] e;
    public fpb[] f;
    public oqb h;
    public oqb n;
    public fpa r;
    public w59[] s;
    public int w;
    public y09 x;
    public String y;

    public e19() {
        super(null);
        this.e = new kga[3];
        this.f = new fpb[2];
        this.s = new w59[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new z09(this, (byte) 0);
        this.K = new pia(y09.i);
        this.J = true;
    }

    public final void Y(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(e3d.l(editTextBoldCursor.getText().toString())) || e3d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new p18(this, (byte) 22));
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
                        i = xrb.q6;
                    } else {
                        i = xrb.z6;
                    }
                    vsb.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void Z(int i, boolean z, yg7 yg7Var) {
        boolean z2;
        boolean z3;
        w59[] w59VarArr = this.s;
        fpb[] fpbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) v43.f).setDuration(250L);
                if (yg7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(yg7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                fpbVarArr[0].setVisibility(0);
                fpbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                fpbVarArr[0].setVisibility(8);
                fpbVarArr[1].setVisibility(0);
                fpbVarArr[1].setText(xd6.M0(2131743424, null) + "\n\n" + xd6.M0(2131743423, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                fpbVarArr[0].setVisibility(8);
                fpbVarArr[1].setVisibility(0);
                fpbVarArr[1].setText(xd6.M0(2131743419, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            w59 w59Var = w59VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            w59Var.a(z2, z);
            w59 w59Var2 = w59VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            w59Var2.a(z3, z);
            w59 w59Var3 = w59VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            w59Var3.a(z4, z);
            Y(z);
        }
    }

    public final void a0(Context context, String str) {
        z19 z19Var = new z19(context, xd6.M0(2131745168, null), str, xd6.M0(2131746223, null), true);
        z19Var.q1.setImageBitmap(ekb.e(hl.M(60.0f), hl.M(60.0f), hl.w2(null, 2131624170)));
        showDialog(z19Var);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.h7));
        hashSet.add(Integer.valueOf(xrb.g7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e19.b0():void");
    }

    public final void c0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = xrb.w0(null, xrb.s8, false)) != this.N) {
                this.N = w0;
                hl.v3(this.b, w0);
            }
            if (this.a != null) {
                xrb.u0(xrb.H6);
                xrb.u0(xrb.G6);
                xrb.u0(xrb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            vsb.l(editTextBoldCursor, 34, xrb.H6, null);
                            vsb.v(this.a[i], xrb.G6, null);
                            vsb.z(this.a[i], xrb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        fpb[] fpbVarArr = this.f;
        pia piaVar = this.K;
        kga[] kgaVarArr = this.e;
        w59[] w59VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(xd6.M0(2131746323, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 6));
        this.r = this.simpleActionBar.t(xd6.M0(2131745666, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new w76(context);
        ?? f2aVar = new f2a(context, this.c, this.resourceProvider, true);
        this.b = f2aVar;
        f2aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        hl.v3(this.b, xrb.w0(null, xrb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final e19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                e19 e19Var = this.b;
                switch (b) {
                    case 0:
                        e19Var.Z(y09.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        y09 y09Var = e19Var.x;
                        if (y09Var != null) {
                            int i3 = y09Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = e19Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = e19Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = e19Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = e19Var.x.d;
                                        } else if (i4 == 3) {
                                            str = e19Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = e19Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                e19Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                e19Var.a[i4].setText(str);
                                            }
                                        } else {
                                            e19Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    e19Var.Z(i3, true, new yg7(e19Var, i3, (byte) 10));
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
            int f2 = y09.f(i3);
            w59 w59Var = new w59(context, null);
            w59VarArr[i3] = w59Var;
            vsb.R(w59Var, xrb.L0(true), vsb.M(xrb.d6), vsb.M(xrb.i6), null);
            w59VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                w59 w59Var2 = w59VarArr[i3];
                String M0 = xd6.M0(2131743429, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                w59Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                w59 w59Var3 = w59VarArr[i3];
                String M02 = xd6.M0(2131743426, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w59Var3.c(M02, z2, true);
            } else {
                w59 w59Var4 = w59VarArr[i3];
                String M03 = xd6.M0(2131743420, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                w59Var4.c(M03, z, false);
            }
            this.c.addView(w59VarArr[i3], rwe.o(-1, 50));
            w59VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        kga kgaVar = new kga(context, (jl9) null);
        kgaVarArr[0] = kgaVar;
        this.c.addView(kgaVar, rwe.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(hl.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, rwe.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, rwe.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            vsb.A(this.a[i4], xrb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = xrb.G6;
            vsb.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            vsb.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(hl.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (xd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            vsb.z(this.a[i4], xrb.L6, null);
            this.a[i4].setTransformHintToHeader(true);
            vsb.F(this.a[i4], xrb.k6, xrb.l6, xrb.p7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new d19(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new d19(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new d19(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(xd6.M0(2131743431, null));
                                this.a[i4].setText(piaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(xd6.M0(2131743434, null));
                            this.a[i4].setText(piaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(xd6.M0(2131743421, null));
                        this.a[i4].setText(piaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(xd6.M0(2131743433, null));
                    this.a[i4].setText(Integer.toString(piaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(xd6.M0(2131743438, null));
                this.a[i4].setText(piaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, rwe.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new j(this, (byte) 19));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            fpb fpbVar = new fpb(context);
            fpbVarArr[i7] = fpbVar;
            if (i7 == 0) {
                fpbVar.setText(xd6.M0(2131743435, null));
            } else {
                fpbVar.setText(xd6.M0(2131743424, null) + "\n\n" + xd6.M0(2131743423, null));
                fpbVarArr[i7].setVisibility(8);
            }
            this.c.addView(fpbVarArr[i7], rwe.o(-1, -2));
        }
        oqb oqbVar = new oqb(this.fragmentView.getContext());
        this.n = oqbVar;
        hf0 L0 = xrb.L0(true);
        int i8 = xrb.d6;
        rsb M = vsb.M(i8);
        int i9 = xrb.i6;
        rsb M2 = vsb.M(i9);
        oqbVar.setBackground(L0);
        vsb.j(oqbVar, L0, M, M2, null);
        this.n.b(xd6.M0(2131747153, null), false);
        TextView textView = this.n.getTextView();
        int i10 = xrb.q6;
        vsb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final e19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                e19 e19Var = this.b;
                switch (b) {
                    case 0:
                        e19Var.Z(y09.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        y09 y09Var = e19Var.x;
                        if (y09Var != null) {
                            int i32 = y09Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = e19Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = e19Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = e19Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = e19Var.x.d;
                                        } else if (i42 == 3) {
                                            str = e19Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = e19Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                e19Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                e19Var.a[i42].setText(str);
                                            }
                                        } else {
                                            e19Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    e19Var.Z(i32, true, new yg7(e19Var, i32, (byte) 10));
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
        this.c.addView(this.n, 0, rwe.o(-1, -2));
        this.n.setVisibility(8);
        kga kgaVar2 = new kga(this.fragmentView.getContext(), (jl9) null);
        kgaVarArr[2] = kgaVar2;
        this.c.addView(kgaVar2, 1, rwe.o(-1, -2));
        kgaVarArr[2].setVisibility(8);
        oqb oqbVar2 = new oqb(context);
        this.h = oqbVar2;
        hf0 L02 = xrb.L0(true);
        rsb M3 = vsb.M(i8);
        rsb M4 = vsb.M(i9);
        oqbVar2.setBackground(L02);
        vsb.j(oqbVar2, L02, M3, M4, null);
        this.h.b(xd6.M0(2131745179, null), false);
        vsb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, rwe.o(-1, -2));
        this.h.setOnClickListener(new b19(this, context, (byte) 0));
        kga kgaVar3 = new kga(context, (jl9) null);
        kgaVarArr[1] = kgaVar3;
        this.c.addView(kgaVar3, rwe.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Y(false);
        this.w = 0;
        Z(piaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        b0();
        return this.fragmentView;
    }

    @Override
    public final f2a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
        arrayList.add(new xsb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new xsb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.H6));
                arrayList.add(new xsb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.L6));
                i2++;
            }
        } else {
            arrayList.add(new xsb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
            arrayList.add(new xsb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.H6));
        }
        arrayList.add(new xsb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        int i3 = 0;
        while (true) {
            kga[] kgaVarArr = this.e;
            if (i3 >= kgaVarArr.length) {
                break;
            }
            kga kgaVar = kgaVarArr[i3];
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
        hl.W2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        b0();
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
                    i = xrb.q6;
                } else {
                    i = xrb.z6;
                }
                vsb.X(textView, i, null);
            }
            c0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            hl.F3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
