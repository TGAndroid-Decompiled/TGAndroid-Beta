package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class eq2 implements iic {
    public final byte a;
    public final boolean b;
    public final zr7 c;

    public eq2(zr7 zr7Var, boolean z, byte b) {
        this.a = b;
        this.c = zr7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        fsa fsaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                nq2 nq2Var = (nq2) zr7Var;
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
                    np8.u((FrameLayout) viewGroup, nq2Var.H0, tL_error, false);
                    return;
                }
                wq2.f(new b41((FrameLayout) nq2Var.b, nq2Var.H0), 1, z2);
                nq2Var.j1.D(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) zr7Var;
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
                nhb nhbVar = (nhb) zr7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = nhbVar.c;
                if (obj != null && nhbVar.q2 == null && !nhbVar.X && nhbVar.I()) {
                    if (z2) {
                        if (nhbVar.L1 != null) {
                            nhbVar.t();
                            nhbVar.L1.j = true;
                            if (obj instanceof ks6) {
                                rgb rgbVar = nhbVar.w1;
                                rgbVar.c0(rgbVar.j0(((ks6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                rgb rgbVar2 = nhbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                rgbVar2.j2 = true;
                                w18 w18Var = rgbVar2.L0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = pe4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(rgbVar2.L1, w18Var.getMeasuredWidth()) * 0.5d);
                                    fsaVar = new fsa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(rgbVar2.M1, w18Var.getMeasuredHeight()) * 0.5d);
                                    fsaVar = new fsa(f * floor2, floor2);
                                }
                                ve8 ve8Var = new ve8(rgbVar2.getContext(), rgbVar2.d0(), fsaVar, tLObject);
                                ve8Var.setDelegate(rgbVar2);
                                w18Var.addView(ve8Var);
                                rgbVar2.e0();
                                rgbVar2.c0(ve8Var);
                            }
                            nhbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        nhbVar.i0(false, true);
                        nhbVar.R0.a(nhbVar.P1);
                        db9 db9Var = nhbVar.P0;
                        if (nhbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        db9Var.o0 = -1.0f;
                        db9Var.p0 = z;
                        db9Var.invalidate();
                        nhbVar.d(false);
                        boolean z3 = obj instanceof ks6;
                        if (z3) {
                            ks6 ks6Var = (ks6) obj;
                            if (ks6Var.b && !ks6Var.d()) {
                                i = 1;
                            }
                            nhbVar.P1 = i;
                            vdb l = vdb.l(ks6Var);
                            l.M0 = bitmap;
                            l.J0 = nhbVar.w0;
                            l.K0 = nhbVar.x0;
                            l.z();
                            nhbVar.M1 = true;
                            if (nhbVar.B0.i()) {
                                nhbVar.H1 = null;
                                l.P = 1.0f;
                                if (nhbVar.B0.l(l)) {
                                    nhbVar.L1 = vdb.a(nhbVar.B0.getLayout(), nhbVar.B0.getContent());
                                }
                                nhbVar.m0(true);
                            } else {
                                l.A();
                                nhbVar.L1 = l;
                                if (z3) {
                                    tfb.a(i2, l);
                                }
                                nhbVar.J(1, true);
                            }
                        } else if (obj instanceof vdb) {
                            vdb vdbVar = (vdb) obj;
                            if (vdbVar.L == null && !vdbVar.v()) {
                                nhbVar.f1.c("Failed to load draft");
                                yg7.s1(i2).O1().w.b(vdbVar);
                                return;
                            }
                            vdbVar.J0 = nhbVar.w0;
                            vdbVar.K0 = nhbVar.x0;
                            nhbVar.P1 = vdbVar.K ? 1 : 0;
                            vdbVar.M0 = bitmap;
                            nhbVar.M1 = false;
                            nhbVar.B0.n(vdbVar);
                            nhbVar.L1 = vdbVar;
                            if (z3) {
                                tfb.a(i2, vdbVar);
                            }
                            nhbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    zw4 zw4Var = nhbVar.N0;
                    if (zw4Var != null) {
                        nhbVar.m2 = zw4Var.e.d0();
                        nhbVar.n2 = nhbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
