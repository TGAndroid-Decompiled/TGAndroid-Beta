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
public final class rib implements glc {
    public final byte a;
    public final gkb b;

    public rib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        y0c y0cVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        cjb cjbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        w69 w69Var = null;
        int i2 = 0;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                zn4 zn4Var = gkbVar.s;
                float floatValue = ((Float) obj).floatValue();
                zn4Var.o = floatValue;
                zn4Var.n = zn4.f(floatValue);
                zn4Var.g();
                return;
            case 1:
                zn4 zn4Var2 = gkbVar.s;
                zn4Var2.p = ((Float) obj).floatValue();
                zn4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                pgb pgbVar = gkbVar.L1;
                if (pgbVar != null) {
                    bm.z2(pgbVar.g0);
                    gkbVar.L1.g0 = bitmap;
                    kib kibVar = gkbVar.r0;
                    if (kibVar != null) {
                        kibVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pgb pgbVar2 = (pgb) obj;
                gkbVar.W(pgbVar2, false);
                int i3 = gkbVar.c;
                reb O1 = xi7.s1(i3).O1();
                wn6 wn6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                qeb qebVar = new qeb(O1, pgbVar2);
                boolean z5 = pgbVar2.g;
                long j = qebVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) wn6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        wn6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(pgbVar2.f), qebVar);
                } else {
                    O1.c(j, qebVar, O1.b, false);
                }
                O1.c(j, qebVar, O1.c, true);
                if (j != njc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (gi3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (gi3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = xi7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                qebVar.d();
                dv7.f(i4).k(330, new Object[0]);
                if (pgbVar2.c && !pgbVar2.g) {
                    xi7.s1(i3).O1().w.b(pgbVar2);
                }
                if (pgbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(pgbVar2.a).cancelRequest(pgbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                w69 w69Var2 = (w69) obj;
                if (gkbVar.D0 != null) {
                    a2a a2aVar = gkbVar.E0;
                    if (w69Var2 == null) {
                        str = null;
                    } else {
                        str = w69Var2.a;
                    }
                    a2aVar.setLink(str);
                    ujb ujbVar = gkbVar.B0;
                    if (ujbVar != null) {
                        x69 x69Var = ujbVar.c;
                        if (gkbVar.E0.E) {
                            w69Var = (w69) gkbVar.D0.e;
                        }
                        x69Var.b(w69Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                pgb pgbVar3 = gkbVar.L1;
                if (pgbVar3 != null) {
                    pgbVar3.I0 = num.intValue();
                    xi7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                g83 g83Var = gkbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(gkbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = gkbVar.r.getWidth();
                    layout.y = (int) (gkbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, g83Var).G(2131624021, 3, bm.Q2(kh6.G(intValue, "StoryPeriodPremium", new Object[0]), nwb.Xc, 0, new ajb(gkbVar, (byte) 2), g83Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (y0cVar = gkbVar.a1) != null && y0cVar.Q) {
                    y0cVar.Q = false;
                    if (y0cVar.F && y0cVar.h == null) {
                        y0cVar.H = true;
                        s0c s0cVar = y0cVar.a;
                        if (s0cVar != null) {
                            s0cVar.f1(true);
                        }
                    }
                }
                gkbVar.Y0.x(2, bool.booleanValue());
                gkbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = gkbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                js8.s(animate, f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    return;
                }
                return;
            case 8:
                gkbVar.j();
                gkbVar.k();
                gkbVar.g((Runnable) obj);
                return;
            case 9:
                an2 an2Var = (an2) obj;
                ujb ujbVar2 = gkbVar.B0;
                gkbVar.A0 = an2Var;
                ujbVar2.o(an2Var);
                gkbVar.J0.setSelected(an2Var);
                ljb ljbVar = gkbVar.C0;
                if (ljbVar != null) {
                    ljbVar.recordHevc = !gkbVar.B0.i();
                }
                gkbVar.H0.setDrawable(new bn2(an2Var, false));
                gkbVar.c0(gkbVar.I0, gkbVar.J0.e, true);
                zd9 zd9Var = gkbVar.P0;
                if (gkbVar.B0.i()) {
                    f2 = gkbVar.B0.getFilledProgress();
                }
                zd9Var.e(true, f2);
                tx4 tx4Var = gkbVar.N0;
                if (tx4Var != null) {
                    tx4Var.setMultipleOnClick(gkbVar.B0.i());
                    gkbVar.N0.setMaxCount(Math.min(10, an2.b() - gkbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                gkbVar.P = true;
                gkbVar.p(true);
                bm.g3(new ro0((glc) obj, (byte) 13), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!gkbVar.Q1 && !gkbVar.R1) {
                    int intValue2 = num2.intValue();
                    gkbVar.P1 = intValue2;
                    gaa gaaVar = gkbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    gaaVar.a(z2, true);
                    if (gkbVar.P1 == 1 && !gkbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gkbVar.i0(z3, true);
                    gkbVar.R0.a(num2.intValue());
                    zd9 zd9Var2 = gkbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zd9Var2.o0 = -1.0f;
                    zd9Var2.p0 = z4;
                    zd9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        ljb ljbVar2 = gkbVar.C0;
                        if (ljbVar2 != null && ljbVar2.isDual()) {
                            gkbVar.C0.toggleDual();
                        }
                        yl5 yl5Var = gkbVar.m1;
                        if (yl5Var != null) {
                            yl5Var.f(true);
                        }
                        yl5 yl5Var2 = gkbVar.n1;
                        if (yl5Var2 != null) {
                            yl5Var2.f(true);
                        }
                        yl5 yl5Var3 = gkbVar.X0;
                        if (yl5Var3 != null) {
                            yl5Var3.f(true);
                        }
                        gkbVar.B0.o(null);
                        gkbVar.B0.b();
                        gkbVar.J0.setSelected((an2) null);
                        ljb ljbVar3 = gkbVar.C0;
                        if (ljbVar3 != null) {
                            ljbVar3.recordHevc = !gkbVar.B0.i();
                        }
                    }
                    gkbVar.J0.a(false, true);
                    gkbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                zd9 zd9Var3 = gkbVar.P0;
                zd9Var3.o0 = f3.floatValue();
                zd9Var3.invalidate();
                zd9 zd9Var4 = gkbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                zd9Var4.setVisibility(i);
                gkbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                l61 l61Var = gkbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                l61Var.setVisibility(i7);
                gkbVar.Q0.setAlpha(bm.A1(f3.floatValue(), 0.0f, -1.0f));
                gkbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f3.floatValue(), 0.0f, -1.0f)));
                gkbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f3.floatValue(), 0.0f, -1.0f)));
                gkbVar.Q0.setTranslationY(bm.X1(bm.A1(f3.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    gkbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (gkbVar.L1 != null) {
                    wjb wjbVar = gkbVar.d1;
                    if (!wjbVar.O1) {
                        wjbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            gkbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            gkbVar.l0(0, false, true);
                            kjb kjbVar = gkbVar.w1;
                            if (kjbVar != null) {
                                kjbVar.m0 = false;
                                kjbVar.L0(0);
                                kjbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            gkbVar.l0(0, false, true);
                            kjb kjbVar2 = gkbVar.w1;
                            if (kjbVar2 != null) {
                                kjbVar2.L0(2);
                                kjbVar2.P1 = true;
                                kjbVar2.f0(true);
                                gkbVar.w1.m0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            gkbVar.t();
                            gkbVar.G();
                            kjb kjbVar3 = gkbVar.w1;
                            if (kjbVar3 != null) {
                                kjbVar3.L0(1);
                                kjbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            gkbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            gkbVar.l0(3, false, true);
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
                FrameLayout frameLayout = gkbVar.Z0;
                if (frameLayout != null) {
                    if (gkbVar.h0 == 2) {
                        M = bm.M(68.0f);
                    } else {
                        M = bm.M(64.0f) + (-(bm.M(12.0f) + gkbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                cjb cjbVar2 = gkbVar.e1;
                if (cjbVar2 != null) {
                    int i8 = -(bm.M(24.0f) + gkbVar.d1.getEditTextHeight());
                    y0c y0cVar2 = gkbVar.a1;
                    if (y0cVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = y0cVar2.getContentHeight() - bm.M(5.0f);
                    }
                    cjbVar2.setTranslationY(i8 - contentHeight);
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (gkbVar.d1.p0 && (cjbVar = gkbVar.e1) != null) {
                    cjbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                iib iibVar = (iib) obj;
                pgb pgbVar4 = gkbVar.L1;
                if (pgbVar4 != null) {
                    pgbVar4.E0 = iibVar;
                }
                ArrayList arrayList3 = gkbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((pgb) obj2).E0 = iibVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                pgb pgbVar5 = gkbVar.L1;
                if (pgbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    pgbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = gkbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((pgb) obj3).v0 = gkbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                pgb pgbVar6 = gkbVar.L1;
                if (pgbVar6 != null) {
                    pgbVar6.w0 = hashSet;
                    ArrayList arrayList5 = gkbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((pgb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                pgb pgbVar7 = gkbVar.L1;
                if (pgbVar7 != null) {
                    Bitmap bitmap3 = pgbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    gkbVar.L1.g0 = bitmap2;
                    kib kibVar2 = gkbVar.r0;
                    if (kibVar2 != null) {
                        kibVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                gkbVar.z0 = (iib) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                gaa gaaVar2 = gkbVar.p0;
                gkbVar.y0 = inputPeer2;
                gaaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                gaa gaaVar3 = gkbVar.p0;
                gkbVar.y0 = inputPeer3;
                gaaVar3.set(inputPeer3);
                return;
        }
    }
}
