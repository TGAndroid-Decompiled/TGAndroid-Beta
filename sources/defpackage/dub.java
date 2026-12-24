package defpackage;

import android.graphics.Bitmap;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class dub implements kyc {
    public final byte a;
    public final svb b;

    public dub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        kdc kdcVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        oub oubVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        gg9 gg9Var = null;
        int i2 = 0;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                nt4 nt4Var = svbVar.s;
                float floatValue = ((Float) obj).floatValue();
                nt4Var.o = floatValue;
                nt4Var.n = nt4.f(floatValue);
                nt4Var.g();
                return;
            case 1:
                nt4 nt4Var2 = svbVar.s;
                nt4Var2.p = ((Float) obj).floatValue();
                nt4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                bsb bsbVar = svbVar.O1;
                if (bsbVar != null) {
                    cn.A2(bsbVar.g0);
                    svbVar.O1.g0 = bitmap;
                    wtb wtbVar = svbVar.u0;
                    if (wtbVar != null) {
                        wtbVar.K0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                bsb bsbVar2 = (bsb) obj;
                svbVar.W(bsbVar2, false);
                int i3 = svbVar.c;
                upb R1 = pq7.v1(i3).R1();
                mv6 mv6Var = R1.e;
                int i4 = R1.a;
                ArrayList arrayList = R1.h;
                ArrayList arrayList2 = R1.g;
                tpb tpbVar = new tpb(R1, bsbVar2);
                boolean z5 = bsbVar2.g;
                long j = tpbVar.N;
                if (z5) {
                    HashMap hashMap = (HashMap) mv6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        mv6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(bsbVar2.f), tpbVar);
                } else {
                    R1.c(j, tpbVar, R1.b, false);
                }
                R1.c(j, tpbVar, R1.c, true);
                if (j != hwc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (km3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
                                arrayList2.add(0, (TL_stories.PeerStories) arrayList2.remove(i5));
                                z = true;
                            } else {
                                i5++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    if (!z) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList.size()) {
                                if (km3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
                                    arrayList.add(0, (TL_stories.PeerStories) arrayList.remove(i6));
                                    z = true;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                        tL_peerStories.peer = pq7.v1(i4).B1(j);
                        R1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        R1.Q(j);
                    }
                }
                tpbVar.d();
                j38.f(i4).k(334, new Object[0]);
                if (bsbVar2.c && !bsbVar2.g) {
                    pq7.v1(i3).R1().w.b(bsbVar2);
                }
                if (bsbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(bsbVar2.a).cancelRequest(bsbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                gg9 gg9Var2 = (gg9) obj;
                if (svbVar.G0 != null) {
                    hca hcaVar = svbVar.H0;
                    if (gg9Var2 == null) {
                        str = null;
                    } else {
                        str = gg9Var2.a;
                    }
                    hcaVar.setLink(str);
                    hvb hvbVar = svbVar.E0;
                    if (hvbVar != null) {
                        hg9 hg9Var = hvbVar.c;
                        if (svbVar.H0.H) {
                            gg9Var = (gg9) svbVar.G0.e;
                        }
                        hg9Var.b(gg9Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                bsb bsbVar3 = svbVar.O1;
                if (bsbVar3 != null) {
                    bsbVar3.I0 = num.intValue();
                    pq7.f1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                cb3 cb3Var = svbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                o41 o41Var = new p41(svbVar.b, new f10((byte) 14)).a;
                WindowManager.LayoutParams layout = o41Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = svbVar.r.getWidth();
                    layout.y = (int) (svbVar.r.getY() + cn.M(56.0f));
                    p41 p41Var = o41Var.a;
                    p41Var.getWindow().setAttributes(p41Var.b);
                }
                o41Var.setTouchable(true);
                new d61(o41Var, cb3Var).G(2131624021, 3, cn.R2(xo6.G(intValue, "StoryPeriodPremium", new Object[0]), l8c.Rc, 0, new mub(svbVar, (byte) 2), cb3Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (kdcVar = svbVar.d1) != null && kdcVar.T) {
                    kdcVar.T = false;
                    if (kdcVar.I && kdcVar.h == null) {
                        kdcVar.K = true;
                        ddc ddcVar = kdcVar.a;
                        if (ddcVar != null) {
                            ddcVar.a0(true);
                        }
                    }
                }
                svbVar.b1.x(2, bool.booleanValue());
                svbVar.c1.clearAnimation();
                ViewPropertyAnimator animate = svbVar.c1.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                j19.t(animate, f, 120L);
                w51 w51Var = w51.x;
                if (w51Var != null && w51Var.a == 2) {
                    w51Var.l();
                    return;
                }
                return;
            case 8:
                svbVar.j();
                svbVar.k();
                svbVar.g((Runnable) obj);
                return;
            case 9:
                rp2 rp2Var = (rp2) obj;
                hvb hvbVar2 = svbVar.E0;
                svbVar.D0 = rp2Var;
                hvbVar2.o(rp2Var);
                svbVar.M0.setSelected(rp2Var);
                yub yubVar = svbVar.F0;
                if (yubVar != null) {
                    yubVar.recordHevc = !svbVar.E0.i();
                }
                svbVar.K0.setDrawable(new sp2(rp2Var, false));
                svbVar.c0(svbVar.L0, svbVar.M0.e, true);
                nn9 nn9Var = svbVar.S0;
                if (svbVar.E0.i()) {
                    f2 = svbVar.E0.getFilledProgress();
                }
                nn9Var.e(true, f2);
                p35 p35Var = svbVar.Q0;
                if (p35Var != null) {
                    p35Var.setMultipleOnClick(svbVar.E0.i());
                    svbVar.Q0.setMaxCount(Math.min(10, rp2.b() - svbVar.E0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                svbVar.S = true;
                svbVar.p(true);
                cn.h3(new iq0((kyc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!svbVar.T1 && !svbVar.U1) {
                    int intValue2 = num2.intValue();
                    svbVar.S1 = intValue2;
                    uka ukaVar = svbVar.s0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ukaVar.a(z2, true);
                    if (svbVar.S1 == 1 && !svbVar.M0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    svbVar.i0(z3, true);
                    svbVar.U0.a(num2.intValue());
                    nn9 nn9Var2 = svbVar.S0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nn9Var2.r0 = -1.0f;
                    nn9Var2.s0 = z4;
                    nn9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        yub yubVar2 = svbVar.F0;
                        if (yubVar2 != null && yubVar2.isDual()) {
                            svbVar.F0.toggleDual();
                        }
                        ws5 ws5Var = svbVar.p1;
                        if (ws5Var != null) {
                            ws5Var.f(true);
                        }
                        ws5 ws5Var2 = svbVar.q1;
                        if (ws5Var2 != null) {
                            ws5Var2.f(true);
                        }
                        ws5 ws5Var3 = svbVar.a1;
                        if (ws5Var3 != null) {
                            ws5Var3.f(true);
                        }
                        svbVar.E0.o(null);
                        svbVar.E0.b();
                        svbVar.M0.setSelected((rp2) null);
                        yub yubVar3 = svbVar.F0;
                        if (yubVar3 != null) {
                            yubVar3.recordHevc = !svbVar.E0.i();
                        }
                    }
                    svbVar.M0.a(false, true);
                    svbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                nn9 nn9Var3 = svbVar.S0;
                nn9Var3.r0 = f3.floatValue();
                nn9Var3.invalidate();
                nn9 nn9Var4 = svbVar.S0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                nn9Var4.setVisibility(i);
                svbVar.S0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                f81 f81Var = svbVar.T0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                f81Var.setVisibility(i7);
                svbVar.T0.setAlpha(cn.B1(f3.floatValue(), 0.0f, -1.0f));
                svbVar.T0.setScaleX(cn.V1(0.8f, 1.0f, cn.B1(f3.floatValue(), 0.0f, -1.0f)));
                svbVar.T0.setScaleY(cn.V1(0.8f, 1.0f, cn.B1(f3.floatValue(), 0.0f, -1.0f)));
                svbVar.T0.setTranslationY(cn.Y1(cn.B1(f3.floatValue(), 0.0f, -1.0f), cn.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    svbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (svbVar.O1 != null) {
                    jvb jvbVar = svbVar.g1;
                    if (!jvbVar.R1) {
                        jvbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            svbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            svbVar.l0(0, false, true);
                            xub xubVar = svbVar.z1;
                            if (xubVar != null) {
                                xubVar.q0 = false;
                                xubVar.L0(0);
                                xubVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            svbVar.l0(0, false, true);
                            xub xubVar2 = svbVar.z1;
                            if (xubVar2 != null) {
                                xubVar2.L0(2);
                                xubVar2.V1 = true;
                                xubVar2.f0(true);
                                svbVar.z1.q0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            svbVar.t();
                            svbVar.G();
                            xub xubVar3 = svbVar.z1;
                            if (xubVar3 != null) {
                                xubVar3.L0(1);
                                xubVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            svbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            svbVar.l0(3, false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                Integer num4 = (Integer) obj;
                FrameLayout frameLayout = svbVar.c1;
                if (frameLayout != null) {
                    if (svbVar.k0 == 2) {
                        M = cn.M(68.0f);
                    } else {
                        M = cn.M(64.0f) + (-(cn.M(12.0f) + svbVar.g1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                oub oubVar2 = svbVar.h1;
                if (oubVar2 != null) {
                    int i8 = -(cn.M(24.0f) + svbVar.g1.getEditTextHeight());
                    kdc kdcVar2 = svbVar.d1;
                    if (kdcVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = kdcVar2.getContentHeight() - cn.M(5.0f);
                    }
                    oubVar2.setTranslationY(i8 - contentHeight);
                }
                w51 w51Var2 = w51.x;
                if (w51Var2 != null && w51Var2.a == 2) {
                    w51Var2.l();
                }
                if (svbVar.g1.s0 && (oubVar = svbVar.h1) != null) {
                    oubVar.d(false, true);
                    return;
                }
                return;
            case 15:
                utb utbVar = (utb) obj;
                bsb bsbVar4 = svbVar.O1;
                if (bsbVar4 != null) {
                    bsbVar4.E0 = utbVar;
                }
                ArrayList arrayList3 = svbVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((bsb) obj2).E0 = utbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                bsb bsbVar5 = svbVar.O1;
                if (bsbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    bsbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = svbVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((bsb) obj3).v0 = svbVar.O1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                bsb bsbVar6 = svbVar.O1;
                if (bsbVar6 != null) {
                    bsbVar6.w0 = hashSet;
                    ArrayList arrayList5 = svbVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((bsb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                bsb bsbVar7 = svbVar.O1;
                if (bsbVar7 != null) {
                    Bitmap bitmap3 = bsbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    svbVar.O1.g0 = bitmap2;
                    wtb wtbVar2 = svbVar.u0;
                    if (wtbVar2 != null) {
                        wtbVar2.K0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                svbVar.C0 = (utb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                uka ukaVar2 = svbVar.s0;
                svbVar.B0 = inputPeer2;
                ukaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                uka ukaVar3 = svbVar.s0;
                svbVar.B0 = inputPeer3;
                ukaVar3.set(inputPeer3);
                return;
        }
    }
}
