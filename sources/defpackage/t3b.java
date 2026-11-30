package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class t3b {
    public final ol4 a;
    public r56 b;
    public final int c;
    public final u3b d;

    public t3b(u3b u3bVar, int i) {
        this.d = u3bVar;
        this.c = i;
        ?? view = new View(u3bVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = gl.M(35.0f);
        view.y = gl.M(22.0f);
        view.E = gl.M(8.0f);
        view.F = gl.M(3.5f);
        view.G = new RectF();
        view.H = 0.0f;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(gl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(gl.M(2.0f));
        this.a = view;
        view.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        u3bVar.h.addView(view);
        u3bVar.n.add(this);
    }
}
