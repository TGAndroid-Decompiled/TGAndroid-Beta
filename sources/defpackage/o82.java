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
public final class o82 extends ai9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public o82(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        di3 di3Var = new di3();
        di3Var.a = wi6.M0(2131743648, null);
        di3Var.b = wi6.M0(2131743640, null);
        di3Var.c = (byte) 0;
        di3Var.d = (byte) 0;
        di3Var.e = true;
        di3Var.f = false;
        di3Var.g = (byte) 0;
        di3Var.h = currentTimeMillis;
        di3Var.i = false;
        di3Var.j = false;
        di3Var.k = 2;
        arrayList.add(di3Var);
        di3 di3Var2 = new di3();
        di3Var2.a = wi6.M0(2131743647, null);
        di3Var2.b = wi6.M0(2131743639, null);
        di3Var2.c = (byte) 1;
        di3Var2.d = (byte) 2;
        di3Var2.e = false;
        di3Var2.f = false;
        di3Var2.g = (byte) 0;
        di3Var2.h = currentTimeMillis - 3600;
        di3Var2.i = false;
        di3Var2.j = false;
        di3Var2.k = -1;
        arrayList.add(di3Var2);
        di3 di3Var3 = new di3();
        di3Var3.a = wi6.M0(2131743646, null);
        di3Var3.b = wi6.M0(2131743638, null);
        di3Var3.c = (byte) 2;
        di3Var3.d = (byte) 3;
        di3Var3.e = false;
        di3Var3.f = true;
        di3Var3.g = (byte) 0;
        di3Var3.h = currentTimeMillis - 7200;
        di3Var3.i = false;
        di3Var3.j = true;
        di3Var3.k = -1;
        arrayList.add(di3Var3);
        di3 di3Var4 = new di3();
        di3Var4.a = wi6.M0(2131743645, null);
        di3Var4.b = wi6.M0(2131743637, null);
        di3Var4.c = (byte) 3;
        di3Var4.d = (byte) 0;
        di3Var4.e = false;
        di3Var4.f = false;
        di3Var4.g = (byte) 2;
        di3Var4.h = currentTimeMillis - 10800;
        di3Var4.i = false;
        di3Var4.j = false;
        di3Var4.k = -1;
        arrayList.add(di3Var4);
        di3 di3Var5 = new di3();
        di3Var5.a = wi6.M0(2131743644, null);
        di3Var5.b = wi6.M0(2131743636, null);
        di3Var5.c = (byte) 4;
        di3Var5.d = (byte) 0;
        di3Var5.e = false;
        di3Var5.f = false;
        di3Var5.g = (byte) 1;
        di3Var5.h = currentTimeMillis - 14400;
        di3Var5.i = false;
        di3Var5.j = false;
        di3Var5.k = 2;
        arrayList.add(di3Var5);
        di3 di3Var6 = new di3();
        di3Var6.a = wi6.M0(2131743643, null);
        di3Var6.b = wi6.M0(2131743635, null);
        di3Var6.c = (byte) 5;
        di3Var6.d = (byte) 0;
        di3Var6.e = false;
        di3Var6.f = false;
        di3Var6.g = (byte) 0;
        di3Var6.h = currentTimeMillis - 18000;
        di3Var6.i = false;
        di3Var6.j = false;
        di3Var6.k = -1;
        arrayList.add(di3Var6);
        di3 di3Var7 = new di3();
        di3Var7.a = wi6.M0(2131743642, null);
        di3Var7.b = wi6.M0(2131743634, null);
        di3Var7.c = (byte) 6;
        di3Var7.d = (byte) 0;
        di3Var7.e = false;
        di3Var7.f = false;
        di3Var7.g = (byte) 0;
        di3Var7.h = currentTimeMillis - 21600;
        di3Var7.i = true;
        di3Var7.j = false;
        di3Var7.k = -1;
        arrayList.add(di3Var7);
        di3 di3Var8 = new di3();
        di3Var8.a = wi6.M0(2131743641, null);
        di3Var8.b = wi6.M0(2131743633, null);
        di3Var8.c = (byte) 0;
        di3Var8.d = (byte) 0;
        di3Var8.e = false;
        di3Var8.f = false;
        di3Var8.g = (byte) 0;
        di3Var8.h = currentTimeMillis - 25200;
        di3Var8.i = true;
        di3Var8.j = false;
        di3Var8.k = -1;
        arrayList.add(di3Var8);
    }

    private final void G(defpackage.cj9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o82.G(cj9, int):void");
    }

    private final void H(cj9 cj9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            a98 a98Var = (a98) view;
                            a98Var.a.f(2131624324, 100, 100, null);
                            a98Var.a.d();
                            return;
                        }
                        return;
                    }
                    jm5 jm5Var = (jm5) view;
                    jm5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        jm5Var.setText(wi6.M0(2131745433, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        jm5Var.setText(wi6.M0(2131742549, null));
                        return;
                    } else {
                        return;
                    }
                }
                wxb wxbVar = (wxb) view;
                if (i == passcodeActivity.H) {
                    wxbVar.setText(wi6.M0(2131747248, null));
                    wxbVar.setBackground(null);
                    wxbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    wxbVar.setText(wi6.M0(2131753783, null));
                    ud6 textView = wxbVar.getTextView();
                    if (wi6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    wxbVar.setText(wi6.M0(2131742548, null));
                    ud6 textView2 = wxbVar.getTextView();
                    if (wi6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    wxbVar.setText(wi6.M0(2131745432, null));
                    ud6 textView3 = wxbVar.getTextView();
                    if (wi6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            fzb fzbVar = (fzb) view;
            if (i == PasscodeActivity.a0(passcodeActivity)) {
                fzbVar.b(wi6.M0(2131752519, null), true);
                if (hqa.q.isEmpty()) {
                    int i4 = p0c.y6;
                    fzbVar.setTag(Integer.valueOf(i4));
                    r1c.X(fzbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = p0c.A6;
                fzbVar.setTag(Integer.valueOf(i5));
                r1c.X(fzbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Z(passcodeActivity)) {
                int i6 = hqa.w;
                if (i6 == 0) {
                    a0 = wi6.a0("AutoLockDisabled", null, 2131753785, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = wi6.a0("AutoLockInTime", null, 2131753784, wi6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = wi6.a0("AutoLockInTime", null, 2131753784, wi6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = wi6.a0("AutoLockInTime", null, 2131753784, wi6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                fzbVar.c(wi6.M0(2131753786, null), a0, false, true);
                int i7 = p0c.A6;
                fzbVar.setTag(Integer.valueOf(i7));
                r1c.X(fzbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.b0(passcodeActivity)) {
                fzbVar.b(wi6.M0(2131751389, null), false);
                int i8 = p0c.k7;
                fzbVar.setTag(Integer.valueOf(i8));
                r1c.X(fzbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        kxb kxbVar = (kxb) view;
        if (i == PasscodeActivity.c0(passcodeActivity)) {
            kxbVar.f(wi6.M0(2131743350, null), hqa.B, false);
        } else if (i == passcodeActivity.O) {
            kxbVar.f(wi6.M0(2131745431, null), hqa.y, false);
        } else if (i == passcodeActivity.L) {
            String M0 = wi6.M0(2131742637, null);
            if (!c.F(PasscodeActivity.j0(passcodeActivity)).e() || !c.F(PasscodeActivity.k0(passcodeActivity)).X()) {
                z = false;
            }
            kxbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            kxbVar.f(wi6.M0(2131742636, null), c.F(PasscodeActivity.l0(passcodeActivity)).Y(), false);
        }
    }

    private final void I(cj9 cj9Var, int i) {
        jj8 jj8Var = (jj8) this.e;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ti8 ti8Var = (ti8) view;
                ti8Var.setTag(Integer.valueOf(i));
                if (i == jj8Var.E) {
                    ti8Var.a(jj8Var.O, wi6.M0(2131743589, null));
                    return;
                } else if (i == jj8Var.F) {
                    ti8Var.a(jj8Var.P, wi6.M0(2131743590, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        ui8 ui8Var = (ui8) view;
        ui8Var.setTag(Integer.valueOf(i));
        if (i == jj8Var.b) {
            ui8Var.a(wi6.M0(2131751082, null), 0, jj8Var.H);
        } else if (i == jj8Var.r) {
            ui8Var.a(wi6.M0(2131748974, null), -100, jj8Var.Q);
        } else if (i == jj8Var.d) {
            ui8Var.a(wi6.M0(2131751725, null), -100, jj8Var.J);
        } else if (i == jj8Var.c) {
            ui8Var.a(wi6.M0(2131750813, null), -100, jj8Var.I);
        } else if (i == jj8Var.f) {
            ui8Var.a(wi6.M0(2131742323, null), -100, jj8Var.K);
        } else if (i == jj8Var.e) {
            ui8Var.a(wi6.M0(2131745537, null), -100, jj8Var.L);
        } else if (i == jj8Var.w) {
            ui8Var.a(wi6.M0(2131742998, null), 0, jj8Var.S);
        } else if (i == jj8Var.s) {
            ui8Var.a(wi6.M0(2131745049, null), -100, jj8Var.R);
        } else if (i == jj8Var.x) {
            ui8Var.a(wi6.M0(2131749213, null), 0, jj8Var.T);
        } else if (i == jj8Var.y) {
            ui8Var.a(wi6.M0(2131744951, null), 0, jj8Var.V);
        } else if (i == jj8Var.h) {
            ui8Var.a(wi6.M0(2131750802, null), 0, jj8Var.M);
        } else if (i == jj8Var.n) {
            ui8Var.a(wi6.M0(2131744848, null), 0, jj8Var.N);
        }
    }

    private final void J(cj9 cj9Var, int i) {
        boolean R0;
        boolean z;
        rj8 rj8Var = (rj8) this.e;
        mv6 mv6Var = rj8Var.K;
        ArrayList arrayList = rj8Var.n;
        ArrayList arrayList2 = rj8Var.c;
        HashMap hashMap = rj8Var.b;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        gxb gxbVar = (gxb) view;
                        if (i < arrayList.size()) {
                            gxbVar.o(2131232341, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            gxbVar.o(2131232108, wi6.M0(2131752023, null), false);
                            return;
                        }
                    }
                    return;
                }
                xv6 xv6Var = (xv6) mv6Var.e.get(i);
                jqa jqaVar = (jqa) view;
                jqaVar.setPhotoEntry(xv6Var);
                jqaVar.b(hashMap.containsKey(Integer.valueOf(xv6Var.C)), false);
                jqaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = rj8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        li8 li8Var = (li8) view;
        li8Var.setItemSize(rj8Var.S);
        li8Var.setUnderColor(p0c.v0(null, rj8Var.v0, false));
        mf0 imageView = li8Var.getImageView();
        li8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (mv6Var != null) {
            xv6 xv6Var2 = (xv6) mv6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            li8Var.h(xv6Var2, z, true, false, false);
            int i5 = xv6Var2.C;
            if (rj8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            li8Var.e(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            R0 = PhotoViewer.R0(xv6Var2.I);
        } else {
            bw6 bw6Var = (bw6) rj8Var.f.get(i);
            li8Var.i(bw6Var);
            li8Var.getVideoInfoContainer().setVisibility(4);
            if (rj8Var.e) {
                i3 = arrayList2.indexOf(bw6Var.B);
            }
            li8Var.e(i3, hashMap.containsKey(bw6Var.B), false);
            R0 = PhotoViewer.R0(bw6Var.g());
        }
        imageView.getImageReceiver().t0(!R0, true);
        li8Var.getCheckBox().setVisibility((rj8Var.U != 0 || R0) ? 8 : 8);
    }

    private final void K(cj9 cj9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        wj8 wj8Var = (wj8) cj9Var.a;
        int M = bm.M(85.0f);
        if (i != 0) {
            i2 = bm.M(6.0f);
        } else {
            i2 = 0;
        }
        wj8Var.f = M;
        yi2 yi2Var = wj8Var.c;
        mf0 mf0Var = wj8Var.a;
        vj8 vj8Var = wj8Var.e;
        wj8Var.h = i2;
        ((FrameLayout.LayoutParams) wj8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) mf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) vj8Var.getLayoutParams()).rightMargin = i2;
        mf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof xv6) {
            xv6 xv6Var = (xv6) obj;
            int i3 = xv6Var.C;
            wj8Var.setTag(xv6Var);
            vj8Var.setVisibility(4);
            String str = xv6Var.c;
            if (str != null) {
                mf0Var.p(str, null, context.getResources().getDrawable(2131232480));
            } else if (xv6Var.I != null) {
                mf0Var.s(xv6Var.J, xv6Var.K, true);
                if (xv6Var.b && !xv6Var.d()) {
                    vj8Var.setVisibility(0);
                    wj8Var.d.setText(bm.h0(xv6Var.E, false, false));
                    mf0Var.p("vthumb://" + i3 + ":" + xv6Var.I, null, context.getResources().getDrawable(2131232480));
                } else {
                    StringBuilder m = nu9.m(i3, "thumb://", ":");
                    m.append(xv6Var.I);
                    mf0Var.p(m.toString(), null, context.getResources().getDrawable(2131232480));
                }
            } else {
                mf0Var.setImageResource(2131232480);
            }
            yi2Var.a.f(-1, true, false);
            yi2Var.setVisibility(0);
        } else if (obj instanceof bw6) {
            bw6 bw6Var = (bw6) obj;
            wj8Var.setTag(bw6Var);
            wj8Var.setImage(bw6Var);
            vj8Var.setVisibility(4);
            yi2Var.a.f(-1, true, false);
            yi2Var.setVisibility(0);
        }
    }

    private final void L(cj9 cj9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                fzb fzbVar = (fzb) view;
                r1c.X(fzbVar.getTextView(), p0c.A6, null);
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M0 = wi6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    fzbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    r1c.X(fzbVar.getTextView(), p0c.j7, null);
                    fzbVar.b(wi6.M0(2131751536, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                jm5 jm5Var = (jm5) view;
                if (i == proxyListActivity.h) {
                    jm5Var.setText(wi6.M0(2131746197, null));
                    return;
                }
                return;
            case 3:
                kxb kxbVar = (kxb) view;
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M02 = wi6.M0(2131743260, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    kxbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    kxbVar.f(wi6.M0(2131743262, null), hqa.X0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                wxb wxbVar = (wxb) view;
                if (i == proxyListActivity.y) {
                    wxbVar.setText(wi6.M0(2131746195, null));
                    return;
                }
                return;
            case 5:
                j89 j89Var = (j89) view;
                gqa gqaVar = (gqa) arrayList2.get(i - proxyListActivity.n);
                j89Var.setProxy(gqaVar);
                if (hqa.y1 == gqaVar) {
                    z = true;
                } else {
                    z = false;
                }
                j89Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                j89Var.h = contains;
                j89Var.f.a(contains, false);
                j89Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    rya ryaVar = (rya) view;
                    ArrayList arrayList3 = new ArrayList(k89.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = wi6.a0(null, null, 2131746194, arrayList3.get(i3));
                    }
                    ryaVar.setCallback(new ze8((byte) 14));
                    ryaVar.b(hqa.Y0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(cj9 cj9Var, int i) {
        String str;
        mrb mrbVar = (mrb) cj9Var.a;
        nrb nrbVar = (nrb) this.d;
        ArrayList arrayList = nrbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((qz6) arrayList.get(i)).a;
        }
        int direction = nrbVar.getDirection();
        int i2 = mrb.h;
        mrbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = mrbVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    mrbVar.setImageDrawable(qm.m(znc.t0, parseLong, null, mrbVar.f.d()));
                }
            } catch (Exception unused) {
                mrbVar.setImageDrawable(null);
            }
        } else {
            mrbVar.setImageDrawable(sy3.f(str));
        }
        if (mrbVar.d != direction) {
            mrbVar.d = direction;
            mrbVar.requestLayout();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = cj9Var.b();
                q82 q82Var = (q82) obj;
                if (b2 != q82Var.G0 && b2 != q82Var.S0 && b2 != q82Var.N0 && b2 != q82Var.R0 && b2 != q82Var.O0 && b2 != q82Var.T0 && b2 != q82Var.P0 && b2 != q82Var.Q0 && b2 != q82Var.U0 && b2 != q82Var.V0 && b2 != q82Var.Z0.b && b2 != q82Var.Y0.b && b2 != q82Var.X0) {
                    return false;
                }
                return true;
            case 1:
                int b3 = cj9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.e0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = cj9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.f0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.a0(dataSettingsActivity) && b4 != DataSettingsActivity.Z(dataSettingsActivity) && b4 != dataSettingsActivity.F && b4 != dataSettingsActivity.E && b4 != dataSettingsActivity.G && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.L && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.d0(dataSettingsActivity) && b4 != DataSettingsActivity.e0(dataSettingsActivity) && b4 != DataSettingsActivity.c0(dataSettingsActivity) && b4 != DataSettingsActivity.b0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (vu8.G(3)[cj9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = cj9Var.b();
                fp6 fp6Var = (fp6) obj;
                if (b5 != fp6Var.c && b5 != fp6Var.d && b5 != fp6Var.e && b5 != fp6Var.f && b5 != fp6Var.h && b5 != fp6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = cj9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.E || b6 == notificationsSettingsActivity.F || b6 == notificationsSettingsActivity.L || b6 == notificationsSettingsActivity.N || b6 == notificationsSettingsActivity.T || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.M || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.G || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.U || b6 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 8:
                int b7 = cj9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b7 != PasscodeActivity.c0(passcodeActivity) && b7 != PasscodeActivity.Z(passcodeActivity) && b7 != passcodeActivity.O && b7 != PasscodeActivity.a0(passcodeActivity) && b7 != PasscodeActivity.b0(passcodeActivity) && b7 != passcodeActivity.K && b7 != passcodeActivity.L) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
                rj8 rj8Var = (rj8) obj;
                if (rj8Var.K == null) {
                    if (TextUtils.isEmpty(rj8Var.w)) {
                        if (cj9Var.f != 3) {
                            return false;
                        }
                    } else if (cj9Var.b() >= rj8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = cj9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.a0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.Z(proxyListActivity) && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (cj9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (cj9Var.f == 1) {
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
        boolean L = ProxyListActivity.b0(proxyListActivity).L();
        if (size > 0) {
            ProxyListActivity.c0(proxyListActivity).X(size, L);
            if (!L) {
                ProxyListActivity.d0(proxyListActivity).e0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (L) {
            ProxyListActivity.e0(proxyListActivity).K();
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
            gqa gqaVar = (gqa) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(gqaVar)) {
                arrayList.remove(gqaVar);
            } else {
                arrayList.add(gqaVar);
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
                return ((q82) obj).c1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).U;
            case 3:
                return ((ck4) obj).h.size();
            case 4:
                int size = ((yk4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 5:
                return ((hp4) obj).F.size();
            case 6:
                return ((fp6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                ei8 ei8Var = (ei8) obj;
                ArrayList arrayList = ei8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / ei8Var.n);
            case 10:
                return ((jj8) obj).G;
            case 11:
                rj8 rj8Var = (rj8) obj;
                ArrayList arrayList2 = rj8Var.n;
                ArrayList arrayList3 = rj8Var.f;
                mv6 mv6Var = rj8Var.K;
                if (mv6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(rj8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!rj8Var.s ? 1 : 0);
                }
                return mv6Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                qn8 qn8Var = photoViewer.d;
                if (qn8Var == null || qn8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return qk6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((nrb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((nwc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((ck4) obj).m0.get(i);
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
                    return ((gqa) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((nrb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((qz6) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((kwc) ((nwc) obj).h.get(i)).a;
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
                q82 q82Var = (q82) obj;
                if (i != q82Var.N0 && i != q82Var.R0 && i != q82Var.S0 && i != q82Var.O0 && i != q82Var.P0 && i != q82Var.Q0 && i != q82Var.T0 && i != q82Var.Y0.b && i != q82Var.Z0.b) {
                    if (i == q82Var.x0 || i == q82Var.E0 || i == q82Var.I0 || i == q82Var.A0) {
                        return 0;
                    }
                    if (i == q82Var.D0) {
                        return 1;
                    }
                    if (i == q82Var.H0 || i == q82Var.J0 || i == q82Var.C0 || i == q82Var.W0) {
                        return 2;
                    }
                    if (i == q82Var.G0 || i == q82Var.U0 || i == q82Var.X0) {
                        return 3;
                    }
                    if (i == q82Var.y0) {
                        return 4;
                    }
                    if (i == q82Var.z0) {
                        return 11;
                    }
                    if (i == q82Var.B0) {
                        return 7;
                    }
                    if (i == q82Var.K0 || i == q82Var.L0 || i == q82Var.V0) {
                        return 6;
                    }
                    if (i == q82Var.M0) {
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
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.d0(dataSettingsActivity) || i == DataSettingsActivity.e0(dataSettingsActivity) || i == DataSettingsActivity.c0(dataSettingsActivity)) {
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
                return vu8.F(((zo4) ((hp4) obj).F.get(i)).b);
            case 6:
                fp6 fp6Var = (fp6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == fp6Var.c || i == fp6Var.d || i == fp6Var.e || i == fp6Var.f || i == fp6Var.h) {
                    return 1;
                }
                if (i == fp6Var.n) {
                    return 2;
                }
                if (i == fp6Var.r) {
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
            case 9:
                return 0;
            case 10:
                jj8 jj8Var = (jj8) obj;
                if (i == jj8Var.E || i == jj8Var.F) {
                    return 1;
                }
                return 0;
            case 11:
                rj8 rj8Var = (rj8) obj;
                ArrayList arrayList = rj8Var.f;
                if (rj8Var.Z) {
                    return 2;
                }
                if (rj8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i != rj8Var.n.size()) {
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
    public final void t(defpackage.cj9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o82.t(cj9, int):void");
    }

    @Override
    public final void w(cj9 cj9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = cj9Var.f;
                View view = cj9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    j89 j89Var = (j89) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != j89Var.h) {
                        j89Var.h = contains;
                        j89Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        j89Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (cj9Var.f == 3 && list.contains(0)) {
                    kxb kxbVar = (kxb) view;
                    if (i == ProxyListActivity.a0(proxyListActivity)) {
                        kxbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        kxbVar.setChecked(hqa.X0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(cj9Var, i);
                    return;
                }
            default:
                super.w(cj9Var, i, list);
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        n82 jm5Var;
        rya ryaVar;
        View aoaVar;
        FrameLayout frameLayout;
        rxb rxbVar;
        View jm5Var2;
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        k0c k0cVar4;
        k0c k0cVar5;
        View kxbVar;
        ti8 ti8Var;
        gxb gxbVar;
        View aoaVar2;
        FrameLayout frameLayout2;
        View bi6Var;
        byte b = this.c;
        Object obj = this.e;
        int i2 = 0;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                q82 q82Var = (q82) obj;
                boolean z = q82Var.J;
                k0c k0cVar6 = q82Var.c;
                switch (i) {
                    case 0:
                        jm5Var = new jm5((Context) obj2, p0c.F6, 21, 15, false, q82Var.c);
                        break;
                    case 1:
                        View aoaVar3 = new aoa(context, (nu9) null);
                        new jp2(new ColorDrawable(p0c.u0(p0c.U6, k0cVar6)), p0c.X0(context, 2131231237, p0c.V6)).x = true;
                        jm5Var = aoaVar3;
                        break;
                    case 2:
                        jm5Var = new wxb(context, k0cVar6);
                        break;
                    case 3:
                        jm5Var = new gxb(context, k0cVar6);
                        break;
                    case 4:
                    case 11:
                        boolean z2 = q82Var.U;
                        k82 k82Var = new k82(this, (Context) obj2, z2 ? 1 : 0, q82Var.c, i);
                        if (i == 11 && !z) {
                            k82Var.setTextRight(98);
                            k82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final o82 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    o82 o82Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((q82) o82Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((q82) o82Var.e).t0(-3);
                                            return;
                                        default:
                                            ((q82) o82Var.e).l0(view, (ms8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        k82Var.e();
                        k82Var.setIconsColor(p0c.i7);
                        k82Var.c(new l82(this, k82Var, i));
                        jm5Var = k82Var;
                        break;
                    case 5:
                    default:
                        boolean z3 = q82Var.U;
                        n82 n82Var = new n82(this, (Context) obj2, z3 ? 1 : 0, new View.OnClickListener(this) {
                            public final o82 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                o82 o82Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((q82) o82Var.e).t0(-2);
                                        return;
                                    case 1:
                                        ((q82) o82Var.e).t0(-3);
                                        return;
                                    default:
                                        ((q82) o82Var.e).l0(view, (ms8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, q82Var.c);
                        if (!z) {
                            n82Var.setTextRight(140);
                            n82Var.b().setOnClickListener(new cd1(this, n82Var, (byte) 12));
                        }
                        int i3 = p0c.i7;
                        n82Var.setIconsColor(i3);
                        yi2 yi2Var = n82Var.r;
                        if (yi2Var != null) {
                            yi2Var.getCheckBoxBase().i(bm.M(6.0f));
                            CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
                            float f = n82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        n82Var.getCheckBox().b(-1, i3, p0c.e7);
                        n82Var.c(new c00(this, n82Var, (byte) 2));
                        n82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = n82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, n82Var, (byte) 2));
                        textView.setOnKeyListener(new y6(n82Var, (byte) 2));
                        jm5Var = n82Var;
                        break;
                    case 6:
                        jm5Var = new kxb(context, k0cVar6);
                        break;
                    case 7:
                        m82 m82Var = new m82(this, context, q82Var.U ? 1 : 0);
                        m82Var.e();
                        if (!z) {
                            m82Var.setTextRight(98);
                            m82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final o82 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    o82 o82Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((q82) o82Var.e).t0(-2);
                                            return;
                                        case 1:
                                            ((q82) o82Var.e).t0(-3);
                                            return;
                                        default:
                                            ((q82) o82Var.e).l0(view, (ms8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        m82Var.setIconsColor(p0c.i7);
                        m82Var.c(new c00(this, m82Var, (byte) 1));
                        jm5Var = m82Var;
                        break;
                    case 8:
                        View i82Var = new i82(context, (byte) 0);
                        i82Var.setTag(-33024);
                        jm5Var = i82Var;
                        break;
                    case 9:
                        View wbVar = new wb((byte) 6, context, this);
                        wbVar.setTag(-33024);
                        jm5Var = wbVar;
                        break;
                    case 10:
                        ks8 ks8Var = new ks8(context, k0cVar6);
                        ks8Var.getCheckBox().setIcon(2131232543);
                        jm5Var = ks8Var;
                        break;
                }
                return j47.h(jm5Var, jm5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    ryaVar = new wxb(context2);
                                } else {
                                    ryaVar = new iy7(context2);
                                }
                            } else {
                                rya ryaVar2 = new rya(context2, null);
                                ryaVar2.setCallback(new uv2(this, (byte) 14));
                                ryaVar = ryaVar2;
                            }
                        } else {
                            ryaVar = new jm5(context2);
                        }
                    } else {
                        ryaVar = new aoa(context2, (nu9) null);
                    }
                } else {
                    kxb kxbVar2 = new kxb(context2);
                    kxbVar2.d(p0c.a6, p0c.I6, p0c.J6, p0c.K6, p0c.L6);
                    kxbVar2.setTypeface(bm.o());
                    kxbVar2.setHeight(56);
                    ryaVar = kxbVar2;
                }
                return j47.h(ryaVar, ryaVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        aoaVar = new gxb(context3);
                                    } else {
                                        aoaVar = new iy7(context3);
                                    }
                                } else {
                                    aoaVar = new wxb(context3);
                                }
                            } else {
                                aoaVar = new kxb(context3);
                            }
                        } else {
                            aoaVar = new jm5(context3, 22);
                        }
                    } else {
                        aoaVar = new fzb(context3);
                    }
                } else {
                    aoaVar = new aoa(context3, (nu9) null);
                }
                return j47.h(aoaVar, aoaVar, -1, -2);
            case 3:
                return new cj9(new ak4((ck4) obj, (Context) obj2));
            case 4:
                ly0 ly0Var = new ly0(0, null, (Activity) obj2);
                ly0Var.setBackground(null);
                ly0Var.setLayoutParams(new oi9(-1, -2));
                return new cj9(ly0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = vu8.F(vu8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new md(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(bm.M(16.0f));
                        q9a q9aVar = new q9a(launchActivity);
                        frameLayout3.a = q9aVar;
                        q9aVar.setReportChanges(true);
                        q9aVar.setDelegate(new gm3((Object) frameLayout3, (byte) 4));
                        q9aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(q9aVar, n6f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new jm5(launchActivity);
                }
                frameLayout.setLayoutParams(new oi9(-1, -2));
                return new cj9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                rxbVar = new wxb(context4);
                            } else {
                                View fzbVar = new fzb(context4);
                                r1c.h(p0c.X5, null, fzbVar);
                                rxbVar = fzbVar;
                            }
                        } else {
                            rxbVar = new aoa(context4, (nu9) null);
                        }
                    } else {
                        rxb rxbVar2 = new rxb(context4);
                        rxbVar2.setMultilineDetail(true);
                        r1c.h(p0c.X5, null, rxbVar2);
                        rxbVar = rxbVar2;
                    }
                } else {
                    View jm5Var3 = new jm5(context4);
                    r1c.h(p0c.X5, null, jm5Var3);
                    rxbVar = jm5Var3;
                }
                return j47.h(rxbVar, rxbVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    k0cVar = ((e) notificationsSettingsActivity).resourceProvider;
                    jm5Var2 = new jm5(context5, k0cVar);
                } else if (i == 1) {
                    k0cVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    jm5Var2 = new kxb(context5, k0cVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        k0cVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        jm5Var2 = new iy7(21, 64, k0cVar3, (Context) obj2, true);
                    } else if (i != 4) {
                        if (i != 5) {
                            k0cVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            jm5Var2 = new wxb(context5, k0cVar5);
                        } else {
                            k0cVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            jm5Var2 = new fzb(0, k0cVar4, context5);
                        }
                    } else {
                        jm5Var2 = new aoa(context5, (nu9) null);
                    }
                } else {
                    jm5Var2 = new rxb(context5);
                }
                return new cj9(jm5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                kxbVar = new wxb(context6);
                            } else {
                                kxbVar = new a98(context6);
                                kxbVar.setTag(-33024);
                            }
                        } else {
                            kxbVar = new jm5(context6);
                        }
                    } else {
                        kxbVar = new fzb(context6);
                    }
                } else {
                    kxbVar = new kxb(context6);
                }
                return new cj9(kxbVar);
            case 9:
                Context context7 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context7);
                frameLayout4.e = new Paint();
                frameLayout4.b = new mv6[4];
                frameLayout4.a = new sj8[4];
                while (i2 < 4) {
                    frameLayout4.a[i2] = new sj8((uj8) frameLayout4, context7);
                    frameLayout4.addView(frameLayout4.a[i2]);
                    frameLayout4.a[i2].setVisibility(4);
                    frameLayout4.a[i2].setTag(Integer.valueOf(i2));
                    frameLayout4.a[i2].setOnClickListener(new v17(frameLayout4, (byte) 19));
                    i2++;
                }
                frameLayout4.setDelegate(new e78(this, (byte) 6));
                return new cj9(frameLayout4);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    k0c k0cVar7 = ((jj8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context8);
                    frameLayout5.e = new ke7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, n6f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    frameLayout5.b = textView3;
                    r1c.X(textView3, p0c.ig, k0cVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, n6f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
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
                    frameLayout5.addView(view, n6f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new e78(this, (byte) 7));
                    ti8Var = frameLayout5;
                } else {
                    ti8 ti8Var2 = new ti8(context8);
                    ti8Var2.setOnClickListener(new v17(this, (byte) 17));
                    ti8Var = ti8Var2;
                }
                return new cj9(ti8Var);
            case 11:
                rj8 rj8Var = (rj8) obj;
                boolean z4 = rj8Var.s0;
                Context context9 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                ks3 ks3Var = new ks3(context9, null);
                                ks3Var.setForceDarkTheme(z4);
                                gxbVar = ks3Var;
                            } else {
                                gxb gxbVar2 = new gxb(23, context9, true);
                                gxbVar2.setLayoutParams(new oi9(-1, -2));
                                gxbVar = gxbVar2;
                                if (z4) {
                                    r1c.W(gxbVar2.a, rj8Var.w0, null);
                                    r1c.s(gxbVar2.e, p0c.ah, null, PorterDuff.Mode.MULTIPLY);
                                    gxbVar = gxbVar2;
                                }
                            }
                        } else {
                            gxbVar = new jqa(1, null, context9);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context9);
                        frameLayout6.setLayoutParams(new oi9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, n6f.c(-1.0f, -1));
                        gxbVar = frameLayout6;
                    }
                } else {
                    li8 li8Var = new li8(context9, null);
                    li8Var.setDelegate(new oj8(this));
                    FrameLayout checkFrame = li8Var.getCheckFrame();
                    if (rj8Var.U != 0) {
                        i2 = 8;
                    }
                    checkFrame.setVisibility(i2);
                    gxbVar = li8Var;
                }
                return new cj9(gxbVar);
            case 12:
                Context context10 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context10);
                frameLayout7.setWillNotDraw(false);
                mf0 mf0Var = new mf0(context10);
                frameLayout7.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(4.0f));
                frameLayout7.addView(mf0Var, n6f.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context10);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, n6f.e(42, 42, 53));
                vj8 vj8Var = new vj8(context10);
                frameLayout7.e = vj8Var;
                vj8Var.setWillNotDraw(false);
                vj8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                frameLayout7.addView(vj8Var, n6f.e(-1, 16, 83));
                vj8Var.addView(ho4.k(context10, 2131231471), n6f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                vj8Var.addView(textView4, n6f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yi2 yi2Var2 = new yi2(24, null, context10);
                frameLayout7.c = yi2Var2;
                yi2Var2.setDrawBackgroundAsArc(11);
                yi2Var2.b(p0c.Q9, p0c.R9, p0c.P9);
                frameLayout7.addView(yi2Var2, n6f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yi2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new v17(this, (byte) 21));
                return new cj9(frameLayout7);
            case 13:
                Context context11 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        aoaVar2 = new j89((ProxyListActivity) obj, context11);
                                        r1c.h(p0c.X5, null, aoaVar2);
                                    } else {
                                        aoaVar2 = new rya(context11, null);
                                        r1c.h(p0c.X5, null, aoaVar2);
                                    }
                                } else {
                                    aoaVar2 = new wxb(context11);
                                }
                            } else {
                                aoaVar2 = new kxb(context11);
                                r1c.h(p0c.X5, null, aoaVar2);
                            }
                        } else {
                            aoaVar2 = new jm5(context11);
                            r1c.h(p0c.X5, null, aoaVar2);
                        }
                    } else {
                        aoaVar2 = new fzb(context11);
                        r1c.h(p0c.X5, null, aoaVar2);
                    }
                } else {
                    aoaVar2 = new aoa(context11, (nu9) null);
                }
                return j47.h(aoaVar2, aoaVar2, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                hva hvaVar = (hva) obj;
                if (i != 0) {
                    FrameLayout y19Var = new y19(context12, (byte) 7);
                    y19Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    hvaVar.k1 = textView5;
                    r1c.X(textView5, p0c.D5, hvaVar.H0);
                    hvaVar.k1.setTextSize(1, 14.0f);
                    hvaVar.k1.setGravity(17);
                    hvaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    y19Var.addView(hvaVar.k1, n6f.c(40.0f, -1));
                    frameLayout2 = y19Var;
                } else {
                    frameLayout2 = new eva(54, hvaVar.H0, context12, false);
                }
                return new cj9(frameLayout2);
            case 15:
                return new cj9(new mrb((nrb) obj, ((nrb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                if (i == 0) {
                    bi6Var = new ii3(context13, false);
                } else {
                    bi6Var = new bi6(context13);
                }
                bi6Var.setLayoutParams(new oi9(-1, -2));
                return new cj9(bi6Var);
            default:
                return new cj9(new lwc((nwc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(cj9 cj9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                q82 q82Var = (q82) obj;
                vr8 vr8Var = q82Var.z1;
                boolean z = q82Var.J;
                int i3 = cj9Var.f;
                View view = cj9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    ms8 ms8Var = (ms8) view;
                    ms8Var.setTag(1);
                    CharSequence charSequence2 = q82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743528;
                    } else {
                        i2 = 2131746040;
                    }
                    ms8Var.o(charSequence, wi6.M0(i2, null), true);
                    ms8Var.setTag(null);
                    q82Var.x0(cj9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    ms8 ms8Var2 = (ms8) view;
                    ms8Var2.setTag(1);
                    CharSequence charSequence3 = q82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    ms8Var2.o(charSequence, wi6.M0(2131746041, null), false);
                    ms8Var2.setTag(null);
                    ms8Var2.e.a(vr8Var.b(-2), false);
                    q82Var.x0(cj9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = cj9Var.b();
                    ms8 ms8Var3 = (ms8) view;
                    ms8Var3.setTag(1);
                    ms8Var3.a.a(q82Var.n0, false);
                    int i4 = b2 - q82Var.F0;
                    CharSequence charSequence4 = q82Var.W[i4];
                    if (z) {
                        i = 2131743530;
                    } else {
                        i = 2131747367;
                    }
                    ms8Var3.o(charSequence4, wi6.M0(i, null), true);
                    ms8Var3.setTag(null);
                    if (q82Var.w0 == b2) {
                        EditTextBoldCursor textView = ms8Var3.getTextView();
                        textView.requestFocus();
                        q82Var.d.v(textView);
                        q82Var.w0 = -1;
                    }
                    if (!z) {
                        ms8Var3.e.a(vr8Var.b(i4), false);
                    }
                    q82Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    ms8 ms8Var4 = (ms8) view;
                    ms8Var4.setTag(1);
                    CharSequence charSequence5 = q82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    ms8Var4.o(charSequence, wi6.M0(2131754467, null), false);
                    ms8Var4.setTag(null);
                    if (!z) {
                        ms8Var4.e.a(vr8Var.b(-3), false);
                    }
                    q82Var.x0(cj9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (cj9Var.f == 3) {
                    kxb kxbVar = (kxb) cj9Var.a;
                    int b3 = cj9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        kxbVar.setChecked(hqa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        kxbVar.setChecked(hqa.v0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        kxbVar.setChecked(hqa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        kxbVar.setChecked(hqa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = hqa.a;
                        kxbVar.setChecked(nf6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = hqa.a;
                        kxbVar.setChecked(nf6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (cj9Var.f == 3) {
                    kxb kxbVar2 = (kxb) cj9Var.a;
                    int b4 = cj9Var.b();
                    if (b4 == ProxyListActivity.a0(proxyListActivity)) {
                        kxbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        kxbVar2.setChecked(hqa.X0);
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
    public final void z(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                q82 q82Var = (q82) this.e;
                int i = cj9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((ms8) cj9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (q82Var.U) {
                            h82 h82Var = q82Var.O;
                            if (h82Var != null) {
                                h82Var.f();
                            }
                            q82Var.n0(true);
                        }
                        q82Var.s1 = null;
                        textView.clearFocus();
                        q82Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public o82(hp4 hp4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = hp4Var;
        this.d = launchActivity;
    }

    public o82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public o82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
