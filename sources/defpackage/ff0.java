package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class ff0 extends y1 {
    public static final zo4 H;
    public static final zo4 b;
    public static final zo4 c;
    public static final zo4 d;
    public static final zo4 e;
    public static final zo4 f;
    public static final zo4 h;
    public static final zo4 n;
    public static final zo4 r;
    public static final zo4 s;
    public static final zo4 w;
    public static final zo4 x;
    public static final zo4 y;
    public gf0 a;

    static {
        cg4 cg4Var = new cg4(ff0.class, "AvcConfigurationBox.java");
        cg4Var.e(cg4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        cg4Var.e(cg4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = cg4Var.e(cg4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = cg4Var.e(cg4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = cg4Var.e(cg4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = cg4Var.e(cg4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        cg4Var.e(cg4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = cg4Var.e(cg4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        cg4Var.e(cg4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = cg4Var.e(cg4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        cg4Var.e(cg4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = cg4Var.e(cg4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        cg4Var.e(cg4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        cg4Var.e(cg4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        cg4Var.e(cg4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        cg4Var.e(cg4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        cg4Var.e(cg4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = cg4Var.e(cg4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = cg4Var.e(cg4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        cg4Var.e(cg4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        cg4Var.e(cg4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        cg4Var.e(cg4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        H = cg4Var.e(cg4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        cg4Var.e(cg4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        cg4Var.e(cg4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        cg4Var.e(cg4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        cg4Var.e(cg4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = cg4Var.e(cg4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = cg4Var.e(cg4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = cg4Var.e(cg4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        ?? obj = new Object();
        obj.f = new ArrayList();
        obj.g = new ArrayList();
        obj.h = true;
        obj.i = 1;
        obj.j = 0;
        obj.k = 0;
        obj.l = new ArrayList();
        obj.m = 63;
        obj.n = 7;
        obj.o = 31;
        obj.p = 31;
        obj.q = 31;
        obj.a = ayg.i(byteBuffer);
        obj.b = ayg.a(byteBuffer.get());
        obj.c = ayg.a(byteBuffer.get());
        obj.d = ayg.a(byteBuffer.get());
        n78 n78Var = new n78(byteBuffer, (byte) 1);
        obj.m = n78Var.a(6);
        obj.e = n78Var.a(2);
        obj.n = n78Var.a(3);
        int a = n78Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[ayg.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = ayg.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[ayg.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            n78 n78Var2 = new n78(byteBuffer, (byte) 1);
            obj.o = n78Var2.a(6);
            obj.i = n78Var2.a(2);
            obj.p = n78Var2.a(5);
            obj.j = n78Var2.a(3);
            obj.q = n78Var2.a(5);
            obj.k = n78Var2.a(3);
            long a3 = ayg.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[ayg.f(byteBuffer)];
                byteBuffer.get(bArr3);
                obj.l.add(bArr3);
            }
        } else {
            obj.i = -1;
            obj.j = -1;
            obj.k = -1;
        }
        this.a = obj;
    }

    public final void d(int i) {
        xr1.q(cg4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        xr1.q(cg4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        xr1.q(cg4.c(y, this, this, byteBuffer));
        gf0 gf0Var = this.a;
        dyg.f(gf0Var.a, byteBuffer);
        byteBuffer.put((byte) (gf0Var.b & 255));
        byteBuffer.put((byte) (gf0Var.c & 255));
        byteBuffer.put((byte) (gf0Var.d & 255));
        n78 n78Var = new n78(byteBuffer, (byte) 2);
        n78Var.c(gf0Var.m, 6);
        n78Var.c(gf0Var.e, 2);
        n78Var.c(gf0Var.n, 3);
        n78Var.c(gf0Var.g.size(), 5);
        ArrayList arrayList = gf0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            dyg.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (gf0Var.g.size() & 255));
        ArrayList arrayList2 = gf0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            dyg.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (gf0Var.h) {
            int i4 = gf0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                n78 n78Var2 = new n78(byteBuffer, (byte) 2);
                n78Var2.c(gf0Var.o, 6);
                n78Var2.c(gf0Var.i, 2);
                n78Var2.c(gf0Var.p, 5);
                n78Var2.c(gf0Var.j, 3);
                n78Var2.c(gf0Var.q, 5);
                n78Var2.c(gf0Var.k, 3);
                ArrayList arrayList3 = gf0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    dyg.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        xr1.q(cg4.b(x, this, this));
        gf0 gf0Var = this.a;
        ArrayList arrayList = gf0Var.f;
        int size = arrayList.size();
        long j = 6;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            j = j + 2 + ((byte[]) obj).length;
        }
        long j2 = j + 1;
        ArrayList arrayList2 = gf0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (gf0Var.h && ((i = gf0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = gf0Var.l;
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                j3 = j3 + 2 + ((byte[]) obj3).length;
            }
            return j3;
        }
        return j2;
    }

    public final String toString() {
        t5f b2 = cg4.b(H, this, this);
        lt9.a().getClass();
        lt9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
