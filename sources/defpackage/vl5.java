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
public final class vl5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final stb a;
    public final um b;
    public final um c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public vl5(Context context, stb stbVar) {
        super(context);
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = stbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, sye.x(-1, -1, 8388611));
        textPaint.setTextSize(pl.M(13.0f));
        textPaint.setTypeface(pl.o());
        um umVar = new um(new Runnable(this) {
            public final vl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                vl5 vl5Var = this.b;
                switch (b) {
                    case 0:
                        vl5Var.invalidate();
                        LinearLayout linearLayout2 = vl5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        vl5Var.invalidate();
                        LinearLayout linearLayout3 = vl5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.b = umVar;
        umVar.g = 180L;
        um umVar2 = new um(new Runnable(this) {
            public final vl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                vl5 vl5Var = this.b;
                switch (b) {
                    case 0:
                        vl5Var.invalidate();
                        LinearLayout linearLayout2 = vl5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        vl5Var.invalidate();
                        LinearLayout linearLayout3 = vl5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.c = umVar2;
        umVar2.g = 180L;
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

    public final void b(ArrayList arrayList, ij7 ij7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            tb tbVar = new tb(getContext(), (byte) 16);
            tbVar.setDrawingCacheEnabled(false);
            tbVar.setOnClickListener(new ie(this, i, ij7Var, (byte) 8));
            tbVar.setPadding(pl.M(12.0f), pl.M(5.0f), pl.M(12.0f), pl.M(5.0f));
            LinearLayout.LayoutParams o = sye.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = pl.M(4.0f);
            }
            tbVar.b = new nqb(charSequence, this.f);
            linearLayout.addView(tbVar, o);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        int v02;
        RectF rectF = w;
        rectF.set(this.b.c(), 0.0f, this.c.c(), getMeasuredHeight());
        this.r.rewind();
        Path.Direction direction = Path.Direction.CW;
        this.r.addRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), direction);
        this.r.close();
        this.s.rewind();
        Path path = this.s;
        LinearLayout linearLayout = this.d;
        path.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        stb stbVar = this.a;
        if (z) {
            v0 = wtb.p1(0.1f, wtb.v0(wtb.Fi, stbVar));
        } else {
            v0 = wtb.v0(wtb.y6, stbVar) & 520093695;
        }
        Paint paint = this.e;
        paint.setColor(v0);
        canvas.drawPath(this.r, paint);
        int v03 = wtb.v0(wtb.y6, stbVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(v03);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.h) {
            v02 = wtb.v0(wtb.Fi, stbVar);
        } else {
            v02 = wtb.v0(wtb.Y8, stbVar);
        }
        textPaint.setColor(v02);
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
