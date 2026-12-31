package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
public final class mr0 extends View {
    public final RectF H;
    public final RectF I;
    public final a61 J;
    public final RectF K;
    public final RectF L;
    public final a61 M;
    public final long N;
    public boolean O;
    public final un P;
    public boolean Q;
    public final un R;
    public boolean S;
    public final un T;
    public final ore U;
    public final ore V;
    public final oh2 W;
    public final Paint a;
    public ore a0;
    public final Paint b;
    public Drawable b0;
    public final Paint c;
    public Drawable c0;
    private final Path d;
    public RenderNode d0;
    public final Paint e;
    public final mz e0;
    private final Path f;
    public Runnable f0;
    public Runnable g0;
    public final RectF h;
    public Runnable h0;
    public Object i0;
    public WebView j0;
    public int k0;
    public final RectF n;
    public final a61 r;
    public final RectF s;
    public final RectF w;
    public final a61 x;
    public final RectF y;

    public mr0(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Path();
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Path path = new Path();
        this.f = path;
        this.h = new RectF();
        this.n = new RectF();
        this.r = new a61((View) null);
        this.s = new RectF();
        this.w = new RectF();
        this.x = new a61(this);
        this.y = new RectF();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new a61(this);
        this.K = new RectF();
        this.L = new RectF();
        this.M = new a61(this);
        t43 t43Var = t43.h;
        this.P = new un(this, 0L, 320L, t43Var);
        this.Q = true;
        this.R = new un(this, 0L, 420L, t43Var);
        this.S = false;
        this.T = new un(this, 0L, 420L, t43Var);
        this.W = new oh2((byte) 20);
        this.e0 = new mz(this, (byte) 25);
        this.N = System.currentTimeMillis();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.U = new ore(rf6.M0(2131753018, null), 13.0f, pm.o());
        this.V = new ore(rf6.M0(2131753017, null), 13.0f, pm.o());
        paint2.setPathEffect(new CornerPathEffect(pm.M(1.0f)));
        path.rewind();
        path.moveTo(-pm.O(1.33f), pm.O(0.16f));
        path.lineTo(-pm.O(1.33f), -pm.O(3.5f));
        path.lineTo(pm.O(1.33f), -pm.O(3.5f));
        path.lineTo(pm.O(1.33f), pm.O(0.16f));
        path.lineTo(pm.O(3.5f), pm.O(0.16f));
        path.lineTo(0.0f, pm.O(3.5f));
        path.lineTo(-pm.O(3.5f), pm.O(0.16f));
        path.close();
    }

    public final a61 a(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return this.r;
                }
                return this.M;
            }
            return this.J;
        }
        return this.x;
    }

    public final int b(MotionEvent motionEvent) {
        if (this.w.contains(motionEvent.getX(), motionEvent.getY())) {
            return 1;
        }
        if (this.I.contains(motionEvent.getX(), motionEvent.getY())) {
            return 2;
        }
        if (this.L.contains(motionEvent.getX(), motionEvent.getY())) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float M;
        float f3;
        float f4;
        float f5;
        WebView webView;
        super.onDraw(canvas);
        Paint paint = this.b;
        paint.setColor(-1);
        Paint paint2 = this.c;
        paint2.setColor(-1);
        paint2.setStrokeWidth(pm.M(2.0f));
        this.d.rewind();
        RectF rectF = this.h;
        float width = (getWidth() - rectF.right) - pm.M(79.66f);
        float M2 = rectF.top + pm.M(8.0f);
        float width2 = (getWidth() - rectF.right) - pm.M(8.0f);
        float M3 = rectF.top + pm.M(38.0f);
        RectF rectF2 = this.y;
        rectF2.set(width, M2, width2, M3);
        float f6 = rectF2.left;
        float f7 = rectF2.top;
        float centerX = rectF2.centerX();
        float f8 = rectF2.bottom;
        RectF rectF3 = this.H;
        rectF3.set(f6, f7, centerX, f8);
        this.I.set(rectF3.left - pm.M(8.0f), rectF3.top - pm.M(8.0f), rectF3.right, rectF3.bottom + pm.M(8.0f));
        float centerX2 = rectF2.centerX();
        float f9 = rectF2.top;
        float f10 = rectF2.right;
        float f11 = rectF2.bottom;
        RectF rectF4 = this.K;
        rectF4.set(centerX2, f9, f10, f11);
        this.L.set(rectF4.left, rectF4.top - pm.M(8.0f), rectF4.right + pm.M(8.0f), rectF4.bottom + pm.M(8.0f));
        Path.Direction direction = Path.Direction.CW;
        this.d.addRoundRect(rectF2, pm.M(15.0f), pm.M(15.0f), direction);
        float e = this.P.e(this.O);
        float e2 = this.R.e(this.Q);
        float M4 = (rectF2.left - pm.M(18.0f)) - (rectF.left + pm.M(38.0f));
        ore oreVar = this.a0;
        if (oreVar == null) {
            f = 38.0f;
            M = 0.0f;
        } else {
            float f12 = oreVar.c;
            f = 38.0f;
            if (this.b0 != null) {
                f2 = 30.0f;
            } else {
                f2 = 12.0f;
            }
            M = f12 + pm.M(f2);
        }
        float min = Math.min(M4, M);
        float V1 = pm.V1(pm.V1(this.V.c, this.U.c, e) + pm.M(12.0f), min, e2);
        float M5 = rectF.left + pm.M(8.0f);
        float M6 = rectF.top + pm.M(8.0f);
        float M7 = rectF.left + pm.M(f) + V1;
        float M8 = rectF.top + pm.M(f);
        RectF rectF5 = this.n;
        rectF5.set(M5, M6, M7, M8);
        float f13 = rectF5.left;
        float f14 = rectF5.bottom;
        RectF rectF6 = this.s;
        rectF6.set(f13, rectF5.top, pm.M(30.0f) + f13, f14);
        RectF rectF7 = this.w;
        rectF7.set(rectF6);
        rectF7.right = pm.V1(rectF5.right, rectF6.left + pm.M(30.0f), e2);
        rectF7.inset(-pm.M(8.0f), -pm.M(8.0f));
        this.d.addRoundRect(rectF5, pm.M(15.0f), pm.M(15.0f), direction);
        Object obj = this.i0;
        Paint paint3 = this.a;
        if (obj != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && ((webView = this.j0) == null || webView.getLayerType() == 2)) {
            if (this.d0 == null) {
                RenderNode renderNode = new RenderNode("bot_fullscreen_blur");
                this.d0 = renderNode;
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(pm.M(18.0f), pm.M(18.0f), Shader.TileMode.CLAMP));
            }
            RenderNode h = jn0.h(this.i0);
            this.d0.setPosition(0, 0, c50.d(16.0f, h.getWidth(), 1), Math.max(1, (int) Math.min(rectF.top + pm.M(46.0f), h.getHeight())));
            RecordingCanvas beginRecording = this.d0.beginRecording();
            beginRecording.translate(-pm.M(8.0f), 0.0f);
            beginRecording.drawRenderNode(h);
            this.d0.endRecording();
            canvas.save();
            canvas.clipPath(this.d);
            canvas.save();
            canvas.translate(pm.M(8.0f), 0.0f);
            canvas.drawRenderNode(this.d0);
            canvas.restore();
            paint3.setColor(ave.q1(0.22f, -16777216));
            canvas.drawPaint(paint3);
            canvas.restore();
        } else {
            paint3.setColor(ave.q1(0.35f, -16777216));
            canvas.drawPath(this.d, paint3);
        }
        canvas.save();
        canvas.translate(rectF6.centerX(), rectF6.centerY());
        a61 a61Var = this.x;
        float a = a61Var.a(0.1f);
        canvas.scale(a, a);
        canvas.translate((-pm.M(6.5f)) * e, 0.0f);
        float V12 = pm.V1(pm.M(4.66f), pm.M(5.5f), e);
        float f15 = -V12;
        canvas.drawLine(pm.V1(f15, 0.0f, e), pm.V1(f15, 0.0f, e), V12, V12, paint2);
        canvas.drawLine(pm.V1(f15, 0.0f, e), pm.V1(V12, 0.0f, e), V12, f15, paint2);
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        if (i > 0) {
            canvas.drawLine(0.0f, 0.0f, pm.M(11.6f) * e, 0.0f, paint2);
        }
        canvas.restore();
        Canvas canvas2 = canvas;
        canvas2.saveLayerAlpha((rectF5.left + pm.M(30.0f)) - pm.M(10.0f), rectF5.top, rectF5.right, rectF5.bottom, 255, 31);
        if (e2 > 0.0f && this.a0 != null) {
            canvas2.save();
            canvas2.translate(dd8.u(1.0f, e2, min, rectF5.left + pm.M(30.0f)), rectF5.centerY());
            ore oreVar2 = this.a0;
            float f16 = rectF5.right;
            if (this.b0 != null) {
                f5 = 30.0f;
            } else {
                f5 = 12.0f;
            }
            oreVar2.p = ((f16 - pm.M(f5)) - (rectF5.left + pm.M(30.0f))) + 2.0f;
            f4 = 1.0f;
            oreVar2.c(0.0f, 0.0f, e2, -1, canvas);
            f3 = e2;
            canvas2 = canvas;
            canvas2.translate(this.a0.j() + pm.M(5.0f), 0.0f);
            int M9 = pm.M(16.0f);
            Drawable drawable = this.b0;
            if (drawable != null) {
                drawable.setBounds(0, (-M9) / 2, M9, M9 / 2);
                this.b0.setAlpha((int) (75.0f * f3));
                this.b0.draw(canvas2);
            }
            Drawable drawable2 = this.c0;
            if (drawable2 != null) {
                drawable2.setBounds(0, (-M9) / 2, M9, M9 / 2);
                this.c0.setAlpha((int) (255.0f * f3));
                this.c0.draw(canvas2);
            }
            RectF rectF8 = pm.P;
            rectF8.set((rectF5.left + pm.M(30.0f)) - pm.M(10.0f), rectF5.top, rectF5.left + pm.M(30.0f), rectF5.bottom);
            this.W.l(canvas2, rectF8, 2, 1.0f);
            canvas2.restore();
        } else {
            f3 = e2;
            f4 = 1.0f;
        }
        if (f3 < f4) {
            canvas2.save();
            float a2 = a61Var.a(0.1f);
            canvas2.scale(a2, a2, rectF6.centerX(), rectF6.centerY());
            float f17 = f4 - e;
            if (f17 > 0.0f) {
                this.V.c(((rectF6.left + pm.M(30.0f)) - (pm.M(12.0f) * e)) + (pm.M(32.0f) * f3), rectF6.centerY(), (f4 - f3) * f17, -1, canvas);
            }
            if (i > 0) {
                this.U.c((pm.M(12.0f) * f17) + rectF6.left + pm.M(30.0f) + (pm.M(32.0f) * f3), rectF6.centerY(), (f4 - f3) * e, -1, canvas);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
        canvas2.restore();
        canvas2.save();
        canvas2.translate(rectF3.centerX() + pm.M(2.0f), rectF3.centerY());
        float a3 = this.J.a(0.1f);
        canvas2.scale(a3, a3);
        float M10 = pm.M(6.0f);
        float M11 = pm.M(3.0f);
        float f18 = -M11;
        canvas2.drawLine(-M10, f18, 0.0f, M11, paint2);
        canvas.drawLine(0.0f, M11, M10, f18, paint2);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF4.centerX() + pm.M(f4), rectF4.centerY());
        float a4 = this.M.a(0.1f);
        canvas.scale(a4, a4);
        canvas.drawCircle(0.0f, -pm.M(5.0f), pm.M(1.66f), paint);
        canvas.drawCircle(0.0f, 0.0f, pm.M(1.66f), paint);
        canvas.drawCircle(0.0f, pm.M(5.0f), pm.M(1.66f), paint);
        float e3 = this.T.e(this.S);
        if (e3 > 0.0f) {
            canvas.translate(-pm.O(8.166f), pm.O(3.5f));
            float f19 = (e3 * 0.5f) + 0.5f;
            canvas.scale(f19, f19);
            int q1 = ave.q1(0.4f, -1);
            Paint paint4 = this.e;
            paint4.setColor(q1);
            canvas.drawPath(this.f, paint4);
            float currentTimeMillis = ((float) ((System.currentTimeMillis() - this.N) % 450)) / 450.0f;
            float f20 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-pm.M(5.0f), pm.V1(-pm.O(3.5f), pm.O(3.5f), currentTimeMillis), pm.M(5.0f), pm.V1(-pm.O(3.5f), pm.O(3.5f), f20));
            paint4.setColor(ave.q1(f4, -1));
            canvas.drawPath(this.f, paint4);
            canvas.restore();
            if (f20 > f4) {
                canvas.save();
                canvas.clipRect(-pm.M(5.0f), pm.V1(-pm.O(3.5f), pm.O(3.5f), 0.0f), pm.M(5.0f), pm.V1(-pm.O(3.5f), pm.O(3.5f), f20 - f4));
                paint4.setColor(ave.q1(f4, -1));
                canvas.drawPath(this.f, paint4);
                canvas.restore();
            }
            invalidate();
        }
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        if (motionEvent.getAction() == 0) {
            a(this.k0).c(false);
            int b = b(motionEvent);
            this.k0 = b;
            a(b).c(true);
        } else if (motionEvent.getAction() == 2) {
            if (b(motionEvent) != this.k0) {
                this.k0 = 0;
                a(0).c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            int i = this.k0;
            if (i == 1 && (runnable3 = this.f0) != null) {
                runnable3.run();
            } else if (i == 2 && (runnable2 = this.g0) != null) {
                runnable2.run();
            } else if (i == 3 && (runnable = this.h0) != null) {
                runnable.run();
            }
            a(this.k0).c(false);
            this.k0 = 0;
        } else if (motionEvent.getAction() == 3) {
            a(this.k0).c(false);
            this.k0 = 0;
        }
        if (this.k0 != 0) {
            return true;
        }
        return false;
    }

    public void setBack(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setDownloading(boolean z) {
        if (this.S == z) {
            return;
        }
        this.S = z;
        invalidate();
    }

    public void setInsets(RectF rectF) {
        this.h.set(rectF);
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.f0 = runnable;
    }

    public void setOnCollapseClickListener(Runnable runnable) {
        this.g0 = runnable;
    }

    public void setOnMenuClickListener(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setParentRenderNode(Object obj) {
        this.i0 = obj;
    }

    public void setWebView(WebView webView) {
        this.j0 = webView;
    }

    public void setInsets(Rect rect) {
        this.h.set(rect);
    }
}
