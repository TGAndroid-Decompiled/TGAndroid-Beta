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
public final class fsc extends puc {
    private final Path s;
    public final RectF w;
    public mp x;
    public final msc y;

    public fsc(Activity activity, boolean z, msc mscVar) {
        super(activity);
        this.y = mscVar;
        this.c = new io((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        ul.g2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        msc mscVar = this.y;
        if (mscVar.E0 && getAlpha() != 0.0f) {
            float scaleX = mscVar.d0.getScaleX() * mscVar.d0.getWidth();
            float scaleY = mscVar.d0.getScaleY() * mscVar.d0.getHeight();
            float x = mscVar.d0.getX() + ((mscVar.d0.getWidth() - scaleX) / 2.0f);
            float y = mscVar.d0.getY() + ((mscVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = ul.M(4.0f);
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
        msc mscVar = this.y;
        if (!mscVar.G0 && !mscVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                mscVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && mscVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.k(this, new xrc(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        mp mpVar;
        if (Build.VERSION.SDK_INT >= 33 && (mpVar = this.x) != null) {
            t4.m(this, mpVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
