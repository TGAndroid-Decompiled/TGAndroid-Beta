package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class g93 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final f93 j;

    public g93() {
        f93 f93Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            f93Var = new f93(cryptoInfo);
        } else {
            f93Var = null;
        }
        this.j = f93Var;
    }
}
