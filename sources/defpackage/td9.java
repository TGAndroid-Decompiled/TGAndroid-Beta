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
public final class td9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final lm E;
    public final lm F;
    public final lm G;
    public final lm H;
    public final lm I;
    public final mn J;
    public final mn K;
    public final mn L;
    public final mn M;
    public final mn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public wqb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public sd9[] a0;
    public float b0;
    public boolean c0;
    public uc6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public um t;
    public um u;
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

    public td9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new xd(this, (byte) 13));
        }
        r53 r53Var = r53.h;
        this.E = new lm(view, 400L, r53Var, 0);
        this.F = new lm(view, 400L, r53Var, 0);
        this.G = new lm(view, 400L, r53Var, 0);
        this.H = new lm(view, 400L, r53Var, 0);
        this.I = new lm(view, 400L, r53Var, 0);
        this.J = new mn(view, 0L, 400L, r53Var);
        this.K = new mn(view, 0L, 400L, r53Var);
        this.L = new mn(view, 0L, 440L, r53Var);
        this.M = new mn(view, 0L, 320L, r53Var);
        this.N = new mn(view, 0L, 320L, r53Var);
    }

    public final int a(s67 s67Var, TLRPC.User user, TLRPC.Chat chat, wqb wqbVar, int i) {
        boolean o;
        boolean z;
        lm lmVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        s67 s67Var2;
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
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        if (s67Var != null && !s67Var.O3() && i != 2 && (tL_peerColorCollectible = s67Var.g1) != null) {
            return l(s67Var, tL_peerColorCollectible, wqbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (s67Var != null && s67Var.q4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        lm lmVar2 = this.I;
        float f2 = 0.1f;
        if (s67Var == null) {
            this.R = true;
            this.S = i;
            this.T = wqbVar;
            this.U = asb.b;
            this.j = false;
            this.i = false;
            int v02 = brb.v0(brb.Ld, wqbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = brb.p1(f, v02);
            this.C = h();
            int v03 = brb.v0(brb.Nd, wqbVar);
            this.y = v03;
            return lmVar2.a(v03, false);
        }
        int i4 = s67Var.K1;
        if (i == 4 && (message4 = s67Var.k) != null && s67.n1(message4) != null && (s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = s67.n1(s67Var.k).user_id;
            if (j != 0) {
                user3 = ye7.t1(i4).Y1(Long.valueOf(j));
            } else {
                user3 = null;
            }
            if (!s67Var.O3() && i != 2 && user3 != null) {
                TLRPC.PeerColor peerColor3 = user3.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor3, wqbVar);
                }
            }
            if (user3 != null) {
                i3 = nec.f(user3);
                lmVar = lmVar2;
                this.v = nec.g(user3);
            } else {
                lmVar = lmVar2;
                i3 = 0;
            }
            m(s67Var, i3, wqbVar);
            this.x = brb.p1(0.1f, this.z);
            this.y = this.z;
        } else {
            lmVar = lmVar2;
            if (i != 0 && (s67Var.e1 >= 0 || (s67Var.k != null && (((s67Var.p3() || fh3.B(s67.B0(s67Var.k))) && user4 != null) || ((s67Var.n3() && chat != null) || (((message3 = s67Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (s67Var.q4() && (peerColor2 = s67Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = s67Var.e1;
                if (i5 < 0) {
                    if (s67Var.q4() && (peerColor = s67Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = s67Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = fh3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(-n));
                                if (!s67Var.O3() && i != 2 && N0 != null) {
                                    TLRPC.PeerColor peerColor4 = N0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor4, wqbVar);
                                    }
                                }
                                if (N0 != null) {
                                    i2 = de2.F(N0);
                                }
                                if (i == 3) {
                                    this.v = de2.G(N0);
                                }
                            } else {
                                TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(n));
                                if (!s67Var.O3() && i != 2 && Y1 != null) {
                                    TLRPC.PeerColor peerColor5 = Y1.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor5, wqbVar);
                                    }
                                }
                                if (Y1 != null) {
                                    i2 = nec.f(Y1);
                                }
                                if (i == 3) {
                                    this.v = nec.g(Y1);
                                }
                            }
                        } else if (fh3.B(s67.B0(message5)) && user4 != null) {
                            if (s67Var.O3()) {
                                user2 = aec.h(i4).f();
                            } else {
                                user2 = user4;
                            }
                            if (user2 != null) {
                                user4 = user2;
                            }
                            if (!s67Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user4.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor6, wqbVar);
                                }
                            }
                            i5 = nec.f(user4);
                            if (i == 3) {
                                this.v = nec.g(user4);
                            }
                        } else if (s67Var.p3() && user4 != null) {
                            if (!s67Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user4.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor7, wqbVar);
                                }
                            }
                            i5 = nec.f(user4);
                            if (i == 3) {
                                this.v = nec.g(user4);
                            }
                        } else if (s67Var.n3() && chat != null) {
                            if (!s67Var.O3() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor8, wqbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long Z0 = s67Var.Z0();
                                if (Z0 >= 0) {
                                    TLRPC.User Y12 = ye7.t1(i4).Y1(Long.valueOf(Z0));
                                    F = nec.f(Y12);
                                    if (i == 3) {
                                        this.v = nec.g(Y12);
                                    }
                                } else {
                                    TLRPC.Chat N02 = ye7.t1(i4).N0(Long.valueOf(-Z0));
                                    F = de2.F(N02);
                                    if (i == 3) {
                                        this.v = de2.G(N02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = de2.F(chat);
                                if (i == 3) {
                                    this.v = de2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(s67Var, i5, wqbVar);
                this.x = brb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (s67Var.e1 >= 0 || ((message = s67Var.k) != null && s67Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (s67Var2 = s67Var.C).k) != null && message2.from_id != null && (s67Var2.p3() || fh3.B(s67.B0(s67Var.k)) || s67Var.C.n3()))))) {
                int i6 = s67Var.e1;
                if (i6 < 0) {
                    boolean B = fh3.B(s67.B0(s67Var.C.k));
                    s67 s67Var3 = s67Var.C;
                    if (B) {
                        if (s67Var3.O3()) {
                            user4 = aec.h(s67Var.C.K1).f();
                        }
                        if (user4 != null) {
                            i6 = nec.f(user4);
                            this.v = nec.g(user4);
                        }
                        i6 = 0;
                    } else if (s67Var3.p3()) {
                        TLRPC.User Y13 = ye7.t1(i4).Y1(Long.valueOf(s67Var.C.k.from_id.user_id));
                        if (!s67Var.O3() && i != 2 && Y13 != null) {
                            TLRPC.PeerColor peerColor9 = Y13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor9, wqbVar);
                            }
                        }
                        if (Y13 != null) {
                            i6 = nec.f(Y13);
                            this.v = nec.g(Y13);
                        }
                        i6 = 0;
                    } else {
                        if (s67Var.C.n3()) {
                            TLRPC.Chat N03 = ye7.t1(i4).N0(Long.valueOf(s67Var.C.k.from_id.channel_id));
                            if (!s67Var.O3() && i != 2 && N03 != null) {
                                TLRPC.PeerColor peerColor10 = N03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(s67Var, (TLRPC.TL_peerColorCollectible) peerColor10, wqbVar);
                                }
                            }
                            if (N03 != null) {
                                i6 = de2.F(N03);
                                this.v = de2.G(N03);
                            }
                        }
                        i6 = 0;
                    }
                }
                m(s67Var.C, i6, wqbVar);
                this.x = brb.p1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int v04 = brb.v0(brb.Ld, wqbVar);
                this.B = v04;
                this.A = v04;
                this.z = v04;
                this.x = brb.p1(0.1f, v04);
                this.y = brb.v0(brb.Nd, wqbVar);
            }
        }
        if (s67Var.O5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = brb.v0(brb.Od, wqbVar);
        } else if (s67Var.O3() || i == 2) {
            if (i == 2 && !s67Var.O3()) {
                v0 = brb.v0(brb.gl, wqbVar);
                this.B = v0;
                this.A = v0;
                this.z = v0;
            } else {
                int i7 = brb.Rb;
                Integer y0 = brb.y0(i7, wqbVar);
                if (y0 != null) {
                    v0 = y0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = brb.Sb;
                    }
                    v0 = brb.v0(i7, wqbVar);
                }
                this.B = v0;
                this.A = v0;
                this.z = v0;
            }
            if (this.j) {
                this.V = true;
                this.z = brb.p1(0.2f, v0);
                this.A = brb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = brb.p1(0.35f, v0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = brb.p1(f2, i8);
            int i9 = brb.Tb;
            this.y = brb.v0(i9, wqbVar);
            if (s67Var.P2() && s67Var.O3()) {
                this.x = co2.l(brb.v0(brb.Oa, wqbVar), co2.l(brb.v0(brb.La, wqbVar), brb.v0(brb.ua, wqbVar)));
                this.y = brb.y0(i9, wqbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = s67Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new um(hm.L(20.0f), 13, view, false);
            if (!(view instanceof bd2) ? view.isAttachedToWindow() : ((bd2) view).O0) {
                this.t.a();
            }
        }
        um umVar = this.t;
        if (umVar != null) {
            z2 = true;
            if (umVar.j(this.v, true)) {
                this.c0 = false;
            }
        } else {
            z2 = true;
        }
        um umVar2 = this.u;
        if (umVar2 != null) {
            umVar2.j(this.w, z2);
        }
        this.C = h();
        return lmVar.a(this.y, false);
    }

    public final void b() {
        td9 td9Var;
        if (this.R && this.U != asb.b) {
            try {
                td9Var = this;
            } catch (Exception e) {
                e = e;
                td9Var = this;
            }
            try {
                td9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                td9Var.R = false;
                fd4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(hm.L((int) Math.floor(rha.U0 / 3.0f)), hm.L(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float L = hm.L(f2);
        fArr[3] = L;
        fArr[2] = L;
        float L2 = hm.L(f3);
        fArr[5] = L2;
        fArr[4] = L2;
        float max2 = Math.max(hm.L((int) Math.floor(rha.U0 / 3.0f)), hm.L(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        nm nmVar;
        float d;
        int i;
        um umVar;
        float f2;
        b();
        if (!z2) {
            int p1 = brb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (k0f.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        um umVar2 = this.t;
        if (umVar2 != null) {
            if (!this.c0) {
                Drawable drawable = umVar2.f[0];
                if ((drawable instanceof wm) && (nmVar = ((wm) drawable).k) != null && nmVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new sd9[]{new sd9(4.0f, -6.33f, 1.0f, 1.0f), new sd9(30.0f, 3.0f, 0.78f, 0.9f), new sd9(46.0f, -17.0f, 0.6f, 0.6f), new sd9(69.66f, -0.666f, 0.87f, 0.7f), new sd9(98.0f, -12.6f, 1.03f, 0.3f), new sd9(51.0f, 24.0f, 1.0f, 0.5f), new sd9(6.33f, 20.0f, 0.77f, 0.7f), new sd9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new sd9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - hm.L(15.0f), rectF.centerX());
                        if (z) {
                            max -= hm.L(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + hm.L(21.0f));
                        um umVar3 = this.u;
                        if (umVar3 != null) {
                            umVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            sd9[] sd9VarArr = this.a0;
                            if (i2 < sd9VarArr.length) {
                                if (i2 != 0 || (umVar = this.u) == null || this.w == 0) {
                                    umVar = this.t;
                                }
                                sd9 sd9Var = sd9VarArr[i2];
                                if (!sd9Var.e || z) {
                                    if (umVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    umVar.w = (int) (f2 * 255.0f * sd9Var.d * this.r);
                                    float L = max - hm.L(sd9Var.a);
                                    float L2 = hm.L(sd9Var.b) + min;
                                    float L3 = hm.L(10.0f) * sd9Var.c * d;
                                    umVar.setBounds((int) (L - L3), (int) (L2 - L3), (int) (L + L3), (int) (L2 + L3));
                                    umVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        uc6 uc6Var;
        float max = Math.max(hm.L((int) Math.floor(rha.U0 / 3.0f)), hm.L(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float L = hm.L(f2);
        fArr[3] = L;
        fArr[2] = L;
        float L2 = hm.L(f3);
        fArr[5] = L2;
        fArr[4] = L2;
        float max2 = Math.max(hm.L((int) Math.floor(rha.U0 / 3.0f)), hm.L(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((uc6Var = this.h) == null || !uc6Var.d())) {
            uc6 uc6Var2 = this.h;
            if (uc6Var2 != null) {
                uc6Var2.b = -1L;
                return;
            }
            return;
        }
        uc6 uc6Var3 = this.h;
        if (uc6Var3 == null) {
            uc6Var3 = new uc6();
            this.h = uc6Var3;
            uc6Var3.D = true;
            uc6Var3.t = 3.5f;
            uc6Var3.u = 0.5f;
        }
        uc6Var3.g(brb.p1(0.1f, this.z), brb.p1(0.3f, this.z), brb.p1(0.3f, this.z), brb.p1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(hm.L(1.0f));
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
        um umVar = this.t;
        if (umVar != null) {
            umVar.d.e(true, 1.0f);
        }
    }

    public final int l(s67 s67Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, wqb wqbVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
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
            if (s67Var != null) {
                i2 = s67Var.e1();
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
        this.x = brb.p1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new um(hm.L(20.0f), 13, view, false);
            if (!(view instanceof bd2) ? view.isAttachedToWindow() : ((bd2) view).O0) {
                this.t.a();
            }
        }
        um umVar = this.t;
        if (umVar != null && umVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new um(hm.L(20.0f), 13, view, false);
            if (!(view instanceof bd2) ? view.isAttachedToWindow() : ((bd2) view).O0) {
                this.u.a();
            }
        }
        um umVar2 = this.u;
        if (umVar2 != null) {
            umVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(s67 s67Var, int i, wqb wqbVar) {
        int i2;
        oe7 oe7Var;
        boolean z;
        int i3;
        int i4;
        if (wqbVar != null) {
            wqbVar.a();
        } else {
            brb.h1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (s67Var != null) {
                i4 = s67Var.e1();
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
            int v0 = brb.v0(brb.r8[i], wqbVar);
            this.B = v0;
            this.A = v0;
            this.z = v0;
            this.j = false;
            this.i = false;
            return;
        }
        if (s67Var != null) {
            i2 = s67Var.K1;
        } else {
            i2 = aec.t0;
        }
        pe7 pe7Var = ye7.t1(i2).F3;
        if (pe7Var != null) {
            oe7Var = pe7Var.d(i);
        } else {
            oe7Var = null;
        }
        if (oe7Var == null) {
            if (s67Var != null && s67Var.O3()) {
                i3 = brb.Rb;
            } else {
                i3 = brb.Ld;
            }
            int v02 = brb.v0(i3, wqbVar);
            this.B = v02;
            this.A = v02;
            this.z = v02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = oe7Var.e(0, wqbVar);
        this.A = oe7Var.e(1, wqbVar);
        int e = oe7Var.e(2, wqbVar);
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

    public final int n(wqb wqbVar) {
        View view;
        this.R = false;
        int i = brb.q7;
        this.y = brb.v0(i, wqbVar);
        this.z = brb.v0(i, wqbVar);
        this.i = false;
        this.j = false;
        this.x = brb.p1(0.1f, brb.v0(i, wqbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new um(hm.L(20.0f), 13, view, false);
            if (!(view instanceof bd2) ? view.isAttachedToWindow() : ((bd2) view).O0) {
                this.t.a();
            }
        }
        um umVar = this.t;
        if (umVar != null && umVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        uc6 uc6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                uc6 uc6Var2 = this.h;
                if (uc6Var2 != null) {
                    uc6Var2.a();
                }
            }
        } else if (!z2 && (uc6Var = this.h) != null) {
            uc6Var.c = -1L;
            uc6Var.b = -1L;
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
        this.x = brb.p1(f, i);
        this.C = i;
    }
}
