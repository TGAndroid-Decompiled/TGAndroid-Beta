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
public final class txa extends View implements qrb {
    public final gya a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public txa(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        usb usbVar = vsb.a;
        gya gyaVar = new gya(this, starGift, 60, 0.27f);
        this.a = gyaVar;
        gyaVar.L = (byte) 3;
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(hl.M(30.0f));
        imageReceiver.U(tLObject, rb0Var, null);
        paint.setColor(xrb.w0(null, xrb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hl.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -hl.M(8.0f));
        path.lineTo(hl.M(6.166f), 0.0f);
        path.lineTo(0.0f, hl.M(8.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (hl.M(156.0f) / 2);
        int height = (getHeight() / 2) - hl.M(30.0f);
        gya gyaVar = this.a;
        gyaVar.setBounds(width, height, hl.M(60.0f) + width, hl.M(60.0f) + height);
        gyaVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (hl.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(hl.M(96.0f) + width, height, hl.M(60.0f), hl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = xrb.E6;
            paint.setColor(xrb.w0(null, i, false));
            paint.setColor(xrb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public txa(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        usb usbVar = vsb.a;
        gya gyaVar = new gya(this, starGift, 60, 0.27f);
        this.a = gyaVar;
        gyaVar.L = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(hl.M(30.0f));
        imageReceiver.g0(zca.a(60, "fragment"));
        paint.setColor(xrb.w0(null, xrb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hl.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -hl.M(8.0f));
        path.lineTo(hl.M(6.166f), 0.0f);
        path.lineTo(0.0f, hl.M(8.0f));
    }
}
