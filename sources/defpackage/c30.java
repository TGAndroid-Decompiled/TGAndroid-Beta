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
public final class c30 extends tb9 {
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
        og3Var.a = ue6.M0(2131743814, null);
        og3Var.b = ue6.M0(2131743806, null);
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
        og3Var2.a = ue6.M0(2131743813, null);
        og3Var2.b = ue6.M0(2131743805, null);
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
        og3Var3.a = ue6.M0(2131743812, null);
        og3Var3.b = ue6.M0(2131743804, null);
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
        og3Var4.a = ue6.M0(2131743811, null);
        og3Var4.b = ue6.M0(2131743803, null);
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
        og3Var5.a = ue6.M0(2131743810, null);
        og3Var5.b = ue6.M0(2131743802, null);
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
        og3Var6.a = ue6.M0(2131743809, null);
        og3Var6.b = ue6.M0(2131743801, null);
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
        og3Var7.a = ue6.M0(2131743808, null);
        og3Var7.b = ue6.M0(2131743800, null);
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
        og3Var8.a = ue6.M0(2131743807, null);
        og3Var8.b = ue6.M0(2131743799, null);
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

    private final void G(defpackage.zc9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c30.G(zc9, int):void");
    }

    private final void H(zc9 zc9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            b38 b38Var = (b38) view;
                            b38Var.a.f(2131624322, 100, 100, null);
                            b38Var.a.d();
                            return;
                        }
                        return;
                    }
                    li5 li5Var = (li5) view;
                    li5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        li5Var.setText(ue6.M0(2131745561, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        li5Var.setText(ue6.M0(2131742719, null));
                        return;
                    } else {
                        return;
                    }
                }
                nqb nqbVar = (nqb) view;
                if (i == passcodeActivity.H) {
                    nqbVar.setText(ue6.M0(2131747372, null));
                    nqbVar.setBackground(null);
                    nqbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    nqbVar.setText(ue6.M0(2131753782, null));
                    t96 textView = nqbVar.getTextView();
                    if (ue6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    nqbVar.setText(ue6.M0(2131742718, null));
                    t96 textView2 = nqbVar.getTextView();
                    if (ue6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    nqbVar.setText(ue6.M0(2131745560, null));
                    t96 textView3 = nqbVar.getTextView();
                    if (ue6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            vrb vrbVar = (vrb) view;
            if (i == PasscodeActivity.a0(passcodeActivity)) {
                vrbVar.b(ue6.M0(2131752517, null), true);
                if (wja.r.isEmpty()) {
                    int i4 = etb.E6;
                    vrbVar.setTag(Integer.valueOf(i4));
                    cub.X(vrbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = etb.G6;
                vrbVar.setTag(Integer.valueOf(i5));
                cub.X(vrbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Z(passcodeActivity)) {
                int i6 = wja.x;
                if (i6 == 0) {
                    a0 = ue6.a0("AutoLockDisabled", null, 2131753784, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = ue6.a0("AutoLockInTime", null, 2131753783, ue6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = ue6.a0("AutoLockInTime", null, 2131753783, ue6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                vrbVar.c(ue6.M0(2131753785, null), a0, false, true);
                int i7 = etb.G6;
                vrbVar.setTag(Integer.valueOf(i7));
                cub.X(vrbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.b0(passcodeActivity)) {
                vrbVar.b(ue6.M0(2131751390, null), false);
                int i8 = etb.q7;
                vrbVar.setTag(Integer.valueOf(i8));
                cub.X(vrbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        bqb bqbVar = (bqb) view;
        if (i == PasscodeActivity.c0(passcodeActivity)) {
            bqbVar.f(ue6.M0(2131743518, null), wja.C, false);
        } else if (i == passcodeActivity.O) {
            bqbVar.f(ue6.M0(2131745559, null), wja.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = ue6.M0(2131742807, null);
            if (!c.D(PasscodeActivity.j0(passcodeActivity)).e() || !c.D(PasscodeActivity.k0(passcodeActivity)).U()) {
                z = false;
            }
            bqbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            bqbVar.f(ue6.M0(2131742806, null), c.D(PasscodeActivity.l0(passcodeActivity)).V(), false);
        }
    }

    private final void I(zc9 zc9Var, int i) {
        md8 md8Var = (md8) this.e;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                vc8 vc8Var = (vc8) view;
                vc8Var.setTag(Integer.valueOf(i));
                if (i == md8Var.E) {
                    vc8Var.a(md8Var.O, ue6.M0(2131743757, null));
                    return;
                } else if (i == md8Var.F) {
                    vc8Var.a(md8Var.P, ue6.M0(2131743758, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        xc8 xc8Var = (xc8) view;
        xc8Var.setTag(Integer.valueOf(i));
        if (i == md8Var.b) {
            xc8Var.a(ue6.M0(2131751083, null), 0, md8Var.H);
        } else if (i == md8Var.r) {
            xc8Var.a(ue6.M0(2131749048, null), -100, md8Var.Q);
        } else if (i == md8Var.d) {
            xc8Var.a(ue6.M0(2131751726, null), -100, md8Var.J);
        } else if (i == md8Var.c) {
            xc8Var.a(ue6.M0(2131750814, null), -100, md8Var.I);
        } else if (i == md8Var.f) {
            xc8Var.a(ue6.M0(2131742497, null), -100, md8Var.K);
        } else if (i == md8Var.e) {
            xc8Var.a(ue6.M0(2131745665, null), -100, md8Var.L);
        } else if (i == md8Var.w) {
            xc8Var.a(ue6.M0(2131743166, null), 0, md8Var.S);
        } else if (i == md8Var.s) {
            xc8Var.a(ue6.M0(2131745183, null), -100, md8Var.R);
        } else if (i == md8Var.x) {
            xc8Var.a(ue6.M0(2131749287, null), 0, md8Var.T);
        } else if (i == md8Var.y) {
            xc8Var.a(ue6.M0(2131745085, null), 0, md8Var.V);
        } else if (i == md8Var.h) {
            xc8Var.a(ue6.M0(2131750803, null), 0, md8Var.M);
        } else if (i == md8Var.n) {
            xc8Var.a(ue6.M0(2131745011, null), 0, md8Var.N);
        }
    }

    private final void J(zc9 zc9Var, int i) {
        boolean Q0;
        boolean z;
        ud8 ud8Var = (ud8) this.e;
        hr6 hr6Var = ud8Var.K;
        ArrayList arrayList = ud8Var.n;
        ArrayList arrayList2 = ud8Var.c;
        HashMap hashMap = ud8Var.b;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        xpb xpbVar = (xpb) view;
                        if (i < arrayList.size()) {
                            xpbVar.o(2131232335, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            xpbVar.o(2131232102, ue6.M0(2131752024, null), false);
                            return;
                        }
                    }
                    return;
                }
                rr6 rr6Var = (rr6) hr6Var.e.get(i);
                yja yjaVar = (yja) view;
                yjaVar.setPhotoEntry(rr6Var);
                yjaVar.b(hashMap.containsKey(Integer.valueOf(rr6Var.C)), false);
                yjaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = ud8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        nc8 nc8Var = (nc8) view;
        nc8Var.setItemSize(ud8Var.S);
        ne0 imageView = nc8Var.getImageView();
        nc8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (hr6Var != null) {
            rr6 rr6Var2 = (rr6) hr6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            nc8Var.e(rr6Var2, z, true, false, false);
            int i5 = rr6Var2.C;
            if (ud8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            nc8Var.c(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(rr6Var2.I);
        } else {
            vr6 vr6Var = (vr6) ud8Var.f.get(i);
            nc8Var.f(vr6Var);
            nc8Var.getVideoInfoContainer().setVisibility(4);
            if (ud8Var.e) {
                i3 = arrayList2.indexOf(vr6Var.B);
            }
            nc8Var.c(i3, hashMap.containsKey(vr6Var.B), false);
            Q0 = PhotoViewer.Q0(vr6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        nc8Var.getCheckBox().setVisibility((ud8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(zc9 zc9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        zd8 zd8Var = (zd8) zc9Var.a;
        int M = gl.M(85.0f);
        if (i != 0) {
            i2 = gl.M(6.0f);
        } else {
            i2 = 0;
        }
        zd8Var.f = M;
        qh2 qh2Var = zd8Var.c;
        ne0 ne0Var = zd8Var.a;
        yd8 yd8Var = zd8Var.e;
        zd8Var.h = i2;
        ((FrameLayout.LayoutParams) zd8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) ne0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) yd8Var.getLayoutParams()).rightMargin = i2;
        ne0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof rr6) {
            rr6 rr6Var = (rr6) obj;
            int i3 = rr6Var.C;
            zd8Var.setTag(rr6Var);
            yd8Var.setVisibility(4);
            String str = rr6Var.c;
            if (str != null) {
                ne0Var.p(str, null, context.getResources().getDrawable(2131232470));
            } else if (rr6Var.I != null) {
                ne0Var.s(rr6Var.J, rr6Var.K, true);
                if (rr6Var.b && !rr6Var.d()) {
                    yd8Var.setVisibility(0);
                    zd8Var.d.setText(gl.h0(rr6Var.E, false, false));
                    ne0Var.p("vthumb://" + i3 + ":" + rr6Var.I, null, context.getResources().getDrawable(2131232470));
                } else {
                    StringBuilder l = nm9.l(i3, "thumb://", ":");
                    l.append(rr6Var.I);
                    ne0Var.p(l.toString(), null, context.getResources().getDrawable(2131232470));
                }
            } else {
                ne0Var.setImageResource(2131232470);
            }
            qh2Var.a.f(-1, true, false);
            qh2Var.setVisibility(0);
        } else if (obj instanceof vr6) {
            vr6 vr6Var = (vr6) obj;
            zd8Var.setTag(vr6Var);
            zd8Var.setImage(vr6Var);
            yd8Var.setVisibility(4);
            qh2Var.a.f(-1, true, false);
            qh2Var.setVisibility(0);
        }
    }

    private final void L(zc9 zc9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                vrb vrbVar = (vrb) view;
                cub.X(vrbVar.getTextView(), etb.G6, null);
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M0 = ue6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    vrbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    cub.X(vrbVar.getTextView(), etb.p7, null);
                    vrbVar.b(ue6.M0(2131751537, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                li5 li5Var = (li5) view;
                if (i == proxyListActivity.h) {
                    li5Var.setText(ue6.M0(2131746322, null));
                    return;
                }
                return;
            case 3:
                bqb bqbVar = (bqb) view;
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M02 = ue6.M0(2131743428, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    bqbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    bqbVar.f(ue6.M0(2131743430, null), wja.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                nqb nqbVar = (nqb) view;
                if (i == proxyListActivity.y) {
                    nqbVar.setText(ue6.M0(2131746320, null));
                    return;
                }
                return;
            case 5:
                a29 a29Var = (a29) view;
                vja vjaVar = (vja) arrayList2.get(i - proxyListActivity.n);
                a29Var.setProxy(vjaVar);
                if (wja.x1 == vjaVar) {
                    z = true;
                } else {
                    z = false;
                }
                a29Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                a29Var.h = contains;
                a29Var.f.a(contains, false);
                a29Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    zra zraVar = (zra) view;
                    ArrayList arrayList3 = new ArrayList(b29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = ue6.a0(null, null, 2131746319, arrayList3.get(i3));
                    }
                    zraVar.setCallback(new af8((byte) 10));
                    zraVar.b(wja.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(zc9 zc9Var, int i) {
        TextView textView;
        epa epaVar = (epa) this.e;
        int i2 = zc9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = epaVar.k1) != null) {
                textView.setText(ue6.a0("SharingLiveLocationTitle", null, 2131745110, ue6.G(og6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((bpa) zc9Var.a).setDialog(epa.y0(i - 1));
    }

    private final void N(zc9 zc9Var, int i) {
        String str;
        ckb ckbVar = (ckb) zc9Var.a;
        dkb dkbVar = (dkb) this.d;
        ArrayList arrayList = dkbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((jv6) arrayList.get(i)).a;
        }
        int direction = dkbVar.getDirection();
        int i2 = ckb.h;
        ckbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = ckbVar.b;
                if (!(drawable instanceof vl) || ((vl) drawable).h() != parseLong) {
                    ckbVar.setImageDrawable(vl.m(dgc.t0, parseLong, null, ckbVar.f.d()));
                }
            } catch (Exception unused) {
                ckbVar.setImageDrawable(null);
            }
        } else {
            ckbVar.setImageDrawable(yw3.f(str));
        }
        if (ckbVar.d != direction) {
            ckbVar.d = direction;
            ckbVar.requestLayout();
        }
    }

    private final void O(zc9 zc9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (zc9Var.f == 0) {
            tg3 tg3Var = (tg3) zc9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            tg3Var.t2 = z;
            tg3Var.setDialog((og3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = zc9Var.b();
                if (b2 != 1 && (!MediaController.v0(eu9.Z((eu9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = zc9Var.b();
                b82 b82Var = (b82) obj;
                if (b3 != b82Var.G0 && b3 != b82Var.S0 && b3 != b82Var.N0 && b3 != b82Var.R0 && b3 != b82Var.O0 && b3 != b82Var.T0 && b3 != b82Var.P0 && b3 != b82Var.Q0 && b3 != b82Var.U0 && b3 != b82Var.V0 && b3 != b82Var.Z0.b && b3 != b82Var.Y0.b && b3 != b82Var.X0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = zc9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.e0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = zc9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.f0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.a0(dataSettingsActivity) && b5 != DataSettingsActivity.Z(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != DataSettingsActivity.e0(dataSettingsActivity) && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.b0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (zo8.G(3)[zc9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = zc9Var.b();
                al6 al6Var = (al6) obj;
                if (b6 != al6Var.c && b6 != al6Var.d && b6 != al6Var.e && b6 != al6Var.f && b6 != al6Var.h && b6 != al6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = zc9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = zc9Var.b();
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
                ud8 ud8Var = (ud8) obj;
                if (ud8Var.K == null) {
                    if (TextUtils.isEmpty(ud8Var.w)) {
                        if (zc9Var.f != 3) {
                            return false;
                        }
                    } else if (zc9Var.b() >= ud8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = zc9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.a0(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.Z(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (zc9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (zc9Var.f == 1) {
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
        boolean N = ProxyListActivity.b0(proxyListActivity).N();
        if (size > 0) {
            ProxyListActivity.c0(proxyListActivity).Z(size, N);
            if (!N) {
                ProxyListActivity.d0(proxyListActivity).g0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (N) {
            ProxyListActivity.e0(proxyListActivity).M();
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
            vja vjaVar = (vja) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(vjaVar)) {
                arrayList.remove(vjaVar);
            } else {
                arrayList.add(vjaVar);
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
                return ((fi4) obj).h.size();
            case 5:
                int size = ((bj4) obj).q1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((jn4) obj).F.size();
            case 7:
                return ((al6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                gc8 gc8Var = (gc8) obj;
                ArrayList arrayList = gc8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / gc8Var.n);
            case 11:
                return ((md8) obj).G;
            case 12:
                ud8 ud8Var = (ud8) obj;
                ArrayList arrayList2 = ud8Var.n;
                ArrayList arrayList3 = ud8Var.f;
                hr6 hr6Var = ud8Var.K;
                if (hr6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(ud8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!ud8Var.s ? 1 : 0);
                }
                return hr6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                rh8 rh8Var = photoViewer.d;
                if (rh8Var == null || rh8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return og6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((dkb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((aoc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((fi4) obj).m0.get(i);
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
                    return ((vja) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((dkb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((jv6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((xnc) ((aoc) obj).h.get(i)).a;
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
                return zo8.F(((bn4) ((jn4) obj).F.get(i)).b);
            case 7:
                al6 al6Var = (al6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == al6Var.c || i == al6Var.d || i == al6Var.e || i == al6Var.f || i == al6Var.h) {
                    return 1;
                }
                if (i == al6Var.n) {
                    return 2;
                }
                if (i != al6Var.r) {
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
                md8 md8Var = (md8) obj;
                if (i == md8Var.E || i == md8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                ud8 ud8Var = (ud8) obj;
                ArrayList arrayList = ud8Var.f;
                if (ud8Var.Z) {
                    return 2;
                }
                if (ud8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == ud8Var.n.size()) {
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
    public final void t(defpackage.zc9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c30.t(zc9, int):void");
    }

    @Override
    public final void v(zc9 zc9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = zc9Var.f;
                View view = zc9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    a29 a29Var = (a29) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != a29Var.h) {
                        a29Var.h = contains;
                        a29Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        a29Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (zc9Var.f == 3 && list.contains(0)) {
                    bqb bqbVar = (bqb) view;
                    if (i == ProxyListActivity.a0(proxyListActivity)) {
                        bqbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        bqbVar.setChecked(wja.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(zc9Var, i);
                    return;
                }
            default:
                super.v(zc9Var, i, list);
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        vrb vrbVar;
        int i2;
        y72 li5Var;
        int i3;
        z72 z72Var;
        zra zraVar;
        View phaVar;
        FrameLayout frameLayout;
        iqb iqbVar;
        View li5Var2;
        atb atbVar;
        atb atbVar2;
        atb atbVar3;
        atb atbVar4;
        atb atbVar5;
        View bqbVar;
        vc8 vc8Var;
        xpb xpbVar;
        View phaVar2;
        FrameLayout frameLayout2;
        View zd6Var;
        byte b = this.c;
        int i4 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    vrbVar = new li5(context);
                } else if (i == 1) {
                    vrbVar = new bqb(context);
                } else if (i == 2) {
                    vrb vrbVar2 = new vrb(context);
                    vrbVar2.setCanDisable(true);
                    vrbVar = vrbVar2;
                } else {
                    vrbVar = new nqb(context);
                }
                vrbVar.setLayoutParams(new lc9(-1, -2));
                return new zc9(vrbVar);
            case 1:
                Context context2 = (Context) obj2;
                b82 b82Var = (b82) obj;
                boolean z = b82Var.J;
                atb atbVar6 = b82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        li5Var = new li5((Context) obj2, etb.L6, 21, 15, false, b82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View phaVar3 = new pha(context2, (nm9) null);
                        new co2(new ColorDrawable(etb.v0(etb.a7, atbVar6)), etb.W0(context2, 2131231235, etb.b7)).x = true;
                        li5Var = phaVar3;
                        break;
                    case 2:
                        i2 = -2;
                        li5Var = new nqb(context2, atbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        li5Var = new xpb(context2, atbVar6);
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
                                            ((b82) c30Var.e).l0(view, (pm8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        w72Var.e();
                        w72Var.setIconsColor(etb.o7);
                        w72Var.c(new x72(this, w72Var, i));
                        li5Var = w72Var;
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
                                        ((b82) c30Var.e).l0(view, (pm8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, b82Var.c);
                        if (!z) {
                            z72Var2.setTextRight(140);
                            z72Var2.b().setOnClickListener(new fc1(this, z72Var2, (byte) 12));
                        }
                        int i5 = etb.o7;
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
                        z72Var2.getCheckBox().b(-1, i5, etb.k7);
                        z72Var2.c(new cz(this, z72Var2, (byte) 2));
                        z72Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = z72Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, z72Var2, (byte) 2));
                        textView.setOnKeyListener(new w6(z72Var2, (byte) 2));
                        z72Var = z72Var2;
                        i2 = i3;
                        li5Var = z72Var;
                        break;
                    case 6:
                        i2 = -2;
                        li5Var = new bqb(context2, atbVar6);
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
                                            ((b82) c30Var.e).l0(view, (pm8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        y72Var.setIconsColor(etb.o7);
                        y72Var.c(new cz(this, y72Var, (byte) 1));
                        li5Var = y72Var;
                        break;
                    case 8:
                        i3 = -2;
                        View u72Var = new u72(context2, (byte) 0);
                        u72Var.setTag(-33024);
                        z72Var = u72Var;
                        i2 = i3;
                        li5Var = z72Var;
                        break;
                    case 9:
                        i3 = -2;
                        View sbVar = new sb((byte) 6, context2, this);
                        sbVar.setTag(-33024);
                        z72Var = sbVar;
                        i2 = i3;
                        li5Var = z72Var;
                        break;
                    case 10:
                        i3 = -2;
                        nm8 nm8Var = new nm8(context2, atbVar6);
                        nm8Var.getCheckBox().setIcon(2131232533);
                        z72Var = nm8Var;
                        i2 = i3;
                        li5Var = z72Var;
                        break;
                }
                return rw6.h(li5Var, li5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    zraVar = new nqb(context3);
                                } else {
                                    zraVar = new at7(context3);
                                }
                            } else {
                                zra zraVar2 = new zra(context3, null);
                                zraVar2.setCallback(new ku2(this, (byte) 14));
                                zraVar = zraVar2;
                            }
                        } else {
                            zraVar = new li5(context3);
                        }
                    } else {
                        zraVar = new pha(context3, (nm9) null);
                    }
                } else {
                    bqb bqbVar2 = new bqb(context3);
                    bqbVar2.d(etb.g6, etb.O6, etb.P6, etb.Q6, etb.R6);
                    bqbVar2.setTypeface(gl.o());
                    bqbVar2.setHeight(56);
                    zraVar = bqbVar2;
                }
                return rw6.h(zraVar, zraVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        phaVar = new xpb(context4);
                                    } else {
                                        phaVar = new at7(context4);
                                    }
                                } else {
                                    phaVar = new nqb(context4);
                                }
                            } else {
                                phaVar = new bqb(context4);
                            }
                        } else {
                            phaVar = new li5(context4, 22);
                        }
                    } else {
                        phaVar = new vrb(context4);
                    }
                } else {
                    phaVar = new pha(context4, (nm9) null);
                }
                return rw6.h(phaVar, phaVar, -1, -2);
            case 4:
                return new zc9(new di4((fi4) obj, (Context) obj2));
            case 5:
                sx0 sx0Var = new sx0(0, null, (Activity) obj2);
                sx0Var.setBackground(null);
                sx0Var.setLayoutParams(new lc9(-1, -2));
                return new zc9(sx0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = zo8.F(zo8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new ad(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(gl.M(16.0f));
                        p3a p3aVar = new p3a(launchActivity);
                        frameLayout3.a = p3aVar;
                        p3aVar.setReportChanges(true);
                        p3aVar.setDelegate(new th4((Object) frameLayout3, (byte) 2));
                        p3aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(p3aVar, vxe.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new li5(launchActivity);
                }
                frameLayout.setLayoutParams(new lc9(-1, -2));
                return new zc9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                iqbVar = new nqb(context5);
                            } else {
                                View vrbVar3 = new vrb(context5);
                                cub.h(etb.d6, null, vrbVar3);
                                iqbVar = vrbVar3;
                            }
                        } else {
                            iqbVar = new pha(context5, (nm9) null);
                        }
                    } else {
                        iqb iqbVar2 = new iqb(context5);
                        iqbVar2.setMultilineDetail(true);
                        cub.h(etb.d6, null, iqbVar2);
                        iqbVar = iqbVar2;
                    }
                } else {
                    View li5Var3 = new li5(context5);
                    cub.h(etb.d6, null, li5Var3);
                    iqbVar = li5Var3;
                }
                return rw6.h(iqbVar, iqbVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    atbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    li5Var2 = new li5(context6, atbVar);
                } else if (i == 1) {
                    atbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    li5Var2 = new bqb(context6, atbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        atbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        li5Var2 = new at7((Context) obj2, 21, 64, true, atbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            atbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            li5Var2 = new nqb(context6, atbVar5);
                        } else {
                            atbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            li5Var2 = new vrb(0, atbVar4, context6);
                        }
                    } else {
                        li5Var2 = new pha(context6, (nm9) null);
                    }
                } else {
                    li5Var2 = new iqb(context6);
                }
                return new zc9(li5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                bqbVar = new nqb(context7);
                            } else {
                                bqbVar = new b38(context7);
                                bqbVar.setTag(-33024);
                            }
                        } else {
                            bqbVar = new li5(context7);
                        }
                    } else {
                        bqbVar = new vrb(context7);
                    }
                } else {
                    bqbVar = new bqb(context7);
                }
                return new zc9(bqbVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new hr6[4];
                frameLayout4.a = new vd8[4];
                for (int i6 = 0; i6 < 4; i6++) {
                    frameLayout4.a[i6] = new vd8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i6]);
                    frameLayout4.a[i6].setVisibility(4);
                    frameLayout4.a[i6].setTag(Integer.valueOf(i6));
                    frameLayout4.a[i6].setOnClickListener(new yu7(frameLayout4, (byte) 14));
                }
                frameLayout4.setDelegate(new s38(this, (byte) 3));
                return new zc9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    atb atbVar7 = ((md8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new f87(frameLayout5, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, vxe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    cub.X(textView3, etb.qg, atbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, vxe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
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
                    frameLayout5.addView(view, vxe.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new s38(this, (byte) 4));
                    vc8Var = frameLayout5;
                } else {
                    vc8 vc8Var2 = new vc8(context9);
                    vc8Var2.setOnClickListener(new yu7(this, (byte) 12));
                    vc8Var = vc8Var2;
                }
                return new zc9(vc8Var);
            case 12:
                ud8 ud8Var = (ud8) obj;
                boolean z2 = ud8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                nq3 nq3Var = new nq3(context10, null);
                                nq3Var.setForceDarkTheme(z2);
                                xpbVar = nq3Var;
                            } else {
                                xpb xpbVar2 = new xpb(23, context10, true);
                                xpbVar2.setLayoutParams(new lc9(-1, -2));
                                xpbVar = xpbVar2;
                                if (z2) {
                                    cub.W(xpbVar2.a, ud8Var.w0, null);
                                    cub.s(xpbVar2.e, etb.ih, null, PorterDuff.Mode.MULTIPLY);
                                    xpbVar = xpbVar2;
                                }
                            }
                        } else {
                            xpbVar = new yja(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new lc9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, vxe.c(-1.0f, -1));
                        xpbVar = frameLayout6;
                    }
                } else {
                    nc8 nc8Var = new nc8(context10, null);
                    nc8Var.setDelegate(new rd8(this));
                    FrameLayout checkFrame = nc8Var.getCheckFrame();
                    if (ud8Var.U == 0) {
                        i4 = 0;
                    }
                    checkFrame.setVisibility(i4);
                    xpbVar = nc8Var;
                }
                return new zc9(xpbVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                ne0 ne0Var = new ne0(context11);
                frameLayout7.a = ne0Var;
                ne0Var.setRoundRadius(gl.M(4.0f));
                frameLayout7.addView(ne0Var, vxe.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, vxe.e(42, 42, 53));
                yd8 yd8Var = new yd8(context11);
                frameLayout7.e = yd8Var;
                yd8Var.setWillNotDraw(false);
                yd8Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
                frameLayout7.addView(yd8Var, vxe.e(-1, 16, 83));
                yd8Var.addView(nf4.k(context11, 2131231469), vxe.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                yd8Var.addView(textView4, vxe.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                qh2 qh2Var2 = new qh2(24, null, context11);
                frameLayout7.c = qh2Var2;
                qh2Var2.setDrawBackgroundAsArc(11);
                qh2Var2.b(etb.W9, etb.X9, etb.V9);
                frameLayout7.addView(qh2Var2, vxe.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                qh2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new yu7(this, (byte) 16));
                return new zc9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        phaVar2 = new a29((ProxyListActivity) obj, context12);
                                        cub.h(etb.d6, null, phaVar2);
                                    } else {
                                        phaVar2 = new zra(context12, null);
                                        cub.h(etb.d6, null, phaVar2);
                                    }
                                } else {
                                    phaVar2 = new nqb(context12);
                                }
                            } else {
                                phaVar2 = new bqb(context12);
                                cub.h(etb.d6, null, phaVar2);
                            }
                        } else {
                            phaVar2 = new li5(context12);
                            cub.h(etb.d6, null, phaVar2);
                        }
                    } else {
                        phaVar2 = new vrb(context12);
                        cub.h(etb.d6, null, phaVar2);
                    }
                } else {
                    phaVar2 = new pha(context12, (nm9) null);
                }
                return rw6.h(phaVar2, phaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                epa epaVar = (epa) obj;
                if (i != 0) {
                    FrameLayout bw8Var = new bw8(context13, (byte) 8);
                    bw8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    epaVar.k1 = textView5;
                    cub.X(textView5, etb.J5, epaVar.H0);
                    epaVar.k1.setTextSize(1, 14.0f);
                    epaVar.k1.setGravity(17);
                    epaVar.k1.setPadding(0, 0, 0, gl.M(8.0f));
                    bw8Var.addView(epaVar.k1, vxe.c(40.0f, -1));
                    frameLayout2 = bw8Var;
                } else {
                    frameLayout2 = new bpa(54, epaVar.H0, context13, false);
                }
                return new zc9(frameLayout2);
            case 16:
                return new zc9(new ckb((dkb) obj, ((dkb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    zd6Var = new tg3(context14, false);
                } else {
                    zd6Var = new zd6(context14);
                }
                zd6Var.setLayoutParams(new lc9(-1, -2));
                return new zc9(zd6Var);
            default:
                return new zc9(new ync((aoc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(zc9 zc9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                b82 b82Var = (b82) obj;
                yl8 yl8Var = b82Var.z1;
                boolean z = b82Var.J;
                int i3 = zc9Var.f;
                View view = zc9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    pm8 pm8Var = (pm8) view;
                    pm8Var.setTag(1);
                    CharSequence charSequence2 = b82Var.c0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743696;
                    } else {
                        i2 = 2131746165;
                    }
                    pm8Var.o(charSequence, ue6.M0(i2, null), true);
                    pm8Var.setTag(null);
                    b82Var.w0(zc9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    pm8 pm8Var2 = (pm8) view;
                    pm8Var2.setTag(1);
                    CharSequence charSequence3 = b82Var.d0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    pm8Var2.o(charSequence, ue6.M0(2131746166, null), false);
                    pm8Var2.setTag(null);
                    pm8Var2.e.a(yl8Var.b(-2), false);
                    b82Var.w0(zc9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = zc9Var.b();
                    pm8 pm8Var3 = (pm8) view;
                    pm8Var3.setTag(1);
                    pm8Var3.a.a(b82Var.n0, false);
                    int i4 = b2 - b82Var.F0;
                    CharSequence charSequence4 = b82Var.W[i4];
                    if (z) {
                        i = 2131743698;
                    } else {
                        i = 2131747491;
                    }
                    pm8Var3.o(charSequence4, ue6.M0(i, null), true);
                    pm8Var3.setTag(null);
                    if (b82Var.w0 == b2) {
                        EditTextBoldCursor textView = pm8Var3.getTextView();
                        textView.requestFocus();
                        b82Var.d.w(textView);
                        b82Var.w0 = -1;
                    }
                    if (!z) {
                        pm8Var3.e.a(yl8Var.b(i4), false);
                    }
                    b82Var.w0(b2, view);
                    return;
                } else if (i3 == 7) {
                    pm8 pm8Var4 = (pm8) view;
                    pm8Var4.setTag(1);
                    CharSequence charSequence5 = b82Var.e0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    pm8Var4.o(charSequence, ue6.M0(2131754467, null), false);
                    pm8Var4.setTag(null);
                    if (!z) {
                        pm8Var4.e.a(yl8Var.b(-3), false);
                    }
                    b82Var.w0(zc9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (zc9Var.f == 3) {
                    bqb bqbVar = (bqb) zc9Var.a;
                    int b3 = zc9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        bqbVar.setChecked(wja.A0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        bqbVar.setChecked(wja.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        bqbVar.setChecked(wja.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        bqbVar.setChecked(wja.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = wja.a;
                        bqbVar.setChecked(mb6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = wja.a;
                        bqbVar.setChecked(mb6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (zc9Var.f == 3) {
                    bqb bqbVar2 = (bqb) zc9Var.a;
                    int b4 = zc9Var.b();
                    if (b4 == ProxyListActivity.a0(proxyListActivity)) {
                        bqbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        bqbVar2.setChecked(wja.W0);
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
    public final void z(zc9 zc9Var) {
        switch (this.c) {
            case 1:
                b82 b82Var = (b82) this.e;
                int i = zc9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((pm8) zc9Var.a).getTextView();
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

    public c30(jn4 jn4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = jn4Var;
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
