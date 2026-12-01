package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class rp2 implements ihc {
    public final byte a;
    public final boolean b;
    public final gr7 c;

    public rp2(gr7 gr7Var, boolean z, byte b) {
        this.a = b;
        this.c = gr7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        mra mraVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        gr7 gr7Var = this.c;
        switch (b) {
            case 0:
                aq2 aq2Var = (aq2) gr7Var;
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
                    vo8.u((FrameLayout) viewGroup, aq2Var.H0, tL_error, false);
                    return;
                }
                jq2.f(new p31((FrameLayout) aq2Var.b, aq2Var.H0), 1, z2);
                aq2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) gr7Var;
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
                    k44 k44Var = profileActivity.Y1;
                    if (k44Var != null) {
                        k44Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                rgb rgbVar = (rgb) gr7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = rgbVar.c;
                if (obj != null && rgbVar.q2 == null && !rgbVar.X && rgbVar.I()) {
                    if (z2) {
                        if (rgbVar.L1 != null) {
                            rgbVar.t();
                            rgbVar.L1.j = true;
                            if (obj instanceof rr6) {
                                vfb vfbVar = rgbVar.w1;
                                vfbVar.a0(vfbVar.h0(((rr6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                vfb vfbVar2 = rgbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                vfbVar2.f2 = true;
                                d18 d18Var = vfbVar2.H0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = ud4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(vfbVar2.H1, d18Var.getMeasuredWidth()) * 0.5d);
                                    mraVar = new mra(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(vfbVar2.I1, d18Var.getMeasuredHeight()) * 0.5d);
                                    mraVar = new mra(f * floor2, floor2);
                                }
                                ce8 ce8Var = new ce8(vfbVar2.getContext(), vfbVar2.b0(), mraVar, tLObject);
                                ce8Var.setDelegate(vfbVar2);
                                d18Var.addView(ce8Var);
                                vfbVar2.c0();
                                vfbVar2.a0(ce8Var);
                            }
                            rgbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        rgbVar.i0(false, true);
                        rgbVar.R0.a(rgbVar.P1);
                        ia9 ia9Var = rgbVar.P0;
                        if (rgbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ia9Var.o0 = -1.0f;
                        ia9Var.p0 = z;
                        ia9Var.invalidate();
                        rgbVar.d(false);
                        boolean z3 = obj instanceof rr6;
                        if (z3) {
                            rr6 rr6Var = (rr6) obj;
                            if (rr6Var.b && !rr6Var.d()) {
                                i = 1;
                            }
                            rgbVar.P1 = i;
                            zcb l = zcb.l(rr6Var);
                            l.M0 = bitmap;
                            l.J0 = rgbVar.w0;
                            l.K0 = rgbVar.x0;
                            l.z();
                            rgbVar.M1 = true;
                            if (rgbVar.B0.i()) {
                                rgbVar.H1 = null;
                                l.P = 1.0f;
                                if (rgbVar.B0.l(l)) {
                                    rgbVar.L1 = zcb.a(rgbVar.B0.getLayout(), rgbVar.B0.getContent());
                                }
                                rgbVar.m0(true);
                            } else {
                                l.A();
                                rgbVar.L1 = l;
                                if (z3) {
                                    xeb.a(i2, l);
                                }
                                rgbVar.J(1, true);
                            }
                        } else if (obj instanceof zcb) {
                            zcb zcbVar = (zcb) obj;
                            if (zcbVar.L == null && !zcbVar.v()) {
                                rgbVar.f1.c("Failed to load draft");
                                fg7.s1(i2).O1().w.b(zcbVar);
                                return;
                            }
                            zcbVar.J0 = rgbVar.w0;
                            zcbVar.K0 = rgbVar.x0;
                            rgbVar.P1 = zcbVar.K ? 1 : 0;
                            zcbVar.M0 = bitmap;
                            rgbVar.M1 = false;
                            rgbVar.B0.n(zcbVar);
                            rgbVar.L1 = zcbVar;
                            if (z3) {
                                xeb.a(i2, zcbVar);
                            }
                            rgbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    fw4 fw4Var = rgbVar.N0;
                    if (fw4Var != null) {
                        rgbVar.m2 = fw4Var.e.d0();
                        rgbVar.n2 = rgbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
