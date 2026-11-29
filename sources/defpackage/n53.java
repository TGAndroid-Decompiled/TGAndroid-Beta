package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class n53 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final m53 j;

    public n53() {
        m53 m53Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            m53Var = new m53(cryptoInfo);
        } else {
            m53Var = null;
        }
        this.j = m53Var;
    }
}
