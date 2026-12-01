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
public final class efb implements shc {
    public final byte a;
    public final ugb b;

    public efb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        nxb nxbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        qfb qfbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        e39 e39Var = null;
        int i2 = 0;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                qm4 qm4Var = ugbVar.s;
                float floatValue = ((Float) obj).floatValue();
                qm4Var.o = floatValue;
                qm4Var.n = qm4.f(floatValue);
                qm4Var.g();
                return;
            case 1:
                qm4 qm4Var2 = ugbVar.s;
                qm4Var2.p = ((Float) obj).floatValue();
                qm4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                cdb cdbVar = ugbVar.L1;
                if (cdbVar != null) {
                    gl.x2(cdbVar.g0);
                    ugbVar.L1.g0 = bitmap;
                    yeb yebVar = ugbVar.r0;
                    if (yebVar != null) {
                        yebVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cdb cdbVar2 = (cdb) obj;
                ugbVar.W(cdbVar2, false);
                int i3 = ugbVar.c;
                dbb O1 = fg7.s1(i3).O1();
                gl6 gl6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                cbb cbbVar = new cbb(O1, cdbVar2);
                boolean z5 = cdbVar2.g;
                long j = cbbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) gl6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        gl6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(cdbVar2.f), cbbVar);
                } else {
                    O1.c(j, cbbVar, O1.b, false);
                }
                O1.c(j, cbbVar, O1.c, true);
                if (j != bgc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (bh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (bh3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = fg7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                cbbVar.d();
                nr7.f(i4).k(328, new Object[0]);
                if (cdbVar2.c && !cdbVar2.g) {
                    fg7.s1(i3).O1().w.b(cdbVar2);
                }
                if (cdbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(cdbVar2.a).cancelRequest(cdbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                e39 e39Var2 = (e39) obj;
                if (ugbVar.D0 != null) {
                    wy9 wy9Var = ugbVar.E0;
                    if (e39Var2 == null) {
                        str = null;
                    } else {
                        str = e39Var2.a;
                    }
                    wy9Var.setLink(str);
                    igb igbVar = ugbVar.B0;
                    if (igbVar != null) {
                        f39 f39Var = igbVar.c;
                        if (ugbVar.E0.E) {
                            e39Var = (e39) ugbVar.D0.e;
                        }
                        f39Var.b(e39Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                cdb cdbVar3 = ugbVar.L1;
                if (cdbVar3 != null) {
                    cdbVar3.I0 = num.intValue();
                    fg7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                d73 d73Var = ugbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                z11 z11Var = new a21(ugbVar.b, new az((byte) 15)).a;
                WindowManager.LayoutParams layout = z11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = ugbVar.r.getWidth();
                    layout.y = (int) (ugbVar.r.getY() + gl.M(56.0f));
                    a21 a21Var = z11Var.a;
                    a21Var.getWindow().setAttributes(a21Var.b);
                }
                z11Var.setTouchable(true);
                new p31(z11Var, d73Var).G(2131624021, 3, gl.O2(ve6.G(intValue, "StoryPeriodPremium", new Object[0]), ctb.Xc, 0, new ofb(ugbVar, (byte) 1), d73Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (nxbVar = ugbVar.a1) != null && nxbVar.Q) {
                    nxbVar.Q = false;
                    if (nxbVar.F && nxbVar.h == null) {
                        nxbVar.H = true;
                        gxb gxbVar = nxbVar.a;
                        if (gxbVar != null) {
                            gxbVar.h1(true);
                        }
                    }
                }
                ugbVar.Y0.x(2, bool.booleanValue());
                ugbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = ugbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                yo8.s(animate, f, 120L);
                h31 h31Var = h31.x;
                if (h31Var != null && h31Var.a == 2) {
                    h31Var.l();
                    return;
                }
                return;
            case 8:
                ugbVar.j();
                ugbVar.k();
                ugbVar.g((Runnable) obj);
                return;
            case 9:
                dm2 dm2Var = (dm2) obj;
                igb igbVar2 = ugbVar.B0;
                ugbVar.A0 = dm2Var;
                igbVar2.o(dm2Var);
                ugbVar.J0.setSelected(dm2Var);
                zfb zfbVar = ugbVar.C0;
                if (zfbVar != null) {
                    zfbVar.recordHevc = !ugbVar.B0.i();
                }
                ugbVar.H0.setDrawable(new em2(dm2Var, false));
                ugbVar.c0(ugbVar.I0, ugbVar.J0.e, true);
                la9 la9Var = ugbVar.P0;
                if (ugbVar.B0.i()) {
                    f2 = ugbVar.B0.getFilledProgress();
                }
                la9Var.e(true, f2);
                gw4 gw4Var = ugbVar.N0;
                if (gw4Var != null) {
                    gw4Var.setMultipleOnClick(ugbVar.B0.i());
                    ugbVar.N0.setMaxCount(Math.min(10, dm2.b() - ugbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                ugbVar.P = true;
                ugbVar.p(true);
                gl.e3(new un0((shc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!ugbVar.Q1 && !ugbVar.R1) {
                    int intValue2 = num2.intValue();
                    ugbVar.P1 = intValue2;
                    d7a d7aVar = ugbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d7aVar.a(z2, true);
                    if (ugbVar.P1 == 1 && !ugbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ugbVar.i0(z3, true);
                    ugbVar.R0.a(num2.intValue());
                    la9 la9Var2 = ugbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    la9Var2.o0 = -1.0f;
                    la9Var2.p0 = z4;
                    la9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        zfb zfbVar2 = ugbVar.C0;
                        if (zfbVar2 != null && zfbVar2.isDual()) {
                            ugbVar.C0.toggleDual();
                        }
                        lj5 lj5Var = ugbVar.m1;
                        if (lj5Var != null) {
                            lj5Var.f(true);
                        }
                        lj5 lj5Var2 = ugbVar.n1;
                        if (lj5Var2 != null) {
                            lj5Var2.f(true);
                        }
                        lj5 lj5Var3 = ugbVar.X0;
                        if (lj5Var3 != null) {
                            lj5Var3.f(true);
                        }
                        ugbVar.B0.o(null);
                        ugbVar.B0.b();
                        ugbVar.J0.setSelected((dm2) null);
                        zfb zfbVar3 = ugbVar.C0;
                        if (zfbVar3 != null) {
                            zfbVar3.recordHevc = !ugbVar.B0.i();
                        }
                    }
                    ugbVar.J0.a(false, true);
                    ugbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                la9 la9Var3 = ugbVar.P0;
                la9Var3.o0 = f3.floatValue();
                la9Var3.invalidate();
                la9 la9Var4 = ugbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                la9Var4.setVisibility(i);
                ugbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                o51 o51Var = ugbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                o51Var.setVisibility(i7);
                ugbVar.Q0.setAlpha(gl.y1(f3.floatValue(), 0.0f, -1.0f));
                ugbVar.Q0.setScaleX(gl.S1(0.8f, 1.0f, gl.y1(f3.floatValue(), 0.0f, -1.0f)));
                ugbVar.Q0.setScaleY(gl.S1(0.8f, 1.0f, gl.y1(f3.floatValue(), 0.0f, -1.0f)));
                ugbVar.Q0.setTranslationY(gl.V1(gl.y1(f3.floatValue(), 0.0f, -1.0f), gl.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    ugbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (ugbVar.L1 != null) {
                    kgb kgbVar = ugbVar.d1;
                    if (!kgbVar.O1) {
                        kgbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            ugbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            ugbVar.l0(0, false, true);
                            yfb yfbVar = ugbVar.w1;
                            if (yfbVar != null) {
                                yfbVar.C0 = false;
                                yfbVar.Q0(0);
                                yfbVar.C0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            ugbVar.l0(0, false, true);
                            yfb yfbVar2 = ugbVar.w1;
                            if (yfbVar2 != null) {
                                yfbVar2.Q0(2);
                                yfbVar2.f2 = true;
                                yfbVar2.l0(true);
                                ugbVar.w1.C0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            ugbVar.t();
                            ugbVar.G();
                            yfb yfbVar3 = ugbVar.w1;
                            if (yfbVar3 != null) {
                                yfbVar3.Q0(1);
                                yfbVar3.z0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            ugbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            ugbVar.l0(3, false, true);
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
                FrameLayout frameLayout = ugbVar.Z0;
                if (frameLayout != null) {
                    if (ugbVar.h0 == 2) {
                        M = gl.M(68.0f);
                    } else {
                        M = gl.M(64.0f) + (-(gl.M(12.0f) + ugbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                qfb qfbVar2 = ugbVar.e1;
                if (qfbVar2 != null) {
                    int i8 = -(gl.M(24.0f) + ugbVar.d1.getEditTextHeight());
                    nxb nxbVar2 = ugbVar.a1;
                    if (nxbVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = nxbVar2.getContentHeight() - gl.M(5.0f);
                    }
                    qfbVar2.setTranslationY(i8 - contentHeight);
                }
                h31 h31Var2 = h31.x;
                if (h31Var2 != null && h31Var2.a == 2) {
                    h31Var2.l();
                }
                if (ugbVar.d1.p0 && (qfbVar = ugbVar.e1) != null) {
                    qfbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                web webVar = (web) obj;
                cdb cdbVar4 = ugbVar.L1;
                if (cdbVar4 != null) {
                    cdbVar4.E0 = webVar;
                }
                ArrayList arrayList3 = ugbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((cdb) obj2).E0 = webVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                cdb cdbVar5 = ugbVar.L1;
                if (cdbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    cdbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = ugbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((cdb) obj3).v0 = ugbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                cdb cdbVar6 = ugbVar.L1;
                if (cdbVar6 != null) {
                    cdbVar6.w0 = hashSet;
                    ArrayList arrayList5 = ugbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((cdb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                cdb cdbVar7 = ugbVar.L1;
                if (cdbVar7 != null) {
                    Bitmap bitmap3 = cdbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    ugbVar.L1.g0 = bitmap2;
                    yeb yebVar2 = ugbVar.r0;
                    if (yebVar2 != null) {
                        yebVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ugbVar.z0 = (web) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                d7a d7aVar2 = ugbVar.p0;
                ugbVar.y0 = inputPeer2;
                d7aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                d7a d7aVar3 = ugbVar.p0;
                ugbVar.y0 = inputPeer3;
                d7aVar3.set(inputPeer3);
                return;
        }
    }
}
