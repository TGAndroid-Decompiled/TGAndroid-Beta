package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class l9b {
    public final zn4 a;
    public ga6 b;
    public final int c;
    public final m9b d;

    public l9b(m9b m9bVar, int i) {
        this.d = m9bVar;
        this.c = i;
        ?? view = new View(m9bVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = am.M(35.0f);
        view.y = am.M(22.0f);
        view.E = am.M(8.0f);
        view.F = am.M(3.5f);
        view.G = new RectF();
        view.H = 0.0f;
        textPaint.setTextSize(am.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(am.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(am.M(2.0f));
        this.a = view;
        view.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        m9bVar.h.addView(view);
        m9bVar.n.add(this);
    }
}
