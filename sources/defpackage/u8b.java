package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class u8b {
    public final vn4 a;
    public c96 b;
    public final int c;
    public final v8b d;

    public u8b(v8b v8bVar, int i) {
        this.d = v8bVar;
        this.c = i;
        ?? view = new View(v8bVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = ul.M(35.0f);
        view.y = ul.M(22.0f);
        view.E = ul.M(8.0f);
        view.F = ul.M(3.5f);
        view.G = new RectF();
        view.H = 0.0f;
        textPaint.setTextSize(ul.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(ul.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(ul.M(2.0f));
        this.a = view;
        view.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        v8bVar.h.addView(view);
        v8bVar.n.add(this);
    }
}
