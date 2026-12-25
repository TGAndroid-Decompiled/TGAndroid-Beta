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
public final class sr9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final gn E;
    public final gn F;
    public final gn G;
    public final gn H;
    public final gn I;
    public final io J;
    public final io K;
    public final io L;
    public final io M;
    public final io N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public z6c T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public rr9[] a0;
    public float b0;
    public boolean c0;
    public ao6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public pn t;
    public pn u;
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

    public sr9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ke(this, (byte) 14));
        }
        k93 k93Var = k93.h;
        this.E = new gn(view, 400L, k93Var, 0);
        this.F = new gn(view, 400L, k93Var, 0);
        this.G = new gn(view, 400L, k93Var, 0);
        this.H = new gn(view, 400L, k93Var, 0);
        this.I = new gn(view, 400L, k93Var, 0);
        this.J = new io(view, 0L, 400L, k93Var);
        this.K = new io(view, 0L, 400L, k93Var);
        this.L = new io(view, 0L, 440L, k93Var);
        this.M = new io(view, 0L, 320L, k93Var);
        this.N = new io(view, 0L, 320L, k93Var);
    }

    public final int a(qh7 qh7Var, TLRPC.User user, TLRPC.Chat chat, z6c z6cVar, int i) {
        boolean o;
        boolean z;
        gn gnVar;
        ArrayList<Integer> arrayList;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        qh7 qh7Var2;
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
        int u0;
        TLRPC.Message message4;
        int i3;
        float f;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user3 = user;
        this.R = false;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        if (qh7Var != null && !qh7Var.a4() && i != 2 && (tL_peerColorCollectible = qh7Var.g1) != null) {
            return l(qh7Var, tL_peerColorCollectible, z6cVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (qh7Var != null && qh7Var.C4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        gn gnVar2 = this.I;
        float f2 = 0.1f;
        if (qh7Var == null) {
            this.R = true;
            this.S = i;
            this.T = z6cVar;
            this.U = f8c.b;
            this.j = false;
            this.i = false;
            int u02 = d7c.u0(d7c.Fd, z6cVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = d7c.q1(f, u02);
            this.C = h();
            int u03 = d7c.u0(d7c.Hd, z6cVar);
            this.y = u03;
            return gnVar2.a(u03, false);
        }
        int i4 = qh7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        TLRPC.User user4 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i == 4 && (message4 = qh7Var.k) != null && qh7.r1(message4) != null && (qh7.r1(qh7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = qh7.r1(qh7Var.k).user_id;
            if (j != 0) {
                user4 = cq7.w1(i4).b2(Long.valueOf(j));
            }
            TLRPC.User user5 = user4;
            if (!qh7Var.a4() && i != 2 && user5 != null) {
                TLRPC.PeerColor peerColor3 = user5.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor3, z6cVar);
                }
            }
            if (user5 != null) {
                i3 = lvc.f(user5);
                gnVar = gnVar2;
                this.v = lvc.g(user5);
            } else {
                gnVar = gnVar2;
                i3 = 0;
            }
            m(qh7Var, i3, z6cVar);
            this.x = d7c.q1(0.1f, this.z);
            this.y = this.z;
        } else {
            gnVar = gnVar2;
            if (i != 0 && (qh7Var.e1 >= 0 || (qh7Var.k != null && (((qh7Var.B3() || im3.B(qh7.E0(qh7Var.k))) && user3 != null) || ((qh7Var.z3() && chat != null) || (((message3 = qh7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (qh7Var.C4() && (peerColor2 = qh7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = qh7Var.e1;
                if (i5 < 0) {
                    if (qh7Var.C4() && (peerColor = qh7Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = qh7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = im3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat O0 = cq7.w1(i4).O0(Long.valueOf(-n));
                                if (!qh7Var.a4() && i != 2 && O0 != null) {
                                    TLRPC.PeerColor peerColor4 = O0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor4, z6cVar);
                                    }
                                }
                                if (O0 != null) {
                                    i2 = fh2.F(O0);
                                }
                                if (i == 3) {
                                    this.v = fh2.G(O0);
                                }
                            } else {
                                TLRPC.User b2 = cq7.w1(i4).b2(Long.valueOf(n));
                                if (!qh7Var.a4() && i != 2 && b2 != null) {
                                    TLRPC.PeerColor peerColor5 = b2.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor5, z6cVar);
                                    }
                                }
                                if (b2 != null) {
                                    i2 = lvc.f(b2);
                                }
                                if (i == 3) {
                                    this.v = lvc.g(b2);
                                }
                            }
                        } else if (im3.B(qh7.E0(message5)) && user3 != null) {
                            if (qh7Var.a4()) {
                                user2 = yuc.h(i4).f();
                            } else {
                                user2 = user3;
                            }
                            if (user2 != null) {
                                user3 = user2;
                            }
                            if (!qh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user3.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor6, z6cVar);
                                }
                            }
                            i5 = lvc.f(user3);
                            if (i == 3) {
                                this.v = lvc.g(user3);
                            }
                        } else if (qh7Var.B3() && user3 != null) {
                            if (!qh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user3.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor7, z6cVar);
                                }
                            }
                            i5 = lvc.f(user3);
                            if (i == 3) {
                                this.v = lvc.g(user3);
                            }
                        } else if (qh7Var.z3() && chat != null) {
                            if (!qh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor8, z6cVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long d1 = qh7Var.d1();
                                if (d1 >= 0) {
                                    TLRPC.User b22 = cq7.w1(i4).b2(Long.valueOf(d1));
                                    F = lvc.f(b22);
                                    if (i == 3) {
                                        this.v = lvc.g(b22);
                                    }
                                } else {
                                    TLRPC.Chat O02 = cq7.w1(i4).O0(Long.valueOf(-d1));
                                    F = fh2.F(O02);
                                    if (i == 3) {
                                        this.v = fh2.G(O02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = fh2.F(chat);
                                if (i == 3) {
                                    this.v = fh2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(qh7Var, i5, z6cVar);
                this.x = d7c.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (qh7Var.e1 >= 0 || ((message = qh7Var.k) != null && qh7Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (qh7Var2 = qh7Var.C).k) != null && message2.from_id != null && (qh7Var2.B3() || im3.B(qh7.E0(qh7Var.k)) || qh7Var.C.z3()))))) {
                int i6 = qh7Var.e1;
                if (i6 < 0) {
                    boolean B = im3.B(qh7.E0(qh7Var.C.k));
                    qh7 qh7Var3 = qh7Var.C;
                    if (B) {
                        if (qh7Var3.a4()) {
                            user3 = yuc.h(qh7Var.C.K1).f();
                        }
                        if (user3 != null) {
                            i6 = lvc.f(user3);
                            this.v = lvc.g(user3);
                        }
                        i6 = 0;
                    } else if (qh7Var3.B3()) {
                        TLRPC.User b23 = cq7.w1(i4).b2(Long.valueOf(qh7Var.C.k.from_id.user_id));
                        if (!qh7Var.a4() && i != 2 && b23 != null) {
                            TLRPC.PeerColor peerColor9 = b23.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor9, z6cVar);
                            }
                        }
                        if (b23 != null) {
                            TLRPC.PeerColor peerColor10 = b23.color;
                            if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor10;
                            }
                        }
                        if (b23 != null) {
                            i6 = lvc.f(b23);
                            this.v = lvc.g(b23);
                        }
                        i6 = 0;
                    } else {
                        if (qh7Var.C.z3()) {
                            TLRPC.Chat O03 = cq7.w1(i4).O0(Long.valueOf(qh7Var.C.k.from_id.channel_id));
                            if (!qh7Var.a4() && i != 2 && O03 != null) {
                                TLRPC.PeerColor peerColor11 = O03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(qh7Var, (TLRPC.TL_peerColorCollectible) peerColor11, z6cVar);
                                }
                            }
                            if (O03 != null) {
                                TLRPC.PeerColor peerColor12 = O03.color;
                                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor12;
                                }
                            }
                            if (O03 != null) {
                                i6 = fh2.F(O03);
                                this.v = fh2.G(O03);
                            }
                        }
                        i6 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(qh7Var.C, i6, z6cVar);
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
                this.x = d7c.q1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int u04 = d7c.u0(d7c.Fd, z6cVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = d7c.q1(0.1f, u04);
                this.y = d7c.u0(d7c.Hd, z6cVar);
            }
        }
        if (qh7Var.d6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = d7c.u0(d7c.Id, z6cVar);
        } else if (qh7Var.a4() || i == 2) {
            if (i == 2 && !qh7Var.a4()) {
                u0 = d7c.u0(d7c.Yk, z6cVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                int i7 = d7c.Lb;
                Integer x0 = d7c.x0(i7, z6cVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = d7c.Mb;
                    }
                    u0 = d7c.u0(i7, z6cVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = d7c.q1(0.2f, u0);
                this.A = d7c.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = d7c.q1(0.35f, u0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = d7c.q1(f2, i8);
            int i9 = d7c.Nb;
            this.y = d7c.u0(i9, z6cVar);
            if (xwa.B0 && qh7Var.a4()) {
                this.x = mr2.l(d7c.u0(d7c.Ia, z6cVar), d7c.y0(z6cVar));
                this.y = d7c.x0(i9, z6cVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = qh7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        int i10 = (this.v > 0L ? 1 : (this.v == 0L ? 0 : -1));
        View view = this.D;
        if (i10 != 0 && this.t == null && view != null) {
            this.t = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.t.a();
            }
        }
        pn pnVar = this.t;
        if (pnVar != null && pnVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.u.a();
            }
        }
        pn pnVar2 = this.u;
        if (pnVar2 != null) {
            pnVar2.j(this.w, true);
        }
        this.C = h();
        return gnVar.a(this.y, false);
    }

    public final void b() {
        sr9 sr9Var;
        if (this.R && this.U != f8c.b) {
            try {
                sr9Var = this;
            } catch (Exception e) {
                e = e;
                sr9Var = this;
            }
            try {
                sr9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                sr9Var.R = false;
                rk4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(cn.M((int) Math.floor(xwa.U0 / 3.0f)), cn.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = cn.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = cn.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(cn.M((int) Math.floor(xwa.U0 / 3.0f)), cn.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        in inVar;
        float e;
        int i;
        pn pnVar;
        float f2;
        b();
        if (!z2) {
            int q1 = d7c.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (rkf.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        pn pnVar2 = this.t;
        if (pnVar2 != null) {
            if (!this.c0) {
                Drawable drawable = pnVar2.f[0];
                if ((drawable instanceof rn) && (inVar = ((rn) drawable).k) != null && inVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new rr9[]{new rr9(4.0f, -6.33f, 1.0f, 1.0f), new rr9(30.0f, 3.0f, 0.78f, 0.9f), new rr9(46.0f, -17.0f, 0.6f, 0.6f), new rr9(69.66f, -0.666f, 0.87f, 0.7f), new rr9(98.0f, -12.6f, 1.03f, 0.3f), new rr9(51.0f, 24.0f, 1.0f, 0.5f), new rr9(6.33f, 20.0f, 0.77f, 0.7f), new rr9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new rr9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - cn.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= cn.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + cn.M(21.0f));
                        pn pnVar3 = this.u;
                        if (pnVar3 != null) {
                            pnVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            rr9[] rr9VarArr = this.a0;
                            if (i2 < rr9VarArr.length) {
                                if (i2 != 0 || (pnVar = this.u) == null || this.w == 0) {
                                    pnVar = this.t;
                                }
                                rr9 rr9Var = rr9VarArr[i2];
                                if (!rr9Var.e || z) {
                                    if (pnVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    pnVar.w = (int) (f2 * 255.0f * rr9Var.d * this.r);
                                    float M = max - cn.M(rr9Var.a);
                                    float M2 = cn.M(rr9Var.b) + min;
                                    float M3 = cn.M(10.0f) * rr9Var.c * e;
                                    pnVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    pnVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ao6 ao6Var;
        float max = Math.max(cn.M((int) Math.floor(xwa.U0 / 3.0f)), cn.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = cn.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = cn.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(cn.M((int) Math.floor(xwa.U0 / 3.0f)), cn.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ao6Var = this.h) == null || !ao6Var.d())) {
            ao6 ao6Var2 = this.h;
            if (ao6Var2 != null) {
                ao6Var2.b = -1L;
                return;
            }
            return;
        }
        ao6 ao6Var3 = this.h;
        if (ao6Var3 == null) {
            ao6Var3 = new ao6();
            this.h = ao6Var3;
            ao6Var3.D = true;
            ao6Var3.t = 3.5f;
            ao6Var3.u = 0.5f;
        }
        ao6Var3.h(d7c.q1(0.1f, this.z), d7c.q1(0.3f, this.z), d7c.q1(0.3f, this.z), d7c.q1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
        this.h.x.setStrokeWidth(cn.M(1.0f));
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
        pn pnVar = this.t;
        if (pnVar != null) {
            pnVar.d.f(true, 1.0f);
        }
    }

    public final int l(qh7 qh7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, z6c z6cVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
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
            if (qh7Var != null) {
                i2 = qh7Var.i1();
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
        this.x = d7c.q1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.t.a();
            }
        }
        pn pnVar = this.t;
        if (pnVar != null && pnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.u.a();
            }
        }
        pn pnVar2 = this.u;
        if (pnVar2 != null) {
            pnVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(qh7 qh7Var, int i, z6c z6cVar) {
        int i2;
        sp7 sp7Var;
        boolean z;
        int i3;
        int i4;
        if (z6cVar != null) {
            z6cVar.a();
        } else {
            d7c.i1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (qh7Var != null) {
                i4 = qh7Var.i1();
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
            int u0 = d7c.u0(d7c.l8[i], z6cVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        if (qh7Var != null) {
            i2 = qh7Var.K1;
        } else {
            i2 = yuc.w0;
        }
        tp7 tp7Var = cq7.w1(i2).K3;
        if (tp7Var != null) {
            sp7Var = tp7Var.d(i);
        } else {
            sp7Var = null;
        }
        if (sp7Var == null) {
            if (qh7Var != null && qh7Var.a4()) {
                i3 = d7c.Lb;
            } else {
                i3 = d7c.Fd;
            }
            int u02 = d7c.u0(i3, z6cVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = sp7Var.e(0, z6cVar);
        this.A = sp7Var.e(1, z6cVar);
        int e = sp7Var.e(2, z6cVar);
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

    public final int n(z6c z6cVar) {
        View view;
        this.R = false;
        int i = d7c.k7;
        this.y = d7c.u0(i, z6cVar);
        this.z = d7c.u0(i, z6cVar);
        this.i = false;
        this.j = false;
        this.x = d7c.q1(0.1f, d7c.u0(i, z6cVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new pn(cn.M(20.0f), 13, view, false);
            if (!(view instanceof dg2) ? view.isAttachedToWindow() : ((dg2) view).R0) {
                this.t.a();
            }
        }
        pn pnVar = this.t;
        if (pnVar != null && pnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ao6 ao6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                ao6 ao6Var2 = this.h;
                if (ao6Var2 != null) {
                    ao6Var2.a();
                }
            }
        } else if (!z2 && (ao6Var = this.h) != null) {
            ao6Var.c = -1L;
            ao6Var.b = -1L;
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
        this.x = d7c.q1(f, i);
        this.C = i;
    }
}
