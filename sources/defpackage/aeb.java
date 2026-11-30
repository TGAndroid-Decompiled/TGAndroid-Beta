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
public final class aeb implements ngc {
    public final byte a;
    public final qfb b;

    public aeb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        hwb hwbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        meb mebVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        b29 b29Var = null;
        int i2 = 0;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                sl4 sl4Var = qfbVar.s;
                float floatValue = ((Float) obj).floatValue();
                sl4Var.o = floatValue;
                sl4Var.n = sl4.f(floatValue);
                sl4Var.g();
                return;
            case 1:
                sl4 sl4Var2 = qfbVar.s;
                sl4Var2.p = ((Float) obj).floatValue();
                sl4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                zbb zbbVar = qfbVar.L1;
                if (zbbVar != null) {
                    hl.x2(zbbVar.g0);
                    qfbVar.L1.g0 = bitmap;
                    udb udbVar = qfbVar.r0;
                    if (udbVar != null) {
                        udbVar.P0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zbb zbbVar2 = (zbb) obj;
                qfbVar.W(zbbVar2, false);
                int i3 = qfbVar.c;
                z9b O1 = ef7.s1(i3).O1();
                ik6 ik6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                y9b y9bVar = new y9b(O1, zbbVar2);
                boolean z5 = zbbVar2.g;
                long j = y9bVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) ik6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        ik6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(zbbVar2.f), y9bVar);
                } else {
                    O1.c(j, y9bVar, O1.b, false);
                }
                O1.c(j, y9bVar, O1.c, true);
                if (j != wec.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (ig3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (ig3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = ef7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                y9bVar.d();
                lq7.f(i4).k(328, new Object[0]);
                if (zbbVar2.c && !zbbVar2.g) {
                    ef7.s1(i3).O1().w.b(zbbVar2);
                }
                if (zbbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(zbbVar2.a).cancelRequest(zbbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                b29 b29Var2 = (b29) obj;
                if (qfbVar.D0 != null) {
                    ux9 ux9Var = qfbVar.E0;
                    if (b29Var2 == null) {
                        str = null;
                    } else {
                        str = b29Var2.a;
                    }
                    ux9Var.setLink(str);
                    efb efbVar = qfbVar.B0;
                    if (efbVar != null) {
                        c29 c29Var = efbVar.c;
                        if (qfbVar.E0.E) {
                            b29Var = (b29) qfbVar.D0.e;
                        }
                        c29Var.b(b29Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                zbb zbbVar3 = qfbVar.L1;
                if (zbbVar3 != null) {
                    zbbVar3.I0 = num.intValue();
                    ef7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                j63 j63Var = qfbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                o11 o11Var = new p11(qfbVar.b, new oy((byte) 14)).a;
                WindowManager.LayoutParams layout = o11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = qfbVar.r.getWidth();
                    layout.y = (int) (qfbVar.r.getY() + hl.M(56.0f));
                    p11 p11Var = o11Var.a;
                    p11Var.getWindow().setAttributes(p11Var.b);
                }
                o11Var.setTouchable(true);
                new e31(o11Var, j63Var).G(2131624021, 3, hl.O2(xd6.G(intValue, "StoryPeriodPremium", new Object[0]), xrb.Xc, 0, new keb(qfbVar, (byte) 1), j63Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (hwbVar = qfbVar.a1) != null && hwbVar.Q) {
                    hwbVar.Q = false;
                    if (hwbVar.F && hwbVar.h == null) {
                        hwbVar.H = true;
                        bwb bwbVar = hwbVar.a;
                        if (bwbVar != null) {
                            bwbVar.e1(true);
                        }
                    }
                }
                qfbVar.Y0.x(2, bool.booleanValue());
                qfbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = qfbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                tn8.s(animate, f, 120L);
                w21 w21Var = w21.x;
                if (w21Var != null && w21Var.a == 2) {
                    w21Var.l();
                    return;
                }
                return;
            case 8:
                qfbVar.j();
                qfbVar.k();
                qfbVar.g((Runnable) obj);
                return;
            case 9:
                kl2 kl2Var = (kl2) obj;
                efb efbVar2 = qfbVar.B0;
                qfbVar.A0 = kl2Var;
                efbVar2.o(kl2Var);
                qfbVar.J0.setSelected(kl2Var);
                veb vebVar = qfbVar.C0;
                if (vebVar != null) {
                    vebVar.recordHevc = !qfbVar.B0.i();
                }
                qfbVar.H0.setDrawable(new ll2(kl2Var, false));
                qfbVar.c0(qfbVar.I0, qfbVar.J0.e, true);
                i99 i99Var = qfbVar.P0;
                if (qfbVar.B0.i()) {
                    f2 = qfbVar.B0.getFilledProgress();
                }
                i99Var.e(true, f2);
                jv4 jv4Var = qfbVar.N0;
                if (jv4Var != null) {
                    jv4Var.setMultipleOnClick(qfbVar.B0.i());
                    qfbVar.N0.setMaxCount(Math.min(10, kl2.b() - qfbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                qfbVar.P = true;
                qfbVar.p(true);
                hl.e3(new jn0((ngc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!qfbVar.Q1 && !qfbVar.R1) {
                    int intValue2 = num2.intValue();
                    qfbVar.P1 = intValue2;
                    a6a a6aVar = qfbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a6aVar.a(z2, true);
                    if (qfbVar.P1 == 1 && !qfbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    qfbVar.i0(z3, true);
                    qfbVar.R0.a(num2.intValue());
                    i99 i99Var2 = qfbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i99Var2.o0 = -1.0f;
                    i99Var2.p0 = z4;
                    i99Var2.invalidate();
                    if (num2.intValue() == -1) {
                        veb vebVar2 = qfbVar.C0;
                        if (vebVar2 != null && vebVar2.isDual()) {
                            qfbVar.C0.toggleDual();
                        }
                        ni5 ni5Var = qfbVar.m1;
                        if (ni5Var != null) {
                            ni5Var.f(true);
                        }
                        ni5 ni5Var2 = qfbVar.n1;
                        if (ni5Var2 != null) {
                            ni5Var2.f(true);
                        }
                        ni5 ni5Var3 = qfbVar.X0;
                        if (ni5Var3 != null) {
                            ni5Var3.f(true);
                        }
                        qfbVar.B0.o(null);
                        qfbVar.B0.b();
                        qfbVar.J0.setSelected((kl2) null);
                        veb vebVar3 = qfbVar.C0;
                        if (vebVar3 != null) {
                            vebVar3.recordHevc = !qfbVar.B0.i();
                        }
                    }
                    qfbVar.J0.a(false, true);
                    qfbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                i99 i99Var3 = qfbVar.P0;
                i99Var3.o0 = f3.floatValue();
                i99Var3.invalidate();
                i99 i99Var4 = qfbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                i99Var4.setVisibility(i);
                qfbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                d51 d51Var = qfbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                d51Var.setVisibility(i7);
                qfbVar.Q0.setAlpha(hl.y1(f3.floatValue(), 0.0f, -1.0f));
                qfbVar.Q0.setScaleX(hl.S1(0.8f, 1.0f, hl.y1(f3.floatValue(), 0.0f, -1.0f)));
                qfbVar.Q0.setScaleY(hl.S1(0.8f, 1.0f, hl.y1(f3.floatValue(), 0.0f, -1.0f)));
                qfbVar.Q0.setTranslationY(hl.V1(hl.y1(f3.floatValue(), 0.0f, -1.0f), hl.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    qfbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (qfbVar.L1 != null) {
                    gfb gfbVar = qfbVar.d1;
                    if (!gfbVar.O1) {
                        gfbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            qfbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            qfbVar.l0(0, false, true);
                            ueb uebVar = qfbVar.w1;
                            if (uebVar != null) {
                                uebVar.C0 = false;
                                uebVar.Q0(0);
                                uebVar.C0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            qfbVar.l0(0, false, true);
                            ueb uebVar2 = qfbVar.w1;
                            if (uebVar2 != null) {
                                uebVar2.Q0(2);
                                uebVar2.f2 = true;
                                uebVar2.l0(true);
                                qfbVar.w1.C0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            qfbVar.t();
                            qfbVar.G();
                            ueb uebVar3 = qfbVar.w1;
                            if (uebVar3 != null) {
                                uebVar3.Q0(1);
                                uebVar3.z0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            qfbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            qfbVar.l0(3, false, true);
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
                FrameLayout frameLayout = qfbVar.Z0;
                if (frameLayout != null) {
                    if (qfbVar.h0 == 2) {
                        M = hl.M(68.0f);
                    } else {
                        M = hl.M(64.0f) + (-(hl.M(12.0f) + qfbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                meb mebVar2 = qfbVar.e1;
                if (mebVar2 != null) {
                    int i8 = -(hl.M(24.0f) + qfbVar.d1.getEditTextHeight());
                    hwb hwbVar2 = qfbVar.a1;
                    if (hwbVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = hwbVar2.getContentHeight() - hl.M(5.0f);
                    }
                    mebVar2.setTranslationY(i8 - contentHeight);
                }
                w21 w21Var2 = w21.x;
                if (w21Var2 != null && w21Var2.a == 2) {
                    w21Var2.l();
                }
                if (qfbVar.d1.p0 && (mebVar = qfbVar.e1) != null) {
                    mebVar.d(false, true);
                    return;
                }
                return;
            case 15:
                sdb sdbVar = (sdb) obj;
                zbb zbbVar4 = qfbVar.L1;
                if (zbbVar4 != null) {
                    zbbVar4.E0 = sdbVar;
                }
                ArrayList arrayList3 = qfbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((zbb) obj2).E0 = sdbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                zbb zbbVar5 = qfbVar.L1;
                if (zbbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    zbbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = qfbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((zbb) obj3).v0 = qfbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                zbb zbbVar6 = qfbVar.L1;
                if (zbbVar6 != null) {
                    zbbVar6.w0 = hashSet;
                    ArrayList arrayList5 = qfbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((zbb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                zbb zbbVar7 = qfbVar.L1;
                if (zbbVar7 != null) {
                    Bitmap bitmap3 = zbbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    qfbVar.L1.g0 = bitmap2;
                    udb udbVar2 = qfbVar.r0;
                    if (udbVar2 != null) {
                        udbVar2.P0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                qfbVar.z0 = (sdb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                a6a a6aVar2 = qfbVar.p0;
                qfbVar.y0 = inputPeer2;
                a6aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                a6a a6aVar3 = qfbVar.p0;
                qfbVar.y0 = inputPeer3;
                a6aVar3.set(inputPeer3);
                return;
        }
    }
}
