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
public final class n54 extends LinearLayout {
    public final fv6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final u54 r;

    public n54(u54 u54Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = u54Var;
        this.h = z;
        this.n = z2;
        this.a = new fv6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(x0h.b(i, 0, getChildCount() - 1));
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
        u54 u54Var = this.r;
        boolean z = u54Var.h;
        t54 t54Var = u54Var.J;
        for (Map.Entry entry : u54Var.K.entrySet()) {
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
        go goVar = u54Var.r;
        if (goVar == null) {
            goVar = new go(350L, this, d93.h);
            u54Var.r = goVar;
        }
        float f3 = 0.0f;
        if (u54Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float f4 = goVar.f(false, f);
        int floor = (int) Math.floor(u54Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(u54Var.N));
        float f5 = u54Var.N - floor;
        RectF rectF3 = this.e;
        an.Z1(f5, rectF, rectF2, rectF3);
        if (t54Var != null) {
            float f6 = u54Var.N;
            if (u54Var.H != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f6 - (i + 1)));
        }
        float f7 = u54Var.O;
        float f8 = (1.0f - f7) * 4.0f * f7;
        float A = ayb.A(f8, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = ayb.B(f8, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = an.M(an.V1(8.0f, 16.0f, f3));
        int k = u54Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) ayb.B(f3, 0.5f, 1.0f, paint.getAlpha() * f4));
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
            this.f.addRoundRect(rectF3, an.O(16.0f), an.O(16.0f), direction);
            paint.setColor(u54Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (t54Var != null) {
            this.f.addCircle(an.M(15.0f) + t54Var.getLeft(), (t54Var.getBottom() + t54Var.getTop()) / 2.0f, an.M(15.0f), direction);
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
        fv6 fv6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        u54 u54Var = this.r;
        r54 r54Var = u54Var.I;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                fv6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != r54Var && !u54Var.K.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof r54;
                    Long l = null;
                    if (z2) {
                        r54 r54Var2 = (r54) childAt;
                        Long l2 = r54Var2.a;
                        if (l2 == null) {
                            x74 x74Var = r54Var2.w;
                            if (x74Var != null && (stickerSet = x74Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = r54Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = r54Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof t54) {
                        l = Long.valueOf(((t54) childAt).h);
                    }
                    if (u54Var.R && z2) {
                        r54 r54Var3 = (r54) childAt;
                        if (r54Var3.b) {
                            r54Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (tu5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(d93.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) fv6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < an.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(d93.h).start();
                        }
                        fv6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != u54Var.y || u54Var.c0) && (childAt != u54Var.H || u54Var.e0)) {
                        paddingLeft = de9.v(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (r54Var != null) {
                Long l3 = r54Var.a;
                if (getPaddingRight() + r54Var.getMeasuredWidth() + paddingLeft <= u54Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - r54Var.getMeasuredWidth();
                    r54Var.layout(paddingLeft, i5 - (r54Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (r54Var.getMeasuredHeight() / 2) + i5);
                } else {
                    r54Var.layout(paddingLeft, i5 - (r54Var.getMeasuredHeight() / 2), r54Var.getMeasuredWidth() + paddingLeft, (r54Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (fv6Var.f(l3.longValue()) != null && ((Integer) fv6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        r54Var.setTranslationX(((Integer) fv6Var.f(l3.longValue())).intValue() - paddingLeft);
                        r54Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    fv6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!u54Var.c0 ? 1 : 0)) - (!u54Var.e0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (an.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!u54Var.c0 ? 1 : 0) + (!u54Var.e0 ? 1 : 0) + i8);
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
        r54 r54Var;
        r54 r54Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        u54 u54Var = this.r;
        float f2 = 0.0f;
        if (!u54Var.c0 && (r54Var2 = u54Var.y) != null) {
            f = r54Var2.getAlpha() * an.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!u54Var.e0 && (r54Var = u54Var.H) != null) {
            f2 = r54Var.getAlpha() * an.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = an.M(3.0f);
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
