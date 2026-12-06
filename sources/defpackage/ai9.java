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
public final class ai9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final yl E;
    public final yl F;
    public final yl G;
    public final yl H;
    public final yl I;
    public final zm J;
    public final zm K;
    public final zm L;
    public final zm M;
    public final zm N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public nvb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public zh9[] a0;
    public float b0;
    public boolean c0;
    public lf6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public hm t;
    public hm u;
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

    public ai9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new jd(this, (byte) 14));
        }
        n63 n63Var = n63.h;
        this.E = new yl(view, 400L, n63Var, 0);
        this.F = new yl(view, 400L, n63Var, 0);
        this.G = new yl(view, 400L, n63Var, 0);
        this.H = new yl(view, 400L, n63Var, 0);
        this.I = new yl(view, 400L, n63Var, 0);
        this.J = new zm(view, 0L, 400L, n63Var);
        this.K = new zm(view, 0L, 400L, n63Var);
        this.L = new zm(view, 0L, 440L, n63Var);
        this.M = new zm(view, 0L, 320L, n63Var);
        this.N = new zm(view, 0L, 320L, n63Var);
    }

    public final int a(k97 k97Var, TLRPC.User user, TLRPC.Chat chat, nvb nvbVar, int i) {
        boolean o;
        boolean z;
        yl ylVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        k97 k97Var2;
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
        int w0;
        boolean z2;
        View view;
        TLRPC.Message message4;
        TLRPC.User user3;
        int i3;
        float f;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user4 = user;
        this.R = false;
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        if (k97Var != null && !k97Var.P3() && i != 2 && (tL_peerColorCollectible = k97Var.g1) != null) {
            return l(k97Var, tL_peerColorCollectible, nvbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (k97Var != null && k97Var.r4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        yl ylVar2 = this.I;
        float f2 = 0.1f;
        if (k97Var == null) {
            this.R = true;
            this.S = i;
            this.T = nvbVar;
            this.U = qwb.b;
            this.j = false;
            this.i = false;
            int w02 = svb.w0(svb.Ld, nvbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = svb.r1(f, w02);
            this.C = h();
            int w03 = svb.w0(svb.Nd, nvbVar);
            this.y = w03;
            return ylVar2.a(w03, false);
        }
        int i4 = k97Var.K1;
        if (i == 4 && (message4 = k97Var.k) != null && k97.o1(message4) != null && (k97.o1(k97Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = k97.o1(k97Var.k).user_id;
            if (j != 0) {
                user3 = qh7.s1(i4).X1(Long.valueOf(j));
            } else {
                user3 = null;
            }
            if (!k97Var.P3() && i != 2 && user3 != null) {
                TLRPC.PeerColor peerColor3 = user3.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor3, nvbVar);
                }
            }
            if (user3 != null) {
                i3 = ijc.f(user3);
                ylVar = ylVar2;
                this.v = ijc.g(user3);
            } else {
                ylVar = ylVar2;
                i3 = 0;
            }
            m(k97Var, i3, nvbVar);
            this.x = svb.r1(0.1f, this.z);
            this.y = this.z;
        } else {
            ylVar = ylVar2;
            if (i != 0 && (k97Var.e1 >= 0 || (k97Var.k != null && (((k97Var.q3() || ai3.B(k97.B0(k97Var.k))) && user4 != null) || ((k97Var.o3() && chat != null) || (((message3 = k97Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (k97Var.r4() && (peerColor2 = k97Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = k97Var.e1;
                if (i5 < 0) {
                    if (k97Var.r4() && (peerColor = k97Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = k97Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = ai3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat M0 = qh7.s1(i4).M0(Long.valueOf(-n));
                                if (!k97Var.P3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor4 = M0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor4, nvbVar);
                                    }
                                }
                                if (M0 != null) {
                                    i2 = se2.F(M0);
                                }
                                if (i == 3) {
                                    this.v = se2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(n));
                                if (!k97Var.P3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor5 = X1.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor5, nvbVar);
                                    }
                                }
                                if (X1 != null) {
                                    i2 = ijc.f(X1);
                                }
                                if (i == 3) {
                                    this.v = ijc.g(X1);
                                }
                            }
                        } else if (ai3.B(k97.B0(message5)) && user4 != null) {
                            if (k97Var.P3()) {
                                user2 = uic.h(i4).f();
                            } else {
                                user2 = user4;
                            }
                            if (user2 != null) {
                                user4 = user2;
                            }
                            if (!k97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user4.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor6, nvbVar);
                                }
                            }
                            i5 = ijc.f(user4);
                            if (i == 3) {
                                this.v = ijc.g(user4);
                            }
                        } else if (k97Var.q3() && user4 != null) {
                            if (!k97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user4.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor7, nvbVar);
                                }
                            }
                            i5 = ijc.f(user4);
                            if (i == 3) {
                                this.v = ijc.g(user4);
                            }
                        } else if (k97Var.o3() && chat != null) {
                            if (!k97Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor8, nvbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = k97Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = qh7.s1(i4).X1(Long.valueOf(a1));
                                    F = ijc.f(X12);
                                    if (i == 3) {
                                        this.v = ijc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = qh7.s1(i4).M0(Long.valueOf(-a1));
                                    F = se2.F(M02);
                                    if (i == 3) {
                                        this.v = se2.G(M02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = se2.F(chat);
                                if (i == 3) {
                                    this.v = se2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(k97Var, i5, nvbVar);
                this.x = svb.r1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (k97Var.e1 >= 0 || ((message = k97Var.k) != null && k97Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (k97Var2 = k97Var.C).k) != null && message2.from_id != null && (k97Var2.q3() || ai3.B(k97.B0(k97Var.k)) || k97Var.C.o3()))))) {
                int i6 = k97Var.e1;
                if (i6 < 0) {
                    boolean B = ai3.B(k97.B0(k97Var.C.k));
                    k97 k97Var3 = k97Var.C;
                    if (B) {
                        if (k97Var3.P3()) {
                            user4 = uic.h(k97Var.C.K1).f();
                        }
                        if (user4 != null) {
                            i6 = ijc.f(user4);
                            this.v = ijc.g(user4);
                        }
                        i6 = 0;
                    } else if (k97Var3.q3()) {
                        TLRPC.User X13 = qh7.s1(i4).X1(Long.valueOf(k97Var.C.k.from_id.user_id));
                        if (!k97Var.P3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor9, nvbVar);
                            }
                        }
                        if (X13 != null) {
                            i6 = ijc.f(X13);
                            this.v = ijc.g(X13);
                        }
                        i6 = 0;
                    } else {
                        if (k97Var.C.o3()) {
                            TLRPC.Chat M03 = qh7.s1(i4).M0(Long.valueOf(k97Var.C.k.from_id.channel_id));
                            if (!k97Var.P3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor10 = M03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(k97Var, (TLRPC.TL_peerColorCollectible) peerColor10, nvbVar);
                                }
                            }
                            if (M03 != null) {
                                i6 = se2.F(M03);
                                this.v = se2.G(M03);
                            }
                        }
                        i6 = 0;
                    }
                }
                m(k97Var.C, i6, nvbVar);
                this.x = svb.r1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int w04 = svb.w0(svb.Ld, nvbVar);
                this.B = w04;
                this.A = w04;
                this.z = w04;
                this.x = svb.r1(0.1f, w04);
                this.y = svb.w0(svb.Nd, nvbVar);
            }
        }
        if (k97Var.Q5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = svb.w0(svb.Od, nvbVar);
        } else if (k97Var.P3() || i == 2) {
            if (i == 2 && !k97Var.P3()) {
                w0 = svb.w0(svb.el, nvbVar);
                this.B = w0;
                this.A = w0;
                this.z = w0;
            } else {
                int i7 = svb.Rb;
                Integer z0 = svb.z0(i7, nvbVar);
                if (z0 != null) {
                    w0 = z0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = svb.Sb;
                    }
                    w0 = svb.w0(i7, nvbVar);
                }
                this.B = w0;
                this.A = w0;
                this.z = w0;
            }
            if (this.j) {
                this.V = true;
                this.z = svb.r1(0.2f, w0);
                this.A = svb.r1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = svb.r1(0.35f, w0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = svb.r1(f2, i8);
            int i9 = svb.Tb;
            this.y = svb.w0(i9, nvbVar);
            if (k97Var.Q2() && k97Var.P3()) {
                this.x = qo2.k(svb.w0(svb.Oa, nvbVar), qo2.k(svb.w0(svb.La, nvbVar), svb.w0(svb.ua, nvbVar)));
                this.y = svb.z0(i9, nvbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = k97Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new hm(ul.M(20.0f), 13, view, false);
            if (!(view instanceof qd2) ? view.isAttachedToWindow() : ((qd2) view).N0) {
                this.t.a();
            }
        }
        hm hmVar = this.t;
        if (hmVar != null) {
            z2 = true;
            if (hmVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z2 = true;
        }
        hm hmVar2 = this.u;
        if (hmVar2 != null) {
            hmVar2.j(this.w, z2);
        }
        this.C = h();
        return ylVar.a(this.y, false);
    }

    public final void b() {
        ai9 ai9Var;
        if (this.R && this.U != qwb.b) {
            try {
                ai9Var = this;
            } catch (Exception e) {
                e = e;
                ai9Var = this;
            }
            try {
                ai9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                ai9Var.R = false;
                if4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(ul.M((int) Math.floor(fma.T0 / 3.0f)), ul.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = ul.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = ul.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(ul.M((int) Math.floor(fma.T0 / 3.0f)), ul.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        am amVar;
        float d;
        int i;
        hm hmVar;
        float f2;
        b();
        if (!z2) {
            int r1 = svb.r1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(r1);
            float[] fArr = this.e;
            if (s5f.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        hm hmVar2 = this.t;
        if (hmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = hmVar2.f[0];
                if ((drawable instanceof jm) && (amVar = ((jm) drawable).k) != null && amVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new zh9[]{new zh9(4.0f, -6.33f, 1.0f, 1.0f), new zh9(30.0f, 3.0f, 0.78f, 0.9f), new zh9(46.0f, -17.0f, 0.6f, 0.6f), new zh9(69.66f, -0.666f, 0.87f, 0.7f), new zh9(98.0f, -12.6f, 1.03f, 0.3f), new zh9(51.0f, 24.0f, 1.0f, 0.5f), new zh9(6.33f, 20.0f, 0.77f, 0.7f), new zh9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new zh9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - ul.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= ul.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + ul.M(21.0f));
                        hm hmVar3 = this.u;
                        if (hmVar3 != null) {
                            hmVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            zh9[] zh9VarArr = this.a0;
                            if (i2 < zh9VarArr.length) {
                                if (i2 != 0 || (hmVar = this.u) == null || this.w == 0) {
                                    hmVar = this.t;
                                }
                                zh9 zh9Var = zh9VarArr[i2];
                                if (!zh9Var.e || z) {
                                    if (hmVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    hmVar.w = (int) (f2 * 255.0f * zh9Var.d * this.r);
                                    float M = max - ul.M(zh9Var.a);
                                    float M2 = ul.M(zh9Var.b) + min;
                                    float M3 = ul.M(10.0f) * zh9Var.c * d;
                                    hmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    hmVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        lf6 lf6Var;
        float max = Math.max(ul.M((int) Math.floor(fma.T0 / 3.0f)), ul.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = ul.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = ul.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(ul.M((int) Math.floor(fma.T0 / 3.0f)), ul.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((lf6Var = this.h) == null || !lf6Var.d())) {
            lf6 lf6Var2 = this.h;
            if (lf6Var2 != null) {
                lf6Var2.b = -1L;
                return;
            }
            return;
        }
        lf6 lf6Var3 = this.h;
        if (lf6Var3 == null) {
            lf6Var3 = new lf6();
            this.h = lf6Var3;
            lf6Var3.D = true;
            lf6Var3.t = 3.5f;
            lf6Var3.u = 0.5f;
        }
        lf6Var3.g(svb.r1(0.1f, this.z), svb.r1(0.3f, this.z), svb.r1(0.3f, this.z), svb.r1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(ul.M(1.0f));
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
        hm hmVar = this.t;
        if (hmVar != null) {
            hmVar.d.e(true, 1.0f);
        }
    }

    public final int l(k97 k97Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, nvb nvbVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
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
            if (k97Var != null) {
                i2 = k97Var.f1();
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
        this.x = svb.r1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new hm(ul.M(20.0f), 13, view, false);
            if (!(view instanceof qd2) ? view.isAttachedToWindow() : ((qd2) view).N0) {
                this.t.a();
            }
        }
        hm hmVar = this.t;
        if (hmVar != null && hmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new hm(ul.M(20.0f), 13, view, false);
            if (!(view instanceof qd2) ? view.isAttachedToWindow() : ((qd2) view).N0) {
                this.u.a();
            }
        }
        hm hmVar2 = this.u;
        if (hmVar2 != null) {
            hmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(k97 k97Var, int i, nvb nvbVar) {
        int i2;
        gh7 gh7Var;
        boolean z;
        int i3;
        int i4;
        if (nvbVar != null) {
            nvbVar.b();
        } else {
            svb.j1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (k97Var != null) {
                i4 = k97Var.f1();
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
            int w0 = svb.w0(svb.r8[i], nvbVar);
            this.B = w0;
            this.A = w0;
            this.z = w0;
            this.j = false;
            this.i = false;
            return;
        }
        if (k97Var != null) {
            i2 = k97Var.K1;
        } else {
            i2 = uic.t0;
        }
        hh7 hh7Var = qh7.s1(i2).H3;
        if (hh7Var != null) {
            gh7Var = hh7Var.d(i);
        } else {
            gh7Var = null;
        }
        if (gh7Var == null) {
            if (k97Var != null && k97Var.P3()) {
                i3 = svb.Rb;
            } else {
                i3 = svb.Ld;
            }
            int w02 = svb.w0(i3, nvbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = gh7Var.e(0, nvbVar);
        this.A = gh7Var.e(1, nvbVar);
        int e = gh7Var.e(2, nvbVar);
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

    public final int n(nvb nvbVar) {
        View view;
        this.R = false;
        int i = svb.q7;
        this.y = svb.w0(i, nvbVar);
        this.z = svb.w0(i, nvbVar);
        this.i = false;
        this.j = false;
        this.x = svb.r1(0.1f, svb.w0(i, nvbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new hm(ul.M(20.0f), 13, view, false);
            if (!(view instanceof qd2) ? view.isAttachedToWindow() : ((qd2) view).N0) {
                this.t.a();
            }
        }
        hm hmVar = this.t;
        if (hmVar != null && hmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        lf6 lf6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                lf6 lf6Var2 = this.h;
                if (lf6Var2 != null) {
                    lf6Var2.a();
                }
            }
        } else if (!z2 && (lf6Var = this.h) != null) {
            lf6Var.c = -1L;
            lf6Var.b = -1L;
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
        this.x = svb.r1(f, i);
        this.C = i;
    }
}
