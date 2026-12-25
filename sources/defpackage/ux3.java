package defpackage;

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class ux3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final n17 E;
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
    public final pp2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final d17 o;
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

    public ux3(NativeByteBuffer nativeByteBuffer) {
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
                            this.B.add(new zyc(nativeByteBuffer, true, true));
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
                                n17 n17Var = new n17();
                                this.E = n17Var;
                                n17Var.a = nativeByteBuffer.readFloat(true);
                                n17Var.b = nativeByteBuffer.readFloat(true);
                                n17Var.c = nativeByteBuffer.readFloat(true);
                                n17Var.d = nativeByteBuffer.readFloat(true);
                                n17Var.e = nativeByteBuffer.readFloat(true);
                                n17Var.f = nativeByteBuffer.readFloat(true);
                                n17Var.g = nativeByteBuffer.readFloat(true);
                                n17Var.h = nativeByteBuffer.readInt32(true);
                                n17Var.i = nativeByteBuffer.readInt32(true);
                                n17Var.j = nativeByteBuffer.readFloat(true);
                                n17Var.k = nativeByteBuffer.readFloat(true);
                                n17Var.l = nativeByteBuffer.readFloat(true);
                                n17Var.m = nativeByteBuffer.readFloat(true);
                                n17Var.n = nativeByteBuffer.readInt32(true);
                                n17Var.o = nativeByteBuffer.readFloat(true);
                                w35 w35Var = n17Var.p;
                                ((to8) w35Var.b).c(nativeByteBuffer);
                                ((to8) w35Var.c).c(nativeByteBuffer);
                                ((to8) w35Var.d).c(nativeByteBuffer);
                                ((to8) w35Var.e).c(nativeByteBuffer);
                                n17Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    n17Var.r = null;
                                } else {
                                    PointF pointF = n17Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        n17Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    n17Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                n17Var.s = nativeByteBuffer.readFloat(true);
                                n17Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    hr4.g("Vector magic in StoryDraft parse error (5)");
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
                                int readInt328 = nativeByteBuffer.readInt32(true);
                                if (readInt328 != 1450380236) {
                                    this.i0 = TLRPC.InputMedia.TLdeserialize(nativeByteBuffer, readInt328, true);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == -559038737) {
                                this.j0 = new pp2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i6 = 0; i6 < this.j0.e.size(); i6++) {
                                    azc azcVar = new azc();
                                    azcVar.readParams(nativeByteBuffer, true);
                                    azcVar.r = (op2) this.j0.e.get(i6);
                                    this.k0.add(azcVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                d17 d17Var = new d17();
                                this.o = d17Var;
                                d17Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        hr4.g("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    hr4.g("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                hr4.g("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            hr4.g("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        hr4.g("StoryDraft parse error");
        throw null;
    }

    public final crb a() {
        crb crbVar = new crb();
        crbVar.b = this.a;
        crbVar.c = true;
        crbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            crbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            crbVar.N0 = new File(str2);
        }
        crbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            crbVar.L = new File(str3);
        }
        crbVar.M = this.g;
        crbVar.Y = this.h;
        long j = this.r;
        crbVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            crbVar.Z = ((float) this.i) / f;
            crbVar.a0 = ((float) this.j) / f;
        } else {
            crbVar.Z = 0.0f;
            crbVar.a0 = 1.0f;
        }
        crbVar.Q = this.k;
        crbVar.R = this.l;
        crbVar.k0 = this.m;
        crbVar.l0 = this.n;
        crbVar.m0 = this.o;
        crbVar.i0 = this.p;
        crbVar.j0 = this.q;
        crbVar.n0.setValues(this.s);
        crbVar.A0 = this.t;
        crbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (d7c.i2 == null) {
                d7c.N();
            }
            CharSequence m = s24.m(spannableString, d7c.i2.getFontMetricsInt(), true, null, 0);
            qh7.b(m, this.w, true, false, true, false, 0);
            crbVar.C0 = qh7.O5(m, this.w, d7c.i2.getFontMetricsInt(), false);
        } else {
            crbVar.C0 = "";
        }
        ArrayList arrayList2 = crbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            crbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            crbVar.R0 = new File(str6);
        }
        crbVar.S0 = this.A;
        crbVar.T0 = this.B;
        crbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            crbVar.Z0 = new File(str7);
        }
        crbVar.a1 = this.E;
        crbVar.I0 = this.F;
        crbVar.g = this.G;
        crbVar.f = this.H;
        crbVar.e = this.I;
        crbVar.J = this.L;
        crbVar.I = this.K;
        crbVar.H = this.J;
        crbVar.w = this.M;
        crbVar.x = this.N;
        crbVar.y = this.O;
        crbVar.z = this.P;
        crbVar.A = this.Q;
        crbVar.B = this.R;
        crbVar.C = this.S;
        crbVar.D = this.T;
        crbVar.E = this.U;
        crbVar.F = this.V;
        crbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            crbVar.o0 = new File(str8);
        }
        crbVar.p0 = this.Y;
        crbVar.q0 = this.Z;
        crbVar.r0 = this.a0;
        crbVar.s0 = this.b0;
        crbVar.t0 = this.c0;
        crbVar.u0 = this.d0;
        crbVar.P = this.e0;
        crbVar.v0 = this.f0;
        crbVar.J0 = this.g0;
        crbVar.K0 = this.h0;
        crbVar.L0 = this.i0;
        crbVar.S = this.j0;
        int i2 = azc.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                azc azcVar = (azc) obj;
                crb crbVar2 = new crb();
                crbVar2.K = azcVar.b;
                crbVar2.Y = azcVar.c;
                crbVar2.L = new File(azcVar.d);
                crbVar2.P = azcVar.e;
                crbVar2.U = azcVar.i;
                crbVar2.X = azcVar.f;
                crbVar2.V = azcVar.j;
                crbVar2.W = azcVar.k;
                crbVar2.k0 = azcVar.l;
                crbVar2.l0 = azcVar.m;
                crbVar2.h0 = azcVar.o;
                arrayList.add(crbVar2);
            }
        }
        crbVar.T = arrayList;
        return crbVar;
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
                ((zyc) arrayList4.get(i5)).b(nativeByteBuffer, true);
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
        n17 n17Var = this.E;
        if (n17Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(n17Var.a);
            nativeByteBuffer.writeFloat(n17Var.b);
            nativeByteBuffer.writeFloat(n17Var.c);
            nativeByteBuffer.writeFloat(n17Var.d);
            nativeByteBuffer.writeFloat(n17Var.e);
            nativeByteBuffer.writeFloat(n17Var.f);
            nativeByteBuffer.writeFloat(n17Var.g);
            nativeByteBuffer.writeInt32(n17Var.h);
            nativeByteBuffer.writeInt32(n17Var.i);
            nativeByteBuffer.writeFloat(n17Var.j);
            nativeByteBuffer.writeFloat(n17Var.k);
            nativeByteBuffer.writeFloat(n17Var.l);
            nativeByteBuffer.writeFloat(n17Var.m);
            nativeByteBuffer.writeInt32(n17Var.n);
            nativeByteBuffer.writeFloat(n17Var.o);
            w35 w35Var = n17Var.p;
            ((to8) w35Var.b).d(nativeByteBuffer);
            ((to8) w35Var.c).d(nativeByteBuffer);
            ((to8) w35Var.d).d(nativeByteBuffer);
            ((to8) w35Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(n17Var.q);
            if (n17Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(n17Var.r.x);
                nativeByteBuffer.writeFloat(n17Var.r.y);
            }
            nativeByteBuffer.writeFloat(n17Var.s);
            nativeByteBuffer.writeFloat(n17Var.t);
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
        pp2 pp2Var = this.j0;
        if (pp2Var != null && pp2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(pp2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((azc) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        d17 d17Var = this.o;
        if (d17Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            d17Var.serializeToStream(nativeByteBuffer);
        }
        TLRPC.InputDocument inputDocument = this.P;
        if (inputDocument == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            inputDocument.serializeToStream(nativeByteBuffer);
        }
    }

    public ux3(crb crbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = crbVar.b;
        this.b = crbVar.d;
        File file = crbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = crbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = crbVar.K;
        File file3 = crbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = crbVar.M;
        this.h = crbVar.Y;
        float f = crbVar.Z;
        long j = crbVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = crbVar.a0 * f2;
        this.k = crbVar.Q;
        this.l = crbVar.R;
        this.m = crbVar.k0;
        this.n = crbVar.l0;
        this.o = crbVar.m0;
        this.p = crbVar.i0;
        this.q = crbVar.j0;
        this.r = j;
        crbVar.n0.getValues(fArr);
        this.t = crbVar.A0;
        this.u = crbVar.B0;
        CharSequence[] charSequenceArr = {crbVar.C0};
        this.w = crbVar.D0 ? i57.e0(crbVar.a).Z(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(crbVar.F0);
        File file4 = crbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = crbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = crbVar.S0;
        this.B = crbVar.T0;
        this.C = crbVar.U0;
        File file6 = crbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = crbVar.a1;
        this.F = crbVar.I0;
        this.M = crbVar.w;
        this.N = crbVar.x;
        this.O = crbVar.y;
        this.P = crbVar.z;
        this.Q = crbVar.A;
        this.R = crbVar.B;
        this.S = crbVar.C;
        this.T = crbVar.D;
        this.U = crbVar.E;
        this.V = crbVar.F;
        this.W = crbVar.G;
        File file7 = crbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = crbVar.p0;
        this.Z = crbVar.q0;
        this.a0 = crbVar.r0;
        this.b0 = crbVar.s0;
        this.c0 = crbVar.t0;
        this.d0 = crbVar.u0;
        this.e0 = crbVar.P;
        this.f0 = crbVar.v0;
        this.g0 = crbVar.J0;
        this.h0 = crbVar.K0;
        this.i0 = crbVar.L0;
        this.j0 = crbVar.S;
        this.k0 = azc.a(crbVar);
    }
}
