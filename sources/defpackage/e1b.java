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
public final class e1b extends View implements evb {
    public final r1b a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public e1b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        iwb iwbVar = jwb.a;
        r1b r1bVar = new r1b(this, starGift, 60, 0.27f);
        this.a = r1bVar;
        r1bVar.L = (byte) 3;
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(30.0f));
        imageReceiver.U(tLObject, pc0Var, null);
        paint.setColor(lvb.w0(null, lvb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pl.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -pl.M(8.0f));
        path.lineTo(pl.M(6.166f), 0.0f);
        path.lineTo(0.0f, pl.M(8.0f));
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
        int width = (getWidth() / 2) - (pl.M(156.0f) / 2);
        int height = (getHeight() / 2) - pl.M(30.0f);
        r1b r1bVar = this.a;
        r1bVar.setBounds(width, height, pl.M(60.0f) + width, pl.M(60.0f) + height);
        r1bVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (pl.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(pl.M(96.0f) + width, height, pl.M(60.0f), pl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = lvb.E6;
            paint.setColor(lvb.w0(null, i, false));
            paint.setColor(lvb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public e1b(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        iwb iwbVar = jwb.a;
        r1b r1bVar = new r1b(this, starGift, 60, 0.27f);
        this.a = r1bVar;
        r1bVar.L = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(30.0f));
        imageReceiver.g0(aga.a(60, "fragment"));
        paint.setColor(lvb.w0(null, lvb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pl.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -pl.M(8.0f));
        path.lineTo(pl.M(6.166f), 0.0f);
        path.lineTo(0.0f, pl.M(8.0f));
    }
}
