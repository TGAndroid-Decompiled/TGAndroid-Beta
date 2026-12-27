package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class b9a extends FrameLayout {
    public final xse a;
    public boolean b;
    public boolean c;
    public final long d;
    public final ak7 e;
    public final c9a f;

    public b9a(c9a c9aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = c9aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new ak7(this, (byte) 24);
        setBackgroundColor(-16777216);
        jc1 jc1Var = new jc1(launchActivity);
        addView(jc1Var, tzg.c(-1.0f, -1));
        xse xseVar = new xse(launchActivity, false, false, false, false);
        this.a = xseVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        wse wseVar = xseVar.d;
        wseVar.setScalingType(scalingType);
        xseVar.e0 = (byte) 0;
        wseVar.setRotateTextureWithScreen(true);
        wseVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = xseVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(xseVar, tzg.c(-1.0f, -1));
        wg2 d = c9a.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (d != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            jc1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        xse xseVar = this.a;
        xseVar.animate().cancel();
        ViewPropertyAnimator animate = xseVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        g19.t(animate, f, 200L);
    }
}
