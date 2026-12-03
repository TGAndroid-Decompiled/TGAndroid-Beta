package defpackage;

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class at3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final ms6 E;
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
    public final rm2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final cs6 o;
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

    public at3(NativeByteBuffer nativeByteBuffer) {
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
                            this.B.add(new mkc(nativeByteBuffer, true, true));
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
                                ms6 ms6Var = new ms6();
                                this.E = ms6Var;
                                ms6Var.a = nativeByteBuffer.readFloat(true);
                                ms6Var.b = nativeByteBuffer.readFloat(true);
                                ms6Var.c = nativeByteBuffer.readFloat(true);
                                ms6Var.d = nativeByteBuffer.readFloat(true);
                                ms6Var.e = nativeByteBuffer.readFloat(true);
                                ms6Var.f = nativeByteBuffer.readFloat(true);
                                ms6Var.g = nativeByteBuffer.readFloat(true);
                                ms6Var.h = nativeByteBuffer.readInt32(true);
                                ms6Var.i = nativeByteBuffer.readInt32(true);
                                ms6Var.j = nativeByteBuffer.readFloat(true);
                                ms6Var.k = nativeByteBuffer.readFloat(true);
                                ms6Var.l = nativeByteBuffer.readFloat(true);
                                ms6Var.m = nativeByteBuffer.readFloat(true);
                                ms6Var.n = nativeByteBuffer.readInt32(true);
                                ms6Var.o = nativeByteBuffer.readFloat(true);
                                ix4 ix4Var = ms6Var.p;
                                ((yd8) ix4Var.b).c(nativeByteBuffer);
                                ((yd8) ix4Var.c).c(nativeByteBuffer);
                                ((yd8) ix4Var.d).c(nativeByteBuffer);
                                ((yd8) ix4Var.e).c(nativeByteBuffer);
                                ms6Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    ms6Var.r = null;
                                } else {
                                    PointF pointF = ms6Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        ms6Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    ms6Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                ms6Var.s = nativeByteBuffer.readFloat(true);
                                ms6Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    dl4.i("Vector magic in StoryDraft parse error (5)");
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
                                this.j0 = new rm2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i6 = 0; i6 < this.j0.e.size(); i6++) {
                                    nkc nkcVar = new nkc();
                                    nkcVar.readParams(nativeByteBuffer, true);
                                    nkcVar.r = (qm2) this.j0.e.get(i6);
                                    this.k0.add(nkcVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                cs6 cs6Var = new cs6();
                                this.o = cs6Var;
                                cs6Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        dl4.i("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    dl4.i("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                dl4.i("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            dl4.i("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        dl4.i("StoryDraft parse error");
        throw null;
    }

    public final vdb a() {
        vdb vdbVar = new vdb();
        vdbVar.b = this.a;
        vdbVar.c = true;
        vdbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            vdbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            vdbVar.N0 = new File(str2);
        }
        vdbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            vdbVar.L = new File(str3);
        }
        vdbVar.M = this.g;
        vdbVar.Y = this.h;
        long j = this.r;
        vdbVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            vdbVar.Z = ((float) this.i) / f;
            vdbVar.a0 = ((float) this.j) / f;
        } else {
            vdbVar.Z = 0.0f;
            vdbVar.a0 = 1.0f;
        }
        vdbVar.Q = this.k;
        vdbVar.R = this.l;
        vdbVar.k0 = this.m;
        vdbVar.l0 = this.n;
        vdbVar.m0 = this.o;
        vdbVar.i0 = this.p;
        vdbVar.j0 = this.q;
        vdbVar.n0.setValues(this.s);
        vdbVar.A0 = this.t;
        vdbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (wtb.o2 == null) {
                wtb.P();
            }
            CharSequence m = sx3.m(spannableString, wtb.o2.getFontMetricsInt(), true, null, 0);
            s87.b(m, this.w, true, false, true, false, 0);
            vdbVar.C0 = s87.B5(m, this.w, wtb.o2.getFontMetricsInt(), false);
        } else {
            vdbVar.C0 = "";
        }
        ArrayList arrayList2 = vdbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            vdbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            vdbVar.R0 = new File(str6);
        }
        vdbVar.S0 = this.A;
        vdbVar.T0 = this.B;
        vdbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            vdbVar.Z0 = new File(str7);
        }
        vdbVar.a1 = this.E;
        vdbVar.I0 = this.F;
        vdbVar.g = this.G;
        vdbVar.f = this.H;
        vdbVar.e = this.I;
        vdbVar.J = this.L;
        vdbVar.I = this.K;
        vdbVar.H = this.J;
        vdbVar.w = this.M;
        vdbVar.x = this.N;
        vdbVar.y = this.O;
        vdbVar.z = this.P;
        vdbVar.A = this.Q;
        vdbVar.B = this.R;
        vdbVar.C = this.S;
        vdbVar.D = this.T;
        vdbVar.E = this.U;
        vdbVar.F = this.V;
        vdbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            vdbVar.o0 = new File(str8);
        }
        vdbVar.p0 = this.Y;
        vdbVar.q0 = this.Z;
        vdbVar.r0 = this.a0;
        vdbVar.s0 = this.b0;
        vdbVar.t0 = this.c0;
        vdbVar.u0 = this.d0;
        vdbVar.P = this.e0;
        vdbVar.v0 = this.f0;
        vdbVar.J0 = this.g0;
        vdbVar.K0 = this.h0;
        vdbVar.L0 = this.i0;
        vdbVar.S = this.j0;
        int i2 = nkc.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                nkc nkcVar = (nkc) obj;
                vdb vdbVar2 = new vdb();
                vdbVar2.K = nkcVar.b;
                vdbVar2.Y = nkcVar.c;
                vdbVar2.L = new File(nkcVar.d);
                vdbVar2.P = nkcVar.e;
                vdbVar2.U = nkcVar.i;
                vdbVar2.X = nkcVar.f;
                vdbVar2.V = nkcVar.j;
                vdbVar2.W = nkcVar.k;
                vdbVar2.k0 = nkcVar.l;
                vdbVar2.l0 = nkcVar.m;
                vdbVar2.h0 = nkcVar.o;
                arrayList.add(vdbVar2);
            }
        }
        vdbVar.T = arrayList;
        return vdbVar;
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
                ((mkc) arrayList4.get(i5)).b(nativeByteBuffer, true);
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
        ms6 ms6Var = this.E;
        if (ms6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(ms6Var.a);
            nativeByteBuffer.writeFloat(ms6Var.b);
            nativeByteBuffer.writeFloat(ms6Var.c);
            nativeByteBuffer.writeFloat(ms6Var.d);
            nativeByteBuffer.writeFloat(ms6Var.e);
            nativeByteBuffer.writeFloat(ms6Var.f);
            nativeByteBuffer.writeFloat(ms6Var.g);
            nativeByteBuffer.writeInt32(ms6Var.h);
            nativeByteBuffer.writeInt32(ms6Var.i);
            nativeByteBuffer.writeFloat(ms6Var.j);
            nativeByteBuffer.writeFloat(ms6Var.k);
            nativeByteBuffer.writeFloat(ms6Var.l);
            nativeByteBuffer.writeFloat(ms6Var.m);
            nativeByteBuffer.writeInt32(ms6Var.n);
            nativeByteBuffer.writeFloat(ms6Var.o);
            ix4 ix4Var = ms6Var.p;
            ((yd8) ix4Var.b).d(nativeByteBuffer);
            ((yd8) ix4Var.c).d(nativeByteBuffer);
            ((yd8) ix4Var.d).d(nativeByteBuffer);
            ((yd8) ix4Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(ms6Var.q);
            if (ms6Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(ms6Var.r.x);
                nativeByteBuffer.writeFloat(ms6Var.r.y);
            }
            nativeByteBuffer.writeFloat(ms6Var.s);
            nativeByteBuffer.writeFloat(ms6Var.t);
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
        rm2 rm2Var = this.j0;
        if (rm2Var != null && rm2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(rm2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((nkc) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        cs6 cs6Var = this.o;
        if (cs6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            cs6Var.serializeToStream(nativeByteBuffer);
        }
        TLRPC.InputDocument inputDocument = this.P;
        if (inputDocument == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            inputDocument.serializeToStream(nativeByteBuffer);
        }
    }

    public at3(vdb vdbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = vdbVar.b;
        this.b = vdbVar.d;
        File file = vdbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = vdbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = vdbVar.K;
        File file3 = vdbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = vdbVar.M;
        this.h = vdbVar.Y;
        float f = vdbVar.Z;
        long j = vdbVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = vdbVar.a0 * f2;
        this.k = vdbVar.Q;
        this.l = vdbVar.R;
        this.m = vdbVar.k0;
        this.n = vdbVar.l0;
        this.o = vdbVar.m0;
        this.p = vdbVar.i0;
        this.q = vdbVar.j0;
        this.r = j;
        vdbVar.n0.getValues(fArr);
        this.t = vdbVar.A0;
        this.u = vdbVar.B0;
        CharSequence[] charSequenceArr = {vdbVar.C0};
        this.w = vdbVar.D0 ? gw6.d0(vdbVar.a).Y(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(vdbVar.F0);
        File file4 = vdbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = vdbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = vdbVar.S0;
        this.B = vdbVar.T0;
        this.C = vdbVar.U0;
        File file6 = vdbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = vdbVar.a1;
        this.F = vdbVar.I0;
        this.M = vdbVar.w;
        this.N = vdbVar.x;
        this.O = vdbVar.y;
        this.P = vdbVar.z;
        this.Q = vdbVar.A;
        this.R = vdbVar.B;
        this.S = vdbVar.C;
        this.T = vdbVar.D;
        this.U = vdbVar.E;
        this.V = vdbVar.F;
        this.W = vdbVar.G;
        File file7 = vdbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = vdbVar.p0;
        this.Z = vdbVar.q0;
        this.a0 = vdbVar.r0;
        this.b0 = vdbVar.s0;
        this.c0 = vdbVar.t0;
        this.d0 = vdbVar.u0;
        this.e0 = vdbVar.P;
        this.f0 = vdbVar.v0;
        this.g0 = vdbVar.J0;
        this.h0 = vdbVar.K0;
        this.i0 = vdbVar.L0;
        this.j0 = vdbVar.S;
        this.k0 = nkc.a(vdbVar);
    }
}
