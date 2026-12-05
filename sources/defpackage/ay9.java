package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class ay9 extends FrameLayout {
    public final ztc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final k97 e;
    public final by9 f;

    public ay9(by9 by9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = by9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new k97(this, (byte) 25);
        setBackgroundColor(-16777216);
        ma1 ma1Var = new ma1(launchActivity);
        addView(ma1Var, j0f.c(-1.0f, -1));
        ztc ztcVar = new ztc(launchActivity, false, false, false, false);
        this.a = ztcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        ytc ytcVar = ztcVar.d;
        ytcVar.setScalingType(scalingType);
        ztcVar.b0 = (byte) 0;
        ytcVar.setRotateTextureWithScreen(true);
        ytcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = ztcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(ztcVar, j0f.c(-1.0f, -1));
        le2 c = by9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            ma1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        ztc ztcVar = this.a;
        ztcVar.animate().cancel();
        ViewPropertyAnimator animate = ztcVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        xq8.s(animate, f, 200L);
    }
}
