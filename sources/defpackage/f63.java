package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class f63 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final e63 j;

    public f63() {
        e63 e63Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            e63Var = new e63(cryptoInfo);
        } else {
            e63Var = null;
        }
        this.j = e63Var;
    }
}
