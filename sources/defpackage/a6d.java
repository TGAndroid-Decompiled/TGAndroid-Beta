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
public final class a6d extends o8d {
    private final Path s;
    public final RectF w;
    public vq x;
    public final h6d y;

    public a6d(Activity activity, boolean z, h6d h6dVar) {
        super(activity);
        this.y = h6dVar;
        this.c = new rp((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        cn.i2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        h6d h6dVar = this.y;
        if (h6dVar.H0 && getAlpha() != 0.0f) {
            float scaleX = h6dVar.g0.getScaleX() * h6dVar.g0.getWidth();
            float scaleY = h6dVar.g0.getScaleY() * h6dVar.g0.getHeight();
            float x = h6dVar.g0.getX() + ((h6dVar.g0.getWidth() - scaleX) / 2.0f);
            float y = h6dVar.g0.getY() + ((h6dVar.g0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = cn.M(4.0f);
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
        h6d h6dVar = this.y;
        if (!h6dVar.J0 && !h6dVar.H0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                h6dVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && h6dVar.s0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.j(this, new r5d(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        vq vqVar;
        if (Build.VERSION.SDK_INT >= 33 && (vqVar = this.x) != null) {
            t4.l(this, vqVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
