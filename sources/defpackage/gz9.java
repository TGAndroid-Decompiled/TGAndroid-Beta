package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class gz9 extends FrameLayout {
    public final yuc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final va7 e;
    public final hz9 f;

    public gz9(hz9 hz9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = hz9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new va7(this, (byte) 25);
        setBackgroundColor(-16777216);
        wa1 wa1Var = new wa1(launchActivity);
        addView(wa1Var, k1f.c(-1.0f, -1));
        yuc yucVar = new yuc(launchActivity, false, false, false, false);
        this.a = yucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        xuc xucVar = yucVar.d;
        xucVar.setScalingType(scalingType);
        yucVar.b0 = (byte) 0;
        xucVar.setRotateTextureWithScreen(true);
        xucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = yucVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(yucVar, k1f.c(-1.0f, -1));
        ue2 c = hz9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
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
        yuc yucVar = this.a;
        yucVar.animate().cancel();
        ViewPropertyAnimator animate = yucVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        js8.s(animate, f, 200L);
    }
}
