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
public final class ed6 extends FrameLayout implements RendererCommon.RendererEvents, jr7 {
    public long E;
    public m30 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final kk3 b;
    public esb c;
    public TextureView d;
    public kd6 e;
    public m81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final ne0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public ed6(Context context, int i) {
        super(context);
        this.a = i;
        ne0 ne0Var = new ne0(context);
        this.s = ne0Var;
        ne0Var.setAlpha(0.75f);
        addView(ne0Var, uxe.e(-1, -1, 119));
        kk3 kk3Var = new kk3(context);
        this.b = kk3Var;
        kk3Var.setAlpha(0.0f);
        kk3Var.setVisibility(8);
        addView(kk3Var, uxe.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                m81 m81Var = new m81(getContext());
                this.f = m81Var;
                addView(m81Var, indexOfChild, uxe.e(-1, -1, 119));
                kd6 kd6Var = new kd6(getContext(), new uh4(this, (byte) 14));
                this.e = kd6Var;
                addView(kd6Var, indexOfChild + 1, uxe.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, uxe.e(-1, -1, 119));
            esb esbVar = new esb(getContext());
            this.c = esbVar;
            esbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, uxe.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        kd6 kd6Var2 = this.e;
        int i4 = 8;
        if (kd6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            kd6Var2.setVisibility(i2);
            m81 m81Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            m81Var2.setVisibility(i3);
        }
        esb esbVar2 = this.c;
        if (esbVar2 == null) {
            esbVar2 = null;
        }
        if (esbVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            esbVar2.setVisibility(i);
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

    public final void a(dd6 dd6Var) {
        if (dd6Var instanceof dv9) {
            setStreamMode(true);
            ((dv9) dd6Var).L(this.e);
        } else if (dd6Var instanceof wu9) {
            setStreamMode(false);
            ((wu9) dd6Var).L(getSink());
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
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.H / 2.0f));
    }

    public final void c() {
        esb esbVar = this.c;
        if (esbVar != null) {
            esbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        im3 im3Var;
        if (this.I == z) {
            return;
        }
        this.I = z;
        kk3 kk3Var = this.b;
        int i = 0;
        kk3Var.setVisibility(0);
        o51 o51Var = (o51) kk3Var.d;
        ViewPropertyAnimator animate = kk3Var.animate();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(q53.h).setDuration(320L).withEndAction(new agc((byte) 23, this, z)).start();
        o51Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            im3Var = null;
        } else {
            im3Var = new im3(runnable, (byte) 5);
        }
        o51Var.setOnClickListener(im3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dd6 dd6Var;
        bd6 bd6Var;
        if (i == nr7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            m30 m30Var = this.F;
            if (m30Var != null && (dd6Var = (dd6) m30Var.b) != null && dd6Var.j() == longValue) {
                boolean p = ((dd6) this.F.b).p();
                if (((dd6) this.F.b).b()) {
                    dd6 dd6Var2 = (dd6) this.F.b;
                    Objects.requireNonNull(dd6Var2);
                    bd6Var = new bd6(dd6Var2, (byte) 9);
                } else {
                    bd6Var = null;
                }
                d(bd6Var, p);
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
        if (gl.m0) {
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
        if (gl.m0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.m30 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed6.e(long, m30):void");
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
            yo8.t(animate.alpha(f), q53.h, 320L);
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
                    this.f.setTranslationY((-this.H) / 2.0f);
                    b(this.e, measuredWidth, measuredHeight);
                    return;
                }
                return;
            }
            TextureView textureView = this.d;
            if (textureView != null) {
                esb esbVar = this.c;
                if (esbVar == null) {
                    esbVar = null;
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
                this.d.setTranslationY(m00.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
                b(esbVar, measuredWidth, measuredHeight);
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
            addView(view, uxe.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        esb esbVar = this.c;
        if (esbVar != null) {
            return esbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        esb esbVar = this.c;
        if (esbVar != null) {
            return esbVar;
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
        nr7.f(this.a).b(this, nr7.F2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        esb esbVar = this.c;
        if (esbVar != null) {
            esbVar.e();
        }
        nr7.f(this.a).n(this, nr7.F2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            m30 m30Var = this.F;
            if (m30Var != null && !m30Var.a) {
                m30Var.a = true;
                m30Var.m();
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
            esb esbVar = this.c;
            if (esbVar == null) {
                esbVar = null;
            }
            esbVar.layout(0, 0, esbVar.getMeasuredWidth(), esbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            kd6 kd6Var = this.e;
            kd6Var.layout(0, 0, kd6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.G = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            esb esbVar = this.c;
            if (esbVar != null) {
                esbVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.G = false;
            super.onMeasure(i, i2);
            esb esbVar2 = this.c;
            if (esbVar2 == null) {
                esbVar2 = null;
            }
            this.d.getLayoutParams().width = esbVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = esbVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            esb esbVar3 = this.c;
            if (esbVar3 != null) {
                esbVar3.f();
                return;
            }
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.G) {
            return;
        }
        super.requestLayout();
    }

    public void setAccount(int i) {
        if (this.a == i) {
            return;
        }
        if (isAttachedToWindow()) {
            nr7 f = nr7.f(this.a);
            int i2 = nr7.F2;
            f.n(this, i2);
            this.a = i;
            nr7.f(i).b(this, i2);
            return;
        }
        this.a = i;
    }

    public void setKeyboardOffset(float f) {
        this.H = f;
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
