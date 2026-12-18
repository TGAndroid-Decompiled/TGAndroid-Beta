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
public final class vb1 extends FrameLayout {
    public final e7d a;
    public final qb1 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final tb1 f;
    public TLRPC.User h;
    public boolean n;
    public long r;

    public vb1(LaunchActivity launchActivity) {
        super(launchActivity);
        this.n = false;
        this.r = SystemClock.elapsedRealtime();
        setBackgroundColor(-14999773);
        e7d e7dVar = new e7d(launchActivity, false, true, false, false);
        this.a = e7dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        d7d d7dVar = e7dVar.d;
        d7dVar.setScalingType(scalingType);
        d7dVar.setEnableHardwareScaler(true);
        d7dVar.setRotateTextureWithScreen(true);
        e7dVar.e0 = (byte) 1;
        d7dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = e7dVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(e7dVar, zdf.c(-1.0f, -1));
        qb1 qb1Var = new qb1(launchActivity);
        this.b = qb1Var;
        addView(qb1Var, zdf.c(-1.0f, -1));
        TextView textView = new TextView(launchActivity);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(cm.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView, zdf.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 8.0f));
        TextView textView2 = new TextView(launchActivity);
        this.d = textView2;
        textView2.setTextColor(-1275068417);
        textView2.setTextSize(1, 11.0f);
        textView2.setSingleLine();
        textView2.setGravity(1);
        textView2.setShadowLayer(cm.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        textView2.setVisibility(8);
        addView(textView2, zdf.d(-1, -2.0f, 49, 32.0f, 8.0f, 32.0f, 0.0f));
        tb1 tb1Var = new tb1(launchActivity);
        this.f = tb1Var;
        addView(tb1Var, zdf.c(-1.0f, -1));
        tb1Var.a();
        ImageView imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(-1);
        imageView.setBackground(j6c.H(cm.M(28.0f), 1711276032));
        addView(imageView, zdf.d(28, 28.0f, 51, 6.0f, 6.0f, 0.0f, 0.0f));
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
        qb1 qb1Var = this.b;
        if (user != null && user != this.h) {
            this.h = user;
            sharedInstance.getAccount();
            qb1Var.a(user);
            textView.setText(muc.r(user));
        }
        boolean a = a(sharedInstance);
        boolean z2 = true;
        e7d e7dVar = this.a;
        if (a && !e7dVar.d.c.S && SystemClock.elapsedRealtime() - this.r < 1200) {
            z = true;
        } else {
            z = false;
        }
        if (!a || (!e7dVar.d.c.S && !z)) {
            z2 = false;
        }
        if (this.n != z2) {
            this.n = z2;
            if (z2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            qb1Var.setVisibility(i2);
            if (z2) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            textView.setVisibility(i3);
        }
        if (sharedInstance.isMicMute()) {
            i = 2131232441;
        } else {
            i = 2131232445;
        }
        this.e.setImageResource(i);
        this.f.c();
        int callState = sharedInstance.getCallState();
        TextView textView2 = this.d;
        if (callState == 5) {
            textView2.setText(on6.M0(2131742771, null));
            textView2.setVisibility(0);
        } else if (callState != 3) {
            textView2.setText(on6.M0(2131742937, null));
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
    }
}
