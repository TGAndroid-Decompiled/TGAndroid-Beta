package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class t04 extends LinearLayout {
    public final am6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final a14 r;

    public t04(a14 a14Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = a14Var;
        this.h = z;
        this.n = z2;
        this.a = new am6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(zze.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        a14 a14Var = this.r;
        boolean z = a14Var.h;
        z04 z04Var = a14Var.G;
        for (Map.Entry entry : a14Var.H.entrySet()) {
            View view = (View) entry.getKey();
            if (view != null) {
                Rect rect = (Rect) entry.getValue();
                canvas.save();
                canvas.translate(rect.left, rect.top);
                canvas.scale(view.getScaleX(), view.getScaleY(), rect.width() / 2.0f, rect.height() / 2.0f);
                view.draw(canvas);
                canvas.restore();
            }
        }
        tm tmVar = a14Var.r;
        if (tmVar == null) {
            tmVar = new tm(350L, this, j63.h);
            a14Var.r = tmVar;
        }
        float f3 = 0.0f;
        if (a14Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = tmVar.e(false, f);
        int floor = (int) Math.floor(a14Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(a14Var.K));
        float f4 = a14Var.K - floor;
        RectF rectF3 = this.e;
        ol.W1(f4, rectF, rectF2, rectF3);
        if (z04Var != null) {
            float f5 = a14Var.K;
            if (a14Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = a14Var.L;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float z2 = utb.z(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = utb.B(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - B, rectF3.centerX() + z2, rectF3.centerY() + B);
        float M = ol.M(ol.S1(8.0f, 16.0f, f3));
        int k = a14Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) utb.B(f3, 0.5f, 1.0f, paint.getAlpha() * e));
        } else {
            paint.setAlpha((int) (paint.getAlpha() * e));
        }
        this.f.rewind();
        Path path = this.f;
        if (this.n) {
            float height = rectF3.height() / 2.0f;
            M = rectF3.height() / 2.0f;
            f2 = height;
        } else {
            f2 = M;
        }
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF3, f2, M, direction);
        canvas.drawPath(this.f, paint);
        if (z) {
            this.f.rewind();
            a(rectF3, 1);
            this.f.addRoundRect(rectF3, ol.O(16.0f), ol.O(16.0f), direction);
            paint.setColor(a14Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (z04Var != null) {
            this.f.addCircle(ol.M(15.0f) + z04Var.getLeft(), (z04Var.getBottom() + z04Var.getTop()) / 2.0f, ol.M(15.0f), direction);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r.G) {
            canvas.save();
            canvas.clipPath(this.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        am6 am6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        a14 a14Var = this.r;
        x04 x04Var = a14Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                am6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != x04Var && !a14Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof x04;
                    Long l = null;
                    if (z2) {
                        x04 x04Var2 = (x04) childAt;
                        Long l2 = x04Var2.a;
                        if (l2 == null) {
                            f34 f34Var = x04Var2.w;
                            if (f34Var != null && (stickerSet = f34Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = x04Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = x04Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof z04) {
                        l = Long.valueOf(((z04) childAt).h);
                    }
                    if (a14Var.O && z2) {
                        x04 x04Var3 = (x04) childAt;
                        if (x04Var3.b) {
                            x04Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (mm5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(j63.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) am6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < ol.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(j63.h).start();
                        }
                        am6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != a14Var.y || a14Var.W) && (childAt != a14Var.E || a14Var.b0)) {
                        paddingLeft = dn9.w(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (x04Var != null) {
                Long l3 = x04Var.a;
                if (getPaddingRight() + x04Var.getMeasuredWidth() + paddingLeft <= a14Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - x04Var.getMeasuredWidth();
                    x04Var.layout(paddingLeft, i5 - (x04Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (x04Var.getMeasuredHeight() / 2) + i5);
                } else {
                    x04Var.layout(paddingLeft, i5 - (x04Var.getMeasuredHeight() / 2), x04Var.getMeasuredWidth() + paddingLeft, (x04Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (am6Var.f(l3.longValue()) != null && ((Integer) am6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        x04Var.setTranslationX(((Integer) am6Var.f(l3.longValue())).intValue() - paddingLeft);
                        x04Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    am6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!a14Var.W ? 1 : 0)) - (!a14Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (ol.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!a14Var.W ? 1 : 0) + (!a14Var.b0 ? 1 : 0) + i8);
            if (childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                paddingLeft3 = childAt2.getMeasuredWidth() + paddingLeft2 + paddingLeft3;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        x04 x04Var;
        x04 x04Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        a14 a14Var = this.r;
        float f2 = 0.0f;
        if (!a14Var.W && (x04Var2 = a14Var.y) != null) {
            f = x04Var2.getAlpha() * ol.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!a14Var.b0 && (x04Var = a14Var.E) != null) {
            f2 = x04Var.getAlpha() * ol.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = ol.M(3.0f);
                } else {
                    i3 = 0;
                }
                i5 = measuredWidth + i3 + i5;
            }
        }
        if (!this.h) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(Math.max(i5, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        }
    }
}
