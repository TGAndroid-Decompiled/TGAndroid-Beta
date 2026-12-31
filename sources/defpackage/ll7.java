package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
public final class ll7 implements pn7 {
    public static final wd9 h;
    public static final wd9 n;
    public final se4 a;
    public final r7g b;
    public final ol7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        mp4 mp4Var = vr5.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        q5i.a(8, objArr);
        h = vr5.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        q5i.a(7, objArr2);
        n = vr5.o(7, objArr2);
    }

    public ll7(se4 se4Var) {
        this.a = se4Var;
        r7g r7gVar = new r7g((byte) 10);
        this.b = r7gVar;
        this.c = new ol7(se4Var, r7gVar);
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
            a7i.f(z);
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
                log.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (exc == null) {
            return;
        }
        throw exc;
    }

    @Override
    public final void g(gj7 gj7Var) {
        a7i.e("Unsupported metadata", w4i.a(gj7Var));
        this.b.e(gj7Var);
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, e21 e21Var) {
        boolean z;
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        a7i.e("Track id is invalid", z);
        byteBuffer.getClass();
        int i2 = e21Var.b;
        if (byteBuffer.remaining() == i2) {
            z2 = true;
        }
        a7i.f(z2);
        d8f d8fVar = (d8f) arrayList.get(i);
        try {
            if (!this.e.contains(d8fVar)) {
                this.c.h(d8fVar, byteBuffer, e21Var);
                return;
            }
            throw null;
        } catch (IOException e) {
            throw new Exception("Failed to write sample for presentationTimeUs=" + e21Var.a + ", size=" + i2, e);
        }
    }

    @Override
    public final int k(qq4 qq4Var) {
        int i = this.f;
        this.f = i + 1;
        d8f d8fVar = new d8f(i, qq4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(d8fVar);
        Collections.sort(arrayList, new eh7((byte) 4));
        this.d.add(d8fVar);
        return i;
    }
}
