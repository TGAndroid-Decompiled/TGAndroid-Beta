package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class nd0 extends z1 {
    public static final tk3 E;
    public static final tk3 b;
    public static final tk3 c;
    public static final tk3 d;
    public static final tk3 e;
    public static final tk3 f;
    public static final tk3 h;
    public static final tk3 n;
    public static final tk3 r;
    public static final tk3 s;
    public static final tk3 w;
    public static final tk3 x;
    public static final tk3 y;
    public od0 a;

    static {
        x94 x94Var = new x94(nd0.class, "AvcConfigurationBox.java");
        x94Var.e(x94Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        x94Var.e(x94Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = x94Var.e(x94Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = x94Var.e(x94Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = x94Var.e(x94Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = x94Var.e(x94Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        x94Var.e(x94Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = x94Var.e(x94Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        x94Var.e(x94Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = x94Var.e(x94Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        x94Var.e(x94Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = x94Var.e(x94Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        x94Var.e(x94Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        x94Var.e(x94Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        x94Var.e(x94Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        x94Var.e(x94Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        x94Var.e(x94Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = x94Var.e(x94Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = x94Var.e(x94Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        x94Var.e(x94Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        x94Var.e(x94Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        x94Var.e(x94Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = x94Var.e(x94Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        x94Var.e(x94Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        x94Var.e(x94Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        x94Var.e(x94Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        x94Var.e(x94Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = x94Var.e(x94Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = x94Var.e(x94Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = x94Var.e(x94Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        obj.a = jte.i(byteBuffer);
        obj.b = jte.a(byteBuffer.get());
        obj.c = jte.a(byteBuffer.get());
        obj.d = jte.a(byteBuffer.get());
        nt7 nt7Var = new nt7(byteBuffer, (byte) 1);
        obj.m = nt7Var.a(6);
        obj.e = nt7Var.a(2);
        obj.n = nt7Var.a(3);
        int a = nt7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[jte.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = jte.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[jte.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            nt7 nt7Var2 = new nt7(byteBuffer, (byte) 1);
            obj.o = nt7Var2.a(6);
            obj.i = nt7Var2.a(2);
            obj.p = nt7Var2.a(5);
            obj.j = nt7Var2.a(3);
            obj.q = nt7Var2.a(5);
            obj.k = nt7Var2.a(3);
            long a3 = jte.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[jte.f(byteBuffer)];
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
        bq1.r(x94.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        bq1.r(x94.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        bq1.r(x94.c(y, this, this, byteBuffer));
        od0 od0Var = this.a;
        mte.f(od0Var.a, byteBuffer);
        byteBuffer.put((byte) (od0Var.b & 255));
        byteBuffer.put((byte) (od0Var.c & 255));
        byteBuffer.put((byte) (od0Var.d & 255));
        nt7 nt7Var = new nt7(byteBuffer, (byte) 2);
        nt7Var.c(od0Var.m, 6);
        nt7Var.c(od0Var.e, 2);
        nt7Var.c(od0Var.n, 3);
        nt7Var.c(od0Var.g.size(), 5);
        ArrayList arrayList = od0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            mte.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (od0Var.g.size() & 255));
        ArrayList arrayList2 = od0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            mte.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (od0Var.h) {
            int i4 = od0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                nt7 nt7Var2 = new nt7(byteBuffer, (byte) 2);
                nt7Var2.c(od0Var.o, 6);
                nt7Var2.c(od0Var.i, 2);
                nt7Var2.c(od0Var.p, 5);
                nt7Var2.c(od0Var.j, 3);
                nt7Var2.c(od0Var.q, 5);
                nt7Var2.c(od0Var.k, 3);
                ArrayList arrayList3 = od0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    mte.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        bq1.r(x94.b(x, this, this));
        od0 od0Var = this.a;
        ArrayList arrayList = od0Var.f;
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
        ArrayList arrayList2 = od0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (od0Var.h && ((i = od0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = od0Var.l;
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
        t1d b2 = x94.b(E, this, this);
        te9.a().getClass();
        te9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
