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
public final class gf9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public xxa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public ef9 b;
    public wi6 c;
    public LinearLayout d;
    public qva[] e;
    public s5c[] f;
    public b7c h;
    public b7c n;
    public y4b r;
    public ck9[] s;
    public int w;
    public bf9 x;
    public String y;

    public gf9() {
        super(null);
        this.e = new qva[3];
        this.f = new s5c[2];
        this.s = new ck9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new cf9(this, (byte) 0);
        this.N = new xxa(bf9.i);
        this.M = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.b7));
        hashSet.add(Integer.valueOf(l8c.a7));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        s5c[] s5cVarArr = this.f;
        xxa xxaVar = this.N;
        qva[] qvaVarArr = this.e;
        ck9[] ck9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(xo6.M0(2131746165, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 6));
        this.r = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new wi6(context);
        ?? sgaVar = new sga(context, this.c, this.resourceProvider, true);
        this.b = sgaVar;
        sgaVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        cn.y3(this.b, l8c.v0(null, l8c.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final gf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                gf9 gf9Var = this.b;
                switch (b) {
                    case 0:
                        gf9Var.h0(bf9.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        bf9 bf9Var = gf9Var.x;
                        if (bf9Var != null) {
                            int i3 = bf9Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = gf9Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = gf9Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = gf9Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = gf9Var.x.d;
                                        } else if (i4 == 3) {
                                            str = gf9Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = gf9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                gf9Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                gf9Var.a[i4].setText(str);
                                            }
                                        } else {
                                            gf9Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    gf9Var.h0(i3, true, new ds7(gf9Var, i3, (byte) 14));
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
            int f2 = bf9.f(i3);
            ck9 ck9Var = new ck9(context, null);
            ck9VarArr[i3] = ck9Var;
            n9c.R(ck9Var, l8c.L0(true), n9c.M(l8c.X5), n9c.M(l8c.c6), null);
            ck9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                ck9 ck9Var2 = ck9VarArr[i3];
                String M0 = xo6.M0(2131743228, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ck9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                ck9 ck9Var3 = ck9VarArr[i3];
                String M02 = xo6.M0(2131743225, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ck9Var3.c(M02, z2, true);
            } else {
                ck9 ck9Var4 = ck9VarArr[i3];
                String M03 = xo6.M0(2131743219, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                ck9Var4.c(M03, z, false);
            }
            this.c.addView(ck9VarArr[i3], mgf.o(-1, 50));
            ck9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        qva qvaVar = new qva(context, (dg9) null);
        qvaVarArr[0] = qvaVar;
        this.c.addView(qvaVar, mgf.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(cn.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, mgf.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, mgf.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            n9c.A(this.a[i4], l8c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = l8c.A6;
            n9c.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            n9c.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(cn.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (xo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            n9c.z(this.a[i4], l8c.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            n9c.F(this.a[i4], l8c.e6, l8c.f6, l8c.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new ff9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new ff9(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new ff9(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(xo6.M0(2131743230, null));
                                this.a[i4].setText(xxaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(xo6.M0(2131743233, null));
                            this.a[i4].setText(xxaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(xo6.M0(2131743220, null));
                        this.a[i4].setText(xxaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(xo6.M0(2131743232, null));
                    this.a[i4].setText(Integer.toString(xxaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(xo6.M0(2131743237, null));
                this.a[i4].setText(xxaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, mgf.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new t6(this, (byte) 21));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            s5c s5cVar = new s5c(context);
            s5cVarArr[i7] = s5cVar;
            if (i7 == 0) {
                s5cVar.setText(xo6.M0(2131743234, null));
            } else {
                s5cVar.setText(xo6.M0(2131743223, null) + "\n\n" + xo6.M0(2131743222, null));
                s5cVarArr[i7].setVisibility(8);
            }
            this.c.addView(s5cVarArr[i7], mgf.o(-1, -2));
        }
        b7c b7cVar = new b7c(this.fragmentView.getContext());
        this.n = b7cVar;
        l4a L0 = l8c.L0(true);
        int i8 = l8c.X5;
        j9c M = n9c.M(i8);
        int i9 = l8c.c6;
        j9c M2 = n9c.M(i9);
        b7cVar.setBackground(L0);
        n9c.j(b7cVar, L0, M, M2, null);
        this.n.b(xo6.M0(2131746996, null), false);
        TextView textView = this.n.getTextView();
        int i10 = l8c.k6;
        n9c.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final gf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                gf9 gf9Var = this.b;
                switch (b) {
                    case 0:
                        gf9Var.h0(bf9.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        bf9 bf9Var = gf9Var.x;
                        if (bf9Var != null) {
                            int i32 = bf9Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = gf9Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = gf9Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = gf9Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = gf9Var.x.d;
                                        } else if (i42 == 3) {
                                            str = gf9Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = gf9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                gf9Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                gf9Var.a[i42].setText(str);
                                            }
                                        } else {
                                            gf9Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    gf9Var.h0(i32, true, new ds7(gf9Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, mgf.o(-1, -2));
        this.n.setVisibility(8);
        qva qvaVar2 = new qva(this.fragmentView.getContext(), (dg9) null);
        qvaVarArr[2] = qvaVar2;
        this.c.addView(qvaVar2, 1, mgf.o(-1, -2));
        qvaVarArr[2].setVisibility(8);
        b7c b7cVar2 = new b7c(context);
        this.h = b7cVar2;
        l4a L02 = l8c.L0(true);
        j9c M3 = n9c.M(i8);
        j9c M4 = n9c.M(i9);
        b7cVar2.setBackground(L02);
        n9c.j(b7cVar2, L02, M3, M4, null);
        this.h.b(xo6.M0(2131745012, null), false);
        n9c.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, mgf.o(-1, -2));
        this.h.setOnClickListener(new s69(this, context, (byte) 3));
        qva qvaVar3 = new qva(context, (dg9) null);
        qvaVarArr[1] = qvaVar3;
        this.c.addView(qvaVar3, mgf.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        g0(false);
        this.w = 0;
        h0(xxaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        j0();
        return this.fragmentView;
    }

    public final void g0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(smd.l(editTextBoldCursor.getText().toString())) || smd.f(this.a[4].getText().toString()) == null)) {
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
                    this.K.addUpdateListener(new f99(this, (byte) 5));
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
                        i = l8c.k6;
                    } else {
                        i = l8c.t6;
                    }
                    n9c.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.J = z2;
            }
        }
    }

    @Override
    public final sga getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
        arrayList.add(new p9c(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new p9c(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.B6));
                arrayList.add(new p9c(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.F6));
                i2++;
            }
        } else {
            arrayList.add(new p9c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
            arrayList.add(new p9c((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.B6));
        }
        arrayList.add(new p9c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        int i3 = 0;
        while (true) {
            qva[] qvaVarArr = this.e;
            if (i3 >= qvaVarArr.length) {
                break;
            }
            qva qvaVar = qvaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(int i, boolean z, ds7 ds7Var) {
        boolean z2;
        boolean z3;
        ck9[] ck9VarArr = this.s;
        s5c[] s5cVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) m93.f).setDuration(250L);
                if (ds7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(ds7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                s5cVarArr[0].setVisibility(0);
                s5cVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                s5cVarArr[0].setVisibility(8);
                s5cVarArr[1].setVisibility(0);
                s5cVarArr[1].setText(xo6.M0(2131743223, null) + "\n\n" + xo6.M0(2131743222, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                s5cVarArr[0].setVisibility(8);
                s5cVarArr[1].setVisibility(0);
                s5cVarArr[1].setText(xo6.M0(2131743218, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            ck9 ck9Var = ck9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            ck9Var.a(z2, z);
            ck9 ck9Var2 = ck9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            ck9Var2.a(z3, z);
            ck9 ck9Var3 = ck9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            ck9Var3.a(z4, z);
            g0(z);
        }
    }

    public final void i0(Context context, String str) {
        cg9 cg9Var = new cg9(context, xo6.M0(2131745001, null), str, xo6.M0(2131746065, null), true);
        cg9Var.p1.setImageBitmap(r0c.e(cn.M(60.0f), cn.M(60.0f), cn.z2(null, 2131624188)));
        showDialog(cg9Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf9.j0():void");
    }

    public final void k0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = l8c.v0(null, l8c.m8, false)) != this.Q) {
                this.Q = v0;
                cn.y3(this.b, v0);
            }
            if (this.a != null) {
                l8c.t0(l8c.B6);
                l8c.t0(l8c.A6);
                l8c.t0(l8c.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            n9c.l(editTextBoldCursor, 34, l8c.B6, null);
                            n9c.v(this.a[i], l8c.A6, null);
                            n9c.z(this.a[i], l8c.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
        cn.Z2(getParentActivity(), this.classGuid);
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
                    i = l8c.k6;
                } else {
                    i = l8c.t6;
                }
                n9c.X(textView, i, null);
            }
            k0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            cn.I3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
