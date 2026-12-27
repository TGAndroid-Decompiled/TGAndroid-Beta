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
public final class ma2 extends no9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public ma2(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ql3 ql3Var = new ql3();
        ql3Var.a = qo6.M0(2131743620, null);
        ql3Var.b = qo6.M0(2131743612, null);
        ql3Var.c = (byte) 0;
        ql3Var.d = (byte) 0;
        ql3Var.e = true;
        ql3Var.f = false;
        ql3Var.g = (byte) 0;
        ql3Var.h = currentTimeMillis;
        ql3Var.i = false;
        ql3Var.j = false;
        ql3Var.k = 2;
        arrayList.add(ql3Var);
        ql3 ql3Var2 = new ql3();
        ql3Var2.a = qo6.M0(2131743619, null);
        ql3Var2.b = qo6.M0(2131743611, null);
        ql3Var2.c = (byte) 1;
        ql3Var2.d = (byte) 2;
        ql3Var2.e = false;
        ql3Var2.f = false;
        ql3Var2.g = (byte) 0;
        ql3Var2.h = currentTimeMillis - 3600;
        ql3Var2.i = false;
        ql3Var2.j = false;
        ql3Var2.k = -1;
        arrayList.add(ql3Var2);
        ql3 ql3Var3 = new ql3();
        ql3Var3.a = qo6.M0(2131743618, null);
        ql3Var3.b = qo6.M0(2131743610, null);
        ql3Var3.c = (byte) 2;
        ql3Var3.d = (byte) 3;
        ql3Var3.e = false;
        ql3Var3.f = true;
        ql3Var3.g = (byte) 0;
        ql3Var3.h = currentTimeMillis - 7200;
        ql3Var3.i = false;
        ql3Var3.j = true;
        ql3Var3.k = -1;
        arrayList.add(ql3Var3);
        ql3 ql3Var4 = new ql3();
        ql3Var4.a = qo6.M0(2131743617, null);
        ql3Var4.b = qo6.M0(2131743609, null);
        ql3Var4.c = (byte) 3;
        ql3Var4.d = (byte) 0;
        ql3Var4.e = false;
        ql3Var4.f = false;
        ql3Var4.g = (byte) 2;
        ql3Var4.h = currentTimeMillis - 10800;
        ql3Var4.i = false;
        ql3Var4.j = false;
        ql3Var4.k = -1;
        arrayList.add(ql3Var4);
        ql3 ql3Var5 = new ql3();
        ql3Var5.a = qo6.M0(2131743616, null);
        ql3Var5.b = qo6.M0(2131743608, null);
        ql3Var5.c = (byte) 4;
        ql3Var5.d = (byte) 0;
        ql3Var5.e = false;
        ql3Var5.f = false;
        ql3Var5.g = (byte) 1;
        ql3Var5.h = currentTimeMillis - 14400;
        ql3Var5.i = false;
        ql3Var5.j = false;
        ql3Var5.k = 2;
        arrayList.add(ql3Var5);
        ql3 ql3Var6 = new ql3();
        ql3Var6.a = qo6.M0(2131743615, null);
        ql3Var6.b = qo6.M0(2131743607, null);
        ql3Var6.c = (byte) 5;
        ql3Var6.d = (byte) 0;
        ql3Var6.e = false;
        ql3Var6.f = false;
        ql3Var6.g = (byte) 0;
        ql3Var6.h = currentTimeMillis - 18000;
        ql3Var6.i = false;
        ql3Var6.j = false;
        ql3Var6.k = -1;
        arrayList.add(ql3Var6);
        ql3 ql3Var7 = new ql3();
        ql3Var7.a = qo6.M0(2131743614, null);
        ql3Var7.b = qo6.M0(2131743606, null);
        ql3Var7.c = (byte) 6;
        ql3Var7.d = (byte) 0;
        ql3Var7.e = false;
        ql3Var7.f = false;
        ql3Var7.g = (byte) 0;
        ql3Var7.h = currentTimeMillis - 21600;
        ql3Var7.i = true;
        ql3Var7.j = false;
        ql3Var7.k = -1;
        arrayList.add(ql3Var7);
        ql3 ql3Var8 = new ql3();
        ql3Var8.a = qo6.M0(2131743613, null);
        ql3Var8.b = qo6.M0(2131743605, null);
        ql3Var8.c = (byte) 0;
        ql3Var8.d = (byte) 0;
        ql3Var8.e = false;
        ql3Var8.f = false;
        ql3Var8.g = (byte) 0;
        ql3Var8.h = currentTimeMillis - 25200;
        ql3Var8.i = true;
        ql3Var8.j = false;
        ql3Var8.k = -1;
        arrayList.add(ql3Var8);
    }

    private final void G(defpackage.pp9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma2.G(pp9, int):void");
    }

    private final void H(pp9 pp9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            hf8 hf8Var = (hf8) view;
                            hf8Var.a.f(2131624337, 100, 100, null);
                            hf8Var.a.d();
                            return;
                        }
                        return;
                    }
                    or5 or5Var = (or5) view;
                    or5Var.setHeight(46);
                    if (i == passcodeActivity.Q) {
                        or5Var.setText(qo6.M0(2131745405, null));
                        return;
                    } else if (i == passcodeActivity.M) {
                        or5Var.setText(qo6.M0(2131742521, null));
                        return;
                    } else {
                        return;
                    }
                }
                xod xodVar = (xod) view;
                if (i == passcodeActivity.K) {
                    xodVar.setText(qo6.M0(2131747220, null));
                    xodVar.setBackground(null);
                    xodVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.L) {
                    xodVar.setText(qo6.M0(2131753751, null));
                    pj6 textView = xodVar.getTextView();
                    if (qo6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    xodVar.setText(qo6.M0(2131742520, null));
                    pj6 textView2 = xodVar.getTextView();
                    if (qo6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.S) {
                    xodVar.setText(qo6.M0(2131745404, null));
                    pj6 textView3 = xodVar.getTextView();
                    if (qo6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            fqd fqdVar = (fqd) view;
            if (i == PasscodeActivity.i0(passcodeActivity)) {
                fqdVar.b(qo6.M0(2131752487, null), true);
                if (pxa.q.isEmpty()) {
                    int i4 = ord.y6;
                    fqdVar.setTag(Integer.valueOf(i4));
                    qsd.X(fqdVar.getTextView(), i4, null);
                    return;
                }
                int i5 = ord.A6;
                fqdVar.setTag(Integer.valueOf(i5));
                qsd.X(fqdVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.h0(passcodeActivity)) {
                int i6 = pxa.w;
                if (i6 == 0) {
                    a0 = qo6.a0("AutoLockDisabled", null, 2131753753, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = qo6.a0("AutoLockInTime", null, 2131753752, qo6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = qo6.a0("AutoLockInTime", null, 2131753752, qo6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                fqdVar.c(qo6.M0(2131753754, null), a0, false, true);
                int i7 = ord.A6;
                fqdVar.setTag(Integer.valueOf(i7));
                qsd.X(fqdVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.j0(passcodeActivity)) {
                fqdVar.b(qo6.M0(2131751356, null), false);
                int i8 = ord.k7;
                fqdVar.setTag(Integer.valueOf(i8));
                qsd.X(fqdVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        lod lodVar = (lod) view;
        if (i == PasscodeActivity.k0(passcodeActivity)) {
            lodVar.f(qo6.M0(2131743322, null), pxa.B, false);
        } else if (i == passcodeActivity.R) {
            lodVar.f(qo6.M0(2131745403, null), pxa.y, false);
        } else if (i == passcodeActivity.O) {
            String M0 = qo6.M0(2131742609, null);
            if (!c.F(PasscodeActivity.r0(passcodeActivity)).e() || !c.F(PasscodeActivity.s0(passcodeActivity)).X()) {
                z = false;
            }
            lodVar.f(M0, z, false);
        } else if (i == passcodeActivity.N) {
            lodVar.f(qo6.M0(2131742608, null), c.F(PasscodeActivity.t0(passcodeActivity)).Y(), false);
        }
    }

    private final void I(pp9 pp9Var, int i) {
        sp8 sp8Var = (sp8) this.e;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                cp8 cp8Var = (cp8) view;
                cp8Var.setTag(Integer.valueOf(i));
                if (i == sp8Var.H) {
                    cp8Var.a(sp8Var.R, qo6.M0(2131743561, null));
                    return;
                } else if (i == sp8Var.I) {
                    cp8Var.a(sp8Var.S, qo6.M0(2131743562, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        dp8 dp8Var = (dp8) view;
        dp8Var.setTag(Integer.valueOf(i));
        if (i == sp8Var.b) {
            dp8Var.a(qo6.M0(2131751049, null), 0, sp8Var.K);
        } else if (i == sp8Var.r) {
            dp8Var.a(qo6.M0(2131748944, null), -100, sp8Var.T);
        } else if (i == sp8Var.d) {
            dp8Var.a(qo6.M0(2131751692, null), -100, sp8Var.M);
        } else if (i == sp8Var.c) {
            dp8Var.a(qo6.M0(2131750780, null), -100, sp8Var.L);
        } else if (i == sp8Var.f) {
            dp8Var.a(qo6.M0(2131742295, null), -100, sp8Var.N);
        } else if (i == sp8Var.e) {
            dp8Var.a(qo6.M0(2131745509, null), -100, sp8Var.O);
        } else if (i == sp8Var.w) {
            dp8Var.a(qo6.M0(2131742970, null), 0, sp8Var.V);
        } else if (i == sp8Var.s) {
            dp8Var.a(qo6.M0(2131745021, null), -100, sp8Var.U);
        } else if (i == sp8Var.x) {
            dp8Var.a(qo6.M0(2131749183, null), 0, sp8Var.W);
        } else if (i == sp8Var.y) {
            dp8Var.a(qo6.M0(2131744923, null), 0, sp8Var.b0);
        } else if (i == sp8Var.h) {
            dp8Var.a(qo6.M0(2131750769, null), 0, sp8Var.P);
        } else if (i == sp8Var.n) {
            dp8Var.a(qo6.M0(2131744820, null), 0, sp8Var.Q);
        }
    }

    private final void J(pp9 pp9Var, int i) {
        boolean R0;
        boolean z;
        bq8 bq8Var = (bq8) this.e;
        j17 j17Var = bq8Var.N;
        ArrayList arrayList = bq8Var.n;
        ArrayList arrayList2 = bq8Var.c;
        HashMap hashMap = bq8Var.b;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        hod hodVar = (hod) view;
                        if (i < arrayList.size()) {
                            hodVar.o(2131232342, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            hodVar.o(2131232109, qo6.M0(2131751990, null), false);
                            return;
                        }
                    }
                    return;
                }
                t17 t17Var = (t17) j17Var.e.get(i);
                rxa rxaVar = (rxa) view;
                rxaVar.setPhotoEntry(t17Var);
                rxaVar.b(hashMap.containsKey(Integer.valueOf(t17Var.C)), false);
                rxaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = bq8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        uo8 uo8Var = (uo8) view;
        uo8Var.setItemSize(bq8Var.V);
        uo8Var.setUnderColor(ord.v0(null, bq8Var.y0, false));
        vg0 imageView = uo8Var.getImageView();
        uo8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (j17Var != null) {
            t17 t17Var2 = (t17) j17Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            uo8Var.h(t17Var2, z, true, false, false);
            int i5 = t17Var2.C;
            if (bq8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            uo8Var.e(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            R0 = PhotoViewer.R0(t17Var2.I);
        } else {
            x17 x17Var = (x17) bq8Var.f.get(i);
            uo8Var.i(x17Var);
            uo8Var.getVideoInfoContainer().setVisibility(4);
            if (bq8Var.e) {
                i3 = arrayList2.indexOf(x17Var.B);
            }
            uo8Var.e(i3, hashMap.containsKey(x17Var.B), false);
            R0 = PhotoViewer.R0(x17Var.g());
        }
        imageView.getImageReceiver().u0(!R0, true);
        uo8Var.getCheckBox().setVisibility((bq8Var.X != 0 || R0) ? 8 : 8);
    }

    private final void K(pp9 pp9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        gq8 gq8Var = (gq8) pp9Var.a;
        int M = an.M(85.0f);
        if (i != 0) {
            i2 = an.M(6.0f);
        } else {
            i2 = 0;
        }
        gq8Var.f = M;
        wk2 wk2Var = gq8Var.c;
        vg0 vg0Var = gq8Var.a;
        fq8 fq8Var = gq8Var.e;
        gq8Var.h = i2;
        ((FrameLayout.LayoutParams) gq8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) vg0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) fq8Var.getLayoutParams()).rightMargin = i2;
        vg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof t17) {
            t17 t17Var = (t17) obj;
            int i3 = t17Var.C;
            gq8Var.setTag(t17Var);
            fq8Var.setVisibility(4);
            String str = t17Var.c;
            if (str != null) {
                vg0Var.p(str, null, context.getResources().getDrawable(2131232481));
            } else if (t17Var.I != null) {
                vg0Var.s(t17Var.J, t17Var.K, true);
                if (t17Var.b && !t17Var.d()) {
                    fq8Var.setVisibility(0);
                    gq8Var.d.setText(an.h0(t17Var.E, false, false));
                    vg0Var.p("vthumb://" + i3 + ":" + t17Var.I, null, context.getResources().getDrawable(2131232481));
                } else {
                    StringBuilder l = ayb.l(i3, "thumb://", ":");
                    l.append(t17Var.I);
                    vg0Var.p(l.toString(), null, context.getResources().getDrawable(2131232481));
                }
            } else {
                vg0Var.setImageResource(2131232481);
            }
            wk2Var.a.f(-1, true, false);
            wk2Var.setVisibility(0);
        } else if (obj instanceof x17) {
            x17 x17Var = (x17) obj;
            gq8Var.setTag(x17Var);
            gq8Var.setImage(x17Var);
            fq8Var.setVisibility(4);
            wk2Var.a.f(-1, true, false);
            wk2Var.setVisibility(0);
        }
    }

    private final void L(pp9 pp9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                fqd fqdVar = (fqd) view;
                qsd.X(fqdVar.getTextView(), ord.A6, null);
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    String M0 = qo6.M0(2131754384, null);
                    if (proxyListActivity.H == -1) {
                        z2 = false;
                    }
                    fqdVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.H) {
                    qsd.X(fqdVar.getTextView(), ord.j7, null);
                    fqdVar.b(qo6.M0(2131751503, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                or5 or5Var = (or5) view;
                if (i == proxyListActivity.h) {
                    or5Var.setText(qo6.M0(2131746169, null));
                    return;
                }
                return;
            case 3:
                lod lodVar = (lod) view;
                if (i == ProxyListActivity.i0(proxyListActivity)) {
                    String M02 = qo6.M0(2131743232, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    lodVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    lodVar.f(qo6.M0(2131743234, null), pxa.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                xod xodVar = (xod) view;
                if (i == proxyListActivity.y) {
                    xodVar.setText(qo6.M0(2131746167, null));
                    return;
                }
                return;
            case 5:
                we9 we9Var = (we9) view;
                oxa oxaVar = (oxa) arrayList2.get(i - proxyListActivity.n);
                we9Var.setProxy(oxaVar);
                if (pxa.x1 == oxaVar) {
                    z = true;
                } else {
                    z = false;
                }
                we9Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                we9Var.h = contains;
                we9Var.f.a(contains, false);
                we9Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    e6b e6bVar = (e6b) view;
                    ArrayList arrayList3 = new ArrayList(xe9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = qo6.a0(null, null, 2131746166, arrayList3.get(i3));
                    }
                    e6bVar.setCallback(new lf8((byte) 19));
                    e6bVar.b(pxa.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(pp9 pp9Var, int i) {
        String str;
        bzb bzbVar = (bzb) pp9Var.a;
        czb czbVar = (czb) this.d;
        ArrayList arrayList = czbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((m57) arrayList.get(i)).a;
        }
        int direction = czbVar.getDirection();
        int i2 = bzb.h;
        bzbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = bzbVar.b;
                if (!(drawable instanceof pn) || ((pn) drawable).h() != parseLong) {
                    bzbVar.setImageDrawable(pn.m(mfe.w0, parseLong, null, bzbVar.f.d()));
                }
            } catch (Exception unused) {
                bzbVar.setImageDrawable(null);
            }
        } else {
            bzbVar.setImageDrawable(p24.f(str));
        }
        if (bzbVar.d != direction) {
            bzbVar.d = direction;
            bzbVar.requestLayout();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = pp9Var.b();
                oa2 oa2Var = (oa2) obj;
                if (b2 != oa2Var.J0 && b2 != oa2Var.V0 && b2 != oa2Var.Q0 && b2 != oa2Var.U0 && b2 != oa2Var.R0 && b2 != oa2Var.W0 && b2 != oa2Var.S0 && b2 != oa2Var.T0 && b2 != oa2Var.X0 && b2 != oa2Var.Y0 && b2 != oa2Var.c1.b && b2 != oa2Var.b1.b && b2 != oa2Var.a1) {
                    return false;
                }
                return true;
            case 1:
                int b3 = pp9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.j0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.m0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.k0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = pp9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.n0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.i0(dataSettingsActivity) && b4 != DataSettingsActivity.h0(dataSettingsActivity) && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.l0(dataSettingsActivity) && b4 != DataSettingsActivity.m0(dataSettingsActivity) && b4 != DataSettingsActivity.k0(dataSettingsActivity) && b4 != DataSettingsActivity.j0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (g19.G(3)[pp9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = pp9Var.b();
                av6 av6Var = (av6) obj;
                if (b5 != av6Var.c && b5 != av6Var.d && b5 != av6Var.e && b5 != av6Var.f && b5 != av6Var.h && b5 != av6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = pp9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.I || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.Q || b6 == notificationsSettingsActivity.W || b6 == notificationsSettingsActivity.R || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.V || b6 == notificationsSettingsActivity.J || b6 == notificationsSettingsActivity.K || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.X || b6 == notificationsSettingsActivity.N) {
                    return false;
                }
                return true;
            case 8:
                int b7 = pp9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b7 != PasscodeActivity.k0(passcodeActivity) && b7 != PasscodeActivity.h0(passcodeActivity) && b7 != passcodeActivity.R && b7 != PasscodeActivity.i0(passcodeActivity) && b7 != PasscodeActivity.j0(passcodeActivity) && b7 != passcodeActivity.N && b7 != passcodeActivity.O) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
                bq8 bq8Var = (bq8) obj;
                if (bq8Var.N == null) {
                    if (TextUtils.isEmpty(bq8Var.w)) {
                        if (pp9Var.f != 3) {
                            return false;
                        }
                    } else if (pp9Var.b() >= bq8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = pp9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.i0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.h0(proxyListActivity) && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (pp9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (pp9Var.f == 1) {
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
        boolean M = ProxyListActivity.j0(proxyListActivity).M();
        if (size > 0) {
            ProxyListActivity.k0(proxyListActivity).Z(size, M);
            if (!M) {
                ProxyListActivity.l0(proxyListActivity).h0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (M) {
            ProxyListActivity.m0(proxyListActivity).L();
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
            oxa oxaVar = (oxa) proxyListActivity.J.get(i - i2);
            if (arrayList.contains(oxaVar)) {
                arrayList.remove(oxaVar);
            } else {
                arrayList.add(oxaVar);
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
                return ((oa2) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((so4) obj).h.size();
            case 4:
                int size = ((qp4) obj).t1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 5:
                return ((au4) obj).I.size();
            case 6:
                return ((av6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                no8 no8Var = (no8) obj;
                ArrayList arrayList = no8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / no8Var.n);
            case 10:
                return ((sp8) obj).J;
            case 11:
                bq8 bq8Var = (bq8) obj;
                ArrayList arrayList2 = bq8Var.n;
                ArrayList arrayList3 = bq8Var.f;
                j17 j17Var = bq8Var.N;
                if (j17Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(bq8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!bq8Var.s ? 1 : 0);
                }
                return j17Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                yt8 yt8Var = photoViewer.d;
                if (yt8Var == null || yt8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return lq6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((czb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((epe) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((so4) obj).p0.get(i);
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
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.i0(proxyListActivity)) {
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
                    return ((oxa) proxyListActivity.J.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((czb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((m57) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((bpe) ((epe) obj).h.get(i)).a;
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
                oa2 oa2Var = (oa2) obj;
                if (i != oa2Var.Q0 && i != oa2Var.U0 && i != oa2Var.V0 && i != oa2Var.R0 && i != oa2Var.S0 && i != oa2Var.T0 && i != oa2Var.W0 && i != oa2Var.b1.b && i != oa2Var.c1.b) {
                    if (i == oa2Var.A0 || i == oa2Var.H0 || i == oa2Var.L0 || i == oa2Var.D0) {
                        return 0;
                    }
                    if (i == oa2Var.G0) {
                        return 1;
                    }
                    if (i == oa2Var.K0 || i == oa2Var.M0 || i == oa2Var.F0 || i == oa2Var.Z0) {
                        return 2;
                    }
                    if (i == oa2Var.J0 || i == oa2Var.X0 || i == oa2Var.a1) {
                        return 3;
                    }
                    if (i == oa2Var.B0) {
                        return 4;
                    }
                    if (i == oa2Var.C0) {
                        return 11;
                    }
                    if (i == oa2Var.E0) {
                        return 7;
                    }
                    if (i == oa2Var.N0 || i == oa2Var.O0 || i == oa2Var.Y0) {
                        return 6;
                    }
                    if (i == oa2Var.P0) {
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
                if (i == DataAutoDownloadActivity.h0(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.l0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.j0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.m0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.k0(dataAutoDownloadActivity)) {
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
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.l0(dataSettingsActivity) || i == DataSettingsActivity.m0(dataSettingsActivity) || i == DataSettingsActivity.k0(dataSettingsActivity)) {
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
                return g19.F(((st4) ((au4) obj).I.get(i)).b);
            case 6:
                av6 av6Var = (av6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == av6Var.c || i == av6Var.d || i == av6Var.e || i == av6Var.f || i == av6Var.h) {
                    return 1;
                }
                if (i == av6Var.n) {
                    return 2;
                }
                if (i == av6Var.r) {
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
                if (i != PasscodeActivity.k0(passcodeActivity) && i != passcodeActivity.R && i != passcodeActivity.O && i != passcodeActivity.N) {
                    if (i == PasscodeActivity.i0(passcodeActivity) || i == PasscodeActivity.h0(passcodeActivity) || i == PasscodeActivity.j0(passcodeActivity)) {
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
                sp8 sp8Var = (sp8) obj;
                if (i == sp8Var.H || i == sp8Var.I) {
                    return 1;
                }
                return 0;
            case 11:
                bq8 bq8Var = (bq8) obj;
                ArrayList arrayList = bq8Var.f;
                if (bq8Var.c0) {
                    return 2;
                }
                if (bq8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        if (i != bq8Var.n.size()) {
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
                if (i == ProxyListActivity.h0(proxyListActivity) || i == proxyListActivity.H) {
                    return 1;
                }
                if (i == ProxyListActivity.i0(proxyListActivity) || i == proxyListActivity.w) {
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
    public final void t(defpackage.pp9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma2.t(pp9, int):void");
    }

    @Override
    public final void w(pp9 pp9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i2 = pp9Var.f;
                View view = pp9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    we9 we9Var = (we9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != we9Var.h) {
                        we9Var.h = contains;
                        we9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        we9Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (pp9Var.f == 3 && list.contains(0)) {
                    lod lodVar = (lod) view;
                    if (i == ProxyListActivity.i0(proxyListActivity)) {
                        lodVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        lodVar.setChecked(pxa.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(pp9Var, i);
                    return;
                }
            default:
                super.w(pp9Var, i, list);
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        la2 or5Var;
        e6b e6bVar;
        View ivaVar;
        FrameLayout frameLayout;
        sod sodVar;
        View or5Var2;
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        krd krdVar4;
        krd krdVar5;
        View lodVar;
        cp8 cp8Var;
        hod hodVar;
        View ivaVar2;
        FrameLayout frameLayout2;
        View vn6Var;
        byte b = this.c;
        int i2 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                oa2 oa2Var = (oa2) obj;
                boolean z = oa2Var.M;
                krd krdVar6 = oa2Var.c;
                switch (i) {
                    case 0:
                        or5Var = new or5((Context) obj2, ord.F6, 21, 15, false, oa2Var.c);
                        break;
                    case 1:
                        View ivaVar3 = new iva(context, (de9) null);
                        new kr2(new ColorDrawable(ord.u0(ord.U6, krdVar6)), ord.Y0(context, 2131231238, ord.V6)).x = true;
                        or5Var = ivaVar3;
                        break;
                    case 2:
                        or5Var = new xod(context, krdVar6);
                        break;
                    case 3:
                        or5Var = new hod(context, krdVar6);
                        break;
                    case 4:
                    case 11:
                        ia2 ia2Var = new ia2(this, (Context) obj2, oa2Var.a0 ? 1 : 0, oa2Var.c, i);
                        if (i == 11 && !z) {
                            ia2Var.setTextRight(98);
                            ia2Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final ma2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ma2 ma2Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((oa2) ma2Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((oa2) ma2Var.e).t0(-3);
                                            return;
                                        default:
                                            ((oa2) ma2Var.e).m0(view, (vy8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        ia2Var.e();
                        ia2Var.setIconsColor(ord.i7);
                        ia2Var.d(new ja2(this, ia2Var, i));
                        or5Var = ia2Var;
                        break;
                    case 5:
                    default:
                        la2 la2Var = new la2(this, (Context) obj2, oa2Var.a0 ? 1 : 0, new View.OnClickListener(this) {
                            public final ma2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                ma2 ma2Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((oa2) ma2Var.e).t0(-2);
                                        return;
                                    case 1:
                                        ((oa2) ma2Var.e).t0(-3);
                                        return;
                                    default:
                                        ((oa2) ma2Var.e).m0(view, (vy8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, oa2Var.c);
                        if (!z) {
                            la2Var.setTextRight(140);
                            la2Var.b().setOnClickListener(new pe1(this, la2Var, (byte) 12));
                        }
                        int i3 = ord.i7;
                        la2Var.setIconsColor(i3);
                        wk2 wk2Var = la2Var.r;
                        if (wk2Var != null) {
                            wk2Var.getCheckBoxBase().i(an.M(6.0f));
                            CheckBoxBase checkBoxBase = wk2Var.getCheckBoxBase();
                            float f = la2Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        la2Var.getCheckBox().b(-1, i3, ord.e7);
                        la2Var.d(new f10(this, la2Var, (byte) 2));
                        la2Var.setShowNextButton(true);
                        EditTextBoldCursor textView = la2Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new ch(this, la2Var, (byte) 2));
                        textView.setOnKeyListener(new y6(la2Var, (byte) 2));
                        or5Var = la2Var;
                        break;
                    case 6:
                        or5Var = new lod(context, krdVar6);
                        break;
                    case 7:
                        ka2 ka2Var = new ka2(this, context, oa2Var.a0 ? 1 : 0);
                        ka2Var.e();
                        if (!z) {
                            ka2Var.setTextRight(98);
                            ka2Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final ma2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ma2 ma2Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((oa2) ma2Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((oa2) ma2Var.e).t0(-3);
                                            return;
                                        default:
                                            ((oa2) ma2Var.e).m0(view, (vy8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        ka2Var.setIconsColor(ord.i7);
                        ka2Var.d(new f10(this, ka2Var, (byte) 1));
                        or5Var = ka2Var;
                        break;
                    case 8:
                        View ga2Var = new ga2(context, (byte) 0);
                        ga2Var.setTag(-33024);
                        or5Var = ga2Var;
                        break;
                    case 9:
                        View wbVar = new wb((byte) 6, context, this);
                        wbVar.setTag(-33024);
                        or5Var = wbVar;
                        break;
                    case 10:
                        ty8 ty8Var = new ty8(context, krdVar6);
                        ty8Var.getCheckBox().setIcon(2131232544);
                        or5Var = ty8Var;
                        break;
                }
                return qz6.h(or5Var, or5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    e6bVar = new xod(context2);
                                } else {
                                    e6bVar = new p48(context2);
                                }
                            } else {
                                e6b e6bVar2 = new e6b(context2, null);
                                e6bVar2.setCallback(new oq2(this, (byte) 15));
                                e6bVar = e6bVar2;
                            }
                        } else {
                            e6bVar = new or5(context2);
                        }
                    } else {
                        e6bVar = new iva(context2, (de9) null);
                    }
                } else {
                    lod lodVar2 = new lod(context2);
                    lodVar2.d(ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
                    lodVar2.setTypeface(an.o());
                    lodVar2.setHeight(56);
                    e6bVar = lodVar2;
                }
                return qz6.h(e6bVar, e6bVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        ivaVar = new hod(context3);
                                    } else {
                                        ivaVar = new p48(context3);
                                    }
                                } else {
                                    ivaVar = new xod(context3);
                                }
                            } else {
                                ivaVar = new lod(context3);
                            }
                        } else {
                            ivaVar = new or5(context3, 22);
                        }
                    } else {
                        ivaVar = new fqd(context3);
                    }
                } else {
                    ivaVar = new iva(context3, (de9) null);
                }
                return qz6.h(ivaVar, ivaVar, -1, -2);
            case 3:
                return new pp9(new qo4((so4) obj, (Context) obj2));
            case 4:
                xz0 xz0Var = new xz0(0, null, (Activity) obj2);
                xz0Var.setBackground(null);
                xz0Var.setLayoutParams(new bp9(-1, -2));
                return new pp9(xz0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = g19.F(g19.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new oe(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(an.M(16.0f));
                        vga vgaVar = new vga(launchActivity);
                        frameLayout3.a = vgaVar;
                        vgaVar.setReportChanges(true);
                        vgaVar.setDelegate(new bl3((Object) frameLayout3, (byte) 4));
                        vgaVar.setImportantForAccessibility(2);
                        frameLayout3.addView(vgaVar, tzg.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new or5(launchActivity);
                }
                frameLayout.setLayoutParams(new bp9(-1, -2));
                return new pp9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                sodVar = new xod(context4);
                            } else {
                                View fqdVar = new fqd(context4);
                                qsd.h(ord.X5, null, fqdVar);
                                sodVar = fqdVar;
                            }
                        } else {
                            sodVar = new iva(context4, (de9) null);
                        }
                    } else {
                        sod sodVar2 = new sod(context4);
                        sodVar2.setMultilineDetail(true);
                        qsd.h(ord.X5, null, sodVar2);
                        sodVar = sodVar2;
                    }
                } else {
                    View or5Var3 = new or5(context4);
                    qsd.h(ord.X5, null, or5Var3);
                    sodVar = or5Var3;
                }
                return qz6.h(sodVar, sodVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    krdVar = ((e) notificationsSettingsActivity).resourceProvider;
                    or5Var2 = new or5(context5, krdVar);
                } else if (i == 1) {
                    krdVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    or5Var2 = new lod(context5, krdVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        krdVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        or5Var2 = new p48(21, 64, krdVar3, (Context) obj2, true);
                    } else if (i != 4) {
                        if (i != 5) {
                            krdVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            or5Var2 = new xod(context5, krdVar5);
                        } else {
                            krdVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            or5Var2 = new fqd(0, krdVar4, context5);
                        }
                    } else {
                        or5Var2 = new iva(context5, (de9) null);
                    }
                } else {
                    or5Var2 = new sod(context5);
                }
                return new pp9(or5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                lodVar = new xod(context6);
                            } else {
                                lodVar = new hf8(context6);
                                lodVar.setTag(-33024);
                            }
                        } else {
                            lodVar = new or5(context6);
                        }
                    } else {
                        lodVar = new fqd(context6);
                    }
                } else {
                    lodVar = new lod(context6);
                }
                return new pp9(lodVar);
            case 9:
                Context context7 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context7);
                frameLayout4.e = new Paint();
                frameLayout4.b = new j17[4];
                frameLayout4.a = new cq8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    frameLayout4.a[i4] = new cq8((eq8) frameLayout4, context7);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new pw6(frameLayout4, (byte) 21));
                }
                frameLayout4.setDelegate(new ha8(this, (byte) 9));
                return new pp9(frameLayout4);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    krd krdVar7 = ((sp8) obj).M0;
                    ?? frameLayout5 = new FrameLayout(context8);
                    frameLayout5.e = new ak7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, tzg.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    frameLayout5.b = textView3;
                    qsd.X(textView3, ord.ig, krdVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, tzg.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context8);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = an.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, tzg.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new ha8(this, (byte) 10));
                    cp8Var = frameLayout5;
                } else {
                    cp8 cp8Var2 = new cp8(context8);
                    cp8Var2.setOnClickListener(new pw6(this, (byte) 19));
                    cp8Var = cp8Var2;
                }
                return new pp9(cp8Var);
            case 11:
                bq8 bq8Var = (bq8) obj;
                boolean z2 = bq8Var.v0;
                Context context9 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                xv3 xv3Var = new xv3(context9, null);
                                xv3Var.setForceDarkTheme(z2);
                                hodVar = xv3Var;
                            } else {
                                hod hodVar2 = new hod(23, context9, true);
                                hodVar2.setLayoutParams(new bp9(-1, -2));
                                hodVar = hodVar2;
                                if (z2) {
                                    qsd.W(hodVar2.a, bq8Var.z0, null);
                                    qsd.s(hodVar2.e, ord.ah, null, PorterDuff.Mode.MULTIPLY);
                                    hodVar = hodVar2;
                                }
                            }
                        } else {
                            hodVar = new rxa(1, null, context9);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context9);
                        frameLayout6.setLayoutParams(new bp9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, tzg.c(-1.0f, -1));
                        hodVar = frameLayout6;
                    }
                } else {
                    uo8 uo8Var = new uo8(context9, null);
                    uo8Var.setDelegate(new yp8(this));
                    FrameLayout checkFrame = uo8Var.getCheckFrame();
                    if (bq8Var.X == 0) {
                        i2 = 0;
                    }
                    checkFrame.setVisibility(i2);
                    hodVar = uo8Var;
                }
                return new pp9(hodVar);
            case 12:
                Context context10 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context10);
                frameLayout7.setWillNotDraw(false);
                vg0 vg0Var = new vg0(context10);
                frameLayout7.a = vg0Var;
                vg0Var.setRoundRadius(an.M(4.0f));
                frameLayout7.addView(vg0Var, tzg.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context10);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, tzg.e(42, 42, 53));
                fq8 fq8Var = new fq8(context10);
                frameLayout7.e = fq8Var;
                fq8Var.setWillNotDraw(false);
                fq8Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
                frameLayout7.addView(fq8Var, tzg.e(-1, 16, 83));
                fq8Var.addView(kl4.l(context10, 2131231472), tzg.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                fq8Var.addView(textView4, tzg.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                wk2 wk2Var2 = new wk2(24, null, context10);
                frameLayout7.c = wk2Var2;
                wk2Var2.setDrawBackgroundAsArc(11);
                wk2Var2.b(ord.Q9, ord.R9, ord.P9);
                frameLayout7.addView(wk2Var2, tzg.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                wk2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new pw6(this, (byte) 23));
                return new pp9(frameLayout7);
            case 13:
                Context context11 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        ivaVar2 = new we9((ProxyListActivity) obj, context11);
                                        qsd.h(ord.X5, null, ivaVar2);
                                    } else {
                                        ivaVar2 = new e6b(context11, null);
                                        qsd.h(ord.X5, null, ivaVar2);
                                    }
                                } else {
                                    ivaVar2 = new xod(context11);
                                }
                            } else {
                                ivaVar2 = new lod(context11);
                                qsd.h(ord.X5, null, ivaVar2);
                            }
                        } else {
                            ivaVar2 = new or5(context11);
                            qsd.h(ord.X5, null, ivaVar2);
                        }
                    } else {
                        ivaVar2 = new fqd(context11);
                        qsd.h(ord.X5, null, ivaVar2);
                    }
                } else {
                    ivaVar2 = new iva(context11, (de9) null);
                }
                return qz6.h(ivaVar2, ivaVar2, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                p2b p2bVar = (p2b) obj;
                if (i != 0) {
                    FrameLayout k79Var = new k79(context12, (byte) 8);
                    k79Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    p2bVar.n1 = textView5;
                    qsd.X(textView5, ord.D5, p2bVar.K0);
                    p2bVar.n1.setTextSize(1, 14.0f);
                    p2bVar.n1.setGravity(17);
                    p2bVar.n1.setPadding(0, 0, 0, an.M(8.0f));
                    k79Var.addView(p2bVar.n1, tzg.c(40.0f, -1));
                    frameLayout2 = k79Var;
                } else {
                    frameLayout2 = new m2b(54, p2bVar.K0, context12, false);
                }
                return new pp9(frameLayout2);
            case 15:
                return new pp9(new bzb((czb) obj, ((czb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                if (i == 0) {
                    vn6Var = new vl3(context13, false);
                } else {
                    vn6Var = new vn6(context13);
                }
                vn6Var.setLayoutParams(new bp9(-1, -2));
                return new pp9(vn6Var);
            default:
                return new pp9(new cpe((epe) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(pp9 pp9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                oa2 oa2Var = (oa2) obj;
                ey8 ey8Var = oa2Var.C1;
                boolean z = oa2Var.M;
                int i3 = pp9Var.f;
                View view = pp9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    vy8 vy8Var = (vy8) view;
                    vy8Var.setTag(1);
                    CharSequence charSequence2 = oa2Var.f0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743500;
                    } else {
                        i2 = 2131746012;
                    }
                    vy8Var.o(charSequence, qo6.M0(i2, null), true);
                    vy8Var.setTag(null);
                    oa2Var.x0(pp9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    vy8 vy8Var2 = (vy8) view;
                    vy8Var2.setTag(1);
                    CharSequence charSequence3 = oa2Var.g0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    vy8Var2.o(charSequence, qo6.M0(2131746013, null), false);
                    vy8Var2.setTag(null);
                    vy8Var2.e.a(ey8Var.b(-2), false);
                    oa2Var.x0(pp9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = pp9Var.b();
                    vy8 vy8Var3 = (vy8) view;
                    vy8Var3.setTag(1);
                    vy8Var3.a.a(oa2Var.q0, false);
                    int i4 = b2 - oa2Var.I0;
                    CharSequence charSequence4 = oa2Var.c0[i4];
                    if (z) {
                        i = 2131743502;
                    } else {
                        i = 2131747339;
                    }
                    vy8Var3.o(charSequence4, qo6.M0(i, null), true);
                    vy8Var3.setTag(null);
                    if (oa2Var.z0 == b2) {
                        EditTextBoldCursor textView = vy8Var3.getTextView();
                        textView.requestFocus();
                        oa2Var.d.v(textView);
                        oa2Var.z0 = -1;
                    }
                    if (!z) {
                        vy8Var3.e.a(ey8Var.b(i4), false);
                    }
                    oa2Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    vy8 vy8Var4 = (vy8) view;
                    vy8Var4.setTag(1);
                    CharSequence charSequence5 = oa2Var.h0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    vy8Var4.o(charSequence, qo6.M0(2131754467, null), false);
                    vy8Var4.setTag(null);
                    if (!z) {
                        vy8Var4.e.a(ey8Var.b(-3), false);
                    }
                    oa2Var.x0(pp9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (pp9Var.f == 3) {
                    lod lodVar = (lod) pp9Var.a;
                    int b3 = pp9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.I) {
                        lodVar.setChecked(pxa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        lodVar.setChecked(pxa.v0);
                        return;
                    } else if (b3 == dataSettingsActivity.J) {
                        lodVar.setChecked(pxa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        lodVar.setChecked(pxa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.N) {
                        boolean z2 = pxa.a;
                        lodVar.setChecked(il6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.O) {
                        boolean z3 = pxa.a;
                        lodVar.setChecked(il6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (pp9Var.f == 3) {
                    lod lodVar2 = (lod) pp9Var.a;
                    int b4 = pp9Var.b();
                    if (b4 == ProxyListActivity.i0(proxyListActivity)) {
                        lodVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        lodVar2.setChecked(pxa.W0);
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
    public final void z(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                oa2 oa2Var = (oa2) this.e;
                int i = pp9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((vy8) pp9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (oa2Var.a0) {
                            fa2 fa2Var = oa2Var.R;
                            if (fa2Var != null) {
                                fa2Var.f();
                            }
                            oa2Var.o0(true);
                        }
                        oa2Var.v1 = null;
                        textView.clearFocus();
                        oa2Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ma2(au4 au4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = au4Var;
        this.d = launchActivity;
    }

    public ma2(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public ma2(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
