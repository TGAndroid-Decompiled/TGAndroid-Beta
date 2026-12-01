package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class cw9 extends FrameLayout {
    public final prc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final f87 e;
    public final dw9 f;

    public cw9(dw9 dw9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = dw9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new f87(this, (byte) 25);
        setBackgroundColor(-16777216);
        z91 z91Var = new z91(launchActivity);
        addView(z91Var, vxe.c(-1.0f, -1));
        prc prcVar = new prc(launchActivity, false, false, false, false);
        this.a = prcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        orc orcVar = prcVar.d;
        orcVar.setScalingType(scalingType);
        prcVar.b0 = (byte) 0;
        orcVar.setRotateTextureWithScreen(true);
        orcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = prcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(prcVar, vxe.c(-1.0f, -1));
        yd2 c = dw9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            z91Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        prc prcVar = this.a;
        prcVar.animate().cancel();
        ViewPropertyAnimator animate = prcVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zo8.s(animate, f, 200L);
    }
}
