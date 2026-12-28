package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class gb1 extends FrameLayout {
    public final jjf a;
    public final bb1 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final eb1 f;
    public qzc h;
    public boolean n;
    public long r;

    public gb1(LaunchActivity launchActivity) {
        super(launchActivity);
        this.n = false;
        this.r = SystemClock.elapsedRealtime();
        setBackgroundColor(-14999773);
        jjf jjfVar = new jjf(launchActivity, false, true, false, false);
        this.a = jjfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ijf ijfVar = jjfVar.d;
        ijfVar.setScalingType(scalingType);
        ijfVar.setEnableHardwareScaler(true);
        ijfVar.setRotateTextureWithScreen(true);
        jjfVar.e0 = (byte) 1;
        ijfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = jjfVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(jjfVar, nqh.c(-1.0f, -1));
        bb1 bb1Var = new bb1(launchActivity);
        this.b = bb1Var;
        addView(bb1Var, nqh.c(-1.0f, -1));
        TextView textView = new TextView(launchActivity);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(nm.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView, nqh.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 8.0f));
        TextView textView2 = new TextView(launchActivity);
        this.d = textView2;
        textView2.setTextColor(-1275068417);
        textView2.setTextSize(1, 11.0f);
        textView2.setSingleLine();
        textView2.setGravity(1);
        textView2.setShadowLayer(nm.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        textView2.setVisibility(8);
        addView(textView2, nqh.d(-1, -2.0f, 49, 32.0f, 8.0f, 32.0f, 0.0f));
        eb1 eb1Var = new eb1(launchActivity);
        this.f = eb1Var;
        addView(eb1Var, nqh.c(-1.0f, -1));
        eb1Var.a();
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(aje.I(nm.M(28.0f), 1711276032));
        addView(imageView, nqh.d(28, 28.0f, 51, 6.0f, 6.0f, 0.0f, 0.0f));
    }

    public static boolean a(VoIPService voIPService) {
        if (voIPService != null && voIPService.getRemoteVideoState() == 2) {
            return true;
        }
        return false;
    }

    public final void b() {
        boolean z;
        int i;
        int i2;
        int i3;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        qzc user = sharedInstance.getUser();
        TextView textView = this.c;
        bb1 bb1Var = this.b;
        if (user != null && user != this.h) {
            this.h = user;
            sharedInstance.getAccount();
            bb1Var.a(user);
            textView.setText(n6f.r(user));
        }
        boolean a = a(sharedInstance);
        boolean z2 = true;
        jjf jjfVar = this.a;
        if (a && !jjfVar.d.c.S && SystemClock.elapsedRealtime() - this.r < 1200) {
            z = true;
        } else {
            z = false;
        }
        if (!a || (!jjfVar.d.c.S && !z)) {
            z2 = false;
        }
        if (this.n != z2) {
            this.n = z2;
            if (z2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            bb1Var.setVisibility(i2);
            if (z2) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            textView.setVisibility(i3);
        }
        if (sharedInstance.isMicMute()) {
            i = 2131232442;
        } else {
            i = 2131232446;
        }
        this.e.setImageResource(i);
        this.f.c();
        int callState = sharedInstance.getCallState();
        TextView textView2 = this.d;
        if (callState == 5) {
            textView2.setText(ki6.M0(2131742698, null));
            textView2.setVisibility(0);
        } else if (callState != 3) {
            textView2.setText(ki6.M0(2131742864, null));
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
    }
}
