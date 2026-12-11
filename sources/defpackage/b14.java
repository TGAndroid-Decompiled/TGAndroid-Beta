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
public final class b14 extends LinearLayout {
    public final vn6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final i14 r;

    public b14(i14 i14Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = i14Var;
        this.h = z;
        this.n = z2;
        this.a = new vn6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(i2f.b(i, 0, getChildCount() - 1));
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
        i14 i14Var = this.r;
        boolean z = i14Var.h;
        h14 h14Var = i14Var.G;
        for (Map.Entry entry : i14Var.H.entrySet()) {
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
        fn fnVar = i14Var.r;
        if (fnVar == null) {
            fnVar = new fn(350L, this, r63.h);
            i14Var.r = fnVar;
        }
        float f3 = 0.0f;
        if (i14Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = fnVar.e(false, f);
        int floor = (int) Math.floor(i14Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(i14Var.K));
        float f4 = i14Var.K - floor;
        RectF rectF3 = this.e;
        am.Y1(f4, rectF, rectF2, rectF3);
        if (h14Var != null) {
            float f5 = i14Var.K;
            if (i14Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = i14Var.L;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float z2 = gwb.z(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = gwb.B(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - B, rectF3.centerX() + z2, rectF3.centerY() + B);
        float M = am.M(am.U1(8.0f, 16.0f, f3));
        int k = i14Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) gwb.B(f3, 0.5f, 1.0f, paint.getAlpha() * e));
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
            this.f.addRoundRect(rectF3, am.O(16.0f), am.O(16.0f), direction);
            paint.setColor(i14Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (h14Var != null) {
            this.f.addCircle(am.M(15.0f) + h14Var.getLeft(), (h14Var.getBottom() + h14Var.getTop()) / 2.0f, am.M(15.0f), direction);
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
        vn6 vn6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        i14 i14Var = this.r;
        f14 f14Var = i14Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                vn6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != f14Var && !i14Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof f14;
                    Long l = null;
                    if (z2) {
                        f14 f14Var2 = (f14) childAt;
                        Long l2 = f14Var2.a;
                        if (l2 == null) {
                            m34 m34Var = f14Var2.w;
                            if (m34Var != null && (stickerSet = m34Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = f14Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = f14Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof h14) {
                        l = Long.valueOf(((h14) childAt).h);
                    }
                    if (i14Var.O && z2) {
                        f14 f14Var3 = (f14) childAt;
                        if (f14Var3.b) {
                            f14Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (do5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(r63.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) vn6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < am.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(r63.h).start();
                        }
                        vn6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != i14Var.y || i14Var.W) && (childAt != i14Var.E || i14Var.b0)) {
                        paddingLeft = gp9.w(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (f14Var != null) {
                Long l3 = f14Var.a;
                if (getPaddingRight() + f14Var.getMeasuredWidth() + paddingLeft <= i14Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - f14Var.getMeasuredWidth();
                    f14Var.layout(paddingLeft, i5 - (f14Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (f14Var.getMeasuredHeight() / 2) + i5);
                } else {
                    f14Var.layout(paddingLeft, i5 - (f14Var.getMeasuredHeight() / 2), f14Var.getMeasuredWidth() + paddingLeft, (f14Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (vn6Var.f(l3.longValue()) != null && ((Integer) vn6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        f14Var.setTranslationX(((Integer) vn6Var.f(l3.longValue())).intValue() - paddingLeft);
                        f14Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    vn6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!i14Var.W ? 1 : 0)) - (!i14Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (am.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!i14Var.W ? 1 : 0) + (!i14Var.b0 ? 1 : 0) + i8);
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
        f14 f14Var;
        f14 f14Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        i14 i14Var = this.r;
        float f2 = 0.0f;
        if (!i14Var.W && (f14Var2 = i14Var.y) != null) {
            f = f14Var2.getAlpha() * am.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!i14Var.b0 && (f14Var = i14Var.E) != null) {
            f2 = f14Var.getAlpha() * am.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = am.M(3.0f);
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
