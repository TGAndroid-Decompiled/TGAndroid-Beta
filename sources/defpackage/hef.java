package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class hef {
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
                if (length <= Integer.MAX_VALUE) {
                    return;
                }
                throw gff.a();
            }
            throw gff.b();
        } catch (gff e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static odf b(Object obj, Object obj2) {
        odf odfVar = (odf) ((r3f) obj);
        kdf kdfVar = (kdf) odfVar.d(5);
        kdfVar.a(odfVar);
        r3f r3fVar = (r3f) obj2;
        if (kdfVar.a.getClass().isInstance(r3fVar)) {
            kdfVar.a((odf) r3fVar);
            return kdfVar.e();
        }
        nn6.k("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
