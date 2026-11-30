package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class nxe {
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
                throw mye.a();
            }
            throw mye.b();
        } catch (mye e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static uwe b(Object obj, Object obj2) {
        uwe uweVar = (uwe) ((wme) obj);
        qwe qweVar = (qwe) uweVar.d(5);
        qweVar.a(uweVar);
        wme wmeVar = (wme) obj2;
        if (qweVar.a.getClass().isInstance(wmeVar)) {
            qweVar.a((uwe) wmeVar);
            return qweVar.e();
        }
        wd6.i("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
