package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class jq2 implements fkc {
    public final byte a;
    public final boolean b;
    public final ut7 c;

    public jq2(ut7 ut7Var, boolean z, byte b) {
        this.a = b;
        this.c = ut7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        fua fuaVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                sq2 sq2Var = (sq2) ut7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = sq2Var.b;
                    if (equals) {
                        br2.f(new h41((FrameLayout) viewGroup, sq2Var.H0), 2, z2);
                        sq2Var.j1.E(0);
                        return;
                    }
                    er8.u((FrameLayout) viewGroup, sq2Var.H0, tL_error, false);
                    return;
                }
                br2.f(new h41((FrameLayout) sq2Var.b, sq2Var.H0), 1, z2);
                sq2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) ut7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.s7;
                if (!profileActivity.b2()) {
                    if (h41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            h41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            h41.l(ai3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            h41.e0(tL_error2);
                        }
                    }
                    k54 k54Var = profileActivity.Y1;
                    if (k54Var != null) {
                        k54Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                kjb kjbVar = (kjb) ut7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = kjbVar.c;
                if (obj != null && kjbVar.q2 == null && !kjbVar.X && kjbVar.I()) {
                    if (z2) {
                        if (kjbVar.L1 != null) {
                            kjbVar.t();
                            kjbVar.L1.j = true;
                            if (obj instanceof ct6) {
                                oib oibVar = kjbVar.w1;
                                oibVar.U(oibVar.b0(((ct6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                oib oibVar2 = kjbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                oibVar2.P1 = true;
                                l38 l38Var = oibVar2.r0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = df4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(oibVar2.r1, l38Var.getMeasuredWidth()) * 0.5d);
                                    fuaVar = new fua(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(oibVar2.s1, l38Var.getMeasuredHeight()) * 0.5d);
                                    fuaVar = new fua(f * floor2, floor2);
                                }
                                lg8 lg8Var = new lg8(oibVar2.getContext(), oibVar2.V(), fuaVar, tLObject);
                                lg8Var.setDelegate(oibVar2);
                                l38Var.addView(lg8Var);
                                oibVar2.W();
                                oibVar2.U(lg8Var);
                            }
                            kjbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        kjbVar.i0(false, true);
                        kjbVar.R0.a(kjbVar.P1);
                        uc9 uc9Var = kjbVar.P0;
                        if (kjbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        uc9Var.o0 = -1.0f;
                        uc9Var.p0 = z;
                        uc9Var.invalidate();
                        kjbVar.d(false);
                        boolean z3 = obj instanceof ct6;
                        if (z3) {
                            ct6 ct6Var = (ct6) obj;
                            if (ct6Var.b && !ct6Var.d()) {
                                i = 1;
                            }
                            kjbVar.P1 = i;
                            ufb l = ufb.l(ct6Var);
                            l.M0 = bitmap;
                            l.J0 = kjbVar.w0;
                            l.K0 = kjbVar.x0;
                            l.z();
                            kjbVar.M1 = true;
                            if (kjbVar.B0.i()) {
                                kjbVar.H1 = null;
                                l.P = 1.0f;
                                if (kjbVar.B0.l(l)) {
                                    kjbVar.L1 = ufb.a(kjbVar.B0.getLayout(), kjbVar.B0.getContent());
                                }
                                kjbVar.m0(true);
                            } else {
                                l.A();
                                kjbVar.L1 = l;
                                if (z3) {
                                    qhb.a(i2, l);
                                }
                                kjbVar.J(1, true);
                            }
                        } else if (obj instanceof ufb) {
                            ufb ufbVar = (ufb) obj;
                            if (ufbVar.L == null && !ufbVar.v()) {
                                kjbVar.f1.c("Failed to load draft");
                                qh7.s1(i2).O1().w.b(ufbVar);
                                return;
                            }
                            ufbVar.J0 = kjbVar.w0;
                            ufbVar.K0 = kjbVar.x0;
                            kjbVar.P1 = ufbVar.K ? 1 : 0;
                            ufbVar.M0 = bitmap;
                            kjbVar.M1 = false;
                            kjbVar.B0.n(ufbVar);
                            kjbVar.L1 = ufbVar;
                            if (z3) {
                                qhb.a(i2, ufbVar);
                            }
                            kjbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    px4 px4Var = kjbVar.N0;
                    if (px4Var != null) {
                        kjbVar.m2 = px4Var.e.d0();
                        kjbVar.n2 = kjbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
