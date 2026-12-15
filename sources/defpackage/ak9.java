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
public final class ak9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final fm E;
    public final fm F;
    public final fm G;
    public final fm H;
    public final fm I;
    public final gn J;
    public final gn K;
    public final gn L;
    public final gn M;
    public final gn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public ayb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public zj9[] a0;
    public float b0;
    public boolean c0;
    public oh6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public om t;
    public om u;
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

    public ak9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new id(this, (byte) 14));
        }
        f73 f73Var = f73.h;
        this.E = new fm(view, 400L, f73Var, 0);
        this.F = new fm(view, 400L, f73Var, 0);
        this.G = new fm(view, 400L, f73Var, 0);
        this.H = new fm(view, 400L, f73Var, 0);
        this.I = new fm(view, 400L, f73Var, 0);
        this.J = new gn(view, 0L, 400L, f73Var);
        this.K = new gn(view, 0L, 400L, f73Var);
        this.L = new gn(view, 0L, 440L, f73Var);
        this.M = new gn(view, 0L, 320L, f73Var);
        this.N = new gn(view, 0L, 320L, f73Var);
    }

    public final int a(bb7 bb7Var, TLRPC.User user, TLRPC.Chat chat, ayb aybVar, int i) {
        boolean o;
        boolean z;
        fm fmVar;
        ArrayList<Integer> arrayList;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        bb7 bb7Var2;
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
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        if (bb7Var != null && !bb7Var.Q3() && i != 2 && (tL_peerColorCollectible = bb7Var.g1) != null) {
            return l(bb7Var, tL_peerColorCollectible, aybVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (bb7Var != null && bb7Var.s4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        fm fmVar2 = this.I;
        float f2 = 0.1f;
        if (bb7Var == null) {
            this.R = true;
            this.S = i;
            this.T = aybVar;
            this.U = gzb.b;
            this.j = false;
            this.i = false;
            int u02 = eyb.u0(eyb.Fd, aybVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = eyb.p1(f, u02);
            this.C = h();
            int u03 = eyb.u0(eyb.Hd, aybVar);
            this.y = u03;
            return fmVar2.a(u03, false);
        }
        int i4 = bb7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        TLRPC.User user4 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i == 4 && (message4 = bb7Var.k) != null && bb7.o1(message4) != null && (bb7.o1(bb7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = bb7.o1(bb7Var.k).user_id;
            if (j != 0) {
                user4 = mj7.s1(i4).X1(Long.valueOf(j));
            }
            TLRPC.User user5 = user4;
            if (!bb7Var.Q3() && i != 2 && user5 != null) {
                TLRPC.PeerColor peerColor3 = user5.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(bb7Var, (TLRPC.TL_peerColorCollectible) peerColor3, aybVar);
                }
            }
            if (user5 != null) {
                i3 = tlc.f(user5);
                fmVar = fmVar2;
                this.v = tlc.g(user5);
            } else {
                fmVar = fmVar2;
                i3 = 0;
            }
            m(bb7Var, i3, aybVar);
            this.x = eyb.p1(0.1f, this.z);
            this.y = this.z;
        } else {
            fmVar = fmVar2;
            if (i != 0 && (bb7Var.e1 >= 0 || (bb7Var.k != null && (((bb7Var.r3() || si3.B(bb7.B0(bb7Var.k))) && user3 != null) || ((bb7Var.p3() && chat != null) || (((message3 = bb7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (bb7Var.s4() && (peerColor2 = bb7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = bb7Var.e1;
                if (i5 < 0) {
                    if (bb7Var.s4() && (peerColor = bb7Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = bb7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = si3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat M0 = mj7.s1(i4).M0(Long.valueOf(-n));
                                if (!bb7Var.Q3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor4 = M0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(bb7Var, (TLRPC.TL_peerColorCollectible) peerColor4, aybVar);
                                    }
                                }
                                if (M0 != null) {
                                    i2 = bf2.F(M0);
                                }
                                if (i == 3) {
                                    this.v = bf2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = mj7.s1(i4).X1(Long.valueOf(n));
                                if (!bb7Var.Q3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor5 = X1.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(bb7Var, (TLRPC.TL_peerColorCollectible) peerColor5, aybVar);
                                    }
                                }
                                if (X1 != null) {
                                    i2 = tlc.f(X1);
                                }
                                if (i == 3) {
                                    this.v = tlc.g(X1);
                                }
                            }
                        } else if (si3.B(bb7.B0(message5)) && user3 != null) {
                            if (bb7Var.Q3()) {
                                user2 = glc.h(i4).f();
                            } else {
                                user2 = user3;
                            }
                            if (user2 != null) {
                                user3 = user2;
                            }
                            if (!bb7Var.Q3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user3.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(bb7Var, (TLRPC.TL_peerColorCollectible) peerColor6, aybVar);
                                }
                            }
                            i5 = tlc.f(user3);
                            if (i == 3) {
                                this.v = tlc.g(user3);
                            }
                        } else if (bb7Var.r3() && user3 != null) {
                            if (!bb7Var.Q3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user3.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(bb7Var, (TLRPC.TL_peerColorCollectible) peerColor7, aybVar);
                                }
                            }
                            i5 = tlc.f(user3);
                            if (i == 3) {
                                this.v = tlc.g(user3);
                            }
                        } else if (bb7Var.p3() && chat != null) {
                            if (!bb7Var.Q3() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(bb7Var, (TLRPC.TL_peerColorCollectible) peerColor8, aybVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = bb7Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = mj7.s1(i4).X1(Long.valueOf(a1));
                                    F = tlc.f(X12);
                                    if (i == 3) {
                                        this.v = tlc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = mj7.s1(i4).M0(Long.valueOf(-a1));
                                    F = bf2.F(M02);
                                    if (i == 3) {
                                        this.v = bf2.G(M02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = bf2.F(chat);
                                if (i == 3) {
                                    this.v = bf2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(bb7Var, i5, aybVar);
                this.x = eyb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (bb7Var.e1 >= 0 || ((message = bb7Var.k) != null && bb7Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (bb7Var2 = bb7Var.C).k) != null && message2.from_id != null && (bb7Var2.r3() || si3.B(bb7.B0(bb7Var.k)) || bb7Var.C.p3()))))) {
                int i6 = bb7Var.e1;
                if (i6 < 0) {
                    boolean B = si3.B(bb7.B0(bb7Var.C.k));
                    bb7 bb7Var3 = bb7Var.C;
                    if (B) {
                        if (bb7Var3.Q3()) {
                            user3 = glc.h(bb7Var.C.K1).f();
                        }
                        if (user3 != null) {
                            i6 = tlc.f(user3);
                            this.v = tlc.g(user3);
                        }
                        i6 = 0;
                    } else if (bb7Var3.r3()) {
                        TLRPC.User X13 = mj7.s1(i4).X1(Long.valueOf(bb7Var.C.k.from_id.user_id));
                        if (!bb7Var.Q3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(bb7Var, (TLRPC.TL_peerColorCollectible) peerColor9, aybVar);
                            }
                        }
                        if (X13 != null) {
                            TLRPC.PeerColor peerColor10 = X13.color;
                            if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor10;
                            }
                        }
                        if (X13 != null) {
                            i6 = tlc.f(X13);
                            this.v = tlc.g(X13);
                        }
                        i6 = 0;
                    } else {
                        if (bb7Var.C.p3()) {
                            TLRPC.Chat M03 = mj7.s1(i4).M0(Long.valueOf(bb7Var.C.k.from_id.channel_id));
                            if (!bb7Var.Q3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor11 = M03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(bb7Var, (TLRPC.TL_peerColorCollectible) peerColor11, aybVar);
                                }
                            }
                            if (M03 != null) {
                                TLRPC.PeerColor peerColor12 = M03.color;
                                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor12;
                                }
                            }
                            if (M03 != null) {
                                i6 = bf2.F(M03);
                                this.v = bf2.G(M03);
                            }
                        }
                        i6 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(bb7Var.C, i6, aybVar);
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
                this.x = eyb.p1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int u04 = eyb.u0(eyb.Fd, aybVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = eyb.p1(0.1f, u04);
                this.y = eyb.u0(eyb.Hd, aybVar);
            }
        }
        if (bb7Var.T5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = eyb.u0(eyb.Id, aybVar);
        } else if (bb7Var.Q3() || i == 2) {
            if (i == 2 && !bb7Var.Q3()) {
                u0 = eyb.u0(eyb.Yk, aybVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                int i7 = eyb.Lb;
                Integer x0 = eyb.x0(i7, aybVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = eyb.Mb;
                    }
                    u0 = eyb.u0(i7, aybVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = eyb.p1(0.2f, u0);
                this.A = eyb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = eyb.p1(0.35f, u0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = eyb.p1(f2, i8);
            int i9 = eyb.Nb;
            this.y = eyb.u0(i9, aybVar);
            if (bb7Var.R2() && bb7Var.Q3()) {
                this.x = hp2.k(eyb.u0(eyb.Ia, aybVar), hp2.k(eyb.u0(eyb.Fa, aybVar), eyb.u0(eyb.oa, aybVar)));
                this.y = eyb.x0(i9, aybVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = bb7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        int i10 = (this.v > 0L ? 1 : (this.v == 0L ? 0 : -1));
        View view = this.D;
        if (i10 != 0 && this.t == null && view != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.u.a();
            }
        }
        om omVar2 = this.u;
        if (omVar2 != null) {
            omVar2.j(this.w, true);
        }
        this.C = h();
        return fmVar.a(this.y, false);
    }

    public final void b() {
        ak9 ak9Var;
        if (this.R && this.U != gzb.b) {
            try {
                ak9Var = this;
            } catch (Exception e) {
                e = e;
                ak9Var = this;
            }
            try {
                ak9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                ak9Var.R = false;
                cg4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(bm.M((int) Math.floor(hoa.U0 / 3.0f)), bm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = bm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = bm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(bm.M((int) Math.floor(hoa.U0 / 3.0f)), bm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        hm hmVar;
        float d;
        int i;
        om omVar;
        float f2;
        b();
        if (!z2) {
            int p1 = eyb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (o8f.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        om omVar2 = this.t;
        if (omVar2 != null) {
            if (!this.c0) {
                Drawable drawable = omVar2.f[0];
                if ((drawable instanceof qm) && (hmVar = ((qm) drawable).k) != null && hmVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new zj9[]{new zj9(4.0f, -6.33f, 1.0f, 1.0f), new zj9(30.0f, 3.0f, 0.78f, 0.9f), new zj9(46.0f, -17.0f, 0.6f, 0.6f), new zj9(69.66f, -0.666f, 0.87f, 0.7f), new zj9(98.0f, -12.6f, 1.03f, 0.3f), new zj9(51.0f, 24.0f, 1.0f, 0.5f), new zj9(6.33f, 20.0f, 0.77f, 0.7f), new zj9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new zj9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - bm.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= bm.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + bm.M(21.0f));
                        om omVar3 = this.u;
                        if (omVar3 != null) {
                            omVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            zj9[] zj9VarArr = this.a0;
                            if (i2 < zj9VarArr.length) {
                                if (i2 != 0 || (omVar = this.u) == null || this.w == 0) {
                                    omVar = this.t;
                                }
                                zj9 zj9Var = zj9VarArr[i2];
                                if (!zj9Var.e || z) {
                                    if (omVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    omVar.w = (int) (f2 * 255.0f * zj9Var.d * this.r);
                                    float M = max - bm.M(zj9Var.a);
                                    float M2 = bm.M(zj9Var.b) + min;
                                    float M3 = bm.M(10.0f) * zj9Var.c * d;
                                    omVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    omVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        oh6 oh6Var;
        float max = Math.max(bm.M((int) Math.floor(hoa.U0 / 3.0f)), bm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = bm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = bm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(bm.M((int) Math.floor(hoa.U0 / 3.0f)), bm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((oh6Var = this.h) == null || !oh6Var.d())) {
            oh6 oh6Var2 = this.h;
            if (oh6Var2 != null) {
                oh6Var2.b = -1L;
                return;
            }
            return;
        }
        oh6 oh6Var3 = this.h;
        if (oh6Var3 == null) {
            oh6Var3 = new oh6();
            this.h = oh6Var3;
            oh6Var3.D = true;
            oh6Var3.t = 3.5f;
            oh6Var3.u = 0.5f;
        }
        oh6Var3.h(eyb.p1(0.1f, this.z), eyb.p1(0.3f, this.z), eyb.p1(0.3f, this.z), eyb.p1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
        this.h.x.setStrokeWidth(bm.M(1.0f));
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
        om omVar = this.t;
        if (omVar != null) {
            omVar.d.e(true, 1.0f);
        }
    }

    public final int l(bb7 bb7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, ayb aybVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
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
            if (bb7Var != null) {
                i2 = bb7Var.f1();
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
        this.x = eyb.p1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.u.a();
            }
        }
        om omVar2 = this.u;
        if (omVar2 != null) {
            omVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(bb7 bb7Var, int i, ayb aybVar) {
        int i2;
        bj7 bj7Var;
        boolean z;
        int i3;
        int i4;
        if (aybVar != null) {
            aybVar.a();
        } else {
            eyb.h1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (bb7Var != null) {
                i4 = bb7Var.f1();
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
            int u0 = eyb.u0(eyb.l8[i], aybVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        if (bb7Var != null) {
            i2 = bb7Var.K1;
        } else {
            i2 = glc.t0;
        }
        cj7 cj7Var = mj7.s1(i2).H3;
        if (cj7Var != null) {
            bj7Var = cj7Var.d(i);
        } else {
            bj7Var = null;
        }
        if (bj7Var == null) {
            if (bb7Var != null && bb7Var.Q3()) {
                i3 = eyb.Lb;
            } else {
                i3 = eyb.Fd;
            }
            int u02 = eyb.u0(i3, aybVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = bj7Var.e(0, aybVar);
        this.A = bj7Var.e(1, aybVar);
        int e = bj7Var.e(2, aybVar);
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

    public final int n(ayb aybVar) {
        View view;
        this.R = false;
        int i = eyb.k7;
        this.y = eyb.u0(i, aybVar);
        this.z = eyb.u0(i, aybVar);
        this.i = false;
        this.j = false;
        this.x = eyb.p1(0.1f, eyb.u0(i, aybVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        oh6 oh6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                oh6 oh6Var2 = this.h;
                if (oh6Var2 != null) {
                    oh6Var2.a();
                }
            }
        } else if (!z2 && (oh6Var = this.h) != null) {
            oh6Var.c = -1L;
            oh6Var.b = -1L;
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
        this.x = eyb.p1(f, i);
        this.C = i;
    }
}
