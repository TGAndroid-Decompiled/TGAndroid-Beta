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
public final class gfb implements vhc {
    public final byte a;
    public final vgb b;

    public gfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        pxb pxbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        rfb rfbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        f39 f39Var = null;
        int i2 = 0;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                pm4 pm4Var = vgbVar.s;
                float floatValue = ((Float) obj).floatValue();
                pm4Var.o = floatValue;
                pm4Var.n = pm4.f(floatValue);
                pm4Var.g();
                return;
            case 1:
                pm4 pm4Var2 = vgbVar.s;
                pm4Var2.p = ((Float) obj).floatValue();
                pm4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                ddb ddbVar = vgbVar.L1;
                if (ddbVar != null) {
                    gl.x2(ddbVar.g0);
                    vgbVar.L1.g0 = bitmap;
                    zeb zebVar = vgbVar.r0;
                    if (zebVar != null) {
                        zebVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ddb ddbVar2 = (ddb) obj;
                vgbVar.W(ddbVar2, false);
                int i3 = vgbVar.c;
                ebb O1 = fg7.s1(i3).O1();
                fl6 fl6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                dbb dbbVar = new dbb(O1, ddbVar2);
                boolean z5 = ddbVar2.g;
                long j = dbbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) fl6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        fl6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(ddbVar2.f), dbbVar);
                } else {
                    O1.c(j, dbbVar, O1.b, false);
                }
                O1.c(j, dbbVar, O1.c, true);
                if (j != dgc.h(i4).n) {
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
                dbbVar.d();
                or7.f(i4).k(328, new Object[0]);
                if (ddbVar2.c && !ddbVar2.g) {
                    fg7.s1(i3).O1().w.b(ddbVar2);
                }
                if (ddbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(ddbVar2.a).cancelRequest(ddbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                f39 f39Var2 = (f39) obj;
                if (vgbVar.D0 != null) {
                    xy9 xy9Var = vgbVar.E0;
                    if (f39Var2 == null) {
                        str = null;
                    } else {
                        str = f39Var2.a;
                    }
                    xy9Var.setLink(str);
                    jgb jgbVar = vgbVar.B0;
                    if (jgbVar != null) {
                        g39 g39Var = jgbVar.c;
                        if (vgbVar.E0.E) {
                            f39Var = (f39) vgbVar.D0.e;
                        }
                        g39Var.b(f39Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                ddb ddbVar3 = vgbVar.L1;
                if (ddbVar3 != null) {
                    ddbVar3.I0 = num.intValue();
                    fg7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                d73 d73Var = vgbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                z11 z11Var = new a21(vgbVar.b, new az((byte) 15)).a;
                WindowManager.LayoutParams layout = z11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = vgbVar.r.getWidth();
                    layout.y = (int) (vgbVar.r.getY() + gl.M(56.0f));
                    a21 a21Var = z11Var.a;
                    a21Var.getWindow().setAttributes(a21Var.b);
                }
                z11Var.setTouchable(true);
                new p31(z11Var, d73Var).G(2131624021, 3, gl.O2(ue6.G(intValue, "StoryPeriodPremium", new Object[0]), etb.Xc, 0, new pfb(vgbVar, (byte) 2), d73Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (pxbVar = vgbVar.a1) != null && pxbVar.Q) {
                    pxbVar.Q = false;
                    if (pxbVar.F && pxbVar.h == null) {
                        pxbVar.H = true;
                        jxb jxbVar = pxbVar.a;
                        if (jxbVar != null) {
                            jxbVar.h1(true);
                        }
                    }
                }
                vgbVar.Y0.x(2, bool.booleanValue());
                vgbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = vgbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                zo8.s(animate, f, 120L);
                h31 h31Var = h31.x;
                if (h31Var != null && h31Var.a == 2) {
                    h31Var.l();
                    return;
                }
                return;
            case 8:
                vgbVar.j();
                vgbVar.k();
                vgbVar.g((Runnable) obj);
                return;
            case 9:
                dm2 dm2Var = (dm2) obj;
                jgb jgbVar2 = vgbVar.B0;
                vgbVar.A0 = dm2Var;
                jgbVar2.o(dm2Var);
                vgbVar.J0.setSelected(dm2Var);
                agb agbVar = vgbVar.C0;
                if (agbVar != null) {
                    agbVar.recordHevc = !vgbVar.B0.i();
                }
                vgbVar.H0.setDrawable(new em2(dm2Var, false));
                vgbVar.c0(vgbVar.I0, vgbVar.J0.e, true);
                ma9 ma9Var = vgbVar.P0;
                if (vgbVar.B0.i()) {
                    f2 = vgbVar.B0.getFilledProgress();
                }
                ma9Var.e(true, f2);
                fw4 fw4Var = vgbVar.N0;
                if (fw4Var != null) {
                    fw4Var.setMultipleOnClick(vgbVar.B0.i());
                    vgbVar.N0.setMaxCount(Math.min(10, dm2.b() - vgbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                vgbVar.P = true;
                vgbVar.p(true);
                gl.e3(new un0((vhc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!vgbVar.Q1 && !vgbVar.R1) {
                    int intValue2 = num2.intValue();
                    vgbVar.P1 = intValue2;
                    e7a e7aVar = vgbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    e7aVar.a(z2, true);
                    if (vgbVar.P1 == 1 && !vgbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    vgbVar.i0(z3, true);
                    vgbVar.R0.a(num2.intValue());
                    ma9 ma9Var2 = vgbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ma9Var2.o0 = -1.0f;
                    ma9Var2.p0 = z4;
                    ma9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        agb agbVar2 = vgbVar.C0;
                        if (agbVar2 != null && agbVar2.isDual()) {
                            vgbVar.C0.toggleDual();
                        }
                        kj5 kj5Var = vgbVar.m1;
                        if (kj5Var != null) {
                            kj5Var.f(true);
                        }
                        kj5 kj5Var2 = vgbVar.n1;
                        if (kj5Var2 != null) {
                            kj5Var2.f(true);
                        }
                        kj5 kj5Var3 = vgbVar.X0;
                        if (kj5Var3 != null) {
                            kj5Var3.f(true);
                        }
                        vgbVar.B0.o(null);
                        vgbVar.B0.b();
                        vgbVar.J0.setSelected((dm2) null);
                        agb agbVar3 = vgbVar.C0;
                        if (agbVar3 != null) {
                            agbVar3.recordHevc = !vgbVar.B0.i();
                        }
                    }
                    vgbVar.J0.a(false, true);
                    vgbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                ma9 ma9Var3 = vgbVar.P0;
                ma9Var3.o0 = f3.floatValue();
                ma9Var3.invalidate();
                ma9 ma9Var4 = vgbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                ma9Var4.setVisibility(i);
                vgbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                o51 o51Var = vgbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                o51Var.setVisibility(i7);
                vgbVar.Q0.setAlpha(gl.y1(f3.floatValue(), 0.0f, -1.0f));
                vgbVar.Q0.setScaleX(gl.S1(0.8f, 1.0f, gl.y1(f3.floatValue(), 0.0f, -1.0f)));
                vgbVar.Q0.setScaleY(gl.S1(0.8f, 1.0f, gl.y1(f3.floatValue(), 0.0f, -1.0f)));
                vgbVar.Q0.setTranslationY(gl.V1(gl.y1(f3.floatValue(), 0.0f, -1.0f), gl.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    vgbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (vgbVar.L1 != null) {
                    lgb lgbVar = vgbVar.d1;
                    if (!lgbVar.O1) {
                        lgbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            vgbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            vgbVar.l0(0, false, true);
                            zfb zfbVar = vgbVar.w1;
                            if (zfbVar != null) {
                                zfbVar.C0 = false;
                                zfbVar.Q0(0);
                                zfbVar.C0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            vgbVar.l0(0, false, true);
                            zfb zfbVar2 = vgbVar.w1;
                            if (zfbVar2 != null) {
                                zfbVar2.Q0(2);
                                zfbVar2.f2 = true;
                                zfbVar2.l0(true);
                                vgbVar.w1.C0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            vgbVar.t();
                            vgbVar.G();
                            zfb zfbVar3 = vgbVar.w1;
                            if (zfbVar3 != null) {
                                zfbVar3.Q0(1);
                                zfbVar3.z0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            vgbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            vgbVar.l0(3, false, true);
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
                FrameLayout frameLayout = vgbVar.Z0;
                if (frameLayout != null) {
                    if (vgbVar.h0 == 2) {
                        M = gl.M(68.0f);
                    } else {
                        M = gl.M(64.0f) + (-(gl.M(12.0f) + vgbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                rfb rfbVar2 = vgbVar.e1;
                if (rfbVar2 != null) {
                    int i8 = -(gl.M(24.0f) + vgbVar.d1.getEditTextHeight());
                    pxb pxbVar2 = vgbVar.a1;
                    if (pxbVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = pxbVar2.getContentHeight() - gl.M(5.0f);
                    }
                    rfbVar2.setTranslationY(i8 - contentHeight);
                }
                h31 h31Var2 = h31.x;
                if (h31Var2 != null && h31Var2.a == 2) {
                    h31Var2.l();
                }
                if (vgbVar.d1.p0 && (rfbVar = vgbVar.e1) != null) {
                    rfbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                xeb xebVar = (xeb) obj;
                ddb ddbVar4 = vgbVar.L1;
                if (ddbVar4 != null) {
                    ddbVar4.E0 = xebVar;
                }
                ArrayList arrayList3 = vgbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((ddb) obj2).E0 = xebVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ddb ddbVar5 = vgbVar.L1;
                if (ddbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    ddbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = vgbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((ddb) obj3).v0 = vgbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                ddb ddbVar6 = vgbVar.L1;
                if (ddbVar6 != null) {
                    ddbVar6.w0 = hashSet;
                    ArrayList arrayList5 = vgbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((ddb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                ddb ddbVar7 = vgbVar.L1;
                if (ddbVar7 != null) {
                    Bitmap bitmap3 = ddbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    vgbVar.L1.g0 = bitmap2;
                    zeb zebVar2 = vgbVar.r0;
                    if (zebVar2 != null) {
                        zebVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                vgbVar.z0 = (xeb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                e7a e7aVar2 = vgbVar.p0;
                vgbVar.y0 = inputPeer2;
                e7aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                e7a e7aVar3 = vgbVar.p0;
                vgbVar.y0 = inputPeer3;
                e7aVar3.set(inputPeer3);
                return;
        }
    }
}
