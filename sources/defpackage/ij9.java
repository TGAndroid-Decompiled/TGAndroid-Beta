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
public final class ij9 {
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
    public wie T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public hj9[] a0;
    public float b0;
    public boolean c0;
    public qh6 h;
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

    public ij9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ge(this, (byte) 14));
        }
        h63 h63Var = h63.h;
        this.E = new rm(view, 400L, h63Var, 0);
        this.F = new rm(view, 400L, h63Var, 0);
        this.G = new rm(view, 400L, h63Var, 0);
        this.H = new rm(view, 400L, h63Var, 0);
        this.I = new rm(view, 400L, h63Var, 0);
        this.J = new sn(view, 0L, 400L, h63Var);
        this.K = new sn(view, 0L, 400L, h63Var);
        this.L = new sn(view, 0L, 440L, h63Var);
        this.M = new sn(view, 0L, 320L, h63Var);
        this.N = new sn(view, 0L, 320L, h63Var);
    }

    public final int a(xa7 xa7Var, qzc qzcVar, tub tubVar, wie wieVar, int i) {
        boolean o;
        boolean z;
        rm rmVar;
        ArrayList<Integer> arrayList;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        hfc hfcVar;
        xa7 xa7Var2;
        TLRPC.Message message2;
        int F;
        qzc qzcVar2;
        hfc hfcVar2;
        cic cicVar;
        int i2;
        TLRPC.PeerColor peerColor;
        TLRPC.Message message3;
        TLRPC.PeerColor peerColor2;
        hfc hfcVar3;
        int u0;
        TLRPC.Message message4;
        int i3;
        float f;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        qzc qzcVar3 = qzcVar;
        this.R = false;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        if (xa7Var != null && !xa7Var.b4() && i != 2 && (tL_peerColorCollectible = xa7Var.g1) != null) {
            return l(xa7Var, tL_peerColorCollectible, wieVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (xa7Var != null && xa7Var.D4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        rm rmVar2 = this.I;
        float f2 = 0.1f;
        if (xa7Var == null) {
            this.R = true;
            this.S = i;
            this.T = wieVar;
            this.U = cke.b;
            this.j = false;
            this.i = false;
            int u02 = aje.u0(aje.Fd, wieVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = aje.q1(f, u02);
            this.C = h();
            int u03 = aje.u0(aje.Hd, wieVar);
            this.y = u03;
            return rmVar2.a(u03, false);
        }
        int i4 = xa7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        qzc qzcVar4 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i == 4 && (message4 = xa7Var.k) != null && xa7.s1(message4) != null && (xa7.s1(xa7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = xa7.s1(xa7Var.k).user_id;
            if (j != 0) {
                qzcVar4 = gj7.w1(i4).b2(Long.valueOf(j));
            }
            qzc qzcVar5 = qzcVar4;
            if (!xa7Var.b4() && i != 2 && qzcVar5 != null) {
                TLRPC.PeerColor peerColor3 = qzcVar5.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor3, wieVar);
                }
            }
            if (qzcVar5 != null) {
                i3 = n6f.f(qzcVar5);
                rmVar = rmVar2;
                this.v = n6f.g(qzcVar5);
            } else {
                rmVar = rmVar2;
                i3 = 0;
            }
            m(xa7Var, i3, wieVar);
            this.x = aje.q1(0.1f, this.z);
            this.y = this.z;
        } else {
            rmVar = rmVar2;
            if (i != 0 && (xa7Var.e1 >= 0 || (xa7Var.k != null && (((xa7Var.C3() || fj3.B(xa7.E0(xa7Var.k))) && qzcVar3 != null) || ((xa7Var.A3() && tubVar != null) || (((message3 = xa7Var.k) != null && (hfcVar3 = message3.fwd_from) != null && hfcVar3.from_id != null) || (xa7Var.D4() && (peerColor2 = xa7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = xa7Var.e1;
                if (i5 < 0) {
                    if (xa7Var.D4() && (peerColor = xa7Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = xa7Var.k;
                        if (message5 != null && (hfcVar2 = message5.fwd_from) != null && (cicVar = hfcVar2.from_id) != null) {
                            long n = fj3.n(cicVar);
                            i2 = 5;
                            if (n < 0) {
                                tub O0 = gj7.w1(i4).O0(Long.valueOf(-n));
                                if (!xa7Var.b4() && i != 2 && O0 != null) {
                                    TLRPC.PeerColor peerColor4 = O0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor4, wieVar);
                                    }
                                }
                                if (O0 != null) {
                                    i2 = pe2.F(O0);
                                }
                                if (i == 3) {
                                    this.v = pe2.G(O0);
                                }
                            } else {
                                qzc b2 = gj7.w1(i4).b2(Long.valueOf(n));
                                if (!xa7Var.b4() && i != 2 && b2 != null) {
                                    TLRPC.PeerColor peerColor5 = b2.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor5, wieVar);
                                    }
                                }
                                if (b2 != null) {
                                    i2 = n6f.f(b2);
                                }
                                if (i == 3) {
                                    this.v = n6f.g(b2);
                                }
                            }
                        } else if (fj3.B(xa7.E0(message5)) && qzcVar3 != null) {
                            if (xa7Var.b4()) {
                                qzcVar2 = b6f.h(i4).f();
                            } else {
                                qzcVar2 = qzcVar3;
                            }
                            if (qzcVar2 != null) {
                                qzcVar3 = qzcVar2;
                            }
                            if (!xa7Var.b4() && i != 2) {
                                TLRPC.PeerColor peerColor6 = qzcVar3.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor6, wieVar);
                                }
                            }
                            i5 = n6f.f(qzcVar3);
                            if (i == 3) {
                                this.v = n6f.g(qzcVar3);
                            }
                        } else if (xa7Var.C3() && qzcVar3 != null) {
                            if (!xa7Var.b4() && i != 2) {
                                TLRPC.PeerColor peerColor7 = qzcVar3.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor7, wieVar);
                                }
                            }
                            i5 = n6f.f(qzcVar3);
                            if (i == 3) {
                                this.v = n6f.g(qzcVar3);
                            }
                        } else if (xa7Var.A3() && tubVar != null) {
                            if (!xa7Var.b4() && i != 2) {
                                TLRPC.PeerColor peerColor8 = tubVar.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor8, wieVar);
                                }
                            }
                            if (tubVar.signature_profiles) {
                                long d1 = xa7Var.d1();
                                if (d1 >= 0) {
                                    qzc b22 = gj7.w1(i4).b2(Long.valueOf(d1));
                                    F = n6f.f(b22);
                                    if (i == 3) {
                                        this.v = n6f.g(b22);
                                    }
                                } else {
                                    tub O02 = gj7.w1(i4).O0(Long.valueOf(-d1));
                                    F = pe2.F(O02);
                                    if (i == 3) {
                                        this.v = pe2.G(O02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = pe2.F(tubVar);
                                if (i == 3) {
                                    this.v = pe2.G(tubVar);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(xa7Var, i5, wieVar);
                this.x = aje.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (xa7Var.e1 >= 0 || ((message = xa7Var.k) != null && xa7Var.C != null && (messageReplyHeader = message.reply_to) != null && (((hfcVar = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(hfcVar.from_name)) && (message2 = (xa7Var2 = xa7Var.C).k) != null && message2.from_id != null && (xa7Var2.C3() || fj3.B(xa7.E0(xa7Var.k)) || xa7Var.C.A3()))))) {
                int i6 = xa7Var.e1;
                if (i6 < 0) {
                    boolean B = fj3.B(xa7.E0(xa7Var.C.k));
                    xa7 xa7Var3 = xa7Var.C;
                    if (B) {
                        if (xa7Var3.b4()) {
                            qzcVar3 = b6f.h(xa7Var.C.K1).f();
                        }
                        if (qzcVar3 != null) {
                            i6 = n6f.f(qzcVar3);
                            this.v = n6f.g(qzcVar3);
                        }
                        i6 = 0;
                    } else if (xa7Var3.C3()) {
                        qzc b23 = gj7.w1(i4).b2(Long.valueOf(xa7Var.C.k.from_id.user_id));
                        if (!xa7Var.b4() && i != 2 && b23 != null) {
                            TLRPC.PeerColor peerColor9 = b23.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor9, wieVar);
                            }
                        }
                        if (b23 != null) {
                            TLRPC.PeerColor peerColor10 = b23.color;
                            if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor10;
                            }
                        }
                        if (b23 != null) {
                            i6 = n6f.f(b23);
                            this.v = n6f.g(b23);
                        }
                        i6 = 0;
                    } else {
                        if (xa7Var.C.A3()) {
                            tub O03 = gj7.w1(i4).O0(Long.valueOf(xa7Var.C.k.from_id.channel_id));
                            if (!xa7Var.b4() && i != 2 && O03 != null) {
                                TLRPC.PeerColor peerColor11 = O03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor11, wieVar);
                                }
                            }
                            if (O03 != null) {
                                TLRPC.PeerColor peerColor12 = O03.color;
                                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor12;
                                }
                            }
                            if (O03 != null) {
                                i6 = pe2.F(O03);
                                this.v = pe2.G(O03);
                            }
                        }
                        i6 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(xa7Var.C, i6, wieVar);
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
                this.x = aje.q1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int u04 = aje.u0(aje.Fd, wieVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = aje.q1(0.1f, u04);
                this.y = aje.u0(aje.Hd, wieVar);
            }
        }
        if (xa7Var.e6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = aje.u0(aje.Id, wieVar);
        } else if (xa7Var.b4() || i == 2) {
            if (i == 2 && !xa7Var.b4()) {
                u0 = aje.u0(aje.Yk, wieVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                int i7 = aje.Lb;
                Integer x0 = aje.x0(i7, wieVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = aje.Mb;
                    }
                    u0 = aje.u0(i7, wieVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = aje.q1(0.2f, u0);
                this.A = aje.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = aje.q1(0.35f, u0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = aje.q1(f2, i8);
            int i9 = aje.Nb;
            this.y = aje.u0(i9, wieVar);
            if (fna.B0 && xa7Var.b4()) {
                this.x = ro2.l(aje.u0(aje.Ia, wieVar), aje.y0(wieVar));
                this.y = aje.x0(i9, wieVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = xa7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        int i10 = (this.v > 0L ? 1 : (this.v == 0L ? 0 : -1));
        View view = this.D;
        if (i10 != 0 && this.t == null && view != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof od2) ? view.isAttachedToWindow() : ((od2) view).R0) {
                this.t.a();
            }
        }
        an anVar = this.t;
        if (anVar != null && anVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof od2) ? view.isAttachedToWindow() : ((od2) view).R0) {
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
        ij9 ij9Var;
        if (this.R && this.U != cke.b) {
            try {
                ij9Var = this;
            } catch (Exception e) {
                e = e;
                ij9Var = this;
            }
            try {
                ij9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                ij9Var.R = false;
                tg4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(nm.M((int) Math.floor(fna.U0 / 3.0f)), nm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = nm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = nm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(nm.M((int) Math.floor(fna.U0 / 3.0f)), nm.M(f3));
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
            int q1 = aje.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (xvh.a(fArr)) {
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
                            this.a0 = new hj9[]{new hj9(4.0f, -6.33f, 1.0f, 1.0f), new hj9(30.0f, 3.0f, 0.78f, 0.9f), new hj9(46.0f, -17.0f, 0.6f, 0.6f), new hj9(69.66f, -0.666f, 0.87f, 0.7f), new hj9(98.0f, -12.6f, 1.03f, 0.3f), new hj9(51.0f, 24.0f, 1.0f, 0.5f), new hj9(6.33f, 20.0f, 0.77f, 0.7f), new hj9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new hj9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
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
                            hj9[] hj9VarArr = this.a0;
                            if (i2 < hj9VarArr.length) {
                                if (i2 != 0 || (anVar = this.u) == null || this.w == 0) {
                                    anVar = this.t;
                                }
                                hj9 hj9Var = hj9VarArr[i2];
                                if (!hj9Var.e || z) {
                                    if (anVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    anVar.w = (int) (f2 * 255.0f * hj9Var.d * this.r);
                                    float M = max - nm.M(hj9Var.a);
                                    float M2 = nm.M(hj9Var.b) + min;
                                    float M3 = nm.M(10.0f) * hj9Var.c * e;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        qh6 qh6Var;
        float max = Math.max(nm.M((int) Math.floor(fna.U0 / 3.0f)), nm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = nm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = nm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(nm.M((int) Math.floor(fna.U0 / 3.0f)), nm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((qh6Var = this.h) == null || !qh6Var.d())) {
            qh6 qh6Var2 = this.h;
            if (qh6Var2 != null) {
                qh6Var2.b = -1L;
                return;
            }
            return;
        }
        qh6 qh6Var3 = this.h;
        if (qh6Var3 == null) {
            qh6Var3 = new qh6();
            this.h = qh6Var3;
            qh6Var3.D = true;
            qh6Var3.t = 3.5f;
            qh6Var3.u = 0.5f;
        }
        qh6Var3.h(aje.q1(0.1f, this.z), aje.q1(0.3f, this.z), aje.q1(0.3f, this.z), aje.q1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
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

    public final int l(xa7 xa7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, wie wieVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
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
            if (xa7Var != null) {
                i2 = xa7Var.j1();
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
        this.x = aje.q1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof od2) ? view.isAttachedToWindow() : ((od2) view).R0) {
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
            if (!(view instanceof od2) ? view.isAttachedToWindow() : ((od2) view).R0) {
                this.u.a();
            }
        }
        an anVar2 = this.u;
        if (anVar2 != null) {
            anVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(xa7 xa7Var, int i, wie wieVar) {
        int i2;
        xi7 xi7Var;
        boolean z;
        int i3;
        int i4;
        if (wieVar != null) {
            wieVar.a();
        } else {
            aje.i1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (xa7Var != null) {
                i4 = xa7Var.j1();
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
            int u0 = aje.u0(aje.l8[i], wieVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        if (xa7Var != null) {
            i2 = xa7Var.K1;
        } else {
            i2 = b6f.w0;
        }
        l01 l01Var = gj7.w1(i2).K3;
        if (l01Var != null) {
            xi7Var = l01Var.g(i);
        } else {
            xi7Var = null;
        }
        if (xi7Var == null) {
            if (xa7Var != null && xa7Var.b4()) {
                i3 = aje.Lb;
            } else {
                i3 = aje.Fd;
            }
            int u02 = aje.u0(i3, wieVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = xi7Var.e(0, wieVar);
        this.A = xi7Var.e(1, wieVar);
        int e = xi7Var.e(2, wieVar);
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

    public final int n(wie wieVar) {
        View view;
        this.R = false;
        int i = aje.k7;
        this.y = aje.u0(i, wieVar);
        this.z = aje.u0(i, wieVar);
        this.i = false;
        this.j = false;
        this.x = aje.q1(0.1f, aje.u0(i, wieVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new an(nm.M(20.0f), 13, view, false);
            if (!(view instanceof od2) ? view.isAttachedToWindow() : ((od2) view).R0) {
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
        qh6 qh6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                qh6 qh6Var2 = this.h;
                if (qh6Var2 != null) {
                    qh6Var2.a();
                }
            }
        } else if (!z2 && (qh6Var = this.h) != null) {
            qh6Var.c = -1L;
            qh6Var.b = -1L;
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
        this.x = aje.q1(f, i);
        this.C = i;
    }
}
