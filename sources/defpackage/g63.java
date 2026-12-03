package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class g63 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final f63 j;

    public g63() {
        f63 f63Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            f63Var = new f63(cryptoInfo);
        } else {
            f63Var = null;
        }
        this.j = f63Var;
    }
}
