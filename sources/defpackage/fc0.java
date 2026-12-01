package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.RadialProgress2;
public final class fc0 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public boolean c;
    public Object d;
    public final Object e;
    public Object f;
    public Object h;

    public fc0(Context context, atb atbVar) {
        super(context);
        this.b = gl.M(64.0f);
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setAspectFit(true);
        ne0Var.setRoundRadius(gl.M(12.0f));
        addView(ne0Var, vxe.c(-1.0f, -1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, atbVar);
        this.e = radialProgress2;
        radialProgress2.E = 0.0f;
        radialProgress2.setIcon(10, false, false);
        radialProgress2.setColors(1107296256, 1107296256, -1, -1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dp6 dp6Var;
        byte b = this.a;
        float f = 1.0f;
        Object obj = this.e;
        switch (b) {
            case 0:
                RadialProgress2 radialProgress2 = (RadialProgress2) obj;
                super.dispatchDraw(canvas);
                if (this.c) {
                    Drawable t = ((ne0) this.d).getImageReceiver().t();
                    if ((t instanceof km) && ((km) t).d[4] > 0) {
                        ValueAnimator valueAnimator = (ValueAnimator) this.h;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (radialProgress2.c) {
                                dp6Var = radialProgress2.j;
                            } else {
                                dp6Var = radialProgress2.i;
                            }
                            if (dp6Var.w < 1.0f) {
                                radialProgress2.o(true, 1.0f);
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) ((ValueAnimator) this.h).getAnimatedValue()).floatValue(), 0.0f);
                            this.f = ofFloat;
                            ofFloat.addListener(new h0(this, (byte) 19));
                            ((ValueAnimator) this.f).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final fc0 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b2 = r2;
                                    fc0 fc0Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            fc0Var.invalidate();
                                            return;
                                        default:
                                            fc0Var.invalidate();
                                            return;
                                    }
                                }
                            });
                            ((ValueAnimator) this.f).setDuration(250L);
                            ((ValueAnimator) this.f).start();
                        } else {
                            this.c = false;
                        }
                    } else if (((ValueAnimator) this.h) == null) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.h = ofFloat2;
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                            public final fc0 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                byte b2 = r2;
                                fc0 fc0Var = this.b;
                                switch (b2) {
                                    case 0:
                                        fc0Var.invalidate();
                                        return;
                                    default:
                                        fc0Var.invalidate();
                                        return;
                                }
                            }
                        });
                        ((ValueAnimator) this.h).setStartDelay(250L);
                        ((ValueAnimator) this.h).setDuration(250L);
                        ((ValueAnimator) this.h).start();
                    }
                    ValueAnimator valueAnimator2 = (ValueAnimator) this.f;
                    if (valueAnimator2 != null) {
                        radialProgress2.E = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                        radialProgress2.draw(canvas);
                        return;
                    }
                    ValueAnimator valueAnimator3 = (ValueAnimator) this.h;
                    if (valueAnimator3 != null) {
                        radialProgress2.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        radialProgress2.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            default:
                Paint paint = (Paint) obj;
                uvb uvbVar = (uvb) this.h;
                vub vubVar = uvbVar.a;
                if (this.c) {
                    RectF rectF = gl.P;
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                    etb.s(this, uvbVar.z0, vubVar);
                    Paint e = vubVar.e("paintChatActionBackground");
                    ColorFilter colorFilter = e.getColorFilter();
                    e.setColorFilter((ColorMatrixColorFilter) this.f);
                    kvb kvbVar = uvbVar.z0;
                    if (kvbVar != null && (kvbVar.getBackground() instanceof tk7) && uvbVar.n1 < 0.0f) {
                        f = 0.33f;
                    }
                    int alpha = e.getAlpha();
                    e.setAlpha((int) (alpha * f));
                    canvas.drawRect(rectF, e);
                    e.setAlpha(alpha);
                    e.setColorFilter(colorFilter);
                    if (uvbVar.O1) {
                        float f2 = uvbVar.p1;
                        if (f2 > 0.0f) {
                            canvas.drawColor(yn2.o(-16777216, (int) (f2 * 255.0f * uvbVar.q1)));
                        }
                    }
                    canvas.save();
                    if (((LinearGradient) this.d) == null || this.b != getHeight()) {
                        int height = getHeight();
                        this.b = height;
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, height, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        this.d = linearGradient;
                        paint.setShader(linearGradient);
                    }
                    canvas.drawRect(rectF, paint);
                    canvas.restore();
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int width = getWidth() / 2;
                int height = getHeight() / 2;
                int i5 = this.b;
                ((RadialProgress2) this.e).p(width - i5, height - i5, width + i5, height + i5);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getMeasuredWidth() > gl.M(420.0f)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(gl.M(420.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                    }
                }
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public fc0(uvb uvbVar, Context context, boolean z) {
        super(context);
        this.h = uvbVar;
        this.c = z;
        Paint paint = new Paint(3);
        this.e = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        ColorMatrix colorMatrix = new ColorMatrix();
        gl.i(colorMatrix, 0.4f);
        gl.m2(colorMatrix, 0.65f);
        this.f = new ColorMatrixColorFilter(colorMatrix);
    }
}
