package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.l;
public final class ky extends FrameLayout {
    public final a7a a;
    public final byte b;
    public final byte c;
    public int d;
    public final TextPaint e;
    public final l f;

    public ky(l lVar, Context context) {
        super(context);
        this.f = lVar;
        this.b = (byte) 12;
        this.c = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(nm.M(16.0f));
        a7a a7aVar = new a7a(null, context, false);
        this.a = a7aVar;
        a7aVar.setReportChanges(true);
        a7aVar.setSeparatorsCount(19);
        a7aVar.setDelegate(new pp6(this, (byte) 5));
        addView(a7aVar, nqh.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = aje.v0(null, aje.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(fna.V0), getMeasuredWidth() - nm.M(39.0f), nm.M(28.0f), textPaint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.d != size) {
            int i3 = fna.V0;
            byte b = this.b;
            this.a.setProgress((i3 - b) / (this.c - b));
            this.d = size;
        }
    }
}
