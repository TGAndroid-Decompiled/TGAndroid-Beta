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
public final class t82 extends dg9 {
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
        fi3Var.a = ii6.M0(2131743727, null);
        fi3Var.b = ii6.M0(2131743719, null);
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
        fi3Var2.a = ii6.M0(2131743726, null);
        fi3Var2.b = ii6.M0(2131743718, null);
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
        fi3Var3.a = ii6.M0(2131743725, null);
        fi3Var3.b = ii6.M0(2131743717, null);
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
        fi3Var4.a = ii6.M0(2131743724, null);
        fi3Var4.b = ii6.M0(2131743716, null);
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
        fi3Var5.a = ii6.M0(2131743723, null);
        fi3Var5.b = ii6.M0(2131743715, null);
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
        fi3Var6.a = ii6.M0(2131743722, null);
        fi3Var6.b = ii6.M0(2131743714, null);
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
        fi3Var7.a = ii6.M0(2131743721, null);
        fi3Var7.b = ii6.M0(2131743713, null);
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
        fi3Var8.a = ii6.M0(2131743720, null);
        fi3Var8.b = ii6.M0(2131743712, null);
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

    private final void G(defpackage.fh9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.G(fh9, int):void");
    }

    private final void H(fh9 fh9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            h78 h78Var = (h78) view;
                            h78Var.a.f(2131624323, 100, 100, null);
                            h78Var.a.d();
                            return;
                        }
                        return;
                    }
                    wl5 wl5Var = (wl5) view;
                    wl5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        wl5Var.setText(ii6.M0(2131745483, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        wl5Var.setText(ii6.M0(2131742631, null));
                        return;
                    } else {
                        return;
                    }
                }
                ovb ovbVar = (ovb) view;
                if (i == passcodeActivity.H) {
                    ovbVar.setText(ii6.M0(2131747297, null));
                    ovbVar.setBackground(null);
                    ovbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    ovbVar.setText(ii6.M0(2131753783, null));
                    gd6 textView = ovbVar.getTextView();
                    if (ii6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    ovbVar.setText(ii6.M0(2131742630, null));
                    gd6 textView2 = ovbVar.getTextView();
                    if (ii6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    ovbVar.setText(ii6.M0(2131745482, null));
                    gd6 textView3 = ovbVar.getTextView();
                    if (ii6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            wwb wwbVar = (wwb) view;
            if (i == PasscodeActivity.b0(passcodeActivity)) {
                wwbVar.b(ii6.M0(2131752519, null), true);
                if (hoa.r.isEmpty()) {
                    int i4 = eyb.y6;
                    wwbVar.setTag(Integer.valueOf(i4));
                    gzb.X(wwbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = eyb.A6;
                wwbVar.setTag(Integer.valueOf(i5));
                gzb.X(wwbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.a0(passcodeActivity)) {
                int i6 = hoa.x;
                if (i6 == 0) {
                    a0 = ii6.a0("AutoLockDisabled", null, 2131753785, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = ii6.a0("AutoLockInTime", null, 2131753784, ii6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = ii6.a0("AutoLockInTime", null, 2131753784, ii6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = ii6.a0("AutoLockInTime", null, 2131753784, ii6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                wwbVar.c(ii6.M0(2131753786, null), a0, false, true);
                int i7 = eyb.A6;
                wwbVar.setTag(Integer.valueOf(i7));
                gzb.X(wwbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.c0(passcodeActivity)) {
                wwbVar.b(ii6.M0(2131751392, null), false);
                int i8 = eyb.k7;
                wwbVar.setTag(Integer.valueOf(i8));
                gzb.X(wwbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        cvb cvbVar = (cvb) view;
        if (i == PasscodeActivity.d0(passcodeActivity)) {
            cvbVar.f(ii6.M0(2131743431, null), hoa.C, false);
        } else if (i == passcodeActivity.O) {
            cvbVar.f(ii6.M0(2131745481, null), hoa.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = ii6.M0(2131742719, null);
            if (!c.D(PasscodeActivity.k0(passcodeActivity)).e() || !c.D(PasscodeActivity.l0(passcodeActivity)).U()) {
                z = false;
            }
            cvbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            cvbVar.f(ii6.M0(2131742718, null), c.D(PasscodeActivity.m0(passcodeActivity)).V(), false);
        }
    }

    private final void I(fh9 fh9Var, int i) {
        sh8 sh8Var = (sh8) this.e;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ch8 ch8Var = (ch8) view;
                ch8Var.setTag(Integer.valueOf(i));
                if (i == sh8Var.E) {
                    ch8Var.a(sh8Var.O, ii6.M0(2131743670, null));
                    return;
                } else if (i == sh8Var.F) {
                    ch8Var.a(sh8Var.P, ii6.M0(2131743671, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        dh8 dh8Var = (dh8) view;
        dh8Var.setTag(Integer.valueOf(i));
        if (i == sh8Var.b) {
            dh8Var.a(ii6.M0(2131751085, null), 0, sh8Var.H);
        } else if (i == sh8Var.r) {
            dh8Var.a(ii6.M0(2131749023, null), -100, sh8Var.Q);
        } else if (i == sh8Var.d) {
            dh8Var.a(ii6.M0(2131751728, null), -100, sh8Var.J);
        } else if (i == sh8Var.c) {
            dh8Var.a(ii6.M0(2131750816, null), -100, sh8Var.I);
        } else if (i == sh8Var.f) {
            dh8Var.a(ii6.M0(2131742406, null), -100, sh8Var.K);
        } else if (i == sh8Var.e) {
            dh8Var.a(ii6.M0(2131745587, null), -100, sh8Var.L);
        } else if (i == sh8Var.w) {
            dh8Var.a(ii6.M0(2131743079, null), 0, sh8Var.S);
        } else if (i == sh8Var.s) {
            dh8Var.a(ii6.M0(2131745099, null), -100, sh8Var.R);
        } else if (i == sh8Var.x) {
            dh8Var.a(ii6.M0(2131749262, null), 0, sh8Var.T);
        } else if (i == sh8Var.y) {
            dh8Var.a(ii6.M0(2131745001, null), 0, sh8Var.V);
        } else if (i == sh8Var.h) {
            dh8Var.a(ii6.M0(2131750805, null), 0, sh8Var.M);
        } else if (i == sh8Var.n) {
            dh8Var.a(ii6.M0(2131744927, null), 0, sh8Var.N);
        }
    }

    private final void J(fh9 fh9Var, int i) {
        boolean Q0;
        boolean z;
        ai8 ai8Var = (ai8) this.e;
        ju6 ju6Var = ai8Var.K;
        ArrayList arrayList = ai8Var.n;
        ArrayList arrayList2 = ai8Var.c;
        HashMap hashMap = ai8Var.b;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        yub yubVar = (yub) view;
                        if (i < arrayList.size()) {
                            yubVar.o(2131232337, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            yubVar.o(2131232104, ii6.M0(2131752026, null), false);
                            return;
                        }
                    }
                    return;
                }
                uu6 uu6Var = (uu6) ju6Var.e.get(i);
                joa joaVar = (joa) view;
                joaVar.setPhotoEntry(uu6Var);
                joaVar.b(hashMap.containsKey(Integer.valueOf(uu6Var.C)), false);
                joaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = ai8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ug8 ug8Var = (ug8) view;
        ug8Var.setItemSize(ai8Var.S);
        mf0 imageView = ug8Var.getImageView();
        ug8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (ju6Var != null) {
            uu6 uu6Var2 = (uu6) ju6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            ug8Var.g(uu6Var2, z, true, false, false);
            int i5 = uu6Var2.C;
            if (ai8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            ug8Var.d(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(uu6Var2.I);
        } else {
            yu6 yu6Var = (yu6) ai8Var.f.get(i);
            ug8Var.h(yu6Var);
            ug8Var.getVideoInfoContainer().setVisibility(4);
            if (ai8Var.e) {
                i3 = arrayList2.indexOf(yu6Var.B);
            }
            ug8Var.d(i3, hashMap.containsKey(yu6Var.B), false);
            Q0 = PhotoViewer.Q0(yu6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        ug8Var.getCheckBox().setVisibility((ai8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(fh9 fh9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        fi8 fi8Var = (fi8) fh9Var.a;
        int M = bm.M(85.0f);
        if (i != 0) {
            i2 = bm.M(6.0f);
        } else {
            i2 = 0;
        }
        fi8Var.f = M;
        yi2 yi2Var = fi8Var.c;
        mf0 mf0Var = fi8Var.a;
        ei8 ei8Var = fi8Var.e;
        fi8Var.h = i2;
        ((FrameLayout.LayoutParams) fi8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) mf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) ei8Var.getLayoutParams()).rightMargin = i2;
        mf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof uu6) {
            uu6 uu6Var = (uu6) obj;
            int i3 = uu6Var.C;
            fi8Var.setTag(uu6Var);
            ei8Var.setVisibility(4);
            String str = uu6Var.c;
            if (str != null) {
                mf0Var.p(str, null, context.getResources().getDrawable(2131232476));
            } else if (uu6Var.I != null) {
                mf0Var.s(uu6Var.J, uu6Var.K, true);
                if (uu6Var.b && !uu6Var.d()) {
                    ei8Var.setVisibility(0);
                    fi8Var.d.setText(bm.h0(uu6Var.E, false, false));
                    mf0Var.p("vthumb://" + i3 + ":" + uu6Var.I, null, context.getResources().getDrawable(2131232476));
                } else {
                    StringBuilder l = qs9.l(i3, "thumb://", ":");
                    l.append(uu6Var.I);
                    mf0Var.p(l.toString(), null, context.getResources().getDrawable(2131232476));
                }
            } else {
                mf0Var.setImageResource(2131232476);
            }
            yi2Var.a.f(-1, true, false);
            yi2Var.setVisibility(0);
        } else if (obj instanceof yu6) {
            yu6 yu6Var = (yu6) obj;
            fi8Var.setTag(yu6Var);
            fi8Var.setImage(yu6Var);
            ei8Var.setVisibility(4);
            yi2Var.a.f(-1, true, false);
            yi2Var.setVisibility(0);
        }
    }

    private final void L(fh9 fh9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                wwb wwbVar = (wwb) view;
                gzb.X(wwbVar.getTextView(), eyb.A6, null);
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M0 = ii6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    wwbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    gzb.X(wwbVar.getTextView(), eyb.j7, null);
                    wwbVar.b(ii6.M0(2131751539, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                wl5 wl5Var = (wl5) view;
                if (i == proxyListActivity.h) {
                    wl5Var.setText(ii6.M0(2131746247, null));
                    return;
                }
                return;
            case 3:
                cvb cvbVar = (cvb) view;
                if (i == ProxyListActivity.b0(proxyListActivity)) {
                    String M02 = ii6.M0(2131743341, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    cvbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    cvbVar.f(ii6.M0(2131743343, null), hoa.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                ovb ovbVar = (ovb) view;
                if (i == proxyListActivity.y) {
                    ovbVar.setText(ii6.M0(2131746245, null));
                    return;
                }
                return;
            case 5:
                n69 n69Var = (n69) view;
                goa goaVar = (goa) arrayList2.get(i - proxyListActivity.n);
                n69Var.setProxy(goaVar);
                if (hoa.x1 == goaVar) {
                    z = true;
                } else {
                    z = false;
                }
                n69Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                n69Var.h = contains;
                n69Var.f.a(contains, false);
                n69Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    qwa qwaVar = (qwa) view;
                    ArrayList arrayList3 = new ArrayList(o69.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = ii6.a0(null, null, 2131746244, arrayList3.get(i3));
                    }
                    qwaVar.setCallback(new jd8((byte) 14));
                    qwaVar.b(hoa.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(fh9 fh9Var, int i) {
        String str;
        epb epbVar = (epb) fh9Var.a;
        fpb fpbVar = (fpb) this.d;
        ArrayList arrayList = fpbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((my6) arrayList.get(i)).a;
        }
        int direction = fpbVar.getDirection();
        int i2 = epb.h;
        epbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = epbVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    epbVar.setImageDrawable(qm.m(glc.t0, parseLong, null, epbVar.f.d()));
                }
            } catch (Exception unused) {
                epbVar.setImageDrawable(null);
            }
        } else {
            epbVar.setImageDrawable(ry3.f(str));
        }
        if (epbVar.d != direction) {
            epbVar.d = direction;
            epbVar.requestLayout();
        }
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = fh9Var.b();
                v82 v82Var = (v82) obj;
                if (b2 != v82Var.G0 && b2 != v82Var.S0 && b2 != v82Var.N0 && b2 != v82Var.R0 && b2 != v82Var.O0 && b2 != v82Var.T0 && b2 != v82Var.P0 && b2 != v82Var.Q0 && b2 != v82Var.U0 && b2 != v82Var.V0 && b2 != v82Var.Z0.b && b2 != v82Var.Y0.b && b2 != v82Var.X0) {
                    return false;
                }
                return true;
            case 1:
                int b3 = fh9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.f0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.d0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = fh9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.g0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.b0(dataSettingsActivity) && b4 != DataSettingsActivity.a0(dataSettingsActivity) && b4 != dataSettingsActivity.F && b4 != dataSettingsActivity.E && b4 != dataSettingsActivity.G && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.L && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.e0(dataSettingsActivity) && b4 != DataSettingsActivity.f0(dataSettingsActivity) && b4 != DataSettingsActivity.d0(dataSettingsActivity) && b4 != DataSettingsActivity.c0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (dt8.G(3)[fh9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = fh9Var.b();
                po6 po6Var = (po6) obj;
                if (b5 != po6Var.c && b5 != po6Var.d && b5 != po6Var.e && b5 != po6Var.f && b5 != po6Var.h && b5 != po6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = fh9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.E || b6 == notificationsSettingsActivity.F || b6 == notificationsSettingsActivity.L || b6 == notificationsSettingsActivity.N || b6 == notificationsSettingsActivity.T || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.M || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.G || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.U || b6 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 8:
                int b7 = fh9Var.b();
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
                ai8 ai8Var = (ai8) obj;
                if (ai8Var.K == null) {
                    if (TextUtils.isEmpty(ai8Var.w)) {
                        if (fh9Var.f != 3) {
                            return false;
                        }
                    } else if (fh9Var.b() >= ai8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = fh9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.b0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.a0(proxyListActivity) && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (fh9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (fh9Var.f == 1) {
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
            goa goaVar = (goa) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(goaVar)) {
                arrayList.remove(goaVar);
            } else {
                arrayList.add(goaVar);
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
                return ((po6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                ng8 ng8Var = (ng8) obj;
                ArrayList arrayList = ng8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / ng8Var.n);
            case 10:
                return ((sh8) obj).G;
            case 11:
                ai8 ai8Var = (ai8) obj;
                ArrayList arrayList2 = ai8Var.n;
                ArrayList arrayList3 = ai8Var.f;
                ju6 ju6Var = ai8Var.K;
                if (ju6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(ai8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!ai8Var.s ? 1 : 0);
                }
                return ju6Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                yl8 yl8Var = photoViewer.d;
                if (yl8Var == null || yl8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return ck6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((fpb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((etc) obj).h.size();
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
                    return ((goa) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((fpb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((my6) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((btc) ((etc) obj).h.get(i)).a;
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
                return dt8.F(((bp4) ((jp4) obj).F.get(i)).b);
            case 6:
                po6 po6Var = (po6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == po6Var.c || i == po6Var.d || i == po6Var.e || i == po6Var.f || i == po6Var.h) {
                    return 1;
                }
                if (i == po6Var.n) {
                    return 2;
                }
                if (i == po6Var.r) {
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
                sh8 sh8Var = (sh8) obj;
                if (i == sh8Var.E || i == sh8Var.F) {
                    return 1;
                }
                return 0;
            case 11:
                ai8 ai8Var = (ai8) obj;
                ArrayList arrayList = ai8Var.f;
                if (ai8Var.Z) {
                    return 2;
                }
                if (ai8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i != ai8Var.n.size()) {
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
    public final void t(defpackage.fh9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t82.t(fh9, int):void");
    }

    @Override
    public final void u(fh9 fh9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = fh9Var.f;
                View view = fh9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    n69 n69Var = (n69) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != n69Var.h) {
                        n69Var.h = contains;
                        n69Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        n69Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (fh9Var.f == 3 && list.contains(0)) {
                    cvb cvbVar = (cvb) view;
                    if (i == ProxyListActivity.b0(proxyListActivity)) {
                        cvbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        cvbVar.setChecked(hoa.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(fh9Var, i);
                    return;
                }
            default:
                super.u(fh9Var, i, list);
                return;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        s82 wl5Var;
        qwa qwaVar;
        View amaVar;
        FrameLayout frameLayout;
        jvb jvbVar;
        View wl5Var2;
        ayb aybVar;
        ayb aybVar2;
        ayb aybVar3;
        ayb aybVar4;
        ayb aybVar5;
        View cvbVar;
        ch8 ch8Var;
        yub yubVar;
        View amaVar2;
        FrameLayout frameLayout2;
        View nh6Var;
        byte b = this.c;
        int i2 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                v82 v82Var = (v82) obj;
                boolean z = v82Var.J;
                ayb aybVar6 = v82Var.c;
                switch (i) {
                    case 0:
                        wl5Var = new wl5((Context) obj2, eyb.F6, 21, 15, false, v82Var.c);
                        break;
                    case 1:
                        View amaVar3 = new ama(context, (qs9) null);
                        new lp2(new ColorDrawable(eyb.u0(eyb.U6, aybVar6)), eyb.W0(context, 2131231235, eyb.V6)).x = true;
                        wl5Var = amaVar3;
                        break;
                    case 2:
                        wl5Var = new ovb(context, aybVar6);
                        break;
                    case 3:
                        wl5Var = new yub(context, aybVar6);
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
                                            ((v82) t82Var.e).m0(view, (uq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        p82Var.e();
                        p82Var.setIconsColor(eyb.i7);
                        p82Var.c(new q82(this, p82Var, i));
                        wl5Var = p82Var;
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
                                        ((v82) t82Var.e).m0(view, (uq8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, v82Var.c);
                        if (!z) {
                            s82Var.setTextRight(140);
                            s82Var.b().setOnClickListener(new fd1(this, s82Var, (byte) 12));
                        }
                        int i3 = eyb.i7;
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
                        s82Var.getCheckBox().b(-1, i3, eyb.e7);
                        s82Var.c(new b00(this, s82Var, (byte) 2));
                        s82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = s82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, s82Var, (byte) 2));
                        textView.setOnKeyListener(new y6(s82Var, (byte) 2));
                        wl5Var = s82Var;
                        break;
                    case 6:
                        wl5Var = new cvb(context, aybVar6);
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
                                            ((v82) t82Var.e).m0(view, (uq8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        r82Var.setIconsColor(eyb.i7);
                        r82Var.c(new b00(this, r82Var, (byte) 1));
                        wl5Var = r82Var;
                        break;
                    case 8:
                        View n82Var = new n82(context, (byte) 0);
                        n82Var.setTag(-33024);
                        wl5Var = n82Var;
                        break;
                    case 9:
                        View wbVar = new wb((byte) 6, context, this);
                        wbVar.setTag(-33024);
                        wl5Var = wbVar;
                        break;
                    case 10:
                        sq8 sq8Var = new sq8(context, aybVar6);
                        sq8Var.getCheckBox().setIcon(2131232539);
                        wl5Var = sq8Var;
                        break;
                }
                return e37.h(wl5Var, wl5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    qwaVar = new ovb(context2);
                                } else {
                                    qwaVar = new dx7(context2);
                                }
                            } else {
                                qwa qwaVar2 = new qwa(context2, null);
                                qwaVar2.setCallback(new ow2(this, (byte) 13));
                                qwaVar = qwaVar2;
                            }
                        } else {
                            qwaVar = new wl5(context2);
                        }
                    } else {
                        qwaVar = new ama(context2, (qs9) null);
                    }
                } else {
                    cvb cvbVar2 = new cvb(context2);
                    cvbVar2.d(eyb.a6, eyb.I6, eyb.J6, eyb.K6, eyb.L6);
                    cvbVar2.setTypeface(bm.o());
                    cvbVar2.setHeight(56);
                    qwaVar = cvbVar2;
                }
                return e37.h(qwaVar, qwaVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        amaVar = new yub(context3);
                                    } else {
                                        amaVar = new dx7(context3);
                                    }
                                } else {
                                    amaVar = new ovb(context3);
                                }
                            } else {
                                amaVar = new cvb(context3);
                            }
                        } else {
                            amaVar = new wl5(context3, 22);
                        }
                    } else {
                        amaVar = new wwb(context3);
                    }
                } else {
                    amaVar = new ama(context3, (qs9) null);
                }
                return e37.h(amaVar, amaVar, -1, -2);
            case 3:
                return new fh9(new ek4((gk4) obj, (Context) obj2));
            case 4:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new rg9(-1, -2));
                return new fh9(py0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = dt8.F(dt8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new md(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(bm.M(16.0f));
                        t7a t7aVar = new t7a(launchActivity);
                        frameLayout3.a = t7aVar;
                        t7aVar.setReportChanges(true);
                        t7aVar.setDelegate(new yl4((Object) frameLayout3, (byte) 1));
                        t7aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(t7aVar, j3f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new wl5(launchActivity);
                }
                frameLayout.setLayoutParams(new rg9(-1, -2));
                return new fh9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                jvbVar = new ovb(context4);
                            } else {
                                View wwbVar = new wwb(context4);
                                gzb.h(eyb.X5, null, wwbVar);
                                jvbVar = wwbVar;
                            }
                        } else {
                            jvbVar = new ama(context4, (qs9) null);
                        }
                    } else {
                        jvb jvbVar2 = new jvb(context4);
                        jvbVar2.setMultilineDetail(true);
                        gzb.h(eyb.X5, null, jvbVar2);
                        jvbVar = jvbVar2;
                    }
                } else {
                    View wl5Var3 = new wl5(context4);
                    gzb.h(eyb.X5, null, wl5Var3);
                    jvbVar = wl5Var3;
                }
                return e37.h(jvbVar, jvbVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    aybVar = ((e) notificationsSettingsActivity).resourceProvider;
                    wl5Var2 = new wl5(context5, aybVar);
                } else if (i == 1) {
                    aybVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    wl5Var2 = new cvb(context5, aybVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        aybVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        wl5Var2 = new dx7((Context) obj2, 21, 64, true, aybVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            aybVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            wl5Var2 = new ovb(context5, aybVar5);
                        } else {
                            aybVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            wl5Var2 = new wwb(0, aybVar4, context5);
                        }
                    } else {
                        wl5Var2 = new ama(context5, (qs9) null);
                    }
                } else {
                    wl5Var2 = new jvb(context5);
                }
                return new fh9(wl5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                cvbVar = new ovb(context6);
                            } else {
                                cvbVar = new h78(context6);
                                cvbVar.setTag(-33024);
                            }
                        } else {
                            cvbVar = new wl5(context6);
                        }
                    } else {
                        cvbVar = new wwb(context6);
                    }
                } else {
                    cvbVar = new cvb(context6);
                }
                return new fh9(cvbVar);
            case 9:
                Context context7 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context7);
                frameLayout4.e = new Paint();
                frameLayout4.b = new ju6[4];
                frameLayout4.a = new bi8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    frameLayout4.a[i4] = new bi8((di8) frameLayout4, context7);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new ec7(frameLayout4, (byte) 18));
                }
                frameLayout4.setDelegate(new y78(this, (byte) 3));
                return new fh9(frameLayout4);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    ayb aybVar7 = ((sh8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context8);
                    frameLayout5.e = new hd7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, j3f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    frameLayout5.b = textView3;
                    gzb.X(textView3, eyb.ig, aybVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, j3f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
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
                    frameLayout5.addView(view, j3f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new y78(this, (byte) 4));
                    ch8Var = frameLayout5;
                } else {
                    ch8 ch8Var2 = new ch8(context8);
                    ch8Var2.setOnClickListener(new ec7(this, (byte) 16));
                    ch8Var = ch8Var2;
                }
                return new fh9(ch8Var);
            case 11:
                ai8 ai8Var = (ai8) obj;
                boolean z2 = ai8Var.s0;
                Context context9 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                hs3 hs3Var = new hs3(context9, null);
                                hs3Var.setForceDarkTheme(z2);
                                yubVar = hs3Var;
                            } else {
                                yub yubVar2 = new yub(23, context9, true);
                                yubVar2.setLayoutParams(new rg9(-1, -2));
                                yubVar = yubVar2;
                                if (z2) {
                                    gzb.W(yubVar2.a, ai8Var.w0, null);
                                    gzb.s(yubVar2.e, eyb.ah, null, PorterDuff.Mode.MULTIPLY);
                                    yubVar = yubVar2;
                                }
                            }
                        } else {
                            yubVar = new joa(1, null, context9);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context9);
                        frameLayout6.setLayoutParams(new rg9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, j3f.c(-1.0f, -1));
                        yubVar = frameLayout6;
                    }
                } else {
                    ug8 ug8Var = new ug8(context9, null);
                    ug8Var.setDelegate(new xh8(this));
                    FrameLayout checkFrame = ug8Var.getCheckFrame();
                    if (ai8Var.U == 0) {
                        i2 = 0;
                    }
                    checkFrame.setVisibility(i2);
                    yubVar = ug8Var;
                }
                return new fh9(yubVar);
            case 12:
                Context context10 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context10);
                frameLayout7.setWillNotDraw(false);
                mf0 mf0Var = new mf0(context10);
                frameLayout7.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(4.0f));
                frameLayout7.addView(mf0Var, j3f.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context10);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, j3f.e(42, 42, 53));
                ei8 ei8Var = new ei8(context10);
                frameLayout7.e = ei8Var;
                ei8Var.setWillNotDraw(false);
                ei8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                frameLayout7.addView(ei8Var, j3f.e(-1, 16, 83));
                ei8Var.addView(jo4.k(context10, 2131231469), j3f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                ei8Var.addView(textView4, j3f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yi2 yi2Var2 = new yi2(24, null, context10);
                frameLayout7.c = yi2Var2;
                yi2Var2.setDrawBackgroundAsArc(11);
                yi2Var2.b(eyb.Q9, eyb.R9, eyb.P9);
                frameLayout7.addView(yi2Var2, j3f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yi2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new ec7(this, (byte) 20));
                return new fh9(frameLayout7);
            case 13:
                Context context11 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        amaVar2 = new n69((ProxyListActivity) obj, context11);
                                        gzb.h(eyb.X5, null, amaVar2);
                                    } else {
                                        amaVar2 = new qwa(context11, null);
                                        gzb.h(eyb.X5, null, amaVar2);
                                    }
                                } else {
                                    amaVar2 = new ovb(context11);
                                }
                            } else {
                                amaVar2 = new cvb(context11);
                                gzb.h(eyb.X5, null, amaVar2);
                            }
                        } else {
                            amaVar2 = new wl5(context11);
                            gzb.h(eyb.X5, null, amaVar2);
                        }
                    } else {
                        amaVar2 = new wwb(context11);
                        gzb.h(eyb.X5, null, amaVar2);
                    }
                } else {
                    amaVar2 = new ama(context11, (qs9) null);
                }
                return e37.h(amaVar2, amaVar2, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                ota otaVar = (ota) obj;
                if (i != 0) {
                    FrameLayout k09Var = new k09(context12, (byte) 8);
                    k09Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    otaVar.k1 = textView5;
                    gzb.X(textView5, eyb.D5, otaVar.H0);
                    otaVar.k1.setTextSize(1, 14.0f);
                    otaVar.k1.setGravity(17);
                    otaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    k09Var.addView(otaVar.k1, j3f.c(40.0f, -1));
                    frameLayout2 = k09Var;
                } else {
                    frameLayout2 = new lta(54, otaVar.H0, context12, false);
                }
                return new fh9(frameLayout2);
            case 15:
                return new fh9(new epb((fpb) obj, ((fpb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                if (i == 0) {
                    nh6Var = new ki3(context13, false);
                } else {
                    nh6Var = new nh6(context13);
                }
                nh6Var.setLayoutParams(new rg9(-1, -2));
                return new fh9(nh6Var);
            default:
                return new fh9(new ctc((etc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(fh9 fh9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                v82 v82Var = (v82) obj;
                dq8 dq8Var = v82Var.z1;
                boolean z = v82Var.J;
                int i3 = fh9Var.f;
                View view = fh9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    uq8 uq8Var = (uq8) view;
                    uq8Var.setTag(1);
                    CharSequence charSequence2 = v82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743609;
                    } else {
                        i2 = 2131746090;
                    }
                    uq8Var.o(charSequence, ii6.M0(i2, null), true);
                    uq8Var.setTag(null);
                    v82Var.x0(fh9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    uq8 uq8Var2 = (uq8) view;
                    uq8Var2.setTag(1);
                    CharSequence charSequence3 = v82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    uq8Var2.o(charSequence, ii6.M0(2131746091, null), false);
                    uq8Var2.setTag(null);
                    uq8Var2.e.a(dq8Var.b(-2), false);
                    v82Var.x0(fh9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = fh9Var.b();
                    uq8 uq8Var3 = (uq8) view;
                    uq8Var3.setTag(1);
                    uq8Var3.a.a(v82Var.n0, false);
                    int i4 = b2 - v82Var.F0;
                    CharSequence charSequence4 = v82Var.W[i4];
                    if (z) {
                        i = 2131743611;
                    } else {
                        i = 2131747416;
                    }
                    uq8Var3.o(charSequence4, ii6.M0(i, null), true);
                    uq8Var3.setTag(null);
                    if (v82Var.w0 == b2) {
                        EditTextBoldCursor textView = uq8Var3.getTextView();
                        textView.requestFocus();
                        v82Var.d.w(textView);
                        v82Var.w0 = -1;
                    }
                    if (!z) {
                        uq8Var3.e.a(dq8Var.b(i4), false);
                    }
                    v82Var.x0(b2, view);
                    return;
                } else if (i3 == 7) {
                    uq8 uq8Var4 = (uq8) view;
                    uq8Var4.setTag(1);
                    CharSequence charSequence5 = v82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    uq8Var4.o(charSequence, ii6.M0(2131754467, null), false);
                    uq8Var4.setTag(null);
                    if (!z) {
                        uq8Var4.e.a(dq8Var.b(-3), false);
                    }
                    v82Var.x0(fh9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (fh9Var.f == 3) {
                    cvb cvbVar = (cvb) fh9Var.a;
                    int b3 = fh9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        cvbVar.setChecked(hoa.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        cvbVar.setChecked(hoa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        cvbVar.setChecked(hoa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        cvbVar.setChecked(hoa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = hoa.a;
                        cvbVar.setChecked(ze6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = hoa.a;
                        cvbVar.setChecked(ze6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (fh9Var.f == 3) {
                    cvb cvbVar2 = (cvb) fh9Var.a;
                    int b4 = fh9Var.b();
                    if (b4 == ProxyListActivity.b0(proxyListActivity)) {
                        cvbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        cvbVar2.setChecked(hoa.W0);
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
    public final void z(fh9 fh9Var) {
        switch (this.c) {
            case 0:
                v82 v82Var = (v82) this.e;
                int i = fh9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((uq8) fh9Var.a).getTextView();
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
