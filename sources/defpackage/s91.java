package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class s91 extends FrameLayout {
    public final apc a;
    public final n91 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final q91 f;
    public TLRPC.User h;
    public boolean n;
    public long r;

    public s91(LaunchActivity launchActivity) {
        super(launchActivity);
        this.n = false;
        this.r = SystemClock.elapsedRealtime();
        setBackgroundColor(-14999773);
        apc apcVar = new apc(launchActivity, false, true, false, false);
        this.a = apcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        zoc zocVar = apcVar.d;
        zocVar.setScalingType(scalingType);
        zocVar.setEnableHardwareScaler(true);
        zocVar.setRotateTextureWithScreen(true);
        apcVar.b0 = (byte) 1;
        zocVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = apcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(apcVar, que.c(-1.0f, -1));
        n91 n91Var = new n91(launchActivity);
        this.b = n91Var;
        addView(n91Var, que.c(-1.0f, -1));
        TextView textView = new TextView(launchActivity);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(gl.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView, que.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 8.0f));
        TextView textView2 = new TextView(launchActivity);
        this.d = textView2;
        textView2.setTextColor(-1275068417);
        textView2.setTextSize(1, 11.0f);
        textView2.setSingleLine();
        textView2.setGravity(1);
        textView2.setShadowLayer(gl.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        textView2.setVisibility(8);
        addView(textView2, que.d(-1, -2.0f, 49, 32.0f, 8.0f, 32.0f, 0.0f));
        q91 q91Var = new q91(launchActivity);
        this.f = q91Var;
        addView(q91Var, que.c(-1.0f, -1));
        q91Var.a();
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(pqb.K(gl.M(28.0f), 1711276032));
        addView(imageView, que.d(28, 28.0f, 51, 6.0f, 6.0f, 0.0f, 0.0f));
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
        TLRPC.User user = sharedInstance.getUser();
        TextView textView = this.c;
        n91 n91Var = this.b;
        if (user != null && user != this.h) {
            this.h = user;
            sharedInstance.getAccount();
            n91Var.a(user);
            textView.setText(cec.r(user));
        }
        boolean a = a(sharedInstance);
        boolean z2 = true;
        apc apcVar = this.a;
        if (a && !apcVar.d.c.P && SystemClock.elapsedRealtime() - this.r < 1200) {
            z = true;
        } else {
            z = false;
        }
        if (!a || (!apcVar.d.c.P && !z)) {
            z2 = false;
        }
        if (this.n != z2) {
            this.n = z2;
            if (z2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            n91Var.setVisibility(i2);
            if (z2) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            textView.setVisibility(i3);
        }
        if (sharedInstance.isMicMute()) {
            i = 2131232435;
        } else {
            i = 2131232439;
        }
        this.e.setImageResource(i);
        this.f.c();
        int callState = sharedInstance.getCallState();
        TextView textView2 = this.d;
        if (callState == 5) {
            textView2.setText(sc6.M0(2131742897, null));
            textView2.setVisibility(0);
        } else if (callState != 3) {
            textView2.setText(sc6.M0(2131743063, null));
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
    }
}
