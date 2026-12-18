package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class e83 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final d83 j;

    public e83() {
        d83 d83Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            d83Var = new d83(cryptoInfo);
        } else {
            d83Var = null;
        }
        this.j = d83Var;
    }
}
