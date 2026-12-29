package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
public final class rp7 implements ur7 {
    public static final gj9 h;
    public static final gj9 n;
    public final wg4 a;
    public final zzf b;
    public final up7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        yr4 yr4Var = fv5.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        fxh.a(8, objArr);
        h = fv5.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        fxh.a(7, objArr2);
        n = fv5.o(7, objArr2);
    }

    public rp7(wg4 wg4Var) {
        this.a = wg4Var;
        zzf zzfVar = new zzf((byte) 10);
        this.b = zzfVar;
        this.c = new up7(wg4Var, zzfVar);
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
            wyh.f(z);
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
                tgg.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (exc == null) {
            return;
        }
        throw exc;
    }

    @Override
    public final void g(mn7 mn7Var) {
        wyh.e("Unsupported metadata", rwh.a(mn7Var));
        this.b.d(mn7Var);
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, q21 q21Var) {
        boolean z;
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        wyh.e("Track id is invalid", z);
        byteBuffer.getClass();
        int i2 = q21Var.b;
        if (byteBuffer.remaining() == i2) {
            z2 = true;
        }
        wyh.f(z2);
        vze vzeVar = (vze) arrayList.get(i);
        try {
            if (!this.e.contains(vzeVar)) {
                this.c.h(vzeVar, byteBuffer, q21Var);
                return;
            }
            throw null;
        } catch (IOException e) {
            throw new Exception("Failed to write sample for presentationTimeUs=" + q21Var.a + ", size=" + i2, e);
        }
    }

    @Override
    public final int k(et4 et4Var) {
        int i = this.f;
        this.f = i + 1;
        vze vzeVar = new vze(i, et4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(vzeVar);
        Collections.sort(arrayList, new il7((byte) 4));
        this.d.add(vzeVar);
        return i;
    }
}
