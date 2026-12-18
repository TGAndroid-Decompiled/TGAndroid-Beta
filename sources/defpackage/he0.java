package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class he0 extends y1 {
    public static final br4 H;
    public static final br4 b;
    public static final br4 c;
    public static final br4 d;
    public static final br4 e;
    public static final br4 f;
    public static final br4 h;
    public static final br4 n;
    public static final br4 r;
    public static final br4 s;
    public static final br4 w;
    public static final br4 x;
    public static final br4 y;
    public ie0 a;

    static {
        ff4 ff4Var = new ff4(he0.class, "AvcConfigurationBox.java");
        ff4Var.e(ff4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ff4Var.e(ff4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = ff4Var.e(ff4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = ff4Var.e(ff4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = ff4Var.e(ff4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = ff4Var.e(ff4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        ff4Var.e(ff4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = ff4Var.e(ff4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        ff4Var.e(ff4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = ff4Var.e(ff4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        ff4Var.e(ff4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = ff4Var.e(ff4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        ff4Var.e(ff4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ff4Var.e(ff4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ff4Var.e(ff4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        ff4Var.e(ff4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        ff4Var.e(ff4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = ff4Var.e(ff4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = ff4Var.e(ff4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        ff4Var.e(ff4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ff4Var.e(ff4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        ff4Var.e(ff4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        H = ff4Var.e(ff4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        ff4Var.e(ff4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ff4Var.e(ff4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        ff4Var.e(ff4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        ff4Var.e(ff4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = ff4Var.e(ff4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = ff4Var.e(ff4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = ff4Var.e(ff4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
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
        obj.a = dcf.i(byteBuffer);
        obj.b = dcf.a(byteBuffer.get());
        obj.c = dcf.a(byteBuffer.get());
        obj.d = dcf.a(byteBuffer.get());
        d68 d68Var = new d68(byteBuffer, (byte) 1);
        obj.m = d68Var.a(6);
        obj.e = d68Var.a(2);
        obj.n = d68Var.a(3);
        int a = d68Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[dcf.f(byteBuffer)];
            byteBuffer.get(bArr);
            obj.f.add(bArr);
        }
        long a2 = dcf.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[dcf.f(byteBuffer)];
            byteBuffer.get(bArr2);
            obj.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            obj.h = false;
        }
        if (obj.h && ((i = obj.b) == 100 || i == 110 || i == 122 || i == 144)) {
            d68 d68Var2 = new d68(byteBuffer, (byte) 1);
            obj.o = d68Var2.a(6);
            obj.i = d68Var2.a(2);
            obj.p = d68Var2.a(5);
            obj.j = d68Var2.a(3);
            obj.q = d68Var2.a(5);
            obj.k = d68Var2.a(3);
            long a3 = dcf.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[dcf.f(byteBuffer)];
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
        fr1.q(ff4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        fr1.q(ff4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override
    public final void getContent(ByteBuffer byteBuffer) {
        fr1.q(ff4.c(y, this, this, byteBuffer));
        ie0 ie0Var = this.a;
        hcf.f(ie0Var.a, byteBuffer);
        byteBuffer.put((byte) (ie0Var.b & 255));
        byteBuffer.put((byte) (ie0Var.c & 255));
        byteBuffer.put((byte) (ie0Var.d & 255));
        d68 d68Var = new d68(byteBuffer, (byte) 2);
        d68Var.c(ie0Var.m, 6);
        d68Var.c(ie0Var.e, 2);
        d68Var.c(ie0Var.n, 3);
        d68Var.c(ie0Var.g.size(), 5);
        ArrayList arrayList = ie0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            hcf.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (ie0Var.g.size() & 255));
        ArrayList arrayList2 = ie0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            hcf.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (ie0Var.h) {
            int i4 = ie0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                d68 d68Var2 = new d68(byteBuffer, (byte) 2);
                d68Var2.c(ie0Var.o, 6);
                d68Var2.c(ie0Var.i, 2);
                d68Var2.c(ie0Var.p, 5);
                d68Var2.c(ie0Var.j, 3);
                d68Var2.c(ie0Var.q, 5);
                d68Var2.c(ie0Var.k, 3);
                ArrayList arrayList3 = ie0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    hcf.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override
    public final long getContentSize() {
        int i;
        fr1.q(ff4.b(x, this, this));
        ie0 ie0Var = this.a;
        ArrayList arrayList = ie0Var.f;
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
        ArrayList arrayList2 = ie0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (ie0Var.h && ((i = ie0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            long j3 = j2 + 4;
            ArrayList arrayList3 = ie0Var.l;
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
        zpa b2 = ff4.b(H, this, this);
        as9.a().getClass();
        as9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
