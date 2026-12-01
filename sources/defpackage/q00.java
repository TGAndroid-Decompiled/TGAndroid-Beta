package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class q00 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final a00 d;
    public final boolean e;
    public final Object f;

    public q00(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, a00 a00Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = a00Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new p00(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(a00Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof q00) {
                q00 q00Var = (q00) obj;
                if (this.a == q00Var.a && this.e == q00Var.e && Objects.equals(this.b, q00Var.b) && this.c.equals(q00Var.c) && Objects.equals(this.d, q00Var.d)) {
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
