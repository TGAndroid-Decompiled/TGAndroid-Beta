package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.messenger.camera.CameraView;
public final class mx9 extends CameraView {
    private final Path a;
    public final nx9 b;

    public mx9(nx9 nx9Var, Context context) {
        super(context, true, false);
        this.b = nx9Var;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        this.a.rewind();
        this.a.addCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth() / 2.0f, getHeight() / 2.0f), Path.Direction.CW);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void receivedAmplitude(double d) {
        ((kd1) this.b).G.setAmplitude(d);
    }

    @Override
    public final boolean square() {
        return true;
    }
}
