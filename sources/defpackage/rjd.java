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
public final class rjd extends FrameLayout {
    public static final int M = 0;
    public AnimatorSet H;
    public int I;
    public int J;
    public final m6d K;
    public final vjd L;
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

    public rjd(vjd vjdVar, Activity activity) {
        super(activity);
        this.L = vjdVar;
        this.y = true;
        this.K = new m6d(this, (byte) 23);
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(cm.M(12.0f));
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
        m6d m6dVar = this.K;
        cm.r(m6dVar);
        if (this.y && this.L.a.c0()) {
            cm.g3(m6dVar, 3000L);
        }
    }

    public final void b(int i) {
        if (this.s != i && i >= 0 && !this.L.L) {
            this.s = i;
            StaticLayout staticLayout = new StaticLayout(cm.h0(this.s, false, false), this.c, cm.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            this.e = new StaticLayout(cm.h0(this.w, false, false), this.c, cm.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                this.H.addListener(new qjd(this, (byte) 0));
                this.H.start();
            } else {
                setAlpha(1.0f);
            }
        } else if (z2) {
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.H = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, property, 0.0f));
            this.H.setDuration(150L);
            this.H.addListener(new qjd(this, (byte) 1));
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
        vjd vjdVar = this.L;
        if (vjdVar.T) {
            if (vjdVar.Q && vjdVar.R != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                vjdVar.P = currentTimeMillis;
                float f = vjdVar.R - (((float) (currentTimeMillis - vjdVar.P)) / 150.0f);
                vjdVar.R = f;
                if (f < 0.0f) {
                    vjdVar.R = 0.0f;
                }
                invalidate();
            }
            float f2 = vjdVar.R;
            ImageReceiver imageReceiver = this.a;
            imageReceiver.setAlpha(f2);
            imageReceiver.g(canvas);
        }
        if (vjdVar.a.d != null && !vjdVar.L) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (!vjdVar.b0) {
                int i4 = 10;
                if (this.d != null) {
                    canvas.save();
                    float M4 = (measuredWidth - cm.M(58.0f)) - this.r;
                    if (vjdVar.a0) {
                        i3 = 6;
                    } else {
                        i3 = 10;
                    }
                    canvas.translate(M4, measuredHeight - cm.M(i3 + 29));
                    this.d.draw(canvas);
                    canvas.restore();
                }
                if (this.e != null) {
                    canvas.save();
                    float M5 = cm.M(18.0f);
                    if (vjdVar.a0) {
                        i4 = 6;
                    }
                    canvas.translate(M5, measuredHeight - cm.M(i4 + 29));
                    this.e.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.s != 0) {
                float f3 = 7.0f;
                int i5 = 0;
                if (vjdVar.b0) {
                    M2 = measuredHeight - cm.M(3.0f);
                    M3 = cm.M(7.0f);
                } else if (vjdVar.a0) {
                    M2 = measuredHeight - cm.M(29.0f);
                    i5 = cm.M(36.0f) + this.r;
                    measuredWidth = (measuredWidth - cm.M(76.0f)) - this.r;
                    M3 = cm.M(28.0f);
                } else {
                    M2 = measuredHeight - cm.M(13.0f);
                    M3 = cm.M(12.0f);
                }
                int i6 = measuredHeight - M3;
                boolean z = vjdVar.a0;
                Paint paint = this.h;
                if (z) {
                    canvas.drawRect(i5, M2, measuredWidth, cm.M(3.0f) + M2, paint);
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
                    float B = y40.B(i7, i2, measuredWidth - i5, f4);
                    float M6 = cm.M(3.0f) + M2;
                    if (vjdVar.a0) {
                        paint = this.n;
                    }
                    canvas2.drawRect(f4, f5, B, M6, paint);
                }
                float f6 = i;
                Paint paint2 = this.f;
                canvas2.drawRect(i5, M2, f6, cm.M(3.0f) + M2, paint2);
                if (!vjdVar.b0) {
                    float f7 = i6;
                    if (!this.b) {
                        f3 = 5.0f;
                    }
                    canvas2.drawCircle(f6, f7, cm.M(f3), paint2);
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
        vjd vjdVar = this.L;
        b0d b0dVar = vjdVar.a;
        if (vjdVar.a0) {
            i = cm.M(36.0f) + this.r;
            measuredWidth = (getMeasuredWidth() - cm.M(76.0f)) - this.r;
            measuredHeight = getMeasuredHeight() - cm.M(28.0f);
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - cm.M(12.0f);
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
        m6d m6dVar = this.K;
        if (action == 0) {
            if (this.y && !vjdVar.b0 && !vjdVar.L) {
                if (this.s != 0) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (x >= i4 - cm.M(10.0f) && x <= cm.M(10.0f) + i4 && y >= measuredHeight - cm.M(10.0f) && y <= cm.M(10.0f) + measuredHeight) {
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
            cm.r(m6dVar);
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
            if (vjdVar.x && b0dVar.c0()) {
                cm.g3(m6dVar, 3000L);
            }
            if (this.b) {
                this.b = false;
                if (vjdVar.x) {
                    int i6 = (int) (((this.J - i) / (measuredWidth - i)) * this.s);
                    this.w = i6;
                    b0dVar.p0(i6 * 1000, false);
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
