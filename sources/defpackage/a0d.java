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
public abstract class a0d extends FrameLayout {
    public final uzc A0;
    public boolean B0;
    public int E;
    public final TextPaint F;
    public int G;
    public float H;
    public final u1 I;
    public final u1 J;
    public final ImageView K;
    public final hf0 L;
    public final ImageView M;
    public final gd0 N;
    public final hf0 O;
    public final ImageView P;
    public final yzc Q;
    public final hf0 R;
    public final ImageView S;
    public final hf0 T;
    public boolean U;
    public float V;
    public final xs0 W;
    public final RectF a;
    public boolean a0;
    public final of0[] b;
    public float b0;
    public float c;
    public final xs0 c0;
    public final float[] d;
    public int d0;
    public final boolean[] e;
    public final q56 e0;
    public final Paint[] f;
    public boolean f0;
    public gfc g0;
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
    public final zm3 s0;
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

    public a0d(Activity activity) {
        super(activity);
        this.a = new RectF();
        this.b = new of0[2];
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
        this.s0 = new zm3((byte) 7);
        final wt wtVar = (wt) this;
        this.A0 = new uzc(wtVar, (byte) 1);
        this.B0 = false;
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(18.33f));
        for (int i = 0; i < 2; i++) {
            this.f[i] = new Paint(1);
            this.h[i] = new Paint(1);
            this.n[i] = new Paint(1);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        addView(frameLayout, que.e(-1, 56, 87));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        addView(frameLayout2, que.e(-1, 56, 87));
        u1 u1Var = new u1((byte) 12, activity, false);
        this.I = u1Var;
        u1Var.setOrientation(0);
        addView(u1Var, que.e(-2, 56, 83));
        ImageView imageView = new ImageView(activity);
        this.M = imageView;
        imageView.setContentDescription(sc6.M0(2131754874, null));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        gd0 gd0Var = new gd0(false);
        this.N = gd0Var;
        gd0Var.k = 200.0f;
        gd0Var.c(false, 1.0f);
        imageView.setImageDrawable(gd0Var);
        hf0 f0 = pqb.f0(1090519039, 1, -1);
        this.O = f0;
        imageView.setBackground(f0);
        u1Var.addView(imageView, que.o(54, 56));
        u1 u1Var2 = new u1((byte) 13, activity, false);
        this.J = u1Var2;
        u1Var2.setOrientation(0);
        addView(u1Var2, que.e(-2, 56, 85));
        ImageView imageView2 = new ImageView(activity);
        this.P = imageView2;
        imageView2.setScaleType(scaleType);
        yzc yzcVar = new yzc(wtVar);
        this.Q = yzcVar;
        imageView2.setImageDrawable(yzcVar);
        yzcVar.a();
        hf0 f02 = pqb.f0(1090519039, 1, -1);
        this.R = f02;
        imageView2.setBackground(f02);
        u1Var2.addView(imageView2, que.o(54, 56));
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
                wt wtVar2 = wtVar;
                switch (b) {
                    case 0:
                        if (wtVar2.getParent() instanceof ViewGroup) {
                            u12 u12Var = new u12(wtVar2, (byte) 12);
                            gv5 I = gv5.I((ViewGroup) wtVar2.getParent(), null, wtVar2.S);
                            I.s = (short) 0;
                            I.V(wtVar2.n0, wtVar2.o0);
                            I.d0(0.0f, -gl.M(52.0f));
                            I.d0 = 200;
                            int v = pqb.v(wtVar2.m0, pqb.p1(0.1f, wtVar2.n0));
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
                            if (gl.B(wtVar2.m0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = wtVar2.h0;
                            if (i4 == 0) {
                                I.b(2131232273, sc6.M0(2131747515, null), (Runnable) u12Var.a(3), false);
                                I.b(2131232362, sc6.M0(2131745556, null), (Runnable) u12Var.a(1), false);
                                I.l(2131232371, sc6.M0(2131745179, null), (Runnable) u12Var.a(2), !wtVar2.r0);
                                I.b(2131232369, sc6.M0(2131745215, null), (Runnable) u12Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!wtVar2.q0) {
                                    I.b(2131232273, sc6.M0(2131747515, null), (Runnable) u12Var.a(3), false);
                                    I.k();
                                }
                                if (wtVar2.p0) {
                                    I.b(2131232066, sc6.M0(2131742544, null), (Runnable) u12Var.a(9), false);
                                }
                                m0d instantViewLoader = wtVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    I.b(2131231841, sc6.M0(2131747507, null), (Runnable) u12Var.a(10), false);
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
                                    ryc rycVar = new ryc(B, instantViewLoader, (byte) 5);
                                    instantViewLoader.m.add(rycVar);
                                    I.p = new ryc(instantViewLoader, rycVar, (byte) 8);
                                }
                                I.b(2131232349, sc6.M0(2131746059, null), (Runnable) u12Var.a(5), false);
                                I.b(2131232362, sc6.M0(2131745556, null), (Runnable) u12Var.a(1), false);
                                I.b(2131232359, sc6.M0(2131742565, null), (Runnable) u12Var.a(6), false);
                                I.b(2131232371, sc6.M0(2131745179, null), (Runnable) u12Var.a(2), false);
                                I.k();
                                if (!mwd.a(null).isEmpty()) {
                                    I.b(2131231926, sc6.M0(2131742543, null), (Runnable) u12Var.a(8), false);
                                }
                                I.b(2131231776, sc6.M0(2131742562, null), (Runnable) u12Var.a(7), false);
                                I.b(2131232369, sc6.M0(2131745215, null), (Runnable) u12Var.a(4), false);
                            }
                            I.p = new bva(wtVar2);
                            I.c0();
                            return;
                        }
                        return;
                    default:
                        wtVar2.W.setText("");
                        return;
                }
            }
        });
        hf0 f03 = pqb.f0(1090519039, 1, -1);
        this.T = f03;
        imageView3.setBackground(f03);
        imageView3.setContentDescription(sc6.M0(2131754834, "AccDescrMoreOptions"));
        u1Var2.addView(imageView3, que.o(54, 56));
        xs0 xs0Var = new xs0(activity, (byte) 6);
        this.W = xs0Var;
        xs0Var.setVisibility(8);
        xs0Var.setAlpha(0.0f);
        xs0Var.setTextSize(1, 18.0f);
        xs0Var.setSingleLine(true);
        xs0Var.setHint(sc6.M0(2131745556, null));
        xs0Var.setBackgroundResource(0);
        xs0Var.setCursorWidth(1.5f);
        xs0Var.setGravity(112);
        xs0Var.setClipToPadding(true);
        xs0Var.setPadding(gl.M(58.0f), 0, gl.M(112.0f), 0);
        xs0Var.setTranslationY(-gl.M(0.66f));
        xs0Var.setInputType(xs0Var.getInputType() | 524288);
        xs0Var.setImeOptions(33554435);
        xs0Var.setTextIsSelectable(false);
        xs0Var.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b = r2;
                wt wtVar2 = wtVar;
                switch (b) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            gl.u1(wtVar2.W);
                        }
                        return false;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = wtVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(wtVar2.c0.getText().toString());
                            }
                            wtVar2.k(false);
                        }
                        return false;
                }
            }
        });
        xs0Var.addTextChangedListener(new si6(wtVar, (byte) 29));
        frameLayout.addView(xs0Var, que.e(-1, -1, 119));
        xs0 xs0Var2 = new xs0(activity, (byte) 7);
        this.c0 = xs0Var2;
        xs0Var2.setVisibility(8);
        xs0Var2.setAlpha(0.0f);
        xs0Var2.setTextSize(1, 15.66f);
        xs0Var2.setSingleLine(true);
        this.d0 = kha.m0;
        xs0Var2.setHint(sc6.a0(null, null, 2131754344, ly9.a().a));
        xs0Var2.setBackgroundResource(0);
        xs0Var2.setCursorWidth(1.5f);
        xs0Var2.setGravity(112);
        xs0Var2.setInputType(xs0Var2.getInputType() | 524288);
        xs0Var2.setImeOptions(33554434);
        xs0Var2.setTextIsSelectable(false);
        xs0Var2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b = r2;
                wt wtVar2 = wtVar;
                switch (b) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            gl.u1(wtVar2.W);
                        }
                        return false;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = wtVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(wtVar2.c0.getText().toString());
                            }
                            wtVar2.k(false);
                        }
                        return false;
                }
            }
        });
        frameLayout2.addView(xs0Var2, que.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView4 = new ImageView(activity);
        this.K = imageView4;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231275);
        hf0 f04 = pqb.f0(1090519039, 1, -1);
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
                wt wtVar2 = wtVar;
                switch (b) {
                    case 0:
                        if (wtVar2.getParent() instanceof ViewGroup) {
                            u12 u12Var = new u12(wtVar2, (byte) 12);
                            gv5 I = gv5.I((ViewGroup) wtVar2.getParent(), null, wtVar2.S);
                            I.s = (short) 0;
                            I.V(wtVar2.n0, wtVar2.o0);
                            I.d0(0.0f, -gl.M(52.0f));
                            I.d0 = 200;
                            int v = pqb.v(wtVar2.m0, pqb.p1(0.1f, wtVar2.n0));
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
                            if (gl.B(wtVar2.m0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = wtVar2.h0;
                            if (i4 == 0) {
                                I.b(2131232273, sc6.M0(2131747515, null), (Runnable) u12Var.a(3), false);
                                I.b(2131232362, sc6.M0(2131745556, null), (Runnable) u12Var.a(1), false);
                                I.l(2131232371, sc6.M0(2131745179, null), (Runnable) u12Var.a(2), !wtVar2.r0);
                                I.b(2131232369, sc6.M0(2131745215, null), (Runnable) u12Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!wtVar2.q0) {
                                    I.b(2131232273, sc6.M0(2131747515, null), (Runnable) u12Var.a(3), false);
                                    I.k();
                                }
                                if (wtVar2.p0) {
                                    I.b(2131232066, sc6.M0(2131742544, null), (Runnable) u12Var.a(9), false);
                                }
                                m0d instantViewLoader = wtVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    I.b(2131231841, sc6.M0(2131747507, null), (Runnable) u12Var.a(10), false);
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
                                    ryc rycVar = new ryc(B, instantViewLoader, (byte) 5);
                                    instantViewLoader.m.add(rycVar);
                                    I.p = new ryc(instantViewLoader, rycVar, (byte) 8);
                                }
                                I.b(2131232349, sc6.M0(2131746059, null), (Runnable) u12Var.a(5), false);
                                I.b(2131232362, sc6.M0(2131745556, null), (Runnable) u12Var.a(1), false);
                                I.b(2131232359, sc6.M0(2131742565, null), (Runnable) u12Var.a(6), false);
                                I.b(2131232371, sc6.M0(2131745179, null), (Runnable) u12Var.a(2), false);
                                I.k();
                                if (!mwd.a(null).isEmpty()) {
                                    I.b(2131231926, sc6.M0(2131742543, null), (Runnable) u12Var.a(8), false);
                                }
                                I.b(2131231776, sc6.M0(2131742562, null), (Runnable) u12Var.a(7), false);
                                I.b(2131232369, sc6.M0(2131745215, null), (Runnable) u12Var.a(4), false);
                            }
                            I.p = new bva(wtVar2);
                            I.c0();
                            return;
                        }
                        return;
                    default:
                        wtVar2.W.setText("");
                        return;
                }
            }
        });
        addView(imageView4, que.e(54, 56, 85));
        q56 q56Var = new q56(activity);
        this.e0 = q56Var;
        q56Var.setPivotX(0.0f);
        q56Var.setPivotY(gl.M(2.0f));
        addView(q56Var, que.e(-1, 2, 87));
        setWillNotDraw(false);
        this.b[0] = new of0(wtVar);
        this.b[1] = new of0(wtVar);
        int i2 = pqb.Gl;
        d(pqb.w0(null, i2, false), false);
        setMenuColors(pqb.w0(null, i2, false));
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
            int p1 = pqb.p1((f3 - f5) * f3, 1610612736);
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
        int f2 = en2.f(f, -16777216, -1);
        this.h[i].setColor(pqb.v(i2, pqb.p1(gl.S1(0.07f, 0.2f, f), f2)));
        this.n[i].setColor(pqb.v(i2, pqb.p1(gl.S1(0.14f, 0.24f, f), f2)));
        of0[] of0VarArr = this.b;
        ((gn) of0VarArr[i].d).u(f2);
        of0VarArr[i].a = pqb.v(i2, pqb.p1(0.6f, f2));
        of0 of0Var = of0VarArr[i];
        ((gn) of0Var.e).u(en2.f(((lm) of0VarArr[i].f).c, of0Var.a, pqb.w0(null, pqb.q7, false)));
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
            int f4 = en2.f(f, -16777216, -1);
            this.x = f4;
            pqb.p1(0.55f, f4);
            this.j0 = i;
            this.y = en2.f(f, -1, -16777216);
            int f5 = en2.f(1.0f - f, -1, -16777216);
            this.E = f5;
            int i2 = this.y;
            o oVar = ((wt) this).C0;
            eb ebVar = oVar.j0;
            if (ebVar != null) {
                ebVar.c(i2, f5);
            }
            this.s.setColor(this.y);
            this.w.setColor(pqb.v(this.y, pqb.p1(gl.S1(0.07f, 0.2f, f), this.x)));
            int p1 = pqb.p1(0.6f, this.E);
            xs0 xs0Var = this.c0;
            xs0Var.setHintTextColor(p1);
            xs0Var.setTextColor(this.E);
            xs0Var.setCursorColor(this.E);
            xs0Var.setHandlesColor(this.E);
            this.e0.setProgressColor(pqb.w0(null, pqb.Il, false));
            int f6 = en2.f(this.b0, this.x, this.E);
            gd0 gd0Var = this.N;
            gd0Var.a(f6);
            gd0Var.b(en2.f(this.b0, this.x, this.E));
            int i3 = this.x;
            yzc yzcVar = this.Q;
            yzcVar.b.setColor(i3);
            yzcVar.invalidateSelf();
            int i4 = this.x;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            this.S.setColorFilter(new PorterDuffColorFilter(i4, mode));
            this.P.setColorFilter(new PorterDuffColorFilter(this.x, mode));
            this.K.setColorFilter(new PorterDuffColorFilter(this.x, mode));
            int v = pqb.v(i, pqb.p1(0.22f, this.x));
            this.k0 = v;
            pqb.F1(this.O, v, true);
            pqb.F1(this.R, this.k0, true);
            pqb.F1(this.T, this.k0, true);
            pqb.F1(this.L, this.k0, true);
            int p12 = pqb.p1(0.6f, this.x);
            xs0 xs0Var2 = this.W;
            xs0Var2.setHintTextColor(p12);
            xs0Var2.setTextColor(this.x);
            xs0Var2.setCursorColor(this.x);
            xs0Var2.setHandlesColor(this.x);
            sw swVar = oVar.L;
            if (swVar != null) {
                swVar.t();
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
                a0d a0dVar = a0d.this;
                a0dVar.c(en2.f(floatValue, a0dVar.i0, i), gl.S1(f2, f3, floatValue), false);
            }
        });
        this.l0.addListener(new zg4(this, i, f3, (byte) 2));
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
        of0[] of0VarArr = this.b;
        if (i5 < 0) {
            canvas.save();
            float width = (getWidth() * this.c) - (Utilities.l(this.c * 2.0f) * gl.M(30.0f));
            canvas.translate(right + width, f);
            of0VarArr[0].a(canvas, (left - right) - width, f2 - f, (1.0f - this.V) * (1.0f - this.c));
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
            of0VarArr[1].a(canvas, left - right, f3, (1.0f - this.b0) * (1.0f - this.V) * this.c);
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
        nv0 webView;
        int action = motionEvent.getAction();
        uzc uzcVar = this.A0;
        if (action == 0) {
            this.B0 = false;
            gl.r(uzcVar);
            if (motionEvent.getX() > this.I.getRight() && motionEvent.getX() < this.J.getLeft() && !this.U && !this.a0) {
                this.y0 = motionEvent.getX();
                motionEvent.getY();
                this.z0 = System.currentTimeMillis();
                gl.e3(uzcVar, ViewConfiguration.getLongPressTimeout() * 0.8f);
            }
        } else if (motionEvent.getAction() == 2 && ((float) (System.currentTimeMillis() - this.z0)) > ViewConfiguration.getLongPressTimeout() * 0.8f) {
            gl.r(uzcVar);
            this.B0 = true;
            m mVar = ((wt) this).C0.v0[0];
            float l = Utilities.l(mVar.getProgress() + ((motionEvent.getX() - this.y0) / (getWidth() * 0.8f)));
            if (!mVar.b() && mVar.e() && (webView = mVar.f.getWebView()) != null) {
                webView.setScrollProgress(l);
                mVar.M.d0();
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(uzcVar);
            this.z0 = 0L;
        }
        this.y0 = motionEvent.getX();
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i, boolean z) {
        float f;
        of0 of0Var = this.b[i];
        if (of0Var.b != z) {
            of0Var.b = z;
            lm lmVar = (lm) of0Var.f;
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
        of0[] of0VarArr = this.b;
        CharSequence charSequence = ((gn) of0VarArr[i].e).i;
        if (charSequence != null && TextUtils.equals(charSequence.toString(), str)) {
            return;
        }
        ((gn) of0VarArr[i].e).t(yv3.m(str, ((gn) of0VarArr[i].e).a.getFontMetricsInt(), false, null, 0), false, true);
    }

    public final void g(int i, String str, boolean z) {
        of0[] of0VarArr = this.b;
        CharSequence charSequence = ((gn) of0VarArr[i].d).i;
        if (charSequence != null && TextUtils.equals(charSequence.toString(), str)) {
            return;
        }
        ((gn) of0VarArr[i].d).t(yv3.m(str, ((gn) of0VarArr[i].d).a.getFontMetricsInt(), false, null, 0), z, true);
    }

    public int getBackgroundColor() {
        return this.j0;
    }

    public m0d getInstantViewLoader() {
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
        xs0 xs0Var = this.W;
        boolean z2 = false;
        xs0Var.setVisibility(0);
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
        ofFloat.addUpdateListener(new h2c(this, (byte) 20));
        this.u0.addListener(new t3a((byte) 17, this, z));
        this.u0.setInterpolator(t43.h);
        this.u0.setDuration(320L);
        this.u0.start();
        boolean z3 = !z;
        gl.Q3(this.P, z3, true);
        gl.Q3(this.S, z3, true);
        if (xs0Var.length() > 0 && this.U) {
            z2 = true;
        }
        gl.Q3(this.K, z2, true);
    }

    public final void i() {
        of0[] of0VarArr = this.b;
        of0 of0Var = of0VarArr[0];
        of0VarArr[0] = of0VarArr[1];
        of0VarArr[1] = of0Var;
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
        super.onMeasure(i, km8.E(56.0f, i3, 1073741824));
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
        if (rid.c(rid.b(i))[0] < 0.5d) {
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
        this.o0 = pqb.p1(0.6f, i3);
    }

    public void setMenuListener(gfc gfcVar) {
        this.g0 = gfcVar;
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
