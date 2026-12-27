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
public final class ms9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final en E;
    public final en F;
    public final en G;
    public final en H;
    public final en I;
    public final go J;
    public final go K;
    public final go L;
    public final go M;
    public final go N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public krd T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public ls9[] a0;
    public float b0;
    public boolean c0;
    public wn6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public nn t;
    public nn u;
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

    public ms9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ke(this, (byte) 14));
        }
        d93 d93Var = d93.h;
        this.E = new en(view, 400L, d93Var, 0);
        this.F = new en(view, 400L, d93Var, 0);
        this.G = new en(view, 400L, d93Var, 0);
        this.H = new en(view, 400L, d93Var, 0);
        this.I = new en(view, 400L, d93Var, 0);
        this.J = new go(view, 0L, 400L, d93Var);
        this.K = new go(view, 0L, 400L, d93Var);
        this.L = new go(view, 0L, 440L, d93Var);
        this.M = new go(view, 0L, 320L, d93Var);
        this.N = new go(view, 0L, 320L, d93Var);
    }

    public final int a(vh7 vh7Var, TLRPC.User user, TLRPC.Chat chat, krd krdVar, int i) {
        boolean o;
        boolean z;
        en enVar;
        ArrayList<Integer> arrayList;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        vh7 vh7Var2;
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
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
        }
        if (vh7Var != null && !vh7Var.a4() && i != 2 && (tL_peerColorCollectible = vh7Var.g1) != null) {
            return l(vh7Var, tL_peerColorCollectible, krdVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (vh7Var != null && vh7Var.C4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        en enVar2 = this.I;
        float f2 = 0.1f;
        if (vh7Var == null) {
            this.R = true;
            this.S = i;
            this.T = krdVar;
            this.U = qsd.b;
            this.j = false;
            this.i = false;
            int u02 = ord.u0(ord.Fd, krdVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = ord.q1(f, u02);
            this.C = h();
            int u03 = ord.u0(ord.Hd, krdVar);
            this.y = u03;
            return enVar2.a(u03, false);
        }
        int i4 = vh7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        TLRPC.User user4 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i == 4 && (message4 = vh7Var.k) != null && vh7.r1(message4) != null && (vh7.r1(vh7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = vh7.r1(vh7Var.k).user_id;
            if (j != 0) {
                user4 = kq7.w1(i4).b2(Long.valueOf(j));
            }
            TLRPC.User user5 = user4;
            if (!vh7Var.a4() && i != 2 && user5 != null) {
                TLRPC.PeerColor peerColor3 = user5.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor3, krdVar);
                }
            }
            if (user5 != null) {
                i3 = zfe.f(user5);
                enVar = enVar2;
                this.v = zfe.g(user5);
            } else {
                enVar = enVar2;
                i3 = 0;
            }
            m(vh7Var, i3, krdVar);
            this.x = ord.q1(0.1f, this.z);
            this.y = this.z;
        } else {
            enVar = enVar2;
            if (i != 0 && (vh7Var.e1 >= 0 || (vh7Var.k != null && (((vh7Var.B3() || dm3.B(vh7.E0(vh7Var.k))) && user3 != null) || ((vh7Var.z3() && chat != null) || (((message3 = vh7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (vh7Var.C4() && (peerColor2 = vh7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = vh7Var.e1;
                if (i5 < 0) {
                    if (vh7Var.C4() && (peerColor = vh7Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = vh7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = dm3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat O0 = kq7.w1(i4).O0(Long.valueOf(-n));
                                if (!vh7Var.a4() && i != 2 && O0 != null) {
                                    TLRPC.PeerColor peerColor4 = O0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor4, krdVar);
                                    }
                                }
                                if (O0 != null) {
                                    i2 = yg2.F(O0);
                                }
                                if (i == 3) {
                                    this.v = yg2.G(O0);
                                }
                            } else {
                                TLRPC.User b2 = kq7.w1(i4).b2(Long.valueOf(n));
                                if (!vh7Var.a4() && i != 2 && b2 != null) {
                                    TLRPC.PeerColor peerColor5 = b2.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor5, krdVar);
                                    }
                                }
                                if (b2 != null) {
                                    i2 = zfe.f(b2);
                                }
                                if (i == 3) {
                                    this.v = zfe.g(b2);
                                }
                            }
                        } else if (dm3.B(vh7.E0(message5)) && user3 != null) {
                            if (vh7Var.a4()) {
                                user2 = mfe.h(i4).f();
                            } else {
                                user2 = user3;
                            }
                            if (user2 != null) {
                                user3 = user2;
                            }
                            if (!vh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user3.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor6, krdVar);
                                }
                            }
                            i5 = zfe.f(user3);
                            if (i == 3) {
                                this.v = zfe.g(user3);
                            }
                        } else if (vh7Var.B3() && user3 != null) {
                            if (!vh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user3.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor7, krdVar);
                                }
                            }
                            i5 = zfe.f(user3);
                            if (i == 3) {
                                this.v = zfe.g(user3);
                            }
                        } else if (vh7Var.z3() && chat != null) {
                            if (!vh7Var.a4() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor8, krdVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long d1 = vh7Var.d1();
                                if (d1 >= 0) {
                                    TLRPC.User b22 = kq7.w1(i4).b2(Long.valueOf(d1));
                                    F = zfe.f(b22);
                                    if (i == 3) {
                                        this.v = zfe.g(b22);
                                    }
                                } else {
                                    TLRPC.Chat O02 = kq7.w1(i4).O0(Long.valueOf(-d1));
                                    F = yg2.F(O02);
                                    if (i == 3) {
                                        this.v = yg2.G(O02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = yg2.F(chat);
                                if (i == 3) {
                                    this.v = yg2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(vh7Var, i5, krdVar);
                this.x = ord.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (vh7Var.e1 >= 0 || ((message = vh7Var.k) != null && vh7Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (vh7Var2 = vh7Var.C).k) != null && message2.from_id != null && (vh7Var2.B3() || dm3.B(vh7.E0(vh7Var.k)) || vh7Var.C.z3()))))) {
                int i6 = vh7Var.e1;
                if (i6 < 0) {
                    boolean B = dm3.B(vh7.E0(vh7Var.C.k));
                    vh7 vh7Var3 = vh7Var.C;
                    if (B) {
                        if (vh7Var3.a4()) {
                            user3 = mfe.h(vh7Var.C.K1).f();
                        }
                        if (user3 != null) {
                            i6 = zfe.f(user3);
                            this.v = zfe.g(user3);
                        }
                        i6 = 0;
                    } else if (vh7Var3.B3()) {
                        TLRPC.User b23 = kq7.w1(i4).b2(Long.valueOf(vh7Var.C.k.from_id.user_id));
                        if (!vh7Var.a4() && i != 2 && b23 != null) {
                            TLRPC.PeerColor peerColor9 = b23.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor9, krdVar);
                            }
                        }
                        if (b23 != null) {
                            TLRPC.PeerColor peerColor10 = b23.color;
                            if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor10;
                            }
                        }
                        if (b23 != null) {
                            i6 = zfe.f(b23);
                            this.v = zfe.g(b23);
                        }
                        i6 = 0;
                    } else {
                        if (vh7Var.C.z3()) {
                            TLRPC.Chat O03 = kq7.w1(i4).O0(Long.valueOf(vh7Var.C.k.from_id.channel_id));
                            if (!vh7Var.a4() && i != 2 && O03 != null) {
                                TLRPC.PeerColor peerColor11 = O03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(vh7Var, (TLRPC.TL_peerColorCollectible) peerColor11, krdVar);
                                }
                            }
                            if (O03 != null) {
                                TLRPC.PeerColor peerColor12 = O03.color;
                                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor12;
                                }
                            }
                            if (O03 != null) {
                                i6 = yg2.F(O03);
                                this.v = yg2.G(O03);
                            }
                        }
                        i6 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(vh7Var.C, i6, krdVar);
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
                this.x = ord.q1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int u04 = ord.u0(ord.Fd, krdVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = ord.q1(0.1f, u04);
                this.y = ord.u0(ord.Hd, krdVar);
            }
        }
        if (vh7Var.d6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = ord.u0(ord.Id, krdVar);
        } else if (vh7Var.a4() || i == 2) {
            if (i == 2 && !vh7Var.a4()) {
                u0 = ord.u0(ord.Yk, krdVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                int i7 = ord.Lb;
                Integer x0 = ord.x0(i7, krdVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = ord.Mb;
                    }
                    u0 = ord.u0(i7, krdVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = ord.q1(0.2f, u0);
                this.A = ord.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = ord.q1(0.35f, u0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = ord.q1(f2, i8);
            int i9 = ord.Nb;
            this.y = ord.u0(i9, krdVar);
            if (pxa.B0 && vh7Var.a4()) {
                this.x = gr2.l(ord.u0(ord.Ia, krdVar), ord.y0(krdVar));
                this.y = ord.x0(i9, krdVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = vh7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        int i10 = (this.v > 0L ? 1 : (this.v == 0L ? 0 : -1));
        View view = this.D;
        if (i10 != 0 && this.t == null && view != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.t.a();
            }
        }
        nn nnVar = this.t;
        if (nnVar != null && nnVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.u.a();
            }
        }
        nn nnVar2 = this.u;
        if (nnVar2 != null) {
            nnVar2.j(this.w, true);
        }
        this.C = h();
        return enVar.a(this.y, false);
    }

    public final void b() {
        ms9 ms9Var;
        if (this.R && this.U != qsd.b) {
            try {
                ms9Var = this;
            } catch (Exception e) {
                e = e;
                ms9Var = this;
            }
            try {
                ms9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                ms9Var.R = false;
                mk4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(an.M((int) Math.floor(pxa.U0 / 3.0f)), an.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = an.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = an.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(an.M((int) Math.floor(pxa.U0 / 3.0f)), an.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        gn gnVar;
        float e;
        int i;
        nn nnVar;
        float f2;
        b();
        if (!z2) {
            int q1 = ord.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (g5h.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        nn nnVar2 = this.t;
        if (nnVar2 != null) {
            if (!this.c0) {
                Drawable drawable = nnVar2.f[0];
                if ((drawable instanceof pn) && (gnVar = ((pn) drawable).k) != null && gnVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new ls9[]{new ls9(4.0f, -6.33f, 1.0f, 1.0f), new ls9(30.0f, 3.0f, 0.78f, 0.9f), new ls9(46.0f, -17.0f, 0.6f, 0.6f), new ls9(69.66f, -0.666f, 0.87f, 0.7f), new ls9(98.0f, -12.6f, 1.03f, 0.3f), new ls9(51.0f, 24.0f, 1.0f, 0.5f), new ls9(6.33f, 20.0f, 0.77f, 0.7f), new ls9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new ls9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - an.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= an.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + an.M(21.0f));
                        nn nnVar3 = this.u;
                        if (nnVar3 != null) {
                            nnVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            ls9[] ls9VarArr = this.a0;
                            if (i2 < ls9VarArr.length) {
                                if (i2 != 0 || (nnVar = this.u) == null || this.w == 0) {
                                    nnVar = this.t;
                                }
                                ls9 ls9Var = ls9VarArr[i2];
                                if (!ls9Var.e || z) {
                                    if (nnVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    nnVar.w = (int) (f2 * 255.0f * ls9Var.d * this.r);
                                    float M = max - an.M(ls9Var.a);
                                    float M2 = an.M(ls9Var.b) + min;
                                    float M3 = an.M(10.0f) * ls9Var.c * e;
                                    nnVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    nnVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        wn6 wn6Var;
        float max = Math.max(an.M((int) Math.floor(pxa.U0 / 3.0f)), an.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = an.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = an.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(an.M((int) Math.floor(pxa.U0 / 3.0f)), an.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((wn6Var = this.h) == null || !wn6Var.d())) {
            wn6 wn6Var2 = this.h;
            if (wn6Var2 != null) {
                wn6Var2.b = -1L;
                return;
            }
            return;
        }
        wn6 wn6Var3 = this.h;
        if (wn6Var3 == null) {
            wn6Var3 = new wn6();
            this.h = wn6Var3;
            wn6Var3.D = true;
            wn6Var3.t = 3.5f;
            wn6Var3.u = 0.5f;
        }
        wn6Var3.h(ord.q1(0.1f, this.z), ord.q1(0.3f, this.z), ord.q1(0.3f, this.z), ord.q1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
        this.h.x.setStrokeWidth(an.M(1.0f));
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
        nn nnVar = this.t;
        if (nnVar != null) {
            nnVar.d.f(true, 1.0f);
        }
    }

    public final int l(vh7 vh7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, krd krdVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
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
            if (vh7Var != null) {
                i2 = vh7Var.i1();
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
        this.x = ord.q1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.t.a();
            }
        }
        nn nnVar = this.t;
        if (nnVar != null && nnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.u.a();
            }
        }
        nn nnVar2 = this.u;
        if (nnVar2 != null) {
            nnVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(vh7 vh7Var, int i, krd krdVar) {
        int i2;
        aq7 aq7Var;
        boolean z;
        int i3;
        int i4;
        if (krdVar != null) {
            krdVar.a();
        } else {
            ord.i1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (vh7Var != null) {
                i4 = vh7Var.i1();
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
            int u0 = ord.u0(ord.l8[i], krdVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        if (vh7Var != null) {
            i2 = vh7Var.K1;
        } else {
            i2 = mfe.w0;
        }
        bq7 bq7Var = kq7.w1(i2).K3;
        if (bq7Var != null) {
            aq7Var = bq7Var.d(i);
        } else {
            aq7Var = null;
        }
        if (aq7Var == null) {
            if (vh7Var != null && vh7Var.a4()) {
                i3 = ord.Lb;
            } else {
                i3 = ord.Fd;
            }
            int u02 = ord.u0(i3, krdVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = aq7Var.e(0, krdVar);
        this.A = aq7Var.e(1, krdVar);
        int e = aq7Var.e(2, krdVar);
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

    public final int n(krd krdVar) {
        View view;
        this.R = false;
        int i = ord.k7;
        this.y = ord.u0(i, krdVar);
        this.z = ord.u0(i, krdVar);
        this.i = false;
        this.j = false;
        this.x = ord.q1(0.1f, ord.u0(i, krdVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new nn(an.M(20.0f), 13, view, false);
            if (!(view instanceof wf2) ? view.isAttachedToWindow() : ((wf2) view).R0) {
                this.t.a();
            }
        }
        nn nnVar = this.t;
        if (nnVar != null && nnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        wn6 wn6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                wn6 wn6Var2 = this.h;
                if (wn6Var2 != null) {
                    wn6Var2.a();
                }
            }
        } else if (!z2 && (wn6Var = this.h) != null) {
            wn6Var.c = -1L;
            wn6Var.b = -1L;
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
        this.x = ord.q1(f, i);
        this.C = i;
    }
}
