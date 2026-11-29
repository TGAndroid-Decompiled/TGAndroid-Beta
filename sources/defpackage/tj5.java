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
public final class tj5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final wqb a;
    public final mn b;
    public final mn c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public tj5(Context context, wqb wqbVar) {
        super(context);
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = wqbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, dve.x(-1, -1, 8388611));
        textPaint.setTextSize(hm.L(13.0f));
        textPaint.setTypeface(hm.o());
        mn mnVar = new mn(new Runnable(this) {
            public final tj5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                tj5 tj5Var = this.b;
                switch (b) {
                    case 0:
                        tj5Var.invalidate();
                        LinearLayout linearLayout2 = tj5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        tj5Var.invalidate();
                        LinearLayout linearLayout3 = tj5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.b = mnVar;
        mnVar.g = 180L;
        mn mnVar2 = new mn(new Runnable(this) {
            public final tj5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i = 0;
                tj5 tj5Var = this.b;
                switch (b) {
                    case 0:
                        tj5Var.invalidate();
                        LinearLayout linearLayout2 = tj5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                    default:
                        tj5Var.invalidate();
                        LinearLayout linearLayout3 = tj5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        return;
                }
            }
        });
        this.c = mnVar2;
        mnVar2.g = 180L;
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

    public final void b(ArrayList arrayList, hh7 hh7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            tb tbVar = new tb(getContext(), (byte) 16);
            tbVar.setDrawingCacheEnabled(false);
            tbVar.setOnClickListener(new af(this, i, hh7Var, (byte) 8));
            tbVar.setPadding(hm.L(12.0f), hm.L(5.0f), hm.L(12.0f), hm.L(5.0f));
            LinearLayout.LayoutParams o = dve.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = hm.L(4.0f);
            }
            tbVar.b = new qnb(charSequence, this.f);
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
        this.r.addRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), direction);
        this.r.close();
        this.s.rewind();
        Path path = this.s;
        LinearLayout linearLayout = this.d;
        path.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        wqb wqbVar = this.a;
        if (z) {
            v0 = brb.p1(0.1f, brb.v0(brb.Fi, wqbVar));
        } else {
            v0 = brb.v0(brb.y6, wqbVar) & 520093695;
        }
        Paint paint = this.e;
        paint.setColor(v0);
        canvas.drawPath(this.r, paint);
        int v03 = brb.v0(brb.y6, wqbVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(v03);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.h) {
            v02 = brb.v0(brb.Fi, wqbVar);
        } else {
            v02 = brb.v0(brb.Y8, wqbVar);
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
