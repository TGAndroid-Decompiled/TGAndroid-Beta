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
public final class jg9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final sl E;
    public final sl F;
    public final sl G;
    public final sl H;
    public final sl I;
    public final tm J;
    public final tm K;
    public final tm L;
    public final tm M;
    public final tm N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public rtb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public ig9[] a0;
    public float b0;
    public boolean c0;
    public ue6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public bm t;
    public bm u;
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

    public jg9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ed(this, (byte) 14));
        }
        j63 j63Var = j63.h;
        this.E = new sl(view, 400L, j63Var, 0);
        this.F = new sl(view, 400L, j63Var, 0);
        this.G = new sl(view, 400L, j63Var, 0);
        this.H = new sl(view, 400L, j63Var, 0);
        this.I = new sl(view, 400L, j63Var, 0);
        this.J = new tm(view, 0L, 400L, j63Var);
        this.K = new tm(view, 0L, 400L, j63Var);
        this.L = new tm(view, 0L, 440L, j63Var);
        this.M = new tm(view, 0L, 320L, j63Var);
        this.N = new tm(view, 0L, 320L, j63Var);
    }

    public final int a(s87 s87Var, TLRPC.User user, TLRPC.Chat chat, rtb rtbVar, int i) {
        boolean o;
        boolean z;
        sl slVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        s87 s87Var2;
        TLRPC.Message message2;
        int F;
        TLRPC.User user2;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Peer peer;
        int i2;
        TLRPC.PeerColor peerColor;
        TLRPC.Message message3;
        TLRPC.PeerColor peerColor2;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        int v0;
        boolean z2;
        View view;
        TLRPC.Message message4;
        TLRPC.User user3;
        int i3;
        float f;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user4 = user;
        this.R = false;
        if (rtbVar != null) {
            o = rtbVar.b();
        } else {
            o = wtb.I.o();
        }
        if (s87Var != null && !s87Var.O3() && i != 2 && (tL_peerColorCollectible = s87Var.g1) != null) {
            return l(s87Var, tL_peerColorCollectible, rtbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (s87Var != null && s87Var.q4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        sl slVar2 = this.I;
        float f2 = 0.1f;
        if (s87Var == null) {
            this.R = true;
            this.S = i;
            this.T = rtbVar;
            this.U = uub.b;
            this.j = false;
            this.i = false;
            int v02 = wtb.v0(wtb.Ld, rtbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = wtb.p1(f, v02);
            this.C = h();
            int v03 = wtb.v0(wtb.Nd, rtbVar);
            this.y = v03;
            return slVar2.a(v03, false);
        }
        int i4 = s87Var.K1;
        if (i == 4 && (message4 = s87Var.k) != null && s87.n1(message4) != null && (s87.n1(s87Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = s87.n1(s87Var.k).user_id;
            if (j != 0) {
                user3 = yg7.s1(i4).X1(Long.valueOf(j));
            } else {
                user3 = null;
            }
            if (!s87Var.O3() && i != 2 && user3 != null) {
                TLRPC.PeerColor peerColor3 = user3.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor3, rtbVar);
                }
            }
            if (user3 != null) {
                i3 = lhc.f(user3);
                slVar = slVar2;
                this.v = lhc.g(user3);
            } else {
                slVar = slVar2;
                i3 = 0;
            }
            m(s87Var, i3, rtbVar);
            this.x = wtb.p1(0.1f, this.z);
            this.y = this.z;
        } else {
            slVar = slVar2;
            if (i != 0 && (s87Var.e1 >= 0 || (s87Var.k != null && (((s87Var.p3() || uh3.B(s87.B0(s87Var.k))) && user4 != null) || ((s87Var.n3() && chat != null) || (((message3 = s87Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (s87Var.q4() && (peerColor2 = s87Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = s87Var.e1;
                if (i5 < 0) {
                    if (s87Var.q4() && (peerColor = s87Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = s87Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = uh3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat M0 = yg7.s1(i4).M0(Long.valueOf(-n));
                                if (!s87Var.O3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor4 = M0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor4, rtbVar);
                                    }
                                }
                                if (M0 != null) {
                                    i2 = ne2.F(M0);
                                }
                                if (i == 3) {
                                    this.v = ne2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(n));
                                if (!s87Var.O3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor5 = X1.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor5, rtbVar);
                                    }
                                }
                                if (X1 != null) {
                                    i2 = lhc.f(X1);
                                }
                                if (i == 3) {
                                    this.v = lhc.g(X1);
                                }
                            }
                        } else if (uh3.B(s87.B0(message5)) && user4 != null) {
                            if (s87Var.O3()) {
                                user2 = xgc.h(i4).f();
                            } else {
                                user2 = user4;
                            }
                            if (user2 != null) {
                                user4 = user2;
                            }
                            if (!s87Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user4.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor6, rtbVar);
                                }
                            }
                            i5 = lhc.f(user4);
                            if (i == 3) {
                                this.v = lhc.g(user4);
                            }
                        } else if (s87Var.p3() && user4 != null) {
                            if (!s87Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user4.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor7, rtbVar);
                                }
                            }
                            i5 = lhc.f(user4);
                            if (i == 3) {
                                this.v = lhc.g(user4);
                            }
                        } else if (s87Var.n3() && chat != null) {
                            if (!s87Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor8, rtbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long Z0 = s87Var.Z0();
                                if (Z0 >= 0) {
                                    TLRPC.User X12 = yg7.s1(i4).X1(Long.valueOf(Z0));
                                    F = lhc.f(X12);
                                    if (i == 3) {
                                        this.v = lhc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = yg7.s1(i4).M0(Long.valueOf(-Z0));
                                    F = ne2.F(M02);
                                    if (i == 3) {
                                        this.v = ne2.G(M02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = ne2.F(chat);
                                if (i == 3) {
                                    this.v = ne2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(s87Var, i5, rtbVar);
                this.x = wtb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (s87Var.e1 >= 0 || ((message = s87Var.k) != null && s87Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (s87Var2 = s87Var.C).k) != null && message2.from_id != null && (s87Var2.p3() || uh3.B(s87.B0(s87Var.k)) || s87Var.C.n3()))))) {
                int i6 = s87Var.e1;
                if (i6 < 0) {
                    boolean B = uh3.B(s87.B0(s87Var.C.k));
                    s87 s87Var3 = s87Var.C;
                    if (B) {
                        if (s87Var3.O3()) {
                            user4 = xgc.h(s87Var.C.K1).f();
                        }
                        if (user4 != null) {
                            i6 = lhc.f(user4);
                            this.v = lhc.g(user4);
                        }
                        i6 = 0;
                    } else if (s87Var3.p3()) {
                        TLRPC.User X13 = yg7.s1(i4).X1(Long.valueOf(s87Var.C.k.from_id.user_id));
                        if (!s87Var.O3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor9, rtbVar);
                            }
                        }
                        if (X13 != null) {
                            i6 = lhc.f(X13);
                            this.v = lhc.g(X13);
                        }
                        i6 = 0;
                    } else {
                        if (s87Var.C.n3()) {
                            TLRPC.Chat M03 = yg7.s1(i4).M0(Long.valueOf(s87Var.C.k.from_id.channel_id));
                            if (!s87Var.O3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor10 = M03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s87Var, (TLRPC.TL_peerColorCollectible) peerColor10, rtbVar);
                                }
                            }
                            if (M03 != null) {
                                i6 = ne2.F(M03);
                                this.v = ne2.G(M03);
                            }
                        }
                        i6 = 0;
                    }
                }
                m(s87Var.C, i6, rtbVar);
                this.x = wtb.p1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int v04 = wtb.v0(wtb.Ld, rtbVar);
                this.B = v04;
                this.A = v04;
                this.z = v04;
                this.x = wtb.p1(0.1f, v04);
                this.y = wtb.v0(wtb.Nd, rtbVar);
            }
        }
        if (s87Var.P5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = wtb.v0(wtb.Od, rtbVar);
        } else if (s87Var.O3() || i == 2) {
            if (i == 2 && !s87Var.O3()) {
                v0 = wtb.v0(wtb.gl, rtbVar);
                this.B = v0;
                this.A = v0;
                this.z = v0;
            } else {
                int i7 = wtb.Rb;
                Integer y0 = wtb.y0(i7, rtbVar);
                if (y0 != null) {
                    v0 = y0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = wtb.Sb;
                    }
                    v0 = wtb.v0(i7, rtbVar);
                }
                this.B = v0;
                this.A = v0;
                this.z = v0;
            }
            if (this.j) {
                this.V = true;
                this.z = wtb.p1(0.2f, v0);
                this.A = wtb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = wtb.p1(0.35f, v0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = wtb.p1(f2, i8);
            int i9 = wtb.Tb;
            this.y = wtb.v0(i9, rtbVar);
            if (s87Var.P2() && s87Var.O3()) {
                this.x = lo2.k(wtb.v0(wtb.Oa, rtbVar), lo2.k(wtb.v0(wtb.La, rtbVar), wtb.v0(wtb.ua, rtbVar)));
                this.y = wtb.y0(i9, rtbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = s87Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new bm(ol.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        bm bmVar = this.t;
        if (bmVar != null) {
            z2 = true;
            if (bmVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z2 = true;
        }
        bm bmVar2 = this.u;
        if (bmVar2 != null) {
            bmVar2.j(this.w, z2);
        }
        this.C = h();
        return slVar.a(this.y, false);
    }

    public final void b() {
        jg9 jg9Var;
        if (this.R && this.U != uub.b) {
            try {
                jg9Var = this;
            } catch (Exception e) {
                e = e;
                jg9Var = this;
            }
            try {
                jg9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                jg9Var.R = false;
                ue4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(ol.M((int) Math.floor(lka.T0 / 3.0f)), ol.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = ol.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = ol.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(ol.M((int) Math.floor(lka.T0 / 3.0f)), ol.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        ul ulVar;
        float d;
        int i;
        bm bmVar;
        float f2;
        b();
        if (!z2) {
            int p1 = wtb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (t3f.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        bm bmVar2 = this.t;
        if (bmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = bmVar2.f[0];
                if ((drawable instanceof dm) && (ulVar = ((dm) drawable).k) != null && ulVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new ig9[]{new ig9(4.0f, -6.33f, 1.0f, 1.0f), new ig9(30.0f, 3.0f, 0.78f, 0.9f), new ig9(46.0f, -17.0f, 0.6f, 0.6f), new ig9(69.66f, -0.666f, 0.87f, 0.7f), new ig9(98.0f, -12.6f, 1.03f, 0.3f), new ig9(51.0f, 24.0f, 1.0f, 0.5f), new ig9(6.33f, 20.0f, 0.77f, 0.7f), new ig9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new ig9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - ol.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= ol.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + ol.M(21.0f));
                        bm bmVar3 = this.u;
                        if (bmVar3 != null) {
                            bmVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            ig9[] ig9VarArr = this.a0;
                            if (i2 < ig9VarArr.length) {
                                if (i2 != 0 || (bmVar = this.u) == null || this.w == 0) {
                                    bmVar = this.t;
                                }
                                ig9 ig9Var = ig9VarArr[i2];
                                if (!ig9Var.e || z) {
                                    if (bmVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    bmVar.w = (int) (f2 * 255.0f * ig9Var.d * this.r);
                                    float M = max - ol.M(ig9Var.a);
                                    float M2 = ol.M(ig9Var.b) + min;
                                    float M3 = ol.M(10.0f) * ig9Var.c * d;
                                    bmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    bmVar.draw(canvas);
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
            d = this.L.d(z3);
            if (d <= 0.0f) {
            }
        }
    }

    public final void f(android.graphics.Canvas r27, android.graphics.RectF r28, float r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ue6 ue6Var;
        float max = Math.max(ol.M((int) Math.floor(lka.T0 / 3.0f)), ol.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = ol.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = ol.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(ol.M((int) Math.floor(lka.T0 / 3.0f)), ol.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ue6Var = this.h) == null || !ue6Var.d())) {
            ue6 ue6Var2 = this.h;
            if (ue6Var2 != null) {
                ue6Var2.b = -1L;
                return;
            }
            return;
        }
        ue6 ue6Var3 = this.h;
        if (ue6Var3 == null) {
            ue6Var3 = new ue6();
            this.h = ue6Var3;
            ue6Var3.D = true;
            ue6Var3.t = 3.5f;
            ue6Var3.u = 0.5f;
        }
        ue6Var3.g(wtb.p1(0.1f, this.z), wtb.p1(0.3f, this.z), wtb.p1(0.3f, this.z), wtb.p1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(ol.M(1.0f));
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
        float d = this.M.d(this.W);
        this.X = (((float) Math.min(30L, currentTimeMillis - this.Z)) * d) + this.X;
        this.Y = (((float) Math.min(30L, currentTimeMillis - this.Z)) * d) + this.Y;
        this.Z = currentTimeMillis;
    }

    public final void j(float f) {
        this.b0 = f;
    }

    public final void k() {
        this.F.a(this.z, true);
        this.G.a(this.A, true);
        this.J.f(this.i, true);
        this.I.a(this.y, true);
        this.E.a(this.x, true);
        bm bmVar = this.t;
        if (bmVar != null) {
            bmVar.d.e(true, 1.0f);
        }
    }

    public final int l(s87 s87Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, rtb rtbVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (rtbVar != null) {
            o = rtbVar.b();
        } else {
            o = wtb.I.o();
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
            if (s87Var != null) {
                i2 = s87Var.e1();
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
        this.x = wtb.p1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new bm(ol.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        bm bmVar = this.t;
        if (bmVar != null && bmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new bm(ol.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.u.a();
            }
        }
        bm bmVar2 = this.u;
        if (bmVar2 != null) {
            bmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(s87 s87Var, int i, rtb rtbVar) {
        int i2;
        og7 og7Var;
        boolean z;
        int i3;
        int i4;
        if (rtbVar != null) {
            rtbVar.b();
        } else {
            wtb.h1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (s87Var != null) {
                i4 = s87Var.e1();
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
            int v0 = wtb.v0(wtb.r8[i], rtbVar);
            this.B = v0;
            this.A = v0;
            this.z = v0;
            this.j = false;
            this.i = false;
            return;
        }
        if (s87Var != null) {
            i2 = s87Var.K1;
        } else {
            i2 = xgc.t0;
        }
        pg7 pg7Var = yg7.s1(i2).F3;
        if (pg7Var != null) {
            og7Var = pg7Var.d(i);
        } else {
            og7Var = null;
        }
        if (og7Var == null) {
            if (s87Var != null && s87Var.O3()) {
                i3 = wtb.Rb;
            } else {
                i3 = wtb.Ld;
            }
            int v02 = wtb.v0(i3, rtbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = og7Var.e(0, rtbVar);
        this.A = og7Var.e(1, rtbVar);
        int e = og7Var.e(2, rtbVar);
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

    public final int n(rtb rtbVar) {
        View view;
        this.R = false;
        int i = wtb.q7;
        this.y = wtb.v0(i, rtbVar);
        this.z = wtb.v0(i, rtbVar);
        this.i = false;
        this.j = false;
        this.x = wtb.p1(0.1f, wtb.v0(i, rtbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new bm(ol.M(20.0f), 13, view, false);
            if (!(view instanceof ld2) ? view.isAttachedToWindow() : ((ld2) view).O0) {
                this.t.a();
            }
        }
        bm bmVar = this.t;
        if (bmVar != null && bmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ue6 ue6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                ue6 ue6Var2 = this.h;
                if (ue6Var2 != null) {
                    ue6Var2.a();
                }
            }
        } else if (!z2 && (ue6Var = this.h) != null) {
            ue6Var.c = -1L;
            ue6Var.b = -1L;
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
        this.x = wtb.p1(f, i);
        this.C = i;
    }
}
