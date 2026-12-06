package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class j63 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final i63 j;

    public j63() {
        i63 i63Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            i63Var = new i63(cryptoInfo);
        } else {
            i63Var = null;
        }
        this.j = i63Var;
    }
}
