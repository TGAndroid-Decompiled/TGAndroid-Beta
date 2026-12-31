package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class e4b {
    public final ym4 a;
    public c86 b;
    public final int c;
    public final f4b d;

    public e4b(f4b f4bVar, int i) {
        this.d = f4bVar;
        this.c = i;
        ?? view = new View(f4bVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = pm.M(35.0f);
        view.y = pm.M(22.0f);
        view.H = pm.M(8.0f);
        view.I = pm.M(3.5f);
        view.J = new RectF();
        view.K = 0.0f;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(pm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pm.M(2.0f));
        this.a = view;
        view.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        f4bVar.h.addView(view);
        f4bVar.n.add(this);
    }
}
