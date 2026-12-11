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
public final class d2b extends View implements bwb {
    public final q2b a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public d2b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        gxb gxbVar = hxb.a;
        q2b q2bVar = new q2b(this, starGift, 60, 0.27f);
        this.a = q2bVar;
        q2bVar.L = (byte) 3;
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(am.M(30.0f));
        imageReceiver.U(tLObject, zc0Var, null);
        paint.setColor(jwb.x0(null, jwb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(am.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -am.M(8.0f));
        path.lineTo(am.M(6.166f), 0.0f);
        path.lineTo(0.0f, am.M(8.0f));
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
        int width = (getWidth() / 2) - (am.M(156.0f) / 2);
        int height = (getHeight() / 2) - am.M(30.0f);
        q2b q2bVar = this.a;
        q2bVar.setBounds(width, height, am.M(60.0f) + width, am.M(60.0f) + height);
        q2bVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (am.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(am.M(96.0f) + width, height, am.M(60.0f), am.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = jwb.E6;
            paint.setColor(jwb.x0(null, i, false));
            paint.setColor(jwb.x0(null, i, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public d2b(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        gxb gxbVar = hxb.a;
        q2b q2bVar = new q2b(this, starGift, 60, 0.27f);
        this.a = q2bVar;
        q2bVar.L = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(am.M(30.0f));
        imageReceiver.g0(yga.a(60, "fragment"));
        paint.setColor(jwb.x0(null, jwb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(am.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -am.M(8.0f));
        path.lineTo(am.M(6.166f), 0.0f);
        path.lineTo(0.0f, am.M(8.0f));
    }
}
