package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class up2 implements kfc {
    public final byte a;
    public final boolean b;
    public final kp7 c;

    public up2(kp7 kp7Var, boolean z, byte b) {
        this.a = b;
        this.c = kp7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        kpa kpaVar;
        TLRPC.PhotoSize w;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                dq2 dq2Var = (dq2) kp7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = dq2Var.b;
                    if (equals) {
                        mq2.f(new d41((FrameLayout) viewGroup, dq2Var.J0), 2, z2);
                        dq2Var.n1.F(0);
                        return;
                    }
                    um8.u((FrameLayout) viewGroup, dq2Var.J0, tL_error, false);
                    return;
                }
                mq2.f(new d41((FrameLayout) dq2Var.b, dq2Var.J0), 1, z2);
                dq2Var.n1.F(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) kp7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.e7;
                if (!profileActivity.W1()) {
                    if (d41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            d41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            d41.l(fh3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            d41.e0(tL_error2);
                        }
                    }
                    h44 h44Var = profileActivity.Y1;
                    if (h44Var != null) {
                        h44Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                seb sebVar = (seb) kp7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = sebVar.c;
                if (obj != null && sebVar.q2 == null && !sebVar.X && sebVar.I()) {
                    if (z2) {
                        if (sebVar.L1 != null) {
                            sebVar.t();
                            sebVar.L1.j = true;
                            if (obj instanceof lq6) {
                                wdb wdbVar = sebVar.w1;
                                wdbVar.a0(wdbVar.h0(((lq6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                wdb wdbVar2 = sebVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                wdbVar2.f2 = true;
                                hz7 hz7Var = wdbVar2.H0;
                                if ((tLObject instanceof TLRPC.Photo) && (w = ad4.w(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = w.w / w.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(wdbVar2.H1, hz7Var.getMeasuredWidth()) * 0.5d);
                                    kpaVar = new kpa(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(wdbVar2.I1, hz7Var.getMeasuredHeight()) * 0.5d);
                                    kpaVar = new kpa(f * floor2, floor2);
                                }
                                ec8 ec8Var = new ec8(wdbVar2.getContext(), wdbVar2.b0(), kpaVar, tLObject);
                                ec8Var.setDelegate(wdbVar2);
                                hz7Var.addView(ec8Var);
                                wdbVar2.c0();
                                wdbVar2.a0(ec8Var);
                            }
                            sebVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        sebVar.i0(false, true);
                        sebVar.R0.a(sebVar.P1);
                        k89 k89Var = sebVar.P0;
                        if (sebVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        k89Var.o0 = -1.0f;
                        k89Var.p0 = z;
                        k89Var.invalidate();
                        sebVar.d(false);
                        boolean z3 = obj instanceof lq6;
                        if (z3) {
                            lq6 lq6Var = (lq6) obj;
                            if (lq6Var.b && !lq6Var.d()) {
                                i = 1;
                            }
                            sebVar.P1 = i;
                            zab l = zab.l(lq6Var);
                            l.M0 = bitmap;
                            l.J0 = sebVar.w0;
                            l.K0 = sebVar.x0;
                            l.z();
                            sebVar.M1 = true;
                            if (sebVar.B0.i()) {
                                sebVar.H1 = null;
                                l.P = 1.0f;
                                if (sebVar.B0.l(l)) {
                                    sebVar.L1 = zab.a(sebVar.B0.getLayout(), sebVar.B0.getContent());
                                }
                                sebVar.m0(true);
                            } else {
                                l.A();
                                sebVar.L1 = l;
                                if (z3) {
                                    ycb.a(i2, l);
                                }
                                sebVar.J(1, true);
                            }
                        } else if (obj instanceof zab) {
                            zab zabVar = (zab) obj;
                            if (zabVar.L == null && !zabVar.v()) {
                                sebVar.f1.c("Failed to load draft");
                                ye7.t1(i2).P1().w.b(zabVar);
                                return;
                            }
                            zabVar.J0 = sebVar.w0;
                            zabVar.K0 = sebVar.x0;
                            sebVar.P1 = zabVar.K ? 1 : 0;
                            zabVar.M0 = bitmap;
                            sebVar.M1 = false;
                            sebVar.B0.n(zabVar);
                            sebVar.L1 = zabVar;
                            if (z3) {
                                ycb.a(i2, zabVar);
                            }
                            sebVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    jv4 jv4Var = sebVar.N0;
                    if (jv4Var != null) {
                        sebVar.m2 = jv4Var.e.d0();
                        sebVar.n2 = sebVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
