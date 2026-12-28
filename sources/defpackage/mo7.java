package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
public final class mo7 implements pq7 {
    public static final oh9 h;
    public static final oh9 n;
    public final vg4 a;
    public final ewf b;
    public final po7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        xr4 xr4Var = dv5.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        oth.a(8, objArr);
        h = dv5.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        oth.a(7, objArr2);
        n = dv5.o(7, objArr2);
    }

    public mo7(vg4 vg4Var) {
        this.a = vg4Var;
        ewf ewfVar = new ewf((byte) 10);
        this.b = ewfVar;
        this.c = new po7(vg4Var, ewfVar);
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
            evh.f(z);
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
                cdg.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (exc == null) {
            return;
        }
        throw exc;
    }

    @Override
    public final void g(hm7 hm7Var) {
        evh.e("Unsupported metadata", ysh.a(hm7Var));
        this.b.d(hm7Var);
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, p21 p21Var) {
        boolean z;
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        evh.e("Track id is invalid", z);
        byteBuffer.getClass();
        int i2 = p21Var.b;
        if (byteBuffer.remaining() == i2) {
            z2 = true;
        }
        evh.f(z2);
        rwe rweVar = (rwe) arrayList.get(i);
        try {
            if (!this.e.contains(rweVar)) {
                this.c.h(rweVar, byteBuffer, p21Var);
                return;
            }
            throw null;
        } catch (IOException e) {
            throw new Exception("Failed to write sample for presentationTimeUs=" + p21Var.a + ", size=" + i2, e);
        }
    }

    @Override
    public final int k(dt4 dt4Var) {
        int i = this.f;
        this.f = i + 1;
        rwe rweVar = new rwe(i, dt4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(rweVar);
        Collections.sort(arrayList, new yk7((byte) 1));
        this.d.add(rweVar);
        return i;
    }
}
