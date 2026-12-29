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
public final class pu3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final dw6 E;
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
    public final y5c P;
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
    public final g8c f0;
    public final boolean g;
    public final long g0;
    public final boolean h;
    public final String h0;
    public final long i;
    public final TLRPC.InputMedia i0;
    public final long j;
    public final vm2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final tv6 o;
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

    public pu3(NativeByteBuffer nativeByteBuffer) {
        int readInt32;
        TLObject b9cVar;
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
                        int i4 = y8c.a;
                        switch (readInt324) {
                            case -2079962673:
                                b9cVar = new b9c();
                                break;
                            case -1877932953:
                                b9cVar = new g9c();
                                break;
                            case -991594219:
                                b9cVar = new a9c((byte) 3);
                                break;
                            case -697604407:
                                b9cVar = new a9c((byte) 2);
                                break;
                            case -380694650:
                                b9cVar = new f9c();
                                break;
                            case 195371015:
                                b9cVar = new a9c((byte) 4);
                                break;
                            case 218751099:
                                b9cVar = new TLObject();
                                break;
                            case 320652927:
                                b9cVar = new e9c();
                                break;
                            case 407582158:
                                b9cVar = new TLObject();
                                break;
                            case 793067081:
                                b9cVar = new TLObject();
                                break;
                            case 1515179237:
                                b9cVar = new a9c((byte) 0);
                                break;
                            case 2009975281:
                                b9cVar = new a9c((byte) 1);
                                break;
                            default:
                                b9cVar = null;
                                break;
                        }
                        arrayList.add((y8c) TLObject.TLdeserialize("InputPrivacyRule", b9cVar, (InputSerializedData) nativeByteBuffer, readInt324, true));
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
                            this.B.add(new wdf(nativeByteBuffer, true, true));
                        }
                        if (nativeByteBuffer.readInt32(true) == 481674261) {
                            int readInt326 = nativeByteBuffer.readInt32(true);
                            for (int i6 = 0; i6 < readInt326; i6++) {
                                if (this.C == null) {
                                    this.C = new ArrayList();
                                }
                                this.C.add(y5c.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true));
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
                                dw6 dw6Var = new dw6();
                                this.E = dw6Var;
                                dw6Var.a = nativeByteBuffer.readFloat(true);
                                dw6Var.b = nativeByteBuffer.readFloat(true);
                                dw6Var.c = nativeByteBuffer.readFloat(true);
                                dw6Var.d = nativeByteBuffer.readFloat(true);
                                dw6Var.e = nativeByteBuffer.readFloat(true);
                                dw6Var.f = nativeByteBuffer.readFloat(true);
                                dw6Var.g = nativeByteBuffer.readFloat(true);
                                dw6Var.h = nativeByteBuffer.readInt32(true);
                                dw6Var.i = nativeByteBuffer.readInt32(true);
                                dw6Var.j = nativeByteBuffer.readFloat(true);
                                dw6Var.k = nativeByteBuffer.readFloat(true);
                                dw6Var.l = nativeByteBuffer.readFloat(true);
                                dw6Var.m = nativeByteBuffer.readFloat(true);
                                dw6Var.n = nativeByteBuffer.readInt32(true);
                                dw6Var.o = nativeByteBuffer.readFloat(true);
                                tz4 tz4Var = dw6Var.p;
                                ((zi8) tz4Var.b).c(nativeByteBuffer);
                                ((zi8) tz4Var.c).c(nativeByteBuffer);
                                ((zi8) tz4Var.d).c(nativeByteBuffer);
                                ((zi8) tz4Var.e).c(nativeByteBuffer);
                                dw6Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    dw6Var.r = null;
                                } else {
                                    PointF pointF = dw6Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        dw6Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    dw6Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                dw6Var.s = nativeByteBuffer.readFloat(true);
                                dw6Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    gn4.h("Vector magic in StoryDraft parse error (5)");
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
                                this.f0 = g8c.a(nativeByteBuffer, nativeByteBuffer.readInt32(true), true);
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
                                this.j0 = new vm2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i7 = 0; i7 < this.j0.e.size(); i7++) {
                                    xdf xdfVar = new xdf();
                                    xdfVar.readParams(nativeByteBuffer, true);
                                    xdfVar.r = (um2) this.j0.e.get(i7);
                                    this.k0.add(xdfVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                tv6 tv6Var = new tv6();
                                this.o = tv6Var;
                                tv6Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = y5c.a(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        gn4.h("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    gn4.h("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                gn4.h("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            gn4.h("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        gn4.h("StoryDraft parse error");
        throw null;
    }

    public final fib a() {
        fib fibVar = new fib();
        fibVar.b = this.a;
        fibVar.c = true;
        fibVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            fibVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            fibVar.N0 = new File(str2);
        }
        fibVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            fibVar.L = new File(str3);
        }
        fibVar.M = this.g;
        fibVar.Y = this.h;
        long j = this.r;
        fibVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            fibVar.Z = ((float) this.i) / f;
            fibVar.a0 = ((float) this.j) / f;
        } else {
            fibVar.Z = 0.0f;
            fibVar.a0 = 1.0f;
        }
        fibVar.Q = this.k;
        fibVar.R = this.l;
        fibVar.k0 = this.m;
        fibVar.l0 = this.n;
        fibVar.m0 = this.o;
        fibVar.i0 = this.p;
        fibVar.j0 = this.q;
        fibVar.n0.setValues(this.s);
        fibVar.A0 = this.t;
        fibVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (yle.i2 == null) {
                yle.N();
            }
            CharSequence m = oz3.m(spannableString, yle.i2.getFontMetricsInt(), true, null, 0);
            dc7.b(m, this.w, true, false, true, false, 0);
            fibVar.C0 = dc7.Q5(m, this.w, yle.i2.getFontMetricsInt(), false);
        } else {
            fibVar.C0 = "";
        }
        ArrayList arrayList2 = fibVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            fibVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            fibVar.R0 = new File(str6);
        }
        fibVar.S0 = this.A;
        fibVar.T0 = this.B;
        fibVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            fibVar.Z0 = new File(str7);
        }
        fibVar.a1 = this.E;
        fibVar.I0 = this.F;
        fibVar.g = this.G;
        fibVar.f = this.H;
        fibVar.e = this.I;
        fibVar.J = this.L;
        fibVar.I = this.K;
        fibVar.H = this.J;
        fibVar.w = this.M;
        fibVar.x = this.N;
        fibVar.y = this.O;
        fibVar.z = this.P;
        fibVar.A = this.Q;
        fibVar.B = this.R;
        fibVar.C = this.S;
        fibVar.D = this.T;
        fibVar.E = this.U;
        fibVar.F = this.V;
        fibVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            fibVar.o0 = new File(str8);
        }
        fibVar.p0 = this.Y;
        fibVar.q0 = this.Z;
        fibVar.r0 = this.a0;
        fibVar.s0 = this.b0;
        fibVar.t0 = this.c0;
        fibVar.u0 = this.d0;
        fibVar.P = this.e0;
        fibVar.v0 = this.f0;
        fibVar.J0 = this.g0;
        fibVar.K0 = this.h0;
        fibVar.L0 = this.i0;
        fibVar.S = this.j0;
        int i2 = xdf.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                xdf xdfVar = (xdf) obj;
                fib fibVar2 = new fib();
                fibVar2.K = xdfVar.b;
                fibVar2.Y = xdfVar.c;
                fibVar2.L = new File(xdfVar.d);
                fibVar2.P = xdfVar.e;
                fibVar2.U = xdfVar.i;
                fibVar2.X = xdfVar.f;
                fibVar2.V = xdfVar.j;
                fibVar2.W = xdfVar.k;
                fibVar2.k0 = xdfVar.l;
                fibVar2.l0 = xdfVar.m;
                fibVar2.h0 = xdfVar.o;
                arrayList.add(fibVar2);
            }
        }
        fibVar.T = arrayList;
        return fibVar;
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
                ((y8c) arrayList3.get(i4)).serializeToStream(nativeByteBuffer);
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
                ((wdf) arrayList4.get(i5)).b(nativeByteBuffer, true);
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
                ((y5c) arrayList5.get(i6)).serializeToStream(nativeByteBuffer);
            }
        }
        String str = "";
        String str2 = this.D;
        if (str2 == null) {
            str2 = "";
        }
        nativeByteBuffer.writeString(str2);
        dw6 dw6Var = this.E;
        if (dw6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(dw6Var.a);
            nativeByteBuffer.writeFloat(dw6Var.b);
            nativeByteBuffer.writeFloat(dw6Var.c);
            nativeByteBuffer.writeFloat(dw6Var.d);
            nativeByteBuffer.writeFloat(dw6Var.e);
            nativeByteBuffer.writeFloat(dw6Var.f);
            nativeByteBuffer.writeFloat(dw6Var.g);
            nativeByteBuffer.writeInt32(dw6Var.h);
            nativeByteBuffer.writeInt32(dw6Var.i);
            nativeByteBuffer.writeFloat(dw6Var.j);
            nativeByteBuffer.writeFloat(dw6Var.k);
            nativeByteBuffer.writeFloat(dw6Var.l);
            nativeByteBuffer.writeFloat(dw6Var.m);
            nativeByteBuffer.writeInt32(dw6Var.n);
            nativeByteBuffer.writeFloat(dw6Var.o);
            tz4 tz4Var = dw6Var.p;
            ((zi8) tz4Var.b).d(nativeByteBuffer);
            ((zi8) tz4Var.c).d(nativeByteBuffer);
            ((zi8) tz4Var.d).d(nativeByteBuffer);
            ((zi8) tz4Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(dw6Var.q);
            if (dw6Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(dw6Var.r.x);
                nativeByteBuffer.writeFloat(dw6Var.r.y);
            }
            nativeByteBuffer.writeFloat(dw6Var.s);
            nativeByteBuffer.writeFloat(dw6Var.t);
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
        g8c g8cVar = this.f0;
        if (g8cVar != null) {
            g8cVar.serializeToStream(nativeByteBuffer);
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
        vm2 vm2Var = this.j0;
        if (vm2Var != null && vm2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(vm2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((xdf) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        tv6 tv6Var = this.o;
        if (tv6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            tv6Var.serializeToStream(nativeByteBuffer);
        }
        y5c y5cVar = this.P;
        if (y5cVar == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            y5cVar.serializeToStream(nativeByteBuffer);
        }
    }

    public pu3(fib fibVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = fibVar.b;
        this.b = fibVar.d;
        File file = fibVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = fibVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = fibVar.K;
        File file3 = fibVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = fibVar.M;
        this.h = fibVar.Y;
        float f = fibVar.Z;
        long j = fibVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = fibVar.a0 * f2;
        this.k = fibVar.Q;
        this.l = fibVar.R;
        this.m = fibVar.k0;
        this.n = fibVar.l0;
        this.o = fibVar.m0;
        this.p = fibVar.i0;
        this.q = fibVar.j0;
        this.r = j;
        fibVar.n0.getValues(fArr);
        this.t = fibVar.A0;
        this.u = fibVar.B0;
        CharSequence[] charSequenceArr = {fibVar.C0};
        this.w = fibVar.D0 ? zz6.e0(fibVar.a).Z(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(fibVar.F0);
        File file4 = fibVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = fibVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = fibVar.S0;
        this.B = fibVar.T0;
        this.C = fibVar.U0;
        File file6 = fibVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = fibVar.a1;
        this.F = fibVar.I0;
        this.M = fibVar.w;
        this.N = fibVar.x;
        this.O = fibVar.y;
        this.P = fibVar.z;
        this.Q = fibVar.A;
        this.R = fibVar.B;
        this.S = fibVar.C;
        this.T = fibVar.D;
        this.U = fibVar.E;
        this.V = fibVar.F;
        this.W = fibVar.G;
        File file7 = fibVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = fibVar.p0;
        this.Z = fibVar.q0;
        this.a0 = fibVar.r0;
        this.b0 = fibVar.s0;
        this.c0 = fibVar.t0;
        this.d0 = fibVar.u0;
        this.e0 = fibVar.P;
        this.f0 = fibVar.v0;
        this.g0 = fibVar.J0;
        this.h0 = fibVar.K0;
        this.i0 = fibVar.L0;
        this.j0 = fibVar.S;
        this.k0 = xdf.a(fibVar);
    }
}
