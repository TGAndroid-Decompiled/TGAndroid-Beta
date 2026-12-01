package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class p40 {
    public final AudioTrack a;
    public final xl6 b;
    public final Handler c;
    public n40 d;

    public p40(AudioTrack audioTrack, xl6 xl6Var) {
        this.a = audioTrack;
        this.b = xl6Var;
        Handler q = ghc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final p40 p40Var = p40.this;
                if (p40Var.d == null) {
                    return;
                }
                be0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        p40.this.a(audioRouting);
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
            this.c.post(new j30(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        n40 n40Var = this.d;
        n40Var.getClass();
        this.a.removeOnRoutingChangedListener(n40Var);
        this.d = null;
    }
}
