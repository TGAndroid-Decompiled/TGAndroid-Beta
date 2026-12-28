package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class klg {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length >= 0) {
                if ((0 - 0) + length <= Integer.MAX_VALUE) {
                    return;
                }
                throw bng.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (bng e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static blg a(Object obj, Object obj2) {
        blg blgVar = (blg) ((pbg) obj);
        zkg zkgVar = (zkg) blgVar.a(5);
        zkgVar.a(blgVar);
        pbg pbgVar = (pbg) obj2;
        if (zkgVar.a.getClass().isInstance(pbgVar)) {
            zkgVar.a((blg) pbgVar);
            return zkgVar.c();
        }
        ji6.l("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
