package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.l;
public final class gy extends FrameLayout {
    public final v2a a;
    public final byte b;
    public final byte c;
    public int d;
    public final TextPaint e;
    public final l f;

    public gy(l lVar, Context context) {
        super(context);
        this.f = lVar;
        this.b = (byte) 12;
        this.c = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(pm.M(16.0f));
        v2a v2aVar = new v2a(null, context, false);
        this.a = v2aVar;
        v2aVar.setReportChanges(true);
        v2aVar.setSeparatorsCount(19);
        v2aVar.setDelegate(new tm6(this, (byte) 5));
        addView(v2aVar, g2i.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = ave.v0(null, ave.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(oia.V0), getMeasuredWidth() - pm.M(39.0f), pm.M(28.0f), textPaint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.d != size) {
            int i3 = oia.V0;
            byte b = this.b;
            this.a.setProgress((i3 - b) / (this.c - b));
            this.d = size;
        }
    }
}
