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
public final class hkb implements zmc {
    public final byte a;
    public final xlb b;

    public hkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        u2c u2cVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        tkb tkbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        r79 r79Var = null;
        int i2 = 0;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                po4 po4Var = xlbVar.s;
                float floatValue = ((Float) obj).floatValue();
                po4Var.o = floatValue;
                po4Var.n = po4.f(floatValue);
                po4Var.g();
                return;
            case 1:
                po4 po4Var2 = xlbVar.s;
                po4Var2.p = ((Float) obj).floatValue();
                po4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                gib gibVar = xlbVar.L1;
                if (gibVar != null) {
                    bm.z2(gibVar.g0);
                    xlbVar.L1.g0 = bitmap;
                    bkb bkbVar = xlbVar.r0;
                    if (bkbVar != null) {
                        bkbVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gib gibVar2 = (gib) obj;
                xlbVar.W(gibVar2, false);
                int i3 = xlbVar.c;
                cgb O1 = mj7.s1(i3).O1();
                uo6 uo6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                bgb bgbVar = new bgb(O1, gibVar2);
                boolean z5 = gibVar2.g;
                long j = bgbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) uo6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        uo6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(gibVar2.f), bgbVar);
                } else {
                    O1.c(j, bgbVar, O1.b, false);
                }
                O1.c(j, bgbVar, O1.c, true);
                if (j != glc.h(i4).n) {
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
                        tL_peerStories.peer = mj7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                bgbVar.d();
                sv7.f(i4).k(330, new Object[0]);
                if (gibVar2.c && !gibVar2.g) {
                    mj7.s1(i3).O1().w.b(gibVar2);
                }
                if (gibVar2.e1 != 0) {
                    ConnectionsManager.getInstance(gibVar2.a).cancelRequest(gibVar2.e1, true);
                    return;
                }
                return;
            case 4:
                r79 r79Var2 = (r79) obj;
                if (xlbVar.D0 != null) {
                    b3a b3aVar = xlbVar.E0;
                    if (r79Var2 == null) {
                        str = null;
                    } else {
                        str = r79Var2.a;
                    }
                    b3aVar.setLink(str);
                    llb llbVar = xlbVar.B0;
                    if (llbVar != null) {
                        s79 s79Var = llbVar.c;
                        if (xlbVar.E0.E) {
                            r79Var = (r79) xlbVar.D0.d;
                        }
                        s79Var.b(r79Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                gib gibVar3 = xlbVar.L1;
                if (gibVar3 != null) {
                    gibVar3.I0 = num.intValue();
                    mj7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                s83 s83Var = xlbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(xlbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = xlbVar.r.getWidth();
                    layout.y = (int) (xlbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, s83Var).G(2131624021, 3, bm.Q2(ii6.G(intValue, "StoryPeriodPremium", new Object[0]), eyb.Rc, 0, new rkb(xlbVar, (byte) 1), s83Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (u2cVar = xlbVar.a1) != null && u2cVar.Q) {
                    u2cVar.Q = false;
                    if (u2cVar.F && u2cVar.h == null) {
                        u2cVar.H = true;
                        o2c o2cVar = u2cVar.a;
                        if (o2cVar != null) {
                            o2cVar.Q(true);
                        }
                    }
                }
                xlbVar.Y0.x(2, bool.booleanValue());
                xlbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = xlbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                dt8.t(animate, f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    return;
                }
                return;
            case 8:
                xlbVar.j();
                xlbVar.k();
                xlbVar.g((Runnable) obj);
                return;
            case 9:
                mn2 mn2Var = (mn2) obj;
                llb llbVar2 = xlbVar.B0;
                xlbVar.A0 = mn2Var;
                llbVar2.o(mn2Var);
                xlbVar.J0.setSelected(mn2Var);
                clb clbVar = xlbVar.C0;
                if (clbVar != null) {
                    clbVar.recordHevc = !xlbVar.B0.i();
                }
                xlbVar.H0.setDrawable(new nn2(mn2Var, false));
                xlbVar.c0(xlbVar.I0, xlbVar.J0.e, true);
                we9 we9Var = xlbVar.P0;
                if (xlbVar.B0.i()) {
                    f2 = xlbVar.B0.getFilledProgress();
                }
                we9Var.e(true, f2);
                iy4 iy4Var = xlbVar.N0;
                if (iy4Var != null) {
                    iy4Var.setMultipleOnClick(xlbVar.B0.i());
                    xlbVar.N0.setMaxCount(Math.min(10, mn2.b() - xlbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                xlbVar.P = true;
                xlbVar.p(true);
                bm.g3(new so0((zmc) obj, (byte) 13), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!xlbVar.Q1 && !xlbVar.R1) {
                    int intValue2 = num2.intValue();
                    xlbVar.P1 = intValue2;
                    hba hbaVar = xlbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hbaVar.a(z2, true);
                    if (xlbVar.P1 == 1 && !xlbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    xlbVar.i0(z3, true);
                    xlbVar.R0.a(num2.intValue());
                    we9 we9Var2 = xlbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    we9Var2.o0 = -1.0f;
                    we9Var2.p0 = z4;
                    we9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        clb clbVar2 = xlbVar.C0;
                        if (clbVar2 != null && clbVar2.isDual()) {
                            xlbVar.C0.toggleDual();
                        }
                        vm5 vm5Var = xlbVar.m1;
                        if (vm5Var != null) {
                            vm5Var.f(true);
                        }
                        vm5 vm5Var2 = xlbVar.n1;
                        if (vm5Var2 != null) {
                            vm5Var2.f(true);
                        }
                        vm5 vm5Var3 = xlbVar.X0;
                        if (vm5Var3 != null) {
                            vm5Var3.f(true);
                        }
                        xlbVar.B0.o(null);
                        xlbVar.B0.b();
                        xlbVar.J0.setSelected((mn2) null);
                        clb clbVar3 = xlbVar.C0;
                        if (clbVar3 != null) {
                            clbVar3.recordHevc = !xlbVar.B0.i();
                        }
                    }
                    xlbVar.J0.a(false, true);
                    xlbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                we9 we9Var3 = xlbVar.P0;
                we9Var3.o0 = f3.floatValue();
                we9Var3.invalidate();
                we9 we9Var4 = xlbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                we9Var4.setVisibility(i);
                xlbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                o61 o61Var = xlbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                o61Var.setVisibility(i7);
                xlbVar.Q0.setAlpha(bm.A1(f3.floatValue(), 0.0f, -1.0f));
                xlbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f3.floatValue(), 0.0f, -1.0f)));
                xlbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f3.floatValue(), 0.0f, -1.0f)));
                xlbVar.Q0.setTranslationY(bm.X1(bm.A1(f3.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    xlbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (xlbVar.L1 != null) {
                    nlb nlbVar = xlbVar.d1;
                    if (!nlbVar.O1) {
                        nlbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            xlbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            xlbVar.l0(0, false, true);
                            blb blbVar = xlbVar.w1;
                            if (blbVar != null) {
                                blbVar.n0 = false;
                                blbVar.L0(0);
                                blbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            xlbVar.l0(0, false, true);
                            blb blbVar2 = xlbVar.w1;
                            if (blbVar2 != null) {
                                blbVar2.L0(2);
                                blbVar2.Q1 = true;
                                blbVar2.f0(true);
                                xlbVar.w1.n0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            xlbVar.t();
                            xlbVar.G();
                            blb blbVar3 = xlbVar.w1;
                            if (blbVar3 != null) {
                                blbVar3.L0(1);
                                blbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            xlbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            xlbVar.l0(3, false, true);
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
                FrameLayout frameLayout = xlbVar.Z0;
                if (frameLayout != null) {
                    if (xlbVar.h0 == 2) {
                        M = bm.M(68.0f);
                    } else {
                        M = bm.M(64.0f) + (-(bm.M(12.0f) + xlbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                tkb tkbVar2 = xlbVar.e1;
                if (tkbVar2 != null) {
                    int i8 = -(bm.M(24.0f) + xlbVar.d1.getEditTextHeight());
                    u2c u2cVar2 = xlbVar.a1;
                    if (u2cVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = u2cVar2.getContentHeight() - bm.M(5.0f);
                    }
                    tkbVar2.setTranslationY(i8 - contentHeight);
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (xlbVar.d1.p0 && (tkbVar = xlbVar.e1) != null) {
                    tkbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                zjb zjbVar = (zjb) obj;
                gib gibVar4 = xlbVar.L1;
                if (gibVar4 != null) {
                    gibVar4.E0 = zjbVar;
                }
                ArrayList arrayList3 = xlbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((gib) obj2).E0 = zjbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                gib gibVar5 = xlbVar.L1;
                if (gibVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    gibVar5.v0 = inputPeer;
                    ArrayList arrayList4 = xlbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((gib) obj3).v0 = xlbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                gib gibVar6 = xlbVar.L1;
                if (gibVar6 != null) {
                    gibVar6.w0 = hashSet;
                    ArrayList arrayList5 = xlbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((gib) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                gib gibVar7 = xlbVar.L1;
                if (gibVar7 != null) {
                    Bitmap bitmap3 = gibVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    xlbVar.L1.g0 = bitmap2;
                    bkb bkbVar2 = xlbVar.r0;
                    if (bkbVar2 != null) {
                        bkbVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                xlbVar.z0 = (zjb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                hba hbaVar2 = xlbVar.p0;
                xlbVar.y0 = inputPeer2;
                hbaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                hba hbaVar3 = xlbVar.p0;
                xlbVar.y0 = inputPeer3;
                hbaVar3.set(inputPeer3);
                return;
        }
    }
}
