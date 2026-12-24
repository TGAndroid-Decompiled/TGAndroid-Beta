package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class hf0 extends y1 {
    public static final up4 H;
    public static final up4 b;
    public static final up4 c;
    public static final up4 d;
    public static final up4 e;
    public static final up4 f;
    public static final up4 h;
    public static final up4 n;
    public static final up4 r;
    public static final up4 s;
    public static final up4 w;
    public static final up4 x;
    public static final up4 y;
    public if0 a;

    static {
        jg4 jg4Var = new jg4(hf0.class, "AvcConfigurationBox.java");
        jg4Var.e(jg4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        jg4Var.e(jg4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = jg4Var.e(jg4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = jg4Var.e(jg4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = jg4Var.e(jg4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = jg4Var.e(jg4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        jg4Var.e(jg4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = jg4Var.e(jg4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        jg4Var.e(jg4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = jg4Var.e(jg4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        jg4Var.e(jg4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = jg4Var.e(jg4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        jg4Var.e(jg4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        jg4Var.e(jg4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        jg4Var.e(jg4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        jg4Var.e(jg4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        jg4Var.e(jg4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = jg4Var.e(jg4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = jg4Var.e(jg4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        jg4Var.e(jg4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        jg4Var.e(jg4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        jg4Var.e(jg4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        H = jg4Var.e(jg4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        jg4Var.e(jg4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        jg4Var.e(jg4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        jg4Var.e(jg4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        jg4Var.e(jg4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = jg4Var.e(jg4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = jg4Var.e(jg4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = jg4Var.e(jg4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        obj.a = qef.i(byteBuffer);
        obj.b = qef.a(byteBuffer.get());
        obj.c = qef.a(byteBuffer.get());
        obj.d = qef.a(byteBuffer.get());
        s78 s78Var = new s78(byteBuffer, (byte) 1);
        obj.m = s78Var.a(6);
        obj.e = s78Var.a(2);
        obj.n = s78Var.a(3);
        int a = s78Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[qef.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = qef.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[qef.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            s78 s78Var2 = new s78(byteBuffer, (byte) 1);
            obj.o = s78Var2.a(6);
            obj.i = s78Var2.a(2);
            obj.p = s78Var2.a(5);
            obj.j = s78Var2.a(3);
            obj.q = s78Var2.a(5);
            obj.k = s78Var2.a(3);
            long a3 = qef.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[qef.f(byteBuffer)];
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
        ds1.q(jg4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        ds1.q(jg4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        ds1.q(jg4.c(y, this, this, byteBuffer));
        if0 if0Var = this.a;
        uef.f(if0Var.a, byteBuffer);
        byteBuffer.put((byte) (if0Var.b & 255));
        byteBuffer.put((byte) (if0Var.c & 255));
        byteBuffer.put((byte) (if0Var.d & 255));
        s78 s78Var = new s78(byteBuffer, (byte) 2);
        s78Var.c(if0Var.m, 6);
        s78Var.c(if0Var.e, 2);
        s78Var.c(if0Var.n, 3);
        s78Var.c(if0Var.g.size(), 5);
        ArrayList arrayList = if0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            uef.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (if0Var.g.size() & 255));
        ArrayList arrayList2 = if0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            uef.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (if0Var.h) {
            int i4 = if0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                s78 s78Var2 = new s78(byteBuffer, (byte) 2);
                s78Var2.c(if0Var.o, 6);
                s78Var2.c(if0Var.i, 2);
                s78Var2.c(if0Var.p, 5);
                s78Var2.c(if0Var.j, 3);
                s78Var2.c(if0Var.q, 5);
                s78Var2.c(if0Var.k, 3);
                ArrayList arrayList3 = if0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    uef.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        ds1.q(jg4.b(x, this, this));
        if0 if0Var = this.a;
        ArrayList arrayList = if0Var.f;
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
        ArrayList arrayList2 = if0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (if0Var.h && ((i = if0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = if0Var.l;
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
        qra b2 = jg4.b(H, this, this);
        st9.a().getClass();
        st9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
