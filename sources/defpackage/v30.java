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
public final class v30 extends be9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public v30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        nh3 nh3Var = new nh3();
        nh3Var.a = fg6.M0(2131743766, null);
        nh3Var.b = fg6.M0(2131743758, null);
        nh3Var.c = (byte) 0;
        nh3Var.d = (byte) 0;
        nh3Var.e = true;
        nh3Var.f = false;
        nh3Var.g = (byte) 0;
        nh3Var.h = currentTimeMillis;
        nh3Var.i = false;
        nh3Var.j = false;
        nh3Var.k = 2;
        arrayList.add(nh3Var);
        nh3 nh3Var2 = new nh3();
        nh3Var2.a = fg6.M0(2131743765, null);
        nh3Var2.b = fg6.M0(2131743757, null);
        nh3Var2.c = (byte) 1;
        nh3Var2.d = (byte) 2;
        nh3Var2.e = false;
        nh3Var2.f = false;
        nh3Var2.g = (byte) 0;
        nh3Var2.h = currentTimeMillis - 3600;
        nh3Var2.i = false;
        nh3Var2.j = false;
        nh3Var2.k = -1;
        arrayList.add(nh3Var2);
        nh3 nh3Var3 = new nh3();
        nh3Var3.a = fg6.M0(2131743764, null);
        nh3Var3.b = fg6.M0(2131743756, null);
        nh3Var3.c = (byte) 2;
        nh3Var3.d = (byte) 3;
        nh3Var3.e = false;
        nh3Var3.f = true;
        nh3Var3.g = (byte) 0;
        nh3Var3.h = currentTimeMillis - 7200;
        nh3Var3.i = false;
        nh3Var3.j = true;
        nh3Var3.k = -1;
        arrayList.add(nh3Var3);
        nh3 nh3Var4 = new nh3();
        nh3Var4.a = fg6.M0(2131743763, null);
        nh3Var4.b = fg6.M0(2131743755, null);
        nh3Var4.c = (byte) 3;
        nh3Var4.d = (byte) 0;
        nh3Var4.e = false;
        nh3Var4.f = false;
        nh3Var4.g = (byte) 2;
        nh3Var4.h = currentTimeMillis - 10800;
        nh3Var4.i = false;
        nh3Var4.j = false;
        nh3Var4.k = -1;
        arrayList.add(nh3Var4);
        nh3 nh3Var5 = new nh3();
        nh3Var5.a = fg6.M0(2131743762, null);
        nh3Var5.b = fg6.M0(2131743754, null);
        nh3Var5.c = (byte) 4;
        nh3Var5.d = (byte) 0;
        nh3Var5.e = false;
        nh3Var5.f = false;
        nh3Var5.g = (byte) 1;
        nh3Var5.h = currentTimeMillis - 14400;
        nh3Var5.i = false;
        nh3Var5.j = false;
        nh3Var5.k = 2;
        arrayList.add(nh3Var5);
        nh3 nh3Var6 = new nh3();
        nh3Var6.a = fg6.M0(2131743761, null);
        nh3Var6.b = fg6.M0(2131743753, null);
        nh3Var6.c = (byte) 5;
        nh3Var6.d = (byte) 0;
        nh3Var6.e = false;
        nh3Var6.f = false;
        nh3Var6.g = (byte) 0;
        nh3Var6.h = currentTimeMillis - 18000;
        nh3Var6.i = false;
        nh3Var6.j = false;
        nh3Var6.k = -1;
        arrayList.add(nh3Var6);
        nh3 nh3Var7 = new nh3();
        nh3Var7.a = fg6.M0(2131743760, null);
        nh3Var7.b = fg6.M0(2131743752, null);
        nh3Var7.c = (byte) 6;
        nh3Var7.d = (byte) 0;
        nh3Var7.e = false;
        nh3Var7.f = false;
        nh3Var7.g = (byte) 0;
        nh3Var7.h = currentTimeMillis - 21600;
        nh3Var7.i = true;
        nh3Var7.j = false;
        nh3Var7.k = -1;
        arrayList.add(nh3Var7);
        nh3 nh3Var8 = new nh3();
        nh3Var8.a = fg6.M0(2131743759, null);
        nh3Var8.b = fg6.M0(2131743751, null);
        nh3Var8.c = (byte) 0;
        nh3Var8.d = (byte) 0;
        nh3Var8.e = false;
        nh3Var8.f = false;
        nh3Var8.g = (byte) 0;
        nh3Var8.h = currentTimeMillis - 25200;
        nh3Var8.i = true;
        nh3Var8.j = false;
        nh3Var8.k = -1;
        arrayList.add(nh3Var8);
    }

    private final void G(defpackage.ef9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v30.G(ef9, int):void");
    }

    private final void H(ef9 ef9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            g58 g58Var = (g58) view;
                            g58Var.a.f(2131624323, 100, 100, null);
                            g58Var.a.d();
                            return;
                        }
                        return;
                    }
                    vj5 vj5Var = (vj5) view;
                    vj5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        vj5Var.setText(fg6.M0(2131745516, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        vj5Var.setText(fg6.M0(2131742671, null));
                        return;
                    } else {
                        return;
                    }
                }
                atb atbVar = (atb) view;
                if (i == passcodeActivity.H) {
                    atbVar.setText(fg6.M0(2131747330, null));
                    atbVar.setBackground(null);
                    atbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    atbVar.setText(fg6.M0(2131753782, null));
                    db6 textView = atbVar.getTextView();
                    if (fg6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    atbVar.setText(fg6.M0(2131742670, null));
                    db6 textView2 = atbVar.getTextView();
                    if (fg6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    atbVar.setText(fg6.M0(2131745515, null));
                    db6 textView3 = atbVar.getTextView();
                    if (fg6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            iub iubVar = (iub) view;
            if (i == PasscodeActivity.a0(passcodeActivity)) {
                iubVar.b(fg6.M0(2131752518, null), true);
                if (fma.r.isEmpty()) {
                    int i4 = svb.E6;
                    iubVar.setTag(Integer.valueOf(i4));
                    qwb.X(iubVar.getTextView(), i4, null);
                    return;
                }
                int i5 = svb.G6;
                iubVar.setTag(Integer.valueOf(i5));
                qwb.X(iubVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Z(passcodeActivity)) {
                int i6 = fma.x;
                if (i6 == 0) {
                    a0 = fg6.a0("AutoLockDisabled", null, 2131753784, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = fg6.a0("AutoLockInTime", null, 2131753783, fg6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = fg6.a0("AutoLockInTime", null, 2131753783, fg6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = fg6.a0("AutoLockInTime", null, 2131753783, fg6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                iubVar.c(fg6.M0(2131753785, null), a0, false, true);
                int i7 = svb.G6;
                iubVar.setTag(Integer.valueOf(i7));
                qwb.X(iubVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.b0(passcodeActivity)) {
                iubVar.b(fg6.M0(2131751391, null), false);
                int i8 = svb.q7;
                iubVar.setTag(Integer.valueOf(i8));
                qwb.X(iubVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        osb osbVar = (osb) view;
        if (i == PasscodeActivity.c0(passcodeActivity)) {
            osbVar.f(fg6.M0(2131743470, null), fma.C, false);
        } else if (i == passcodeActivity.O) {
            osbVar.f(fg6.M0(2131745514, null), fma.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = fg6.M0(2131742759, null);
            if (!c.D(PasscodeActivity.j0(passcodeActivity)).e() || !c.D(PasscodeActivity.k0(passcodeActivity)).U()) {
                z = false;
            }
            osbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            osbVar.f(fg6.M0(2131742758, null), c.D(PasscodeActivity.l0(passcodeActivity)).V(), false);
        }
    }

    private final void I(ef9 ef9Var, int i) {
        rf8 rf8Var = (rf8) this.e;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                af8 af8Var = (af8) view;
                af8Var.setTag(Integer.valueOf(i));
                if (i == rf8Var.E) {
                    af8Var.a(rf8Var.O, fg6.M0(2131743709, null));
                    return;
                } else if (i == rf8Var.F) {
                    af8Var.a(rf8Var.P, fg6.M0(2131743710, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        cf8 cf8Var = (cf8) view;
        cf8Var.setTag(Integer.valueOf(i));
        if (i == rf8Var.b) {
            cf8Var.a(fg6.M0(2131751084, null), 0, rf8Var.H);
        } else if (i == rf8Var.r) {
            cf8Var.a(fg6.M0(2131749049, null), -100, rf8Var.Q);
        } else if (i == rf8Var.d) {
            cf8Var.a(fg6.M0(2131751727, null), -100, rf8Var.J);
        } else if (i == rf8Var.c) {
            cf8Var.a(fg6.M0(2131750815, null), -100, rf8Var.I);
        } else if (i == rf8Var.f) {
            cf8Var.a(fg6.M0(2131742449, null), -100, rf8Var.K);
        } else if (i == rf8Var.e) {
            cf8Var.a(fg6.M0(2131745620, null), -100, rf8Var.L);
        } else if (i == rf8Var.w) {
            cf8Var.a(fg6.M0(2131743118, null), 0, rf8Var.S);
        } else if (i == rf8Var.s) {
            cf8Var.a(fg6.M0(2131745138, null), -100, rf8Var.R);
        } else if (i == rf8Var.x) {
            cf8Var.a(fg6.M0(2131749288, null), 0, rf8Var.T);
        } else if (i == rf8Var.y) {
            cf8Var.a(fg6.M0(2131745040, null), 0, rf8Var.V);
        } else if (i == rf8Var.h) {
            cf8Var.a(fg6.M0(2131750804, null), 0, rf8Var.M);
        } else if (i == rf8Var.n) {
            cf8Var.a(fg6.M0(2131744966, null), 0, rf8Var.N);
        }
    }

    private final void J(ef9 ef9Var, int i) {
        boolean Q0;
        boolean z;
        zf8 zf8Var = (zf8) this.e;
        ss6 ss6Var = zf8Var.K;
        ArrayList arrayList = zf8Var.n;
        ArrayList arrayList2 = zf8Var.c;
        HashMap hashMap = zf8Var.b;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        ksb ksbVar = (ksb) view;
                        if (i < arrayList.size()) {
                            ksbVar.o(2131232335, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            ksbVar.o(2131232102, fg6.M0(2131752025, null), false);
                            return;
                        }
                    }
                    return;
                }
                ct6 ct6Var = (ct6) ss6Var.e.get(i);
                hma hmaVar = (hma) view;
                hmaVar.setPhotoEntry(ct6Var);
                hmaVar.b(hashMap.containsKey(Integer.valueOf(ct6Var.C)), false);
                hmaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = zf8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        se8 se8Var = (se8) view;
        se8Var.setItemSize(zf8Var.S);
        gf0 imageView = se8Var.getImageView();
        se8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (ss6Var != null) {
            ct6 ct6Var2 = (ct6) ss6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            se8Var.e(ct6Var2, z, true, false, false);
            int i5 = ct6Var2.C;
            if (zf8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            se8Var.c(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(ct6Var2.I);
        } else {
            gt6 gt6Var = (gt6) zf8Var.f.get(i);
            se8Var.f(gt6Var);
            se8Var.getVideoInfoContainer().setVisibility(4);
            if (zf8Var.e) {
                i3 = arrayList2.indexOf(gt6Var.B);
            }
            se8Var.c(i3, hashMap.containsKey(gt6Var.B), false);
            Q0 = PhotoViewer.Q0(gt6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        se8Var.getCheckBox().setVisibility((zf8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(ef9 ef9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        eg8 eg8Var = (eg8) ef9Var.a;
        int M = ul.M(85.0f);
        if (i != 0) {
            i2 = ul.M(6.0f);
        } else {
            i2 = 0;
        }
        eg8Var.f = M;
        ii2 ii2Var = eg8Var.c;
        gf0 gf0Var = eg8Var.a;
        dg8 dg8Var = eg8Var.e;
        eg8Var.h = i2;
        ((FrameLayout.LayoutParams) eg8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) gf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) dg8Var.getLayoutParams()).rightMargin = i2;
        gf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof ct6) {
            ct6 ct6Var = (ct6) obj;
            int i3 = ct6Var.C;
            eg8Var.setTag(ct6Var);
            dg8Var.setVisibility(4);
            String str = ct6Var.c;
            if (str != null) {
                gf0Var.p(str, null, context.getResources().getDrawable(2131232474));
            } else if (ct6Var.I != null) {
                gf0Var.s(ct6Var.J, ct6Var.K, true);
                if (ct6Var.b && !ct6Var.d()) {
                    dg8Var.setVisibility(0);
                    eg8Var.d.setText(ul.h0(ct6Var.E, false, false));
                    gf0Var.p("vthumb://" + i3 + ":" + ct6Var.I, null, context.getResources().getDrawable(2131232474));
                } else {
                    StringBuilder m = to9.m(i3, "thumb://", ":");
                    m.append(ct6Var.I);
                    gf0Var.p(m.toString(), null, context.getResources().getDrawable(2131232474));
                }
            } else {
                gf0Var.setImageResource(2131232474);
            }
            ii2Var.a.f(-1, true, false);
            ii2Var.setVisibility(0);
        } else if (obj instanceof gt6) {
            gt6 gt6Var = (gt6) obj;
            eg8Var.setTag(gt6Var);
            eg8Var.setImage(gt6Var);
            dg8Var.setVisibility(4);
            ii2Var.a.f(-1, true, false);
            ii2Var.setVisibility(0);
        }
    }

    private final void L(ef9 ef9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                iub iubVar = (iub) view;
                qwb.X(iubVar.getTextView(), svb.G6, null);
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M0 = fg6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    iubVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    qwb.X(iubVar.getTextView(), svb.p7, null);
                    iubVar.b(fg6.M0(2131751538, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                vj5 vj5Var = (vj5) view;
                if (i == proxyListActivity.h) {
                    vj5Var.setText(fg6.M0(2131746280, null));
                    return;
                }
                return;
            case 3:
                osb osbVar = (osb) view;
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M02 = fg6.M0(2131743380, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    osbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    osbVar.f(fg6.M0(2131743382, null), fma.V0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                atb atbVar = (atb) view;
                if (i == proxyListActivity.y) {
                    atbVar.setText(fg6.M0(2131746278, null));
                    return;
                }
                return;
            case 5:
                i49 i49Var = (i49) view;
                ema emaVar = (ema) arrayList2.get(i - proxyListActivity.n);
                i49Var.setProxy(emaVar);
                if (fma.w1 == emaVar) {
                    z = true;
                } else {
                    z = false;
                }
                i49Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                i49Var.h = contains;
                i49Var.f.a(contains, false);
                i49Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    nua nuaVar = (nua) view;
                    ArrayList arrayList3 = new ArrayList(j49.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = fg6.a0(null, null, 2131746277, arrayList3.get(i3));
                    }
                    nuaVar.setCallback(new hb8((byte) 13));
                    nuaVar.b(fma.W0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(ef9 ef9Var, int i) {
        TextView textView;
        nra nraVar = (nra) this.e;
        int i2 = ef9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = nraVar.k1) != null) {
                textView.setText(fg6.a0("SharingLiveLocationTitle", null, 2131745065, fg6.G(zh6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((kra) ef9Var.a).setDialog(nra.y0(i - 1));
    }

    private final void N(ef9 ef9Var, int i) {
        String str;
        qmb qmbVar = (qmb) ef9Var.a;
        rmb rmbVar = (rmb) this.d;
        ArrayList arrayList = rmbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((uw6) arrayList.get(i)).a;
        }
        int direction = rmbVar.getDirection();
        int i2 = qmb.h;
        qmbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = qmbVar.b;
                if (!(drawable instanceof jm) || ((jm) drawable).h() != parseLong) {
                    qmbVar.setImageDrawable(jm.m(uic.t0, parseLong, null, qmbVar.f.d()));
                }
            } catch (Exception unused) {
                qmbVar.setImageDrawable(null);
            }
        } else {
            qmbVar.setImageDrawable(yx3.f(str));
        }
        if (qmbVar.d != direction) {
            qmbVar.d = direction;
            qmbVar.requestLayout();
        }
    }

    private final void O(ef9 ef9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ef9Var.f == 0) {
            sh3 sh3Var = (sh3) ef9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            sh3Var.s2 = z;
            sh3Var.setDialog((nh3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = ef9Var.b();
                if (b2 != 1 && (!MediaController.v0(mw9.Z((mw9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = ef9Var.b();
                t82 t82Var = (t82) obj;
                if (b3 != t82Var.G0 && b3 != t82Var.S0 && b3 != t82Var.N0 && b3 != t82Var.R0 && b3 != t82Var.O0 && b3 != t82Var.T0 && b3 != t82Var.P0 && b3 != t82Var.Q0 && b3 != t82Var.U0 && b3 != t82Var.V0 && b3 != t82Var.Z0.b && b3 != t82Var.Y0.b && b3 != t82Var.X0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = ef9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.e0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = ef9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.f0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.a0(dataSettingsActivity) && b5 != DataSettingsActivity.Z(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != DataSettingsActivity.e0(dataSettingsActivity) && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.b0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (er8.G(3)[ef9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = ef9Var.b();
                lm6 lm6Var = (lm6) obj;
                if (b6 != lm6Var.c && b6 != lm6Var.d && b6 != lm6Var.e && b6 != lm6Var.f && b6 != lm6Var.h && b6 != lm6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = ef9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = ef9Var.b();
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
                zf8 zf8Var = (zf8) obj;
                if (zf8Var.K == null) {
                    if (TextUtils.isEmpty(zf8Var.w)) {
                        if (ef9Var.f != 3) {
                            return false;
                        }
                    } else if (ef9Var.b() >= zf8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = ef9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.a0(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.Z(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (ef9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (ef9Var.f == 1) {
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
            ema emaVar = (ema) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(emaVar)) {
                arrayList.remove(emaVar);
            } else {
                arrayList.add(emaVar);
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
                return ((t82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((nj4) obj).h.size();
            case 5:
                int size = ((ik4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((oo4) obj).F.size();
            case 7:
                return ((lm6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                le8 le8Var = (le8) obj;
                ArrayList arrayList = le8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / le8Var.n);
            case 11:
                return ((rf8) obj).G;
            case 12:
                zf8 zf8Var = (zf8) obj;
                ArrayList arrayList2 = zf8Var.n;
                ArrayList arrayList3 = zf8Var.f;
                ss6 ss6Var = zf8Var.K;
                if (ss6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(zf8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!zf8Var.s ? 1 : 0);
                }
                return ss6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                wj8 wj8Var = photoViewer.d;
                if (wj8Var == null || wj8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return zh6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((rmb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((sqc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((nj4) obj).m0.get(i);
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
                    return ((ema) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((rmb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((uw6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((pqc) ((sqc) obj).h.get(i)).a;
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
                t82 t82Var = (t82) obj;
                if (i != t82Var.N0 && i != t82Var.R0 && i != t82Var.S0 && i != t82Var.O0 && i != t82Var.P0 && i != t82Var.Q0 && i != t82Var.T0 && i != t82Var.Y0.b && i != t82Var.Z0.b) {
                    if (i == t82Var.x0 || i == t82Var.E0 || i == t82Var.I0 || i == t82Var.A0) {
                        return 0;
                    }
                    if (i == t82Var.D0) {
                        return 1;
                    }
                    if (i == t82Var.H0 || i == t82Var.J0 || i == t82Var.C0 || i == t82Var.W0) {
                        return 2;
                    }
                    if (i == t82Var.G0 || i == t82Var.U0 || i == t82Var.X0) {
                        return 3;
                    }
                    if (i == t82Var.y0) {
                        return 4;
                    }
                    if (i == t82Var.z0) {
                        return 11;
                    }
                    if (i == t82Var.B0) {
                        return 7;
                    }
                    if (i == t82Var.K0 || i == t82Var.L0 || i == t82Var.V0) {
                        return 6;
                    }
                    if (i == t82Var.M0) {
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
                return er8.F(((go4) ((oo4) obj).F.get(i)).b);
            case 7:
                lm6 lm6Var = (lm6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == lm6Var.c || i == lm6Var.d || i == lm6Var.e || i == lm6Var.f || i == lm6Var.h) {
                    return 1;
                }
                if (i == lm6Var.n) {
                    return 2;
                }
                if (i != lm6Var.r) {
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
                rf8 rf8Var = (rf8) obj;
                if (i == rf8Var.E || i == rf8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                zf8 zf8Var = (zf8) obj;
                ArrayList arrayList = zf8Var.f;
                if (zf8Var.Z) {
                    return 2;
                }
                if (zf8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == zf8Var.n.size()) {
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
    public final void t(defpackage.ef9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v30.t(ef9, int):void");
    }

    @Override
    public final void u(ef9 ef9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = ef9Var.f;
                View view = ef9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    i49 i49Var = (i49) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != i49Var.h) {
                        i49Var.h = contains;
                        i49Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        i49Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (ef9Var.f == 3 && list.contains(0)) {
                    osb osbVar = (osb) view;
                    if (i == ProxyListActivity.a0(proxyListActivity)) {
                        osbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        osbVar.setChecked(fma.V0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(ef9Var, i);
                    return;
                }
            default:
                super.u(ef9Var, i, list);
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        iub iubVar;
        int i2;
        q82 vj5Var;
        int i3;
        r82 r82Var;
        nua nuaVar;
        View xjaVar;
        FrameLayout frameLayout;
        vsb vsbVar;
        View vj5Var2;
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        nvb nvbVar4;
        nvb nvbVar5;
        View osbVar;
        af8 af8Var;
        ksb ksbVar;
        View xjaVar2;
        FrameLayout frameLayout2;
        View kf6Var;
        byte b = this.c;
        int i4 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    iubVar = new vj5(context);
                } else if (i == 1) {
                    iubVar = new osb(context);
                } else if (i == 2) {
                    iub iubVar2 = new iub(context);
                    iubVar2.setCanDisable(true);
                    iubVar = iubVar2;
                } else {
                    iubVar = new atb(context);
                }
                iubVar.setLayoutParams(new qe9(-1, -2));
                return new ef9(iubVar);
            case 1:
                Context context2 = (Context) obj2;
                t82 t82Var = (t82) obj;
                boolean z = t82Var.J;
                nvb nvbVar6 = t82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        vj5Var = new vj5((Context) obj2, svb.L6, 21, 15, false, t82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View xjaVar3 = new xja(context2, (to9) null);
                        new uo2(new ColorDrawable(svb.w0(svb.a7, nvbVar6)), svb.X0(context2, 2131231235, svb.b7)).x = true;
                        vj5Var = xjaVar3;
                        break;
                    case 2:
                        i2 = -2;
                        vj5Var = new atb(context2, nvbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        vj5Var = new ksb(context2, nvbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        o82 o82Var = new o82(this, (Context) obj2, t82Var.U ? 1 : 0, t82Var.c, i);
                        if (i == 11 && !z) {
                            o82Var.setTextRight(98);
                            o82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final v30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    v30 v30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((t82) v30Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((t82) v30Var.e).s0(-3);
                                            return;
                                        default:
                                            ((t82) v30Var.e).l0(view, (to8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        o82Var.e();
                        o82Var.setIconsColor(svb.o7);
                        o82Var.c(new p82(this, o82Var, i));
                        vj5Var = o82Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        r82 r82Var2 = new r82(this, (Context) obj2, t82Var.U ? 1 : 0, new View.OnClickListener(this) {
                            public final v30 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                v30 v30Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((t82) v30Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((t82) v30Var.e).s0(-3);
                                        return;
                                    default:
                                        ((t82) v30Var.e).l0(view, (to8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, t82Var.c);
                        if (!z) {
                            r82Var2.setTextRight(140);
                            r82Var2.b().setOnClickListener(new xc1(this, r82Var2, (byte) 12));
                        }
                        int i5 = svb.o7;
                        r82Var2.setIconsColor(i5);
                        ii2 ii2Var = r82Var2.r;
                        if (ii2Var != null) {
                            ii2Var.getCheckBoxBase().i(ul.M(6.0f));
                            CheckBoxBase checkBoxBase = ii2Var.getCheckBoxBase();
                            float f = r82Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        r82Var2.getCheckBox().b(-1, i5, svb.k7);
                        r82Var2.c(new vz(this, r82Var2, (byte) 2));
                        r82Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = r82Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new wf(this, r82Var2, (byte) 2));
                        textView.setOnKeyListener(new y6(r82Var2, (byte) 2));
                        r82Var = r82Var2;
                        i2 = i3;
                        vj5Var = r82Var;
                        break;
                    case 6:
                        i2 = -2;
                        vj5Var = new osb(context2, nvbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        q82 q82Var = new q82(this, context2, t82Var.U ? 1 : 0);
                        q82Var.e();
                        if (!z) {
                            q82Var.setTextRight(98);
                            q82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final v30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    v30 v30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((t82) v30Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((t82) v30Var.e).s0(-3);
                                            return;
                                        default:
                                            ((t82) v30Var.e).l0(view, (to8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        q82Var.setIconsColor(svb.o7);
                        q82Var.c(new vz(this, q82Var, (byte) 1));
                        vj5Var = q82Var;
                        break;
                    case 8:
                        i3 = -2;
                        View m82Var = new m82(context2, (byte) 0);
                        m82Var.setTag(-33024);
                        r82Var = m82Var;
                        i2 = i3;
                        vj5Var = r82Var;
                        break;
                    case 9:
                        i3 = -2;
                        View vbVar = new vb((byte) 6, context2, this);
                        vbVar.setTag(-33024);
                        r82Var = vbVar;
                        i2 = i3;
                        vj5Var = r82Var;
                        break;
                    case 10:
                        i3 = -2;
                        ro8 ro8Var = new ro8(context2, nvbVar6);
                        ro8Var.getCheckBox().setIcon(2131232537);
                        r82Var = ro8Var;
                        i2 = i3;
                        vj5Var = r82Var;
                        break;
                }
                return ez6.h(vj5Var, vj5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    nuaVar = new atb(context3);
                                } else {
                                    nuaVar = new jv7(context3);
                                }
                            } else {
                                nua nuaVar2 = new nua(context3, null);
                                nuaVar2.setCallback(new yv2(this, (byte) 13));
                                nuaVar = nuaVar2;
                            }
                        } else {
                            nuaVar = new vj5(context3);
                        }
                    } else {
                        nuaVar = new xja(context3, (to9) null);
                    }
                } else {
                    osb osbVar2 = new osb(context3);
                    osbVar2.d(svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
                    osbVar2.setTypeface(ul.o());
                    osbVar2.setHeight(56);
                    nuaVar = osbVar2;
                }
                return ez6.h(nuaVar, nuaVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        xjaVar = new ksb(context4);
                                    } else {
                                        xjaVar = new jv7(context4);
                                    }
                                } else {
                                    xjaVar = new atb(context4);
                                }
                            } else {
                                xjaVar = new osb(context4);
                            }
                        } else {
                            xjaVar = new vj5(context4, 22);
                        }
                    } else {
                        xjaVar = new iub(context4);
                    }
                } else {
                    xjaVar = new xja(context4, (to9) null);
                }
                return ez6.h(xjaVar, xjaVar, -1, -2);
            case 4:
                return new ef9(new lj4((nj4) obj, (Context) obj2));
            case 5:
                ky0 ky0Var = new ky0(0, null, (Activity) obj2);
                ky0Var.setBackground(null);
                ky0Var.setLayoutParams(new qe9(-1, -2));
                return new ef9(ky0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = er8.F(er8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new nd(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(ul.M(16.0f));
                        x5a x5aVar = new x5a(launchActivity);
                        frameLayout3.a = x5aVar;
                        x5aVar.setReportChanges(true);
                        x5aVar.setDelegate(new bu9((Object) frameLayout3, (byte) 28));
                        x5aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(x5aVar, n0f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new vj5(launchActivity);
                }
                frameLayout.setLayoutParams(new qe9(-1, -2));
                return new ef9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                vsbVar = new atb(context5);
                            } else {
                                View iubVar3 = new iub(context5);
                                qwb.h(svb.d6, null, iubVar3);
                                vsbVar = iubVar3;
                            }
                        } else {
                            vsbVar = new xja(context5, (to9) null);
                        }
                    } else {
                        vsb vsbVar2 = new vsb(context5);
                        vsbVar2.setMultilineDetail(true);
                        qwb.h(svb.d6, null, vsbVar2);
                        vsbVar = vsbVar2;
                    }
                } else {
                    View vj5Var3 = new vj5(context5);
                    qwb.h(svb.d6, null, vj5Var3);
                    vsbVar = vj5Var3;
                }
                return ez6.h(vsbVar, vsbVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    nvbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    vj5Var2 = new vj5(context6, nvbVar);
                } else if (i == 1) {
                    nvbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    vj5Var2 = new osb(context6, nvbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        nvbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        vj5Var2 = new jv7((Context) obj2, 21, 64, true, nvbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            nvbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            vj5Var2 = new atb(context6, nvbVar5);
                        } else {
                            nvbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            vj5Var2 = new iub(0, nvbVar4, context6);
                        }
                    } else {
                        vj5Var2 = new xja(context6, (to9) null);
                    }
                } else {
                    vj5Var2 = new vsb(context6);
                }
                return new ef9(vj5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                osbVar = new atb(context7);
                            } else {
                                osbVar = new g58(context7);
                                osbVar.setTag(-33024);
                            }
                        } else {
                            osbVar = new vj5(context7);
                        }
                    } else {
                        osbVar = new iub(context7);
                    }
                } else {
                    osbVar = new osb(context7);
                }
                return new ef9(osbVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new ss6[4];
                frameLayout4.a = new ag8[4];
                for (int i6 = 0; i6 < 4; i6++) {
                    frameLayout4.a[i6] = new ag8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i6]);
                    frameLayout4.a[i6].setVisibility(4);
                    frameLayout4.a[i6].setTag(Integer.valueOf(i6));
                    frameLayout4.a[i6].setOnClickListener(new os7(frameLayout4, (byte) 15));
                }
                frameLayout4.setDelegate(new z58(this, (byte) 3));
                return new ef9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    nvb nvbVar7 = ((rf8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new q97(frameLayout5, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, n0f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    qwb.X(textView3, svb.og, nvbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, n0f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context9);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = ul.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, n0f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new z58(this, (byte) 4));
                    af8Var = frameLayout5;
                } else {
                    af8 af8Var2 = new af8(context9);
                    af8Var2.setOnClickListener(new os7(this, (byte) 13));
                    af8Var = af8Var2;
                }
                return new ef9(af8Var);
            case 12:
                zf8 zf8Var = (zf8) obj;
                boolean z2 = zf8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                or3 or3Var = new or3(context10, null);
                                or3Var.setForceDarkTheme(z2);
                                ksbVar = or3Var;
                            } else {
                                ksb ksbVar2 = new ksb(23, context10, true);
                                ksbVar2.setLayoutParams(new qe9(-1, -2));
                                ksbVar = ksbVar2;
                                if (z2) {
                                    qwb.W(ksbVar2.a, zf8Var.w0, null);
                                    qwb.s(ksbVar2.e, svb.gh, null, PorterDuff.Mode.MULTIPLY);
                                    ksbVar = ksbVar2;
                                }
                            }
                        } else {
                            ksbVar = new hma(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new qe9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, n0f.c(-1.0f, -1));
                        ksbVar = frameLayout6;
                    }
                } else {
                    se8 se8Var = new se8(context10, null);
                    se8Var.setDelegate(new wf8(this));
                    FrameLayout checkFrame = se8Var.getCheckFrame();
                    if (zf8Var.U == 0) {
                        i4 = 0;
                    }
                    checkFrame.setVisibility(i4);
                    ksbVar = se8Var;
                }
                return new ef9(ksbVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                gf0 gf0Var = new gf0(context11);
                frameLayout7.a = gf0Var;
                gf0Var.setRoundRadius(ul.M(4.0f));
                frameLayout7.addView(gf0Var, n0f.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, n0f.e(42, 42, 53));
                dg8 dg8Var = new dg8(context11);
                frameLayout7.e = dg8Var;
                dg8Var.setWillNotDraw(false);
                dg8Var.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
                frameLayout7.addView(dg8Var, n0f.e(-1, 16, 83));
                dg8Var.addView(xg4.k(context11, 2131231469), n0f.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                dg8Var.addView(textView4, n0f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ii2 ii2Var2 = new ii2(24, null, context11);
                frameLayout7.c = ii2Var2;
                ii2Var2.setDrawBackgroundAsArc(11);
                ii2Var2.b(svb.W9, svb.X9, svb.V9);
                frameLayout7.addView(ii2Var2, n0f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ii2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new os7(this, (byte) 17));
                return new ef9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        xjaVar2 = new i49((ProxyListActivity) obj, context12);
                                        qwb.h(svb.d6, null, xjaVar2);
                                    } else {
                                        xjaVar2 = new nua(context12, null);
                                        qwb.h(svb.d6, null, xjaVar2);
                                    }
                                } else {
                                    xjaVar2 = new atb(context12);
                                }
                            } else {
                                xjaVar2 = new osb(context12);
                                qwb.h(svb.d6, null, xjaVar2);
                            }
                        } else {
                            xjaVar2 = new vj5(context12);
                            qwb.h(svb.d6, null, xjaVar2);
                        }
                    } else {
                        xjaVar2 = new iub(context12);
                        qwb.h(svb.d6, null, xjaVar2);
                    }
                } else {
                    xjaVar2 = new xja(context12, (to9) null);
                }
                return ez6.h(xjaVar2, xjaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                nra nraVar = (nra) obj;
                if (i != 0) {
                    FrameLayout gy8Var = new gy8(context13, (byte) 8);
                    gy8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    nraVar.k1 = textView5;
                    qwb.X(textView5, svb.J5, nraVar.H0);
                    nraVar.k1.setTextSize(1, 14.0f);
                    nraVar.k1.setGravity(17);
                    nraVar.k1.setPadding(0, 0, 0, ul.M(8.0f));
                    gy8Var.addView(nraVar.k1, n0f.c(40.0f, -1));
                    frameLayout2 = gy8Var;
                } else {
                    frameLayout2 = new kra(54, nraVar.H0, context13, false);
                }
                return new ef9(frameLayout2);
            case 16:
                return new ef9(new qmb((rmb) obj, ((rmb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    kf6Var = new sh3(context14, false);
                } else {
                    kf6Var = new kf6(context14);
                }
                kf6Var.setLayoutParams(new qe9(-1, -2));
                return new ef9(kf6Var);
            default:
                return new ef9(new qqc((sqc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(ef9 ef9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                t82 t82Var = (t82) obj;
                co8 co8Var = t82Var.z1;
                boolean z = t82Var.J;
                int i3 = ef9Var.f;
                View view = ef9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    to8 to8Var = (to8) view;
                    to8Var.setTag(1);
                    CharSequence charSequence2 = t82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743648;
                    } else {
                        i2 = 2131746123;
                    }
                    to8Var.o(charSequence, fg6.M0(i2, null), true);
                    to8Var.setTag(null);
                    t82Var.w0(ef9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    to8 to8Var2 = (to8) view;
                    to8Var2.setTag(1);
                    CharSequence charSequence3 = t82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    to8Var2.o(charSequence, fg6.M0(2131746124, null), false);
                    to8Var2.setTag(null);
                    to8Var2.e.a(co8Var.b(-2), false);
                    t82Var.w0(ef9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = ef9Var.b();
                    to8 to8Var3 = (to8) view;
                    to8Var3.setTag(1);
                    to8Var3.a.a(t82Var.n0, false);
                    int i4 = b2 - t82Var.F0;
                    CharSequence charSequence4 = t82Var.W[i4];
                    if (z) {
                        i = 2131743650;
                    } else {
                        i = 2131747449;
                    }
                    to8Var3.o(charSequence4, fg6.M0(i, null), true);
                    to8Var3.setTag(null);
                    if (t82Var.w0 == b2) {
                        EditTextBoldCursor textView = to8Var3.getTextView();
                        textView.requestFocus();
                        t82Var.d.w(textView);
                        t82Var.w0 = -1;
                    }
                    if (!z) {
                        to8Var3.e.a(co8Var.b(i4), false);
                    }
                    t82Var.w0(b2, view);
                    return;
                } else if (i3 == 7) {
                    to8 to8Var4 = (to8) view;
                    to8Var4.setTag(1);
                    CharSequence charSequence5 = t82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    to8Var4.o(charSequence, fg6.M0(2131754467, null), false);
                    to8Var4.setTag(null);
                    if (!z) {
                        to8Var4.e.a(co8Var.b(-3), false);
                    }
                    t82Var.w0(ef9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (ef9Var.f == 3) {
                    osb osbVar = (osb) ef9Var.a;
                    int b3 = ef9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        osbVar.setChecked(fma.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        osbVar.setChecked(fma.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        osbVar.setChecked(fma.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        osbVar.setChecked(fma.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = fma.a;
                        osbVar.setChecked(wc6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = fma.a;
                        osbVar.setChecked(wc6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ef9Var.f == 3) {
                    osb osbVar2 = (osb) ef9Var.a;
                    int b4 = ef9Var.b();
                    if (b4 == ProxyListActivity.a0(proxyListActivity)) {
                        osbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        osbVar2.setChecked(fma.V0);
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
    public final void z(ef9 ef9Var) {
        switch (this.c) {
            case 1:
                t82 t82Var = (t82) this.e;
                int i = ef9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((to8) ef9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (t82Var.U) {
                            l82 l82Var = t82Var.O;
                            if (l82Var != null) {
                                l82Var.f();
                            }
                            t82Var.n0(true);
                        }
                        t82Var.s1 = null;
                        textView.clearFocus();
                        t82Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public v30(oo4 oo4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = oo4Var;
        this.d = launchActivity;
    }

    public v30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public v30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
