package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class it2 implements dyc {
    public final byte a;
    public final boolean b;
    public final f38 c;

    public it2(f38 f38Var, boolean z, byte b) {
        this.a = b;
        this.c = f38Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        c6b c6bVar;
        TLRPC.PhotoSize y;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                qt2 qt2Var = (qt2) f38Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = qt2Var.b;
                    if (equals) {
                        zt2.f(new d61((FrameLayout) viewGroup, qt2Var.K0), 2, z2);
                        qt2Var.m1.E(0);
                        return;
                    }
                    j19.v((FrameLayout) viewGroup, qt2Var.K0, tL_error, false);
                    return;
                }
                zt2.f(new d61((FrameLayout) qt2Var.b, qt2Var.K0), 1, z2);
                qt2Var.m1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) f38Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.o7;
                if (!profileActivity.i2()) {
                    if (d61.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            d61.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            d61.l(km3.s(profileActivity.h1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            d61.e0(tL_error2);
                        }
                    }
                    da4 da4Var = profileActivity.b2;
                    if (da4Var != null) {
                        da4Var.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                svb svbVar = (svb) f38Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = svbVar.c;
                if (obj != null && svbVar.t2 == null && !svbVar.a0 && svbVar.I()) {
                    if (z2) {
                        if (svbVar.O1 != null) {
                            svbVar.t();
                            svbVar.O1.j = true;
                            if (obj instanceof a27) {
                                xub xubVar = svbVar.z1;
                                xubVar.U(xubVar.b0(((a27) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                xub xubVar2 = svbVar.z1;
                                TLObject tLObject = (TLObject) obj;
                                xubVar2.V1 = true;
                                td8 td8Var = xubVar2.v0;
                                if ((tLObject instanceof TLRPC.Photo) && (y = ok4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = y.w / y.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(xubVar2.x1, td8Var.getMeasuredWidth()) * 0.5d);
                                    c6bVar = new c6b(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(xubVar2.y1, td8Var.getMeasuredHeight()) * 0.5d);
                                    c6bVar = new c6b(f * floor2, floor2);
                                }
                                sq8 sq8Var = new sq8(xubVar2.getContext(), xubVar2.V(), c6bVar, tLObject);
                                sq8Var.setDelegate(xubVar2);
                                td8Var.addView(sq8Var);
                                xubVar2.W();
                                xubVar2.U(sq8Var);
                            }
                            svbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        svbVar.i0(false, true);
                        svbVar.U0.a(svbVar.S1);
                        nn9 nn9Var = svbVar.S0;
                        if (svbVar.S1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nn9Var.r0 = -1.0f;
                        nn9Var.s0 = z;
                        nn9Var.invalidate();
                        svbVar.d(false);
                        boolean z3 = obj instanceof a27;
                        if (z3) {
                            a27 a27Var = (a27) obj;
                            if (a27Var.b && !a27Var.d()) {
                                i = 1;
                            }
                            svbVar.S1 = i;
                            bsb l = bsb.l(a27Var);
                            l.M0 = bitmap;
                            l.J0 = svbVar.z0;
                            l.K0 = svbVar.A0;
                            l.z();
                            svbVar.P1 = true;
                            if (svbVar.E0.i()) {
                                svbVar.K1 = null;
                                l.P = 1.0f;
                                if (svbVar.E0.l(l)) {
                                    svbVar.O1 = bsb.a(svbVar.E0.getLayout(), svbVar.E0.getContent());
                                }
                                svbVar.m0(true);
                            } else {
                                l.A();
                                svbVar.O1 = l;
                                if (z3) {
                                    ytb.a(i2, l);
                                }
                                svbVar.J(1, true);
                            }
                        } else if (obj instanceof bsb) {
                            bsb bsbVar = (bsb) obj;
                            if (bsbVar.L == null && !bsbVar.v()) {
                                svbVar.i1.c("Failed to load draft");
                                pq7.v1(i2).R1().w.b(bsbVar);
                                return;
                            }
                            bsbVar.J0 = svbVar.z0;
                            bsbVar.K0 = svbVar.A0;
                            svbVar.S1 = bsbVar.K ? 1 : 0;
                            bsbVar.M0 = bitmap;
                            svbVar.P1 = false;
                            svbVar.E0.n(bsbVar);
                            svbVar.O1 = bsbVar;
                            if (z3) {
                                ytb.a(i2, bsbVar);
                            }
                            svbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    p35 p35Var = svbVar.Q0;
                    if (p35Var != null) {
                        svbVar.p2 = p35Var.e.d0();
                        svbVar.q2 = svbVar.Q0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
