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
import org.telegram.tgnet.tl.TL_stories;
public abstract class dea extends View {
    public float E;
    public ArrayList F;
    public ArrayList G;
    public ArrayList H;
    public GradientDrawable I;
    public GestureDetector J;
    public float K;
    public int L;
    public boolean M;
    public ValueAnimator N;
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

    public static void a(SpannableStringBuilder spannableStringBuilder, TL_stories.StoryViews storyViews, boolean z) {
        int i;
        String str;
        if (storyViews == null) {
            i = 0;
        } else {
            i = storyViews.views_count;
        }
        if (i > 0) {
            spannableStringBuilder.append("d");
            spannableStringBuilder.setSpan(new gp2(2131232438, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
            spannableStringBuilder.append(" ").append((CharSequence) bm.p0(i, 0));
            if (storyViews != null && storyViews.reactions_count > 0) {
                if (z) {
                    str = "\n";
                } else {
                    str = "  ";
                }
                spannableStringBuilder.append((CharSequence) str);
                spannableStringBuilder.append("d");
                spannableStringBuilder.setSpan(new gp2(2131231976, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                spannableStringBuilder.append(" ").append((CharSequence) bm.p0(storyViews.reactions_count, 0));
            }
        }
    }

    public abstract void b(int i);

    public final void c(int i, boolean z, boolean z2) {
        if ((this.L != i || z2) && getMeasuredHeight() > 0) {
            if (this.L != i) {
                this.L = i;
                b(i);
            }
            this.d.abortAnimation();
            this.M = false;
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.N.cancel();
                this.N = null;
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
            this.N = ofFloat;
            ofFloat.addUpdateListener(new lf0(this, (byte) 11));
            this.N.addListener(new o29(this, (byte) 17));
            this.N.setInterpolator(a73.f);
            this.N.setDuration(200L);
            this.N.start();
        }
    }

    public final void d() {
        int measuredWidth = getMeasuredWidth();
        int i = this.s;
        this.f = (-(measuredWidth - i)) / 2.0f;
        int i2 = i + this.n;
        this.h = ((getMeasuredWidth() - this.s) / 2.0f) + (((this.F.size() * i2) - this.n) - getMeasuredWidth());
    }

    public cea getCenteredImageReciever() {
        ArrayList arrayList = this.H;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((cea) arrayList.get(i)).b == this.L) {
                return (cea) arrayList.get(i);
            }
        }
        return null;
    }

    public int getClosestPosition() {
        return this.L;
    }

    public float getFinalHeight() {
        return bm.M(180.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList = this.H;
        super.onDetachedFromWindow();
        this.w = false;
        for (int i = 0; i < arrayList.size(); i++) {
            ((cea) arrayList.get(i)).a.J();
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
        float z;
        ArrayList arrayList;
        float f4;
        float f5;
        int i2;
        float f6;
        cea ceaVar;
        ArrayList arrayList2;
        int i3;
        GradientDrawable gradientDrawable = this.I;
        ArrayList arrayList3 = this.H;
        ArrayList arrayList4 = this.G;
        super.onDraw(canvas);
        if (this.d.computeScrollOffset()) {
            this.e = scroller.getCurrX();
            invalidate();
            this.M = true;
        } else if (this.M && (i = this.L) >= 0) {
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
        while (i6 < this.F.size()) {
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
                z = j47.z(f, f2, i8 * 0.1f, f9);
            } else {
                z = ho4.z(f, f2, i8 * 0.1f, f9);
            }
            if (z <= getMeasuredWidth() && this.s + z >= 0.0f) {
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList4.size()) {
                        if (((cea) arrayList4.get(i9)).b == i6) {
                            ceaVar = (cea) arrayList4.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        ceaVar = new cea(this);
                        ceaVar.a(i6);
                        ceaVar.b = i6;
                        break;
                    }
                }
                float f11 = this.s;
                float f12 = f11 * f3;
                float f13 = this.r;
                float f14 = f3 * f13;
                f4 = measuredWidth;
                float y = ho4.y(f12, f11, 2.0f, z);
                float y2 = ho4.y(f14, f13, 2.0f, this.y);
                if (this.E != 0.0f && i6 != (i3 = this.L)) {
                    f5 = f8;
                    i2 = i5;
                    arrayList = arrayList4;
                    arrayList2 = arrayList3;
                    ceaVar.a.g0(bm.V1(getMeasuredWidth() * (i6 - i3), y, this.E), bm.V1(this.a, y2, this.E), bm.V1(this.b, f12, this.E), bm.V1(this.c, f14, this.E));
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayList4;
                    f5 = f8;
                    i2 = i5;
                    ceaVar.a.g0(y, y2, f12, f14);
                }
                if (this.E != 1.0f && i6 == this.L) {
                    arrayList3 = arrayList2;
                    f6 = 2.0f;
                } else {
                    ImageReceiver imageReceiver = ceaVar.a;
                    imageReceiver.g(canvas);
                    if (ceaVar.c != null) {
                        int z2 = (int) m0c.z(f2, 0.3f, 0.7f, 255.0f);
                        gradientDrawable.setAlpha(z2);
                        gradientDrawable.setBounds((int) imageReceiver.L0, (int) (imageReceiver.w() - bm.M(24.0f)), (int) imageReceiver.v(), ((int) imageReceiver.w()) + 2);
                        gradientDrawable.draw(canvas);
                        canvas.save();
                        f6 = 2.0f;
                        canvas.translate(imageReceiver.q() - (this.K / 2.0f), (imageReceiver.w() - bm.M(8.0f)) - ceaVar.c.getHeight());
                        ceaVar.d.setAlpha(z2);
                        ceaVar.c.draw(canvas);
                        canvas.restore();
                    } else {
                        f6 = 2.0f;
                    }
                    arrayList3 = arrayList2;
                }
                arrayList3.add(ceaVar);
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
        if (this.N == null && this.L != i5) {
            this.L = i5;
            b(i5);
        }
        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
            ((cea) arrayList5.get(i10)).a.J();
        }
        arrayList5.clear();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList = this.H;
        super.onMeasure(i, i2);
        this.n = bm.M(8.0f);
        int M = (int) (bm.M(180.0f) / 1.2f);
        this.r = M;
        int i3 = (int) ((M / 16.0f) * 9.0f);
        this.s = i3;
        float M2 = i3 - bm.M(8.0f);
        this.y = ((bm.M(180.0f) - this.r) / 2.0f) + bm.M(20.0f);
        d();
        if (this.x >= 0 && getMeasuredWidth() > 0) {
            this.L = -1;
            c(this.x, false, false);
            this.x = -1;
        }
        if (this.K != M2) {
            this.K = M2;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((cea) arrayList.get(i4)).a(((cea) arrayList.get(i4)).b);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        this.J.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.d.isFinished() && (i = this.L) >= 0) {
            c(i, true, true);
        }
        return true;
    }

    public void setProgressToOpen(float f) {
        if (this.E == f) {
            return;
        }
        this.E = f;
        invalidate();
    }
}
