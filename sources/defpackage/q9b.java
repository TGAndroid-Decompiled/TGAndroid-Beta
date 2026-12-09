package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class q9b {
    public final ao4 a;
    public ia6 b;
    public final int c;
    public final r9b d;

    public q9b(r9b r9bVar, int i) {
        this.d = r9bVar;
        this.c = i;
        ?? view = new View(r9bVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = bm.M(35.0f);
        view.y = bm.M(22.0f);
        view.E = bm.M(8.0f);
        view.F = bm.M(3.5f);
        view.G = new RectF();
        view.H = 0.0f;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(bm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.M(2.0f));
        this.a = view;
        view.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        r9bVar.h.addView(view);
        r9bVar.n.add(this);
    }
}
