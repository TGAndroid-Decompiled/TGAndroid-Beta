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
public final class ui9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final em E;
    public final em F;
    public final em G;
    public final em H;
    public final em I;
    public final fn J;
    public final fn K;
    public final fn L;
    public final fn M;
    public final fn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public ewb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public ti9[] a0;
    public float b0;
    public boolean c0;
    public pg6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public nm t;
    public nm u;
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

    public ui9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new hd(this, (byte) 14));
        }
        r63 r63Var = r63.h;
        this.E = new em(view, 400L, r63Var, 0);
        this.F = new em(view, 400L, r63Var, 0);
        this.G = new em(view, 400L, r63Var, 0);
        this.H = new em(view, 400L, r63Var, 0);
        this.I = new em(view, 400L, r63Var, 0);
        this.J = new fn(view, 0L, 400L, r63Var);
        this.K = new fn(view, 0L, 400L, r63Var);
        this.L = new fn(view, 0L, 440L, r63Var);
        this.M = new fn(view, 0L, 320L, r63Var);
        this.N = new fn(view, 0L, 320L, r63Var);
    }

    public final int a(ca7 ca7Var, TLRPC.User user, TLRPC.Chat chat, ewb ewbVar, int i) {
        boolean o;
        boolean z;
        em emVar;
        ArrayList<Integer> arrayList;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        ca7 ca7Var2;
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
        TLRPC.Message message4;
        int i3;
        float f;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user3 = user;
        this.R = false;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        if (ca7Var != null && !ca7Var.P3() && i != 2 && (tL_peerColorCollectible = ca7Var.g1) != null) {
            return l(ca7Var, tL_peerColorCollectible, ewbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (ca7Var != null && ca7Var.r4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        em emVar2 = this.I;
        float f2 = 0.1f;
        if (ca7Var == null) {
            this.R = true;
            this.S = i;
            this.T = ewbVar;
            this.U = hxb.b;
            this.j = false;
            this.i = false;
            int w02 = jwb.w0(jwb.Ld, ewbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = jwb.r1(f, w02);
            this.C = h();
            int w03 = jwb.w0(jwb.Nd, ewbVar);
            this.y = w03;
            return emVar2.a(w03, false);
        }
        int i4 = ca7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        TLRPC.User user4 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i == 4 && (message4 = ca7Var.k) != null && ca7.o1(message4) != null && (ca7.o1(ca7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            long j = ca7.o1(ca7Var.k).user_id;
            if (j != 0) {
                user4 = li7.s1(i4).X1(Long.valueOf(j));
            }
            TLRPC.User user5 = user4;
            if (!ca7Var.P3() && i != 2 && user5 != null) {
                TLRPC.PeerColor peerColor3 = user5.color;
                if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor3, ewbVar);
                }
            }
            if (user5 != null) {
                i3 = rjc.f(user5);
                emVar = emVar2;
                this.v = rjc.g(user5);
            } else {
                emVar = emVar2;
                i3 = 0;
            }
            m(ca7Var, i3, ewbVar);
            this.x = jwb.r1(0.1f, this.z);
            this.y = this.z;
        } else {
            emVar = emVar2;
            if (i != 0 && (ca7Var.e1 >= 0 || (ca7Var.k != null && (((ca7Var.q3() || fi3.B(ca7.B0(ca7Var.k))) && user3 != null) || ((ca7Var.o3() && chat != null) || (((message3 = ca7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (ca7Var.r4() && (peerColor2 = ca7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i5 = ca7Var.e1;
                if (i5 < 0) {
                    if (ca7Var.r4() && (peerColor = ca7Var.Z0) != null && (i2 = peerColor.color) != -1) {
                        if (i == 3) {
                            this.v = peerColor.background_emoji_id;
                        }
                    } else {
                        TLRPC.Message message5 = ca7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = fi3.n(peer);
                            i2 = 5;
                            if (n < 0) {
                                TLRPC.Chat M0 = li7.s1(i4).M0(Long.valueOf(-n));
                                if (!ca7Var.P3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor4 = M0.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor4, ewbVar);
                                    }
                                }
                                if (M0 != null) {
                                    i2 = ve2.F(M0);
                                }
                                if (i == 3) {
                                    this.v = ve2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = li7.s1(i4).X1(Long.valueOf(n));
                                if (!ca7Var.P3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor5 = X1.color;
                                    if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor5, ewbVar);
                                    }
                                }
                                if (X1 != null) {
                                    i2 = rjc.f(X1);
                                }
                                if (i == 3) {
                                    this.v = rjc.g(X1);
                                }
                            }
                        } else if (fi3.B(ca7.B0(message5)) && user3 != null) {
                            if (ca7Var.P3()) {
                                user2 = djc.h(i4).f();
                            } else {
                                user2 = user3;
                            }
                            if (user2 != null) {
                                user3 = user2;
                            }
                            if (!ca7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user3.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor6, ewbVar);
                                }
                            }
                            i5 = rjc.f(user3);
                            if (i == 3) {
                                this.v = rjc.g(user3);
                            }
                        } else if (ca7Var.q3() && user3 != null) {
                            if (!ca7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = user3.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor7, ewbVar);
                                }
                            }
                            i5 = rjc.f(user3);
                            if (i == 3) {
                                this.v = rjc.g(user3);
                            }
                        } else if (ca7Var.o3() && chat != null) {
                            if (!ca7Var.P3() && i != 2) {
                                TLRPC.PeerColor peerColor8 = chat.color;
                                if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor8, ewbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = ca7Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = li7.s1(i4).X1(Long.valueOf(a1));
                                    F = rjc.f(X12);
                                    if (i == 3) {
                                        this.v = rjc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = li7.s1(i4).M0(Long.valueOf(-a1));
                                    F = ve2.F(M02);
                                    if (i == 3) {
                                        this.v = ve2.G(M02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = ve2.F(chat);
                                if (i == 3) {
                                    this.v = ve2.G(chat);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(ca7Var, i5, ewbVar);
                this.x = jwb.r1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (ca7Var.e1 >= 0 || ((message = ca7Var.k) != null && ca7Var.C != null && (messageReplyHeader = message.reply_to) != null && (((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) && (message2 = (ca7Var2 = ca7Var.C).k) != null && message2.from_id != null && (ca7Var2.q3() || fi3.B(ca7.B0(ca7Var.k)) || ca7Var.C.o3()))))) {
                int i6 = ca7Var.e1;
                if (i6 < 0) {
                    boolean B = fi3.B(ca7.B0(ca7Var.C.k));
                    ca7 ca7Var3 = ca7Var.C;
                    if (B) {
                        if (ca7Var3.P3()) {
                            user3 = djc.h(ca7Var.C.K1).f();
                        }
                        if (user3 != null) {
                            i6 = rjc.f(user3);
                            this.v = rjc.g(user3);
                        }
                        i6 = 0;
                    } else if (ca7Var3.q3()) {
                        TLRPC.User X13 = li7.s1(i4).X1(Long.valueOf(ca7Var.C.k.from_id.user_id));
                        if (!ca7Var.P3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor9, ewbVar);
                            }
                        }
                        if (X13 != null) {
                            TLRPC.PeerColor peerColor10 = X13.color;
                            if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor10;
                            }
                        }
                        if (X13 != null) {
                            i6 = rjc.f(X13);
                            this.v = rjc.g(X13);
                        }
                        i6 = 0;
                    } else {
                        if (ca7Var.C.o3()) {
                            TLRPC.Chat M03 = li7.s1(i4).M0(Long.valueOf(ca7Var.C.k.from_id.channel_id));
                            if (!ca7Var.P3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor11 = M03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(ca7Var, (TLRPC.TL_peerColorCollectible) peerColor11, ewbVar);
                                }
                            }
                            if (M03 != null) {
                                TLRPC.PeerColor peerColor12 = M03.color;
                                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor12;
                                }
                            }
                            if (M03 != null) {
                                i6 = ve2.F(M03);
                                this.v = ve2.G(M03);
                            }
                        }
                        i6 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(ca7Var.C, i6, ewbVar);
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
                this.x = jwb.r1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int w04 = jwb.w0(jwb.Ld, ewbVar);
                this.B = w04;
                this.A = w04;
                this.z = w04;
                this.x = jwb.r1(0.1f, w04);
                this.y = jwb.w0(jwb.Nd, ewbVar);
            }
        }
        if (ca7Var.R5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = jwb.w0(jwb.Od, ewbVar);
        } else if (ca7Var.P3() || i == 2) {
            if (i == 2 && !ca7Var.P3()) {
                w0 = jwb.w0(jwb.el, ewbVar);
                this.B = w0;
                this.A = w0;
                this.z = w0;
            } else {
                int i7 = jwb.Rb;
                Integer z0 = jwb.z0(i7, ewbVar);
                if (z0 != null) {
                    w0 = z0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = jwb.Sb;
                    }
                    w0 = jwb.w0(i7, ewbVar);
                }
                this.B = w0;
                this.A = w0;
                this.z = w0;
            }
            if (this.j) {
                this.V = true;
                this.z = jwb.r1(0.2f, w0);
                this.A = jwb.r1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = jwb.r1(0.35f, w0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = jwb.r1(f2, i8);
            int i9 = jwb.Tb;
            this.y = jwb.w0(i9, ewbVar);
            if (ca7Var.Q2() && ca7Var.P3()) {
                this.x = vo2.k(jwb.w0(jwb.Oa, ewbVar), vo2.k(jwb.w0(jwb.La, ewbVar), jwb.w0(jwb.ua, ewbVar)));
                this.y = jwb.z0(i9, ewbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = ca7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        int i10 = (this.v > 0L ? 1 : (this.v == 0L ? 0 : -1));
        View view = this.D;
        if (i10 != 0 && this.t == null && view != null) {
            this.t = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.t.a();
            }
        }
        nm nmVar = this.t;
        if (nmVar != null && nmVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.u.a();
            }
        }
        nm nmVar2 = this.u;
        if (nmVar2 != null) {
            nmVar2.j(this.w, true);
        }
        this.C = h();
        return emVar.a(this.y, false);
    }

    public final void b() {
        ui9 ui9Var;
        if (this.R && this.U != hxb.b) {
            try {
                ui9Var = this;
            } catch (Exception e) {
                e = e;
                ui9Var = this;
            }
            try {
                ui9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                ui9Var.R = false;
                lf4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(am.M((int) Math.floor(uma.T0 / 3.0f)), am.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = am.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = am.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(am.M((int) Math.floor(uma.T0 / 3.0f)), am.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        gm gmVar;
        float d;
        int i;
        nm nmVar;
        float f2;
        b();
        if (!z2) {
            int r1 = jwb.r1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(r1);
            float[] fArr = this.e;
            if (e6f.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        nm nmVar2 = this.t;
        if (nmVar2 != null) {
            if (!this.c0) {
                Drawable drawable = nmVar2.f[0];
                if ((drawable instanceof pm) && (gmVar = ((pm) drawable).k) != null && gmVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new ti9[]{new ti9(4.0f, -6.33f, 1.0f, 1.0f), new ti9(30.0f, 3.0f, 0.78f, 0.9f), new ti9(46.0f, -17.0f, 0.6f, 0.6f), new ti9(69.66f, -0.666f, 0.87f, 0.7f), new ti9(98.0f, -12.6f, 1.03f, 0.3f), new ti9(51.0f, 24.0f, 1.0f, 0.5f), new ti9(6.33f, 20.0f, 0.77f, 0.7f), new ti9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new ti9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - am.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= am.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + am.M(21.0f));
                        nm nmVar3 = this.u;
                        if (nmVar3 != null) {
                            nmVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            ti9[] ti9VarArr = this.a0;
                            if (i2 < ti9VarArr.length) {
                                if (i2 != 0 || (nmVar = this.u) == null || this.w == 0) {
                                    nmVar = this.t;
                                }
                                ti9 ti9Var = ti9VarArr[i2];
                                if (!ti9Var.e || z) {
                                    if (nmVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    nmVar.w = (int) (f2 * 255.0f * ti9Var.d * this.r);
                                    float M = max - am.M(ti9Var.a);
                                    float M2 = am.M(ti9Var.b) + min;
                                    float M3 = am.M(10.0f) * ti9Var.c * d;
                                    nmVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    nmVar.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        pg6 pg6Var;
        float max = Math.max(am.M((int) Math.floor(uma.T0 / 3.0f)), am.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = am.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = am.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(am.M((int) Math.floor(uma.T0 / 3.0f)), am.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((pg6Var = this.h) == null || !pg6Var.d())) {
            pg6 pg6Var2 = this.h;
            if (pg6Var2 != null) {
                pg6Var2.b = -1L;
                return;
            }
            return;
        }
        pg6 pg6Var3 = this.h;
        if (pg6Var3 == null) {
            pg6Var3 = new pg6();
            this.h = pg6Var3;
            pg6Var3.D = true;
            pg6Var3.t = 3.5f;
            pg6Var3.u = 0.5f;
        }
        pg6Var3.g(jwb.r1(0.1f, this.z), jwb.r1(0.3f, this.z), jwb.r1(0.3f, this.z), jwb.r1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(am.M(1.0f));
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
        nm nmVar = this.t;
        if (nmVar != null) {
            nmVar.d.e(true, 1.0f);
        }
    }

    public final int l(ca7 ca7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, ewb ewbVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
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
            if (ca7Var != null) {
                i2 = ca7Var.f1();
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
        this.x = jwb.r1(0.1f, i3);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.t.a();
            }
        }
        nm nmVar = this.t;
        if (nmVar != null && nmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.u.a();
            }
        }
        nm nmVar2 = this.u;
        if (nmVar2 != null) {
            nmVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(ca7 ca7Var, int i, ewb ewbVar) {
        int i2;
        ai7 ai7Var;
        boolean z;
        int i3;
        int i4;
        if (ewbVar != null) {
            ewbVar.b();
        } else {
            jwb.j1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (ca7Var != null) {
                i4 = ca7Var.f1();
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
            int w0 = jwb.w0(jwb.r8[i], ewbVar);
            this.B = w0;
            this.A = w0;
            this.z = w0;
            this.j = false;
            this.i = false;
            return;
        }
        if (ca7Var != null) {
            i2 = ca7Var.K1;
        } else {
            i2 = djc.t0;
        }
        bi7 bi7Var = li7.s1(i2).H3;
        if (bi7Var != null) {
            ai7Var = bi7Var.d(i);
        } else {
            ai7Var = null;
        }
        if (ai7Var == null) {
            if (ca7Var != null && ca7Var.P3()) {
                i3 = jwb.Rb;
            } else {
                i3 = jwb.Ld;
            }
            int w02 = jwb.w0(i3, ewbVar);
            this.B = w02;
            this.A = w02;
            this.z = w02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = ai7Var.e(0, ewbVar);
        this.A = ai7Var.e(1, ewbVar);
        int e = ai7Var.e(2, ewbVar);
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

    public final int n(ewb ewbVar) {
        View view;
        this.R = false;
        int i = jwb.q7;
        this.y = jwb.w0(i, ewbVar);
        this.z = jwb.w0(i, ewbVar);
        this.i = false;
        this.j = false;
        this.x = jwb.r1(0.1f, jwb.w0(i, ewbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new nm(am.M(20.0f), 13, view, false);
            if (!(view instanceof td2) ? view.isAttachedToWindow() : ((td2) view).N0) {
                this.t.a();
            }
        }
        nm nmVar = this.t;
        if (nmVar != null && nmVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        pg6 pg6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                pg6 pg6Var2 = this.h;
                if (pg6Var2 != null) {
                    pg6Var2.a();
                }
            }
        } else if (!z2 && (pg6Var = this.h) != null) {
            pg6Var.c = -1L;
            pg6Var.b = -1L;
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
        this.x = jwb.r1(f, i);
        this.C = i;
    }
}
