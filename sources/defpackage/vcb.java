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
public final class vcb implements gfc {
    public final byte a;
    public final jeb b;

    public vcb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        avb avbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        fdb fdbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        t09 t09Var = null;
        int i2 = 0;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                rab rabVar = jebVar.L1;
                if (rabVar != null) {
                    gl.x2(rabVar.g0);
                    jebVar.L1.g0 = bitmap;
                    ocb ocbVar = jebVar.r0;
                    if (ocbVar != null) {
                        ocbVar.P0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rab rabVar2 = (rab) obj;
                jebVar.W(rabVar2, false);
                int i3 = jebVar.c;
                s8b O1 = ce7.s1(i3).O1();
                ej6 ej6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                r8b r8bVar = new r8b(O1, rabVar2);
                boolean z5 = rabVar2.g;
                long j = r8bVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) ej6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        ej6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(rabVar2.f), r8bVar);
                } else {
                    O1.c(j, r8bVar, O1.b, false);
                }
                O1.c(j, r8bVar, O1.c, true);
                if (j != pdc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (fg3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (fg3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = ce7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                r8bVar.d();
                ep7.f(i4).k(328, new Object[0]);
                if (rabVar2.c && !rabVar2.g) {
                    ce7.s1(i3).O1().w.b(rabVar2);
                }
                if (rabVar2.e1 != 0) {
                    ConnectionsManager.getInstance(rabVar2.a).cancelRequest(rabVar2.e1, true);
                    return;
                }
                return;
            case 2:
                t09 t09Var2 = (t09) obj;
                if (jebVar.D0 != null) {
                    mw9 mw9Var = jebVar.E0;
                    if (t09Var2 == null) {
                        str = null;
                    } else {
                        str = t09Var2.a;
                    }
                    mw9Var.setLink(str);
                    xdb xdbVar = jebVar.B0;
                    if (xdbVar != null) {
                        u09 u09Var = xdbVar.c;
                        if (jebVar.E0.E) {
                            t09Var = (t09) jebVar.D0.d;
                        }
                        u09Var.b(t09Var);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                Integer num = (Integer) obj;
                rab rabVar3 = jebVar.L1;
                if (rabVar3 != null) {
                    rabVar3.I0 = num.intValue();
                    ce7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 4:
                g63 g63Var = jebVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                o11 o11Var = new p11(jebVar.b, new oy((byte) 14)).a;
                WindowManager.LayoutParams layout = o11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = jebVar.r.getWidth();
                    layout.y = (int) (jebVar.r.getY() + gl.M(56.0f));
                    p11 p11Var = o11Var.a;
                    p11Var.getWindow().setAttributes(p11Var.b);
                }
                o11Var.setTouchable(true);
                new e31(o11Var, g63Var).G(2131624021, 3, gl.O2(sc6.G(intValue, "StoryPeriodPremium", new Object[0]), pqb.Xc, 0, new tcb(jebVar, (byte) 26), g63Var)).k(true);
                return;
            case 5:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (avbVar = jebVar.a1) != null && avbVar.Q) {
                    avbVar.Q = false;
                    if (avbVar.F && avbVar.h == null) {
                        avbVar.H = true;
                        uub uubVar = avbVar.a;
                        if (uubVar != null) {
                            uubVar.e1(true);
                        }
                    }
                }
                jebVar.Y0.x(2, bool.booleanValue());
                jebVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = jebVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                km8.s(animate, f, 120L);
                w21 w21Var = w21.x;
                if (w21Var != null && w21Var.a == 2) {
                    w21Var.l();
                    return;
                }
                return;
            case 6:
                jebVar.j();
                jebVar.k();
                jebVar.g((Runnable) obj);
                return;
            case 7:
                jl2 jl2Var = (jl2) obj;
                xdb xdbVar2 = jebVar.B0;
                jebVar.A0 = jl2Var;
                xdbVar2.o(jl2Var);
                jebVar.J0.setSelected(jl2Var);
                odb odbVar = jebVar.C0;
                if (odbVar != null) {
                    odbVar.recordHevc = !jebVar.B0.i();
                }
                jebVar.H0.setDrawable(new kl2(jl2Var, false));
                jebVar.c0(jebVar.I0, jebVar.J0.e, true);
                c89 c89Var = jebVar.P0;
                if (jebVar.B0.i()) {
                    f2 = jebVar.B0.getFilledProgress();
                }
                c89Var.e(true, f2);
                wu4 wu4Var = jebVar.N0;
                if (wu4Var != null) {
                    wu4Var.setMultipleOnClick(jebVar.B0.i());
                    jebVar.N0.setMaxCount(Math.min(10, jl2.b() - jebVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 8:
                jebVar.P = true;
                jebVar.p(true);
                gl.e3(new jn0((gfc) obj, (byte) 14), 210L);
                return;
            case 9:
                Integer num2 = (Integer) obj;
                if (!jebVar.Q1 && !jebVar.R1) {
                    int intValue2 = num2.intValue();
                    jebVar.P1 = intValue2;
                    t4a t4aVar = jebVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    t4aVar.a(z2, true);
                    if (jebVar.P1 == 1 && !jebVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jebVar.i0(z3, true);
                    jebVar.R0.a(num2.intValue());
                    c89 c89Var2 = jebVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    c89Var2.o0 = -1.0f;
                    c89Var2.p0 = z4;
                    c89Var2.invalidate();
                    if (num2.intValue() == -1) {
                        odb odbVar2 = jebVar.C0;
                        if (odbVar2 != null && odbVar2.isDual()) {
                            jebVar.C0.toggleDual();
                        }
                        jh5 jh5Var = jebVar.m1;
                        if (jh5Var != null) {
                            jh5Var.f(true);
                        }
                        jh5 jh5Var2 = jebVar.n1;
                        if (jh5Var2 != null) {
                            jh5Var2.f(true);
                        }
                        jh5 jh5Var3 = jebVar.X0;
                        if (jh5Var3 != null) {
                            jh5Var3.f(true);
                        }
                        jebVar.B0.o(null);
                        jebVar.B0.b();
                        jebVar.J0.setSelected((jl2) null);
                        odb odbVar3 = jebVar.C0;
                        if (odbVar3 != null) {
                            odbVar3.recordHevc = !jebVar.B0.i();
                        }
                    }
                    jebVar.J0.a(false, true);
                    jebVar.m0(true);
                    return;
                }
                return;
            case 10:
                Float f3 = (Float) obj;
                c89 c89Var3 = jebVar.P0;
                c89Var3.o0 = f3.floatValue();
                c89Var3.invalidate();
                c89 c89Var4 = jebVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                c89Var4.setVisibility(i);
                jebVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                d51 d51Var = jebVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                d51Var.setVisibility(i7);
                jebVar.Q0.setAlpha(gl.y1(f3.floatValue(), 0.0f, -1.0f));
                jebVar.Q0.setScaleX(gl.S1(0.8f, 1.0f, gl.y1(f3.floatValue(), 0.0f, -1.0f)));
                jebVar.Q0.setScaleY(gl.S1(0.8f, 1.0f, gl.y1(f3.floatValue(), 0.0f, -1.0f)));
                jebVar.Q0.setTranslationY(gl.V1(gl.y1(f3.floatValue(), 0.0f, -1.0f), gl.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    jebVar.d(false);
                    return;
                }
                return;
            case 11:
                Integer num3 = (Integer) obj;
                if (jebVar.L1 != null) {
                    zdb zdbVar = jebVar.d1;
                    if (!zdbVar.O1) {
                        zdbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            jebVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            jebVar.l0(0, false, true);
                            ndb ndbVar = jebVar.w1;
                            if (ndbVar != null) {
                                ndbVar.w0 = false;
                                ndbVar.Q0(0);
                                ndbVar.C0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            jebVar.l0(0, false, true);
                            ndb ndbVar2 = jebVar.w1;
                            if (ndbVar2 != null) {
                                ndbVar2.Q0(2);
                                ndbVar2.Z1 = true;
                                ndbVar2.l0(true);
                                jebVar.w1.w0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            jebVar.t();
                            jebVar.G();
                            ndb ndbVar3 = jebVar.w1;
                            if (ndbVar3 != null) {
                                ndbVar3.Q0(1);
                                ndbVar3.z0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            jebVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            jebVar.l0(3, false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 12:
                Integer num4 = (Integer) obj;
                FrameLayout frameLayout = jebVar.Z0;
                if (frameLayout != null) {
                    if (jebVar.h0 == 2) {
                        M = gl.M(68.0f);
                    } else {
                        M = gl.M(64.0f) + (-(gl.M(12.0f) + jebVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                fdb fdbVar2 = jebVar.e1;
                if (fdbVar2 != null) {
                    int i8 = -(gl.M(24.0f) + jebVar.d1.getEditTextHeight());
                    avb avbVar2 = jebVar.a1;
                    if (avbVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = avbVar2.getContentHeight() - gl.M(5.0f);
                    }
                    fdbVar2.setTranslationY(i8 - contentHeight);
                }
                w21 w21Var2 = w21.x;
                if (w21Var2 != null && w21Var2.a == 2) {
                    w21Var2.l();
                }
                if (jebVar.d1.p0 && (fdbVar = jebVar.e1) != null) {
                    fdbVar.d(false, true);
                    return;
                }
                return;
            case 13:
                mcb mcbVar = (mcb) obj;
                rab rabVar4 = jebVar.L1;
                if (rabVar4 != null) {
                    rabVar4.E0 = mcbVar;
                }
                ArrayList arrayList3 = jebVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((rab) obj2).E0 = mcbVar;
                    }
                    return;
                }
                return;
            case 14:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                rab rabVar5 = jebVar.L1;
                if (rabVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    rabVar5.v0 = inputPeer;
                    ArrayList arrayList4 = jebVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((rab) obj3).v0 = jebVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                HashSet hashSet = (HashSet) obj;
                rab rabVar6 = jebVar.L1;
                if (rabVar6 != null) {
                    rabVar6.w0 = hashSet;
                    ArrayList arrayList5 = jebVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((rab) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                Bitmap bitmap2 = (Bitmap) obj;
                rab rabVar7 = jebVar.L1;
                if (rabVar7 != null) {
                    Bitmap bitmap3 = rabVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    jebVar.L1.g0 = bitmap2;
                    ocb ocbVar2 = jebVar.r0;
                    if (ocbVar2 != null) {
                        ocbVar2.P0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                jebVar.z0 = (mcb) obj;
                return;
            case 18:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                t4a t4aVar2 = jebVar.p0;
                jebVar.y0 = inputPeer2;
                t4aVar2.set(inputPeer2);
                return;
            case 19:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                t4a t4aVar3 = jebVar.p0;
                jebVar.y0 = inputPeer3;
                t4aVar3.set(inputPeer3);
                return;
            case 20:
                nl4 nl4Var = jebVar.s;
                float floatValue = ((Float) obj).floatValue();
                nl4Var.o = floatValue;
                nl4Var.n = nl4.f(floatValue);
                nl4Var.g();
                return;
            default:
                nl4 nl4Var2 = jebVar.s;
                nl4Var2.p = ((Float) obj).floatValue();
                nl4Var2.i();
                return;
        }
    }
}
