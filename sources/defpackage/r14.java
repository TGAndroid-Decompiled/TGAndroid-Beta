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
public final class r14 extends LinearLayout {
    public final wo6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final y14 r;

    public r14(y14 y14Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = y14Var;
        this.h = z;
        this.n = z2;
        this.a = new wo6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(q4f.b(i, 0, getChildCount() - 1));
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
        y14 y14Var = this.r;
        boolean z = y14Var.h;
        x14 x14Var = y14Var.G;
        for (Map.Entry entry : y14Var.H.entrySet()) {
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
        gn gnVar = y14Var.r;
        if (gnVar == null) {
            gnVar = new gn(350L, this, f73.h);
            y14Var.r = gnVar;
        }
        float f3 = 0.0f;
        if (y14Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = gnVar.e(false, f);
        int floor = (int) Math.floor(y14Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(y14Var.K));
        float f4 = y14Var.K - floor;
        RectF rectF3 = this.e;
        bm.Y1(f4, rectF, rectF2, rectF3);
        if (x14Var != null) {
            float f5 = y14Var.K;
            if (y14Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = y14Var.L;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float f8 = n4c.f(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float z2 = n4c.z(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - f8, rectF3.centerY() - z2, rectF3.centerX() + f8, rectF3.centerY() + z2);
        float M = bm.M(bm.U1(8.0f, 16.0f, f3));
        int k = y14Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) n4c.z(f3, 0.5f, 1.0f, paint.getAlpha() * e));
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
            paint.setColor(y14Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (x14Var != null) {
            this.f.addCircle(bm.M(15.0f) + x14Var.getLeft(), (x14Var.getBottom() + x14Var.getTop()) / 2.0f, bm.M(15.0f), direction);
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
        wo6 wo6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        y14 y14Var = this.r;
        v14 v14Var = y14Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                wo6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != v14Var && !y14Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof v14;
                    Long l = null;
                    if (z2) {
                        v14 v14Var2 = (v14) childAt;
                        Long l2 = v14Var2.a;
                        if (l2 == null) {
                            d44 d44Var = v14Var2.w;
                            if (d44Var != null && (stickerSet = d44Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = v14Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = v14Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof x14) {
                        l = Long.valueOf(((x14) childAt).h);
                    }
                    if (y14Var.O && z2) {
                        v14 v14Var3 = (v14) childAt;
                        if (v14Var3.b) {
                            v14Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (dp5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(f73.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) wo6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < bm.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(f73.h).start();
                        }
                        wo6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != y14Var.y || y14Var.W) && (childAt != y14Var.E || y14Var.b0)) {
                        paddingLeft = ss9.v(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (v14Var != null) {
                Long l3 = v14Var.a;
                if (getPaddingRight() + v14Var.getMeasuredWidth() + paddingLeft <= y14Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - v14Var.getMeasuredWidth();
                    v14Var.layout(paddingLeft, i5 - (v14Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (v14Var.getMeasuredHeight() / 2) + i5);
                } else {
                    v14Var.layout(paddingLeft, i5 - (v14Var.getMeasuredHeight() / 2), v14Var.getMeasuredWidth() + paddingLeft, (v14Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (wo6Var.f(l3.longValue()) != null && ((Integer) wo6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        v14Var.setTranslationX(((Integer) wo6Var.f(l3.longValue())).intValue() - paddingLeft);
                        v14Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    wo6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!y14Var.W ? 1 : 0)) - (!y14Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (bm.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!y14Var.W ? 1 : 0) + (!y14Var.b0 ? 1 : 0) + i8);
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
        v14 v14Var;
        v14 v14Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        y14 y14Var = this.r;
        float f2 = 0.0f;
        if (!y14Var.W && (v14Var2 = y14Var.y) != null) {
            f = v14Var2.getAlpha() * bm.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!y14Var.b0 && (v14Var = y14Var.E) != null) {
            f2 = v14Var.getAlpha() * bm.M(33.0f);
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
