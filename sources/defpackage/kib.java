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
public final class kib implements xkc {
    public final byte a;
    public final bkb b;

    public kib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        t0c t0cVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        xib xibVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        m69 m69Var = null;
        int i2 = 0;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                yn4 yn4Var = bkbVar.s;
                float floatValue = ((Float) obj).floatValue();
                yn4Var.o = floatValue;
                yn4Var.n = yn4.f(floatValue);
                yn4Var.g();
                return;
            case 1:
                yn4 yn4Var2 = bkbVar.s;
                yn4Var2.p = ((Float) obj).floatValue();
                yn4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                kgb kgbVar = bkbVar.L1;
                if (kgbVar != null) {
                    am.z2(kgbVar.g0);
                    bkbVar.L1.g0 = bitmap;
                    eib eibVar = bkbVar.r0;
                    if (eibVar != null) {
                        eibVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                kgb kgbVar2 = (kgb) obj;
                bkbVar.W(kgbVar2, false);
                int i3 = bkbVar.c;
                meb O1 = li7.s1(i3).O1();
                vn6 vn6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                leb lebVar = new leb(O1, kgbVar2);
                boolean z5 = kgbVar2.g;
                long j = lebVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) vn6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        vn6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(kgbVar2.f), lebVar);
                } else {
                    O1.c(j, lebVar, O1.b, false);
                }
                O1.c(j, lebVar, O1.c, true);
                if (j != djc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (fi3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (fi3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = li7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                lebVar.d();
                ru7.f(i4).k(330, new Object[0]);
                if (kgbVar2.c && !kgbVar2.g) {
                    li7.s1(i3).O1().w.b(kgbVar2);
                }
                if (kgbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(kgbVar2.a).cancelRequest(kgbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                m69 m69Var2 = (m69) obj;
                if (bkbVar.D0 != null) {
                    r1a r1aVar = bkbVar.E0;
                    if (m69Var2 == null) {
                        str = null;
                    } else {
                        str = m69Var2.a;
                    }
                    r1aVar.setLink(str);
                    pjb pjbVar = bkbVar.B0;
                    if (pjbVar != null) {
                        n69 n69Var = pjbVar.c;
                        if (bkbVar.E0.E) {
                            m69Var = (m69) bkbVar.D0.e;
                        }
                        n69Var.b(m69Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                kgb kgbVar3 = bkbVar.L1;
                if (kgbVar3 != null) {
                    kgbVar3.I0 = num.intValue();
                    li7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                e83 e83Var = bkbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(bkbVar.b, new yz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = bkbVar.r.getWidth();
                    layout.y = (int) (bkbVar.r.getY() + am.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, e83Var).G(2131624021, 3, am.Q2(jh6.G(intValue, "StoryPeriodPremium", new Object[0]), jwb.Xc, 0, new vib(bkbVar, (byte) 1), e83Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (t0cVar = bkbVar.a1) != null && t0cVar.Q) {
                    t0cVar.Q = false;
                    if (t0cVar.F && t0cVar.h == null) {
                        t0cVar.H = true;
                        n0c n0cVar = t0cVar.a;
                        if (n0cVar != null) {
                            n0cVar.c1(true);
                        }
                    }
                }
                bkbVar.Y0.x(2, bool.booleanValue());
                bkbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = bkbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                zr8.s(animate, f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    return;
                }
                return;
            case 8:
                bkbVar.j();
                bkbVar.k();
                bkbVar.g((Runnable) obj);
                return;
            case 9:
                an2 an2Var = (an2) obj;
                pjb pjbVar2 = bkbVar.B0;
                bkbVar.A0 = an2Var;
                pjbVar2.o(an2Var);
                bkbVar.J0.setSelected(an2Var);
                gjb gjbVar = bkbVar.C0;
                if (gjbVar != null) {
                    gjbVar.recordHevc = !bkbVar.B0.i();
                }
                bkbVar.H0.setDrawable(new bn2(an2Var, false));
                bkbVar.c0(bkbVar.I0, bkbVar.J0.e, true);
                qd9 qd9Var = bkbVar.P0;
                if (bkbVar.B0.i()) {
                    f2 = bkbVar.B0.getFilledProgress();
                }
                qd9Var.e(true, f2);
                rx4 rx4Var = bkbVar.N0;
                if (rx4Var != null) {
                    rx4Var.setMultipleOnClick(bkbVar.B0.i());
                    bkbVar.N0.setMaxCount(Math.min(10, an2.b() - bkbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                bkbVar.P = true;
                bkbVar.p(true);
                am.g3(new so0((xkc) obj, (byte) 13), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!bkbVar.Q1 && !bkbVar.R1) {
                    int intValue2 = num2.intValue();
                    bkbVar.P1 = intValue2;
                    y9a y9aVar = bkbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    y9aVar.a(z2, true);
                    if (bkbVar.P1 == 1 && !bkbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    bkbVar.i0(z3, true);
                    bkbVar.R0.a(num2.intValue());
                    qd9 qd9Var2 = bkbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    qd9Var2.o0 = -1.0f;
                    qd9Var2.p0 = z4;
                    qd9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        gjb gjbVar2 = bkbVar.C0;
                        if (gjbVar2 != null && gjbVar2.isDual()) {
                            bkbVar.C0.toggleDual();
                        }
                        xl5 xl5Var = bkbVar.m1;
                        if (xl5Var != null) {
                            xl5Var.f(true);
                        }
                        xl5 xl5Var2 = bkbVar.n1;
                        if (xl5Var2 != null) {
                            xl5Var2.f(true);
                        }
                        xl5 xl5Var3 = bkbVar.X0;
                        if (xl5Var3 != null) {
                            xl5Var3.f(true);
                        }
                        bkbVar.B0.o(null);
                        bkbVar.B0.b();
                        bkbVar.J0.setSelected((an2) null);
                        gjb gjbVar3 = bkbVar.C0;
                        if (gjbVar3 != null) {
                            gjbVar3.recordHevc = !bkbVar.B0.i();
                        }
                    }
                    bkbVar.J0.a(false, true);
                    bkbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                qd9 qd9Var3 = bkbVar.P0;
                qd9Var3.o0 = f3.floatValue();
                qd9Var3.invalidate();
                qd9 qd9Var4 = bkbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                qd9Var4.setVisibility(i);
                bkbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                l61 l61Var = bkbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                l61Var.setVisibility(i7);
                bkbVar.Q0.setAlpha(am.A1(f3.floatValue(), 0.0f, -1.0f));
                bkbVar.Q0.setScaleX(am.U1(0.8f, 1.0f, am.A1(f3.floatValue(), 0.0f, -1.0f)));
                bkbVar.Q0.setScaleY(am.U1(0.8f, 1.0f, am.A1(f3.floatValue(), 0.0f, -1.0f)));
                bkbVar.Q0.setTranslationY(am.X1(am.A1(f3.floatValue(), 0.0f, -1.0f), am.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    bkbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (bkbVar.L1 != null) {
                    rjb rjbVar = bkbVar.d1;
                    if (!rjbVar.O1) {
                        rjbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            bkbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            bkbVar.l0(0, false, true);
                            fjb fjbVar = bkbVar.w1;
                            if (fjbVar != null) {
                                fjbVar.m0 = false;
                                fjbVar.L0(0);
                                fjbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            bkbVar.l0(0, false, true);
                            fjb fjbVar2 = bkbVar.w1;
                            if (fjbVar2 != null) {
                                fjbVar2.L0(2);
                                fjbVar2.P1 = true;
                                fjbVar2.f0(true);
                                bkbVar.w1.m0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            bkbVar.t();
                            bkbVar.G();
                            fjb fjbVar3 = bkbVar.w1;
                            if (fjbVar3 != null) {
                                fjbVar3.L0(1);
                                fjbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            bkbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            bkbVar.l0(3, false, true);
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
                FrameLayout frameLayout = bkbVar.Z0;
                if (frameLayout != null) {
                    if (bkbVar.h0 == 2) {
                        M = am.M(68.0f);
                    } else {
                        M = am.M(64.0f) + (-(am.M(12.0f) + bkbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                xib xibVar2 = bkbVar.e1;
                if (xibVar2 != null) {
                    int i8 = -(am.M(24.0f) + bkbVar.d1.getEditTextHeight());
                    t0c t0cVar2 = bkbVar.a1;
                    if (t0cVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = t0cVar2.getContentHeight() - am.M(5.0f);
                    }
                    xibVar2.setTranslationY(i8 - contentHeight);
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (bkbVar.d1.p0 && (xibVar = bkbVar.e1) != null) {
                    xibVar.d(false, true);
                    return;
                }
                return;
            case 15:
                cib cibVar = (cib) obj;
                kgb kgbVar4 = bkbVar.L1;
                if (kgbVar4 != null) {
                    kgbVar4.E0 = cibVar;
                }
                ArrayList arrayList3 = bkbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((kgb) obj2).E0 = cibVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                kgb kgbVar5 = bkbVar.L1;
                if (kgbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    kgbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = bkbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((kgb) obj3).v0 = bkbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                kgb kgbVar6 = bkbVar.L1;
                if (kgbVar6 != null) {
                    kgbVar6.w0 = hashSet;
                    ArrayList arrayList5 = bkbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((kgb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                kgb kgbVar7 = bkbVar.L1;
                if (kgbVar7 != null) {
                    Bitmap bitmap3 = kgbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    bkbVar.L1.g0 = bitmap2;
                    eib eibVar2 = bkbVar.r0;
                    if (eibVar2 != null) {
                        eibVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                bkbVar.z0 = (cib) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                y9a y9aVar2 = bkbVar.p0;
                bkbVar.y0 = inputPeer2;
                y9aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                y9a y9aVar3 = bkbVar.p0;
                bkbVar.y0 = inputPeer3;
                y9aVar3.set(inputPeer3);
                return;
        }
    }
}
