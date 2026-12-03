package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class kd0 extends z1 {
    public static final fj4 E;
    public static final fj4 b;
    public static final fj4 c;
    public static final fj4 d;
    public static final fj4 e;
    public static final fj4 f;
    public static final fj4 h;
    public static final fj4 n;
    public static final fj4 r;
    public static final fj4 s;
    public static final fj4 w;
    public static final fj4 x;
    public static final fj4 y;
    public ld0 a;

    static {
        ua4 ua4Var = new ua4(kd0.class, "AvcConfigurationBox.java");
        ua4Var.e(ua4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ua4Var.e(ua4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = ua4Var.e(ua4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = ua4Var.e(ua4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = ua4Var.e(ua4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = ua4Var.e(ua4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        ua4Var.e(ua4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = ua4Var.e(ua4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        ua4Var.e(ua4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = ua4Var.e(ua4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        ua4Var.e(ua4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = ua4Var.e(ua4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        ua4Var.e(ua4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ua4Var.e(ua4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ua4Var.e(ua4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        ua4Var.e(ua4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        ua4Var.e(ua4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = ua4Var.e(ua4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = ua4Var.e(ua4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        ua4Var.e(ua4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ua4Var.e(ua4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ua4Var.e(ua4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = ua4Var.e(ua4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        ua4Var.e(ua4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ua4Var.e(ua4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ua4Var.e(ua4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ua4Var.e(ua4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = ua4Var.e(ua4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = ua4Var.e(ua4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = ua4Var.e(ua4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        obj.a = uwe.i(byteBuffer);
        obj.b = uwe.a(byteBuffer.get());
        obj.c = uwe.a(byteBuffer.get());
        obj.d = uwe.a(byteBuffer.get());
        fw7 fw7Var = new fw7(byteBuffer, (byte) 1);
        obj.m = fw7Var.a(6);
        obj.e = fw7Var.a(2);
        obj.n = fw7Var.a(3);
        int a = fw7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[uwe.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = uwe.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[uwe.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            fw7 fw7Var2 = new fw7(byteBuffer, (byte) 1);
            obj.o = fw7Var2.a(6);
            obj.i = fw7Var2.a(2);
            obj.p = fw7Var2.a(5);
            obj.j = fw7Var2.a(3);
            obj.q = fw7Var2.a(5);
            obj.k = fw7Var2.a(3);
            long a3 = uwe.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[uwe.f(byteBuffer)];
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
        cq1.r(ua4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        cq1.r(ua4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        cq1.r(ua4.c(y, this, this, byteBuffer));
        ld0 ld0Var = this.a;
        wwe.f(ld0Var.a, byteBuffer);
        byteBuffer.put((byte) (ld0Var.b & 255));
        byteBuffer.put((byte) (ld0Var.c & 255));
        byteBuffer.put((byte) (ld0Var.d & 255));
        fw7 fw7Var = new fw7(byteBuffer, (byte) 2);
        fw7Var.c(ld0Var.m, 6);
        fw7Var.c(ld0Var.e, 2);
        fw7Var.c(ld0Var.n, 3);
        fw7Var.c(ld0Var.g.size(), 5);
        ArrayList arrayList = ld0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            wwe.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (ld0Var.g.size() & 255));
        ArrayList arrayList2 = ld0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            wwe.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (ld0Var.h) {
            int i4 = ld0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                fw7 fw7Var2 = new fw7(byteBuffer, (byte) 2);
                fw7Var2.c(ld0Var.o, 6);
                fw7Var2.c(ld0Var.i, 2);
                fw7Var2.c(ld0Var.p, 5);
                fw7Var2.c(ld0Var.j, 3);
                fw7Var2.c(ld0Var.q, 5);
                fw7Var2.c(ld0Var.k, 3);
                ArrayList arrayList3 = ld0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    wwe.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        cq1.r(ua4.b(x, this, this));
        ld0 ld0Var = this.a;
        ArrayList arrayList = ld0Var.f;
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
        ArrayList arrayList2 = ld0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (ld0Var.h && ((i = ld0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = ld0Var.l;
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
        c5d b2 = ua4.b(E, this, this);
        jh9.a().getClass();
        jh9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
