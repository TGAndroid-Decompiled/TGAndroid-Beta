package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class u7a extends FrameLayout {
    public final e7d a;
    public boolean b;
    public boolean c;
    public final long d;
    public final zi7 e;
    public final v7a f;

    public u7a(v7a v7aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = v7aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new zi7(this, (byte) 24);
        setBackgroundColor(-16777216);
        qb1 qb1Var = new qb1(launchActivity);
        addView(qb1Var, zdf.c(-1.0f, -1));
        e7d e7dVar = new e7d(launchActivity, false, false, false, false);
        this.a = e7dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        d7d d7dVar = e7dVar.d;
        d7dVar.setScalingType(scalingType);
        e7dVar.e0 = (byte) 0;
        d7dVar.setRotateTextureWithScreen(true);
        d7dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = e7dVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(e7dVar, zdf.c(-1.0f, -1));
        bg2 d = v7a.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (d != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            qb1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        e7d e7dVar = this.a;
        e7dVar.animate().cancel();
        ViewPropertyAnimator animate = e7dVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wz8.t(animate, f, 200L);
    }
}
