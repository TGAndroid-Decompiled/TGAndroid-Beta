package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class om8 extends nld {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public re d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om8.a(byte[]):byte[]");
    }

    public final byte[] b(byte[] bArr) {
        int i = this.c;
        if (i == 32768 || bArr.length < i) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Deflater deflater = new Deflater(-1, true);
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                deflaterOutputStream.write(bArr, 0, bArr.length);
                deflaterOutputStream.close();
                deflater.end();
                return a(byteArrayOutputStream.toByteArray());
            } catch (Exception e2) {
                throw new mld(42, y50.i("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        re reVar = new re(bArr.length + 4, (byte) 3);
        reVar.t0(bArr);
        reVar.t0(e);
        re reVar2 = this.d;
        if (reVar2 == null) {
            reVar2 = new re(0, (byte) 3);
            this.d = reVar2;
        }
        int i = reVar2.b;
        try {
            gk3.a(reVar, reVar2);
            re reVar3 = this.d;
            byte[] y0 = reVar3.y0(i, reVar3.b);
            re reVar4 = this.d;
            if (((ByteBuffer) reVar4.c).capacity() > 0) {
                int i2 = reVar4.b;
                byte[] y02 = reVar4.y0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(y02);
                reVar4.c = wrap;
                wrap.position(y02.length);
                reVar4.b = y02.length;
            }
            return y0;
        } catch (Exception e2) {
            throw new mld(43, y50.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
