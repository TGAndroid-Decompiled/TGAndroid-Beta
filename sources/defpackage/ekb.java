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
public final class ekb implements xmc {
    public final byte a;
    public final ulb b;

    public ekb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        s2c s2cVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        qkb qkbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        q79 q79Var = null;
        int i2 = 0;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                oo4 oo4Var = ulbVar.s;
                float floatValue = ((Float) obj).floatValue();
                oo4Var.o = floatValue;
                oo4Var.n = oo4.f(floatValue);
                oo4Var.g();
                return;
            case 1:
                oo4 oo4Var2 = ulbVar.s;
                oo4Var2.p = ((Float) obj).floatValue();
                oo4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                dib dibVar = ulbVar.L1;
                if (dibVar != null) {
                    bm.z2(dibVar.g0);
                    ulbVar.L1.g0 = bitmap;
                    yjb yjbVar = ulbVar.r0;
                    if (yjbVar != null) {
                        yjbVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dib dibVar2 = (dib) obj;
                ulbVar.W(dibVar2, false);
                int i3 = ulbVar.c;
                bgb O1 = lj7.s1(i3).O1();
                to6 to6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                agb agbVar = new agb(O1, dibVar2);
                boolean z5 = dibVar2.g;
                long j = agbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) to6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        to6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(dibVar2.f), agbVar);
                } else {
                    O1.c(j, agbVar, O1.b, false);
                }
                O1.c(j, agbVar, O1.c, true);
                if (j != dlc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (si3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (si3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = lj7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                agbVar.d();
                rv7.f(i4).k(330, new Object[0]);
                if (dibVar2.c && !dibVar2.g) {
                    lj7.s1(i3).O1().w.b(dibVar2);
                }
                if (dibVar2.e1 != 0) {
                    ConnectionsManager.getInstance(dibVar2.a).cancelRequest(dibVar2.e1, true);
                    return;
                }
                return;
            case 4:
                q79 q79Var2 = (q79) obj;
                if (ulbVar.D0 != null) {
                    a3a a3aVar = ulbVar.E0;
                    if (q79Var2 == null) {
                        str = null;
                    } else {
                        str = q79Var2.a;
                    }
                    a3aVar.setLink(str);
                    ilb ilbVar = ulbVar.B0;
                    if (ilbVar != null) {
                        r79 r79Var = ilbVar.c;
                        if (ulbVar.E0.E) {
                            q79Var = (q79) ulbVar.D0.d;
                        }
                        r79Var.b(q79Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                dib dibVar3 = ulbVar.L1;
                if (dibVar3 != null) {
                    dibVar3.I0 = num.intValue();
                    lj7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                s83 s83Var = ulbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(ulbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = ulbVar.r.getWidth();
                    layout.y = (int) (ulbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, s83Var).G(2131624021, 3, bm.Q2(hi6.G(intValue, "StoryPeriodPremium", new Object[0]), cyb.Rc, 0, new okb(ulbVar, (byte) 1), s83Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (s2cVar = ulbVar.a1) != null && s2cVar.Q) {
                    s2cVar.Q = false;
                    if (s2cVar.F && s2cVar.h == null) {
                        s2cVar.H = true;
                        m2c m2cVar = s2cVar.a;
                        if (m2cVar != null) {
                            m2cVar.Q(true);
                        }
                    }
                }
                ulbVar.Y0.x(2, bool.booleanValue());
                ulbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = ulbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                ct8.t(animate, f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    return;
                }
                return;
            case 8:
                ulbVar.j();
                ulbVar.k();
                ulbVar.g((Runnable) obj);
                return;
            case 9:
                mn2 mn2Var = (mn2) obj;
                ilb ilbVar2 = ulbVar.B0;
                ulbVar.A0 = mn2Var;
                ilbVar2.o(mn2Var);
                ulbVar.J0.setSelected(mn2Var);
                zkb zkbVar = ulbVar.C0;
                if (zkbVar != null) {
                    zkbVar.recordHevc = !ulbVar.B0.i();
                }
                ulbVar.H0.setDrawable(new nn2(mn2Var, false));
                ulbVar.c0(ulbVar.I0, ulbVar.J0.e, true);
                ve9 ve9Var = ulbVar.P0;
                if (ulbVar.B0.i()) {
                    f2 = ulbVar.B0.getFilledProgress();
                }
                ve9Var.e(true, f2);
                hy4 hy4Var = ulbVar.N0;
                if (hy4Var != null) {
                    hy4Var.setMultipleOnClick(ulbVar.B0.i());
                    ulbVar.N0.setMaxCount(Math.min(10, mn2.b() - ulbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                ulbVar.P = true;
                ulbVar.p(true);
                bm.g3(new so0((xmc) obj, (byte) 13), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!ulbVar.Q1 && !ulbVar.R1) {
                    int intValue2 = num2.intValue();
                    ulbVar.P1 = intValue2;
                    gba gbaVar = ulbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    gbaVar.a(z2, true);
                    if (ulbVar.P1 == 1 && !ulbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ulbVar.i0(z3, true);
                    ulbVar.R0.a(num2.intValue());
                    ve9 ve9Var2 = ulbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ve9Var2.o0 = -1.0f;
                    ve9Var2.p0 = z4;
                    ve9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        zkb zkbVar2 = ulbVar.C0;
                        if (zkbVar2 != null && zkbVar2.isDual()) {
                            ulbVar.C0.toggleDual();
                        }
                        um5 um5Var = ulbVar.m1;
                        if (um5Var != null) {
                            um5Var.f(true);
                        }
                        um5 um5Var2 = ulbVar.n1;
                        if (um5Var2 != null) {
                            um5Var2.f(true);
                        }
                        um5 um5Var3 = ulbVar.X0;
                        if (um5Var3 != null) {
                            um5Var3.f(true);
                        }
                        ulbVar.B0.o(null);
                        ulbVar.B0.b();
                        ulbVar.J0.setSelected((mn2) null);
                        zkb zkbVar3 = ulbVar.C0;
                        if (zkbVar3 != null) {
                            zkbVar3.recordHevc = !ulbVar.B0.i();
                        }
                    }
                    ulbVar.J0.a(false, true);
                    ulbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                ve9 ve9Var3 = ulbVar.P0;
                ve9Var3.o0 = f3.floatValue();
                ve9Var3.invalidate();
                ve9 ve9Var4 = ulbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                ve9Var4.setVisibility(i);
                ulbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                o61 o61Var = ulbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                o61Var.setVisibility(i7);
                ulbVar.Q0.setAlpha(bm.A1(f3.floatValue(), 0.0f, -1.0f));
                ulbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f3.floatValue(), 0.0f, -1.0f)));
                ulbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f3.floatValue(), 0.0f, -1.0f)));
                ulbVar.Q0.setTranslationY(bm.X1(bm.A1(f3.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    ulbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (ulbVar.L1 != null) {
                    klb klbVar = ulbVar.d1;
                    if (!klbVar.O1) {
                        klbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            ulbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            ulbVar.l0(0, false, true);
                            ykb ykbVar = ulbVar.w1;
                            if (ykbVar != null) {
                                ykbVar.n0 = false;
                                ykbVar.L0(0);
                                ykbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            ulbVar.l0(0, false, true);
                            ykb ykbVar2 = ulbVar.w1;
                            if (ykbVar2 != null) {
                                ykbVar2.L0(2);
                                ykbVar2.Q1 = true;
                                ykbVar2.f0(true);
                                ulbVar.w1.n0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            ulbVar.t();
                            ulbVar.G();
                            ykb ykbVar3 = ulbVar.w1;
                            if (ykbVar3 != null) {
                                ykbVar3.L0(1);
                                ykbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            ulbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            ulbVar.l0(3, false, true);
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
                FrameLayout frameLayout = ulbVar.Z0;
                if (frameLayout != null) {
                    if (ulbVar.h0 == 2) {
                        M = bm.M(68.0f);
                    } else {
                        M = bm.M(64.0f) + (-(bm.M(12.0f) + ulbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                qkb qkbVar2 = ulbVar.e1;
                if (qkbVar2 != null) {
                    int i8 = -(bm.M(24.0f) + ulbVar.d1.getEditTextHeight());
                    s2c s2cVar2 = ulbVar.a1;
                    if (s2cVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = s2cVar2.getContentHeight() - bm.M(5.0f);
                    }
                    qkbVar2.setTranslationY(i8 - contentHeight);
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (ulbVar.d1.p0 && (qkbVar = ulbVar.e1) != null) {
                    qkbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                wjb wjbVar = (wjb) obj;
                dib dibVar4 = ulbVar.L1;
                if (dibVar4 != null) {
                    dibVar4.E0 = wjbVar;
                }
                ArrayList arrayList3 = ulbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((dib) obj2).E0 = wjbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                dib dibVar5 = ulbVar.L1;
                if (dibVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    dibVar5.v0 = inputPeer;
                    ArrayList arrayList4 = ulbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((dib) obj3).v0 = ulbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                dib dibVar6 = ulbVar.L1;
                if (dibVar6 != null) {
                    dibVar6.w0 = hashSet;
                    ArrayList arrayList5 = ulbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((dib) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                dib dibVar7 = ulbVar.L1;
                if (dibVar7 != null) {
                    Bitmap bitmap3 = dibVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    ulbVar.L1.g0 = bitmap2;
                    yjb yjbVar2 = ulbVar.r0;
                    if (yjbVar2 != null) {
                        yjbVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ulbVar.z0 = (wjb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                gba gbaVar2 = ulbVar.p0;
                ulbVar.y0 = inputPeer2;
                gbaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                gba gbaVar3 = ulbVar.p0;
                ulbVar.y0 = inputPeer3;
                gbaVar3.set(inputPeer3);
                return;
        }
    }
}
