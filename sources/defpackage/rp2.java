package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class rp2 implements lhc {
    public final byte a;
    public final boolean b;
    public final jr7 c;

    public rp2(jr7 jr7Var, boolean z, byte b) {
        this.a = b;
        this.c = jr7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        pra praVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                aq2 aq2Var = (aq2) jr7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = aq2Var.b;
                    if (equals) {
                        jq2.f(new p31((FrameLayout) viewGroup, aq2Var.H0), 2, z2);
                        aq2Var.j1.E(0);
                        return;
                    }
                    yo8.u((FrameLayout) viewGroup, aq2Var.H0, tL_error, false);
                    return;
                }
                jq2.f(new p31((FrameLayout) aq2Var.b, aq2Var.H0), 1, z2);
                aq2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) jr7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.Z6;
                if (!profileActivity.U1()) {
                    if (p31.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            p31.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            p31.l(bh3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            p31.e0(tL_error2);
                        }
                    }
                    l44 l44Var = profileActivity.Y1;
                    if (l44Var != null) {
                        l44Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                ugb ugbVar = (ugb) jr7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = ugbVar.c;
                if (obj != null && ugbVar.q2 == null && !ugbVar.X && ugbVar.I()) {
                    if (z2) {
                        if (ugbVar.L1 != null) {
                            ugbVar.t();
                            ugbVar.L1.j = true;
                            if (obj instanceof sr6) {
                                yfb yfbVar = ugbVar.w1;
                                yfbVar.a0(yfbVar.h0(((sr6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                yfb yfbVar2 = ugbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                yfbVar2.f2 = true;
                                g18 g18Var = yfbVar2.H0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = vd4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(yfbVar2.H1, g18Var.getMeasuredWidth()) * 0.5d);
                                    praVar = new pra(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(yfbVar2.I1, g18Var.getMeasuredHeight()) * 0.5d);
                                    praVar = new pra(f * floor2, floor2);
                                }
                                fe8 fe8Var = new fe8(yfbVar2.getContext(), yfbVar2.b0(), praVar, tLObject);
                                fe8Var.setDelegate(yfbVar2);
                                g18Var.addView(fe8Var);
                                yfbVar2.c0();
                                yfbVar2.a0(fe8Var);
                            }
                            ugbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        ugbVar.i0(false, true);
                        ugbVar.R0.a(ugbVar.P1);
                        la9 la9Var = ugbVar.P0;
                        if (ugbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        la9Var.o0 = -1.0f;
                        la9Var.p0 = z;
                        la9Var.invalidate();
                        ugbVar.d(false);
                        boolean z3 = obj instanceof sr6;
                        if (z3) {
                            sr6 sr6Var = (sr6) obj;
                            if (sr6Var.b && !sr6Var.d()) {
                                i = 1;
                            }
                            ugbVar.P1 = i;
                            cdb l = cdb.l(sr6Var);
                            l.M0 = bitmap;
                            l.J0 = ugbVar.w0;
                            l.K0 = ugbVar.x0;
                            l.z();
                            ugbVar.M1 = true;
                            if (ugbVar.B0.i()) {
                                ugbVar.H1 = null;
                                l.P = 1.0f;
                                if (ugbVar.B0.l(l)) {
                                    ugbVar.L1 = cdb.a(ugbVar.B0.getLayout(), ugbVar.B0.getContent());
                                }
                                ugbVar.m0(true);
                            } else {
                                l.A();
                                ugbVar.L1 = l;
                                if (z3) {
                                    afb.a(i2, l);
                                }
                                ugbVar.J(1, true);
                            }
                        } else if (obj instanceof cdb) {
                            cdb cdbVar = (cdb) obj;
                            if (cdbVar.L == null && !cdbVar.v()) {
                                ugbVar.f1.c("Failed to load draft");
                                fg7.s1(i2).O1().w.b(cdbVar);
                                return;
                            }
                            cdbVar.J0 = ugbVar.w0;
                            cdbVar.K0 = ugbVar.x0;
                            ugbVar.P1 = cdbVar.K ? 1 : 0;
                            cdbVar.M0 = bitmap;
                            ugbVar.M1 = false;
                            ugbVar.B0.n(cdbVar);
                            ugbVar.L1 = cdbVar;
                            if (z3) {
                                afb.a(i2, cdbVar);
                            }
                            ugbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    gw4 gw4Var = ugbVar.N0;
                    if (gw4Var != null) {
                        ugbVar.m2 = gw4Var.e.d0();
                        ugbVar.n2 = ugbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
