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
public final class c30 extends sb9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public c30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        og3 og3Var = new og3();
        og3Var.a = ve6.M0(2131743816, null);
        og3Var.b = ve6.M0(2131743808, null);
        og3Var.c = (byte) 0;
        og3Var.d = (byte) 0;
        og3Var.e = true;
        og3Var.f = false;
        og3Var.g = (byte) 0;
        og3Var.h = currentTimeMillis;
        og3Var.i = false;
        og3Var.j = false;
        og3Var.k = 2;
        arrayList.add(og3Var);
        og3 og3Var2 = new og3();
        og3Var2.a = ve6.M0(2131743815, null);
        og3Var2.b = ve6.M0(2131743807, null);
        og3Var2.c = (byte) 1;
        og3Var2.d = (byte) 2;
        og3Var2.e = false;
        og3Var2.f = false;
        og3Var2.g = (byte) 0;
        og3Var2.h = currentTimeMillis - 3600;
        og3Var2.i = false;
        og3Var2.j = false;
        og3Var2.k = -1;
        arrayList.add(og3Var2);
        og3 og3Var3 = new og3();
        og3Var3.a = ve6.M0(2131743814, null);
        og3Var3.b = ve6.M0(2131743806, null);
        og3Var3.c = (byte) 2;
        og3Var3.d = (byte) 3;
        og3Var3.e = false;
        og3Var3.f = true;
        og3Var3.g = (byte) 0;
        og3Var3.h = currentTimeMillis - 7200;
        og3Var3.i = false;
        og3Var3.j = true;
        og3Var3.k = -1;
        arrayList.add(og3Var3);
        og3 og3Var4 = new og3();
        og3Var4.a = ve6.M0(2131743813, null);
        og3Var4.b = ve6.M0(2131743805, null);
        og3Var4.c = (byte) 3;
        og3Var4.d = (byte) 0;
        og3Var4.e = false;
        og3Var4.f = false;
        og3Var4.g = (byte) 2;
        og3Var4.h = currentTimeMillis - 10800;
        og3Var4.i = false;
        og3Var4.j = false;
        og3Var4.k = -1;
        arrayList.add(og3Var4);
        og3 og3Var5 = new og3();
        og3Var5.a = ve6.M0(2131743812, null);
        og3Var5.b = ve6.M0(2131743804, null);
        og3Var5.c = (byte) 4;
        og3Var5.d = (byte) 0;
        og3Var5.e = false;
        og3Var5.f = false;
        og3Var5.g = (byte) 1;
        og3Var5.h = currentTimeMillis - 14400;
        og3Var5.i = false;
        og3Var5.j = false;
        og3Var5.k = 2;
        arrayList.add(og3Var5);
        og3 og3Var6 = new og3();
        og3Var6.a = ve6.M0(2131743811, null);
        og3Var6.b = ve6.M0(2131743803, null);
        og3Var6.c = (byte) 5;
        og3Var6.d = (byte) 0;
        og3Var6.e = false;
        og3Var6.f = false;
        og3Var6.g = (byte) 0;
        og3Var6.h = currentTimeMillis - 18000;
        og3Var6.i = false;
        og3Var6.j = false;
        og3Var6.k = -1;
        arrayList.add(og3Var6);
        og3 og3Var7 = new og3();
        og3Var7.a = ve6.M0(2131743810, null);
        og3Var7.b = ve6.M0(2131743802, null);
        og3Var7.c = (byte) 6;
        og3Var7.d = (byte) 0;
        og3Var7.e = false;
        og3Var7.f = false;
        og3Var7.g = (byte) 0;
        og3Var7.h = currentTimeMillis - 21600;
        og3Var7.i = true;
        og3Var7.j = false;
        og3Var7.k = -1;
        arrayList.add(og3Var7);
        og3 og3Var8 = new og3();
        og3Var8.a = ve6.M0(2131743809, null);
        og3Var8.b = ve6.M0(2131743801, null);
        og3Var8.c = (byte) 0;
        og3Var8.d = (byte) 0;
        og3Var8.e = false;
        og3Var8.f = false;
        og3Var8.g = (byte) 0;
        og3Var8.h = currentTimeMillis - 25200;
        og3Var8.i = true;
        og3Var8.j = false;
        og3Var8.k = -1;
        arrayList.add(og3Var8);
    }

    private final void G(defpackage.yc9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c30.G(yc9, int):void");
    }

    private final void H(yc9 yc9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            a38 a38Var = (a38) view;
                            a38Var.a.f(2131624322, 100, 100, null);
                            a38Var.a.d();
                            return;
                        }
                        return;
                    }
                    mi5 mi5Var = (mi5) view;
                    mi5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        mi5Var.setText(ve6.M0(2131745563, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        mi5Var.setText(ve6.M0(2131742721, null));
                        return;
                    } else {
                        return;
                    }
                }
                lqb lqbVar = (lqb) view;
                if (i == passcodeActivity.H) {
                    lqbVar.setText(ve6.M0(2131747374, null));
                    lqbVar.setBackground(null);
                    lqbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    lqbVar.setText(ve6.M0(2131753782, null));
                    t96 textView = lqbVar.getTextView();
                    if (ve6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    lqbVar.setText(ve6.M0(2131742720, null));
                    t96 textView2 = lqbVar.getTextView();
                    if (ve6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    lqbVar.setText(ve6.M0(2131745562, null));
                    t96 textView3 = lqbVar.getTextView();
                    if (ve6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            trb trbVar = (trb) view;
            if (i == PasscodeActivity.Z(passcodeActivity)) {
                trbVar.b(ve6.M0(2131752517, null), true);
                if (vja.r.isEmpty()) {
                    int i4 = ctb.E6;
                    trbVar.setTag(Integer.valueOf(i4));
                    aub.X(trbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = ctb.G6;
                trbVar.setTag(Integer.valueOf(i5));
                aub.X(trbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Y(passcodeActivity)) {
                int i6 = vja.x;
                if (i6 == 0) {
                    a0 = ve6.a0("AutoLockDisabled", null, 2131753784, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = ve6.a0("AutoLockInTime", null, 2131753783, ve6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = ve6.a0("AutoLockInTime", null, 2131753783, ve6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                trbVar.c(ve6.M0(2131753785, null), a0, false, true);
                int i7 = ctb.G6;
                trbVar.setTag(Integer.valueOf(i7));
                aub.X(trbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.a0(passcodeActivity)) {
                trbVar.b(ve6.M0(2131751390, null), false);
                int i8 = ctb.q7;
                trbVar.setTag(Integer.valueOf(i8));
                aub.X(trbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        zpb zpbVar = (zpb) view;
        if (i == PasscodeActivity.b0(passcodeActivity)) {
            zpbVar.f(ve6.M0(2131743520, null), vja.C, false);
        } else if (i == passcodeActivity.O) {
            zpbVar.f(ve6.M0(2131745561, null), vja.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = ve6.M0(2131742809, null);
            if (!c.D(PasscodeActivity.i0(passcodeActivity)).e() || !c.D(PasscodeActivity.j0(passcodeActivity)).U()) {
                z = false;
            }
            zpbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            zpbVar.f(ve6.M0(2131742808, null), c.D(PasscodeActivity.k0(passcodeActivity)).V(), false);
        }
    }

    private final void I(yc9 yc9Var, int i) {
        ld8 ld8Var = (ld8) this.e;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                uc8 uc8Var = (uc8) view;
                uc8Var.setTag(Integer.valueOf(i));
                if (i == ld8Var.E) {
                    uc8Var.a(ld8Var.O, ve6.M0(2131743759, null));
                    return;
                } else if (i == ld8Var.F) {
                    uc8Var.a(ld8Var.P, ve6.M0(2131743760, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        wc8 wc8Var = (wc8) view;
        wc8Var.setTag(Integer.valueOf(i));
        if (i == ld8Var.b) {
            wc8Var.a(ve6.M0(2131751083, null), 0, ld8Var.H);
        } else if (i == ld8Var.r) {
            wc8Var.a(ve6.M0(2131749048, null), -100, ld8Var.Q);
        } else if (i == ld8Var.d) {
            wc8Var.a(ve6.M0(2131751726, null), -100, ld8Var.J);
        } else if (i == ld8Var.c) {
            wc8Var.a(ve6.M0(2131750814, null), -100, ld8Var.I);
        } else if (i == ld8Var.f) {
            wc8Var.a(ve6.M0(2131742499, null), -100, ld8Var.K);
        } else if (i == ld8Var.e) {
            wc8Var.a(ve6.M0(2131745667, null), -100, ld8Var.L);
        } else if (i == ld8Var.w) {
            wc8Var.a(ve6.M0(2131743168, null), 0, ld8Var.S);
        } else if (i == ld8Var.s) {
            wc8Var.a(ve6.M0(2131745185, null), -100, ld8Var.R);
        } else if (i == ld8Var.x) {
            wc8Var.a(ve6.M0(2131749287, null), 0, ld8Var.T);
        } else if (i == ld8Var.y) {
            wc8Var.a(ve6.M0(2131745087, null), 0, ld8Var.V);
        } else if (i == ld8Var.h) {
            wc8Var.a(ve6.M0(2131750803, null), 0, ld8Var.M);
        } else if (i == ld8Var.n) {
            wc8Var.a(ve6.M0(2131745013, null), 0, ld8Var.N);
        }
    }

    private final void J(yc9 yc9Var, int i) {
        boolean Q0;
        boolean z;
        td8 td8Var = (td8) this.e;
        ir6 ir6Var = td8Var.K;
        ArrayList arrayList = td8Var.n;
        ArrayList arrayList2 = td8Var.c;
        HashMap hashMap = td8Var.b;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        vpb vpbVar = (vpb) view;
                        if (i < arrayList.size()) {
                            vpbVar.o(2131232335, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            vpbVar.o(2131232102, ve6.M0(2131752024, null), false);
                            return;
                        }
                    }
                    return;
                }
                sr6 sr6Var = (sr6) ir6Var.e.get(i);
                xja xjaVar = (xja) view;
                xjaVar.setPhotoEntry(sr6Var);
                xjaVar.b(hashMap.containsKey(Integer.valueOf(sr6Var.C)), false);
                xjaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = td8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        mc8 mc8Var = (mc8) view;
        mc8Var.setItemSize(td8Var.S);
        ne0 imageView = mc8Var.getImageView();
        mc8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (ir6Var != null) {
            sr6 sr6Var2 = (sr6) ir6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            mc8Var.e(sr6Var2, z, true, false, false);
            int i5 = sr6Var2.C;
            if (td8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            mc8Var.c(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(sr6Var2.I);
        } else {
            wr6 wr6Var = (wr6) td8Var.f.get(i);
            mc8Var.f(wr6Var);
            mc8Var.getVideoInfoContainer().setVisibility(4);
            if (td8Var.e) {
                i3 = arrayList2.indexOf(wr6Var.B);
            }
            mc8Var.c(i3, hashMap.containsKey(wr6Var.B), false);
            Q0 = PhotoViewer.Q0(wr6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        mc8Var.getCheckBox().setVisibility((td8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(yc9 yc9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        yd8 yd8Var = (yd8) yc9Var.a;
        int M = gl.M(85.0f);
        if (i != 0) {
            i2 = gl.M(6.0f);
        } else {
            i2 = 0;
        }
        yd8Var.f = M;
        qh2 qh2Var = yd8Var.c;
        ne0 ne0Var = yd8Var.a;
        xd8 xd8Var = yd8Var.e;
        yd8Var.h = i2;
        ((FrameLayout.LayoutParams) yd8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) ne0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) xd8Var.getLayoutParams()).rightMargin = i2;
        ne0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof sr6) {
            sr6 sr6Var = (sr6) obj;
            int i3 = sr6Var.C;
            yd8Var.setTag(sr6Var);
            xd8Var.setVisibility(4);
            String str = sr6Var.c;
            if (str != null) {
                ne0Var.p(str, null, context.getResources().getDrawable(2131232469));
            } else if (sr6Var.I != null) {
                ne0Var.s(sr6Var.J, sr6Var.K, true);
                if (sr6Var.b && !sr6Var.d()) {
                    xd8Var.setVisibility(0);
                    yd8Var.d.setText(gl.h0(sr6Var.E, false, false));
                    ne0Var.p("vthumb://" + i3 + ":" + sr6Var.I, null, context.getResources().getDrawable(2131232469));
                } else {
                    StringBuilder l = mm9.l(i3, "thumb://", ":");
                    l.append(sr6Var.I);
                    ne0Var.p(l.toString(), null, context.getResources().getDrawable(2131232469));
                }
            } else {
                ne0Var.setImageResource(2131232469);
            }
            qh2Var.a.f(-1, true, false);
            qh2Var.setVisibility(0);
        } else if (obj instanceof wr6) {
            wr6 wr6Var = (wr6) obj;
            yd8Var.setTag(wr6Var);
            yd8Var.setImage(wr6Var);
            xd8Var.setVisibility(4);
            qh2Var.a.f(-1, true, false);
            qh2Var.setVisibility(0);
        }
    }

    private final void L(yc9 yc9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                trb trbVar = (trb) view;
                aub.X(trbVar.getTextView(), ctb.G6, null);
                if (i == ProxyListActivity.Y(proxyListActivity)) {
                    String M0 = ve6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    trbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    aub.X(trbVar.getTextView(), ctb.p7, null);
                    trbVar.b(ve6.M0(2131751537, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                mi5 mi5Var = (mi5) view;
                if (i == proxyListActivity.h) {
                    mi5Var.setText(ve6.M0(2131746324, null));
                    return;
                }
                return;
            case 3:
                zpb zpbVar = (zpb) view;
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M02 = ve6.M0(2131743430, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    zpbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    zpbVar.f(ve6.M0(2131743432, null), vja.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                lqb lqbVar = (lqb) view;
                if (i == proxyListActivity.y) {
                    lqbVar.setText(ve6.M0(2131746322, null));
                    return;
                }
                return;
            case 5:
                z19 z19Var = (z19) view;
                uja ujaVar = (uja) arrayList2.get(i - proxyListActivity.n);
                z19Var.setProxy(ujaVar);
                if (vja.x1 == ujaVar) {
                    z = true;
                } else {
                    z = false;
                }
                z19Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                z19Var.h = contains;
                z19Var.f.a(contains, false);
                z19Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    yra yraVar = (yra) view;
                    ArrayList arrayList3 = new ArrayList(a29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = ve6.a0(null, null, 2131746321, arrayList3.get(i3));
                    }
                    yraVar.setCallback(new ze8((byte) 10));
                    yraVar.b(vja.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(yc9 yc9Var, int i) {
        TextView textView;
        dpa dpaVar = (dpa) this.e;
        int i2 = yc9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = dpaVar.k1) != null) {
                textView.setText(ve6.a0("SharingLiveLocationTitle", null, 2131745112, ve6.G(pg6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((apa) yc9Var.a).setDialog(dpa.y0(i - 1));
    }

    private final void N(yc9 yc9Var, int i) {
        String str;
        bkb bkbVar = (bkb) yc9Var.a;
        ckb ckbVar = (ckb) this.d;
        ArrayList arrayList = ckbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((kv6) arrayList.get(i)).a;
        }
        int direction = ckbVar.getDirection();
        int i2 = bkb.h;
        bkbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = bkbVar.b;
                if (!(drawable instanceof vl) || ((vl) drawable).h() != parseLong) {
                    bkbVar.setImageDrawable(vl.m(bgc.t0, parseLong, null, bkbVar.f.d()));
                }
            } catch (Exception unused) {
                bkbVar.setImageDrawable(null);
            }
        } else {
            bkbVar.setImageDrawable(zw3.f(str));
        }
        if (bkbVar.d != direction) {
            bkbVar.d = direction;
            bkbVar.requestLayout();
        }
    }

    private final void O(yc9 yc9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (yc9Var.f == 0) {
            tg3 tg3Var = (tg3) yc9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            tg3Var.t2 = z;
            tg3Var.setDialog((og3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = yc9Var.b();
                if (b2 != 1 && (!MediaController.v0(du9.Y((du9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = yc9Var.b();
                b82 b82Var = (b82) obj;
                if (b3 != b82Var.G0 && b3 != b82Var.S0 && b3 != b82Var.N0 && b3 != b82Var.R0 && b3 != b82Var.O0 && b3 != b82Var.T0 && b3 != b82Var.P0 && b3 != b82Var.Q0 && b3 != b82Var.U0 && b3 != b82Var.V0 && b3 != b82Var.Z0.b && b3 != b82Var.Y0.b && b3 != b82Var.X0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = yc9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.d0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.Z(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = yc9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.e0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.Z(dataSettingsActivity) && b5 != DataSettingsActivity.Y(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != DataSettingsActivity.b0(dataSettingsActivity) && b5 != DataSettingsActivity.a0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (yo8.G(3)[yc9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = yc9Var.b();
                bl6 bl6Var = (bl6) obj;
                if (b6 != bl6Var.c && b6 != bl6Var.d && b6 != bl6Var.e && b6 != bl6Var.f && b6 != bl6Var.h && b6 != bl6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = yc9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = yc9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b8 != PasscodeActivity.b0(passcodeActivity) && b8 != PasscodeActivity.Y(passcodeActivity) && b8 != passcodeActivity.O && b8 != PasscodeActivity.Z(passcodeActivity) && b8 != PasscodeActivity.a0(passcodeActivity) && b8 != passcodeActivity.K && b8 != passcodeActivity.L) {
                    return false;
                }
                return true;
            case 10:
                return true;
            case 11:
                return false;
            case 12:
                td8 td8Var = (td8) obj;
                if (td8Var.K == null) {
                    if (TextUtils.isEmpty(td8Var.w)) {
                        if (yc9Var.f != 3) {
                            return false;
                        }
                    } else if (yc9Var.b() >= td8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = yc9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.Z(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.Y(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (yc9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (yc9Var.f == 1) {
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
        boolean N = ProxyListActivity.a0(proxyListActivity).N();
        if (size > 0) {
            ProxyListActivity.b0(proxyListActivity).Z(size, N);
            if (!N) {
                ProxyListActivity.c0(proxyListActivity).g0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (N) {
            ProxyListActivity.d0(proxyListActivity).M();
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
            uja ujaVar = (uja) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(ujaVar)) {
                arrayList.remove(ujaVar);
            } else {
                arrayList.add(ujaVar);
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
                return ((b82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((gi4) obj).h.size();
            case 5:
                int size = ((cj4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((kn4) obj).F.size();
            case 7:
                return ((bl6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                fc8 fc8Var = (fc8) obj;
                ArrayList arrayList = fc8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / fc8Var.n);
            case 11:
                return ((ld8) obj).G;
            case 12:
                td8 td8Var = (td8) obj;
                ArrayList arrayList2 = td8Var.n;
                ArrayList arrayList3 = td8Var.f;
                ir6 ir6Var = td8Var.K;
                if (ir6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(td8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!td8Var.s ? 1 : 0);
                }
                return ir6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                qh8 qh8Var = photoViewer.d;
                if (qh8Var == null || qh8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return pg6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((ckb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((wnc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((gi4) obj).m0.get(i);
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
                if (i == ProxyListActivity.Y(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.Z(proxyListActivity)) {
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
                    return ((uja) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((ckb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((kv6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((tnc) ((wnc) obj).h.get(i)).a;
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
                b82 b82Var = (b82) obj;
                if (i != b82Var.N0 && i != b82Var.R0 && i != b82Var.S0 && i != b82Var.O0 && i != b82Var.P0 && i != b82Var.Q0 && i != b82Var.T0 && i != b82Var.Y0.b && i != b82Var.Z0.b) {
                    if (i == b82Var.x0 || i == b82Var.E0 || i == b82Var.I0 || i == b82Var.A0) {
                        return 0;
                    }
                    if (i == b82Var.D0) {
                        return 1;
                    }
                    if (i == b82Var.H0 || i == b82Var.J0 || i == b82Var.C0 || i == b82Var.W0) {
                        return 2;
                    }
                    if (i == b82Var.G0 || i == b82Var.U0 || i == b82Var.X0) {
                        return 3;
                    }
                    if (i == b82Var.y0) {
                        return 4;
                    }
                    if (i == b82Var.z0) {
                        return 11;
                    }
                    if (i == b82Var.B0) {
                        return 7;
                    }
                    if (i == b82Var.K0 || i == b82Var.L0 || i == b82Var.V0) {
                        return 6;
                    }
                    if (i == b82Var.M0) {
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
                if (i == DataAutoDownloadActivity.Y(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.d0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.Z(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.b0(dataAutoDownloadActivity)) {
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
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.c0(dataSettingsActivity) || i == DataSettingsActivity.d0(dataSettingsActivity) || i == DataSettingsActivity.b0(dataSettingsActivity)) {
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
                return yo8.F(((cn4) ((kn4) obj).F.get(i)).b);
            case 7:
                bl6 bl6Var = (bl6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == bl6Var.c || i == bl6Var.d || i == bl6Var.e || i == bl6Var.f || i == bl6Var.h) {
                    return 1;
                }
                if (i == bl6Var.n) {
                    return 2;
                }
                if (i != bl6Var.r) {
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
                if (i != PasscodeActivity.b0(passcodeActivity) && i != passcodeActivity.O && i != passcodeActivity.L && i != passcodeActivity.K) {
                    if (i == PasscodeActivity.Z(passcodeActivity) || i == PasscodeActivity.Y(passcodeActivity) || i == PasscodeActivity.a0(passcodeActivity)) {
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
                ld8 ld8Var = (ld8) obj;
                if (i == ld8Var.E || i == ld8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                td8 td8Var = (td8) obj;
                ArrayList arrayList = td8Var.f;
                if (td8Var.Z) {
                    return 2;
                }
                if (td8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == td8Var.n.size()) {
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
                if (i == ProxyListActivity.Y(proxyListActivity) || i == proxyListActivity.E) {
                    return 1;
                }
                if (i == ProxyListActivity.Z(proxyListActivity) || i == proxyListActivity.w) {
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
    public final void t(defpackage.yc9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c30.t(yc9, int):void");
    }

    @Override
    public final void v(yc9 yc9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = yc9Var.f;
                View view = yc9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    z19 z19Var = (z19) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != z19Var.h) {
                        z19Var.h = contains;
                        z19Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        z19Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (yc9Var.f == 3 && list.contains(0)) {
                    zpb zpbVar = (zpb) view;
                    if (i == ProxyListActivity.Z(proxyListActivity)) {
                        zpbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        zpbVar.setChecked(vja.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(yc9Var, i);
                    return;
                }
            default:
                super.v(yc9Var, i, list);
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        int i2;
        y72 mi5Var;
        int i3;
        z72 z72Var;
        yra yraVar;
        View ohaVar;
        FrameLayout frameLayout;
        gqb gqbVar;
        View mi5Var2;
        ysb ysbVar;
        ysb ysbVar2;
        ysb ysbVar3;
        ysb ysbVar4;
        ysb ysbVar5;
        View zpbVar;
        uc8 uc8Var;
        vpb vpbVar;
        View ohaVar2;
        FrameLayout frameLayout2;
        View ae6Var;
        byte b = this.c;
        int i4 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    trbVar = new mi5(context);
                } else if (i == 1) {
                    trbVar = new zpb(context);
                } else if (i == 2) {
                    trb trbVar2 = new trb(context);
                    trbVar2.setCanDisable(true);
                    trbVar = trbVar2;
                } else {
                    trbVar = new lqb(context);
                }
                trbVar.setLayoutParams(new kc9(-1, -2));
                return new yc9(trbVar);
            case 1:
                Context context2 = (Context) obj2;
                b82 b82Var = (b82) obj;
                boolean z = b82Var.J;
                ysb ysbVar6 = b82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        mi5Var = new mi5((Context) obj2, ctb.L6, 21, 15, false, b82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View ohaVar3 = new oha(context2, (mm9) null);
                        new co2(new ColorDrawable(ctb.v0(ctb.a7, ysbVar6)), ctb.W0(context2, 2131231235, ctb.b7)).x = true;
                        mi5Var = ohaVar3;
                        break;
                    case 2:
                        i2 = -2;
                        mi5Var = new lqb(context2, ysbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        mi5Var = new vpb(context2, ysbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        w72 w72Var = new w72(this, (Context) obj2, b82Var.U ? 1 : 0, b82Var.c, i);
                        if (i == 11 && !z) {
                            w72Var.setTextRight(98);
                            w72Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final c30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    c30 c30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((b82) c30Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((b82) c30Var.e).s0(-3);
                                            return;
                                        default:
                                            ((b82) c30Var.e).l0(view, (om8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        w72Var.e();
                        w72Var.setIconsColor(ctb.o7);
                        w72Var.c(new x72(this, w72Var, i));
                        mi5Var = w72Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        z72 z72Var2 = new z72(this, (Context) obj2, b82Var.U ? 1 : 0, new View.OnClickListener(this) {
                            public final c30 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                c30 c30Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((b82) c30Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((b82) c30Var.e).s0(-3);
                                        return;
                                    default:
                                        ((b82) c30Var.e).l0(view, (om8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, b82Var.c);
                        if (!z) {
                            z72Var2.setTextRight(140);
                            z72Var2.b().setOnClickListener(new fc1(this, z72Var2, (byte) 12));
                        }
                        int i5 = ctb.o7;
                        z72Var2.setIconsColor(i5);
                        qh2 qh2Var = z72Var2.r;
                        if (qh2Var != null) {
                            qh2Var.getCheckBoxBase().i(gl.M(6.0f));
                            CheckBoxBase checkBoxBase = qh2Var.getCheckBoxBase();
                            float f = z72Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        z72Var2.getCheckBox().b(-1, i5, ctb.k7);
                        z72Var2.c(new cz(this, z72Var2, (byte) 2));
                        z72Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = z72Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, z72Var2, (byte) 2));
                        textView.setOnKeyListener(new w6(z72Var2, (byte) 2));
                        z72Var = z72Var2;
                        i2 = i3;
                        mi5Var = z72Var;
                        break;
                    case 6:
                        i2 = -2;
                        mi5Var = new zpb(context2, ysbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        y72 y72Var = new y72(this, context2, b82Var.U ? 1 : 0);
                        y72Var.e();
                        if (!z) {
                            y72Var.setTextRight(98);
                            y72Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final c30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    c30 c30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((b82) c30Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((b82) c30Var.e).s0(-3);
                                            return;
                                        default:
                                            ((b82) c30Var.e).l0(view, (om8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        y72Var.setIconsColor(ctb.o7);
                        y72Var.c(new cz(this, y72Var, (byte) 1));
                        mi5Var = y72Var;
                        break;
                    case 8:
                        i3 = -2;
                        View u72Var = new u72(context2, (byte) 0);
                        u72Var.setTag(-33024);
                        z72Var = u72Var;
                        i2 = i3;
                        mi5Var = z72Var;
                        break;
                    case 9:
                        i3 = -2;
                        View sbVar = new sb((byte) 6, context2, this);
                        sbVar.setTag(-33024);
                        z72Var = sbVar;
                        i2 = i3;
                        mi5Var = z72Var;
                        break;
                    case 10:
                        i3 = -2;
                        mm8 mm8Var = new mm8(context2, ysbVar6);
                        mm8Var.getCheckBox().setIcon(2131232532);
                        z72Var = mm8Var;
                        i2 = i3;
                        mi5Var = z72Var;
                        break;
                }
                return sw6.h(mi5Var, mi5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    yraVar = new lqb(context3);
                                } else {
                                    yraVar = new zs7(context3);
                                }
                            } else {
                                yra yraVar2 = new yra(context3, null);
                                yraVar2.setCallback(new ku2(this, (byte) 14));
                                yraVar = yraVar2;
                            }
                        } else {
                            yraVar = new mi5(context3);
                        }
                    } else {
                        yraVar = new oha(context3, (mm9) null);
                    }
                } else {
                    zpb zpbVar2 = new zpb(context3);
                    zpbVar2.d(ctb.g6, ctb.O6, ctb.P6, ctb.Q6, ctb.R6);
                    zpbVar2.setTypeface(gl.o());
                    zpbVar2.setHeight(56);
                    yraVar = zpbVar2;
                }
                return sw6.h(yraVar, yraVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        ohaVar = new vpb(context4);
                                    } else {
                                        ohaVar = new zs7(context4);
                                    }
                                } else {
                                    ohaVar = new lqb(context4);
                                }
                            } else {
                                ohaVar = new zpb(context4);
                            }
                        } else {
                            ohaVar = new mi5(context4, 22);
                        }
                    } else {
                        ohaVar = new trb(context4);
                    }
                } else {
                    ohaVar = new oha(context4, (mm9) null);
                }
                return sw6.h(ohaVar, ohaVar, -1, -2);
            case 4:
                return new yc9(new ei4((gi4) obj, (Context) obj2));
            case 5:
                sx0 sx0Var = new sx0(0, null, (Activity) obj2);
                sx0Var.setBackground(null);
                sx0Var.setLayoutParams(new kc9(-1, -2));
                return new yc9(sx0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = yo8.F(yo8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new ad(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(gl.M(16.0f));
                        o3a o3aVar = new o3a(launchActivity);
                        frameLayout3.a = o3aVar;
                        o3aVar.setReportChanges(true);
                        o3aVar.setDelegate(new uh4((Object) frameLayout3, (byte) 2));
                        o3aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(o3aVar, uxe.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new mi5(launchActivity);
                }
                frameLayout.setLayoutParams(new kc9(-1, -2));
                return new yc9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                gqbVar = new lqb(context5);
                            } else {
                                View trbVar3 = new trb(context5);
                                aub.h(ctb.d6, null, trbVar3);
                                gqbVar = trbVar3;
                            }
                        } else {
                            gqbVar = new oha(context5, (mm9) null);
                        }
                    } else {
                        gqb gqbVar2 = new gqb(context5);
                        gqbVar2.setMultilineDetail(true);
                        aub.h(ctb.d6, null, gqbVar2);
                        gqbVar = gqbVar2;
                    }
                } else {
                    View mi5Var3 = new mi5(context5);
                    aub.h(ctb.d6, null, mi5Var3);
                    gqbVar = mi5Var3;
                }
                return sw6.h(gqbVar, gqbVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    ysbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    mi5Var2 = new mi5(context6, ysbVar);
                } else if (i == 1) {
                    ysbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    mi5Var2 = new zpb(context6, ysbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        ysbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        mi5Var2 = new zs7((Context) obj2, 21, 64, true, ysbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            ysbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            mi5Var2 = new lqb(context6, ysbVar5);
                        } else {
                            ysbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            mi5Var2 = new trb(0, ysbVar4, context6);
                        }
                    } else {
                        mi5Var2 = new oha(context6, (mm9) null);
                    }
                } else {
                    mi5Var2 = new gqb(context6);
                }
                return new yc9(mi5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                zpbVar = new lqb(context7);
                            } else {
                                zpbVar = new a38(context7);
                                zpbVar.setTag(-33024);
                            }
                        } else {
                            zpbVar = new mi5(context7);
                        }
                    } else {
                        zpbVar = new trb(context7);
                    }
                } else {
                    zpbVar = new zpb(context7);
                }
                return new yc9(zpbVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new ir6[4];
                frameLayout4.a = new ud8[4];
                for (int i6 = 0; i6 < 4; i6++) {
                    frameLayout4.a[i6] = new ud8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i6]);
                    frameLayout4.a[i6].setVisibility(4);
                    frameLayout4.a[i6].setTag(Integer.valueOf(i6));
                    frameLayout4.a[i6].setOnClickListener(new xu7(frameLayout4, (byte) 14));
                }
                frameLayout4.setDelegate(new d38(this, (byte) 4));
                return new yc9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    ysb ysbVar7 = ((ld8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new g87(frameLayout5, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, uxe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    aub.X(textView3, ctb.qg, ysbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, uxe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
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
                    frameLayout5.addView(view, uxe.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new d38(this, (byte) 5));
                    uc8Var = frameLayout5;
                } else {
                    uc8 uc8Var2 = new uc8(context9);
                    uc8Var2.setOnClickListener(new xu7(this, (byte) 12));
                    uc8Var = uc8Var2;
                }
                return new yc9(uc8Var);
            case 12:
                td8 td8Var = (td8) obj;
                boolean z2 = td8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                oq3 oq3Var = new oq3(context10, null);
                                oq3Var.setForceDarkTheme(z2);
                                vpbVar = oq3Var;
                            } else {
                                vpb vpbVar2 = new vpb(23, context10, true);
                                vpbVar2.setLayoutParams(new kc9(-1, -2));
                                vpbVar = vpbVar2;
                                if (z2) {
                                    aub.W(vpbVar2.a, td8Var.w0, null);
                                    aub.s(vpbVar2.e, ctb.ih, null, PorterDuff.Mode.MULTIPLY);
                                    vpbVar = vpbVar2;
                                }
                            }
                        } else {
                            vpbVar = new xja(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new kc9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, uxe.c(-1.0f, -1));
                        vpbVar = frameLayout6;
                    }
                } else {
                    mc8 mc8Var = new mc8(context10, null);
                    mc8Var.setDelegate(new qd8(this));
                    FrameLayout checkFrame = mc8Var.getCheckFrame();
                    if (td8Var.U == 0) {
                        i4 = 0;
                    }
                    checkFrame.setVisibility(i4);
                    vpbVar = mc8Var;
                }
                return new yc9(vpbVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                ne0 ne0Var = new ne0(context11);
                frameLayout7.a = ne0Var;
                ne0Var.setRoundRadius(gl.M(4.0f));
                frameLayout7.addView(ne0Var, uxe.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, uxe.e(42, 42, 53));
                xd8 xd8Var = new xd8(context11);
                frameLayout7.e = xd8Var;
                xd8Var.setWillNotDraw(false);
                xd8Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
                frameLayout7.addView(xd8Var, uxe.e(-1, 16, 83));
                xd8Var.addView(of4.k(context11, 2131231469), uxe.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                xd8Var.addView(textView4, uxe.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                qh2 qh2Var2 = new qh2(24, null, context11);
                frameLayout7.c = qh2Var2;
                qh2Var2.setDrawBackgroundAsArc(11);
                qh2Var2.b(ctb.W9, ctb.X9, ctb.V9);
                frameLayout7.addView(qh2Var2, uxe.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                qh2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new xu7(this, (byte) 16));
                return new yc9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        ohaVar2 = new z19((ProxyListActivity) obj, context12);
                                        aub.h(ctb.d6, null, ohaVar2);
                                    } else {
                                        ohaVar2 = new yra(context12, null);
                                        aub.h(ctb.d6, null, ohaVar2);
                                    }
                                } else {
                                    ohaVar2 = new lqb(context12);
                                }
                            } else {
                                ohaVar2 = new zpb(context12);
                                aub.h(ctb.d6, null, ohaVar2);
                            }
                        } else {
                            ohaVar2 = new mi5(context12);
                            aub.h(ctb.d6, null, ohaVar2);
                        }
                    } else {
                        ohaVar2 = new trb(context12);
                        aub.h(ctb.d6, null, ohaVar2);
                    }
                } else {
                    ohaVar2 = new oha(context12, (mm9) null);
                }
                return sw6.h(ohaVar2, ohaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                dpa dpaVar = (dpa) obj;
                if (i != 0) {
                    FrameLayout aw8Var = new aw8(context13, (byte) 8);
                    aw8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    dpaVar.k1 = textView5;
                    aub.X(textView5, ctb.J5, dpaVar.H0);
                    dpaVar.k1.setTextSize(1, 14.0f);
                    dpaVar.k1.setGravity(17);
                    dpaVar.k1.setPadding(0, 0, 0, gl.M(8.0f));
                    aw8Var.addView(dpaVar.k1, uxe.c(40.0f, -1));
                    frameLayout2 = aw8Var;
                } else {
                    frameLayout2 = new apa(54, dpaVar.H0, context13, false);
                }
                return new yc9(frameLayout2);
            case 16:
                return new yc9(new bkb((ckb) obj, ((ckb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    ae6Var = new tg3(context14, false);
                } else {
                    ae6Var = new ae6(context14);
                }
                ae6Var.setLayoutParams(new kc9(-1, -2));
                return new yc9(ae6Var);
            default:
                return new yc9(new unc((wnc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(yc9 yc9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                b82 b82Var = (b82) obj;
                xl8 xl8Var = b82Var.z1;
                boolean z = b82Var.J;
                int i3 = yc9Var.f;
                View view = yc9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    om8 om8Var = (om8) view;
                    om8Var.setTag(1);
                    CharSequence charSequence2 = b82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743698;
                    } else {
                        i2 = 2131746167;
                    }
                    om8Var.o(charSequence, ve6.M0(i2, null), true);
                    om8Var.setTag(null);
                    b82Var.w0(yc9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    om8 om8Var2 = (om8) view;
                    om8Var2.setTag(1);
                    CharSequence charSequence3 = b82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    om8Var2.o(charSequence, ve6.M0(2131746168, null), false);
                    om8Var2.setTag(null);
                    om8Var2.e.a(xl8Var.b(-2), false);
                    b82Var.w0(yc9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = yc9Var.b();
                    om8 om8Var3 = (om8) view;
                    om8Var3.setTag(1);
                    om8Var3.a.a(b82Var.n0, false);
                    int i4 = b2 - b82Var.F0;
                    CharSequence charSequence4 = b82Var.W[i4];
                    if (z) {
                        i = 2131743700;
                    } else {
                        i = 2131747493;
                    }
                    om8Var3.o(charSequence4, ve6.M0(i, null), true);
                    om8Var3.setTag(null);
                    if (b82Var.w0 == b2) {
                        EditTextBoldCursor textView = om8Var3.getTextView();
                        textView.requestFocus();
                        b82Var.d.w(textView);
                        b82Var.w0 = -1;
                    }
                    if (!z) {
                        om8Var3.e.a(xl8Var.b(i4), false);
                    }
                    b82Var.w0(b2, view);
                    return;
                } else if (i3 == 7) {
                    om8 om8Var4 = (om8) view;
                    om8Var4.setTag(1);
                    CharSequence charSequence5 = b82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    om8Var4.o(charSequence, ve6.M0(2131754467, null), false);
                    om8Var4.setTag(null);
                    if (!z) {
                        om8Var4.e.a(xl8Var.b(-3), false);
                    }
                    b82Var.w0(yc9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (yc9Var.f == 3) {
                    zpb zpbVar = (zpb) yc9Var.a;
                    int b3 = yc9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        zpbVar.setChecked(vja.A0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        zpbVar.setChecked(vja.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        zpbVar.setChecked(vja.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        zpbVar.setChecked(vja.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = vja.a;
                        zpbVar.setChecked(mb6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = vja.a;
                        zpbVar.setChecked(mb6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (yc9Var.f == 3) {
                    zpb zpbVar2 = (zpb) yc9Var.a;
                    int b4 = yc9Var.b();
                    if (b4 == ProxyListActivity.Z(proxyListActivity)) {
                        zpbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        zpbVar2.setChecked(vja.W0);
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
    public final void z(yc9 yc9Var) {
        switch (this.c) {
            case 1:
                b82 b82Var = (b82) this.e;
                int i = yc9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((om8) yc9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (b82Var.U) {
                            t72 t72Var = b82Var.O;
                            if (t72Var != null) {
                                t72Var.f();
                            }
                            b82Var.n0(true);
                        }
                        b82Var.s1 = null;
                        textView.clearFocus();
                        b82Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public c30(kn4 kn4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = kn4Var;
        this.d = launchActivity;
    }

    public c30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public c30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
