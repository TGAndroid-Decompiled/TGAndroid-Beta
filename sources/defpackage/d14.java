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
public final class d14 extends LinearLayout {
    public final wn6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final k14 r;

    public d14(k14 k14Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = k14Var;
        this.h = z;
        this.n = z2;
        this.a = new wn6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(r2f.b(i, 0, getChildCount() - 1));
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
        k14 k14Var = this.r;
        boolean z = k14Var.h;
        j14 j14Var = k14Var.G;
        for (Map.Entry entry : k14Var.H.entrySet()) {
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
        gn gnVar = k14Var.r;
        if (gnVar == null) {
            gnVar = new gn(350L, this, t63.h);
            k14Var.r = gnVar;
        }
        float f3 = 0.0f;
        if (k14Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = gnVar.e(false, f);
        int floor = (int) Math.floor(k14Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(k14Var.K));
        float f4 = k14Var.K - floor;
        RectF rectF3 = this.e;
        bm.Y1(f4, rectF, rectF2, rectF3);
        if (j14Var != null) {
            float f5 = k14Var.K;
            if (k14Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = k14Var.L;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float z2 = kwb.z(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = kwb.B(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - B, rectF3.centerX() + z2, rectF3.centerY() + B);
        float M = bm.M(bm.U1(8.0f, 16.0f, f3));
        int k = k14Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) kwb.B(f3, 0.5f, 1.0f, paint.getAlpha() * e));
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
            this.f.addRoundRect(rectF3, bm.O(16.0f), bm.O(16.0f), direction);
            paint.setColor(k14Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (j14Var != null) {
            this.f.addCircle(bm.M(15.0f) + j14Var.getLeft(), (j14Var.getBottom() + j14Var.getTop()) / 2.0f, bm.M(15.0f), direction);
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
        wn6 wn6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        k14 k14Var = this.r;
        h14 h14Var = k14Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                wn6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != h14Var && !k14Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof h14;
                    Long l = null;
                    if (z2) {
                        h14 h14Var2 = (h14) childAt;
                        Long l2 = h14Var2.a;
                        if (l2 == null) {
                            o34 o34Var = h14Var2.w;
                            if (o34Var != null && (stickerSet = o34Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = h14Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = h14Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof j14) {
                        l = Long.valueOf(((j14) childAt).h);
                    }
                    if (k14Var.O && z2) {
                        h14 h14Var3 = (h14) childAt;
                        if (h14Var3.b) {
                            h14Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (eo5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(t63.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) wn6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < bm.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(t63.h).start();
                        }
                        wn6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != k14Var.y || k14Var.W) && (childAt != k14Var.E || k14Var.b0)) {
                        paddingLeft = op9.w(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (h14Var != null) {
                Long l3 = h14Var.a;
                if (getPaddingRight() + h14Var.getMeasuredWidth() + paddingLeft <= k14Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - h14Var.getMeasuredWidth();
                    h14Var.layout(paddingLeft, i5 - (h14Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (h14Var.getMeasuredHeight() / 2) + i5);
                } else {
                    h14Var.layout(paddingLeft, i5 - (h14Var.getMeasuredHeight() / 2), h14Var.getMeasuredWidth() + paddingLeft, (h14Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (wn6Var.f(l3.longValue()) != null && ((Integer) wn6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        h14Var.setTranslationX(((Integer) wn6Var.f(l3.longValue())).intValue() - paddingLeft);
                        h14Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    wn6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!k14Var.W ? 1 : 0)) - (!k14Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (bm.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!k14Var.W ? 1 : 0) + (!k14Var.b0 ? 1 : 0) + i8);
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
        h14 h14Var;
        h14 h14Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        k14 k14Var = this.r;
        float f2 = 0.0f;
        if (!k14Var.W && (h14Var2 = k14Var.y) != null) {
            f = h14Var2.getAlpha() * bm.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!k14Var.b0 && (h14Var = k14Var.E) != null) {
            f2 = h14Var.getAlpha() * bm.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = bm.M(3.0f);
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
