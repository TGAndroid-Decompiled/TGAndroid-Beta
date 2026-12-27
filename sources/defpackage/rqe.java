package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.KeyEvent;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;
public final class rqe extends gte {
    private final Path s;
    public final RectF w;
    public tq x;
    public final yqe y;

    public rqe(Activity activity, boolean z, yqe yqeVar) {
        super(activity);
        this.y = yqeVar;
        this.c = new pp((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        an.i2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yqe yqeVar = this.y;
        if (yqeVar.H0 && getAlpha() != 0.0f) {
            float scaleX = yqeVar.g0.getScaleX() * yqeVar.g0.getWidth();
            float scaleY = yqeVar.g0.getScaleY() * yqeVar.g0.getHeight();
            float x = yqeVar.g0.getX() + ((yqeVar.g0.getWidth() - scaleX) / 2.0f);
            float y = yqeVar.g0.getY() + ((yqeVar.g0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = an.M(4.0f);
            this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
            this.s.close();
            canvas.clipPath(this.s);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        yqe yqeVar = this.y;
        if (!yqeVar.J0 && !yqeVar.H0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                yqeVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && yqeVar.s0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
                sharedState.stopRinging();
                return true;
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return false;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.y.o1) {
            return;
        }
        super.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 33 && this.x == null) {
            this.x = t4.j(this, new jqe(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        tq tqVar;
        if (Build.VERSION.SDK_INT >= 33 && (tqVar = this.x) != null) {
            t4.l(this, tqVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
