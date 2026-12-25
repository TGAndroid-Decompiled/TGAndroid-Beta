package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
public final class fv7 implements jx7 {
    public static final zp9 h;
    public static final zp9 n;
    public final tk4 a;
    public final fld b;
    public final jv7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        zv4 zv4Var = x06.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        fif.a(8, objArr);
        h = x06.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        fif.a(7, objArr2);
        n = x06.o(7, objArr2);
    }

    public fv7(tk4 tk4Var) {
        this.a = tk4Var;
        fld fldVar = new fld((byte) 9);
        this.b = fldVar;
        this.c = new jv7(tk4Var, fldVar);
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
            tjf.f(z);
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
                b2e.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (exc == null) {
            return;
        }
        throw exc;
    }

    @Override
    public final void g(at7 at7Var) {
        tjf.e("Unsupported metadata", qhf.a(at7Var));
        this.b.b(at7Var);
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, v31 v31Var) {
        boolean z;
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        tjf.e("Track id is invalid", z);
        byteBuffer.getClass();
        int i2 = v31Var.b;
        if (byteBuffer.remaining() == i2) {
            z2 = true;
        }
        tjf.f(z2);
        clc clcVar = (clc) arrayList.get(i);
        try {
            if (!this.e.contains(clcVar)) {
                this.c.h(clcVar, byteBuffer, v31Var);
                return;
            }
            throw null;
        } catch (IOException e) {
            throw new Exception("Failed to write sample for presentationTimeUs=" + v31Var.a + ", size=" + i2, e);
        }
    }

    @Override
    public final int k(gx4 gx4Var) {
        int i = this.f;
        this.f = i + 1;
        clc clcVar = new clc(i, gx4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(clcVar);
        Collections.sort(arrayList, new iv7((byte) 0));
        this.d.add(clcVar);
        return i;
    }
}
