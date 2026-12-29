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
public final class elf extends nnf {
    private final Path s;
    public final RectF w;
    public gq x;
    public final jlf y;

    public elf(Activity activity, boolean z, jlf jlfVar) {
        super(activity);
        this.y = jlfVar;
        this.c = new cp((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        nm.i2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        jlf jlfVar = this.y;
        if (jlfVar.H0 && getAlpha() != 0.0f) {
            float scaleX = jlfVar.g0.getScaleX() * jlfVar.g0.getWidth();
            float scaleY = jlfVar.g0.getScaleY() * jlfVar.g0.getHeight();
            float x = jlfVar.g0.getX() + ((jlfVar.g0.getWidth() - scaleX) / 2.0f);
            float y = jlfVar.g0.getY() + ((jlfVar.g0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = nm.M(4.0f);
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
        jlf jlfVar = this.y;
        if (!jlfVar.J0 && !jlfVar.H0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                jlfVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && jlfVar.s0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.o(this, new vkf(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        gq gqVar;
        if (Build.VERSION.SDK_INT >= 33 && (gqVar = this.x) != null) {
            t4.r(this, gqVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
