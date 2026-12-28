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
public final class d2b extends View implements tie {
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
        bke bkeVar = cke.a;
        q2b q2bVar = new q2b(this, starGift, 60, 0.27f);
        this.a = q2bVar;
        q2bVar.O = (byte) 3;
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(nm.M(30.0f));
        imageReceiver.S(tLObject, sd0Var, null);
        paint.setColor(aje.v0(null, aje.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(nm.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -nm.M(8.0f));
        path.lineTo(nm.M(6.166f), 0.0f);
        path.lineTo(0.0f, nm.M(8.0f));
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
        int width = (getWidth() / 2) - (nm.M(156.0f) / 2);
        int height = (getHeight() / 2) - nm.M(30.0f);
        q2b q2bVar = this.a;
        q2bVar.setBounds(width, height, nm.M(60.0f) + width, nm.M(60.0f) + height);
        q2bVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (nm.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(nm.M(96.0f) + width, height, nm.M(60.0f), nm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = aje.y6;
            paint.setColor(aje.v0(null, i, false));
            paint.setColor(aje.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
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
        bke bkeVar = cke.a;
        q2b q2bVar = new q2b(this, starGift, 60, 0.27f);
        this.a = q2bVar;
        q2bVar.O = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(nm.M(30.0f));
        imageReceiver.e0(mha.b(60, "fragment"));
        paint.setColor(aje.v0(null, aje.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(nm.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -nm.M(8.0f));
        path.lineTo(nm.M(6.166f), 0.0f);
        path.lineTo(0.0f, nm.M(8.0f));
    }
}
