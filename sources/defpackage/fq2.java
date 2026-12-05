package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class fq2 implements yjc {
    public final byte a;
    public final boolean b;
    public final nt7 c;

    public fq2(nt7 nt7Var, boolean z, byte b) {
        this.a = b;
        this.c = nt7Var;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        float f;
        sta staVar;
        TLRPC.PhotoSize x;
        byte b = this.a;
        int i = 0;
        boolean z2 = this.b;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                oq2 oq2Var = (oq2) nt7Var;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = oq2Var.b;
                    if (equals) {
                        xq2.f(new c41((FrameLayout) viewGroup, oq2Var.H0), 2, z2);
                        oq2Var.j1.D(0);
                        return;
                    }
                    xq8.u((FrameLayout) viewGroup, oq2Var.H0, tL_error, false);
                    return;
                }
                xq2.f(new c41((FrameLayout) oq2Var.b, oq2Var.H0), 1, z2);
                oq2Var.j1.D(0);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) nt7Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.a7;
                if (!profileActivity.V1()) {
                    if (c41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            c41.l(null, profileActivity, z2).j();
                        } else if (num.intValue() == 2) {
                            c41.l(uh3.s(profileActivity.e1), profileActivity, z2).j();
                        } else if (tL_error2 != null) {
                            c41.e0(tL_error2);
                        }
                    }
                    g54 g54Var = profileActivity.Y1;
                    if (g54Var != null) {
                        g54Var.i();
                        return;
                    }
                    return;
                }
                return;
            default:
                bjb bjbVar = (bjb) nt7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = bjbVar.c;
                if (obj != null && bjbVar.q2 == null && !bjbVar.X && bjbVar.I()) {
                    if (z2) {
                        if (bjbVar.L1 != null) {
                            bjbVar.t();
                            bjbVar.L1.j = true;
                            if (obj instanceof ws6) {
                                fib fibVar = bjbVar.w1;
                                fibVar.c0(fibVar.j0(((ws6) obj).I, false));
                            } else if (obj instanceof TLObject) {
                                fib fibVar2 = bjbVar.w1;
                                TLObject tLObject = (TLObject) obj;
                                fibVar2.j2 = true;
                                e38 e38Var = fibVar2.L0;
                                if ((tLObject instanceof TLRPC.Photo) && (x = ze4.x(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) != null) {
                                    f = x.w / x.h;
                                } else {
                                    f = 1.0f;
                                }
                                if (f > 1.0f) {
                                    float floor = (float) Math.floor(Math.max(fibVar2.L1, e38Var.getMeasuredWidth()) * 0.5d);
                                    staVar = new sta(floor, floor / f);
                                } else {
                                    float floor2 = (float) Math.floor(Math.max(fibVar2.M1, e38Var.getMeasuredHeight()) * 0.5d);
                                    staVar = new sta(f * floor2, floor2);
                                }
                                eg8 eg8Var = new eg8(fibVar2.getContext(), fibVar2.d0(), staVar, tLObject);
                                eg8Var.setDelegate(fibVar2);
                                e38Var.addView(eg8Var);
                                fibVar2.e0();
                                fibVar2.c0(eg8Var);
                            }
                            bjbVar.d(false);
                        } else {
                            return;
                        }
                    } else {
                        bjbVar.i0(false, true);
                        bjbVar.R0.a(bjbVar.P1);
                        lc9 lc9Var = bjbVar.P0;
                        if (bjbVar.P1 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lc9Var.o0 = -1.0f;
                        lc9Var.p0 = z;
                        lc9Var.invalidate();
                        bjbVar.d(false);
                        boolean z3 = obj instanceof ws6;
                        if (z3) {
                            ws6 ws6Var = (ws6) obj;
                            if (ws6Var.b && !ws6Var.d()) {
                                i = 1;
                            }
                            bjbVar.P1 = i;
                            lfb l = lfb.l(ws6Var);
                            l.M0 = bitmap;
                            l.J0 = bjbVar.w0;
                            l.K0 = bjbVar.x0;
                            l.z();
                            bjbVar.M1 = true;
                            if (bjbVar.B0.i()) {
                                bjbVar.H1 = null;
                                l.P = 1.0f;
                                if (bjbVar.B0.l(l)) {
                                    bjbVar.L1 = lfb.a(bjbVar.B0.getLayout(), bjbVar.B0.getContent());
                                }
                                bjbVar.m0(true);
                            } else {
                                l.A();
                                bjbVar.L1 = l;
                                if (z3) {
                                    hhb.a(i2, l);
                                }
                                bjbVar.J(1, true);
                            }
                        } else if (obj instanceof lfb) {
                            lfb lfbVar = (lfb) obj;
                            if (lfbVar.L == null && !lfbVar.v()) {
                                bjbVar.f1.c("Failed to load draft");
                                kh7.s1(i2).O1().w.b(lfbVar);
                                return;
                            }
                            lfbVar.J0 = bjbVar.w0;
                            lfbVar.K0 = bjbVar.x0;
                            bjbVar.P1 = lfbVar.K ? 1 : 0;
                            lfbVar.M0 = bitmap;
                            bjbVar.M1 = false;
                            bjbVar.B0.n(lfbVar);
                            bjbVar.L1 = lfbVar;
                            if (z3) {
                                hhb.a(i2, lfbVar);
                            }
                            bjbVar.J(1, true);
                        } else {
                            return;
                        }
                    }
                    jx4 jx4Var = bjbVar.N0;
                    if (jx4Var != null) {
                        bjbVar.m2 = jx4Var.e.d0();
                        bjbVar.n2 = bjbVar.N0.getSelectedAlbum();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
