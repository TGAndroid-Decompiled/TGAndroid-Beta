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
public final class q04 extends LinearLayout {
    public final bm6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final x04 r;

    public q04(x04 x04Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = x04Var;
        this.h = z;
        this.n = z2;
        this.a = new bm6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(o3i.b(i, 0, getChildCount() - 1));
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
        x04 x04Var = this.r;
        boolean z = x04Var.h;
        w04 w04Var = x04Var.J;
        for (Map.Entry entry : x04Var.K.entrySet()) {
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
        un unVar = x04Var.r;
        if (unVar == null) {
            unVar = new un(350L, this, t43.h);
            x04Var.r = unVar;
        }
        float f3 = 0.0f;
        if (x04Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float f4 = unVar.f(false, f);
        int floor = (int) Math.floor(x04Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(x04Var.N));
        float f5 = x04Var.N - floor;
        RectF rectF3 = this.e;
        pm.Z1(f5, rectF, rectF2, rectF3);
        if (w04Var != null) {
            float f6 = x04Var.N;
            if (x04Var.H != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f6 - (i + 1)));
        }
        float f7 = x04Var.O;
        float f8 = (1.0f - f7) * 4.0f * f7;
        float A = loa.A(f8, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = loa.B(f8, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = pm.M(pm.V1(8.0f, 16.0f, f3));
        int k = x04Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) loa.B(f3, 0.5f, 1.0f, paint.getAlpha() * f4));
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
            this.f.addRoundRect(rectF3, pm.O(16.0f), pm.O(16.0f), direction);
            paint.setColor(x04Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (w04Var != null) {
            this.f.addCircle(pm.M(15.0f) + w04Var.getLeft(), (w04Var.getBottom() + w04Var.getTop()) / 2.0f, pm.M(15.0f), direction);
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
        bm6 bm6Var;
        long j;
        rzc rzcVar;
        x04 x04Var = this.r;
        u04 u04Var = x04Var.I;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                bm6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != u04Var && !x04Var.K.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof u04;
                    Long l = null;
                    if (z2) {
                        u04 u04Var2 = (u04) childAt;
                        Long l2 = u04Var2.a;
                        if (l2 == null) {
                            o24 o24Var = u04Var2.w;
                            if (o24Var != null && (rzcVar = o24Var.b) != null) {
                                l = Long.valueOf(rzcVar.id);
                            } else {
                                l2 = u04Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = u04Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof w04) {
                        l = Long.valueOf(((w04) childAt).h);
                    }
                    if (x04Var.R && z2) {
                        u04 u04Var3 = (u04) childAt;
                        if (u04Var3.b) {
                            u04Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (cm5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(t43.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) bm6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < pm.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(t43.h).start();
                        }
                        bm6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != x04Var.y || x04Var.c0) && (childAt != x04Var.H || x04Var.e0)) {
                        paddingLeft = dd8.v(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (u04Var != null) {
                Long l3 = u04Var.a;
                if (getPaddingRight() + u04Var.getMeasuredWidth() + paddingLeft <= x04Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - u04Var.getMeasuredWidth();
                    u04Var.layout(paddingLeft, i5 - (u04Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (u04Var.getMeasuredHeight() / 2) + i5);
                } else {
                    u04Var.layout(paddingLeft, i5 - (u04Var.getMeasuredHeight() / 2), u04Var.getMeasuredWidth() + paddingLeft, (u04Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (bm6Var.f(l3.longValue()) != null && ((Integer) bm6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        u04Var.setTranslationX(((Integer) bm6Var.f(l3.longValue())).intValue() - paddingLeft);
                        u04Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    bm6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!x04Var.c0 ? 1 : 0)) - (!x04Var.e0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (pm.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!x04Var.c0 ? 1 : 0) + (!x04Var.e0 ? 1 : 0) + i8);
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
        u04 u04Var;
        u04 u04Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        x04 x04Var = this.r;
        float f2 = 0.0f;
        if (!x04Var.c0 && (u04Var2 = x04Var.y) != null) {
            f = u04Var2.getAlpha() * pm.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!x04Var.e0 && (u04Var = x04Var.H) != null) {
            f2 = u04Var.getAlpha() * pm.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = pm.M(3.0f);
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
