package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public abstract class e7a extends View {
    public float H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public GradientDrawable L;
    public GestureDetector M;
    public float N;
    public int O;
    public boolean P;
    public ValueAnimator Q;
    public int a;
    public int b;
    public int c;
    public Scroller d;
    public float e;
    public float f;
    public float h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public float y;

    public static void a(SpannableStringBuilder spannableStringBuilder, x0d x0dVar, boolean z) {
        int i;
        String str;
        if (x0dVar == null) {
            i = 0;
        } else {
            i = x0dVar.views_count;
        }
        if (i > 0) {
            spannableStringBuilder.append("d");
            spannableStringBuilder.setSpan(new fn2(2131232439, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
            spannableStringBuilder.append(" ").append((CharSequence) pm.p0(i, 0));
            if (x0dVar != null && x0dVar.reactions_count > 0) {
                if (z) {
                    str = "\n";
                } else {
                    str = "  ";
                }
                spannableStringBuilder.append((CharSequence) str);
                spannableStringBuilder.append("d");
                spannableStringBuilder.setSpan(new fn2(2131231977, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                spannableStringBuilder.append(" ").append((CharSequence) pm.p0(x0dVar.reactions_count, 0));
            }
        }
    }

    public abstract void b(int i);

    public final void c(int i, boolean z, boolean z2) {
        if ((this.O != i || z2) && getMeasuredHeight() > 0) {
            if (this.O != i) {
                this.O = i;
                b(i);
            }
            this.d.abortAnimation();
            this.P = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.Q.cancel();
                this.Q = null;
            }
            if (!z) {
                int i2 = this.s;
                this.e = (i2 / 2.0f) + ((-getMeasuredWidth()) / 2.0f) + ((i2 + this.n) * i);
                invalidate();
                return;
            }
            int i3 = this.s;
            float f = (i3 / 2.0f) + ((-getMeasuredWidth()) / 2.0f) + ((i3 + this.n) * i);
            float f2 = this.e;
            if (f == f2) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new vf0(this, (byte) 11));
            this.Q.addListener(new bt8(this, (byte) 21));
            this.Q.setInterpolator(t43.f);
            this.Q.setDuration(200L);
            this.Q.start();
        }
    }

    public final void d() {
        int measuredWidth = getMeasuredWidth();
        int i = this.s;
        this.f = (-(measuredWidth - i)) / 2.0f;
        int i2 = i + this.n;
        this.h = ((getMeasuredWidth() - this.s) / 2.0f) + (((this.I.size() * i2) - this.n) - getMeasuredWidth());
    }

    public d7a getCenteredImageReciever() {
        ArrayList arrayList = this.K;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((d7a) arrayList.get(i)).b == this.O) {
                return (d7a) arrayList.get(i);
            }
        }
        return null;
    }

    public int getClosestPosition() {
        return this.O;
    }

    public float getFinalHeight() {
        return pm.M(180.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.K;
        super.onDetachedFromWindow();
        this.w = false;
        for (int i = 0; i < arrayList.size(); i++) {
            ((d7a) arrayList.get(i)).a.J();
        }
        arrayList.clear();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Scroller scroller;
        int i;
        float f;
        float f2;
        float f3;
        float A;
        ArrayList arrayList;
        float f4;
        float f5;
        int i2;
        float f6;
        d7a d7aVar;
        ArrayList arrayList2;
        int i3;
        GradientDrawable gradientDrawable = this.L;
        ArrayList arrayList3 = this.K;
        ArrayList arrayList4 = this.J;
        super.onDraw(canvas);
        if (this.d.computeScrollOffset()) {
            this.e = scroller.getCurrX();
            invalidate();
            this.P = true;
        } else if (this.P && (i = this.O) >= 0) {
            c(i, true, true);
        }
        float f7 = 2.0f;
        float measuredWidth = getMeasuredWidth() / 2.0f;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        arrayList3.clear();
        int i4 = -1;
        float f8 = 2.1474836E9f;
        int i5 = -1;
        int i6 = 0;
        while (i6 < this.I.size()) {
            int i7 = this.s;
            float f9 = (-this.e) + ((this.n + i7) * i6);
            float f10 = ((i7 / f7) + f9) - measuredWidth;
            float abs = Math.abs(f10);
            int i8 = this.s;
            if (abs < i8) {
                float abs2 = Math.abs(f10);
                i8 = this.s;
                f = 1.0f;
                f2 = 1.0f - (abs2 / i8);
                f3 = (0.2f * f2) + 1.0f;
            } else {
                f = 1.0f;
                f2 = 0.0f;
                f3 = 1.0f;
            }
            if (i5 == i4 || abs < f8) {
                i5 = i6;
                f8 = abs;
            }
            if (f10 < 0.0f) {
                A = dd8.u(f, f2, i8 * 0.1f, f9);
            } else {
                A = of4.A(f, f2, i8 * 0.1f, f9);
            }
            if (A <= getMeasuredWidth() && this.s + A >= 0.0f) {
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList4.size()) {
                        if (((d7a) arrayList4.get(i9)).b == i6) {
                            d7aVar = (d7a) arrayList4.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        d7aVar = new d7a(this);
                        d7aVar.a(i6);
                        d7aVar.b = i6;
                        break;
                    }
                }
                float f11 = this.s;
                float f12 = f11 * f3;
                float f13 = this.r;
                float f14 = f3 * f13;
                f4 = measuredWidth;
                float z = of4.z(f12, f11, 2.0f, A);
                float z2 = of4.z(f14, f13, 2.0f, this.y);
                if (this.H != 0.0f && i6 != (i3 = this.O)) {
                    f5 = f8;
                    i2 = i5;
                    arrayList = arrayList4;
                    arrayList2 = arrayList3;
                    d7aVar.a.g0(pm.V1(getMeasuredWidth() * (i6 - i3), z, this.H), pm.V1(this.a, z2, this.H), pm.V1(this.b, f12, this.H), pm.V1(this.c, f14, this.H));
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayList4;
                    f5 = f8;
                    i2 = i5;
                    d7aVar.a.g0(z, z2, f12, f14);
                }
                if (this.H != 1.0f && i6 == this.O) {
                    arrayList3 = arrayList2;
                    f6 = 2.0f;
                } else {
                    ImageReceiver imageReceiver = d7aVar.a;
                    imageReceiver.g(canvas);
                    if (d7aVar.c != null) {
                        int A2 = (int) loa.A(f2, 0.3f, 0.7f, 255.0f);
                        gradientDrawable.setAlpha(A2);
                        gradientDrawable.setBounds((int) imageReceiver.O0, (int) (imageReceiver.w() - pm.M(24.0f)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas);
                        canvas.save();
                        f6 = 2.0f;
                        canvas.translate(imageReceiver.q() - (this.N / 2.0f), (imageReceiver.w() - pm.M(8.0f)) - d7aVar.c.getHeight());
                        d7aVar.d.setAlpha(A2);
                        d7aVar.c.draw(canvas);
                        canvas.restore();
                    } else {
                        f6 = 2.0f;
                    }
                    arrayList3 = arrayList2;
                }
                arrayList3.add(d7aVar);
            } else {
                arrayList = arrayList4;
                f4 = measuredWidth;
                f5 = f8;
                i2 = i5;
                f6 = 2.0f;
            }
            i6++;
            f8 = f5;
            f7 = f6;
            measuredWidth = f4;
            i5 = i2;
            arrayList4 = arrayList;
            i4 = -1;
        }
        ArrayList arrayList5 = arrayList4;
        if (this.Q == null && this.O != i5) {
            this.O = i5;
            b(i5);
        }
        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
            ((d7a) arrayList5.get(i10)).a.J();
        }
        arrayList5.clear();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList = this.K;
        super.onMeasure(i, i2);
        this.n = pm.M(8.0f);
        int M = (int) (pm.M(180.0f) / 1.2f);
        this.r = M;
        int i3 = (int) ((M / 16.0f) * 9.0f);
        this.s = i3;
        float M2 = i3 - pm.M(8.0f);
        this.y = ((pm.M(180.0f) - this.r) / 2.0f) + pm.M(20.0f);
        d();
        if (this.x >= 0 && getMeasuredWidth() > 0) {
            this.O = -1;
            c(this.x, false, false);
            this.x = -1;
        }
        if (this.N != M2) {
            this.N = M2;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((d7a) arrayList.get(i4)).a(((d7a) arrayList.get(i4)).b);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        this.M.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.d.isFinished() && (i = this.O) >= 0) {
            c(i, true, true);
        }
        return true;
    }

    public void setProgressToOpen(float f) {
        if (this.H == f) {
            return;
        }
        this.H = f;
        invalidate();
    }
}
