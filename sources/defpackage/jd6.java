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
public final class jd6 extends FrameLayout implements RendererCommon.RendererEvents, ss7 {
    public long H;
    public y40 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final wk3 b;
    public due c;
    public TextureView d;
    public pd6 e;
    public i91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final wf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public jd6(Context context, int i) {
        super(context);
        this.a = i;
        wf0 wf0Var = new wf0(context);
        this.s = wf0Var;
        wf0Var.setAlpha(0.75f);
        addView(wf0Var, g2i.e(-1, -1, 119));
        wk3 wk3Var = new wk3(context);
        this.b = wk3Var;
        wk3Var.setAlpha(0.0f);
        wk3Var.setVisibility(8);
        addView(wk3Var, g2i.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                i91 i91Var = new i91(getContext());
                this.f = i91Var;
                addView(i91Var, indexOfChild, g2i.e(-1, -1, 119));
                pd6 pd6Var = new pd6(getContext(), new b93(this));
                this.e = pd6Var;
                addView(pd6Var, indexOfChild + 1, g2i.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, g2i.e(-1, -1, 119));
            due dueVar = new due(getContext());
            this.c = dueVar;
            dueVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, g2i.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        pd6 pd6Var2 = this.e;
        int i4 = 8;
        if (pd6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            pd6Var2.setVisibility(i2);
            i91 i91Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            i91Var2.setVisibility(i3);
        }
        due dueVar2 = this.c;
        if (dueVar2 == null) {
            dueVar2 = null;
        }
        if (dueVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            dueVar2.setVisibility(i);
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

    public final void a(id6 id6Var) {
        if (id6Var instanceof ou9) {
            setStreamMode(true);
            ((ou9) id6Var).L(this.e);
        } else if (id6Var instanceof iu9) {
            setStreamMode(false);
            ((iu9) id6Var).L(getSink());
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
        due dueVar = this.c;
        if (dueVar != null) {
            dueVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        sm3 sm3Var;
        if (this.L == z) {
            return;
        }
        this.L = z;
        wk3 wk3Var = this.b;
        int i = 0;
        wk3Var.setVisibility(0);
        k61 k61Var = (k61) wk3Var.d;
        ViewPropertyAnimator animate = wk3Var.animate();
        if (this.L) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(t43.h).setDuration(320L).withEndAction(new yhf(this, z, (byte) 23)).start();
        k61Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            sm3Var = null;
        } else {
            sm3Var = new sm3(runnable, (byte) 7);
        }
        k61Var.setOnClickListener(sm3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        id6 id6Var;
        gd6 gd6Var;
        if (i == ws7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            y40 y40Var = this.I;
            if (y40Var != null && (id6Var = (id6) y40Var.b) != null && id6Var.j() == longValue) {
                boolean p = ((id6) this.I.b).p();
                if (((id6) this.I.b).b()) {
                    id6 id6Var2 = (id6) this.I.b;
                    Objects.requireNonNull(id6Var2);
                    gd6Var = new gd6(id6Var2, (byte) 9);
                } else {
                    gd6Var = null;
                }
                d(gd6Var, p);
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
        if (pm.n0) {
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
        if (pm.n0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.y40 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd6.e(long, y40):void");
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
            qp8.u(animate.alpha(f), t43.h, 320L);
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
                due dueVar = this.c;
                if (dueVar == null) {
                    dueVar = null;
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
                this.d.setTranslationY(c50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
                b(dueVar, measuredWidth, measuredHeight);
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
            addView(view, g2i.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        due dueVar = this.c;
        if (dueVar != null) {
            return dueVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        due dueVar = this.c;
        if (dueVar != null) {
            return dueVar;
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
        ws7.f(this.a).b(this, ws7.H2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        due dueVar = this.c;
        if (dueVar != null) {
            dueVar.e();
        }
        ws7.f(this.a).n(this, ws7.H2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            y40 y40Var = this.I;
            if (y40Var != null && !y40Var.a) {
                y40Var.a = true;
                y40Var.m();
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
            due dueVar = this.c;
            if (dueVar == null) {
                dueVar = null;
            }
            dueVar.layout(0, 0, dueVar.getMeasuredWidth(), dueVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            pd6 pd6Var = this.e;
            pd6Var.layout(0, 0, pd6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.J = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            due dueVar = this.c;
            if (dueVar != null) {
                dueVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.J = false;
            super.onMeasure(i, i2);
            due dueVar2 = this.c;
            if (dueVar2 == null) {
                dueVar2 = null;
            }
            this.d.getLayoutParams().width = dueVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = dueVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            due dueVar3 = this.c;
            if (dueVar3 != null) {
                dueVar3.f();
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
            ws7 f = ws7.f(this.a);
            int i2 = ws7.H2;
            f.n(this, i2);
            this.a = i;
            ws7.f(i).b(this, i2);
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
