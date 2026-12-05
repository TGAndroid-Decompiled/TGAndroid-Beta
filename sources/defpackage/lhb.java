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
public final class lhb implements fkc {
    public final byte a;
    public final bjb b;

    public lhb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        xzb xzbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        xhb xhbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        g59 g59Var = null;
        int i2 = 0;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                tn4 tn4Var = bjbVar.s;
                float floatValue = ((Float) obj).floatValue();
                tn4Var.o = floatValue;
                tn4Var.n = tn4.f(floatValue);
                tn4Var.g();
                return;
            case 1:
                tn4 tn4Var2 = bjbVar.s;
                tn4Var2.p = ((Float) obj).floatValue();
                tn4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                lfb lfbVar = bjbVar.L1;
                if (lfbVar != null) {
                    pl.y2(lfbVar.g0);
                    bjbVar.L1.g0 = bitmap;
                    fhb fhbVar = bjbVar.r0;
                    if (fhbVar != null) {
                        fhbVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                lfb lfbVar2 = (lfb) obj;
                bjbVar.W(lfbVar2, false);
                int i3 = bjbVar.c;
                mdb O1 = kh7.s1(i3).O1();
                lm6 lm6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                ldb ldbVar = new ldb(O1, lfbVar2);
                boolean z5 = lfbVar2.g;
                long j = ldbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) lm6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        lm6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(lfbVar2.f), ldbVar);
                } else {
                    O1.c(j, ldbVar, O1.b, false);
                }
                O1.c(j, ldbVar, O1.c, true);
                if (j != nic.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (uh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (uh3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = kh7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                ldbVar.d();
                rt7.f(i4).k(330, new Object[0]);
                if (lfbVar2.c && !lfbVar2.g) {
                    kh7.s1(i3).O1().w.b(lfbVar2);
                }
                if (lfbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(lfbVar2.a).cancelRequest(lfbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                g59 g59Var2 = (g59) obj;
                if (bjbVar.D0 != null) {
                    u0a u0aVar = bjbVar.E0;
                    if (g59Var2 == null) {
                        str = null;
                    } else {
                        str = g59Var2.a;
                    }
                    u0aVar.setLink(str);
                    pib pibVar = bjbVar.B0;
                    if (pibVar != null) {
                        h59 h59Var = pibVar.c;
                        if (bjbVar.E0.E) {
                            g59Var = (g59) bjbVar.D0.e;
                        }
                        h59Var.b(g59Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                lfb lfbVar3 = bjbVar.L1;
                if (lfbVar3 != null) {
                    lfbVar3.I0 = num.intValue();
                    kh7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                w73 w73Var = bjbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                m21 m21Var = new n21(bjbVar.b, new oz((byte) 15)).a;
                WindowManager.LayoutParams layout = m21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = bjbVar.r.getWidth();
                    layout.y = (int) (bjbVar.r.getY() + pl.M(56.0f));
                    n21 n21Var = m21Var.a;
                    n21Var.getWindow().setAttributes(n21Var.b);
                }
                m21Var.setTouchable(true);
                new c41(m21Var, w73Var).G(2131624021, 3, pl.P2(ag6.G(intValue, "StoryPeriodPremium", new Object[0]), lvb.Xc, 0, new vhb(bjbVar, (byte) 1), w73Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (xzbVar = bjbVar.a1) != null && xzbVar.Q) {
                    xzbVar.Q = false;
                    if (xzbVar.F && xzbVar.h == null) {
                        xzbVar.H = true;
                        rzb rzbVar = xzbVar.a;
                        if (rzbVar != null) {
                            rzbVar.f1(true);
                        }
                    }
                }
                bjbVar.Y0.x(2, bool.booleanValue());
                bjbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = bjbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                xq8.s(animate, f, 120L);
                u31 u31Var = u31.x;
                if (u31Var != null && u31Var.a == 2) {
                    u31Var.l();
                    return;
                }
                return;
            case 8:
                bjbVar.j();
                bjbVar.k();
                bjbVar.g((Runnable) obj);
                return;
            case 9:
                rm2 rm2Var = (rm2) obj;
                pib pibVar2 = bjbVar.B0;
                bjbVar.A0 = rm2Var;
                pibVar2.o(rm2Var);
                bjbVar.J0.setSelected(rm2Var);
                gib gibVar = bjbVar.C0;
                if (gibVar != null) {
                    gibVar.recordHevc = !bjbVar.B0.i();
                }
                bjbVar.H0.setDrawable(new sm2(rm2Var, false));
                bjbVar.c0(bjbVar.I0, bjbVar.J0.e, true);
                lc9 lc9Var = bjbVar.P0;
                if (bjbVar.B0.i()) {
                    f2 = bjbVar.B0.getFilledProgress();
                }
                lc9Var.e(true, f2);
                jx4 jx4Var = bjbVar.N0;
                if (jx4Var != null) {
                    jx4Var.setMultipleOnClick(bjbVar.B0.i());
                    bjbVar.N0.setMaxCount(Math.min(10, rm2.b() - bjbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                bjbVar.P = true;
                bjbVar.p(true);
                pl.f3(new ho0((fkc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!bjbVar.Q1 && !bjbVar.R1) {
                    int intValue2 = num2.intValue();
                    bjbVar.P1 = intValue2;
                    a9a a9aVar = bjbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a9aVar.a(z2, true);
                    if (bjbVar.P1 == 1 && !bjbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    bjbVar.i0(z3, true);
                    bjbVar.R0.a(num2.intValue());
                    lc9 lc9Var2 = bjbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lc9Var2.o0 = -1.0f;
                    lc9Var2.p0 = z4;
                    lc9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        gib gibVar2 = bjbVar.C0;
                        if (gibVar2 != null && gibVar2.isDual()) {
                            bjbVar.C0.toggleDual();
                        }
                        ok5 ok5Var = bjbVar.m1;
                        if (ok5Var != null) {
                            ok5Var.f(true);
                        }
                        ok5 ok5Var2 = bjbVar.n1;
                        if (ok5Var2 != null) {
                            ok5Var2.f(true);
                        }
                        ok5 ok5Var3 = bjbVar.X0;
                        if (ok5Var3 != null) {
                            ok5Var3.f(true);
                        }
                        bjbVar.B0.o(null);
                        bjbVar.B0.b();
                        bjbVar.J0.setSelected((rm2) null);
                        gib gibVar3 = bjbVar.C0;
                        if (gibVar3 != null) {
                            gibVar3.recordHevc = !bjbVar.B0.i();
                        }
                    }
                    bjbVar.J0.a(false, true);
                    bjbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                lc9 lc9Var3 = bjbVar.P0;
                lc9Var3.o0 = f3.floatValue();
                lc9Var3.invalidate();
                lc9 lc9Var4 = bjbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                lc9Var4.setVisibility(i);
                bjbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                b61 b61Var = bjbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                b61Var.setVisibility(i7);
                bjbVar.Q0.setAlpha(pl.z1(f3.floatValue(), 0.0f, -1.0f));
                bjbVar.Q0.setScaleX(pl.T1(0.8f, 1.0f, pl.z1(f3.floatValue(), 0.0f, -1.0f)));
                bjbVar.Q0.setScaleY(pl.T1(0.8f, 1.0f, pl.z1(f3.floatValue(), 0.0f, -1.0f)));
                bjbVar.Q0.setTranslationY(pl.W1(pl.z1(f3.floatValue(), 0.0f, -1.0f), pl.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    bjbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (bjbVar.L1 != null) {
                    rib ribVar = bjbVar.d1;
                    if (!ribVar.O1) {
                        ribVar.clearFocus();
                        if (num3.intValue() == 5) {
                            bjbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            bjbVar.l0(0, false, true);
                            fib fibVar = bjbVar.w1;
                            if (fibVar != null) {
                                fibVar.G0 = false;
                                fibVar.S0(0);
                                fibVar.E0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            bjbVar.l0(0, false, true);
                            fib fibVar2 = bjbVar.w1;
                            if (fibVar2 != null) {
                                fibVar2.S0(2);
                                fibVar2.j2 = true;
                                fibVar2.n0(true);
                                bjbVar.w1.G0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            bjbVar.t();
                            bjbVar.G();
                            fib fibVar3 = bjbVar.w1;
                            if (fibVar3 != null) {
                                fibVar3.S0(1);
                                fibVar3.B0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            bjbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            bjbVar.l0(3, false, true);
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
                FrameLayout frameLayout = bjbVar.Z0;
                if (frameLayout != null) {
                    if (bjbVar.h0 == 2) {
                        M = pl.M(68.0f);
                    } else {
                        M = pl.M(64.0f) + (-(pl.M(12.0f) + bjbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                xhb xhbVar2 = bjbVar.e1;
                if (xhbVar2 != null) {
                    int i8 = -(pl.M(24.0f) + bjbVar.d1.getEditTextHeight());
                    xzb xzbVar2 = bjbVar.a1;
                    if (xzbVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = xzbVar2.getContentHeight() - pl.M(5.0f);
                    }
                    xhbVar2.setTranslationY(i8 - contentHeight);
                }
                u31 u31Var2 = u31.x;
                if (u31Var2 != null && u31Var2.a == 2) {
                    u31Var2.l();
                }
                if (bjbVar.d1.p0 && (xhbVar = bjbVar.e1) != null) {
                    xhbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                dhb dhbVar = (dhb) obj;
                lfb lfbVar4 = bjbVar.L1;
                if (lfbVar4 != null) {
                    lfbVar4.E0 = dhbVar;
                }
                ArrayList arrayList3 = bjbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((lfb) obj2).E0 = dhbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                lfb lfbVar5 = bjbVar.L1;
                if (lfbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    lfbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = bjbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((lfb) obj3).v0 = bjbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                lfb lfbVar6 = bjbVar.L1;
                if (lfbVar6 != null) {
                    lfbVar6.w0 = hashSet;
                    ArrayList arrayList5 = bjbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((lfb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                lfb lfbVar7 = bjbVar.L1;
                if (lfbVar7 != null) {
                    Bitmap bitmap3 = lfbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    bjbVar.L1.g0 = bitmap2;
                    fhb fhbVar2 = bjbVar.r0;
                    if (fhbVar2 != null) {
                        fhbVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                bjbVar.z0 = (dhb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                a9a a9aVar2 = bjbVar.p0;
                bjbVar.y0 = inputPeer2;
                a9aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                a9a a9aVar3 = bjbVar.p0;
                bjbVar.y0 = inputPeer3;
                a9aVar3.set(inputPeer3);
                return;
        }
    }
}
