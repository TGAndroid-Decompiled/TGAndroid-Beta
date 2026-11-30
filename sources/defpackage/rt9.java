package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class rt9 extends FrameLayout {
    public final apc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final uj7 e;
    public final st9 f;

    public rt9(st9 st9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = st9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new uj7(this, (byte) 23);
        setBackgroundColor(-16777216);
        n91 n91Var = new n91(launchActivity);
        addView(n91Var, que.c(-1.0f, -1));
        apc apcVar = new apc(launchActivity, false, false, false, false);
        this.a = apcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        zoc zocVar = apcVar.d;
        zocVar.setScalingType(scalingType);
        apcVar.b0 = (byte) 0;
        zocVar.setRotateTextureWithScreen(true);
        zocVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = apcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(apcVar, que.c(-1.0f, -1));
        dd2 c = st9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            n91Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        apc apcVar = this.a;
        apcVar.animate().cancel();
        ViewPropertyAnimator animate = apcVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        km8.s(animate, f, 200L);
    }
}
