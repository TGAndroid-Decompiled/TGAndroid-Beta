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
public final class ftb implements cxc {
    public final byte a;
    public final uub b;

    public ftb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        acc accVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        qtb qtbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        gf9 gf9Var = null;
        int i2 = 0;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                lt4 lt4Var = uubVar.s;
                float floatValue = ((Float) obj).floatValue();
                lt4Var.o = floatValue;
                lt4Var.n = lt4.f(floatValue);
                lt4Var.g();
                return;
            case 1:
                lt4 lt4Var2 = uubVar.s;
                lt4Var2.p = ((Float) obj).floatValue();
                lt4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                crb crbVar = uubVar.O1;
                if (crbVar != null) {
                    cn.A2(crbVar.g0);
                    uubVar.O1.g0 = bitmap;
                    ysb ysbVar = uubVar.u0;
                    if (ysbVar != null) {
                        ysbVar.K0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                crb crbVar2 = (crb) obj;
                uubVar.W(crbVar2, false);
                int i3 = uubVar.c;
                uob S1 = cq7.w1(i3).S1();
                jv6 jv6Var = S1.e;
                int i4 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                tob tobVar = new tob(S1, crbVar2);
                boolean z5 = crbVar2.g;
                long j = tobVar.N;
                if (z5) {
                    HashMap hashMap = (HashMap) jv6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        jv6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(crbVar2.f), tobVar);
                } else {
                    S1.c(j, tobVar, S1.b, false);
                }
                S1.c(j, tobVar, S1.c, true);
                if (j != yuc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (im3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (im3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = cq7.w1(i4).C1(j);
                        S1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        S1.Q(j);
                    }
                }
                tobVar.d();
                v28.f(i4).k(334, new Object[0]);
                if (crbVar2.c && !crbVar2.g) {
                    cq7.w1(i3).S1().w.b(crbVar2);
                }
                if (crbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(crbVar2.a).cancelRequest(crbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                gf9 gf9Var2 = (gf9) obj;
                if (uubVar.G0 != null) {
                    hba hbaVar = uubVar.H0;
                    if (gf9Var2 == null) {
                        str = null;
                    } else {
                        str = gf9Var2.a;
                    }
                    hbaVar.setLink(str);
                    iub iubVar = uubVar.E0;
                    if (iubVar != null) {
                        hf9 hf9Var = iubVar.c;
                        if (uubVar.H0.H) {
                            gf9Var = (gf9) uubVar.G0.e;
                        }
                        hf9Var.b(gf9Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                crb crbVar3 = uubVar.O1;
                if (crbVar3 != null) {
                    crbVar3.I0 = num.intValue();
                    cq7.g1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                ab3 ab3Var = uubVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                m41 m41Var = new n41(uubVar.b, new f10((byte) 14)).a;
                WindowManager.LayoutParams layout = m41Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = uubVar.r.getWidth();
                    layout.y = (int) (uubVar.r.getY() + cn.M(56.0f));
                    n41 n41Var = m41Var.a;
                    n41Var.getWindow().setAttributes(n41Var.b);
                }
                m41Var.setTouchable(true);
                new b61(m41Var, ab3Var).G(2131624021, 3, cn.R2(uo6.G(intValue, "StoryPeriodPremium", new Object[0]), d7c.Rc, 0, new otb(uubVar, (byte) 2), ab3Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (accVar = uubVar.d1) != null && accVar.T) {
                    accVar.T = false;
                    if (accVar.I && accVar.h == null) {
                        accVar.K = true;
                        sbc sbcVar = accVar.a;
                        if (sbcVar != null) {
                            sbcVar.a0(true);
                        }
                    }
                }
                uubVar.b1.x(2, bool.booleanValue());
                uubVar.c1.clearAnimation();
                ViewPropertyAnimator animate = uubVar.c1.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                k09.t(animate, f, 120L);
                u51 u51Var = u51.x;
                if (u51Var != null && u51Var.a == 2) {
                    u51Var.l();
                    return;
                }
                return;
            case 8:
                uubVar.j();
                uubVar.k();
                uubVar.g((Runnable) obj);
                return;
            case 9:
                pp2 pp2Var = (pp2) obj;
                iub iubVar2 = uubVar.E0;
                uubVar.D0 = pp2Var;
                iubVar2.o(pp2Var);
                uubVar.M0.setSelected(pp2Var);
                ztb ztbVar = uubVar.F0;
                if (ztbVar != null) {
                    ztbVar.recordHevc = !uubVar.E0.i();
                }
                uubVar.K0.setDrawable(new qp2(pp2Var, false));
                uubVar.c0(uubVar.L0, uubVar.M0.e, true);
                nm9 nm9Var = uubVar.S0;
                if (uubVar.E0.i()) {
                    f2 = uubVar.E0.getFilledProgress();
                }
                nm9Var.e(true, f2);
                n35 n35Var = uubVar.Q0;
                if (n35Var != null) {
                    n35Var.setMultipleOnClick(uubVar.E0.i());
                    uubVar.Q0.setMaxCount(Math.min(10, pp2.b() - uubVar.E0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                uubVar.S = true;
                uubVar.p(true);
                cn.h3(new hq0((cxc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!uubVar.T1 && !uubVar.U1) {
                    int intValue2 = num2.intValue();
                    uubVar.S1 = intValue2;
                    tja tjaVar = uubVar.s0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tjaVar.a(z2, true);
                    if (uubVar.S1 == 1 && !uubVar.M0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    uubVar.i0(z3, true);
                    uubVar.U0.a(num2.intValue());
                    nm9 nm9Var2 = uubVar.S0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nm9Var2.r0 = -1.0f;
                    nm9Var2.s0 = z4;
                    nm9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        ztb ztbVar2 = uubVar.F0;
                        if (ztbVar2 != null && ztbVar2.isDual()) {
                            uubVar.F0.toggleDual();
                        }
                        ss5 ss5Var = uubVar.p1;
                        if (ss5Var != null) {
                            ss5Var.f(true);
                        }
                        ss5 ss5Var2 = uubVar.q1;
                        if (ss5Var2 != null) {
                            ss5Var2.f(true);
                        }
                        ss5 ss5Var3 = uubVar.a1;
                        if (ss5Var3 != null) {
                            ss5Var3.f(true);
                        }
                        uubVar.E0.o(null);
                        uubVar.E0.b();
                        uubVar.M0.setSelected((pp2) null);
                        ztb ztbVar3 = uubVar.F0;
                        if (ztbVar3 != null) {
                            ztbVar3.recordHevc = !uubVar.E0.i();
                        }
                    }
                    uubVar.M0.a(false, true);
                    uubVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                nm9 nm9Var3 = uubVar.S0;
                nm9Var3.r0 = f3.floatValue();
                nm9Var3.invalidate();
                nm9 nm9Var4 = uubVar.S0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                nm9Var4.setVisibility(i);
                uubVar.S0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                d81 d81Var = uubVar.T0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                d81Var.setVisibility(i7);
                uubVar.T0.setAlpha(cn.B1(f3.floatValue(), 0.0f, -1.0f));
                uubVar.T0.setScaleX(cn.V1(0.8f, 1.0f, cn.B1(f3.floatValue(), 0.0f, -1.0f)));
                uubVar.T0.setScaleY(cn.V1(0.8f, 1.0f, cn.B1(f3.floatValue(), 0.0f, -1.0f)));
                uubVar.T0.setTranslationY(cn.Y1(cn.B1(f3.floatValue(), 0.0f, -1.0f), cn.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    uubVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (uubVar.O1 != null) {
                    kub kubVar = uubVar.g1;
                    if (!kubVar.R1) {
                        kubVar.clearFocus();
                        if (num3.intValue() == 5) {
                            uubVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            uubVar.l0(0, false, true);
                            ytb ytbVar = uubVar.z1;
                            if (ytbVar != null) {
                                ytbVar.q0 = false;
                                ytbVar.L0(0);
                                ytbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            uubVar.l0(0, false, true);
                            ytb ytbVar2 = uubVar.z1;
                            if (ytbVar2 != null) {
                                ytbVar2.L0(2);
                                ytbVar2.V1 = true;
                                ytbVar2.f0(true);
                                uubVar.z1.q0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            uubVar.t();
                            uubVar.G();
                            ytb ytbVar3 = uubVar.z1;
                            if (ytbVar3 != null) {
                                ytbVar3.L0(1);
                                ytbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            uubVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            uubVar.l0(3, false, true);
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
                FrameLayout frameLayout = uubVar.c1;
                if (frameLayout != null) {
                    if (uubVar.k0 == 2) {
                        M = cn.M(68.0f);
                    } else {
                        M = cn.M(64.0f) + (-(cn.M(12.0f) + uubVar.g1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                qtb qtbVar2 = uubVar.h1;
                if (qtbVar2 != null) {
                    int i8 = -(cn.M(24.0f) + uubVar.g1.getEditTextHeight());
                    acc accVar2 = uubVar.d1;
                    if (accVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = accVar2.getContentHeight() - cn.M(5.0f);
                    }
                    qtbVar2.setTranslationY(i8 - contentHeight);
                }
                u51 u51Var2 = u51.x;
                if (u51Var2 != null && u51Var2.a == 2) {
                    u51Var2.l();
                }
                if (uubVar.g1.s0 && (qtbVar = uubVar.h1) != null) {
                    qtbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                wsb wsbVar = (wsb) obj;
                crb crbVar4 = uubVar.O1;
                if (crbVar4 != null) {
                    crbVar4.E0 = wsbVar;
                }
                ArrayList arrayList3 = uubVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((crb) obj2).E0 = wsbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                crb crbVar5 = uubVar.O1;
                if (crbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    crbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = uubVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((crb) obj3).v0 = uubVar.O1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                crb crbVar6 = uubVar.O1;
                if (crbVar6 != null) {
                    crbVar6.w0 = hashSet;
                    ArrayList arrayList5 = uubVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((crb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                crb crbVar7 = uubVar.O1;
                if (crbVar7 != null) {
                    Bitmap bitmap3 = crbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    uubVar.O1.g0 = bitmap2;
                    ysb ysbVar2 = uubVar.u0;
                    if (ysbVar2 != null) {
                        ysbVar2.K0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                uubVar.C0 = (wsb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                tja tjaVar2 = uubVar.s0;
                uubVar.B0 = inputPeer2;
                tjaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                tja tjaVar3 = uubVar.s0;
                uubVar.B0 = inputPeer3;
                tjaVar3.set(inputPeer3);
                return;
        }
    }
}
