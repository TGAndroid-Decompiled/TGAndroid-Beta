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
public final class hmb implements cqc {
    public final byte a;
    public final xnb b;

    public hmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        m5c m5cVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        tmb tmbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        o99 o99Var = null;
        int i2 = 0;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                no4 no4Var = xnbVar.s;
                float floatValue = ((Float) obj).floatValue();
                no4Var.o = floatValue;
                no4Var.n = no4.f(floatValue);
                no4Var.g();
                return;
            case 1:
                no4 no4Var2 = xnbVar.s;
                no4Var2.p = ((Float) obj).floatValue();
                no4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                hkb hkbVar = xnbVar.L1;
                if (hkbVar != null) {
                    bm.A2(hkbVar.g0);
                    xnbVar.L1.g0 = bitmap;
                    bmb bmbVar = xnbVar.r0;
                    if (bmbVar != null) {
                        bmbVar.K0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hkb hkbVar2 = (hkb) obj;
                xnbVar.W(hkbVar2, false);
                int i3 = xnbVar.c;
                yhb Q1 = pk7.u1(i3).Q1();
                kp6 kp6Var = Q1.e;
                int i4 = Q1.a;
                ArrayList arrayList = Q1.h;
                ArrayList arrayList2 = Q1.g;
                xhb xhbVar = new xhb(Q1, hkbVar2);
                boolean z5 = hkbVar2.g;
                long j = xhbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) kp6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        kp6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(hkbVar2.f), xhbVar);
                } else {
                    Q1.c(j, xhbVar, Q1.b, false);
                }
                Q1.c(j, xhbVar, Q1.c, true);
                if (j != znc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (qi3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (qi3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = pk7.u1(i4).A1(j);
                        Q1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        Q1.Q(j);
                    }
                }
                xhbVar.d();
                xw7.f(i4).k(333, new Object[0]);
                if (hkbVar2.c && !hkbVar2.g) {
                    pk7.u1(i3).Q1().w.b(hkbVar2);
                }
                if (hkbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(hkbVar2.a).cancelRequest(hkbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                o99 o99Var2 = (o99) obj;
                if (xnbVar.D0 != null) {
                    x4a x4aVar = xnbVar.E0;
                    if (o99Var2 == null) {
                        str = null;
                    } else {
                        str = o99Var2.a;
                    }
                    x4aVar.setLink(str);
                    mnb mnbVar = xnbVar.B0;
                    if (mnbVar != null) {
                        p99 p99Var = mnbVar.c;
                        if (xnbVar.E0.E) {
                            o99Var = (o99) xnbVar.D0.e;
                        }
                        p99Var.b(o99Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                hkb hkbVar3 = xnbVar.L1;
                if (hkbVar3 != null) {
                    hkbVar3.I0 = num.intValue();
                    pk7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                n83 n83Var = xnbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                t21 t21Var = new u21(xnbVar.b, new a00((byte) 14)).a;
                WindowManager.LayoutParams layout = t21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = xnbVar.r.getWidth();
                    layout.y = (int) (xnbVar.r.getY() + bm.M(56.0f));
                    u21 u21Var = t21Var.a;
                    u21Var.getWindow().setAttributes(u21Var.b);
                }
                t21Var.setTouchable(true);
                new j41(t21Var, n83Var).G(2131624021, 3, bm.R2(wi6.G(intValue, "StoryPeriodPremium", new Object[0]), p0c.Rc, 0, new rmb(xnbVar, (byte) 1), n83Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (m5cVar = xnbVar.a1) != null && m5cVar.Q) {
                    m5cVar.Q = false;
                    if (m5cVar.F && m5cVar.h == null) {
                        m5cVar.H = true;
                        f5c f5cVar = m5cVar.a;
                        if (f5cVar != null) {
                            f5cVar.P(true);
                        }
                    }
                }
                xnbVar.Y0.x(2, bool.booleanValue());
                xnbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = xnbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                vu8.t(animate, f, 120L);
                b41 b41Var = b41.x;
                if (b41Var != null && b41Var.a == 2) {
                    b41Var.l();
                    return;
                }
                return;
            case 8:
                xnbVar.j();
                xnbVar.k();
                xnbVar.g((Runnable) obj);
                return;
            case 9:
                kn2 kn2Var = (kn2) obj;
                mnb mnbVar2 = xnbVar.B0;
                xnbVar.A0 = kn2Var;
                mnbVar2.o(kn2Var);
                xnbVar.J0.setSelected(kn2Var);
                cnb cnbVar = xnbVar.C0;
                if (cnbVar != null) {
                    cnbVar.recordHevc = !xnbVar.B0.i();
                }
                xnbVar.H0.setDrawable(new ln2(kn2Var, false));
                xnbVar.c0(xnbVar.I0, xnbVar.J0.e, true);
                tg9 tg9Var = xnbVar.P0;
                if (xnbVar.B0.i()) {
                    f2 = xnbVar.B0.getFilledProgress();
                }
                tg9Var.e(true, f2);
                oy4 oy4Var = xnbVar.N0;
                if (oy4Var != null) {
                    oy4Var.setMultipleOnClick(xnbVar.B0.i());
                    xnbVar.N0.setMaxCount(Math.min(10, kn2.b() - xnbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                xnbVar.P = true;
                xnbVar.p(true);
                bm.h3(new qo0((cqc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!xnbVar.Q1 && !xnbVar.R1) {
                    int intValue2 = num2.intValue();
                    xnbVar.P1 = intValue2;
                    eda edaVar = xnbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    edaVar.a(z2, true);
                    if (xnbVar.P1 == 1 && !xnbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    xnbVar.i0(z3, true);
                    xnbVar.R0.a(num2.intValue());
                    tg9 tg9Var2 = xnbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tg9Var2.o0 = -1.0f;
                    tg9Var2.p0 = z4;
                    tg9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        cnb cnbVar2 = xnbVar.C0;
                        if (cnbVar2 != null && cnbVar2.isDual()) {
                            xnbVar.C0.toggleDual();
                        }
                        in5 in5Var = xnbVar.m1;
                        if (in5Var != null) {
                            in5Var.f(true);
                        }
                        in5 in5Var2 = xnbVar.n1;
                        if (in5Var2 != null) {
                            in5Var2.f(true);
                        }
                        in5 in5Var3 = xnbVar.X0;
                        if (in5Var3 != null) {
                            in5Var3.f(true);
                        }
                        xnbVar.B0.o(null);
                        xnbVar.B0.b();
                        xnbVar.J0.setSelected((kn2) null);
                        cnb cnbVar3 = xnbVar.C0;
                        if (cnbVar3 != null) {
                            cnbVar3.recordHevc = !xnbVar.B0.i();
                        }
                    }
                    xnbVar.J0.a(false, true);
                    xnbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                tg9 tg9Var3 = xnbVar.P0;
                tg9Var3.o0 = f3.floatValue();
                tg9Var3.invalidate();
                tg9 tg9Var4 = xnbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                tg9Var4.setVisibility(i);
                xnbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                l61 l61Var = xnbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                l61Var.setVisibility(i7);
                xnbVar.Q0.setAlpha(bm.B1(f3.floatValue(), 0.0f, -1.0f));
                xnbVar.Q0.setScaleX(bm.V1(0.8f, 1.0f, bm.B1(f3.floatValue(), 0.0f, -1.0f)));
                xnbVar.Q0.setScaleY(bm.V1(0.8f, 1.0f, bm.B1(f3.floatValue(), 0.0f, -1.0f)));
                xnbVar.Q0.setTranslationY(bm.Y1(bm.B1(f3.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    xnbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (xnbVar.L1 != null) {
                    onb onbVar = xnbVar.d1;
                    if (!onbVar.O1) {
                        onbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            xnbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            xnbVar.l0(0, false, true);
                            bnb bnbVar = xnbVar.w1;
                            if (bnbVar != null) {
                                bnbVar.n0 = false;
                                bnbVar.L0(0);
                                bnbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            xnbVar.l0(0, false, true);
                            bnb bnbVar2 = xnbVar.w1;
                            if (bnbVar2 != null) {
                                bnbVar2.L0(2);
                                bnbVar2.S1 = true;
                                bnbVar2.f0(true);
                                xnbVar.w1.n0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            xnbVar.t();
                            xnbVar.G();
                            bnb bnbVar3 = xnbVar.w1;
                            if (bnbVar3 != null) {
                                bnbVar3.L0(1);
                                bnbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            xnbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            xnbVar.l0(3, false, true);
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
                FrameLayout frameLayout = xnbVar.Z0;
                if (frameLayout != null) {
                    if (xnbVar.h0 == 2) {
                        M = bm.M(68.0f);
                    } else {
                        M = bm.M(64.0f) + (-(bm.M(12.0f) + xnbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                tmb tmbVar2 = xnbVar.e1;
                if (tmbVar2 != null) {
                    int i8 = -(bm.M(24.0f) + xnbVar.d1.getEditTextHeight());
                    m5c m5cVar2 = xnbVar.a1;
                    if (m5cVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = m5cVar2.getContentHeight() - bm.M(5.0f);
                    }
                    tmbVar2.setTranslationY(i8 - contentHeight);
                }
                b41 b41Var2 = b41.x;
                if (b41Var2 != null && b41Var2.a == 2) {
                    b41Var2.l();
                }
                if (xnbVar.d1.p0 && (tmbVar = xnbVar.e1) != null) {
                    tmbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                zlb zlbVar = (zlb) obj;
                hkb hkbVar4 = xnbVar.L1;
                if (hkbVar4 != null) {
                    hkbVar4.E0 = zlbVar;
                }
                ArrayList arrayList3 = xnbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((hkb) obj2).E0 = zlbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                hkb hkbVar5 = xnbVar.L1;
                if (hkbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    hkbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = xnbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((hkb) obj3).v0 = xnbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                hkb hkbVar6 = xnbVar.L1;
                if (hkbVar6 != null) {
                    hkbVar6.w0 = hashSet;
                    ArrayList arrayList5 = xnbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((hkb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                hkb hkbVar7 = xnbVar.L1;
                if (hkbVar7 != null) {
                    Bitmap bitmap3 = hkbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    xnbVar.L1.g0 = bitmap2;
                    bmb bmbVar2 = xnbVar.r0;
                    if (bmbVar2 != null) {
                        bmbVar2.K0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                xnbVar.z0 = (zlb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                eda edaVar2 = xnbVar.p0;
                xnbVar.y0 = inputPeer2;
                edaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                eda edaVar3 = xnbVar.p0;
                xnbVar.y0 = inputPeer3;
                edaVar3.set(inputPeer3);
                return;
        }
    }
}
