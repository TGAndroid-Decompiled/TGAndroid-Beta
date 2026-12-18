package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class es2 implements rvc {
    public final byte a;
    public final boolean b;
    public final r18 c;

    public es2(r18 r18Var, boolean z, byte b) {
        this.a = b;
        this.c = r18Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        g4b g4bVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                ns2 ns2Var = (ns2) r18Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = ns2Var.b;
                    if (equals) {
                        ws2.f(new d51((FrameLayout) viewGroup, ns2Var.K0), 2, z2);
                        ns2Var.m1.E(0);
                        return;
                    }
                    wz8.v((FrameLayout) viewGroup, ns2Var.K0, tL_error, false);
                    return;
                }
                ws2.f(new d51((FrameLayout) ns2Var.b, ns2Var.K0), 1, z2);
                ns2Var.m1.E(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) r18Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.v7;
                if (!profileActivity.j2()) {
                    if (d51.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            d51.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            d51.l(gl3.s(profileActivity.h1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            d51.e0(tL_error2);
                        }
                    }
                    w84 w84Var = profileActivity.b2;
                    if (w84Var != null) {
                        w84Var.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                qtb qtbVar = (qtb) r18Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = qtbVar.c;
                if (obj != null && qtbVar.t2 == null && !qtbVar.a0 && qtbVar.I()) {
                    if (z2) {
                        if (qtbVar.O1 != null) {
                            qtbVar.t();
                            qtbVar.O1.j = true;
                            if (obj instanceof p07) {
                                vsb vsbVar = qtbVar.z1;
                                vsbVar.U(vsbVar.b0(((p07) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                vsb vsbVar2 = qtbVar.z1;
                                TLObject tLObject = (TLObject) obj;
                                vsbVar2.T1 = true;
                                dc8 dc8Var = vsbVar2.v0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = kj4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(vsbVar2.v1, dc8Var.getMeasuredWidth()) * 0.5d);
                                    g4bVar = new g4b(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(vsbVar2.w1, dc8Var.getMeasuredHeight()) * 0.5d);
                                    g4bVar = new g4b(f * floor2, floor2);
                                }
                                ep8 ep8Var = new ep8(vsbVar2.getContext(), vsbVar2.V(), g4bVar, tLObject);
                                ep8Var.setDelegate(vsbVar2);
                                dc8Var.addView(ep8Var);
                                vsbVar2.W();
                                vsbVar2.U(ep8Var);
                            }
                            qtbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        qtbVar.i0(false, true);
                        qtbVar.U0.a(qtbVar.S1);
                        tl9 tl9Var = qtbVar.S0;
                        if (qtbVar.S1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tl9Var.r0 = -1.0f;
                        tl9Var.s0 = z;
                        tl9Var.invalidate();
                        qtbVar.d(false);
                        boolean z3 = obj instanceof p07;
                        if (z3) {
                            p07 p07Var = (p07) obj;
                            if (p07Var.b && !p07Var.d()) {
                                i = 1;
                            }
                            qtbVar.S1 = i;
                            aqb l = aqb.l(p07Var);
                            l.M0 = bitmap;
                            l.J0 = qtbVar.z0;
                            l.K0 = qtbVar.A0;
                            l.z();
                            qtbVar.P1 = true;
                            if (qtbVar.E0.i()) {
                                qtbVar.K1 = null;
                                l.P = 1.0f;
                                if (qtbVar.E0.l(l)) {
                                    qtbVar.O1 = aqb.a(qtbVar.E0.getLayout(), qtbVar.E0.getContent());
                                }
                                qtbVar.m0(true);
                            } else {
                                l.A();
                                qtbVar.O1 = l;
                                if (z3) {
                                    wrb.a(i2, l);
                                }
                                qtbVar.J(1, true);
                            }
                        } else if (obj instanceof aqb) {
                            aqb aqbVar = (aqb) obj;
                            if (aqbVar.L == null && !aqbVar.v()) {
                                qtbVar.i1.c("Failed to load draft");
                                ep7.s1(i2).O1().w.b(aqbVar);
                                return;
                            }
                            aqbVar.J0 = qtbVar.z0;
                            aqbVar.K0 = qtbVar.A0;
                            qtbVar.S1 = aqbVar.K ? 1 : 0;
                            aqbVar.M0 = bitmap;
                            qtbVar.P1 = false;
                            qtbVar.E0.n(aqbVar);
                            qtbVar.O1 = aqbVar;
                            if (z3) {
                                wrb.a(i2, aqbVar);
                            }
                            qtbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    l25 l25Var = qtbVar.Q0;
                    if (l25Var != null) {
                        qtbVar.p2 = l25Var.e.d0();
                        qtbVar.q2 = qtbVar.Q0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
