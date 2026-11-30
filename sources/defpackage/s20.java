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
public final class s20 extends k99 {
    public final byte c;
    public final Object d;
    public final Object e;

    public s20(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        sf3 sf3Var = new sf3();
        sf3Var.a = sc6.M0(2131743816, null);
        sf3Var.b = sc6.M0(2131743808, null);
        sf3Var.c = (byte) 0;
        sf3Var.d = (byte) 0;
        sf3Var.e = true;
        sf3Var.f = false;
        sf3Var.g = (byte) 0;
        sf3Var.h = currentTimeMillis;
        sf3Var.i = false;
        sf3Var.j = false;
        sf3Var.k = 2;
        arrayList.add(sf3Var);
        sf3 sf3Var2 = new sf3();
        sf3Var2.a = sc6.M0(2131743815, null);
        sf3Var2.b = sc6.M0(2131743807, null);
        sf3Var2.c = (byte) 1;
        sf3Var2.d = (byte) 2;
        sf3Var2.e = false;
        sf3Var2.f = false;
        sf3Var2.g = (byte) 0;
        sf3Var2.h = currentTimeMillis - 3600;
        sf3Var2.i = false;
        sf3Var2.j = false;
        sf3Var2.k = -1;
        arrayList.add(sf3Var2);
        sf3 sf3Var3 = new sf3();
        sf3Var3.a = sc6.M0(2131743814, null);
        sf3Var3.b = sc6.M0(2131743806, null);
        sf3Var3.c = (byte) 2;
        sf3Var3.d = (byte) 3;
        sf3Var3.e = false;
        sf3Var3.f = true;
        sf3Var3.g = (byte) 0;
        sf3Var3.h = currentTimeMillis - 7200;
        sf3Var3.i = false;
        sf3Var3.j = true;
        sf3Var3.k = -1;
        arrayList.add(sf3Var3);
        sf3 sf3Var4 = new sf3();
        sf3Var4.a = sc6.M0(2131743813, null);
        sf3Var4.b = sc6.M0(2131743805, null);
        sf3Var4.c = (byte) 3;
        sf3Var4.d = (byte) 0;
        sf3Var4.e = false;
        sf3Var4.f = false;
        sf3Var4.g = (byte) 2;
        sf3Var4.h = currentTimeMillis - 10800;
        sf3Var4.i = false;
        sf3Var4.j = false;
        sf3Var4.k = -1;
        arrayList.add(sf3Var4);
        sf3 sf3Var5 = new sf3();
        sf3Var5.a = sc6.M0(2131743812, null);
        sf3Var5.b = sc6.M0(2131743804, null);
        sf3Var5.c = (byte) 4;
        sf3Var5.d = (byte) 0;
        sf3Var5.e = false;
        sf3Var5.f = false;
        sf3Var5.g = (byte) 1;
        sf3Var5.h = currentTimeMillis - 14400;
        sf3Var5.i = false;
        sf3Var5.j = false;
        sf3Var5.k = 2;
        arrayList.add(sf3Var5);
        sf3 sf3Var6 = new sf3();
        sf3Var6.a = sc6.M0(2131743811, null);
        sf3Var6.b = sc6.M0(2131743803, null);
        sf3Var6.c = (byte) 5;
        sf3Var6.d = (byte) 0;
        sf3Var6.e = false;
        sf3Var6.f = false;
        sf3Var6.g = (byte) 0;
        sf3Var6.h = currentTimeMillis - 18000;
        sf3Var6.i = false;
        sf3Var6.j = false;
        sf3Var6.k = -1;
        arrayList.add(sf3Var6);
        sf3 sf3Var7 = new sf3();
        sf3Var7.a = sc6.M0(2131743810, null);
        sf3Var7.b = sc6.M0(2131743802, null);
        sf3Var7.c = (byte) 6;
        sf3Var7.d = (byte) 0;
        sf3Var7.e = false;
        sf3Var7.f = false;
        sf3Var7.g = (byte) 0;
        sf3Var7.h = currentTimeMillis - 21600;
        sf3Var7.i = true;
        sf3Var7.j = false;
        sf3Var7.k = -1;
        arrayList.add(sf3Var7);
        sf3 sf3Var8 = new sf3();
        sf3Var8.a = sc6.M0(2131743809, null);
        sf3Var8.b = sc6.M0(2131743801, null);
        sf3Var8.c = (byte) 0;
        sf3Var8.d = (byte) 0;
        sf3Var8.e = false;
        sf3Var8.f = false;
        sf3Var8.g = (byte) 0;
        sf3Var8.h = currentTimeMillis - 25200;
        sf3Var8.i = true;
        sf3Var8.j = false;
        sf3Var8.k = -1;
        arrayList.add(sf3Var8);
    }

    private final void G(defpackage.na9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.G(na9, int):void");
    }

    private final void H(na9 na9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            q08 q08Var = (q08) view;
                            q08Var.a.f(2131624322, 100, 100, null);
                            q08Var.a.d();
                            return;
                        }
                        return;
                    }
                    kg5 kg5Var = (kg5) view;
                    kg5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        kg5Var.setText(sc6.M0(2131745563, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        kg5Var.setText(sc6.M0(2131742721, null));
                        return;
                    } else {
                        return;
                    }
                }
                xnb xnbVar = (xnb) view;
                if (i == passcodeActivity.H) {
                    xnbVar.setText(sc6.M0(2131747374, null));
                    xnbVar.setBackground(null);
                    xnbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    xnbVar.setText(sc6.M0(2131753782, null));
                    s76 textView = xnbVar.getTextView();
                    if (sc6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    xnbVar.setText(sc6.M0(2131742720, null));
                    s76 textView2 = xnbVar.getTextView();
                    if (sc6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    xnbVar.setText(sc6.M0(2131745562, null));
                    s76 textView3 = xnbVar.getTextView();
                    if (sc6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            gpb gpbVar = (gpb) view;
            if (i == PasscodeActivity.Y(passcodeActivity)) {
                gpbVar.b(sc6.M0(2131752517, null), true);
                if (kha.r.isEmpty()) {
                    int i4 = pqb.E6;
                    gpbVar.setTag(Integer.valueOf(i4));
                    nrb.X(gpbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = pqb.G6;
                gpbVar.setTag(Integer.valueOf(i5));
                nrb.X(gpbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.X(passcodeActivity)) {
                int i6 = kha.x;
                if (i6 == 0) {
                    a0 = sc6.a0("AutoLockDisabled", null, 2131753784, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = sc6.a0("AutoLockInTime", null, 2131753783, sc6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = sc6.a0("AutoLockInTime", null, 2131753783, sc6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                gpbVar.c(sc6.M0(2131753785, null), a0, false, true);
                int i7 = pqb.G6;
                gpbVar.setTag(Integer.valueOf(i7));
                nrb.X(gpbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.Z(passcodeActivity)) {
                gpbVar.b(sc6.M0(2131751390, null), false);
                int i8 = pqb.q7;
                gpbVar.setTag(Integer.valueOf(i8));
                nrb.X(gpbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        lnb lnbVar = (lnb) view;
        if (i == PasscodeActivity.a0(passcodeActivity)) {
            lnbVar.f(sc6.M0(2131743520, null), kha.C, false);
        } else if (i == passcodeActivity.O) {
            lnbVar.f(sc6.M0(2131745561, null), kha.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = sc6.M0(2131742809, null);
            if (!c.C(PasscodeActivity.h0(passcodeActivity)).e() || !c.C(PasscodeActivity.i0(passcodeActivity)).R()) {
                z = false;
            }
            lnbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            lnbVar.f(sc6.M0(2131742808, null), c.C(PasscodeActivity.j0(passcodeActivity)).S(), false);
        }
    }

    private final void I(na9 na9Var, int i) {
        ab8 ab8Var = (ab8) this.e;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ja8 ja8Var = (ja8) view;
                ja8Var.setTag(Integer.valueOf(i));
                if (i == ab8Var.E) {
                    ja8Var.a(ab8Var.O, sc6.M0(2131743759, null));
                    return;
                } else if (i == ab8Var.F) {
                    ja8Var.a(ab8Var.P, sc6.M0(2131743760, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        ma8 ma8Var = (ma8) view;
        ma8Var.setTag(Integer.valueOf(i));
        if (i == ab8Var.b) {
            ma8Var.a(sc6.M0(2131751083, null), 0, ab8Var.H);
        } else if (i == ab8Var.r) {
            ma8Var.a(sc6.M0(2131749048, null), -100, ab8Var.Q);
        } else if (i == ab8Var.d) {
            ma8Var.a(sc6.M0(2131751726, null), -100, ab8Var.J);
        } else if (i == ab8Var.c) {
            ma8Var.a(sc6.M0(2131750814, null), -100, ab8Var.I);
        } else if (i == ab8Var.f) {
            ma8Var.a(sc6.M0(2131742572, null), -100, ab8Var.K);
        } else if (i == ab8Var.e) {
            ma8Var.a(sc6.M0(2131745667, null), -100, ab8Var.L);
        } else if (i == ab8Var.w) {
            ma8Var.a(sc6.M0(2131743168, null), 0, ab8Var.S);
        } else if (i == ab8Var.s) {
            ma8Var.a(sc6.M0(2131745185, null), -100, ab8Var.R);
        } else if (i == ab8Var.x) {
            ma8Var.a(sc6.M0(2131749287, null), 0, ab8Var.T);
        } else if (i == ab8Var.y) {
            ma8Var.a(sc6.M0(2131745087, null), 0, ab8Var.V);
        } else if (i == ab8Var.h) {
            ma8Var.a(sc6.M0(2131750803, null), 0, ab8Var.M);
        } else if (i == ab8Var.n) {
            ma8Var.a(sc6.M0(2131745013, null), 0, ab8Var.N);
        }
    }

    private final void J(na9 na9Var, int i) {
        boolean Q0;
        boolean z;
        jb8 jb8Var = (jb8) this.e;
        hp6 hp6Var = jb8Var.K;
        ArrayList arrayList = jb8Var.n;
        ArrayList arrayList2 = jb8Var.c;
        HashMap hashMap = jb8Var.b;
        int i2 = na9Var.f;
        View view = na9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        hnb hnbVar = (hnb) view;
                        if (i < arrayList.size()) {
                            hnbVar.o(2131232335, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            hnbVar.o(2131232102, sc6.M0(2131752024, null), false);
                            return;
                        }
                    }
                    return;
                }
                rp6 rp6Var = (rp6) hp6Var.e.get(i);
                mha mhaVar = (mha) view;
                mhaVar.setPhotoEntry(rp6Var);
                mhaVar.b(hashMap.containsKey(Integer.valueOf(rp6Var.C)), false);
                mhaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = jb8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ba8 ba8Var = (ba8) view;
        ba8Var.setItemSize(jb8Var.S);
        de0 imageView = ba8Var.getImageView();
        ba8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (hp6Var != null) {
            rp6 rp6Var2 = (rp6) hp6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            ba8Var.d(rp6Var2, z, true, false, false);
            int i5 = rp6Var2.C;
            if (jb8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            ba8Var.b(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(rp6Var2.I);
        } else {
            vp6 vp6Var = (vp6) jb8Var.f.get(i);
            ba8Var.e(vp6Var);
            ba8Var.getVideoInfoContainer().setVisibility(4);
            if (jb8Var.e) {
                i3 = arrayList2.indexOf(vp6Var.B);
            }
            ba8Var.b(i3, hashMap.containsKey(vp6Var.B), false);
            Q0 = PhotoViewer.Q0(vp6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        ba8Var.getCheckBox().setVisibility((jb8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(na9 na9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        ob8 ob8Var = (ob8) na9Var.a;
        int M = gl.M(85.0f);
        if (i != 0) {
            i2 = gl.M(6.0f);
        } else {
            i2 = 0;
        }
        ob8Var.f = M;
        xg2 xg2Var = ob8Var.c;
        de0 de0Var = ob8Var.a;
        nb8 nb8Var = ob8Var.e;
        ob8Var.h = i2;
        ((FrameLayout.LayoutParams) ob8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) de0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) nb8Var.getLayoutParams()).rightMargin = i2;
        de0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof rp6) {
            rp6 rp6Var = (rp6) obj;
            int i3 = rp6Var.C;
            String str = rp6Var.I;
            ob8Var.setTag(rp6Var);
            nb8Var.setVisibility(4);
            String str2 = rp6Var.c;
            if (str2 != null) {
                de0Var.p(str2, null, context.getResources().getDrawable(2131232469));
            } else if (str != null) {
                de0Var.s(rp6Var.J, rp6Var.K, true);
                if (rp6Var.b && !rp6Var.d()) {
                    nb8Var.setVisibility(0);
                    ob8Var.d.setText(gl.h0(rp6Var.E, false, false));
                    de0Var.p("vthumb://" + i3 + ":" + str, null, context.getResources().getDrawable(2131232469));
                } else {
                    de0Var.p(a2f.d("thumb://", i3, ":", str), null, context.getResources().getDrawable(2131232469));
                }
            } else {
                de0Var.setImageResource(2131232469);
            }
            xg2Var.a.f(-1, true, false);
            xg2Var.setVisibility(0);
        } else if (obj instanceof vp6) {
            vp6 vp6Var = (vp6) obj;
            ob8Var.setTag(vp6Var);
            ob8Var.setImage(vp6Var);
            nb8Var.setVisibility(4);
            xg2Var.a.f(-1, true, false);
            xg2Var.setVisibility(0);
        }
    }

    private final void L(na9 na9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                gpb gpbVar = (gpb) view;
                nrb.X(gpbVar.getTextView(), pqb.G6, null);
                if (i == ProxyListActivity.X(proxyListActivity)) {
                    String M0 = sc6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    gpbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    nrb.X(gpbVar.getTextView(), pqb.p7, null);
                    gpbVar.b(sc6.M0(2131751537, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                kg5 kg5Var = (kg5) view;
                if (i == proxyListActivity.h) {
                    kg5Var.setText(sc6.M0(2131746324, null));
                    return;
                }
                return;
            case 3:
                lnb lnbVar = (lnb) view;
                if (i == ProxyListActivity.Y(proxyListActivity)) {
                    String M02 = sc6.M0(2131743430, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    lnbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    lnbVar.f(sc6.M0(2131743432, null), kha.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                xnb xnbVar = (xnb) view;
                if (i == proxyListActivity.y) {
                    xnbVar.setText(sc6.M0(2131746322, null));
                    return;
                }
                return;
            case 5:
                nz8 nz8Var = (nz8) view;
                jha jhaVar = (jha) arrayList2.get(i - proxyListActivity.n);
                nz8Var.setProxy(jhaVar);
                if (kha.x1 == jhaVar) {
                    z = true;
                } else {
                    z = false;
                }
                nz8Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                nz8Var.h = contains;
                nz8Var.f.a(contains, false);
                nz8Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    mpa mpaVar = (mpa) view;
                    ArrayList arrayList3 = new ArrayList(oz8.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = sc6.a0(null, null, 2131746321, arrayList3.get(i3));
                    }
                    mpaVar.setCallback(new gw7((byte) 29));
                    mpaVar.b(kha.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(na9 na9Var, int i) {
        TextView textView;
        pma pmaVar = (pma) this.e;
        int i2 = na9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = pmaVar.o1) != null) {
                textView.setText(sc6.a0("SharingLiveLocationTitle", null, 2131745112, sc6.G(me6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((mma) na9Var.a).setDialog(pma.E0(i - 1));
    }

    private final void N(na9 na9Var, int i) {
        String str;
        phb phbVar = (phb) na9Var.a;
        qhb qhbVar = (qhb) this.d;
        ArrayList arrayList = qhbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((kt6) arrayList.get(i)).a;
        }
        int direction = qhbVar.getDirection();
        int i2 = phb.h;
        phbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = phbVar.b;
                if (!(drawable instanceof vl) || ((vl) drawable).h() != parseLong) {
                    phbVar.setImageDrawable(vl.m(pdc.t0, parseLong, null, phbVar.f.d()));
                }
            } catch (Exception unused) {
                phbVar.setImageDrawable(null);
            }
        } else {
            phbVar.setImageDrawable(yv3.f(str));
        }
        if (phbVar.d != direction) {
            phbVar.d = direction;
            phbVar.requestLayout();
        }
    }

    private final void O(na9 na9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (na9Var.f == 0) {
            xf3 xf3Var = (xf3) na9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            xf3Var.t2 = z;
            xf3Var.setDialog((sf3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = na9Var.b();
                if (b2 != 1 && (!MediaController.w0(ur9.X((ur9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = na9Var.b();
                g72 g72Var = (g72) obj;
                if (b3 != g72Var.v0 && b3 != g72Var.H0 && b3 != g72Var.C0 && b3 != g72Var.G0 && b3 != g72Var.D0 && b3 != g72Var.I0 && b3 != g72Var.E0 && b3 != g72Var.F0 && b3 != g72Var.J0 && b3 != g72Var.K0 && b3 != g72Var.O0.b && b3 != g72Var.N0.b && b3 != g72Var.M0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = na9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.Z(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.Y(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = na9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.Y(dataSettingsActivity) && b5 != DataSettingsActivity.X(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.b0(dataSettingsActivity) && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.a0(dataSettingsActivity) && b5 != DataSettingsActivity.Z(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (km8.G(3)[na9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = na9Var.b();
                yi6 yi6Var = (yi6) obj;
                if (b6 != yi6Var.c && b6 != yi6Var.d && b6 != yi6Var.e && b6 != yi6Var.f && b6 != yi6Var.h && b6 != yi6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = na9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = na9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b8 != PasscodeActivity.a0(passcodeActivity) && b8 != PasscodeActivity.X(passcodeActivity) && b8 != passcodeActivity.O && b8 != PasscodeActivity.Y(passcodeActivity) && b8 != PasscodeActivity.Z(passcodeActivity) && b8 != passcodeActivity.K && b8 != passcodeActivity.L) {
                    return false;
                }
                return true;
            case 10:
                return true;
            case 11:
                return false;
            case 12:
                jb8 jb8Var = (jb8) obj;
                if (jb8Var.K == null) {
                    if (TextUtils.isEmpty(jb8Var.w)) {
                        if (na9Var.f != 3) {
                            return false;
                        }
                    } else if (na9Var.b() >= jb8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = na9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.Y(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.X(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (na9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (na9Var.f == 1) {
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
        boolean z = ProxyListActivity.Z(proxyListActivity).z();
        if (size > 0) {
            ProxyListActivity.a0(proxyListActivity).H(size, z);
            if (!z) {
                ProxyListActivity.b0(proxyListActivity).L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (z) {
            ProxyListActivity.c0(proxyListActivity).y();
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
            jha jhaVar = (jha) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(jhaVar)) {
                arrayList.remove(jhaVar);
            } else {
                arrayList.add(jhaVar);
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
                return ((g72) obj).R0;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((ch4) obj).h.size();
            case 5:
                int size = ((xh4) obj).u1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((hm4) obj).F.size();
            case 7:
                return ((yi6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                u98 u98Var = (u98) obj;
                ArrayList arrayList = u98Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / u98Var.f);
            case 11:
                return ((ab8) obj).G;
            case 12:
                jb8 jb8Var = (jb8) obj;
                ArrayList arrayList2 = jb8Var.n;
                ArrayList arrayList3 = jb8Var.f;
                hp6 hp6Var = jb8Var.K;
                if (hp6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(jb8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!jb8Var.s ? 1 : 0);
                }
                return hp6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ef8 ef8Var = photoViewer.d;
                if (ef8Var == null || ef8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return me6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((qhb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((llc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((ch4) obj).m0.get(i);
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
                if (i == ProxyListActivity.X(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.Y(proxyListActivity)) {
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
                    return ((jha) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((qhb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((kt6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((ilc) ((llc) obj).h.get(i)).a;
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
                g72 g72Var = (g72) obj;
                if (i != g72Var.C0 && i != g72Var.G0 && i != g72Var.H0 && i != g72Var.D0 && i != g72Var.E0 && i != g72Var.F0 && i != g72Var.I0 && i != g72Var.N0.b && i != g72Var.O0.b) {
                    if (i == g72Var.m0 || i == g72Var.t0 || i == g72Var.x0 || i == g72Var.p0) {
                        return 0;
                    }
                    if (i == g72Var.s0) {
                        return 1;
                    }
                    if (i == g72Var.w0 || i == g72Var.y0 || i == g72Var.r0 || i == g72Var.L0) {
                        return 2;
                    }
                    if (i == g72Var.v0 || i == g72Var.J0 || i == g72Var.M0) {
                        return 3;
                    }
                    if (i == g72Var.n0) {
                        return 4;
                    }
                    if (i == g72Var.o0) {
                        return 11;
                    }
                    if (i == g72Var.q0) {
                        return 7;
                    }
                    if (i == g72Var.z0 || i == g72Var.A0 || i == g72Var.K0) {
                        return 6;
                    }
                    if (i == g72Var.B0) {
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
                if (i == DataAutoDownloadActivity.X(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.b0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.Z(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.c0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.Y(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.a0(dataAutoDownloadActivity)) {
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
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.b0(dataSettingsActivity) || i == DataSettingsActivity.c0(dataSettingsActivity) || i == DataSettingsActivity.a0(dataSettingsActivity)) {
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
                return km8.F(((zl4) ((hm4) obj).F.get(i)).b);
            case 7:
                yi6 yi6Var = (yi6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == yi6Var.c || i == yi6Var.d || i == yi6Var.e || i == yi6Var.f || i == yi6Var.h) {
                    return 1;
                }
                if (i == yi6Var.n) {
                    return 2;
                }
                if (i != yi6Var.r) {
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
                if (i != PasscodeActivity.a0(passcodeActivity) && i != passcodeActivity.O && i != passcodeActivity.L && i != passcodeActivity.K) {
                    if (i == PasscodeActivity.Y(passcodeActivity) || i == PasscodeActivity.X(passcodeActivity) || i == PasscodeActivity.Z(passcodeActivity)) {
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
                ab8 ab8Var = (ab8) obj;
                if (i == ab8Var.E || i == ab8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                jb8 jb8Var = (jb8) obj;
                ArrayList arrayList = jb8Var.f;
                if (jb8Var.Z) {
                    return 2;
                }
                if (jb8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == jb8Var.n.size()) {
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
                if (i == ProxyListActivity.X(proxyListActivity) || i == proxyListActivity.E) {
                    return 1;
                }
                if (i == ProxyListActivity.Y(proxyListActivity) || i == proxyListActivity.w) {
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
    public final void t(defpackage.na9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.t(na9, int):void");
    }

    @Override
    public final void u(na9 na9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = na9Var.f;
                View view = na9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    nz8 nz8Var = (nz8) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != nz8Var.h) {
                        nz8Var.h = contains;
                        nz8Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        nz8Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (na9Var.f == 3 && list.contains(0)) {
                    lnb lnbVar = (lnb) view;
                    if (i == ProxyListActivity.Y(proxyListActivity)) {
                        lnbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        lnbVar.setChecked(kha.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(na9Var, i);
                    return;
                }
            default:
                super.u(na9Var, i, list);
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        gpb gpbVar;
        int i2;
        d72 kg5Var;
        int i3;
        e72 e72Var;
        mpa mpaVar;
        View efaVar;
        FrameLayout frameLayout;
        snb snbVar;
        View kg5Var2;
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        kqb kqbVar4;
        kqb kqbVar5;
        View lnbVar;
        ja8 ja8Var;
        hnb hnbVar;
        View efaVar2;
        FrameLayout frameLayout2;
        View yb6Var;
        byte b = this.c;
        int i4 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    gpbVar = new kg5(context);
                } else if (i == 1) {
                    gpbVar = new lnb(context);
                } else if (i == 2) {
                    gpb gpbVar2 = new gpb(context);
                    gpbVar2.setCanDisable(true);
                    gpbVar = gpbVar2;
                } else {
                    gpbVar = new xnb(context);
                }
                gpbVar.setLayoutParams(new z99(-1, -2));
                return new na9(gpbVar);
            case 1:
                Context context2 = (Context) obj2;
                g72 g72Var = (g72) obj;
                boolean z = g72Var.n;
                kqb kqbVar6 = g72Var.a;
                switch (i) {
                    case 0:
                        i2 = -2;
                        kg5Var = new kg5((Context) obj2, pqb.L6, 21, 15, false, g72Var.a);
                        break;
                    case 1:
                        i2 = -2;
                        View efaVar3 = new efa(context2, (ck9) null);
                        new in2(new ColorDrawable(pqb.v0(pqb.a7, kqbVar6)), pqb.W0(context2, 2131231235, pqb.b7)).x = true;
                        kg5Var = efaVar3;
                        break;
                    case 2:
                        i2 = -2;
                        kg5Var = new xnb(context2, kqbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        kg5Var = new hnb(context2, kqbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        b72 b72Var = new b72(this, (Context) obj2, g72Var.J ? 1 : 0, g72Var.a, i);
                        if (i == 11 && !z) {
                            b72Var.setTextRight(98);
                            b72Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final s20 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    s20 s20Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((g72) s20Var.e).d0(-2);
                                            return;
                                        case 1:
                                            ((g72) s20Var.e).d0(-3);
                                            return;
                                        default:
                                            ((g72) s20Var.e).W(view, (bk8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        b72Var.e();
                        b72Var.setIconsColor(pqb.o7);
                        b72Var.c(new c72(this, b72Var, i));
                        kg5Var = b72Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        e72 e72Var2 = new e72(this, (Context) obj2, g72Var.J ? 1 : 0, new View.OnClickListener(this) {
                            public final s20 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                s20 s20Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((g72) s20Var.e).d0(-2);
                                        return;
                                    case 1:
                                        ((g72) s20Var.e).d0(-3);
                                        return;
                                    default:
                                        ((g72) s20Var.e).W(view, (bk8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, g72Var.a);
                        if (!z) {
                            e72Var2.setTextRight(140);
                            e72Var2.b().setOnClickListener(new ub1(this, e72Var2, (byte) 12));
                        }
                        int i5 = pqb.o7;
                        e72Var2.setIconsColor(i5);
                        xg2 xg2Var = e72Var2.r;
                        if (xg2Var != null) {
                            xg2Var.getCheckBoxBase().i(gl.M(6.0f));
                            CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
                            float f = e72Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        e72Var2.getCheckBox().b(-1, i5, pqb.k7);
                        e72Var2.c(new qy(this, e72Var2, (byte) 2));
                        e72Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = e72Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, e72Var2, (byte) 2));
                        textView.setOnKeyListener(new w6(e72Var2, (byte) 2));
                        e72Var = e72Var2;
                        i2 = i3;
                        kg5Var = e72Var;
                        break;
                    case 6:
                        i2 = -2;
                        kg5Var = new lnb(context2, kqbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        d72 d72Var = new d72(this, context2, g72Var.J ? 1 : 0);
                        d72Var.e();
                        if (!z) {
                            d72Var.setTextRight(98);
                            d72Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final s20 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    s20 s20Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((g72) s20Var.e).d0(-2);
                                            return;
                                        case 1:
                                            ((g72) s20Var.e).d0(-3);
                                            return;
                                        default:
                                            ((g72) s20Var.e).W(view, (bk8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        d72Var.setIconsColor(pqb.o7);
                        d72Var.c(new qy(this, d72Var, (byte) 1));
                        kg5Var = d72Var;
                        break;
                    case 8:
                        i3 = -2;
                        View z62Var = new z62(context2, (byte) 0);
                        z62Var.setTag(-33024);
                        e72Var = z62Var;
                        i2 = i3;
                        kg5Var = e72Var;
                        break;
                    case 9:
                        i3 = -2;
                        View sbVar = new sb((byte) 6, context2, this);
                        sbVar.setTag(-33024);
                        e72Var = sbVar;
                        i2 = i3;
                        kg5Var = e72Var;
                        break;
                    case 10:
                        i3 = -2;
                        zj8 zj8Var = new zj8(context2, kqbVar6);
                        zj8Var.getCheckBox().setIcon(2131232532);
                        e72Var = zj8Var;
                        i2 = i3;
                        kg5Var = e72Var;
                        break;
                }
                return uv6.h(kg5Var, kg5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    mpaVar = new xnb(context3);
                                } else {
                                    mpaVar = new pq7(context3);
                                }
                            } else {
                                mpa mpaVar2 = new mpa(context3, null);
                                mpaVar2.setCallback(new qt2(this, (byte) 14));
                                mpaVar = mpaVar2;
                            }
                        } else {
                            mpaVar = new kg5(context3);
                        }
                    } else {
                        mpaVar = new efa(context3, (ck9) null);
                    }
                } else {
                    lnb lnbVar2 = new lnb(context3);
                    lnbVar2.d(pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
                    lnbVar2.setTypeface(gl.o());
                    lnbVar2.setHeight(56);
                    mpaVar = lnbVar2;
                }
                return uv6.h(mpaVar, mpaVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        efaVar = new hnb(context4);
                                    } else {
                                        efaVar = new pq7(context4);
                                    }
                                } else {
                                    efaVar = new xnb(context4);
                                }
                            } else {
                                efaVar = new lnb(context4);
                            }
                        } else {
                            efaVar = new kg5(context4, 22);
                        }
                    } else {
                        efaVar = new gpb(context4);
                    }
                } else {
                    efaVar = new efa(context4, (ck9) null);
                }
                return uv6.h(efaVar, efaVar, -1, -2);
            case 4:
                return new na9(new ah4((ch4) obj, (Context) obj2));
            case 5:
                hx0 hx0Var = new hx0(0, null, (Activity) obj2);
                hx0Var.setBackground(null);
                hx0Var.setLayoutParams(new z99(-1, -2));
                return new na9(hx0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = km8.F(km8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new ad(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(gl.M(16.0f));
                        f1a f1aVar = new f1a(launchActivity);
                        frameLayout3.a = f1aVar;
                        f1aVar.setReportChanges(true);
                        f1aVar.setDelegate(new jj3((Object) frameLayout3, (byte) 5));
                        f1aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(f1aVar, que.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new kg5(launchActivity);
                }
                frameLayout.setLayoutParams(new z99(-1, -2));
                return new na9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                snbVar = new xnb(context5);
                            } else {
                                View gpbVar3 = new gpb(context5);
                                nrb.h(pqb.d6, null, gpbVar3);
                                snbVar = gpbVar3;
                            }
                        } else {
                            snbVar = new efa(context5, (ck9) null);
                        }
                    } else {
                        snb snbVar2 = new snb(context5);
                        snbVar2.setMultilineDetail(true);
                        nrb.h(pqb.d6, null, snbVar2);
                        snbVar = snbVar2;
                    }
                } else {
                    View kg5Var3 = new kg5(context5);
                    nrb.h(pqb.d6, null, kg5Var3);
                    snbVar = kg5Var3;
                }
                return uv6.h(snbVar, snbVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    kqbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    kg5Var2 = new kg5(context6, kqbVar);
                } else if (i == 1) {
                    kqbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    kg5Var2 = new lnb(context6, kqbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        kqbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        kg5Var2 = new pq7((Context) obj2, 21, 64, true, kqbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            kqbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            kg5Var2 = new xnb(context6, kqbVar5);
                        } else {
                            kqbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            kg5Var2 = new gpb(0, kqbVar4, context6);
                        }
                    } else {
                        kg5Var2 = new efa(context6, (ck9) null);
                    }
                } else {
                    kg5Var2 = new snb(context6);
                }
                return new na9(kg5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                lnbVar = new xnb(context7);
                            } else {
                                lnbVar = new q08(context7);
                                lnbVar.setTag(-33024);
                            }
                        } else {
                            lnbVar = new kg5(context7);
                        }
                    } else {
                        lnbVar = new gpb(context7);
                    }
                } else {
                    lnbVar = new lnb(context7);
                }
                return new na9(lnbVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new hp6[4];
                frameLayout4.a = new kb8[4];
                for (int i6 = 0; i6 < 4; i6++) {
                    frameLayout4.a[i6] = new kb8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i6]);
                    frameLayout4.a[i6].setVisibility(4);
                    frameLayout4.a[i6].setTag(Integer.valueOf(i6));
                    frameLayout4.a[i6].setOnClickListener(new ls7(frameLayout4, (byte) 14));
                }
                frameLayout4.setDelegate(new t08(this, (byte) 4));
                return new na9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    kqb kqbVar7 = ((ab8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new uj7(frameLayout5, (byte) 7);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, que.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    nrb.X(textView3, pqb.qg, kqbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, que.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context9);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = gl.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, que.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new t08(this, (byte) 5));
                    ja8Var = frameLayout5;
                } else {
                    ja8 ja8Var2 = new ja8(context9);
                    ja8Var2.setOnClickListener(new ls7(this, (byte) 12));
                    ja8Var = ja8Var2;
                }
                return new na9(ja8Var);
            case 12:
                jb8 jb8Var = (jb8) obj;
                boolean z2 = jb8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                rp3 rp3Var = new rp3(context10, null);
                                rp3Var.setForceDarkTheme(z2);
                                hnbVar = rp3Var;
                            } else {
                                hnb hnbVar2 = new hnb(23, context10, true);
                                hnbVar2.setLayoutParams(new z99(-1, -2));
                                hnbVar = hnbVar2;
                                if (z2) {
                                    nrb.W(hnbVar2.a, jb8Var.w0, null);
                                    nrb.s(hnbVar2.e, pqb.ih, null, PorterDuff.Mode.MULTIPLY);
                                    hnbVar = hnbVar2;
                                }
                            }
                        } else {
                            hnbVar = new mha(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new z99(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, que.c(-1.0f, -1));
                        hnbVar = frameLayout6;
                    }
                } else {
                    ba8 ba8Var = new ba8(context10, null);
                    ba8Var.setDelegate(new gb8(this));
                    FrameLayout checkFrame = ba8Var.getCheckFrame();
                    if (jb8Var.U == 0) {
                        i4 = 0;
                    }
                    checkFrame.setVisibility(i4);
                    hnbVar = ba8Var;
                }
                return new na9(hnbVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                de0 de0Var = new de0(context11);
                frameLayout7.a = de0Var;
                de0Var.setRoundRadius(gl.M(4.0f));
                frameLayout7.addView(de0Var, que.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, que.e(42, 42, 53));
                nb8 nb8Var = new nb8(context11);
                frameLayout7.e = nb8Var;
                nb8Var.setWillNotDraw(false);
                nb8Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
                frameLayout7.addView(nb8Var, que.e(-1, 16, 83));
                nb8Var.addView(me4.k(context11, 2131231469), que.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                nb8Var.addView(textView4, que.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                xg2 xg2Var2 = new xg2(24, null, context11);
                frameLayout7.c = xg2Var2;
                xg2Var2.setDrawBackgroundAsArc(11);
                xg2Var2.b(pqb.W9, pqb.X9, pqb.V9);
                frameLayout7.addView(xg2Var2, que.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                xg2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new ls7(this, (byte) 16));
                return new na9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        efaVar2 = new nz8((ProxyListActivity) obj, context12);
                                        nrb.h(pqb.d6, null, efaVar2);
                                    } else {
                                        efaVar2 = new mpa(context12, null);
                                        nrb.h(pqb.d6, null, efaVar2);
                                    }
                                } else {
                                    efaVar2 = new xnb(context12);
                                }
                            } else {
                                efaVar2 = new lnb(context12);
                                nrb.h(pqb.d6, null, efaVar2);
                            }
                        } else {
                            efaVar2 = new kg5(context12);
                            nrb.h(pqb.d6, null, efaVar2);
                        }
                    } else {
                        efaVar2 = new gpb(context12);
                        nrb.h(pqb.d6, null, efaVar2);
                    }
                } else {
                    efaVar2 = new efa(context12, (ck9) null);
                }
                return uv6.h(efaVar2, efaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                pma pmaVar = (pma) obj;
                if (i != 0) {
                    FrameLayout ot8Var = new ot8(context13, (byte) 8);
                    ot8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    pmaVar.o1 = textView5;
                    nrb.X(textView5, pqb.J5, pmaVar.J0);
                    pmaVar.o1.setTextSize(1, 14.0f);
                    pmaVar.o1.setGravity(17);
                    pmaVar.o1.setPadding(0, 0, 0, gl.M(8.0f));
                    ot8Var.addView(pmaVar.o1, que.c(40.0f, -1));
                    frameLayout2 = ot8Var;
                } else {
                    frameLayout2 = new mma(54, pmaVar.J0, context13, false);
                }
                return new na9(frameLayout2);
            case 16:
                return new na9(new phb((qhb) obj, ((qhb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    yb6Var = new xf3(context14, false);
                } else {
                    yb6Var = new yb6(context14);
                }
                yb6Var.setLayoutParams(new z99(-1, -2));
                return new na9(yb6Var);
            default:
                return new na9(new jlc((llc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(na9 na9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                g72 g72Var = (g72) obj;
                kj8 kj8Var = g72Var.n1;
                boolean z = g72Var.n;
                int i3 = na9Var.f;
                View view = na9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    bk8 bk8Var = (bk8) view;
                    bk8Var.setTag(1);
                    CharSequence charSequence2 = g72Var.O;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743698;
                    } else {
                        i2 = 2131746167;
                    }
                    bk8Var.o(charSequence, sc6.M0(i2, null), true);
                    bk8Var.setTag(null);
                    g72Var.h0(na9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    bk8 bk8Var2 = (bk8) view;
                    bk8Var2.setTag(1);
                    CharSequence charSequence3 = g72Var.P;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    bk8Var2.o(charSequence, sc6.M0(2131746168, null), false);
                    bk8Var2.setTag(null);
                    bk8Var2.e.a(kj8Var.b(-2), false);
                    g72Var.h0(na9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = na9Var.b();
                    bk8 bk8Var3 = (bk8) view;
                    bk8Var3.setTag(1);
                    bk8Var3.a.a(g72Var.c0, false);
                    int i4 = b2 - g72Var.u0;
                    CharSequence charSequence4 = g72Var.L[i4];
                    if (z) {
                        i = 2131743700;
                    } else {
                        i = 2131747493;
                    }
                    bk8Var3.o(charSequence4, sc6.M0(i, null), true);
                    bk8Var3.setTag(null);
                    if (g72Var.l0 == b2) {
                        EditTextBoldCursor textView = bk8Var3.getTextView();
                        textView.requestFocus();
                        gl.F3(textView);
                        g72Var.l0 = -1;
                    }
                    if (!z) {
                        bk8Var3.e.a(kj8Var.b(i4), false);
                    }
                    g72Var.h0(b2, view);
                    return;
                } else if (i3 == 7) {
                    bk8 bk8Var4 = (bk8) view;
                    bk8Var4.setTag(1);
                    CharSequence charSequence5 = g72Var.Q;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    bk8Var4.o(charSequence, sc6.M0(2131754467, null), false);
                    bk8Var4.setTag(null);
                    if (!z) {
                        bk8Var4.e.a(kj8Var.b(-3), false);
                    }
                    g72Var.h0(na9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (na9Var.f == 3) {
                    lnb lnbVar = (lnb) na9Var.a;
                    int b3 = na9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        lnbVar.setChecked(kha.A0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        lnbVar.setChecked(kha.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        lnbVar.setChecked(kha.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        lnbVar.setChecked(kha.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = kha.a;
                        lnbVar.setChecked(l96.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = kha.a;
                        lnbVar.setChecked(l96.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (na9Var.f == 3) {
                    lnb lnbVar2 = (lnb) na9Var.a;
                    int b4 = na9Var.b();
                    if (b4 == ProxyListActivity.Y(proxyListActivity)) {
                        lnbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        lnbVar2.setChecked(kha.W0);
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
    public final void z(na9 na9Var) {
        switch (this.c) {
            case 1:
                g72 g72Var = (g72) this.e;
                int i = na9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((bk8) na9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (g72Var.J) {
                            y62 y62Var = g72Var.y;
                            if (y62Var != null) {
                                y62Var.f();
                            }
                            g72Var.Y(true);
                        }
                        g72Var.h1 = null;
                        textView.clearFocus();
                        gl.u1(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public s20(hm4 hm4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = hm4Var;
        this.d = launchActivity;
    }

    public s20(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public s20(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
