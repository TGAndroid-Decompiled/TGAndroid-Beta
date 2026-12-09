package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class p63 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final o63 j;

    public p63() {
        o63 o63Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            o63Var = new o63(cryptoInfo);
        } else {
            o63Var = null;
        }
        this.j = o63Var;
    }
}
