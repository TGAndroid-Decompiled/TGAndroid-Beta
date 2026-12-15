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
public final class hr0 extends View {
    public final RectF E;
    public final RectF F;
    public final e61 G;
    public final RectF H;
    public final RectF I;
    public final e61 J;
    public final long K;
    public boolean L;
    public final gn M;
    public boolean N;
    public final gn O;
    public boolean P;
    public final gn Q;
    public final xub R;
    public final xub S;
    public final lp3 T;
    public xub U;
    public Drawable V;
    public Drawable W;
    public final Paint a;
    public RenderNode a0;
    public final Paint b;
    public final uz b0;
    public final Paint c;
    public Runnable c0;
    private final Path d;
    public Runnable d0;
    public final Paint e;
    public Runnable e0;
    private final Path f;
    public Object f0;
    public WebView g0;
    public final RectF h;
    public int h0;
    public final RectF n;
    public final e61 r;
    public final RectF s;
    public final RectF w;
    public final e61 x;
    public final RectF y;

    public hr0(Context context) {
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
        this.r = new e61((View) null);
        this.s = new RectF();
        this.w = new RectF();
        this.x = new e61(this);
        this.y = new RectF();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new e61(this);
        this.H = new RectF();
        this.I = new RectF();
        this.J = new e61(this);
        f73 f73Var = f73.h;
        this.M = new gn(this, 0L, 320L, f73Var);
        this.N = true;
        this.O = new gn(this, 0L, 420L, f73Var);
        this.P = false;
        this.Q = new gn(this, 0L, 420L, f73Var);
        this.T = new lp3((byte) 8);
        this.b0 = new uz(this, (byte) 24);
        this.K = System.currentTimeMillis();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.R = new xub(ki6.M0(2131753050, null), 13.0f, bm.o());
        this.S = new xub(ki6.M0(2131753049, null), 13.0f, bm.o());
        paint2.setPathEffect(new CornerPathEffect(bm.M(1.0f)));
        path.rewind();
        path.moveTo(-bm.O(1.33f), bm.O(0.16f));
        path.lineTo(-bm.O(1.33f), -bm.O(3.5f));
        path.lineTo(bm.O(1.33f), -bm.O(3.5f));
        path.lineTo(bm.O(1.33f), bm.O(0.16f));
        path.lineTo(bm.O(3.5f), bm.O(0.16f));
        path.lineTo(0.0f, bm.O(3.5f));
        path.lineTo(-bm.O(3.5f), bm.O(0.16f));
        path.close();
    }

    public final e61 a(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return this.r;
                }
                return this.J;
            }
            return this.G;
        }
        return this.x;
    }

    public final int b(MotionEvent motionEvent) {
        if (this.w.contains(motionEvent.getX(), motionEvent.getY())) {
            return 1;
        }
        if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
            return 2;
        }
        if (this.I.contains(motionEvent.getX(), motionEvent.getY())) {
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
        paint2.setStrokeWidth(bm.M(2.0f));
        this.d.rewind();
        RectF rectF = this.h;
        float width = (getWidth() - rectF.right) - bm.M(79.66f);
        float M2 = rectF.top + bm.M(8.0f);
        float width2 = (getWidth() - rectF.right) - bm.M(8.0f);
        float M3 = rectF.top + bm.M(38.0f);
        RectF rectF2 = this.y;
        rectF2.set(width, M2, width2, M3);
        float f6 = rectF2.left;
        float f7 = rectF2.top;
        float centerX = rectF2.centerX();
        float f8 = rectF2.bottom;
        RectF rectF3 = this.E;
        rectF3.set(f6, f7, centerX, f8);
        this.F.set(rectF3.left - bm.M(8.0f), rectF3.top - bm.M(8.0f), rectF3.right, rectF3.bottom + bm.M(8.0f));
        float centerX2 = rectF2.centerX();
        float f9 = rectF2.top;
        float f10 = rectF2.right;
        float f11 = rectF2.bottom;
        RectF rectF4 = this.H;
        rectF4.set(centerX2, f9, f10, f11);
        this.I.set(rectF4.left, rectF4.top - bm.M(8.0f), rectF4.right + bm.M(8.0f), rectF4.bottom + bm.M(8.0f));
        Path.Direction direction = Path.Direction.CW;
        this.d.addRoundRect(rectF2, bm.M(15.0f), bm.M(15.0f), direction);
        float d = this.M.d(this.L);
        float d2 = this.O.d(this.N);
        float M4 = (rectF2.left - bm.M(18.0f)) - (rectF.left + bm.M(38.0f));
        xub xubVar = this.U;
        if (xubVar == null) {
            f = 38.0f;
            M = 0.0f;
        } else {
            float f12 = xubVar.c;
            f = 38.0f;
            if (this.V != null) {
                f2 = 30.0f;
            } else {
                f2 = 12.0f;
            }
            M = f12 + bm.M(f2);
        }
        float min = Math.min(M4, M);
        float U1 = bm.U1(bm.U1(this.S.c, this.R.c, d) + bm.M(12.0f), min, d2);
        float M5 = rectF.left + bm.M(8.0f);
        float M6 = rectF.top + bm.M(8.0f);
        float M7 = rectF.left + bm.M(f) + U1;
        float M8 = rectF.top + bm.M(f);
        RectF rectF5 = this.n;
        rectF5.set(M5, M6, M7, M8);
        float f13 = rectF5.left;
        float f14 = rectF5.bottom;
        RectF rectF6 = this.s;
        rectF6.set(f13, rectF5.top, bm.M(30.0f) + f13, f14);
        RectF rectF7 = this.w;
        rectF7.set(rectF6);
        rectF7.right = bm.U1(rectF5.right, rectF6.left + bm.M(30.0f), d2);
        rectF7.inset(-bm.M(8.0f), -bm.M(8.0f));
        this.d.addRoundRect(rectF5, bm.M(15.0f), bm.M(15.0f), direction);
        Object obj = this.f0;
        Paint paint3 = this.a;
        if (obj != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && ((webView = this.g0) == null || webView.getLayerType() == 2)) {
            if (this.a0 == null) {
                RenderNode renderNode = new RenderNode("bot_fullscreen_blur");
                this.a0 = renderNode;
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(bm.M(18.0f), bm.M(18.0f), Shader.TileMode.CLAMP));
            }
            RenderNode f15 = ao0.f(this.f0);
            this.a0.setPosition(0, 0, o40.d(16.0f, f15.getWidth(), 1), Math.max(1, (int) Math.min(rectF.top + bm.M(46.0f), f15.getHeight())));
            RecordingCanvas beginRecording = this.a0.beginRecording();
            beginRecording.translate(-bm.M(8.0f), 0.0f);
            beginRecording.drawRenderNode(f15);
            this.a0.endRecording();
            canvas.save();
            canvas.clipPath(this.d);
            canvas.save();
            canvas.translate(bm.M(8.0f), 0.0f);
            canvas.drawRenderNode(this.a0);
            canvas.restore();
            paint3.setColor(gyb.p1(0.22f, -16777216));
            canvas.drawPaint(paint3);
            canvas.restore();
        } else {
            paint3.setColor(gyb.p1(0.35f, -16777216));
            canvas.drawPath(this.d, paint3);
        }
        canvas.save();
        canvas.translate(rectF6.centerX(), rectF6.centerY());
        e61 e61Var = this.x;
        float a = e61Var.a(0.1f);
        canvas.scale(a, a);
        canvas.translate((-bm.M(6.5f)) * d, 0.0f);
        float U12 = bm.U1(bm.M(4.66f), bm.M(5.5f), d);
        float f16 = -U12;
        canvas.drawLine(bm.U1(f16, 0.0f, d), bm.U1(f16, 0.0f, d), U12, U12, paint2);
        canvas.drawLine(bm.U1(f16, 0.0f, d), bm.U1(U12, 0.0f, d), U12, f16, paint2);
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        if (i > 0) {
            canvas.drawLine(0.0f, 0.0f, bm.M(11.6f) * d, 0.0f, paint2);
        }
        canvas.restore();
        Canvas canvas2 = canvas;
        canvas2.saveLayerAlpha((rectF5.left + bm.M(30.0f)) - bm.M(10.0f), rectF5.top, rectF5.right, rectF5.bottom, 255, 31);
        if (d2 > 0.0f && this.U != null) {
            canvas2.save();
            canvas2.translate(g37.z(1.0f, d2, min, rectF5.left + bm.M(30.0f)), rectF5.centerY());
            xub xubVar2 = this.U;
            float f17 = rectF5.right;
            if (this.V != null) {
                f5 = 30.0f;
            } else {
                f5 = 12.0f;
            }
            xubVar2.p = ((f17 - bm.M(f5)) - (rectF5.left + bm.M(30.0f))) + 2.0f;
            f4 = 1.0f;
            xubVar2.c(0.0f, 0.0f, d2, -1, canvas);
            f3 = d2;
            canvas2 = canvas;
            canvas2.translate(this.U.j() + bm.M(5.0f), 0.0f);
            int M9 = bm.M(16.0f);
            Drawable drawable = this.V;
            if (drawable != null) {
                drawable.setBounds(0, (-M9) / 2, M9, M9 / 2);
                this.V.setAlpha((int) (75.0f * f3));
                this.V.draw(canvas2);
            }
            Drawable drawable2 = this.W;
            if (drawable2 != null) {
                drawable2.setBounds(0, (-M9) / 2, M9, M9 / 2);
                this.W.setAlpha((int) (255.0f * f3));
                this.W.draw(canvas2);
            }
            RectF rectF8 = bm.P;
            rectF8.set((rectF5.left + bm.M(30.0f)) - bm.M(10.0f), rectF5.top, rectF5.left + bm.M(30.0f), rectF5.bottom);
            this.T.q(canvas2, rectF8, 2, 1.0f);
            canvas2.restore();
        } else {
            f3 = d2;
            f4 = 1.0f;
        }
        if (f3 < f4) {
            canvas2.save();
            float a2 = e61Var.a(0.1f);
            canvas2.scale(a2, a2, rectF6.centerX(), rectF6.centerY());
            float f18 = f4 - d;
            if (f18 > 0.0f) {
                this.S.c(((rectF6.left + bm.M(30.0f)) - (bm.M(12.0f) * d)) + (bm.M(32.0f) * f3), rectF6.centerY(), (f4 - f3) * f18, -1, canvas);
            }
            if (i > 0) {
                this.R.c((bm.M(12.0f) * f18) + rectF6.left + bm.M(30.0f) + (bm.M(32.0f) * f3), rectF6.centerY(), (f4 - f3) * d, -1, canvas);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
        canvas2.restore();
        canvas2.save();
        canvas2.translate(rectF3.centerX() + bm.M(2.0f), rectF3.centerY());
        float a3 = this.G.a(0.1f);
        canvas2.scale(a3, a3);
        float M10 = bm.M(6.0f);
        float M11 = bm.M(3.0f);
        float f19 = -M11;
        canvas2.drawLine(-M10, f19, 0.0f, M11, paint2);
        canvas.drawLine(0.0f, M11, M10, f19, paint2);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF4.centerX() + bm.M(f4), rectF4.centerY());
        float a4 = this.J.a(0.1f);
        canvas.scale(a4, a4);
        canvas.drawCircle(0.0f, -bm.M(5.0f), bm.M(1.66f), paint);
        canvas.drawCircle(0.0f, 0.0f, bm.M(1.66f), paint);
        canvas.drawCircle(0.0f, bm.M(5.0f), bm.M(1.66f), paint);
        float d3 = this.Q.d(this.P);
        if (d3 > 0.0f) {
            canvas.translate(-bm.O(8.166f), bm.O(3.5f));
            float f20 = (d3 * 0.5f) + 0.5f;
            canvas.scale(f20, f20);
            int p1 = gyb.p1(0.4f, -1);
            Paint paint4 = this.e;
            paint4.setColor(p1);
            canvas.drawPath(this.f, paint4);
            float currentTimeMillis = ((float) ((System.currentTimeMillis() - this.K) % 450)) / 450.0f;
            float f21 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-bm.M(5.0f), bm.U1(-bm.O(3.5f), bm.O(3.5f), currentTimeMillis), bm.M(5.0f), bm.U1(-bm.O(3.5f), bm.O(3.5f), f21));
            paint4.setColor(gyb.p1(f4, -1));
            canvas.drawPath(this.f, paint4);
            canvas.restore();
            if (f21 > f4) {
                canvas.save();
                canvas.clipRect(-bm.M(5.0f), bm.U1(-bm.O(3.5f), bm.O(3.5f), 0.0f), bm.M(5.0f), bm.U1(-bm.O(3.5f), bm.O(3.5f), f21 - f4));
                paint4.setColor(gyb.p1(f4, -1));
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
            a(this.h0).c(false);
            int b = b(motionEvent);
            this.h0 = b;
            a(b).c(true);
        } else if (motionEvent.getAction() == 2) {
            if (b(motionEvent) != this.h0) {
                this.h0 = 0;
                a(0).c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            int i = this.h0;
            if (i == 1 && (runnable3 = this.c0) != null) {
                runnable3.run();
            } else if (i == 2 && (runnable2 = this.d0) != null) {
                runnable2.run();
            } else if (i == 3 && (runnable = this.e0) != null) {
                runnable.run();
            }
            a(this.h0).c(false);
            this.h0 = 0;
        } else if (motionEvent.getAction() == 3) {
            a(this.h0).c(false);
            this.h0 = 0;
        }
        if (this.h0 != 0) {
            return true;
        }
        return false;
    }

    public void setBack(boolean z) {
        this.L = z;
        invalidate();
    }

    public void setDownloading(boolean z) {
        if (this.P == z) {
            return;
        }
        this.P = z;
        invalidate();
    }

    public void setInsets(RectF rectF) {
        this.h.set(rectF);
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnCollapseClickListener(Runnable runnable) {
        this.d0 = runnable;
    }

    public void setOnMenuClickListener(Runnable runnable) {
        this.e0 = runnable;
    }

    public void setParentRenderNode(Object obj) {
        this.f0 = obj;
    }

    public void setWebView(WebView webView) {
        this.g0 = webView;
    }

    public void setInsets(Rect rect) {
        this.h.set(rect);
    }
}
