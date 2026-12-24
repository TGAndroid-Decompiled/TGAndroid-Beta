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
public final class q14 extends LinearLayout {
    public final kp6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final x14 r;

    public q14(x14 x14Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = x14Var;
        this.h = z;
        this.n = z2;
        this.a = new kp6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(t7f.b(i, 0, getChildCount() - 1));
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
        x14 x14Var = this.r;
        boolean z = x14Var.h;
        w14 w14Var = x14Var.G;
        for (Map.Entry entry : x14Var.H.entrySet()) {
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
        gn gnVar = x14Var.r;
        if (gnVar == null) {
            gnVar = new gn(350L, this, a73.h);
            x14Var.r = gnVar;
        }
        float f3 = 0.0f;
        if (x14Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float f4 = gnVar.f(false, f);
        int floor = (int) Math.floor(x14Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(x14Var.K));
        float f5 = x14Var.K - floor;
        RectF rectF3 = this.e;
        bm.Z1(f5, rectF, rectF2, rectF3);
        if (w14Var != null) {
            float f6 = x14Var.K;
            if (x14Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f6 - (i + 1)));
        }
        float f7 = x14Var.L;
        float f8 = (1.0f - f7) * 4.0f * f7;
        float z2 = m0c.z(f8, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = m0c.B(f8, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - B, rectF3.centerX() + z2, rectF3.centerY() + B);
        float M = bm.M(bm.V1(8.0f, 16.0f, f3));
        int k = x14Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) m0c.B(f3, 0.5f, 1.0f, paint.getAlpha() * f4));
        } else {
            paint.setAlpha((int) (paint.getAlpha() * f4));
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
            paint.setColor(x14Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (w14Var != null) {
            this.f.addCircle(bm.M(15.0f) + w14Var.getLeft(), (w14Var.getBottom() + w14Var.getTop()) / 2.0f, bm.M(15.0f), direction);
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
        kp6 kp6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        x14 x14Var = this.r;
        u14 u14Var = x14Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                kp6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != u14Var && !x14Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof u14;
                    Long l = null;
                    if (z2) {
                        u14 u14Var2 = (u14) childAt;
                        Long l2 = u14Var2.a;
                        if (l2 == null) {
                            b44 b44Var = u14Var2.w;
                            if (b44Var != null && (stickerSet = b44Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = u14Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = u14Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof w14) {
                        l = Long.valueOf(((w14) childAt).h);
                    }
                    if (x14Var.O && z2) {
                        u14 u14Var3 = (u14) childAt;
                        if (u14Var3.b) {
                            u14Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (op5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(a73.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) kp6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < bm.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(a73.h).start();
                        }
                        kp6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != x14Var.y || x14Var.W) && (childAt != x14Var.E || x14Var.b0)) {
                        paddingLeft = nu9.w(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (u14Var != null) {
                Long l3 = u14Var.a;
                if (getPaddingRight() + u14Var.getMeasuredWidth() + paddingLeft <= x14Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - u14Var.getMeasuredWidth();
                    u14Var.layout(paddingLeft, i5 - (u14Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (u14Var.getMeasuredHeight() / 2) + i5);
                } else {
                    u14Var.layout(paddingLeft, i5 - (u14Var.getMeasuredHeight() / 2), u14Var.getMeasuredWidth() + paddingLeft, (u14Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (kp6Var.f(l3.longValue()) != null && ((Integer) kp6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        u14Var.setTranslationX(((Integer) kp6Var.f(l3.longValue())).intValue() - paddingLeft);
                        u14Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    kp6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!x14Var.W ? 1 : 0)) - (!x14Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (bm.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!x14Var.W ? 1 : 0) + (!x14Var.b0 ? 1 : 0) + i8);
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
        u14 u14Var;
        u14 u14Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        x14 x14Var = this.r;
        float f2 = 0.0f;
        if (!x14Var.W && (u14Var2 = x14Var.y) != null) {
            f = u14Var2.getAlpha() * bm.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!x14Var.b0 && (u14Var = x14Var.E) != null) {
            f2 = u14Var.getAlpha() * bm.M(33.0f);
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
