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
public final class d69 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public ena N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public b69 b;
    public mc6 c;
    public LinearLayout d;
    public yka[] e;
    public jge[] f;
    public rhe h;
    public rhe n;
    public pta r;
    public wa9[] s;
    public int w;
    public y59 x;
    public String y;

    public d69() {
        super(null);
        this.e = new yka[3];
        this.f = new jge[2];
        this.s = new wa9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new z59(this, (byte) 0);
        this.N = new ena(y59.i);
        this.M = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        jge[] jgeVarArr = this.f;
        ena enaVar = this.N;
        yka[] ykaVarArr = this.e;
        wa9[] wa9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ki6.M0(2131746168, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 7));
        this.r = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new mc6(context);
        ?? q6aVar = new q6a(context, this.c, this.resourceProvider, true);
        this.b = q6aVar;
        q6aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        nm.z3(this.b, aje.v0(null, aje.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final d69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                d69 d69Var = this.b;
                switch (b) {
                    case 0:
                        d69Var.i0(y59.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        y59 y59Var = d69Var.x;
                        if (y59Var != null) {
                            int i3 = y59Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = d69Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = d69Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = d69Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = d69Var.x.d;
                                        } else if (i4 == 3) {
                                            str = d69Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = d69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                d69Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                d69Var.a[i4].setText(str);
                                            }
                                        } else {
                                            d69Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    d69Var.i0(i3, true, new sk7(d69Var, i3, (byte) 14));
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
            int f2 = y59.f(i3);
            wa9 wa9Var = new wa9(context, null);
            wa9VarArr[i3] = wa9Var;
            cke.R(wa9Var, aje.L0(true), cke.M(aje.X5), cke.M(aje.c6), null);
            wa9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                wa9 wa9Var2 = wa9VarArr[i3];
                String M0 = ki6.M0(2131743231, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                wa9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                wa9 wa9Var3 = wa9VarArr[i3];
                String M02 = ki6.M0(2131743228, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wa9Var3.c(M02, z2, true);
            } else {
                wa9 wa9Var4 = wa9VarArr[i3];
                String M03 = ki6.M0(2131743222, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                wa9Var4.c(M03, z, false);
            }
            this.c.addView(wa9VarArr[i3], nqh.o(-1, 50));
            wa9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        yka ykaVar = new yka(context, (g59) null);
        ykaVarArr[0] = ykaVar;
        this.c.addView(ykaVar, nqh.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(nm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, nqh.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, nqh.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            cke.A(this.a[i4], aje.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = aje.A6;
            cke.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            cke.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(nm.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (ki6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            cke.z(this.a[i4], aje.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            cke.F(this.a[i4], aje.e6, aje.f6, aje.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new c69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new c69(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new c69(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(ki6.M0(2131743233, null));
                                this.a[i4].setText(enaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(ki6.M0(2131743236, null));
                            this.a[i4].setText(enaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(ki6.M0(2131743223, null));
                        this.a[i4].setText(enaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(ki6.M0(2131743235, null));
                    this.a[i4].setText(Integer.toString(enaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(ki6.M0(2131743240, null));
                this.a[i4].setText(enaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, nqh.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new s6(this, (byte) 21));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            jge jgeVar = new jge(context);
            jgeVarArr[i7] = jgeVar;
            if (i7 == 0) {
                jgeVar.setText(ki6.M0(2131743237, null));
            } else {
                jgeVar.setText(ki6.M0(2131743226, null) + "\n\n" + ki6.M0(2131743225, null));
                jgeVarArr[i7].setVisibility(8);
            }
            this.c.addView(jgeVarArr[i7], nqh.o(-1, -2));
        }
        rhe rheVar = new rhe(this.fragmentView.getContext());
        this.n = rheVar;
        wu9 L0 = aje.L0(true);
        int i8 = aje.X5;
        yje M = cke.M(i8);
        int i9 = aje.c6;
        yje M2 = cke.M(i9);
        rheVar.setBackground(L0);
        cke.j(rheVar, L0, M, M2, null);
        this.n.b(ki6.M0(2131746999, null), false);
        TextView textView = this.n.getTextView();
        int i10 = aje.k6;
        cke.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final d69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                d69 d69Var = this.b;
                switch (b) {
                    case 0:
                        d69Var.i0(y59.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        y59 y59Var = d69Var.x;
                        if (y59Var != null) {
                            int i32 = y59Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = d69Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = d69Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = d69Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = d69Var.x.d;
                                        } else if (i42 == 3) {
                                            str = d69Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = d69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                d69Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                d69Var.a[i42].setText(str);
                                            }
                                        } else {
                                            d69Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    d69Var.i0(i32, true, new sk7(d69Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, nqh.o(-1, -2));
        this.n.setVisibility(8);
        yka ykaVar2 = new yka(this.fragmentView.getContext(), (g59) null);
        ykaVarArr[2] = ykaVar2;
        this.c.addView(ykaVar2, 1, nqh.o(-1, -2));
        ykaVarArr[2].setVisibility(8);
        rhe rheVar2 = new rhe(context);
        this.h = rheVar2;
        wu9 L02 = aje.L0(true);
        yje M3 = cke.M(i8);
        yje M4 = cke.M(i9);
        rheVar2.setBackground(L02);
        cke.j(rheVar2, L02, M3, M4, null);
        this.h.b(ki6.M0(2131745015, null), false);
        cke.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, nqh.o(-1, -2));
        this.h.setOnClickListener(new zx8(this, context, (byte) 3));
        yka ykaVar3 = new yka(context, (g59) null);
        ykaVarArr[1] = ykaVar3;
        this.c.addView(ykaVar3, nqh.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        h0(false);
        this.w = 0;
        i0(enaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        k0();
        return this.fragmentView;
    }

    @Override
    public final q6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new eke(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
                arrayList.add(new eke(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
                i2++;
            }
        } else {
            arrayList.add(new eke((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
            arrayList.add(new eke((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
        }
        arrayList.add(new eke((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        int i3 = 0;
        while (true) {
            yka[] ykaVarArr = this.e;
            if (i3 >= ykaVarArr.length) {
                break;
            }
            yka ykaVar = ykaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.A(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(iwf.l(editTextBoldCursor.getText().toString())) || iwf.f(this.a[4].getText().toString()) == null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.J != z2) {
                ValueAnimator valueAnimator = this.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                } else if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.K = ofFloat;
                    ofFloat.setDuration(200L);
                    this.K.addUpdateListener(new py8(this, (byte) 6));
                }
                float f = 1.0f;
                if (z) {
                    float[] fArr = this.I;
                    fArr[0] = this.H;
                    if (!z2) {
                        f = 0.0f;
                    }
                    fArr[1] = f;
                    this.K.start();
                } else {
                    if (!z2) {
                        f = 0.0f;
                    }
                    this.H = f;
                    TextView textView = this.h.getTextView();
                    if (z2) {
                        i = aje.k6;
                    } else {
                        i = aje.t6;
                    }
                    cke.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.J = z2;
            }
        }
    }

    public final void i0(int i, boolean z, sk7 sk7Var) {
        boolean z2;
        boolean z3;
        wa9[] wa9VarArr = this.s;
        jge[] jgeVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) h63.f).setDuration(250L);
                if (sk7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(sk7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                jgeVarArr[0].setVisibility(0);
                jgeVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                jgeVarArr[0].setVisibility(8);
                jgeVarArr[1].setVisibility(0);
                jgeVarArr[1].setText(ki6.M0(2131743226, null) + "\n\n" + ki6.M0(2131743225, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                jgeVarArr[0].setVisibility(8);
                jgeVarArr[1].setVisibility(0);
                jgeVarArr[1].setText(ki6.M0(2131743221, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            wa9 wa9Var = wa9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            wa9Var.a(z2, z);
            wa9 wa9Var2 = wa9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            wa9Var2.a(z3, z);
            wa9 wa9Var3 = wa9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            wa9Var3.a(z4, z);
            h0(z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context, String str) {
        z69 z69Var = new z69(context, ki6.M0(2131745004, null), str, ki6.M0(2131746068, null), true);
        z69Var.p1.setImageBitmap(mob.e(nm.M(60.0f), nm.M(60.0f), nm.z2(null, 2131624188)));
        showDialog(z69Var);
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d69.k0():void");
    }

    public final void l0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = aje.v0(null, aje.m8, false)) != this.Q) {
                this.Q = v0;
                nm.z3(this.b, v0);
            }
            if (this.a != null) {
                aje.t0(aje.B6);
                aje.t0(aje.A6);
                aje.t0(aje.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            cke.l(editTextBoldCursor, 34, aje.B6, null);
                            cke.v(this.a[i], aje.A6, null);
                            cke.z(this.a[i], aje.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.L.removePrimaryClipChangedListener(this.P);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        k0();
    }

    @Override
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        int i;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                TextView textView = this.h.getTextView();
                if (this.J) {
                    i = aje.k6;
                } else {
                    i = aje.t6;
                }
                cke.X(textView, i, null);
            }
            l0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            nm.J3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
