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
public final class t54 extends LinearLayout {
    public final mv6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final a64 r;

    public t54(a64 a64Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = a64Var;
        this.h = z;
        this.n = z2;
        this.a = new mv6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(qhf.b(i, 0, getChildCount() - 1));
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
        a64 a64Var = this.r;
        boolean z = a64Var.h;
        z54 z54Var = a64Var.J;
        for (Map.Entry entry : a64Var.K.entrySet()) {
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
        io ioVar = a64Var.r;
        if (ioVar == null) {
            ioVar = new io(350L, this, m93.h);
            a64Var.r = ioVar;
        }
        float f3 = 0.0f;
        if (a64Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float f4 = ioVar.f(false, f);
        int floor = (int) Math.floor(a64Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(a64Var.N));
        float f5 = a64Var.N - floor;
        RectF rectF3 = this.e;
        cn.Z1(f5, rectF, rectF2, rectF3);
        if (z54Var != null) {
            float f6 = a64Var.N;
            if (a64Var.H != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f6 - (i + 1)));
        }
        float f7 = a64Var.O;
        float f8 = (1.0f - f7) * 4.0f * f7;
        float A = xyb.A(f8, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = xyb.B(f8, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = cn.M(cn.V1(8.0f, 16.0f, f3));
        int k = a64Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) xyb.B(f3, 0.5f, 1.0f, paint.getAlpha() * f4));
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
            this.f.addRoundRect(rectF3, cn.O(16.0f), cn.O(16.0f), direction);
            paint.setColor(a64Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (z54Var != null) {
            this.f.addCircle(cn.M(15.0f) + z54Var.getLeft(), (z54Var.getBottom() + z54Var.getTop()) / 2.0f, cn.M(15.0f), direction);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r.J) {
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
        mv6 mv6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        a64 a64Var = this.r;
        x54 x54Var = a64Var.I;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                mv6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != x54Var && !a64Var.K.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof x54;
                    Long l = null;
                    if (z2) {
                        x54 x54Var2 = (x54) childAt;
                        Long l2 = x54Var2.a;
                        if (l2 == null) {
                            d84 d84Var = x54Var2.w;
                            if (d84Var != null && (stickerSet = d84Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = x54Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = x54Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof z54) {
                        l = Long.valueOf(((z54) childAt).h);
                    }
                    if (a64Var.R && z2) {
                        x54 x54Var3 = (x54) childAt;
                        if (x54Var3.b) {
                            x54Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (cv5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(m93.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) mv6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < cn.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(m93.h).start();
                        }
                        mv6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != a64Var.y || a64Var.c0) && (childAt != a64Var.H || a64Var.e0)) {
                        paddingLeft = dg9.w(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (x54Var != null) {
                Long l3 = x54Var.a;
                if (getPaddingRight() + x54Var.getMeasuredWidth() + paddingLeft <= a64Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - x54Var.getMeasuredWidth();
                    x54Var.layout(paddingLeft, i5 - (x54Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (x54Var.getMeasuredHeight() / 2) + i5);
                } else {
                    x54Var.layout(paddingLeft, i5 - (x54Var.getMeasuredHeight() / 2), x54Var.getMeasuredWidth() + paddingLeft, (x54Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (mv6Var.f(l3.longValue()) != null && ((Integer) mv6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        x54Var.setTranslationX(((Integer) mv6Var.f(l3.longValue())).intValue() - paddingLeft);
                        x54Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    mv6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!a64Var.c0 ? 1 : 0)) - (!a64Var.e0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (cn.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!a64Var.c0 ? 1 : 0) + (!a64Var.e0 ? 1 : 0) + i8);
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
        x54 x54Var;
        x54 x54Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        a64 a64Var = this.r;
        float f2 = 0.0f;
        if (!a64Var.c0 && (x54Var2 = a64Var.y) != null) {
            f = x54Var2.getAlpha() * cn.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!a64Var.e0 && (x54Var = a64Var.H) != null) {
            f2 = x54Var.getAlpha() * cn.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = cn.M(3.0f);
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
