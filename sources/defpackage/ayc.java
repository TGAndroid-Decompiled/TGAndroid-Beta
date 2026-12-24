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
public final class ayc extends m0d {
    private final Path s;
    public final RectF w;
    public up x;
    public final hyc y;

    public ayc(Activity activity, boolean z, hyc hycVar) {
        super(activity);
        this.y = hycVar;
        this.c = new qo((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        bm.i2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hyc hycVar = this.y;
        if (hycVar.E0 && getAlpha() != 0.0f) {
            float scaleX = hycVar.d0.getScaleX() * hycVar.d0.getWidth();
            float scaleY = hycVar.d0.getScaleY() * hycVar.d0.getHeight();
            float x = hycVar.d0.getX() + ((hycVar.d0.getWidth() - scaleX) / 2.0f);
            float y = hycVar.d0.getY() + ((hycVar.d0.getHeight() - scaleY) / 2.0f);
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
        hyc hycVar = this.y;
        if (!hycVar.G0 && !hycVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                hycVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && hycVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.j(this, new rxc(this.y, (byte) 14));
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
