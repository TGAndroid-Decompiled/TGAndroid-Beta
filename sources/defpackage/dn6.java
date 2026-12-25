package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;
public final class dn6 extends FrameLayout implements RendererCommon.RendererEvents, r28 {
    public long H;
    public u50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final qp3 b;
    public g6c c;
    public TextureView d;
    public jn6 e;
    public cb1 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final yg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public dn6(Context context, int i) {
        super(context);
        this.a = i;
        yg0 yg0Var = new yg0(context);
        this.s = yg0Var;
        yg0Var.setAlpha(0.75f);
        addView(yg0Var, eff.e(-1, -1, 119));
        qp3 qp3Var = new qp3(context);
        this.b = qp3Var;
        qp3Var.setAlpha(0.0f);
        qp3Var.setVisibility(8);
        addView(qp3Var, eff.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                cb1 cb1Var = new cb1(getContext());
                this.f = cb1Var;
                addView(cb1Var, indexOfChild, eff.e(-1, -1, 119));
                jn6 jn6Var = new jn6(getContext(), new sp4(this, (byte) 15));
                this.e = jn6Var;
                addView(jn6Var, indexOfChild + 1, eff.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, eff.e(-1, -1, 119));
            g6c g6cVar = new g6c(getContext());
            this.c = g6cVar;
            g6cVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, eff.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        jn6 jn6Var2 = this.e;
        int i4 = 8;
        if (jn6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            jn6Var2.setVisibility(i2);
            cb1 cb1Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            cb1Var2.setVisibility(i3);
        }
        g6c g6cVar2 = this.c;
        if (g6cVar2 == null) {
            g6cVar2 = null;
        }
        if (g6cVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            g6cVar2.setVisibility(i);
            TextureView textureView2 = this.d;
            if (!z) {
                i4 = 0;
            }
            textureView2.setVisibility(i4);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(cn6 cn6Var) {
        if (cn6Var instanceof l7a) {
            setStreamMode(true);
            ((l7a) cn6Var).L(this.e);
        } else if (cn6Var instanceof e7a) {
            setStreamMode(false);
            ((e7a) cn6Var).L(getSink());
        }
    }

    public final void b(View view, int i, int i2) {
        float measuredWidth = view.getMeasuredWidth();
        float f = i;
        float measuredHeight = view.getMeasuredHeight();
        float f2 = i2;
        float max = Math.max(measuredWidth / f, measuredHeight / f2);
        view.setScaleX(max);
        view.setScaleY(max);
        view.setTranslationX((f - (measuredWidth * max)) / 2.0f);
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.K / 2.0f));
    }

    public final void c() {
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            g6cVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        or3 or3Var;
        if (this.L == z) {
            return;
        }
        this.L = z;
        qp3 qp3Var = this.b;
        int i = 0;
        qp3Var.setVisibility(0);
        d81 d81Var = (d81) qp3Var.d;
        ViewPropertyAnimator animate = qp3Var.animate();
        if (this.L) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(k93.h).setDuration(320L).withEndAction(new xuc((byte) 23, this, z)).start();
        d81Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            or3Var = null;
        } else {
            or3Var = new or3(runnable, (byte) 7);
        }
        d81Var.setOnClickListener(or3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cn6 cn6Var;
        an6 an6Var;
        if (i == v28.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            u50 u50Var = this.I;
            if (u50Var != null && (cn6Var = (cn6) u50Var.b) != null && cn6Var.j() == longValue) {
                boolean p = ((cn6) this.I.b).p();
                if (((cn6) this.I.b).b()) {
                    cn6 cn6Var2 = (cn6) this.I.b;
                    Objects.requireNonNull(cn6Var2);
                    an6Var = new an6(cn6Var2, (byte) 9);
                } else {
                    an6Var = null;
                }
                d(an6Var, p);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (cn.n0) {
            if (this.r) {
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(this.f.getX(), this.f.getY());
                    this.f.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            }
            TextureView textureView = this.d;
            if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                canvas.save();
                canvas.translate(this.d.getX(), this.d.getY());
                canvas.scale((this.d.getScaleX() * this.d.getWidth()) / bitmap.getWidth(), (this.d.getScaleY() * this.d.getHeight()) / bitmap.getHeight());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                return;
            }
            return;
        }
        super.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (cn.n0 && (view instanceof TextureView) && view.getVisibility() == 0) {
            TextureView textureView = (TextureView) view;
            Bitmap bitmap = textureView.getBitmap();
            if (bitmap != null) {
                canvas.save();
                canvas.translate(textureView.getX(), textureView.getY());
                canvas.scale((textureView.getScaleX() * textureView.getWidth()) / bitmap.getWidth(), (textureView.getScaleY() * textureView.getHeight()) / bitmap.getHeight());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                return true;
            }
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(long r27, defpackage.u50 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn6.e(long, u50):void");
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((!z && z2) || (textureView = getTextureView()) == null) {
            return;
        }
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = textureView.animate();
            if (z) {
                f = 1.0f;
            }
            k09.u(animate.alpha(f), k93.h, 320L);
            return;
        }
        textureView.animate().cancel();
        if (z) {
            f = 1.0f;
        }
        textureView.setAlpha(f);
    }

    public final void g() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (isAttachedToWindow() && measuredWidth > 0 && measuredHeight > 0) {
            if (this.r) {
                if (this.e != null) {
                    this.f.setTranslationY((-this.K) / 2.0f);
                    b(this.e, measuredWidth, measuredHeight);
                    return;
                }
                return;
            }
            TextureView textureView = this.d;
            if (textureView != null) {
                g6c g6cVar = this.c;
                if (g6cVar == null) {
                    g6cVar = null;
                }
                int measuredWidth2 = textureView.getMeasuredWidth();
                int measuredHeight2 = this.d.getMeasuredHeight();
                this.d.setPivotX(0.0f);
                this.d.setPivotY(0.0f);
                float f = measuredWidth;
                float f2 = measuredWidth2;
                float f3 = measuredHeight;
                float f4 = measuredHeight2;
                float max = Math.max(f / f2, f3 / f4);
                this.d.setScaleX(max);
                this.d.setScaleY(max);
                this.d.setTranslationX((f - (f2 * max)) / 2.0f);
                this.d.setTranslationY(y50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
                b(g6cVar, measuredWidth, measuredHeight);
            }
        }
    }

    public Bitmap getBitmap() {
        TextureView videoTextureView = getVideoTextureView();
        if (videoTextureView != null) {
            return videoTextureView.getBitmap();
        }
        return null;
    }

    public View getPlaceholderView() {
        if (this.w == null) {
            View view = new View(getContext());
            this.w = view;
            addView(view, eff.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            return g6cVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            return g6cVar;
        }
        return null;
    }

    public TextureView getVideoTextureView() {
        if (this.r) {
            return this.e;
        }
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        v28.f(this.a).b(this, v28.H2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            g6cVar.e();
        }
        v28.f(this.a).n(this, v28.H2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            u50 u50Var = this.I;
            if (u50Var != null && !u50Var.a) {
                u50Var.a = true;
                u50Var.m();
            }
            this.y = true;
        }
        f(true, true);
        Runnable runnable = this.x;
        if (runnable != null) {
            runnable.run();
            this.x = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.s.layout(0, 0, i5, i6);
        this.b.layout(0, 0, i5, i6);
        View view = this.w;
        if (view != null) {
            view.layout(0, 0, i5, i6);
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            textureView.layout(0, 0, textureView.getMeasuredWidth(), this.d.getMeasuredHeight());
            g6c g6cVar = this.c;
            if (g6cVar == null) {
                g6cVar = null;
            }
            g6cVar.layout(0, 0, g6cVar.getMeasuredWidth(), g6cVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            jn6 jn6Var = this.e;
            jn6Var.layout(0, 0, jn6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.J = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            g6c g6cVar = this.c;
            if (g6cVar != null) {
                g6cVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.J = false;
            super.onMeasure(i, i2);
            g6c g6cVar2 = this.c;
            if (g6cVar2 == null) {
                g6cVar2 = null;
            }
            this.d.getLayoutParams().width = g6cVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = g6cVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            g6c g6cVar3 = this.c;
            if (g6cVar3 != null) {
                g6cVar3.f();
                return;
            }
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.J) {
            return;
        }
        super.requestLayout();
    }

    public void setAccount(int i) {
        if (this.a == i) {
            return;
        }
        if (isAttachedToWindow()) {
            v28 f = v28.f(this.a);
            int i2 = v28.H2;
            f.n(this, i2);
            this.a = i;
            v28.f(i).b(this, i2);
            return;
        }
        this.a = i;
    }

    public void setKeyboardOffset(float f) {
        this.K = f;
        g();
    }

    public void setOnFirstFrameCallback(Runnable runnable) {
        this.x = runnable;
    }

    public void setSecure(boolean z) {
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
