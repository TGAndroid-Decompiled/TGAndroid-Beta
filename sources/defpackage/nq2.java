package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class nq2 implements qkc {
    public final byte a;
    public final boolean b;
    public final nu7 c;

    public nq2(nu7 nu7Var, boolean z, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        wua wuaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                wq2 wq2Var = (wq2) nu7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = wq2Var.b;
                    if (equals) {
                        fr2.f(new m41((FrameLayout) viewGroup, wq2Var.H0), 2, z2);
                        wq2Var.j1.C(0);
                        return;
                    }
                    zr8.u((FrameLayout) viewGroup, wq2Var.H0, tL_error, false);
                    return;
                }
                fr2.f(new m41((FrameLayout) wq2Var.b, wq2Var.H0), 1, z2);
                wq2Var.j1.C(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) nu7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.s7;
                if (!profileActivity.c2()) {
                    if (m41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            m41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            m41.l(fi3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            m41.e0(tL_error2);
                        }
                    }
                    m54 m54Var = profileActivity.Y1;
                    if (m54Var != null) {
                        m54Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                bkb bkbVar = (bkb) nu7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = bkbVar.c;
                if (obj != null && bkbVar.q2 == null && !bkbVar.X && bkbVar.I()) {
                    if (z2) {
                        if (bkbVar.L1 != null) {
                            bkbVar.t();
                            bkbVar.L1.j = true;
                            if (obj instanceof vt6) {
                                fjb fjbVar = bkbVar.w1;
                                fjbVar.U(fjbVar.b0(((vt6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                fjb fjbVar2 = bkbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                fjbVar2.P1 = true;
                                g48 g48Var = fjbVar2.r0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = gf4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(fjbVar2.r1, g48Var.getMeasuredWidth()) * 0.5d);
                                    wuaVar = new wua(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(fjbVar2.s1, g48Var.getMeasuredHeight()) * 0.5d);
                                    wuaVar = new wua(f * floor2, floor2);
                                }
                                hh8 hh8Var = new hh8(fjbVar2.getContext(), fjbVar2.V(), wuaVar, tLObject);
                                hh8Var.setDelegate(fjbVar2);
                                g48Var.addView(hh8Var);
                                fjbVar2.W();
                                fjbVar2.U(hh8Var);
                            }
                            bkbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        bkbVar.i0(false, true);
                        bkbVar.R0.a(bkbVar.P1);
                        qd9 qd9Var = bkbVar.P0;
                        if (bkbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        qd9Var.o0 = -1.0f;
                        qd9Var.p0 = z;
                        qd9Var.invalidate();
                        bkbVar.d(false);
                        boolean z3 = obj instanceof vt6;
                        if (z3) {
                            vt6 vt6Var = (vt6) obj;
                            if (vt6Var.b && !vt6Var.d()) {
                                i = 1;
                            }
                            bkbVar.P1 = i;
                            kgb l = kgb.l(vt6Var);
                            l.M0 = bitmap;
                            l.J0 = bkbVar.w0;
                            l.K0 = bkbVar.x0;
                            l.z();
                            bkbVar.M1 = true;
                            if (bkbVar.B0.i()) {
                                bkbVar.H1 = null;
                                l.P = 1.0f;
                                if (bkbVar.B0.l(l)) {
                                    bkbVar.L1 = kgb.a(bkbVar.B0.getLayout(), bkbVar.B0.getContent());
                                }
                                bkbVar.m0(true);
                            } else {
                                l.A();
                                bkbVar.L1 = l;
                                if (z3) {
                                    gib.a(i2, l);
                                }
                                bkbVar.J(1, true);
                            }
                        } else if (obj instanceof kgb) {
                            kgb kgbVar = (kgb) obj;
                            if (kgbVar.L == null && !kgbVar.v()) {
                                bkbVar.f1.c("Failed to load draft");
                                li7.s1(i2).O1().w.b(kgbVar);
                                return;
                            }
                            kgbVar.J0 = bkbVar.w0;
                            kgbVar.K0 = bkbVar.x0;
                            bkbVar.P1 = kgbVar.K ? 1 : 0;
                            kgbVar.M0 = bitmap;
                            bkbVar.M1 = false;
                            bkbVar.B0.n(kgbVar);
                            bkbVar.L1 = kgbVar;
                            if (z3) {
                                gib.a(i2, kgbVar);
                            }
                            bkbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    rx4 rx4Var = bkbVar.N0;
                    if (rx4Var != null) {
                        bkbVar.m2 = rx4Var.e.d0();
                        bkbVar.n2 = bkbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
