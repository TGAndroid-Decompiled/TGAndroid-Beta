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
public final class ruc extends dxc {
    private final Path s;
    public final RectF w;
    public up x;
    public final yuc y;

    public ruc(Activity activity, boolean z, yuc yucVar) {
        super(activity);
        this.y = yucVar;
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
        yuc yucVar = this.y;
        if (yucVar.E0 && getAlpha() != 0.0f) {
            float scaleX = yucVar.d0.getScaleX() * yucVar.d0.getWidth();
            float scaleY = yucVar.d0.getScaleY() * yucVar.d0.getHeight();
            float x = yucVar.d0.getX() + ((yucVar.d0.getWidth() - scaleX) / 2.0f);
            float y = yucVar.d0.getY() + ((yucVar.d0.getHeight() - scaleY) / 2.0f);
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
        yuc yucVar = this.y;
        if (!yucVar.G0 && !yucVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                yucVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && yucVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.k(this, new juc(this.y, (byte) 14));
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
