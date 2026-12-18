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
public final class qbb extends View implements c6c {
    public final dcb a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public qbb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        l7c l7cVar = m7c.a;
        dcb dcbVar = new dcb(this, starGift, 60, 0.27f);
        this.a = dcbVar;
        dcbVar.O = (byte) 3;
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cm.M(30.0f));
        imageReceiver.T(tLObject, ld0Var, null);
        paint.setColor(j6c.v0(null, j6c.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cm.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -cm.M(8.0f));
        path.lineTo(cm.M(6.166f), 0.0f);
        path.lineTo(0.0f, cm.M(8.0f));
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
        int width = (getWidth() / 2) - (cm.M(156.0f) / 2);
        int height = (getHeight() / 2) - cm.M(30.0f);
        dcb dcbVar = this.a;
        dcbVar.setBounds(width, height, cm.M(60.0f) + width, cm.M(60.0f) + height);
        dcbVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (cm.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(cm.M(96.0f) + width, height, cm.M(60.0f), cm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = j6c.y6;
            paint.setColor(j6c.v0(null, i, false));
            paint.setColor(j6c.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public qbb(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        l7c l7cVar = m7c.a;
        dcb dcbVar = new dcb(this, starGift, 60, 0.27f);
        this.a = dcbVar;
        dcbVar.O = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cm.M(30.0f));
        imageReceiver.f0(lqa.a(60, "fragment"));
        paint.setColor(j6c.v0(null, j6c.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cm.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -cm.M(8.0f));
        path.lineTo(cm.M(6.166f), 0.0f);
        path.lineTo(0.0f, cm.M(8.0f));
    }
}
