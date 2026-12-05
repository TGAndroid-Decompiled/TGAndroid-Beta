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
public final class q30 extends sd9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public q30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        hh3 hh3Var = new hh3();
        hh3Var.a = ag6.M0(2131743765, null);
        hh3Var.b = ag6.M0(2131743757, null);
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
        hh3Var2.a = ag6.M0(2131743764, null);
        hh3Var2.b = ag6.M0(2131743756, null);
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
        hh3Var3.a = ag6.M0(2131743763, null);
        hh3Var3.b = ag6.M0(2131743755, null);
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
        hh3Var4.a = ag6.M0(2131743762, null);
        hh3Var4.b = ag6.M0(2131743754, null);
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
        hh3Var5.a = ag6.M0(2131743761, null);
        hh3Var5.b = ag6.M0(2131743753, null);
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
        hh3Var6.a = ag6.M0(2131743760, null);
        hh3Var6.b = ag6.M0(2131743752, null);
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
        hh3Var7.a = ag6.M0(2131743759, null);
        hh3Var7.b = ag6.M0(2131743751, null);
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
        hh3Var8.a = ag6.M0(2131743758, null);
        hh3Var8.b = ag6.M0(2131743750, null);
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

    private final void G(defpackage.ue9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.G(ue9, int):void");
    }

    private final void H(ue9 ue9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            z48 z48Var = (z48) view;
                            z48Var.a.f(2131624322, 100, 100, null);
                            z48Var.a.d();
                            return;
                        }
                        return;
                    }
                    pj5 pj5Var = (pj5) view;
                    pj5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        pj5Var.setText(ag6.M0(2131745515, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        pj5Var.setText(ag6.M0(2131742670, null));
                        return;
                    } else {
                        return;
                    }
                }
                tsb tsbVar = (tsb) view;
                if (i == passcodeActivity.H) {
                    tsbVar.setText(ag6.M0(2131747329, null));
                    tsbVar.setBackground(null);
                    tsbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    tsbVar.setText(ag6.M0(2131753782, null));
                    ya6 textView = tsbVar.getTextView();
                    if (ag6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    tsbVar.setText(ag6.M0(2131742669, null));
                    ya6 textView2 = tsbVar.getTextView();
                    if (ag6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    tsbVar.setText(ag6.M0(2131745514, null));
                    ya6 textView3 = tsbVar.getTextView();
                    if (ag6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            bub bubVar = (bub) view;
            if (i == PasscodeActivity.a0(passcodeActivity)) {
                bubVar.b(ag6.M0(2131752517, null), true);
                if (tla.q.isEmpty()) {
                    int i4 = lvb.E6;
                    bubVar.setTag(Integer.valueOf(i4));
                    jwb.X(bubVar.getTextView(), i4, null);
                    return;
                }
                int i5 = lvb.G6;
                bubVar.setTag(Integer.valueOf(i5));
                jwb.X(bubVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Z(passcodeActivity)) {
                int i6 = tla.w;
                if (i6 == 0) {
                    a0 = ag6.a0("AutoLockDisabled", null, 2131753784, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = ag6.a0("AutoLockInTime", null, 2131753783, ag6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = ag6.a0("AutoLockInTime", null, 2131753783, ag6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = ag6.a0("AutoLockInTime", null, 2131753783, ag6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                bubVar.c(ag6.M0(2131753785, null), a0, false, true);
                int i7 = lvb.G6;
                bubVar.setTag(Integer.valueOf(i7));
                jwb.X(bubVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.b0(passcodeActivity)) {
                bubVar.b(ag6.M0(2131751390, null), false);
                int i8 = lvb.q7;
                bubVar.setTag(Integer.valueOf(i8));
                jwb.X(bubVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        hsb hsbVar = (hsb) view;
        if (i == PasscodeActivity.c0(passcodeActivity)) {
            hsbVar.f(ag6.M0(2131743469, null), tla.B, false);
        } else if (i == passcodeActivity.O) {
            hsbVar.f(ag6.M0(2131745513, null), tla.y, false);
        } else if (i == passcodeActivity.L) {
            String M0 = ag6.M0(2131742758, null);
            if (!c.D(PasscodeActivity.j0(passcodeActivity)).e() || !c.D(PasscodeActivity.k0(passcodeActivity)).U()) {
                z = false;
            }
            hsbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            hsbVar.f(ag6.M0(2131742757, null), c.D(PasscodeActivity.l0(passcodeActivity)).V(), false);
        }
    }

    private final void I(ue9 ue9Var, int i) {
        kf8 kf8Var = (kf8) this.e;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                te8 te8Var = (te8) view;
                te8Var.setTag(Integer.valueOf(i));
                if (i == kf8Var.E) {
                    te8Var.a(kf8Var.O, ag6.M0(2131743708, null));
                    return;
                } else if (i == kf8Var.F) {
                    te8Var.a(kf8Var.P, ag6.M0(2131743709, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        ve8 ve8Var = (ve8) view;
        ve8Var.setTag(Integer.valueOf(i));
        if (i == kf8Var.b) {
            ve8Var.a(ag6.M0(2131751083, null), 0, kf8Var.H);
        } else if (i == kf8Var.r) {
            ve8Var.a(ag6.M0(2131749048, null), -100, kf8Var.Q);
        } else if (i == kf8Var.d) {
            ve8Var.a(ag6.M0(2131751726, null), -100, kf8Var.J);
        } else if (i == kf8Var.c) {
            ve8Var.a(ag6.M0(2131750814, null), -100, kf8Var.I);
        } else if (i == kf8Var.f) {
            ve8Var.a(ag6.M0(2131742448, null), -100, kf8Var.K);
        } else if (i == kf8Var.e) {
            ve8Var.a(ag6.M0(2131745619, null), -100, kf8Var.L);
        } else if (i == kf8Var.w) {
            ve8Var.a(ag6.M0(2131743117, null), 0, kf8Var.S);
        } else if (i == kf8Var.s) {
            ve8Var.a(ag6.M0(2131745137, null), -100, kf8Var.R);
        } else if (i == kf8Var.x) {
            ve8Var.a(ag6.M0(2131749287, null), 0, kf8Var.T);
        } else if (i == kf8Var.y) {
            ve8Var.a(ag6.M0(2131745039, null), 0, kf8Var.V);
        } else if (i == kf8Var.h) {
            ve8Var.a(ag6.M0(2131750803, null), 0, kf8Var.M);
        } else if (i == kf8Var.n) {
            ve8Var.a(ag6.M0(2131744965, null), 0, kf8Var.N);
        }
    }

    private final void J(ue9 ue9Var, int i) {
        boolean Q0;
        boolean z;
        sf8 sf8Var = (sf8) this.e;
        ms6 ms6Var = sf8Var.K;
        ArrayList arrayList = sf8Var.n;
        ArrayList arrayList2 = sf8Var.c;
        HashMap hashMap = sf8Var.b;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        dsb dsbVar = (dsb) view;
                        if (i < arrayList.size()) {
                            dsbVar.o(2131232335, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            dsbVar.o(2131232102, ag6.M0(2131752024, null), false);
                            return;
                        }
                    }
                    return;
                }
                ws6 ws6Var = (ws6) ms6Var.e.get(i);
                vla vlaVar = (vla) view;
                vlaVar.setPhotoEntry(ws6Var);
                vlaVar.b(hashMap.containsKey(Integer.valueOf(ws6Var.C)), false);
                vlaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = sf8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        le8 le8Var = (le8) view;
        le8Var.setItemSize(sf8Var.S);
        bf0 imageView = le8Var.getImageView();
        le8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (ms6Var != null) {
            ws6 ws6Var2 = (ws6) ms6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            le8Var.e(ws6Var2, z, true, false, false);
            int i5 = ws6Var2.C;
            if (sf8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            le8Var.c(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(ws6Var2.I);
        } else {
            at6 at6Var = (at6) sf8Var.f.get(i);
            le8Var.f(at6Var);
            le8Var.getVideoInfoContainer().setVisibility(4);
            if (sf8Var.e) {
                i3 = arrayList2.indexOf(at6Var.B);
            }
            le8Var.c(i3, hashMap.containsKey(at6Var.B), false);
            Q0 = PhotoViewer.Q0(at6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        le8Var.getCheckBox().setVisibility((sf8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(ue9 ue9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        xf8 xf8Var = (xf8) ue9Var.a;
        int M = pl.M(85.0f);
        if (i != 0) {
            i2 = pl.M(6.0f);
        } else {
            i2 = 0;
        }
        xf8Var.f = M;
        di2 di2Var = xf8Var.c;
        bf0 bf0Var = xf8Var.a;
        wf8 wf8Var = xf8Var.e;
        xf8Var.h = i2;
        ((FrameLayout.LayoutParams) xf8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) bf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) wf8Var.getLayoutParams()).rightMargin = i2;
        bf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof ws6) {
            ws6 ws6Var = (ws6) obj;
            int i3 = ws6Var.C;
            xf8Var.setTag(ws6Var);
            wf8Var.setVisibility(4);
            String str = ws6Var.c;
            if (str != null) {
                bf0Var.p(str, null, context.getResources().getDrawable(2131232474));
            } else if (ws6Var.I != null) {
                bf0Var.s(ws6Var.J, ws6Var.K, true);
                if (ws6Var.b && !ws6Var.d()) {
                    wf8Var.setVisibility(0);
                    xf8Var.d.setText(pl.h0(ws6Var.E, false, false));
                    bf0Var.p("vthumb://" + i3 + ":" + ws6Var.I, null, context.getResources().getDrawable(2131232474));
                } else {
                    StringBuilder l = io9.l(i3, "thumb://", ":");
                    l.append(ws6Var.I);
                    bf0Var.p(l.toString(), null, context.getResources().getDrawable(2131232474));
                }
            } else {
                bf0Var.setImageResource(2131232474);
            }
            di2Var.a.f(-1, true, false);
            di2Var.setVisibility(0);
        } else if (obj instanceof at6) {
            at6 at6Var = (at6) obj;
            xf8Var.setTag(at6Var);
            xf8Var.setImage(at6Var);
            wf8Var.setVisibility(4);
            di2Var.a.f(-1, true, false);
            di2Var.setVisibility(0);
        }
    }

    private final void L(ue9 ue9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                bub bubVar = (bub) view;
                jwb.X(bubVar.getTextView(), lvb.G6, null);
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M0 = ag6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    bubVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    jwb.X(bubVar.getTextView(), lvb.p7, null);
                    bubVar.b(ag6.M0(2131751537, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                pj5 pj5Var = (pj5) view;
                if (i == proxyListActivity.h) {
                    pj5Var.setText(ag6.M0(2131746279, null));
                    return;
                }
                return;
            case 3:
                hsb hsbVar = (hsb) view;
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M02 = ag6.M0(2131743379, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    hsbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    hsbVar.f(ag6.M0(2131743381, null), tla.V0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                tsb tsbVar = (tsb) view;
                if (i == proxyListActivity.y) {
                    tsbVar.setText(ag6.M0(2131746277, null));
                    return;
                }
                return;
            case 5:
                z39 z39Var = (z39) view;
                sla slaVar = (sla) arrayList2.get(i - proxyListActivity.n);
                z39Var.setProxy(slaVar);
                if (tla.w1 == slaVar) {
                    z = true;
                } else {
                    z = false;
                }
                z39Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                z39Var.h = contains;
                z39Var.f.a(contains, false);
                z39Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    eua euaVar = (eua) view;
                    ArrayList arrayList3 = new ArrayList(a49.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = ag6.a0(null, null, 2131746276, arrayList3.get(i3));
                    }
                    euaVar.setCallback(new ab8((byte) 14));
                    euaVar.b(tla.W0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(ue9 ue9Var, int i) {
        TextView textView;
        ara araVar = (ara) this.e;
        int i2 = ue9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = araVar.k1) != null) {
                textView.setText(ag6.a0("SharingLiveLocationTitle", null, 2131745064, ag6.G(uh6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((xqa) ue9Var.a).setDialog(ara.y0(i - 1));
    }

    private final void N(ue9 ue9Var, int i) {
        String str;
        imb imbVar = (imb) ue9Var.a;
        jmb jmbVar = (jmb) this.d;
        ArrayList arrayList = jmbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((ow6) arrayList.get(i)).a;
        }
        int direction = jmbVar.getDirection();
        int i2 = imb.h;
        imbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = imbVar.b;
                if (!(drawable instanceof em) || ((em) drawable).h() != parseLong) {
                    imbVar.setImageDrawable(em.m(nic.t0, parseLong, null, imbVar.f.d()));
                }
            } catch (Exception unused) {
                imbVar.setImageDrawable(null);
            }
        } else {
            imbVar.setImageDrawable(ux3.f(str));
        }
        if (imbVar.d != direction) {
            imbVar.d = direction;
            imbVar.requestLayout();
        }
    }

    private final void O(ue9 ue9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ue9Var.f == 0) {
            mh3 mh3Var = (mh3) ue9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            mh3Var.t2 = z;
            mh3Var.setDialog((hh3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = ue9Var.b();
                if (b2 != 1 && (!MediaController.v0(bw9.Z((bw9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = ue9Var.b();
                o82 o82Var = (o82) obj;
                if (b3 != o82Var.G0 && b3 != o82Var.S0 && b3 != o82Var.N0 && b3 != o82Var.R0 && b3 != o82Var.O0 && b3 != o82Var.T0 && b3 != o82Var.P0 && b3 != o82Var.Q0 && b3 != o82Var.U0 && b3 != o82Var.V0 && b3 != o82Var.Z0.b && b3 != o82Var.Y0.b && b3 != o82Var.X0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = ue9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.e0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = ue9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.f0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.a0(dataSettingsActivity) && b5 != DataSettingsActivity.Z(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != DataSettingsActivity.e0(dataSettingsActivity) && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.b0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (xq8.G(3)[ue9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = ue9Var.b();
                gm6 gm6Var = (gm6) obj;
                if (b6 != gm6Var.c && b6 != gm6Var.d && b6 != gm6Var.e && b6 != gm6Var.f && b6 != gm6Var.h && b6 != gm6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = ue9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = ue9Var.b();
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
                sf8 sf8Var = (sf8) obj;
                if (sf8Var.K == null) {
                    if (TextUtils.isEmpty(sf8Var.w)) {
                        if (ue9Var.f != 3) {
                            return false;
                        }
                    } else if (ue9Var.b() >= sf8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = ue9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.a0(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.Z(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (ue9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (ue9Var.f == 1) {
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
        boolean M = ProxyListActivity.b0(proxyListActivity).M();
        if (size > 0) {
            ProxyListActivity.c0(proxyListActivity).Y(size, M);
            if (!M) {
                ProxyListActivity.d0(proxyListActivity).f0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (M) {
            ProxyListActivity.e0(proxyListActivity).L();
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
            sla slaVar = (sla) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(slaVar)) {
                arrayList.remove(slaVar);
            } else {
                arrayList.add(slaVar);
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
                return ((kj4) obj).h.size();
            case 5:
                int size = ((gk4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((no4) obj).F.size();
            case 7:
                return ((gm6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                ee8 ee8Var = (ee8) obj;
                ArrayList arrayList = ee8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / ee8Var.n);
            case 11:
                return ((kf8) obj).G;
            case 12:
                sf8 sf8Var = (sf8) obj;
                ArrayList arrayList2 = sf8Var.n;
                ArrayList arrayList3 = sf8Var.f;
                ms6 ms6Var = sf8Var.K;
                if (ms6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(sf8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!sf8Var.s ? 1 : 0);
                }
                return ms6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                oj8 oj8Var = photoViewer.d;
                if (oj8Var == null || oj8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return uh6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((jmb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((lqc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((kj4) obj).m0.get(i);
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
                    return ((sla) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((jmb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((ow6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((iqc) ((lqc) obj).h.get(i)).a;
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
                return xq8.F(((fo4) ((no4) obj).F.get(i)).b);
            case 7:
                gm6 gm6Var = (gm6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == gm6Var.c || i == gm6Var.d || i == gm6Var.e || i == gm6Var.f || i == gm6Var.h) {
                    return 1;
                }
                if (i == gm6Var.n) {
                    return 2;
                }
                if (i != gm6Var.r) {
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
                kf8 kf8Var = (kf8) obj;
                if (i == kf8Var.E || i == kf8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                sf8 sf8Var = (sf8) obj;
                ArrayList arrayList = sf8Var.f;
                if (sf8Var.Z) {
                    return 2;
                }
                if (sf8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == sf8Var.n.size()) {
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
    public final void t(defpackage.ue9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.t(ue9, int):void");
    }

    @Override
    public final void w(ue9 ue9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = ue9Var.f;
                View view = ue9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    z39 z39Var = (z39) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != z39Var.h) {
                        z39Var.h = contains;
                        z39Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        z39Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (ue9Var.f == 3 && list.contains(0)) {
                    hsb hsbVar = (hsb) view;
                    if (i == ProxyListActivity.a0(proxyListActivity)) {
                        hsbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        hsbVar.setChecked(tla.V0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(ue9Var, i);
                    return;
                }
            default:
                super.w(ue9Var, i, list);
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        bub bubVar;
        int i2;
        m82 pj5Var;
        eua euaVar;
        View mjaVar;
        FrameLayout frameLayout;
        osb osbVar;
        View pj5Var2;
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        hvb hvbVar4;
        hvb hvbVar5;
        View hsbVar;
        te8 te8Var;
        dsb dsbVar;
        View mjaVar2;
        FrameLayout frameLayout2;
        View ff6Var;
        byte b = this.c;
        int i3 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    bubVar = new pj5(context);
                } else if (i == 1) {
                    bubVar = new hsb(context);
                } else if (i == 2) {
                    bub bubVar2 = new bub(context);
                    bubVar2.setCanDisable(true);
                    bubVar = bubVar2;
                } else {
                    bubVar = new tsb(context);
                }
                bubVar.setLayoutParams(new ge9(-1, -2));
                return new ue9(bubVar);
            case 1:
                Context context2 = (Context) obj2;
                o82 o82Var = (o82) obj;
                boolean z = o82Var.J;
                hvb hvbVar6 = o82Var.c;
                switch (i) {
                    case 0:
                        i2 = -1;
                        pj5Var = new pj5((Context) obj2, lvb.L6, 21, 15, false, o82Var.c);
                        break;
                    case 1:
                        i2 = -1;
                        View mjaVar3 = new mja(context2, (io9) null);
                        new qo2(new ColorDrawable(lvb.v0(lvb.a7, hvbVar6)), lvb.W0(context2, 2131231235, lvb.b7)).x = true;
                        pj5Var = mjaVar3;
                        break;
                    case 2:
                        i2 = -1;
                        pj5Var = new tsb(context2, hvbVar6);
                        break;
                    case 3:
                        i2 = -1;
                        pj5Var = new dsb(context2, hvbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -1;
                        j82 j82Var = new j82(this, (Context) obj2, o82Var.U ? 1 : 0, o82Var.c, i);
                        if (i == 11 && !z) {
                            j82Var.setTextRight(98);
                            j82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final q30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    q30 q30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((o82) q30Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((o82) q30Var.e).s0(-3);
                                            return;
                                        default:
                                            ((o82) q30Var.e).l0(view, (mo8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        j82Var.e();
                        j82Var.setIconsColor(lvb.o7);
                        j82Var.c(new k82(this, j82Var, i));
                        pj5Var = j82Var;
                        break;
                    case 5:
                    default:
                        i2 = -1;
                        m82 m82Var = new m82(this, (Context) obj2, o82Var.U ? 1 : 0, new View.OnClickListener(this) {
                            public final q30 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                q30 q30Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((o82) q30Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((o82) q30Var.e).s0(-3);
                                        return;
                                    default:
                                        ((o82) q30Var.e).l0(view, (mo8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, o82Var.c);
                        if (!z) {
                            m82Var.setTextRight(140);
                            m82Var.b().setOnClickListener(new sc1(this, m82Var, (byte) 12));
                        }
                        int i4 = lvb.o7;
                        m82Var.setIconsColor(i4);
                        di2 di2Var = m82Var.r;
                        if (di2Var != null) {
                            di2Var.getCheckBoxBase().i(pl.M(6.0f));
                            CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
                            float f = m82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        m82Var.getCheckBox().b(-1, i4, lvb.k7);
                        m82Var.c(new qz(this, m82Var, (byte) 2));
                        m82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = m82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new qf(this, m82Var, (byte) 2));
                        textView.setOnKeyListener(new x6(m82Var, (byte) 2));
                        pj5Var = m82Var;
                        break;
                    case 6:
                        i2 = -1;
                        pj5Var = new hsb(context2, hvbVar6);
                        break;
                    case 7:
                        i2 = -1;
                        l82 l82Var = new l82(this, context2, o82Var.U ? 1 : 0);
                        l82Var.e();
                        if (!z) {
                            l82Var.setTextRight(98);
                            l82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final q30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    q30 q30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((o82) q30Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((o82) q30Var.e).s0(-3);
                                            return;
                                        default:
                                            ((o82) q30Var.e).l0(view, (mo8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        l82Var.setIconsColor(lvb.o7);
                        l82Var.c(new qz(this, l82Var, (byte) 1));
                        pj5Var = l82Var;
                        break;
                    case 8:
                        i2 = -1;
                        View h82Var = new h82(context2, (byte) 0);
                        h82Var.setTag(-33024);
                        pj5Var = h82Var;
                        break;
                    case 9:
                        i2 = -1;
                        View tbVar = new tb((byte) 6, context2, this);
                        tbVar.setTag(-33024);
                        pj5Var = tbVar;
                        break;
                    case 10:
                        i2 = -1;
                        ko8 ko8Var = new ko8(context2, hvbVar6);
                        ko8Var.getCheckBox().setIcon(2131232537);
                        pj5Var = ko8Var;
                        break;
                }
                return wx6.h(pj5Var, pj5Var, i2, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    euaVar = new tsb(context3);
                                } else {
                                    euaVar = new cv7(context3);
                                }
                            } else {
                                eua euaVar2 = new eua(context3, null);
                                euaVar2.setCallback(new dv2(this, (byte) 14));
                                euaVar = euaVar2;
                            }
                        } else {
                            euaVar = new pj5(context3);
                        }
                    } else {
                        euaVar = new mja(context3, (io9) null);
                    }
                } else {
                    hsb hsbVar2 = new hsb(context3);
                    hsbVar2.d(lvb.g6, lvb.O6, lvb.P6, lvb.Q6, lvb.R6);
                    hsbVar2.setTypeface(pl.o());
                    hsbVar2.setHeight(56);
                    euaVar = hsbVar2;
                }
                return wx6.h(euaVar, euaVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        mjaVar = new dsb(context4);
                                    } else {
                                        mjaVar = new cv7(context4);
                                    }
                                } else {
                                    mjaVar = new tsb(context4);
                                }
                            } else {
                                mjaVar = new hsb(context4);
                            }
                        } else {
                            mjaVar = new pj5(context4, 22);
                        }
                    } else {
                        mjaVar = new bub(context4);
                    }
                } else {
                    mjaVar = new mja(context4, (io9) null);
                }
                return wx6.h(mjaVar, mjaVar, -1, -2);
            case 4:
                return new ue9(new ij4((kj4) obj, (Context) obj2));
            case 5:
                fy0 fy0Var = new fy0(0, null, (Activity) obj2);
                fy0Var.setBackground(null);
                fy0Var.setLayoutParams(new ge9(-1, -2));
                return new ue9(fy0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = xq8.F(xq8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new jd(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(pl.M(16.0f));
                        n5a n5aVar = new n5a(launchActivity);
                        frameLayout3.a = n5aVar;
                        n5aVar.setReportChanges(true);
                        n5aVar.setDelegate(new yi4((Object) frameLayout3, (byte) 2));
                        n5aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(n5aVar, j0f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new pj5(launchActivity);
                }
                frameLayout.setLayoutParams(new ge9(-1, -2));
                return new ue9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                osbVar = new tsb(context5);
                            } else {
                                View bubVar3 = new bub(context5);
                                jwb.h(lvb.d6, null, bubVar3);
                                osbVar = bubVar3;
                            }
                        } else {
                            osbVar = new mja(context5, (io9) null);
                        }
                    } else {
                        osb osbVar2 = new osb(context5);
                        osbVar2.setMultilineDetail(true);
                        jwb.h(lvb.d6, null, osbVar2);
                        osbVar = osbVar2;
                    }
                } else {
                    View pj5Var3 = new pj5(context5);
                    jwb.h(lvb.d6, null, pj5Var3);
                    osbVar = pj5Var3;
                }
                return wx6.h(osbVar, osbVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    hvbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    pj5Var2 = new pj5(context6, hvbVar);
                } else if (i == 1) {
                    hvbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    pj5Var2 = new hsb(context6, hvbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        hvbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        pj5Var2 = new cv7((Context) obj2, 21, 64, true, hvbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            hvbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            pj5Var2 = new tsb(context6, hvbVar5);
                        } else {
                            hvbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            pj5Var2 = new bub(0, hvbVar4, context6);
                        }
                    } else {
                        pj5Var2 = new mja(context6, (io9) null);
                    }
                } else {
                    pj5Var2 = new osb(context6);
                }
                return new ue9(pj5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                hsbVar = new tsb(context7);
                            } else {
                                hsbVar = new z48(context7);
                                hsbVar.setTag(-33024);
                            }
                        } else {
                            hsbVar = new pj5(context7);
                        }
                    } else {
                        hsbVar = new bub(context7);
                    }
                } else {
                    hsbVar = new hsb(context7);
                }
                return new ue9(hsbVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new ms6[4];
                frameLayout4.a = new tf8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    frameLayout4.a[i5] = new tf8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i5]);
                    frameLayout4.a[i5].setVisibility(4);
                    frameLayout4.a[i5].setTag(Integer.valueOf(i5));
                    frameLayout4.a[i5].setOnClickListener(new is7(frameLayout4, (byte) 15));
                }
                frameLayout4.setDelegate(new r58(this, (byte) 3));
                return new ue9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    hvb hvbVar7 = ((kf8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new k97(frameLayout5, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, j0f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    jwb.X(textView3, lvb.qg, hvbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, j0f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context9);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = pl.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, j0f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new r58(this, (byte) 4));
                    te8Var = frameLayout5;
                } else {
                    te8 te8Var2 = new te8(context9);
                    te8Var2.setOnClickListener(new is7(this, (byte) 13));
                    te8Var = te8Var2;
                }
                return new ue9(te8Var);
            case 12:
                sf8 sf8Var = (sf8) obj;
                boolean z2 = sf8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                jr3 jr3Var = new jr3(context10, null);
                                jr3Var.setForceDarkTheme(z2);
                                dsbVar = jr3Var;
                            } else {
                                dsb dsbVar2 = new dsb(23, context10, true);
                                dsbVar2.setLayoutParams(new ge9(-1, -2));
                                dsbVar = dsbVar2;
                                if (z2) {
                                    jwb.W(dsbVar2.a, sf8Var.w0, null);
                                    jwb.s(dsbVar2.e, lvb.ih, null, PorterDuff.Mode.MULTIPLY);
                                    dsbVar = dsbVar2;
                                }
                            }
                        } else {
                            dsbVar = new vla(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new ge9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, j0f.c(-1.0f, -1));
                        dsbVar = frameLayout6;
                    }
                } else {
                    le8 le8Var = new le8(context10, null);
                    le8Var.setDelegate(new pf8(this));
                    FrameLayout checkFrame = le8Var.getCheckFrame();
                    if (sf8Var.U == 0) {
                        i3 = 0;
                    }
                    checkFrame.setVisibility(i3);
                    dsbVar = le8Var;
                }
                return new ue9(dsbVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                bf0 bf0Var = new bf0(context11);
                frameLayout7.a = bf0Var;
                bf0Var.setRoundRadius(pl.M(4.0f));
                frameLayout7.addView(bf0Var, j0f.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, j0f.e(42, 42, 53));
                wf8 wf8Var = new wf8(context11);
                frameLayout7.e = wf8Var;
                wf8Var.setWillNotDraw(false);
                wf8Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
                frameLayout7.addView(wf8Var, j0f.e(-1, 16, 83));
                wf8Var.addView(tg4.k(context11, 2131231469), j0f.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                wf8Var.addView(textView4, j0f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                di2 di2Var2 = new di2(24, null, context11);
                frameLayout7.c = di2Var2;
                di2Var2.setDrawBackgroundAsArc(11);
                di2Var2.b(lvb.W9, lvb.X9, lvb.V9);
                frameLayout7.addView(di2Var2, j0f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                di2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new is7(this, (byte) 17));
                return new ue9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        mjaVar2 = new z39((ProxyListActivity) obj, context12);
                                        jwb.h(lvb.d6, null, mjaVar2);
                                    } else {
                                        mjaVar2 = new eua(context12, null);
                                        jwb.h(lvb.d6, null, mjaVar2);
                                    }
                                } else {
                                    mjaVar2 = new tsb(context12);
                                }
                            } else {
                                mjaVar2 = new hsb(context12);
                                jwb.h(lvb.d6, null, mjaVar2);
                            }
                        } else {
                            mjaVar2 = new pj5(context12);
                            jwb.h(lvb.d6, null, mjaVar2);
                        }
                    } else {
                        mjaVar2 = new bub(context12);
                        jwb.h(lvb.d6, null, mjaVar2);
                    }
                } else {
                    mjaVar2 = new mja(context12, (io9) null);
                }
                return wx6.h(mjaVar2, mjaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                ara araVar = (ara) obj;
                if (i != 0) {
                    FrameLayout yx8Var = new yx8(context13, (byte) 8);
                    yx8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    araVar.k1 = textView5;
                    jwb.X(textView5, lvb.J5, araVar.H0);
                    araVar.k1.setTextSize(1, 14.0f);
                    araVar.k1.setGravity(17);
                    araVar.k1.setPadding(0, 0, 0, pl.M(8.0f));
                    yx8Var.addView(araVar.k1, j0f.c(40.0f, -1));
                    frameLayout2 = yx8Var;
                } else {
                    frameLayout2 = new xqa(54, araVar.H0, context13, false);
                }
                return new ue9(frameLayout2);
            case 16:
                return new ue9(new imb((jmb) obj, ((jmb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    ff6Var = new mh3(context14, false);
                } else {
                    ff6Var = new ff6(context14);
                }
                ff6Var.setLayoutParams(new ge9(-1, -2));
                return new ue9(ff6Var);
            default:
                return new ue9(new jqc((lqc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(ue9 ue9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                o82 o82Var = (o82) obj;
                vn8 vn8Var = o82Var.z1;
                boolean z = o82Var.J;
                int i3 = ue9Var.f;
                View view = ue9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    mo8 mo8Var = (mo8) view;
                    mo8Var.setTag(1);
                    CharSequence charSequence2 = o82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743647;
                    } else {
                        i2 = 2131746122;
                    }
                    mo8Var.o(charSequence, ag6.M0(i2, null), true);
                    mo8Var.setTag(null);
                    o82Var.w0(ue9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    mo8 mo8Var2 = (mo8) view;
                    mo8Var2.setTag(1);
                    CharSequence charSequence3 = o82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    mo8Var2.o(charSequence, ag6.M0(2131746123, null), false);
                    mo8Var2.setTag(null);
                    mo8Var2.e.a(vn8Var.b(-2), false);
                    o82Var.w0(ue9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = ue9Var.b();
                    mo8 mo8Var3 = (mo8) view;
                    mo8Var3.setTag(1);
                    mo8Var3.a.a(o82Var.n0, false);
                    int i4 = b2 - o82Var.F0;
                    CharSequence charSequence4 = o82Var.W[i4];
                    if (z) {
                        i = 2131743649;
                    } else {
                        i = 2131747448;
                    }
                    mo8Var3.o(charSequence4, ag6.M0(i, null), true);
                    mo8Var3.setTag(null);
                    if (o82Var.w0 == b2) {
                        EditTextBoldCursor textView = mo8Var3.getTextView();
                        textView.requestFocus();
                        o82Var.d.v(textView);
                        o82Var.w0 = -1;
                    }
                    if (!z) {
                        mo8Var3.e.a(vn8Var.b(i4), false);
                    }
                    o82Var.w0(b2, view);
                    return;
                } else if (i3 == 7) {
                    mo8 mo8Var4 = (mo8) view;
                    mo8Var4.setTag(1);
                    CharSequence charSequence5 = o82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    mo8Var4.o(charSequence, ag6.M0(2131754467, null), false);
                    mo8Var4.setTag(null);
                    if (!z) {
                        mo8Var4.e.a(vn8Var.b(-3), false);
                    }
                    o82Var.w0(ue9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (ue9Var.f == 3) {
                    hsb hsbVar = (hsb) ue9Var.a;
                    int b3 = ue9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        hsbVar.setChecked(tla.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        hsbVar.setChecked(tla.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        hsbVar.setChecked(tla.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        hsbVar.setChecked(tla.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = tla.a;
                        hsbVar.setChecked(rc6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = tla.a;
                        hsbVar.setChecked(rc6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ue9Var.f == 3) {
                    hsb hsbVar2 = (hsb) ue9Var.a;
                    int b4 = ue9Var.b();
                    if (b4 == ProxyListActivity.a0(proxyListActivity)) {
                        hsbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        hsbVar2.setChecked(tla.V0);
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
    public final void z(ue9 ue9Var) {
        switch (this.c) {
            case 1:
                o82 o82Var = (o82) this.e;
                int i = ue9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((mo8) ue9Var.a).getTextView();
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

    public q30(no4 no4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = no4Var;
        this.d = launchActivity;
    }

    public q30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public q30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
