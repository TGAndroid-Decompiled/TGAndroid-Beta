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
import org.telegram.ui.m;
import org.telegram.ui.o;
public abstract class v2d extends FrameLayout {
    public final o2d A0;
    public boolean B0;
    public int E;
    public final TextPaint F;
    public int G;
    public float H;
    public final u1 I;
    public final u1 J;
    public final ImageView K;
    public final rf0 L;
    public final ImageView M;
    public final qd0 N;
    public final rf0 O;
    public final ImageView P;
    public final s2d Q;
    public final rf0 R;
    public final ImageView S;
    public final rf0 T;
    public boolean U;
    public float V;
    public final jt0 W;
    public final RectF a;
    public boolean a0;
    public final yf0[] b;
    public float b0;
    public float c;
    public final jt0 c0;
    public final float[] d;
    public int d0;
    public final boolean[] e;
    public final q76 e0;
    public final Paint[] f;
    public boolean f0;
    public vhc g0;
    public final Paint[] h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public ValueAnimator l0;
    public int m0;
    public final Paint[] n;
    public int n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public final Paint r;
    public boolean r0;
    public final Paint s;
    public final un3 s0;
    public boolean t0;
    public ValueAnimator u0;
    public boolean v0;
    public final Paint w;
    public y0 w0;
    public int x;
    public ValueAnimator x0;
    public int y;
    public float y0;
    public long z0;

    public v2d(Activity activity) {
        super(activity);
        this.a = new RectF();
        this.b = new yf0[2];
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
        this.F = textPaint;
        this.G = gl.M(56.0f);
        this.H = 1.0f;
        this.V = 0.0f;
        this.b0 = 0.0f;
        this.h0 = -1;
        this.s0 = new un3((byte) 8);
        final vt vtVar = (vt) this;
        this.A0 = new o2d(vtVar, (byte) 1);
        this.B0 = false;
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(18.33f));
        for (int i = 0; i < 2; i++) {
            this.f[i] = new Paint(1);
            this.h[i] = new Paint(1);
            this.n[i] = new Paint(1);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        addView(frameLayout, vxe.e(-1, 56, 87));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        addView(frameLayout2, vxe.e(-1, 56, 87));
        u1 u1Var = new u1((byte) 12, activity, false);
        this.I = u1Var;
        u1Var.setOrientation(0);
        addView(u1Var, vxe.e(-2, 56, 83));
        ImageView imageView = new ImageView(activity);
        this.M = imageView;
        imageView.setContentDescription(ue6.M0(2131754874, null));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        qd0 qd0Var = new qd0(false);
        this.N = qd0Var;
        qd0Var.k = 200.0f;
        qd0Var.c(false, 1.0f);
        imageView.setImageDrawable(qd0Var);
        rf0 f0 = etb.f0(1090519039, 1, -1);
        this.O = f0;
        imageView.setBackground(f0);
        u1Var.addView(imageView, vxe.o(54, 56));
        u1 u1Var2 = new u1((byte) 13, activity, false);
        this.J = u1Var2;
        u1Var2.setOrientation(0);
        addView(u1Var2, vxe.e(-2, 56, 85));
        ImageView imageView2 = new ImageView(activity);
        this.P = imageView2;
        imageView2.setScaleType(scaleType);
        s2d s2dVar = new s2d(vtVar);
        this.Q = s2dVar;
        imageView2.setImageDrawable(s2dVar);
        s2dVar.a();
        rf0 f02 = etb.f0(1090519039, 1, -1);
        this.R = f02;
        imageView2.setBackground(f02);
        u1Var2.addView(imageView2, vxe.o(54, 56));
        ImageView imageView3 = new ImageView(activity);
        this.S = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231250);
        imageView3.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN));
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z;
                float f;
                View childAt;
                byte b = r2;
                vt vtVar2 = vtVar;
                switch (b) {
                    case 0:
                        if (vtVar2.getParent() instanceof ViewGroup) {
                            l22 l22Var = new l22(vtVar2, (byte) 12);
                            hx5 I = hx5.I((ViewGroup) vtVar2.getParent(), null, vtVar2.S);
                            I.s = (short) 0;
                            I.V(vtVar2.n0, vtVar2.o0);
                            I.d0(0.0f, -gl.M(52.0f));
                            I.d0 = 200;
                            int v = etb.v(vtVar2.m0, etb.p1(0.1f, vtVar2.n0));
                            I.w0 = Integer.valueOf(v);
                            for (int i2 = 0; i2 < I.F.getChildCount(); i2++) {
                                if (i2 == I.F.getChildCount() - 1) {
                                    childAt = I.I;
                                } else {
                                    childAt = I.F.getChildAt(i2);
                                }
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                                        if (childAt2 instanceof a8) {
                                            ((a8) childAt2).setSelectorColor(v);
                                        }
                                    }
                                } else if (childAt instanceof a8) {
                                    ((a8) childAt).setSelectorColor(v);
                                }
                            }
                            if (gl.B(vtVar2.m0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = vtVar2.h0;
                            if (i4 == 0) {
                                I.b(2131232273, ue6.M0(2131747513, null), (Runnable) l22Var.a(3), false);
                                I.b(2131232362, ue6.M0(2131745554, null), (Runnable) l22Var.a(1), false);
                                I.l(2131232371, ue6.M0(2131745177, null), (Runnable) l22Var.a(2), !vtVar2.r0);
                                I.b(2131232369, ue6.M0(2131745213, null), (Runnable) l22Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!vtVar2.q0) {
                                    I.b(2131232273, ue6.M0(2131747513, null), (Runnable) l22Var.a(3), false);
                                    I.k();
                                }
                                if (vtVar2.p0) {
                                    I.b(2131232066, ue6.M0(2131742469, null), (Runnable) l22Var.a(9), false);
                                }
                                i3d instantViewLoader = vtVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    I.b(2131231841, ue6.M0(2131747505, null), (Runnable) l22Var.a(10), false);
                                    a8 B = I.B();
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
                                    vyc vycVar = new vyc(B, instantViewLoader, (byte) 7);
                                    instantViewLoader.m.add(vycVar);
                                    I.p = new vyc(instantViewLoader, vycVar, (byte) 10);
                                }
                                I.b(2131232349, ue6.M0(2131746057, null), (Runnable) l22Var.a(5), false);
                                I.b(2131232362, ue6.M0(2131745554, null), (Runnable) l22Var.a(1), false);
                                I.b(2131232359, ue6.M0(2131742490, null), (Runnable) l22Var.a(6), false);
                                I.b(2131232371, ue6.M0(2131745177, null), (Runnable) l22Var.a(2), false);
                                I.k();
                                if (!yzd.a(null).isEmpty()) {
                                    I.b(2131231926, ue6.M0(2131742468, null), (Runnable) l22Var.a(8), false);
                                }
                                I.b(2131231776, ue6.M0(2131742487, null), (Runnable) l22Var.a(7), false);
                                I.b(2131232369, ue6.M0(2131745213, null), (Runnable) l22Var.a(4), false);
                            }
                            I.p = new oxa(vtVar2);
                            I.c0();
                            return;
                        }
                        return;
                    default:
                        vtVar2.W.setText("");
                        return;
                }
            }
        });
        rf0 f03 = etb.f0(1090519039, 1, -1);
        this.T = f03;
        imageView3.setBackground(f03);
        imageView3.setContentDescription(ue6.M0(2131754834, "AccDescrMoreOptions"));
        u1Var2.addView(imageView3, vxe.o(54, 56));
        jt0 jt0Var = new jt0(activity, (byte) 6);
        this.W = jt0Var;
        jt0Var.setVisibility(8);
        jt0Var.setAlpha(0.0f);
        jt0Var.setTextSize(1, 18.0f);
        jt0Var.setSingleLine(true);
        jt0Var.setHint(ue6.M0(2131745554, null));
        jt0Var.setBackgroundResource(0);
        jt0Var.setCursorWidth(1.5f);
        jt0Var.setGravity(112);
        jt0Var.setClipToPadding(true);
        jt0Var.setPadding(gl.M(58.0f), 0, gl.M(112.0f), 0);
        jt0Var.setTranslationY(-gl.M(0.66f));
        jt0Var.setInputType(jt0Var.getInputType() | 524288);
        jt0Var.setImeOptions(33554435);
        jt0Var.setTextIsSelectable(false);
        jt0Var.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b = r2;
                vt vtVar2 = vtVar;
                switch (b) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            gl.u1(vtVar2.W);
                        }
                        return false;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = vtVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(vtVar2.c0.getText().toString());
                            }
                            vtVar2.k(false);
                        }
                        return false;
                }
            }
        });
        jt0Var.addTextChangedListener(new t2d(vtVar, (byte) 0));
        frameLayout.addView(jt0Var, vxe.e(-1, -1, 119));
        jt0 jt0Var2 = new jt0(activity, (byte) 7);
        this.c0 = jt0Var2;
        jt0Var2.setVisibility(8);
        jt0Var2.setAlpha(0.0f);
        jt0Var2.setTextSize(1, 15.66f);
        jt0Var2.setSingleLine(true);
        this.d0 = wja.m0;
        jt0Var2.setHint(ue6.a0(null, null, 2131754344, w0a.a().a));
        jt0Var2.setBackgroundResource(0);
        jt0Var2.setCursorWidth(1.5f);
        jt0Var2.setGravity(112);
        jt0Var2.setInputType(jt0Var2.getInputType() | 524288);
        jt0Var2.setImeOptions(33554434);
        jt0Var2.setTextIsSelectable(false);
        jt0Var2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b = r2;
                vt vtVar2 = vtVar;
                switch (b) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            gl.u1(vtVar2.W);
                        }
                        return false;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = vtVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(vtVar2.c0.getText().toString());
                            }
                            vtVar2.k(false);
                        }
                        return false;
                }
            }
        });
        frameLayout2.addView(jt0Var2, vxe.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView4 = new ImageView(activity);
        this.K = imageView4;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231275);
        rf0 f04 = etb.f0(1090519039, 1, -1);
        this.L = f04;
        imageView4.setBackground(f04);
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z;
                float f;
                View childAt;
                byte b = r2;
                vt vtVar2 = vtVar;
                switch (b) {
                    case 0:
                        if (vtVar2.getParent() instanceof ViewGroup) {
                            l22 l22Var = new l22(vtVar2, (byte) 12);
                            hx5 I = hx5.I((ViewGroup) vtVar2.getParent(), null, vtVar2.S);
                            I.s = (short) 0;
                            I.V(vtVar2.n0, vtVar2.o0);
                            I.d0(0.0f, -gl.M(52.0f));
                            I.d0 = 200;
                            int v = etb.v(vtVar2.m0, etb.p1(0.1f, vtVar2.n0));
                            I.w0 = Integer.valueOf(v);
                            for (int i2 = 0; i2 < I.F.getChildCount(); i2++) {
                                if (i2 == I.F.getChildCount() - 1) {
                                    childAt = I.I;
                                } else {
                                    childAt = I.F.getChildAt(i2);
                                }
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                                        if (childAt2 instanceof a8) {
                                            ((a8) childAt2).setSelectorColor(v);
                                        }
                                    }
                                } else if (childAt instanceof a8) {
                                    ((a8) childAt).setSelectorColor(v);
                                }
                            }
                            if (gl.B(vtVar2.m0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = vtVar2.h0;
                            if (i4 == 0) {
                                I.b(2131232273, ue6.M0(2131747513, null), (Runnable) l22Var.a(3), false);
                                I.b(2131232362, ue6.M0(2131745554, null), (Runnable) l22Var.a(1), false);
                                I.l(2131232371, ue6.M0(2131745177, null), (Runnable) l22Var.a(2), !vtVar2.r0);
                                I.b(2131232369, ue6.M0(2131745213, null), (Runnable) l22Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!vtVar2.q0) {
                                    I.b(2131232273, ue6.M0(2131747513, null), (Runnable) l22Var.a(3), false);
                                    I.k();
                                }
                                if (vtVar2.p0) {
                                    I.b(2131232066, ue6.M0(2131742469, null), (Runnable) l22Var.a(9), false);
                                }
                                i3d instantViewLoader = vtVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    I.b(2131231841, ue6.M0(2131747505, null), (Runnable) l22Var.a(10), false);
                                    a8 B = I.B();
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
                                    vyc vycVar = new vyc(B, instantViewLoader, (byte) 7);
                                    instantViewLoader.m.add(vycVar);
                                    I.p = new vyc(instantViewLoader, vycVar, (byte) 10);
                                }
                                I.b(2131232349, ue6.M0(2131746057, null), (Runnable) l22Var.a(5), false);
                                I.b(2131232362, ue6.M0(2131745554, null), (Runnable) l22Var.a(1), false);
                                I.b(2131232359, ue6.M0(2131742490, null), (Runnable) l22Var.a(6), false);
                                I.b(2131232371, ue6.M0(2131745177, null), (Runnable) l22Var.a(2), false);
                                I.k();
                                if (!yzd.a(null).isEmpty()) {
                                    I.b(2131231926, ue6.M0(2131742468, null), (Runnable) l22Var.a(8), false);
                                }
                                I.b(2131231776, ue6.M0(2131742487, null), (Runnable) l22Var.a(7), false);
                                I.b(2131232369, ue6.M0(2131745213, null), (Runnable) l22Var.a(4), false);
                            }
                            I.p = new oxa(vtVar2);
                            I.c0();
                            return;
                        }
                        return;
                    default:
                        vtVar2.W.setText("");
                        return;
                }
            }
        });
        addView(imageView4, vxe.e(54, 56, 85));
        q76 q76Var = new q76(activity);
        this.e0 = q76Var;
        q76Var.setPivotX(0.0f);
        q76Var.setPivotY(gl.M(2.0f));
        addView(q76Var, vxe.e(-1, 2, 87));
        setWillNotDraw(false);
        this.b[0] = new yf0(vtVar);
        this.b[1] = new yf0(vtVar);
        int i2 = etb.Gl;
        d(etb.w0(null, i2, false), false);
        setMenuColors(etb.w0(null, i2, false));
    }

    public final void a(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float max = Math.max(gl.M(0.66f), 1);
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
            paintArr3[1].setAlpha((int) ((1.0f - this.b0) * (1.0f - this.V) * alpha2 * 1.0f));
            canvas.drawRect(rectF, paintArr3[1]);
            paintArr3[1].setAlpha(alpha2);
            if (z) {
                rectF.set(0.0f, f4, width, f4 + max);
                int alpha3 = paintArr2[1].getAlpha();
                paintArr2[1].setAlpha((int) ((1.0f - this.b0) * alpha3 * 1.0f * f2));
                canvas.drawRect(rectF, paintArr2[1]);
                paintArr2[1].setAlpha(alpha3);
            }
        } else {
            f3 = 1.0f;
        }
        float f5 = this.c;
        if (f5 < f3) {
            int p1 = etb.p1((f3 - f5) * f3, 1610612736);
            Paint paint = this.r;
            paint.setColor(p1);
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
        paintArr3[0].setAlpha((int) ((f3 - this.b0) * (f3 - this.V) * (f3 - Utilities.l(this.c * 4.0f)) * alpha5 * f3));
        canvas.drawRect(rectF, paintArr3[0]);
        paintArr3[0].setAlpha(alpha5);
        if (z) {
            rectF.set(width, f4, getWidth() + width, max + f4);
            int alpha6 = paintArr2[0].getAlpha();
            paintArr2[0].setAlpha((int) ((f3 - this.b0) * alpha6 * f3 * f2));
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
        if (gl.B(i2) <= 0.721f) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int f2 = yn2.f(f, -16777216, -1);
        this.h[i].setColor(etb.v(i2, etb.p1(gl.S1(0.07f, 0.2f, f), f2)));
        this.n[i].setColor(etb.v(i2, etb.p1(gl.S1(0.14f, 0.24f, f), f2)));
        yf0[] yf0VarArr = this.b;
        ((gn) yf0VarArr[i].d).u(f2);
        yf0VarArr[i].a = etb.v(i2, etb.p1(0.6f, f2));
        yf0 yf0Var = yf0VarArr[i];
        ((gn) yf0Var.e).u(yn2.f(((lm) yf0VarArr[i].f).c, yf0Var.a, etb.w0(null, etb.q7, false)));
        invalidate();
    }

    public final void c(final int i, float f, boolean z) {
        final float f2;
        boolean[] zArr = this.e;
        if (zArr[2] && this.j0 == i) {
            return;
        }
        final float f3 = 1.0f;
        if (!z) {
            zArr[2] = true;
            if (f < 0.0f) {
                if (gl.B(i) <= 0.721f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
            }
            int f4 = yn2.f(f, -16777216, -1);
            this.x = f4;
            etb.p1(0.55f, f4);
            this.j0 = i;
            this.y = yn2.f(f, -1, -16777216);
            int f5 = yn2.f(1.0f - f, -1, -16777216);
            this.E = f5;
            int i2 = this.y;
            o oVar = ((vt) this).C0;
            eb ebVar = oVar.j0;
            if (ebVar != null) {
                ebVar.c(i2, f5);
            }
            this.s.setColor(this.y);
            this.w.setColor(etb.v(this.y, etb.p1(gl.S1(0.07f, 0.2f, f), this.x)));
            int p1 = etb.p1(0.6f, this.E);
            jt0 jt0Var = this.c0;
            jt0Var.setHintTextColor(p1);
            jt0Var.setTextColor(this.E);
            jt0Var.setCursorColor(this.E);
            jt0Var.setHandlesColor(this.E);
            this.e0.setProgressColor(etb.w0(null, etb.Il, false));
            int f6 = yn2.f(this.b0, this.x, this.E);
            qd0 qd0Var = this.N;
            qd0Var.a(f6);
            qd0Var.b(yn2.f(this.b0, this.x, this.E));
            int i3 = this.x;
            s2d s2dVar = this.Q;
            s2dVar.b.setColor(i3);
            s2dVar.invalidateSelf();
            int i4 = this.x;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            this.S.setColorFilter(new PorterDuffColorFilter(i4, mode));
            this.P.setColorFilter(new PorterDuffColorFilter(this.x, mode));
            this.K.setColorFilter(new PorterDuffColorFilter(this.x, mode));
            int v = etb.v(i, etb.p1(0.22f, this.x));
            this.k0 = v;
            etb.F1(this.O, v, true);
            etb.F1(this.R, this.k0, true);
            etb.F1(this.T, this.k0, true);
            etb.F1(this.L, this.k0, true);
            int p12 = etb.p1(0.6f, this.x);
            jt0 jt0Var2 = this.W;
            jt0Var2.setHintTextColor(p12);
            jt0Var2.setTextColor(this.x);
            jt0Var2.setCursorColor(this.x);
            jt0Var2.setHandlesColor(this.x);
            rw rwVar = oVar.L;
            if (rwVar != null) {
                rwVar.u();
            }
            invalidate();
            return;
        }
        ValueAnimator valueAnimator = this.l0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i5 = this.j0;
        this.i0 = i5;
        if (gl.B(i5) <= 0.721f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        if (gl.B(i) > 0.721f) {
            f3 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                v2d v2dVar = v2d.this;
                v2dVar.c(yn2.f(floatValue, v2dVar.i0, i), gl.S1(f2, f3, floatValue), false);
            }
        });
        this.l0.addListener(new ci4(this, i, f3, (byte) 2));
        this.l0.start();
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
        if (this.f0) {
            i = gl.m;
        } else {
            i = 0;
        }
        a(i + this.G, 1.0f, canvas, this.t0);
        float right = this.I.getRight();
        float left = this.J.getLeft();
        boolean z = this.f0;
        if (z) {
            i2 = gl.m;
        } else {
            i2 = 0;
        }
        float f = i2;
        if (z) {
            i3 = gl.m;
        } else {
            i3 = 0;
        }
        float f2 = i3 + this.G;
        int i5 = (this.c > 1.0f ? 1 : (this.c == 1.0f ? 0 : -1));
        yf0[] yf0VarArr = this.b;
        if (i5 < 0) {
            canvas.save();
            float width = (getWidth() * this.c) - (Utilities.l(this.c * 2.0f) * gl.M(30.0f));
            canvas.translate(right + width, f);
            yf0VarArr[0].a(canvas, (left - right) - width, f2 - f, (1.0f - this.V) * (1.0f - this.c));
            canvas.restore();
        }
        if (this.c > 0.0f) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.c, getHeight());
            canvas.translate(right, f);
            canvas.translate((1.0f - this.c) * gl.M(-12.0f), 0.0f);
            float S1 = gl.S1(1.0f, 0.5f, 1.0f - this.c);
            float f3 = f2 - f;
            canvas.scale(S1, S1, 0.0f, f3 / 2.0f);
            yf0VarArr[1].a(canvas, left - right, f3, (1.0f - this.b0) * (1.0f - this.V) * this.c);
            canvas.restore();
        }
        int i6 = (this.b0 > 0.0f ? 1 : (this.b0 == 0.0f ? 0 : -1));
        RectF rectF = this.a;
        if (i6 > 0) {
            Paint paint = this.s;
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * this.b0));
            float width2 = getWidth();
            if (this.f0) {
                i4 = gl.m;
            }
            canvas.drawRect(0.0f, 0.0f, width2, i4 + this.G, paint);
            paint.setAlpha(alpha);
            float f4 = (f + f2) / 2.0f;
            float M = gl.M(42.0f) / 2.0f;
            rectF.set(gl.M(6.0f), f4 - M, gl.S1(left, getWidth() - gl.M(6.0f), this.b0), f4 + M);
            Paint paint2 = this.w;
            int alpha2 = paint2.getAlpha();
            paint2.setAlpha((int) (alpha2 * this.b0));
            canvas.drawRoundRect(rectF, gl.M(50.0f), gl.M(50.0f), paint2);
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
        yv0 webView;
        int action = motionEvent.getAction();
        o2d o2dVar = this.A0;
        if (action == 0) {
            this.B0 = false;
            gl.r(o2dVar);
            if (motionEvent.getX() > this.I.getRight() && motionEvent.getX() < this.J.getLeft() && !this.U && !this.a0) {
                this.y0 = motionEvent.getX();
                motionEvent.getY();
                this.z0 = System.currentTimeMillis();
                gl.e3(o2dVar, ViewConfiguration.getLongPressTimeout() * 0.8f);
            }
        } else if (motionEvent.getAction() == 2 && ((float) (System.currentTimeMillis() - this.z0)) > ViewConfiguration.getLongPressTimeout() * 0.8f) {
            gl.r(o2dVar);
            this.B0 = true;
            m mVar = ((vt) this).C0.v0[0];
            float l = Utilities.l(mVar.getProgress() + ((motionEvent.getX() - this.y0) / (getWidth() * 0.8f)));
            if (!mVar.b() && mVar.e() && (webView = mVar.f.getWebView()) != null) {
                webView.setScrollProgress(l);
                mVar.M.d0();
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(o2dVar);
            this.z0 = 0L;
        }
        this.y0 = motionEvent.getX();
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i, boolean z) {
        float f;
        yf0 yf0Var = this.b[i];
        if (yf0Var.b != z) {
            yf0Var.b = z;
            lm lmVar = (lm) yf0Var.f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            lmVar.e(true, f);
            invalidate();
        }
    }

    public final void f(int i, String str) {
        yf0[] yf0VarArr = this.b;
        CharSequence charSequence = ((gn) yf0VarArr[i].e).i;
        if (charSequence != null && TextUtils.equals(charSequence.toString(), str)) {
            return;
        }
        ((gn) yf0VarArr[i].e).t(yw3.m(str, ((gn) yf0VarArr[i].e).a.getFontMetricsInt(), false, null, 0), false, true);
    }

    public final void g(int i, String str, boolean z) {
        yf0[] yf0VarArr = this.b;
        CharSequence charSequence = ((gn) yf0VarArr[i].d).i;
        if (charSequence != null && TextUtils.equals(charSequence.toString(), str)) {
            return;
        }
        ((gn) yf0VarArr[i].d).t(yw3.m(str, ((gn) yf0VarArr[i].d).a.getFontMetricsInt(), false, null, 0), z, true);
    }

    public int getBackgroundColor() {
        return this.j0;
    }

    public i3d getInstantViewLoader() {
        return null;
    }

    public int getTextColor() {
        return this.x;
    }

    public String getTitle() {
        CharSequence charSequence = ((gn) this.b[0].d).i;
        if (charSequence == null) {
            return "";
        }
        return charSequence.toString();
    }

    public final void h(boolean z) {
        float f;
        if (this.U == z) {
            return;
        }
        ValueAnimator valueAnimator = this.u0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.U = z;
        jt0 jt0Var = this.W;
        boolean z2 = false;
        jt0Var.setVisibility(0);
        float f2 = 0.0f;
        if (!this.v0 && !z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.N.c(true, f);
        float f3 = this.V;
        if (z) {
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
        this.u0 = ofFloat;
        ofFloat.addUpdateListener(new a2c(this, (byte) 24));
        this.u0.addListener(new d6a((byte) 17, this, z));
        this.u0.setInterpolator(q53.h);
        this.u0.setDuration(320L);
        this.u0.start();
        boolean z3 = !z;
        gl.Q3(this.P, z3, true);
        gl.Q3(this.S, z3, true);
        if (jt0Var.length() > 0 && this.U) {
            z2 = true;
        }
        gl.Q3(this.K, z2, true);
    }

    public final void i() {
        yf0[] yf0VarArr = this.b;
        yf0 yf0Var = yf0VarArr[0];
        yf0VarArr[0] = yf0VarArr[1];
        yf0VarArr[1] = yf0Var;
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
        if (this.f0) {
            i3 = gl.m;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, zo8.E(56.0f, i3, 1073741824));
    }

    public void setBackButton(boolean z) {
        float f;
        this.v0 = z;
        if (!this.U && !this.a0) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.N.c(true, f);
        }
    }

    public void setBackButtonCached(boolean z) {
        this.v0 = z;
    }

    public void setHasForward(boolean z) {
        this.p0 = z;
    }

    public void setHeight(int i) {
        if (this.G != i) {
            this.G = i;
            float pow = (float) Math.pow(i / gl.M(56.0f), 0.5d);
            this.H = pow;
            u1 u1Var = this.I;
            u1Var.setScaleX(pow);
            u1Var.setScaleY(this.H);
            u1Var.setTranslationX((1.0f - this.H) * gl.M(42.0f));
            u1Var.setTranslationY((1.0f - this.H) * gl.M(-12.0f));
            float f = this.H;
            u1 u1Var2 = this.J;
            u1Var2.setScaleX(f);
            u1Var2.setScaleY(this.H);
            u1Var2.setTranslationX((1.0f - this.H) * (-gl.M(42.0f)));
            u1Var2.setTranslationY((1.0f - this.H) * gl.M(-12.0f));
            this.e0.setTranslationY(this.G - gl.M(56.0f));
            invalidate();
        }
    }

    public void setIsLocal(boolean z) {
        this.r0 = z;
    }

    public void setIsTonsite(boolean z) {
        this.q0 = z;
    }

    public void setMenuColors(int i) {
        int i2;
        boolean z = false;
        if (emd.c(emd.b(i))[0] < 0.5d) {
            z = true;
        }
        int i3 = -1;
        if (z) {
            i2 = -16777216;
        } else {
            i2 = -1;
        }
        this.m0 = i2;
        if (!z) {
            i3 = -16777216;
        }
        this.n0 = i3;
        this.o0 = etb.p1(0.6f, i3);
    }

    public void setMenuListener(vhc vhcVar) {
        this.g0 = vhcVar;
    }

    public void setMenuType(int i) {
        if (this.h0 != i) {
            this.h0 = i;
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
