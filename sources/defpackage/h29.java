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
public final class h29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public uja K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public f29 b;
    public t86 c;
    public LinearLayout d;
    public oha[] e;
    public lqb[] f;
    public trb h;
    public trb n;
    public nqa r;
    public y69[] s;
    public int w;
    public b29 x;
    public String y;

    public h29() {
        super(null);
        this.e = new oha[3];
        this.f = new lqb[2];
        this.s = new y69[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new c29(this, (byte) 0);
        this.K = new uja(b29.i);
        this.J = true;
    }

    public final void Y(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(h4d.l(editTextBoldCursor.getText().toString())) || h4d.f(this.a[4].getText().toString()) == null)) {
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
                    this.H.addUpdateListener(new vs7(this, (byte) 26));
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
                        i = ctb.q6;
                    } else {
                        i = ctb.z6;
                    }
                    aub.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void Z(int i, boolean z, zh7 zh7Var) {
        boolean z2;
        boolean z3;
        y69[] y69VarArr = this.s;
        lqb[] lqbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) q53.f).setDuration(250L);
                if (zh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(zh7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                lqbVarArr[0].setVisibility(0);
                lqbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                lqbVarArr[0].setVisibility(8);
                lqbVarArr[1].setVisibility(0);
                lqbVarArr[1].setText(ve6.M0(2131743424, null) + "\n\n" + ve6.M0(2131743423, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                lqbVarArr[0].setVisibility(8);
                lqbVarArr[1].setVisibility(0);
                lqbVarArr[1].setText(ve6.M0(2131743419, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            y69 y69Var = y69VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            y69Var.a(z2, z);
            y69 y69Var2 = y69VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            y69Var2.a(z3, z);
            y69 y69Var3 = y69VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            y69Var3.a(z4, z);
            Y(z);
        }
    }

    public final void a0(Context context, String str) {
        c39 c39Var = new c39(context, ve6.M0(2131745168, null), str, ve6.M0(2131746223, null), true);
        c39Var.m1.setImageBitmap(jlb.e(gl.M(60.0f), gl.M(60.0f), gl.w2(null, 2131624170)));
        showDialog(c39Var);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.h7));
        hashSet.add(Integer.valueOf(ctb.g7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h29.b0():void");
    }

    public final void c0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = ctb.w0(null, ctb.s8, false)) != this.N) {
                this.N = w0;
                gl.v3(this.b, w0);
            }
            if (this.a != null) {
                ctb.u0(ctb.H6);
                ctb.u0(ctb.G6);
                ctb.u0(ctb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            aub.l(editTextBoldCursor, 34, ctb.H6, null);
                            aub.v(this.a[i], ctb.G6, null);
                            aub.z(this.a[i], ctb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        lqb[] lqbVarArr = this.f;
        uja ujaVar = this.K;
        oha[] ohaVarArr = this.e;
        y69[] y69VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ve6.M0(2131746323, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new t86(context);
        ?? h3aVar = new h3a(context, this.c, this.resourceProvider, true);
        this.b = h3aVar;
        h3aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        gl.v3(this.b, ctb.w0(null, ctb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, uxe.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final h29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                h29 h29Var = this.b;
                switch (b) {
                    case 0:
                        h29Var.Z(b29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        b29 b29Var = h29Var.x;
                        if (b29Var != null) {
                            int i3 = b29Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = h29Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = h29Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = h29Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = h29Var.x.d;
                                        } else if (i4 == 3) {
                                            str = h29Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = h29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                h29Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                h29Var.a[i4].setText(str);
                                            }
                                        } else {
                                            h29Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    h29Var.Z(i3, true, new zh7(h29Var, i3, (byte) 10));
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
            int f2 = b29.f(i3);
            y69 y69Var = new y69(context, null);
            y69VarArr[i3] = y69Var;
            aub.R(y69Var, ctb.L0(true), aub.M(ctb.d6), aub.M(ctb.i6), null);
            y69VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                y69 y69Var2 = y69VarArr[i3];
                String M0 = ve6.M0(2131743429, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                y69Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                y69 y69Var3 = y69VarArr[i3];
                String M02 = ve6.M0(2131743426, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y69Var3.c(M02, z2, true);
            } else {
                y69 y69Var4 = y69VarArr[i3];
                String M03 = ve6.M0(2131743420, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                y69Var4.c(M03, z, false);
            }
            this.c.addView(y69VarArr[i3], uxe.o(-1, 50));
            y69VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        oha ohaVar = new oha(context, (mm9) null);
        ohaVarArr[0] = ohaVar;
        this.c.addView(ohaVar, uxe.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(gl.M(1.0f));
        this.d.setOutlineProvider(null);
        int i4 = -1;
        this.c.addView(this.d, uxe.o(-1, -2));
        int i5 = 5;
        this.a = new EditTextBoldCursor[5];
        int i6 = 0;
        while (i6 < i5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, uxe.o(i4, 64));
            this.a[i6] = new EditTextBoldCursor(context);
            this.a[i6].setTag(Integer.valueOf(i6));
            this.a[i6].setTextSize(1, 16.0f);
            aub.A(this.a[i6], ctb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i6];
            int i7 = ctb.G6;
            aub.X(editTextBoldCursor, i7, null);
            this.a[i6].setBackground(null);
            aub.v(this.a[i6], i7, null);
            this.a[i6].setCursorSize(gl.M(20.0f));
            this.a[i6].setCursorWidth(1.5f);
            this.a[i6].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i6];
            if (ve6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            aub.z(this.a[i6], ctb.L6, null);
            this.a[i6].setTransformHintToHeader(true);
            aub.F(this.a[i6], ctb.k6, ctb.l6, ctb.p7, null);
            if (i6 == 0) {
                this.a[i6].setInputType(524305);
                this.a[i6].addTextChangedListener(new g29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i6 == 1) {
                    editTextBoldCursorArr[i6].setInputType(2);
                    this.a[i6].addTextChangedListener(new g29(this, (byte) 1));
                } else if (i6 == 3) {
                    editTextBoldCursorArr[i6].setInputType(129);
                    this.a[i6].setTypeface(Typeface.DEFAULT);
                    this.a[i6].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i6].setInputType(524289);
                }
            }
            if (i6 == 4) {
                this.a[i6].addTextChangedListener(new g29(this, (byte) 2));
            }
            this.a[i6].setImeOptions(268435461);
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                this.a[i6].setHintText(ve6.M0(2131743431, null));
                                this.a[i6].setText(ujaVar.a.f);
                            }
                        } else {
                            this.a[i6].setHintText(ve6.M0(2131743434, null));
                            this.a[i6].setText(ujaVar.a.e);
                        }
                    } else {
                        this.a[i6].setHintText(ve6.M0(2131743421, null));
                        this.a[i6].setText(ujaVar.a.d);
                    }
                } else {
                    this.a[i6].setHintText(ve6.M0(2131743433, null));
                    this.a[i6].setText(Integer.toString(ujaVar.a.c));
                }
            } else {
                this.a[i6].setHintText(ve6.M0(2131743438, null));
                this.a[i6].setText(ujaVar.a.b);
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
            frameLayout2.addView(editTextBoldCursor4, uxe.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i6].setOnEditorActionListener(new j(this, (byte) 19));
            i6++;
            i5 = 5;
            i4 = -1;
        }
        for (int i8 = 0; i8 < 2; i8++) {
            lqb lqbVar = new lqb(context);
            lqbVarArr[i8] = lqbVar;
            if (i8 == 0) {
                lqbVar.setText(ve6.M0(2131743435, null));
            } else {
                lqbVar.setText(ve6.M0(2131743424, null) + "\n\n" + ve6.M0(2131743423, null));
                lqbVarArr[i8].setVisibility(8);
            }
            this.c.addView(lqbVarArr[i8], uxe.o(-1, -2));
        }
        trb trbVar = new trb(this.fragmentView.getContext());
        this.n = trbVar;
        rf0 L0 = ctb.L0(true);
        int i9 = ctb.d6;
        wtb M = aub.M(i9);
        int i10 = ctb.i6;
        wtb M2 = aub.M(i10);
        trbVar.setBackground(L0);
        aub.j(trbVar, L0, M, M2, null);
        this.n.b(ve6.M0(2131747153, null), false);
        TextView textView = this.n.getTextView();
        int i11 = ctb.q6;
        aub.X(textView, i11, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final h29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                h29 h29Var = this.b;
                switch (b) {
                    case 0:
                        h29Var.Z(b29.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        b29 b29Var = h29Var.x;
                        if (b29Var != null) {
                            int i32 = b29Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = h29Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = h29Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = h29Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = h29Var.x.d;
                                        } else if (i42 == 3) {
                                            str = h29Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = h29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                h29Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                h29Var.a[i42].setText(str);
                                            }
                                        } else {
                                            h29Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    h29Var.Z(i32, true, new zh7(h29Var, i32, (byte) 10));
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
        this.c.addView(this.n, 0, uxe.o(-1, -2));
        this.n.setVisibility(8);
        oha ohaVar2 = new oha(this.fragmentView.getContext(), (mm9) null);
        ohaVarArr[2] = ohaVar2;
        this.c.addView(ohaVar2, 1, uxe.o(-1, -2));
        ohaVarArr[2].setVisibility(8);
        trb trbVar2 = new trb(context);
        this.h = trbVar2;
        rf0 L02 = ctb.L0(true);
        wtb M3 = aub.M(i9);
        wtb M4 = aub.M(i10);
        trbVar2.setBackground(L02);
        aub.j(trbVar2, L02, M3, M4, null);
        this.h.b(ve6.M0(2131745179, null), false);
        aub.X(this.h.getTextView(), i11, null);
        this.c.addView(this.h, uxe.o(-1, -2));
        this.h.setOnClickListener(new e29(this, context, (byte) 0));
        oha ohaVar3 = new oha(context, (mm9) null);
        ohaVarArr[1] = ohaVar3;
        this.c.addView(ohaVar3, uxe.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Y(false);
        this.w = 0;
        Z(ujaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        b0();
        return this.fragmentView;
    }

    @Override
    public final h3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.s8));
        arrayList.add(new cub(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new cub(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.H6));
                arrayList.add(new cub(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.L6));
                i2++;
            }
        } else {
            arrayList.add(new cub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G6));
            arrayList.add(new cub((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.H6));
        }
        arrayList.add(new cub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        int i3 = 0;
        while (true) {
            oha[] ohaVarArr = this.e;
            if (i3 >= ohaVarArr.length) {
                break;
            }
            oha ohaVar = ohaVarArr[i3];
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
                    i = ctb.q6;
                } else {
                    i = ctb.z6;
                }
                aub.X(textView, i, null);
            }
            c0();
        } catch (Exception e) {
            ae4.g(e, true);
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
