package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class l32 extends View implements otb {
    public final qra a;
    public final Paint b;
    public float c;
    public mva d;
    public final rtb e;

    public l32(Context context, rtb rtbVar) {
        super(context);
        qra qraVar = new qra(new k32((byte) 0), new k32((byte) 1));
        qraVar.c = 100.0f;
        this.a = qraVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = rtbVar;
        paint.setColor(wtb.v0(wtb.Fi, rtbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(2.0f));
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
        mva mvaVar = new mva(this, this.a);
        nva nvaVar = new nva();
        nvaVar.b(400.0f);
        nvaVar.a(1.0f);
        mvaVar.m = nvaVar;
        this.d = mvaVar;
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
        mva mvaVar = this.d;
        if (mvaVar == null) {
            setLoadProgress(f);
            return;
        }
        mvaVar.m.i = f * 100.0f;
        mvaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(wtb.v0(wtb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
