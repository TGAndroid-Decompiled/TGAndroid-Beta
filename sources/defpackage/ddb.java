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
public final class ddb implements rfc {
    public final byte a;
    public final seb b;

    public ddb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        mvb mvbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        odb odbVar;
        int contentHeight;
        float L;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        b19 b19Var = null;
        int i2 = 0;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                vl4 vl4Var = sebVar.s;
                float floatValue = ((Float) obj).floatValue();
                vl4Var.o = floatValue;
                vl4Var.n = vl4.f(floatValue);
                vl4Var.g();
                return;
            case 1:
                vl4 vl4Var2 = sebVar.s;
                vl4Var2.p = ((Float) obj).floatValue();
                vl4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                zab zabVar = sebVar.L1;
                if (zabVar != null) {
                    hm.w2(zabVar.g0);
                    sebVar.L1.g0 = bitmap;
                    wcb wcbVar = sebVar.r0;
                    if (wcbVar != null) {
                        wcbVar.P0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zab zabVar2 = (zab) obj;
                sebVar.W(zabVar2, false);
                int i3 = sebVar.c;
                z8b P1 = ye7.t1(i3).P1();
                zj6 zj6Var = P1.e;
                int i4 = P1.a;
                ArrayList arrayList = P1.h;
                ArrayList arrayList2 = P1.g;
                y8b y8bVar = new y8b(P1, zabVar2);
                boolean z5 = zabVar2.g;
                long j = y8bVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) zj6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        zj6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(zabVar2.f), y8bVar);
                } else {
                    P1.c(j, y8bVar, P1.b, false);
                }
                P1.c(j, y8bVar, P1.c, true);
                if (j != aec.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (fh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (fh3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = ye7.t1(i4).z1(j);
                        P1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        P1.Q(j);
                    }
                }
                y8bVar.d();
                op7.f(i4).k(328, new Object[0]);
                if (zabVar2.c && !zabVar2.g) {
                    ye7.t1(i3).P1().w.b(zabVar2);
                }
                if (zabVar2.e1 != 0) {
                    ConnectionsManager.getInstance(zabVar2.a).cancelRequest(zabVar2.e1, true);
                    return;
                }
                return;
            case 4:
                b19 b19Var2 = (b19) obj;
                if (sebVar.D0 != null) {
                    ww9 ww9Var = sebVar.E0;
                    if (b19Var2 == null) {
                        str = null;
                    } else {
                        str = b19Var2.a;
                    }
                    ww9Var.setLink(str);
                    geb gebVar = sebVar.B0;
                    if (gebVar != null) {
                        c19 c19Var = gebVar.c;
                        if (sebVar.E0.E) {
                            b19Var = (b19) sebVar.D0.d;
                        }
                        c19Var.b(b19Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                zab zabVar3 = sebVar.L1;
                if (zabVar3 != null) {
                    zabVar3.I0 = num.intValue();
                    ye7.f1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                f73 f73Var = sebVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                n21 n21Var = new o21(sebVar.b, new oz((byte) 14)).a;
                WindowManager.LayoutParams layout = n21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = sebVar.r.getWidth();
                    layout.y = (int) (sebVar.r.getY() + hm.L(56.0f));
                    o21 o21Var = n21Var.a;
                    o21Var.getWindow().setAttributes(o21Var.b);
                }
                n21Var.setTouchable(true);
                new d41(n21Var, f73Var).G(2131624021, 3, hm.N2(nd6.G(intValue, "StoryPeriodPremium", new Object[0]), brb.Xc, 0, new mdb(sebVar, (byte) 2), f73Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (mvbVar = sebVar.a1) != null && mvbVar.Q) {
                    mvbVar.Q = false;
                    if (mvbVar.F && mvbVar.h == null) {
                        mvbVar.H = true;
                        gvb gvbVar = mvbVar.a;
                        if (gvbVar != null) {
                            gvbVar.e1(true);
                        }
                    }
                }
                sebVar.Y0.x(2, bool.booleanValue());
                sebVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = sebVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                um8.s(animate, f, 120L);
                v31 v31Var = v31.x;
                if (v31Var != null && v31Var.a == 2) {
                    v31Var.l();
                    return;
                }
                return;
            case 8:
                sebVar.j();
                sebVar.k();
                sebVar.g((Runnable) obj);
                return;
            case 9:
                hm2 hm2Var = (hm2) obj;
                geb gebVar2 = sebVar.B0;
                sebVar.A0 = hm2Var;
                gebVar2.o(hm2Var);
                sebVar.J0.setSelected(hm2Var);
                xdb xdbVar = sebVar.C0;
                if (xdbVar != null) {
                    xdbVar.recordHevc = !sebVar.B0.i();
                }
                sebVar.H0.setDrawable(new im2(hm2Var, false));
                sebVar.c0(sebVar.I0, sebVar.J0.e, true);
                k89 k89Var = sebVar.P0;
                if (sebVar.B0.i()) {
                    f2 = sebVar.B0.getFilledProgress();
                }
                k89Var.e(true, f2);
                jv4 jv4Var = sebVar.N0;
                if (jv4Var != null) {
                    jv4Var.setMultipleOnClick(sebVar.B0.i());
                    sebVar.N0.setMaxCount(Math.min(10, hm2.b() - sebVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                sebVar.P = true;
                sebVar.p(true);
                hm.d3(new jo0((rfc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!sebVar.Q1 && !sebVar.R1) {
                    int intValue2 = num2.intValue();
                    sebVar.P1 = intValue2;
                    a5a a5aVar = sebVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a5aVar.a(z2, true);
                    if (sebVar.P1 == 1 && !sebVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sebVar.i0(z3, true);
                    sebVar.R0.a(num2.intValue());
                    k89 k89Var2 = sebVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    k89Var2.o0 = -1.0f;
                    k89Var2.p0 = z4;
                    k89Var2.invalidate();
                    if (num2.intValue() == -1) {
                        xdb xdbVar2 = sebVar.C0;
                        if (xdbVar2 != null && xdbVar2.isDual()) {
                            sebVar.C0.toggleDual();
                        }
                        ei5 ei5Var = sebVar.m1;
                        if (ei5Var != null) {
                            ei5Var.f(true);
                        }
                        ei5 ei5Var2 = sebVar.n1;
                        if (ei5Var2 != null) {
                            ei5Var2.f(true);
                        }
                        ei5 ei5Var3 = sebVar.X0;
                        if (ei5Var3 != null) {
                            ei5Var3.f(true);
                        }
                        sebVar.B0.o(null);
                        sebVar.B0.b();
                        sebVar.J0.setSelected((hm2) null);
                        xdb xdbVar3 = sebVar.C0;
                        if (xdbVar3 != null) {
                            xdbVar3.recordHevc = !sebVar.B0.i();
                        }
                    }
                    sebVar.J0.a(false, true);
                    sebVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                k89 k89Var3 = sebVar.P0;
                k89Var3.o0 = f3.floatValue();
                k89Var3.invalidate();
                k89 k89Var4 = sebVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                k89Var4.setVisibility(i);
                sebVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                c61 c61Var = sebVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                c61Var.setVisibility(i7);
                sebVar.Q0.setAlpha(hm.x1(f3.floatValue(), 0.0f, -1.0f));
                sebVar.Q0.setScaleX(hm.R1(0.8f, 1.0f, hm.x1(f3.floatValue(), 0.0f, -1.0f)));
                sebVar.Q0.setScaleY(hm.R1(0.8f, 1.0f, hm.x1(f3.floatValue(), 0.0f, -1.0f)));
                sebVar.Q0.setTranslationY(hm.U1(hm.x1(f3.floatValue(), 0.0f, -1.0f), hm.L(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    sebVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (sebVar.L1 != null) {
                    ieb iebVar = sebVar.d1;
                    if (!iebVar.O1) {
                        iebVar.clearFocus();
                        if (num3.intValue() == 5) {
                            sebVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            sebVar.l0(0, false, true);
                            wdb wdbVar = sebVar.w1;
                            if (wdbVar != null) {
                                wdbVar.C0 = false;
                                wdbVar.Q0(0);
                                wdbVar.C0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            sebVar.l0(0, false, true);
                            wdb wdbVar2 = sebVar.w1;
                            if (wdbVar2 != null) {
                                wdbVar2.Q0(2);
                                wdbVar2.f2 = true;
                                wdbVar2.l0(true);
                                sebVar.w1.C0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            sebVar.t();
                            sebVar.G();
                            wdb wdbVar3 = sebVar.w1;
                            if (wdbVar3 != null) {
                                wdbVar3.Q0(1);
                                wdbVar3.z0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            sebVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            sebVar.l0(3, false, true);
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
                FrameLayout frameLayout = sebVar.Z0;
                if (frameLayout != null) {
                    if (sebVar.h0 == 2) {
                        L = hm.L(68.0f);
                    } else {
                        L = hm.L(64.0f) + (-(hm.L(12.0f) + sebVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(L);
                }
                odb odbVar2 = sebVar.e1;
                if (odbVar2 != null) {
                    int i8 = -(hm.L(24.0f) + sebVar.d1.getEditTextHeight());
                    mvb mvbVar2 = sebVar.a1;
                    if (mvbVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = mvbVar2.getContentHeight() - hm.L(5.0f);
                    }
                    odbVar2.setTranslationY(i8 - contentHeight);
                }
                v31 v31Var2 = v31.x;
                if (v31Var2 != null && v31Var2.a == 2) {
                    v31Var2.l();
                }
                if (sebVar.d1.p0 && (odbVar = sebVar.e1) != null) {
                    odbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                ucb ucbVar = (ucb) obj;
                zab zabVar4 = sebVar.L1;
                if (zabVar4 != null) {
                    zabVar4.E0 = ucbVar;
                }
                ArrayList arrayList3 = sebVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((zab) obj2).E0 = ucbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                zab zabVar5 = sebVar.L1;
                if (zabVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    zabVar5.v0 = inputPeer;
                    ArrayList arrayList4 = sebVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((zab) obj3).v0 = sebVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                zab zabVar6 = sebVar.L1;
                if (zabVar6 != null) {
                    zabVar6.w0 = hashSet;
                    ArrayList arrayList5 = sebVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((zab) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                zab zabVar7 = sebVar.L1;
                if (zabVar7 != null) {
                    Bitmap bitmap3 = zabVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    sebVar.L1.g0 = bitmap2;
                    wcb wcbVar2 = sebVar.r0;
                    if (wcbVar2 != null) {
                        wcbVar2.P0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                sebVar.z0 = (ucb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                a5a a5aVar2 = sebVar.p0;
                sebVar.y0 = inputPeer2;
                a5aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                a5a a5aVar3 = sebVar.p0;
                sebVar.y0 = inputPeer3;
                a5aVar3.set(inputPeer3);
                return;
        }
    }
}
