package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class tx extends FrameLayout {
    public final x5a a;
    public final byte b;
    public final byte c;
    public int d;
    public final TextPaint e;
    public final o f;

    public tx(o oVar, Context context) {
        super(context);
        this.f = oVar;
        this.b = (byte) 12;
        this.c = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(ul.M(16.0f));
        x5a x5aVar = new x5a(null, context, false);
        this.a = x5aVar;
        x5aVar.setReportChanges(true);
        x5aVar.setSeparatorsCount(19);
        x5aVar.setDelegate(new v35(this, (byte) 6));
        addView(x5aVar, n0f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = svb.x0(null, svb.I6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(x0);
        canvas.drawText(String.valueOf(fma.U0), getMeasuredWidth() - ul.M(39.0f), ul.M(28.0f), textPaint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.d != size) {
            int i3 = fma.U0;
            byte b = this.b;
            this.a.setProgress((i3 - b) / (this.c - b));
            this.d = size;
        }
    }
}
