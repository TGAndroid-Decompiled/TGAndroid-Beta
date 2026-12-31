package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class bxa extends View implements tue {
    public final nxa a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public bxa(Context context, fwc fwcVar, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        awe aweVar = bwe.a;
        nxa nxaVar = new nxa(this, fwcVar, 60, 0.27f);
        this.a = nxaVar;
        nxaVar.O = (byte) 3;
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(pm.M(30.0f));
        imageReceiver.S(tLObject, nd0Var, null);
        paint.setColor(ave.v0(null, ave.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pm.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -pm.M(8.0f));
        path.lineTo(pm.M(6.166f), 0.0f);
        path.lineTo(0.0f, pm.M(8.0f));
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
        int width = (getWidth() / 2) - (pm.M(156.0f) / 2);
        int height = (getHeight() / 2) - pm.M(30.0f);
        nxa nxaVar = this.a;
        nxaVar.setBounds(width, height, pm.M(60.0f) + width, pm.M(60.0f) + height);
        nxaVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (pm.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(pm.M(96.0f) + width, height, pm.M(60.0f), pm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = ave.y6;
            paint.setColor(ave.v0(null, i, false));
            paint.setColor(ave.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public bxa(Context context, fwc fwcVar) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        awe aweVar = bwe.a;
        nxa nxaVar = new nxa(this, fwcVar, 60, 0.27f);
        this.a = nxaVar;
        nxaVar.O = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(pm.M(30.0f));
        imageReceiver.e0(yca.b(60, "fragment"));
        paint.setColor(ave.v0(null, ave.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pm.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -pm.M(8.0f));
        path.lineTo(pm.M(6.166f), 0.0f);
        path.lineTo(0.0f, pm.M(8.0f));
    }
}
