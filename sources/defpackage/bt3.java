package defpackage;

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class bt3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final os6 E;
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
    public final sm2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final es6 o;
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

    public bt3(NativeByteBuffer nativeByteBuffer) {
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
                            this.B.add(new nkc(nativeByteBuffer, true, true));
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
                                os6 os6Var = new os6();
                                this.E = os6Var;
                                os6Var.a = nativeByteBuffer.readFloat(true);
                                os6Var.b = nativeByteBuffer.readFloat(true);
                                os6Var.c = nativeByteBuffer.readFloat(true);
                                os6Var.d = nativeByteBuffer.readFloat(true);
                                os6Var.e = nativeByteBuffer.readFloat(true);
                                os6Var.f = nativeByteBuffer.readFloat(true);
                                os6Var.g = nativeByteBuffer.readFloat(true);
                                os6Var.h = nativeByteBuffer.readInt32(true);
                                os6Var.i = nativeByteBuffer.readInt32(true);
                                os6Var.j = nativeByteBuffer.readFloat(true);
                                os6Var.k = nativeByteBuffer.readFloat(true);
                                os6Var.l = nativeByteBuffer.readFloat(true);
                                os6Var.m = nativeByteBuffer.readFloat(true);
                                os6Var.n = nativeByteBuffer.readInt32(true);
                                os6Var.o = nativeByteBuffer.readFloat(true);
                                kx4 kx4Var = os6Var.p;
                                ((zd8) kx4Var.b).c(nativeByteBuffer);
                                ((zd8) kx4Var.c).c(nativeByteBuffer);
                                ((zd8) kx4Var.d).c(nativeByteBuffer);
                                ((zd8) kx4Var.e).c(nativeByteBuffer);
                                os6Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    os6Var.r = null;
                                } else {
                                    PointF pointF = os6Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        os6Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    os6Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                os6Var.s = nativeByteBuffer.readFloat(true);
                                os6Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    el4.i("Vector magic in StoryDraft parse error (5)");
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
                                this.j0 = new sm2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i6 = 0; i6 < this.j0.e.size(); i6++) {
                                    okc okcVar = new okc();
                                    okcVar.readParams(nativeByteBuffer, true);
                                    okcVar.r = (rm2) this.j0.e.get(i6);
                                    this.k0.add(okcVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                es6 es6Var = new es6();
                                this.o = es6Var;
                                es6Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        el4.i("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    el4.i("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                el4.i("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            el4.i("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        el4.i("StoryDraft parse error");
        throw null;
    }

    public final wdb a() {
        wdb wdbVar = new wdb();
        wdbVar.b = this.a;
        wdbVar.c = true;
        wdbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            wdbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            wdbVar.N0 = new File(str2);
        }
        wdbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            wdbVar.L = new File(str3);
        }
        wdbVar.M = this.g;
        wdbVar.Y = this.h;
        long j = this.r;
        wdbVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            wdbVar.Z = ((float) this.i) / f;
            wdbVar.a0 = ((float) this.j) / f;
        } else {
            wdbVar.Z = 0.0f;
            wdbVar.a0 = 1.0f;
        }
        wdbVar.Q = this.k;
        wdbVar.R = this.l;
        wdbVar.k0 = this.m;
        wdbVar.l0 = this.n;
        wdbVar.m0 = this.o;
        wdbVar.i0 = this.p;
        wdbVar.j0 = this.q;
        wdbVar.n0.setValues(this.s);
        wdbVar.A0 = this.t;
        wdbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (wtb.o2 == null) {
                wtb.P();
            }
            CharSequence m = tx3.m(spannableString, wtb.o2.getFontMetricsInt(), true, null, 0);
            u87.b(m, this.w, true, false, true, false, 0);
            wdbVar.C0 = u87.C5(m, this.w, wtb.o2.getFontMetricsInt(), false);
        } else {
            wdbVar.C0 = "";
        }
        ArrayList arrayList2 = wdbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            wdbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            wdbVar.R0 = new File(str6);
        }
        wdbVar.S0 = this.A;
        wdbVar.T0 = this.B;
        wdbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            wdbVar.Z0 = new File(str7);
        }
        wdbVar.a1 = this.E;
        wdbVar.I0 = this.F;
        wdbVar.g = this.G;
        wdbVar.f = this.H;
        wdbVar.e = this.I;
        wdbVar.J = this.L;
        wdbVar.I = this.K;
        wdbVar.H = this.J;
        wdbVar.w = this.M;
        wdbVar.x = this.N;
        wdbVar.y = this.O;
        wdbVar.z = this.P;
        wdbVar.A = this.Q;
        wdbVar.B = this.R;
        wdbVar.C = this.S;
        wdbVar.D = this.T;
        wdbVar.E = this.U;
        wdbVar.F = this.V;
        wdbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            wdbVar.o0 = new File(str8);
        }
        wdbVar.p0 = this.Y;
        wdbVar.q0 = this.Z;
        wdbVar.r0 = this.a0;
        wdbVar.s0 = this.b0;
        wdbVar.t0 = this.c0;
        wdbVar.u0 = this.d0;
        wdbVar.P = this.e0;
        wdbVar.v0 = this.f0;
        wdbVar.J0 = this.g0;
        wdbVar.K0 = this.h0;
        wdbVar.L0 = this.i0;
        wdbVar.S = this.j0;
        int i2 = okc.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                okc okcVar = (okc) obj;
                wdb wdbVar2 = new wdb();
                wdbVar2.K = okcVar.b;
                wdbVar2.Y = okcVar.c;
                wdbVar2.L = new File(okcVar.d);
                wdbVar2.P = okcVar.e;
                wdbVar2.U = okcVar.i;
                wdbVar2.X = okcVar.f;
                wdbVar2.V = okcVar.j;
                wdbVar2.W = okcVar.k;
                wdbVar2.k0 = okcVar.l;
                wdbVar2.l0 = okcVar.m;
                wdbVar2.h0 = okcVar.o;
                arrayList.add(wdbVar2);
            }
        }
        wdbVar.T = arrayList;
        return wdbVar;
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
                ((nkc) arrayList4.get(i5)).b(nativeByteBuffer, true);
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
        os6 os6Var = this.E;
        if (os6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(os6Var.a);
            nativeByteBuffer.writeFloat(os6Var.b);
            nativeByteBuffer.writeFloat(os6Var.c);
            nativeByteBuffer.writeFloat(os6Var.d);
            nativeByteBuffer.writeFloat(os6Var.e);
            nativeByteBuffer.writeFloat(os6Var.f);
            nativeByteBuffer.writeFloat(os6Var.g);
            nativeByteBuffer.writeInt32(os6Var.h);
            nativeByteBuffer.writeInt32(os6Var.i);
            nativeByteBuffer.writeFloat(os6Var.j);
            nativeByteBuffer.writeFloat(os6Var.k);
            nativeByteBuffer.writeFloat(os6Var.l);
            nativeByteBuffer.writeFloat(os6Var.m);
            nativeByteBuffer.writeInt32(os6Var.n);
            nativeByteBuffer.writeFloat(os6Var.o);
            kx4 kx4Var = os6Var.p;
            ((zd8) kx4Var.b).d(nativeByteBuffer);
            ((zd8) kx4Var.c).d(nativeByteBuffer);
            ((zd8) kx4Var.d).d(nativeByteBuffer);
            ((zd8) kx4Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(os6Var.q);
            if (os6Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(os6Var.r.x);
                nativeByteBuffer.writeFloat(os6Var.r.y);
            }
            nativeByteBuffer.writeFloat(os6Var.s);
            nativeByteBuffer.writeFloat(os6Var.t);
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
        sm2 sm2Var = this.j0;
        if (sm2Var != null && sm2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(sm2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((okc) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        es6 es6Var = this.o;
        if (es6Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            es6Var.serializeToStream(nativeByteBuffer);
        }
        TLRPC.InputDocument inputDocument = this.P;
        if (inputDocument == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            inputDocument.serializeToStream(nativeByteBuffer);
        }
    }

    public bt3(wdb wdbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = wdbVar.b;
        this.b = wdbVar.d;
        File file = wdbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = wdbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = wdbVar.K;
        File file3 = wdbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = wdbVar.M;
        this.h = wdbVar.Y;
        float f = wdbVar.Z;
        long j = wdbVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = wdbVar.a0 * f2;
        this.k = wdbVar.Q;
        this.l = wdbVar.R;
        this.m = wdbVar.k0;
        this.n = wdbVar.l0;
        this.o = wdbVar.m0;
        this.p = wdbVar.i0;
        this.q = wdbVar.j0;
        this.r = j;
        wdbVar.n0.getValues(fArr);
        this.t = wdbVar.A0;
        this.u = wdbVar.B0;
        CharSequence[] charSequenceArr = {wdbVar.C0};
        this.w = wdbVar.D0 ? iw6.d0(wdbVar.a).Y(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(wdbVar.F0);
        File file4 = wdbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = wdbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = wdbVar.S0;
        this.B = wdbVar.T0;
        this.C = wdbVar.U0;
        File file6 = wdbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = wdbVar.a1;
        this.F = wdbVar.I0;
        this.M = wdbVar.w;
        this.N = wdbVar.x;
        this.O = wdbVar.y;
        this.P = wdbVar.z;
        this.Q = wdbVar.A;
        this.R = wdbVar.B;
        this.S = wdbVar.C;
        this.T = wdbVar.D;
        this.U = wdbVar.E;
        this.V = wdbVar.F;
        this.W = wdbVar.G;
        File file7 = wdbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = wdbVar.p0;
        this.Z = wdbVar.q0;
        this.a0 = wdbVar.r0;
        this.b0 = wdbVar.s0;
        this.c0 = wdbVar.t0;
        this.d0 = wdbVar.u0;
        this.e0 = wdbVar.P;
        this.f0 = wdbVar.v0;
        this.g0 = wdbVar.J0;
        this.h0 = wdbVar.K0;
        this.i0 = wdbVar.L0;
        this.j0 = wdbVar.S;
        this.k0 = okc.a(wdbVar);
    }
}
