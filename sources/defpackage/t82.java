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
public final class t82 extends zf9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public t82(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ei3 ei3Var = new ei3();
        ei3Var.a = fi6.M0(2131743727, null);
        ei3Var.b = fi6.M0(2131743719, null);
        ei3Var.c = (byte) 0;
        ei3Var.d = (byte) 0;
        ei3Var.e = true;
        ei3Var.f = false;
        ei3Var.g = (byte) 0;
        ei3Var.h = currentTimeMillis;
        ei3Var.i = false;
        ei3Var.j = false;
        ei3Var.k = 2;
        arrayList.add(ei3Var);
        ei3 ei3Var2 = new ei3();
        ei3Var2.a = fi6.M0(2131743726, null);
        ei3Var2.b = fi6.M0(2131743718, null);
        ei3Var2.c = (byte) 1;
        ei3Var2.d = (byte) 2;
        ei3Var2.e = false;
        ei3Var2.f = false;
        ei3Var2.g = (byte) 0;
        ei3Var2.h = currentTimeMillis - 3600;
        ei3Var2.i = false;
        ei3Var2.j = false;
        ei3Var2.k = -1;
        arrayList.add(ei3Var2);
        ei3 ei3Var3 = new ei3();
        ei3Var3.a = fi6.M0(2131743725, null);
        ei3Var3.b = fi6.M0(2131743717, null);
        ei3Var3.c = (byte) 2;
        ei3Var3.d = (byte) 3;
        ei3Var3.e = false;
        ei3Var3.f = true;
        ei3Var3.g = (byte) 0;
        ei3Var3.h = currentTimeMillis - 7200;
        ei3Var3.i = false;
        ei3Var3.j = true;
        ei3Var3.k = -1;
        arrayList.add(ei3Var3);
        ei3 ei3Var4 = new ei3();
        ei3Var4.a = fi6.M0(2131743724, null);
        ei3Var4.b = fi6.M0(2131743716, null);
        ei3Var4.c = (byte) 3;
        ei3Var4.d = (byte) 0;
        ei3Var4.e = false;
        ei3Var4.f = false;
        ei3Var4.g = (byte) 2;
        ei3Var4.h = currentTimeMillis - 10800;
        ei3Var4.i = false;
        ei3Var4.j = false;
        ei3Var4.k = -1;
        arrayList.add(ei3Var4);
        ei3 ei3Var5 = new ei3();
        ei3Var5.a = fi6.M0(2131743723, null);
        ei3Var5.b = fi6.M0(2131743715, null);
        ei3Var5.c = (byte) 4;
        ei3Var5.d = (byte) 0;
        ei3Var5.e = false;
        ei3Var5.f = false;
        ei3Var5.g = (byte) 1;
        ei3Var5.h = currentTimeMillis - 14400;
        ei3Var5.i = false;
        ei3Var5.j = false;
        ei3Var5.k = 2;
        arrayList.add(ei3Var5);
        ei3 ei3Var6 = new ei3();
        ei3Var6.a = fi6.M0(2131743722, null);
        ei3Var6.b = fi6.M0(2131743714, null);
        ei3Var6.c = (byte) 5;
        ei3Var6.d = (byte) 0;
        ei3Var6.e = false;
        ei3Var6.f = false;
        ei3Var6.g = (byte) 0;
        ei3Var6.h = currentTimeMillis - 18000;
        ei3Var6.i = false;
        ei3Var6.j = false;
        ei3Var6.k = -1;
        arrayList.add(ei3Var6);
        ei3 ei3Var7 = new ei3();
        ei3Var7.a = fi6.M0(2131743721, null);
        ei3Var7.b = fi6.M0(2131743713, null);
        ei3Var7.c = (byte) 6;
        ei3Var7.d = (byte) 0;
        ei3Var7.e = false;
        ei3Var7.f = false;
        ei3Var7.g = (byte) 0;
        ei3Var7.h = currentTimeMillis - 21600;
        ei3Var7.i = true;
        ei3Var7.j = false;
        ei3Var7.k = -1;
        arrayList.add(ei3Var7);
        ei3 ei3Var8 = new ei3();
        ei3Var8.a = fi6.M0(2131743720, null);
        ei3Var8.b = fi6.M0(2131743712, null);
        ei3Var8.c = (byte) 0;
        ei3Var8.d = (byte) 0;
        ei3Var8.e = false;
        ei3Var8.f = false;
        ei3Var8.g = (byte) 0;
        ei3Var8.h = currentTimeMillis - 25200;
        ei3Var8.i = true;
        ei3Var8.j = false;
        ei3Var8.k = -1;
        arrayList.add(ei3Var8);
    }

    private final void G(defpackage.bh9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.G(bh9, int):void");
    }

    private final void H(bh9 bh9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            d78 d78Var = (d78) view;
                            d78Var.a.f(2131624323, 100, 100, null);
                            d78Var.a.d();
                            return;
                        }
                        return;
                    }
                    tl5 tl5Var = (tl5) view;
                    tl5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        tl5Var.setText(fi6.M0(2131745483, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        tl5Var.setText(fi6.M0(2131742631, null));
                        return;
                    } else {
                        return;
                    }
                }
                fvb fvbVar = (fvb) view;
                if (i == passcodeActivity.H) {
                    fvbVar.setText(fi6.M0(2131747297, null));
                    fvbVar.setBackground(null);
                    fvbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    fvbVar.setText(fi6.M0(2131753783, null));
                    dd6 textView = fvbVar.getTextView();
                    if (fi6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    fvbVar.setText(fi6.M0(2131742630, null));
                    dd6 textView2 = fvbVar.getTextView();
                    if (fi6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    fvbVar.setText(fi6.M0(2131745482, null));
                    dd6 textView3 = fvbVar.getTextView();
                    if (fi6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            nwb nwbVar = (nwb) view;
            if (i == PasscodeActivity.b0(passcodeActivity)) {
                nwbVar.b(fi6.M0(2131752519, null), true);
                if (doa.r.isEmpty()) {
                    int i4 = vxb.y6;
                    nwbVar.setTag(Integer.valueOf(i4));
                    xyb.X(nwbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = vxb.A6;
                nwbVar.setTag(Integer.valueOf(i5));
                xyb.X(nwbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.a0(passcodeActivity)) {
                int i6 = doa.x;
                if (i6 == 0) {
                    a0 = fi6.a0("AutoLockDisabled", null, 2131753785, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = fi6.a0("AutoLockInTime", null, 2131753784, fi6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = fi6.a0("AutoLockInTime", null, 2131753784, fi6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = fi6.a0("AutoLockInTime", null, 2131753784, fi6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                nwbVar.c(fi6.M0(2131753786, null), a0, false, true);
                int i7 = vxb.A6;
                nwbVar.setTag(Integer.valueOf(i7));
                xyb.X(nwbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.c0(passcodeActivity)) {
                nwbVar.b(fi6.M0(2131751392, null), false);
                int i8 = vxb.k7;
                nwbVar.setTag(Integer.valueOf(i8));
                xyb.X(nwbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        tub tubVar = (tub) view;
        if (i == PasscodeActivity.d0(passcodeActivity)) {
            tubVar.f(fi6.M0(2131743431, null), doa.C, false);
        } else if (i == passcodeActivity.O) {
            tubVar.f(fi6.M0(2131745481, null), doa.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = fi6.M0(2131742719, null);
            if (!c.D(PasscodeActivity.k0(passcodeActivity)).e() || !c.D(PasscodeActivity.l0(passcodeActivity)).U()) {
                z = false;
            }
            tubVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            tubVar.f(fi6.M0(2131742718, null), c.D(PasscodeActivity.m0(passcodeActivity)).V(), false);
        }
    }

    private final void I(bh9 bh9Var, int i) {
        oh8 oh8Var = (oh8) this.e;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                yg8 yg8Var = (yg8) view;
                yg8Var.setTag(Integer.valueOf(i));
                if (i == oh8Var.E) {
                    yg8Var.a(oh8Var.O, fi6.M0(2131743670, null));
                    return;
                } else if (i == oh8Var.F) {
                    yg8Var.a(oh8Var.P, fi6.M0(2131743671, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        zg8 zg8Var = (zg8) view;
        zg8Var.setTag(Integer.valueOf(i));
        if (i == oh8Var.b) {
            zg8Var.a(fi6.M0(2131751085, null), 0, oh8Var.H);
        } else if (i == oh8Var.r) {
            zg8Var.a(fi6.M0(2131749023, null), -100, oh8Var.Q);
        } else if (i == oh8Var.d) {
            zg8Var.a(fi6.M0(2131751728, null), -100, oh8Var.J);
        } else if (i == oh8Var.c) {
            zg8Var.a(fi6.M0(2131750816, null), -100, oh8Var.I);
        } else if (i == oh8Var.f) {
            zg8Var.a(fi6.M0(2131742406, null), -100, oh8Var.K);
        } else if (i == oh8Var.e) {
            zg8Var.a(fi6.M0(2131745587, null), -100, oh8Var.L);
        } else if (i == oh8Var.w) {
            zg8Var.a(fi6.M0(2131743079, null), 0, oh8Var.S);
        } else if (i == oh8Var.s) {
            zg8Var.a(fi6.M0(2131745099, null), -100, oh8Var.R);
        } else if (i == oh8Var.x) {
            zg8Var.a(fi6.M0(2131749262, null), 0, oh8Var.T);
        } else if (i == oh8Var.y) {
            zg8Var.a(fi6.M0(2131745001, null), 0, oh8Var.V);
        } else if (i == oh8Var.h) {
            zg8Var.a(fi6.M0(2131750805, null), 0, oh8Var.M);
        } else if (i == oh8Var.n) {
            zg8Var.a(fi6.M0(2131744927, null), 0, oh8Var.N);
        }
    }

    private final void J(bh9 bh9Var, int i) {
        boolean Q0;
        boolean z;
        wh8 wh8Var = (wh8) this.e;
        gu6 gu6Var = wh8Var.K;
        ArrayList arrayList = wh8Var.n;
        ArrayList arrayList2 = wh8Var.c;
        HashMap hashMap = wh8Var.b;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        pub pubVar = (pub) view;
                        if (i < arrayList.size()) {
                            pubVar.o(2131232337, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            pubVar.o(2131232104, fi6.M0(2131752026, null), false);
                            return;
                        }
                    }
                    return;
                }
                qu6 qu6Var = (qu6) gu6Var.e.get(i);
                foa foaVar = (foa) view;
                foaVar.setPhotoEntry(qu6Var);
                foaVar.b(hashMap.containsKey(Integer.valueOf(qu6Var.C)), false);
                foaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = wh8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        qg8 qg8Var = (qg8) view;
        qg8Var.setItemSize(wh8Var.S);
        mf0 imageView = qg8Var.getImageView();
        qg8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (gu6Var != null) {
            qu6 qu6Var2 = (qu6) gu6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            qg8Var.g(qu6Var2, z, true, false, false);
            int i5 = qu6Var2.C;
            if (wh8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            qg8Var.d(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(qu6Var2.I);
        } else {
            uu6 uu6Var = (uu6) wh8Var.f.get(i);
            qg8Var.h(uu6Var);
            qg8Var.getVideoInfoContainer().setVisibility(4);
            if (wh8Var.e) {
                i3 = arrayList2.indexOf(uu6Var.B);
            }
            qg8Var.d(i3, hashMap.containsKey(uu6Var.B), false);
            Q0 = PhotoViewer.Q0(uu6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        qg8Var.getCheckBox().setVisibility((wh8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(bh9 bh9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        bi8 bi8Var = (bi8) bh9Var.a;
        int M = bm.M(85.0f);
        if (i != 0) {
            i2 = bm.M(6.0f);
        } else {
            i2 = 0;
        }
        bi8Var.f = M;
        yi2 yi2Var = bi8Var.c;
        mf0 mf0Var = bi8Var.a;
        ai8 ai8Var = bi8Var.e;
        bi8Var.h = i2;
        ((FrameLayout.LayoutParams) bi8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) mf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) ai8Var.getLayoutParams()).rightMargin = i2;
        mf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof qu6) {
            qu6 qu6Var = (qu6) obj;
            int i3 = qu6Var.C;
            bi8Var.setTag(qu6Var);
            ai8Var.setVisibility(4);
            String str = qu6Var.c;
            if (str != null) {
                mf0Var.p(str, null, context.getResources().getDrawable(2131232476));
            } else if (qu6Var.I != null) {
                mf0Var.s(qu6Var.J, qu6Var.K, true);
                if (qu6Var.b && !qu6Var.d()) {
                    ai8Var.setVisibility(0);
                    bi8Var.d.setText(bm.h0(qu6Var.E, false, false));
                    mf0Var.p("vthumb://" + i3 + ":" + qu6Var.I, null, context.getResources().getDrawable(2131232476));
                } else {
                    StringBuilder l = ms9.l(i3, "thumb://", ":");
                    l.append(qu6Var.I);
                    mf0Var.p(l.toString(), null, context.getResources().getDrawable(2131232476));
                }
            } else {
                mf0Var.setImageResource(2131232476);
            }
            yi2Var.a.f(-1, true, false);
            yi2Var.setVisibility(0);
        } else if (obj instanceof uu6) {
            uu6 uu6Var = (uu6) obj;
            bi8Var.setTag(uu6Var);
            bi8Var.setImage(uu6Var);
            ai8Var.setVisibility(4);
            yi2Var.a.f(-1, true, false);
            yi2Var.setVisibility(0);
        }
    }

    private final void L(bh9 bh9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                nwb nwbVar = (nwb) view;
                xyb.X(nwbVar.getTextView(), vxb.A6, null);
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M0 = fi6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    nwbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    xyb.X(nwbVar.getTextView(), vxb.j7, null);
                    nwbVar.b(fi6.M0(2131751539, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                tl5 tl5Var = (tl5) view;
                if (i == proxyListActivity.h) {
                    tl5Var.setText(fi6.M0(2131746247, null));
                    return;
                }
                return;
            case 3:
                tub tubVar = (tub) view;
                if (i == ProxyListActivity.b0(proxyListActivity)) {
                    String M02 = fi6.M0(2131743341, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    tubVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    tubVar.f(fi6.M0(2131743343, null), doa.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                fvb fvbVar = (fvb) view;
                if (i == proxyListActivity.y) {
                    fvbVar.setText(fi6.M0(2131746245, null));
                    return;
                }
                return;
            case 5:
                j69 j69Var = (j69) view;
                coa coaVar = (coa) arrayList2.get(i - proxyListActivity.n);
                j69Var.setProxy(coaVar);
                if (doa.x1 == coaVar) {
                    z = true;
                } else {
                    z = false;
                }
                j69Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                j69Var.h = contains;
                j69Var.f.a(contains, false);
                j69Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    mwa mwaVar = (mwa) view;
                    ArrayList arrayList3 = new ArrayList(k69.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = fi6.a0(null, null, 2131746244, arrayList3.get(i3));
                    }
                    mwaVar.setCallback(new fd8((byte) 14));
                    mwaVar.b(doa.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(bh9 bh9Var, int i) {
        String str;
        tob tobVar = (tob) bh9Var.a;
        uob uobVar = (uob) this.d;
        ArrayList arrayList = uobVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((iy6) arrayList.get(i)).a;
        }
        int direction = uobVar.getDirection();
        int i2 = tob.h;
        tobVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = tobVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    tobVar.setImageDrawable(qm.m(wkc.t0, parseLong, null, tobVar.f.d()));
                }
            } catch (Exception unused) {
                tobVar.setImageDrawable(null);
            }
        } else {
            tobVar.setImageDrawable(oy3.f(str));
        }
        if (tobVar.d != direction) {
            tobVar.d = direction;
            tobVar.requestLayout();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = bh9Var.b();
                v82 v82Var = (v82) obj;
                if (b2 != v82Var.G0 && b2 != v82Var.S0 && b2 != v82Var.N0 && b2 != v82Var.R0 && b2 != v82Var.O0 && b2 != v82Var.T0 && b2 != v82Var.P0 && b2 != v82Var.Q0 && b2 != v82Var.U0 && b2 != v82Var.V0 && b2 != v82Var.Z0.b && b2 != v82Var.Y0.b && b2 != v82Var.X0) {
                    return false;
                }
                return true;
            case 1:
                int b3 = bh9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.f0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.d0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = bh9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.g0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.b0(dataSettingsActivity) && b4 != DataSettingsActivity.a0(dataSettingsActivity) && b4 != dataSettingsActivity.F && b4 != dataSettingsActivity.E && b4 != dataSettingsActivity.G && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.L && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.e0(dataSettingsActivity) && b4 != DataSettingsActivity.f0(dataSettingsActivity) && b4 != DataSettingsActivity.d0(dataSettingsActivity) && b4 != DataSettingsActivity.c0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (zs8.G(3)[bh9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = bh9Var.b();
                mo6 mo6Var = (mo6) obj;
                if (b5 != mo6Var.c && b5 != mo6Var.d && b5 != mo6Var.e && b5 != mo6Var.f && b5 != mo6Var.h && b5 != mo6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = bh9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.E || b6 == notificationsSettingsActivity.F || b6 == notificationsSettingsActivity.L || b6 == notificationsSettingsActivity.N || b6 == notificationsSettingsActivity.T || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.M || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.G || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.U || b6 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 8:
                int b7 = bh9Var.b();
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
                wh8 wh8Var = (wh8) obj;
                if (wh8Var.K == null) {
                    if (TextUtils.isEmpty(wh8Var.w)) {
                        if (bh9Var.f != 3) {
                            return false;
                        }
                    } else if (bh9Var.b() >= wh8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = bh9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.b0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.a0(proxyListActivity) && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (bh9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (bh9Var.f == 1) {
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
            coa coaVar = (coa) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(coaVar)) {
                arrayList.remove(coaVar);
            } else {
                arrayList.add(coaVar);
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
                return ((dk4) obj).h.size();
            case 4:
                int size = ((yk4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 5:
                return ((gp4) obj).F.size();
            case 6:
                return ((mo6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                jg8 jg8Var = (jg8) obj;
                ArrayList arrayList = jg8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / jg8Var.n);
            case 10:
                return ((oh8) obj).G;
            case 11:
                wh8 wh8Var = (wh8) obj;
                ArrayList arrayList2 = wh8Var.n;
                ArrayList arrayList3 = wh8Var.f;
                gu6 gu6Var = wh8Var.K;
                if (gu6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(wh8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!wh8Var.s ? 1 : 0);
                }
                return gu6Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ul8 ul8Var = photoViewer.d;
                if (ul8Var == null || ul8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return zj6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((uob) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((usc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((dk4) obj).m0.get(i);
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
                    return ((coa) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((uob) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((iy6) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((rsc) ((usc) obj).h.get(i)).a;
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
                return zs8.F(((yo4) ((gp4) obj).F.get(i)).b);
            case 6:
                mo6 mo6Var = (mo6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == mo6Var.c || i == mo6Var.d || i == mo6Var.e || i == mo6Var.f || i == mo6Var.h) {
                    return 1;
                }
                if (i == mo6Var.n) {
                    return 2;
                }
                if (i == mo6Var.r) {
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
                oh8 oh8Var = (oh8) obj;
                if (i == oh8Var.E || i == oh8Var.F) {
                    return 1;
                }
                return 0;
            case 11:
                wh8 wh8Var = (wh8) obj;
                ArrayList arrayList = wh8Var.f;
                if (wh8Var.Z) {
                    return 2;
                }
                if (wh8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i != wh8Var.n.size()) {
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
    public final void t(defpackage.bh9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.t(bh9, int):void");
    }

    @Override
    public final void w(bh9 bh9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = bh9Var.f;
                View view = bh9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    j69 j69Var = (j69) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != j69Var.h) {
                        j69Var.h = contains;
                        j69Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        j69Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (bh9Var.f == 3 && list.contains(0)) {
                    tub tubVar = (tub) view;
                    if (i == ProxyListActivity.b0(proxyListActivity)) {
                        tubVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        tubVar.setChecked(doa.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(bh9Var, i);
                    return;
                }
            default:
                super.w(bh9Var, i, list);
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        s82 tl5Var;
        mwa mwaVar;
        View wlaVar;
        FrameLayout frameLayout;
        avb avbVar;
        View tl5Var2;
        rxb rxbVar;
        rxb rxbVar2;
        rxb rxbVar3;
        rxb rxbVar4;
        rxb rxbVar5;
        View tubVar;
        yg8 yg8Var;
        pub pubVar;
        View wlaVar2;
        FrameLayout frameLayout2;
        View kh6Var;
        byte b = this.c;
        int i2 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                v82 v82Var = (v82) obj;
                boolean z = v82Var.J;
                rxb rxbVar6 = v82Var.c;
                switch (i) {
                    case 0:
                        tl5Var = new tl5((Context) obj2, vxb.F6, 21, 15, false, v82Var.c);
                        break;
                    case 1:
                        View wlaVar3 = new wla(context, (ms9) null);
                        new lp2(new ColorDrawable(vxb.u0(vxb.U6, rxbVar6)), vxb.W0(context, 2131231235, vxb.V6)).x = true;
                        tl5Var = wlaVar3;
                        break;
                    case 2:
                        tl5Var = new fvb(context, rxbVar6);
                        break;
                    case 3:
                        tl5Var = new pub(context, rxbVar6);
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
                                            ((v82) t82Var.e).m0(view, (qq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        p82Var.e();
                        p82Var.setIconsColor(vxb.i7);
                        p82Var.c(new q82(this, p82Var, i));
                        tl5Var = p82Var;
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
                                        ((v82) t82Var.e).m0(view, (qq8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, v82Var.c);
                        if (!z) {
                            s82Var.setTextRight(140);
                            s82Var.b().setOnClickListener(new fd1(this, s82Var, (byte) 12));
                        }
                        int i3 = vxb.i7;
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
                        s82Var.getCheckBox().b(-1, i3, vxb.e7);
                        s82Var.c(new b00(this, s82Var, (byte) 2));
                        s82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = s82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, s82Var, (byte) 2));
                        textView.setOnKeyListener(new y6(s82Var, (byte) 2));
                        tl5Var = s82Var;
                        break;
                    case 6:
                        tl5Var = new tub(context, rxbVar6);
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
                                            ((v82) t82Var.e).m0(view, (qq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        r82Var.setIconsColor(vxb.i7);
                        r82Var.c(new b00(this, r82Var, (byte) 1));
                        tl5Var = r82Var;
                        break;
                    case 8:
                        View n82Var = new n82(context, (byte) 0);
                        n82Var.setTag(-33024);
                        tl5Var = n82Var;
                        break;
                    case 9:
                        View wbVar = new wb((byte) 6, context, this);
                        wbVar.setTag(-33024);
                        tl5Var = wbVar;
                        break;
                    case 10:
                        oq8 oq8Var = new oq8(context, rxbVar6);
                        oq8Var.getCheckBox().setIcon(2131232539);
                        tl5Var = oq8Var;
                        break;
                }
                return a37.h(tl5Var, tl5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    mwaVar = new fvb(context2);
                                } else {
                                    mwaVar = new zw7(context2);
                                }
                            } else {
                                mwa mwaVar2 = new mwa(context2, null);
                                mwaVar2.setCallback(new ow2(this, (byte) 13));
                                mwaVar = mwaVar2;
                            }
                        } else {
                            mwaVar = new tl5(context2);
                        }
                    } else {
                        mwaVar = new wla(context2, (ms9) null);
                    }
                } else {
                    tub tubVar2 = new tub(context2);
                    tubVar2.d(vxb.a6, vxb.I6, vxb.J6, vxb.K6, vxb.L6);
                    tubVar2.setTypeface(bm.o());
                    tubVar2.setHeight(56);
                    mwaVar = tubVar2;
                }
                return a37.h(mwaVar, mwaVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        wlaVar = new pub(context3);
                                    } else {
                                        wlaVar = new zw7(context3);
                                    }
                                } else {
                                    wlaVar = new fvb(context3);
                                }
                            } else {
                                wlaVar = new tub(context3);
                            }
                        } else {
                            wlaVar = new tl5(context3, 22);
                        }
                    } else {
                        wlaVar = new nwb(context3);
                    }
                } else {
                    wlaVar = new wla(context3, (ms9) null);
                }
                return a37.h(wlaVar, wlaVar, -1, -2);
            case 3:
                return new bh9(new bk4((dk4) obj, (Context) obj2));
            case 4:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new ng9(-1, -2));
                return new bh9(py0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = zs8.F(zs8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new md(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(bm.M(16.0f));
                        p7a p7aVar = new p7a(launchActivity);
                        frameLayout3.a = p7aVar;
                        p7aVar.setReportChanges(true);
                        p7aVar.setDelegate(new vl4((Object) frameLayout3, (byte) 1));
                        p7aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(p7aVar, x2f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new tl5(launchActivity);
                }
                frameLayout.setLayoutParams(new ng9(-1, -2));
                return new bh9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                avbVar = new fvb(context4);
                            } else {
                                View nwbVar = new nwb(context4);
                                xyb.h(vxb.X5, null, nwbVar);
                                avbVar = nwbVar;
                            }
                        } else {
                            avbVar = new wla(context4, (ms9) null);
                        }
                    } else {
                        avb avbVar2 = new avb(context4);
                        avbVar2.setMultilineDetail(true);
                        xyb.h(vxb.X5, null, avbVar2);
                        avbVar = avbVar2;
                    }
                } else {
                    View tl5Var3 = new tl5(context4);
                    xyb.h(vxb.X5, null, tl5Var3);
                    avbVar = tl5Var3;
                }
                return a37.h(avbVar, avbVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    rxbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    tl5Var2 = new tl5(context5, rxbVar);
                } else if (i == 1) {
                    rxbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    tl5Var2 = new tub(context5, rxbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        rxbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        tl5Var2 = new zw7((Context) obj2, 21, 64, true, rxbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            rxbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            tl5Var2 = new fvb(context5, rxbVar5);
                        } else {
                            rxbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            tl5Var2 = new nwb(0, rxbVar4, context5);
                        }
                    } else {
                        tl5Var2 = new wla(context5, (ms9) null);
                    }
                } else {
                    tl5Var2 = new avb(context5);
                }
                return new bh9(tl5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                tubVar = new fvb(context6);
                            } else {
                                tubVar = new d78(context6);
                                tubVar.setTag(-33024);
                            }
                        } else {
                            tubVar = new tl5(context6);
                        }
                    } else {
                        tubVar = new nwb(context6);
                    }
                } else {
                    tubVar = new tub(context6);
                }
                return new bh9(tubVar);
            case 9:
                Context context7 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context7);
                frameLayout4.e = new Paint();
                frameLayout4.b = new gu6[4];
                frameLayout4.a = new xh8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    frameLayout4.a[i4] = new xh8((zh8) frameLayout4, context7);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new zb7(frameLayout4, (byte) 18));
                }
                frameLayout4.setDelegate(new u78(this, (byte) 3));
                return new bh9(frameLayout4);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    rxb rxbVar7 = ((oh8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context8);
                    frameLayout5.e = new dd7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, x2f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    frameLayout5.b = textView3;
                    xyb.X(textView3, vxb.ig, rxbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, x2f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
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
                    frameLayout5.addView(view, x2f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new u78(this, (byte) 4));
                    yg8Var = frameLayout5;
                } else {
                    yg8 yg8Var2 = new yg8(context8);
                    yg8Var2.setOnClickListener(new zb7(this, (byte) 16));
                    yg8Var = yg8Var2;
                }
                return new bh9(yg8Var);
            case 11:
                wh8 wh8Var = (wh8) obj;
                boolean z2 = wh8Var.s0;
                Context context9 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                es3 es3Var = new es3(context9, null);
                                es3Var.setForceDarkTheme(z2);
                                pubVar = es3Var;
                            } else {
                                pub pubVar2 = new pub(23, context9, true);
                                pubVar2.setLayoutParams(new ng9(-1, -2));
                                pubVar = pubVar2;
                                if (z2) {
                                    xyb.W(pubVar2.a, wh8Var.w0, null);
                                    xyb.s(pubVar2.e, vxb.ah, null, PorterDuff.Mode.MULTIPLY);
                                    pubVar = pubVar2;
                                }
                            }
                        } else {
                            pubVar = new foa(1, null, context9);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context9);
                        frameLayout6.setLayoutParams(new ng9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, x2f.c(-1.0f, -1));
                        pubVar = frameLayout6;
                    }
                } else {
                    qg8 qg8Var = new qg8(context9, null);
                    qg8Var.setDelegate(new th8(this));
                    FrameLayout checkFrame = qg8Var.getCheckFrame();
                    if (wh8Var.U == 0) {
                        i2 = 0;
                    }
                    checkFrame.setVisibility(i2);
                    pubVar = qg8Var;
                }
                return new bh9(pubVar);
            case 12:
                Context context10 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context10);
                frameLayout7.setWillNotDraw(false);
                mf0 mf0Var = new mf0(context10);
                frameLayout7.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(4.0f));
                frameLayout7.addView(mf0Var, x2f.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context10);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, x2f.e(42, 42, 53));
                ai8 ai8Var = new ai8(context10);
                frameLayout7.e = ai8Var;
                ai8Var.setWillNotDraw(false);
                ai8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                frameLayout7.addView(ai8Var, x2f.e(-1, 16, 83));
                ai8Var.addView(go4.k(context10, 2131231469), x2f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                ai8Var.addView(textView4, x2f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yi2 yi2Var2 = new yi2(24, null, context10);
                frameLayout7.c = yi2Var2;
                yi2Var2.setDrawBackgroundAsArc(11);
                yi2Var2.b(vxb.Q9, vxb.R9, vxb.P9);
                frameLayout7.addView(yi2Var2, x2f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yi2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new zb7(this, (byte) 20));
                return new bh9(frameLayout7);
            case 13:
                Context context11 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        wlaVar2 = new j69((ProxyListActivity) obj, context11);
                                        xyb.h(vxb.X5, null, wlaVar2);
                                    } else {
                                        wlaVar2 = new mwa(context11, null);
                                        xyb.h(vxb.X5, null, wlaVar2);
                                    }
                                } else {
                                    wlaVar2 = new fvb(context11);
                                }
                            } else {
                                wlaVar2 = new tub(context11);
                                xyb.h(vxb.X5, null, wlaVar2);
                            }
                        } else {
                            wlaVar2 = new tl5(context11);
                            xyb.h(vxb.X5, null, wlaVar2);
                        }
                    } else {
                        wlaVar2 = new nwb(context11);
                        xyb.h(vxb.X5, null, wlaVar2);
                    }
                } else {
                    wlaVar2 = new wla(context11, (ms9) null);
                }
                return a37.h(wlaVar2, wlaVar2, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                kta ktaVar = (kta) obj;
                if (i != 0) {
                    FrameLayout e09Var = new e09(context12, (byte) 8);
                    e09Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    ktaVar.k1 = textView5;
                    xyb.X(textView5, vxb.D5, ktaVar.H0);
                    ktaVar.k1.setTextSize(1, 14.0f);
                    ktaVar.k1.setGravity(17);
                    ktaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    e09Var.addView(ktaVar.k1, x2f.c(40.0f, -1));
                    frameLayout2 = e09Var;
                } else {
                    frameLayout2 = new hta(54, ktaVar.H0, context12, false);
                }
                return new bh9(frameLayout2);
            case 15:
                return new bh9(new tob((uob) obj, ((uob) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                if (i == 0) {
                    kh6Var = new ji3(context13, false);
                } else {
                    kh6Var = new kh6(context13);
                }
                kh6Var.setLayoutParams(new ng9(-1, -2));
                return new bh9(kh6Var);
            default:
                return new bh9(new ssc((usc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(bh9 bh9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                v82 v82Var = (v82) obj;
                zp8 zp8Var = v82Var.z1;
                boolean z = v82Var.J;
                int i3 = bh9Var.f;
                View view = bh9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    qq8 qq8Var = (qq8) view;
                    qq8Var.setTag(1);
                    CharSequence charSequence2 = v82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743609;
                    } else {
                        i2 = 2131746090;
                    }
                    qq8Var.o(charSequence, fi6.M0(i2, null), true);
                    qq8Var.setTag(null);
                    v82Var.x0(bh9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    qq8 qq8Var2 = (qq8) view;
                    qq8Var2.setTag(1);
                    CharSequence charSequence3 = v82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    qq8Var2.o(charSequence, fi6.M0(2131746091, null), false);
                    qq8Var2.setTag(null);
                    qq8Var2.e.a(zp8Var.b(-2), false);
                    v82Var.x0(bh9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = bh9Var.b();
                    qq8 qq8Var3 = (qq8) view;
                    qq8Var3.setTag(1);
                    qq8Var3.a.a(v82Var.n0, false);
                    int i4 = b2 - v82Var.F0;
                    CharSequence charSequence4 = v82Var.W[i4];
                    if (z) {
                        i = 2131743611;
                    } else {
                        i = 2131747416;
                    }
                    qq8Var3.o(charSequence4, fi6.M0(i, null), true);
                    qq8Var3.setTag(null);
                    if (v82Var.w0 == b2) {
                        EditTextBoldCursor textView = qq8Var3.getTextView();
                        textView.requestFocus();
                        v82Var.d.v(textView);
                        v82Var.w0 = -1;
                    }
                    if (!z) {
                        qq8Var3.e.a(zp8Var.b(i4), false);
                    }
                    v82Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    qq8 qq8Var4 = (qq8) view;
                    qq8Var4.setTag(1);
                    CharSequence charSequence5 = v82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    qq8Var4.o(charSequence, fi6.M0(2131754467, null), false);
                    qq8Var4.setTag(null);
                    if (!z) {
                        qq8Var4.e.a(zp8Var.b(-3), false);
                    }
                    v82Var.x0(bh9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (bh9Var.f == 3) {
                    tub tubVar = (tub) bh9Var.a;
                    int b3 = bh9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        tubVar.setChecked(doa.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        tubVar.setChecked(doa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        tubVar.setChecked(doa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        tubVar.setChecked(doa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = doa.a;
                        tubVar.setChecked(we6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = doa.a;
                        tubVar.setChecked(we6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (bh9Var.f == 3) {
                    tub tubVar2 = (tub) bh9Var.a;
                    int b4 = bh9Var.b();
                    if (b4 == ProxyListActivity.b0(proxyListActivity)) {
                        tubVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        tubVar2.setChecked(doa.W0);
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
    public final void z(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                v82 v82Var = (v82) this.e;
                int i = bh9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((qq8) bh9Var.a).getTextView();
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

    public t82(gp4 gp4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = gp4Var;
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
