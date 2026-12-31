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
public final class n29 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public nia N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public l29 b;
    public d96 c;
    public LinearLayout d;
    public iga[] e;
    public hse[] f;
    public pte h;
    public pte n;
    public soa r;
    public h79[] s;
    public int w;
    public i29 x;
    public String y;

    public n29() {
        super(null);
        this.e = new iga[3];
        this.f = new hse[2];
        this.s = new h79[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new j29(this, (byte) 0);
        this.N = new nia(i29.i);
        this.M = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        hse[] hseVarArr = this.f;
        nia niaVar = this.N;
        iga[] igaVarArr = this.e;
        h79[] h79VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(rf6.M0(2131746135, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 10));
        this.r = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new d96(context);
        ?? l2aVar = new l2a(context, this.c, this.resourceProvider, true);
        this.b = l2aVar;
        l2aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        pm.z3(this.b, ave.v0(null, ave.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final n29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                n29 n29Var = this.b;
                switch (b) {
                    case 0:
                        n29Var.f0(i29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        i29 i29Var = n29Var.x;
                        if (i29Var != null) {
                            int i3 = i29Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = n29Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = n29Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = n29Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = n29Var.x.d;
                                        } else if (i4 == 3) {
                                            str = n29Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = n29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                n29Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                n29Var.a[i4].setText(str);
                                            }
                                        } else {
                                            n29Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    n29Var.f0(i3, true, new uh7(n29Var, i3, (byte) 14));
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
            int f2 = i29.f(i3);
            h79 h79Var = new h79(context, null);
            h79VarArr[i3] = h79Var;
            bwe.R(h79Var, ave.L0(true), bwe.M(ave.X5), bwe.M(ave.c6), null);
            h79VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                h79 h79Var2 = h79VarArr[i3];
                String M0 = rf6.M0(2131743195, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                h79Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                h79 h79Var3 = h79VarArr[i3];
                String M02 = rf6.M0(2131743192, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h79Var3.c(M02, z2, true);
            } else {
                h79 h79Var4 = h79VarArr[i3];
                String M03 = rf6.M0(2131743186, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                h79Var4.c(M03, z, false);
            }
            this.c.addView(h79VarArr[i3], g2i.o(-1, 50));
            h79VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        iga igaVar = new iga(context, (dd8) null);
        igaVarArr[0] = igaVar;
        this.c.addView(igaVar, g2i.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(pm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, g2i.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, g2i.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            bwe.A(this.a[i4], ave.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = ave.A6;
            bwe.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            bwe.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(pm.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            bwe.z(this.a[i4], ave.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            bwe.F(this.a[i4], ave.e6, ave.f6, ave.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new m29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new m29(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new m29(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(rf6.M0(2131743197, null));
                                this.a[i4].setText(niaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(rf6.M0(2131743200, null));
                            this.a[i4].setText(niaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(rf6.M0(2131743187, null));
                        this.a[i4].setText(niaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(rf6.M0(2131743199, null));
                    this.a[i4].setText(Integer.toString(niaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(rf6.M0(2131743204, null));
                this.a[i4].setText(niaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, g2i.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new u6(this, (byte) 21));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            hse hseVar = new hse(context);
            hseVarArr[i7] = hseVar;
            if (i7 == 0) {
                hseVar.setText(rf6.M0(2131743201, null));
            } else {
                hseVar.setText(rf6.M0(2131743190, null) + "\n\n" + rf6.M0(2131743189, null));
                hseVarArr[i7].setVisibility(8);
            }
            this.c.addView(hseVarArr[i7], g2i.o(-1, -2));
        }
        pte pteVar = new pte(this.fragmentView.getContext());
        this.n = pteVar;
        rq9 L0 = ave.L0(true);
        int i8 = ave.X5;
        xve M = bwe.M(i8);
        int i9 = ave.c6;
        xve M2 = bwe.M(i9);
        pteVar.setBackground(L0);
        bwe.j(pteVar, L0, M, M2, null);
        this.n.b(rf6.M0(2131746966, null), false);
        TextView textView = this.n.getTextView();
        int i10 = ave.k6;
        bwe.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final n29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                n29 n29Var = this.b;
                switch (b) {
                    case 0:
                        n29Var.f0(i29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        i29 i29Var = n29Var.x;
                        if (i29Var != null) {
                            int i32 = i29Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = n29Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = n29Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = n29Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = n29Var.x.d;
                                        } else if (i42 == 3) {
                                            str = n29Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = n29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                n29Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                n29Var.a[i42].setText(str);
                                            }
                                        } else {
                                            n29Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    n29Var.f0(i32, true, new uh7(n29Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, g2i.o(-1, -2));
        this.n.setVisibility(8);
        iga igaVar2 = new iga(this.fragmentView.getContext(), (dd8) null);
        igaVarArr[2] = igaVar2;
        this.c.addView(igaVar2, 1, g2i.o(-1, -2));
        igaVarArr[2].setVisibility(8);
        pte pteVar2 = new pte(context);
        this.h = pteVar2;
        rq9 L02 = ave.L0(true);
        xve M3 = bwe.M(i8);
        xve M4 = bwe.M(i9);
        pteVar2.setBackground(L02);
        bwe.j(pteVar2, L02, M3, M4, null);
        this.h.b(rf6.M0(2131744982, null), false);
        bwe.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, g2i.o(-1, -2));
        this.h.setOnClickListener(new su8(this, context, (byte) 2));
        iga igaVar3 = new iga(context, (dd8) null);
        igaVarArr[1] = igaVar3;
        this.c.addView(igaVar3, g2i.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        e0(false);
        this.w = 0;
        f0(niaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        j0();
        return this.fragmentView;
    }

    public final void e0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.A(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(v7g.l(editTextBoldCursor.getText().toString())) || v7g.f(this.a[4].getText().toString()) == null)) {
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
                    this.K.addUpdateListener(new gv8(this, (byte) 6));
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
                        i = ave.k6;
                    } else {
                        i = ave.t6;
                    }
                    bwe.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.J = z2;
            }
        }
    }

    public final void f0(int i, boolean z, uh7 uh7Var) {
        boolean z2;
        boolean z3;
        h79[] h79VarArr = this.s;
        hse[] hseVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) t43.f).setDuration(250L);
                if (uh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(uh7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                hseVarArr[0].setVisibility(0);
                hseVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                hseVarArr[0].setVisibility(8);
                hseVarArr[1].setVisibility(0);
                hseVarArr[1].setText(rf6.M0(2131743190, null) + "\n\n" + rf6.M0(2131743189, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                hseVarArr[0].setVisibility(8);
                hseVarArr[1].setVisibility(0);
                hseVarArr[1].setText(rf6.M0(2131743185, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            h79 h79Var = h79VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            h79Var.a(z2, z);
            h79 h79Var2 = h79VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            h79Var2.a(z3, z);
            h79 h79Var3 = h79VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            h79Var3.a(z4, z);
            e0(z);
        }
    }

    @Override
    public final l2a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new dwe(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
                arrayList.add(new dwe(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
                i2++;
            }
        } else {
            arrayList.add(new dwe((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
            arrayList.add(new dwe((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
        }
        arrayList.add(new dwe((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        int i3 = 0;
        while (true) {
            iga[] igaVarArr = this.e;
            if (i3 >= igaVarArr.length) {
                break;
            }
            iga igaVar = igaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void i0(Context context, String str) {
        j39 j39Var = new j39(context, rf6.M0(2131744971, null), str, rf6.M0(2131746035, null), true);
        j39Var.p1.setImageBitmap(jjb.e(pm.M(60.0f), pm.M(60.0f), pm.z2(null, 2131624188)));
        showDialog(j39Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n29.j0():void");
    }

    public final void k0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = ave.v0(null, ave.m8, false)) != this.Q) {
                this.Q = v0;
                pm.z3(this.b, v0);
            }
            if (this.a != null) {
                ave.t0(ave.B6);
                ave.t0(ave.A6);
                ave.t0(ave.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            bwe.l(editTextBoldCursor, 34, ave.B6, null);
                            bwe.v(this.a[i], ave.A6, null);
                            bwe.z(this.a[i], ave.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
        pm.a3(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        j0();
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
                    i = ave.k6;
                } else {
                    i = ave.t6;
                }
                bwe.X(textView, i, null);
            }
            k0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            pm.J3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
