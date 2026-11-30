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
public final class gc6 extends FrameLayout implements RendererCommon.RendererEvents, hq7 {
    public long E;
    public c30 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final rj3 b;
    public zqb c;
    public TextureView d;
    public mc6 e;
    public b81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final de0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public gc6(Context context, int i) {
        super(context);
        this.a = i;
        de0 de0Var = new de0(context);
        this.s = de0Var;
        de0Var.setAlpha(0.75f);
        addView(de0Var, rwe.e(-1, -1, 119));
        rj3 rj3Var = new rj3(context);
        this.b = rj3Var;
        rj3Var.setAlpha(0.0f);
        rj3Var.setVisibility(8);
        addView(rj3Var, rwe.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                b81 b81Var = new b81(getContext());
                this.f = b81Var;
                addView(b81Var, indexOfChild, rwe.e(-1, -1, 119));
                mc6 mc6Var = new mc6(getContext(), new bj4(this, (byte) 12));
                this.e = mc6Var;
                addView(mc6Var, indexOfChild + 1, rwe.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, rwe.e(-1, -1, 119));
            zqb zqbVar = new zqb(getContext());
            this.c = zqbVar;
            zqbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, rwe.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        mc6 mc6Var2 = this.e;
        int i4 = 8;
        if (mc6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            mc6Var2.setVisibility(i2);
            b81 b81Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            b81Var2.setVisibility(i3);
        }
        zqb zqbVar2 = this.c;
        if (zqbVar2 == null) {
            zqbVar2 = null;
        }
        if (zqbVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            zqbVar2.setVisibility(i);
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

    public final void a(fc6 fc6Var) {
        if (fc6Var instanceof bu9) {
            setStreamMode(true);
            ((bu9) fc6Var).L(this.e);
        } else if (fc6Var instanceof ut9) {
            setStreamMode(false);
            ((ut9) fc6Var).L(getSink());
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
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            zqbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        ql3 ql3Var;
        if (this.I == z) {
            return;
        }
        this.I = z;
        rj3 rj3Var = this.b;
        int i = 0;
        rj3Var.setVisibility(0);
        d51 d51Var = (d51) rj3Var.d;
        ViewPropertyAnimator animate = rj3Var.animate();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(v43.h).setDuration(320L).withEndAction(new vec((byte) 23, this, z)).start();
        d51Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            ql3Var = null;
        } else {
            ql3Var = new ql3(runnable, (byte) 5);
        }
        d51Var.setOnClickListener(ql3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fc6 fc6Var;
        dc6 dc6Var;
        if (i == lq7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            c30 c30Var = this.F;
            if (c30Var != null && (fc6Var = (fc6) c30Var.b) != null && fc6Var.j() == longValue) {
                boolean p = ((fc6) this.F.b).p();
                if (((fc6) this.F.b).b()) {
                    fc6 fc6Var2 = (fc6) this.F.b;
                    Objects.requireNonNull(fc6Var2);
                    dc6Var = new dc6(fc6Var2, (byte) 9);
                } else {
                    dc6Var = null;
                }
                d(dc6Var, p);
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
        if (hl.m0) {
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
        if (hl.m0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.c30 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc6.e(long, c30):void");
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
            tn8.t(animate.alpha(f), v43.h, 320L);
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
                zqb zqbVar = this.c;
                if (zqbVar == null) {
                    zqbVar = null;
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
                this.d.setTranslationY(b00.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
                b(zqbVar, measuredWidth, measuredHeight);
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
            addView(view, rwe.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            return zqbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            return zqbVar;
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
        lq7.f(this.a).b(this, lq7.F2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            zqbVar.e();
        }
        lq7.f(this.a).n(this, lq7.F2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            c30 c30Var = this.F;
            if (c30Var != null && !c30Var.a) {
                c30Var.a = true;
                c30Var.m();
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
            zqb zqbVar = this.c;
            if (zqbVar == null) {
                zqbVar = null;
            }
            zqbVar.layout(0, 0, zqbVar.getMeasuredWidth(), zqbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            mc6 mc6Var = this.e;
            mc6Var.layout(0, 0, mc6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.G = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            zqb zqbVar = this.c;
            if (zqbVar != null) {
                zqbVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.G = false;
            super.onMeasure(i, i2);
            zqb zqbVar2 = this.c;
            if (zqbVar2 == null) {
                zqbVar2 = null;
            }
            this.d.getLayoutParams().width = zqbVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = zqbVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            zqb zqbVar3 = this.c;
            if (zqbVar3 != null) {
                zqbVar3.f();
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
            lq7 f = lq7.f(this.a);
            int i2 = lq7.F2;
            f.n(this, i2);
            this.a = i;
            lq7.f(i).b(this, i2);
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
