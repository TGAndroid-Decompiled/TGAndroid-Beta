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
public final class m44 extends LinearLayout {
    public final cu6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final t44 r;

    public m44(t44 t44Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = t44Var;
        this.h = z;
        this.n = z2;
        this.a = new cu6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(dff.b(i, 0, getChildCount() - 1));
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
        t44 t44Var = this.r;
        boolean z = t44Var.h;
        s44 s44Var = t44Var.J;
        for (Map.Entry entry : t44Var.K.entrySet()) {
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
        hn hnVar = t44Var.r;
        if (hnVar == null) {
            hnVar = new hn(350L, this, i83.h);
            t44Var.r = hnVar;
        }
        float f3 = 0.0f;
        if (t44Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = hnVar.e(false, f);
        int floor = (int) Math.floor(t44Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(t44Var.N));
        float f4 = t44Var.N - floor;
        RectF rectF3 = this.e;
        cm.Y1(f4, rectF, rectF2, rectF3);
        if (s44Var != null) {
            float f5 = t44Var.N;
            if (t44Var.H != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = t44Var.O;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float A = cyb.A(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = cyb.B(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = cm.M(cm.U1(8.0f, 16.0f, f3));
        int k = t44Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) cyb.B(f3, 0.5f, 1.0f, paint.getAlpha() * e));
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
            this.f.addRoundRect(rectF3, cm.O(16.0f), cm.O(16.0f), direction);
            paint.setColor(t44Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (s44Var != null) {
            this.f.addCircle(cm.M(15.0f) + s44Var.getLeft(), (s44Var.getBottom() + s44Var.getTop()) / 2.0f, cm.M(15.0f), direction);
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
        cu6 cu6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        t44 t44Var = this.r;
        q44 q44Var = t44Var.I;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                cu6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != q44Var && !t44Var.K.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof q44;
                    Long l = null;
                    if (z2) {
                        q44 q44Var2 = (q44) childAt;
                        Long l2 = q44Var2.a;
                        if (l2 == null) {
                            w64 w64Var = q44Var2.w;
                            if (w64Var != null && (stickerSet = w64Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = q44Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = q44Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof s44) {
                        l = Long.valueOf(((s44) childAt).h);
                    }
                    if (t44Var.R && z2) {
                        q44 q44Var3 = (q44) childAt;
                        if (q44Var3.b) {
                            q44Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (vt5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(i83.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) cu6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < cm.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(i83.h).start();
                        }
                        cu6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != t44Var.y || t44Var.c0) && (childAt != t44Var.H || t44Var.e0)) {
                        paddingLeft = le9.w(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (q44Var != null) {
                Long l3 = q44Var.a;
                if (getPaddingRight() + q44Var.getMeasuredWidth() + paddingLeft <= t44Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - q44Var.getMeasuredWidth();
                    q44Var.layout(paddingLeft, i5 - (q44Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (q44Var.getMeasuredHeight() / 2) + i5);
                } else {
                    q44Var.layout(paddingLeft, i5 - (q44Var.getMeasuredHeight() / 2), q44Var.getMeasuredWidth() + paddingLeft, (q44Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (cu6Var.f(l3.longValue()) != null && ((Integer) cu6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        q44Var.setTranslationX(((Integer) cu6Var.f(l3.longValue())).intValue() - paddingLeft);
                        q44Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    cu6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!t44Var.c0 ? 1 : 0)) - (!t44Var.e0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (cm.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!t44Var.c0 ? 1 : 0) + (!t44Var.e0 ? 1 : 0) + i8);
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
        q44 q44Var;
        q44 q44Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        t44 t44Var = this.r;
        float f2 = 0.0f;
        if (!t44Var.c0 && (q44Var2 = t44Var.y) != null) {
            f = q44Var2.getAlpha() * cm.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!t44Var.e0 && (q44Var = t44Var.H) != null) {
            f2 = q44Var.getAlpha() * cm.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = cm.M(3.0f);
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
