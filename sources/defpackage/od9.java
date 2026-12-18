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
public final class od9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public gwa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public md9 b;
    public nh6 c;
    public LinearLayout d;
    public aua[] e;
    public r3c[] f;
    public z4c h;
    public z4c n;
    public c3b r;
    public ii9[] s;
    public int w;
    public jd9 x;
    public String y;

    public od9() {
        super(null);
        this.e = new aua[3];
        this.f = new r3c[2];
        this.s = new ii9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new kd9(this, (byte) 0);
        this.N = new gwa(jd9.i);
        this.M = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.b7));
        hashSet.add(Integer.valueOf(j6c.a7));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        r3c[] r3cVarArr = this.f;
        gwa gwaVar = this.N;
        aua[] auaVarArr = this.e;
        ii9[] ii9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(on6.M0(2131746210, null));
        this.simpleActionBar.setBackButtonImage(2131231248);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 6));
        this.r = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new nh6(context);
        ?? cfaVar = new cfa(context, this.c, this.resourceProvider, true);
        this.b = cfaVar;
        cfaVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        cm.x3(this.b, j6c.v0(null, j6c.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final od9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                od9 od9Var = this.b;
                switch (b) {
                    case 0:
                        od9Var.h0(jd9.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        jd9 jd9Var = od9Var.x;
                        if (jd9Var != null) {
                            int i3 = jd9Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = od9Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = od9Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = od9Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = od9Var.x.d;
                                        } else if (i4 == 3) {
                                            str = od9Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = od9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                od9Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                od9Var.a[i4].setText(str);
                                            }
                                        } else {
                                            od9Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    od9Var.h0(i3, true, new do7(od9Var, i3, (byte) 14));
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
            int f2 = jd9.f(i3);
            ii9 ii9Var = new ii9(context, null);
            ii9VarArr[i3] = ii9Var;
            m7c.R(ii9Var, j6c.K0(true), m7c.M(j6c.X5), m7c.M(j6c.c6), null);
            ii9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                ii9 ii9Var2 = ii9VarArr[i3];
                String M0 = on6.M0(2131743304, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ii9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                ii9 ii9Var3 = ii9VarArr[i3];
                String M02 = on6.M0(2131743301, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ii9Var3.c(M02, z2, true);
            } else {
                ii9 ii9Var4 = ii9VarArr[i3];
                String M03 = on6.M0(2131743295, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                ii9Var4.c(M03, z, false);
            }
            this.c.addView(ii9VarArr[i3], zdf.o(-1, 50));
            ii9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        aua auaVar = new aua(context, (le9) null);
        auaVarArr[0] = auaVar;
        this.c.addView(auaVar, zdf.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(cm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, zdf.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, zdf.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            m7c.A(this.a[i4], j6c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = j6c.A6;
            m7c.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            m7c.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(cm.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (on6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            m7c.z(this.a[i4], j6c.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            m7c.F(this.a[i4], j6c.e6, j6c.f6, j6c.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new nd9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new nd9(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new nd9(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(on6.M0(2131743306, null));
                                this.a[i4].setText(gwaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(on6.M0(2131743309, null));
                            this.a[i4].setText(gwaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(on6.M0(2131743296, null));
                        this.a[i4].setText(gwaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(on6.M0(2131743308, null));
                    this.a[i4].setText(Integer.toString(gwaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(on6.M0(2131743313, null));
                this.a[i4].setText(gwaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, zdf.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new t6(this, (byte) 20));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            r3c r3cVar = new r3c(context);
            r3cVarArr[i7] = r3cVar;
            if (i7 == 0) {
                r3cVar.setText(on6.M0(2131743310, null));
            } else {
                r3cVar.setText(on6.M0(2131743299, null) + "\n\n" + on6.M0(2131743298, null));
                r3cVarArr[i7].setVisibility(8);
            }
            this.c.addView(r3cVarArr[i7], zdf.o(-1, -2));
        }
        z4c z4cVar = new z4c(this.fragmentView.getContext());
        this.n = z4cVar;
        w2a K0 = j6c.K0(true);
        int i8 = j6c.X5;
        i7c M = m7c.M(i8);
        int i9 = j6c.c6;
        i7c M2 = m7c.M(i9);
        z4cVar.setBackground(K0);
        m7c.j(z4cVar, K0, M, M2, null);
        this.n.b(on6.M0(2131747040, null), false);
        TextView textView = this.n.getTextView();
        int i10 = j6c.k6;
        m7c.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final od9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                od9 od9Var = this.b;
                switch (b) {
                    case 0:
                        od9Var.h0(jd9.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        jd9 jd9Var = od9Var.x;
                        if (jd9Var != null) {
                            int i32 = jd9Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = od9Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = od9Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = od9Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = od9Var.x.d;
                                        } else if (i42 == 3) {
                                            str = od9Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = od9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                od9Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                od9Var.a[i42].setText(str);
                                            }
                                        } else {
                                            od9Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    od9Var.h0(i32, true, new do7(od9Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, zdf.o(-1, -2));
        this.n.setVisibility(8);
        aua auaVar2 = new aua(this.fragmentView.getContext(), (le9) null);
        auaVarArr[2] = auaVar2;
        this.c.addView(auaVar2, 1, zdf.o(-1, -2));
        auaVarArr[2].setVisibility(8);
        z4c z4cVar2 = new z4c(context);
        this.h = z4cVar2;
        w2a K02 = j6c.K0(true);
        i7c M3 = m7c.M(i8);
        i7c M4 = m7c.M(i9);
        z4cVar2.setBackground(K02);
        m7c.j(z4cVar2, K02, M3, M4, null);
        this.h.b(on6.M0(2131745057, null), false);
        m7c.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, zdf.o(-1, -2));
        this.h.setOnClickListener(new g59(this, context, (byte) 3));
        aua auaVar3 = new aua(context, (le9) null);
        auaVarArr[1] = auaVar3;
        this.c.addView(auaVar3, zdf.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        g0(false);
        this.w = 0;
        h0(gwaVar.a.a, false, null);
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
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(dkd.l(editTextBoldCursor.getText().toString())) || dkd.f(this.a[4].getText().toString()) == null)) {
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
                    this.K.addUpdateListener(new v79(this, (byte) 4));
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
                        i = j6c.k6;
                    } else {
                        i = j6c.t6;
                    }
                    m7c.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.J = z2;
            }
        }
    }

    @Override
    public final cfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        arrayList.add(new o7c(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new o7c(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
                arrayList.add(new o7c(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.F6));
                i2++;
            }
        } else {
            arrayList.add(new o7c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
            arrayList.add(new o7c((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
        }
        arrayList.add(new o7c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        int i3 = 0;
        while (true) {
            aua[] auaVarArr = this.e;
            if (i3 >= auaVarArr.length) {
                break;
            }
            aua auaVar = auaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(int i, boolean z, do7 do7Var) {
        boolean z2;
        boolean z3;
        ii9[] ii9VarArr = this.s;
        r3c[] r3cVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) i83.f).setDuration(250L);
                if (do7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(do7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                r3cVarArr[0].setVisibility(0);
                r3cVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                r3cVarArr[0].setVisibility(8);
                r3cVarArr[1].setVisibility(0);
                r3cVarArr[1].setText(on6.M0(2131743299, null) + "\n\n" + on6.M0(2131743298, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                r3cVarArr[0].setVisibility(8);
                r3cVarArr[1].setVisibility(0);
                r3cVarArr[1].setText(on6.M0(2131743294, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            ii9 ii9Var = ii9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            ii9Var.a(z2, z);
            ii9 ii9Var2 = ii9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            ii9Var2.a(z3, z);
            ii9 ii9Var3 = ii9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            ii9Var3.a(z4, z);
            g0(z);
        }
    }

    public final void i0(Context context, String str) {
        ke9 ke9Var = new ke9(context, on6.M0(2131745046, null), str, on6.M0(2131746110, null), true);
        ke9Var.p1.setImageBitmap(pyb.e(cm.M(60.0f), cm.M(60.0f), cm.y2(null, 2131624187)));
        showDialog(ke9Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od9.j0():void");
    }

    public final void k0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = j6c.v0(null, j6c.m8, false)) != this.Q) {
                this.Q = v0;
                cm.x3(this.b, v0);
            }
            if (this.a != null) {
                j6c.t0(j6c.B6);
                j6c.t0(j6c.A6);
                j6c.t0(j6c.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            m7c.l(editTextBoldCursor, 34, j6c.B6, null);
                            m7c.v(this.a[i], j6c.A6, null);
                            m7c.z(this.a[i], j6c.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        cm.Y2(getParentActivity(), this.classGuid);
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
                    i = j6c.k6;
                } else {
                    i = j6c.t6;
                }
                m7c.X(textView, i, null);
            }
            k0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            cm.H3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
