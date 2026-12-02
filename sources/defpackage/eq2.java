package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class eq2 implements jic {
    public final byte a;
    public final boolean b;
    public final as7 c;

    public eq2(as7 as7Var, boolean z, byte b) {
        this.a = b;
        this.c = as7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        gsa gsaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                nq2 nq2Var = (nq2) as7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = nq2Var.b;
                    if (equals) {
                        wq2.f(new b41((FrameLayout) viewGroup, nq2Var.H0), 2, z2);
                        nq2Var.j1.D(0);
                        return;
                    }
                    op8.u((FrameLayout) viewGroup, nq2Var.H0, tL_error, false);
                    return;
                }
                wq2.f(new b41((FrameLayout) nq2Var.b, nq2Var.H0), 1, z2);
                nq2Var.j1.D(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) as7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.Z6;
                if (!profileActivity.V1()) {
                    if (b41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            b41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            b41.l(uh3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            b41.e0(tL_error2);
                        }
                    }
                    f54 f54Var = profileActivity.Y1;
                    if (f54Var != null) {
                        f54Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                ohb ohbVar = (ohb) as7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = ohbVar.c;
                if (obj != null && ohbVar.q2 == null && !ohbVar.X && ohbVar.I()) {
                    if (z2) {
                        if (ohbVar.L1 != null) {
                            ohbVar.t();
                            ohbVar.L1.j = true;
                            if (obj instanceof ls6) {
                                sgb sgbVar = ohbVar.w1;
                                sgbVar.c0(sgbVar.j0(((ls6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                sgb sgbVar2 = ohbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                sgbVar2.j2 = true;
                                x18 x18Var = sgbVar2.L0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = qe4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(sgbVar2.L1, x18Var.getMeasuredWidth()) * 0.5d);
                                    gsaVar = new gsa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(sgbVar2.M1, x18Var.getMeasuredHeight()) * 0.5d);
                                    gsaVar = new gsa(f * floor2, floor2);
                                }
                                we8 we8Var = new we8(sgbVar2.getContext(), sgbVar2.d0(), gsaVar, tLObject);
                                we8Var.setDelegate(sgbVar2);
                                x18Var.addView(we8Var);
                                sgbVar2.e0();
                                sgbVar2.c0(we8Var);
                            }
                            ohbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        ohbVar.i0(false, true);
                        ohbVar.R0.a(ohbVar.P1);
                        eb9 eb9Var = ohbVar.P0;
                        if (ohbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        eb9Var.o0 = -1.0f;
                        eb9Var.p0 = z;
                        eb9Var.invalidate();
                        ohbVar.d(false);
                        boolean z3 = obj instanceof ls6;
                        if (z3) {
                            ls6 ls6Var = (ls6) obj;
                            if (ls6Var.b && !ls6Var.d()) {
                                i = 1;
                            }
                            ohbVar.P1 = i;
                            wdb l = wdb.l(ls6Var);
                            l.M0 = bitmap;
                            l.J0 = ohbVar.w0;
                            l.K0 = ohbVar.x0;
                            l.z();
                            ohbVar.M1 = true;
                            if (ohbVar.B0.i()) {
                                ohbVar.H1 = null;
                                l.P = 1.0f;
                                if (ohbVar.B0.l(l)) {
                                    ohbVar.L1 = wdb.a(ohbVar.B0.getLayout(), ohbVar.B0.getContent());
                                }
                                ohbVar.m0(true);
                            } else {
                                l.A();
                                ohbVar.L1 = l;
                                if (z3) {
                                    ufb.a(i2, l);
                                }
                                ohbVar.J(1, true);
                            }
                        } else if (obj instanceof wdb) {
                            wdb wdbVar = (wdb) obj;
                            if (wdbVar.L == null && !wdbVar.v()) {
                                ohbVar.f1.c("Failed to load draft");
                                zg7.s1(i2).O1().w.b(wdbVar);
                                return;
                            }
                            wdbVar.J0 = ohbVar.w0;
                            wdbVar.K0 = ohbVar.x0;
                            ohbVar.P1 = wdbVar.K ? 1 : 0;
                            wdbVar.M0 = bitmap;
                            ohbVar.M1 = false;
                            ohbVar.B0.n(wdbVar);
                            ohbVar.L1 = wdbVar;
                            if (z3) {
                                ufb.a(i2, wdbVar);
                            }
                            ohbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    ax4 ax4Var = ohbVar.N0;
                    if (ax4Var != null) {
                        ohbVar.m2 = ax4Var.e.d0();
                        ohbVar.n2 = ohbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
