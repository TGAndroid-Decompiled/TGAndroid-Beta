package defpackage;

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class hs3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final ur6 E;
    public final int F;
    public boolean G;
    public int H;
    public long I;
    public long J;
    public long K;
    public long L;
    public final boolean M;
    public final TLRPC.TL_error N;
    public final String O;
    public final TLRPC.InputDocument P;
    public final String Q;
    public final String R;
    public final long S;
    public final long T;
    public final float U;
    public final float V;
    public final float W;
    public final String X;
    public final String Y;
    public final long Z;
    public long a;
    public final long a0;
    public final long b;
    public final float b0;
    public final String c;
    public final float c0;
    public final String d;
    public final float d0;
    public final boolean e;
    public final float e0;
    public final String f;
    public final TLRPC.InputPeer f0;
    public final boolean g;
    public final long g0;
    public final boolean h;
    public final String h0;
    public final long i;
    public final TLRPC.InputMedia i0;
    public final long j;
    public final dm2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final kr6 o;
    public final int p;
    public final int q;
    public final long r;
    public final float[] s;
    public final int t;
    public final int u;
    public final String v;
    public final ArrayList w;
    public final ArrayList x;
    public final String y;
    public final String z;

    public hs3(NativeByteBuffer nativeByteBuffer) {
        int readInt32;
        this.s = new float[9];
        this.x = new ArrayList();
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        if (nativeByteBuffer.readInt32(true) == -1318387531) {
            this.b = nativeByteBuffer.readInt64(true);
            String readString = nativeByteBuffer.readString(true);
            this.c = readString;
            if (readString != null && readString.length() == 0) {
                this.c = null;
            }
            this.e = nativeByteBuffer.readBool(true);
            String readString2 = nativeByteBuffer.readString(true);
            this.f = readString2;
            if (readString2 != null && readString2.length() == 0) {
                this.f = null;
            }
            this.g = nativeByteBuffer.readBool(true);
            this.h = nativeByteBuffer.readBool(true);
            this.i = nativeByteBuffer.readInt64(true);
            this.j = nativeByteBuffer.readInt64(true);
            this.k = nativeByteBuffer.readInt32(true);
            this.l = nativeByteBuffer.readInt32(true);
            this.m = nativeByteBuffer.readInt32(true);
            this.n = nativeByteBuffer.readInt32(true);
            this.p = nativeByteBuffer.readInt32(true);
            this.q = nativeByteBuffer.readInt32(true);
            this.r = nativeByteBuffer.readInt64(true);
            int i = 0;
            while (true) {
                float[] fArr = this.s;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = nativeByteBuffer.readFloat(true);
                i++;
            }
            this.t = nativeByteBuffer.readInt32(true);
            this.u = nativeByteBuffer.readInt32(true);
            String readString3 = nativeByteBuffer.readString(true);
            this.v = readString3;
            if (readString3 != null && readString3.length() == 0) {
                this.v = null;
            }
            if (nativeByteBuffer.readInt32(true) == 481674261) {
                int readInt322 = nativeByteBuffer.readInt32(true);
                for (int i2 = 0; i2 < readInt322; i2++) {
                    if (this.w == null) {
                        this.w = new ArrayList();
                    }
                    this.w.add(TLRPC.MessageEntity.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                }
                if (nativeByteBuffer.readInt32(true) == 481674261) {
                    int readInt323 = nativeByteBuffer.readInt32(true);
                    this.x.clear();
                    for (int i3 = 0; i3 < readInt323; i3++) {
                        this.x.add(TLRPC.InputPrivacyRule.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                    }
                    nativeByteBuffer.readBool(true);
                    String readString4 = nativeByteBuffer.readString(true);
                    this.y = readString4;
                    if (readString4 != null && readString4.length() == 0) {
                        this.y = null;
                    }
                    this.A = nativeByteBuffer.readInt64(true);
                    if (nativeByteBuffer.readInt32(true) == 481674261) {
                        int readInt324 = nativeByteBuffer.readInt32(true);
                        for (int i4 = 0; i4 < readInt324; i4++) {
                            if (this.B == null) {
                                this.B = new ArrayList();
                            }
                            this.B.add(new qjc(nativeByteBuffer, true, true));
                        }
                        if (nativeByteBuffer.readInt32(true) == 481674261) {
                            int readInt325 = nativeByteBuffer.readInt32(true);
                            for (int i5 = 0; i5 < readInt325; i5++) {
                                if (this.C == null) {
                                    this.C = new ArrayList();
                                }
                                this.C.add(TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                            }
                            String readString5 = nativeByteBuffer.readString(true);
                            this.D = readString5;
                            if (readString5 != null && readString5.length() == 0) {
                                this.D = null;
                            }
                            int readInt326 = nativeByteBuffer.readInt32(true);
                            if (readInt326 == 1450380236) {
                                this.E = null;
                            } else if (readInt326 == -1318387530) {
                                ur6 ur6Var = new ur6();
                                this.E = ur6Var;
                                ur6Var.a = nativeByteBuffer.readFloat(true);
                                ur6Var.b = nativeByteBuffer.readFloat(true);
                                ur6Var.c = nativeByteBuffer.readFloat(true);
                                ur6Var.d = nativeByteBuffer.readFloat(true);
                                ur6Var.e = nativeByteBuffer.readFloat(true);
                                ur6Var.f = nativeByteBuffer.readFloat(true);
                                ur6Var.g = nativeByteBuffer.readFloat(true);
                                ur6Var.h = nativeByteBuffer.readInt32(true);
                                ur6Var.i = nativeByteBuffer.readInt32(true);
                                ur6Var.j = nativeByteBuffer.readFloat(true);
                                ur6Var.k = nativeByteBuffer.readFloat(true);
                                ur6Var.l = nativeByteBuffer.readFloat(true);
                                ur6Var.m = nativeByteBuffer.readFloat(true);
                                ur6Var.n = nativeByteBuffer.readInt32(true);
                                ur6Var.o = nativeByteBuffer.readFloat(true);
                                pw4 pw4Var = ur6Var.p;
                                ((id8) pw4Var.b).c(nativeByteBuffer);
                                ((id8) pw4Var.c).c(nativeByteBuffer);
                                ((id8) pw4Var.d).c(nativeByteBuffer);
                                ((id8) pw4Var.e).c(nativeByteBuffer);
                                ur6Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    ur6Var.r = null;
                                } else {
                                    PointF pointF = ur6Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        ur6Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    ur6Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                ur6Var.s = nativeByteBuffer.readFloat(true);
                                ur6Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    kk4.j("Vector magic in StoryDraft parse error (5)");
                                    throw null;
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.G = nativeByteBuffer.readBool(true);
                                this.H = nativeByteBuffer.readInt32(true);
                                this.I = nativeByteBuffer.readInt64(true);
                                this.L = nativeByteBuffer.readInt64(true);
                                this.K = nativeByteBuffer.readInt64(true);
                                this.J = nativeByteBuffer.readInt64(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                String readString6 = nativeByteBuffer.readString(true);
                                this.z = readString6;
                                if (readString6 != null && readString6.length() == 0) {
                                    this.z = null;
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.M = nativeByteBuffer.readBool(true);
                                int readInt327 = nativeByteBuffer.readInt32(true);
                                if (readInt327 == 1450380236) {
                                    this.N = null;
                                } else {
                                    this.N = TLRPC.TL_error.TLdeserialize(nativeByteBuffer, readInt327, true);
                                }
                                this.d = nativeByteBuffer.readString(true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -1739392570) {
                                this.O = nativeByteBuffer.readString(true);
                                if (nativeByteBuffer.readInt32(true) == -1222740358) {
                                    this.Q = nativeByteBuffer.readString(true);
                                }
                                if (nativeByteBuffer.readInt32(true) == -1222740358) {
                                    this.R = nativeByteBuffer.readString(true);
                                }
                                this.S = nativeByteBuffer.readInt64(true);
                                this.T = nativeByteBuffer.readInt64(true);
                                this.U = nativeByteBuffer.readFloat(true);
                                this.V = nativeByteBuffer.readFloat(true);
                                this.W = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.f0 = TLRPC.InputPeer.TLdeserialize(nativeByteBuffer, nativeByteBuffer.readInt32(true), true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1137015880) {
                                this.X = nativeByteBuffer.readString(true);
                                this.Z = nativeByteBuffer.readInt64(true);
                                this.a0 = nativeByteBuffer.readInt64(true);
                                this.b0 = nativeByteBuffer.readFloat(true);
                                this.c0 = nativeByteBuffer.readFloat(true);
                                this.d0 = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.e0 = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                this.g0 = nativeByteBuffer.readInt64(true);
                                this.h0 = nativeByteBuffer.readString(true);
                                int readInt328 = nativeByteBuffer.readInt32(true);
                                if (readInt328 != 1450380236) {
                                    this.i0 = TLRPC.InputMedia.TLdeserialize(nativeByteBuffer, readInt328, true);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -559038737) {
                                this.j0 = new dm2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i6 = 0; i6 < this.j0.e.size(); i6++) {
                                    rjc rjcVar = new rjc();
                                    rjcVar.readParams(nativeByteBuffer, true);
                                    rjcVar.r = (cm2) this.j0.e.get(i6);
                                    this.k0.add(rjcVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                kr6 kr6Var = new kr6();
                                this.o = kr6Var;
                                kr6Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        kk4.j("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    kk4.j("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                kk4.j("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            kk4.j("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        kk4.j("StoryDraft parse error");
        throw null;
    }

    public final cdb a() {
        cdb cdbVar = new cdb();
        cdbVar.b = this.a;
        cdbVar.c = true;
        cdbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            cdbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            cdbVar.N0 = new File(str2);
        }
        cdbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            cdbVar.L = new File(str3);
        }
        cdbVar.M = this.g;
        cdbVar.Y = this.h;
        long j = this.r;
        cdbVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            cdbVar.Z = ((float) this.i) / f;
            cdbVar.a0 = ((float) this.j) / f;
        } else {
            cdbVar.Z = 0.0f;
            cdbVar.a0 = 1.0f;
        }
        cdbVar.Q = this.k;
        cdbVar.R = this.l;
        cdbVar.k0 = this.m;
        cdbVar.l0 = this.n;
        cdbVar.m0 = this.o;
        cdbVar.i0 = this.p;
        cdbVar.j0 = this.q;
        cdbVar.n0.setValues(this.s);
        cdbVar.A0 = this.t;
        cdbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (ctb.o2 == null) {
                ctb.P();
            }
            CharSequence m = zw3.m(spannableString, ctb.o2.getFontMetricsInt(), true, null, 0);
            a87.b(m, this.w, true, false, true, false, 0);
            cdbVar.C0 = a87.A5(m, this.w, ctb.o2.getFontMetricsInt(), false);
        } else {
            cdbVar.C0 = "";
        }
        ArrayList arrayList2 = cdbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            cdbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            cdbVar.R0 = new File(str6);
        }
        cdbVar.S0 = this.A;
        cdbVar.T0 = this.B;
        cdbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            cdbVar.Z0 = new File(str7);
        }
        cdbVar.a1 = this.E;
        cdbVar.I0 = this.F;
        cdbVar.g = this.G;
        cdbVar.f = this.H;
        cdbVar.e = this.I;
        cdbVar.J = this.L;
        cdbVar.I = this.K;
        cdbVar.H = this.J;
        cdbVar.w = this.M;
        cdbVar.x = this.N;
        cdbVar.y = this.O;
        cdbVar.z = this.P;
        cdbVar.A = this.Q;
        cdbVar.B = this.R;
        cdbVar.C = this.S;
        cdbVar.D = this.T;
        cdbVar.E = this.U;
        cdbVar.F = this.V;
        cdbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            cdbVar.o0 = new File(str8);
        }
        cdbVar.p0 = this.Y;
        cdbVar.q0 = this.Z;
        cdbVar.r0 = this.a0;
        cdbVar.s0 = this.b0;
        cdbVar.t0 = this.c0;
        cdbVar.u0 = this.d0;
        cdbVar.P = this.e0;
        cdbVar.v0 = this.f0;
        cdbVar.J0 = this.g0;
        cdbVar.K0 = this.h0;
        cdbVar.L0 = this.i0;
        cdbVar.S = this.j0;
        int i2 = rjc.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                rjc rjcVar = (rjc) obj;
                cdb cdbVar2 = new cdb();
                cdbVar2.K = rjcVar.b;
                cdbVar2.Y = rjcVar.c;
                cdbVar2.L = new File(rjcVar.d);
                cdbVar2.P = rjcVar.e;
                cdbVar2.U = rjcVar.i;
                cdbVar2.X = rjcVar.f;
                cdbVar2.V = rjcVar.j;
                cdbVar2.W = rjcVar.k;
                cdbVar2.k0 = rjcVar.l;
                cdbVar2.l0 = rjcVar.m;
                cdbVar2.h0 = rjcVar.o;
                arrayList.add(cdbVar2);
            }
        }
        cdbVar.T = arrayList;
        return cdbVar;
    }

    public final void b(NativeByteBuffer nativeByteBuffer) {
        int size;
        int size2;
        int size3;
        int size4;
        ArrayList arrayList;
        nativeByteBuffer.writeInt32(-1318387531);
        nativeByteBuffer.writeInt64(this.b);
        nativeByteBuffer.writeString(this.c);
        nativeByteBuffer.writeBool(this.e);
        nativeByteBuffer.writeString(this.f);
        nativeByteBuffer.writeBool(this.g);
        nativeByteBuffer.writeBool(this.h);
        nativeByteBuffer.writeInt64(this.i);
        nativeByteBuffer.writeInt64(this.j);
        nativeByteBuffer.writeInt32(this.k);
        nativeByteBuffer.writeInt32(this.l);
        nativeByteBuffer.writeInt32(this.m);
        nativeByteBuffer.writeInt32(this.n);
        nativeByteBuffer.writeInt32(this.p);
        nativeByteBuffer.writeInt32(this.q);
        nativeByteBuffer.writeInt64(this.r);
        int i = 0;
        int i2 = 0;
        while (true) {
            float[] fArr = this.s;
            if (i2 >= fArr.length) {
                break;
            }
            nativeByteBuffer.writeFloat(fArr[i2]);
            i2++;
        }
        nativeByteBuffer.writeInt32(this.t);
        nativeByteBuffer.writeInt32(this.u);
        nativeByteBuffer.writeString(this.v);
        nativeByteBuffer.writeInt32(481674261);
        ArrayList arrayList2 = this.w;
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        nativeByteBuffer.writeInt32(size);
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                ((TLRPC.MessageEntity) arrayList2.get(i3)).serializeToStream(nativeByteBuffer);
            }
        }
        nativeByteBuffer.writeInt32(481674261);
        ArrayList arrayList3 = this.x;
        if (arrayList3 == null) {
            size2 = 0;
        } else {
            size2 = arrayList3.size();
        }
        nativeByteBuffer.writeInt32(size2);
        if (arrayList3 != null) {
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                ((TLRPC.InputPrivacyRule) arrayList3.get(i4)).serializeToStream(nativeByteBuffer);
            }
        }
        nativeByteBuffer.writeBool(false);
        nativeByteBuffer.writeString(this.y);
        nativeByteBuffer.writeInt64(this.A);
        nativeByteBuffer.writeInt32(481674261);
        ArrayList arrayList4 = this.B;
        if (arrayList4 == null) {
            size3 = 0;
        } else {
            size3 = arrayList4.size();
        }
        nativeByteBuffer.writeInt32(size3);
        if (arrayList4 != null) {
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((qjc) arrayList4.get(i5)).b(nativeByteBuffer, true);
            }
        }
        nativeByteBuffer.writeInt32(481674261);
        ArrayList arrayList5 = this.C;
        if (arrayList5 == null) {
            size4 = 0;
        } else {
            size4 = arrayList5.size();
        }
        nativeByteBuffer.writeInt32(size4);
        if (arrayList5 != null) {
            for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                ((TLRPC.InputDocument) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
            }
        }
        String str = "";
        String str2 = this.D;
        if (str2 == null) {
            str2 = "";
        }
        nativeByteBuffer.writeString(str2);
        ur6 ur6Var = this.E;
        if (ur6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(ur6Var.a);
            nativeByteBuffer.writeFloat(ur6Var.b);
            nativeByteBuffer.writeFloat(ur6Var.c);
            nativeByteBuffer.writeFloat(ur6Var.d);
            nativeByteBuffer.writeFloat(ur6Var.e);
            nativeByteBuffer.writeFloat(ur6Var.f);
            nativeByteBuffer.writeFloat(ur6Var.g);
            nativeByteBuffer.writeInt32(ur6Var.h);
            nativeByteBuffer.writeInt32(ur6Var.i);
            nativeByteBuffer.writeFloat(ur6Var.j);
            nativeByteBuffer.writeFloat(ur6Var.k);
            nativeByteBuffer.writeFloat(ur6Var.l);
            nativeByteBuffer.writeFloat(ur6Var.m);
            nativeByteBuffer.writeInt32(ur6Var.n);
            nativeByteBuffer.writeFloat(ur6Var.o);
            pw4 pw4Var = ur6Var.p;
            ((id8) pw4Var.b).d(nativeByteBuffer);
            ((id8) pw4Var.c).d(nativeByteBuffer);
            ((id8) pw4Var.d).d(nativeByteBuffer);
            ((id8) pw4Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(ur6Var.q);
            if (ur6Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(ur6Var.r.x);
                nativeByteBuffer.writeFloat(ur6Var.r.y);
            }
            nativeByteBuffer.writeFloat(ur6Var.s);
            nativeByteBuffer.writeFloat(ur6Var.t);
        }
        nativeByteBuffer.writeInt32(this.F);
        nativeByteBuffer.writeInt32(481674261);
        nativeByteBuffer.writeInt32(0);
        nativeByteBuffer.writeBool(this.G);
        nativeByteBuffer.writeInt32(this.H);
        nativeByteBuffer.writeInt64(this.I);
        nativeByteBuffer.writeInt64(this.L);
        nativeByteBuffer.writeInt64(this.K);
        nativeByteBuffer.writeInt64(this.J);
        nativeByteBuffer.writeString(this.z);
        nativeByteBuffer.writeBool(this.M);
        TLRPC.TL_error tL_error = this.N;
        if (tL_error == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            tL_error.serializeToStream(nativeByteBuffer);
        }
        nativeByteBuffer.writeString(this.d);
        String str3 = this.O;
        if (str3 == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1739392570);
            nativeByteBuffer.writeString(str3);
            String str4 = this.Q;
            if (str4 == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-1222740358);
                nativeByteBuffer.writeString(str4);
            }
            String str5 = this.R;
            if (str5 == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-1222740358);
                nativeByteBuffer.writeString(str5);
            }
            nativeByteBuffer.writeInt64(this.S);
            nativeByteBuffer.writeInt64(this.T);
            nativeByteBuffer.writeFloat(this.U);
            nativeByteBuffer.writeFloat(this.V);
            nativeByteBuffer.writeFloat(this.W);
        }
        TLRPC.InputPeer inputPeer = this.f0;
        if (inputPeer != null) {
            inputPeer.serializeToStream(nativeByteBuffer);
        } else {
            new TLRPC.TL_inputPeerSelf().serializeToStream(nativeByteBuffer);
        }
        String str6 = this.X;
        if (TextUtils.isEmpty(str6)) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(1137015880);
            nativeByteBuffer.writeString(str6);
            nativeByteBuffer.writeInt64(this.Z);
            nativeByteBuffer.writeInt64(this.a0);
            nativeByteBuffer.writeFloat(this.b0);
            nativeByteBuffer.writeFloat(this.c0);
            nativeByteBuffer.writeFloat(this.d0);
        }
        nativeByteBuffer.writeFloat(this.e0);
        nativeByteBuffer.writeInt64(this.g0);
        String str7 = this.h0;
        if (str7 != null) {
            str = str7;
        }
        nativeByteBuffer.writeString(str);
        TLRPC.InputMedia inputMedia = this.i0;
        if (inputMedia == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            inputMedia.serializeToStream(nativeByteBuffer);
        }
        dm2 dm2Var = this.j0;
        if (dm2Var != null && dm2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(dm2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((rjc) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        kr6 kr6Var = this.o;
        if (kr6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            kr6Var.serializeToStream(nativeByteBuffer);
        }
        TLRPC.InputDocument inputDocument = this.P;
        if (inputDocument == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            inputDocument.serializeToStream(nativeByteBuffer);
        }
    }

    public hs3(cdb cdbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = cdbVar.b;
        this.b = cdbVar.d;
        File file = cdbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = cdbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = cdbVar.K;
        File file3 = cdbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = cdbVar.M;
        this.h = cdbVar.Y;
        float f = cdbVar.Z;
        long j = cdbVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = cdbVar.a0 * f2;
        this.k = cdbVar.Q;
        this.l = cdbVar.R;
        this.m = cdbVar.k0;
        this.n = cdbVar.l0;
        this.o = cdbVar.m0;
        this.p = cdbVar.i0;
        this.q = cdbVar.j0;
        this.r = j;
        cdbVar.n0.getValues(fArr);
        this.t = cdbVar.A0;
        this.u = cdbVar.B0;
        CharSequence[] charSequenceArr = {cdbVar.C0};
        this.w = cdbVar.D0 ? ov6.d0(cdbVar.a).Y(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(cdbVar.F0);
        File file4 = cdbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = cdbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = cdbVar.S0;
        this.B = cdbVar.T0;
        this.C = cdbVar.U0;
        File file6 = cdbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = cdbVar.a1;
        this.F = cdbVar.I0;
        this.M = cdbVar.w;
        this.N = cdbVar.x;
        this.O = cdbVar.y;
        this.P = cdbVar.z;
        this.Q = cdbVar.A;
        this.R = cdbVar.B;
        this.S = cdbVar.C;
        this.T = cdbVar.D;
        this.U = cdbVar.E;
        this.V = cdbVar.F;
        this.W = cdbVar.G;
        File file7 = cdbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = cdbVar.p0;
        this.Z = cdbVar.q0;
        this.a0 = cdbVar.r0;
        this.b0 = cdbVar.s0;
        this.c0 = cdbVar.t0;
        this.d0 = cdbVar.u0;
        this.e0 = cdbVar.P;
        this.f0 = cdbVar.v0;
        this.g0 = cdbVar.J0;
        this.h0 = cdbVar.K0;
        this.i0 = cdbVar.L0;
        this.j0 = cdbVar.S;
        this.k0 = rjc.a(cdbVar);
    }
}
