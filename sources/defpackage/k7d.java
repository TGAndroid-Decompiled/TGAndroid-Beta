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
public final class k7d extends aad {
    private final Path s;
    public final RectF w;
    public vq x;
    public final r7d y;

    public k7d(Activity activity, boolean z, r7d r7dVar) {
        super(activity);
        this.y = r7dVar;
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
        r7d r7dVar = this.y;
        if (r7dVar.H0 && getAlpha() != 0.0f) {
            float scaleX = r7dVar.g0.getScaleX() * r7dVar.g0.getWidth();
            float scaleY = r7dVar.g0.getScaleY() * r7dVar.g0.getHeight();
            float x = r7dVar.g0.getX() + ((r7dVar.g0.getWidth() - scaleX) / 2.0f);
            float y = r7dVar.g0.getY() + ((r7dVar.g0.getHeight() - scaleY) / 2.0f);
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
        r7d r7dVar = this.y;
        if (!r7dVar.J0 && !r7dVar.H0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                r7dVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && r7dVar.s0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.j(this, new c7d(this.y, (byte) 14));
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
