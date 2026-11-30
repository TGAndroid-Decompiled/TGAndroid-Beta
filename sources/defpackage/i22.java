package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class i22 extends View implements qrb {
    public final upa a;
    public final Paint b;
    public float c;
    public pta d;
    public final trb e;

    public i22(Context context, trb trbVar) {
        super(context);
        upa upaVar = new upa(new h22((byte) 0), new h22((byte) 1));
        upaVar.c = 100.0f;
        this.a = upaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = trbVar;
        paint.setColor(xrb.v0(xrb.Fi, trbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.c > 0.0f) {
            Paint paint = this.b;
            float height = getHeight() - (paint.getStrokeWidth() / 2.0f);
            canvas.drawLine(0.0f, height, getWidth() * this.c, height, paint);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pta ptaVar = new pta(this, this.a);
        qta qtaVar = new qta();
        qtaVar.b(400.0f);
        qtaVar.a(1.0f);
        ptaVar.m = qtaVar;
        this.d = ptaVar;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.d();
        this.d = null;
    }

    public void setLoadProgress(float f) {
        this.c = f;
        invalidate();
    }

    public void setLoadProgressAnimated(float f) {
        pta ptaVar = this.d;
        if (ptaVar == null) {
            setLoadProgress(f);
            return;
        }
        ptaVar.m.i = f * 100.0f;
        ptaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(xrb.v0(xrb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
