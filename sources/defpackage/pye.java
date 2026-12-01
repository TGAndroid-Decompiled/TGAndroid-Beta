package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class pye {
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
                throw oze.a();
            }
            throw oze.b();
        } catch (oze e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static wxe b(Object obj, Object obj2) {
        wxe wxeVar = (wxe) ((yne) obj);
        sxe sxeVar = (sxe) wxeVar.d(5);
        sxeVar.a(wxeVar);
        yne yneVar = (yne) obj2;
        if (sxeVar.a.getClass().isInstance(yneVar)) {
            sxeVar.a((wxe) yneVar);
            return sxeVar.e();
        }
        ue6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
