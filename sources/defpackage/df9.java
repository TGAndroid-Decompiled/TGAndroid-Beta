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
public final class df9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public oxa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public bf9 b;
    public qi6 c;
    public LinearLayout d;
    public iva[] e;
    public xod[] f;
    public fqd h;
    public fqd n;
    public q4b r;
    public xj9[] s;
    public int w;
    public ye9 x;
    public String y;

    public df9() {
        super(null);
        this.e = new iva[3];
        this.f = new xod[2];
        this.s = new xj9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new ze9(this, (byte) 0);
        this.N = new oxa(ye9.i);
        this.M = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.b7));
        hashSet.add(Integer.valueOf(ord.a7));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        xod[] xodVarArr = this.f;
        oxa oxaVar = this.N;
        iva[] ivaVarArr = this.e;
        xj9[] xj9VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(qo6.M0(2131746168, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 6));
        this.r = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new qi6(context);
        ?? lgaVar = new lga(context, this.c, this.resourceProvider, true);
        this.b = lgaVar;
        lgaVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        an.z3(this.b, ord.v0(null, ord.m8, false));
        int i2 = -1;
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final df9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                df9 df9Var = this.b;
                switch (b) {
                    case 0:
                        df9Var.i0(ye9.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        ye9 ye9Var = df9Var.x;
                        if (ye9Var != null) {
                            int i3 = ye9Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = df9Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = df9Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = df9Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = df9Var.x.d;
                                        } else if (i4 == 3) {
                                            str = df9Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = df9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                df9Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                df9Var.a[i4].setText(str);
                                            }
                                        } else {
                                            df9Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    df9Var.i0(i3, true, new xr7(df9Var, i3, (byte) 14));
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
            int f2 = ye9.f(i3);
            xj9 xj9Var = new xj9(context, null);
            xj9VarArr[i3] = xj9Var;
            qsd.R(xj9Var, ord.L0(true), qsd.M(ord.X5), qsd.M(ord.c6), null);
            xj9VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                xj9 xj9Var2 = xj9VarArr[i3];
                String M0 = qo6.M0(2131743231, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                xj9Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                xj9 xj9Var3 = xj9VarArr[i3];
                String M02 = qo6.M0(2131743228, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xj9Var3.c(M02, z2, true);
            } else {
                xj9 xj9Var4 = xj9VarArr[i3];
                String M03 = qo6.M0(2131743222, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                xj9Var4.c(M03, z, false);
            }
            this.c.addView(xj9VarArr[i3], tzg.o(-1, 50));
            xj9VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        iva ivaVar = new iva(context, (de9) null);
        ivaVarArr[0] = ivaVar;
        this.c.addView(ivaVar, tzg.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(an.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, tzg.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, tzg.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            qsd.A(this.a[i4], ord.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = ord.A6;
            qsd.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            qsd.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(an.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (qo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            qsd.z(this.a[i4], ord.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            qsd.F(this.a[i4], ord.e6, ord.f6, ord.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new cf9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new cf9(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new cf9(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(qo6.M0(2131743233, null));
                                this.a[i4].setText(oxaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(qo6.M0(2131743236, null));
                            this.a[i4].setText(oxaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(qo6.M0(2131743223, null));
                        this.a[i4].setText(oxaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(qo6.M0(2131743235, null));
                    this.a[i4].setText(Integer.toString(oxaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(qo6.M0(2131743240, null));
                this.a[i4].setText(oxaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, tzg.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new t6(this, (byte) 21));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            xod xodVar = new xod(context);
            xodVarArr[i7] = xodVar;
            if (i7 == 0) {
                xodVar.setText(qo6.M0(2131743237, null));
            } else {
                xodVar.setText(qo6.M0(2131743226, null) + "\n\n" + qo6.M0(2131743225, null));
                xodVarArr[i7].setVisibility(8);
            }
            this.c.addView(xodVarArr[i7], tzg.o(-1, -2));
        }
        fqd fqdVar = new fqd(this.fragmentView.getContext());
        this.n = fqdVar;
        e4a L0 = ord.L0(true);
        int i8 = ord.X5;
        msd M = qsd.M(i8);
        int i9 = ord.c6;
        msd M2 = qsd.M(i9);
        fqdVar.setBackground(L0);
        qsd.j(fqdVar, L0, M, M2, null);
        this.n.b(qo6.M0(2131746999, null), false);
        TextView textView = this.n.getTextView();
        int i10 = ord.k6;
        qsd.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final df9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                df9 df9Var = this.b;
                switch (b) {
                    case 0:
                        df9Var.i0(ye9.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        ye9 ye9Var = df9Var.x;
                        if (ye9Var != null) {
                            int i32 = ye9Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = df9Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = df9Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = df9Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = df9Var.x.d;
                                        } else if (i42 == 3) {
                                            str = df9Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = df9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                df9Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                df9Var.a[i42].setText(str);
                                            }
                                        } else {
                                            df9Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    df9Var.i0(i32, true, new xr7(df9Var, i32, (byte) 14));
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
        this.c.addView(this.n, 0, tzg.o(-1, -2));
        this.n.setVisibility(8);
        iva ivaVar2 = new iva(this.fragmentView.getContext(), (de9) null);
        ivaVarArr[2] = ivaVar2;
        this.c.addView(ivaVar2, 1, tzg.o(-1, -2));
        ivaVarArr[2].setVisibility(8);
        fqd fqdVar2 = new fqd(context);
        this.h = fqdVar2;
        e4a L02 = ord.L0(true);
        msd M3 = qsd.M(i8);
        msd M4 = qsd.M(i9);
        fqdVar2.setBackground(L02);
        qsd.j(fqdVar2, L02, M3, M4, null);
        this.h.b(qo6.M0(2131745015, null), false);
        qsd.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, tzg.o(-1, -2));
        this.h.setOnClickListener(new n69(this, context, (byte) 3));
        iva ivaVar3 = new iva(context, (de9) null);
        ivaVarArr[1] = ivaVar3;
        this.c.addView(ivaVar3, tzg.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        h0(false);
        this.w = 0;
        i0(oxaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        k0();
        return this.fragmentView;
    }

    @Override
    public final lga getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        arrayList.add(new ssd(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new ssd(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.B6));
                arrayList.add(new ssd(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.F6));
                i2++;
            }
        } else {
            arrayList.add(new ssd((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
            arrayList.add(new ssd((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.B6));
        }
        arrayList.add(new ssd((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        int i3 = 0;
        while (true) {
            iva[] ivaVarArr = this.e;
            if (i3 >= ivaVarArr.length) {
                break;
            }
            iva ivaVar = ivaVarArr[i3];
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
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(x5f.l(editTextBoldCursor.getText().toString())) || x5f.f(this.a[4].getText().toString()) == null)) {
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
                    this.K.addUpdateListener(new d79(this, (byte) 6));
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
                        i = ord.k6;
                    } else {
                        i = ord.t6;
                    }
                    qsd.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.J = z2;
            }
        }
    }

    public final void i0(int i, boolean z, xr7 xr7Var) {
        boolean z2;
        boolean z3;
        xj9[] xj9VarArr = this.s;
        xod[] xodVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) d93.f).setDuration(250L);
                if (xr7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(xr7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                xodVarArr[0].setVisibility(0);
                xodVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                xodVarArr[0].setVisibility(8);
                xodVarArr[1].setVisibility(0);
                xodVarArr[1].setText(qo6.M0(2131743226, null) + "\n\n" + qo6.M0(2131743225, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                xodVarArr[0].setVisibility(8);
                xodVarArr[1].setVisibility(0);
                xodVarArr[1].setText(qo6.M0(2131743221, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            xj9 xj9Var = xj9VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            xj9Var.a(z2, z);
            xj9 xj9Var2 = xj9VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            xj9Var2.a(z3, z);
            xj9 xj9Var3 = xj9VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            xj9Var3.a(z4, z);
            h0(z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context, String str) {
        zf9 zf9Var = new zf9(context, qo6.M0(2131745004, null), str, qo6.M0(2131746068, null), true);
        zf9Var.p1.setImageBitmap(k0c.e(an.M(60.0f), an.M(60.0f), an.z2(null, 2131624188)));
        showDialog(zf9Var);
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df9.k0():void");
    }

    public final void l0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = ord.v0(null, ord.m8, false)) != this.Q) {
                this.Q = v0;
                an.z3(this.b, v0);
            }
            if (this.a != null) {
                ord.t0(ord.B6);
                ord.t0(ord.A6);
                ord.t0(ord.F6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            qsd.l(editTextBoldCursor, 34, ord.B6, null);
                            qsd.v(this.a[i], ord.A6, null);
                            qsd.z(this.a[i], ord.F6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
        an.a3(getParentActivity(), this.classGuid);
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
                    i = ord.k6;
                } else {
                    i = ord.t6;
                }
                qsd.X(textView, i, null);
            }
            l0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            an.J3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
