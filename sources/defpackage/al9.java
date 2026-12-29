package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class al9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final rm E;
    public final rm F;
    public final rm G;
    public final rm H;
    public final rm I;
    public final sn J;
    public final sn K;
    public final sn L;
    public final sn M;
    public final sn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public ule T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public zk9[] a0;
    public float b0;
    public boolean c0;
    public uh6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public an t;
    public an u;
    public long v;
    public long w;
    public int x;
    public int y;
    public int z;
    public final RectF a = new RectF();
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(3);
    public final Matrix d = new Matrix();
    public final float[] e = new float[8];
    private final Path f = new Path();
    public final Paint g = new Paint();
    public int q = 0;
    public float r = 1.0f;

    public al9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ge(this, (byte) 14));
        }
        i63 i63Var = i63.h;
        this.E = new rm(view, 400L, i63Var, 0);
        this.F = new rm(view, 400L, i63Var, 0);
        this.G = new rm(view, 400L, i63Var, 0);
        this.H = new rm(view, 400L, i63Var, 0);
        this.I = new rm(view, 400L, i63Var, 0);
        this.J = new sn(view, 0L, 400L, i63Var);
        this.K = new sn(view, 0L, 400L, i63Var);
        this.L = new sn(view, 0L, 440L, i63Var);
        this.M = new sn(view, 0L, 320L, i63Var);
        this.N = new sn(view, 0L, 320L, i63Var);
    }

    public final int a(dc7 dc7Var, k2d k2dVar, bxb bxbVar, ule uleVar, int i) {
        boolean o;
        boolean z;
        rm rmVar;
        ArrayList<Integer> arrayList;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        zhc zhcVar;
        dc7 dc7Var2;
        TLRPC.Message message2;
        int F;
        k2d k2dVar2;
        zhc zhcVar2;
        ukc ukcVar;
        int i2;
        TLRPC.PeerColor peerColor;
        TLRPC.Message message3;
        TLRPC.PeerColor peerColor2;
        zhc zhcVar3;
        int u0;
        TLRPC.Message message4;
        int i3;
        float f;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        k2d k2dVar3 = k2dVar;
        this.R = false;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        if (dc7Var != null && !dc7Var.c4() && i != 2 && (tL_peerColorCollectible = dc7Var.g1) != null) {
            return l(dc7Var, tL_peerColorCollectible, uleVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (dc7Var != null && dc7Var.E4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        rm rmVar2 = this.I;
        float f2 = 0.1f;
        if (dc7Var == null) {
            this.R = true;
            this.S = i;
            this.T = uleVar;
            this.U = ane.b;
            this.j = false;
            this.i = false;
            int u02 = yle.u0(yle.Fd, uleVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = yle.q1(f, u02);
            this.C = h();
            int u03 = yle.u0(yle.Hd, uleVar);
            this.y = u03;
            return rmVar2.a(u03, false);
        }
        int i4 = dc7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        k2d k2dVar4 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i == 4 && (message4 = dc7Var.k) != null && dc7.s1(message4) != null && (dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = dc7.s1(dc7Var.k).user_id;
            if (j != 0) {
                k2dVar4 = mk7.w1(i4).b2(Long.valueOf(j));
            }
            k2d k2dVar5 = k2dVar4;
            if (!dc7Var.c4() && i != 2 && k2dVar5 != null) {
                TLRPC.PeerColor peerColor3 = k2dVar5.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor3, uleVar);
                }
            }
            if (k2dVar5 != null) {
                i3 = faf.f(k2dVar5);
                rmVar = rmVar2;
                this.v = faf.g(k2dVar5);
            } else {
                rmVar = rmVar2;
                i3 = 0;
            }
            m(dc7Var, i3, uleVar);
            this.x = yle.q1(0.1f, this.z);
            this.y = this.z;
        } else {
            rmVar = rmVar2;
            if (i != 0 && (dc7Var.e1 >= 0 || (dc7Var.k != null && (((dc7Var.D3() || gj3.B(dc7.E0(dc7Var.k))) && k2dVar3 != null) || ((dc7Var.B3() && bxbVar != null) || (((message3 = dc7Var.k) != null && (zhcVar3 = message3.fwd_from) != null && zhcVar3.from_id != null) || (dc7Var.E4() && (peerColor2 = dc7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = dc7Var.e1;
                if (i5 < 0) {
                    if (dc7Var.E4() && (peerColor = dc7Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = dc7Var.k;
                        if (message5 != null && (zhcVar2 = message5.fwd_from) != null && (ukcVar = zhcVar2.from_id) != null) {
                            long n = gj3.n(ukcVar);
                            i2 = 5;
                            if (n < 0) {
                                bxb O0 = mk7.w1(i4).O0(Long.valueOf(-n));
                                if (!dc7Var.c4() && i != 2 && O0 != null) {
                                    TLRPC.PeerColor peerColor4 = O0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor4, uleVar);
                                    }
                                }
                                if (O0 != null) {
                                    i2 = qe2.F(O0);
                                }
                                if (i == 3) {
                                    this.v = qe2.G(O0);
                                }
                            } else {
                                k2d b2 = mk7.w1(i4).b2(Long.valueOf(n));
                                if (!dc7Var.c4() && i != 2 && b2 != null) {
                                    TLRPC.PeerColor peerColor5 = b2.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor5, uleVar);
                                    }
                                }
                                if (b2 != null) {
                                    i2 = faf.f(b2);
                                }
                                if (i == 3) {
                                    this.v = faf.g(b2);
                                }
                            }
                        } else if (gj3.B(dc7.E0(message5)) && k2dVar3 != null) {
                            if (dc7Var.c4()) {
                                k2dVar2 = t9f.h(i4).f();
                            } else {
                                k2dVar2 = k2dVar3;
                            }
                            if (k2dVar2 != null) {
                                k2dVar3 = k2dVar2;
                            }
                            if (!dc7Var.c4() && i != 2) {
                                TLRPC.PeerColor peerColor6 = k2dVar3.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor6, uleVar);
                                }
                            }
                            i5 = faf.f(k2dVar3);
                            if (i == 3) {
                                this.v = faf.g(k2dVar3);
                            }
                        } else if (dc7Var.D3() && k2dVar3 != null) {
                            if (!dc7Var.c4() && i != 2) {
                                TLRPC.PeerColor peerColor7 = k2dVar3.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor7, uleVar);
                                }
                            }
                            i5 = faf.f(k2dVar3);
                            if (i == 3) {
                                this.v = faf.g(k2dVar3);
                            }
                        } else if (dc7Var.B3() && bxbVar != null) {
                            if (!dc7Var.c4() && i != 2) {
                                TLRPC.PeerColor peerColor8 = bxbVar.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor8, uleVar);
                                }
                            }
                            if (bxbVar.signature_profiles) {
                                long d1 = dc7Var.d1();
                                if (d1 >= 0) {
                                    k2d b22 = mk7.w1(i4).b2(Long.valueOf(d1));
                                    F = faf.f(b22);
                                    if (i == 3) {
                                        this.v = faf.g(b22);
                                    }
                                } else {
                                    bxb O02 = mk7.w1(i4).O0(Long.valueOf(-d1));
                                    F = qe2.F(O02);
                                    if (i == 3) {
                                        this.v = qe2.G(O02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = qe2.F(bxbVar);
                                if (i == 3) {
                                    this.v = qe2.G(bxbVar);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(dc7Var, i5, uleVar);
                this.x = yle.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (dc7Var.e1 >= 0 || ((message = dc7Var.k) != null && dc7Var.C != null && (messageReplyHeader = message.reply_to) != null && (((zhcVar = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(zhcVar.from_name)) && (message2 = (dc7Var2 = dc7Var.C).k) != null && message2.from_id != null && (dc7Var2.D3() || gj3.B(dc7.E0(dc7Var.k)) || dc7Var.C.B3()))))) {
                int i6 = dc7Var.e1;
                if (i6 < 0) {
                    boolean B = gj3.B(dc7.E0(dc7Var.C.k));
                    dc7 dc7Var3 = dc7Var.C;
                    if (B) {
                        if (dc7Var3.c4()) {
                            k2dVar3 = t9f.h(dc7Var.C.K1).f();
                        }
                        if (k2dVar3 != null) {
                            i6 = faf.f(k2dVar3);
                            this.v = faf.g(k2dVar3);
                        }
                        i6 = 0;
                    } else if (dc7Var3.D3()) {
                        k2d b23 = mk7.w1(i4).b2(Long.valueOf(dc7Var.C.k.from_id.user_id));
                        if (!dc7Var.c4() && i != 2 && b23 != null) {
                            TLRPC.PeerColor peerColor9 = b23.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor9, uleVar);
                            }
                        }
                        if (b23 != null) {
                            TLRPC.PeerColor peerColor10 = b23.color;
                            if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor10;
                            }
                        }
                        if (b23 != null) {
                            i6 = faf.f(b23);
                            this.v = faf.g(b23);
                        }
                        i6 = 0;
                    } else {
                        if (dc7Var.C.B3()) {
                            bxb O03 = mk7.w1(i4).O0(Long.valueOf(dc7Var.C.k.from_id.channel_id));
                            if (!dc7Var.c4() && i != 2 && O03 != null) {
                                TLRPC.PeerColor peerColor11 = O03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(dc7Var, (TLRPC.TL_peerColorCollectible) peerColor11, uleVar);
                                }
                            }
                            if (O03 != null) {
                                TLRPC.PeerColor peerColor12 = O03.color;
                                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor12;
                                }
                            }
                            if (O03 != null) {
                                i6 = qe2.F(O03);
                                this.v = qe2.G(O03);
                            }
                        }
                        i6 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(dc7Var.C, i6, uleVar);
                if (tL_peerColorCollectible3 != null) {
                    if (o && (tL_peerColorCollectible3.flags & 2) != 0) {
                        arrayList = tL_peerColorCollectible3.dark_colors;
                    } else {
                        arrayList = tL_peerColorCollectible3.colors;
                    }
                    if (arrayList != null && arrayList.size() >= 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.i = z2;
                    if (arrayList != null && arrayList.size() >= 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.j = z3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = yle.q1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int u04 = yle.u0(yle.Fd, uleVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = yle.q1(0.1f, u04);
                this.y = yle.u0(yle.Hd, uleVar);
            }
        }
        if (dc7Var.f6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = yle.u0(yle.Id, uleVar);
        } else if (dc7Var.c4() || i == 2) {
            if (i == 2 && !dc7Var.c4()) {
                u0 = yle.u0(yle.Yk, uleVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                int i7 = yle.Lb;
                Integer x0 = yle.x0(i7, uleVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = yle.Mb;
                    }
                    u0 = yle.u0(i7, uleVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = yle.q1(0.2f, u0);
                this.A = yle.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = yle.q1(0.35f, u0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = yle.q1(f2, i8);
            int i9 = yle.Nb;
            this.y = yle.u0(i9, uleVar);
            if (apa.B0 && dc7Var.c4()) {
                this.x = so2.l(yle.u0(yle.Ia, uleVar), yle.y0(uleVar));
                this.y = yle.x0(i9, uleVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = dc7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        int i10 = (this.v > 0L ? 1 : (this.v == 0L ? 0 : -1));
        View view = this.D;
        if (i10 != 0 && this.t == null && view != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.t.a();
            }
        }
        an anVar = this.t;
        if (anVar != null && anVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.u.a();
            }
        }
        an anVar2 = this.u;
        if (anVar2 != null) {
            anVar2.j(this.w, true);
        }
        this.C = h();
        return rmVar.a(this.y, false);
    }

    public final void b() {
        al9 al9Var;
        if (this.R && this.U != ane.b) {
            try {
                al9Var = this;
            } catch (Exception e) {
                e = e;
                al9Var = this;
            }
            try {
                al9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                al9Var.R = false;
                ug4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(nm.M((int) Math.floor(apa.U0 / 3.0f)), nm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = nm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = nm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(nm.M((int) Math.floor(apa.U0 / 3.0f)), nm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        tm tmVar;
        float e;
        int i;
        an anVar;
        float f2;
        b();
        if (!z2) {
            int q1 = yle.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (pzh.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        an anVar2 = this.t;
        if (anVar2 != null) {
            if (!this.c0) {
                Drawable drawable = anVar2.f[0];
                if ((drawable instanceof cn) && (tmVar = ((cn) drawable).k) != null && tmVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new zk9[]{new zk9(4.0f, -6.33f, 1.0f, 1.0f), new zk9(30.0f, 3.0f, 0.78f, 0.9f), new zk9(46.0f, -17.0f, 0.6f, 0.6f), new zk9(69.66f, -0.666f, 0.87f, 0.7f), new zk9(98.0f, -12.6f, 1.03f, 0.3f), new zk9(51.0f, 24.0f, 1.0f, 0.5f), new zk9(6.33f, 20.0f, 0.77f, 0.7f), new zk9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new zk9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - nm.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= nm.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + nm.M(21.0f));
                        an anVar3 = this.u;
                        if (anVar3 != null) {
                            anVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            zk9[] zk9VarArr = this.a0;
                            if (i2 < zk9VarArr.length) {
                                if (i2 != 0 || (anVar = this.u) == null || this.w == 0) {
                                    anVar = this.t;
                                }
                                zk9 zk9Var = zk9VarArr[i2];
                                if (!zk9Var.e || z) {
                                    if (anVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    anVar.w = (int) (f2 * 255.0f * zk9Var.d * this.r);
                                    float M = max - nm.M(zk9Var.a);
                                    float M2 = nm.M(zk9Var.b) + min;
                                    float M3 = nm.M(10.0f) * zk9Var.c * e;
                                    anVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    anVar.draw(canvas);
                                }
                                i2++;
                            } else {
                                canvas.restore();
                                return;
                            }
                        }
                    }
                }
            }
            z3 = true;
            e = this.L.e(z3);
            if (e <= 0.0f) {
            }
        }
    }

    public final void f(android.graphics.Canvas r27, android.graphics.RectF r28, float r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        uh6 uh6Var;
        float max = Math.max(nm.M((int) Math.floor(apa.U0 / 3.0f)), nm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = nm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = nm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(nm.M((int) Math.floor(apa.U0 / 3.0f)), nm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((uh6Var = this.h) == null || !uh6Var.d())) {
            uh6 uh6Var2 = this.h;
            if (uh6Var2 != null) {
                uh6Var2.b = -1L;
                return;
            }
            return;
        }
        uh6 uh6Var3 = this.h;
        if (uh6Var3 == null) {
            uh6Var3 = new uh6();
            this.h = uh6Var3;
            uh6Var3.D = true;
            uh6Var3.t = 3.5f;
            uh6Var3.u = 0.5f;
        }
        uh6Var3.g(yle.q1(0.1f, this.z), yle.q1(0.3f, this.z), yle.q1(0.3f, this.z), yle.q1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(nm.M(1.0f));
        this.h.setAlpha((int) (f4 * 255.0f));
        this.h.draw(canvas);
        View view = this.D;
        if (view != null) {
            view.invalidate();
        }
    }

    public final int h() {
        if (this.V) {
            return this.A;
        }
        return this.z;
    }

    public final void i() {
        long currentTimeMillis = System.currentTimeMillis();
        float e = this.M.e(this.W);
        this.X = (((float) Math.min(30L, currentTimeMillis - this.Z)) * e) + this.X;
        this.Y = (((float) Math.min(30L, currentTimeMillis - this.Z)) * e) + this.Y;
        this.Z = currentTimeMillis;
    }

    public final void j(float f) {
        this.b0 = f;
    }

    public final void k() {
        this.F.a(this.z, true);
        this.G.a(this.A, true);
        this.J.g(this.i, true);
        this.I.a(this.y, true);
        this.E.a(this.x, true);
        an anVar = this.t;
        if (anVar != null) {
            anVar.d.f(true, 1.0f);
        }
    }

    public final int l(dc7 dc7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, ule uleVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        if (o && (tL_peerColorCollectible.flags & 1) != 0) {
            i = tL_peerColorCollectible.dark_accent_color;
        } else {
            i = tL_peerColorCollectible.accent_color;
        }
        if (o && (tL_peerColorCollectible.flags & 2) != 0) {
            arrayList = tL_peerColorCollectible.dark_colors;
        } else {
            arrayList = tL_peerColorCollectible.colors;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            if (dc7Var != null) {
                i2 = dc7Var.j1();
            } else {
                i2 = 0;
            }
            if (i2 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = tL_peerColorCollectible.collectible_id;
            this.O = i2;
        }
        this.V = false;
        this.z = tL_peerColorCollectible.colors.get(0).intValue() | (-16777216);
        if (arrayList.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        if (z) {
            this.A = tL_peerColorCollectible.colors.get(1).intValue() | (-16777216);
        }
        if (arrayList.size() >= 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        if (z2) {
            this.B = tL_peerColorCollectible.colors.get(2).intValue() | (-16777216);
        }
        int i3 = i | (-16777216);
        this.y = i3;
        this.x = yle.q1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.t.a();
            }
        }
        an anVar = this.t;
        if (anVar != null && anVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.u.a();
            }
        }
        an anVar2 = this.u;
        if (anVar2 != null) {
            anVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(dc7 dc7Var, int i, ule uleVar) {
        int i2;
        ck7 ck7Var;
        boolean z;
        int i3;
        int i4;
        if (uleVar != null) {
            uleVar.a();
        } else {
            yle.i1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (dc7Var != null) {
                i4 = dc7Var.j1();
            } else {
                i4 = 0;
            }
            if (i4 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = i4;
        }
        if (i < 7) {
            int u0 = yle.u0(yle.l8[i], uleVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        if (dc7Var != null) {
            i2 = dc7Var.K1;
        } else {
            i2 = t9f.w0;
        }
        l01 l01Var = mk7.w1(i2).K3;
        if (l01Var != null) {
            ck7Var = l01Var.g(i);
        } else {
            ck7Var = null;
        }
        if (ck7Var == null) {
            if (dc7Var != null && dc7Var.c4()) {
                i3 = yle.Lb;
            } else {
                i3 = yle.Fd;
            }
            int u02 = yle.u0(i3, uleVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = ck7Var.e(0, uleVar);
        this.A = ck7Var.e(1, uleVar);
        int e = ck7Var.e(2, uleVar);
        this.B = e;
        int i5 = this.A;
        int i6 = this.z;
        if (i5 != i6) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        if (e == i6) {
            z2 = false;
        }
        this.j = z2;
        if (z2) {
            this.B = i5;
            this.A = e;
        }
    }

    public final int n(ule uleVar) {
        View view;
        this.R = false;
        int i = yle.k7;
        this.y = yle.u0(i, uleVar);
        this.z = yle.u0(i, uleVar);
        this.i = false;
        this.j = false;
        this.x = yle.q1(0.1f, yle.u0(i, uleVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof pd2) ? view.isAttachedToWindow() : ((pd2) view).R0) {
                this.t.a();
            }
        }
        an anVar = this.t;
        if (anVar != null && anVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        uh6 uh6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                uh6 uh6Var2 = this.h;
                if (uh6Var2 != null) {
                    uh6Var2.a();
                }
            }
        } else if (!z2 && (uh6Var = this.h) != null) {
            uh6Var.c = -1L;
            uh6Var.b = -1L;
        }
        this.W = z;
    }

    public final void p(int i, boolean z) {
        float f;
        this.R = false;
        this.V = false;
        this.j = false;
        this.i = false;
        this.B = i;
        this.A = i;
        this.z = i;
        if (z) {
            f = 0.12f;
        } else {
            f = 0.1f;
        }
        this.x = yle.q1(f, i);
        this.C = i;
    }
}
