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
public final class ku5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final h8c a;
    public final io b;
    public final io c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public ku5(Context context, h8c h8cVar) {
        super(context);
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = h8cVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, mgf.x(-1, -1, 8388611));
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setTypeface(cn.o());
        io ioVar = new io(new Runnable(this) {
            public final ku5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                ku5 ku5Var = this.b;
                switch (b) {
                    case 0:
                        ku5Var.invalidate();
                        LinearLayout linearLayout2 = ku5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        ku5Var.invalidate();
                        LinearLayout linearLayout3 = ku5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.b = ioVar;
        ioVar.g = 180L;
        io ioVar2 = new io(new Runnable(this) {
            public final ku5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                ku5 ku5Var = this.b;
                switch (b) {
                    case 0:
                        ku5Var.invalidate();
                        LinearLayout linearLayout2 = ku5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        ku5Var.invalidate();
                        LinearLayout linearLayout3 = ku5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.c = ioVar2;
        ioVar2.g = 180L;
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

    public final void b(ArrayList arrayList, xs7 xs7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            wb wbVar = new wb(getContext(), (byte) 16);
            wbVar.setDrawingCacheEnabled(false);
            wbVar.setOnClickListener(new wf(this, i, xs7Var, (byte) 8));
            wbVar.setPadding(cn.M(12.0f), cn.M(5.0f), cn.M(12.0f), cn.M(5.0f));
            LinearLayout.LayoutParams o = mgf.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = cn.M(4.0f);
            }
            wbVar.b = new z4c(charSequence, this.f);
            linearLayout.addView(wbVar, o);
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
        this.r.addRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), direction);
        this.r.close();
        this.s.rewind();
        Path path = this.s;
        LinearLayout linearLayout = this.d;
        path.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        h8c h8cVar = this.a;
        if (z) {
            u0 = l8c.q1(0.1f, l8c.u0(l8c.xi, h8cVar));
        } else {
            u0 = l8c.u0(l8c.s6, h8cVar) & 520093695;
        }
        Paint paint = this.e;
        paint.setColor(u0);
        canvas.drawPath(this.r, paint);
        int u03 = l8c.u0(l8c.s6, h8cVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(u03);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.h) {
            u02 = l8c.u0(l8c.xi, h8cVar);
        } else {
            u02 = l8c.u0(l8c.S8, h8cVar);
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
