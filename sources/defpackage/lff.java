package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class lff {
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
                throw kgf.a();
            }
            throw kgf.b();
        } catch (kgf e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static sef b(Object obj, Object obj2) {
        sef sefVar = (sef) ((v4f) obj);
        oef oefVar = (oef) sefVar.d(5);
        oefVar.a(sefVar);
        v4f v4fVar = (v4f) obj2;
        if (oefVar.a.getClass().isInstance(v4fVar)) {
            oefVar.a((sef) v4fVar);
            return oefVar.e();
        }
        to6.k("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
