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
public final class t82 extends fg9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public t82(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        fi3 fi3Var = new fi3();
        fi3Var.a = ki6.M0(2131743727, null);
        fi3Var.b = ki6.M0(2131743719, null);
        fi3Var.c = (byte) 0;
        fi3Var.d = (byte) 0;
        fi3Var.e = true;
        fi3Var.f = false;
        fi3Var.g = (byte) 0;
        fi3Var.h = currentTimeMillis;
        fi3Var.i = false;
        fi3Var.j = false;
        fi3Var.k = 2;
        arrayList.add(fi3Var);
        fi3 fi3Var2 = new fi3();
        fi3Var2.a = ki6.M0(2131743726, null);
        fi3Var2.b = ki6.M0(2131743718, null);
        fi3Var2.c = (byte) 1;
        fi3Var2.d = (byte) 2;
        fi3Var2.e = false;
        fi3Var2.f = false;
        fi3Var2.g = (byte) 0;
        fi3Var2.h = currentTimeMillis - 3600;
        fi3Var2.i = false;
        fi3Var2.j = false;
        fi3Var2.k = -1;
        arrayList.add(fi3Var2);
        fi3 fi3Var3 = new fi3();
        fi3Var3.a = ki6.M0(2131743725, null);
        fi3Var3.b = ki6.M0(2131743717, null);
        fi3Var3.c = (byte) 2;
        fi3Var3.d = (byte) 3;
        fi3Var3.e = false;
        fi3Var3.f = true;
        fi3Var3.g = (byte) 0;
        fi3Var3.h = currentTimeMillis - 7200;
        fi3Var3.i = false;
        fi3Var3.j = true;
        fi3Var3.k = -1;
        arrayList.add(fi3Var3);
        fi3 fi3Var4 = new fi3();
        fi3Var4.a = ki6.M0(2131743724, null);
        fi3Var4.b = ki6.M0(2131743716, null);
        fi3Var4.c = (byte) 3;
        fi3Var4.d = (byte) 0;
        fi3Var4.e = false;
        fi3Var4.f = false;
        fi3Var4.g = (byte) 2;
        fi3Var4.h = currentTimeMillis - 10800;
        fi3Var4.i = false;
        fi3Var4.j = false;
        fi3Var4.k = -1;
        arrayList.add(fi3Var4);
        fi3 fi3Var5 = new fi3();
        fi3Var5.a = ki6.M0(2131743723, null);
        fi3Var5.b = ki6.M0(2131743715, null);
        fi3Var5.c = (byte) 4;
        fi3Var5.d = (byte) 0;
        fi3Var5.e = false;
        fi3Var5.f = false;
        fi3Var5.g = (byte) 1;
        fi3Var5.h = currentTimeMillis - 14400;
        fi3Var5.i = false;
        fi3Var5.j = false;
        fi3Var5.k = 2;
        arrayList.add(fi3Var5);
        fi3 fi3Var6 = new fi3();
        fi3Var6.a = ki6.M0(2131743722, null);
        fi3Var6.b = ki6.M0(2131743714, null);
        fi3Var6.c = (byte) 5;
        fi3Var6.d = (byte) 0;
        fi3Var6.e = false;
        fi3Var6.f = false;
        fi3Var6.g = (byte) 0;
        fi3Var6.h = currentTimeMillis - 18000;
        fi3Var6.i = false;
        fi3Var6.j = false;
        fi3Var6.k = -1;
        arrayList.add(fi3Var6);
        fi3 fi3Var7 = new fi3();
        fi3Var7.a = ki6.M0(2131743721, null);
        fi3Var7.b = ki6.M0(2131743713, null);
        fi3Var7.c = (byte) 6;
        fi3Var7.d = (byte) 0;
        fi3Var7.e = false;
        fi3Var7.f = false;
        fi3Var7.g = (byte) 0;
        fi3Var7.h = currentTimeMillis - 21600;
        fi3Var7.i = true;
        fi3Var7.j = false;
        fi3Var7.k = -1;
        arrayList.add(fi3Var7);
        fi3 fi3Var8 = new fi3();
        fi3Var8.a = ki6.M0(2131743720, null);
        fi3Var8.b = ki6.M0(2131743712, null);
        fi3Var8.c = (byte) 0;
        fi3Var8.d = (byte) 0;
        fi3Var8.e = false;
        fi3Var8.f = false;
        fi3Var8.g = (byte) 0;
        fi3Var8.h = currentTimeMillis - 25200;
        fi3Var8.i = true;
        fi3Var8.j = false;
        fi3Var8.k = -1;
        arrayList.add(fi3Var8);
    }

    private final void G(defpackage.hh9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.G(hh9, int):void");
    }

    private final void H(hh9 hh9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            j78 j78Var = (j78) view;
                            j78Var.a.f(2131624323, 100, 100, null);
                            j78Var.a.d();
                            return;
                        }
                        return;
                    }
                    yl5 yl5Var = (yl5) view;
                    yl5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        yl5Var.setText(ki6.M0(2131745483, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        yl5Var.setText(ki6.M0(2131742631, null));
                        return;
                    } else {
                        return;
                    }
                }
                qvb qvbVar = (qvb) view;
                if (i == passcodeActivity.H) {
                    qvbVar.setText(ki6.M0(2131747297, null));
                    qvbVar.setBackground(null);
                    qvbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    qvbVar.setText(ki6.M0(2131753783, null));
                    id6 textView = qvbVar.getTextView();
                    if (ki6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    qvbVar.setText(ki6.M0(2131742630, null));
                    id6 textView2 = qvbVar.getTextView();
                    if (ki6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    qvbVar.setText(ki6.M0(2131745482, null));
                    id6 textView3 = qvbVar.getTextView();
                    if (ki6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            ywb ywbVar = (ywb) view;
            if (i == PasscodeActivity.b0(passcodeActivity)) {
                ywbVar.b(ki6.M0(2131752519, null), true);
                if (joa.r.isEmpty()) {
                    int i4 = gyb.y6;
                    ywbVar.setTag(Integer.valueOf(i4));
                    izb.X(ywbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = gyb.A6;
                ywbVar.setTag(Integer.valueOf(i5));
                izb.X(ywbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.a0(passcodeActivity)) {
                int i6 = joa.x;
                if (i6 == 0) {
                    a0 = ki6.a0("AutoLockDisabled", null, 2131753785, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = ki6.a0("AutoLockInTime", null, 2131753784, ki6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = ki6.a0("AutoLockInTime", null, 2131753784, ki6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = ki6.a0("AutoLockInTime", null, 2131753784, ki6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                ywbVar.c(ki6.M0(2131753786, null), a0, false, true);
                int i7 = gyb.A6;
                ywbVar.setTag(Integer.valueOf(i7));
                izb.X(ywbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.c0(passcodeActivity)) {
                ywbVar.b(ki6.M0(2131751392, null), false);
                int i8 = gyb.k7;
                ywbVar.setTag(Integer.valueOf(i8));
                izb.X(ywbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        evb evbVar = (evb) view;
        if (i == PasscodeActivity.d0(passcodeActivity)) {
            evbVar.f(ki6.M0(2131743431, null), joa.C, false);
        } else if (i == passcodeActivity.O) {
            evbVar.f(ki6.M0(2131745481, null), joa.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = ki6.M0(2131742719, null);
            if (!c.D(PasscodeActivity.k0(passcodeActivity)).e() || !c.D(PasscodeActivity.l0(passcodeActivity)).U()) {
                z = false;
            }
            evbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            evbVar.f(ki6.M0(2131742718, null), c.D(PasscodeActivity.m0(passcodeActivity)).V(), false);
        }
    }

    private final void I(hh9 hh9Var, int i) {
        uh8 uh8Var = (uh8) this.e;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                eh8 eh8Var = (eh8) view;
                eh8Var.setTag(Integer.valueOf(i));
                if (i == uh8Var.E) {
                    eh8Var.a(uh8Var.O, ki6.M0(2131743670, null));
                    return;
                } else if (i == uh8Var.F) {
                    eh8Var.a(uh8Var.P, ki6.M0(2131743671, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        fh8 fh8Var = (fh8) view;
        fh8Var.setTag(Integer.valueOf(i));
        if (i == uh8Var.b) {
            fh8Var.a(ki6.M0(2131751085, null), 0, uh8Var.H);
        } else if (i == uh8Var.r) {
            fh8Var.a(ki6.M0(2131749023, null), -100, uh8Var.Q);
        } else if (i == uh8Var.d) {
            fh8Var.a(ki6.M0(2131751728, null), -100, uh8Var.J);
        } else if (i == uh8Var.c) {
            fh8Var.a(ki6.M0(2131750816, null), -100, uh8Var.I);
        } else if (i == uh8Var.f) {
            fh8Var.a(ki6.M0(2131742406, null), -100, uh8Var.K);
        } else if (i == uh8Var.e) {
            fh8Var.a(ki6.M0(2131745587, null), -100, uh8Var.L);
        } else if (i == uh8Var.w) {
            fh8Var.a(ki6.M0(2131743079, null), 0, uh8Var.S);
        } else if (i == uh8Var.s) {
            fh8Var.a(ki6.M0(2131745099, null), -100, uh8Var.R);
        } else if (i == uh8Var.x) {
            fh8Var.a(ki6.M0(2131749262, null), 0, uh8Var.T);
        } else if (i == uh8Var.y) {
            fh8Var.a(ki6.M0(2131745001, null), 0, uh8Var.V);
        } else if (i == uh8Var.h) {
            fh8Var.a(ki6.M0(2131750805, null), 0, uh8Var.M);
        } else if (i == uh8Var.n) {
            fh8Var.a(ki6.M0(2131744927, null), 0, uh8Var.N);
        }
    }

    private final void J(hh9 hh9Var, int i) {
        boolean Q0;
        boolean z;
        ci8 ci8Var = (ci8) this.e;
        lu6 lu6Var = ci8Var.K;
        ArrayList arrayList = ci8Var.n;
        ArrayList arrayList2 = ci8Var.c;
        HashMap hashMap = ci8Var.b;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        avb avbVar = (avb) view;
                        if (i < arrayList.size()) {
                            avbVar.o(2131232337, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            avbVar.o(2131232104, ki6.M0(2131752026, null), false);
                            return;
                        }
                    }
                    return;
                }
                wu6 wu6Var = (wu6) lu6Var.e.get(i);
                loa loaVar = (loa) view;
                loaVar.setPhotoEntry(wu6Var);
                loaVar.b(hashMap.containsKey(Integer.valueOf(wu6Var.C)), false);
                loaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = ci8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        wg8 wg8Var = (wg8) view;
        wg8Var.setItemSize(ci8Var.S);
        mf0 imageView = wg8Var.getImageView();
        wg8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (lu6Var != null) {
            wu6 wu6Var2 = (wu6) lu6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            wg8Var.g(wu6Var2, z, true, false, false);
            int i5 = wu6Var2.C;
            if (ci8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            wg8Var.d(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(wu6Var2.I);
        } else {
            av6 av6Var = (av6) ci8Var.f.get(i);
            wg8Var.h(av6Var);
            wg8Var.getVideoInfoContainer().setVisibility(4);
            if (ci8Var.e) {
                i3 = arrayList2.indexOf(av6Var.B);
            }
            wg8Var.d(i3, hashMap.containsKey(av6Var.B), false);
            Q0 = PhotoViewer.Q0(av6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        wg8Var.getCheckBox().setVisibility((ci8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(hh9 hh9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        hi8 hi8Var = (hi8) hh9Var.a;
        int M = bm.M(85.0f);
        if (i != 0) {
            i2 = bm.M(6.0f);
        } else {
            i2 = 0;
        }
        hi8Var.f = M;
        yi2 yi2Var = hi8Var.c;
        mf0 mf0Var = hi8Var.a;
        gi8 gi8Var = hi8Var.e;
        hi8Var.h = i2;
        ((FrameLayout.LayoutParams) hi8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) mf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) gi8Var.getLayoutParams()).rightMargin = i2;
        mf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof wu6) {
            wu6 wu6Var = (wu6) obj;
            int i3 = wu6Var.C;
            hi8Var.setTag(wu6Var);
            gi8Var.setVisibility(4);
            String str = wu6Var.c;
            if (str != null) {
                mf0Var.p(str, null, context.getResources().getDrawable(2131232476));
            } else if (wu6Var.I != null) {
                mf0Var.s(wu6Var.J, wu6Var.K, true);
                if (wu6Var.b && !wu6Var.d()) {
                    gi8Var.setVisibility(0);
                    hi8Var.d.setText(bm.h0(wu6Var.E, false, false));
                    mf0Var.p("vthumb://" + i3 + ":" + wu6Var.I, null, context.getResources().getDrawable(2131232476));
                } else {
                    StringBuilder l = ss9.l(i3, "thumb://", ":");
                    l.append(wu6Var.I);
                    mf0Var.p(l.toString(), null, context.getResources().getDrawable(2131232476));
                }
            } else {
                mf0Var.setImageResource(2131232476);
            }
            yi2Var.a.f(-1, true, false);
            yi2Var.setVisibility(0);
        } else if (obj instanceof av6) {
            av6 av6Var = (av6) obj;
            hi8Var.setTag(av6Var);
            hi8Var.setImage(av6Var);
            gi8Var.setVisibility(4);
            yi2Var.a.f(-1, true, false);
            yi2Var.setVisibility(0);
        }
    }

    private final void L(hh9 hh9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                ywb ywbVar = (ywb) view;
                izb.X(ywbVar.getTextView(), gyb.A6, null);
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M0 = ki6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    ywbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    izb.X(ywbVar.getTextView(), gyb.j7, null);
                    ywbVar.b(ki6.M0(2131751539, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                yl5 yl5Var = (yl5) view;
                if (i == proxyListActivity.h) {
                    yl5Var.setText(ki6.M0(2131746247, null));
                    return;
                }
                return;
            case 3:
                evb evbVar = (evb) view;
                if (i == ProxyListActivity.b0(proxyListActivity)) {
                    String M02 = ki6.M0(2131743341, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    evbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    evbVar.f(ki6.M0(2131743343, null), joa.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                qvb qvbVar = (qvb) view;
                if (i == proxyListActivity.y) {
                    qvbVar.setText(ki6.M0(2131746245, null));
                    return;
                }
                return;
            case 5:
                p69 p69Var = (p69) view;
                ioa ioaVar = (ioa) arrayList2.get(i - proxyListActivity.n);
                p69Var.setProxy(ioaVar);
                if (joa.x1 == ioaVar) {
                    z = true;
                } else {
                    z = false;
                }
                p69Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                p69Var.h = contains;
                p69Var.f.a(contains, false);
                p69Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    swa swaVar = (swa) view;
                    ArrayList arrayList3 = new ArrayList(q69.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = ki6.a0(null, null, 2131746244, arrayList3.get(i3));
                    }
                    swaVar.setCallback(new ld8((byte) 14));
                    swaVar.b(joa.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(hh9 hh9Var, int i) {
        String str;
        gpb gpbVar = (gpb) hh9Var.a;
        hpb hpbVar = (hpb) this.d;
        ArrayList arrayList = hpbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((oy6) arrayList.get(i)).a;
        }
        int direction = hpbVar.getDirection();
        int i2 = gpb.h;
        gpbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = gpbVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    gpbVar.setImageDrawable(qm.m(ilc.t0, parseLong, null, gpbVar.f.d()));
                }
            } catch (Exception unused) {
                gpbVar.setImageDrawable(null);
            }
        } else {
            gpbVar.setImageDrawable(ry3.f(str));
        }
        if (gpbVar.d != direction) {
            gpbVar.d = direction;
            gpbVar.requestLayout();
        }
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = hh9Var.b();
                v82 v82Var = (v82) obj;
                if (b2 != v82Var.G0 && b2 != v82Var.S0 && b2 != v82Var.N0 && b2 != v82Var.R0 && b2 != v82Var.O0 && b2 != v82Var.T0 && b2 != v82Var.P0 && b2 != v82Var.Q0 && b2 != v82Var.U0 && b2 != v82Var.V0 && b2 != v82Var.Z0.b && b2 != v82Var.Y0.b && b2 != v82Var.X0) {
                    return false;
                }
                return true;
            case 1:
                int b3 = hh9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.f0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.d0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = hh9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.g0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.b0(dataSettingsActivity) && b4 != DataSettingsActivity.a0(dataSettingsActivity) && b4 != dataSettingsActivity.F && b4 != dataSettingsActivity.E && b4 != dataSettingsActivity.G && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.L && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.e0(dataSettingsActivity) && b4 != DataSettingsActivity.f0(dataSettingsActivity) && b4 != DataSettingsActivity.d0(dataSettingsActivity) && b4 != DataSettingsActivity.c0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (ft8.G(3)[hh9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = hh9Var.b();
                ro6 ro6Var = (ro6) obj;
                if (b5 != ro6Var.c && b5 != ro6Var.d && b5 != ro6Var.e && b5 != ro6Var.f && b5 != ro6Var.h && b5 != ro6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = hh9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.E || b6 == notificationsSettingsActivity.F || b6 == notificationsSettingsActivity.L || b6 == notificationsSettingsActivity.N || b6 == notificationsSettingsActivity.T || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.M || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.G || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.U || b6 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 8:
                int b7 = hh9Var.b();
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
                ci8 ci8Var = (ci8) obj;
                if (ci8Var.K == null) {
                    if (TextUtils.isEmpty(ci8Var.w)) {
                        if (hh9Var.f != 3) {
                            return false;
                        }
                    } else if (hh9Var.b() >= ci8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = hh9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.b0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.a0(proxyListActivity) && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (hh9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (hh9Var.f == 1) {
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
            ProxyListActivity.d0(proxyListActivity).Y(size, M);
            if (!M) {
                ProxyListActivity.e0(proxyListActivity).f0();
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
            ioa ioaVar = (ioa) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(ioaVar)) {
                arrayList.remove(ioaVar);
            } else {
                arrayList.add(ioaVar);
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
                return ((gk4) obj).h.size();
            case 4:
                int size = ((bl4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 5:
                return ((jp4) obj).F.size();
            case 6:
                return ((ro6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                pg8 pg8Var = (pg8) obj;
                ArrayList arrayList = pg8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / pg8Var.n);
            case 10:
                return ((uh8) obj).G;
            case 11:
                ci8 ci8Var = (ci8) obj;
                ArrayList arrayList2 = ci8Var.n;
                ArrayList arrayList3 = ci8Var.f;
                lu6 lu6Var = ci8Var.K;
                if (lu6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(ci8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!ci8Var.s ? 1 : 0);
                }
                return lu6Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                am8 am8Var = photoViewer.d;
                if (am8Var == null || am8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return ek6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((hpb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((gtc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((gk4) obj).m0.get(i);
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
                    return ((ioa) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((hpb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((oy6) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((dtc) ((gtc) obj).h.get(i)).a;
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
                return ft8.F(((bp4) ((jp4) obj).F.get(i)).b);
            case 6:
                ro6 ro6Var = (ro6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == ro6Var.c || i == ro6Var.d || i == ro6Var.e || i == ro6Var.f || i == ro6Var.h) {
                    return 1;
                }
                if (i == ro6Var.n) {
                    return 2;
                }
                if (i == ro6Var.r) {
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
                uh8 uh8Var = (uh8) obj;
                if (i == uh8Var.E || i == uh8Var.F) {
                    return 1;
                }
                return 0;
            case 11:
                ci8 ci8Var = (ci8) obj;
                ArrayList arrayList = ci8Var.f;
                if (ci8Var.Z) {
                    return 2;
                }
                if (ci8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i != ci8Var.n.size()) {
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
    public final void t(defpackage.hh9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.t(hh9, int):void");
    }

    @Override
    public final void u(hh9 hh9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = hh9Var.f;
                View view = hh9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    p69 p69Var = (p69) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != p69Var.h) {
                        p69Var.h = contains;
                        p69Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        p69Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (hh9Var.f == 3 && list.contains(0)) {
                    evb evbVar = (evb) view;
                    if (i == ProxyListActivity.b0(proxyListActivity)) {
                        evbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        evbVar.setChecked(joa.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(hh9Var, i);
                    return;
                }
            default:
                super.u(hh9Var, i, list);
                return;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        s82 yl5Var;
        swa swaVar;
        View cmaVar;
        FrameLayout frameLayout;
        lvb lvbVar;
        View yl5Var2;
        cyb cybVar;
        cyb cybVar2;
        cyb cybVar3;
        cyb cybVar4;
        cyb cybVar5;
        View evbVar;
        eh8 eh8Var;
        avb avbVar;
        View cmaVar2;
        FrameLayout frameLayout2;
        View ph6Var;
        byte b = this.c;
        int i2 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                v82 v82Var = (v82) obj;
                boolean z = v82Var.J;
                cyb cybVar6 = v82Var.c;
                switch (i) {
                    case 0:
                        yl5Var = new yl5((Context) obj2, gyb.F6, 21, 15, false, v82Var.c);
                        break;
                    case 1:
                        View cmaVar3 = new cma(context, (ss9) null);
                        new lp2(new ColorDrawable(gyb.u0(gyb.U6, cybVar6)), gyb.W0(context, 2131231235, gyb.V6)).x = true;
                        yl5Var = cmaVar3;
                        break;
                    case 2:
                        yl5Var = new qvb(context, cybVar6);
                        break;
                    case 3:
                        yl5Var = new avb(context, cybVar6);
                        break;
                    case 4:
                    case 11:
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
                                            ((v82) t82Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((v82) t82Var.e).t0(-3);
                                            return;
                                        default:
                                            ((v82) t82Var.e).m0(view, (wq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        p82Var.e();
                        p82Var.setIconsColor(gyb.i7);
                        p82Var.c(new q82(this, p82Var, i));
                        yl5Var = p82Var;
                        break;
                    case 5:
                    default:
                        s82 s82Var = new s82(this, (Context) obj2, v82Var.U ? 1 : 0, new View.OnClickListener(this) {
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
                                        ((v82) t82Var.e).t0(-2);
                                        return;
                                    case 1:
                                        ((v82) t82Var.e).t0(-3);
                                        return;
                                    default:
                                        ((v82) t82Var.e).m0(view, (wq8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, v82Var.c);
                        if (!z) {
                            s82Var.setTextRight(140);
                            s82Var.b().setOnClickListener(new fd1(this, s82Var, (byte) 12));
                        }
                        int i3 = gyb.i7;
                        s82Var.setIconsColor(i3);
                        yi2 yi2Var = s82Var.r;
                        if (yi2Var != null) {
                            yi2Var.getCheckBoxBase().i(bm.M(6.0f));
                            CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
                            float f = s82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        s82Var.getCheckBox().b(-1, i3, gyb.e7);
                        s82Var.c(new b00(this, s82Var, (byte) 2));
                        s82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = s82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, s82Var, (byte) 2));
                        textView.setOnKeyListener(new y6(s82Var, (byte) 2));
                        yl5Var = s82Var;
                        break;
                    case 6:
                        yl5Var = new evb(context, cybVar6);
                        break;
                    case 7:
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
                                            ((v82) t82Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((v82) t82Var.e).t0(-3);
                                            return;
                                        default:
                                            ((v82) t82Var.e).m0(view, (wq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        r82Var.setIconsColor(gyb.i7);
                        r82Var.c(new b00(this, r82Var, (byte) 1));
                        yl5Var = r82Var;
                        break;
                    case 8:
                        View n82Var = new n82(context, (byte) 0);
                        n82Var.setTag(-33024);
                        yl5Var = n82Var;
                        break;
                    case 9:
                        View wbVar = new wb((byte) 6, context, this);
                        wbVar.setTag(-33024);
                        yl5Var = wbVar;
                        break;
                    case 10:
                        uq8 uq8Var = new uq8(context, cybVar6);
                        uq8Var.getCheckBox().setIcon(2131232539);
                        yl5Var = uq8Var;
                        break;
                }
                return g37.h(yl5Var, yl5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    swaVar = new qvb(context2);
                                } else {
                                    swaVar = new fx7(context2);
                                }
                            } else {
                                swa swaVar2 = new swa(context2, null);
                                swaVar2.setCallback(new ow2(this, (byte) 13));
                                swaVar = swaVar2;
                            }
                        } else {
                            swaVar = new yl5(context2);
                        }
                    } else {
                        swaVar = new cma(context2, (ss9) null);
                    }
                } else {
                    evb evbVar2 = new evb(context2);
                    evbVar2.d(gyb.a6, gyb.I6, gyb.J6, gyb.K6, gyb.L6);
                    evbVar2.setTypeface(bm.o());
                    evbVar2.setHeight(56);
                    swaVar = evbVar2;
                }
                return g37.h(swaVar, swaVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        cmaVar = new avb(context3);
                                    } else {
                                        cmaVar = new fx7(context3);
                                    }
                                } else {
                                    cmaVar = new qvb(context3);
                                }
                            } else {
                                cmaVar = new evb(context3);
                            }
                        } else {
                            cmaVar = new yl5(context3, 22);
                        }
                    } else {
                        cmaVar = new ywb(context3);
                    }
                } else {
                    cmaVar = new cma(context3, (ss9) null);
                }
                return g37.h(cmaVar, cmaVar, -1, -2);
            case 3:
                return new hh9(new ek4((gk4) obj, (Context) obj2));
            case 4:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new tg9(-1, -2));
                return new hh9(py0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = ft8.F(ft8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new md(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(bm.M(16.0f));
                        v7a v7aVar = new v7a(launchActivity);
                        frameLayout3.a = v7aVar;
                        v7aVar.setReportChanges(true);
                        v7aVar.setDelegate(new yl4((Object) frameLayout3, (byte) 1));
                        v7aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(v7aVar, l3f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new yl5(launchActivity);
                }
                frameLayout.setLayoutParams(new tg9(-1, -2));
                return new hh9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                lvbVar = new qvb(context4);
                            } else {
                                View ywbVar = new ywb(context4);
                                izb.h(gyb.X5, null, ywbVar);
                                lvbVar = ywbVar;
                            }
                        } else {
                            lvbVar = new cma(context4, (ss9) null);
                        }
                    } else {
                        lvb lvbVar2 = new lvb(context4);
                        lvbVar2.setMultilineDetail(true);
                        izb.h(gyb.X5, null, lvbVar2);
                        lvbVar = lvbVar2;
                    }
                } else {
                    View yl5Var3 = new yl5(context4);
                    izb.h(gyb.X5, null, yl5Var3);
                    lvbVar = yl5Var3;
                }
                return g37.h(lvbVar, lvbVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    cybVar = ((e) notificationsSettingsActivity).resourceProvider;
                    yl5Var2 = new yl5(context5, cybVar);
                } else if (i == 1) {
                    cybVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    yl5Var2 = new evb(context5, cybVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        cybVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        yl5Var2 = new fx7((Context) obj2, 21, 64, true, cybVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            cybVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            yl5Var2 = new qvb(context5, cybVar5);
                        } else {
                            cybVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            yl5Var2 = new ywb(0, cybVar4, context5);
                        }
                    } else {
                        yl5Var2 = new cma(context5, (ss9) null);
                    }
                } else {
                    yl5Var2 = new lvb(context5);
                }
                return new hh9(yl5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                evbVar = new qvb(context6);
                            } else {
                                evbVar = new j78(context6);
                                evbVar.setTag(-33024);
                            }
                        } else {
                            evbVar = new yl5(context6);
                        }
                    } else {
                        evbVar = new ywb(context6);
                    }
                } else {
                    evbVar = new evb(context6);
                }
                return new hh9(evbVar);
            case 9:
                Context context7 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context7);
                frameLayout4.e = new Paint();
                frameLayout4.b = new lu6[4];
                frameLayout4.a = new di8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    frameLayout4.a[i4] = new di8((fi8) frameLayout4, context7);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new gc7(frameLayout4, (byte) 18));
                }
                frameLayout4.setDelegate(new a88(this, (byte) 3));
                return new hh9(frameLayout4);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    cyb cybVar7 = ((uh8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context8);
                    frameLayout5.e = new jd7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, l3f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    frameLayout5.b = textView3;
                    izb.X(textView3, gyb.ig, cybVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, l3f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context8);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = bm.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, l3f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new a88(this, (byte) 4));
                    eh8Var = frameLayout5;
                } else {
                    eh8 eh8Var2 = new eh8(context8);
                    eh8Var2.setOnClickListener(new gc7(this, (byte) 16));
                    eh8Var = eh8Var2;
                }
                return new hh9(eh8Var);
            case 11:
                ci8 ci8Var = (ci8) obj;
                boolean z2 = ci8Var.s0;
                Context context9 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                hs3 hs3Var = new hs3(context9, null);
                                hs3Var.setForceDarkTheme(z2);
                                avbVar = hs3Var;
                            } else {
                                avb avbVar2 = new avb(23, context9, true);
                                avbVar2.setLayoutParams(new tg9(-1, -2));
                                avbVar = avbVar2;
                                if (z2) {
                                    izb.W(avbVar2.a, ci8Var.w0, null);
                                    izb.s(avbVar2.e, gyb.ah, null, PorterDuff.Mode.MULTIPLY);
                                    avbVar = avbVar2;
                                }
                            }
                        } else {
                            avbVar = new loa(1, null, context9);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context9);
                        frameLayout6.setLayoutParams(new tg9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, l3f.c(-1.0f, -1));
                        avbVar = frameLayout6;
                    }
                } else {
                    wg8 wg8Var = new wg8(context9, null);
                    wg8Var.setDelegate(new zh8(this));
                    FrameLayout checkFrame = wg8Var.getCheckFrame();
                    if (ci8Var.U == 0) {
                        i2 = 0;
                    }
                    checkFrame.setVisibility(i2);
                    avbVar = wg8Var;
                }
                return new hh9(avbVar);
            case 12:
                Context context10 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context10);
                frameLayout7.setWillNotDraw(false);
                mf0 mf0Var = new mf0(context10);
                frameLayout7.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(4.0f));
                frameLayout7.addView(mf0Var, l3f.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context10);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, l3f.e(42, 42, 53));
                gi8 gi8Var = new gi8(context10);
                frameLayout7.e = gi8Var;
                gi8Var.setWillNotDraw(false);
                gi8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                frameLayout7.addView(gi8Var, l3f.e(-1, 16, 83));
                gi8Var.addView(jo4.k(context10, 2131231469), l3f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                gi8Var.addView(textView4, l3f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yi2 yi2Var2 = new yi2(24, null, context10);
                frameLayout7.c = yi2Var2;
                yi2Var2.setDrawBackgroundAsArc(11);
                yi2Var2.b(gyb.Q9, gyb.R9, gyb.P9);
                frameLayout7.addView(yi2Var2, l3f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yi2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new gc7(this, (byte) 20));
                return new hh9(frameLayout7);
            case 13:
                Context context11 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        cmaVar2 = new p69((ProxyListActivity) obj, context11);
                                        izb.h(gyb.X5, null, cmaVar2);
                                    } else {
                                        cmaVar2 = new swa(context11, null);
                                        izb.h(gyb.X5, null, cmaVar2);
                                    }
                                } else {
                                    cmaVar2 = new qvb(context11);
                                }
                            } else {
                                cmaVar2 = new evb(context11);
                                izb.h(gyb.X5, null, cmaVar2);
                            }
                        } else {
                            cmaVar2 = new yl5(context11);
                            izb.h(gyb.X5, null, cmaVar2);
                        }
                    } else {
                        cmaVar2 = new ywb(context11);
                        izb.h(gyb.X5, null, cmaVar2);
                    }
                } else {
                    cmaVar2 = new cma(context11, (ss9) null);
                }
                return g37.h(cmaVar2, cmaVar2, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                qta qtaVar = (qta) obj;
                if (i != 0) {
                    FrameLayout m09Var = new m09(context12, (byte) 8);
                    m09Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    qtaVar.k1 = textView5;
                    izb.X(textView5, gyb.D5, qtaVar.H0);
                    qtaVar.k1.setTextSize(1, 14.0f);
                    qtaVar.k1.setGravity(17);
                    qtaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    m09Var.addView(qtaVar.k1, l3f.c(40.0f, -1));
                    frameLayout2 = m09Var;
                } else {
                    frameLayout2 = new nta(54, qtaVar.H0, context12, false);
                }
                return new hh9(frameLayout2);
            case 15:
                return new hh9(new gpb((hpb) obj, ((hpb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                if (i == 0) {
                    ph6Var = new ki3(context13, false);
                } else {
                    ph6Var = new ph6(context13);
                }
                ph6Var.setLayoutParams(new tg9(-1, -2));
                return new hh9(ph6Var);
            default:
                return new hh9(new etc((gtc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(hh9 hh9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                v82 v82Var = (v82) obj;
                fq8 fq8Var = v82Var.z1;
                boolean z = v82Var.J;
                int i3 = hh9Var.f;
                View view = hh9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    wq8 wq8Var = (wq8) view;
                    wq8Var.setTag(1);
                    CharSequence charSequence2 = v82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743609;
                    } else {
                        i2 = 2131746090;
                    }
                    wq8Var.o(charSequence, ki6.M0(i2, null), true);
                    wq8Var.setTag(null);
                    v82Var.x0(hh9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    wq8 wq8Var2 = (wq8) view;
                    wq8Var2.setTag(1);
                    CharSequence charSequence3 = v82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    wq8Var2.o(charSequence, ki6.M0(2131746091, null), false);
                    wq8Var2.setTag(null);
                    wq8Var2.e.a(fq8Var.b(-2), false);
                    v82Var.x0(hh9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = hh9Var.b();
                    wq8 wq8Var3 = (wq8) view;
                    wq8Var3.setTag(1);
                    wq8Var3.a.a(v82Var.n0, false);
                    int i4 = b2 - v82Var.F0;
                    CharSequence charSequence4 = v82Var.W[i4];
                    if (z) {
                        i = 2131743611;
                    } else {
                        i = 2131747416;
                    }
                    wq8Var3.o(charSequence4, ki6.M0(i, null), true);
                    wq8Var3.setTag(null);
                    if (v82Var.w0 == b2) {
                        EditTextBoldCursor textView = wq8Var3.getTextView();
                        textView.requestFocus();
                        v82Var.d.w(textView);
                        v82Var.w0 = -1;
                    }
                    if (!z) {
                        wq8Var3.e.a(fq8Var.b(i4), false);
                    }
                    v82Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    wq8 wq8Var4 = (wq8) view;
                    wq8Var4.setTag(1);
                    CharSequence charSequence5 = v82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    wq8Var4.o(charSequence, ki6.M0(2131754467, null), false);
                    wq8Var4.setTag(null);
                    if (!z) {
                        wq8Var4.e.a(fq8Var.b(-3), false);
                    }
                    v82Var.x0(hh9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (hh9Var.f == 3) {
                    evb evbVar = (evb) hh9Var.a;
                    int b3 = hh9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        evbVar.setChecked(joa.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        evbVar.setChecked(joa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        evbVar.setChecked(joa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        evbVar.setChecked(joa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = joa.a;
                        evbVar.setChecked(bf6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = joa.a;
                        evbVar.setChecked(bf6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (hh9Var.f == 3) {
                    evb evbVar2 = (evb) hh9Var.a;
                    int b4 = hh9Var.b();
                    if (b4 == ProxyListActivity.b0(proxyListActivity)) {
                        evbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        evbVar2.setChecked(joa.W0);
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
    public final void z(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                v82 v82Var = (v82) this.e;
                int i = hh9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((wq8) hh9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (v82Var.U) {
                            m82 m82Var = v82Var.O;
                            if (m82Var != null) {
                                m82Var.f();
                            }
                            v82Var.o0(true);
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

    public t82(jp4 jp4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = jp4Var;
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
