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
public final class twa extends View implements tqb {
    public final gxa a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public twa(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        zrb zrbVar = asb.a;
        gxa gxaVar = new gxa(this, starGift, 60, 0.27f);
        this.a = gxaVar;
        gxaVar.L = (byte) 3;
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(hm.L(30.0f));
        imageReceiver.U(tLObject, rc0Var, null);
        paint.setColor(brb.w0(null, brb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hm.L(2.0f));
        path.rewind();
        path.moveTo(0.0f, -hm.L(8.0f));
        path.lineTo(hm.L(6.166f), 0.0f);
        path.lineTo(0.0f, hm.L(8.0f));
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
        int width = (getWidth() / 2) - (hm.L(156.0f) / 2);
        int height = (getHeight() / 2) - hm.L(30.0f);
        gxa gxaVar = this.a;
        gxaVar.setBounds(width, height, hm.L(60.0f) + width, hm.L(60.0f) + height);
        gxaVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (hm.L(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(hm.L(96.0f) + width, height, hm.L(60.0f), hm.L(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = brb.E6;
            paint.setColor(brb.w0(null, i, false));
            paint.setColor(brb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public twa(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        zrb zrbVar = asb.a;
        gxa gxaVar = new gxa(this, starGift, 60, 0.27f);
        this.a = gxaVar;
        gxaVar.L = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(hm.L(30.0f));
        imageReceiver.g0(zba.a(60, "fragment"));
        paint.setColor(brb.w0(null, brb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hm.L(2.33f));
        path.rewind();
        path.moveTo(0.0f, -hm.L(8.0f));
        path.lineTo(hm.L(6.166f), 0.0f);
        path.lineTo(0.0f, hm.L(8.0f));
    }
}
