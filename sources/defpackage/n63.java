package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class n63 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final m63 j;

    public n63() {
        m63 m63Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            m63Var = new m63(cryptoInfo);
        } else {
            m63Var = null;
        }
        this.j = m63Var;
    }
}
