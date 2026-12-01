package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class rp2 implements ohc {
    public final byte a;
    public final boolean b;
    public final kr7 c;

    public rp2(kr7 kr7Var, boolean z, byte b) {
        this.a = b;
        this.c = kr7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        qra qraVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                aq2 aq2Var = (aq2) kr7Var;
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
                    zo8.u((FrameLayout) viewGroup, aq2Var.H0, tL_error, false);
                    return;
                }
                jq2.f(new p31((FrameLayout) aq2Var.b, aq2Var.H0), 1, z2);
                aq2Var.j1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) kr7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.Z6;
                if (!profileActivity.V1()) {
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
                vgb vgbVar = (vgb) kr7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = vgbVar.c;
                if (obj != null && vgbVar.q2 == null && !vgbVar.X && vgbVar.I()) {
                    if (z2) {
                        if (vgbVar.L1 != null) {
                            vgbVar.t();
                            vgbVar.L1.j = true;
                            if (obj instanceof rr6) {
                                zfb zfbVar = vgbVar.w1;
                                zfbVar.a0(zfbVar.h0(((rr6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                zfb zfbVar2 = vgbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                zfbVar2.f2 = true;
                                h18 h18Var = zfbVar2.H0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = ud4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(zfbVar2.H1, h18Var.getMeasuredWidth()) * 0.5d);
                                    qraVar = new qra(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(zfbVar2.I1, h18Var.getMeasuredHeight()) * 0.5d);
                                    qraVar = new qra(f * floor2, floor2);
                                }
                                ge8 ge8Var = new ge8(zfbVar2.getContext(), zfbVar2.b0(), qraVar, tLObject);
                                ge8Var.setDelegate(zfbVar2);
                                h18Var.addView(ge8Var);
                                zfbVar2.c0();
                                zfbVar2.a0(ge8Var);
                            }
                            vgbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        vgbVar.i0(false, true);
                        vgbVar.R0.a(vgbVar.P1);
                        ma9 ma9Var = vgbVar.P0;
                        if (vgbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ma9Var.o0 = -1.0f;
                        ma9Var.p0 = z;
                        ma9Var.invalidate();
                        vgbVar.d(false);
                        boolean z3 = obj instanceof rr6;
                        if (z3) {
                            rr6 rr6Var = (rr6) obj;
                            if (rr6Var.b && !rr6Var.d()) {
                                i = 1;
                            }
                            vgbVar.P1 = i;
                            ddb l = ddb.l(rr6Var);
                            l.M0 = bitmap;
                            l.J0 = vgbVar.w0;
                            l.K0 = vgbVar.x0;
                            l.z();
                            vgbVar.M1 = true;
                            if (vgbVar.B0.i()) {
                                vgbVar.H1 = null;
                                l.P = 1.0f;
                                if (vgbVar.B0.l(l)) {
                                    vgbVar.L1 = ddb.a(vgbVar.B0.getLayout(), vgbVar.B0.getContent());
                                }
                                vgbVar.m0(true);
                            } else {
                                l.A();
                                vgbVar.L1 = l;
                                if (z3) {
                                    bfb.a(i2, l);
                                }
                                vgbVar.J(1, true);
                            }
                        } else if (obj instanceof ddb) {
                            ddb ddbVar = (ddb) obj;
                            if (ddbVar.L == null && !ddbVar.v()) {
                                vgbVar.f1.c("Failed to load draft");
                                fg7.s1(i2).O1().w.b(ddbVar);
                                return;
                            }
                            ddbVar.J0 = vgbVar.w0;
                            ddbVar.K0 = vgbVar.x0;
                            vgbVar.P1 = ddbVar.K ? 1 : 0;
                            ddbVar.M0 = bitmap;
                            vgbVar.M1 = false;
                            vgbVar.B0.n(ddbVar);
                            vgbVar.L1 = ddbVar;
                            if (z3) {
                                bfb.a(i2, ddbVar);
                            }
                            vgbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    fw4 fw4Var = vgbVar.N0;
                    if (fw4Var != null) {
                        vgbVar.m2 = fw4Var.e.d0();
                        vgbVar.n2 = vgbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
