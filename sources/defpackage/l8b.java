package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class l8b {
    public final un4 a;
    public x86 b;
    public final int c;
    public final m8b d;

    public l8b(m8b m8bVar, int i) {
        this.d = m8bVar;
        this.c = i;
        ?? view = new View(m8bVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = pl.M(35.0f);
        view.y = pl.M(22.0f);
        view.E = pl.M(8.0f);
        view.F = pl.M(3.5f);
        view.G = new RectF();
        view.H = 0.0f;
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(pl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pl.M(2.0f));
        this.a = view;
        view.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        m8bVar.h.addView(view);
        m8bVar.n.add(this);
    }
}
