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
public final class go5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final rxb a;
    public final gn b;
    public final gn c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public go5(Context context, rxb rxbVar) {
        super(context);
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = rxbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, x2f.x(-1, -1, 8388611));
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setTypeface(bm.o());
        gn gnVar = new gn(new Runnable(this) {
            public final go5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                go5 go5Var = this.b;
                switch (b) {
                    case 0:
                        go5Var.invalidate();
                        LinearLayout linearLayout2 = go5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        go5Var.invalidate();
                        LinearLayout linearLayout3 = go5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.b = gnVar;
        gnVar.g = 180L;
        gn gnVar2 = new gn(new Runnable(this) {
            public final go5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                go5 go5Var = this.b;
                switch (b) {
                    case 0:
                        go5Var.invalidate();
                        LinearLayout linearLayout2 = go5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        go5Var.invalidate();
                        LinearLayout linearLayout3 = go5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.c = gnVar2;
        gnVar2.g = 180L;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
    }

    public final void a(int i, boolean z) {
        this.n = i;
        LinearLayout linearLayout = this.d;
        boolean z2 = !z;
        this.b.e(z2, linearLayout.getChildAt(i).getLeft());
        this.c.e(z2, linearLayout.getChildAt(i).getRight());
    }

    public final void b(ArrayList arrayList, pl7 pl7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            wb wbVar = new wb(getContext(), (byte) 16);
            wbVar.setDrawingCacheEnabled(false);
            wbVar.setOnClickListener(new ue(this, i, pl7Var, (byte) 8));
            wbVar.setPadding(bm.M(12.0f), bm.M(5.0f), bm.M(12.0f), bm.M(5.0f));
            LinearLayout.LayoutParams o = x2f.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = bm.M(4.0f);
            }
            wbVar.b = new mub(charSequence, this.f);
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
        this.r.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), direction);
        this.r.close();
        this.s.rewind();
        Path path = this.s;
        LinearLayout linearLayout = this.d;
        path.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        rxb rxbVar = this.a;
        if (z) {
            u0 = vxb.p1(0.1f, vxb.u0(vxb.xi, rxbVar));
        } else {
            u0 = vxb.u0(vxb.s6, rxbVar) & 520093695;
        }
        Paint paint = this.e;
        paint.setColor(u0);
        canvas.drawPath(this.r, paint);
        int u03 = vxb.u0(vxb.s6, rxbVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(u03);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.h) {
            u02 = vxb.u0(vxb.xi, rxbVar);
        } else {
            u02 = vxb.u0(vxb.S8, rxbVar);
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
