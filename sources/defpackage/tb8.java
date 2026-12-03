package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class tb8 extends k5d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public md d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb8.a(byte[]):byte[]");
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
                throw new j5d(42, a10.i("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        md mdVar = new md(bArr.length + 4, (byte) 3);
        mdVar.o0(bArr);
        mdVar.o0(e);
        md mdVar2 = this.d;
        if (mdVar2 == null) {
            mdVar2 = new md(0, (byte) 3);
            this.d = mdVar2;
        }
        int i = mdVar2.b;
        try {
            uf3.a(mdVar, mdVar2);
            md mdVar3 = this.d;
            byte[] s0 = mdVar3.s0(i, mdVar3.b);
            md mdVar4 = this.d;
            if (((ByteBuffer) mdVar4.c).capacity() > 0) {
                int i2 = mdVar4.b;
                byte[] s02 = mdVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                mdVar4.c = wrap;
                wrap.position(s02.length);
                mdVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new j5d(43, a10.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
