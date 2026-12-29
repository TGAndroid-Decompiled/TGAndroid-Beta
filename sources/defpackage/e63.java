package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class e63 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final d63 j;

    public e63() {
        d63 d63Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            d63Var = new d63(cryptoInfo);
        } else {
            d63Var = null;
        }
        this.j = d63Var;
    }
}
