package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class p0b extends View implements ptb {
    public final ImageReceiver a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public p0b(Context context, TLObject tLObject, TLObject tLObject2) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        uub uubVar = vub.a;
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.q0(ol.M(30.0f));
        imageReceiver.U(tLObject, oc0Var, null);
        oc0 oc0Var2 = new oc0((stb) null);
        oc0Var2.k(tLObject2);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.b = imageReceiver2;
        imageReceiver2.q0(ol.M(30.0f));
        imageReceiver2.U(tLObject2, oc0Var2, null);
        paint.setColor(xtb.w0(null, xtb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(ol.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -ol.M(8.0f));
        path.lineTo(ol.M(6.166f), 0.0f);
        path.lineTo(0.0f, ol.M(8.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.b.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (ol.M(156.0f) / 2);
        float height = (getHeight() / 2) - ol.M(30.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(width, height, ol.M(60.0f), ol.M(60.0f));
        imageReceiver.h(canvas, null);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (ol.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver2 = this.b;
        imageReceiver2.i0(ol.M(96.0f) + width, height, ol.M(60.0f), ol.M(60.0f));
        imageReceiver2.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setColor(xtb.w0(null, xtb.E6, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
