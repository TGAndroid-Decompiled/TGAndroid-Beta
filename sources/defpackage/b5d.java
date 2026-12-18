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
public final class b5d extends o7d {
    private final Path s;
    public final RectF w;
    public vp x;
    public final i5d y;

    public b5d(Activity activity, boolean z, i5d i5dVar) {
        super(activity);
        this.y = i5dVar;
        this.c = new ro((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        cm.h2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        i5d i5dVar = this.y;
        if (i5dVar.H0 && getAlpha() != 0.0f) {
            float scaleX = i5dVar.g0.getScaleX() * i5dVar.g0.getWidth();
            float scaleY = i5dVar.g0.getScaleY() * i5dVar.g0.getHeight();
            float x = i5dVar.g0.getX() + ((i5dVar.g0.getWidth() - scaleX) / 2.0f);
            float y = i5dVar.g0.getY() + ((i5dVar.g0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = cm.M(4.0f);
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
        i5d i5dVar = this.y;
        if (!i5dVar.J0 && !i5dVar.H0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                i5dVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && i5dVar.s0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.k(this, new t4d(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        vp vpVar;
        if (Build.VERSION.SDK_INT >= 33 && (vpVar = this.x) != null) {
            t4.m(this, vpVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
