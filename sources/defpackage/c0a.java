package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class c0a extends FrameLayout {
    public final iwc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final dd7 e;
    public final d0a f;

    public c0a(d0a d0aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = d0aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new dd7(this, (byte) 24);
        setBackgroundColor(-16777216);
        za1 za1Var = new za1(launchActivity);
        addView(za1Var, x2f.c(-1.0f, -1));
        iwc iwcVar = new iwc(launchActivity, false, false, false, false);
        this.a = iwcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        hwc hwcVar = iwcVar.d;
        hwcVar.setScalingType(scalingType);
        iwcVar.b0 = (byte) 0;
        hwcVar.setRotateTextureWithScreen(true);
        hwcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = iwcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(iwcVar, x2f.c(-1.0f, -1));
        ze2 b = d0a.b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (b != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            za1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        iwc iwcVar = this.a;
        iwcVar.animate().cancel();
        ViewPropertyAnimator animate = iwcVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zs8.t(animate, f, 200L);
    }
}
