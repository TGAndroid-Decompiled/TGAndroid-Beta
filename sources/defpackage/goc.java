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
public final class goc extends tqc {
    private final Path s;
    public final RectF w;
    public uo x;
    public final noc y;

    public goc(Activity activity, boolean z, noc nocVar) {
        super(activity);
        this.y = nocVar;
        this.c = new pn((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        hl.f2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        noc nocVar = this.y;
        if (nocVar.E0 && getAlpha() != 0.0f) {
            float scaleX = nocVar.d0.getScaleX() * nocVar.d0.getWidth();
            float scaleY = nocVar.d0.getScaleY() * nocVar.d0.getHeight();
            float x = nocVar.d0.getX() + ((nocVar.d0.getWidth() - scaleX) / 2.0f);
            float y = nocVar.d0.getY() + ((nocVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = hl.M(4.0f);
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
        noc nocVar = this.y;
        if (!nocVar.G0 && !nocVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                nocVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && nocVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.j(this, new ync(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        uo uoVar;
        if (Build.VERSION.SDK_INT >= 33 && (uoVar = this.x) != null) {
            t4.l(this, uoVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
