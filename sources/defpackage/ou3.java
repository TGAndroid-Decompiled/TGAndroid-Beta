package defpackage;

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ou3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final wu6 E;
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
    public final h3c P;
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
    public final p5c f0;
    public final boolean g;
    public final long g0;
    public final boolean h;
    public final String h0;
    public final long i;
    public final TLRPC.InputMedia i0;
    public final long j;
    public final um2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final nu6 o;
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

    public ou3(NativeByteBuffer nativeByteBuffer) {
        int readInt32;
        TLObject k6cVar;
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
                        ArrayList arrayList = this.x;
                        int readInt324 = nativeByteBuffer.readInt32(true);
                        int i4 = h6c.a;
                        switch (readInt324) {
                            case -2079962673:
                                k6cVar = new k6c();
                                break;
                            case -1877932953:
                                k6cVar = new p6c();
                                break;
                            case -991594219:
                                k6cVar = new j6c((byte) 3);
                                break;
                            case -697604407:
                                k6cVar = new j6c((byte) 2);
                                break;
                            case -380694650:
                                k6cVar = new o6c();
                                break;
                            case 195371015:
                                k6cVar = new j6c((byte) 4);
                                break;
                            case 218751099:
                                k6cVar = new TLObject();
                                break;
                            case 320652927:
                                k6cVar = new n6c();
                                break;
                            case 407582158:
                                k6cVar = new TLObject();
                                break;
                            case 793067081:
                                k6cVar = new TLObject();
                                break;
                            case 1515179237:
                                k6cVar = new j6c((byte) 0);
                                break;
                            case 2009975281:
                                k6cVar = new j6c((byte) 1);
                                break;
                            default:
                                k6cVar = null;
                                break;
                        }
                        arrayList.add((h6c) TLObject.TLdeserialize("InputPrivacyRule", k6cVar, (InputSerializedData) nativeByteBuffer, readInt324, true));
                    }
                    nativeByteBuffer.readBool(true);
                    String readString4 = nativeByteBuffer.readString(true);
                    this.y = readString4;
                    if (readString4 != null && readString4.length() == 0) {
                        this.y = null;
                    }
                    this.A = nativeByteBuffer.readInt64(true);
                    if (nativeByteBuffer.readInt32(true) == 481674261) {
                        int readInt325 = nativeByteBuffer.readInt32(true);
                        for (int i5 = 0; i5 < readInt325; i5++) {
                            if (this.B == null) {
                                this.B = new ArrayList();
                            }
                            this.B.add(new baf(nativeByteBuffer, true, true));
                        }
                        if (nativeByteBuffer.readInt32(true) == 481674261) {
                            int readInt326 = nativeByteBuffer.readInt32(true);
                            for (int i6 = 0; i6 < readInt326; i6++) {
                                if (this.C == null) {
                                    this.C = new ArrayList();
                                }
                                this.C.add(h3c.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
                            }
                            String readString5 = nativeByteBuffer.readString(true);
                            this.D = readString5;
                            if (readString5 != null && readString5.length() == 0) {
                                this.D = null;
                            }
                            int readInt327 = nativeByteBuffer.readInt32(true);
                            if (readInt327 == 1450380236) {
                                this.E = null;
                            } else if (readInt327 == -1318387530) {
                                wu6 wu6Var = new wu6();
                                this.E = wu6Var;
                                wu6Var.a = nativeByteBuffer.readFloat(true);
                                wu6Var.b = nativeByteBuffer.readFloat(true);
                                wu6Var.c = nativeByteBuffer.readFloat(true);
                                wu6Var.d = nativeByteBuffer.readFloat(true);
                                wu6Var.e = nativeByteBuffer.readFloat(true);
                                wu6Var.f = nativeByteBuffer.readFloat(true);
                                wu6Var.g = nativeByteBuffer.readFloat(true);
                                wu6Var.h = nativeByteBuffer.readInt32(true);
                                wu6Var.i = nativeByteBuffer.readInt32(true);
                                wu6Var.j = nativeByteBuffer.readFloat(true);
                                wu6Var.k = nativeByteBuffer.readFloat(true);
                                wu6Var.l = nativeByteBuffer.readFloat(true);
                                wu6Var.m = nativeByteBuffer.readFloat(true);
                                wu6Var.n = nativeByteBuffer.readInt32(true);
                                wu6Var.o = nativeByteBuffer.readFloat(true);
                                sz4 sz4Var = wu6Var.p;
                                ((gh8) sz4Var.b).c(nativeByteBuffer);
                                ((gh8) sz4Var.c).c(nativeByteBuffer);
                                ((gh8) sz4Var.d).c(nativeByteBuffer);
                                ((gh8) sz4Var.e).c(nativeByteBuffer);
                                wu6Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    wu6Var.r = null;
                                } else {
                                    PointF pointF = wu6Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        wu6Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    wu6Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                wu6Var.s = nativeByteBuffer.readFloat(true);
                                wu6Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    fn4.g("Vector magic in StoryDraft parse error (5)");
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
                                int readInt328 = nativeByteBuffer.readInt32(true);
                                if (readInt328 == 1450380236) {
                                    this.N = null;
                                } else {
                                    this.N = TLRPC.TL_error.TLdeserialize(nativeByteBuffer, readInt328, true);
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
                                this.f0 = p5c.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 884090137) {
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
                                int readInt329 = nativeByteBuffer.readInt32(true);
                                if (readInt329 != 1450380236) {
                                    this.i0 = TLRPC.InputMedia.TLdeserialize(nativeByteBuffer, readInt329, true);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -559038737) {
                                this.j0 = new um2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i7 = 0; i7 < this.j0.e.size(); i7++) {
                                    caf cafVar = new caf();
                                    cafVar.readParams(nativeByteBuffer, true);
                                    cafVar.r = (tm2) this.j0.e.get(i7);
                                    this.k0.add(cafVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                nu6 nu6Var = new nu6();
                                this.o = nu6Var;
                                nu6Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = h3c.a(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        fn4.g("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    fn4.g("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                fn4.g("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            fn4.g("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        fn4.g("StoryDraft parse error");
        throw null;
    }

    public final kgb a() {
        kgb kgbVar = new kgb();
        kgbVar.b = this.a;
        kgbVar.c = true;
        kgbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            kgbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            kgbVar.N0 = new File(str2);
        }
        kgbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            kgbVar.L = new File(str3);
        }
        kgbVar.M = this.g;
        kgbVar.Y = this.h;
        long j = this.r;
        kgbVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            kgbVar.Z = ((float) this.i) / f;
            kgbVar.a0 = ((float) this.j) / f;
        } else {
            kgbVar.Z = 0.0f;
            kgbVar.a0 = 1.0f;
        }
        kgbVar.Q = this.k;
        kgbVar.R = this.l;
        kgbVar.k0 = this.m;
        kgbVar.l0 = this.n;
        kgbVar.m0 = this.o;
        kgbVar.i0 = this.p;
        kgbVar.j0 = this.q;
        kgbVar.n0.setValues(this.s);
        kgbVar.A0 = this.t;
        kgbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (aje.i2 == null) {
                aje.N();
            }
            CharSequence m = nz3.m(spannableString, aje.i2.getFontMetricsInt(), true, null, 0);
            xa7.b(m, this.w, true, false, true, false, 0);
            kgbVar.C0 = xa7.P5(m, this.w, aje.i2.getFontMetricsInt(), false);
        } else {
            kgbVar.C0 = "";
        }
        ArrayList arrayList2 = kgbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            kgbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            kgbVar.R0 = new File(str6);
        }
        kgbVar.S0 = this.A;
        kgbVar.T0 = this.B;
        kgbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            kgbVar.Z0 = new File(str7);
        }
        kgbVar.a1 = this.E;
        kgbVar.I0 = this.F;
        kgbVar.g = this.G;
        kgbVar.f = this.H;
        kgbVar.e = this.I;
        kgbVar.J = this.L;
        kgbVar.I = this.K;
        kgbVar.H = this.J;
        kgbVar.w = this.M;
        kgbVar.x = this.N;
        kgbVar.y = this.O;
        kgbVar.z = this.P;
        kgbVar.A = this.Q;
        kgbVar.B = this.R;
        kgbVar.C = this.S;
        kgbVar.D = this.T;
        kgbVar.E = this.U;
        kgbVar.F = this.V;
        kgbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            kgbVar.o0 = new File(str8);
        }
        kgbVar.p0 = this.Y;
        kgbVar.q0 = this.Z;
        kgbVar.r0 = this.a0;
        kgbVar.s0 = this.b0;
        kgbVar.t0 = this.c0;
        kgbVar.u0 = this.d0;
        kgbVar.P = this.e0;
        kgbVar.v0 = this.f0;
        kgbVar.J0 = this.g0;
        kgbVar.K0 = this.h0;
        kgbVar.L0 = this.i0;
        kgbVar.S = this.j0;
        int i2 = caf.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                caf cafVar = (caf) obj;
                kgb kgbVar2 = new kgb();
                kgbVar2.K = cafVar.b;
                kgbVar2.Y = cafVar.c;
                kgbVar2.L = new File(cafVar.d);
                kgbVar2.P = cafVar.e;
                kgbVar2.U = cafVar.i;
                kgbVar2.X = cafVar.f;
                kgbVar2.V = cafVar.j;
                kgbVar2.W = cafVar.k;
                kgbVar2.k0 = cafVar.l;
                kgbVar2.l0 = cafVar.m;
                kgbVar2.h0 = cafVar.o;
                arrayList.add(kgbVar2);
            }
        }
        kgbVar.T = arrayList;
        return kgbVar;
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
                ((h6c) arrayList3.get(i4)).serializeToStream(nativeByteBuffer);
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
                ((baf) arrayList4.get(i5)).b(nativeByteBuffer, true);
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
                ((h3c) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
            }
        }
        String str = "";
        String str2 = this.D;
        if (str2 == null) {
            str2 = "";
        }
        nativeByteBuffer.writeString(str2);
        wu6 wu6Var = this.E;
        if (wu6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(wu6Var.a);
            nativeByteBuffer.writeFloat(wu6Var.b);
            nativeByteBuffer.writeFloat(wu6Var.c);
            nativeByteBuffer.writeFloat(wu6Var.d);
            nativeByteBuffer.writeFloat(wu6Var.e);
            nativeByteBuffer.writeFloat(wu6Var.f);
            nativeByteBuffer.writeFloat(wu6Var.g);
            nativeByteBuffer.writeInt32(wu6Var.h);
            nativeByteBuffer.writeInt32(wu6Var.i);
            nativeByteBuffer.writeFloat(wu6Var.j);
            nativeByteBuffer.writeFloat(wu6Var.k);
            nativeByteBuffer.writeFloat(wu6Var.l);
            nativeByteBuffer.writeFloat(wu6Var.m);
            nativeByteBuffer.writeInt32(wu6Var.n);
            nativeByteBuffer.writeFloat(wu6Var.o);
            sz4 sz4Var = wu6Var.p;
            ((gh8) sz4Var.b).d(nativeByteBuffer);
            ((gh8) sz4Var.c).d(nativeByteBuffer);
            ((gh8) sz4Var.d).d(nativeByteBuffer);
            ((gh8) sz4Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(wu6Var.q);
            if (wu6Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(wu6Var.r.x);
                nativeByteBuffer.writeFloat(wu6Var.r.y);
            }
            nativeByteBuffer.writeFloat(wu6Var.s);
            nativeByteBuffer.writeFloat(wu6Var.t);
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
        p5c p5cVar = this.f0;
        if (p5cVar != null) {
            p5cVar.serializeToStream(nativeByteBuffer);
        } else {
            new TLObject();
            nativeByteBuffer.writeInt32(2107670217);
        }
        String str6 = this.X;
        if (TextUtils.isEmpty(str6)) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(884090137);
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
        um2 um2Var = this.j0;
        if (um2Var != null && um2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(um2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((caf) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        nu6 nu6Var = this.o;
        if (nu6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nu6Var.serializeToStream(nativeByteBuffer);
        }
        h3c h3cVar = this.P;
        if (h3cVar == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            h3cVar.serializeToStream(nativeByteBuffer);
        }
    }

    public ou3(kgb kgbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = kgbVar.b;
        this.b = kgbVar.d;
        File file = kgbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = kgbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = kgbVar.K;
        File file3 = kgbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = kgbVar.M;
        this.h = kgbVar.Y;
        float f = kgbVar.Z;
        long j = kgbVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = kgbVar.a0 * f2;
        this.k = kgbVar.Q;
        this.l = kgbVar.R;
        this.m = kgbVar.k0;
        this.n = kgbVar.l0;
        this.o = kgbVar.m0;
        this.p = kgbVar.i0;
        this.q = kgbVar.j0;
        this.r = j;
        kgbVar.n0.getValues(fArr);
        this.t = kgbVar.A0;
        this.u = kgbVar.B0;
        CharSequence[] charSequenceArr = {kgbVar.C0};
        this.w = kgbVar.D0 ? sy6.e0(kgbVar.a).Z(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(kgbVar.F0);
        File file4 = kgbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = kgbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = kgbVar.S0;
        this.B = kgbVar.T0;
        this.C = kgbVar.U0;
        File file6 = kgbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = kgbVar.a1;
        this.F = kgbVar.I0;
        this.M = kgbVar.w;
        this.N = kgbVar.x;
        this.O = kgbVar.y;
        this.P = kgbVar.z;
        this.Q = kgbVar.A;
        this.R = kgbVar.B;
        this.S = kgbVar.C;
        this.T = kgbVar.D;
        this.U = kgbVar.E;
        this.V = kgbVar.F;
        this.W = kgbVar.G;
        File file7 = kgbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = kgbVar.p0;
        this.Z = kgbVar.q0;
        this.a0 = kgbVar.r0;
        this.b0 = kgbVar.s0;
        this.c0 = kgbVar.t0;
        this.d0 = kgbVar.u0;
        this.e0 = kgbVar.P;
        this.f0 = kgbVar.v0;
        this.g0 = kgbVar.J0;
        this.h0 = kgbVar.K0;
        this.i0 = kgbVar.L0;
        this.j0 = kgbVar.S;
        this.k0 = caf.a(kgbVar);
    }
}
