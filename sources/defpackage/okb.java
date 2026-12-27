package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class okb {
    public final ht4 a;
    public nh6 b;
    public final int c;
    public final pkb d;

    public okb(pkb pkbVar, int i) {
        this.d = pkbVar;
        this.c = i;
        ?? view = new View(pkbVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = an.M(35.0f);
        view.y = an.M(22.0f);
        view.H = an.M(8.0f);
        view.I = an.M(3.5f);
        view.J = new RectF();
        view.K = 0.0f;
        textPaint.setTextSize(an.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(an.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(an.M(2.0f));
        this.a = view;
        view.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        pkbVar.h.addView(view);
        pkbVar.n.add(this);
    }
}
