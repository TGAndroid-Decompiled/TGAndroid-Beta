package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class l5f extends FrameLayout {
    public static final int M = 0;
    public AnimatorSet H;
    public int I;
    public int J;
    public final mre K;
    public final p5f L;
    public final ImageReceiver a;
    public boolean b;
    public final TextPaint c;
    public StaticLayout d;
    public StaticLayout e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public l5f(p5f p5fVar, Activity activity) {
        super(activity);
        this.L = p5fVar;
        this.y = true;
        this.K = new mre(this, (byte) 27);
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(an.M(12.0f));
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-15095832);
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setColor(-6975081);
        Paint paint3 = new Paint(1);
        this.n = paint3;
        paint3.setColor(-1);
        this.a = new ImageReceiver(this);
    }

    public final void a() {
        mre mreVar = this.K;
        an.r(mreVar);
        if (this.y && this.L.a.c0()) {
            an.i3(mreVar, 3000L);
        }
    }

    public final void b(int i) {
        if (this.s != i && i >= 0 && !this.L.L) {
            this.s = i;
            StaticLayout staticLayout = new StaticLayout(an.h0(this.s, false, false), this.c, an.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.d = staticLayout;
            if (staticLayout.getLineCount() > 0) {
                this.r = (int) Math.ceil(this.d.getLineWidth(0));
            }
            invalidate();
        }
    }

    public final void c(int i) {
        if (!this.b && i >= 0 && !this.L.L) {
            this.w = i;
            this.e = new StaticLayout(an.h0(this.w, false, false), this.c, an.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            invalidate();
        }
    }

    public final void d(boolean z, boolean z2) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        boolean z3 = this.y;
        Property property = View.ALPHA;
        if (z3) {
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.H = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, property, 1.0f));
                this.H.setDuration(150L);
                this.H.addListener(new k5f(this, (byte) 0));
                this.H.start();
            } else {
                setAlpha(1.0f);
            }
        } else if (z2) {
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.H = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, property, 0.0f));
            this.H.setDuration(150L);
            this.H.addListener(new k5f(this, (byte) 1));
            this.H.start();
        } else {
            setAlpha(0.0f);
        }
        a();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M2;
        int M3;
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        p5f p5fVar = this.L;
        if (p5fVar.T) {
            if (p5fVar.Q && p5fVar.R != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                p5fVar.P = currentTimeMillis;
                float f = p5fVar.R - (((float) (currentTimeMillis - p5fVar.P)) / 150.0f);
                p5fVar.R = f;
                if (f < 0.0f) {
                    p5fVar.R = 0.0f;
                }
                invalidate();
            }
            float f2 = p5fVar.R;
            ImageReceiver imageReceiver = this.a;
            imageReceiver.setAlpha(f2);
            imageReceiver.g(canvas);
        }
        if (p5fVar.a.d != null && !p5fVar.L) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (!p5fVar.b0) {
                int i4 = 10;
                if (this.d != null) {
                    canvas.save();
                    float M4 = (measuredWidth - an.M(58.0f)) - this.r;
                    if (p5fVar.a0) {
                        i3 = 6;
                    } else {
                        i3 = 10;
                    }
                    canvas.translate(M4, measuredHeight - an.M(i3 + 29));
                    this.d.draw(canvas);
                    canvas.restore();
                }
                if (this.e != null) {
                    canvas.save();
                    float M5 = an.M(18.0f);
                    if (p5fVar.a0) {
                        i4 = 6;
                    }
                    canvas.translate(M5, measuredHeight - an.M(i4 + 29));
                    this.e.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.s != 0) {
                float f3 = 7.0f;
                int i5 = 0;
                if (p5fVar.b0) {
                    M2 = measuredHeight - an.M(3.0f);
                    M3 = an.M(7.0f);
                } else if (p5fVar.a0) {
                    M2 = measuredHeight - an.M(29.0f);
                    i5 = an.M(36.0f) + this.r;
                    measuredWidth = (measuredWidth - an.M(76.0f)) - this.r;
                    M3 = an.M(28.0f);
                } else {
                    M2 = measuredHeight - an.M(13.0f);
                    M3 = an.M(12.0f);
                }
                int i6 = measuredHeight - M3;
                boolean z = p5fVar.a0;
                Paint paint = this.h;
                if (z) {
                    canvas.drawRect(i5, M2, measuredWidth, an.M(3.0f) + M2, paint);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                }
                if (this.b) {
                    i = this.J;
                } else {
                    i = ((int) ((this.w / this.s) * (measuredWidth - i5))) + i5;
                }
                int i7 = this.x;
                if (i7 != 0 && (i2 = this.s) != 0) {
                    float f4 = i5;
                    float f5 = M2;
                    float B = w50.B(i7, i2, measuredWidth - i5, f4);
                    float M6 = an.M(3.0f) + M2;
                    if (p5fVar.a0) {
                        paint = this.n;
                    }
                    canvas2.drawRect(f4, f5, B, M6, paint);
                }
                float f6 = i;
                Paint paint2 = this.f;
                canvas2.drawRect(i5, M2, f6, an.M(3.0f) + M2, paint2);
                if (!p5fVar.b0) {
                    float f7 = i6;
                    if (!this.b) {
                        f3 = 5.0f;
                    }
                    canvas2.drawCircle(f6, f7, an.M(f3), paint2);
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (!this.y) {
                d(true, true);
                return true;
            }
            onTouchEvent(motionEvent);
            return this.b;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int measuredWidth;
        int measuredHeight;
        int i;
        int i2;
        p5f p5fVar = this.L;
        rle rleVar = p5fVar.a;
        if (p5fVar.a0) {
            i = an.M(36.0f) + this.r;
            measuredWidth = (getMeasuredWidth() - an.M(76.0f)) - this.r;
            measuredHeight = getMeasuredHeight() - an.M(28.0f);
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - an.M(12.0f);
            i = 0;
        }
        int i3 = this.s;
        if (i3 != 0) {
            i2 = (int) ((this.w / i3) * (measuredWidth - i));
        } else {
            i2 = 0;
        }
        int i4 = i2 + i;
        int action = motionEvent.getAction();
        mre mreVar = this.K;
        if (action == 0) {
            if (this.y && !p5fVar.b0 && !p5fVar.L) {
                if (this.s != 0) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (x >= i4 - an.M(10.0f) && x <= an.M(10.0f) + i4 && y >= measuredHeight - an.M(10.0f) && y <= an.M(10.0f) + measuredHeight) {
                        this.b = true;
                        this.I = x;
                        this.J = i4;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        invalidate();
                    }
                }
            } else {
                d(true, true);
            }
            an.r(mreVar);
        } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (motionEvent.getAction() == 2 && this.b) {
                int x2 = (int) motionEvent.getX();
                int i5 = this.J - (this.I - x2);
                this.J = i5;
                this.I = x2;
                if (i5 < i) {
                    this.J = i;
                    i5 = i;
                } else if (i5 > measuredWidth) {
                    this.J = measuredWidth;
                    i5 = measuredWidth;
                }
                c((int) (((i5 - i) / (measuredWidth - i)) * this.s * 1000));
                invalidate();
            }
        } else {
            if (p5fVar.x && rleVar.c0()) {
                an.i3(mreVar, 3000L);
            }
            if (this.b) {
                this.b = false;
                if (p5fVar.x) {
                    int i6 = (int) (((this.J - i) / (measuredWidth - i)) * this.s);
                    this.w = i6;
                    rleVar.p0(i6 * 1000, false);
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        a();
    }
}
