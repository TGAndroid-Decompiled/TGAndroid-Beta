package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
public final class a70 extends AudioTrack$StreamEventCallback {
    public final b70 a;

    public a70(b70 b70Var) {
        this.a = b70Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        this.a.c.i.e(-1, new yz((byte) 6));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new yz((byte) 7));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new yz((byte) 6));
    }
}
