package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class qd0 extends z1 {
    public static final xu4 E;
    public static final xu4 b;
    public static final xu4 c;
    public static final xu4 d;
    public static final xu4 e;
    public static final xu4 f;
    public static final xu4 h;
    public static final xu4 n;
    public static final xu4 r;
    public static final xu4 s;
    public static final xu4 w;
    public static final xu4 x;
    public static final xu4 y;
    public rd0 a;

    static {
        ya4 ya4Var = new ya4(qd0.class, "AvcConfigurationBox.java");
        ya4Var.e(ya4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ya4Var.e(ya4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = ya4Var.e(ya4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = ya4Var.e(ya4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = ya4Var.e(ya4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = ya4Var.e(ya4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        ya4Var.e(ya4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = ya4Var.e(ya4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        ya4Var.e(ya4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = ya4Var.e(ya4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        ya4Var.e(ya4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = ya4Var.e(ya4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        ya4Var.e(ya4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ya4Var.e(ya4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ya4Var.e(ya4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        ya4Var.e(ya4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        ya4Var.e(ya4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = ya4Var.e(ya4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = ya4Var.e(ya4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        ya4Var.e(ya4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ya4Var.e(ya4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ya4Var.e(ya4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = ya4Var.e(ya4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        ya4Var.e(ya4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ya4Var.e(ya4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ya4Var.e(ya4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ya4Var.e(ya4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = ya4Var.e(ya4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = ya4Var.e(ya4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = ya4Var.e(ya4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        obj.a = pye.i(byteBuffer);
        obj.b = pye.a(byteBuffer.get());
        obj.c = pye.a(byteBuffer.get());
        obj.d = pye.a(byteBuffer.get());
        wx7 wx7Var = new wx7(byteBuffer, (byte) 1);
        obj.m = wx7Var.a(6);
        obj.e = wx7Var.a(2);
        obj.n = wx7Var.a(3);
        int a = wx7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[pye.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = pye.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[pye.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            wx7 wx7Var2 = new wx7(byteBuffer, (byte) 1);
            obj.o = wx7Var2.a(6);
            obj.i = wx7Var2.a(2);
            obj.p = wx7Var2.a(5);
            obj.j = wx7Var2.a(3);
            obj.q = wx7Var2.a(5);
            obj.k = wx7Var2.a(3);
            long a3 = pye.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[pye.f(byteBuffer)];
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
        iq1.s(ya4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        iq1.s(ya4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        iq1.s(ya4.c(y, this, this, byteBuffer));
        rd0 rd0Var = this.a;
        rye.f(rd0Var.a, byteBuffer);
        byteBuffer.put((byte) (rd0Var.b & 255));
        byteBuffer.put((byte) (rd0Var.c & 255));
        byteBuffer.put((byte) (rd0Var.d & 255));
        wx7 wx7Var = new wx7(byteBuffer, (byte) 2);
        wx7Var.c(rd0Var.m, 6);
        wx7Var.c(rd0Var.e, 2);
        wx7Var.c(rd0Var.n, 3);
        wx7Var.c(rd0Var.g.size(), 5);
        ArrayList arrayList = rd0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            rye.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (rd0Var.g.size() & 255));
        ArrayList arrayList2 = rd0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            rye.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (rd0Var.h) {
            int i4 = rd0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                wx7 wx7Var2 = new wx7(byteBuffer, (byte) 2);
                wx7Var2.c(rd0Var.o, 6);
                wx7Var2.c(rd0Var.i, 2);
                wx7Var2.c(rd0Var.p, 5);
                wx7Var2.c(rd0Var.j, 3);
                wx7Var2.c(rd0Var.q, 5);
                wx7Var2.c(rd0Var.k, 3);
                ArrayList arrayList3 = rd0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    rye.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        iq1.s(ya4.b(x, this, this));
        rd0 rd0Var = this.a;
        ArrayList arrayList = rd0Var.f;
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
        ArrayList arrayList2 = rd0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (rd0Var.h && ((i = rd0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = rd0Var.l;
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
        z6d b2 = ya4.b(E, this, this);
        bj9.a().getClass();
        bj9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
