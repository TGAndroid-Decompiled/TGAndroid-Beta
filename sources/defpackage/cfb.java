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
public final class cfb implements phc {
    public final byte a;
    public final rgb b;

    public cfb(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        kxb kxbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        nfb nfbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        b39 b39Var = null;
        int i2 = 0;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                pm4 pm4Var = rgbVar.s;
                float floatValue = ((Float) obj).floatValue();
                pm4Var.o = floatValue;
                pm4Var.n = pm4.f(floatValue);
                pm4Var.g();
                return;
            case 1:
                pm4 pm4Var2 = rgbVar.s;
                pm4Var2.p = ((Float) obj).floatValue();
                pm4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                zcb zcbVar = rgbVar.L1;
                if (zcbVar != null) {
                    gl.x2(zcbVar.g0);
                    rgbVar.L1.g0 = bitmap;
                    veb vebVar = rgbVar.r0;
                    if (vebVar != null) {
                        vebVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zcb zcbVar2 = (zcb) obj;
                rgbVar.W(zcbVar2, false);
                int i3 = rgbVar.c;
                abb O1 = fg7.s1(i3).O1();
                fl6 fl6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                zab zabVar = new zab(O1, zcbVar2);
                boolean z5 = zcbVar2.g;
                long j = zabVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) fl6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        fl6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(zcbVar2.f), zabVar);
                } else {
                    O1.c(j, zabVar, O1.b, false);
                }
                O1.c(j, zabVar, O1.c, true);
                if (j != yfc.h(i4).n) {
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
                zabVar.d();
                kr7.f(i4).k(328, new Object[0]);
                if (zcbVar2.c && !zcbVar2.g) {
                    fg7.s1(i3).O1().w.b(zcbVar2);
                }
                if (zcbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(zcbVar2.a).cancelRequest(zcbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                b39 b39Var2 = (b39) obj;
                if (rgbVar.D0 != null) {
                    ty9 ty9Var = rgbVar.E0;
                    if (b39Var2 == null) {
                        str = null;
                    } else {
                        str = b39Var2.a;
                    }
                    ty9Var.setLink(str);
                    fgb fgbVar = rgbVar.B0;
                    if (fgbVar != null) {
                        c39 c39Var = fgbVar.c;
                        if (rgbVar.E0.E) {
                            b39Var = (b39) rgbVar.D0.e;
                        }
                        c39Var.b(b39Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                zcb zcbVar3 = rgbVar.L1;
                if (zcbVar3 != null) {
                    zcbVar3.I0 = num.intValue();
                    fg7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                d73 d73Var = rgbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                z11 z11Var = new a21(rgbVar.b, new az((byte) 15)).a;
                WindowManager.LayoutParams layout = z11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = rgbVar.r.getWidth();
                    layout.y = (int) (rgbVar.r.getY() + gl.M(56.0f));
                    a21 a21Var = z11Var.a;
                    a21Var.getWindow().setAttributes(a21Var.b);
                }
                z11Var.setTouchable(true);
                new p31(z11Var, d73Var).G(2131624021, 3, gl.O2(ue6.G(intValue, "StoryPeriodPremium", new Object[0]), zsb.Xc, 0, new lfb(rgbVar, (byte) 2), d73Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (kxbVar = rgbVar.a1) != null && kxbVar.Q) {
                    kxbVar.Q = false;
                    if (kxbVar.F && kxbVar.h == null) {
                        kxbVar.H = true;
                        exb exbVar = kxbVar.a;
                        if (exbVar != null) {
                            exbVar.h1(true);
                        }
                    }
                }
                rgbVar.Y0.x(2, bool.booleanValue());
                rgbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = rgbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                vo8.s(animate, f, 120L);
                h31 h31Var = h31.x;
                if (h31Var != null && h31Var.a == 2) {
                    h31Var.l();
                    return;
                }
                return;
            case 8:
                rgbVar.j();
                rgbVar.k();
                rgbVar.g((Runnable) obj);
                return;
            case 9:
                dm2 dm2Var = (dm2) obj;
                fgb fgbVar2 = rgbVar.B0;
                rgbVar.A0 = dm2Var;
                fgbVar2.o(dm2Var);
                rgbVar.J0.setSelected(dm2Var);
                wfb wfbVar = rgbVar.C0;
                if (wfbVar != null) {
                    wfbVar.recordHevc = !rgbVar.B0.i();
                }
                rgbVar.H0.setDrawable(new em2(dm2Var, false));
                rgbVar.c0(rgbVar.I0, rgbVar.J0.e, true);
                ia9 ia9Var = rgbVar.P0;
                if (rgbVar.B0.i()) {
                    f2 = rgbVar.B0.getFilledProgress();
                }
                ia9Var.e(true, f2);
                fw4 fw4Var = rgbVar.N0;
                if (fw4Var != null) {
                    fw4Var.setMultipleOnClick(rgbVar.B0.i());
                    rgbVar.N0.setMaxCount(Math.min(10, dm2.b() - rgbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                rgbVar.P = true;
                rgbVar.p(true);
                gl.e3(new un0((phc) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!rgbVar.Q1 && !rgbVar.R1) {
                    int intValue2 = num2.intValue();
                    rgbVar.P1 = intValue2;
                    a7a a7aVar = rgbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a7aVar.a(z2, true);
                    if (rgbVar.P1 == 1 && !rgbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    rgbVar.i0(z3, true);
                    rgbVar.R0.a(num2.intValue());
                    ia9 ia9Var2 = rgbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ia9Var2.o0 = -1.0f;
                    ia9Var2.p0 = z4;
                    ia9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        wfb wfbVar2 = rgbVar.C0;
                        if (wfbVar2 != null && wfbVar2.isDual()) {
                            rgbVar.C0.toggleDual();
                        }
                        kj5 kj5Var = rgbVar.m1;
                        if (kj5Var != null) {
                            kj5Var.f(true);
                        }
                        kj5 kj5Var2 = rgbVar.n1;
                        if (kj5Var2 != null) {
                            kj5Var2.f(true);
                        }
                        kj5 kj5Var3 = rgbVar.X0;
                        if (kj5Var3 != null) {
                            kj5Var3.f(true);
                        }
                        rgbVar.B0.o(null);
                        rgbVar.B0.b();
                        rgbVar.J0.setSelected((dm2) null);
                        wfb wfbVar3 = rgbVar.C0;
                        if (wfbVar3 != null) {
                            wfbVar3.recordHevc = !rgbVar.B0.i();
                        }
                    }
                    rgbVar.J0.a(false, true);
                    rgbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                ia9 ia9Var3 = rgbVar.P0;
                ia9Var3.o0 = f3.floatValue();
                ia9Var3.invalidate();
                ia9 ia9Var4 = rgbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                ia9Var4.setVisibility(i);
                rgbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                o51 o51Var = rgbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                o51Var.setVisibility(i7);
                rgbVar.Q0.setAlpha(gl.y1(f3.floatValue(), 0.0f, -1.0f));
                rgbVar.Q0.setScaleX(gl.S1(0.8f, 1.0f, gl.y1(f3.floatValue(), 0.0f, -1.0f)));
                rgbVar.Q0.setScaleY(gl.S1(0.8f, 1.0f, gl.y1(f3.floatValue(), 0.0f, -1.0f)));
                rgbVar.Q0.setTranslationY(gl.V1(gl.y1(f3.floatValue(), 0.0f, -1.0f), gl.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    rgbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (rgbVar.L1 != null) {
                    hgb hgbVar = rgbVar.d1;
                    if (!hgbVar.O1) {
                        hgbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            rgbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            rgbVar.l0(0, false, true);
                            vfb vfbVar = rgbVar.w1;
                            if (vfbVar != null) {
                                vfbVar.C0 = false;
                                vfbVar.Q0(0);
                                vfbVar.C0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            rgbVar.l0(0, false, true);
                            vfb vfbVar2 = rgbVar.w1;
                            if (vfbVar2 != null) {
                                vfbVar2.Q0(2);
                                vfbVar2.f2 = true;
                                vfbVar2.l0(true);
                                rgbVar.w1.C0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            rgbVar.t();
                            rgbVar.G();
                            vfb vfbVar3 = rgbVar.w1;
                            if (vfbVar3 != null) {
                                vfbVar3.Q0(1);
                                vfbVar3.z0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            rgbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            rgbVar.l0(3, false, true);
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
                FrameLayout frameLayout = rgbVar.Z0;
                if (frameLayout != null) {
                    if (rgbVar.h0 == 2) {
                        M = gl.M(68.0f);
                    } else {
                        M = gl.M(64.0f) + (-(gl.M(12.0f) + rgbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                nfb nfbVar2 = rgbVar.e1;
                if (nfbVar2 != null) {
                    int i8 = -(gl.M(24.0f) + rgbVar.d1.getEditTextHeight());
                    kxb kxbVar2 = rgbVar.a1;
                    if (kxbVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = kxbVar2.getContentHeight() - gl.M(5.0f);
                    }
                    nfbVar2.setTranslationY(i8 - contentHeight);
                }
                h31 h31Var2 = h31.x;
                if (h31Var2 != null && h31Var2.a == 2) {
                    h31Var2.l();
                }
                if (rgbVar.d1.p0 && (nfbVar = rgbVar.e1) != null) {
                    nfbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                teb tebVar = (teb) obj;
                zcb zcbVar4 = rgbVar.L1;
                if (zcbVar4 != null) {
                    zcbVar4.E0 = tebVar;
                }
                ArrayList arrayList3 = rgbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((zcb) obj2).E0 = tebVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                zcb zcbVar5 = rgbVar.L1;
                if (zcbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    zcbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = rgbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((zcb) obj3).v0 = rgbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                zcb zcbVar6 = rgbVar.L1;
                if (zcbVar6 != null) {
                    zcbVar6.w0 = hashSet;
                    ArrayList arrayList5 = rgbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((zcb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                zcb zcbVar7 = rgbVar.L1;
                if (zcbVar7 != null) {
                    Bitmap bitmap3 = zcbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    rgbVar.L1.g0 = bitmap2;
                    veb vebVar2 = rgbVar.r0;
                    if (vebVar2 != null) {
                        vebVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                rgbVar.z0 = (teb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                a7a a7aVar2 = rgbVar.p0;
                rgbVar.y0 = inputPeer2;
                a7aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                a7a a7aVar3 = rgbVar.p0;
                rgbVar.y0 = inputPeer3;
                a7aVar3.set(inputPeer3);
                return;
        }
    }
}
