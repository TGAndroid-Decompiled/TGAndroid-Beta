package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.k;
import org.telegram.ui.l;
public abstract class j6g extends FrameLayout {
    public ValueAnimator A0;
    public float B0;
    public long C0;
    public final d6g D0;
    public boolean E0;
    public int H;
    public final TextPaint I;
    public int J;
    public float K;
    public final t1 L;
    public final t1 M;
    public final ImageView N;
    public final rq9 O;
    public final ImageView P;
    public final ze0 Q;
    public final rq9 R;
    public final ImageView S;
    public final h6g T;
    public final rq9 U;
    public final ImageView V;
    public final rq9 W;
    public final RectF a;
    public boolean a0;
    public final gh0[] b;
    public float b0;
    public float c;
    public final yc c0;
    public final float[] d;
    public boolean d0;
    public final boolean[] e;
    public float e0;
    public final Paint[] f;
    public final yc f0;
    public int g0;
    public final Paint[] h;
    public final b86 h0;
    public boolean i0;
    public yjf j0;
    public int k0;
    public int l0;
    public int m0;
    public final Paint[] n;
    public int n0;
    public ValueAnimator o0;
    public int p0;
    public int q0;
    public final Paint r;
    public int r0;
    public final Paint s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public final oh2 v0;
    public final Paint w;
    public boolean w0;
    public int x;
    public ValueAnimator x0;
    public int y;
    public boolean y0;
    public x0 z0;

    public j6g(Activity activity) {
        super(activity);
        this.a = new RectF();
        this.b = new gh0[2];
        this.c = 0.0f;
        this.d = new float[2];
        this.e = new boolean[3];
        this.f = new Paint[2];
        this.h = new Paint[2];
        this.n = new Paint[2];
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.w = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.J = pm.M(56.0f);
        this.K = 1.0f;
        this.b0 = 0.0f;
        this.e0 = 0.0f;
        this.k0 = -1;
        this.v0 = new oh2((byte) 20);
        final gv gvVar = (gv) this;
        this.D0 = new d6g(gvVar, (byte) 1);
        this.E0 = false;
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(18.33f));
        for (int i = 0; i < 2; i++) {
            this.f[i] = new Paint(1);
            this.h[i] = new Paint(1);
            this.n[i] = new Paint(1);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        addView(frameLayout, g2i.e(-1, 56, 87));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        addView(frameLayout2, g2i.e(-1, 56, 87));
        t1 t1Var = new t1((byte) 15, activity, false);
        this.L = t1Var;
        t1Var.setOrientation(0);
        addView(t1Var, g2i.e(-2, 56, 83));
        ImageView imageView = new ImageView(activity);
        this.P = imageView;
        imageView.setContentDescription(rf6.M0(2131754874, null));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ze0 ze0Var = new ze0(false);
        this.Q = ze0Var;
        ze0Var.k = 200.0f;
        ze0Var.c(false, 1.0f);
        imageView.setImageDrawable(ze0Var);
        rq9 d0 = ave.d0(1090519039, 1, -1);
        this.R = d0;
        imageView.setBackground(d0);
        t1Var.addView(imageView, g2i.o(54, 56));
        t1 t1Var2 = new t1((byte) 16, activity, false);
        this.M = t1Var2;
        t1Var2.setOrientation(0);
        addView(t1Var2, g2i.e(-2, 56, 85));
        ImageView imageView2 = new ImageView(activity);
        this.S = imageView2;
        imageView2.setScaleType(scaleType);
        h6g h6gVar = new h6g(gvVar);
        this.T = h6gVar;
        imageView2.setImageDrawable(h6gVar);
        h6gVar.a();
        rq9 d02 = ave.d0(1090519039, 1, -1);
        this.U = d02;
        imageView2.setBackground(d02);
        t1Var2.addView(imageView2, g2i.o(54, 56));
        ImageView imageView3 = new ImageView(activity);
        this.V = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231253);
        imageView3.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN));
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z;
                float f;
                View childAt;
                byte b = r2;
                gv gvVar2 = gvVar;
                switch (b) {
                    case 0:
                        if (gvVar2.getParent() instanceof ViewGroup) {
                            u12 u12Var = new u12(gvVar2, (byte) 13);
                            wx5 I = wx5.I((ViewGroup) gvVar2.getParent(), null, gvVar2.V);
                            I.s = (short) 0;
                            I.V(gvVar2.q0, gvVar2.r0);
                            I.d0(0.0f, -pm.M(52.0f));
                            I.j0 = 200;
                            int s = ave.s(gvVar2.p0, ave.q1(0.1f, gvVar2.q0));
                            I.E0 = Integer.valueOf(s);
                            for (int i2 = 0; i2 < I.H.getChildCount(); i2++) {
                                if (i2 == I.H.getChildCount() - 1) {
                                    childAt = I.K;
                                } else {
                                    childAt = I.H.getChildAt(i2);
                                }
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
                                        if (childAt2 instanceof c8) {
                                            ((c8) childAt2).setSelectorColor(s);
                                        }
                                    }
                                } else if (childAt instanceof c8) {
                                    ((c8) childAt).setSelectorColor(s);
                                }
                            }
                            if (pm.B(gvVar2.p0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = gvVar2.k0;
                            if (i4 == 0) {
                                I.b(2131232280, rf6.M0(2131747328, null), (Runnable) u12Var.a(3), false);
                                I.b(2131232369, rf6.M0(2131745365, null), (Runnable) u12Var.a(1), false);
                                I.l(2131232378, rf6.M0(2131744982, null), (Runnable) u12Var.a(2), !gvVar2.u0);
                                I.b(2131232376, rf6.M0(2131745018, null), (Runnable) u12Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!gvVar2.t0) {
                                    I.b(2131232280, rf6.M0(2131747328, null), (Runnable) u12Var.a(3), false);
                                    I.k();
                                }
                                if (gvVar2.s0) {
                                    I.b(2131232073, rf6.M0(2131742230, null), (Runnable) u12Var.a(9), false);
                                }
                                v6g instantViewLoader = gvVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    I.b(2131231847, rf6.M0(2131747320, null), (Runnable) u12Var.a(10), false);
                                    c8 B = I.B();
                                    if (instantViewLoader.b() != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    B.setEnabled(z);
                                    if (B.isEnabled()) {
                                        f = 1.0f;
                                    } else {
                                        f = 0.5f;
                                    }
                                    B.setAlpha(f);
                                    d5g d5gVar = new d5g(B, instantViewLoader, (byte) 5);
                                    instantViewLoader.m.add(d5gVar);
                                    I.p = new d5g(instantViewLoader, d5gVar, (byte) 8);
                                }
                                I.b(2131232356, rf6.M0(2131745871, null), (Runnable) u12Var.a(5), false);
                                I.b(2131232369, rf6.M0(2131745365, null), (Runnable) u12Var.a(1), false);
                                I.b(2131232366, rf6.M0(2131742251, null), (Runnable) u12Var.a(6), false);
                                I.b(2131232378, rf6.M0(2131744982, null), (Runnable) u12Var.a(2), false);
                                I.k();
                                if (!p4h.a(null).isEmpty()) {
                                    I.b(2131231932, rf6.M0(2131742229, null), (Runnable) u12Var.a(8), false);
                                }
                                I.b(2131231782, rf6.M0(2131742248, null), (Runnable) u12Var.a(7), false);
                                I.b(2131232376, rf6.M0(2131745018, null), (Runnable) u12Var.a(4), false);
                            }
                            I.p = new doa(gvVar2, (byte) 25);
                            I.c0();
                            return;
                        }
                        return;
                    default:
                        gvVar2.c0.setText("");
                        return;
                }
            }
        });
        rq9 d03 = ave.d0(1090519039, 1, -1);
        this.W = d03;
        imageView3.setBackground(d03);
        imageView3.setContentDescription(rf6.M0(2131754834, "AccDescrMoreOptions"));
        t1Var2.addView(imageView3, g2i.o(54, 56));
        yc ycVar = new yc(activity, (byte) 9);
        this.c0 = ycVar;
        ycVar.setVisibility(8);
        ycVar.setAlpha(0.0f);
        ycVar.setTextSize(1, 18.0f);
        ycVar.setSingleLine(true);
        ycVar.setHint(rf6.M0(2131745365, null));
        ycVar.setBackgroundResource(0);
        ycVar.setCursorWidth(1.5f);
        ycVar.setGravity(112);
        ycVar.setClipToPadding(true);
        ycVar.setPadding(pm.M(58.0f), 0, pm.M(112.0f), 0);
        ycVar.setTranslationY(-pm.M(0.66f));
        ycVar.setInputType(ycVar.getInputType() | 524288);
        ycVar.setImeOptions(33554435);
        ycVar.setTextIsSelectable(false);
        ycVar.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b = r2;
                gv gvVar2 = gvVar;
                switch (b) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            pm.x1(gvVar2.c0);
                        }
                        return false;
                    default:
                        if (i2 == 2) {
                            x0 x0Var = gvVar2.z0;
                            if (x0Var != null) {
                                x0Var.a(gvVar2.f0.getText().toString());
                            }
                            gvVar2.k(false);
                        }
                        return false;
                }
            }
        });
        ycVar.addTextChangedListener(new yhb(gvVar, (byte) 14));
        frameLayout.addView(ycVar, g2i.e(-1, -1, 119));
        yc ycVar2 = new yc(activity, (byte) 10);
        this.f0 = ycVar2;
        ycVar2.setVisibility(8);
        ycVar2.setAlpha(0.0f);
        ycVar2.setTextSize(1, 15.66f);
        ycVar2.setSingleLine(true);
        this.g0 = oia.k0;
        ycVar2.setHint(rf6.a0(null, null, 2131754344, c0a.a().a));
        ycVar2.setBackgroundResource(0);
        ycVar2.setCursorWidth(1.5f);
        ycVar2.setGravity(112);
        ycVar2.setInputType(ycVar2.getInputType() | 524288);
        ycVar2.setImeOptions(33554434);
        ycVar2.setTextIsSelectable(false);
        ycVar2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b = r2;
                gv gvVar2 = gvVar;
                switch (b) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            pm.x1(gvVar2.c0);
                        }
                        return false;
                    default:
                        if (i2 == 2) {
                            x0 x0Var = gvVar2.z0;
                            if (x0Var != null) {
                                x0Var.a(gvVar2.f0.getText().toString());
                            }
                            gvVar2.k(false);
                        }
                        return false;
                }
            }
        });
        frameLayout2.addView(ycVar2, g2i.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView4 = new ImageView(activity);
        this.N = imageView4;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231278);
        rq9 d04 = ave.d0(1090519039, 1, -1);
        this.O = d04;
        imageView4.setBackground(d04);
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z;
                float f;
                View childAt;
                byte b = r2;
                gv gvVar2 = gvVar;
                switch (b) {
                    case 0:
                        if (gvVar2.getParent() instanceof ViewGroup) {
                            u12 u12Var = new u12(gvVar2, (byte) 13);
                            wx5 I = wx5.I((ViewGroup) gvVar2.getParent(), null, gvVar2.V);
                            I.s = (short) 0;
                            I.V(gvVar2.q0, gvVar2.r0);
                            I.d0(0.0f, -pm.M(52.0f));
                            I.j0 = 200;
                            int s = ave.s(gvVar2.p0, ave.q1(0.1f, gvVar2.q0));
                            I.E0 = Integer.valueOf(s);
                            for (int i2 = 0; i2 < I.H.getChildCount(); i2++) {
                                if (i2 == I.H.getChildCount() - 1) {
                                    childAt = I.K;
                                } else {
                                    childAt = I.H.getChildAt(i2);
                                }
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
                                        if (childAt2 instanceof c8) {
                                            ((c8) childAt2).setSelectorColor(s);
                                        }
                                    }
                                } else if (childAt instanceof c8) {
                                    ((c8) childAt).setSelectorColor(s);
                                }
                            }
                            if (pm.B(gvVar2.p0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = gvVar2.k0;
                            if (i4 == 0) {
                                I.b(2131232280, rf6.M0(2131747328, null), (Runnable) u12Var.a(3), false);
                                I.b(2131232369, rf6.M0(2131745365, null), (Runnable) u12Var.a(1), false);
                                I.l(2131232378, rf6.M0(2131744982, null), (Runnable) u12Var.a(2), !gvVar2.u0);
                                I.b(2131232376, rf6.M0(2131745018, null), (Runnable) u12Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!gvVar2.t0) {
                                    I.b(2131232280, rf6.M0(2131747328, null), (Runnable) u12Var.a(3), false);
                                    I.k();
                                }
                                if (gvVar2.s0) {
                                    I.b(2131232073, rf6.M0(2131742230, null), (Runnable) u12Var.a(9), false);
                                }
                                v6g instantViewLoader = gvVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    I.b(2131231847, rf6.M0(2131747320, null), (Runnable) u12Var.a(10), false);
                                    c8 B = I.B();
                                    if (instantViewLoader.b() != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    B.setEnabled(z);
                                    if (B.isEnabled()) {
                                        f = 1.0f;
                                    } else {
                                        f = 0.5f;
                                    }
                                    B.setAlpha(f);
                                    d5g d5gVar = new d5g(B, instantViewLoader, (byte) 5);
                                    instantViewLoader.m.add(d5gVar);
                                    I.p = new d5g(instantViewLoader, d5gVar, (byte) 8);
                                }
                                I.b(2131232356, rf6.M0(2131745871, null), (Runnable) u12Var.a(5), false);
                                I.b(2131232369, rf6.M0(2131745365, null), (Runnable) u12Var.a(1), false);
                                I.b(2131232366, rf6.M0(2131742251, null), (Runnable) u12Var.a(6), false);
                                I.b(2131232378, rf6.M0(2131744982, null), (Runnable) u12Var.a(2), false);
                                I.k();
                                if (!p4h.a(null).isEmpty()) {
                                    I.b(2131231932, rf6.M0(2131742229, null), (Runnable) u12Var.a(8), false);
                                }
                                I.b(2131231782, rf6.M0(2131742248, null), (Runnable) u12Var.a(7), false);
                                I.b(2131232376, rf6.M0(2131745018, null), (Runnable) u12Var.a(4), false);
                            }
                            I.p = new doa(gvVar2, (byte) 25);
                            I.c0();
                            return;
                        }
                        return;
                    default:
                        gvVar2.c0.setText("");
                        return;
                }
            }
        });
        addView(imageView4, g2i.e(54, 56, 85));
        b86 b86Var = new b86(activity);
        this.h0 = b86Var;
        b86Var.setPivotX(0.0f);
        b86Var.setPivotY(pm.M(2.0f));
        addView(b86Var, g2i.e(-1, 2, 87));
        setWillNotDraw(false);
        this.b[0] = new gh0(gvVar);
        this.b[1] = new gh0(gvVar);
        int i2 = ave.yl;
        d(ave.v0(null, i2, false), false);
        setMenuColors(ave.v0(null, i2, false));
    }

    public final void a(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float max = Math.max(pm.M(0.66f), 1);
        float f4 = f - max;
        float width = getWidth() * this.c;
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), f);
        Paint[] paintArr = this.f;
        int alpha = paintArr[1].getAlpha();
        paintArr[1].setAlpha((int) (alpha * 1.0f));
        canvas.drawRect(rectF, paintArr[1]);
        paintArr[1].setAlpha(alpha);
        int i = (this.c > 0.0f ? 1 : (this.c == 0.0f ? 0 : -1));
        float[] fArr = this.d;
        Paint[] paintArr2 = this.n;
        Paint[] paintArr3 = this.h;
        if (i > 0) {
            rectF.set(0.0f, 0.0f, fArr[1] * getWidth(), f);
            int alpha2 = paintArr3[1].getAlpha();
            f3 = 1.0f;
            paintArr3[1].setAlpha((int) ((1.0f - this.e0) * (1.0f - this.b0) * alpha2 * 1.0f));
            canvas.drawRect(rectF, paintArr3[1]);
            paintArr3[1].setAlpha(alpha2);
            if (z) {
                rectF.set(0.0f, f4, width, f4 + max);
                int alpha3 = paintArr2[1].getAlpha();
                paintArr2[1].setAlpha((int) ((1.0f - this.e0) * alpha3 * 1.0f * f2));
                canvas.drawRect(rectF, paintArr2[1]);
                paintArr2[1].setAlpha(alpha3);
            }
        } else {
            f3 = 1.0f;
        }
        float f5 = this.c;
        if (f5 < f3) {
            int q1 = ave.q1((f3 - f5) * f3, 1610612736);
            Paint paint = this.r;
            paint.setColor(q1);
            rectF.set(0.0f, 0.0f, width, f);
            canvas.drawRect(rectF, paint);
            rectF.set(width, 0.0f, getWidth(), f);
            int alpha4 = paintArr[0].getAlpha();
            paintArr[0].setAlpha((int) (alpha4 * f3));
            canvas.drawRect(rectF, paintArr[0]);
            paintArr[0].setAlpha(alpha4);
        }
        rectF.set(width, 0.0f, (fArr[0] * getWidth()) + width, f);
        int alpha5 = paintArr3[0].getAlpha();
        paintArr3[0].setAlpha((int) ((f3 - this.e0) * (f3 - this.b0) * (f3 - Utilities.l(this.c * 4.0f)) * alpha5 * f3));
        canvas.drawRect(rectF, paintArr3[0]);
        paintArr3[0].setAlpha(alpha5);
        if (z) {
            rectF.set(width, f4, getWidth() + width, max + f4);
            int alpha6 = paintArr2[0].getAlpha();
            paintArr2[0].setAlpha((int) ((f3 - this.e0) * alpha6 * f3 * f2));
            canvas.drawRect(rectF, paintArr2[0]);
            paintArr2[0].setAlpha(alpha6);
        }
    }

    public final void b(int i, int i2) {
        float f;
        boolean[] zArr = this.e;
        boolean z = zArr[i];
        Paint[] paintArr = this.f;
        if (z && paintArr[i].getColor() == i2) {
            return;
        }
        zArr[i] = true;
        paintArr[i].setColor(i2);
        if (pm.B(i2) <= 0.721f) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int f2 = en2.f(f, -16777216, -1);
        this.h[i].setColor(ave.s(i2, ave.q1(pm.V1(0.07f, 0.2f, f), f2)));
        this.n[i].setColor(ave.s(i2, ave.q1(pm.V1(0.14f, 0.24f, f), f2)));
        gh0[] gh0VarArr = this.b;
        ((wo) gh0VarArr[i].d).u(f2);
        gh0VarArr[i].a = ave.s(i2, ave.q1(0.6f, f2));
        gh0 gh0Var = gh0VarArr[i];
        ((wo) gh0Var.e).u(en2.f(((un) gh0VarArr[i].f).c, gh0Var.a, ave.v0(null, ave.k7, false)));
        invalidate();
    }

    public final void c(final int i, float f, boolean z) {
        final float f2;
        boolean[] zArr = this.e;
        if (zArr[2] && this.m0 == i) {
            return;
        }
        final float f3 = 1.0f;
        if (!z) {
            zArr[2] = true;
            if (f < 0.0f) {
                if (pm.B(i) <= 0.721f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
            }
            int f4 = en2.f(f, -16777216, -1);
            this.x = f4;
            ave.q1(0.55f, f4);
            this.m0 = i;
            this.y = en2.f(f, -1, -16777216);
            int f5 = en2.f(1.0f - f, -1, -16777216);
            this.H = f5;
            int i2 = this.y;
            l lVar = ((gv) this).F0;
            ib ibVar = lVar.m0;
            if (ibVar != null) {
                ibVar.c(i2, f5);
            }
            this.s.setColor(this.y);
            this.w.setColor(ave.s(this.y, ave.q1(pm.V1(0.07f, 0.2f, f), this.x)));
            int q1 = ave.q1(0.6f, this.H);
            yc ycVar = this.f0;
            ycVar.setHintTextColor(q1);
            ycVar.setTextColor(this.H);
            ycVar.setCursorColor(this.H);
            ycVar.setHandlesColor(this.H);
            this.h0.setProgressColor(ave.v0(null, ave.Al, false));
            int f6 = en2.f(this.e0, this.x, this.H);
            ze0 ze0Var = this.Q;
            ze0Var.a(f6);
            ze0Var.b(en2.f(this.e0, this.x, this.H));
            int i3 = this.x;
            h6g h6gVar = this.T;
            h6gVar.b.setColor(i3);
            h6gVar.invalidateSelf();
            int i4 = this.x;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            this.V.setColorFilter(new PorterDuffColorFilter(i4, mode));
            this.S.setColorFilter(new PorterDuffColorFilter(this.x, mode));
            this.N.setColorFilter(new PorterDuffColorFilter(this.x, mode));
            int s = ave.s(i, ave.q1(0.22f, this.x));
            this.n0 = s;
            ave.G1(this.R, s, true);
            ave.G1(this.U, this.n0, true);
            ave.G1(this.W, this.n0, true);
            ave.G1(this.O, this.n0, true);
            int q12 = ave.q1(0.6f, this.x);
            yc ycVar2 = this.c0;
            ycVar2.setHintTextColor(q12);
            ycVar2.setTextColor(this.x);
            ycVar2.setCursorColor(this.x);
            ycVar2.setHandlesColor(this.x);
            wx wxVar = lVar.O;
            if (wxVar != null) {
                wxVar.u();
            }
            invalidate();
            return;
        }
        ValueAnimator valueAnimator = this.o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i5 = this.m0;
        this.l0 = i5;
        if (pm.B(i5) <= 0.721f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        if (pm.B(i) > 0.721f) {
            f3 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                j6g j6gVar = j6g.this;
                j6gVar.c(en2.f(floatValue, j6gVar.l0, i), pm.V1(f2, f3, floatValue), false);
            }
        });
        this.o0.addListener(new ni4(this, i, f3, (byte) 2));
        this.o0.start();
    }

    public final void d(int i, boolean z) {
        c(i, -1.0f, z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (this.i0) {
            i = pm.m;
        } else {
            i = 0;
        }
        a(i + this.J, 1.0f, canvas, this.w0);
        float right = this.L.getRight();
        float left = this.M.getLeft();
        boolean z = this.i0;
        if (z) {
            i2 = pm.m;
        } else {
            i2 = 0;
        }
        float f = i2;
        if (z) {
            i3 = pm.m;
        } else {
            i3 = 0;
        }
        float f2 = i3 + this.J;
        int i5 = (this.c > 1.0f ? 1 : (this.c == 1.0f ? 0 : -1));
        gh0[] gh0VarArr = this.b;
        if (i5 < 0) {
            canvas.save();
            float width = (getWidth() * this.c) - (Utilities.l(this.c * 2.0f) * pm.M(30.0f));
            canvas.translate(right + width, f);
            gh0VarArr[0].b(canvas, (left - right) - width, f2 - f, (1.0f - this.b0) * (1.0f - this.c));
            canvas.restore();
        }
        if (this.c > 0.0f) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.c, getHeight());
            canvas.translate(right, f);
            canvas.translate((1.0f - this.c) * pm.M(-12.0f), 0.0f);
            float V1 = pm.V1(1.0f, 0.5f, 1.0f - this.c);
            float f3 = f2 - f;
            canvas.scale(V1, V1, 0.0f, f3 / 2.0f);
            gh0VarArr[1].b(canvas, left - right, f3, (1.0f - this.e0) * (1.0f - this.b0) * this.c);
            canvas.restore();
        }
        int i6 = (this.e0 > 0.0f ? 1 : (this.e0 == 0.0f ? 0 : -1));
        RectF rectF = this.a;
        if (i6 > 0) {
            Paint paint = this.s;
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * this.e0));
            float width2 = getWidth();
            if (this.i0) {
                i4 = pm.m;
            }
            canvas.drawRect(0.0f, 0.0f, width2, i4 + this.J, paint);
            paint.setAlpha(alpha);
            float f4 = (f + f2) / 2.0f;
            float M = pm.M(42.0f) / 2.0f;
            rectF.set(pm.M(6.0f), f4 - M, pm.V1(left, getWidth() - pm.M(6.0f), this.e0), f4 + M);
            Paint paint2 = this.w;
            int alpha2 = paint2.getAlpha();
            paint2.setAlpha((int) (alpha2 * this.e0));
            canvas.drawRoundRect(rectF, pm.M(50.0f), pm.M(50.0f), paint2);
            paint2.setAlpha(alpha2);
        }
        rectF.set(0.0f, f, getWidth(), f2);
        canvas.save();
        canvas.clipRect(rectF);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sw0 webView;
        int action = motionEvent.getAction();
        d6g d6gVar = this.D0;
        if (action == 0) {
            this.E0 = false;
            pm.r(d6gVar);
            if (motionEvent.getX() > this.L.getRight() && motionEvent.getX() < this.M.getLeft() && !this.a0 && !this.d0) {
                this.B0 = motionEvent.getX();
                motionEvent.getY();
                this.C0 = System.currentTimeMillis();
                pm.i3(d6gVar, ViewConfiguration.getLongPressTimeout() * 0.8f);
            }
        } else if (motionEvent.getAction() == 2 && ((float) (System.currentTimeMillis() - this.C0)) > ViewConfiguration.getLongPressTimeout() * 0.8f) {
            pm.r(d6gVar);
            this.E0 = true;
            k kVar = ((gv) this).F0.y0[0];
            float l = Utilities.l(kVar.getProgress() + ((motionEvent.getX() - this.B0) / (getWidth() * 0.8f)));
            if (!kVar.b() && kVar.e() && (webView = kVar.f.getWebView()) != null) {
                webView.setScrollProgress(l);
                kVar.P.d0();
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(d6gVar);
            this.C0 = 0L;
        }
        this.B0 = motionEvent.getX();
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i, boolean z) {
        float f;
        gh0 gh0Var = this.b[i];
        if (gh0Var.b != z) {
            gh0Var.b = z;
            un unVar = (un) gh0Var.f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            unVar.f(true, f);
            invalidate();
        }
    }

    public final void f(int i, String str) {
        gh0[] gh0VarArr = this.b;
        CharSequence charSequence = ((wo) gh0VarArr[i].e).i;
        if (charSequence != null && TextUtils.equals(charSequence.toString(), str)) {
            return;
        }
        ((wo) gh0VarArr[i].e).t(wx3.m(str, ((wo) gh0VarArr[i].e).a.getFontMetricsInt(), false, null, 0), false, true);
    }

    public final void g(int i, String str, boolean z) {
        gh0[] gh0VarArr = this.b;
        CharSequence charSequence = ((wo) gh0VarArr[i].d).i;
        if (charSequence != null && TextUtils.equals(charSequence.toString(), str)) {
            return;
        }
        ((wo) gh0VarArr[i].d).t(wx3.m(str, ((wo) gh0VarArr[i].d).a.getFontMetricsInt(), false, null, 0), z, true);
    }

    public int getBackgroundColor() {
        return this.m0;
    }

    public v6g getInstantViewLoader() {
        return null;
    }

    public int getTextColor() {
        return this.x;
    }

    public String getTitle() {
        CharSequence charSequence = ((wo) this.b[0].d).i;
        if (charSequence == null) {
            return "";
        }
        return charSequence.toString();
    }

    public final void h(boolean z) {
        float f;
        if (this.a0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.a0 = z;
        yc ycVar = this.c0;
        boolean z2 = false;
        ycVar.setVisibility(0);
        float f2 = 0.0f;
        if (!this.y0 && !z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Q.c(true, f);
        float f3 = this.b0;
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new m1g(this, (byte) 6));
        this.x0.addListener(new gka(this, z, (byte) 14));
        this.x0.setInterpolator(t43.h);
        this.x0.setDuration(320L);
        this.x0.start();
        boolean z3 = !z;
        pm.U3(this.S, z3, true);
        pm.U3(this.V, z3, true);
        if (ycVar.length() > 0 && this.a0) {
            z2 = true;
        }
        pm.U3(this.N, z2, true);
    }

    public final void i() {
        gh0[] gh0VarArr = this.b;
        gh0 gh0Var = gh0VarArr[0];
        gh0VarArr[0] = gh0VarArr[1];
        gh0VarArr[1] = gh0Var;
        float[] fArr = this.d;
        float f = fArr[0];
        fArr[0] = fArr[1];
        fArr[1] = f;
        Paint[] paintArr = this.f;
        int color = paintArr[0].getColor();
        b(0, paintArr[1].getColor());
        b(1, color);
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        if (this.i0) {
            i3 = pm.m;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f) + i3, 1073741824));
    }

    public void setBackButton(boolean z) {
        float f;
        this.y0 = z;
        if (!this.a0 && !this.d0) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.Q.c(true, f);
        }
    }

    public void setBackButtonCached(boolean z) {
        this.y0 = z;
    }

    public void setHasForward(boolean z) {
        this.s0 = z;
    }

    public void setHeight(int i) {
        if (this.J != i) {
            this.J = i;
            float pow = (float) Math.pow(i / pm.M(56.0f), 0.5d);
            this.K = pow;
            t1 t1Var = this.L;
            t1Var.setScaleX(pow);
            t1Var.setScaleY(this.K);
            t1Var.setTranslationX((1.0f - this.K) * pm.M(42.0f));
            t1Var.setTranslationY((1.0f - this.K) * pm.M(-12.0f));
            float f = this.K;
            t1 t1Var2 = this.M;
            t1Var2.setScaleX(f);
            t1Var2.setScaleY(this.K);
            t1Var2.setTranslationX((1.0f - this.K) * (-pm.M(42.0f)));
            t1Var2.setTranslationY((1.0f - this.K) * pm.M(-12.0f));
            this.h0.setTranslationY(this.J - pm.M(56.0f));
            invalidate();
        }
    }

    public void setIsLocal(boolean z) {
        this.u0 = z;
    }

    public void setIsTonsite(boolean z) {
        this.t0 = z;
    }

    public void setMenuColors(int i) {
        int i2;
        boolean z = false;
        if (spg.c(spg.b(i))[0] < 0.5d) {
            z = true;
        }
        int i3 = -1;
        if (z) {
            i2 = -16777216;
        } else {
            i2 = -1;
        }
        this.p0 = i2;
        if (!z) {
            i3 = -16777216;
        }
        this.q0 = i3;
        this.r0 = ave.q1(0.6f, i3);
    }

    public void setMenuListener(yjf yjfVar) {
        this.j0 = yjfVar;
    }

    public void setMenuType(int i) {
        if (this.k0 != i) {
            this.k0 = i;
        }
    }

    public void setProgress(float f) {
        this.d[0] = f;
        invalidate();
    }

    public void setTransitionProgress(float f) {
        this.c = f;
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        return true;
    }

    public void setIsLoaded(boolean z) {
    }
}
