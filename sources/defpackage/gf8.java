package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class gf8 extends m9d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public qd d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf8.a(byte[]):byte[]");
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
                throw new l9d(42, o40.j("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        qd qdVar = new qd(bArr.length + 4, (byte) 3);
        qdVar.n0(bArr);
        qdVar.n0(e);
        qd qdVar2 = this.d;
        if (qdVar2 == null) {
            qdVar2 = new qd(0, (byte) 3);
            this.d = qdVar2;
        }
        int i = qdVar2.b;
        try {
            pg3.a(qdVar, qdVar2);
            qd qdVar3 = this.d;
            byte[] r0 = qdVar3.r0(i, qdVar3.b);
            qd qdVar4 = this.d;
            if (((ByteBuffer) qdVar4.c).capacity() > 0) {
                int i2 = qdVar4.b;
                byte[] r02 = qdVar4.r0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(r02);
                qdVar4.c = wrap;
                wrap.position(r02.length);
                qdVar4.b = r02.length;
            }
            return r0;
        } catch (Exception e2) {
            throw new l9d(43, o40.j("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
