package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public class i22 extends View implements hqb {
    public final noa a;
    public final Paint b;
    public float c;
    public hsa d;
    public final kqb e;

    public i22(Context context, kqb kqbVar) {
        super(context);
        noa noaVar = new noa(new h22((byte) 0), new h22((byte) 1));
        noaVar.c = 100.0f;
        this.a = noaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = kqbVar;
        paint.setColor(pqb.v0(pqb.Fi, kqbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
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
        hsa hsaVar = new hsa(this, this.a);
        isa isaVar = new isa();
        isaVar.b(400.0f);
        isaVar.a(1.0f);
        hsaVar.m = isaVar;
        this.d = hsaVar;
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
        hsa hsaVar = this.d;
        if (hsaVar == null) {
            setLoadProgress(f);
            return;
        }
        hsaVar.m.i = f * 100.0f;
        hsaVar.h();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(pqb.v0(pqb.Fi, this.e));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
