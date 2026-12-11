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
public final class t82 extends xe9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public t82(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        sh3 sh3Var = new sh3();
        sh3Var.a = jh6.M0(2131743743, null);
        sh3Var.b = jh6.M0(2131743735, null);
        sh3Var.c = (byte) 0;
        sh3Var.d = (byte) 0;
        sh3Var.e = true;
        sh3Var.f = false;
        sh3Var.g = (byte) 0;
        sh3Var.h = currentTimeMillis;
        sh3Var.i = false;
        sh3Var.j = false;
        sh3Var.k = 2;
        arrayList.add(sh3Var);
        sh3 sh3Var2 = new sh3();
        sh3Var2.a = jh6.M0(2131743742, null);
        sh3Var2.b = jh6.M0(2131743734, null);
        sh3Var2.c = (byte) 1;
        sh3Var2.d = (byte) 2;
        sh3Var2.e = false;
        sh3Var2.f = false;
        sh3Var2.g = (byte) 0;
        sh3Var2.h = currentTimeMillis - 3600;
        sh3Var2.i = false;
        sh3Var2.j = false;
        sh3Var2.k = -1;
        arrayList.add(sh3Var2);
        sh3 sh3Var3 = new sh3();
        sh3Var3.a = jh6.M0(2131743741, null);
        sh3Var3.b = jh6.M0(2131743733, null);
        sh3Var3.c = (byte) 2;
        sh3Var3.d = (byte) 3;
        sh3Var3.e = false;
        sh3Var3.f = true;
        sh3Var3.g = (byte) 0;
        sh3Var3.h = currentTimeMillis - 7200;
        sh3Var3.i = false;
        sh3Var3.j = true;
        sh3Var3.k = -1;
        arrayList.add(sh3Var3);
        sh3 sh3Var4 = new sh3();
        sh3Var4.a = jh6.M0(2131743740, null);
        sh3Var4.b = jh6.M0(2131743732, null);
        sh3Var4.c = (byte) 3;
        sh3Var4.d = (byte) 0;
        sh3Var4.e = false;
        sh3Var4.f = false;
        sh3Var4.g = (byte) 2;
        sh3Var4.h = currentTimeMillis - 10800;
        sh3Var4.i = false;
        sh3Var4.j = false;
        sh3Var4.k = -1;
        arrayList.add(sh3Var4);
        sh3 sh3Var5 = new sh3();
        sh3Var5.a = jh6.M0(2131743739, null);
        sh3Var5.b = jh6.M0(2131743731, null);
        sh3Var5.c = (byte) 4;
        sh3Var5.d = (byte) 0;
        sh3Var5.e = false;
        sh3Var5.f = false;
        sh3Var5.g = (byte) 1;
        sh3Var5.h = currentTimeMillis - 14400;
        sh3Var5.i = false;
        sh3Var5.j = false;
        sh3Var5.k = 2;
        arrayList.add(sh3Var5);
        sh3 sh3Var6 = new sh3();
        sh3Var6.a = jh6.M0(2131743738, null);
        sh3Var6.b = jh6.M0(2131743730, null);
        sh3Var6.c = (byte) 5;
        sh3Var6.d = (byte) 0;
        sh3Var6.e = false;
        sh3Var6.f = false;
        sh3Var6.g = (byte) 0;
        sh3Var6.h = currentTimeMillis - 18000;
        sh3Var6.i = false;
        sh3Var6.j = false;
        sh3Var6.k = -1;
        arrayList.add(sh3Var6);
        sh3 sh3Var7 = new sh3();
        sh3Var7.a = jh6.M0(2131743737, null);
        sh3Var7.b = jh6.M0(2131743729, null);
        sh3Var7.c = (byte) 6;
        sh3Var7.d = (byte) 0;
        sh3Var7.e = false;
        sh3Var7.f = false;
        sh3Var7.g = (byte) 0;
        sh3Var7.h = currentTimeMillis - 21600;
        sh3Var7.i = true;
        sh3Var7.j = false;
        sh3Var7.k = -1;
        arrayList.add(sh3Var7);
        sh3 sh3Var8 = new sh3();
        sh3Var8.a = jh6.M0(2131743736, null);
        sh3Var8.b = jh6.M0(2131743728, null);
        sh3Var8.c = (byte) 0;
        sh3Var8.d = (byte) 0;
        sh3Var8.e = false;
        sh3Var8.f = false;
        sh3Var8.g = (byte) 0;
        sh3Var8.h = currentTimeMillis - 25200;
        sh3Var8.i = true;
        sh3Var8.j = false;
        sh3Var8.k = -1;
        arrayList.add(sh3Var8);
    }

    private final void G(defpackage.zf9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.G(zf9, int):void");
    }

    private final void H(zf9 zf9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            c68 c68Var = (c68) view;
                            c68Var.a.f(2131624323, 100, 100, null);
                            c68Var.a.d();
                            return;
                        }
                        return;
                    }
                    yk5 yk5Var = (yk5) view;
                    yk5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        yk5Var.setText(jh6.M0(2131745499, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        yk5Var.setText(jh6.M0(2131742648, null));
                        return;
                    } else {
                        return;
                    }
                }
                rtb rtbVar = (rtb) view;
                if (i == passcodeActivity.H) {
                    rtbVar.setText(jh6.M0(2131747313, null));
                    rtbVar.setBackground(null);
                    rtbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    rtbVar.setText(jh6.M0(2131753783, null));
                    hc6 textView = rtbVar.getTextView();
                    if (jh6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    rtbVar.setText(jh6.M0(2131742647, null));
                    hc6 textView2 = rtbVar.getTextView();
                    if (jh6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    rtbVar.setText(jh6.M0(2131745498, null));
                    hc6 textView3 = rtbVar.getTextView();
                    if (jh6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            avb avbVar = (avb) view;
            if (i == PasscodeActivity.b0(passcodeActivity)) {
                avbVar.b(jh6.M0(2131752519, null), true);
                if (uma.r.isEmpty()) {
                    int i4 = jwb.E6;
                    avbVar.setTag(Integer.valueOf(i4));
                    hxb.X(avbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = jwb.G6;
                avbVar.setTag(Integer.valueOf(i5));
                hxb.X(avbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.a0(passcodeActivity)) {
                int i6 = uma.x;
                if (i6 == 0) {
                    a0 = jh6.a0("AutoLockDisabled", null, 2131753785, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = jh6.a0("AutoLockInTime", null, 2131753784, jh6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = jh6.a0("AutoLockInTime", null, 2131753784, jh6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                avbVar.c(jh6.M0(2131753786, null), a0, false, true);
                int i7 = jwb.G6;
                avbVar.setTag(Integer.valueOf(i7));
                hxb.X(avbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.c0(passcodeActivity)) {
                avbVar.b(jh6.M0(2131751392, null), false);
                int i8 = jwb.q7;
                avbVar.setTag(Integer.valueOf(i8));
                hxb.X(avbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        ftb ftbVar = (ftb) view;
        if (i == PasscodeActivity.d0(passcodeActivity)) {
            ftbVar.f(jh6.M0(2131743447, null), uma.C, false);
        } else if (i == passcodeActivity.O) {
            ftbVar.f(jh6.M0(2131745497, null), uma.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = jh6.M0(2131742736, null);
            if (!c.D(PasscodeActivity.k0(passcodeActivity)).e() || !c.D(PasscodeActivity.l0(passcodeActivity)).U()) {
                z = false;
            }
            ftbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            ftbVar.f(jh6.M0(2131742735, null), c.D(PasscodeActivity.m0(passcodeActivity)).V(), false);
        }
    }

    private final void I(zf9 zf9Var, int i) {
        ng8 ng8Var = (ng8) this.e;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                xf8 xf8Var = (xf8) view;
                xf8Var.setTag(Integer.valueOf(i));
                if (i == ng8Var.E) {
                    xf8Var.a(ng8Var.O, jh6.M0(2131743686, null));
                    return;
                } else if (i == ng8Var.F) {
                    xf8Var.a(ng8Var.P, jh6.M0(2131743687, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        yf8 yf8Var = (yf8) view;
        yf8Var.setTag(Integer.valueOf(i));
        if (i == ng8Var.b) {
            yf8Var.a(jh6.M0(2131751085, null), 0, ng8Var.H);
        } else if (i == ng8Var.r) {
            yf8Var.a(jh6.M0(2131749032, null), -100, ng8Var.Q);
        } else if (i == ng8Var.d) {
            yf8Var.a(jh6.M0(2131751728, null), -100, ng8Var.J);
        } else if (i == ng8Var.c) {
            yf8Var.a(jh6.M0(2131750816, null), -100, ng8Var.I);
        } else if (i == ng8Var.f) {
            yf8Var.a(jh6.M0(2131742426, null), -100, ng8Var.K);
        } else if (i == ng8Var.e) {
            yf8Var.a(jh6.M0(2131745603, null), -100, ng8Var.L);
        } else if (i == ng8Var.w) {
            yf8Var.a(jh6.M0(2131743095, null), 0, ng8Var.S);
        } else if (i == ng8Var.s) {
            yf8Var.a(jh6.M0(2131745115, null), -100, ng8Var.R);
        } else if (i == ng8Var.x) {
            yf8Var.a(jh6.M0(2131749271, null), 0, ng8Var.T);
        } else if (i == ng8Var.y) {
            yf8Var.a(jh6.M0(2131745017, null), 0, ng8Var.V);
        } else if (i == ng8Var.h) {
            yf8Var.a(jh6.M0(2131750805, null), 0, ng8Var.M);
        } else if (i == ng8Var.n) {
            yf8Var.a(jh6.M0(2131744943, null), 0, ng8Var.N);
        }
    }

    private final void J(zf9 zf9Var, int i) {
        boolean Q0;
        boolean z;
        vg8 vg8Var = (vg8) this.e;
        lt6 lt6Var = vg8Var.K;
        ArrayList arrayList = vg8Var.n;
        ArrayList arrayList2 = vg8Var.c;
        HashMap hashMap = vg8Var.b;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        btb btbVar = (btb) view;
                        if (i < arrayList.size()) {
                            btbVar.o(2131232337, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            btbVar.o(2131232104, jh6.M0(2131752026, null), false);
                            return;
                        }
                    }
                    return;
                }
                vt6 vt6Var = (vt6) lt6Var.e.get(i);
                wma wmaVar = (wma) view;
                wmaVar.setPhotoEntry(vt6Var);
                wmaVar.b(hashMap.containsKey(Integer.valueOf(vt6Var.C)), false);
                wmaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = vg8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        of8 of8Var = (of8) view;
        of8Var.setItemSize(vg8Var.S);
        lf0 imageView = of8Var.getImageView();
        of8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (lt6Var != null) {
            vt6 vt6Var2 = (vt6) lt6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            of8Var.e(vt6Var2, z, true, false, false);
            int i5 = vt6Var2.C;
            if (vg8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            of8Var.c(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(vt6Var2.I);
        } else {
            zt6 zt6Var = (zt6) vg8Var.f.get(i);
            of8Var.f(zt6Var);
            of8Var.getVideoInfoContainer().setVisibility(4);
            if (vg8Var.e) {
                i3 = arrayList2.indexOf(zt6Var.B);
            }
            of8Var.c(i3, hashMap.containsKey(zt6Var.B), false);
            Q0 = PhotoViewer.Q0(zt6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        of8Var.getCheckBox().setVisibility((vg8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(zf9 zf9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        ah8 ah8Var = (ah8) zf9Var.a;
        int M = am.M(85.0f);
        if (i != 0) {
            i2 = am.M(6.0f);
        } else {
            i2 = 0;
        }
        ah8Var.f = M;
        mi2 mi2Var = ah8Var.c;
        lf0 lf0Var = ah8Var.a;
        zg8 zg8Var = ah8Var.e;
        ah8Var.h = i2;
        ((FrameLayout.LayoutParams) ah8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) lf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) zg8Var.getLayoutParams()).rightMargin = i2;
        lf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof vt6) {
            vt6 vt6Var = (vt6) obj;
            int i3 = vt6Var.C;
            ah8Var.setTag(vt6Var);
            zg8Var.setVisibility(4);
            String str = vt6Var.c;
            if (str != null) {
                lf0Var.p(str, null, context.getResources().getDrawable(2131232476));
            } else if (vt6Var.I != null) {
                lf0Var.s(vt6Var.J, vt6Var.K, true);
                if (vt6Var.b && !vt6Var.d()) {
                    zg8Var.setVisibility(0);
                    ah8Var.d.setText(am.h0(vt6Var.E, false, false));
                    lf0Var.p("vthumb://" + i3 + ":" + vt6Var.I, null, context.getResources().getDrawable(2131232476));
                } else {
                    StringBuilder m = gp9.m(i3, "thumb://", ":");
                    m.append(vt6Var.I);
                    lf0Var.p(m.toString(), null, context.getResources().getDrawable(2131232476));
                }
            } else {
                lf0Var.setImageResource(2131232476);
            }
            mi2Var.a.f(-1, true, false);
            mi2Var.setVisibility(0);
        } else if (obj instanceof zt6) {
            zt6 zt6Var = (zt6) obj;
            ah8Var.setTag(zt6Var);
            ah8Var.setImage(zt6Var);
            zg8Var.setVisibility(4);
            mi2Var.a.f(-1, true, false);
            mi2Var.setVisibility(0);
        }
    }

    private final void L(zf9 zf9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                avb avbVar = (avb) view;
                hxb.X(avbVar.getTextView(), jwb.G6, null);
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M0 = jh6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    avbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    hxb.X(avbVar.getTextView(), jwb.p7, null);
                    avbVar.b(jh6.M0(2131751539, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                yk5 yk5Var = (yk5) view;
                if (i == proxyListActivity.h) {
                    yk5Var.setText(jh6.M0(2131746263, null));
                    return;
                }
                return;
            case 3:
                ftb ftbVar = (ftb) view;
                if (i == ProxyListActivity.b0(proxyListActivity)) {
                    String M02 = jh6.M0(2131743357, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    ftbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    ftbVar.f(jh6.M0(2131743359, null), uma.V0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                rtb rtbVar = (rtb) view;
                if (i == proxyListActivity.y) {
                    rtbVar.setText(jh6.M0(2131746261, null));
                    return;
                }
                return;
            case 5:
                i59 i59Var = (i59) view;
                tma tmaVar = (tma) arrayList2.get(i - proxyListActivity.n);
                i59Var.setProxy(tmaVar);
                if (uma.w1 == tmaVar) {
                    z = true;
                } else {
                    z = false;
                }
                i59Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                i59Var.h = contains;
                i59Var.f.a(contains, false);
                i59Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    eva evaVar = (eva) view;
                    ArrayList arrayList3 = new ArrayList(j59.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = jh6.a0(null, null, 2131746260, arrayList3.get(i3));
                    }
                    evaVar.setCallback(new dc8((byte) 13));
                    evaVar.b(uma.W0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(zf9 zf9Var, int i) {
        String str;
        inb inbVar = (inb) zf9Var.a;
        jnb jnbVar = (jnb) this.d;
        ArrayList arrayList = jnbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((nx6) arrayList.get(i)).a;
        }
        int direction = jnbVar.getDirection();
        int i2 = inb.h;
        inbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = inbVar.b;
                if (!(drawable instanceof pm) || ((pm) drawable).h() != parseLong) {
                    inbVar.setImageDrawable(pm.m(djc.t0, parseLong, null, inbVar.f.d()));
                }
            } catch (Exception unused) {
                inbVar.setImageDrawable(null);
            }
        } else {
            inbVar.setImageDrawable(ay3.f(str));
        }
        if (inbVar.d != direction) {
            inbVar.d = direction;
            inbVar.requestLayout();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = zf9Var.b();
                v82 v82Var = (v82) obj;
                if (b2 != v82Var.G0 && b2 != v82Var.S0 && b2 != v82Var.N0 && b2 != v82Var.R0 && b2 != v82Var.O0 && b2 != v82Var.T0 && b2 != v82Var.P0 && b2 != v82Var.Q0 && b2 != v82Var.U0 && b2 != v82Var.V0 && b2 != v82Var.Z0.b && b2 != v82Var.Y0.b && b2 != v82Var.X0) {
                    return false;
                }
                return true;
            case 1:
                int b3 = zf9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.f0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.d0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = zf9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.g0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.b0(dataSettingsActivity) && b4 != DataSettingsActivity.a0(dataSettingsActivity) && b4 != dataSettingsActivity.F && b4 != dataSettingsActivity.E && b4 != dataSettingsActivity.G && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.L && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.e0(dataSettingsActivity) && b4 != DataSettingsActivity.f0(dataSettingsActivity) && b4 != DataSettingsActivity.d0(dataSettingsActivity) && b4 != DataSettingsActivity.c0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (zr8.G(3)[zf9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = zf9Var.b();
                qn6 qn6Var = (qn6) obj;
                if (b5 != qn6Var.c && b5 != qn6Var.d && b5 != qn6Var.e && b5 != qn6Var.f && b5 != qn6Var.h && b5 != qn6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = zf9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.E || b6 == notificationsSettingsActivity.F || b6 == notificationsSettingsActivity.L || b6 == notificationsSettingsActivity.N || b6 == notificationsSettingsActivity.T || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.M || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.G || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.U || b6 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 8:
                int b7 = zf9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b7 != PasscodeActivity.d0(passcodeActivity) && b7 != PasscodeActivity.a0(passcodeActivity) && b7 != passcodeActivity.O && b7 != PasscodeActivity.b0(passcodeActivity) && b7 != PasscodeActivity.c0(passcodeActivity) && b7 != passcodeActivity.K && b7 != passcodeActivity.L) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
                vg8 vg8Var = (vg8) obj;
                if (vg8Var.K == null) {
                    if (TextUtils.isEmpty(vg8Var.w)) {
                        if (zf9Var.f != 3) {
                            return false;
                        }
                    } else if (zf9Var.b() >= vg8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = zf9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.b0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.a0(proxyListActivity) && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (zf9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (zf9Var.f == 1) {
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
        boolean M = ProxyListActivity.c0(proxyListActivity).M();
        if (size > 0) {
            ProxyListActivity.d0(proxyListActivity).Z(size, M);
            if (!M) {
                ProxyListActivity.e0(proxyListActivity).g0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (M) {
            ProxyListActivity.f0(proxyListActivity).L();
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

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        int i2 = proxyListActivity.n;
        if (i >= i2 && i < proxyListActivity.r) {
            tma tmaVar = (tma) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(tmaVar)) {
                arrayList.remove(tmaVar);
            } else {
                arrayList.add(tmaVar);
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
                return ((v82) obj).c1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).U;
            case 3:
                return ((rj4) obj).h.size();
            case 4:
                int size = ((mk4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 5:
                return ((so4) obj).F.size();
            case 6:
                return ((qn6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                hf8 hf8Var = (hf8) obj;
                ArrayList arrayList = hf8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / hf8Var.n);
            case 10:
                return ((ng8) obj).G;
            case 11:
                vg8 vg8Var = (vg8) obj;
                ArrayList arrayList2 = vg8Var.n;
                ArrayList arrayList3 = vg8Var.f;
                lt6 lt6Var = vg8Var.K;
                if (lt6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(vg8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!vg8Var.s ? 1 : 0);
                }
                return lt6Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                uk8 uk8Var = photoViewer.d;
                if (uk8Var == null || uk8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return dj6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((jnb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((brc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((rj4) obj).m0.get(i);
                break;
            case 10:
            case 11:
                return i;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.b0(proxyListActivity)) {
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
                    return ((tma) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((jnb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((nx6) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((yqc) ((brc) obj).h.get(i)).a;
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
                v82 v82Var = (v82) obj;
                if (i != v82Var.N0 && i != v82Var.R0 && i != v82Var.S0 && i != v82Var.O0 && i != v82Var.P0 && i != v82Var.Q0 && i != v82Var.T0 && i != v82Var.Y0.b && i != v82Var.Z0.b) {
                    if (i == v82Var.x0 || i == v82Var.E0 || i == v82Var.I0 || i == v82Var.A0) {
                        return 0;
                    }
                    if (i == v82Var.D0) {
                        return 1;
                    }
                    if (i == v82Var.H0 || i == v82Var.J0 || i == v82Var.C0 || i == v82Var.W0) {
                        return 2;
                    }
                    if (i == v82Var.G0 || i == v82Var.U0 || i == v82Var.X0) {
                        return 3;
                    }
                    if (i == v82Var.y0) {
                        return 4;
                    }
                    if (i == v82Var.z0) {
                        return 11;
                    }
                    if (i == v82Var.B0) {
                        return 7;
                    }
                    if (i == v82Var.K0 || i == v82Var.L0 || i == v82Var.V0) {
                        return 6;
                    }
                    if (i == v82Var.M0) {
                        return 8;
                    }
                    if (i != 0) {
                        return 5;
                    }
                    return 9;
                }
                return 10;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (i == DataAutoDownloadActivity.a0(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.e0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.c0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.f0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.d0(dataAutoDownloadActivity)) {
                    return 5;
                }
                return 4;
            case 2:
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
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.e0(dataSettingsActivity) || i == DataSettingsActivity.f0(dataSettingsActivity) || i == DataSettingsActivity.d0(dataSettingsActivity)) {
                    return 5;
                }
                if (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) {
                    return 6;
                }
                return 1;
            case 3:
            case 4:
                return 0;
            case 5:
                return zr8.F(((ko4) ((so4) obj).F.get(i)).b);
            case 6:
                qn6 qn6Var = (qn6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == qn6Var.c || i == qn6Var.d || i == qn6Var.e || i == qn6Var.f || i == qn6Var.h) {
                    return 1;
                }
                if (i == qn6Var.n) {
                    return 2;
                }
                if (i == qn6Var.r) {
                    return 3;
                }
                return 4;
            case 7:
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
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i != PasscodeActivity.d0(passcodeActivity) && i != passcodeActivity.O && i != passcodeActivity.L && i != passcodeActivity.K) {
                    if (i == PasscodeActivity.b0(passcodeActivity) || i == PasscodeActivity.a0(passcodeActivity) || i == PasscodeActivity.c0(passcodeActivity)) {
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
            case 9:
                return 0;
            case 10:
                ng8 ng8Var = (ng8) obj;
                if (i == ng8Var.E || i == ng8Var.F) {
                    return 1;
                }
                return 0;
            case 11:
                vg8 vg8Var = (vg8) obj;
                ArrayList arrayList = vg8Var.f;
                if (vg8Var.Z) {
                    return 2;
                }
                if (vg8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i != vg8Var.n.size()) {
                            return 3;
                        }
                        return 4;
                    } else if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                if (i == ProxyListActivity.a0(proxyListActivity) || i == proxyListActivity.E) {
                    return 1;
                }
                if (i == ProxyListActivity.b0(proxyListActivity) || i == proxyListActivity.w) {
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
            case 14:
                if (i == 0) {
                    return 1;
                }
                return 0;
            case 15:
            default:
                return super.d(i);
            case 16:
                if (i == ((ArrayList) obj).size()) {
                    return 1;
                }
                return 0;
            case 17:
                return 0;
        }
    }

    @Override
    public final void t(defpackage.zf9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.t(zf9, int):void");
    }

    @Override
    public final void u(zf9 zf9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = zf9Var.f;
                View view = zf9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    i59 i59Var = (i59) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != i59Var.h) {
                        i59Var.h = contains;
                        i59Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        i59Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (zf9Var.f == 3 && list.contains(0)) {
                    ftb ftbVar = (ftb) view;
                    if (i == ProxyListActivity.b0(proxyListActivity)) {
                        ftbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        ftbVar.setChecked(uma.V0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(zf9Var, i);
                    return;
                }
            default:
                super.u(zf9Var, i, list);
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        int i2;
        View yk5Var;
        int i3;
        s82 s82Var;
        eva evaVar;
        View mkaVar;
        FrameLayout frameLayout;
        mtb mtbVar;
        View yk5Var2;
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        ewb ewbVar4;
        ewb ewbVar5;
        View ftbVar;
        xf8 xf8Var;
        btb btbVar;
        View mkaVar2;
        FrameLayout frameLayout2;
        View og6Var;
        byte b = this.c;
        int i4 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                v82 v82Var = (v82) obj;
                boolean z = v82Var.J;
                ewb ewbVar6 = v82Var.c;
                switch (i) {
                    case 0:
                        i2 = -1;
                        yk5Var = new yk5((Context) obj2, jwb.L6, 21, 15, false, v82Var.c);
                        break;
                    case 1:
                        i2 = -1;
                        View mkaVar3 = new mka(context, (gp9) null);
                        new zo2(new ColorDrawable(jwb.w0(jwb.a7, ewbVar6)), jwb.X0(context, 2131231235, jwb.b7)).x = true;
                        yk5Var = mkaVar3;
                        break;
                    case 2:
                        i3 = -1;
                        s82Var = new rtb(context, ewbVar6);
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                    case 3:
                        i3 = -1;
                        s82Var = new btb(context, ewbVar6);
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                    case 4:
                    case 11:
                        i3 = -1;
                        p82 p82Var = new p82(this, (Context) obj2, v82Var.U ? 1 : 0, v82Var.c, i);
                        if (i == 11 && !z) {
                            p82Var.setTextRight(98);
                            p82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final t82 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    t82 t82Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((v82) t82Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((v82) t82Var.e).s0(-3);
                                            return;
                                        default:
                                            ((v82) t82Var.e).l0(view, (qp8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        p82Var.e();
                        p82Var.setIconsColor(jwb.o7);
                        p82Var.c(new q82(this, p82Var, i));
                        s82Var = p82Var;
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                    case 5:
                    default:
                        i3 = -1;
                        s82 s82Var2 = new s82(this, (Context) obj2, v82Var.U ? 1 : 0, new View.OnClickListener(this) {
                            public final t82 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                t82 t82Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((v82) t82Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((v82) t82Var.e).s0(-3);
                                        return;
                                    default:
                                        ((v82) t82Var.e).l0(view, (qp8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, v82Var.c);
                        if (!z) {
                            s82Var2.setTextRight(140);
                            s82Var2.b().setOnClickListener(new cd1(this, s82Var2, (byte) 12));
                        }
                        int i5 = jwb.o7;
                        s82Var2.setIconsColor(i5);
                        mi2 mi2Var = s82Var2.r;
                        if (mi2Var != null) {
                            mi2Var.getCheckBoxBase().i(am.M(6.0f));
                            CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
                            float f = s82Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        s82Var2.getCheckBox().b(-1, i5, jwb.k7);
                        s82Var2.c(new a00(this, s82Var2, (byte) 2));
                        s82Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = s82Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new bg(this, s82Var2, (byte) 2));
                        textView.setOnKeyListener(new y6(s82Var2, (byte) 2));
                        s82Var = s82Var2;
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                    case 6:
                        i3 = -1;
                        s82Var = new ftb(context, ewbVar6);
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                    case 7:
                        i3 = -1;
                        r82 r82Var = new r82(this, context, v82Var.U ? 1 : 0);
                        r82Var.e();
                        if (!z) {
                            r82Var.setTextRight(98);
                            r82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final t82 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    t82 t82Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((v82) t82Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((v82) t82Var.e).s0(-3);
                                            return;
                                        default:
                                            ((v82) t82Var.e).l0(view, (qp8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        r82Var.setIconsColor(jwb.o7);
                        r82Var.c(new a00(this, r82Var, (byte) 1));
                        s82Var = r82Var;
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                    case 8:
                        i3 = -1;
                        View n82Var = new n82(context, (byte) 0);
                        n82Var.setTag(-33024);
                        s82Var = n82Var;
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                    case 9:
                        i3 = -1;
                        View vbVar = new vb((byte) 6, context, this);
                        vbVar.setTag(-33024);
                        s82Var = vbVar;
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                    case 10:
                        i3 = -1;
                        op8 op8Var = new op8(context, ewbVar6);
                        op8Var.getCheckBox().setIcon(2131232539);
                        s82Var = op8Var;
                        i2 = i3;
                        yk5Var = s82Var;
                        break;
                }
                return xz6.h(yk5Var, yk5Var, i2, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    evaVar = new rtb(context2);
                                } else {
                                    evaVar = new cw7(context2);
                                }
                            } else {
                                eva evaVar2 = new eva(context2, null);
                                evaVar2.setCallback(new lv2(this, (byte) 14));
                                evaVar = evaVar2;
                            }
                        } else {
                            evaVar = new yk5(context2);
                        }
                    } else {
                        evaVar = new mka(context2, (gp9) null);
                    }
                } else {
                    ftb ftbVar2 = new ftb(context2);
                    ftbVar2.d(jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
                    ftbVar2.setTypeface(am.o());
                    ftbVar2.setHeight(56);
                    evaVar = ftbVar2;
                }
                return xz6.h(evaVar, evaVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        mkaVar = new btb(context3);
                                    } else {
                                        mkaVar = new cw7(context3);
                                    }
                                } else {
                                    mkaVar = new rtb(context3);
                                }
                            } else {
                                mkaVar = new ftb(context3);
                            }
                        } else {
                            mkaVar = new yk5(context3, 22);
                        }
                    } else {
                        mkaVar = new avb(context3);
                    }
                } else {
                    mkaVar = new mka(context3, (gp9) null);
                }
                return xz6.h(mkaVar, mkaVar, -1, -2);
            case 3:
                return new zf9(new pj4((rj4) obj, (Context) obj2));
            case 4:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new lf9(-1, -2));
                return new zf9(py0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = zr8.F(zr8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new ld(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(am.M(16.0f));
                        l6a l6aVar = new l6a(launchActivity);
                        frameLayout3.a = l6aVar;
                        l6aVar.setReportChanges(true);
                        l6aVar.setDelegate(new fj4((Object) frameLayout3, (byte) 2));
                        l6aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(l6aVar, b1f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new yk5(launchActivity);
                }
                frameLayout.setLayoutParams(new lf9(-1, -2));
                return new zf9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                mtbVar = new rtb(context4);
                            } else {
                                View avbVar = new avb(context4);
                                hxb.h(jwb.d6, null, avbVar);
                                mtbVar = avbVar;
                            }
                        } else {
                            mtbVar = new mka(context4, (gp9) null);
                        }
                    } else {
                        mtb mtbVar2 = new mtb(context4);
                        mtbVar2.setMultilineDetail(true);
                        hxb.h(jwb.d6, null, mtbVar2);
                        mtbVar = mtbVar2;
                    }
                } else {
                    View yk5Var3 = new yk5(context4);
                    hxb.h(jwb.d6, null, yk5Var3);
                    mtbVar = yk5Var3;
                }
                return xz6.h(mtbVar, mtbVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    ewbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    yk5Var2 = new yk5(context5, ewbVar);
                } else if (i == 1) {
                    ewbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    yk5Var2 = new ftb(context5, ewbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        ewbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        yk5Var2 = new cw7((Context) obj2, 21, 64, true, ewbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            ewbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            yk5Var2 = new rtb(context5, ewbVar5);
                        } else {
                            ewbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            yk5Var2 = new avb(0, ewbVar4, context5);
                        }
                    } else {
                        yk5Var2 = new mka(context5, (gp9) null);
                    }
                } else {
                    yk5Var2 = new mtb(context5);
                }
                return new zf9(yk5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                ftbVar = new rtb(context6);
                            } else {
                                ftbVar = new c68(context6);
                                ftbVar.setTag(-33024);
                            }
                        } else {
                            ftbVar = new yk5(context6);
                        }
                    } else {
                        ftbVar = new avb(context6);
                    }
                } else {
                    ftbVar = new ftb(context6);
                }
                return new zf9(ftbVar);
            case 9:
                Context context7 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context7);
                frameLayout4.e = new Paint();
                frameLayout4.b = new lt6[4];
                frameLayout4.a = new wg8[4];
                for (int i6 = 0; i6 < 4; i6++) {
                    frameLayout4.a[i6] = new wg8(frameLayout4, context7);
                    frameLayout4.addView(frameLayout4.a[i6]);
                    frameLayout4.a[i6].setVisibility(4);
                    frameLayout4.a[i6].setTag(Integer.valueOf(i6));
                    frameLayout4.a[i6].setOnClickListener(new fb7(frameLayout4, (byte) 18));
                }
                frameLayout4.setDelegate(new e68(this, (byte) 4));
                return new zf9(frameLayout4);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    ewb ewbVar7 = ((ng8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context8);
                    frameLayout5.e = new ic7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, b1f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    frameLayout5.b = textView3;
                    hxb.X(textView3, jwb.og, ewbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, b1f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context8);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = am.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, b1f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new e68(this, (byte) 5));
                    xf8Var = frameLayout5;
                } else {
                    xf8 xf8Var2 = new xf8(context8);
                    xf8Var2.setOnClickListener(new fb7(this, (byte) 16));
                    xf8Var = xf8Var2;
                }
                return new zf9(xf8Var);
            case 11:
                vg8 vg8Var = (vg8) obj;
                boolean z2 = vg8Var.s0;
                Context context9 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                qr3 qr3Var = new qr3(context9, null);
                                qr3Var.setForceDarkTheme(z2);
                                btbVar = qr3Var;
                            } else {
                                btb btbVar2 = new btb(23, context9, true);
                                btbVar2.setLayoutParams(new lf9(-1, -2));
                                btbVar = btbVar2;
                                if (z2) {
                                    hxb.W(btbVar2.a, vg8Var.w0, null);
                                    hxb.s(btbVar2.e, jwb.gh, null, PorterDuff.Mode.MULTIPLY);
                                    btbVar = btbVar2;
                                }
                            }
                        } else {
                            btbVar = new wma(1, null, context9);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context9);
                        frameLayout6.setLayoutParams(new lf9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, b1f.c(-1.0f, -1));
                        btbVar = frameLayout6;
                    }
                } else {
                    of8 of8Var = new of8(context9, null);
                    of8Var.setDelegate(new sg8(this));
                    FrameLayout checkFrame = of8Var.getCheckFrame();
                    if (vg8Var.U == 0) {
                        i4 = 0;
                    }
                    checkFrame.setVisibility(i4);
                    btbVar = of8Var;
                }
                return new zf9(btbVar);
            case 12:
                Context context10 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context10);
                frameLayout7.setWillNotDraw(false);
                lf0 lf0Var = new lf0(context10);
                frameLayout7.a = lf0Var;
                lf0Var.setRoundRadius(am.M(4.0f));
                frameLayout7.addView(lf0Var, b1f.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context10);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, b1f.e(42, 42, 53));
                zg8 zg8Var = new zg8(context10);
                frameLayout7.e = zg8Var;
                zg8Var.setWillNotDraw(false);
                zg8Var.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
                frameLayout7.addView(zg8Var, b1f.e(-1, 16, 83));
                zg8Var.addView(ah4.k(context10, 2131231469), b1f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                zg8Var.addView(textView4, b1f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                mi2 mi2Var2 = new mi2(24, null, context10);
                frameLayout7.c = mi2Var2;
                mi2Var2.setDrawBackgroundAsArc(11);
                mi2Var2.b(jwb.W9, jwb.X9, jwb.V9);
                frameLayout7.addView(mi2Var2, b1f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                mi2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new fb7(this, (byte) 20));
                return new zf9(frameLayout7);
            case 13:
                Context context11 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        mkaVar2 = new i59((ProxyListActivity) obj, context11);
                                        hxb.h(jwb.d6, null, mkaVar2);
                                    } else {
                                        mkaVar2 = new eva(context11, null);
                                        hxb.h(jwb.d6, null, mkaVar2);
                                    }
                                } else {
                                    mkaVar2 = new rtb(context11);
                                }
                            } else {
                                mkaVar2 = new ftb(context11);
                                hxb.h(jwb.d6, null, mkaVar2);
                            }
                        } else {
                            mkaVar2 = new yk5(context11);
                            hxb.h(jwb.d6, null, mkaVar2);
                        }
                    } else {
                        mkaVar2 = new avb(context11);
                        hxb.h(jwb.d6, null, mkaVar2);
                    }
                } else {
                    mkaVar2 = new mka(context11, (gp9) null);
                }
                return xz6.h(mkaVar2, mkaVar2, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                bsa bsaVar = (bsa) obj;
                if (i != 0) {
                    FrameLayout dz8Var = new dz8(context12, (byte) 8);
                    dz8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    bsaVar.k1 = textView5;
                    hxb.X(textView5, jwb.J5, bsaVar.H0);
                    bsaVar.k1.setTextSize(1, 14.0f);
                    bsaVar.k1.setGravity(17);
                    bsaVar.k1.setPadding(0, 0, 0, am.M(8.0f));
                    dz8Var.addView(bsaVar.k1, b1f.c(40.0f, -1));
                    frameLayout2 = dz8Var;
                } else {
                    frameLayout2 = new yra(54, bsaVar.H0, context12, false);
                }
                return new zf9(frameLayout2);
            case 15:
                return new zf9(new inb((jnb) obj, ((jnb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                if (i == 0) {
                    og6Var = new xh3(context13, false);
                } else {
                    og6Var = new og6(context13);
                }
                og6Var.setLayoutParams(new lf9(-1, -2));
                return new zf9(og6Var);
            default:
                return new zf9(new zqc((brc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(zf9 zf9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                v82 v82Var = (v82) obj;
                zo8 zo8Var = v82Var.z1;
                boolean z = v82Var.J;
                int i3 = zf9Var.f;
                View view = zf9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    qp8 qp8Var = (qp8) view;
                    qp8Var.setTag(1);
                    CharSequence charSequence2 = v82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743625;
                    } else {
                        i2 = 2131746106;
                    }
                    qp8Var.o(charSequence, jh6.M0(i2, null), true);
                    qp8Var.setTag(null);
                    v82Var.w0(zf9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    qp8 qp8Var2 = (qp8) view;
                    qp8Var2.setTag(1);
                    CharSequence charSequence3 = v82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    qp8Var2.o(charSequence, jh6.M0(2131746107, null), false);
                    qp8Var2.setTag(null);
                    qp8Var2.e.a(zo8Var.b(-2), false);
                    v82Var.w0(zf9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = zf9Var.b();
                    qp8 qp8Var3 = (qp8) view;
                    qp8Var3.setTag(1);
                    qp8Var3.a.a(v82Var.n0, false);
                    int i4 = b2 - v82Var.F0;
                    CharSequence charSequence4 = v82Var.W[i4];
                    if (z) {
                        i = 2131743627;
                    } else {
                        i = 2131747432;
                    }
                    qp8Var3.o(charSequence4, jh6.M0(i, null), true);
                    qp8Var3.setTag(null);
                    if (v82Var.w0 == b2) {
                        EditTextBoldCursor textView = qp8Var3.getTextView();
                        textView.requestFocus();
                        v82Var.d.w(textView);
                        v82Var.w0 = -1;
                    }
                    if (!z) {
                        qp8Var3.e.a(zo8Var.b(i4), false);
                    }
                    v82Var.w0(b2, view);
                    return;
                } else if (i3 == 7) {
                    qp8 qp8Var4 = (qp8) view;
                    qp8Var4.setTag(1);
                    CharSequence charSequence5 = v82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    qp8Var4.o(charSequence, jh6.M0(2131754467, null), false);
                    qp8Var4.setTag(null);
                    if (!z) {
                        qp8Var4.e.a(zo8Var.b(-3), false);
                    }
                    v82Var.w0(zf9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (zf9Var.f == 3) {
                    ftb ftbVar = (ftb) zf9Var.a;
                    int b3 = zf9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        ftbVar.setChecked(uma.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        ftbVar.setChecked(uma.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        ftbVar.setChecked(uma.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        ftbVar.setChecked(uma.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = uma.a;
                        ftbVar.setChecked(ae6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = uma.a;
                        ftbVar.setChecked(ae6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (zf9Var.f == 3) {
                    ftb ftbVar2 = (ftb) zf9Var.a;
                    int b4 = zf9Var.b();
                    if (b4 == ProxyListActivity.b0(proxyListActivity)) {
                        ftbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        ftbVar2.setChecked(uma.V0);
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
    public final void z(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                v82 v82Var = (v82) this.e;
                int i = zf9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((qp8) zf9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (v82Var.U) {
                            m82 m82Var = v82Var.O;
                            if (m82Var != null) {
                                m82Var.f();
                            }
                            v82Var.n0(true);
                        }
                        v82Var.s1 = null;
                        textView.clearFocus();
                        v82Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public t82(so4 so4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = so4Var;
        this.d = launchActivity;
    }

    public t82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public t82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
