package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class j10 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final t00 d;
    public final boolean e;
    public final Object f;

    public j10(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, t00 t00Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = t00Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new i10(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(t00Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof j10) {
                j10 j10Var = (j10) obj;
                if (this.a == j10Var.a && this.e == j10Var.e && Objects.equals(this.b, j10Var.b) && this.c.equals(j10Var.c) && Objects.equals(this.d, j10Var.d)) {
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
