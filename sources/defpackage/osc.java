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
public final class osc extends yuc {
    private final Path s;
    public final RectF w;
    public tp x;
    public final vsc y;

    public osc(Activity activity, boolean z, vsc vscVar) {
        super(activity);
        this.y = vscVar;
        this.c = new po((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        am.h2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vsc vscVar = this.y;
        if (vscVar.E0 && getAlpha() != 0.0f) {
            float scaleX = vscVar.d0.getScaleX() * vscVar.d0.getWidth();
            float scaleY = vscVar.d0.getScaleY() * vscVar.d0.getHeight();
            float x = vscVar.d0.getX() + ((vscVar.d0.getWidth() - scaleX) / 2.0f);
            float y = vscVar.d0.getY() + ((vscVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = am.M(4.0f);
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
        vsc vscVar = this.y;
        if (!vscVar.G0 && !vscVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                vscVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && vscVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.k(this, new gsc(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        tp tpVar;
        if (Build.VERSION.SDK_INT >= 33 && (tpVar = this.x) != null) {
            t4.m(this, tpVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
