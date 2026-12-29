package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class cbb {
    public final kp4 a;
    public nb6 b;
    public final int c;
    public final dbb d;

    public cbb(dbb dbbVar, int i) {
        this.d = dbbVar;
        this.c = i;
        ?? view = new View(dbbVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = nm.M(35.0f);
        view.y = nm.M(22.0f);
        view.H = nm.M(8.0f);
        view.I = nm.M(3.5f);
        view.J = new RectF();
        view.K = 0.0f;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(nm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(nm.M(2.0f));
        this.a = view;
        view.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        dbbVar.h.addView(view);
        dbbVar.n.add(this);
    }
}
