package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class nz9 extends FrameLayout {
    public final jjf a;
    public boolean b;
    public boolean c;
    public final long d;
    public final bv6 e;
    public final oz9 f;

    public nz9(oz9 oz9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = oz9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new bv6(this, (byte) 28);
        setBackgroundColor(-16777216);
        bb1 bb1Var = new bb1(launchActivity);
        addView(bb1Var, nqh.c(-1.0f, -1));
        jjf jjfVar = new jjf(launchActivity, false, false, false, false);
        this.a = jjfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        ijf ijfVar = jjfVar.d;
        ijfVar.setScalingType(scalingType);
        jjfVar.e0 = (byte) 0;
        ijfVar.setRotateTextureWithScreen(true);
        ijfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = jjfVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(jjfVar, nqh.c(-1.0f, -1));
        ne2 c = oz9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            bb1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        jjf jjfVar = this.a;
        jjfVar.animate().cancel();
        ViewPropertyAnimator animate = jjfVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        vs8.t(animate, f, 200L);
    }
}
