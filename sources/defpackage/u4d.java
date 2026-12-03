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
public final class u4d extends FrameLayout {
    public static final int J = 0;
    public AnimatorSet E;
    public int F;
    public int G;
    public final hqc H;
    public final y4d I;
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

    public u4d(y4d y4dVar, Activity activity) {
        super(activity);
        this.I = y4dVar;
        this.y = true;
        this.H = new hqc(this, (byte) 27);
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(ol.M(12.0f));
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
        hqc hqcVar = this.H;
        ol.r(hqcVar);
        if (this.y && this.I.a.c0()) {
            ol.e3(hqcVar, 3000L);
        }
    }

    public final void b(int i) {
        if (this.s != i && i >= 0 && !this.I.I) {
            this.s = i;
            StaticLayout staticLayout = new StaticLayout(ol.h0(this.s, false, false), this.c, ol.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.d = staticLayout;
            if (staticLayout.getLineCount() > 0) {
                this.r = (int) Math.ceil(this.d.getLineWidth(0));
            }
            invalidate();
        }
    }

    public final void c(int i) {
        if (!this.b && i >= 0 && !this.I.I) {
            this.w = i;
            this.e = new StaticLayout(ol.h0(this.w, false, false), this.c, ol.M(1000.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            invalidate();
        }
    }

    public final void d(boolean z, boolean z2) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        boolean z3 = this.y;
        Property property = View.ALPHA;
        if (z3) {
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, property, 1.0f));
                this.E.setDuration(150L);
                this.E.addListener(new t4d(this, (byte) 0));
                this.E.start();
            } else {
                setAlpha(1.0f);
            }
        } else if (z2) {
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.E = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, property, 0.0f));
            this.E.setDuration(150L);
            this.E.addListener(new t4d(this, (byte) 1));
            this.E.start();
        } else {
            setAlpha(0.0f);
        }
        a();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        int M2;
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        y4d y4dVar = this.I;
        if (y4dVar.Q) {
            if (y4dVar.N && y4dVar.O != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                y4dVar.M = currentTimeMillis;
                float f = y4dVar.O - (((float) (currentTimeMillis - y4dVar.M)) / 150.0f);
                y4dVar.O = f;
                if (f < 0.0f) {
                    y4dVar.O = 0.0f;
                }
                invalidate();
            }
            float f2 = y4dVar.O;
            ImageReceiver imageReceiver = this.a;
            imageReceiver.setAlpha(f2);
            imageReceiver.h(canvas, null);
        }
        if (y4dVar.a.d != null && !y4dVar.I) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (!y4dVar.V) {
                int i4 = 10;
                if (this.d != null) {
                    canvas.save();
                    float M3 = (measuredWidth - ol.M(58.0f)) - this.r;
                    if (y4dVar.U) {
                        i3 = 6;
                    } else {
                        i3 = 10;
                    }
                    canvas.translate(M3, measuredHeight - ol.M(i3 + 29));
                    this.d.draw(canvas);
                    canvas.restore();
                }
                if (this.e != null) {
                    canvas.save();
                    float M4 = ol.M(18.0f);
                    if (y4dVar.U) {
                        i4 = 6;
                    }
                    canvas.translate(M4, measuredHeight - ol.M(i4 + 29));
                    this.e.draw(canvas);
                    canvas.restore();
                }
            }
            if (this.s != 0) {
                float f3 = 7.0f;
                int i5 = 0;
                if (y4dVar.V) {
                    M = measuredHeight - ol.M(3.0f);
                    M2 = ol.M(7.0f);
                } else if (y4dVar.U) {
                    M = measuredHeight - ol.M(29.0f);
                    i5 = ol.M(36.0f) + this.r;
                    measuredWidth = (measuredWidth - ol.M(76.0f)) - this.r;
                    M2 = ol.M(28.0f);
                } else {
                    M = measuredHeight - ol.M(13.0f);
                    M2 = ol.M(12.0f);
                }
                int i6 = measuredHeight - M2;
                boolean z = y4dVar.U;
                Paint paint = this.h;
                if (z) {
                    canvas.drawRect(i5, M, measuredWidth, ol.M(3.0f) + M, paint);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                }
                if (this.b) {
                    i = this.G;
                } else {
                    i = ((int) ((this.w / this.s) * (measuredWidth - i5))) + i5;
                }
                int i7 = this.x;
                if (i7 != 0 && (i2 = this.s) != 0) {
                    float f4 = i5;
                    float f5 = M;
                    float B = z00.B(i7, i2, measuredWidth - i5, f4);
                    float M5 = ol.M(3.0f) + M;
                    if (y4dVar.U) {
                        paint = this.n;
                    }
                    canvas2.drawRect(f4, f5, B, M5, paint);
                }
                float f6 = i;
                Paint paint2 = this.f;
                canvas2.drawRect(i5, M, f6, ol.M(3.0f) + M, paint2);
                if (!y4dVar.V) {
                    float f7 = i6;
                    if (!this.b) {
                        f3 = 5.0f;
                    }
                    canvas2.drawCircle(f6, f7, ol.M(f3), paint2);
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
        y4d y4dVar = this.I;
        llc llcVar = y4dVar.a;
        if (y4dVar.U) {
            i = ol.M(36.0f) + this.r;
            measuredWidth = (getMeasuredWidth() - ol.M(76.0f)) - this.r;
            measuredHeight = getMeasuredHeight() - ol.M(28.0f);
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight() - ol.M(12.0f);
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
        hqc hqcVar = this.H;
        if (action == 0) {
            if (this.y && !y4dVar.V && !y4dVar.I) {
                if (this.s != 0) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (x >= i4 - ol.M(10.0f) && x <= ol.M(10.0f) + i4 && y >= measuredHeight - ol.M(10.0f) && y <= ol.M(10.0f) + measuredHeight) {
                        this.b = true;
                        this.F = x;
                        this.G = i4;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        invalidate();
                    }
                }
            } else {
                d(true, true);
            }
            ol.r(hqcVar);
        } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            if (motionEvent.getAction() == 2 && this.b) {
                int x2 = (int) motionEvent.getX();
                int i5 = this.G - (this.F - x2);
                this.G = i5;
                this.F = x2;
                if (i5 < i) {
                    this.G = i;
                    i5 = i;
                } else if (i5 > measuredWidth) {
                    this.G = measuredWidth;
                    i5 = measuredWidth;
                }
                c((int) (((i5 - i) / (measuredWidth - i)) * this.s * 1000));
                invalidate();
            }
        } else {
            if (y4dVar.x && llcVar.c0()) {
                ol.e3(hqcVar, 3000L);
            }
            if (this.b) {
                this.b = false;
                if (y4dVar.x) {
                    int i6 = (int) (((this.G - i) / (measuredWidth - i)) * this.s);
                    this.w = i6;
                    llcVar.p0(i6 * 1000, false);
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
