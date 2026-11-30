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
public final class bb6 extends FrameLayout implements RendererCommon.RendererEvents, ap7 {
    public long E;
    public c30 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final pj3 b;
    public rpb c;
    public TextureView d;
    public ib6 e;
    public b81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final de0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public bb6(Context context, int i) {
        super(context);
        this.a = i;
        de0 de0Var = new de0(context);
        this.s = de0Var;
        de0Var.setAlpha(0.75f);
        addView(de0Var, que.e(-1, -1, 119));
        pj3 pj3Var = new pj3(context);
        this.b = pj3Var;
        pj3Var.setAlpha(0.0f);
        pj3Var.setVisibility(8);
        addView(pj3Var, que.e(-1, -1, 119));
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
                addView(b81Var, indexOfChild, que.e(-1, -1, 119));
                ib6 ib6Var = new ib6(getContext(), new hk4(this, (byte) 12));
                this.e = ib6Var;
                addView(ib6Var, indexOfChild + 1, que.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, que.e(-1, -1, 119));
            rpb rpbVar = new rpb(getContext());
            this.c = rpbVar;
            rpbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, que.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        ib6 ib6Var2 = this.e;
        int i4 = 8;
        if (ib6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ib6Var2.setVisibility(i2);
            b81 b81Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            b81Var2.setVisibility(i3);
        }
        rpb rpbVar2 = this.c;
        if (rpbVar2 == null) {
            rpbVar2 = null;
        }
        if (rpbVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            rpbVar2.setVisibility(i);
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

    public final void a(ab6 ab6Var) {
        if (ab6Var instanceof us9) {
            setStreamMode(true);
            ((us9) ab6Var).L(this.e);
        } else if (ab6Var instanceof ns9) {
            setStreamMode(false);
            ((ns9) ab6Var).L(getSink());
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
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            rpbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        ol3 ol3Var;
        if (this.I == z) {
            return;
        }
        this.I = z;
        pj3 pj3Var = this.b;
        int i = 0;
        pj3Var.setVisibility(0);
        d51 d51Var = (d51) pj3Var.d;
        ViewPropertyAnimator animate = pj3Var.animate();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(t43.h).setDuration(320L).withEndAction(new odc((byte) 23, this, z)).start();
        d51Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            ol3Var = null;
        } else {
            ol3Var = new ol3(runnable, (byte) 5);
        }
        d51Var.setOnClickListener(ol3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ab6 ab6Var;
        ya6 ya6Var;
        if (i == ep7.G2) {
            long longValue = ((Long) objArr[0]).longValue();
            c30 c30Var = this.F;
            if (c30Var != null && (ab6Var = (ab6) c30Var.b) != null && ab6Var.j() == longValue) {
                boolean p = ((ab6) this.F.b).p();
                if (((ab6) this.F.b).b()) {
                    ab6 ab6Var2 = (ab6) this.F.b;
                    Objects.requireNonNull(ab6Var2);
                    ya6Var = new ya6(ab6Var2, (byte) 9);
                } else {
                    ya6Var = null;
                }
                d(ya6Var, p);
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

    public final void e(long r27, defpackage.c30 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb6.e(long, c30):void");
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
            km8.t(animate.alpha(f), t43.h, 320L);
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
                rpb rpbVar = this.c;
                if (rpbVar == null) {
                    rpbVar = null;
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
                b(rpbVar, measuredWidth, measuredHeight);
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
            addView(view, que.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            return rpbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            return rpbVar;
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
        ep7.f(this.a).b(this, ep7.G2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            rpbVar.e();
        }
        ep7.f(this.a).n(this, ep7.G2);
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
            rpb rpbVar = this.c;
            if (rpbVar == null) {
                rpbVar = null;
            }
            rpbVar.layout(0, 0, rpbVar.getMeasuredWidth(), rpbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            ib6 ib6Var = this.e;
            ib6Var.layout(0, 0, ib6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.G = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            rpb rpbVar = this.c;
            if (rpbVar != null) {
                rpbVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.G = false;
            super.onMeasure(i, i2);
            rpb rpbVar2 = this.c;
            if (rpbVar2 == null) {
                rpbVar2 = null;
            }
            this.d.getLayoutParams().width = rpbVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = rpbVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            rpb rpbVar3 = this.c;
            if (rpbVar3 != null) {
                rpbVar3.f();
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
            ep7 f = ep7.f(this.a);
            int i2 = ep7.G2;
            f.n(this, i2);
            this.a = i;
            ep7.f(i).b(this, i2);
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
