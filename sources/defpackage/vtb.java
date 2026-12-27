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
public final class vtb implements qhe {
    public final byte a;
    public final lvb b;

    public vtb(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        owd owdVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        hub hubVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        bg9 bg9Var = null;
        int i2 = 0;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                gt4 gt4Var = lvbVar.s;
                float floatValue = ((Float) obj).floatValue();
                gt4Var.o = floatValue;
                gt4Var.n = gt4.f(floatValue);
                gt4Var.g();
                return;
            case 1:
                gt4 gt4Var2 = lvbVar.s;
                gt4Var2.p = ((Float) obj).floatValue();
                gt4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                urb urbVar = lvbVar.O1;
                if (urbVar != null) {
                    an.A2(urbVar.g0);
                    lvbVar.O1.g0 = bitmap;
                    ptb ptbVar = lvbVar.u0;
                    if (ptbVar != null) {
                        ptbVar.K0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                urb urbVar2 = (urb) obj;
                lvbVar.W(urbVar2, false);
                int i3 = lvbVar.c;
                npb S1 = kq7.w1(i3).S1();
                fv6 fv6Var = S1.e;
                int i4 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                mpb mpbVar = new mpb(S1, urbVar2);
                boolean z5 = urbVar2.g;
                long j = mpbVar.N;
                if (z5) {
                    HashMap hashMap = (HashMap) fv6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        fv6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(urbVar2.f), mpbVar);
                } else {
                    S1.c(j, mpbVar, S1.b, false);
                }
                S1.c(j, mpbVar, S1.c, true);
                if (j != mfe.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (dm3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (dm3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = kq7.w1(i4).C1(j);
                        S1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        S1.Q(j);
                    }
                }
                mpbVar.d();
                e38.f(i4).k(334, new Object[0]);
                if (urbVar2.c && !urbVar2.g) {
                    kq7.w1(i3).S1().w.b(urbVar2);
                }
                if (urbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(urbVar2.a).cancelRequest(urbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                bg9 bg9Var2 = (bg9) obj;
                if (lvbVar.G0 != null) {
                    zba zbaVar = lvbVar.H0;
                    if (bg9Var2 == null) {
                        str = null;
                    } else {
                        str = bg9Var2.a;
                    }
                    zbaVar.setLink(str);
                    avb avbVar = lvbVar.E0;
                    if (avbVar != null) {
                        cg9 cg9Var = avbVar.c;
                        if (lvbVar.H0.H) {
                            bg9Var = (bg9) lvbVar.G0.e;
                        }
                        cg9Var.b(bg9Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                urb urbVar3 = lvbVar.O1;
                if (urbVar3 != null) {
                    urbVar3.I0 = num.intValue();
                    kq7.g1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                ua3 ua3Var = lvbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                i41 i41Var = new j41(lvbVar.b, new d10((byte) 14)).a;
                WindowManager.LayoutParams layout = i41Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = lvbVar.r.getWidth();
                    layout.y = (int) (lvbVar.r.getY() + an.M(56.0f));
                    j41 j41Var = i41Var.a;
                    j41Var.getWindow().setAttributes(j41Var.b);
                }
                i41Var.setTouchable(true);
                new x51(i41Var, ua3Var).G(2131624021, 3, an.S2(qo6.G(intValue, "StoryPeriodPremium", new Object[0]), ord.Rc, 0, new fub(lvbVar, (byte) 1), ua3Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (owdVar = lvbVar.d1) != null && owdVar.T) {
                    owdVar.T = false;
                    if (owdVar.I && owdVar.h == null) {
                        owdVar.K = true;
                        hwd hwdVar = owdVar.a;
                        if (hwdVar != null) {
                            hwdVar.e1(true);
                        }
                    }
                }
                lvbVar.b1.x(2, bool.booleanValue());
                lvbVar.c1.clearAnimation();
                ViewPropertyAnimator animate = lvbVar.c1.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                g19.t(animate, f, 120L);
                q51 q51Var = q51.x;
                if (q51Var != null && q51Var.a == 2) {
                    q51Var.l();
                    return;
                }
                return;
            case 8:
                lvbVar.j();
                lvbVar.k();
                lvbVar.g((Runnable) obj);
                return;
            case 9:
                jp2 jp2Var = (jp2) obj;
                avb avbVar2 = lvbVar.E0;
                lvbVar.D0 = jp2Var;
                avbVar2.o(jp2Var);
                lvbVar.M0.setSelected(jp2Var);
                rub rubVar = lvbVar.F0;
                if (rubVar != null) {
                    rubVar.recordHevc = !lvbVar.E0.i();
                }
                lvbVar.K0.setDrawable(new kp2(jp2Var, false));
                lvbVar.c0(lvbVar.L0, lvbVar.M0.e, true);
                hn9 hn9Var = lvbVar.S0;
                if (lvbVar.E0.i()) {
                    f2 = lvbVar.E0.getFilledProgress();
                }
                hn9Var.e(true, f2);
                k35 k35Var = lvbVar.Q0;
                if (k35Var != null) {
                    k35Var.setMultipleOnClick(lvbVar.E0.i());
                    lvbVar.Q0.setMaxCount(Math.min(10, jp2.b() - lvbVar.E0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                lvbVar.S = true;
                lvbVar.p(true);
                an.i3(new eq0((qhe) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!lvbVar.T1 && !lvbVar.U1) {
                    int intValue2 = num2.intValue();
                    lvbVar.S1 = intValue2;
                    nka nkaVar = lvbVar.s0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nkaVar.a(z2, true);
                    if (lvbVar.S1 == 1 && !lvbVar.M0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    lvbVar.i0(z3, true);
                    lvbVar.U0.a(num2.intValue());
                    hn9 hn9Var2 = lvbVar.S0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    hn9Var2.r0 = -1.0f;
                    hn9Var2.s0 = z4;
                    hn9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        rub rubVar2 = lvbVar.F0;
                        if (rubVar2 != null && rubVar2.isDual()) {
                            lvbVar.F0.toggleDual();
                        }
                        ns5 ns5Var = lvbVar.p1;
                        if (ns5Var != null) {
                            ns5Var.f(true);
                        }
                        ns5 ns5Var2 = lvbVar.q1;
                        if (ns5Var2 != null) {
                            ns5Var2.f(true);
                        }
                        ns5 ns5Var3 = lvbVar.a1;
                        if (ns5Var3 != null) {
                            ns5Var3.f(true);
                        }
                        lvbVar.E0.o(null);
                        lvbVar.E0.b();
                        lvbVar.M0.setSelected((jp2) null);
                        rub rubVar3 = lvbVar.F0;
                        if (rubVar3 != null) {
                            rubVar3.recordHevc = !lvbVar.E0.i();
                        }
                    }
                    lvbVar.M0.a(false, true);
                    lvbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                hn9 hn9Var3 = lvbVar.S0;
                hn9Var3.r0 = f3.floatValue();
                hn9Var3.invalidate();
                hn9 hn9Var4 = lvbVar.S0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                hn9Var4.setVisibility(i);
                lvbVar.S0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                z71 z71Var = lvbVar.T0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                z71Var.setVisibility(i7);
                lvbVar.T0.setAlpha(an.B1(f3.floatValue(), 0.0f, -1.0f));
                lvbVar.T0.setScaleX(an.V1(0.8f, 1.0f, an.B1(f3.floatValue(), 0.0f, -1.0f)));
                lvbVar.T0.setScaleY(an.V1(0.8f, 1.0f, an.B1(f3.floatValue(), 0.0f, -1.0f)));
                lvbVar.T0.setTranslationY(an.Y1(an.B1(f3.floatValue(), 0.0f, -1.0f), an.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    lvbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (lvbVar.O1 != null) {
                    cvb cvbVar = lvbVar.g1;
                    if (!cvbVar.R1) {
                        cvbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            lvbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            lvbVar.l0(0, false, true);
                            qub qubVar = lvbVar.z1;
                            if (qubVar != null) {
                                qubVar.q0 = false;
                                qubVar.L0(0);
                                qubVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            lvbVar.l0(0, false, true);
                            qub qubVar2 = lvbVar.z1;
                            if (qubVar2 != null) {
                                qubVar2.L0(2);
                                qubVar2.V1 = true;
                                qubVar2.f0(true);
                                lvbVar.z1.q0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            lvbVar.t();
                            lvbVar.G();
                            qub qubVar3 = lvbVar.z1;
                            if (qubVar3 != null) {
                                qubVar3.L0(1);
                                qubVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            lvbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            lvbVar.l0(3, false, true);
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
                FrameLayout frameLayout = lvbVar.c1;
                if (frameLayout != null) {
                    if (lvbVar.k0 == 2) {
                        M = an.M(68.0f);
                    } else {
                        M = an.M(64.0f) + (-(an.M(12.0f) + lvbVar.g1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                hub hubVar2 = lvbVar.h1;
                if (hubVar2 != null) {
                    int i8 = -(an.M(24.0f) + lvbVar.g1.getEditTextHeight());
                    owd owdVar2 = lvbVar.d1;
                    if (owdVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = owdVar2.getContentHeight() - an.M(5.0f);
                    }
                    hubVar2.setTranslationY(i8 - contentHeight);
                }
                q51 q51Var2 = q51.x;
                if (q51Var2 != null && q51Var2.a == 2) {
                    q51Var2.l();
                }
                if (lvbVar.g1.s0 && (hubVar = lvbVar.h1) != null) {
                    hubVar.d(false, true);
                    return;
                }
                return;
            case 15:
                ntb ntbVar = (ntb) obj;
                urb urbVar4 = lvbVar.O1;
                if (urbVar4 != null) {
                    urbVar4.E0 = ntbVar;
                }
                ArrayList arrayList3 = lvbVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((urb) obj2).E0 = ntbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                urb urbVar5 = lvbVar.O1;
                if (urbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    urbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = lvbVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((urb) obj3).v0 = lvbVar.O1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                urb urbVar6 = lvbVar.O1;
                if (urbVar6 != null) {
                    urbVar6.w0 = hashSet;
                    ArrayList arrayList5 = lvbVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((urb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                urb urbVar7 = lvbVar.O1;
                if (urbVar7 != null) {
                    Bitmap bitmap3 = urbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    lvbVar.O1.g0 = bitmap2;
                    ptb ptbVar2 = lvbVar.u0;
                    if (ptbVar2 != null) {
                        ptbVar2.K0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                lvbVar.C0 = (ntb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                nka nkaVar2 = lvbVar.s0;
                lvbVar.B0 = inputPeer2;
                nkaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                nka nkaVar3 = lvbVar.s0;
                lvbVar.B0 = inputPeer3;
                nkaVar3.set(inputPeer3);
                return;
        }
    }
}
