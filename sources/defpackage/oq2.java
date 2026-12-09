package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class oq2 implements zkc {
    public final byte a;
    public final boolean b;
    public final zu7 c;

    public oq2(zu7 zu7Var, boolean z, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        cva cvaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                xq2 xq2Var = (xq2) zu7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = xq2Var.b;
                    if (equals) {
                        gr2.f(new m41((FrameLayout) viewGroup, xq2Var.H0), 2, z2);
                        xq2Var.j1.E(0);
                        return;
                    }
                    js8.u((FrameLayout) viewGroup, xq2Var.H0, tL_error, false);
                    return;
                }
                gr2.f(new m41((FrameLayout) xq2Var.b, xq2Var.H0), 1, z2);
                xq2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) zu7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.s7;
                if (!profileActivity.b2()) {
                    if (m41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            m41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            m41.l(gi3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            m41.e0(tL_error2);
                        }
                    }
                    o54 o54Var = profileActivity.Y1;
                    if (o54Var != null) {
                        o54Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                gkb gkbVar = (gkb) zu7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = gkbVar.c;
                if (obj != null && gkbVar.q2 == null && !gkbVar.X && gkbVar.I()) {
                    if (z2) {
                        if (gkbVar.L1 != null) {
                            gkbVar.t();
                            gkbVar.L1.j = true;
                            if (obj instanceof hu6) {
                                kjb kjbVar = gkbVar.w1;
                                kjbVar.U(kjbVar.b0(((hu6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                kjb kjbVar2 = gkbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                kjbVar2.P1 = true;
                                s48 s48Var = kjbVar2.r0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = hf4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(kjbVar2.r1, s48Var.getMeasuredWidth()) * 0.5d);
                                    cvaVar = new cva(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(kjbVar2.s1, s48Var.getMeasuredHeight()) * 0.5d);
                                    cvaVar = new cva(f * floor2, floor2);
                                }
                                qh8 qh8Var = new qh8(kjbVar2.getContext(), kjbVar2.V(), cvaVar, tLObject);
                                qh8Var.setDelegate(kjbVar2);
                                s48Var.addView(qh8Var);
                                kjbVar2.W();
                                kjbVar2.U(qh8Var);
                            }
                            gkbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        gkbVar.i0(false, true);
                        gkbVar.R0.a(gkbVar.P1);
                        zd9 zd9Var = gkbVar.P0;
                        if (gkbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zd9Var.o0 = -1.0f;
                        zd9Var.p0 = z;
                        zd9Var.invalidate();
                        gkbVar.d(false);
                        boolean z3 = obj instanceof hu6;
                        if (z3) {
                            hu6 hu6Var = (hu6) obj;
                            if (hu6Var.b && !hu6Var.d()) {
                                i = 1;
                            }
                            gkbVar.P1 = i;
                            pgb l = pgb.l(hu6Var);
                            l.M0 = bitmap;
                            l.J0 = gkbVar.w0;
                            l.K0 = gkbVar.x0;
                            l.z();
                            gkbVar.M1 = true;
                            if (gkbVar.B0.i()) {
                                gkbVar.H1 = null;
                                l.P = 1.0f;
                                if (gkbVar.B0.l(l)) {
                                    gkbVar.L1 = pgb.a(gkbVar.B0.getLayout(), gkbVar.B0.getContent());
                                }
                                gkbVar.m0(true);
                            } else {
                                l.A();
                                gkbVar.L1 = l;
                                if (z3) {
                                    mib.a(i2, l);
                                }
                                gkbVar.J(1, true);
                            }
                        } else if (obj instanceof pgb) {
                            pgb pgbVar = (pgb) obj;
                            if (pgbVar.L == null && !pgbVar.v()) {
                                gkbVar.f1.c("Failed to load draft");
                                xi7.s1(i2).O1().w.b(pgbVar);
                                return;
                            }
                            pgbVar.J0 = gkbVar.w0;
                            pgbVar.K0 = gkbVar.x0;
                            gkbVar.P1 = pgbVar.K ? 1 : 0;
                            pgbVar.M0 = bitmap;
                            gkbVar.M1 = false;
                            gkbVar.B0.n(pgbVar);
                            gkbVar.L1 = pgbVar;
                            if (z3) {
                                mib.a(i2, pgbVar);
                            }
                            gkbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    tx4 tx4Var = gkbVar.N0;
                    if (tx4Var != null) {
                        gkbVar.m2 = tx4Var.e.d0();
                        gkbVar.n2 = gkbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
