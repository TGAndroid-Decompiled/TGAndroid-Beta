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
import org.telegram.tgnet.TLObject;
public final class dkb implements ubf {
    public final byte a;
    public final rlb b;

    public dkb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        rqe rqeVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        okb okbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        u89 u89Var = null;
        int i2 = 0;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                jp4 jp4Var = rlbVar.s;
                float floatValue = ((Float) obj).floatValue();
                jp4Var.o = floatValue;
                jp4Var.n = jp4.f(floatValue);
                jp4Var.g();
                return;
            case 1:
                jp4 jp4Var2 = rlbVar.s;
                jp4Var2.p = ((Float) obj).floatValue();
                jp4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                fib fibVar = rlbVar.O1;
                if (fibVar != null) {
                    nm.A2(fibVar.g0);
                    rlbVar.O1.g0 = bitmap;
                    xjb xjbVar = rlbVar.u0;
                    if (xjbVar != null) {
                        xjbVar.K0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                fib fibVar2 = (fib) obj;
                rlbVar.W(fibVar2, false);
                int i3 = rlbVar.c;
                xfb S1 = mk7.w1(i3).S1();
                sp6 sp6Var = S1.e;
                int i4 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                wfb wfbVar = new wfb(S1, fibVar2);
                boolean z5 = fibVar2.g;
                long j = wfbVar.N;
                if (z5) {
                    HashMap hashMap = (HashMap) sp6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        sp6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(fibVar2.f), wfbVar);
                } else {
                    S1.c(j, wfbVar, S1.b, false);
                }
                S1.c(j, wfbVar, S1.c, true);
                if (j != t9f.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (gj3.n(((flc) arrayList2.get(i5)).peer) == j) {
                                arrayList2.add(0, (flc) arrayList2.remove(i5));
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
                                if (gj3.n(((flc) arrayList.get(i6)).peer) == j) {
                                    arrayList.add(0, (flc) arrayList.remove(i6));
                                    z = true;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        flc flcVar = new flc();
                        flcVar.peer = mk7.w1(i4).C1(j);
                        S1.d0(j, flcVar);
                        arrayList2.add(0, flcVar);
                        S1.Q(j);
                    }
                }
                wfbVar.d();
                ex7.f(i4).k(334, new Object[0]);
                if (fibVar2.c && !fibVar2.g) {
                    mk7.w1(i3).S1().w.b(fibVar2);
                }
                if (fibVar2.e1 != 0) {
                    ConnectionsManager.getInstance(fibVar2.a).cancelRequest(fibVar2.e1, true);
                    return;
                }
                return;
            case 4:
                u89 u89Var2 = (u89) obj;
                if (rlbVar.G0 != null) {
                    c4a c4aVar = rlbVar.H0;
                    if (u89Var2 == null) {
                        str = null;
                    } else {
                        str = u89Var2.a;
                    }
                    c4aVar.setLink(str);
                    glb glbVar = rlbVar.E0;
                    if (glbVar != null) {
                        v89 v89Var = glbVar.c;
                        if (rlbVar.H0.H) {
                            u89Var = (u89) rlbVar.G0.d;
                        }
                        v89Var.b(u89Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                fib fibVar3 = rlbVar.O1;
                if (fibVar3 != null) {
                    fibVar3.I0 = num.intValue();
                    mk7.g1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                y73 y73Var = rlbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                h31 h31Var = new i31(rlbVar.b, new o00((byte) 15)).a;
                WindowManager.LayoutParams layout = h31Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = rlbVar.r.getWidth();
                    layout.y = (int) (rlbVar.r.getY() + nm.M(56.0f));
                    i31 i31Var = h31Var.a;
                    i31Var.getWindow().setAttributes(i31Var.b);
                }
                h31Var.setTouchable(true);
                new v41(h31Var, y73Var).G(2131624021, 3, nm.S2(fj6.G(intValue, "StoryPeriodPremium", new Object[0]), yle.Rc, 0, new mkb(rlbVar, (byte) 2), y73Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (rqeVar = rlbVar.d1) != null && rqeVar.T) {
                    rqeVar.T = false;
                    if (rqeVar.I && rqeVar.h == null) {
                        rqeVar.K = true;
                        kqe kqeVar = rqeVar.a;
                        if (kqeVar != null) {
                            kqeVar.W(true);
                        }
                    }
                }
                rlbVar.b1.x(2, bool.booleanValue());
                rlbVar.c1.clearAnimation();
                ViewPropertyAnimator animate = rlbVar.c1.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                nu8.t(animate, f, 120L);
                o41 o41Var = o41.x;
                if (o41Var != null && o41Var.a == 2) {
                    o41Var.l();
                    return;
                }
                return;
            case 8:
                rlbVar.j();
                rlbVar.k();
                rlbVar.g((Runnable) obj);
                return;
            case 9:
                vm2 vm2Var = (vm2) obj;
                glb glbVar2 = rlbVar.E0;
                rlbVar.D0 = vm2Var;
                glbVar2.o(vm2Var);
                rlbVar.M0.setSelected(vm2Var);
                xkb xkbVar = rlbVar.F0;
                if (xkbVar != null) {
                    xkbVar.recordHevc = !rlbVar.E0.i();
                }
                rlbVar.K0.setDrawable(new wm2(vm2Var, false));
                rlbVar.c0(rlbVar.L0, rlbVar.M0.e, true);
                vf9 vf9Var = rlbVar.S0;
                if (rlbVar.E0.i()) {
                    f2 = rlbVar.E0.getFilledProgress();
                }
                vf9Var.e(true, f2);
                kz4 kz4Var = rlbVar.Q0;
                if (kz4Var != null) {
                    kz4Var.setMultipleOnClick(rlbVar.E0.i());
                    rlbVar.Q0.setMaxCount(Math.min(10, vm2.b() - rlbVar.E0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                rlbVar.S = true;
                rlbVar.p(true);
                nm.i3(new gp0((ubf) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!rlbVar.T1 && !rlbVar.U1) {
                    int intValue2 = num2.intValue();
                    rlbVar.S1 = intValue2;
                    eca ecaVar = rlbVar.s0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ecaVar.a(z2, true);
                    if (rlbVar.S1 == 1 && !rlbVar.M0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    rlbVar.i0(z3, true);
                    rlbVar.U0.a(num2.intValue());
                    vf9 vf9Var2 = rlbVar.S0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    vf9Var2.r0 = -1.0f;
                    vf9Var2.s0 = z4;
                    vf9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        xkb xkbVar2 = rlbVar.F0;
                        if (xkbVar2 != null && xkbVar2.isDual()) {
                            rlbVar.F0.toggleDual();
                        }
                        an5 an5Var = rlbVar.p1;
                        if (an5Var != null) {
                            an5Var.f(true);
                        }
                        an5 an5Var2 = rlbVar.q1;
                        if (an5Var2 != null) {
                            an5Var2.f(true);
                        }
                        an5 an5Var3 = rlbVar.a1;
                        if (an5Var3 != null) {
                            an5Var3.f(true);
                        }
                        rlbVar.E0.o(null);
                        rlbVar.E0.b();
                        rlbVar.M0.setSelected((vm2) null);
                        xkb xkbVar3 = rlbVar.F0;
                        if (xkbVar3 != null) {
                            xkbVar3.recordHevc = !rlbVar.E0.i();
                        }
                    }
                    rlbVar.M0.a(false, true);
                    rlbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                vf9 vf9Var3 = rlbVar.S0;
                vf9Var3.r0 = f3.floatValue();
                vf9Var3.invalidate();
                vf9 vf9Var4 = rlbVar.S0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                vf9Var4.setVisibility(i);
                rlbVar.S0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                w61 w61Var = rlbVar.T0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                w61Var.setVisibility(i7);
                rlbVar.T0.setAlpha(nm.B1(f3.floatValue(), 0.0f, -1.0f));
                rlbVar.T0.setScaleX(nm.V1(0.8f, 1.0f, nm.B1(f3.floatValue(), 0.0f, -1.0f)));
                rlbVar.T0.setScaleY(nm.V1(0.8f, 1.0f, nm.B1(f3.floatValue(), 0.0f, -1.0f)));
                rlbVar.T0.setTranslationY(nm.Y1(nm.B1(f3.floatValue(), 0.0f, -1.0f), nm.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    rlbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (rlbVar.O1 != null) {
                    ilb ilbVar = rlbVar.g1;
                    if (!ilbVar.R1) {
                        ilbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            rlbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            rlbVar.l0(0, false, true);
                            wkb wkbVar = rlbVar.z1;
                            if (wkbVar != null) {
                                wkbVar.q0 = false;
                                wkbVar.L0(0);
                                wkbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            rlbVar.l0(0, false, true);
                            wkb wkbVar2 = rlbVar.z1;
                            if (wkbVar2 != null) {
                                wkbVar2.L0(2);
                                wkbVar2.V1 = true;
                                wkbVar2.f0(true);
                                rlbVar.z1.q0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            rlbVar.t();
                            rlbVar.G();
                            wkb wkbVar3 = rlbVar.z1;
                            if (wkbVar3 != null) {
                                wkbVar3.L0(1);
                                wkbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            rlbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            rlbVar.l0(3, false, true);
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
                FrameLayout frameLayout = rlbVar.c1;
                if (frameLayout != null) {
                    if (rlbVar.k0 == 2) {
                        M = nm.M(68.0f);
                    } else {
                        M = nm.M(64.0f) + (-(nm.M(12.0f) + rlbVar.g1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                okb okbVar2 = rlbVar.h1;
                if (okbVar2 != null) {
                    int i8 = -(nm.M(24.0f) + rlbVar.g1.getEditTextHeight());
                    rqe rqeVar2 = rlbVar.d1;
                    if (rqeVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = rqeVar2.getContentHeight() - nm.M(5.0f);
                    }
                    okbVar2.setTranslationY(i8 - contentHeight);
                }
                o41 o41Var2 = o41.x;
                if (o41Var2 != null && o41Var2.a == 2) {
                    o41Var2.l();
                }
                if (rlbVar.g1.s0 && (okbVar = rlbVar.h1) != null) {
                    okbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                vjb vjbVar = (vjb) obj;
                fib fibVar4 = rlbVar.O1;
                if (fibVar4 != null) {
                    fibVar4.E0 = vjbVar;
                }
                ArrayList arrayList3 = rlbVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((fib) obj2).E0 = vjbVar;
                    }
                    return;
                }
                return;
            case 16:
                g8c g8cVar = (g8c) obj;
                fib fibVar5 = rlbVar.O1;
                g8c g8cVar2 = g8cVar;
                if (fibVar5 != null) {
                    if (g8cVar == null) {
                        g8cVar2 = new TLObject();
                    }
                    fibVar5.v0 = g8cVar2;
                    ArrayList arrayList4 = rlbVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((fib) obj3).v0 = rlbVar.O1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                fib fibVar6 = rlbVar.O1;
                if (fibVar6 != null) {
                    fibVar6.w0 = hashSet;
                    ArrayList arrayList5 = rlbVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((fib) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                fib fibVar7 = rlbVar.O1;
                if (fibVar7 != null) {
                    Bitmap bitmap3 = fibVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    rlbVar.O1.g0 = bitmap2;
                    xjb xjbVar2 = rlbVar.u0;
                    if (xjbVar2 != null) {
                        xjbVar2.K0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                rlbVar.C0 = (vjb) obj;
                return;
            case 20:
                g8c g8cVar3 = (g8c) obj;
                eca ecaVar2 = rlbVar.s0;
                rlbVar.B0 = g8cVar3;
                ecaVar2.set(g8cVar3);
                return;
            default:
                g8c g8cVar4 = (g8c) obj;
                eca ecaVar3 = rlbVar.s0;
                rlbVar.B0 = g8cVar4;
                ecaVar3.set(g8cVar4);
                return;
        }
    }
}
