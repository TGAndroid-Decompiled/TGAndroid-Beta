package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
public final class c60 extends AudioTrack$StreamEventCallback {
    public final d60 a;

    public c60(d60 d60Var) {
        this.a = d60Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        this.a.c.i.e(-1, new xz((byte) 5));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new xz((byte) 6));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new xz((byte) 5));
    }
}
