package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Wallet.c;
public final class p30 extends lc9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public p30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        hh3 hh3Var = new hh3();
        hh3Var.a = pf6.M0(2131743810, null);
        hh3Var.b = pf6.M0(2131743802, null);
        hh3Var.c = (byte) 0;
        hh3Var.d = (byte) 0;
        hh3Var.e = true;
        hh3Var.f = false;
        hh3Var.g = (byte) 0;
        hh3Var.h = currentTimeMillis;
        hh3Var.i = false;
        hh3Var.j = false;
        hh3Var.k = 2;
        arrayList.add(hh3Var);
        hh3 hh3Var2 = new hh3();
        hh3Var2.a = pf6.M0(2131743809, null);
        hh3Var2.b = pf6.M0(2131743801, null);
        hh3Var2.c = (byte) 1;
        hh3Var2.d = (byte) 2;
        hh3Var2.e = false;
        hh3Var2.f = false;
        hh3Var2.g = (byte) 0;
        hh3Var2.h = currentTimeMillis - 3600;
        hh3Var2.i = false;
        hh3Var2.j = false;
        hh3Var2.k = -1;
        arrayList.add(hh3Var2);
        hh3 hh3Var3 = new hh3();
        hh3Var3.a = pf6.M0(2131743808, null);
        hh3Var3.b = pf6.M0(2131743800, null);
        hh3Var3.c = (byte) 2;
        hh3Var3.d = (byte) 3;
        hh3Var3.e = false;
        hh3Var3.f = true;
        hh3Var3.g = (byte) 0;
        hh3Var3.h = currentTimeMillis - 7200;
        hh3Var3.i = false;
        hh3Var3.j = true;
        hh3Var3.k = -1;
        arrayList.add(hh3Var3);
        hh3 hh3Var4 = new hh3();
        hh3Var4.a = pf6.M0(2131743807, null);
        hh3Var4.b = pf6.M0(2131743799, null);
        hh3Var4.c = (byte) 3;
        hh3Var4.d = (byte) 0;
        hh3Var4.e = false;
        hh3Var4.f = false;
        hh3Var4.g = (byte) 2;
        hh3Var4.h = currentTimeMillis - 10800;
        hh3Var4.i = false;
        hh3Var4.j = false;
        hh3Var4.k = -1;
        arrayList.add(hh3Var4);
        hh3 hh3Var5 = new hh3();
        hh3Var5.a = pf6.M0(2131743806, null);
        hh3Var5.b = pf6.M0(2131743798, null);
        hh3Var5.c = (byte) 4;
        hh3Var5.d = (byte) 0;
        hh3Var5.e = false;
        hh3Var5.f = false;
        hh3Var5.g = (byte) 1;
        hh3Var5.h = currentTimeMillis - 14400;
        hh3Var5.i = false;
        hh3Var5.j = false;
        hh3Var5.k = 2;
        arrayList.add(hh3Var5);
        hh3 hh3Var6 = new hh3();
        hh3Var6.a = pf6.M0(2131743805, null);
        hh3Var6.b = pf6.M0(2131743797, null);
        hh3Var6.c = (byte) 5;
        hh3Var6.d = (byte) 0;
        hh3Var6.e = false;
        hh3Var6.f = false;
        hh3Var6.g = (byte) 0;
        hh3Var6.h = currentTimeMillis - 18000;
        hh3Var6.i = false;
        hh3Var6.j = false;
        hh3Var6.k = -1;
        arrayList.add(hh3Var6);
        hh3 hh3Var7 = new hh3();
        hh3Var7.a = pf6.M0(2131743804, null);
        hh3Var7.b = pf6.M0(2131743796, null);
        hh3Var7.c = (byte) 6;
        hh3Var7.d = (byte) 0;
        hh3Var7.e = false;
        hh3Var7.f = false;
        hh3Var7.g = (byte) 0;
        hh3Var7.h = currentTimeMillis - 21600;
        hh3Var7.i = true;
        hh3Var7.j = false;
        hh3Var7.k = -1;
        arrayList.add(hh3Var7);
        hh3 hh3Var8 = new hh3();
        hh3Var8.a = pf6.M0(2131743803, null);
        hh3Var8.b = pf6.M0(2131743795, null);
        hh3Var8.c = (byte) 0;
        hh3Var8.d = (byte) 0;
        hh3Var8.e = false;
        hh3Var8.f = false;
        hh3Var8.g = (byte) 0;
        hh3Var8.h = currentTimeMillis - 25200;
        hh3Var8.i = true;
        hh3Var8.j = false;
        hh3Var8.k = -1;
        arrayList.add(hh3Var8);
    }

    private final void G(defpackage.pd9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.G(pd9, int):void");
    }

    private final void H(pd9 pd9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            r38 r38Var = (r38) view;
                            r38Var.a.f(2131624322, 100, 100, null);
                            r38Var.a.d();
                            return;
                        }
                        return;
                    }
                    gj5 gj5Var = (gj5) view;
                    gj5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        gj5Var.setText(pf6.M0(2131745558, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        gj5Var.setText(pf6.M0(2131742715, null));
                        return;
                    } else {
                        return;
                    }
                }
                grb grbVar = (grb) view;
                if (i == passcodeActivity.H) {
                    grbVar.setText(pf6.M0(2131747369, null));
                    grbVar.setBackground(null);
                    grbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    grbVar.setText(pf6.M0(2131753782, null));
                    na6 textView = grbVar.getTextView();
                    if (pf6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    grbVar.setText(pf6.M0(2131742714, null));
                    na6 textView2 = grbVar.getTextView();
                    if (pf6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    grbVar.setText(pf6.M0(2131745557, null));
                    na6 textView3 = grbVar.getTextView();
                    if (pf6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            osb osbVar = (osb) view;
            if (i == PasscodeActivity.a0(passcodeActivity)) {
                osbVar.b(pf6.M0(2131752517, null), true);
                if (mka.q.isEmpty()) {
                    int i4 = xtb.E6;
                    osbVar.setTag(Integer.valueOf(i4));
                    vub.X(osbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = xtb.G6;
                osbVar.setTag(Integer.valueOf(i5));
                vub.X(osbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Z(passcodeActivity)) {
                int i6 = mka.w;
                if (i6 == 0) {
                    a0 = pf6.a0("AutoLockDisabled", null, 2131753784, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = pf6.a0("AutoLockInTime", null, 2131753783, pf6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = pf6.a0("AutoLockInTime", null, 2131753783, pf6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = pf6.a0("AutoLockInTime", null, 2131753783, pf6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                osbVar.c(pf6.M0(2131753785, null), a0, false, true);
                int i7 = xtb.G6;
                osbVar.setTag(Integer.valueOf(i7));
                vub.X(osbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.b0(passcodeActivity)) {
                osbVar.b(pf6.M0(2131751390, null), false);
                int i8 = xtb.q7;
                osbVar.setTag(Integer.valueOf(i8));
                vub.X(osbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        uqb uqbVar = (uqb) view;
        if (i == PasscodeActivity.c0(passcodeActivity)) {
            uqbVar.f(pf6.M0(2131743514, null), mka.B, false);
        } else if (i == passcodeActivity.O) {
            uqbVar.f(pf6.M0(2131745556, null), mka.y, false);
        } else if (i == passcodeActivity.L) {
            String M0 = pf6.M0(2131742803, null);
            if (!c.D(PasscodeActivity.j0(passcodeActivity)).e() || !c.D(PasscodeActivity.k0(passcodeActivity)).U()) {
                z = false;
            }
            uqbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            uqbVar.f(pf6.M0(2131742802, null), c.D(PasscodeActivity.l0(passcodeActivity)).V(), false);
        }
    }

    private final void I(pd9 pd9Var, int i) {
        ce8 ce8Var = (ce8) this.e;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ld8 ld8Var = (ld8) view;
                ld8Var.setTag(Integer.valueOf(i));
                if (i == ce8Var.E) {
                    ld8Var.a(ce8Var.O, pf6.M0(2131743753, null));
                    return;
                } else if (i == ce8Var.F) {
                    ld8Var.a(ce8Var.P, pf6.M0(2131743754, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        nd8 nd8Var = (nd8) view;
        nd8Var.setTag(Integer.valueOf(i));
        if (i == ce8Var.b) {
            nd8Var.a(pf6.M0(2131751083, null), 0, ce8Var.H);
        } else if (i == ce8Var.r) {
            nd8Var.a(pf6.M0(2131749048, null), -100, ce8Var.Q);
        } else if (i == ce8Var.d) {
            nd8Var.a(pf6.M0(2131751726, null), -100, ce8Var.J);
        } else if (i == ce8Var.c) {
            nd8Var.a(pf6.M0(2131750814, null), -100, ce8Var.I);
        } else if (i == ce8Var.f) {
            nd8Var.a(pf6.M0(2131742493, null), -100, ce8Var.K);
        } else if (i == ce8Var.e) {
            nd8Var.a(pf6.M0(2131745662, null), -100, ce8Var.L);
        } else if (i == ce8Var.w) {
            nd8Var.a(pf6.M0(2131743162, null), 0, ce8Var.S);
        } else if (i == ce8Var.s) {
            nd8Var.a(pf6.M0(2131745180, null), -100, ce8Var.R);
        } else if (i == ce8Var.x) {
            nd8Var.a(pf6.M0(2131749287, null), 0, ce8Var.T);
        } else if (i == ce8Var.y) {
            nd8Var.a(pf6.M0(2131745082, null), 0, ce8Var.V);
        } else if (i == ce8Var.h) {
            nd8Var.a(pf6.M0(2131750803, null), 0, ce8Var.M);
        } else if (i == ce8Var.n) {
            nd8Var.a(pf6.M0(2131745008, null), 0, ce8Var.N);
        }
    }

    private final void J(pd9 pd9Var, int i) {
        boolean Q0;
        boolean z;
        ke8 ke8Var = (ke8) this.e;
        bs6 bs6Var = ke8Var.K;
        ArrayList arrayList = ke8Var.n;
        ArrayList arrayList2 = ke8Var.c;
        HashMap hashMap = ke8Var.b;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        qqb qqbVar = (qqb) view;
                        if (i < arrayList.size()) {
                            qqbVar.o(2131232335, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            qqbVar.o(2131232102, pf6.M0(2131752024, null), false);
                            return;
                        }
                    }
                    return;
                }
                ls6 ls6Var = (ls6) bs6Var.e.get(i);
                oka okaVar = (oka) view;
                okaVar.setPhotoEntry(ls6Var);
                okaVar.b(hashMap.containsKey(Integer.valueOf(ls6Var.C)), false);
                okaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = ke8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        dd8 dd8Var = (dd8) view;
        dd8Var.setItemSize(ke8Var.S);
        af0 imageView = dd8Var.getImageView();
        dd8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (bs6Var != null) {
            ls6 ls6Var2 = (ls6) bs6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            dd8Var.e(ls6Var2, z, true, false, false);
            int i5 = ls6Var2.C;
            if (ke8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            dd8Var.c(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(ls6Var2.I);
        } else {
            ps6 ps6Var = (ps6) ke8Var.f.get(i);
            dd8Var.f(ps6Var);
            dd8Var.getVideoInfoContainer().setVisibility(4);
            if (ke8Var.e) {
                i3 = arrayList2.indexOf(ps6Var.B);
            }
            dd8Var.c(i3, hashMap.containsKey(ps6Var.B), false);
            Q0 = PhotoViewer.Q0(ps6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        dd8Var.getCheckBox().setVisibility((ke8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(pd9 pd9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        pe8 pe8Var = (pe8) pd9Var.a;
        int M = ol.M(85.0f);
        if (i != 0) {
            i2 = ol.M(6.0f);
        } else {
            i2 = 0;
        }
        pe8Var.f = M;
        di2 di2Var = pe8Var.c;
        af0 af0Var = pe8Var.a;
        oe8 oe8Var = pe8Var.e;
        pe8Var.h = i2;
        ((FrameLayout.LayoutParams) pe8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) af0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) oe8Var.getLayoutParams()).rightMargin = i2;
        af0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof ls6) {
            ls6 ls6Var = (ls6) obj;
            int i3 = ls6Var.C;
            pe8Var.setTag(ls6Var);
            oe8Var.setVisibility(4);
            String str = ls6Var.c;
            if (str != null) {
                af0Var.p(str, null, context.getResources().getDrawable(2131232470));
            } else if (ls6Var.I != null) {
                af0Var.s(ls6Var.J, ls6Var.K, true);
                if (ls6Var.b && !ls6Var.d()) {
                    oe8Var.setVisibility(0);
                    pe8Var.d.setText(ol.h0(ls6Var.E, false, false));
                    af0Var.p("vthumb://" + i3 + ":" + ls6Var.I, null, context.getResources().getDrawable(2131232470));
                } else {
                    StringBuilder m = dn9.m(i3, "thumb://", ":");
                    m.append(ls6Var.I);
                    af0Var.p(m.toString(), null, context.getResources().getDrawable(2131232470));
                }
            } else {
                af0Var.setImageResource(2131232470);
            }
            di2Var.a.f(-1, true, false);
            di2Var.setVisibility(0);
        } else if (obj instanceof ps6) {
            ps6 ps6Var = (ps6) obj;
            pe8Var.setTag(ps6Var);
            pe8Var.setImage(ps6Var);
            oe8Var.setVisibility(4);
            di2Var.a.f(-1, true, false);
            di2Var.setVisibility(0);
        }
    }

    private final void L(pd9 pd9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                osb osbVar = (osb) view;
                vub.X(osbVar.getTextView(), xtb.G6, null);
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M0 = pf6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    osbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    vub.X(osbVar.getTextView(), xtb.p7, null);
                    osbVar.b(pf6.M0(2131751537, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                gj5 gj5Var = (gj5) view;
                if (i == proxyListActivity.h) {
                    gj5Var.setText(pf6.M0(2131746319, null));
                    return;
                }
                return;
            case 3:
                uqb uqbVar = (uqb) view;
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M02 = pf6.M0(2131743424, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    uqbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    uqbVar.f(pf6.M0(2131743426, null), mka.V0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                grb grbVar = (grb) view;
                if (i == proxyListActivity.y) {
                    grbVar.setText(pf6.M0(2131746317, null));
                    return;
                }
                return;
            case 5:
                r29 r29Var = (r29) view;
                lka lkaVar = (lka) arrayList2.get(i - proxyListActivity.n);
                r29Var.setProxy(lkaVar);
                if (mka.w1 == lkaVar) {
                    z = true;
                } else {
                    z = false;
                }
                r29Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                r29Var.h = contains;
                r29Var.f.a(contains, false);
                r29Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    ssa ssaVar = (ssa) view;
                    ArrayList arrayList3 = new ArrayList(s29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = pf6.a0(null, null, 2131746316, arrayList3.get(i3));
                    }
                    ssaVar.setCallback(new zf8((byte) 9));
                    ssaVar.b(mka.W0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(pd9 pd9Var, int i) {
        TextView textView;
        tpa tpaVar = (tpa) this.e;
        int i2 = pd9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = tpaVar.k1) != null) {
                textView.setText(pf6.a0("SharingLiveLocationTitle", null, 2131745107, pf6.G(jh6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((qpa) pd9Var.a).setDialog(tpa.y0(i - 1));
    }

    private final void N(pd9 pd9Var, int i) {
        String str;
        vkb vkbVar = (vkb) pd9Var.a;
        wkb wkbVar = (wkb) this.d;
        ArrayList arrayList = wkbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((dw6) arrayList.get(i)).a;
        }
        int direction = wkbVar.getDirection();
        int i2 = vkb.h;
        vkbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = vkbVar.b;
                if (!(drawable instanceof dm) || ((dm) drawable).h() != parseLong) {
                    vkbVar.setImageDrawable(dm.m(ygc.t0, parseLong, null, vkbVar.f.d()));
                }
            } catch (Exception unused) {
                vkbVar.setImageDrawable(null);
            }
        } else {
            vkbVar.setImageDrawable(sx3.f(str));
        }
        if (vkbVar.d != direction) {
            vkbVar.d = direction;
            vkbVar.requestLayout();
        }
    }

    private final void O(pd9 pd9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (pd9Var.f == 0) {
            mh3 mh3Var = (mh3) pd9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            mh3Var.t2 = z;
            mh3Var.setDialog((hh3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = pd9Var.b();
                if (b2 != 1 && (!MediaController.u0(uu9.Z((uu9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = pd9Var.b();
                o82 o82Var = (o82) obj;
                if (b3 != o82Var.G0 && b3 != o82Var.S0 && b3 != o82Var.N0 && b3 != o82Var.R0 && b3 != o82Var.O0 && b3 != o82Var.T0 && b3 != o82Var.P0 && b3 != o82Var.Q0 && b3 != o82Var.U0 && b3 != o82Var.V0 && b3 != o82Var.Z0.b && b3 != o82Var.Y0.b && b3 != o82Var.X0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = pd9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.e0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = pd9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.f0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.a0(dataSettingsActivity) && b5 != DataSettingsActivity.Z(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != DataSettingsActivity.e0(dataSettingsActivity) && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.b0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (op8.G(3)[pd9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = pd9Var.b();
                vl6 vl6Var = (vl6) obj;
                if (b6 != vl6Var.c && b6 != vl6Var.d && b6 != vl6Var.e && b6 != vl6Var.f && b6 != vl6Var.h && b6 != vl6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = pd9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = pd9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b8 != PasscodeActivity.c0(passcodeActivity) && b8 != PasscodeActivity.Z(passcodeActivity) && b8 != passcodeActivity.O && b8 != PasscodeActivity.a0(passcodeActivity) && b8 != PasscodeActivity.b0(passcodeActivity) && b8 != passcodeActivity.K && b8 != passcodeActivity.L) {
                    return false;
                }
                return true;
            case 10:
                return true;
            case 11:
                return false;
            case 12:
                ke8 ke8Var = (ke8) obj;
                if (ke8Var.K == null) {
                    if (TextUtils.isEmpty(ke8Var.w)) {
                        if (pd9Var.f != 3) {
                            return false;
                        }
                    } else if (pd9Var.b() >= ke8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = pd9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.a0(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.Z(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (pd9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (pd9Var.f == 1) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    public final void E() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        boolean N = ProxyListActivity.b0(proxyListActivity).N();
        if (size > 0) {
            ProxyListActivity.c0(proxyListActivity).Z(size, N);
            if (!N) {
                ProxyListActivity.d0(proxyListActivity).g0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (N) {
            ProxyListActivity.e0(proxyListActivity).M();
            int i2 = proxyListActivity.n;
            n(i2, proxyListActivity.r - i2, 2);
        }
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.F.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    public final void P(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        int i2 = proxyListActivity.n;
        if (i >= i2 && i < proxyListActivity.r) {
            lka lkaVar = (lka) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(lkaVar)) {
                arrayList.remove(lkaVar);
            } else {
                arrayList.add(lkaVar);
            }
            h(i, 1);
            E();
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((o82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((aj4) obj).h.size();
            case 5:
                int size = ((wj4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((eo4) obj).F.size();
            case 7:
                return ((vl6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                wc8 wc8Var = (wc8) obj;
                ArrayList arrayList = wc8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / wc8Var.n);
            case 11:
                return ((ce8) obj).G;
            case 12:
                ke8 ke8Var = (ke8) obj;
                ArrayList arrayList2 = ke8Var.n;
                ArrayList arrayList3 = ke8Var.f;
                bs6 bs6Var = ke8Var.K;
                if (bs6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(ke8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!ke8Var.s ? 1 : 0);
                }
                return bs6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                hi8 hi8Var = photoViewer.d;
                if (hi8Var == null || hi8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return jh6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((wkb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((voc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((aj4) obj).m0.get(i);
                break;
            case 11:
            case 12:
                return i;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    return -4L;
                }
                if (i == proxyListActivity.h) {
                    return -6L;
                }
                if (i == proxyListActivity.E) {
                    return -8L;
                }
                if (i == proxyListActivity.w) {
                    return -9L;
                }
                if (i == proxyListActivity.x) {
                    return -10L;
                }
                if (i == proxyListActivity.y) {
                    return -11L;
                }
                int i3 = proxyListActivity.n;
                if (i >= i3 && i < proxyListActivity.r) {
                    return ((lka) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((wkb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((dw6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((soc) ((voc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                if (i != 2) {
                    return 3;
                }
                return 2;
            case 1:
                o82 o82Var = (o82) obj;
                if (i != o82Var.N0 && i != o82Var.R0 && i != o82Var.S0 && i != o82Var.O0 && i != o82Var.P0 && i != o82Var.Q0 && i != o82Var.T0 && i != o82Var.Y0.b && i != o82Var.Z0.b) {
                    if (i == o82Var.x0 || i == o82Var.E0 || i == o82Var.I0 || i == o82Var.A0) {
                        return 0;
                    }
                    if (i == o82Var.D0) {
                        return 1;
                    }
                    if (i == o82Var.H0 || i == o82Var.J0 || i == o82Var.C0 || i == o82Var.W0) {
                        return 2;
                    }
                    if (i == o82Var.G0 || i == o82Var.U0 || i == o82Var.X0) {
                        return 3;
                    }
                    if (i == o82Var.y0) {
                        return 4;
                    }
                    if (i == o82Var.z0) {
                        return 11;
                    }
                    if (i == o82Var.B0) {
                        return 7;
                    }
                    if (i == o82Var.K0 || i == o82Var.L0 || i == o82Var.V0) {
                        return 6;
                    }
                    if (i == o82Var.M0) {
                        return 8;
                    }
                    if (i != 0) {
                        return 5;
                    }
                    return 9;
                }
                return 10;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (i == DataAutoDownloadActivity.Z(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.d0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.e0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return 5;
                }
                return 4;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.O || i == dataSettingsActivity.Q || i == dataSettingsActivity.M || i == dataSettingsActivity.R || i == dataSettingsActivity.T) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.N || i == 0 || i == dataSettingsActivity.P || i == dataSettingsActivity.J || i == dataSettingsActivity.S) {
                    return 2;
                }
                if (i == dataSettingsActivity.F || i == dataSettingsActivity.E || i == dataSettingsActivity.G || i == dataSettingsActivity.H || i == dataSettingsActivity.K || i == dataSettingsActivity.L) {
                    return 3;
                }
                if (i == dataSettingsActivity.I) {
                    return 4;
                }
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.d0(dataSettingsActivity) || i == DataSettingsActivity.e0(dataSettingsActivity) || i == DataSettingsActivity.c0(dataSettingsActivity)) {
                    return 5;
                }
                if (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) {
                    return 6;
                }
                return 1;
            case 4:
            case 5:
                return 0;
            case 6:
                return op8.F(((vn4) ((eo4) obj).F.get(i)).b);
            case 7:
                vl6 vl6Var = (vl6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == vl6Var.c || i == vl6Var.d || i == vl6Var.e || i == vl6Var.f || i == vl6Var.h) {
                    return 1;
                }
                if (i == vl6Var.n) {
                    return 2;
                }
                if (i != vl6Var.r) {
                    return 4;
                }
                return 3;
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i != notificationsSettingsActivity.L && i != notificationsSettingsActivity.N && i != notificationsSettingsActivity.T && i != notificationsSettingsActivity.H && i != notificationsSettingsActivity.O && i != notificationsSettingsActivity.F && i != notificationsSettingsActivity.y && i != notificationsSettingsActivity.r) {
                    i2 = notificationsSettingsActivity.inappSoundRow;
                    if (i != i2) {
                        i3 = notificationsSettingsActivity.inappVibrateRow;
                        if (i != i3 && i != notificationsSettingsActivity.x) {
                            i4 = notificationsSettingsActivity.inappPreviewRow;
                            if (i != i4) {
                                i5 = notificationsSettingsActivity.contactJoinedRow;
                                if (i != i5) {
                                    i6 = notificationsSettingsActivity.pinnedMessageRow;
                                    if (i != i6 && i != notificationsSettingsActivity.w) {
                                        i7 = notificationsSettingsActivity.badgeNumberMutedRow;
                                        if (i != i7) {
                                            i8 = notificationsSettingsActivity.badgeNumberMessagesRow;
                                            if (i != i8) {
                                                i9 = notificationsSettingsActivity.badgeNumberShowRow;
                                                if (i != i9) {
                                                    i10 = notificationsSettingsActivity.inappPriorityRow;
                                                    if (i != i10) {
                                                        i11 = notificationsSettingsActivity.inchatSoundRow;
                                                        if (i != i11 && i != notificationsSettingsActivity.Q) {
                                                            i12 = notificationsSettingsActivity.accountsAllRow;
                                                            if (i != i12) {
                                                                i13 = notificationsSettingsActivity.resetNotificationsRow;
                                                                if (i != i13) {
                                                                    i14 = notificationsSettingsActivity.privateRow;
                                                                    if (i != i14) {
                                                                        i15 = notificationsSettingsActivity.groupRow;
                                                                        if (i != i15) {
                                                                            i16 = notificationsSettingsActivity.channelsRow;
                                                                            if (i != i16) {
                                                                                i17 = notificationsSettingsActivity.storiesRow;
                                                                                if (i != i17) {
                                                                                    i18 = notificationsSettingsActivity.reactionsRow;
                                                                                    if (i != i18) {
                                                                                        if (i == notificationsSettingsActivity.K || i == notificationsSettingsActivity.E || i == notificationsSettingsActivity.M || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.G || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.U) {
                                                                                            return 4;
                                                                                        }
                                                                                        if (i == notificationsSettingsActivity.s) {
                                                                                            return 6;
                                                                                        }
                                                                                        return 5;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    return 3;
                                                                }
                                                                return 2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return 1;
                }
                return 0;
            case 9:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i != PasscodeActivity.c0(passcodeActivity) && i != passcodeActivity.O && i != passcodeActivity.L && i != passcodeActivity.K) {
                    if (i == PasscodeActivity.a0(passcodeActivity) || i == PasscodeActivity.Z(passcodeActivity) || i == PasscodeActivity.b0(passcodeActivity)) {
                        return 1;
                    }
                    if (i == passcodeActivity.I || i == passcodeActivity.P || i == passcodeActivity.H || i == passcodeActivity.M) {
                        return 2;
                    }
                    if (i == passcodeActivity.N || i == passcodeActivity.J) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                }
                return 0;
            case 10:
                return 0;
            case 11:
                ce8 ce8Var = (ce8) obj;
                if (i == ce8Var.E || i == ce8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                ke8 ke8Var = (ke8) obj;
                ArrayList arrayList = ke8Var.f;
                if (ke8Var.Z) {
                    return 2;
                }
                if (ke8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == ke8Var.n.size()) {
                            return 4;
                        }
                        return 3;
                    } else if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 13:
                return 0;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                if (i == ProxyListActivity.Z(proxyListActivity) || i == proxyListActivity.E) {
                    return 1;
                }
                if (i == ProxyListActivity.a0(proxyListActivity) || i == proxyListActivity.w) {
                    return 3;
                }
                if (i == proxyListActivity.h) {
                    return 2;
                }
                if (i == proxyListActivity.x) {
                    return 6;
                }
                if (i >= proxyListActivity.n && i < proxyListActivity.r) {
                    return 5;
                }
                return 4;
            case 15:
                if (i == 0) {
                    return 1;
                }
                return 0;
            case 16:
            default:
                return super.d(i);
            case 17:
                if (i == ((ArrayList) obj).size()) {
                    return 1;
                }
                return 0;
            case 18:
                return 0;
        }
    }

    @Override
    public final void t(defpackage.pd9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.t(pd9, int):void");
    }

    @Override
    public final void w(pd9 pd9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = pd9Var.f;
                View view = pd9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    r29 r29Var = (r29) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != r29Var.h) {
                        r29Var.h = contains;
                        r29Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        r29Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (pd9Var.f == 3 && list.contains(0)) {
                    uqb uqbVar = (uqb) view;
                    if (i == ProxyListActivity.a0(proxyListActivity)) {
                        uqbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        uqbVar.setChecked(mka.V0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(pd9Var, i);
                    return;
                }
            default:
                super.w(pd9Var, i, list);
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        osb osbVar;
        int i2;
        l82 gj5Var;
        int i3;
        m82 m82Var;
        ssa ssaVar;
        View fiaVar;
        FrameLayout frameLayout;
        brb brbVar;
        View gj5Var2;
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        stb stbVar4;
        stb stbVar5;
        View uqbVar;
        ld8 ld8Var;
        qqb qqbVar;
        View fiaVar2;
        FrameLayout frameLayout2;
        View ue6Var;
        byte b = this.c;
        int i4 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    osbVar = new gj5(context);
                } else if (i == 1) {
                    osbVar = new uqb(context);
                } else if (i == 2) {
                    osb osbVar2 = new osb(context);
                    osbVar2.setCanDisable(true);
                    osbVar = osbVar2;
                } else {
                    osbVar = new grb(context);
                }
                osbVar.setLayoutParams(new bd9(-1, -2));
                return new pd9(osbVar);
            case 1:
                Context context2 = (Context) obj2;
                o82 o82Var = (o82) obj;
                boolean z = o82Var.J;
                stb stbVar6 = o82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        gj5Var = new gj5((Context) obj2, xtb.L6, 21, 15, false, o82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View fiaVar3 = new fia(context2, (dn9) null);
                        new po2(new ColorDrawable(xtb.v0(xtb.a7, stbVar6)), xtb.W0(context2, 2131231235, xtb.b7)).x = true;
                        gj5Var = fiaVar3;
                        break;
                    case 2:
                        i2 = -2;
                        gj5Var = new grb(context2, stbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        gj5Var = new qqb(context2, stbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        j82 j82Var = new j82(this, (Context) obj2, o82Var.U ? 1 : 0, o82Var.c, i);
                        if (i == 11 && !z) {
                            j82Var.setTextRight(98);
                            j82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final p30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    p30 p30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((o82) p30Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((o82) p30Var.e).s0(-3);
                                            return;
                                        default:
                                            ((o82) p30Var.e).l0(view, (fn8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        j82Var.e();
                        j82Var.setIconsColor(xtb.o7);
                        j82Var.c(new k82(this, j82Var, i));
                        gj5Var = j82Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        m82 m82Var2 = new m82(this, (Context) obj2, o82Var.U ? 1 : 0, new View.OnClickListener(this) {
                            public final p30 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                p30 p30Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((o82) p30Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((o82) p30Var.e).s0(-3);
                                        return;
                                    default:
                                        ((o82) p30Var.e).l0(view, (fn8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, o82Var.c);
                        if (!z) {
                            m82Var2.setTextRight(140);
                            m82Var2.b().setOnClickListener(new rc1(this, m82Var2, (byte) 12));
                        }
                        int i5 = xtb.o7;
                        m82Var2.setIconsColor(i5);
                        di2 di2Var = m82Var2.r;
                        if (di2Var != null) {
                            di2Var.getCheckBoxBase().i(ol.M(6.0f));
                            CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
                            float f = m82Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        m82Var2.getCheckBox().b(-1, i5, xtb.k7);
                        m82Var2.c(new pz(this, m82Var2, (byte) 2));
                        m82Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = m82Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new pf(this, m82Var2, (byte) 2));
                        textView.setOnKeyListener(new w6(m82Var2, (byte) 2));
                        m82Var = m82Var2;
                        i2 = i3;
                        gj5Var = m82Var;
                        break;
                    case 6:
                        i2 = -2;
                        gj5Var = new uqb(context2, stbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        l82 l82Var = new l82(this, context2, o82Var.U ? 1 : 0);
                        l82Var.e();
                        if (!z) {
                            l82Var.setTextRight(98);
                            l82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final p30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    p30 p30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((o82) p30Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((o82) p30Var.e).s0(-3);
                                            return;
                                        default:
                                            ((o82) p30Var.e).l0(view, (fn8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        l82Var.setIconsColor(xtb.o7);
                        l82Var.c(new pz(this, l82Var, (byte) 1));
                        gj5Var = l82Var;
                        break;
                    case 8:
                        i3 = -2;
                        View h82Var = new h82(context2, (byte) 0);
                        h82Var.setTag(-33024);
                        m82Var = h82Var;
                        i2 = i3;
                        gj5Var = m82Var;
                        break;
                    case 9:
                        i3 = -2;
                        View tbVar = new tb((byte) 6, context2, this);
                        tbVar.setTag(-33024);
                        m82Var = tbVar;
                        i2 = i3;
                        gj5Var = m82Var;
                        break;
                    case 10:
                        i3 = -2;
                        dn8 dn8Var = new dn8(context2, stbVar6);
                        dn8Var.getCheckBox().setIcon(2131232533);
                        m82Var = dn8Var;
                        i2 = i3;
                        gj5Var = m82Var;
                        break;
                }
                return ny6.h(gj5Var, gj5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    ssaVar = new grb(context3);
                                } else {
                                    ssaVar = new qt7(context3);
                                }
                            } else {
                                ssa ssaVar2 = new ssa(context3, null);
                                ssaVar2.setCallback(new dv2(this, (byte) 14));
                                ssaVar = ssaVar2;
                            }
                        } else {
                            ssaVar = new gj5(context3);
                        }
                    } else {
                        ssaVar = new fia(context3, (dn9) null);
                    }
                } else {
                    uqb uqbVar2 = new uqb(context3);
                    uqbVar2.d(xtb.g6, xtb.O6, xtb.P6, xtb.Q6, xtb.R6);
                    uqbVar2.setTypeface(ol.o());
                    uqbVar2.setHeight(56);
                    ssaVar = uqbVar2;
                }
                return ny6.h(ssaVar, ssaVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        fiaVar = new qqb(context4);
                                    } else {
                                        fiaVar = new qt7(context4);
                                    }
                                } else {
                                    fiaVar = new grb(context4);
                                }
                            } else {
                                fiaVar = new uqb(context4);
                            }
                        } else {
                            fiaVar = new gj5(context4, 22);
                        }
                    } else {
                        fiaVar = new osb(context4);
                    }
                } else {
                    fiaVar = new fia(context4, (dn9) null);
                }
                return ny6.h(fiaVar, fiaVar, -1, -2);
            case 4:
                return new pd9(new yi4((aj4) obj, (Context) obj2));
            case 5:
                ey0 ey0Var = new ey0(0, null, (Activity) obj2);
                ey0Var.setBackground(null);
                ey0Var.setLayoutParams(new bd9(-1, -2));
                return new pd9(ey0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = op8.F(op8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new id(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(ol.M(16.0f));
                        f4a f4aVar = new f4a(launchActivity);
                        frameLayout3.a = f4aVar;
                        f4aVar.setReportChanges(true);
                        f4aVar.setDelegate(new co4((Object) frameLayout3, (byte) 0));
                        f4aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(f4aVar, tye.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new gj5(launchActivity);
                }
                frameLayout.setLayoutParams(new bd9(-1, -2));
                return new pd9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                brbVar = new grb(context5);
                            } else {
                                View osbVar3 = new osb(context5);
                                vub.h(xtb.d6, null, osbVar3);
                                brbVar = osbVar3;
                            }
                        } else {
                            brbVar = new fia(context5, (dn9) null);
                        }
                    } else {
                        brb brbVar2 = new brb(context5);
                        brbVar2.setMultilineDetail(true);
                        vub.h(xtb.d6, null, brbVar2);
                        brbVar = brbVar2;
                    }
                } else {
                    View gj5Var3 = new gj5(context5);
                    vub.h(xtb.d6, null, gj5Var3);
                    brbVar = gj5Var3;
                }
                return ny6.h(brbVar, brbVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    stbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    gj5Var2 = new gj5(context6, stbVar);
                } else if (i == 1) {
                    stbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    gj5Var2 = new uqb(context6, stbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        stbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        gj5Var2 = new qt7((Context) obj2, 21, 64, true, stbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            stbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            gj5Var2 = new grb(context6, stbVar5);
                        } else {
                            stbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            gj5Var2 = new osb(0, stbVar4, context6);
                        }
                    } else {
                        gj5Var2 = new fia(context6, (dn9) null);
                    }
                } else {
                    gj5Var2 = new brb(context6);
                }
                return new pd9(gj5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                uqbVar = new grb(context7);
                            } else {
                                uqbVar = new r38(context7);
                                uqbVar.setTag(-33024);
                            }
                        } else {
                            uqbVar = new gj5(context7);
                        }
                    } else {
                        uqbVar = new osb(context7);
                    }
                } else {
                    uqbVar = new uqb(context7);
                }
                return new pd9(uqbVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new bs6[4];
                frameLayout4.a = new le8[4];
                for (int i6 = 0; i6 < 4; i6++) {
                    frameLayout4.a[i6] = new le8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i6]);
                    frameLayout4.a[i6].setVisibility(4);
                    frameLayout4.a[i6].setTag(Integer.valueOf(i6));
                    frameLayout4.a[i6].setOnClickListener(new ov7(frameLayout4, (byte) 14));
                }
                frameLayout4.setDelegate(new i48(this, (byte) 3));
                return new pd9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    stb stbVar7 = ((ce8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new z87(frameLayout5, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, tye.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    vub.X(textView3, xtb.qg, stbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, tye.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context9);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = ol.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, tye.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new i48(this, (byte) 4));
                    ld8Var = frameLayout5;
                } else {
                    ld8 ld8Var2 = new ld8(context9);
                    ld8Var2.setOnClickListener(new ov7(this, (byte) 12));
                    ld8Var = ld8Var2;
                }
                return new pd9(ld8Var);
            case 12:
                ke8 ke8Var = (ke8) obj;
                boolean z2 = ke8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                ir3 ir3Var = new ir3(context10, null);
                                ir3Var.setForceDarkTheme(z2);
                                qqbVar = ir3Var;
                            } else {
                                qqb qqbVar2 = new qqb(23, context10, true);
                                qqbVar2.setLayoutParams(new bd9(-1, -2));
                                qqbVar = qqbVar2;
                                if (z2) {
                                    vub.W(qqbVar2.a, ke8Var.w0, null);
                                    vub.s(qqbVar2.e, xtb.ih, null, PorterDuff.Mode.MULTIPLY);
                                    qqbVar = qqbVar2;
                                }
                            }
                        } else {
                            qqbVar = new oka(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new bd9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, tye.c(-1.0f, -1));
                        qqbVar = frameLayout6;
                    }
                } else {
                    dd8 dd8Var = new dd8(context10, null);
                    dd8Var.setDelegate(new he8(this));
                    FrameLayout checkFrame = dd8Var.getCheckFrame();
                    if (ke8Var.U == 0) {
                        i4 = 0;
                    }
                    checkFrame.setVisibility(i4);
                    qqbVar = dd8Var;
                }
                return new pd9(qqbVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                af0 af0Var = new af0(context11);
                frameLayout7.a = af0Var;
                af0Var.setRoundRadius(ol.M(4.0f));
                frameLayout7.addView(af0Var, tye.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, tye.e(42, 42, 53));
                oe8 oe8Var = new oe8(context11);
                frameLayout7.e = oe8Var;
                oe8Var.setWillNotDraw(false);
                oe8Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
                frameLayout7.addView(oe8Var, tye.e(-1, 16, 83));
                oe8Var.addView(jg4.k(context11, 2131231469), tye.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                oe8Var.addView(textView4, tye.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                di2 di2Var2 = new di2(24, null, context11);
                frameLayout7.c = di2Var2;
                di2Var2.setDrawBackgroundAsArc(11);
                di2Var2.b(xtb.W9, xtb.X9, xtb.V9);
                frameLayout7.addView(di2Var2, tye.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                di2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new ov7(this, (byte) 16));
                return new pd9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        fiaVar2 = new r29((ProxyListActivity) obj, context12);
                                        vub.h(xtb.d6, null, fiaVar2);
                                    } else {
                                        fiaVar2 = new ssa(context12, null);
                                        vub.h(xtb.d6, null, fiaVar2);
                                    }
                                } else {
                                    fiaVar2 = new grb(context12);
                                }
                            } else {
                                fiaVar2 = new uqb(context12);
                                vub.h(xtb.d6, null, fiaVar2);
                            }
                        } else {
                            fiaVar2 = new gj5(context12);
                            vub.h(xtb.d6, null, fiaVar2);
                        }
                    } else {
                        fiaVar2 = new osb(context12);
                        vub.h(xtb.d6, null, fiaVar2);
                    }
                } else {
                    fiaVar2 = new fia(context12, (dn9) null);
                }
                return ny6.h(fiaVar2, fiaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                tpa tpaVar = (tpa) obj;
                if (i != 0) {
                    FrameLayout sw8Var = new sw8(context13, (byte) 8);
                    sw8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    tpaVar.k1 = textView5;
                    vub.X(textView5, xtb.J5, tpaVar.H0);
                    tpaVar.k1.setTextSize(1, 14.0f);
                    tpaVar.k1.setGravity(17);
                    tpaVar.k1.setPadding(0, 0, 0, ol.M(8.0f));
                    sw8Var.addView(tpaVar.k1, tye.c(40.0f, -1));
                    frameLayout2 = sw8Var;
                } else {
                    frameLayout2 = new qpa(54, tpaVar.H0, context13, false);
                }
                return new pd9(frameLayout2);
            case 16:
                return new pd9(new vkb((wkb) obj, ((wkb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    ue6Var = new mh3(context14, false);
                } else {
                    ue6Var = new ue6(context14);
                }
                ue6Var.setLayoutParams(new bd9(-1, -2));
                return new pd9(ue6Var);
            default:
                return new pd9(new toc((voc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(pd9 pd9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                o82 o82Var = (o82) obj;
                om8 om8Var = o82Var.z1;
                boolean z = o82Var.J;
                int i3 = pd9Var.f;
                View view = pd9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    fn8 fn8Var = (fn8) view;
                    fn8Var.setTag(1);
                    CharSequence charSequence2 = o82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743692;
                    } else {
                        i2 = 2131746162;
                    }
                    fn8Var.o(charSequence, pf6.M0(i2, null), true);
                    fn8Var.setTag(null);
                    o82Var.w0(pd9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    fn8 fn8Var2 = (fn8) view;
                    fn8Var2.setTag(1);
                    CharSequence charSequence3 = o82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    fn8Var2.o(charSequence, pf6.M0(2131746163, null), false);
                    fn8Var2.setTag(null);
                    fn8Var2.e.a(om8Var.b(-2), false);
                    o82Var.w0(pd9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = pd9Var.b();
                    fn8 fn8Var3 = (fn8) view;
                    fn8Var3.setTag(1);
                    fn8Var3.a.a(o82Var.n0, false);
                    int i4 = b2 - o82Var.F0;
                    CharSequence charSequence4 = o82Var.W[i4];
                    if (z) {
                        i = 2131743694;
                    } else {
                        i = 2131747488;
                    }
                    fn8Var3.o(charSequence4, pf6.M0(i, null), true);
                    fn8Var3.setTag(null);
                    if (o82Var.w0 == b2) {
                        EditTextBoldCursor textView = fn8Var3.getTextView();
                        textView.requestFocus();
                        o82Var.d.v(textView);
                        o82Var.w0 = -1;
                    }
                    if (!z) {
                        fn8Var3.e.a(om8Var.b(i4), false);
                    }
                    o82Var.w0(b2, view);
                    return;
                } else if (i3 == 7) {
                    fn8 fn8Var4 = (fn8) view;
                    fn8Var4.setTag(1);
                    CharSequence charSequence5 = o82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    fn8Var4.o(charSequence, pf6.M0(2131754467, null), false);
                    fn8Var4.setTag(null);
                    if (!z) {
                        fn8Var4.e.a(om8Var.b(-3), false);
                    }
                    o82Var.w0(pd9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (pd9Var.f == 3) {
                    uqb uqbVar = (uqb) pd9Var.a;
                    int b3 = pd9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        uqbVar.setChecked(mka.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        uqbVar.setChecked(mka.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        uqbVar.setChecked(mka.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        uqbVar.setChecked(mka.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = mka.a;
                        uqbVar.setChecked(gc6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = mka.a;
                        uqbVar.setChecked(gc6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (pd9Var.f == 3) {
                    uqb uqbVar2 = (uqb) pd9Var.a;
                    int b4 = pd9Var.b();
                    if (b4 == ProxyListActivity.a0(proxyListActivity)) {
                        uqbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        uqbVar2.setChecked(mka.V0);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(pd9 pd9Var) {
        switch (this.c) {
            case 1:
                o82 o82Var = (o82) this.e;
                int i = pd9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((fn8) pd9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (o82Var.U) {
                            g82 g82Var = o82Var.O;
                            if (g82Var != null) {
                                g82Var.f();
                            }
                            o82Var.n0(true);
                        }
                        o82Var.s1 = null;
                        textView.clearFocus();
                        o82Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public p30(eo4 eo4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = eo4Var;
        this.d = launchActivity;
    }

    public p30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public p30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
