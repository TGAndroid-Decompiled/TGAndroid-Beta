package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class i93 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final h93 j;

    public i93() {
        h93 h93Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            h93Var = new h93(cryptoInfo);
        } else {
            h93Var = null;
        }
        this.j = h93Var;
    }
}
