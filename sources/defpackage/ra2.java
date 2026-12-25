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
public final class ra2 extends tn9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public ra2(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        vl3 vl3Var = new vl3();
        vl3Var.a = uo6.M0(2131743620, null);
        vl3Var.b = uo6.M0(2131743612, null);
        vl3Var.c = (byte) 0;
        vl3Var.d = (byte) 0;
        vl3Var.e = true;
        vl3Var.f = false;
        vl3Var.g = (byte) 0;
        vl3Var.h = currentTimeMillis;
        vl3Var.i = false;
        vl3Var.j = false;
        vl3Var.k = 2;
        arrayList.add(vl3Var);
        vl3 vl3Var2 = new vl3();
        vl3Var2.a = uo6.M0(2131743619, null);
        vl3Var2.b = uo6.M0(2131743611, null);
        vl3Var2.c = (byte) 1;
        vl3Var2.d = (byte) 2;
        vl3Var2.e = false;
        vl3Var2.f = false;
        vl3Var2.g = (byte) 0;
        vl3Var2.h = currentTimeMillis - 3600;
        vl3Var2.i = false;
        vl3Var2.j = false;
        vl3Var2.k = -1;
        arrayList.add(vl3Var2);
        vl3 vl3Var3 = new vl3();
        vl3Var3.a = uo6.M0(2131743618, null);
        vl3Var3.b = uo6.M0(2131743610, null);
        vl3Var3.c = (byte) 2;
        vl3Var3.d = (byte) 3;
        vl3Var3.e = false;
        vl3Var3.f = true;
        vl3Var3.g = (byte) 0;
        vl3Var3.h = currentTimeMillis - 7200;
        vl3Var3.i = false;
        vl3Var3.j = true;
        vl3Var3.k = -1;
        arrayList.add(vl3Var3);
        vl3 vl3Var4 = new vl3();
        vl3Var4.a = uo6.M0(2131743617, null);
        vl3Var4.b = uo6.M0(2131743609, null);
        vl3Var4.c = (byte) 3;
        vl3Var4.d = (byte) 0;
        vl3Var4.e = false;
        vl3Var4.f = false;
        vl3Var4.g = (byte) 2;
        vl3Var4.h = currentTimeMillis - 10800;
        vl3Var4.i = false;
        vl3Var4.j = false;
        vl3Var4.k = -1;
        arrayList.add(vl3Var4);
        vl3 vl3Var5 = new vl3();
        vl3Var5.a = uo6.M0(2131743616, null);
        vl3Var5.b = uo6.M0(2131743608, null);
        vl3Var5.c = (byte) 4;
        vl3Var5.d = (byte) 0;
        vl3Var5.e = false;
        vl3Var5.f = false;
        vl3Var5.g = (byte) 1;
        vl3Var5.h = currentTimeMillis - 14400;
        vl3Var5.i = false;
        vl3Var5.j = false;
        vl3Var5.k = 2;
        arrayList.add(vl3Var5);
        vl3 vl3Var6 = new vl3();
        vl3Var6.a = uo6.M0(2131743615, null);
        vl3Var6.b = uo6.M0(2131743607, null);
        vl3Var6.c = (byte) 5;
        vl3Var6.d = (byte) 0;
        vl3Var6.e = false;
        vl3Var6.f = false;
        vl3Var6.g = (byte) 0;
        vl3Var6.h = currentTimeMillis - 18000;
        vl3Var6.i = false;
        vl3Var6.j = false;
        vl3Var6.k = -1;
        arrayList.add(vl3Var6);
        vl3 vl3Var7 = new vl3();
        vl3Var7.a = uo6.M0(2131743614, null);
        vl3Var7.b = uo6.M0(2131743606, null);
        vl3Var7.c = (byte) 6;
        vl3Var7.d = (byte) 0;
        vl3Var7.e = false;
        vl3Var7.f = false;
        vl3Var7.g = (byte) 0;
        vl3Var7.h = currentTimeMillis - 21600;
        vl3Var7.i = true;
        vl3Var7.j = false;
        vl3Var7.k = -1;
        arrayList.add(vl3Var7);
        vl3 vl3Var8 = new vl3();
        vl3Var8.a = uo6.M0(2131743613, null);
        vl3Var8.b = uo6.M0(2131743605, null);
        vl3Var8.c = (byte) 0;
        vl3Var8.d = (byte) 0;
        vl3Var8.e = false;
        vl3Var8.f = false;
        vl3Var8.g = (byte) 0;
        vl3Var8.h = currentTimeMillis - 25200;
        vl3Var8.i = true;
        vl3Var8.j = false;
        vl3Var8.k = -1;
        arrayList.add(vl3Var8);
    }

    private final void G(defpackage.vo9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra2.G(vo9, int):void");
    }

    private final void H(vo9 vo9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            me8 me8Var = (me8) view;
                            me8Var.a.f(2131624337, 100, 100, null);
                            me8Var.a.d();
                            return;
                        }
                        return;
                    }
                    tr5 tr5Var = (tr5) view;
                    tr5Var.setHeight(46);
                    if (i == passcodeActivity.Q) {
                        tr5Var.setText(uo6.M0(2131745405, null));
                        return;
                    } else if (i == passcodeActivity.M) {
                        tr5Var.setText(uo6.M0(2131742521, null));
                        return;
                    } else {
                        return;
                    }
                }
                m4c m4cVar = (m4c) view;
                if (i == passcodeActivity.K) {
                    m4cVar.setText(uo6.M0(2131747220, null));
                    m4cVar.setBackground(null);
                    m4cVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.L) {
                    m4cVar.setText(uo6.M0(2131753751, null));
                    tj6 textView = m4cVar.getTextView();
                    if (uo6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    m4cVar.setText(uo6.M0(2131742520, null));
                    tj6 textView2 = m4cVar.getTextView();
                    if (uo6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.S) {
                    m4cVar.setText(uo6.M0(2131745404, null));
                    tj6 textView3 = m4cVar.getTextView();
                    if (uo6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            u5c u5cVar = (u5c) view;
            if (i == PasscodeActivity.h0(passcodeActivity)) {
                u5cVar.b(uo6.M0(2131752487, null), true);
                if (xwa.q.isEmpty()) {
                    int i4 = d7c.y6;
                    u5cVar.setTag(Integer.valueOf(i4));
                    f8c.X(u5cVar.getTextView(), i4, null);
                    return;
                }
                int i5 = d7c.A6;
                u5cVar.setTag(Integer.valueOf(i5));
                f8c.X(u5cVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.g0(passcodeActivity)) {
                int i6 = xwa.w;
                if (i6 == 0) {
                    a0 = uo6.a0("AutoLockDisabled", null, 2131753753, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = uo6.a0("AutoLockInTime", null, 2131753752, uo6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = uo6.a0("AutoLockInTime", null, 2131753752, uo6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = uo6.a0("AutoLockInTime", null, 2131753752, uo6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                u5cVar.c(uo6.M0(2131753754, null), a0, false, true);
                int i7 = d7c.A6;
                u5cVar.setTag(Integer.valueOf(i7));
                f8c.X(u5cVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.i0(passcodeActivity)) {
                u5cVar.b(uo6.M0(2131751356, null), false);
                int i8 = d7c.k7;
                u5cVar.setTag(Integer.valueOf(i8));
                f8c.X(u5cVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        a4c a4cVar = (a4c) view;
        if (i == PasscodeActivity.j0(passcodeActivity)) {
            a4cVar.f(uo6.M0(2131743322, null), xwa.B, false);
        } else if (i == passcodeActivity.R) {
            a4cVar.f(uo6.M0(2131745403, null), xwa.y, false);
        } else if (i == passcodeActivity.O) {
            String M0 = uo6.M0(2131742609, null);
            if (!c.F(PasscodeActivity.q0(passcodeActivity)).e() || !c.F(PasscodeActivity.r0(passcodeActivity)).X()) {
                z = false;
            }
            a4cVar.f(M0, z, false);
        } else if (i == passcodeActivity.N) {
            a4cVar.f(uo6.M0(2131742608, null), c.F(PasscodeActivity.s0(passcodeActivity)).Y(), false);
        }
    }

    private final void I(vo9 vo9Var, int i) {
        xo8 xo8Var = (xo8) this.e;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                go8 go8Var = (go8) view;
                go8Var.setTag(Integer.valueOf(i));
                if (i == xo8Var.H) {
                    go8Var.a(xo8Var.R, uo6.M0(2131743561, null));
                    return;
                } else if (i == xo8Var.I) {
                    go8Var.a(xo8Var.S, uo6.M0(2131743562, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        ho8 ho8Var = (ho8) view;
        ho8Var.setTag(Integer.valueOf(i));
        if (i == xo8Var.b) {
            ho8Var.a(uo6.M0(2131751049, null), 0, xo8Var.K);
        } else if (i == xo8Var.r) {
            ho8Var.a(uo6.M0(2131748944, null), -100, xo8Var.T);
        } else if (i == xo8Var.d) {
            ho8Var.a(uo6.M0(2131751692, null), -100, xo8Var.M);
        } else if (i == xo8Var.c) {
            ho8Var.a(uo6.M0(2131750780, null), -100, xo8Var.L);
        } else if (i == xo8Var.f) {
            ho8Var.a(uo6.M0(2131742295, null), -100, xo8Var.N);
        } else if (i == xo8Var.e) {
            ho8Var.a(uo6.M0(2131745509, null), -100, xo8Var.O);
        } else if (i == xo8Var.w) {
            ho8Var.a(uo6.M0(2131742970, null), 0, xo8Var.V);
        } else if (i == xo8Var.s) {
            ho8Var.a(uo6.M0(2131745021, null), -100, xo8Var.U);
        } else if (i == xo8Var.x) {
            ho8Var.a(uo6.M0(2131749183, null), 0, xo8Var.W);
        } else if (i == xo8Var.y) {
            ho8Var.a(uo6.M0(2131744923, null), 0, xo8Var.b0);
        } else if (i == xo8Var.h) {
            ho8Var.a(uo6.M0(2131750769, null), 0, xo8Var.P);
        } else if (i == xo8Var.n) {
            ho8Var.a(uo6.M0(2131744820, null), 0, xo8Var.Q);
        }
    }

    private final void J(vo9 vo9Var, int i) {
        boolean R0;
        boolean z;
        gp8 gp8Var = (gp8) this.e;
        b17 b17Var = gp8Var.N;
        ArrayList arrayList = gp8Var.n;
        ArrayList arrayList2 = gp8Var.c;
        HashMap hashMap = gp8Var.b;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        w3c w3cVar = (w3c) view;
                        if (i < arrayList.size()) {
                            w3cVar.o(2131232342, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            w3cVar.o(2131232109, uo6.M0(2131751990, null), false);
                            return;
                        }
                    }
                    return;
                }
                l17 l17Var = (l17) b17Var.e.get(i);
                zwa zwaVar = (zwa) view;
                zwaVar.setPhotoEntry(l17Var);
                zwaVar.b(hashMap.containsKey(Integer.valueOf(l17Var.C)), false);
                zwaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = gp8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        yn8 yn8Var = (yn8) view;
        yn8Var.setItemSize(gp8Var.V);
        yn8Var.setUnderColor(d7c.v0(null, gp8Var.y0, false));
        yg0 imageView = yn8Var.getImageView();
        yn8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (b17Var != null) {
            l17 l17Var2 = (l17) b17Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            yn8Var.h(l17Var2, z, true, false, false);
            int i5 = l17Var2.C;
            if (gp8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            yn8Var.e(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            R0 = PhotoViewer.R0(l17Var2.I);
        } else {
            p17 p17Var = (p17) gp8Var.f.get(i);
            yn8Var.i(p17Var);
            yn8Var.getVideoInfoContainer().setVisibility(4);
            if (gp8Var.e) {
                i3 = arrayList2.indexOf(p17Var.B);
            }
            yn8Var.e(i3, hashMap.containsKey(p17Var.B), false);
            R0 = PhotoViewer.R0(p17Var.g());
        }
        imageView.getImageReceiver().u0(!R0, true);
        yn8Var.getCheckBox().setVisibility((gp8Var.X != 0 || R0) ? 8 : 8);
    }

    private final void K(vo9 vo9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        lp8 lp8Var = (lp8) vo9Var.a;
        int M = cn.M(85.0f);
        if (i != 0) {
            i2 = cn.M(6.0f);
        } else {
            i2 = 0;
        }
        lp8Var.f = M;
        dl2 dl2Var = lp8Var.c;
        yg0 yg0Var = lp8Var.a;
        kp8 kp8Var = lp8Var.e;
        lp8Var.h = i2;
        ((FrameLayout.LayoutParams) lp8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) yg0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) kp8Var.getLayoutParams()).rightMargin = i2;
        yg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof l17) {
            l17 l17Var = (l17) obj;
            int i3 = l17Var.C;
            lp8Var.setTag(l17Var);
            kp8Var.setVisibility(4);
            String str = l17Var.c;
            if (str != null) {
                yg0Var.p(str, null, context.getResources().getDrawable(2131232481));
            } else if (l17Var.I != null) {
                yg0Var.s(l17Var.J, l17Var.K, true);
                if (l17Var.b && !l17Var.d()) {
                    kp8Var.setVisibility(0);
                    lp8Var.d.setText(cn.h0(l17Var.E, false, false));
                    yg0Var.p("vthumb://" + i3 + ":" + l17Var.I, null, context.getResources().getDrawable(2131232481));
                } else {
                    StringBuilder l = bxb.l(i3, "thumb://", ":");
                    l.append(l17Var.I);
                    yg0Var.p(l.toString(), null, context.getResources().getDrawable(2131232481));
                }
            } else {
                yg0Var.setImageResource(2131232481);
            }
            dl2Var.a.f(-1, true, false);
            dl2Var.setVisibility(0);
        } else if (obj instanceof p17) {
            p17 p17Var = (p17) obj;
            lp8Var.setTag(p17Var);
            lp8Var.setImage(p17Var);
            kp8Var.setVisibility(4);
            dl2Var.a.f(-1, true, false);
            dl2Var.setVisibility(0);
        }
    }

    private final void L(vo9 vo9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                u5c u5cVar = (u5c) view;
                f8c.X(u5cVar.getTextView(), d7c.A6, null);
                if (i == ProxyListActivity.g0(proxyListActivity)) {
                    String M0 = uo6.M0(2131754384, null);
                    if (proxyListActivity.H == -1) {
                        z2 = false;
                    }
                    u5cVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.H) {
                    f8c.X(u5cVar.getTextView(), d7c.j7, null);
                    u5cVar.b(uo6.M0(2131751503, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                tr5 tr5Var = (tr5) view;
                if (i == proxyListActivity.h) {
                    tr5Var.setText(uo6.M0(2131746169, null));
                    return;
                }
                return;
            case 3:
                a4c a4cVar = (a4c) view;
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    String M02 = uo6.M0(2131743232, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    a4cVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    a4cVar.f(uo6.M0(2131743234, null), xwa.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                m4c m4cVar = (m4c) view;
                if (i == proxyListActivity.y) {
                    m4cVar.setText(uo6.M0(2131746167, null));
                    return;
                }
                return;
            case 5:
                ae9 ae9Var = (ae9) view;
                wwa wwaVar = (wwa) arrayList2.get(i - proxyListActivity.n);
                ae9Var.setProxy(wwaVar);
                if (xwa.x1 == wwaVar) {
                    z = true;
                } else {
                    z = false;
                }
                ae9Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                ae9Var.h = contains;
                ae9Var.f.a(contains, false);
                ae9Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    m5b m5bVar = (m5b) view;
                    ArrayList arrayList3 = new ArrayList(be9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = uo6.a0(null, null, 2131746166, arrayList3.get(i3));
                    }
                    m5bVar.setCallback(new qe8((byte) 19));
                    m5bVar.b(xwa.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(vo9 vo9Var, int i) {
        String str;
        byb bybVar = (byb) vo9Var.a;
        cyb cybVar = (cyb) this.d;
        ArrayList arrayList = cybVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((e57) arrayList.get(i)).a;
        }
        int direction = cybVar.getDirection();
        int i2 = byb.h;
        bybVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = bybVar.b;
                if (!(drawable instanceof rn) || ((rn) drawable).h() != parseLong) {
                    bybVar.setImageDrawable(rn.m(yuc.w0, parseLong, null, bybVar.f.d()));
                }
            } catch (Exception unused) {
                bybVar.setImageDrawable(null);
            }
        } else {
            bybVar.setImageDrawable(s24.f(str));
        }
        if (bybVar.d != direction) {
            bybVar.d = direction;
            bybVar.requestLayout();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = vo9Var.b();
                ta2 ta2Var = (ta2) obj;
                if (b2 != ta2Var.J0 && b2 != ta2Var.V0 && b2 != ta2Var.Q0 && b2 != ta2Var.U0 && b2 != ta2Var.R0 && b2 != ta2Var.W0 && b2 != ta2Var.S0 && b2 != ta2Var.T0 && b2 != ta2Var.X0 && b2 != ta2Var.Y0 && b2 != ta2Var.c1.b && b2 != ta2Var.b1.b && b2 != ta2Var.a1) {
                    return false;
                }
                return true;
            case 1:
                int b3 = vo9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.l0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.h0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = vo9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.m0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.h0(dataSettingsActivity) && b4 != DataSettingsActivity.g0(dataSettingsActivity) && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.k0(dataSettingsActivity) && b4 != DataSettingsActivity.l0(dataSettingsActivity) && b4 != DataSettingsActivity.j0(dataSettingsActivity) && b4 != DataSettingsActivity.i0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (k09.G(3)[vo9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = vo9Var.b();
                ev6 ev6Var = (ev6) obj;
                if (b5 != ev6Var.c && b5 != ev6Var.d && b5 != ev6Var.e && b5 != ev6Var.f && b5 != ev6Var.h && b5 != ev6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = vo9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.I || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.Q || b6 == notificationsSettingsActivity.W || b6 == notificationsSettingsActivity.R || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.V || b6 == notificationsSettingsActivity.J || b6 == notificationsSettingsActivity.K || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.X || b6 == notificationsSettingsActivity.N) {
                    return false;
                }
                return true;
            case 8:
                int b7 = vo9Var.b();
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
                gp8 gp8Var = (gp8) obj;
                if (gp8Var.N == null) {
                    if (TextUtils.isEmpty(gp8Var.w)) {
                        if (vo9Var.f != 3) {
                            return false;
                        }
                    } else if (vo9Var.b() >= gp8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = vo9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.h0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.g0(proxyListActivity) && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (vo9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (vo9Var.f == 1) {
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
        boolean N = ProxyListActivity.i0(proxyListActivity).N();
        if (size > 0) {
            ProxyListActivity.j0(proxyListActivity).Z(size, N);
            if (!N) {
                ProxyListActivity.k0(proxyListActivity).g0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (N) {
            ProxyListActivity.l0(proxyListActivity).M();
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
            wwa wwaVar = (wwa) proxyListActivity.J.get(i - i2);
            if (arrayList.contains(wwaVar)) {
                arrayList.remove(wwaVar);
            } else {
                arrayList.add(wwaVar);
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
                return ((ta2) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((ap4) obj).h.size();
            case 4:
                int size = ((xp4) obj).t1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 5:
                return ((fu4) obj).I.size();
            case 6:
                return ((ev6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                rn8 rn8Var = (rn8) obj;
                ArrayList arrayList = rn8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / rn8Var.n);
            case 10:
                return ((xo8) obj).J;
            case 11:
                gp8 gp8Var = (gp8) obj;
                ArrayList arrayList2 = gp8Var.n;
                ArrayList arrayList3 = gp8Var.f;
                b17 b17Var = gp8Var.N;
                if (b17Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(gp8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!gp8Var.s ? 1 : 0);
                }
                return b17Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ct8 ct8Var = photoViewer.d;
                if (ct8Var == null || ct8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return pq6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((cyb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((n4d) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((ap4) obj).p0.get(i);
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
                    return ((wwa) proxyListActivity.J.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((cyb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((e57) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((k4d) ((n4d) obj).h.get(i)).a;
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
                ta2 ta2Var = (ta2) obj;
                if (i != ta2Var.Q0 && i != ta2Var.U0 && i != ta2Var.V0 && i != ta2Var.R0 && i != ta2Var.S0 && i != ta2Var.T0 && i != ta2Var.W0 && i != ta2Var.b1.b && i != ta2Var.c1.b) {
                    if (i == ta2Var.A0 || i == ta2Var.H0 || i == ta2Var.L0 || i == ta2Var.D0) {
                        return 0;
                    }
                    if (i == ta2Var.G0) {
                        return 1;
                    }
                    if (i == ta2Var.K0 || i == ta2Var.M0 || i == ta2Var.F0 || i == ta2Var.Z0) {
                        return 2;
                    }
                    if (i == ta2Var.J0 || i == ta2Var.X0 || i == ta2Var.a1) {
                        return 3;
                    }
                    if (i == ta2Var.B0) {
                        return 4;
                    }
                    if (i == ta2Var.C0) {
                        return 11;
                    }
                    if (i == ta2Var.E0) {
                        return 7;
                    }
                    if (i == ta2Var.N0 || i == ta2Var.O0 || i == ta2Var.Y0) {
                        return 6;
                    }
                    if (i == ta2Var.P0) {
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
                return k09.F(((xt4) ((fu4) obj).I.get(i)).b);
            case 6:
                ev6 ev6Var = (ev6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == ev6Var.c || i == ev6Var.d || i == ev6Var.e || i == ev6Var.f || i == ev6Var.h) {
                    return 1;
                }
                if (i == ev6Var.n) {
                    return 2;
                }
                if (i == ev6Var.r) {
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
                xo8 xo8Var = (xo8) obj;
                if (i == xo8Var.H || i == xo8Var.I) {
                    return 1;
                }
                return 0;
            case 11:
                gp8 gp8Var = (gp8) obj;
                ArrayList arrayList = gp8Var.f;
                if (gp8Var.c0) {
                    return 2;
                }
                if (gp8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        if (i != gp8Var.n.size()) {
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
    public final void t(defpackage.vo9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra2.t(vo9, int):void");
    }

    @Override
    public final void w(vo9 vo9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i2 = vo9Var.f;
                View view = vo9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    ae9 ae9Var = (ae9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != ae9Var.h) {
                        ae9Var.h = contains;
                        ae9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        ae9Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (vo9Var.f == 3 && list.contains(0)) {
                    a4c a4cVar = (a4c) view;
                    if (i == ProxyListActivity.h0(proxyListActivity)) {
                        a4cVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        a4cVar.setChecked(xwa.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(vo9Var, i);
                    return;
                }
            default:
                super.w(vo9Var, i, list);
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        int i2;
        na2 tr5Var;
        int i3;
        qa2 qa2Var;
        m5b m5bVar;
        View quaVar;
        FrameLayout frameLayout;
        h4c h4cVar;
        View tr5Var2;
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        z6c z6cVar4;
        z6c z6cVar5;
        View a4cVar;
        go8 go8Var;
        w3c w3cVar;
        View quaVar2;
        FrameLayout frameLayout2;
        View zn6Var;
        byte b = this.c;
        Object obj = this.e;
        int i4 = 0;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                ta2 ta2Var = (ta2) obj;
                boolean z = ta2Var.M;
                z6c z6cVar6 = ta2Var.c;
                switch (i) {
                    case 0:
                        i2 = -1;
                        tr5Var = new tr5((Context) obj2, d7c.F6, 21, 15, false, ta2Var.c);
                        break;
                    case 1:
                        i2 = -1;
                        View quaVar3 = new qua(context, (hd9) null);
                        new qr2(new ColorDrawable(d7c.u0(d7c.U6, z6cVar6)), d7c.Y0(context, 2131231238, d7c.V6)).x = true;
                        tr5Var = quaVar3;
                        break;
                    case 2:
                        i2 = -1;
                        tr5Var = new m4c(context, z6cVar6);
                        break;
                    case 3:
                        i2 = -1;
                        tr5Var = new w3c(context, z6cVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -1;
                        na2 na2Var = new na2(this, (Context) obj2, ta2Var.a0 ? 1 : 0, ta2Var.c, i);
                        if (i == 11 && !z) {
                            na2Var.setTextRight(98);
                            na2Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final ra2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ra2 ra2Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((ta2) ra2Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((ta2) ra2Var.e).s0(-3);
                                            return;
                                        default:
                                            ((ta2) ra2Var.e).l0(view, (ay8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        na2Var.e();
                        na2Var.setIconsColor(d7c.i7);
                        na2Var.d(new oa2(this, na2Var, i));
                        tr5Var = na2Var;
                        break;
                    case 5:
                    default:
                        i3 = -1;
                        qa2 qa2Var2 = new qa2(this, (Context) obj2, ta2Var.a0 ? 1 : 0, new View.OnClickListener(this) {
                            public final ra2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                ra2 ra2Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((ta2) ra2Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((ta2) ra2Var.e).s0(-3);
                                        return;
                                    default:
                                        ((ta2) ra2Var.e).l0(view, (ay8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, ta2Var.c);
                        if (!z) {
                            qa2Var2.setTextRight(140);
                            qa2Var2.b().setOnClickListener(new te1(this, qa2Var2, (byte) 12));
                        }
                        int i5 = d7c.i7;
                        qa2Var2.setIconsColor(i5);
                        dl2 dl2Var = qa2Var2.r;
                        if (dl2Var != null) {
                            dl2Var.getCheckBoxBase().i(cn.M(6.0f));
                            CheckBoxBase checkBoxBase = dl2Var.getCheckBoxBase();
                            float f = qa2Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        qa2Var2.getCheckBox().b(-1, i5, d7c.e7);
                        qa2Var2.d(new h10(this, qa2Var2, (byte) 2));
                        qa2Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = qa2Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dh(this, qa2Var2, (byte) 2));
                        textView.setOnKeyListener(new y6(qa2Var2, (byte) 2));
                        qa2Var = qa2Var2;
                        i2 = i3;
                        tr5Var = qa2Var;
                        break;
                    case 6:
                        i3 = -1;
                        qa2Var = new a4c(context, z6cVar6);
                        i2 = i3;
                        tr5Var = qa2Var;
                        break;
                    case 7:
                        i3 = -1;
                        pa2 pa2Var = new pa2(this, context, ta2Var.a0 ? 1 : 0);
                        pa2Var.e();
                        if (!z) {
                            pa2Var.setTextRight(98);
                            pa2Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final ra2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ra2 ra2Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((ta2) ra2Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((ta2) ra2Var.e).s0(-3);
                                            return;
                                        default:
                                            ((ta2) ra2Var.e).l0(view, (ay8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        pa2Var.setIconsColor(d7c.i7);
                        pa2Var.d(new h10(this, pa2Var, (byte) 1));
                        qa2Var = pa2Var;
                        i2 = i3;
                        tr5Var = qa2Var;
                        break;
                    case 8:
                        i3 = -1;
                        View la2Var = new la2(context, (byte) 0);
                        la2Var.setTag(-33024);
                        qa2Var = la2Var;
                        i2 = i3;
                        tr5Var = qa2Var;
                        break;
                    case 9:
                        i3 = -1;
                        View wbVar = new wb((byte) 6, context, this);
                        wbVar.setTag(-33024);
                        qa2Var = wbVar;
                        i2 = i3;
                        tr5Var = qa2Var;
                        break;
                    case 10:
                        i3 = -1;
                        yx8 yx8Var = new yx8(context, z6cVar6);
                        yx8Var.getCheckBox().setIcon(2131232544);
                        qa2Var = yx8Var;
                        i2 = i3;
                        tr5Var = qa2Var;
                        break;
                }
                return jz6.h(tr5Var, tr5Var, i2, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    m5bVar = new m4c(context2);
                                } else {
                                    m5bVar = new g48(context2);
                                }
                            } else {
                                m5b m5bVar2 = new m5b(context2, null);
                                m5bVar2.setCallback(new uq2(this, (byte) 15));
                                m5bVar = m5bVar2;
                            }
                        } else {
                            m5bVar = new tr5(context2);
                        }
                    } else {
                        m5bVar = new qua(context2, (hd9) null);
                    }
                } else {
                    a4c a4cVar2 = new a4c(context2);
                    a4cVar2.d(d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
                    a4cVar2.setTypeface(cn.o());
                    a4cVar2.setHeight(56);
                    m5bVar = a4cVar2;
                }
                return jz6.h(m5bVar, m5bVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        quaVar = new w3c(context3);
                                    } else {
                                        quaVar = new g48(context3);
                                    }
                                } else {
                                    quaVar = new m4c(context3);
                                }
                            } else {
                                quaVar = new a4c(context3);
                            }
                        } else {
                            quaVar = new tr5(context3, 22);
                        }
                    } else {
                        quaVar = new u5c(context3);
                    }
                } else {
                    quaVar = new qua(context3, (hd9) null);
                }
                return jz6.h(quaVar, quaVar, -1, -2);
            case 3:
                return new vo9(new xo4((ap4) obj, (Context) obj2));
            case 4:
                b01 b01Var = new b01(0, null, (Activity) obj2);
                b01Var.setBackground(null);
                b01Var.setLayoutParams(new ho9(-1, -2));
                return new vo9(b01Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = k09.F(k09.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new oe(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(cn.M(16.0f));
                        dga dgaVar = new dga(launchActivity);
                        frameLayout3.a = dgaVar;
                        dgaVar.setReportChanges(true);
                        dgaVar.setDelegate(new mo4((Object) frameLayout3, (byte) 2));
                        dgaVar.setImportantForAccessibility(2);
                        frameLayout3.addView(dgaVar, eff.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new tr5(launchActivity);
                }
                frameLayout.setLayoutParams(new ho9(-1, -2));
                return new vo9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                h4cVar = new m4c(context4);
                            } else {
                                View u5cVar = new u5c(context4);
                                f8c.h(d7c.X5, null, u5cVar);
                                h4cVar = u5cVar;
                            }
                        } else {
                            h4cVar = new qua(context4, (hd9) null);
                        }
                    } else {
                        h4c h4cVar2 = new h4c(context4);
                        h4cVar2.setMultilineDetail(true);
                        f8c.h(d7c.X5, null, h4cVar2);
                        h4cVar = h4cVar2;
                    }
                } else {
                    View tr5Var3 = new tr5(context4);
                    f8c.h(d7c.X5, null, tr5Var3);
                    h4cVar = tr5Var3;
                }
                return jz6.h(h4cVar, h4cVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    z6cVar = ((e) notificationsSettingsActivity).resourceProvider;
                    tr5Var2 = new tr5(context5, z6cVar);
                } else if (i == 1) {
                    z6cVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    tr5Var2 = new a4c(context5, z6cVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        z6cVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        tr5Var2 = new g48(21, 64, z6cVar3, (Context) obj2, true);
                    } else if (i != 4) {
                        if (i != 5) {
                            z6cVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            tr5Var2 = new m4c(context5, z6cVar5);
                        } else {
                            z6cVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            tr5Var2 = new u5c(0, z6cVar4, context5);
                        }
                    } else {
                        tr5Var2 = new qua(context5, (hd9) null);
                    }
                } else {
                    tr5Var2 = new h4c(context5);
                }
                return new vo9(tr5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                a4cVar = new m4c(context6);
                            } else {
                                a4cVar = new me8(context6);
                                a4cVar.setTag(-33024);
                            }
                        } else {
                            a4cVar = new tr5(context6);
                        }
                    } else {
                        a4cVar = new u5c(context6);
                    }
                } else {
                    a4cVar = new a4c(context6);
                }
                return new vo9(a4cVar);
            case 9:
                Context context7 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context7);
                frameLayout4.e = new Paint();
                frameLayout4.b = new b17[4];
                frameLayout4.a = new hp8[4];
                while (i4 < 4) {
                    frameLayout4.a[i4] = new hp8((jp8) frameLayout4, context7);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new tw6(frameLayout4, (byte) 21));
                    i4++;
                }
                frameLayout4.setDelegate(new dc8(this, (byte) 7));
                return new vo9(frameLayout4);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    z6c z6cVar7 = ((xo8) obj).M0;
                    ?? frameLayout5 = new FrameLayout(context8);
                    frameLayout5.e = new vj7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, eff.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    frameLayout5.b = textView3;
                    f8c.X(textView3, d7c.ig, z6cVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, eff.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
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
                    frameLayout5.addView(view, eff.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new dc8(this, (byte) 8));
                    go8Var = frameLayout5;
                } else {
                    go8 go8Var2 = new go8(context8);
                    go8Var2.setOnClickListener(new tw6(this, (byte) 19));
                    go8Var = go8Var2;
                }
                return new vo9(go8Var);
            case 11:
                gp8 gp8Var = (gp8) obj;
                boolean z2 = gp8Var.v0;
                Context context9 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                bw3 bw3Var = new bw3(context9, null);
                                bw3Var.setForceDarkTheme(z2);
                                w3cVar = bw3Var;
                            } else {
                                w3c w3cVar2 = new w3c(23, context9, true);
                                w3cVar2.setLayoutParams(new ho9(-1, -2));
                                w3cVar = w3cVar2;
                                if (z2) {
                                    f8c.W(w3cVar2.a, gp8Var.z0, null);
                                    f8c.s(w3cVar2.e, d7c.ah, null, PorterDuff.Mode.MULTIPLY);
                                    w3cVar = w3cVar2;
                                }
                            }
                        } else {
                            w3cVar = new zwa(1, null, context9);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context9);
                        frameLayout6.setLayoutParams(new ho9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, eff.c(-1.0f, -1));
                        w3cVar = frameLayout6;
                    }
                } else {
                    yn8 yn8Var = new yn8(context9, null);
                    yn8Var.setDelegate(new dp8(this));
                    FrameLayout checkFrame = yn8Var.getCheckFrame();
                    if (gp8Var.X != 0) {
                        i4 = 8;
                    }
                    checkFrame.setVisibility(i4);
                    w3cVar = yn8Var;
                }
                return new vo9(w3cVar);
            case 12:
                Context context10 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context10);
                frameLayout7.setWillNotDraw(false);
                yg0 yg0Var = new yg0(context10);
                frameLayout7.a = yg0Var;
                yg0Var.setRoundRadius(cn.M(4.0f));
                frameLayout7.addView(yg0Var, eff.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context10);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, eff.e(42, 42, 53));
                kp8 kp8Var = new kp8(context10);
                frameLayout7.e = kp8Var;
                kp8Var.setWillNotDraw(false);
                kp8Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
                frameLayout7.addView(kp8Var, eff.e(-1, 16, 83));
                kp8Var.addView(pl4.l(context10, 2131231472), eff.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                kp8Var.addView(textView4, eff.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                dl2 dl2Var2 = new dl2(24, null, context10);
                frameLayout7.c = dl2Var2;
                dl2Var2.setDrawBackgroundAsArc(11);
                dl2Var2.b(d7c.Q9, d7c.R9, d7c.P9);
                frameLayout7.addView(dl2Var2, eff.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                dl2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new tw6(this, (byte) 23));
                return new vo9(frameLayout7);
            case 13:
                Context context11 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        quaVar2 = new ae9((ProxyListActivity) obj, context11);
                                        f8c.h(d7c.X5, null, quaVar2);
                                    } else {
                                        quaVar2 = new m5b(context11, null);
                                        f8c.h(d7c.X5, null, quaVar2);
                                    }
                                } else {
                                    quaVar2 = new m4c(context11);
                                }
                            } else {
                                quaVar2 = new a4c(context11);
                                f8c.h(d7c.X5, null, quaVar2);
                            }
                        } else {
                            quaVar2 = new tr5(context11);
                            f8c.h(d7c.X5, null, quaVar2);
                        }
                    } else {
                        quaVar2 = new u5c(context11);
                        f8c.h(d7c.X5, null, quaVar2);
                    }
                } else {
                    quaVar2 = new qua(context11, (hd9) null);
                }
                return jz6.h(quaVar2, quaVar2, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                x1b x1bVar = (x1b) obj;
                if (i != 0) {
                    FrameLayout s79Var = new s79(context12, (byte) 7);
                    s79Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    x1bVar.n1 = textView5;
                    f8c.X(textView5, d7c.D5, x1bVar.K0);
                    x1bVar.n1.setTextSize(1, 14.0f);
                    x1bVar.n1.setGravity(17);
                    x1bVar.n1.setPadding(0, 0, 0, cn.M(8.0f));
                    s79Var.addView(x1bVar.n1, eff.c(40.0f, -1));
                    frameLayout2 = s79Var;
                } else {
                    frameLayout2 = new u1b(54, x1bVar.K0, context12, false);
                }
                return new vo9(frameLayout2);
            case 15:
                return new vo9(new byb((cyb) obj, ((cyb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                if (i == 0) {
                    zn6Var = new am3(context13, false);
                } else {
                    zn6Var = new zn6(context13);
                }
                zn6Var.setLayoutParams(new ho9(-1, -2));
                return new vo9(zn6Var);
            default:
                return new vo9(new l4d((n4d) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(vo9 vo9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                ta2 ta2Var = (ta2) obj;
                jx8 jx8Var = ta2Var.C1;
                boolean z = ta2Var.M;
                int i3 = vo9Var.f;
                View view = vo9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    ay8 ay8Var = (ay8) view;
                    ay8Var.setTag(1);
                    CharSequence charSequence2 = ta2Var.f0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743500;
                    } else {
                        i2 = 2131746012;
                    }
                    ay8Var.o(charSequence, uo6.M0(i2, null), true);
                    ay8Var.setTag(null);
                    ta2Var.x0(vo9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    ay8 ay8Var2 = (ay8) view;
                    ay8Var2.setTag(1);
                    CharSequence charSequence3 = ta2Var.g0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    ay8Var2.o(charSequence, uo6.M0(2131746013, null), false);
                    ay8Var2.setTag(null);
                    ay8Var2.e.a(jx8Var.b(-2), false);
                    ta2Var.x0(vo9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = vo9Var.b();
                    ay8 ay8Var3 = (ay8) view;
                    ay8Var3.setTag(1);
                    ay8Var3.a.a(ta2Var.q0, false);
                    int i4 = b2 - ta2Var.I0;
                    CharSequence charSequence4 = ta2Var.c0[i4];
                    if (z) {
                        i = 2131743502;
                    } else {
                        i = 2131747339;
                    }
                    ay8Var3.o(charSequence4, uo6.M0(i, null), true);
                    ay8Var3.setTag(null);
                    if (ta2Var.z0 == b2) {
                        EditTextBoldCursor textView = ay8Var3.getTextView();
                        textView.requestFocus();
                        ta2Var.d.v(textView);
                        ta2Var.z0 = -1;
                    }
                    if (!z) {
                        ay8Var3.e.a(jx8Var.b(i4), false);
                    }
                    ta2Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    ay8 ay8Var4 = (ay8) view;
                    ay8Var4.setTag(1);
                    CharSequence charSequence5 = ta2Var.h0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    ay8Var4.o(charSequence, uo6.M0(2131754467, null), false);
                    ay8Var4.setTag(null);
                    if (!z) {
                        ay8Var4.e.a(jx8Var.b(-3), false);
                    }
                    ta2Var.x0(vo9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (vo9Var.f == 3) {
                    a4c a4cVar = (a4c) vo9Var.a;
                    int b3 = vo9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.I) {
                        a4cVar.setChecked(xwa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        a4cVar.setChecked(xwa.v0);
                        return;
                    } else if (b3 == dataSettingsActivity.J) {
                        a4cVar.setChecked(xwa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        a4cVar.setChecked(xwa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.N) {
                        boolean z2 = xwa.a;
                        a4cVar.setChecked(ml6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.O) {
                        boolean z3 = xwa.a;
                        a4cVar.setChecked(ml6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (vo9Var.f == 3) {
                    a4c a4cVar2 = (a4c) vo9Var.a;
                    int b4 = vo9Var.b();
                    if (b4 == ProxyListActivity.h0(proxyListActivity)) {
                        a4cVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        a4cVar2.setChecked(xwa.W0);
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
    public final void z(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                ta2 ta2Var = (ta2) this.e;
                int i = vo9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((ay8) vo9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (ta2Var.a0) {
                            ka2 ka2Var = ta2Var.R;
                            if (ka2Var != null) {
                                ka2Var.f();
                            }
                            ta2Var.n0(true);
                        }
                        ta2Var.v1 = null;
                        textView.clearFocus();
                        ta2Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ra2(fu4 fu4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = fu4Var;
        this.d = launchActivity;
    }

    public ra2(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public ra2(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
