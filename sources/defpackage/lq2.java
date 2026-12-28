package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class lq2 implements w7f {
    public final byte a;
    public final boolean b;
    public final uv7 c;

    public lq2(uv7 uv7Var, boolean z, byte b) {
        this.a = b;
        this.c = uv7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        uua uuaVar;
        TLRPC.PhotoSize y;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                tq2 tq2Var = (tq2) uv7Var;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = tq2Var.b;
                    if (equals) {
                        cr2.f(new u41((FrameLayout) viewGroup, tq2Var.K0), 2, z2);
                        tq2Var.m1.E(0);
                        return;
                    }
                    vs8.v((FrameLayout) viewGroup, tq2Var.K0, tL_error, false);
                    return;
                }
                cr2.f(new u41((FrameLayout) tq2Var.b, tq2Var.K0), 1, z2);
                tq2Var.m1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) uv7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.o7;
                if (!profileActivity.i2()) {
                    if (u41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            u41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            u41.l(fj3.s(profileActivity.h1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            u41.e0(tL_error2);
                        }
                    }
                    h64 h64Var = profileActivity.b2;
                    if (h64Var != null) {
                        h64Var.k();
                        return;
                    }
                    return;
                }
                return;
            default:
                xjb xjbVar = (xjb) uv7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = xjbVar.c;
                if (obj != null && xjbVar.t2 == null && !xjbVar.a0 && xjbVar.I()) {
                    if (z2) {
                        if (xjbVar.O1 != null) {
                            xjbVar.t();
                            xjbVar.O1.j = true;
                            if (obj instanceof uu6) {
                                bjb bjbVar = xjbVar.z1;
                                bjbVar.U(bjbVar.b0(((uu6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                bjb bjbVar2 = xjbVar.z1;
                                TLObject tLObject = (TLObject) obj;
                                bjbVar2.V1 = true;
                                u58 u58Var = bjbVar2.v0;
                                if ((tLObject instanceof TLRPC.Photo) && (y = og4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = y.w / y.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(bjbVar2.x1, u58Var.getMeasuredWidth()) * 0.5d);
                                    uuaVar = new uua(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(bjbVar2.y1, u58Var.getMeasuredHeight()) * 0.5d);
                                    uuaVar = new uua(f * floor2, floor2);
                                }
                                ei8 ei8Var = new ei8(bjbVar2.getContext(), bjbVar2.V(), uuaVar, tLObject);
                                ei8Var.setDelegate(bjbVar2);
                                u58Var.addView(ei8Var);
                                bjbVar2.W();
                                bjbVar2.U(ei8Var);
                            }
                            xjbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        xjbVar.i0(false, true);
                        xjbVar.U0.a(xjbVar.S1);
                        de9 de9Var = xjbVar.S0;
                        if (xjbVar.S1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        de9Var.r0 = -1.0f;
                        de9Var.s0 = z;
                        de9Var.invalidate();
                        xjbVar.d(false);
                        boolean z3 = obj instanceof uu6;
                        if (z3) {
                            uu6 uu6Var = (uu6) obj;
                            if (uu6Var.b && !uu6Var.d()) {
                                i = 1;
                            }
                            xjbVar.S1 = i;
                            kgb l = kgb.l(uu6Var);
                            l.M0 = bitmap;
                            l.J0 = xjbVar.z0;
                            l.K0 = xjbVar.A0;
                            l.z();
                            xjbVar.P1 = true;
                            if (xjbVar.E0.i()) {
                                xjbVar.K1 = null;
                                l.P = 1.0f;
                                if (xjbVar.E0.l(l)) {
                                    xjbVar.O1 = kgb.a(xjbVar.E0.getLayout(), xjbVar.E0.getContent());
                                }
                                xjbVar.m0(true);
                            } else {
                                l.A();
                                xjbVar.O1 = l;
                                if (z3) {
                                    fb1.a(i2, l);
                                }
                                xjbVar.J(1, true);
                            }
                        } else if (obj instanceof kgb) {
                            kgb kgbVar = (kgb) obj;
                            if (kgbVar.L == null && !kgbVar.v()) {
                                xjbVar.i1.c("Failed to load draft");
                                gj7.w1(i2).S1().w.b(kgbVar);
                                return;
                            }
                            kgbVar.J0 = xjbVar.z0;
                            kgbVar.K0 = xjbVar.A0;
                            xjbVar.S1 = kgbVar.K ? 1 : 0;
                            kgbVar.M0 = bitmap;
                            xjbVar.P1 = false;
                            xjbVar.E0.n(kgbVar);
                            xjbVar.O1 = kgbVar;
                            if (z3) {
                                fb1.a(i2, kgbVar);
                            }
                            xjbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    jz4 jz4Var = xjbVar.Q0;
                    if (jz4Var != null) {
                        xjbVar.p2 = jz4Var.e.d0();
                        xjbVar.q2 = xjbVar.Q0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
