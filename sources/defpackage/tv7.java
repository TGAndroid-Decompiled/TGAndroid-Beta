package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
public final class tv7 implements xx7 {
    public static final zq9 h;
    public static final zq9 n;
    public final vk4 a;
    public final omd b;
    public final xv7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        bw4 bw4Var = b16.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        ljf.a(8, objArr);
        h = b16.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        ljf.a(7, objArr2);
        n = b16.o(7, objArr2);
    }

    public tv7(vk4 vk4Var) {
        this.a = vk4Var;
        omd omdVar = new omd((byte) 9);
        this.b = omdVar;
        this.c = new xv7(vk4Var, omdVar);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    @Override
    public final void close() {
        Exception exc;
        boolean z;
        try {
            byte[] bArr = new byte[8];
            int i = 7;
            while (true) {
                z = false;
                if (i < 0) {
                    break;
                }
                bArr[i] = 0;
                i--;
            }
            if (bArr.length == 8) {
                z = true;
            }
            alf.f(z);
            this.c.b();
            exc = null;
        } catch (IOException e) {
            exc = new Exception("Failed to finish writing data", e);
        }
        try {
            this.a.close();
        } catch (IOException e2) {
            if (exc == null) {
                exc = new Exception("Failed to close output stream", e2);
            } else {
                j3e.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (exc == null) {
            return;
        }
        throw exc;
    }

    @Override
    public final void g(ot7 ot7Var) {
        alf.e("Unsupported metadata", wif.a(ot7Var));
        this.b.b(ot7Var);
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, x31 x31Var) {
        boolean z;
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        alf.e("Track id is invalid", z);
        byteBuffer.getClass();
        int i2 = x31Var.b;
        if (byteBuffer.remaining() == i2) {
            z2 = true;
        }
        alf.f(z2);
        mmc mmcVar = (mmc) arrayList.get(i);
        try {
            if (!this.e.contains(mmcVar)) {
                this.c.h(mmcVar, byteBuffer, x31Var);
                return;
            }
            throw null;
        } catch (IOException e) {
            throw new Exception("Failed to write sample for presentationTimeUs=" + x31Var.a + ", size=" + i2, e);
        }
    }

    @Override
    public final int k(ix4 ix4Var) {
        int i = this.f;
        this.f = i + 1;
        mmc mmcVar = new mmc(i, ix4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(mmcVar);
        Collections.sort(arrayList, new wv7((byte) 0));
        this.d.add(mmcVar);
        return i;
    }
}
