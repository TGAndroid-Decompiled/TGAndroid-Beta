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
public abstract class l0d extends FrameLayout {
    public final e0d A0;
    public boolean B0;
    public int E;
    public final TextPaint F;
    public int G;
    public float H;
    public final u1 I;
    public final u1 J;
    public final ImageView K;
    public final hg0 L;
    public final ImageView M;
    public final ge0 N;
    public final hg0 O;
    public final ImageView P;
    public final i0d Q;
    public final hg0 R;
    public final ImageView S;
    public final hg0 T;
    public boolean U;
    public float V;
    public final wc W;
    public final RectF a;
    public boolean a0;
    public final og0[] b;
    public float b0;
    public float c;
    public final wc c0;
    public final float[] d;
    public int d0;
    public final boolean[] e;
    public final l66 e0;
    public final Paint[] f;
    public boolean f0;
    public rfc g0;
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
    public final wn3 s0;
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

    public l0d(Activity activity) {
        super(activity);
        this.a = new RectF();
        this.b = new og0[2];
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
        this.G = hm.L(56.0f);
        this.H = 1.0f;
        this.V = 0.0f;
        this.b0 = 0.0f;
        this.h0 = -1;
        this.s0 = new wn3((byte) 8);
        final wu wuVar = (wu) this;
        this.A0 = new e0d(wuVar, (byte) 1);
        this.B0 = false;
        textPaint.setTypeface(hm.o());
        textPaint.setTextSize(hm.L(18.33f));
        for (int i = 0; i < 2; i++) {
            this.f[i] = new Paint(1);
            this.h[i] = new Paint(1);
            this.n[i] = new Paint(1);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        addView(frameLayout, dve.e(-1, 56, 87));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        addView(frameLayout2, dve.e(-1, 56, 87));
        u1 u1Var = new u1((byte) 12, activity, false);
        this.I = u1Var;
        u1Var.setOrientation(0);
        addView(u1Var, dve.e(-2, 56, 83));
        ImageView imageView = new ImageView(activity);
        this.M = imageView;
        imageView.setContentDescription(nd6.M0(2131754874, null));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ge0 ge0Var = new ge0(false);
        this.N = ge0Var;
        ge0Var.k = 200.0f;
        ge0Var.c(false, 1.0f);
        imageView.setImageDrawable(ge0Var);
        hg0 f0 = brb.f0(1090519039, 1, -1);
        this.O = f0;
        imageView.setBackground(f0);
        u1Var.addView(imageView, dve.o(54, 56));
        u1 u1Var2 = new u1((byte) 13, activity, false);
        this.J = u1Var2;
        u1Var2.setOrientation(0);
        addView(u1Var2, dve.e(-2, 56, 85));
        ImageView imageView2 = new ImageView(activity);
        this.P = imageView2;
        imageView2.setScaleType(scaleType);
        i0d i0dVar = new i0d(wuVar);
        this.Q = i0dVar;
        imageView2.setImageDrawable(i0dVar);
        i0dVar.a();
        hg0 f02 = brb.f0(1090519039, 1, -1);
        this.R = f02;
        imageView2.setBackground(f02);
        u1Var2.addView(imageView2, dve.o(54, 56));
        ImageView imageView3 = new ImageView(activity);
        this.S = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231248);
        imageView3.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN));
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                boolean z;
                float f;
                View childAt;
                byte b = r2;
                wu wuVar2 = wuVar;
                switch (b) {
                    case 0:
                        if (wuVar2.getParent() instanceof ViewGroup) {
                            q22 q22Var = new q22(wuVar2, (byte) 12);
                            bw5 G = bw5.G((ViewGroup) wuVar2.getParent(), null, wuVar2.S);
                            G.s = (short) 0;
                            G.T(wuVar2.n0, wuVar2.o0);
                            G.b0(0.0f, -hm.L(52.0f));
                            G.Y = 200;
                            int v = brb.v(wuVar2.m0, brb.p1(0.1f, wuVar2.n0));
                            G.r0 = Integer.valueOf(v);
                            for (int i2 = 0; i2 < G.A.getChildCount(); i2++) {
                                if (i2 == G.A.getChildCount() - 1) {
                                    childAt = G.D;
                                } else {
                                    childAt = G.A.getChildAt(i2);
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
                            if (hm.B(wuVar2.m0) > 0.721f) {
                                G.Q(-1);
                                G.U(-986896);
                            } else {
                                G.Q(-14737633);
                                G.U(-15592942);
                            }
                            int i4 = wuVar2.h0;
                            if (i4 == 0) {
                                G.b(2131232271, nd6.M0(2131747491, null), (Runnable) q22Var.a(3), false);
                                G.b(2131232360, nd6.M0(2131745532, null), (Runnable) q22Var.a(1), false);
                                G.k(2131232369, nd6.M0(2131745155, null), (Runnable) q22Var.a(2), !wuVar2.r0);
                                G.b(2131232367, nd6.M0(2131745191, null), (Runnable) q22Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!wuVar2.q0) {
                                    G.b(2131232271, nd6.M0(2131747491, null), (Runnable) q22Var.a(3), false);
                                    G.j();
                                }
                                if (wuVar2.p0) {
                                    G.b(2131232064, nd6.M0(2131742520, null), (Runnable) q22Var.a(9), false);
                                }
                                x0d instantViewLoader = wuVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    G.b(2131231839, nd6.M0(2131747483, null), (Runnable) q22Var.a(10), false);
                                    a8 z2 = G.z();
                                    if (instantViewLoader.b() != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    z2.setEnabled(z);
                                    if (z2.isEnabled()) {
                                        f = 1.0f;
                                    } else {
                                        f = 0.5f;
                                    }
                                    z2.setAlpha(f);
                                    hzc hzcVar = new hzc(z2, instantViewLoader, (byte) 3);
                                    instantViewLoader.m.add(hzcVar);
                                    G.p = new hzc(instantViewLoader, hzcVar, (byte) 6);
                                }
                                G.b(2131232347, nd6.M0(2131746035, null), (Runnable) q22Var.a(5), false);
                                G.b(2131232360, nd6.M0(2131745532, null), (Runnable) q22Var.a(1), false);
                                G.b(2131232357, nd6.M0(2131742541, null), (Runnable) q22Var.a(6), false);
                                G.b(2131232369, nd6.M0(2131745155, null), (Runnable) q22Var.a(2), false);
                                G.j();
                                if (!dxd.a(null).isEmpty()) {
                                    G.b(2131231924, nd6.M0(2131742519, null), (Runnable) q22Var.a(8), false);
                                }
                                G.b(2131231774, nd6.M0(2131742538, null), (Runnable) q22Var.a(7), false);
                                G.b(2131232367, nd6.M0(2131745191, null), (Runnable) q22Var.a(4), false);
                            }
                            G.p = new jva(wuVar2);
                            G.a0();
                            return;
                        }
                        return;
                    default:
                        wuVar2.W.setText("");
                        return;
                }
            }
        });
        hg0 f03 = brb.f0(1090519039, 1, -1);
        this.T = f03;
        imageView3.setBackground(f03);
        imageView3.setContentDescription(nd6.M0(2131754834, "AccDescrMoreOptions"));
        u1Var2.addView(imageView3, dve.o(54, 56));
        wc wcVar = new wc(activity, (byte) 7);
        this.W = wcVar;
        wcVar.setVisibility(8);
        wcVar.setAlpha(0.0f);
        wcVar.setTextSize(1, 18.0f);
        wcVar.setSingleLine(true);
        wcVar.setHint(nd6.M0(2131745532, null));
        wcVar.setBackgroundResource(0);
        wcVar.setCursorWidth(1.5f);
        wcVar.setGravity(112);
        wcVar.setClipToPadding(true);
        wcVar.setPadding(hm.L(58.0f), 0, hm.L(112.0f), 0);
        wcVar.setTranslationY(-hm.L(0.66f));
        wcVar.setInputType(wcVar.getInputType() | 524288);
        wcVar.setImeOptions(33554435);
        wcVar.setTextIsSelectable(false);
        wcVar.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b = r2;
                wu wuVar2 = wuVar;
                switch (b) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            hm.t1(wuVar2.W);
                        }
                        return false;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = wuVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(wuVar2.c0.getText().toString());
                            }
                            wuVar2.k(false);
                        }
                        return false;
                }
            }
        });
        wcVar.addTextChangedListener(new j0d(wuVar, (byte) 0));
        frameLayout.addView(wcVar, dve.e(-1, -1, 119));
        wc wcVar2 = new wc(activity, (byte) 8);
        this.c0 = wcVar2;
        wcVar2.setVisibility(8);
        wcVar2.setAlpha(0.0f);
        wcVar2.setTextSize(1, 15.66f);
        wcVar2.setSingleLine(true);
        this.d0 = rha.m0;
        wcVar2.setHint(nd6.a0(null, null, 2131754344, ty9.a().a));
        wcVar2.setBackgroundResource(0);
        wcVar2.setCursorWidth(1.5f);
        wcVar2.setGravity(112);
        wcVar2.setInputType(wcVar2.getInputType() | 524288);
        wcVar2.setImeOptions(33554434);
        wcVar2.setTextIsSelectable(false);
        wcVar2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b = r2;
                wu wuVar2 = wuVar;
                switch (b) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            hm.t1(wuVar2.W);
                        }
                        return false;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = wuVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(wuVar2.c0.getText().toString());
                            }
                            wuVar2.k(false);
                        }
                        return false;
                }
            }
        });
        frameLayout2.addView(wcVar2, dve.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView4 = new ImageView(activity);
        this.K = imageView4;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231273);
        hg0 f04 = brb.f0(1090519039, 1, -1);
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
                wu wuVar2 = wuVar;
                switch (b) {
                    case 0:
                        if (wuVar2.getParent() instanceof ViewGroup) {
                            q22 q22Var = new q22(wuVar2, (byte) 12);
                            bw5 G = bw5.G((ViewGroup) wuVar2.getParent(), null, wuVar2.S);
                            G.s = (short) 0;
                            G.T(wuVar2.n0, wuVar2.o0);
                            G.b0(0.0f, -hm.L(52.0f));
                            G.Y = 200;
                            int v = brb.v(wuVar2.m0, brb.p1(0.1f, wuVar2.n0));
                            G.r0 = Integer.valueOf(v);
                            for (int i2 = 0; i2 < G.A.getChildCount(); i2++) {
                                if (i2 == G.A.getChildCount() - 1) {
                                    childAt = G.D;
                                } else {
                                    childAt = G.A.getChildAt(i2);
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
                            if (hm.B(wuVar2.m0) > 0.721f) {
                                G.Q(-1);
                                G.U(-986896);
                            } else {
                                G.Q(-14737633);
                                G.U(-15592942);
                            }
                            int i4 = wuVar2.h0;
                            if (i4 == 0) {
                                G.b(2131232271, nd6.M0(2131747491, null), (Runnable) q22Var.a(3), false);
                                G.b(2131232360, nd6.M0(2131745532, null), (Runnable) q22Var.a(1), false);
                                G.k(2131232369, nd6.M0(2131745155, null), (Runnable) q22Var.a(2), !wuVar2.r0);
                                G.b(2131232367, nd6.M0(2131745191, null), (Runnable) q22Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!wuVar2.q0) {
                                    G.b(2131232271, nd6.M0(2131747491, null), (Runnable) q22Var.a(3), false);
                                    G.j();
                                }
                                if (wuVar2.p0) {
                                    G.b(2131232064, nd6.M0(2131742520, null), (Runnable) q22Var.a(9), false);
                                }
                                x0d instantViewLoader = wuVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    G.b(2131231839, nd6.M0(2131747483, null), (Runnable) q22Var.a(10), false);
                                    a8 z2 = G.z();
                                    if (instantViewLoader.b() != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    z2.setEnabled(z);
                                    if (z2.isEnabled()) {
                                        f = 1.0f;
                                    } else {
                                        f = 0.5f;
                                    }
                                    z2.setAlpha(f);
                                    hzc hzcVar = new hzc(z2, instantViewLoader, (byte) 3);
                                    instantViewLoader.m.add(hzcVar);
                                    G.p = new hzc(instantViewLoader, hzcVar, (byte) 6);
                                }
                                G.b(2131232347, nd6.M0(2131746035, null), (Runnable) q22Var.a(5), false);
                                G.b(2131232360, nd6.M0(2131745532, null), (Runnable) q22Var.a(1), false);
                                G.b(2131232357, nd6.M0(2131742541, null), (Runnable) q22Var.a(6), false);
                                G.b(2131232369, nd6.M0(2131745155, null), (Runnable) q22Var.a(2), false);
                                G.j();
                                if (!dxd.a(null).isEmpty()) {
                                    G.b(2131231924, nd6.M0(2131742519, null), (Runnable) q22Var.a(8), false);
                                }
                                G.b(2131231774, nd6.M0(2131742538, null), (Runnable) q22Var.a(7), false);
                                G.b(2131232367, nd6.M0(2131745191, null), (Runnable) q22Var.a(4), false);
                            }
                            G.p = new jva(wuVar2);
                            G.a0();
                            return;
                        }
                        return;
                    default:
                        wuVar2.W.setText("");
                        return;
                }
            }
        });
        addView(imageView4, dve.e(54, 56, 85));
        l66 l66Var = new l66(activity);
        this.e0 = l66Var;
        l66Var.setPivotX(0.0f);
        l66Var.setPivotY(hm.L(2.0f));
        addView(l66Var, dve.e(-1, 2, 87));
        setWillNotDraw(false);
        this.b[0] = new og0(wuVar);
        this.b[1] = new og0(wuVar);
        int i2 = brb.Gl;
        d(brb.w0(null, i2, false), false);
        setMenuColors(brb.w0(null, i2, false));
    }

    public final void a(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float max = Math.max(hm.L(0.66f), 1);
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
            int p1 = brb.p1((f3 - f5) * f3, 1610612736);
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
        if (hm.B(i2) <= 0.721f) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int f2 = co2.f(f, -16777216, -1);
        this.h[i].setColor(brb.v(i2, brb.p1(hm.R1(0.07f, 0.2f, f), f2)));
        this.n[i].setColor(brb.v(i2, brb.p1(hm.R1(0.14f, 0.24f, f), f2)));
        og0[] og0VarArr = this.b;
        ((io) og0VarArr[i].d).u(f2);
        og0VarArr[i].a = brb.v(i2, brb.p1(0.6f, f2));
        og0 og0Var = og0VarArr[i];
        ((io) og0Var.e).u(co2.f(((mn) og0VarArr[i].f).c, og0Var.a, brb.w0(null, brb.q7, false)));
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
                if (hm.B(i) <= 0.721f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
            }
            int f4 = co2.f(f, -16777216, -1);
            this.x = f4;
            brb.p1(0.55f, f4);
            this.j0 = i;
            this.y = co2.f(f, -1, -16777216);
            int f5 = co2.f(1.0f - f, -1, -16777216);
            this.E = f5;
            int i2 = this.y;
            o oVar = ((wu) this).C0;
            fb fbVar = oVar.j0;
            if (fbVar != null) {
                fbVar.c(i2, f5);
            }
            this.s.setColor(this.y);
            this.w.setColor(brb.v(this.y, brb.p1(hm.R1(0.07f, 0.2f, f), this.x)));
            int p1 = brb.p1(0.6f, this.E);
            wc wcVar = this.c0;
            wcVar.setHintTextColor(p1);
            wcVar.setTextColor(this.E);
            wcVar.setCursorColor(this.E);
            wcVar.setHandlesColor(this.E);
            this.e0.setProgressColor(brb.w0(null, brb.Il, false));
            int f6 = co2.f(this.b0, this.x, this.E);
            ge0 ge0Var = this.N;
            ge0Var.a(f6);
            ge0Var.b(co2.f(this.b0, this.x, this.E));
            int i3 = this.x;
            i0d i0dVar = this.Q;
            i0dVar.b.setColor(i3);
            i0dVar.invalidateSelf();
            int i4 = this.x;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            this.S.setColorFilter(new PorterDuffColorFilter(i4, mode));
            this.P.setColorFilter(new PorterDuffColorFilter(this.x, mode));
            this.K.setColorFilter(new PorterDuffColorFilter(this.x, mode));
            int v = brb.v(i, brb.p1(0.22f, this.x));
            this.k0 = v;
            brb.F1(this.O, v, true);
            brb.F1(this.R, this.k0, true);
            brb.F1(this.T, this.k0, true);
            brb.F1(this.L, this.k0, true);
            int p12 = brb.p1(0.6f, this.x);
            wc wcVar2 = this.W;
            wcVar2.setHintTextColor(p12);
            wcVar2.setTextColor(this.x);
            wcVar2.setCursorColor(this.x);
            wcVar2.setHandlesColor(this.x);
            sx sxVar = oVar.L;
            if (sxVar != null) {
                sxVar.u();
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
        if (hm.B(i5) <= 0.721f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        if (hm.B(i) > 0.721f) {
            f3 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l0 = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                l0d l0dVar = l0d.this;
                l0dVar.c(co2.f(floatValue, l0dVar.i0, i), hm.R1(f2, f3, floatValue), false);
            }
        });
        this.l0.addListener(new hh4(this, i, f3, (byte) 2));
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
            i = hm.m;
        } else {
            i = 0;
        }
        a(i + this.G, 1.0f, canvas, this.t0);
        float right = this.I.getRight();
        float left = this.J.getLeft();
        boolean z = this.f0;
        if (z) {
            i2 = hm.m;
        } else {
            i2 = 0;
        }
        float f = i2;
        if (z) {
            i3 = hm.m;
        } else {
            i3 = 0;
        }
        float f2 = i3 + this.G;
        int i5 = (this.c > 1.0f ? 1 : (this.c == 1.0f ? 0 : -1));
        og0[] og0VarArr = this.b;
        if (i5 < 0) {
            canvas.save();
            float width = (getWidth() * this.c) - (Utilities.l(this.c * 2.0f) * hm.L(30.0f));
            canvas.translate(right + width, f);
            og0VarArr[0].a(canvas, (left - right) - width, f2 - f, (1.0f - this.V) * (1.0f - this.c));
            canvas.restore();
        }
        if (this.c > 0.0f) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.c, getHeight());
            canvas.translate(right, f);
            canvas.translate((1.0f - this.c) * hm.L(-12.0f), 0.0f);
            float R1 = hm.R1(1.0f, 0.5f, 1.0f - this.c);
            float f3 = f2 - f;
            canvas.scale(R1, R1, 0.0f, f3 / 2.0f);
            og0VarArr[1].a(canvas, left - right, f3, (1.0f - this.b0) * (1.0f - this.V) * this.c);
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
                i4 = hm.m;
            }
            canvas.drawRect(0.0f, 0.0f, width2, i4 + this.G, paint);
            paint.setAlpha(alpha);
            float f4 = (f + f2) / 2.0f;
            float L = hm.L(42.0f) / 2.0f;
            rectF.set(hm.L(6.0f), f4 - L, hm.R1(left, getWidth() - hm.L(6.0f), this.b0), f4 + L);
            Paint paint2 = this.w;
            int alpha2 = paint2.getAlpha();
            paint2.setAlpha((int) (alpha2 * this.b0));
            canvas.drawRoundRect(rectF, hm.L(50.0f), hm.L(50.0f), paint2);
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
        mw0 webView;
        int action = motionEvent.getAction();
        e0d e0dVar = this.A0;
        if (action == 0) {
            this.B0 = false;
            hm.r(e0dVar);
            if (motionEvent.getX() > this.I.getRight() && motionEvent.getX() < this.J.getLeft() && !this.U && !this.a0) {
                this.y0 = motionEvent.getX();
                motionEvent.getY();
                this.z0 = System.currentTimeMillis();
                hm.d3(e0dVar, ViewConfiguration.getLongPressTimeout() * 0.8f);
            }
        } else if (motionEvent.getAction() == 2 && ((float) (System.currentTimeMillis() - this.z0)) > ViewConfiguration.getLongPressTimeout() * 0.8f) {
            hm.r(e0dVar);
            this.B0 = true;
            m mVar = ((wu) this).C0.v0[0];
            float l = Utilities.l(mVar.getProgress() + ((motionEvent.getX() - this.y0) / (getWidth() * 0.8f)));
            if (!mVar.b() && mVar.e() && (webView = mVar.f.getWebView()) != null) {
                webView.setScrollProgress(l);
                mVar.M.d0();
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hm.r(e0dVar);
            this.z0 = 0L;
        }
        this.y0 = motionEvent.getX();
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i, boolean z) {
        float f;
        og0 og0Var = this.b[i];
        if (og0Var.b != z) {
            og0Var.b = z;
            mn mnVar = (mn) og0Var.f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            mnVar.e(true, f);
            invalidate();
        }
    }

    public final void f(int i, String str) {
        og0[] og0VarArr = this.b;
        CharSequence charSequence = ((io) og0VarArr[i].e).i;
        if (charSequence != null && TextUtils.equals(charSequence.toString(), str)) {
            return;
        }
        ((io) og0VarArr[i].e).t(uw3.m(str, ((io) og0VarArr[i].e).a.getFontMetricsInt(), false, null, 0), false, true);
    }

    public final void g(int i, String str, boolean z) {
        og0[] og0VarArr = this.b;
        CharSequence charSequence = ((io) og0VarArr[i].d).i;
        if (charSequence != null && TextUtils.equals(charSequence.toString(), str)) {
            return;
        }
        ((io) og0VarArr[i].d).t(uw3.m(str, ((io) og0VarArr[i].d).a.getFontMetricsInt(), false, null, 0), z, true);
    }

    public int getBackgroundColor() {
        return this.j0;
    }

    public x0d getInstantViewLoader() {
        return null;
    }

    public int getTextColor() {
        return this.x;
    }

    public String getTitle() {
        CharSequence charSequence = ((io) this.b[0].d).i;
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
        wc wcVar = this.W;
        boolean z2 = false;
        wcVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new w1c(this, (byte) 22));
        this.u0.addListener(new b4a((byte) 17, this, z));
        this.u0.setInterpolator(r53.h);
        this.u0.setDuration(320L);
        this.u0.start();
        boolean z3 = !z;
        hm.P3(this.P, z3, true);
        hm.P3(this.S, z3, true);
        if (wcVar.length() > 0 && this.U) {
            z2 = true;
        }
        hm.P3(this.K, z2, true);
    }

    public final void i() {
        og0[] og0VarArr = this.b;
        og0 og0Var = og0VarArr[0];
        og0VarArr[0] = og0VarArr[1];
        og0VarArr[1] = og0Var;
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
            i3 = hm.m;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, um8.E(56.0f, i3, 1073741824));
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
            float pow = (float) Math.pow(i / hm.L(56.0f), 0.5d);
            this.H = pow;
            u1 u1Var = this.I;
            u1Var.setScaleX(pow);
            u1Var.setScaleY(this.H);
            u1Var.setTranslationX((1.0f - this.H) * hm.L(42.0f));
            u1Var.setTranslationY((1.0f - this.H) * hm.L(-12.0f));
            float f = this.H;
            u1 u1Var2 = this.J;
            u1Var2.setScaleX(f);
            u1Var2.setScaleY(this.H);
            u1Var2.setTranslationX((1.0f - this.H) * (-hm.L(42.0f)));
            u1Var2.setTranslationY((1.0f - this.H) * hm.L(-12.0f));
            this.e0.setTranslationY(this.G - hm.L(56.0f));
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
        if (tjd.c(tjd.b(i))[0] < 0.5d) {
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
        this.o0 = brb.p1(0.6f, i3);
    }

    public void setMenuListener(rfc rfcVar) {
        this.g0 = rfcVar;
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
