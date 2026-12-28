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
public final class j24 extends LinearLayout {
    public final xo6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final q24 r;

    public j24(q24 q24Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = q24Var;
        this.h = z;
        this.n = z2;
        this.a = new xo6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(trh.b(i, 0, getChildCount() - 1));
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
        q24 q24Var = this.r;
        boolean z = q24Var.h;
        p24 p24Var = q24Var.J;
        for (Map.Entry entry : q24Var.K.entrySet()) {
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
        sn snVar = q24Var.r;
        if (snVar == null) {
            snVar = new sn(350L, this, h63.h);
            q24Var.r = snVar;
        }
        float f3 = 0.0f;
        if (q24Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float f4 = snVar.f(false, f);
        int floor = (int) Math.floor(q24Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(q24Var.N));
        float f5 = q24Var.N - floor;
        RectF rectF3 = this.e;
        nm.Z1(f5, rectF, rectF2, rectF3);
        if (p24Var != null) {
            float f6 = q24Var.N;
            if (q24Var.H != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f6 - (i + 1)));
        }
        float f7 = q24Var.O;
        float f8 = (1.0f - f7) * 4.0f * f7;
        float A = emb.A(f8, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = emb.B(f8, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = nm.M(nm.V1(8.0f, 16.0f, f3));
        int k = q24Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) emb.B(f3, 0.5f, 1.0f, paint.getAlpha() * f4));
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
            this.f.addRoundRect(rectF3, nm.O(16.0f), nm.O(16.0f), direction);
            paint.setColor(q24Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (p24Var != null) {
            this.f.addCircle(nm.M(15.0f) + p24Var.getLeft(), (p24Var.getBottom() + p24Var.getTop()) / 2.0f, nm.M(15.0f), direction);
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
        xo6 xo6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        q24 q24Var = this.r;
        n24 n24Var = q24Var.I;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                xo6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != n24Var && !q24Var.K.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof n24;
                    Long l = null;
                    if (z2) {
                        n24 n24Var2 = (n24) childAt;
                        Long l2 = n24Var2.a;
                        if (l2 == null) {
                            i44 i44Var = n24Var2.w;
                            if (i44Var != null && (stickerSet = i44Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = n24Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = n24Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof p24) {
                        l = Long.valueOf(((p24) childAt).h);
                    }
                    if (q24Var.R && z2) {
                        n24 n24Var3 = (n24) childAt;
                        if (n24Var3.b) {
                            n24Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (ep5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(h63.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) xo6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < nm.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(h63.h).start();
                        }
                        xo6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != q24Var.y || q24Var.c0) && (childAt != q24Var.H || q24Var.e0)) {
                        paddingLeft = g59.v(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (n24Var != null) {
                Long l3 = n24Var.a;
                if (getPaddingRight() + n24Var.getMeasuredWidth() + paddingLeft <= q24Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - n24Var.getMeasuredWidth();
                    n24Var.layout(paddingLeft, i5 - (n24Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (n24Var.getMeasuredHeight() / 2) + i5);
                } else {
                    n24Var.layout(paddingLeft, i5 - (n24Var.getMeasuredHeight() / 2), n24Var.getMeasuredWidth() + paddingLeft, (n24Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (xo6Var.f(l3.longValue()) != null && ((Integer) xo6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        n24Var.setTranslationX(((Integer) xo6Var.f(l3.longValue())).intValue() - paddingLeft);
                        n24Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    xo6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!q24Var.c0 ? 1 : 0)) - (!q24Var.e0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (nm.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!q24Var.c0 ? 1 : 0) + (!q24Var.e0 ? 1 : 0) + i8);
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
        n24 n24Var;
        n24 n24Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        q24 q24Var = this.r;
        float f2 = 0.0f;
        if (!q24Var.c0 && (n24Var2 = q24Var.y) != null) {
            f = n24Var2.getAlpha() * nm.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!q24Var.e0 && (n24Var = q24Var.H) != null) {
            f2 = n24Var.getAlpha() * nm.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = nm.M(3.0f);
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
