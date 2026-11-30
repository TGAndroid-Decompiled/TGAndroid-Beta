package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class r43 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final q43 j;

    public r43() {
        q43 q43Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            q43Var = new q43(cryptoInfo);
        } else {
            q43Var = null;
        }
        this.j = q43Var;
    }
}
