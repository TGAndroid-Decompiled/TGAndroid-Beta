package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class b2a extends FrameLayout {
    public final c0d a;
    public boolean b;
    public boolean c;
    public final long d;
    public final ke7 e;
    public final c2a f;

    public b2a(c2a c2aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = c2aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new ke7(this, (byte) 24);
        setBackgroundColor(-16777216);
        wa1 wa1Var = new wa1(launchActivity);
        addView(wa1Var, o6f.c(-1.0f, -1));
        c0d c0dVar = new c0d(launchActivity, false, false, false, false);
        this.a = c0dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        b0d b0dVar = c0dVar.d;
        b0dVar.setScalingType(scalingType);
        c0dVar.b0 = (byte) 0;
        b0dVar.setRotateTextureWithScreen(true);
        b0dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = c0dVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(c0dVar, o6f.c(-1.0f, -1));
        ze2 b = c2a.b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (b != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            wa1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        c0d c0dVar = this.a;
        c0dVar.animate().cancel();
        ViewPropertyAnimator animate = c0dVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        vu8.t(animate, f, 200L);
    }
}
