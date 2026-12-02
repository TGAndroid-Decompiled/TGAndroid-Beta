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
public final class i29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public vja K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public g29 b;
    public s86 c;
    public LinearLayout d;
    public pha[] e;
    public nqb[] f;
    public vrb h;
    public vrb n;
    public oqa r;
    public a79[] s;
    public int w;
    public c29 x;
    public String y;

    public i29() {
        super(null);
        this.e = new pha[3];
        this.f = new nqb[2];
        this.s = new a79[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new d29(this, (byte) 0);
        this.K = new vja(c29.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(j4d.l(editTextBoldCursor.getText().toString())) || j4d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new ws7(this, (byte) 26));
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
                        i = etb.q6;
                    } else {
                        i = etb.z6;
                    }
                    cub.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void a0(int i, boolean z, xh7 xh7Var) {
        boolean z2;
        boolean z3;
        a79[] a79VarArr = this.s;
        nqb[] nqbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) q53.f).setDuration(250L);
                if (xh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(xh7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                nqbVarArr[0].setVisibility(0);
                nqbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                nqbVarArr[0].setVisibility(8);
                nqbVarArr[1].setVisibility(0);
                nqbVarArr[1].setText(ue6.M0(2131743419, null) + "\n\n" + ue6.M0(2131743418, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                nqbVarArr[0].setVisibility(8);
                nqbVarArr[1].setVisibility(0);
                nqbVarArr[1].setText(ue6.M0(2131743414, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            a79 a79Var = a79VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            a79Var.a(z2, z);
            a79 a79Var2 = a79VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            a79Var2.a(z3, z);
            a79 a79Var3 = a79VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            a79Var3.a(z4, z);
            Z(z);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.J6));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.h7));
        hashSet.add(Integer.valueOf(etb.g7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    public final void b0(Context context, String str) {
        d39 d39Var = new d39(context, ue6.M0(2131745163, null), str, ue6.M0(2131746218, null), true);
        d39Var.m1.setImageBitmap(klb.e(gl.M(60.0f), gl.M(60.0f), gl.w2(null, 2131624170)));
        showDialog(d39Var);
    }

    public final void c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i29.c0():void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        nqb[] nqbVarArr = this.f;
        vja vjaVar = this.K;
        pha[] phaVarArr = this.e;
        a79[] a79VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ue6.M0(2131746318, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ue6.M0(2131745661, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new s86(context);
        ?? i3aVar = new i3a(context, this.c, this.resourceProvider, true);
        this.b = i3aVar;
        i3aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        gl.v3(this.b, etb.w0(null, etb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final i29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                i29 i29Var = this.b;
                switch (b) {
                    case 0:
                        i29Var.a0(c29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        c29 c29Var = i29Var.x;
                        if (c29Var != null) {
                            int i3 = c29Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = i29Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = i29Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = i29Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = i29Var.x.d;
                                        } else if (i4 == 3) {
                                            str = i29Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = i29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                i29Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                i29Var.a[i4].setText(str);
                                            }
                                        } else {
                                            i29Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    i29Var.a0(i3, true, new xh7(i29Var, i3, (byte) 10));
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
            int f2 = c29.f(i3);
            a79 a79Var = new a79(context, null);
            a79VarArr[i3] = a79Var;
            cub.R(a79Var, etb.L0(true), cub.M(etb.d6), cub.M(etb.i6), null);
            a79VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                a79 a79Var2 = a79VarArr[i3];
                String M0 = ue6.M0(2131743424, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a79Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                a79 a79Var3 = a79VarArr[i3];
                String M02 = ue6.M0(2131743421, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a79Var3.c(M02, z2, true);
            } else {
                a79 a79Var4 = a79VarArr[i3];
                String M03 = ue6.M0(2131743415, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                a79Var4.c(M03, z, false);
            }
            this.c.addView(a79VarArr[i3], vxe.o(-1, 50));
            a79VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        pha phaVar = new pha(context, (nm9) null);
        phaVarArr[0] = phaVar;
        this.c.addView(phaVar, vxe.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(gl.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, vxe.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, vxe.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            cub.A(this.a[i6], etb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = etb.G6;
            cub.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            cub.v(this.a[i6], i7, null);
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
            cub.z(this.a[i6], etb.L6, null);
            this.a[i6].setTransformHintToHeader(true);
            cub.F(this.a[i6], etb.k6, etb.l6, etb.p7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new h29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new h29(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new h29(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(ue6.M0(2131743426, null));
                                this.a[i6].setText(vjaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(ue6.M0(2131743429, null));
                            this.a[i6].setText(vjaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(ue6.M0(2131743416, null));
                        this.a[i6].setText(vjaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(ue6.M0(2131743428, null));
                    this.a[i6].setText(Integer.toString(vjaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(ue6.M0(2131743433, null));
                this.a[i6].setText(vjaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, vxe.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new j(this, (byte) 19));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            nqb nqbVar = new nqb(context);
            nqbVarArr[i8] = nqbVar;
            if (i8 == 0) {
                nqbVar.setText(ue6.M0(2131743430, null));
            } else {
                nqbVar.setText(ue6.M0(2131743419, null) + "\n\n" + ue6.M0(2131743418, null));
                nqbVarArr[i8].setVisibility(8);
            }
            this.c.addView(nqbVarArr[i8], vxe.o(-1, -2));
        }
        vrb vrbVar = new vrb(this.fragmentView.getContext());
        this.n = vrbVar;
        rf0 L0 = etb.L0(true);
        int i9 = etb.d6;
        ytb M = cub.M(i9);
        int i10 = etb.i6;
        ytb M2 = cub.M(i10);
        vrbVar.setBackground(L0);
        cub.j(vrbVar, L0, M, M2, null);
        this.n.b(ue6.M0(2131747148, null), false);
        TextView textView = this.n.getTextView();
        int i11 = etb.q6;
        cub.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final i29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                i29 i29Var = this.b;
                switch (b) {
                    case 0:
                        i29Var.a0(c29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        c29 c29Var = i29Var.x;
                        if (c29Var != null) {
                            int i32 = c29Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = i29Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = i29Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = i29Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = i29Var.x.d;
                                        } else if (i42 == 3) {
                                            str = i29Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = i29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                i29Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                i29Var.a[i42].setText(str);
                                            }
                                        } else {
                                            i29Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    i29Var.a0(i32, true, new xh7(i29Var, i32, (byte) 10));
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
        this.c.addView(this.n, 0, vxe.o(-1, -2));
        this.n.setVisibility(8);
        pha phaVar2 = new pha(this.fragmentView.getContext(), (nm9) null);
        phaVarArr[2] = phaVar2;
        this.c.addView(phaVar2, 1, vxe.o(-1, -2));
        phaVarArr[2].setVisibility(8);
        vrb vrbVar2 = new vrb(context);
        this.h = vrbVar2;
        rf0 L02 = etb.L0(true);
        ytb M3 = cub.M(i9);
        ytb M4 = cub.M(i10);
        vrbVar2.setBackground(L02);
        cub.j(vrbVar2, L02, M3, M4, null);
        this.h.b(ue6.M0(2131745174, null), false);
        cub.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, vxe.o(-1, -2));
        this.h.setOnClickListener(new f29(this, context, (byte) 0));
        pha phaVar3 = new pha(context, (nm9) null);
        phaVarArr[1] = phaVar3;
        this.c.addView(phaVar3, vxe.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(vjaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = etb.w0(null, etb.s8, false)) != this.N) {
                this.N = w0;
                gl.v3(this.b, w0);
            }
            if (this.a != null) {
                etb.u0(etb.H6);
                etb.u0(etb.G6);
                etb.u0(etb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            cub.l(editTextBoldCursor, 34, etb.H6, null);
                            cub.v(this.a[i], etb.G6, null);
                            cub.z(this.a[i], etb.L6, null);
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
    public final i3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
        arrayList.add(new eub(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new eub(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.H6));
                arrayList.add(new eub(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.L6));
                i2++;
            }
        } else {
            arrayList.add(new eub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G6));
            arrayList.add(new eub((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.H6));
        }
        arrayList.add(new eub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        int i3 = 0;
        while (true) {
            pha[] phaVarArr = this.e;
            if (i3 >= phaVarArr.length) {
                break;
            }
            pha phaVar = phaVarArr[i3];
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
                    i = etb.q6;
                } else {
                    i = etb.z6;
                }
                cub.X(textView, i, null);
            }
            d0();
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
