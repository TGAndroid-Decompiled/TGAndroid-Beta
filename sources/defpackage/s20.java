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
public final class s20 extends qa9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public s20(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        vf3 vf3Var = new vf3();
        vf3Var.a = xd6.M0(2131743816, null);
        vf3Var.b = xd6.M0(2131743808, null);
        vf3Var.c = (byte) 0;
        vf3Var.d = (byte) 0;
        vf3Var.e = true;
        vf3Var.f = false;
        vf3Var.g = (byte) 0;
        vf3Var.h = currentTimeMillis;
        vf3Var.i = false;
        vf3Var.j = false;
        vf3Var.k = 2;
        arrayList.add(vf3Var);
        vf3 vf3Var2 = new vf3();
        vf3Var2.a = xd6.M0(2131743815, null);
        vf3Var2.b = xd6.M0(2131743807, null);
        vf3Var2.c = (byte) 1;
        vf3Var2.d = (byte) 2;
        vf3Var2.e = false;
        vf3Var2.f = false;
        vf3Var2.g = (byte) 0;
        vf3Var2.h = currentTimeMillis - 3600;
        vf3Var2.i = false;
        vf3Var2.j = false;
        vf3Var2.k = -1;
        arrayList.add(vf3Var2);
        vf3 vf3Var3 = new vf3();
        vf3Var3.a = xd6.M0(2131743814, null);
        vf3Var3.b = xd6.M0(2131743806, null);
        vf3Var3.c = (byte) 2;
        vf3Var3.d = (byte) 3;
        vf3Var3.e = false;
        vf3Var3.f = true;
        vf3Var3.g = (byte) 0;
        vf3Var3.h = currentTimeMillis - 7200;
        vf3Var3.i = false;
        vf3Var3.j = true;
        vf3Var3.k = -1;
        arrayList.add(vf3Var3);
        vf3 vf3Var4 = new vf3();
        vf3Var4.a = xd6.M0(2131743813, null);
        vf3Var4.b = xd6.M0(2131743805, null);
        vf3Var4.c = (byte) 3;
        vf3Var4.d = (byte) 0;
        vf3Var4.e = false;
        vf3Var4.f = false;
        vf3Var4.g = (byte) 2;
        vf3Var4.h = currentTimeMillis - 10800;
        vf3Var4.i = false;
        vf3Var4.j = false;
        vf3Var4.k = -1;
        arrayList.add(vf3Var4);
        vf3 vf3Var5 = new vf3();
        vf3Var5.a = xd6.M0(2131743812, null);
        vf3Var5.b = xd6.M0(2131743804, null);
        vf3Var5.c = (byte) 4;
        vf3Var5.d = (byte) 0;
        vf3Var5.e = false;
        vf3Var5.f = false;
        vf3Var5.g = (byte) 1;
        vf3Var5.h = currentTimeMillis - 14400;
        vf3Var5.i = false;
        vf3Var5.j = false;
        vf3Var5.k = 2;
        arrayList.add(vf3Var5);
        vf3 vf3Var6 = new vf3();
        vf3Var6.a = xd6.M0(2131743811, null);
        vf3Var6.b = xd6.M0(2131743803, null);
        vf3Var6.c = (byte) 5;
        vf3Var6.d = (byte) 0;
        vf3Var6.e = false;
        vf3Var6.f = false;
        vf3Var6.g = (byte) 0;
        vf3Var6.h = currentTimeMillis - 18000;
        vf3Var6.i = false;
        vf3Var6.j = false;
        vf3Var6.k = -1;
        arrayList.add(vf3Var6);
        vf3 vf3Var7 = new vf3();
        vf3Var7.a = xd6.M0(2131743810, null);
        vf3Var7.b = xd6.M0(2131743802, null);
        vf3Var7.c = (byte) 6;
        vf3Var7.d = (byte) 0;
        vf3Var7.e = false;
        vf3Var7.f = false;
        vf3Var7.g = (byte) 0;
        vf3Var7.h = currentTimeMillis - 21600;
        vf3Var7.i = true;
        vf3Var7.j = false;
        vf3Var7.k = -1;
        arrayList.add(vf3Var7);
        vf3 vf3Var8 = new vf3();
        vf3Var8.a = xd6.M0(2131743809, null);
        vf3Var8.b = xd6.M0(2131743801, null);
        vf3Var8.c = (byte) 0;
        vf3Var8.d = (byte) 0;
        vf3Var8.e = false;
        vf3Var8.f = false;
        vf3Var8.g = (byte) 0;
        vf3Var8.h = currentTimeMillis - 25200;
        vf3Var8.i = true;
        vf3Var8.j = false;
        vf3Var8.k = -1;
        arrayList.add(vf3Var8);
    }

    private final void G(defpackage.ub9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.G(ub9, int):void");
    }

    private final void H(ub9 ub9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            x18 x18Var = (x18) view;
                            x18Var.a.f(2131624322, 100, 100, null);
                            x18Var.a.d();
                            return;
                        }
                        return;
                    }
                    oh5 oh5Var = (oh5) view;
                    oh5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        oh5Var.setText(xd6.M0(2131745563, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        oh5Var.setText(xd6.M0(2131742721, null));
                        return;
                    } else {
                        return;
                    }
                }
                fpb fpbVar = (fpb) view;
                if (i == passcodeActivity.H) {
                    fpbVar.setText(xd6.M0(2131747374, null));
                    fpbVar.setBackground(null);
                    fpbVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    fpbVar.setText(xd6.M0(2131753782, null));
                    v86 textView = fpbVar.getTextView();
                    if (xd6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    fpbVar.setText(xd6.M0(2131742720, null));
                    v86 textView2 = fpbVar.getTextView();
                    if (xd6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    fpbVar.setText(xd6.M0(2131745562, null));
                    v86 textView3 = fpbVar.getTextView();
                    if (xd6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            oqb oqbVar = (oqb) view;
            if (i == PasscodeActivity.Z(passcodeActivity)) {
                oqbVar.b(xd6.M0(2131752517, null), true);
                if (qia.r.isEmpty()) {
                    int i4 = xrb.E6;
                    oqbVar.setTag(Integer.valueOf(i4));
                    vsb.X(oqbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = xrb.G6;
                oqbVar.setTag(Integer.valueOf(i5));
                vsb.X(oqbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Y(passcodeActivity)) {
                int i6 = qia.x;
                if (i6 == 0) {
                    a0 = xd6.a0("AutoLockDisabled", null, 2131753784, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = xd6.a0("AutoLockInTime", null, 2131753783, xd6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = xd6.a0("AutoLockInTime", null, 2131753783, xd6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                oqbVar.c(xd6.M0(2131753785, null), a0, false, true);
                int i7 = xrb.G6;
                oqbVar.setTag(Integer.valueOf(i7));
                vsb.X(oqbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.a0(passcodeActivity)) {
                oqbVar.b(xd6.M0(2131751390, null), false);
                int i8 = xrb.q7;
                oqbVar.setTag(Integer.valueOf(i8));
                vsb.X(oqbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        tob tobVar = (tob) view;
        if (i == PasscodeActivity.b0(passcodeActivity)) {
            tobVar.f(xd6.M0(2131743520, null), qia.C, false);
        } else if (i == passcodeActivity.O) {
            tobVar.f(xd6.M0(2131745561, null), qia.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = xd6.M0(2131742809, null);
            if (!c.D(PasscodeActivity.i0(passcodeActivity)).e() || !c.D(PasscodeActivity.j0(passcodeActivity)).U()) {
                z = false;
            }
            tobVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            tobVar.f(xd6.M0(2131742808, null), c.D(PasscodeActivity.k0(passcodeActivity)).V(), false);
        }
    }

    private final void I(ub9 ub9Var, int i) {
        hc8 hc8Var = (hc8) this.e;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                qb8 qb8Var = (qb8) view;
                qb8Var.setTag(Integer.valueOf(i));
                if (i == hc8Var.E) {
                    qb8Var.a(hc8Var.O, xd6.M0(2131743759, null));
                    return;
                } else if (i == hc8Var.F) {
                    qb8Var.a(hc8Var.P, xd6.M0(2131743760, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        tb8 tb8Var = (tb8) view;
        tb8Var.setTag(Integer.valueOf(i));
        if (i == hc8Var.b) {
            tb8Var.a(xd6.M0(2131751083, null), 0, hc8Var.H);
        } else if (i == hc8Var.r) {
            tb8Var.a(xd6.M0(2131749048, null), -100, hc8Var.Q);
        } else if (i == hc8Var.d) {
            tb8Var.a(xd6.M0(2131751726, null), -100, hc8Var.J);
        } else if (i == hc8Var.c) {
            tb8Var.a(xd6.M0(2131750814, null), -100, hc8Var.I);
        } else if (i == hc8Var.f) {
            tb8Var.a(xd6.M0(2131742499, null), -100, hc8Var.K);
        } else if (i == hc8Var.e) {
            tb8Var.a(xd6.M0(2131745667, null), -100, hc8Var.L);
        } else if (i == hc8Var.w) {
            tb8Var.a(xd6.M0(2131743168, null), 0, hc8Var.S);
        } else if (i == hc8Var.s) {
            tb8Var.a(xd6.M0(2131745185, null), -100, hc8Var.R);
        } else if (i == hc8Var.x) {
            tb8Var.a(xd6.M0(2131749287, null), 0, hc8Var.T);
        } else if (i == hc8Var.y) {
            tb8Var.a(xd6.M0(2131745087, null), 0, hc8Var.V);
        } else if (i == hc8Var.h) {
            tb8Var.a(xd6.M0(2131750803, null), 0, hc8Var.M);
        } else if (i == hc8Var.n) {
            tb8Var.a(xd6.M0(2131745013, null), 0, hc8Var.N);
        }
    }

    private final void J(ub9 ub9Var, int i) {
        boolean Q0;
        boolean z;
        qc8 qc8Var = (qc8) this.e;
        kq6 kq6Var = qc8Var.K;
        ArrayList arrayList = qc8Var.n;
        ArrayList arrayList2 = qc8Var.c;
        HashMap hashMap = qc8Var.b;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        pob pobVar = (pob) view;
                        if (i < arrayList.size()) {
                            pobVar.o(2131232335, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            pobVar.o(2131232102, xd6.M0(2131752024, null), false);
                            return;
                        }
                    }
                    return;
                }
                uq6 uq6Var = (uq6) kq6Var.e.get(i);
                sia siaVar = (sia) view;
                siaVar.setPhotoEntry(uq6Var);
                siaVar.b(hashMap.containsKey(Integer.valueOf(uq6Var.C)), false);
                siaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = qc8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ib8 ib8Var = (ib8) view;
        ib8Var.setItemSize(qc8Var.S);
        de0 imageView = ib8Var.getImageView();
        ib8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (kq6Var != null) {
            uq6 uq6Var2 = (uq6) kq6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            ib8Var.d(uq6Var2, z, true, false, false);
            int i5 = uq6Var2.C;
            if (qc8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            ib8Var.b(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(uq6Var2.I);
        } else {
            yq6 yq6Var = (yq6) qc8Var.f.get(i);
            ib8Var.e(yq6Var);
            ib8Var.getVideoInfoContainer().setVisibility(4);
            if (qc8Var.e) {
                i3 = arrayList2.indexOf(yq6Var.B);
            }
            ib8Var.b(i3, hashMap.containsKey(yq6Var.B), false);
            Q0 = PhotoViewer.Q0(yq6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        ib8Var.getCheckBox().setVisibility((qc8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(ub9 ub9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        vc8 vc8Var = (vc8) ub9Var.a;
        int M = hl.M(85.0f);
        if (i != 0) {
            i2 = hl.M(6.0f);
        } else {
            i2 = 0;
        }
        vc8Var.f = M;
        yg2 yg2Var = vc8Var.c;
        de0 de0Var = vc8Var.a;
        uc8 uc8Var = vc8Var.e;
        vc8Var.h = i2;
        ((FrameLayout.LayoutParams) vc8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) de0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) uc8Var.getLayoutParams()).rightMargin = i2;
        de0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof uq6) {
            uq6 uq6Var = (uq6) obj;
            int i3 = uq6Var.C;
            vc8Var.setTag(uq6Var);
            uc8Var.setVisibility(4);
            String str = uq6Var.c;
            if (str != null) {
                de0Var.p(str, null, context.getResources().getDrawable(2131232469));
            } else if (uq6Var.I != null) {
                de0Var.s(uq6Var.J, uq6Var.K, true);
                if (uq6Var.b && !uq6Var.d()) {
                    uc8Var.setVisibility(0);
                    vc8Var.d.setText(hl.h0(uq6Var.E, false, false));
                    de0Var.p("vthumb://" + i3 + ":" + uq6Var.I, null, context.getResources().getDrawable(2131232469));
                } else {
                    StringBuilder l = jl9.l(i3, "thumb://", ":");
                    l.append(uq6Var.I);
                    de0Var.p(l.toString(), null, context.getResources().getDrawable(2131232469));
                }
            } else {
                de0Var.setImageResource(2131232469);
            }
            yg2Var.a.f(-1, true, false);
            yg2Var.setVisibility(0);
        } else if (obj instanceof yq6) {
            yq6 yq6Var = (yq6) obj;
            vc8Var.setTag(yq6Var);
            vc8Var.setImage(yq6Var);
            uc8Var.setVisibility(4);
            yg2Var.a.f(-1, true, false);
            yg2Var.setVisibility(0);
        }
    }

    private final void L(ub9 ub9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                oqb oqbVar = (oqb) view;
                vsb.X(oqbVar.getTextView(), xrb.G6, null);
                if (i == ProxyListActivity.Y(proxyListActivity)) {
                    String M0 = xd6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    oqbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    vsb.X(oqbVar.getTextView(), xrb.p7, null);
                    oqbVar.b(xd6.M0(2131751537, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                oh5 oh5Var = (oh5) view;
                if (i == proxyListActivity.h) {
                    oh5Var.setText(xd6.M0(2131746324, null));
                    return;
                }
                return;
            case 3:
                tob tobVar = (tob) view;
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M02 = xd6.M0(2131743430, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    tobVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    tobVar.f(xd6.M0(2131743432, null), qia.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                fpb fpbVar = (fpb) view;
                if (i == proxyListActivity.y) {
                    fpbVar.setText(xd6.M0(2131746322, null));
                    return;
                }
                return;
            case 5:
                w09 w09Var = (w09) view;
                pia piaVar = (pia) arrayList2.get(i - proxyListActivity.n);
                w09Var.setProxy(piaVar);
                if (qia.x1 == piaVar) {
                    z = true;
                } else {
                    z = false;
                }
                w09Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                w09Var.h = contains;
                w09Var.f.a(contains, false);
                w09Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    uqa uqaVar = (uqa) view;
                    ArrayList arrayList3 = new ArrayList(x09.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = xd6.a0(null, null, 2131746321, arrayList3.get(i3));
                    }
                    uqaVar.setCallback(new vd8((byte) 10));
                    uqaVar.b(qia.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(ub9 ub9Var, int i) {
        TextView textView;
        wna wnaVar = (wna) this.e;
        int i2 = ub9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = wnaVar.o1) != null) {
                textView.setText(xd6.a0("SharingLiveLocationTitle", null, 2131745112, xd6.G(rf6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((tna) ub9Var.a).setDialog(wna.E0(i - 1));
    }

    private final void N(ub9 ub9Var, int i) {
        String str;
        wib wibVar = (wib) ub9Var.a;
        xib xibVar = (xib) this.d;
        ArrayList arrayList = xibVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((mu6) arrayList.get(i)).a;
        }
        int direction = xibVar.getDirection();
        int i2 = wib.h;
        wibVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = wibVar.b;
                if (!(drawable instanceof wl) || ((wl) drawable).h() != parseLong) {
                    wibVar.setImageDrawable(wl.m(wec.t0, parseLong, null, wibVar.f.d()));
                }
            } catch (Exception unused) {
                wibVar.setImageDrawable(null);
            }
        } else {
            wibVar.setImageDrawable(bw3.f(str));
        }
        if (wibVar.d != direction) {
            wibVar.d = direction;
            wibVar.requestLayout();
        }
    }

    private final void O(ub9 ub9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ub9Var.f == 0) {
            ag3 ag3Var = (ag3) ub9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            ag3Var.t2 = z;
            ag3Var.setDialog((vf3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = ub9Var.b();
                if (b2 != 1 && (!MediaController.v0(bt9.Y((bt9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = ub9Var.b();
                h72 h72Var = (h72) obj;
                if (b3 != h72Var.v0 && b3 != h72Var.H0 && b3 != h72Var.C0 && b3 != h72Var.G0 && b3 != h72Var.D0 && b3 != h72Var.I0 && b3 != h72Var.E0 && b3 != h72Var.F0 && b3 != h72Var.J0 && b3 != h72Var.K0 && b3 != h72Var.O0.b && b3 != h72Var.N0.b && b3 != h72Var.M0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = ub9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.d0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.Z(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = ub9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.e0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.Z(dataSettingsActivity) && b5 != DataSettingsActivity.Y(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != DataSettingsActivity.b0(dataSettingsActivity) && b5 != DataSettingsActivity.a0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (tn8.G(3)[ub9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = ub9Var.b();
                dk6 dk6Var = (dk6) obj;
                if (b6 != dk6Var.c && b6 != dk6Var.d && b6 != dk6Var.e && b6 != dk6Var.f && b6 != dk6Var.h && b6 != dk6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = ub9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = ub9Var.b();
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
                qc8 qc8Var = (qc8) obj;
                if (qc8Var.K == null) {
                    if (TextUtils.isEmpty(qc8Var.w)) {
                        if (ub9Var.f != 3) {
                            return false;
                        }
                    } else if (ub9Var.b() >= qc8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = ub9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.Z(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.Y(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (ub9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (ub9Var.f == 1) {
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
        boolean y = ProxyListActivity.a0(proxyListActivity).y();
        if (size > 0) {
            ProxyListActivity.b0(proxyListActivity).H(size, y);
            if (!y) {
                ProxyListActivity.c0(proxyListActivity).L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (y) {
            ProxyListActivity.d0(proxyListActivity).x();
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
            pia piaVar = (pia) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(piaVar)) {
                arrayList.remove(piaVar);
            } else {
                arrayList.add(piaVar);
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
                return ((h72) obj).R0;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((ih4) obj).h.size();
            case 5:
                int size = ((ei4) obj).u1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((mm4) obj).F.size();
            case 7:
                return ((dk6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                bb8 bb8Var = (bb8) obj;
                ArrayList arrayList = bb8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / bb8Var.n);
            case 11:
                return ((hc8) obj).G;
            case 12:
                qc8 qc8Var = (qc8) obj;
                ArrayList arrayList2 = qc8Var.n;
                ArrayList arrayList3 = qc8Var.f;
                kq6 kq6Var = qc8Var.K;
                if (kq6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(qc8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!qc8Var.s ? 1 : 0);
                }
                return kq6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                mg8 mg8Var = photoViewer.d;
                if (mg8Var == null || mg8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return rf6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((xib) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((tmc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((ih4) obj).m0.get(i);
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
                    return ((pia) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((xib) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((mu6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((qmc) ((tmc) obj).h.get(i)).a;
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
                h72 h72Var = (h72) obj;
                if (i != h72Var.C0 && i != h72Var.G0 && i != h72Var.H0 && i != h72Var.D0 && i != h72Var.E0 && i != h72Var.F0 && i != h72Var.I0 && i != h72Var.N0.b && i != h72Var.O0.b) {
                    if (i == h72Var.m0 || i == h72Var.t0 || i == h72Var.x0 || i == h72Var.p0) {
                        return 0;
                    }
                    if (i == h72Var.s0) {
                        return 1;
                    }
                    if (i == h72Var.w0 || i == h72Var.y0 || i == h72Var.r0 || i == h72Var.L0) {
                        return 2;
                    }
                    if (i == h72Var.v0 || i == h72Var.J0 || i == h72Var.M0) {
                        return 3;
                    }
                    if (i == h72Var.n0) {
                        return 4;
                    }
                    if (i == h72Var.o0) {
                        return 11;
                    }
                    if (i == h72Var.q0) {
                        return 7;
                    }
                    if (i == h72Var.z0 || i == h72Var.A0 || i == h72Var.K0) {
                        return 6;
                    }
                    if (i == h72Var.B0) {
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
                return tn8.F(((em4) ((mm4) obj).F.get(i)).b);
            case 7:
                dk6 dk6Var = (dk6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == dk6Var.c || i == dk6Var.d || i == dk6Var.e || i == dk6Var.f || i == dk6Var.h) {
                    return 1;
                }
                if (i == dk6Var.n) {
                    return 2;
                }
                if (i != dk6Var.r) {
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
                hc8 hc8Var = (hc8) obj;
                if (i == hc8Var.E || i == hc8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                qc8 qc8Var = (qc8) obj;
                ArrayList arrayList = qc8Var.f;
                if (qc8Var.Z) {
                    return 2;
                }
                if (qc8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == qc8Var.n.size()) {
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
    public final void t(defpackage.ub9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.t(ub9, int):void");
    }

    @Override
    public final void w(ub9 ub9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = ub9Var.f;
                View view = ub9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    w09 w09Var = (w09) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != w09Var.h) {
                        w09Var.h = contains;
                        w09Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        w09Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (ub9Var.f == 3 && list.contains(0)) {
                    tob tobVar = (tob) view;
                    if (i == ProxyListActivity.Z(proxyListActivity)) {
                        tobVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        tobVar.setChecked(qia.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(ub9Var, i);
                    return;
                }
            default:
                super.w(ub9Var, i, list);
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        oqb oqbVar;
        int i2;
        View oh5Var;
        int i3;
        f72 f72Var;
        uqa uqaVar;
        View kgaVar;
        FrameLayout frameLayout;
        apb apbVar;
        View oh5Var2;
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        trb trbVar4;
        trb trbVar5;
        View tobVar;
        qb8 qb8Var;
        pob pobVar;
        View kgaVar2;
        FrameLayout frameLayout2;
        View cd6Var;
        byte b = this.c;
        int i4 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    oqbVar = new oh5(context);
                } else if (i == 1) {
                    oqbVar = new tob(context);
                } else if (i == 2) {
                    oqb oqbVar2 = new oqb(context);
                    oqbVar2.setCanDisable(true);
                    oqbVar = oqbVar2;
                } else {
                    oqbVar = new fpb(context);
                }
                oqbVar.setLayoutParams(new gb9(-1, -2));
                return new ub9(oqbVar);
            case 1:
                Context context2 = (Context) obj2;
                h72 h72Var = (h72) obj;
                boolean z = h72Var.n;
                trb trbVar6 = h72Var.a;
                switch (i) {
                    case 0:
                        i2 = -1;
                        oh5Var = new oh5((Context) obj2, xrb.L6, 21, 15, false, h72Var.a);
                        break;
                    case 1:
                        i2 = -1;
                        View kgaVar3 = new kga(context2, (jl9) null);
                        new jn2(new ColorDrawable(xrb.v0(xrb.a7, trbVar6)), xrb.W0(context2, 2131231235, xrb.b7)).x = true;
                        oh5Var = kgaVar3;
                        break;
                    case 2:
                        i3 = -1;
                        f72Var = new fpb(context2, trbVar6);
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                    case 3:
                        i3 = -1;
                        f72Var = new pob(context2, trbVar6);
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                    case 4:
                    case 11:
                        i3 = -1;
                        c72 c72Var = new c72(this, (Context) obj2, h72Var.J ? 1 : 0, h72Var.a, i);
                        if (i == 11 && !z) {
                            c72Var.setTextRight(98);
                            c72Var.b().setOnClickListener(new View.OnClickListener(this) {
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
                                            ((h72) s20Var.e).e0(-2);
                                            return;
                                        case 1:
                                            ((h72) s20Var.e).e0(-3);
                                            return;
                                        default:
                                            ((h72) s20Var.e).W(view, (kl8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        c72Var.e();
                        c72Var.setIconsColor(xrb.o7);
                        c72Var.c(new d72(this, c72Var, i));
                        f72Var = c72Var;
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                    case 5:
                    default:
                        i3 = -1;
                        f72 f72Var2 = new f72(this, (Context) obj2, h72Var.J ? 1 : 0, new View.OnClickListener(this) {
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
                                        ((h72) s20Var.e).e0(-2);
                                        return;
                                    case 1:
                                        ((h72) s20Var.e).e0(-3);
                                        return;
                                    default:
                                        ((h72) s20Var.e).W(view, (kl8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, h72Var.a);
                        if (!z) {
                            f72Var2.setTextRight(140);
                            f72Var2.b().setOnClickListener(new ub1(this, f72Var2, (byte) 12));
                        }
                        int i5 = xrb.o7;
                        f72Var2.setIconsColor(i5);
                        yg2 yg2Var = f72Var2.r;
                        if (yg2Var != null) {
                            yg2Var.getCheckBoxBase().i(hl.M(6.0f));
                            CheckBoxBase checkBoxBase = yg2Var.getCheckBoxBase();
                            float f = f72Var2.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        f72Var2.getCheckBox().b(-1, i5, xrb.k7);
                        f72Var2.c(new qy(this, f72Var2, (byte) 2));
                        f72Var2.setShowNextButton(true);
                        EditTextBoldCursor textView = f72Var2.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new hf(this, f72Var2, (byte) 2));
                        textView.setOnKeyListener(new w6(f72Var2, (byte) 2));
                        f72Var = f72Var2;
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                    case 6:
                        i3 = -1;
                        f72Var = new tob(context2, trbVar6);
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                    case 7:
                        i3 = -1;
                        e72 e72Var = new e72(this, context2, h72Var.J ? 1 : 0);
                        e72Var.e();
                        if (!z) {
                            e72Var.setTextRight(98);
                            e72Var.b().setOnClickListener(new View.OnClickListener(this) {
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
                                            ((h72) s20Var.e).e0(-2);
                                            return;
                                        case 1:
                                            ((h72) s20Var.e).e0(-3);
                                            return;
                                        default:
                                            ((h72) s20Var.e).W(view, (kl8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        e72Var.setIconsColor(xrb.o7);
                        e72Var.c(new qy(this, e72Var, (byte) 1));
                        f72Var = e72Var;
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                    case 8:
                        i3 = -1;
                        View a72Var = new a72(context2, (byte) 0);
                        a72Var.setTag(-33024);
                        f72Var = a72Var;
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                    case 9:
                        i3 = -1;
                        View tbVar = new tb((byte) 6, context2, this);
                        tbVar.setTag(-33024);
                        f72Var = tbVar;
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                    case 10:
                        i3 = -1;
                        il8 il8Var = new il8(context2, trbVar6);
                        il8Var.getCheckBox().setIcon(2131232532);
                        f72Var = il8Var;
                        i2 = i3;
                        oh5Var = f72Var;
                        break;
                }
                return uv6.h(oh5Var, oh5Var, i2, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    uqaVar = new fpb(context3);
                                } else {
                                    uqaVar = new wr7(context3);
                                }
                            } else {
                                uqa uqaVar2 = new uqa(context3, null);
                                uqaVar2.setCallback(new hu2(this, (byte) 13));
                                uqaVar = uqaVar2;
                            }
                        } else {
                            uqaVar = new oh5(context3);
                        }
                    } else {
                        uqaVar = new kga(context3, (jl9) null);
                    }
                } else {
                    tob tobVar2 = new tob(context3);
                    tobVar2.d(xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
                    tobVar2.setTypeface(hl.o());
                    tobVar2.setHeight(56);
                    uqaVar = tobVar2;
                }
                return uv6.h(uqaVar, uqaVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        kgaVar = new pob(context4);
                                    } else {
                                        kgaVar = new wr7(context4);
                                    }
                                } else {
                                    kgaVar = new fpb(context4);
                                }
                            } else {
                                kgaVar = new tob(context4);
                            }
                        } else {
                            kgaVar = new oh5(context4, 22);
                        }
                    } else {
                        kgaVar = new oqb(context4);
                    }
                } else {
                    kgaVar = new kga(context4, (jl9) null);
                }
                return uv6.h(kgaVar, kgaVar, -1, -2);
            case 4:
                return new ub9(new gh4((ih4) obj, (Context) obj2));
            case 5:
                hx0 hx0Var = new hx0(0, null, (Activity) obj2);
                hx0Var.setBackground(null);
                hx0Var.setLayoutParams(new gb9(-1, -2));
                return new ub9(hx0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = tn8.F(tn8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new bd(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(hl.M(16.0f));
                        m2a m2aVar = new m2a(launchActivity);
                        frameLayout3.a = m2aVar;
                        m2aVar.setReportChanges(true);
                        m2aVar.setDelegate(new yj3((Object) frameLayout3, (byte) 4));
                        m2aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(m2aVar, rwe.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new oh5(launchActivity);
                }
                frameLayout.setLayoutParams(new gb9(-1, -2));
                return new ub9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                apbVar = new fpb(context5);
                            } else {
                                View oqbVar3 = new oqb(context5);
                                vsb.h(xrb.d6, null, oqbVar3);
                                apbVar = oqbVar3;
                            }
                        } else {
                            apbVar = new kga(context5, (jl9) null);
                        }
                    } else {
                        apb apbVar2 = new apb(context5);
                        apbVar2.setMultilineDetail(true);
                        vsb.h(xrb.d6, null, apbVar2);
                        apbVar = apbVar2;
                    }
                } else {
                    View oh5Var3 = new oh5(context5);
                    vsb.h(xrb.d6, null, oh5Var3);
                    apbVar = oh5Var3;
                }
                return uv6.h(apbVar, apbVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    trbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    oh5Var2 = new oh5(context6, trbVar);
                } else if (i == 1) {
                    trbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    oh5Var2 = new tob(context6, trbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        trbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        oh5Var2 = new wr7((Context) obj2, 21, 64, true, trbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            trbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            oh5Var2 = new fpb(context6, trbVar5);
                        } else {
                            trbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            oh5Var2 = new oqb(0, trbVar4, context6);
                        }
                    } else {
                        oh5Var2 = new kga(context6, (jl9) null);
                    }
                } else {
                    oh5Var2 = new apb(context6);
                }
                return new ub9(oh5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                tobVar = new fpb(context7);
                            } else {
                                tobVar = new x18(context7);
                                tobVar.setTag(-33024);
                            }
                        } else {
                            tobVar = new oh5(context7);
                        }
                    } else {
                        tobVar = new oqb(context7);
                    }
                } else {
                    tobVar = new tob(context7);
                }
                return new ub9(tobVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new kq6[4];
                frameLayout4.a = new rc8[4];
                for (int i6 = 0; i6 < 4; i6++) {
                    frameLayout4.a[i6] = new rc8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i6]);
                    frameLayout4.a[i6].setVisibility(4);
                    frameLayout4.a[i6].setTag(Integer.valueOf(i6));
                    frameLayout4.a[i6].setOnClickListener(new tt7(frameLayout4, (byte) 14));
                }
                frameLayout4.setDelegate(new o28(this, (byte) 3));
                return new ub9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    trb trbVar7 = ((hc8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new wk7(frameLayout5, (byte) 7);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, rwe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    vsb.X(textView3, xrb.qg, trbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, rwe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context9);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = hl.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, rwe.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new o28(this, (byte) 4));
                    qb8Var = frameLayout5;
                } else {
                    qb8 qb8Var2 = new qb8(context9);
                    qb8Var2.setOnClickListener(new tt7(this, (byte) 12));
                    qb8Var = qb8Var2;
                }
                return new ub9(qb8Var);
            case 12:
                qc8 qc8Var = (qc8) obj;
                boolean z2 = qc8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                up3 up3Var = new up3(context10, null);
                                up3Var.setForceDarkTheme(z2);
                                pobVar = up3Var;
                            } else {
                                pob pobVar2 = new pob(23, context10, true);
                                pobVar2.setLayoutParams(new gb9(-1, -2));
                                pobVar = pobVar2;
                                if (z2) {
                                    vsb.W(pobVar2.a, qc8Var.w0, null);
                                    vsb.s(pobVar2.e, xrb.ih, null, PorterDuff.Mode.MULTIPLY);
                                    pobVar = pobVar2;
                                }
                            }
                        } else {
                            pobVar = new sia(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new gb9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, rwe.c(-1.0f, -1));
                        pobVar = frameLayout6;
                    }
                } else {
                    ib8 ib8Var = new ib8(context10, null);
                    ib8Var.setDelegate(new nc8(this));
                    FrameLayout checkFrame = ib8Var.getCheckFrame();
                    if (qc8Var.U == 0) {
                        i4 = 0;
                    }
                    checkFrame.setVisibility(i4);
                    pobVar = ib8Var;
                }
                return new ub9(pobVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                de0 de0Var = new de0(context11);
                frameLayout7.a = de0Var;
                de0Var.setRoundRadius(hl.M(4.0f));
                frameLayout7.addView(de0Var, rwe.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, rwe.e(42, 42, 53));
                uc8 uc8Var = new uc8(context11);
                frameLayout7.e = uc8Var;
                uc8Var.setWillNotDraw(false);
                uc8Var.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
                frameLayout7.addView(uc8Var, rwe.e(-1, 16, 83));
                uc8Var.addView(se4.k(context11, 2131231469), rwe.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                uc8Var.addView(textView4, rwe.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yg2 yg2Var2 = new yg2(24, null, context11);
                frameLayout7.c = yg2Var2;
                yg2Var2.setDrawBackgroundAsArc(11);
                yg2Var2.b(xrb.W9, xrb.X9, xrb.V9);
                frameLayout7.addView(yg2Var2, rwe.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yg2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new tt7(this, (byte) 16));
                return new ub9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        kgaVar2 = new w09((ProxyListActivity) obj, context12);
                                        vsb.h(xrb.d6, null, kgaVar2);
                                    } else {
                                        kgaVar2 = new uqa(context12, null);
                                        vsb.h(xrb.d6, null, kgaVar2);
                                    }
                                } else {
                                    kgaVar2 = new fpb(context12);
                                }
                            } else {
                                kgaVar2 = new tob(context12);
                                vsb.h(xrb.d6, null, kgaVar2);
                            }
                        } else {
                            kgaVar2 = new oh5(context12);
                            vsb.h(xrb.d6, null, kgaVar2);
                        }
                    } else {
                        kgaVar2 = new oqb(context12);
                        vsb.h(xrb.d6, null, kgaVar2);
                    }
                } else {
                    kgaVar2 = new kga(context12, (jl9) null);
                }
                return uv6.h(kgaVar2, kgaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                wna wnaVar = (wna) obj;
                if (i != 0) {
                    FrameLayout xu8Var = new xu8(context13, (byte) 8);
                    xu8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    wnaVar.o1 = textView5;
                    vsb.X(textView5, xrb.J5, wnaVar.J0);
                    wnaVar.o1.setTextSize(1, 14.0f);
                    wnaVar.o1.setGravity(17);
                    wnaVar.o1.setPadding(0, 0, 0, hl.M(8.0f));
                    xu8Var.addView(wnaVar.o1, rwe.c(40.0f, -1));
                    frameLayout2 = xu8Var;
                } else {
                    frameLayout2 = new tna(54, wnaVar.J0, context13, false);
                }
                return new ub9(frameLayout2);
            case 16:
                return new ub9(new wib((xib) obj, ((xib) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    cd6Var = new ag3(context14, false);
                } else {
                    cd6Var = new cd6(context14);
                }
                cd6Var.setLayoutParams(new gb9(-1, -2));
                return new ub9(cd6Var);
            default:
                return new ub9(new rmc((tmc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(ub9 ub9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                h72 h72Var = (h72) obj;
                tk8 tk8Var = h72Var.n1;
                boolean z = h72Var.n;
                int i3 = ub9Var.f;
                View view = ub9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    kl8 kl8Var = (kl8) view;
                    kl8Var.setTag(1);
                    CharSequence charSequence2 = h72Var.O;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743698;
                    } else {
                        i2 = 2131746167;
                    }
                    kl8Var.o(charSequence, xd6.M0(i2, null), true);
                    kl8Var.setTag(null);
                    h72Var.i0(ub9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    kl8 kl8Var2 = (kl8) view;
                    kl8Var2.setTag(1);
                    CharSequence charSequence3 = h72Var.P;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    kl8Var2.o(charSequence, xd6.M0(2131746168, null), false);
                    kl8Var2.setTag(null);
                    kl8Var2.e.a(tk8Var.b(-2), false);
                    h72Var.i0(ub9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = ub9Var.b();
                    kl8 kl8Var3 = (kl8) view;
                    kl8Var3.setTag(1);
                    kl8Var3.a.a(h72Var.c0, false);
                    int i4 = b2 - h72Var.u0;
                    CharSequence charSequence4 = h72Var.L[i4];
                    if (z) {
                        i = 2131743700;
                    } else {
                        i = 2131747493;
                    }
                    kl8Var3.o(charSequence4, xd6.M0(i, null), true);
                    kl8Var3.setTag(null);
                    if (h72Var.l0 == b2) {
                        EditTextBoldCursor textView = kl8Var3.getTextView();
                        textView.requestFocus();
                        hl.F3(textView);
                        h72Var.l0 = -1;
                    }
                    if (!z) {
                        kl8Var3.e.a(tk8Var.b(i4), false);
                    }
                    h72Var.i0(b2, view);
                    return;
                } else if (i3 == 7) {
                    kl8 kl8Var4 = (kl8) view;
                    kl8Var4.setTag(1);
                    CharSequence charSequence5 = h72Var.Q;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    kl8Var4.o(charSequence, xd6.M0(2131754467, null), false);
                    kl8Var4.setTag(null);
                    if (!z) {
                        kl8Var4.e.a(tk8Var.b(-3), false);
                    }
                    h72Var.i0(ub9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (ub9Var.f == 3) {
                    tob tobVar = (tob) ub9Var.a;
                    int b3 = ub9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        tobVar.setChecked(qia.A0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        tobVar.setChecked(qia.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        tobVar.setChecked(qia.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        tobVar.setChecked(qia.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = qia.a;
                        tobVar.setChecked(oa6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = qia.a;
                        tobVar.setChecked(oa6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ub9Var.f == 3) {
                    tob tobVar2 = (tob) ub9Var.a;
                    int b4 = ub9Var.b();
                    if (b4 == ProxyListActivity.Z(proxyListActivity)) {
                        tobVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        tobVar2.setChecked(qia.W0);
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
    public final void z(ub9 ub9Var) {
        switch (this.c) {
            case 1:
                h72 h72Var = (h72) this.e;
                int i = ub9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((kl8) ub9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (h72Var.J) {
                            z62 z62Var = h72Var.y;
                            if (z62Var != null) {
                                z62Var.f();
                            }
                            h72Var.Z(true);
                        }
                        h72Var.h1 = null;
                        textView.clearFocus();
                        hl.u1(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public s20(mm4 mm4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = mm4Var;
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
