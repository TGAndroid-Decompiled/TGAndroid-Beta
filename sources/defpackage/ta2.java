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
public final class ta2 extends to9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public ta2(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        xl3 xl3Var = new xl3();
        xl3Var.a = xo6.M0(2131743617, null);
        xl3Var.b = xo6.M0(2131743609, null);
        xl3Var.c = (byte) 0;
        xl3Var.d = (byte) 0;
        xl3Var.e = true;
        xl3Var.f = false;
        xl3Var.g = (byte) 0;
        xl3Var.h = currentTimeMillis;
        xl3Var.i = false;
        xl3Var.j = false;
        xl3Var.k = 2;
        arrayList.add(xl3Var);
        xl3 xl3Var2 = new xl3();
        xl3Var2.a = xo6.M0(2131743616, null);
        xl3Var2.b = xo6.M0(2131743608, null);
        xl3Var2.c = (byte) 1;
        xl3Var2.d = (byte) 2;
        xl3Var2.e = false;
        xl3Var2.f = false;
        xl3Var2.g = (byte) 0;
        xl3Var2.h = currentTimeMillis - 3600;
        xl3Var2.i = false;
        xl3Var2.j = false;
        xl3Var2.k = -1;
        arrayList.add(xl3Var2);
        xl3 xl3Var3 = new xl3();
        xl3Var3.a = xo6.M0(2131743615, null);
        xl3Var3.b = xo6.M0(2131743607, null);
        xl3Var3.c = (byte) 2;
        xl3Var3.d = (byte) 3;
        xl3Var3.e = false;
        xl3Var3.f = true;
        xl3Var3.g = (byte) 0;
        xl3Var3.h = currentTimeMillis - 7200;
        xl3Var3.i = false;
        xl3Var3.j = true;
        xl3Var3.k = -1;
        arrayList.add(xl3Var3);
        xl3 xl3Var4 = new xl3();
        xl3Var4.a = xo6.M0(2131743614, null);
        xl3Var4.b = xo6.M0(2131743606, null);
        xl3Var4.c = (byte) 3;
        xl3Var4.d = (byte) 0;
        xl3Var4.e = false;
        xl3Var4.f = false;
        xl3Var4.g = (byte) 2;
        xl3Var4.h = currentTimeMillis - 10800;
        xl3Var4.i = false;
        xl3Var4.j = false;
        xl3Var4.k = -1;
        arrayList.add(xl3Var4);
        xl3 xl3Var5 = new xl3();
        xl3Var5.a = xo6.M0(2131743613, null);
        xl3Var5.b = xo6.M0(2131743605, null);
        xl3Var5.c = (byte) 4;
        xl3Var5.d = (byte) 0;
        xl3Var5.e = false;
        xl3Var5.f = false;
        xl3Var5.g = (byte) 1;
        xl3Var5.h = currentTimeMillis - 14400;
        xl3Var5.i = false;
        xl3Var5.j = false;
        xl3Var5.k = 2;
        arrayList.add(xl3Var5);
        xl3 xl3Var6 = new xl3();
        xl3Var6.a = xo6.M0(2131743612, null);
        xl3Var6.b = xo6.M0(2131743604, null);
        xl3Var6.c = (byte) 5;
        xl3Var6.d = (byte) 0;
        xl3Var6.e = false;
        xl3Var6.f = false;
        xl3Var6.g = (byte) 0;
        xl3Var6.h = currentTimeMillis - 18000;
        xl3Var6.i = false;
        xl3Var6.j = false;
        xl3Var6.k = -1;
        arrayList.add(xl3Var6);
        xl3 xl3Var7 = new xl3();
        xl3Var7.a = xo6.M0(2131743611, null);
        xl3Var7.b = xo6.M0(2131743603, null);
        xl3Var7.c = (byte) 6;
        xl3Var7.d = (byte) 0;
        xl3Var7.e = false;
        xl3Var7.f = false;
        xl3Var7.g = (byte) 0;
        xl3Var7.h = currentTimeMillis - 21600;
        xl3Var7.i = true;
        xl3Var7.j = false;
        xl3Var7.k = -1;
        arrayList.add(xl3Var7);
        xl3 xl3Var8 = new xl3();
        xl3Var8.a = xo6.M0(2131743610, null);
        xl3Var8.b = xo6.M0(2131743602, null);
        xl3Var8.c = (byte) 0;
        xl3Var8.d = (byte) 0;
        xl3Var8.e = false;
        xl3Var8.f = false;
        xl3Var8.g = (byte) 0;
        xl3Var8.h = currentTimeMillis - 25200;
        xl3Var8.i = true;
        xl3Var8.j = false;
        xl3Var8.k = -1;
        arrayList.add(xl3Var8);
    }

    private final void G(defpackage.vp9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta2.G(vp9, int):void");
    }

    private final void H(vp9 vp9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            mf8 mf8Var = (mf8) view;
                            mf8Var.a.f(2131624337, 100, 100, null);
                            mf8Var.a.d();
                            return;
                        }
                        return;
                    }
                    xr5 xr5Var = (xr5) view;
                    xr5Var.setHeight(46);
                    if (i == passcodeActivity.Q) {
                        xr5Var.setText(xo6.M0(2131745402, null));
                        return;
                    } else if (i == passcodeActivity.M) {
                        xr5Var.setText(xo6.M0(2131742518, null));
                        return;
                    } else {
                        return;
                    }
                }
                s5c s5cVar = (s5c) view;
                if (i == passcodeActivity.K) {
                    s5cVar.setText(xo6.M0(2131747217, null));
                    s5cVar.setBackground(null);
                    s5cVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.L) {
                    s5cVar.setText(xo6.M0(2131753751, null));
                    vj6 textView = s5cVar.getTextView();
                    if (xo6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    s5cVar.setText(xo6.M0(2131742517, null));
                    vj6 textView2 = s5cVar.getTextView();
                    if (xo6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.S) {
                    s5cVar.setText(xo6.M0(2131745401, null));
                    vj6 textView3 = s5cVar.getTextView();
                    if (xo6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            b7c b7cVar = (b7c) view;
            if (i == PasscodeActivity.h0(passcodeActivity)) {
                b7cVar.b(xo6.M0(2131752487, null), true);
                if (yxa.q.isEmpty()) {
                    int i4 = l8c.y6;
                    b7cVar.setTag(Integer.valueOf(i4));
                    n9c.X(b7cVar.getTextView(), i4, null);
                    return;
                }
                int i5 = l8c.A6;
                b7cVar.setTag(Integer.valueOf(i5));
                n9c.X(b7cVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.g0(passcodeActivity)) {
                int i6 = yxa.w;
                if (i6 == 0) {
                    a0 = xo6.a0("AutoLockDisabled", null, 2131753753, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = xo6.a0("AutoLockInTime", null, 2131753752, xo6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = xo6.a0("AutoLockInTime", null, 2131753752, xo6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                b7cVar.c(xo6.M0(2131753754, null), a0, false, true);
                int i7 = l8c.A6;
                b7cVar.setTag(Integer.valueOf(i7));
                n9c.X(b7cVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.i0(passcodeActivity)) {
                b7cVar.b(xo6.M0(2131751356, null), false);
                int i8 = l8c.k7;
                b7cVar.setTag(Integer.valueOf(i8));
                n9c.X(b7cVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        g5c g5cVar = (g5c) view;
        if (i == PasscodeActivity.j0(passcodeActivity)) {
            g5cVar.f(xo6.M0(2131743319, null), yxa.B, false);
        } else if (i == passcodeActivity.R) {
            g5cVar.f(xo6.M0(2131745400, null), yxa.y, false);
        } else if (i == passcodeActivity.O) {
            String M0 = xo6.M0(2131742606, null);
            if (!c.F(PasscodeActivity.q0(passcodeActivity)).e() || !c.F(PasscodeActivity.r0(passcodeActivity)).X()) {
                z = false;
            }
            g5cVar.f(M0, z, false);
        } else if (i == passcodeActivity.N) {
            g5cVar.f(xo6.M0(2131742605, null), c.F(PasscodeActivity.s0(passcodeActivity)).Y(), false);
        }
    }

    private final void I(vp9 vp9Var, int i) {
        wp8 wp8Var = (wp8) this.e;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                gp8 gp8Var = (gp8) view;
                gp8Var.setTag(Integer.valueOf(i));
                if (i == wp8Var.H) {
                    gp8Var.a(wp8Var.R, xo6.M0(2131743558, null));
                    return;
                } else if (i == wp8Var.I) {
                    gp8Var.a(wp8Var.S, xo6.M0(2131743559, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        hp8 hp8Var = (hp8) view;
        hp8Var.setTag(Integer.valueOf(i));
        if (i == wp8Var.b) {
            hp8Var.a(xo6.M0(2131751049, null), 0, wp8Var.K);
        } else if (i == wp8Var.r) {
            hp8Var.a(xo6.M0(2131748941, null), -100, wp8Var.T);
        } else if (i == wp8Var.d) {
            hp8Var.a(xo6.M0(2131751692, null), -100, wp8Var.M);
        } else if (i == wp8Var.c) {
            hp8Var.a(xo6.M0(2131750780, null), -100, wp8Var.L);
        } else if (i == wp8Var.f) {
            hp8Var.a(xo6.M0(2131742292, null), -100, wp8Var.N);
        } else if (i == wp8Var.e) {
            hp8Var.a(xo6.M0(2131745506, null), -100, wp8Var.O);
        } else if (i == wp8Var.w) {
            hp8Var.a(xo6.M0(2131742967, null), 0, wp8Var.V);
        } else if (i == wp8Var.s) {
            hp8Var.a(xo6.M0(2131745018, null), -100, wp8Var.U);
        } else if (i == wp8Var.x) {
            hp8Var.a(xo6.M0(2131749180, null), 0, wp8Var.W);
        } else if (i == wp8Var.y) {
            hp8Var.a(xo6.M0(2131744920, null), 0, wp8Var.b0);
        } else if (i == wp8Var.h) {
            hp8Var.a(xo6.M0(2131750769, null), 0, wp8Var.P);
        } else if (i == wp8Var.n) {
            hp8Var.a(xo6.M0(2131744817, null), 0, wp8Var.Q);
        }
    }

    private final void J(vp9 vp9Var, int i) {
        boolean R0;
        boolean z;
        gq8 gq8Var = (gq8) this.e;
        q17 q17Var = gq8Var.N;
        ArrayList arrayList = gq8Var.n;
        ArrayList arrayList2 = gq8Var.c;
        HashMap hashMap = gq8Var.b;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        c5c c5cVar = (c5c) view;
                        if (i < arrayList.size()) {
                            c5cVar.o(2131232342, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            c5cVar.o(2131232109, xo6.M0(2131751990, null), false);
                            return;
                        }
                    }
                    return;
                }
                a27 a27Var = (a27) q17Var.e.get(i);
                aya ayaVar = (aya) view;
                ayaVar.setPhotoEntry(a27Var);
                ayaVar.b(hashMap.containsKey(Integer.valueOf(a27Var.C)), false);
                ayaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = gq8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        yo8 yo8Var = (yo8) view;
        yo8Var.setItemSize(gq8Var.V);
        yo8Var.setUnderColor(l8c.v0(null, gq8Var.y0, false));
        yg0 imageView = yo8Var.getImageView();
        yo8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (q17Var != null) {
            a27 a27Var2 = (a27) q17Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            yo8Var.h(a27Var2, z, true, false, false);
            int i5 = a27Var2.C;
            if (gq8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            yo8Var.e(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            R0 = PhotoViewer.R0(a27Var2.I);
        } else {
            e27 e27Var = (e27) gq8Var.f.get(i);
            yo8Var.i(e27Var);
            yo8Var.getVideoInfoContainer().setVisibility(4);
            if (gq8Var.e) {
                i3 = arrayList2.indexOf(e27Var.B);
            }
            yo8Var.e(i3, hashMap.containsKey(e27Var.B), false);
            R0 = PhotoViewer.R0(e27Var.g());
        }
        imageView.getImageReceiver().u0(!R0, true);
        yo8Var.getCheckBox().setVisibility((gq8Var.X != 0 || R0) ? 8 : 8);
    }

    private final void K(vp9 vp9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        lq8 lq8Var = (lq8) vp9Var.a;
        int M = cn.M(85.0f);
        if (i != 0) {
            i2 = cn.M(6.0f);
        } else {
            i2 = 0;
        }
        lq8Var.f = M;
        fl2 fl2Var = lq8Var.c;
        yg0 yg0Var = lq8Var.a;
        kq8 kq8Var = lq8Var.e;
        lq8Var.h = i2;
        ((FrameLayout.LayoutParams) lq8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) yg0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) kq8Var.getLayoutParams()).rightMargin = i2;
        yg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof a27) {
            a27 a27Var = (a27) obj;
            int i3 = a27Var.C;
            lq8Var.setTag(a27Var);
            kq8Var.setVisibility(4);
            String str = a27Var.c;
            if (str != null) {
                yg0Var.p(str, null, context.getResources().getDrawable(2131232481));
            } else if (a27Var.I != null) {
                yg0Var.s(a27Var.J, a27Var.K, true);
                if (a27Var.b && !a27Var.d()) {
                    kq8Var.setVisibility(0);
                    lq8Var.d.setText(cn.h0(a27Var.E, false, false));
                    yg0Var.p("vthumb://" + i3 + ":" + a27Var.I, null, context.getResources().getDrawable(2131232481));
                } else {
                    StringBuilder k = xyb.k(i3, "thumb://", ":");
                    k.append(a27Var.I);
                    yg0Var.p(k.toString(), null, context.getResources().getDrawable(2131232481));
                }
            } else {
                yg0Var.setImageResource(2131232481);
            }
            fl2Var.a.f(-1, true, false);
            fl2Var.setVisibility(0);
        } else if (obj instanceof e27) {
            e27 e27Var = (e27) obj;
            lq8Var.setTag(e27Var);
            lq8Var.setImage(e27Var);
            kq8Var.setVisibility(4);
            fl2Var.a.f(-1, true, false);
            fl2Var.setVisibility(0);
        }
    }

    private final void L(vp9 vp9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                b7c b7cVar = (b7c) view;
                n9c.X(b7cVar.getTextView(), l8c.A6, null);
                if (i == ProxyListActivity.g0(proxyListActivity)) {
                    String M0 = xo6.M0(2131754384, null);
                    if (proxyListActivity.H == -1) {
                        z2 = false;
                    }
                    b7cVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.H) {
                    n9c.X(b7cVar.getTextView(), l8c.j7, null);
                    b7cVar.b(xo6.M0(2131751503, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                xr5 xr5Var = (xr5) view;
                if (i == proxyListActivity.h) {
                    xr5Var.setText(xo6.M0(2131746166, null));
                    return;
                }
                return;
            case 3:
                g5c g5cVar = (g5c) view;
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    String M02 = xo6.M0(2131743229, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    g5cVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    g5cVar.f(xo6.M0(2131743231, null), yxa.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                s5c s5cVar = (s5c) view;
                if (i == proxyListActivity.y) {
                    s5cVar.setText(xo6.M0(2131746164, null));
                    return;
                }
                return;
            case 5:
                ze9 ze9Var = (ze9) view;
                xxa xxaVar = (xxa) arrayList2.get(i - proxyListActivity.n);
                ze9Var.setProxy(xxaVar);
                if (yxa.x1 == xxaVar) {
                    z = true;
                } else {
                    z = false;
                }
                ze9Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                ze9Var.h = contains;
                ze9Var.f.a(contains, false);
                ze9Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    l6b l6bVar = (l6b) view;
                    ArrayList arrayList3 = new ArrayList(af9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = xo6.a0(null, null, 2131746163, arrayList3.get(i3));
                    }
                    l6bVar.setCallback(new qf8((byte) 19));
                    l6bVar.b(yxa.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(vp9 vp9Var, int i) {
        String str;
        hzb hzbVar = (hzb) vp9Var.a;
        izb izbVar = (izb) this.d;
        ArrayList arrayList = izbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((t57) arrayList.get(i)).a;
        }
        int direction = izbVar.getDirection();
        int i2 = hzb.h;
        hzbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = hzbVar.b;
                if (!(drawable instanceof rn) || ((rn) drawable).h() != parseLong) {
                    hzbVar.setImageDrawable(rn.m(hwc.w0, parseLong, null, hzbVar.f.d()));
                }
            } catch (Exception unused) {
                hzbVar.setImageDrawable(null);
            }
        } else {
            hzbVar.setImageDrawable(u24.f(str));
        }
        if (hzbVar.d != direction) {
            hzbVar.d = direction;
            hzbVar.requestLayout();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = vp9Var.b();
                va2 va2Var = (va2) obj;
                if (b2 != va2Var.J0 && b2 != va2Var.V0 && b2 != va2Var.Q0 && b2 != va2Var.U0 && b2 != va2Var.R0 && b2 != va2Var.W0 && b2 != va2Var.S0 && b2 != va2Var.T0 && b2 != va2Var.X0 && b2 != va2Var.Y0 && b2 != va2Var.c1.b && b2 != va2Var.b1.b && b2 != va2Var.a1) {
                    return false;
                }
                return true;
            case 1:
                int b3 = vp9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.l0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.h0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = vp9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.m0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.h0(dataSettingsActivity) && b4 != DataSettingsActivity.g0(dataSettingsActivity) && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.k0(dataSettingsActivity) && b4 != DataSettingsActivity.l0(dataSettingsActivity) && b4 != DataSettingsActivity.j0(dataSettingsActivity) && b4 != DataSettingsActivity.i0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (j19.G(3)[vp9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = vp9Var.b();
                hv6 hv6Var = (hv6) obj;
                if (b5 != hv6Var.c && b5 != hv6Var.d && b5 != hv6Var.e && b5 != hv6Var.f && b5 != hv6Var.h && b5 != hv6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = vp9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.I || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.Q || b6 == notificationsSettingsActivity.W || b6 == notificationsSettingsActivity.R || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.V || b6 == notificationsSettingsActivity.J || b6 == notificationsSettingsActivity.K || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.X || b6 == notificationsSettingsActivity.N) {
                    return false;
                }
                return true;
            case 8:
                int b7 = vp9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b7 != PasscodeActivity.j0(passcodeActivity) && b7 != PasscodeActivity.g0(passcodeActivity) && b7 != passcodeActivity.R && b7 != PasscodeActivity.h0(passcodeActivity) && b7 != PasscodeActivity.i0(passcodeActivity) && b7 != passcodeActivity.N && b7 != passcodeActivity.O) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
                gq8 gq8Var = (gq8) obj;
                if (gq8Var.N == null) {
                    if (TextUtils.isEmpty(gq8Var.w)) {
                        if (vp9Var.f != 3) {
                            return false;
                        }
                    } else if (vp9Var.b() >= gq8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = vp9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.h0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.g0(proxyListActivity) && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (vp9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (vp9Var.f == 1) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    public final void E() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        boolean M = ProxyListActivity.i0(proxyListActivity).M();
        if (size > 0) {
            ProxyListActivity.j0(proxyListActivity).Y(size, M);
            if (!M) {
                ProxyListActivity.k0(proxyListActivity).f0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (M) {
            ProxyListActivity.l0(proxyListActivity).L();
            int i2 = proxyListActivity.n;
            n(i2, proxyListActivity.r - i2, 2);
        }
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.I.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i >= i2 && i < proxyListActivity.r) {
            xxa xxaVar = (xxa) proxyListActivity.J.get(i - i2);
            if (arrayList.contains(xxaVar)) {
                arrayList.remove(xxaVar);
            } else {
                arrayList.add(xxaVar);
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
                return ((va2) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((bp4) obj).h.size();
            case 4:
                int size = ((zp4) obj).t1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 5:
                return ((hu4) obj).I.size();
            case 6:
                return ((hv6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                ro8 ro8Var = (ro8) obj;
                ArrayList arrayList = ro8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / ro8Var.n);
            case 10:
                return ((wp8) obj).J;
            case 11:
                gq8 gq8Var = (gq8) obj;
                ArrayList arrayList2 = gq8Var.n;
                ArrayList arrayList3 = gq8Var.f;
                q17 q17Var = gq8Var.N;
                if (q17Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(gq8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!gq8Var.s ? 1 : 0);
                }
                return q17Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                cu8 cu8Var = photoViewer.d;
                if (cu8Var == null || cu8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return sq6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((izb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((y5d) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((bp4) obj).p0.get(i);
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
                if (i == ProxyListActivity.g0(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    return -4L;
                }
                if (i == proxyListActivity.h) {
                    return -6L;
                }
                if (i == proxyListActivity.H) {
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
                    return ((xxa) proxyListActivity.J.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((izb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((t57) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((v5d) ((y5d) obj).h.get(i)).a;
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
                va2 va2Var = (va2) obj;
                if (i != va2Var.Q0 && i != va2Var.U0 && i != va2Var.V0 && i != va2Var.R0 && i != va2Var.S0 && i != va2Var.T0 && i != va2Var.W0 && i != va2Var.b1.b && i != va2Var.c1.b) {
                    if (i == va2Var.A0 || i == va2Var.H0 || i == va2Var.L0 || i == va2Var.D0) {
                        return 0;
                    }
                    if (i == va2Var.G0) {
                        return 1;
                    }
                    if (i == va2Var.K0 || i == va2Var.M0 || i == va2Var.F0 || i == va2Var.Z0) {
                        return 2;
                    }
                    if (i == va2Var.J0 || i == va2Var.X0 || i == va2Var.a1) {
                        return 3;
                    }
                    if (i == va2Var.B0) {
                        return 4;
                    }
                    if (i == va2Var.C0) {
                        return 11;
                    }
                    if (i == va2Var.E0) {
                        return 7;
                    }
                    if (i == va2Var.N0 || i == va2Var.O0 || i == va2Var.Y0) {
                        return 6;
                    }
                    if (i == va2Var.P0) {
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
                if (i == DataAutoDownloadActivity.g0(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.k0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.l0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.h0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                    return 5;
                }
                return 4;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.R || i == dataSettingsActivity.T || i == dataSettingsActivity.P || i == dataSettingsActivity.U || i == dataSettingsActivity.W) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.Q || i == 0 || i == dataSettingsActivity.S || i == dataSettingsActivity.M || i == dataSettingsActivity.V) {
                    return 2;
                }
                if (i == dataSettingsActivity.I || i == dataSettingsActivity.H || i == dataSettingsActivity.J || i == dataSettingsActivity.K || i == dataSettingsActivity.N || i == dataSettingsActivity.O) {
                    return 3;
                }
                if (i == dataSettingsActivity.L) {
                    return 4;
                }
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.k0(dataSettingsActivity) || i == DataSettingsActivity.l0(dataSettingsActivity) || i == DataSettingsActivity.j0(dataSettingsActivity)) {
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
                return j19.F(((zt4) ((hu4) obj).I.get(i)).b);
            case 6:
                hv6 hv6Var = (hv6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == hv6Var.c || i == hv6Var.d || i == hv6Var.e || i == hv6Var.f || i == hv6Var.h) {
                    return 1;
                }
                if (i == hv6Var.n) {
                    return 2;
                }
                if (i == hv6Var.r) {
                    return 3;
                }
                return 4;
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i != notificationsSettingsActivity.O && i != notificationsSettingsActivity.Q && i != notificationsSettingsActivity.W && i != notificationsSettingsActivity.K && i != notificationsSettingsActivity.R && i != notificationsSettingsActivity.I && i != notificationsSettingsActivity.y && i != notificationsSettingsActivity.r) {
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
                                                        if (i != i11 && i != notificationsSettingsActivity.T) {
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
                                                                                        if (i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.V || i == notificationsSettingsActivity.J || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.X) {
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
                if (i != PasscodeActivity.j0(passcodeActivity) && i != passcodeActivity.R && i != passcodeActivity.O && i != passcodeActivity.N) {
                    if (i == PasscodeActivity.h0(passcodeActivity) || i == PasscodeActivity.g0(passcodeActivity) || i == PasscodeActivity.i0(passcodeActivity)) {
                        return 1;
                    }
                    if (i == passcodeActivity.L || i == passcodeActivity.S || i == passcodeActivity.K || i == passcodeActivity.P) {
                        return 2;
                    }
                    if (i == passcodeActivity.Q || i == passcodeActivity.M) {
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
                wp8 wp8Var = (wp8) obj;
                if (i == wp8Var.H || i == wp8Var.I) {
                    return 1;
                }
                return 0;
            case 11:
                gq8 gq8Var = (gq8) obj;
                ArrayList arrayList = gq8Var.f;
                if (gq8Var.c0) {
                    return 2;
                }
                if (gq8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        if (i != gq8Var.n.size()) {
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
                if (i == ProxyListActivity.g0(proxyListActivity) || i == proxyListActivity.H) {
                    return 1;
                }
                if (i == ProxyListActivity.h0(proxyListActivity) || i == proxyListActivity.w) {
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
    public final void t(defpackage.vp9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta2.t(vp9, int):void");
    }

    @Override
    public final void w(vp9 vp9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i2 = vp9Var.f;
                View view = vp9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    ze9 ze9Var = (ze9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != ze9Var.h) {
                        ze9Var.h = contains;
                        ze9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        ze9Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (vp9Var.f == 3 && list.contains(0)) {
                    g5c g5cVar = (g5c) view;
                    if (i == ProxyListActivity.h0(proxyListActivity)) {
                        g5cVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        g5cVar.setChecked(yxa.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(vp9Var, i);
                    return;
                }
            default:
                super.w(vp9Var, i, list);
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        int i2;
        View xr5Var;
        int i3;
        sa2 sa2Var;
        l6b l6bVar;
        View qvaVar;
        FrameLayout frameLayout;
        n5c n5cVar;
        View xr5Var2;
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        h8c h8cVar4;
        h8c h8cVar5;
        View g5cVar;
        gp8 gp8Var;
        c5c c5cVar;
        View qvaVar2;
        FrameLayout frameLayout2;
        View co6Var;
        byte b = this.c;
        Object obj = this.e;
        int i4 = 0;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                va2 va2Var = (va2) obj;
                boolean z = va2Var.M;
                h8c h8cVar6 = va2Var.c;
                switch (i) {
                    case 0:
                        i2 = -1;
                        xr5Var = new xr5((Context) obj2, l8c.F6, 21, 15, false, va2Var.c);
                        break;
                    case 1:
                        i2 = -1;
                        View qvaVar3 = new qva(context, (dg9) null);
                        new sr2(new ColorDrawable(l8c.u0(l8c.U6, h8cVar6)), l8c.Y0(context, 2131231238, l8c.V6)).x = true;
                        xr5Var = qvaVar3;
                        break;
                    case 2:
                        i3 = -1;
                        sa2Var = new s5c(context, h8cVar6);
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                    case 3:
                        i3 = -1;
                        sa2Var = new c5c(context, h8cVar6);
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                    case 4:
                    case 11:
                        i3 = -1;
                        pa2 pa2Var = new pa2(this, (Context) obj2, va2Var.a0 ? 1 : 0, va2Var.c, i);
                        if (i == 11 && !z) {
                            pa2Var.setTextRight(98);
                            pa2Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final ta2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ta2 ta2Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((va2) ta2Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((va2) ta2Var.e).s0(-3);
                                            return;
                                        default:
                                            ((va2) ta2Var.e).l0(view, (az8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        pa2Var.e();
                        pa2Var.setIconsColor(l8c.i7);
                        pa2Var.d(new qa2(this, pa2Var, i));
                        sa2Var = pa2Var;
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                    case 5:
                    default:
                        i3 = -1;
                        sa2 sa2Var2 = new sa2(this, (Context) obj2, va2Var.a0 ? 1 : 0, new View.OnClickListener(this) {
                            public final ta2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                ta2 ta2Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((va2) ta2Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((va2) ta2Var.e).s0(-3);
                                        return;
                                    default:
                                        ((va2) ta2Var.e).l0(view, (az8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, va2Var.c);
                        if (!z) {
                            sa2Var2.setTextRight(140);
                            sa2Var2.b().setOnClickListener(new ve1(this, sa2Var2, (byte) 12));
                        }
                        int i5 = l8c.i7;
                        sa2Var2.setIconsColor(i5);
                        fl2 fl2Var = sa2Var2.r;
                        if (fl2Var != null) {
                            fl2Var.getCheckBoxBase().i(cn.M(6.0f));
                            CheckBoxBase checkBoxBase = fl2Var.getCheckBoxBase();
                            float f = sa2Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        sa2Var2.getCheckBox().b(-1, i5, l8c.e7);
                        sa2Var2.d(new h10(this, sa2Var2, (byte) 2));
                        sa2Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = sa2Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dh(this, sa2Var2, (byte) 2));
                        textView.setOnKeyListener(new y6(sa2Var2, (byte) 2));
                        sa2Var = sa2Var2;
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                    case 6:
                        i3 = -1;
                        sa2Var = new g5c(context, h8cVar6);
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                    case 7:
                        i3 = -1;
                        ra2 ra2Var = new ra2(this, context, va2Var.a0 ? 1 : 0);
                        ra2Var.e();
                        if (!z) {
                            ra2Var.setTextRight(98);
                            ra2Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final ta2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ta2 ta2Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((va2) ta2Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((va2) ta2Var.e).s0(-3);
                                            return;
                                        default:
                                            ((va2) ta2Var.e).l0(view, (az8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        ra2Var.setIconsColor(l8c.i7);
                        ra2Var.d(new h10(this, ra2Var, (byte) 1));
                        sa2Var = ra2Var;
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                    case 8:
                        i3 = -1;
                        View na2Var = new na2(context, (byte) 0);
                        na2Var.setTag(-33024);
                        sa2Var = na2Var;
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                    case 9:
                        i3 = -1;
                        View wbVar = new wb((byte) 6, context, this);
                        wbVar.setTag(-33024);
                        sa2Var = wbVar;
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                    case 10:
                        i3 = -1;
                        yy8 yy8Var = new yy8(context, h8cVar6);
                        yy8Var.getCheckBox().setIcon(2131232544);
                        sa2Var = yy8Var;
                        i2 = i3;
                        xr5Var = sa2Var;
                        break;
                }
                return yz6.g(xr5Var, xr5Var, i2, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    l6bVar = new s5c(context2);
                                } else {
                                    l6bVar = new u48(context2);
                                }
                            } else {
                                l6b l6bVar2 = new l6b(context2, null);
                                l6bVar2.setCallback(new wq2(this, (byte) 15));
                                l6bVar = l6bVar2;
                            }
                        } else {
                            l6bVar = new xr5(context2);
                        }
                    } else {
                        l6bVar = new qva(context2, (dg9) null);
                    }
                } else {
                    g5c g5cVar2 = new g5c(context2);
                    g5cVar2.d(l8c.a6, l8c.I6, l8c.J6, l8c.K6, l8c.L6);
                    g5cVar2.setTypeface(cn.o());
                    g5cVar2.setHeight(56);
                    l6bVar = g5cVar2;
                }
                return yz6.g(l6bVar, l6bVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        qvaVar = new c5c(context3);
                                    } else {
                                        qvaVar = new u48(context3);
                                    }
                                } else {
                                    qvaVar = new s5c(context3);
                                }
                            } else {
                                qvaVar = new g5c(context3);
                            }
                        } else {
                            qvaVar = new xr5(context3, 22);
                        }
                    } else {
                        qvaVar = new b7c(context3);
                    }
                } else {
                    qvaVar = new qva(context3, (dg9) null);
                }
                return yz6.g(qvaVar, qvaVar, -1, -2);
            case 3:
                return new vp9(new zo4((bp4) obj, (Context) obj2));
            case 4:
                c01 c01Var = new c01(0, null, (Activity) obj2);
                c01Var.setBackground(null);
                c01Var.setLayoutParams(new hp9(-1, -2));
                return new vp9(c01Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = j19.F(j19.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new oe(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(cn.M(16.0f));
                        dha dhaVar = new dha(launchActivity);
                        frameLayout3.a = dhaVar;
                        dhaVar.setReportChanges(true);
                        dhaVar.setDelegate(new oo4((Object) frameLayout3, (byte) 2));
                        dhaVar.setImportantForAccessibility(2);
                        frameLayout3.addView(dhaVar, mgf.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new xr5(launchActivity);
                }
                frameLayout.setLayoutParams(new hp9(-1, -2));
                return new vp9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                n5cVar = new s5c(context4);
                            } else {
                                View b7cVar = new b7c(context4);
                                n9c.h(l8c.X5, null, b7cVar);
                                n5cVar = b7cVar;
                            }
                        } else {
                            n5cVar = new qva(context4, (dg9) null);
                        }
                    } else {
                        n5c n5cVar2 = new n5c(context4);
                        n5cVar2.setMultilineDetail(true);
                        n9c.h(l8c.X5, null, n5cVar2);
                        n5cVar = n5cVar2;
                    }
                } else {
                    View xr5Var3 = new xr5(context4);
                    n9c.h(l8c.X5, null, xr5Var3);
                    n5cVar = xr5Var3;
                }
                return yz6.g(n5cVar, n5cVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    h8cVar = ((e) notificationsSettingsActivity).resourceProvider;
                    xr5Var2 = new xr5(context5, h8cVar);
                } else if (i == 1) {
                    h8cVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    xr5Var2 = new g5c(context5, h8cVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        h8cVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        xr5Var2 = new u48(21, 64, h8cVar3, (Context) obj2, true);
                    } else if (i != 4) {
                        if (i != 5) {
                            h8cVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            xr5Var2 = new s5c(context5, h8cVar5);
                        } else {
                            h8cVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            xr5Var2 = new b7c(0, h8cVar4, context5);
                        }
                    } else {
                        xr5Var2 = new qva(context5, (dg9) null);
                    }
                } else {
                    xr5Var2 = new n5c(context5);
                }
                return new vp9(xr5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                g5cVar = new s5c(context6);
                            } else {
                                g5cVar = new mf8(context6);
                                g5cVar.setTag(-33024);
                            }
                        } else {
                            g5cVar = new xr5(context6);
                        }
                    } else {
                        g5cVar = new b7c(context6);
                    }
                } else {
                    g5cVar = new g5c(context6);
                }
                return new vp9(g5cVar);
            case 9:
                Context context7 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context7);
                frameLayout4.e = new Paint();
                frameLayout4.b = new q17[4];
                frameLayout4.a = new hq8[4];
                while (i4 < 4) {
                    frameLayout4.a[i4] = new hq8((jq8) frameLayout4, context7);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new jx6(frameLayout4, (byte) 20));
                    i4++;
                }
                frameLayout4.setDelegate(new xc8(this, (byte) 8));
                return new vp9(frameLayout4);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    h8c h8cVar7 = ((wp8) obj).M0;
                    ?? frameLayout5 = new FrameLayout(context8);
                    frameLayout5.e = new kk7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, mgf.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    frameLayout5.b = textView3;
                    n9c.X(textView3, l8c.ig, h8cVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, mgf.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context8);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = cn.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, mgf.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new xc8(this, (byte) 9));
                    gp8Var = frameLayout5;
                } else {
                    gp8 gp8Var2 = new gp8(context8);
                    gp8Var2.setOnClickListener(new jx6(this, (byte) 18));
                    gp8Var = gp8Var2;
                }
                return new vp9(gp8Var);
            case 11:
                gq8 gq8Var = (gq8) obj;
                boolean z2 = gq8Var.v0;
                Context context9 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                dw3 dw3Var = new dw3(context9, null);
                                dw3Var.setForceDarkTheme(z2);
                                c5cVar = dw3Var;
                            } else {
                                c5c c5cVar2 = new c5c(23, context9, true);
                                c5cVar2.setLayoutParams(new hp9(-1, -2));
                                c5cVar = c5cVar2;
                                if (z2) {
                                    n9c.W(c5cVar2.a, gq8Var.z0, null);
                                    n9c.s(c5cVar2.e, l8c.ah, null, PorterDuff.Mode.MULTIPLY);
                                    c5cVar = c5cVar2;
                                }
                            }
                        } else {
                            c5cVar = new aya(1, null, context9);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context9);
                        frameLayout6.setLayoutParams(new hp9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, mgf.c(-1.0f, -1));
                        c5cVar = frameLayout6;
                    }
                } else {
                    yo8 yo8Var = new yo8(context9, null);
                    yo8Var.setDelegate(new dq8(this));
                    FrameLayout checkFrame = yo8Var.getCheckFrame();
                    if (gq8Var.X != 0) {
                        i4 = 8;
                    }
                    checkFrame.setVisibility(i4);
                    c5cVar = yo8Var;
                }
                return new vp9(c5cVar);
            case 12:
                Context context10 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context10);
                frameLayout7.setWillNotDraw(false);
                yg0 yg0Var = new yg0(context10);
                frameLayout7.a = yg0Var;
                yg0Var.setRoundRadius(cn.M(4.0f));
                frameLayout7.addView(yg0Var, mgf.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context10);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, mgf.e(42, 42, 53));
                kq8 kq8Var = new kq8(context10);
                frameLayout7.e = kq8Var;
                kq8Var.setWillNotDraw(false);
                kq8Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
                frameLayout7.addView(kq8Var, mgf.e(-1, 16, 83));
                kq8Var.addView(rl4.l(context10, 2131231472), mgf.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                kq8Var.addView(textView4, mgf.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                fl2 fl2Var2 = new fl2(24, null, context10);
                frameLayout7.c = fl2Var2;
                fl2Var2.setDrawBackgroundAsArc(11);
                fl2Var2.b(l8c.Q9, l8c.R9, l8c.P9);
                frameLayout7.addView(fl2Var2, mgf.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                fl2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new jx6(this, (byte) 22));
                return new vp9(frameLayout7);
            case 13:
                Context context11 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        qvaVar2 = new ze9((ProxyListActivity) obj, context11);
                                        n9c.h(l8c.X5, null, qvaVar2);
                                    } else {
                                        qvaVar2 = new l6b(context11, null);
                                        n9c.h(l8c.X5, null, qvaVar2);
                                    }
                                } else {
                                    qvaVar2 = new s5c(context11);
                                }
                            } else {
                                qvaVar2 = new g5c(context11);
                                n9c.h(l8c.X5, null, qvaVar2);
                            }
                        } else {
                            qvaVar2 = new xr5(context11);
                            n9c.h(l8c.X5, null, qvaVar2);
                        }
                    } else {
                        qvaVar2 = new b7c(context11);
                        n9c.h(l8c.X5, null, qvaVar2);
                    }
                } else {
                    qvaVar2 = new qva(context11, (dg9) null);
                }
                return yz6.g(qvaVar2, qvaVar2, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                x2b x2bVar = (x2b) obj;
                if (i != 0) {
                    FrameLayout p89Var = new p89(context12, (byte) 7);
                    p89Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    x2bVar.n1 = textView5;
                    n9c.X(textView5, l8c.D5, x2bVar.K0);
                    x2bVar.n1.setTextSize(1, 14.0f);
                    x2bVar.n1.setGravity(17);
                    x2bVar.n1.setPadding(0, 0, 0, cn.M(8.0f));
                    p89Var.addView(x2bVar.n1, mgf.c(40.0f, -1));
                    frameLayout2 = p89Var;
                } else {
                    frameLayout2 = new u2b(54, x2bVar.K0, context12, false);
                }
                return new vp9(frameLayout2);
            case 15:
                return new vp9(new hzb((izb) obj, ((izb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                if (i == 0) {
                    co6Var = new cm3(context13, false);
                } else {
                    co6Var = new co6(context13);
                }
                co6Var.setLayoutParams(new hp9(-1, -2));
                return new vp9(co6Var);
            default:
                return new vp9(new w5d((y5d) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(vp9 vp9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                va2 va2Var = (va2) obj;
                jy8 jy8Var = va2Var.C1;
                boolean z = va2Var.M;
                int i3 = vp9Var.f;
                View view = vp9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    az8 az8Var = (az8) view;
                    az8Var.setTag(1);
                    CharSequence charSequence2 = va2Var.f0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743497;
                    } else {
                        i2 = 2131746009;
                    }
                    az8Var.o(charSequence, xo6.M0(i2, null), true);
                    az8Var.setTag(null);
                    va2Var.x0(vp9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    az8 az8Var2 = (az8) view;
                    az8Var2.setTag(1);
                    CharSequence charSequence3 = va2Var.g0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    az8Var2.o(charSequence, xo6.M0(2131746010, null), false);
                    az8Var2.setTag(null);
                    az8Var2.e.a(jy8Var.b(-2), false);
                    va2Var.x0(vp9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = vp9Var.b();
                    az8 az8Var3 = (az8) view;
                    az8Var3.setTag(1);
                    az8Var3.a.a(va2Var.q0, false);
                    int i4 = b2 - va2Var.I0;
                    CharSequence charSequence4 = va2Var.c0[i4];
                    if (z) {
                        i = 2131743499;
                    } else {
                        i = 2131747336;
                    }
                    az8Var3.o(charSequence4, xo6.M0(i, null), true);
                    az8Var3.setTag(null);
                    if (va2Var.z0 == b2) {
                        EditTextBoldCursor textView = az8Var3.getTextView();
                        textView.requestFocus();
                        va2Var.d.v(textView);
                        va2Var.z0 = -1;
                    }
                    if (!z) {
                        az8Var3.e.a(jy8Var.b(i4), false);
                    }
                    va2Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    az8 az8Var4 = (az8) view;
                    az8Var4.setTag(1);
                    CharSequence charSequence5 = va2Var.h0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    az8Var4.o(charSequence, xo6.M0(2131754467, null), false);
                    az8Var4.setTag(null);
                    if (!z) {
                        az8Var4.e.a(jy8Var.b(-3), false);
                    }
                    va2Var.x0(vp9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (vp9Var.f == 3) {
                    g5c g5cVar = (g5c) vp9Var.a;
                    int b3 = vp9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.I) {
                        g5cVar.setChecked(yxa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        g5cVar.setChecked(yxa.v0);
                        return;
                    } else if (b3 == dataSettingsActivity.J) {
                        g5cVar.setChecked(yxa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        g5cVar.setChecked(yxa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.N) {
                        boolean z2 = yxa.a;
                        g5cVar.setChecked(ol6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.O) {
                        boolean z3 = yxa.a;
                        g5cVar.setChecked(ol6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (vp9Var.f == 3) {
                    g5c g5cVar2 = (g5c) vp9Var.a;
                    int b4 = vp9Var.b();
                    if (b4 == ProxyListActivity.h0(proxyListActivity)) {
                        g5cVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        g5cVar2.setChecked(yxa.W0);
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
    public final void z(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                va2 va2Var = (va2) this.e;
                int i = vp9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((az8) vp9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (va2Var.a0) {
                            ma2 ma2Var = va2Var.R;
                            if (ma2Var != null) {
                                ma2Var.f();
                            }
                            va2Var.n0(true);
                        }
                        va2Var.v1 = null;
                        textView.clearFocus();
                        va2Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ta2(hu4 hu4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = hu4Var;
        this.d = launchActivity;
    }

    public ta2(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public ta2(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
