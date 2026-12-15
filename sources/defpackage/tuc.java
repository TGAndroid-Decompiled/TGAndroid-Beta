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
public final class tuc extends fxc {
    private final Path s;
    public final RectF w;
    public up x;
    public final avc y;

    public tuc(Activity activity, boolean z, avc avcVar) {
        super(activity);
        this.y = avcVar;
        this.c = new qo((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        bm.h2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        avc avcVar = this.y;
        if (avcVar.E0 && getAlpha() != 0.0f) {
            float scaleX = avcVar.d0.getScaleX() * avcVar.d0.getWidth();
            float scaleY = avcVar.d0.getScaleY() * avcVar.d0.getHeight();
            float x = avcVar.d0.getX() + ((avcVar.d0.getWidth() - scaleX) / 2.0f);
            float y = avcVar.d0.getY() + ((avcVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = bm.M(4.0f);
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
        avc avcVar = this.y;
        if (!avcVar.G0 && !avcVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                avcVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && avcVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
        if (this.y.l1) {
            return;
        }
        super.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 33 && this.x == null) {
            this.x = t4.k(this, new luc(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        up upVar;
        if (Build.VERSION.SDK_INT >= 33 && (upVar = this.x) != null) {
            t4.m(this, upVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
