package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class oo5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final ule a;
    public final sn b;
    public final sn c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public oo5(Context context, ule uleVar) {
        super(context);
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = uleVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, euh.x(-1, -1, 8388611));
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setTypeface(nm.o());
        sn snVar = new sn(new Runnable(this) {
            public final oo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                oo5 oo5Var = this.b;
                switch (b) {
                    case 0:
                        oo5Var.invalidate();
                        LinearLayout linearLayout2 = oo5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        oo5Var.invalidate();
                        LinearLayout linearLayout3 = oo5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.b = snVar;
        snVar.g = 180L;
        sn snVar2 = new sn(new Runnable(this) {
            public final oo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                oo5 oo5Var = this.b;
                switch (b) {
                    case 0:
                        oo5Var.invalidate();
                        LinearLayout linearLayout2 = oo5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        oo5Var.invalidate();
                        LinearLayout linearLayout3 = oo5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.c = snVar2;
        snVar2.g = 180L;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
    }

    public final void a(int i, boolean z) {
        this.n = i;
        LinearLayout linearLayout = this.d;
        boolean z2 = !z;
        this.b.f(z2, linearLayout.getChildAt(i).getLeft());
        this.c.f(z2, linearLayout.getChildAt(i).getRight());
    }

    public final void b(ArrayList arrayList, vm7 vm7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            ub ubVar = new ub(getContext(), (byte) 17);
            ubVar.setDrawingCacheEnabled(false);
            ubVar.setOnClickListener(new yf(this, i, vm7Var, (byte) 8));
            ubVar.setPadding(nm.M(12.0f), nm.M(5.0f), nm.M(12.0f), nm.M(5.0f));
            LinearLayout.LayoutParams o = euh.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = nm.M(4.0f);
            }
            ubVar.b = new mie(charSequence, this.f);
            linearLayout.addView(ubVar, o);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        int u02;
        RectF rectF = w;
        rectF.set(this.b.c(), 0.0f, this.c.c(), getMeasuredHeight());
        this.r.rewind();
        Path.Direction direction = Path.Direction.CW;
        this.r.addRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), direction);
        this.r.close();
        this.s.rewind();
        Path path = this.s;
        LinearLayout linearLayout = this.d;
        path.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        ule uleVar = this.a;
        if (z) {
            u0 = yle.q1(0.1f, yle.u0(yle.xi, uleVar));
        } else {
            u0 = yle.u0(yle.s6, uleVar) & 520093695;
        }
        Paint paint = this.e;
        paint.setColor(u0);
        canvas.drawPath(this.r, paint);
        int u03 = yle.u0(yle.s6, uleVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(u03);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.h) {
            u02 = yle.u0(yle.xi, uleVar);
        } else {
            u02 = yle.u0(yle.S8, uleVar);
        }
        textPaint.setColor(u02);
        canvas.save();
        canvas.clipPath(this.r);
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View childAt = linearLayout.getChildAt(i);
            if (rectF.right >= childAt.getLeft() && rectF.left <= childAt.getRight()) {
                canvas.save();
                canvas.translate(childAt.getLeft(), childAt.getTop());
                childAt.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a(this.n, false);
    }

    public void setAccent(boolean z) {
        this.h = z;
    }
}
