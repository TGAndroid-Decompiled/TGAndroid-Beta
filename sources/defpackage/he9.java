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
public final class he9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public wwa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public fe9 b;
    public ui6 c;
    public LinearLayout d;
    public qua[] e;
    public m4c[] f;
    public u5c h;
    public u5c n;
    public y3b r;
    public cj9[] s;
    public int w;
    public ce9 x;
    public String y;

    public he9() {
        super(null);
        this.e = new qua[3];
        this.f = new m4c[2];
        this.s = new cj9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new de9(this, (byte) 0);
        this.N = new wwa(ce9.i);
        this.M = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.b7));
        hashSet.add(Integer.valueOf(d7c.a7));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        m4c[] m4cVarArr = this.f;
        wwa wwaVar = this.N;
        qua[] quaVarArr = this.e;
        cj9[] cj9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(uo6.M0(2131746168, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 5));
        this.r = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new ui6(context);
        ?? tfaVar = new tfa(context, this.c, this.resourceProvider, true);
        this.b = tfaVar;
        tfaVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        cn.y3(this.b, d7c.v0(null, d7c.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final he9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                he9 he9Var = this.b;
                switch (b) {
                    case 0:
                        he9Var.h0(ce9.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        ce9 ce9Var = he9Var.x;
                        if (ce9Var != null) {
                            int i3 = ce9Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = he9Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = he9Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = he9Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = he9Var.x.d;
                                        } else if (i4 == 3) {
                                            str = he9Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = he9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                he9Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                he9Var.a[i4].setText(str);
                                            }
                                        } else {
                                            he9Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    he9Var.h0(i3, true, new pr7(he9Var, i3, (byte) 14));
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
            int f2 = ce9.f(i3);
            cj9 cj9Var = new cj9(context, null);
            cj9VarArr[i3] = cj9Var;
            f8c.R(cj9Var, d7c.L0(true), f8c.M(d7c.X5), f8c.M(d7c.c6), null);
            cj9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                cj9 cj9Var2 = cj9VarArr[i3];
                String M0 = uo6.M0(2131743231, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                cj9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                cj9 cj9Var3 = cj9VarArr[i3];
                String M02 = uo6.M0(2131743228, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cj9Var3.c(M02, z2, true);
            } else {
                cj9 cj9Var4 = cj9VarArr[i3];
                String M03 = uo6.M0(2131743222, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                cj9Var4.c(M03, z, false);
            }
            this.c.addView(cj9VarArr[i3], eff.o(-1, 50));
            cj9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        qua quaVar = new qua(context, (hd9) null);
        quaVarArr[0] = quaVar;
        this.c.addView(quaVar, eff.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(cn.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, eff.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, eff.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            f8c.A(this.a[i6], d7c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = d7c.A6;
            f8c.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            f8c.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(cn.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (uo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            f8c.z(this.a[i6], d7c.F6, null);
            this.a[i6].setTransformHintToHeader(true);
            f8c.F(this.a[i6], d7c.e6, d7c.f6, d7c.j7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new ge9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new ge9(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new ge9(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(uo6.M0(2131743233, null));
                                this.a[i6].setText(wwaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(uo6.M0(2131743236, null));
                            this.a[i6].setText(wwaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(uo6.M0(2131743223, null));
                        this.a[i6].setText(wwaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(uo6.M0(2131743235, null));
                    this.a[i6].setText(Integer.toString(wwaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(uo6.M0(2131743240, null));
                this.a[i6].setText(wwaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, eff.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new t6(this, (byte) 21));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            m4c m4cVar = new m4c(context);
            m4cVarArr[i8] = m4cVar;
            if (i8 == 0) {
                m4cVar.setText(uo6.M0(2131743237, null));
            } else {
                m4cVar.setText(uo6.M0(2131743226, null) + "\n\n" + uo6.M0(2131743225, null));
                m4cVarArr[i8].setVisibility(8);
            }
            this.c.addView(m4cVarArr[i8], eff.o(-1, -2));
        }
        u5c u5cVar = new u5c(this.fragmentView.getContext());
        this.n = u5cVar;
        k3a L0 = d7c.L0(true);
        int i9 = d7c.X5;
        b8c M = f8c.M(i9);
        int i10 = d7c.c6;
        b8c M2 = f8c.M(i10);
        u5cVar.setBackground(L0);
        f8c.j(u5cVar, L0, M, M2, null);
        this.n.b(uo6.M0(2131746999, null), false);
        TextView textView = this.n.getTextView();
        int i11 = d7c.k6;
        f8c.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final he9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                he9 he9Var = this.b;
                switch (b) {
                    case 0:
                        he9Var.h0(ce9.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        ce9 ce9Var = he9Var.x;
                        if (ce9Var != null) {
                            int i32 = ce9Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = he9Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = he9Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = he9Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = he9Var.x.d;
                                        } else if (i42 == 3) {
                                            str = he9Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = he9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                he9Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                he9Var.a[i42].setText(str);
                                            }
                                        } else {
                                            he9Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    he9Var.h0(i32, true, new pr7(he9Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, eff.o(-1, -2));
        this.n.setVisibility(8);
        qua quaVar2 = new qua(this.fragmentView.getContext(), (hd9) null);
        quaVarArr[2] = quaVar2;
        this.c.addView(quaVar2, 1, eff.o(-1, -2));
        quaVarArr[2].setVisibility(8);
        u5c u5cVar2 = new u5c(context);
        this.h = u5cVar2;
        k3a L02 = d7c.L0(true);
        b8c M3 = f8c.M(i9);
        b8c M4 = f8c.M(i10);
        u5cVar2.setBackground(L02);
        f8c.j(u5cVar2, L02, M3, M4, null);
        this.h.b(uo6.M0(2131745015, null), false);
        f8c.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, eff.o(-1, -2));
        this.h.setOnClickListener(new t59(this, context, (byte) 3));
        qua quaVar3 = new qua(context, (hd9) null);
        quaVarArr[1] = quaVar3;
        this.c.addView(quaVar3, eff.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        g0(false);
        this.w = 0;
        h0(wwaVar.a.a, false, null);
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
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(kld.l(editTextBoldCursor.getText().toString())) || kld.f(this.a[4].getText().toString()) == null)) {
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
                    this.K.addUpdateListener(new j69(this, (byte) 6));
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
                        i = d7c.k6;
                    } else {
                        i = d7c.t6;
                    }
                    f8c.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.J = z2;
            }
        }
    }

    @Override
    public final tfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        arrayList.add(new h8c(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new h8c(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B6));
                arrayList.add(new h8c(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.F6));
                i2++;
            }
        } else {
            arrayList.add(new h8c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
            arrayList.add(new h8c((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B6));
        }
        arrayList.add(new h8c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        int i3 = 0;
        while (true) {
            qua[] quaVarArr = this.e;
            if (i3 >= quaVarArr.length) {
                break;
            }
            qua quaVar = quaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(int i, boolean z, pr7 pr7Var) {
        boolean z2;
        boolean z3;
        cj9[] cj9VarArr = this.s;
        m4c[] m4cVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) k93.f).setDuration(250L);
                if (pr7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(pr7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                m4cVarArr[0].setVisibility(0);
                m4cVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                m4cVarArr[0].setVisibility(8);
                m4cVarArr[1].setVisibility(0);
                m4cVarArr[1].setText(uo6.M0(2131743226, null) + "\n\n" + uo6.M0(2131743225, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                m4cVarArr[0].setVisibility(8);
                m4cVarArr[1].setVisibility(0);
                m4cVarArr[1].setText(uo6.M0(2131743221, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            cj9 cj9Var = cj9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            cj9Var.a(z2, z);
            cj9 cj9Var2 = cj9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            cj9Var2.a(z3, z);
            cj9 cj9Var3 = cj9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            cj9Var3.a(z4, z);
            g0(z);
        }
    }

    public final void i0(Context context, String str) {
        df9 df9Var = new df9(context, uo6.M0(2131745004, null), str, uo6.M0(2131746068, null), true);
        df9Var.p1.setImageBitmap(kzb.e(cn.M(60.0f), cn.M(60.0f), cn.z2(null, 2131624188)));
        showDialog(df9Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he9.j0():void");
    }

    public final void k0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = d7c.v0(null, d7c.m8, false)) != this.Q) {
                this.Q = v0;
                cn.y3(this.b, v0);
            }
            if (this.a != null) {
                d7c.t0(d7c.B6);
                d7c.t0(d7c.A6);
                d7c.t0(d7c.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            f8c.l(editTextBoldCursor, 34, d7c.B6, null);
                            f8c.v(this.a[i], d7c.A6, null);
                            f8c.z(this.a[i], d7c.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
                    i = d7c.k6;
                } else {
                    i = d7c.t6;
                }
                f8c.X(textView, i, null);
            }
            k0();
        } catch (Exception e) {
            rk4.g(e, true);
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
