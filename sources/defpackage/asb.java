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
public final class asb implements yvc {
    public final byte a;
    public final qtb b;

    public asb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        fbc fbcVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        nsb nsbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        ne9 ne9Var = null;
        int i2 = 0;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                hs4 hs4Var = qtbVar.s;
                float floatValue = ((Float) obj).floatValue();
                hs4Var.o = floatValue;
                hs4Var.n = hs4.f(floatValue);
                hs4Var.g();
                return;
            case 1:
                hs4 hs4Var2 = qtbVar.s;
                hs4Var2.p = ((Float) obj).floatValue();
                hs4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                aqb aqbVar = qtbVar.O1;
                if (aqbVar != null) {
                    cm.z2(aqbVar.g0);
                    qtbVar.O1.g0 = bitmap;
                    urb urbVar = qtbVar.u0;
                    if (urbVar != null) {
                        urbVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                aqb aqbVar2 = (aqb) obj;
                qtbVar.W(aqbVar2, false);
                int i3 = qtbVar.c;
                vnb O1 = ep7.s1(i3).O1();
                cu6 cu6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                unb unbVar = new unb(O1, aqbVar2);
                boolean z5 = aqbVar2.g;
                long j = unbVar.N;
                if (z5) {
                    HashMap hashMap = (HashMap) cu6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        cu6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(aqbVar2.f), unbVar);
                } else {
                    O1.c(j, unbVar, O1.b, false);
                }
                O1.c(j, unbVar, O1.c, true);
                if (j != ztc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (gl3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (gl3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = ep7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                unbVar.d();
                v18.f(i4).k(330, new Object[0]);
                if (aqbVar2.c && !aqbVar2.g) {
                    ep7.s1(i3).O1().w.b(aqbVar2);
                }
                if (aqbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(aqbVar2.a).cancelRequest(aqbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                ne9 ne9Var2 = (ne9) obj;
                if (qtbVar.G0 != null) {
                    taa taaVar = qtbVar.H0;
                    if (ne9Var2 == null) {
                        str = null;
                    } else {
                        str = ne9Var2.a;
                    }
                    taaVar.setLink(str);
                    ftb ftbVar = qtbVar.E0;
                    if (ftbVar != null) {
                        oe9 oe9Var = ftbVar.c;
                        if (qtbVar.H0.H) {
                            ne9Var = (ne9) qtbVar.G0.d;
                        }
                        oe9Var.b(ne9Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                aqb aqbVar3 = qtbVar.O1;
                if (aqbVar3 != null) {
                    aqbVar3.I0 = num.intValue();
                    ep7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                y93 y93Var = qtbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                o31 o31Var = new p31(qtbVar.b, new f00((byte) 15)).a;
                WindowManager.LayoutParams layout = o31Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = qtbVar.r.getWidth();
                    layout.y = (int) (qtbVar.r.getY() + cm.M(56.0f));
                    p31 p31Var = o31Var.a;
                    p31Var.getWindow().setAttributes(p31Var.b);
                }
                o31Var.setTouchable(true);
                new d51(o31Var, y93Var).G(2131624021, 3, cm.Q2(on6.G(intValue, "StoryPeriodPremium", new Object[0]), j6c.Rc, 0, new lsb(qtbVar, (byte) 1), y93Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (fbcVar = qtbVar.d1) != null && fbcVar.T) {
                    fbcVar.T = false;
                    if (fbcVar.I && fbcVar.h == null) {
                        fbcVar.K = true;
                        zac zacVar = fbcVar.a;
                        if (zacVar != null) {
                            zacVar.e0(true);
                        }
                    }
                }
                qtbVar.b1.x(2, bool.booleanValue());
                qtbVar.c1.clearAnimation();
                ViewPropertyAnimator animate = qtbVar.c1.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                wz8.t(animate, f, 120L);
                w41 w41Var = w41.x;
                if (w41Var != null && w41Var.a == 2) {
                    w41Var.l();
                    return;
                }
                return;
            case 8:
                qtbVar.j();
                qtbVar.k();
                qtbVar.g((Runnable) obj);
                return;
            case 9:
                po2 po2Var = (po2) obj;
                ftb ftbVar2 = qtbVar.E0;
                qtbVar.D0 = po2Var;
                ftbVar2.o(po2Var);
                qtbVar.M0.setSelected(po2Var);
                wsb wsbVar = qtbVar.F0;
                if (wsbVar != null) {
                    wsbVar.recordHevc = !qtbVar.E0.i();
                }
                qtbVar.K0.setDrawable(new qo2(po2Var, false));
                qtbVar.c0(qtbVar.L0, qtbVar.M0.e, true);
                tl9 tl9Var = qtbVar.S0;
                if (qtbVar.E0.i()) {
                    f2 = qtbVar.E0.getFilledProgress();
                }
                tl9Var.e(true, f2);
                l25 l25Var = qtbVar.Q0;
                if (l25Var != null) {
                    l25Var.setMultipleOnClick(qtbVar.E0.i());
                    qtbVar.Q0.setMaxCount(Math.min(10, po2.b() - qtbVar.E0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                qtbVar.S = true;
                qtbVar.p(true);
                cm.g3(new ip0((yvc) obj, (byte) 13), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!qtbVar.T1 && !qtbVar.U1) {
                    int intValue2 = num2.intValue();
                    qtbVar.S1 = intValue2;
                    cja cjaVar = qtbVar.s0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cjaVar.a(z2, true);
                    if (qtbVar.S1 == 1 && !qtbVar.M0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    qtbVar.i0(z3, true);
                    qtbVar.U0.a(num2.intValue());
                    tl9 tl9Var2 = qtbVar.S0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tl9Var2.r0 = -1.0f;
                    tl9Var2.s0 = z4;
                    tl9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        wsb wsbVar2 = qtbVar.F0;
                        if (wsbVar2 != null && wsbVar2.isDual()) {
                            qtbVar.F0.toggleDual();
                        }
                        pr5 pr5Var = qtbVar.p1;
                        if (pr5Var != null) {
                            pr5Var.f(true);
                        }
                        pr5 pr5Var2 = qtbVar.q1;
                        if (pr5Var2 != null) {
                            pr5Var2.f(true);
                        }
                        pr5 pr5Var3 = qtbVar.a1;
                        if (pr5Var3 != null) {
                            pr5Var3.f(true);
                        }
                        qtbVar.E0.o(null);
                        qtbVar.E0.b();
                        qtbVar.M0.setSelected((po2) null);
                        wsb wsbVar3 = qtbVar.F0;
                        if (wsbVar3 != null) {
                            wsbVar3.recordHevc = !qtbVar.E0.i();
                        }
                    }
                    qtbVar.M0.a(false, true);
                    qtbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                tl9 tl9Var3 = qtbVar.S0;
                tl9Var3.r0 = f3.floatValue();
                tl9Var3.invalidate();
                tl9 tl9Var4 = qtbVar.S0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                tl9Var4.setVisibility(i);
                qtbVar.S0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                f71 f71Var = qtbVar.T0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                f71Var.setVisibility(i7);
                qtbVar.T0.setAlpha(cm.A1(f3.floatValue(), 0.0f, -1.0f));
                qtbVar.T0.setScaleX(cm.U1(0.8f, 1.0f, cm.A1(f3.floatValue(), 0.0f, -1.0f)));
                qtbVar.T0.setScaleY(cm.U1(0.8f, 1.0f, cm.A1(f3.floatValue(), 0.0f, -1.0f)));
                qtbVar.T0.setTranslationY(cm.X1(cm.A1(f3.floatValue(), 0.0f, -1.0f), cm.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    qtbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (qtbVar.O1 != null) {
                    htb htbVar = qtbVar.g1;
                    if (!htbVar.R1) {
                        htbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            qtbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            qtbVar.l0(0, false, true);
                            vsb vsbVar = qtbVar.z1;
                            if (vsbVar != null) {
                                vsbVar.q0 = false;
                                vsbVar.L0(0);
                                vsbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            qtbVar.l0(0, false, true);
                            vsb vsbVar2 = qtbVar.z1;
                            if (vsbVar2 != null) {
                                vsbVar2.L0(2);
                                vsbVar2.T1 = true;
                                vsbVar2.f0(true);
                                qtbVar.z1.q0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            qtbVar.t();
                            qtbVar.G();
                            vsb vsbVar3 = qtbVar.z1;
                            if (vsbVar3 != null) {
                                vsbVar3.L0(1);
                                vsbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            qtbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            qtbVar.l0(3, false, true);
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
                FrameLayout frameLayout = qtbVar.c1;
                if (frameLayout != null) {
                    if (qtbVar.k0 == 2) {
                        M = cm.M(68.0f);
                    } else {
                        M = cm.M(64.0f) + (-(cm.M(12.0f) + qtbVar.g1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                nsb nsbVar2 = qtbVar.h1;
                if (nsbVar2 != null) {
                    int i8 = -(cm.M(24.0f) + qtbVar.g1.getEditTextHeight());
                    fbc fbcVar2 = qtbVar.d1;
                    if (fbcVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = fbcVar2.getContentHeight() - cm.M(5.0f);
                    }
                    nsbVar2.setTranslationY(i8 - contentHeight);
                }
                w41 w41Var2 = w41.x;
                if (w41Var2 != null && w41Var2.a == 2) {
                    w41Var2.l();
                }
                if (qtbVar.g1.s0 && (nsbVar = qtbVar.h1) != null) {
                    nsbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                srb srbVar = (srb) obj;
                aqb aqbVar4 = qtbVar.O1;
                if (aqbVar4 != null) {
                    aqbVar4.E0 = srbVar;
                }
                ArrayList arrayList3 = qtbVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((aqb) obj2).E0 = srbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                aqb aqbVar5 = qtbVar.O1;
                if (aqbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    aqbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = qtbVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((aqb) obj3).v0 = qtbVar.O1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                aqb aqbVar6 = qtbVar.O1;
                if (aqbVar6 != null) {
                    aqbVar6.w0 = hashSet;
                    ArrayList arrayList5 = qtbVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((aqb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                aqb aqbVar7 = qtbVar.O1;
                if (aqbVar7 != null) {
                    Bitmap bitmap3 = aqbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    qtbVar.O1.g0 = bitmap2;
                    urb urbVar2 = qtbVar.u0;
                    if (urbVar2 != null) {
                        urbVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                qtbVar.C0 = (srb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                cja cjaVar2 = qtbVar.s0;
                qtbVar.B0 = inputPeer2;
                cjaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                cja cjaVar3 = qtbVar.s0;
                qtbVar.B0 = inputPeer3;
                cjaVar3.set(inputPeer3);
                return;
        }
    }
}
