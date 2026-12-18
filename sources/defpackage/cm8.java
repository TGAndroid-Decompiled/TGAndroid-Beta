package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class cm8 extends gkd {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public rd d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cm8.a(byte[]):byte[]");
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
                throw new fkd(42, y40.i("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        rd rdVar = new rd(bArr.length + 4, (byte) 3);
        rdVar.t0(bArr);
        rdVar.t0(e);
        rd rdVar2 = this.d;
        if (rdVar2 == null) {
            rdVar2 = new rd(0, (byte) 3);
            this.d = rdVar2;
        }
        int i = rdVar2.b;
        try {
            dj3.a(rdVar, rdVar2);
            rd rdVar3 = this.d;
            byte[] x0 = rdVar3.x0(i, rdVar3.b);
            rd rdVar4 = this.d;
            if (((ByteBuffer) rdVar4.c).capacity() > 0) {
                int i2 = rdVar4.b;
                byte[] x02 = rdVar4.x0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(x02);
                rdVar4.c = wrap;
                wrap.position(x02.length);
                rdVar4.b = x02.length;
            }
            return x0;
        } catch (Exception e2) {
            throw new fkd(43, y40.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
