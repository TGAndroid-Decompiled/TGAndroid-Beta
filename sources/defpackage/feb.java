package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class feb extends View implements hrd {
    public final ImageReceiver a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public feb(Context context, TLObject tLObject, TLObject tLObject2) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        psd psdVar = qsd.a;
        je0 je0Var = new je0((krd) null);
        je0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.p0(an.M(30.0f));
        imageReceiver.T(tLObject, je0Var, null);
        je0 je0Var2 = new je0((krd) null);
        je0Var2.k(tLObject2);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.b = imageReceiver2;
        imageReceiver2.p0(an.M(30.0f));
        imageReceiver2.T(tLObject2, je0Var2, null);
        paint.setColor(ord.v0(null, ord.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(an.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -an.M(8.0f));
        path.lineTo(an.M(6.166f), 0.0f);
        path.lineTo(0.0f, an.M(8.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (an.M(156.0f) / 2);
        float height = (getHeight() / 2) - an.M(30.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(width, height, an.M(60.0f), an.M(60.0f));
        imageReceiver.g(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (an.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver2 = this.b;
        imageReceiver2.h0(an.M(96.0f) + width, height, an.M(60.0f), an.M(60.0f));
        imageReceiver2.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setColor(ord.v0(null, ord.y6, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
