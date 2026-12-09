package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class o10 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final y00 d;
    public final boolean e;
    public final Object f;

    public o10(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, y00 y00Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = y00Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new n10(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(y00Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o10) {
                o10 o10Var = (o10) obj;
                if (this.a == o10Var.a && this.e == o10Var.e && Objects.equals(this.b, o10Var.b) && this.c.equals(o10Var.c) && Objects.equals(this.d, o10Var.d)) {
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
