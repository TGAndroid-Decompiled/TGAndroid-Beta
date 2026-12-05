package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class d50 {
    public final AudioTrack a;
    public final ng9 b;
    public final Handler c;
    public b50 d;

    public d50(AudioTrack audioTrack, ng9 ng9Var) {
        this.a = audioTrack;
        this.b = ng9Var;
        Handler q = wjc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final d50 d50Var = d50.this;
                if (d50Var.d == null) {
                    return;
                }
                pe0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        d50.this.a(audioRouting);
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
            this.c.post(new x30(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        b50 b50Var = this.d;
        b50Var.getClass();
        this.a.removeOnRoutingChangedListener(b50Var);
        this.d = null;
    }
}
