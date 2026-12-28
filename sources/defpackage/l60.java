package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
public final class l60 extends AudioTrack$StreamEventCallback {
    public final m60 a;

    public l60(m60 m60Var) {
        this.a = m60Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        this.a.c.i.e(-1, new jz((byte) 6));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new jz((byte) 7));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new jz((byte) 6));
    }
}
