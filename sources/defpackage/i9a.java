package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class i9a extends FrameLayout {
    public final r9d a;
    public boolean b;
    public boolean c;
    public final long d;
    public final kk7 e;
    public final j9a f;

    public i9a(j9a j9aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = j9aVar;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new kk7(this, (byte) 24);
        setBackgroundColor(-16777216);
        pc1 pc1Var = new pc1(launchActivity);
        addView(pc1Var, mgf.c(-1.0f, -1));
        r9d r9dVar = new r9d(launchActivity, false, false, false, false);
        this.a = r9dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        p9d p9dVar = r9dVar.d;
        p9dVar.setScalingType(scalingType);
        r9dVar.e0 = (byte) 0;
        p9dVar.setRotateTextureWithScreen(true);
        p9dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = r9dVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(r9dVar, mgf.c(-1.0f, -1));
        fh2 d = j9a.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (d != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            pc1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        r9d r9dVar = this.a;
        r9dVar.animate().cancel();
        ViewPropertyAnimator animate = r9dVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        j19.t(animate, f, 200L);
    }
}
