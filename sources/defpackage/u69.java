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
public final class u69 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public goa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public s69 b;
    public hc6 c;
    public LinearLayout d;
    public ama[] e;
    public ovb[] f;
    public wwb h;
    public wwb n;
    public fva r;
    public lb9[] s;
    public int w;
    public p69 x;
    public String y;

    public u69() {
        super(null);
        this.e = new ama[3];
        this.f = new ovb[2];
        this.s = new lb9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new q69(this, (byte) 0);
        this.K = new goa(p69.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(u9d.l(editTextBoldCursor.getText().toString())) || u9d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new f29(this, (byte) 3));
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
                        i = eyb.k6;
                    } else {
                        i = eyb.t6;
                    }
                    gzb.X(textView, i, null);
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
        hashSet.add(Integer.valueOf(eyb.D6));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.b7));
        hashSet.add(Integer.valueOf(eyb.a7));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    public final void b0(int i, boolean z, ki7 ki7Var) {
        boolean z2;
        boolean z3;
        lb9[] lb9VarArr = this.s;
        ovb[] ovbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) f73.f).setDuration(250L);
                if (ki7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(ki7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                ovbVarArr[0].setVisibility(0);
                ovbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                ovbVarArr[0].setVisibility(8);
                ovbVarArr[1].setVisibility(0);
                ovbVarArr[1].setText(ii6.M0(2131743335, null) + "\n\n" + ii6.M0(2131743334, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                ovbVarArr[0].setVisibility(8);
                ovbVarArr[1].setVisibility(0);
                ovbVarArr[1].setText(ii6.M0(2131743330, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            lb9 lb9Var = lb9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            lb9Var.a(z2, z);
            lb9 lb9Var2 = lb9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            lb9Var2.a(z3, z);
            lb9 lb9Var3 = lb9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            lb9Var3.a(z4, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        p79 p79Var = new p79(context, ii6.M0(2131745082, null), str, ii6.M0(2131746146, null), true);
        p79Var.m1.setImageBitmap(mqb.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, 2131624171)));
        showDialog(p79Var);
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        ovb[] ovbVarArr = this.f;
        goa goaVar = this.K;
        ama[] amaVarArr = this.e;
        lb9[] lb9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ii6.M0(2131746246, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ii6.M0(2131745586, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new hc6(context);
        ?? k7aVar = new k7a(context, this.c, this.resourceProvider, true);
        this.b = k7aVar;
        k7aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, eyb.v0(null, eyb.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final u69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                u69 u69Var = this.b;
                switch (b) {
                    case 0:
                        u69Var.b0(p69.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        p69 p69Var = u69Var.x;
                        if (p69Var != null) {
                            int i3 = p69Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = u69Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = u69Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = u69Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = u69Var.x.d;
                                        } else if (i4 == 3) {
                                            str = u69Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = u69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                u69Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                u69Var.a[i4].setText(str);
                                            }
                                        } else {
                                            u69Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    u69Var.b0(i3, true, new ki7(u69Var, i3, (byte) 14));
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
            int f2 = p69.f(i3);
            lb9 lb9Var = new lb9(context, null);
            lb9VarArr[i3] = lb9Var;
            gzb.R(lb9Var, eyb.K0(true), gzb.M(eyb.X5), gzb.M(eyb.c6), null);
            lb9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                lb9 lb9Var2 = lb9VarArr[i3];
                String M0 = ii6.M0(2131743340, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                lb9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                lb9 lb9Var3 = lb9VarArr[i3];
                String M02 = ii6.M0(2131743337, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lb9Var3.c(M02, z2, true);
            } else {
                lb9 lb9Var4 = lb9VarArr[i3];
                String M03 = ii6.M0(2131743331, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                lb9Var4.c(M03, z, false);
            }
            this.c.addView(lb9VarArr[i3], j3f.o(-1, 50));
            lb9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        ama amaVar = new ama(context, (qs9) null);
        amaVarArr[0] = amaVar;
        this.c.addView(amaVar, j3f.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, j3f.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, j3f.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            gzb.A(this.a[i6], eyb.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = eyb.A6;
            gzb.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            gzb.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(bm.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (ii6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            gzb.z(this.a[i6], eyb.F6, null);
            this.a[i6].setTransformHintToHeader(true);
            gzb.F(this.a[i6], eyb.e6, eyb.f6, eyb.j7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new t69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new t69(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new t69(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(ii6.M0(2131743342, null));
                                this.a[i6].setText(goaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(ii6.M0(2131743345, null));
                            this.a[i6].setText(goaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(ii6.M0(2131743332, null));
                        this.a[i6].setText(goaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(ii6.M0(2131743344, null));
                    this.a[i6].setText(Integer.toString(goaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(ii6.M0(2131743349, null));
                this.a[i6].setText(goaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, j3f.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new t6(this, (byte) 20));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            ovb ovbVar = new ovb(context);
            ovbVarArr[i8] = ovbVar;
            if (i8 == 0) {
                ovbVar.setText(ii6.M0(2131743346, null));
            } else {
                ovbVar.setText(ii6.M0(2131743335, null) + "\n\n" + ii6.M0(2131743334, null));
                ovbVarArr[i8].setVisibility(8);
            }
            this.c.addView(ovbVarArr[i8], j3f.o(-1, -2));
        }
        wwb wwbVar = new wwb(this.fragmentView.getContext());
        this.n = wwbVar;
        xv9 K0 = eyb.K0(true);
        int i9 = eyb.X5;
        czb M = gzb.M(i9);
        int i10 = eyb.c6;
        czb M2 = gzb.M(i10);
        wwbVar.setBackground(K0);
        gzb.j(wwbVar, K0, M, M2, null);
        this.n.b(ii6.M0(2131747076, null), false);
        TextView textView = this.n.getTextView();
        int i11 = eyb.k6;
        gzb.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final u69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                u69 u69Var = this.b;
                switch (b) {
                    case 0:
                        u69Var.b0(p69.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        p69 p69Var = u69Var.x;
                        if (p69Var != null) {
                            int i32 = p69Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = u69Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = u69Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = u69Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = u69Var.x.d;
                                        } else if (i42 == 3) {
                                            str = u69Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = u69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                u69Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                u69Var.a[i42].setText(str);
                                            }
                                        } else {
                                            u69Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    u69Var.b0(i32, true, new ki7(u69Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, j3f.o(-1, -2));
        this.n.setVisibility(8);
        ama amaVar2 = new ama(this.fragmentView.getContext(), (qs9) null);
        amaVarArr[2] = amaVar2;
        this.c.addView(amaVar2, 1, j3f.o(-1, -2));
        amaVarArr[2].setVisibility(8);
        wwb wwbVar2 = new wwb(context);
        this.h = wwbVar2;
        xv9 K02 = eyb.K0(true);
        czb M3 = gzb.M(i9);
        czb M4 = gzb.M(i10);
        wwbVar2.setBackground(K02);
        gzb.j(wwbVar2, K02, M3, M4, null);
        this.h.b(ii6.M0(2131745093, null), false);
        gzb.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, j3f.o(-1, -2));
        this.h.setOnClickListener(new ly8(this, context, (byte) 3));
        ama amaVar3 = new ama(context, (qs9) null);
        amaVarArr[1] = amaVar3;
        this.c.addView(amaVar3, j3f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(goaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u69.d0():void");
    }

    public final void e0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = eyb.v0(null, eyb.m8, false)) != this.N) {
                this.N = v0;
                bm.x3(this.b, v0);
            }
            if (this.a != null) {
                eyb.t0(eyb.B6);
                eyb.t0(eyb.A6);
                eyb.t0(eyb.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            gzb.l(editTextBoldCursor, 34, eyb.B6, null);
                            gzb.v(this.a[i], eyb.A6, null);
                            gzb.z(this.a[i], eyb.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final k7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m8));
        arrayList.add(new izb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new izb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.B6));
                arrayList.add(new izb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.F6));
                i2++;
            }
        } else {
            arrayList.add(new izb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A6));
            arrayList.add(new izb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.B6));
        }
        arrayList.add(new izb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        int i3 = 0;
        while (true) {
            ama[] amaVarArr = this.e;
            if (i3 >= amaVarArr.length) {
                break;
            }
            ama amaVar = amaVarArr[i3];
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
                    i = eyb.k6;
                } else {
                    i = eyb.t6;
                }
                gzb.X(textView, i, null);
            }
            e0();
        } catch (Exception e) {
            cg4.g(e, true);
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
