package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class d63 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final c63 j;

    public d63() {
        c63 c63Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            c63Var = new c63(cryptoInfo);
        } else {
            c63Var = null;
        }
        this.j = c63Var;
    }
}
