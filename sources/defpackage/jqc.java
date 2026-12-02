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
public final class jqc extends tsc {
    private final Path s;
    public final RectF w;
    public gp x;
    public final qqc y;

    public jqc(Activity activity, boolean z, qqc qqcVar) {
        super(activity);
        this.y = qqcVar;
        this.c = new bo((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        ol.f2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qqc qqcVar = this.y;
        if (qqcVar.E0 && getAlpha() != 0.0f) {
            float scaleX = qqcVar.d0.getScaleX() * qqcVar.d0.getWidth();
            float scaleY = qqcVar.d0.getScaleY() * qqcVar.d0.getHeight();
            float x = qqcVar.d0.getX() + ((qqcVar.d0.getWidth() - scaleX) / 2.0f);
            float y = qqcVar.d0.getY() + ((qqcVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = ol.M(4.0f);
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
        qqc qqcVar = this.y;
        if (!qqcVar.G0 && !qqcVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                qqcVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && qqcVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.j(this, new aqc(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        gp gpVar;
        if (Build.VERSION.SDK_INT >= 33 && (gpVar = this.x) != null) {
            t4.l(this, gpVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
