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
public final class d09 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public qha K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public b09 b;
    public n76 c;
    public LinearLayout d;
    public kfa[] e;
    public job[] f;
    public rpb h;
    public rpb n;
    public hoa r;
    public x49[] s;
    public int w;
    public yz8 x;
    public String y;

    public d09() {
        super(null);
        this.e = new kfa[3];
        this.f = new job[2];
        this.s = new x49[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new zz8(this, (byte) 0);
        this.K = new qha(yz8.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(x1d.l(editTextBoldCursor.getText().toString())) || x1d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new fx7(this, (byte) 24));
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
                        i = brb.q6;
                    } else {
                        i = brb.z6;
                    }
                    asb.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void a0(int i, boolean z, rg7 rg7Var) {
        boolean z2;
        boolean z3;
        x49[] x49VarArr = this.s;
        job[] jobVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) r53.f).setDuration(250L);
                if (rg7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(rg7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                jobVarArr[0].setVisibility(0);
                jobVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                jobVarArr[0].setVisibility(8);
                jobVarArr[1].setVisibility(0);
                jobVarArr[1].setText(nd6.M0(2131743400, null) + "\n\n" + nd6.M0(2131743399, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                jobVarArr[0].setVisibility(8);
                jobVarArr[1].setVisibility(0);
                jobVarArr[1].setText(nd6.M0(2131743395, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            x49 x49Var = x49VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            x49Var.a(z2, z);
            x49 x49Var2 = x49VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            x49Var2.a(z3, z);
            x49 x49Var3 = x49VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            x49Var3.a(z4, z);
            Z(z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.h7));
        hashSet.add(Integer.valueOf(brb.g7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final void b0(Context context, String str) {
        z09 z09Var = new z09(context, nd6.M0(2131745144, null), str, nd6.M0(2131746199, null), true);
        z09Var.q1.setImageBitmap(hjb.e(hm.L(60.0f), hm.L(60.0f), hm.v2(null, 2131624168)));
        showDialog(z09Var);
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d09.c0():void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        job[] jobVarArr = this.f;
        qha qhaVar = this.K;
        kfa[] kfaVarArr = this.e;
        x49[] x49VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(nd6.M0(2131746299, null));
        this.simpleActionBar.setBackButtonImage(2131231244);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 6));
        this.r = this.simpleActionBar.u(nd6.M0(2131745642, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new n76(context);
        ?? g1aVar = new g1a(context, this.c, this.resourceProvider, true);
        this.b = g1aVar;
        g1aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        hm.u3(this.b, brb.w0(null, brb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final d09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                d09 d09Var = this.b;
                switch (b) {
                    case 0:
                        d09Var.a0(yz8.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        yz8 yz8Var = d09Var.x;
                        if (yz8Var != null) {
                            int i3 = yz8Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = d09Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = d09Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = d09Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = d09Var.x.d;
                                        } else if (i4 == 3) {
                                            str = d09Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = d09Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                d09Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                d09Var.a[i4].setText(str);
                                            }
                                        } else {
                                            d09Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    d09Var.a0(i3, true, new rg7(d09Var, i3, (byte) 10));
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
            int f2 = yz8.f(i3);
            x49 x49Var = new x49(context, null);
            x49VarArr[i3] = x49Var;
            asb.R(x49Var, brb.L0(true), asb.M(brb.d6), asb.M(brb.i6), null);
            x49VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                x49 x49Var2 = x49VarArr[i3];
                String M0 = nd6.M0(2131743405, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                x49Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                x49 x49Var3 = x49VarArr[i3];
                String M02 = nd6.M0(2131743402, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x49Var3.c(M02, z2, true);
            } else {
                x49 x49Var4 = x49VarArr[i3];
                String M03 = nd6.M0(2131743396, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                x49Var4.c(M03, z, false);
            }
            this.c.addView(x49VarArr[i3], dve.o(-1, 50));
            x49VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        kfa kfaVar = new kfa(context, (mk9) null);
        kfaVarArr[0] = kfaVar;
        this.c.addView(kfaVar, dve.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(hm.L(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, dve.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, dve.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            asb.A(this.a[i4], brb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = brb.G6;
            asb.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            asb.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(hm.L(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (nd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            asb.z(this.a[i4], brb.L6, null);
            this.a[i4].setTransformHintToHeader(true);
            asb.F(this.a[i4], brb.k6, brb.l6, brb.p7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new c09(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new c09(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new c09(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(nd6.M0(2131743407, null));
                                this.a[i4].setText(qhaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(nd6.M0(2131743410, null));
                            this.a[i4].setText(qhaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(nd6.M0(2131743397, null));
                        this.a[i4].setText(qhaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(nd6.M0(2131743409, null));
                    this.a[i4].setText(Integer.toString(qhaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(nd6.M0(2131743414, null));
                this.a[i4].setText(qhaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, dve.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new j(this, (byte) 20));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            job jobVar = new job(context);
            jobVarArr[i7] = jobVar;
            if (i7 == 0) {
                jobVar.setText(nd6.M0(2131743411, null));
            } else {
                jobVar.setText(nd6.M0(2131743400, null) + "\n\n" + nd6.M0(2131743399, null));
                jobVarArr[i7].setVisibility(8);
            }
            this.c.addView(jobVarArr[i7], dve.o(-1, -2));
        }
        rpb rpbVar = new rpb(this.fragmentView.getContext());
        this.n = rpbVar;
        hg0 L0 = brb.L0(true);
        int i8 = brb.d6;
        wrb M = asb.M(i8);
        int i9 = brb.i6;
        wrb M2 = asb.M(i9);
        rpbVar.setBackground(L0);
        asb.j(rpbVar, L0, M, M2, null);
        this.n.b(nd6.M0(2131747129, null), false);
        TextView textView = this.n.getTextView();
        int i10 = brb.q6;
        asb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final d09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                d09 d09Var = this.b;
                switch (b) {
                    case 0:
                        d09Var.a0(yz8.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        yz8 yz8Var = d09Var.x;
                        if (yz8Var != null) {
                            int i32 = yz8Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = d09Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = d09Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = d09Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = d09Var.x.d;
                                        } else if (i42 == 3) {
                                            str = d09Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = d09Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                d09Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                d09Var.a[i42].setText(str);
                                            }
                                        } else {
                                            d09Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    d09Var.a0(i32, true, new rg7(d09Var, i32, (byte) 10));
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
        this.c.addView(this.n, 0, dve.o(-1, -2));
        this.n.setVisibility(8);
        kfa kfaVar2 = new kfa(this.fragmentView.getContext(), (mk9) null);
        kfaVarArr[2] = kfaVar2;
        this.c.addView(kfaVar2, 1, dve.o(-1, -2));
        kfaVarArr[2].setVisibility(8);
        rpb rpbVar2 = new rpb(context);
        this.h = rpbVar2;
        hg0 L02 = brb.L0(true);
        wrb M3 = asb.M(i8);
        wrb M4 = asb.M(i9);
        rpbVar2.setBackground(L02);
        asb.j(rpbVar2, L02, M3, M4, null);
        this.h.b(nd6.M0(2131745155, null), false);
        asb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, dve.o(-1, -2));
        this.h.setOnClickListener(new qx5(this, context, (byte) 29));
        kfa kfaVar3 = new kfa(context, (mk9) null);
        kfaVarArr[1] = kfaVar3;
        this.c.addView(kfaVar3, dve.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(qhaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = brb.w0(null, brb.s8, false)) != this.N) {
                this.N = w0;
                hm.u3(this.b, w0);
            }
            if (this.a != null) {
                brb.u0(brb.H6);
                brb.u0(brb.G6);
                brb.u0(brb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            asb.l(editTextBoldCursor, 34, brb.H6, null);
                            asb.v(this.a[i], brb.G6, null);
                            asb.z(this.a[i], brb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final g1a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        arrayList.add(new csb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new csb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.H6));
                arrayList.add(new csb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.L6));
                i2++;
            }
        } else {
            arrayList.add(new csb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G6));
            arrayList.add(new csb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.H6));
        }
        arrayList.add(new csb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        int i3 = 0;
        while (true) {
            kfa[] kfaVarArr = this.e;
            if (i3 >= kfaVarArr.length) {
                break;
            }
            kfa kfaVar = kfaVarArr[i3];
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
        hm.V2(getParentActivity(), this.classGuid);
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
                    i = brb.q6;
                } else {
                    i = brb.z6;
                }
                asb.X(textView, i, null);
            }
            d0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            hm.E3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
