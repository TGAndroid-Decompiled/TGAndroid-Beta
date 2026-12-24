package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_videomessage;
public final class n0d {
    public byte[] A;
    public c27 B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public ArrayList H;
    public s17 I;
    public boolean J;
    public boolean K;
    public asb L;
    public rp2 M;
    public ArrayList N;
    public boolean O;
    public boolean P;
    public Integer Q;
    public Integer R;
    public int S;
    public boolean T;
    public boolean V;
    public volatile boolean W;
    public boolean X;
    public long a;
    public boolean a0;
    public long b;
    public float d;
    public float e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public String o;
    public long p;
    public long q;
    public long r;
    public boolean s;
    public TL_videomessage.TL_videoMessageDisplayMetadata t;
    public boolean u;
    public long w;
    public TLRPC.InputFile x;
    public TLRPC.InputEncryptedFile y;
    public byte[] z;
    public long c = -1;
    public int n = 24;
    public float v = 1.0f;
    public long U = Long.MIN_VALUE;
    public volatile boolean Y = false;
    public boolean Z = true;
    public final ArrayList b0 = new ArrayList();

    public final String a() {
        int i;
        byte[] bArr;
        String f;
        Object obj;
        ArrayList arrayList;
        if (this.c == -1 && this.B == null && this.C == null && this.D == null && (((arrayList = this.H) == null || arrayList.isEmpty()) && this.I == null)) {
            f = "";
        } else {
            if (this.B != null) {
                i = 170;
            } else {
                i = 10;
            }
            String str = this.C;
            byte[] bArr2 = null;
            if (str != null) {
                bArr = str.getBytes();
                i += bArr.length;
            } else {
                bArr = null;
            }
            String str2 = this.D;
            if (str2 != null) {
                bArr2 = str2.getBytes();
                i += bArr2.length;
            }
            SerializedData serializedData = new SerializedData(i);
            serializedData.writeInt32(11);
            serializedData.writeInt64(this.c);
            serializedData.writeInt32(this.j);
            if (this.B != null) {
                serializedData.writeByte(1);
                serializedData.writeFloat(this.B.a);
                serializedData.writeFloat(this.B.b);
                serializedData.writeFloat(this.B.c);
                serializedData.writeFloat(this.B.d);
                serializedData.writeFloat(this.B.e);
                serializedData.writeFloat(this.B.f);
                serializedData.writeFloat(this.B.g);
                serializedData.writeInt32(this.B.h);
                serializedData.writeInt32(this.B.i);
                serializedData.writeFloat(this.B.j);
                serializedData.writeFloat(this.B.k);
                serializedData.writeFloat(this.B.l);
                serializedData.writeFloat(this.B.m);
                serializedData.writeInt32(this.B.n);
                serializedData.writeFloat(this.B.o);
                serializedData.writeFloat(this.B.q);
                PointF pointF = this.B.r;
                if (pointF != null) {
                    serializedData.writeFloat(pointF.x);
                    serializedData.writeFloat(this.B.r.y);
                } else {
                    serializedData.writeFloat(0.0f);
                    serializedData.writeFloat(0.0f);
                }
                serializedData.writeFloat(this.B.s);
                serializedData.writeFloat(this.B.t);
                for (int i2 = 0; i2 < 4; i2++) {
                    if (i2 == 0) {
                        obj = this.B.p.b;
                    } else {
                        c27 c27Var = this.B;
                        if (i2 == 1) {
                            obj = c27Var.p.c;
                        } else if (i2 == 2) {
                            obj = c27Var.p.d;
                        } else {
                            obj = c27Var.p.e;
                        }
                    }
                    tp8 tp8Var = (tp8) obj;
                    serializedData.writeFloat(tp8Var.a);
                    serializedData.writeFloat(tp8Var.b);
                    serializedData.writeFloat(tp8Var.c);
                    serializedData.writeFloat(tp8Var.d);
                    serializedData.writeFloat(tp8Var.e);
                }
            } else {
                serializedData.writeByte(0);
            }
            if (bArr != null) {
                serializedData.writeByte(1);
                serializedData.writeByteArray(bArr);
            } else {
                serializedData.writeByte(0);
            }
            ArrayList arrayList2 = this.H;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                serializedData.writeByte(1);
                serializedData.writeInt32(this.H.size());
                int size = this.H.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((l0d) this.H.get(i3)).b(serializedData, false);
                }
                serializedData.writeByte(this.J ? 1 : 0);
            } else {
                serializedData.writeByte(0);
            }
            if (this.I != null) {
                serializedData.writeByte(1);
                serializedData.writeFloat(this.I.a);
                serializedData.writeFloat(this.I.b);
                serializedData.writeFloat(this.I.e);
                serializedData.writeFloat(this.I.f);
                serializedData.writeFloat(this.I.c);
                serializedData.writeFloat(this.I.d);
                serializedData.writeInt32(this.I.i);
                serializedData.writeInt32(this.I.j);
                serializedData.writeInt32(this.I.k);
                serializedData.writeBool(this.I.l);
            } else {
                serializedData.writeByte(0);
            }
            serializedData.writeInt32(0);
            serializedData.writeBool(this.K);
            serializedData.writeBool(this.a0);
            if (bArr2 != null) {
                serializedData.writeByte(1);
                serializedData.writeByteArray(bArr2);
            } else {
                serializedData.writeByte(0);
            }
            serializedData.writeFloat(this.v);
            serializedData.writeBool(this.O);
            rp2 rp2Var = this.M;
            if (rp2Var != null && this.N != null && rp2Var.e.size() > 1 && !this.N.isEmpty()) {
                serializedData.writeInt32(-559038737);
                serializedData.writeString(this.M.a);
                for (int i4 = 0; i4 < this.N.size(); i4++) {
                    ((m0d) this.N.get(i4)).serializeToStream(serializedData);
                }
            } else {
                serializedData.writeInt32(1450380236);
            }
            f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
        }
        Locale locale = Locale.US;
        long j = this.a;
        long j2 = this.b;
        int i5 = this.g;
        int i6 = this.h;
        int i7 = this.i;
        int i8 = this.m;
        int i9 = this.k;
        int i10 = this.l;
        long j3 = this.w;
        int i11 = this.n;
        long j4 = this.p;
        String str3 = this.o;
        StringBuilder o = j19.o(j, "-1_", "_");
        o.append(j2);
        o.append("_");
        o.append(i5);
        o.append("_");
        o.append(i6);
        o.append("_");
        o.append(i7);
        o.append("_");
        o.append(i8);
        o.append("_");
        o.append(i9);
        o.append("_");
        o.append(i10);
        o.append("_");
        o.append(j3);
        o.append("_");
        o.append(i11);
        o.append("_");
        o.append(j4);
        o.append("_-");
        return yz6.o(f, "_", str3, o);
    }

    public final boolean b() {
        boolean z = this.K;
        ArrayList arrayList = this.b0;
        if (z) {
            if (this.a0 && arrayList.isEmpty() && this.H == null && this.C == null && this.D == null && this.B == null) {
                s17 s17Var = this.I;
                if ((s17Var == null || s17Var.b()) && this.a <= 0) {
                    long j = this.b;
                    if ((j == -1 || j == this.r) && this.i == this.l && this.h == this.k) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        } else if (arrayList.isEmpty() && this.H == null && this.C == null && this.D == null && this.B == null && this.I == null && this.s && this.a <= 0) {
            long j2 = this.b;
            if (j2 == -1 || j2 == this.r) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }
}
