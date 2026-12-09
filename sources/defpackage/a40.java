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
public final class a40 extends gf9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public a40(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        th3 th3Var = new th3();
        th3Var.a = kh6.M0(2131743757, null);
        th3Var.b = kh6.M0(2131743749, null);
        th3Var.c = (byte) 0;
        th3Var.d = (byte) 0;
        th3Var.e = true;
        th3Var.f = false;
        th3Var.g = (byte) 0;
        th3Var.h = currentTimeMillis;
        th3Var.i = false;
        th3Var.j = false;
        th3Var.k = 2;
        arrayList.add(th3Var);
        th3 th3Var2 = new th3();
        th3Var2.a = kh6.M0(2131743756, null);
        th3Var2.b = kh6.M0(2131743748, null);
        th3Var2.c = (byte) 1;
        th3Var2.d = (byte) 2;
        th3Var2.e = false;
        th3Var2.f = false;
        th3Var2.g = (byte) 0;
        th3Var2.h = currentTimeMillis - 3600;
        th3Var2.i = false;
        th3Var2.j = false;
        th3Var2.k = -1;
        arrayList.add(th3Var2);
        th3 th3Var3 = new th3();
        th3Var3.a = kh6.M0(2131743755, null);
        th3Var3.b = kh6.M0(2131743747, null);
        th3Var3.c = (byte) 2;
        th3Var3.d = (byte) 3;
        th3Var3.e = false;
        th3Var3.f = true;
        th3Var3.g = (byte) 0;
        th3Var3.h = currentTimeMillis - 7200;
        th3Var3.i = false;
        th3Var3.j = true;
        th3Var3.k = -1;
        arrayList.add(th3Var3);
        th3 th3Var4 = new th3();
        th3Var4.a = kh6.M0(2131743754, null);
        th3Var4.b = kh6.M0(2131743746, null);
        th3Var4.c = (byte) 3;
        th3Var4.d = (byte) 0;
        th3Var4.e = false;
        th3Var4.f = false;
        th3Var4.g = (byte) 2;
        th3Var4.h = currentTimeMillis - 10800;
        th3Var4.i = false;
        th3Var4.j = false;
        th3Var4.k = -1;
        arrayList.add(th3Var4);
        th3 th3Var5 = new th3();
        th3Var5.a = kh6.M0(2131743753, null);
        th3Var5.b = kh6.M0(2131743745, null);
        th3Var5.c = (byte) 4;
        th3Var5.d = (byte) 0;
        th3Var5.e = false;
        th3Var5.f = false;
        th3Var5.g = (byte) 1;
        th3Var5.h = currentTimeMillis - 14400;
        th3Var5.i = false;
        th3Var5.j = false;
        th3Var5.k = 2;
        arrayList.add(th3Var5);
        th3 th3Var6 = new th3();
        th3Var6.a = kh6.M0(2131743752, null);
        th3Var6.b = kh6.M0(2131743744, null);
        th3Var6.c = (byte) 5;
        th3Var6.d = (byte) 0;
        th3Var6.e = false;
        th3Var6.f = false;
        th3Var6.g = (byte) 0;
        th3Var6.h = currentTimeMillis - 18000;
        th3Var6.i = false;
        th3Var6.j = false;
        th3Var6.k = -1;
        arrayList.add(th3Var6);
        th3 th3Var7 = new th3();
        th3Var7.a = kh6.M0(2131743751, null);
        th3Var7.b = kh6.M0(2131743743, null);
        th3Var7.c = (byte) 6;
        th3Var7.d = (byte) 0;
        th3Var7.e = false;
        th3Var7.f = false;
        th3Var7.g = (byte) 0;
        th3Var7.h = currentTimeMillis - 21600;
        th3Var7.i = true;
        th3Var7.j = false;
        th3Var7.k = -1;
        arrayList.add(th3Var7);
        th3 th3Var8 = new th3();
        th3Var8.a = kh6.M0(2131743750, null);
        th3Var8.b = kh6.M0(2131743742, null);
        th3Var8.c = (byte) 0;
        th3Var8.d = (byte) 0;
        th3Var8.e = false;
        th3Var8.f = false;
        th3Var8.g = (byte) 0;
        th3Var8.h = currentTimeMillis - 25200;
        th3Var8.i = true;
        th3Var8.j = false;
        th3Var8.k = -1;
        arrayList.add(th3Var8);
    }

    private final void G(defpackage.ig9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a40.G(ig9, int):void");
    }

    private final void H(ig9 ig9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            n68 n68Var = (n68) view;
                            n68Var.a.f(2131624323, 100, 100, null);
                            n68Var.a.d();
                            return;
                        }
                        return;
                    }
                    zk5 zk5Var = (zk5) view;
                    zk5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        zk5Var.setText(kh6.M0(2131745507, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        zk5Var.setText(kh6.M0(2131742662, null));
                        return;
                    } else {
                        return;
                    }
                }
                wtb wtbVar = (wtb) view;
                if (i == passcodeActivity.H) {
                    wtbVar.setText(kh6.M0(2131747321, null));
                    wtbVar.setBackground(null);
                    wtbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    wtbVar.setText(kh6.M0(2131753782, null));
                    ic6 textView = wtbVar.getTextView();
                    if (kh6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    wtbVar.setText(kh6.M0(2131742661, null));
                    ic6 textView2 = wtbVar.getTextView();
                    if (kh6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    wtbVar.setText(kh6.M0(2131745506, null));
                    ic6 textView3 = wtbVar.getTextView();
                    if (kh6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            evb evbVar = (evb) view;
            if (i == PasscodeActivity.a0(passcodeActivity)) {
                evbVar.b(kh6.M0(2131752518, null), true);
                if (bna.r.isEmpty()) {
                    int i4 = nwb.E6;
                    evbVar.setTag(Integer.valueOf(i4));
                    lxb.X(evbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = nwb.G6;
                evbVar.setTag(Integer.valueOf(i5));
                lxb.X(evbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Z(passcodeActivity)) {
                int i6 = bna.x;
                if (i6 == 0) {
                    a0 = kh6.a0("AutoLockDisabled", null, 2131753784, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = kh6.a0("AutoLockInTime", null, 2131753783, kh6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = kh6.a0("AutoLockInTime", null, 2131753783, kh6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                evbVar.c(kh6.M0(2131753785, null), a0, false, true);
                int i7 = nwb.G6;
                evbVar.setTag(Integer.valueOf(i7));
                lxb.X(evbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.b0(passcodeActivity)) {
                evbVar.b(kh6.M0(2131751391, null), false);
                int i8 = nwb.q7;
                evbVar.setTag(Integer.valueOf(i8));
                lxb.X(evbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        ktb ktbVar = (ktb) view;
        if (i == PasscodeActivity.c0(passcodeActivity)) {
            ktbVar.f(kh6.M0(2131743461, null), bna.C, false);
        } else if (i == passcodeActivity.O) {
            ktbVar.f(kh6.M0(2131745505, null), bna.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = kh6.M0(2131742750, null);
            if (!c.D(PasscodeActivity.j0(passcodeActivity)).e() || !c.D(PasscodeActivity.k0(passcodeActivity)).U()) {
                z = false;
            }
            ktbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            ktbVar.f(kh6.M0(2131742749, null), c.D(PasscodeActivity.l0(passcodeActivity)).V(), false);
        }
    }

    private final void I(ig9 ig9Var, int i) {
        wg8 wg8Var = (wg8) this.e;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                fg8 fg8Var = (fg8) view;
                fg8Var.setTag(Integer.valueOf(i));
                if (i == wg8Var.E) {
                    fg8Var.a(wg8Var.O, kh6.M0(2131743700, null));
                    return;
                } else if (i == wg8Var.F) {
                    fg8Var.a(wg8Var.P, kh6.M0(2131743701, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        hg8 hg8Var = (hg8) view;
        hg8Var.setTag(Integer.valueOf(i));
        if (i == wg8Var.b) {
            hg8Var.a(kh6.M0(2131751084, null), 0, wg8Var.H);
        } else if (i == wg8Var.r) {
            hg8Var.a(kh6.M0(2131749040, null), -100, wg8Var.Q);
        } else if (i == wg8Var.d) {
            hg8Var.a(kh6.M0(2131751727, null), -100, wg8Var.J);
        } else if (i == wg8Var.c) {
            hg8Var.a(kh6.M0(2131750815, null), -100, wg8Var.I);
        } else if (i == wg8Var.f) {
            hg8Var.a(kh6.M0(2131742440, null), -100, wg8Var.K);
        } else if (i == wg8Var.e) {
            hg8Var.a(kh6.M0(2131745611, null), -100, wg8Var.L);
        } else if (i == wg8Var.w) {
            hg8Var.a(kh6.M0(2131743109, null), 0, wg8Var.S);
        } else if (i == wg8Var.s) {
            hg8Var.a(kh6.M0(2131745129, null), -100, wg8Var.R);
        } else if (i == wg8Var.x) {
            hg8Var.a(kh6.M0(2131749279, null), 0, wg8Var.T);
        } else if (i == wg8Var.y) {
            hg8Var.a(kh6.M0(2131745031, null), 0, wg8Var.V);
        } else if (i == wg8Var.h) {
            hg8Var.a(kh6.M0(2131750804, null), 0, wg8Var.M);
        } else if (i == wg8Var.n) {
            hg8Var.a(kh6.M0(2131744957, null), 0, wg8Var.N);
        }
    }

    private final void J(ig9 ig9Var, int i) {
        boolean Q0;
        boolean z;
        eh8 eh8Var = (eh8) this.e;
        xt6 xt6Var = eh8Var.K;
        ArrayList arrayList = eh8Var.n;
        ArrayList arrayList2 = eh8Var.c;
        HashMap hashMap = eh8Var.b;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        gtb gtbVar = (gtb) view;
                        if (i < arrayList.size()) {
                            gtbVar.o(2131232337, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            gtbVar.o(2131232104, kh6.M0(2131752025, null), false);
                            return;
                        }
                    }
                    return;
                }
                hu6 hu6Var = (hu6) xt6Var.e.get(i);
                dna dnaVar = (dna) view;
                dnaVar.setPhotoEntry(hu6Var);
                dnaVar.b(hashMap.containsKey(Integer.valueOf(hu6Var.C)), false);
                dnaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = eh8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        xf8 xf8Var = (xf8) view;
        xf8Var.setItemSize(eh8Var.S);
        lf0 imageView = xf8Var.getImageView();
        xf8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (xt6Var != null) {
            hu6 hu6Var2 = (hu6) xt6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            xf8Var.e(hu6Var2, z, true, false, false);
            int i5 = hu6Var2.C;
            if (eh8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            xf8Var.c(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(hu6Var2.I);
        } else {
            lu6 lu6Var = (lu6) eh8Var.f.get(i);
            xf8Var.f(lu6Var);
            xf8Var.getVideoInfoContainer().setVisibility(4);
            if (eh8Var.e) {
                i3 = arrayList2.indexOf(lu6Var.B);
            }
            xf8Var.c(i3, hashMap.containsKey(lu6Var.B), false);
            Q0 = PhotoViewer.Q0(lu6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        xf8Var.getCheckBox().setVisibility((eh8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(ig9 ig9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        jh8 jh8Var = (jh8) ig9Var.a;
        int M = bm.M(85.0f);
        if (i != 0) {
            i2 = bm.M(6.0f);
        } else {
            i2 = 0;
        }
        jh8Var.f = M;
        mi2 mi2Var = jh8Var.c;
        lf0 lf0Var = jh8Var.a;
        ih8 ih8Var = jh8Var.e;
        jh8Var.h = i2;
        ((FrameLayout.LayoutParams) jh8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) lf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) ih8Var.getLayoutParams()).rightMargin = i2;
        lf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof hu6) {
            hu6 hu6Var = (hu6) obj;
            int i3 = hu6Var.C;
            jh8Var.setTag(hu6Var);
            ih8Var.setVisibility(4);
            String str = hu6Var.c;
            if (str != null) {
                lf0Var.p(str, null, context.getResources().getDrawable(2131232476));
            } else if (hu6Var.I != null) {
                lf0Var.s(hu6Var.J, hu6Var.K, true);
                if (hu6Var.b && !hu6Var.d()) {
                    ih8Var.setVisibility(0);
                    jh8Var.d.setText(bm.h0(hu6Var.E, false, false));
                    lf0Var.p("vthumb://" + i3 + ":" + hu6Var.I, null, context.getResources().getDrawable(2131232476));
                } else {
                    StringBuilder m = op9.m(i3, "thumb://", ":");
                    m.append(hu6Var.I);
                    lf0Var.p(m.toString(), null, context.getResources().getDrawable(2131232476));
                }
            } else {
                lf0Var.setImageResource(2131232476);
            }
            mi2Var.a.f(-1, true, false);
            mi2Var.setVisibility(0);
        } else if (obj instanceof lu6) {
            lu6 lu6Var = (lu6) obj;
            jh8Var.setTag(lu6Var);
            jh8Var.setImage(lu6Var);
            ih8Var.setVisibility(4);
            mi2Var.a.f(-1, true, false);
            mi2Var.setVisibility(0);
        }
    }

    private final void L(ig9 ig9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                evb evbVar = (evb) view;
                lxb.X(evbVar.getTextView(), nwb.G6, null);
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M0 = kh6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    evbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    lxb.X(evbVar.getTextView(), nwb.p7, null);
                    evbVar.b(kh6.M0(2131751538, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                zk5 zk5Var = (zk5) view;
                if (i == proxyListActivity.h) {
                    zk5Var.setText(kh6.M0(2131746271, null));
                    return;
                }
                return;
            case 3:
                ktb ktbVar = (ktb) view;
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M02 = kh6.M0(2131743371, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    ktbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    ktbVar.f(kh6.M0(2131743373, null), bna.V0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                wtb wtbVar = (wtb) view;
                if (i == proxyListActivity.y) {
                    wtbVar.setText(kh6.M0(2131746269, null));
                    return;
                }
                return;
            case 5:
                s59 s59Var = (s59) view;
                ana anaVar = (ana) arrayList2.get(i - proxyListActivity.n);
                s59Var.setProxy(anaVar);
                if (bna.w1 == anaVar) {
                    z = true;
                } else {
                    z = false;
                }
                s59Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                s59Var.h = contains;
                s59Var.f.a(contains, false);
                s59Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    kva kvaVar = (kva) view;
                    ArrayList arrayList3 = new ArrayList(t59.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = kh6.a0(null, null, 2131746268, arrayList3.get(i3));
                    }
                    kvaVar.setCallback(new mc8((byte) 13));
                    kvaVar.b(bna.W0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(ig9 ig9Var, int i) {
        TextView textView;
        jsa jsaVar = (jsa) this.e;
        int i2 = ig9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = jsaVar.k1) != null) {
                textView.setText(kh6.a0("SharingLiveLocationTitle", null, 2131745056, kh6.G(ej6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((gsa) ig9Var.a).setDialog(jsa.y0(i - 1));
    }

    private final void N(ig9 ig9Var, int i) {
        String str;
        mnb mnbVar = (mnb) ig9Var.a;
        nnb nnbVar = (nnb) this.d;
        ArrayList arrayList = nnbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((zx6) arrayList.get(i)).a;
        }
        int direction = nnbVar.getDirection();
        int i2 = mnb.h;
        mnbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = mnbVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    mnbVar.setImageDrawable(qm.m(njc.t0, parseLong, null, mnbVar.f.d()));
                }
            } catch (Exception unused) {
                mnbVar.setImageDrawable(null);
            }
        } else {
            mnbVar.setImageDrawable(dy3.f(str));
        }
        if (mnbVar.d != direction) {
            mnbVar.d = direction;
            mnbVar.requestLayout();
        }
    }

    private final void O(ig9 ig9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ig9Var.f == 0) {
            yh3 yh3Var = (yh3) ig9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            yh3Var.s2 = z;
            yh3Var.setDialog((th3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = ig9Var.b();
                if (b2 != 1 && (!MediaController.v0(ix9.Z((ix9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = ig9Var.b();
                x82 x82Var = (x82) obj;
                if (b3 != x82Var.G0 && b3 != x82Var.S0 && b3 != x82Var.N0 && b3 != x82Var.R0 && b3 != x82Var.O0 && b3 != x82Var.T0 && b3 != x82Var.P0 && b3 != x82Var.Q0 && b3 != x82Var.U0 && b3 != x82Var.V0 && b3 != x82Var.Z0.b && b3 != x82Var.Y0.b && b3 != x82Var.X0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = ig9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.e0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = ig9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.f0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.a0(dataSettingsActivity) && b5 != DataSettingsActivity.Z(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != DataSettingsActivity.e0(dataSettingsActivity) && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.b0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (js8.G(3)[ig9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = ig9Var.b();
                rn6 rn6Var = (rn6) obj;
                if (b6 != rn6Var.c && b6 != rn6Var.d && b6 != rn6Var.e && b6 != rn6Var.f && b6 != rn6Var.h && b6 != rn6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = ig9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = ig9Var.b();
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
                eh8 eh8Var = (eh8) obj;
                if (eh8Var.K == null) {
                    if (TextUtils.isEmpty(eh8Var.w)) {
                        if (ig9Var.f != 3) {
                            return false;
                        }
                    } else if (ig9Var.b() >= eh8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = ig9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.a0(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.Z(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (ig9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (ig9Var.f == 1) {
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
            ProxyListActivity.c0(proxyListActivity).Z(size, M);
            if (!M) {
                ProxyListActivity.d0(proxyListActivity).g0();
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
            ana anaVar = (ana) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(anaVar)) {
                arrayList.remove(anaVar);
            } else {
                arrayList.add(anaVar);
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
                return ((x82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((rj4) obj).h.size();
            case 5:
                int size = ((mk4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((uo4) obj).F.size();
            case 7:
                return ((rn6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                qf8 qf8Var = (qf8) obj;
                ArrayList arrayList = qf8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / qf8Var.n);
            case 11:
                return ((wg8) obj).G;
            case 12:
                eh8 eh8Var = (eh8) obj;
                ArrayList arrayList2 = eh8Var.n;
                ArrayList arrayList3 = eh8Var.f;
                xt6 xt6Var = eh8Var.K;
                if (xt6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(eh8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!eh8Var.s ? 1 : 0);
                }
                return xt6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                dl8 dl8Var = photoViewer.d;
                if (dl8Var == null || dl8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return ej6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((nnb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((lrc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((rj4) obj).m0.get(i);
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
                    return ((ana) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((nnb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((zx6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((irc) ((lrc) obj).h.get(i)).a;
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
                x82 x82Var = (x82) obj;
                if (i != x82Var.N0 && i != x82Var.R0 && i != x82Var.S0 && i != x82Var.O0 && i != x82Var.P0 && i != x82Var.Q0 && i != x82Var.T0 && i != x82Var.Y0.b && i != x82Var.Z0.b) {
                    if (i == x82Var.x0 || i == x82Var.E0 || i == x82Var.I0 || i == x82Var.A0) {
                        return 0;
                    }
                    if (i == x82Var.D0) {
                        return 1;
                    }
                    if (i == x82Var.H0 || i == x82Var.J0 || i == x82Var.C0 || i == x82Var.W0) {
                        return 2;
                    }
                    if (i == x82Var.G0 || i == x82Var.U0 || i == x82Var.X0) {
                        return 3;
                    }
                    if (i == x82Var.y0) {
                        return 4;
                    }
                    if (i == x82Var.z0) {
                        return 11;
                    }
                    if (i == x82Var.B0) {
                        return 7;
                    }
                    if (i == x82Var.K0 || i == x82Var.L0 || i == x82Var.V0) {
                        return 6;
                    }
                    if (i == x82Var.M0) {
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
                return js8.F(((lo4) ((uo4) obj).F.get(i)).b);
            case 7:
                rn6 rn6Var = (rn6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == rn6Var.c || i == rn6Var.d || i == rn6Var.e || i == rn6Var.f || i == rn6Var.h) {
                    return 1;
                }
                if (i == rn6Var.n) {
                    return 2;
                }
                if (i != rn6Var.r) {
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
                wg8 wg8Var = (wg8) obj;
                if (i == wg8Var.E || i == wg8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                eh8 eh8Var = (eh8) obj;
                ArrayList arrayList = eh8Var.f;
                if (eh8Var.Z) {
                    return 2;
                }
                if (eh8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == eh8Var.n.size()) {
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
    public final void t(defpackage.ig9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a40.t(ig9, int):void");
    }

    @Override
    public final void u(ig9 ig9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = ig9Var.f;
                View view = ig9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    s59 s59Var = (s59) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != s59Var.h) {
                        s59Var.h = contains;
                        s59Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        s59Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (ig9Var.f == 3 && list.contains(0)) {
                    ktb ktbVar = (ktb) view;
                    if (i == ProxyListActivity.a0(proxyListActivity)) {
                        ktbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        ktbVar.setChecked(bna.V0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(ig9Var, i);
                    return;
                }
            default:
                super.u(ig9Var, i, list);
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        evb evbVar;
        v82 zk5Var;
        kva kvaVar;
        View skaVar;
        FrameLayout frameLayout;
        rtb rtbVar;
        View zk5Var2;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        iwb iwbVar4;
        iwb iwbVar5;
        View ktbVar;
        fg8 fg8Var;
        gtb gtbVar;
        View skaVar2;
        FrameLayout frameLayout2;
        View pg6Var;
        byte b = this.c;
        int i2 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    evbVar = new zk5(context);
                } else if (i == 1) {
                    evbVar = new ktb(context);
                } else if (i == 2) {
                    evb evbVar2 = new evb(context);
                    evbVar2.setCanDisable(true);
                    evbVar = evbVar2;
                } else {
                    evbVar = new wtb(context);
                }
                evbVar.setLayoutParams(new uf9(-1, -2));
                return new ig9(evbVar);
            case 1:
                Context context2 = (Context) obj2;
                x82 x82Var = (x82) obj;
                boolean z = x82Var.J;
                iwb iwbVar6 = x82Var.c;
                switch (i) {
                    case 0:
                        zk5Var = new zk5((Context) obj2, nwb.L6, 21, 15, false, x82Var.c);
                        break;
                    case 1:
                        View skaVar3 = new ska(context2, (op9) null);
                        new zo2(new ColorDrawable(nwb.w0(nwb.a7, iwbVar6)), nwb.X0(context2, 2131231235, nwb.b7)).x = true;
                        zk5Var = skaVar3;
                        break;
                    case 2:
                        zk5Var = new wtb(context2, iwbVar6);
                        break;
                    case 3:
                        zk5Var = new gtb(context2, iwbVar6);
                        break;
                    case 4:
                    case 11:
                        s82 s82Var = new s82(this, (Context) obj2, x82Var.U ? 1 : 0, x82Var.c, i);
                        if (i == 11 && !z) {
                            s82Var.setTextRight(98);
                            s82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final a40 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    a40 a40Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((x82) a40Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((x82) a40Var.e).s0(-3);
                                            return;
                                        default:
                                            ((x82) a40Var.e).l0(view, (aq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        s82Var.e();
                        s82Var.setIconsColor(nwb.o7);
                        s82Var.c(new t82(this, s82Var, i));
                        zk5Var = s82Var;
                        break;
                    case 5:
                    default:
                        v82 v82Var = new v82(this, (Context) obj2, x82Var.U ? 1 : 0, new View.OnClickListener(this) {
                            public final a40 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                a40 a40Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((x82) a40Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((x82) a40Var.e).s0(-3);
                                        return;
                                    default:
                                        ((x82) a40Var.e).l0(view, (aq8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, x82Var.c);
                        if (!z) {
                            v82Var.setTextRight(140);
                            v82Var.b().setOnClickListener(new cd1(this, v82Var, (byte) 12));
                        }
                        int i3 = nwb.o7;
                        v82Var.setIconsColor(i3);
                        mi2 mi2Var = v82Var.r;
                        if (mi2Var != null) {
                            mi2Var.getCheckBoxBase().i(bm.M(6.0f));
                            CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
                            float f = v82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        v82Var.getCheckBox().b(-1, i3, nwb.k7);
                        v82Var.c(new b00(this, v82Var, (byte) 2));
                        v82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = v82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, v82Var, (byte) 2));
                        textView.setOnKeyListener(new y6(v82Var, (byte) 2));
                        zk5Var = v82Var;
                        break;
                    case 6:
                        zk5Var = new ktb(context2, iwbVar6);
                        break;
                    case 7:
                        u82 u82Var = new u82(this, context2, x82Var.U ? 1 : 0);
                        u82Var.e();
                        if (!z) {
                            u82Var.setTextRight(98);
                            u82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final a40 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    a40 a40Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((x82) a40Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((x82) a40Var.e).s0(-3);
                                            return;
                                        default:
                                            ((x82) a40Var.e).l0(view, (aq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        u82Var.setIconsColor(nwb.o7);
                        u82Var.c(new b00(this, u82Var, (byte) 1));
                        zk5Var = u82Var;
                        break;
                    case 8:
                        View q82Var = new q82(context2, (byte) 0);
                        q82Var.setTag(-33024);
                        zk5Var = q82Var;
                        break;
                    case 9:
                        View wbVar = new wb((byte) 6, context2, this);
                        wbVar.setTag(-33024);
                        zk5Var = wbVar;
                        break;
                    case 10:
                        yp8 yp8Var = new yp8(context2, iwbVar6);
                        yp8Var.getCheckBox().setIcon(2131232539);
                        zk5Var = yp8Var;
                        break;
                }
                return j07.h(zk5Var, zk5Var, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    kvaVar = new wtb(context3);
                                } else {
                                    kvaVar = new ow7(context3);
                                }
                            } else {
                                kva kvaVar2 = new kva(context3, null);
                                kvaVar2.setCallback(new nv2(this, (byte) 14));
                                kvaVar = kvaVar2;
                            }
                        } else {
                            kvaVar = new zk5(context3);
                        }
                    } else {
                        kvaVar = new ska(context3, (op9) null);
                    }
                } else {
                    ktb ktbVar2 = new ktb(context3);
                    ktbVar2.d(nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
                    ktbVar2.setTypeface(bm.o());
                    ktbVar2.setHeight(56);
                    kvaVar = ktbVar2;
                }
                return j07.h(kvaVar, kvaVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        skaVar = new gtb(context4);
                                    } else {
                                        skaVar = new ow7(context4);
                                    }
                                } else {
                                    skaVar = new wtb(context4);
                                }
                            } else {
                                skaVar = new ktb(context4);
                            }
                        } else {
                            skaVar = new zk5(context4, 22);
                        }
                    } else {
                        skaVar = new evb(context4);
                    }
                } else {
                    skaVar = new ska(context4, (op9) null);
                }
                return j07.h(skaVar, skaVar, -1, -2);
            case 4:
                return new ig9(new pj4((rj4) obj, (Context) obj2));
            case 5:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new uf9(-1, -2));
                return new ig9(py0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = js8.F(js8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new md(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(bm.M(16.0f));
                        r6a r6aVar = new r6a(launchActivity);
                        frameLayout3.a = r6aVar;
                        r6aVar.setReportChanges(true);
                        r6aVar.setDelegate(new so4((Object) frameLayout3, (byte) 0));
                        r6aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(r6aVar, k1f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new zk5(launchActivity);
                }
                frameLayout.setLayoutParams(new uf9(-1, -2));
                return new ig9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                rtbVar = new wtb(context5);
                            } else {
                                View evbVar3 = new evb(context5);
                                lxb.h(nwb.d6, null, evbVar3);
                                rtbVar = evbVar3;
                            }
                        } else {
                            rtbVar = new ska(context5, (op9) null);
                        }
                    } else {
                        rtb rtbVar2 = new rtb(context5);
                        rtbVar2.setMultilineDetail(true);
                        lxb.h(nwb.d6, null, rtbVar2);
                        rtbVar = rtbVar2;
                    }
                } else {
                    View zk5Var3 = new zk5(context5);
                    lxb.h(nwb.d6, null, zk5Var3);
                    rtbVar = zk5Var3;
                }
                return j07.h(rtbVar, rtbVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    iwbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    zk5Var2 = new zk5(context6, iwbVar);
                } else if (i == 1) {
                    iwbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    zk5Var2 = new ktb(context6, iwbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        iwbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        zk5Var2 = new ow7((Context) obj2, 21, 64, true, iwbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            iwbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            zk5Var2 = new wtb(context6, iwbVar5);
                        } else {
                            iwbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            zk5Var2 = new evb(0, iwbVar4, context6);
                        }
                    } else {
                        zk5Var2 = new ska(context6, (op9) null);
                    }
                } else {
                    zk5Var2 = new rtb(context6);
                }
                return new ig9(zk5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                ktbVar = new wtb(context7);
                            } else {
                                ktbVar = new n68(context7);
                                ktbVar.setTag(-33024);
                            }
                        } else {
                            ktbVar = new zk5(context7);
                        }
                    } else {
                        ktbVar = new evb(context7);
                    }
                } else {
                    ktbVar = new ktb(context7);
                }
                return new ig9(ktbVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new xt6[4];
                frameLayout4.a = new fh8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    frameLayout4.a[i4] = new fh8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new sc7(frameLayout4, (byte) 17));
                }
                frameLayout4.setDelegate(new p68(this, (byte) 4));
                return new ig9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    iwb iwbVar7 = ((wg8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new va7(frameLayout5, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, k1f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    lxb.X(textView3, nwb.og, iwbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, k1f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context9);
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
                    frameLayout5.addView(view, k1f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new p68(this, (byte) 5));
                    fg8Var = frameLayout5;
                } else {
                    fg8 fg8Var2 = new fg8(context9);
                    fg8Var2.setOnClickListener(new sc7(this, (byte) 15));
                    fg8Var = fg8Var2;
                }
                return new ig9(fg8Var);
            case 12:
                eh8 eh8Var = (eh8) obj;
                boolean z2 = eh8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                rr3 rr3Var = new rr3(context10, null);
                                rr3Var.setForceDarkTheme(z2);
                                gtbVar = rr3Var;
                            } else {
                                gtb gtbVar2 = new gtb(23, context10, true);
                                gtbVar2.setLayoutParams(new uf9(-1, -2));
                                gtbVar = gtbVar2;
                                if (z2) {
                                    lxb.W(gtbVar2.a, eh8Var.w0, null);
                                    lxb.s(gtbVar2.e, nwb.gh, null, PorterDuff.Mode.MULTIPLY);
                                    gtbVar = gtbVar2;
                                }
                            }
                        } else {
                            gtbVar = new dna(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new uf9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, k1f.c(-1.0f, -1));
                        gtbVar = frameLayout6;
                    }
                } else {
                    xf8 xf8Var = new xf8(context10, null);
                    xf8Var.setDelegate(new bh8(this));
                    FrameLayout checkFrame = xf8Var.getCheckFrame();
                    if (eh8Var.U == 0) {
                        i2 = 0;
                    }
                    checkFrame.setVisibility(i2);
                    gtbVar = xf8Var;
                }
                return new ig9(gtbVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                lf0 lf0Var = new lf0(context11);
                frameLayout7.a = lf0Var;
                lf0Var.setRoundRadius(bm.M(4.0f));
                frameLayout7.addView(lf0Var, k1f.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, k1f.e(42, 42, 53));
                ih8 ih8Var = new ih8(context11);
                frameLayout7.e = ih8Var;
                ih8Var.setWillNotDraw(false);
                ih8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                frameLayout7.addView(ih8Var, k1f.e(-1, 16, 83));
                ih8Var.addView(bh4.k(context11, 2131231469), k1f.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                ih8Var.addView(textView4, k1f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                mi2 mi2Var2 = new mi2(24, null, context11);
                frameLayout7.c = mi2Var2;
                mi2Var2.setDrawBackgroundAsArc(11);
                mi2Var2.b(nwb.W9, nwb.X9, nwb.V9);
                frameLayout7.addView(mi2Var2, k1f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                mi2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new sc7(this, (byte) 19));
                return new ig9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        skaVar2 = new s59((ProxyListActivity) obj, context12);
                                        lxb.h(nwb.d6, null, skaVar2);
                                    } else {
                                        skaVar2 = new kva(context12, null);
                                        lxb.h(nwb.d6, null, skaVar2);
                                    }
                                } else {
                                    skaVar2 = new wtb(context12);
                                }
                            } else {
                                skaVar2 = new ktb(context12);
                                lxb.h(nwb.d6, null, skaVar2);
                            }
                        } else {
                            skaVar2 = new zk5(context12);
                            lxb.h(nwb.d6, null, skaVar2);
                        }
                    } else {
                        skaVar2 = new evb(context12);
                        lxb.h(nwb.d6, null, skaVar2);
                    }
                } else {
                    skaVar2 = new ska(context12, (op9) null);
                }
                return j07.h(skaVar2, skaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                jsa jsaVar = (jsa) obj;
                if (i != 0) {
                    FrameLayout mz8Var = new mz8(context13, (byte) 8);
                    mz8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    jsaVar.k1 = textView5;
                    lxb.X(textView5, nwb.J5, jsaVar.H0);
                    jsaVar.k1.setTextSize(1, 14.0f);
                    jsaVar.k1.setGravity(17);
                    jsaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    mz8Var.addView(jsaVar.k1, k1f.c(40.0f, -1));
                    frameLayout2 = mz8Var;
                } else {
                    frameLayout2 = new gsa(54, jsaVar.H0, context13, false);
                }
                return new ig9(frameLayout2);
            case 16:
                return new ig9(new mnb((nnb) obj, ((nnb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    pg6Var = new yh3(context14, false);
                } else {
                    pg6Var = new pg6(context14);
                }
                pg6Var.setLayoutParams(new uf9(-1, -2));
                return new ig9(pg6Var);
            default:
                return new ig9(new jrc((lrc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(ig9 ig9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                x82 x82Var = (x82) obj;
                jp8 jp8Var = x82Var.z1;
                boolean z = x82Var.J;
                int i3 = ig9Var.f;
                View view = ig9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    aq8 aq8Var = (aq8) view;
                    aq8Var.setTag(1);
                    CharSequence charSequence2 = x82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743639;
                    } else {
                        i2 = 2131746114;
                    }
                    aq8Var.o(charSequence, kh6.M0(i2, null), true);
                    aq8Var.setTag(null);
                    x82Var.w0(ig9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    aq8 aq8Var2 = (aq8) view;
                    aq8Var2.setTag(1);
                    CharSequence charSequence3 = x82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    aq8Var2.o(charSequence, kh6.M0(2131746115, null), false);
                    aq8Var2.setTag(null);
                    aq8Var2.e.a(jp8Var.b(-2), false);
                    x82Var.w0(ig9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = ig9Var.b();
                    aq8 aq8Var3 = (aq8) view;
                    aq8Var3.setTag(1);
                    aq8Var3.a.a(x82Var.n0, false);
                    int i4 = b2 - x82Var.F0;
                    CharSequence charSequence4 = x82Var.W[i4];
                    if (z) {
                        i = 2131743641;
                    } else {
                        i = 2131747440;
                    }
                    aq8Var3.o(charSequence4, kh6.M0(i, null), true);
                    aq8Var3.setTag(null);
                    if (x82Var.w0 == b2) {
                        EditTextBoldCursor textView = aq8Var3.getTextView();
                        textView.requestFocus();
                        x82Var.d.w(textView);
                        x82Var.w0 = -1;
                    }
                    if (!z) {
                        aq8Var3.e.a(jp8Var.b(i4), false);
                    }
                    x82Var.w0(b2, view);
                    return;
                } else if (i3 == 7) {
                    aq8 aq8Var4 = (aq8) view;
                    aq8Var4.setTag(1);
                    CharSequence charSequence5 = x82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    aq8Var4.o(charSequence, kh6.M0(2131754467, null), false);
                    aq8Var4.setTag(null);
                    if (!z) {
                        aq8Var4.e.a(jp8Var.b(-3), false);
                    }
                    x82Var.w0(ig9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (ig9Var.f == 3) {
                    ktb ktbVar = (ktb) ig9Var.a;
                    int b3 = ig9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        ktbVar.setChecked(bna.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        ktbVar.setChecked(bna.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        ktbVar.setChecked(bna.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        ktbVar.setChecked(bna.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = bna.a;
                        ktbVar.setChecked(be6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = bna.a;
                        ktbVar.setChecked(be6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ig9Var.f == 3) {
                    ktb ktbVar2 = (ktb) ig9Var.a;
                    int b4 = ig9Var.b();
                    if (b4 == ProxyListActivity.a0(proxyListActivity)) {
                        ktbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        ktbVar2.setChecked(bna.V0);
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
    public final void z(ig9 ig9Var) {
        switch (this.c) {
            case 1:
                x82 x82Var = (x82) this.e;
                int i = ig9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((aq8) ig9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (x82Var.U) {
                            p82 p82Var = x82Var.O;
                            if (p82Var != null) {
                                p82Var.f();
                            }
                            x82Var.n0(true);
                        }
                        x82Var.s1 = null;
                        textView.clearFocus();
                        x82Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public a40(uo4 uo4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = uo4Var;
        this.d = launchActivity;
    }

    public a40(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public a40(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
