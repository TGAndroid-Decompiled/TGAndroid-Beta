package defpackage;

import android.graphics.PointF;
import android.text.SpannableString;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class pw3 {
    public final long A;
    public final ArrayList B;
    public final ArrayList C;
    public final String D;
    public final r07 E;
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
    public final po2 j0;
    public final int k;
    public final ArrayList k0;
    public final int l;
    public final int m;
    public final int n;
    public final h07 o;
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

    public pw3(NativeByteBuffer nativeByteBuffer) {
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
                            this.B.add(new zxc(nativeByteBuffer, true, true));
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
                                r07 r07Var = new r07();
                                this.E = r07Var;
                                r07Var.a = nativeByteBuffer.readFloat(true);
                                r07Var.b = nativeByteBuffer.readFloat(true);
                                r07Var.c = nativeByteBuffer.readFloat(true);
                                r07Var.d = nativeByteBuffer.readFloat(true);
                                r07Var.e = nativeByteBuffer.readFloat(true);
                                r07Var.f = nativeByteBuffer.readFloat(true);
                                r07Var.g = nativeByteBuffer.readFloat(true);
                                r07Var.h = nativeByteBuffer.readInt32(true);
                                r07Var.i = nativeByteBuffer.readInt32(true);
                                r07Var.j = nativeByteBuffer.readFloat(true);
                                r07Var.k = nativeByteBuffer.readFloat(true);
                                r07Var.l = nativeByteBuffer.readFloat(true);
                                r07Var.m = nativeByteBuffer.readFloat(true);
                                r07Var.n = nativeByteBuffer.readInt32(true);
                                r07Var.o = nativeByteBuffer.readFloat(true);
                                u25 u25Var = r07Var.p;
                                ((ho8) u25Var.b).c(nativeByteBuffer);
                                ((ho8) u25Var.c).c(nativeByteBuffer);
                                ((ho8) u25Var.d).c(nativeByteBuffer);
                                ((ho8) u25Var.e).c(nativeByteBuffer);
                                r07Var.q = nativeByteBuffer.readFloat(true);
                                if (nativeByteBuffer.readInt32(true) == 1450380236) {
                                    r07Var.r = null;
                                } else {
                                    PointF pointF = r07Var.r;
                                    if (pointF == null) {
                                        pointF = new PointF();
                                        r07Var.r = pointF;
                                    }
                                    pointF.x = nativeByteBuffer.readFloat(true);
                                    r07Var.r.y = nativeByteBuffer.readFloat(true);
                                }
                                r07Var.s = nativeByteBuffer.readFloat(true);
                                r07Var.t = nativeByteBuffer.readFloat(true);
                            }
                            if (nativeByteBuffer.remaining() >= 4) {
                                this.F = nativeByteBuffer.readInt32(true);
                            }
                            if (nativeByteBuffer.remaining() > 0) {
                                if (nativeByteBuffer.readInt32(true) == 481674261) {
                                    nativeByteBuffer.readInt32(true);
                                } else {
                                    cq4.i("Vector magic in StoryDraft parse error (5)");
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
                                this.j0 = new po2(nativeByteBuffer.readString(true));
                                this.k0 = new ArrayList();
                                for (int i6 = 0; i6 < this.j0.e.size(); i6++) {
                                    ayc aycVar = new ayc();
                                    aycVar.readParams(nativeByteBuffer, true);
                                    aycVar.r = (oo2) this.j0.e.get(i6);
                                    this.k0.add(aycVar);
                                }
                            }
                            if (nativeByteBuffer.remaining() > 0 && nativeByteBuffer.readInt32(true) == 1151577037) {
                                h07 h07Var = new h07();
                                this.o = h07Var;
                                h07Var.readParams(nativeByteBuffer, true);
                            }
                            if (nativeByteBuffer.remaining() > 0 && (readInt32 = nativeByteBuffer.readInt32(true)) == 448771445) {
                                this.P = TLRPC.InputDocument.TLdeserialize(nativeByteBuffer, readInt32, true);
                                return;
                            }
                            return;
                        }
                        cq4.i("Vector magic in StoryDraft parse error (4)");
                        throw null;
                    }
                    cq4.i("Vector magic in StoryDraft parse error (3)");
                    throw null;
                }
                cq4.i("Vector magic in StoryDraft parse error (2)");
                throw null;
            }
            cq4.i("Vector magic in StoryDraft parse error (1)");
            throw null;
        }
        cq4.i("StoryDraft parse error");
        throw null;
    }

    public final aqb a() {
        aqb aqbVar = new aqb();
        aqbVar.b = this.a;
        aqbVar.c = true;
        aqbVar.d = this.b;
        String str = this.c;
        if (!TextUtils.isEmpty(str)) {
            aqbVar.O0 = new File(str);
        }
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            aqbVar.N0 = new File(str2);
        }
        aqbVar.K = this.e;
        String str3 = this.f;
        if (str3 != null) {
            aqbVar.L = new File(str3);
        }
        aqbVar.M = this.g;
        aqbVar.Y = this.h;
        long j = this.r;
        aqbVar.h0 = j;
        if (j > 0) {
            float f = (float) j;
            aqbVar.Z = ((float) this.i) / f;
            aqbVar.a0 = ((float) this.j) / f;
        } else {
            aqbVar.Z = 0.0f;
            aqbVar.a0 = 1.0f;
        }
        aqbVar.Q = this.k;
        aqbVar.R = this.l;
        aqbVar.k0 = this.m;
        aqbVar.l0 = this.n;
        aqbVar.m0 = this.o;
        aqbVar.i0 = this.p;
        aqbVar.j0 = this.q;
        aqbVar.n0.setValues(this.s);
        aqbVar.A0 = this.t;
        aqbVar.B0 = this.u;
        ArrayList arrayList = null;
        String str4 = this.v;
        int i = 0;
        if (str4 != null) {
            SpannableString spannableString = new SpannableString(str4);
            if (j6c.i2 == null) {
                j6c.M();
            }
            CharSequence m = m14.m(spannableString, j6c.i2.getFontMetricsInt(), true, null, 0);
            ug7.b(m, this.w, true, false, true, false, 0);
            aqbVar.C0 = ug7.H5(m, this.w, j6c.i2.getFontMetricsInt(), false);
        } else {
            aqbVar.C0 = "";
        }
        ArrayList arrayList2 = aqbVar.F0;
        arrayList2.clear();
        arrayList2.addAll(this.x);
        String str5 = this.y;
        if (str5 != null) {
            aqbVar.P0 = new File(str5);
        }
        String str6 = this.z;
        if (str6 != null) {
            aqbVar.R0 = new File(str6);
        }
        aqbVar.S0 = this.A;
        aqbVar.T0 = this.B;
        aqbVar.U0 = this.C;
        String str7 = this.D;
        if (str7 != null) {
            aqbVar.Z0 = new File(str7);
        }
        aqbVar.a1 = this.E;
        aqbVar.I0 = this.F;
        aqbVar.g = this.G;
        aqbVar.f = this.H;
        aqbVar.e = this.I;
        aqbVar.J = this.L;
        aqbVar.I = this.K;
        aqbVar.H = this.J;
        aqbVar.w = this.M;
        aqbVar.x = this.N;
        aqbVar.y = this.O;
        aqbVar.z = this.P;
        aqbVar.A = this.Q;
        aqbVar.B = this.R;
        aqbVar.C = this.S;
        aqbVar.D = this.T;
        aqbVar.E = this.U;
        aqbVar.F = this.V;
        aqbVar.G = this.W;
        String str8 = this.X;
        if (str8 != null) {
            aqbVar.o0 = new File(str8);
        }
        aqbVar.p0 = this.Y;
        aqbVar.q0 = this.Z;
        aqbVar.r0 = this.a0;
        aqbVar.s0 = this.b0;
        aqbVar.t0 = this.c0;
        aqbVar.u0 = this.d0;
        aqbVar.P = this.e0;
        aqbVar.v0 = this.f0;
        aqbVar.J0 = this.g0;
        aqbVar.K0 = this.h0;
        aqbVar.L0 = this.i0;
        aqbVar.S = this.j0;
        int i2 = ayc.C;
        ArrayList arrayList3 = this.k0;
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            int size = arrayList3.size();
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                ayc aycVar = (ayc) obj;
                aqb aqbVar2 = new aqb();
                aqbVar2.K = aycVar.b;
                aqbVar2.Y = aycVar.c;
                aqbVar2.L = new File(aycVar.d);
                aqbVar2.P = aycVar.e;
                aqbVar2.U = aycVar.i;
                aqbVar2.X = aycVar.f;
                aqbVar2.V = aycVar.j;
                aqbVar2.W = aycVar.k;
                aqbVar2.k0 = aycVar.l;
                aqbVar2.l0 = aycVar.m;
                aqbVar2.h0 = aycVar.o;
                arrayList.add(aqbVar2);
            }
        }
        aqbVar.T = arrayList;
        return aqbVar;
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
                ((zxc) arrayList4.get(i5)).b(nativeByteBuffer, true);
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
        r07 r07Var = this.E;
        if (r07Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            nativeByteBuffer.writeInt32(-1318387530);
            nativeByteBuffer.writeFloat(r07Var.a);
            nativeByteBuffer.writeFloat(r07Var.b);
            nativeByteBuffer.writeFloat(r07Var.c);
            nativeByteBuffer.writeFloat(r07Var.d);
            nativeByteBuffer.writeFloat(r07Var.e);
            nativeByteBuffer.writeFloat(r07Var.f);
            nativeByteBuffer.writeFloat(r07Var.g);
            nativeByteBuffer.writeInt32(r07Var.h);
            nativeByteBuffer.writeInt32(r07Var.i);
            nativeByteBuffer.writeFloat(r07Var.j);
            nativeByteBuffer.writeFloat(r07Var.k);
            nativeByteBuffer.writeFloat(r07Var.l);
            nativeByteBuffer.writeFloat(r07Var.m);
            nativeByteBuffer.writeInt32(r07Var.n);
            nativeByteBuffer.writeFloat(r07Var.o);
            u25 u25Var = r07Var.p;
            ((ho8) u25Var.b).d(nativeByteBuffer);
            ((ho8) u25Var.c).d(nativeByteBuffer);
            ((ho8) u25Var.d).d(nativeByteBuffer);
            ((ho8) u25Var.e).d(nativeByteBuffer);
            nativeByteBuffer.writeFloat(r07Var.q);
            if (r07Var.r == null) {
                nativeByteBuffer.writeInt32(1450380236);
            } else {
                nativeByteBuffer.writeInt32(-559038737);
                nativeByteBuffer.writeFloat(r07Var.r.x);
                nativeByteBuffer.writeFloat(r07Var.r.y);
            }
            nativeByteBuffer.writeFloat(r07Var.s);
            nativeByteBuffer.writeFloat(r07Var.t);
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
        po2 po2Var = this.j0;
        if (po2Var != null && po2Var.e.size() > 1 && (arrayList = this.k0) != null && arrayList.size() > 1) {
            nativeByteBuffer.writeInt32(-559038737);
            nativeByteBuffer.writeString(po2Var.a);
            int size5 = arrayList.size();
            while (i < size5) {
                Object obj = arrayList.get(i);
                i++;
                ((ayc) obj).serializeToStream(nativeByteBuffer);
            }
        } else {
            nativeByteBuffer.writeInt32(1450380236);
        }
        h07 h07Var = this.o;
        if (h07Var == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            h07Var.serializeToStream(nativeByteBuffer);
        }
        TLRPC.InputDocument inputDocument = this.P;
        if (inputDocument == null) {
            nativeByteBuffer.writeInt32(1450380236);
        } else {
            inputDocument.serializeToStream(nativeByteBuffer);
        }
    }

    public pw3(aqb aqbVar) {
        float[] fArr = new float[9];
        this.s = fArr;
        ArrayList arrayList = new ArrayList();
        this.x = arrayList;
        this.V = 1.0f;
        this.W = 1.0f;
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.a = aqbVar.b;
        this.b = aqbVar.d;
        File file = aqbVar.O0;
        this.c = file == null ? "" : file.toString();
        File file2 = aqbVar.N0;
        this.d = file2 == null ? "" : file2.toString();
        this.e = aqbVar.K;
        File file3 = aqbVar.L;
        this.f = file3 == null ? "" : file3.toString();
        this.g = aqbVar.M;
        this.h = aqbVar.Y;
        float f = aqbVar.Z;
        long j = aqbVar.h0;
        float f2 = (float) j;
        this.i = f * f2;
        this.j = aqbVar.a0 * f2;
        this.k = aqbVar.Q;
        this.l = aqbVar.R;
        this.m = aqbVar.k0;
        this.n = aqbVar.l0;
        this.o = aqbVar.m0;
        this.p = aqbVar.i0;
        this.q = aqbVar.j0;
        this.r = j;
        aqbVar.n0.getValues(fArr);
        this.t = aqbVar.A0;
        this.u = aqbVar.B0;
        CharSequence[] charSequenceArr = {aqbVar.C0};
        this.w = aqbVar.D0 ? l47.d0(aqbVar.a).Y(charSequenceArr, true, true) : null;
        CharSequence charSequence = charSequenceArr[0];
        this.v = charSequence == null ? "" : charSequence.toString();
        arrayList.addAll(aqbVar.F0);
        File file4 = aqbVar.P0;
        this.y = file4 == null ? "" : file4.toString();
        File file5 = aqbVar.R0;
        this.z = file5 == null ? "" : file5.toString();
        this.A = aqbVar.S0;
        this.B = aqbVar.T0;
        this.C = aqbVar.U0;
        File file6 = aqbVar.Z0;
        this.D = file6 != null ? file6.toString() : "";
        this.E = aqbVar.a1;
        this.F = aqbVar.I0;
        this.M = aqbVar.w;
        this.N = aqbVar.x;
        this.O = aqbVar.y;
        this.P = aqbVar.z;
        this.Q = aqbVar.A;
        this.R = aqbVar.B;
        this.S = aqbVar.C;
        this.T = aqbVar.D;
        this.U = aqbVar.E;
        this.V = aqbVar.F;
        this.W = aqbVar.G;
        File file7 = aqbVar.o0;
        this.X = file7 != null ? file7.getAbsolutePath() : null;
        this.Y = aqbVar.p0;
        this.Z = aqbVar.q0;
        this.a0 = aqbVar.r0;
        this.b0 = aqbVar.s0;
        this.c0 = aqbVar.t0;
        this.d0 = aqbVar.u0;
        this.e0 = aqbVar.P;
        this.f0 = aqbVar.v0;
        this.g0 = aqbVar.J0;
        this.h0 = aqbVar.K0;
        this.i0 = aqbVar.L0;
        this.j0 = aqbVar.S;
        this.k0 = ayc.a(aqbVar);
    }
}
