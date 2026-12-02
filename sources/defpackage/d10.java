package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class d10 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final n00 d;
    public final boolean e;
    public final Object f;

    public d10(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, n00 n00Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = n00Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new c10(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(n00Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d10) {
                d10 d10Var = (d10) obj;
                if (this.a == d10Var.a && this.e == d10Var.e && Objects.equals(this.b, d10Var.b) && this.c.equals(d10Var.c) && Objects.equals(this.d, d10Var.d)) {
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
