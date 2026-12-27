package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class a0h {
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
                throw z0h.a();
            }
            throw z0h.b();
        } catch (z0h e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static hzg b(Object obj, Object obj2) {
        hzg hzgVar = (hzg) ((kpg) obj);
        dzg dzgVar = (dzg) hzgVar.d(5);
        dzgVar.a(hzgVar);
        kpg kpgVar = (kpg) obj2;
        if (dzgVar.a.getClass().isInstance(kpgVar)) {
            dzgVar.a((hzg) kpgVar);
            return dzgVar.e();
        }
        po6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
