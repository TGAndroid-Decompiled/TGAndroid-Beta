package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class p43 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final o43 j;

    public p43() {
        o43 o43Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            o43Var = new o43(cryptoInfo);
        } else {
            o43Var = null;
        }
        this.j = o43Var;
    }
}
