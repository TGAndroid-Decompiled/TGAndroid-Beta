package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class b73 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final a73 j;

    public b73() {
        a73 a73Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            a73Var = new a73(cryptoInfo);
        } else {
            a73Var = null;
        }
        this.j = a73Var;
    }
}
