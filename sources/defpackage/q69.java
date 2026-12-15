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
public final class q69 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public coa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public o69 b;
    public ec6 c;
    public LinearLayout d;
    public wla[] e;
    public fvb[] f;
    public nwb h;
    public nwb n;
    public bva r;
    public hb9[] s;
    public int w;
    public l69 x;
    public String y;

    public q69() {
        super(null);
        this.e = new wla[3];
        this.f = new fvb[2];
        this.s = new hb9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new m69(this, (byte) 0);
        this.K = new coa(l69.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(j9d.l(editTextBoldCursor.getText().toString())) || j9d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new b29(this, (byte) 3));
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
                        i = vxb.k6;
                    } else {
                        i = vxb.t6;
                    }
                    xyb.X(textView, i, null);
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
        hashSet.add(Integer.valueOf(vxb.D6));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.b7));
        hashSet.add(Integer.valueOf(vxb.a7));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    public final void b0(int i, boolean z, gi7 gi7Var) {
        boolean z2;
        boolean z3;
        hb9[] hb9VarArr = this.s;
        fvb[] fvbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) f73.f).setDuration(250L);
                if (gi7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(gi7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                fvbVarArr[0].setVisibility(0);
                fvbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                fvbVarArr[0].setVisibility(8);
                fvbVarArr[1].setVisibility(0);
                fvbVarArr[1].setText(fi6.M0(2131743335, null) + "\n\n" + fi6.M0(2131743334, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                fvbVarArr[0].setVisibility(8);
                fvbVarArr[1].setVisibility(0);
                fvbVarArr[1].setText(fi6.M0(2131743330, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            hb9 hb9Var = hb9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            hb9Var.a(z2, z);
            hb9 hb9Var2 = hb9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            hb9Var2.a(z3, z);
            hb9 hb9Var3 = hb9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            hb9Var3.a(z4, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        l79 l79Var = new l79(context, fi6.M0(2131745082, null), str, fi6.M0(2131746146, null), true);
        l79Var.m1.setImageBitmap(bqb.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, 2131624171)));
        showDialog(l79Var);
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        fvb[] fvbVarArr = this.f;
        coa coaVar = this.K;
        wla[] wlaVarArr = this.e;
        hb9[] hb9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fi6.M0(2131746246, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new ec6(context);
        ?? g7aVar = new g7a(context, this.c, this.resourceProvider, true);
        this.b = g7aVar;
        g7aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, vxb.v0(null, vxb.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final q69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                q69 q69Var = this.b;
                switch (b) {
                    case 0:
                        q69Var.b0(l69.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        l69 l69Var = q69Var.x;
                        if (l69Var != null) {
                            int i3 = l69Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = q69Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = q69Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = q69Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = q69Var.x.d;
                                        } else if (i4 == 3) {
                                            str = q69Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = q69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                q69Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q69Var.a[i4].setText(str);
                                            }
                                        } else {
                                            q69Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    q69Var.b0(i3, true, new gi7(q69Var, i3, (byte) 14));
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
            int f2 = l69.f(i3);
            hb9 hb9Var = new hb9(context, null);
            hb9VarArr[i3] = hb9Var;
            xyb.R(hb9Var, vxb.K0(true), xyb.M(vxb.X5), xyb.M(vxb.c6), null);
            hb9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                hb9 hb9Var2 = hb9VarArr[i3];
                String M0 = fi6.M0(2131743340, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                hb9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                hb9 hb9Var3 = hb9VarArr[i3];
                String M02 = fi6.M0(2131743337, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hb9Var3.c(M02, z2, true);
            } else {
                hb9 hb9Var4 = hb9VarArr[i3];
                String M03 = fi6.M0(2131743331, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                hb9Var4.c(M03, z, false);
            }
            this.c.addView(hb9VarArr[i3], x2f.o(-1, 50));
            hb9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        wla wlaVar = new wla(context, (ms9) null);
        wlaVarArr[0] = wlaVar;
        this.c.addView(wlaVar, x2f.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, x2f.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, x2f.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            xyb.A(this.a[i6], vxb.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = vxb.A6;
            xyb.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            xyb.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(bm.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (fi6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            xyb.z(this.a[i6], vxb.F6, null);
            this.a[i6].setTransformHintToHeader(true);
            xyb.F(this.a[i6], vxb.e6, vxb.f6, vxb.j7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new p69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new p69(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new p69(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(fi6.M0(2131743342, null));
                                this.a[i6].setText(coaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(fi6.M0(2131743345, null));
                            this.a[i6].setText(coaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(fi6.M0(2131743332, null));
                        this.a[i6].setText(coaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(fi6.M0(2131743344, null));
                    this.a[i6].setText(Integer.toString(coaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(fi6.M0(2131743349, null));
                this.a[i6].setText(coaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, x2f.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new t6(this, (byte) 20));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            fvb fvbVar = new fvb(context);
            fvbVarArr[i8] = fvbVar;
            if (i8 == 0) {
                fvbVar.setText(fi6.M0(2131743346, null));
            } else {
                fvbVar.setText(fi6.M0(2131743335, null) + "\n\n" + fi6.M0(2131743334, null));
                fvbVarArr[i8].setVisibility(8);
            }
            this.c.addView(fvbVarArr[i8], x2f.o(-1, -2));
        }
        nwb nwbVar = new nwb(this.fragmentView.getContext());
        this.n = nwbVar;
        tv9 K0 = vxb.K0(true);
        int i9 = vxb.X5;
        tyb M = xyb.M(i9);
        int i10 = vxb.c6;
        tyb M2 = xyb.M(i10);
        nwbVar.setBackground(K0);
        xyb.j(nwbVar, K0, M, M2, null);
        this.n.b(fi6.M0(2131747076, null), false);
        TextView textView = this.n.getTextView();
        int i11 = vxb.k6;
        xyb.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final q69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                q69 q69Var = this.b;
                switch (b) {
                    case 0:
                        q69Var.b0(l69.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        l69 l69Var = q69Var.x;
                        if (l69Var != null) {
                            int i32 = l69Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = q69Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = q69Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = q69Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = q69Var.x.d;
                                        } else if (i42 == 3) {
                                            str = q69Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = q69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                q69Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q69Var.a[i42].setText(str);
                                            }
                                        } else {
                                            q69Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    q69Var.b0(i32, true, new gi7(q69Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, x2f.o(-1, -2));
        this.n.setVisibility(8);
        wla wlaVar2 = new wla(this.fragmentView.getContext(), (ms9) null);
        wlaVarArr[2] = wlaVar2;
        this.c.addView(wlaVar2, 1, x2f.o(-1, -2));
        wlaVarArr[2].setVisibility(8);
        nwb nwbVar2 = new nwb(context);
        this.h = nwbVar2;
        tv9 K02 = vxb.K0(true);
        tyb M3 = xyb.M(i9);
        tyb M4 = xyb.M(i10);
        nwbVar2.setBackground(K02);
        xyb.j(nwbVar2, K02, M3, M4, null);
        this.h.b(fi6.M0(2131745093, null), false);
        xyb.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, x2f.o(-1, -2));
        this.h.setOnClickListener(new gy8(this, context, (byte) 3));
        wla wlaVar3 = new wla(context, (ms9) null);
        wlaVarArr[1] = wlaVar3;
        this.c.addView(wlaVar3, x2f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(coaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q69.d0():void");
    }

    public final void e0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = vxb.v0(null, vxb.m8, false)) != this.N) {
                this.N = v0;
                bm.x3(this.b, v0);
            }
            if (this.a != null) {
                vxb.t0(vxb.B6);
                vxb.t0(vxb.A6);
                vxb.t0(vxb.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            xyb.l(editTextBoldCursor, 34, vxb.B6, null);
                            xyb.v(this.a[i], vxb.A6, null);
                            xyb.z(this.a[i], vxb.F6, null);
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
    public final g7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.m8));
        arrayList.add(new zyb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new zyb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.B6));
                arrayList.add(new zyb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.F6));
                i2++;
            }
        } else {
            arrayList.add(new zyb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A6));
            arrayList.add(new zyb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.B6));
        }
        arrayList.add(new zyb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        int i3 = 0;
        while (true) {
            wla[] wlaVarArr = this.e;
            if (i3 >= wlaVarArr.length) {
                break;
            }
            wla wlaVar = wlaVarArr[i3];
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
        bm.Y2(getParentActivity(), this.classGuid);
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
                    i = vxb.k6;
                } else {
                    i = vxb.t6;
                }
                xyb.X(textView, i, null);
            }
            e0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            bm.H3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
