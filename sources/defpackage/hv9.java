package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class hv9 extends FrameLayout {
    public final hvf a;
    public boolean b;
    public boolean c;
    public final long d;
    public final js6 e;
    public final iv9 f;

    public hv9(iv9 iv9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = iv9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new js6(this, (byte) 28);
        setBackgroundColor(-16777216);
        na1 na1Var = new na1(launchActivity);
        addView(na1Var, g2i.c(-1.0f, -1));
        hvf hvfVar = new hvf(launchActivity, false, false, false, false);
        this.a = hvfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        gvf gvfVar = hvfVar.d;
        gvfVar.setScalingType(scalingType);
        hvfVar.e0 = (byte) 0;
        gvfVar.setRotateTextureWithScreen(true);
        gvfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = hvfVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(hvfVar, g2i.c(-1.0f, -1));
        ed2 b = iv9.b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (b != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            na1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        hvf hvfVar = this.a;
        hvfVar.animate().cancel();
        ViewPropertyAnimator animate = hvfVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qp8.t(animate, f, 200L);
    }
}
