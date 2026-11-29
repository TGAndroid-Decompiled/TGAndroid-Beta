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
public final class inc extends tpc {
    private final Path s;
    public final RectF w;
    public up x;
    public final pnc y;

    public inc(Activity activity, boolean z, pnc pncVar) {
        super(activity);
        this.y = pncVar;
        this.c = new qo((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        hm.e2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pnc pncVar = this.y;
        if (pncVar.E0 && getAlpha() != 0.0f) {
            float scaleX = pncVar.d0.getScaleX() * pncVar.d0.getWidth();
            float scaleY = pncVar.d0.getScaleY() * pncVar.d0.getHeight();
            float x = pncVar.d0.getX() + ((pncVar.d0.getWidth() - scaleX) / 2.0f);
            float y = pncVar.d0.getY() + ((pncVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float L = hm.L(4.0f);
            this.s.addRoundRect(rectF, L, L, Path.Direction.CW);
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
        pnc pncVar = this.y;
        if (!pncVar.G0 && !pncVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                pncVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && pncVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.j(this, new anc(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        up upVar;
        if (Build.VERSION.SDK_INT >= 33 && (upVar = this.x) != null) {
            t4.l(this, upVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
