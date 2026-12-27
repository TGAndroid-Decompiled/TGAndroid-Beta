package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
public final class pv7 implements tx7 {
    public static final tq9 h;
    public static final tq9 n;
    public final ok4 a;
    public final ira b;
    public final tv7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        vv4 vv4Var = t06.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        u2h.a(8, objArr);
        h = t06.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        u2h.a(7, objArr2);
        n = t06.o(7, objArr2);
    }

    public pv7(ok4 ok4Var) {
        this.a = ok4Var;
        ira iraVar = new ira((byte) 10);
        this.b = iraVar;
        this.c = new tv7(ok4Var, iraVar);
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
            i4h.f(z);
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
                rmf.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (exc == null) {
            return;
        }
        throw exc;
    }

    @Override
    public final void g(kt7 kt7Var) {
        i4h.e("Unsupported metadata", f2h.a(kt7Var));
        this.b.c(kt7Var);
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, r31 r31Var) {
        boolean z;
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        i4h.e("Track id is invalid", z);
        byteBuffer.getClass();
        int i2 = r31Var.b;
        if (byteBuffer.remaining() == i2) {
            z2 = true;
        }
        i4h.f(z2);
        q5e q5eVar = (q5e) arrayList.get(i);
        try {
            if (!this.e.contains(q5eVar)) {
                this.c.h(q5eVar, byteBuffer, r31Var);
                return;
            }
            throw null;
        } catch (IOException e) {
            throw new Exception("Failed to write sample for presentationTimeUs=" + r31Var.a + ", size=" + i2, e);
        }
    }

    @Override
    public final int k(cx4 cx4Var) {
        int i = this.f;
        this.f = i + 1;
        q5e q5eVar = new q5e(i, cx4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(q5eVar);
        Collections.sort(arrayList, new sv7((byte) 0));
        this.d.add(q5eVar);
        return i;
    }
}
