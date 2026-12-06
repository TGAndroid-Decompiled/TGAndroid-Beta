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
public final class vhb implements mkc {
    public final byte a;
    public final kjb b;

    public vhb(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        e0c e0cVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        gib gibVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        p59 p59Var = null;
        int i2 = 0;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                un4 un4Var = kjbVar.s;
                float floatValue = ((Float) obj).floatValue();
                un4Var.o = floatValue;
                un4Var.n = un4.f(floatValue);
                un4Var.g();
                return;
            case 1:
                un4 un4Var2 = kjbVar.s;
                un4Var2.p = ((Float) obj).floatValue();
                un4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                ufb ufbVar = kjbVar.L1;
                if (ufbVar != null) {
                    ul.y2(ufbVar.g0);
                    kjbVar.L1.g0 = bitmap;
                    ohb ohbVar = kjbVar.r0;
                    if (ohbVar != null) {
                        ohbVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ufb ufbVar2 = (ufb) obj;
                kjbVar.W(ufbVar2, false);
                int i3 = kjbVar.c;
                vdb O1 = qh7.s1(i3).O1();
                qm6 qm6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                udb udbVar = new udb(O1, ufbVar2);
                boolean z5 = ufbVar2.g;
                long j = udbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) qm6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        qm6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(ufbVar2.f), udbVar);
                } else {
                    O1.c(j, udbVar, O1.b, false);
                }
                O1.c(j, udbVar, O1.c, true);
                if (j != uic.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (ai3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (ai3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = qh7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                udbVar.d();
                yt7.f(i4).k(330, new Object[0]);
                if (ufbVar2.c && !ufbVar2.g) {
                    qh7.s1(i3).O1().w.b(ufbVar2);
                }
                if (ufbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(ufbVar2.a).cancelRequest(ufbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                p59 p59Var2 = (p59) obj;
                if (kjbVar.D0 != null) {
                    f1a f1aVar = kjbVar.E0;
                    if (p59Var2 == null) {
                        str = null;
                    } else {
                        str = p59Var2.a;
                    }
                    f1aVar.setLink(str);
                    yib yibVar = kjbVar.B0;
                    if (yibVar != null) {
                        q59 q59Var = yibVar.c;
                        if (kjbVar.E0.E) {
                            p59Var = (p59) kjbVar.D0.e;
                        }
                        q59Var.b(p59Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                ufb ufbVar3 = kjbVar.L1;
                if (ufbVar3 != null) {
                    ufbVar3.I0 = num.intValue();
                    qh7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                b83 b83Var = kjbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                r21 r21Var = new s21(kjbVar.b, new tz((byte) 15)).a;
                WindowManager.LayoutParams layout = r21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = kjbVar.r.getWidth();
                    layout.y = (int) (kjbVar.r.getY() + ul.M(56.0f));
                    s21 s21Var = r21Var.a;
                    s21Var.getWindow().setAttributes(s21Var.b);
                }
                r21Var.setTouchable(true);
                new h41(r21Var, b83Var).G(2131624021, 3, ul.P2(fg6.G(intValue, "StoryPeriodPremium", new Object[0]), svb.Xc, 0, new eib(kjbVar, (byte) 2), b83Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (e0cVar = kjbVar.a1) != null && e0cVar.Q) {
                    e0cVar.Q = false;
                    if (e0cVar.F && e0cVar.h == null) {
                        e0cVar.H = true;
                        yzb yzbVar = e0cVar.a;
                        if (yzbVar != null) {
                            yzbVar.b1(true);
                        }
                    }
                }
                kjbVar.Y0.x(2, bool.booleanValue());
                kjbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = kjbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                er8.s(animate, f, 120L);
                z31 z31Var = z31.x;
                if (z31Var != null && z31Var.a == 2) {
                    z31Var.l();
                    return;
                }
                return;
            case 8:
                kjbVar.j();
                kjbVar.k();
                kjbVar.g((Runnable) obj);
                return;
            case 9:
                vm2 vm2Var = (vm2) obj;
                yib yibVar2 = kjbVar.B0;
                kjbVar.A0 = vm2Var;
                yibVar2.o(vm2Var);
                kjbVar.J0.setSelected(vm2Var);
                pib pibVar = kjbVar.C0;
                if (pibVar != null) {
                    pibVar.recordHevc = !kjbVar.B0.i();
                }
                kjbVar.H0.setDrawable(new wm2(vm2Var, false));
                kjbVar.c0(kjbVar.I0, kjbVar.J0.e, true);
                uc9 uc9Var = kjbVar.P0;
                if (kjbVar.B0.i()) {
                    f2 = kjbVar.B0.getFilledProgress();
                }
                uc9Var.e(true, f2);
                px4 px4Var = kjbVar.N0;
                if (px4Var != null) {
                    px4Var.setMultipleOnClick(kjbVar.B0.i());
                    kjbVar.N0.setMaxCount(Math.min(10, vm2.b() - kjbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                kjbVar.P = true;
                kjbVar.p(true);
                ul.f3(new mo0((mkc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!kjbVar.Q1 && !kjbVar.R1) {
                    int intValue2 = num2.intValue();
                    kjbVar.P1 = intValue2;
                    l9a l9aVar = kjbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    l9aVar.a(z2, true);
                    if (kjbVar.P1 == 1 && !kjbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    kjbVar.i0(z3, true);
                    kjbVar.R0.a(num2.intValue());
                    uc9 uc9Var2 = kjbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    uc9Var2.o0 = -1.0f;
                    uc9Var2.p0 = z4;
                    uc9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        pib pibVar2 = kjbVar.C0;
                        if (pibVar2 != null && pibVar2.isDual()) {
                            kjbVar.C0.toggleDual();
                        }
                        uk5 uk5Var = kjbVar.m1;
                        if (uk5Var != null) {
                            uk5Var.f(true);
                        }
                        uk5 uk5Var2 = kjbVar.n1;
                        if (uk5Var2 != null) {
                            uk5Var2.f(true);
                        }
                        uk5 uk5Var3 = kjbVar.X0;
                        if (uk5Var3 != null) {
                            uk5Var3.f(true);
                        }
                        kjbVar.B0.o(null);
                        kjbVar.B0.b();
                        kjbVar.J0.setSelected((vm2) null);
                        pib pibVar3 = kjbVar.C0;
                        if (pibVar3 != null) {
                            pibVar3.recordHevc = !kjbVar.B0.i();
                        }
                    }
                    kjbVar.J0.a(false, true);
                    kjbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                uc9 uc9Var3 = kjbVar.P0;
                uc9Var3.o0 = f3.floatValue();
                uc9Var3.invalidate();
                uc9 uc9Var4 = kjbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                uc9Var4.setVisibility(i);
                kjbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                g61 g61Var = kjbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                g61Var.setVisibility(i7);
                kjbVar.Q0.setAlpha(ul.z1(f3.floatValue(), 0.0f, -1.0f));
                kjbVar.Q0.setScaleX(ul.T1(0.8f, 1.0f, ul.z1(f3.floatValue(), 0.0f, -1.0f)));
                kjbVar.Q0.setScaleY(ul.T1(0.8f, 1.0f, ul.z1(f3.floatValue(), 0.0f, -1.0f)));
                kjbVar.Q0.setTranslationY(ul.W1(ul.z1(f3.floatValue(), 0.0f, -1.0f), ul.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    kjbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (kjbVar.L1 != null) {
                    ajb ajbVar = kjbVar.d1;
                    if (!ajbVar.O1) {
                        ajbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            kjbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            kjbVar.l0(0, false, true);
                            oib oibVar = kjbVar.w1;
                            if (oibVar != null) {
                                oibVar.m0 = false;
                                oibVar.L0(0);
                                oibVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            kjbVar.l0(0, false, true);
                            oib oibVar2 = kjbVar.w1;
                            if (oibVar2 != null) {
                                oibVar2.L0(2);
                                oibVar2.P1 = true;
                                oibVar2.f0(true);
                                kjbVar.w1.m0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            kjbVar.t();
                            kjbVar.G();
                            oib oibVar3 = kjbVar.w1;
                            if (oibVar3 != null) {
                                oibVar3.L0(1);
                                oibVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            kjbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            kjbVar.l0(3, false, true);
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
                FrameLayout frameLayout = kjbVar.Z0;
                if (frameLayout != null) {
                    if (kjbVar.h0 == 2) {
                        M = ul.M(68.0f);
                    } else {
                        M = ul.M(64.0f) + (-(ul.M(12.0f) + kjbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                gib gibVar2 = kjbVar.e1;
                if (gibVar2 != null) {
                    int i8 = -(ul.M(24.0f) + kjbVar.d1.getEditTextHeight());
                    e0c e0cVar2 = kjbVar.a1;
                    if (e0cVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = e0cVar2.getContentHeight() - ul.M(5.0f);
                    }
                    gibVar2.setTranslationY(i8 - contentHeight);
                }
                z31 z31Var2 = z31.x;
                if (z31Var2 != null && z31Var2.a == 2) {
                    z31Var2.l();
                }
                if (kjbVar.d1.p0 && (gibVar = kjbVar.e1) != null) {
                    gibVar.d(false, true);
                    return;
                }
                return;
            case 15:
                mhb mhbVar = (mhb) obj;
                ufb ufbVar4 = kjbVar.L1;
                if (ufbVar4 != null) {
                    ufbVar4.E0 = mhbVar;
                }
                ArrayList arrayList3 = kjbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((ufb) obj2).E0 = mhbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ufb ufbVar5 = kjbVar.L1;
                if (ufbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    ufbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = kjbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((ufb) obj3).v0 = kjbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                ufb ufbVar6 = kjbVar.L1;
                if (ufbVar6 != null) {
                    ufbVar6.w0 = hashSet;
                    ArrayList arrayList5 = kjbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((ufb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                ufb ufbVar7 = kjbVar.L1;
                if (ufbVar7 != null) {
                    Bitmap bitmap3 = ufbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    kjbVar.L1.g0 = bitmap2;
                    ohb ohbVar2 = kjbVar.r0;
                    if (ohbVar2 != null) {
                        ohbVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                kjbVar.z0 = (mhb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                l9a l9aVar2 = kjbVar.p0;
                kjbVar.y0 = inputPeer2;
                l9aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                l9a l9aVar3 = kjbVar.p0;
                kjbVar.y0 = inputPeer3;
                l9aVar3.set(inputPeer3);
                return;
        }
    }
}
