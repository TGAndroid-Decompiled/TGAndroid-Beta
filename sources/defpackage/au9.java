package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class au9 extends FrameLayout {
    public final kpc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final pk7 e;
    public final bu9 f;

    public au9(bu9 bu9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = bu9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new pk7(this, (byte) 23);
        setBackgroundColor(-16777216);
        na1 na1Var = new na1(launchActivity);
        addView(na1Var, dve.c(-1.0f, -1));
        kpc kpcVar = new kpc(launchActivity, false, false, false, false);
        this.a = kpcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        jpc jpcVar = kpcVar.d;
        jpcVar.setScalingType(scalingType);
        kpcVar.b0 = (byte) 0;
        jpcVar.setRotateTextureWithScreen(true);
        jpcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = kpcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(kpcVar, dve.c(-1.0f, -1));
        be2 c = bu9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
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
        kpc kpcVar = this.a;
        kpcVar.animate().cancel();
        ViewPropertyAnimator animate = kpcVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        um8.s(animate, f, 200L);
    }
}
