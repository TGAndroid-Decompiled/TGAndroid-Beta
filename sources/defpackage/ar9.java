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
public final class ar9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final gm E;
    public final gm F;
    public final gm G;
    public final gm H;
    public final gm I;
    public final hn J;
    public final hn K;
    public final hn L;
    public final hn M;
    public final hn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public f6c T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public zq9[] a0;
    public float b0;
    public boolean c0;
    public um6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public pm t;
    public pm u;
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

    public ar9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new jd(this, (byte) 14));
        }
        i83 i83Var = i83.h;
        this.E = new gm(view, 400L, i83Var, 0);
        this.F = new gm(view, 400L, i83Var, 0);
        this.G = new gm(view, 400L, i83Var, 0);
        this.H = new gm(view, 400L, i83Var, 0);
        this.I = new gm(view, 400L, i83Var, 0);
        this.J = new hn(view, 0L, 400L, i83Var);
        this.K = new hn(view, 0L, 400L, i83Var);
        this.L = new hn(view, 0L, 440L, i83Var);
        this.M = new hn(view, 0L, 320L, i83Var);
        this.N = new hn(view, 0L, 320L, i83Var);
    }

    public final int a(ug7 ug7Var, TLRPC.User user, TLRPC.Chat chat, f6c f6cVar, int i) {
        boolean o;
        boolean z;
        gm gmVar;
        ArrayList<Integer> arrayList;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        ug7 ug7Var2;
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
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        if (ug7Var != null && !ug7Var.T3() && i != 2 && (tL_peerColorCollectible = ug7Var.g1) != null) {
            return l(ug7Var, tL_peerColorCollectible, f6cVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (ug7Var != null && ug7Var.v4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        gm gmVar2 = this.I;
        float f2 = 0.1f;
        if (ug7Var == null) {
            this.R = true;
            this.S = i;
            this.T = f6cVar;
            this.U = m7c.b;
            this.j = false;
            this.i = false;
            int u02 = j6c.u0(j6c.Fd, f6cVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = j6c.p1(f, u02);
            this.C = h();
            int u03 = j6c.u0(j6c.Hd, f6cVar);
            this.y = u03;
            return gmVar2.a(u03, false);
        }
        int i4 = ug7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        TLRPC.User user4 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i == 4 && (message4 = ug7Var.k) != null && ug7.o1(message4) != null && (ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = ug7.o1(ug7Var.k).user_id;
            if (j != 0) {
                user4 = ep7.s1(i4).X1(Long.valueOf(j));
            }
            TLRPC.User user5 = user4;
            if (!ug7Var.T3() && i != 2 && user5 != null) {
                TLRPC.PeerColor peerColor3 = user5.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor3, f6cVar);
                }
            }
            if (user5 != null) {
                i3 = muc.f(user5);
                gmVar = gmVar2;
                this.v = muc.g(user5);
            } else {
                gmVar = gmVar2;
                i3 = 0;
            }
            m(ug7Var, i3, f6cVar);
            this.x = j6c.p1(0.1f, this.z);
            this.y = this.z;
        } else {
            gmVar = gmVar2;
            if (i != 0 && (ug7Var.e1 >= 0 || (ug7Var.k != null && (((ug7Var.u3() || gl3.B(ug7.B0(ug7Var.k))) && user3 != null) || ((ug7Var.s3() && chat != null) || (((message3 = ug7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (ug7Var.v4() && (peerColor2 = ug7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = ug7Var.e1;
                if (i5 < 0) {
                    if (ug7Var.v4() && (peerColor = ug7Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = ug7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = gl3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(-n));
                                if (!ug7Var.T3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor4 = M0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor4, f6cVar);
                                    }
                                }
                                if (M0 != null) {
                                    i2 = dg2.F(M0);
                                }
                                if (i == 3) {
                                    this.v = dg2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(n));
                                if (!ug7Var.T3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor5 = X1.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor5, f6cVar);
                                    }
                                }
                                if (X1 != null) {
                                    i2 = muc.f(X1);
                                }
                                if (i == 3) {
                                    this.v = muc.g(X1);
                                }
                            }
                        } else if (gl3.B(ug7.B0(message5)) && user3 != null) {
                            if (ug7Var.T3()) {
                                user2 = ztc.h(i4).f();
                            } else {
                                user2 = user3;
                            }
                            if (user2 != null) {
                                user3 = user2;
                            }
                            if (!ug7Var.T3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user3.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor6, f6cVar);
                                }
                            }
                            i5 = muc.f(user3);
                            if (i == 3) {
                                this.v = muc.g(user3);
                            }
                        } else if (ug7Var.u3() && user3 != null) {
                            if (!ug7Var.T3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user3.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor7, f6cVar);
                                }
                            }
                            i5 = muc.f(user3);
                            if (i == 3) {
                                this.v = muc.g(user3);
                            }
                        } else if (ug7Var.s3() && chat != null) {
                            if (!ug7Var.T3() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor8, f6cVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = ug7Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = ep7.s1(i4).X1(Long.valueOf(a1));
                                    F = muc.f(X12);
                                    if (i == 3) {
                                        this.v = muc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = ep7.s1(i4).M0(Long.valueOf(-a1));
                                    F = dg2.F(M02);
                                    if (i == 3) {
                                        this.v = dg2.G(M02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = dg2.F(chat);
                                if (i == 3) {
                                    this.v = dg2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(ug7Var, i5, f6cVar);
                this.x = j6c.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (ug7Var.e1 >= 0 || ((message = ug7Var.k) != null && ug7Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (ug7Var2 = ug7Var.C).k) != null && message2.from_id != null && (ug7Var2.u3() || gl3.B(ug7.B0(ug7Var.k)) || ug7Var.C.s3()))))) {
                int i6 = ug7Var.e1;
                if (i6 < 0) {
                    boolean B = gl3.B(ug7.B0(ug7Var.C.k));
                    ug7 ug7Var3 = ug7Var.C;
                    if (B) {
                        if (ug7Var3.T3()) {
                            user3 = ztc.h(ug7Var.C.K1).f();
                        }
                        if (user3 != null) {
                            i6 = muc.f(user3);
                            this.v = muc.g(user3);
                        }
                        i6 = 0;
                    } else if (ug7Var3.u3()) {
                        TLRPC.User X13 = ep7.s1(i4).X1(Long.valueOf(ug7Var.C.k.from_id.user_id));
                        if (!ug7Var.T3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor9, f6cVar);
                            }
                        }
                        if (X13 != null) {
                            TLRPC.PeerColor peerColor10 = X13.color;
                            if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor10;
                            }
                        }
                        if (X13 != null) {
                            i6 = muc.f(X13);
                            this.v = muc.g(X13);
                        }
                        i6 = 0;
                    } else {
                        if (ug7Var.C.s3()) {
                            TLRPC.Chat M03 = ep7.s1(i4).M0(Long.valueOf(ug7Var.C.k.from_id.channel_id));
                            if (!ug7Var.T3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor11 = M03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ug7Var, (TLRPC.TL_peerColorCollectible) peerColor11, f6cVar);
                                }
                            }
                            if (M03 != null) {
                                TLRPC.PeerColor peerColor12 = M03.color;
                                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor12;
                                }
                            }
                            if (M03 != null) {
                                i6 = dg2.F(M03);
                                this.v = dg2.G(M03);
                            }
                        }
                        i6 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(ug7Var.C, i6, f6cVar);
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
                this.x = j6c.p1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int u04 = j6c.u0(j6c.Fd, f6cVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = j6c.p1(0.1f, u04);
                this.y = j6c.u0(j6c.Hd, f6cVar);
            }
        }
        if (ug7Var.W5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = j6c.u0(j6c.Id, f6cVar);
        } else if (ug7Var.T3() || i == 2) {
            if (i == 2 && !ug7Var.T3()) {
                u0 = j6c.u0(j6c.Yk, f6cVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                int i7 = j6c.Lb;
                Integer x0 = j6c.x0(i7, f6cVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = j6c.Mb;
                    }
                    u0 = j6c.u0(i7, f6cVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = j6c.p1(0.2f, u0);
                this.A = j6c.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = j6c.p1(0.35f, u0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = j6c.p1(f2, i8);
            int i9 = j6c.Nb;
            this.y = j6c.u0(i9, f6cVar);
            if (ug7Var.U2() && ug7Var.T3()) {
                this.x = lq2.k(j6c.u0(j6c.Ia, f6cVar), lq2.k(j6c.u0(j6c.Fa, f6cVar), j6c.u0(j6c.oa, f6cVar)));
                this.y = j6c.x0(i9, f6cVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = ug7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        int i10 = (this.v > 0L ? 1 : (this.v == 0L ? 0 : -1));
        View view = this.D;
        if (i10 != 0 && this.t == null && view != null) {
            this.t = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.t.a();
            }
        }
        pm pmVar = this.t;
        if (pmVar != null && pmVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.u.a();
            }
        }
        pm pmVar2 = this.u;
        if (pmVar2 != null) {
            pmVar2.j(this.w, true);
        }
        this.C = h();
        return gmVar.a(this.y, false);
    }

    public final void b() {
        ar9 ar9Var;
        if (this.R && this.U != m7c.b) {
            try {
                ar9Var = this;
            } catch (Exception e) {
                e = e;
                ar9Var = this;
            }
            try {
                ar9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                ar9Var.R = false;
                pj4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(cm.M((int) Math.floor(hwa.U0 / 3.0f)), cm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = cm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = cm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(cm.M((int) Math.floor(hwa.U0 / 3.0f)), cm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        im imVar;
        float d;
        int i;
        pm pmVar;
        float f2;
        b();
        if (!z2) {
            int p1 = j6c.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (ljf.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        pm pmVar2 = this.t;
        if (pmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = pmVar2.f[0];
                if ((drawable instanceof rm) && (imVar = ((rm) drawable).k) != null && imVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new zq9[]{new zq9(4.0f, -6.33f, 1.0f, 1.0f), new zq9(30.0f, 3.0f, 0.78f, 0.9f), new zq9(46.0f, -17.0f, 0.6f, 0.6f), new zq9(69.66f, -0.666f, 0.87f, 0.7f), new zq9(98.0f, -12.6f, 1.03f, 0.3f), new zq9(51.0f, 24.0f, 1.0f, 0.5f), new zq9(6.33f, 20.0f, 0.77f, 0.7f), new zq9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new zq9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - cm.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= cm.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + cm.M(21.0f));
                        pm pmVar3 = this.u;
                        if (pmVar3 != null) {
                            pmVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            zq9[] zq9VarArr = this.a0;
                            if (i2 < zq9VarArr.length) {
                                if (i2 != 0 || (pmVar = this.u) == null || this.w == 0) {
                                    pmVar = this.t;
                                }
                                zq9 zq9Var = zq9VarArr[i2];
                                if (!zq9Var.e || z) {
                                    if (pmVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    pmVar.w = (int) (f2 * 255.0f * zq9Var.d * this.r);
                                    float M = max - cm.M(zq9Var.a);
                                    float M2 = cm.M(zq9Var.b) + min;
                                    float M3 = cm.M(10.0f) * zq9Var.c * d;
                                    pmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    pmVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        um6 um6Var;
        float max = Math.max(cm.M((int) Math.floor(hwa.U0 / 3.0f)), cm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = cm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = cm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(cm.M((int) Math.floor(hwa.U0 / 3.0f)), cm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((um6Var = this.h) == null || !um6Var.d())) {
            um6 um6Var2 = this.h;
            if (um6Var2 != null) {
                um6Var2.b = -1L;
                return;
            }
            return;
        }
        um6 um6Var3 = this.h;
        if (um6Var3 == null) {
            um6Var3 = new um6();
            this.h = um6Var3;
            um6Var3.D = true;
            um6Var3.t = 3.5f;
            um6Var3.u = 0.5f;
        }
        um6Var3.h(j6c.p1(0.1f, this.z), j6c.p1(0.3f, this.z), j6c.p1(0.3f, this.z), j6c.p1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
        this.h.x.setStrokeWidth(cm.M(1.0f));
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
        pm pmVar = this.t;
        if (pmVar != null) {
            pmVar.d.e(true, 1.0f);
        }
    }

    public final int l(ug7 ug7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, f6c f6cVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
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
            if (ug7Var != null) {
                i2 = ug7Var.f1();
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
        this.x = j6c.p1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.t.a();
            }
        }
        pm pmVar = this.t;
        if (pmVar != null && pmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.u.a();
            }
        }
        pm pmVar2 = this.u;
        if (pmVar2 != null) {
            pmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(ug7 ug7Var, int i, f6c f6cVar) {
        int i2;
        uo7 uo7Var;
        boolean z;
        int i3;
        int i4;
        if (f6cVar != null) {
            f6cVar.a();
        } else {
            j6c.h1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (ug7Var != null) {
                i4 = ug7Var.f1();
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
            int u0 = j6c.u0(j6c.l8[i], f6cVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        if (ug7Var != null) {
            i2 = ug7Var.K1;
        } else {
            i2 = ztc.w0;
        }
        vo7 vo7Var = ep7.s1(i2).K3;
        if (vo7Var != null) {
            uo7Var = vo7Var.d(i);
        } else {
            uo7Var = null;
        }
        if (uo7Var == null) {
            if (ug7Var != null && ug7Var.T3()) {
                i3 = j6c.Lb;
            } else {
                i3 = j6c.Fd;
            }
            int u02 = j6c.u0(i3, f6cVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = uo7Var.e(0, f6cVar);
        this.A = uo7Var.e(1, f6cVar);
        int e = uo7Var.e(2, f6cVar);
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

    public final int n(f6c f6cVar) {
        View view;
        this.R = false;
        int i = j6c.k7;
        this.y = j6c.u0(i, f6cVar);
        this.z = j6c.u0(i, f6cVar);
        this.i = false;
        this.j = false;
        this.x = j6c.p1(0.1f, j6c.u0(i, f6cVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new pm(cm.M(20.0f), 13, view, false);
            if (!(view instanceof bf2) ? view.isAttachedToWindow() : ((bf2) view).R0) {
                this.t.a();
            }
        }
        pm pmVar = this.t;
        if (pmVar != null && pmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        um6 um6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                um6 um6Var2 = this.h;
                if (um6Var2 != null) {
                    um6Var2.a();
                }
            }
        } else if (!z2 && (um6Var = this.h) != null) {
            um6Var.c = -1L;
            um6Var.b = -1L;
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
        this.x = j6c.p1(f, i);
        this.C = i;
    }
}
