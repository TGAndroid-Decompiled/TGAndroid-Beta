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
public final class e29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public rja K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public c29 b;
    public s86 c;
    public LinearLayout d;
    public lha[] e;
    public iqb[] f;
    public qrb h;
    public qrb n;
    public kqa r;
    public v69[] s;
    public int w;
    public y19 x;
    public String y;

    public e29() {
        super(null);
        this.e = new lha[3];
        this.f = new iqb[2];
        this.s = new v69[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new z19(this, (byte) 0);
        this.K = new rja(y19.i);
        this.J = true;
    }

    public final void Y(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(e4d.l(editTextBoldCursor.getText().toString())) || e4d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new ss7(this, (byte) 26));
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
                        i = zsb.q6;
                    } else {
                        i = zsb.z6;
                    }
                    xtb.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void Z(int i, boolean z, yh7 yh7Var) {
        boolean z2;
        boolean z3;
        v69[] v69VarArr = this.s;
        iqb[] iqbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) q53.f).setDuration(250L);
                if (yh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(yh7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                iqbVarArr[0].setVisibility(0);
                iqbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                iqbVarArr[0].setVisibility(8);
                iqbVarArr[1].setVisibility(0);
                iqbVarArr[1].setText(ue6.M0(2131743424, null) + "\n\n" + ue6.M0(2131743423, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                iqbVarArr[0].setVisibility(8);
                iqbVarArr[1].setVisibility(0);
                iqbVarArr[1].setText(ue6.M0(2131743419, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            v69 v69Var = v69VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            v69Var.a(z2, z);
            v69 v69Var2 = v69VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            v69Var2.a(z3, z);
            v69 v69Var3 = v69VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            v69Var3.a(z4, z);
            Y(z);
        }
    }

    public final void a0(Context context, String str) {
        z29 z29Var = new z29(context, ue6.M0(2131745168, null), str, ue6.M0(2131746223, null), true);
        z29Var.m1.setImageBitmap(glb.e(gl.M(60.0f), gl.M(60.0f), gl.w2(null, 2131624170)));
        showDialog(z29Var);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.J6));
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.h7));
        hashSet.add(Integer.valueOf(zsb.g7));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.b0():void");
    }

    public final void c0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = zsb.w0(null, zsb.s8, false)) != this.N) {
                this.N = w0;
                gl.v3(this.b, w0);
            }
            if (this.a != null) {
                zsb.u0(zsb.H6);
                zsb.u0(zsb.G6);
                zsb.u0(zsb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            xtb.l(editTextBoldCursor, 34, zsb.H6, null);
                            xtb.v(this.a[i], zsb.G6, null);
                            xtb.z(this.a[i], zsb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        iqb[] iqbVarArr = this.f;
        rja rjaVar = this.K;
        lha[] lhaVarArr = this.e;
        v69[] v69VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ue6.M0(2131746323, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ue6.M0(2131745666, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new s86(context);
        ?? e3aVar = new e3a(context, this.c, this.resourceProvider, true);
        this.b = e3aVar;
        e3aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        gl.v3(this.b, zsb.w0(null, zsb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, rxe.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final e29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                e29 e29Var = this.b;
                switch (b) {
                    case 0:
                        e29Var.Z(y19.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        y19 y19Var = e29Var.x;
                        if (y19Var != null) {
                            int i3 = y19Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = e29Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = e29Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = e29Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = e29Var.x.d;
                                        } else if (i4 == 3) {
                                            str = e29Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = e29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                e29Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                e29Var.a[i4].setText(str);
                                            }
                                        } else {
                                            e29Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    e29Var.Z(i3, true, new yh7(e29Var, i3, (byte) 10));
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
            int f2 = y19.f(i3);
            v69 v69Var = new v69(context, null);
            v69VarArr[i3] = v69Var;
            xtb.R(v69Var, zsb.L0(true), xtb.M(zsb.d6), xtb.M(zsb.i6), null);
            v69VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                v69 v69Var2 = v69VarArr[i3];
                String M0 = ue6.M0(2131743429, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v69Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                v69 v69Var3 = v69VarArr[i3];
                String M02 = ue6.M0(2131743426, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v69Var3.c(M02, z2, true);
            } else {
                v69 v69Var4 = v69VarArr[i3];
                String M03 = ue6.M0(2131743420, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                v69Var4.c(M03, z, false);
            }
            this.c.addView(v69VarArr[i3], rxe.o(-1, 50));
            v69VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        lha lhaVar = new lha(context, (jm9) null);
        lhaVarArr[0] = lhaVar;
        this.c.addView(lhaVar, rxe.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(gl.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, rxe.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, rxe.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            xtb.A(this.a[i6], zsb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = zsb.G6;
            xtb.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            xtb.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(gl.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (ue6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            xtb.z(this.a[i6], zsb.L6, null);
            this.a[i6].setTransformHintToHeader(true);
            xtb.F(this.a[i6], zsb.k6, zsb.l6, zsb.p7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new d29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new d29(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new d29(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(ue6.M0(2131743431, null));
                                this.a[i6].setText(rjaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(ue6.M0(2131743434, null));
                            this.a[i6].setText(rjaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(ue6.M0(2131743421, null));
                        this.a[i6].setText(rjaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(ue6.M0(2131743433, null));
                    this.a[i6].setText(Integer.toString(rjaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(ue6.M0(2131743438, null));
                this.a[i6].setText(rjaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, rxe.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new j(this, (byte) 19));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            iqb iqbVar = new iqb(context);
            iqbVarArr[i8] = iqbVar;
            if (i8 == 0) {
                iqbVar.setText(ue6.M0(2131743435, null));
            } else {
                iqbVar.setText(ue6.M0(2131743424, null) + "\n\n" + ue6.M0(2131743423, null));
                iqbVarArr[i8].setVisibility(8);
            }
            this.c.addView(iqbVarArr[i8], rxe.o(-1, -2));
        }
        qrb qrbVar = new qrb(this.fragmentView.getContext());
        this.n = qrbVar;
        rf0 L0 = zsb.L0(true);
        int i9 = zsb.d6;
        ttb M = xtb.M(i9);
        int i10 = zsb.i6;
        ttb M2 = xtb.M(i10);
        qrbVar.setBackground(L0);
        xtb.j(qrbVar, L0, M, M2, null);
        this.n.b(ue6.M0(2131747153, null), false);
        TextView textView = this.n.getTextView();
        int i11 = zsb.q6;
        xtb.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final e29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                e29 e29Var = this.b;
                switch (b) {
                    case 0:
                        e29Var.Z(y19.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        y19 y19Var = e29Var.x;
                        if (y19Var != null) {
                            int i32 = y19Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = e29Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = e29Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = e29Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = e29Var.x.d;
                                        } else if (i42 == 3) {
                                            str = e29Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = e29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                e29Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                e29Var.a[i42].setText(str);
                                            }
                                        } else {
                                            e29Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    e29Var.Z(i32, true, new yh7(e29Var, i32, (byte) 10));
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
        this.c.addView(this.n, 0, rxe.o(-1, -2));
        this.n.setVisibility(8);
        lha lhaVar2 = new lha(this.fragmentView.getContext(), (jm9) null);
        lhaVarArr[2] = lhaVar2;
        this.c.addView(lhaVar2, 1, rxe.o(-1, -2));
        lhaVarArr[2].setVisibility(8);
        qrb qrbVar2 = new qrb(context);
        this.h = qrbVar2;
        rf0 L02 = zsb.L0(true);
        ttb M3 = xtb.M(i9);
        ttb M4 = xtb.M(i10);
        qrbVar2.setBackground(L02);
        xtb.j(qrbVar2, L02, M3, M4, null);
        this.h.b(ue6.M0(2131745179, null), false);
        xtb.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, rxe.o(-1, -2));
        this.h.setOnClickListener(new b29(this, context, (byte) 0));
        lha lhaVar3 = new lha(context, (jm9) null);
        lhaVarArr[1] = lhaVar3;
        this.c.addView(lhaVar3, rxe.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Y(false);
        this.w = 0;
        Z(rjaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        b0();
        return this.fragmentView;
    }

    @Override
    public final e3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ztb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.s8));
        arrayList.add(new ztb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new ztb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.H6));
                arrayList.add(new ztb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.L6));
                i2++;
            }
        } else {
            arrayList.add(new ztb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.G6));
            arrayList.add(new ztb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.H6));
        }
        arrayList.add(new ztb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.d6));
        int i3 = 0;
        while (true) {
            lha[] lhaVarArr = this.e;
            if (i3 >= lhaVarArr.length) {
                break;
            }
            lha lhaVar = lhaVarArr[i3];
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
        gl.W2(getParentActivity(), this.classGuid);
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
                    i = zsb.q6;
                } else {
                    i = zsb.z6;
                }
                xtb.X(textView, i, null);
            }
            c0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            gl.F3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
