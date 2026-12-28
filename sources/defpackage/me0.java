package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class me0 extends y1 {
    public static final ae3 H;
    public static final ae3 b;
    public static final ae3 c;
    public static final ae3 d;
    public static final ae3 e;
    public static final ae3 f;
    public static final ae3 h;
    public static final ae3 n;
    public static final ae3 r;
    public static final ae3 s;
    public static final ae3 w;
    public static final ae3 x;
    public static final ae3 y;
    public ne0 a;

    static {
        mc4 mc4Var = new mc4(me0.class, "AvcConfigurationBox.java");
        mc4Var.e(mc4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        mc4Var.e(mc4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = mc4Var.e(mc4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = mc4Var.e(mc4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = mc4Var.e(mc4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = mc4Var.e(mc4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        mc4Var.e(mc4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = mc4Var.e(mc4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        mc4Var.e(mc4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = mc4Var.e(mc4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        mc4Var.e(mc4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = mc4Var.e(mc4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        mc4Var.e(mc4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        mc4Var.e(mc4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        mc4Var.e(mc4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        mc4Var.e(mc4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        mc4Var.e(mc4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = mc4Var.e(mc4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = mc4Var.e(mc4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        mc4Var.e(mc4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        mc4Var.e(mc4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        mc4Var.e(mc4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        H = mc4Var.e(mc4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        mc4Var.e(mc4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        mc4Var.e(mc4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        mc4Var.e(mc4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        mc4Var.e(mc4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = mc4Var.e(mc4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = mc4Var.e(mc4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = mc4Var.e(mc4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        obj.a = lph.i(byteBuffer);
        obj.b = lph.a(byteBuffer.get());
        obj.c = lph.a(byteBuffer.get());
        obj.d = lph.a(byteBuffer.get());
        xz7 xz7Var = new xz7(byteBuffer, (byte) 1);
        obj.m = xz7Var.a(6);
        obj.e = xz7Var.a(2);
        obj.n = xz7Var.a(3);
        int a = xz7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[lph.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = lph.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[lph.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            xz7 xz7Var2 = new xz7(byteBuffer, (byte) 1);
            obj.o = xz7Var2.a(6);
            obj.i = xz7Var2.a(2);
            obj.p = xz7Var2.a(5);
            obj.j = xz7Var2.a(3);
            obj.q = xz7Var2.a(5);
            obj.k = xz7Var2.a(3);
            long a3 = lph.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[lph.f(byteBuffer)];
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
        mq1.q(mc4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        mq1.q(mc4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        mq1.q(mc4.c(y, this, this, byteBuffer));
        ne0 ne0Var = this.a;
        mph.f(ne0Var.a, byteBuffer);
        byteBuffer.put((byte) (ne0Var.b & 255));
        byteBuffer.put((byte) (ne0Var.c & 255));
        byteBuffer.put((byte) (ne0Var.d & 255));
        xz7 xz7Var = new xz7(byteBuffer, (byte) 2);
        xz7Var.c(ne0Var.m, 6);
        xz7Var.c(ne0Var.e, 2);
        xz7Var.c(ne0Var.n, 3);
        xz7Var.c(ne0Var.g.size(), 5);
        ArrayList arrayList = ne0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            mph.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (ne0Var.g.size() & 255));
        ArrayList arrayList2 = ne0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            mph.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (ne0Var.h) {
            int i4 = ne0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                xz7 xz7Var2 = new xz7(byteBuffer, (byte) 2);
                xz7Var2.c(ne0Var.o, 6);
                xz7Var2.c(ne0Var.i, 2);
                xz7Var2.c(ne0Var.p, 5);
                xz7Var2.c(ne0Var.j, 3);
                xz7Var2.c(ne0Var.q, 5);
                xz7Var2.c(ne0Var.k, 3);
                ArrayList arrayList3 = ne0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    mph.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        mq1.q(mc4.b(x, this, this));
        ne0 ne0Var = this.a;
        ArrayList arrayList = ne0Var.f;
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
        ArrayList arrayList2 = ne0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (ne0Var.h && ((i = ne0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = ne0Var.l;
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
        fha b2 = mc4.b(H, this, this);
        hk9.a().getClass();
        hk9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
