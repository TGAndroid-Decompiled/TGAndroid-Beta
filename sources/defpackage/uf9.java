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
public final class uf9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final kl E;
    public final kl F;
    public final kl G;
    public final kl H;
    public final kl I;
    public final lm J;
    public final lm K;
    public final lm L;
    public final lm M;
    public final lm N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public atb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public tf9[] a0;
    public float b0;
    public boolean c0;
    public ae6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public tl t;
    public tl u;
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

    public uf9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new wc(this, (byte) 14));
        }
        q53 q53Var = q53.h;
        this.E = new kl(view, 400L, q53Var, 0);
        this.F = new kl(view, 400L, q53Var, 0);
        this.G = new kl(view, 400L, q53Var, 0);
        this.H = new kl(view, 400L, q53Var, 0);
        this.I = new kl(view, 400L, q53Var, 0);
        this.J = new lm(view, 0L, 400L, q53Var);
        this.K = new lm(view, 0L, 400L, q53Var);
        this.L = new lm(view, 0L, 440L, q53Var);
        this.M = new lm(view, 0L, 320L, q53Var);
        this.N = new lm(view, 0L, 320L, q53Var);
    }

    public final int a(z77 z77Var, TLRPC.User user, TLRPC.Chat chat, atb atbVar, int i) {
        boolean o;
        boolean z;
        kl klVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        z77 z77Var2;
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
        if (atbVar != null) {
            o = atbVar.b();
        } else {
            o = etb.I.o();
        }
        if (z77Var != null && !z77Var.O3() && i != 2 && (tL_peerColorCollectible = z77Var.g1) != null) {
            return l(z77Var, tL_peerColorCollectible, atbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (z77Var != null && z77Var.q4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        kl klVar2 = this.I;
        float f2 = 0.1f;
        if (z77Var == null) {
            this.R = true;
            this.S = i;
            this.T = atbVar;
            this.U = cub.b;
            this.j = false;
            this.i = false;
            int v02 = etb.v0(etb.Ld, atbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = etb.p1(f, v02);
            this.C = h();
            int v03 = etb.v0(etb.Nd, atbVar);
            this.y = v03;
            return klVar2.a(v03, false);
        }
        int i4 = z77Var.K1;
        if (i == 4 && (message4 = z77Var.k) != null && z77.n1(message4) != null && (z77.n1(z77Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = z77.n1(z77Var.k).user_id;
            if (j != 0) {
                user3 = fg7.s1(i4).X1(Long.valueOf(j));
            } else {
                user3 = null;
            }
            if (!z77Var.O3() && i != 2 && user3 != null) {
                TLRPC.PeerColor peerColor3 = user3.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor3, atbVar);
                }
            }
            if (user3 != null) {
                i3 = rgc.f(user3);
                klVar = klVar2;
                this.v = rgc.g(user3);
            } else {
                klVar = klVar2;
                i3 = 0;
            }
            m(z77Var, i3, atbVar);
            this.x = etb.p1(0.1f, this.z);
            this.y = this.z;
        } else {
            klVar = klVar2;
            if (i != 0 && (z77Var.e1 >= 0 || (z77Var.k != null && (((z77Var.p3() || bh3.B(z77.B0(z77Var.k))) && user4 != null) || ((z77Var.n3() && chat != null) || (((message3 = z77Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (z77Var.q4() && (peerColor2 = z77Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = z77Var.e1;
                if (i5 < 0) {
                    if (z77Var.q4() && (peerColor = z77Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = z77Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = bh3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(-n));
                                if (!z77Var.O3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor4 = M0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor4, atbVar);
                                    }
                                }
                                if (M0 != null) {
                                    i2 = ae2.F(M0);
                                }
                                if (i == 3) {
                                    this.v = ae2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(n));
                                if (!z77Var.O3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor5 = X1.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor5, atbVar);
                                    }
                                }
                                if (X1 != null) {
                                    i2 = rgc.f(X1);
                                }
                                if (i == 3) {
                                    this.v = rgc.g(X1);
                                }
                            }
                        } else if (bh3.B(z77.B0(message5)) && user4 != null) {
                            if (z77Var.O3()) {
                                user2 = dgc.h(i4).f();
                            } else {
                                user2 = user4;
                            }
                            if (user2 != null) {
                                user4 = user2;
                            }
                            if (!z77Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user4.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor6, atbVar);
                                }
                            }
                            i5 = rgc.f(user4);
                            if (i == 3) {
                                this.v = rgc.g(user4);
                            }
                        } else if (z77Var.p3() && user4 != null) {
                            if (!z77Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user4.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor7, atbVar);
                                }
                            }
                            i5 = rgc.f(user4);
                            if (i == 3) {
                                this.v = rgc.g(user4);
                            }
                        } else if (z77Var.n3() && chat != null) {
                            if (!z77Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor8, atbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long Z0 = z77Var.Z0();
                                if (Z0 >= 0) {
                                    TLRPC.User X12 = fg7.s1(i4).X1(Long.valueOf(Z0));
                                    F = rgc.f(X12);
                                    if (i == 3) {
                                        this.v = rgc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = fg7.s1(i4).M0(Long.valueOf(-Z0));
                                    F = ae2.F(M02);
                                    if (i == 3) {
                                        this.v = ae2.G(M02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = ae2.F(chat);
                                if (i == 3) {
                                    this.v = ae2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(z77Var, i5, atbVar);
                this.x = etb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (z77Var.e1 >= 0 || ((message = z77Var.k) != null && z77Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (z77Var2 = z77Var.C).k) != null && message2.from_id != null && (z77Var2.p3() || bh3.B(z77.B0(z77Var.k)) || z77Var.C.n3()))))) {
                int i6 = z77Var.e1;
                if (i6 < 0) {
                    boolean B = bh3.B(z77.B0(z77Var.C.k));
                    z77 z77Var3 = z77Var.C;
                    if (B) {
                        if (z77Var3.O3()) {
                            user4 = dgc.h(z77Var.C.K1).f();
                        }
                        if (user4 != null) {
                            i6 = rgc.f(user4);
                            this.v = rgc.g(user4);
                        }
                        i6 = 0;
                    } else if (z77Var3.p3()) {
                        TLRPC.User X13 = fg7.s1(i4).X1(Long.valueOf(z77Var.C.k.from_id.user_id));
                        if (!z77Var.O3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor9, atbVar);
                            }
                        }
                        if (X13 != null) {
                            i6 = rgc.f(X13);
                            this.v = rgc.g(X13);
                        }
                        i6 = 0;
                    } else {
                        if (z77Var.C.n3()) {
                            TLRPC.Chat M03 = fg7.s1(i4).M0(Long.valueOf(z77Var.C.k.from_id.channel_id));
                            if (!z77Var.O3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor10 = M03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(z77Var, (TLRPC.TL_peerColorCollectible) peerColor10, atbVar);
                                }
                            }
                            if (M03 != null) {
                                i6 = ae2.F(M03);
                                this.v = ae2.G(M03);
                            }
                        }
                        i6 = 0;
                    }
                }
                m(z77Var.C, i6, atbVar);
                this.x = etb.p1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int v04 = etb.v0(etb.Ld, atbVar);
                this.B = v04;
                this.A = v04;
                this.z = v04;
                this.x = etb.p1(0.1f, v04);
                this.y = etb.v0(etb.Nd, atbVar);
            }
        }
        if (z77Var.O5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = etb.v0(etb.Od, atbVar);
        } else if (z77Var.O3() || i == 2) {
            if (i == 2 && !z77Var.O3()) {
                v0 = etb.v0(etb.gl, atbVar);
                this.B = v0;
                this.A = v0;
                this.z = v0;
            } else {
                int i7 = etb.Rb;
                Integer y0 = etb.y0(i7, atbVar);
                if (y0 != null) {
                    v0 = y0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = etb.Sb;
                    }
                    v0 = etb.v0(i7, atbVar);
                }
                this.B = v0;
                this.A = v0;
                this.z = v0;
            }
            if (this.j) {
                this.V = true;
                this.z = etb.p1(0.2f, v0);
                this.A = etb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = etb.p1(0.35f, v0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = etb.p1(f2, i8);
            int i9 = etb.Tb;
            this.y = etb.v0(i9, atbVar);
            if (z77Var.P2() && z77Var.O3()) {
                this.x = yn2.k(etb.v0(etb.Oa, atbVar), yn2.k(etb.v0(etb.La, atbVar), etb.v0(etb.ua, atbVar)));
                this.y = etb.y0(i9, atbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = z77Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new tl(gl.M(20.0f), 13, view, false);
            if (!(view instanceof yc2) ? view.isAttachedToWindow() : ((yc2) view).O0) {
                this.t.a();
            }
        }
        tl tlVar = this.t;
        if (tlVar != null) {
            z2 = true;
            if (tlVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z2 = true;
        }
        tl tlVar2 = this.u;
        if (tlVar2 != null) {
            tlVar2.j(this.w, z2);
        }
        this.C = h();
        return klVar.a(this.y, false);
    }

    public final void b() {
        uf9 uf9Var;
        if (this.R && this.U != cub.b) {
            try {
                uf9Var = this;
            } catch (Exception e) {
                e = e;
                uf9Var = this;
            }
            try {
                uf9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                uf9Var.R = false;
                zd4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(gl.M((int) Math.floor(wja.U0 / 3.0f)), gl.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = gl.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = gl.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(gl.M((int) Math.floor(wja.U0 / 3.0f)), gl.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        ml mlVar;
        float d;
        int i;
        tl tlVar;
        float f2;
        b();
        if (!z2) {
            int p1 = etb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (w2f.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        tl tlVar2 = this.t;
        if (tlVar2 != null) {
            if (!this.c0) {
                Drawable drawable = tlVar2.f[0];
                if ((drawable instanceof vl) && (mlVar = ((vl) drawable).k) != null && mlVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new tf9[]{new tf9(4.0f, -6.33f, 1.0f, 1.0f), new tf9(30.0f, 3.0f, 0.78f, 0.9f), new tf9(46.0f, -17.0f, 0.6f, 0.6f), new tf9(69.66f, -0.666f, 0.87f, 0.7f), new tf9(98.0f, -12.6f, 1.03f, 0.3f), new tf9(51.0f, 24.0f, 1.0f, 0.5f), new tf9(6.33f, 20.0f, 0.77f, 0.7f), new tf9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new tf9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - gl.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= gl.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + gl.M(21.0f));
                        tl tlVar3 = this.u;
                        if (tlVar3 != null) {
                            tlVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            tf9[] tf9VarArr = this.a0;
                            if (i2 < tf9VarArr.length) {
                                if (i2 != 0 || (tlVar = this.u) == null || this.w == 0) {
                                    tlVar = this.t;
                                }
                                tf9 tf9Var = tf9VarArr[i2];
                                if (!tf9Var.e || z) {
                                    if (tlVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    tlVar.w = (int) (f2 * 255.0f * tf9Var.d * this.r);
                                    float M = max - gl.M(tf9Var.a);
                                    float M2 = gl.M(tf9Var.b) + min;
                                    float M3 = gl.M(10.0f) * tf9Var.c * d;
                                    tlVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    tlVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ae6 ae6Var;
        float max = Math.max(gl.M((int) Math.floor(wja.U0 / 3.0f)), gl.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = gl.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = gl.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(gl.M((int) Math.floor(wja.U0 / 3.0f)), gl.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ae6Var = this.h) == null || !ae6Var.d())) {
            ae6 ae6Var2 = this.h;
            if (ae6Var2 != null) {
                ae6Var2.b = -1L;
                return;
            }
            return;
        }
        ae6 ae6Var3 = this.h;
        if (ae6Var3 == null) {
            ae6Var3 = new ae6();
            this.h = ae6Var3;
            ae6Var3.D = true;
            ae6Var3.t = 3.5f;
            ae6Var3.u = 0.5f;
        }
        ae6Var3.g(etb.p1(0.1f, this.z), etb.p1(0.3f, this.z), etb.p1(0.3f, this.z), etb.p1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(gl.M(1.0f));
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
        tl tlVar = this.t;
        if (tlVar != null) {
            tlVar.d.e(true, 1.0f);
        }
    }

    public final int l(z77 z77Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, atb atbVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (atbVar != null) {
            o = atbVar.b();
        } else {
            o = etb.I.o();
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
            if (z77Var != null) {
                i2 = z77Var.e1();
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
        this.x = etb.p1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new tl(gl.M(20.0f), 13, view, false);
            if (!(view instanceof yc2) ? view.isAttachedToWindow() : ((yc2) view).O0) {
                this.t.a();
            }
        }
        tl tlVar = this.t;
        if (tlVar != null && tlVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new tl(gl.M(20.0f), 13, view, false);
            if (!(view instanceof yc2) ? view.isAttachedToWindow() : ((yc2) view).O0) {
                this.u.a();
            }
        }
        tl tlVar2 = this.u;
        if (tlVar2 != null) {
            tlVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(z77 z77Var, int i, atb atbVar) {
        int i2;
        vf7 vf7Var;
        boolean z;
        int i3;
        int i4;
        if (atbVar != null) {
            atbVar.b();
        } else {
            etb.h1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (z77Var != null) {
                i4 = z77Var.e1();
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
            int v0 = etb.v0(etb.r8[i], atbVar);
            this.B = v0;
            this.A = v0;
            this.z = v0;
            this.j = false;
            this.i = false;
            return;
        }
        if (z77Var != null) {
            i2 = z77Var.K1;
        } else {
            i2 = dgc.t0;
        }
        wf7 wf7Var = fg7.s1(i2).F3;
        if (wf7Var != null) {
            vf7Var = wf7Var.d(i);
        } else {
            vf7Var = null;
        }
        if (vf7Var == null) {
            if (z77Var != null && z77Var.O3()) {
                i3 = etb.Rb;
            } else {
                i3 = etb.Ld;
            }
            int v02 = etb.v0(i3, atbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = vf7Var.e(0, atbVar);
        this.A = vf7Var.e(1, atbVar);
        int e = vf7Var.e(2, atbVar);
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

    public final int n(atb atbVar) {
        View view;
        this.R = false;
        int i = etb.q7;
        this.y = etb.v0(i, atbVar);
        this.z = etb.v0(i, atbVar);
        this.i = false;
        this.j = false;
        this.x = etb.p1(0.1f, etb.v0(i, atbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new tl(gl.M(20.0f), 13, view, false);
            if (!(view instanceof yc2) ? view.isAttachedToWindow() : ((yc2) view).O0) {
                this.t.a();
            }
        }
        tl tlVar = this.t;
        if (tlVar != null && tlVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ae6 ae6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                ae6 ae6Var2 = this.h;
                if (ae6Var2 != null) {
                    ae6Var2.a();
                }
            }
        } else if (!z2 && (ae6Var = this.h) != null) {
            ae6Var.c = -1L;
            ae6Var.b = -1L;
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
        this.x = etb.p1(f, i);
        this.C = i;
    }
}
