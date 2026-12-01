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
public final class opc extends yrc {
    private final Path s;
    public final RectF w;
    public to x;
    public final vpc y;

    public opc(Activity activity, boolean z, vpc vpcVar) {
        super(activity);
        this.y = vpcVar;
        this.c = new on((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        gl.f2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vpc vpcVar = this.y;
        if (vpcVar.E0 && getAlpha() != 0.0f) {
            float scaleX = vpcVar.d0.getScaleX() * vpcVar.d0.getWidth();
            float scaleY = vpcVar.d0.getScaleY() * vpcVar.d0.getHeight();
            float x = vpcVar.d0.getX() + ((vpcVar.d0.getWidth() - scaleX) / 2.0f);
            float y = vpcVar.d0.getY() + ((vpcVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = gl.M(4.0f);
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
        vpc vpcVar = this.y;
        if (!vpcVar.G0 && !vpcVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                vpcVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && vpcVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.j(this, new fpc(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        to toVar;
        if (Build.VERSION.SDK_INT >= 33 && (toVar = this.x) != null) {
            t4.l(this, toVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
