package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class i50 {
    public final AudioTrack a;
    public final in6 b;
    public final Handler c;
    public g50 d;

    public i50(AudioTrack audioTrack, in6 in6Var) {
        this.a = audioTrack;
        this.b = in6Var;
        Handler q = dkc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final i50 i50Var = i50.this;
                if (i50Var.d == null) {
                    return;
                }
                ue0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        i50.this.a(audioRouting);
                    }
                });
            }
        };
        this.d = r0;
        audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r0, q);
    }

    public final void a(AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.c.post(new c40(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        g50 g50Var = this.d;
        g50Var.getClass();
        this.a.removeOnRoutingChangedListener(g50Var);
        this.d = null;
    }
}
