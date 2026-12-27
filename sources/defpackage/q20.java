package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class q20 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final c20 d;
    public final boolean e;
    public final Object f;

    public q20(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, c20 c20Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = c20Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new p20(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(c20Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof q20) {
                q20 q20Var = (q20) obj;
                if (this.a == q20Var.a && this.e == q20Var.e && Objects.equals(this.b, q20Var.b) && this.c.equals(q20Var.c) && Objects.equals(this.d, q20Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
