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
public final class cz3 extends LinearLayout {
    public final ik6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final jz3 r;

    public cz3(jz3 jz3Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = jz3Var;
        this.h = z;
        this.n = z2;
        this.a = new ik6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(xxe.b(i, 0, getChildCount() - 1));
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
        jz3 jz3Var = this.r;
        boolean z = jz3Var.h;
        iz3 iz3Var = jz3Var.G;
        for (Map.Entry entry : jz3Var.H.entrySet()) {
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
        mm mmVar = jz3Var.r;
        if (mmVar == null) {
            mmVar = new mm(350L, this, v43.h);
            jz3Var.r = mmVar;
        }
        float f3 = 0.0f;
        if (jz3Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = mmVar.e(false, f);
        int floor = (int) Math.floor(jz3Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(jz3Var.K));
        float f4 = jz3Var.K - floor;
        RectF rectF3 = this.e;
        hl.W1(f4, rectF, rectF2, rectF3);
        if (iz3Var != null) {
            float f5 = jz3Var.K;
            if (jz3Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = jz3Var.L;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float A = irb.A(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = irb.B(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = hl.M(hl.S1(8.0f, 16.0f, f3));
        int k = jz3Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) irb.B(f3, 0.5f, 1.0f, paint.getAlpha() * e));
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
            this.f.addRoundRect(rectF3, hl.O(16.0f), hl.O(16.0f), direction);
            paint.setColor(jz3Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (iz3Var != null) {
            this.f.addCircle(hl.M(15.0f) + iz3Var.getLeft(), (iz3Var.getBottom() + iz3Var.getTop()) / 2.0f, hl.M(15.0f), direction);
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
        ik6 ik6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        jz3 jz3Var = this.r;
        gz3 gz3Var = jz3Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                ik6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != gz3Var && !jz3Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof gz3;
                    Long l = null;
                    if (z2) {
                        gz3 gz3Var2 = (gz3) childAt;
                        Long l2 = gz3Var2.a;
                        if (l2 == null) {
                            o14 o14Var = gz3Var2.w;
                            if (o14Var != null && (stickerSet = o14Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = gz3Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = gz3Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof iz3) {
                        l = Long.valueOf(((iz3) childAt).h);
                    }
                    if (jz3Var.O && z2) {
                        gz3 gz3Var3 = (gz3) childAt;
                        if (gz3Var3.b) {
                            gz3Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (uk5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(v43.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) ik6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < hl.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(v43.h).start();
                        }
                        ik6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != jz3Var.y || jz3Var.W) && (childAt != jz3Var.E || jz3Var.b0)) {
                        paddingLeft = jl9.v(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (gz3Var != null) {
                Long l3 = gz3Var.a;
                if (getPaddingRight() + gz3Var.getMeasuredWidth() + paddingLeft <= jz3Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - gz3Var.getMeasuredWidth();
                    gz3Var.layout(paddingLeft, i5 - (gz3Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (gz3Var.getMeasuredHeight() / 2) + i5);
                } else {
                    gz3Var.layout(paddingLeft, i5 - (gz3Var.getMeasuredHeight() / 2), gz3Var.getMeasuredWidth() + paddingLeft, (gz3Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (ik6Var.f(l3.longValue()) != null && ((Integer) ik6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        gz3Var.setTranslationX(((Integer) ik6Var.f(l3.longValue())).intValue() - paddingLeft);
                        gz3Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    ik6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!jz3Var.W ? 1 : 0)) - (!jz3Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (hl.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!jz3Var.W ? 1 : 0) + (!jz3Var.b0 ? 1 : 0) + i8);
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
        gz3 gz3Var;
        gz3 gz3Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        jz3 jz3Var = this.r;
        float f2 = 0.0f;
        if (!jz3Var.W && (gz3Var2 = jz3Var.y) != null) {
            f = gz3Var2.getAlpha() * hl.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!jz3Var.b0 && (gz3Var = jz3Var.E) != null) {
            f2 = gz3Var.getAlpha() * hl.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = hl.M(3.0f);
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
