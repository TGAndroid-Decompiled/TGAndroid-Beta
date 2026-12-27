package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class hdb extends View implements hrd {
    public final udb a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public hdb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        psd psdVar = qsd.a;
        udb udbVar = new udb(this, starGift, 60, 0.27f);
        this.a = udbVar;
        udbVar.O = (byte) 3;
        je0 je0Var = new je0((krd) null);
        je0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(an.M(30.0f));
        imageReceiver.T(tLObject, je0Var, null);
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
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (an.M(156.0f) / 2);
        int height = (getHeight() / 2) - an.M(30.0f);
        udb udbVar = this.a;
        udbVar.setBounds(width, height, an.M(60.0f) + width, an.M(60.0f) + height);
        udbVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (an.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(an.M(96.0f) + width, height, an.M(60.0f), an.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = ord.y6;
            paint.setColor(ord.v0(null, i, false));
            paint.setColor(ord.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public hdb(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        psd psdVar = qsd.a;
        udb udbVar = new udb(this, starGift, 60, 0.27f);
        this.a = udbVar;
        udbVar.O = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(an.M(30.0f));
        imageReceiver.f0(ura.a(60, "fragment"));
        paint.setColor(ord.v0(null, ord.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(an.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -an.M(8.0f));
        path.lineTo(an.M(6.166f), 0.0f);
        path.lineTo(0.0f, an.M(8.0f));
    }
}
