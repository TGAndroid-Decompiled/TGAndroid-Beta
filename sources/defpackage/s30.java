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
public final class s30 extends t99 {
    public final byte c;
    public final Object d;
    public final Object e;

    public s30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        sg3 sg3Var = new sg3();
        sg3Var.a = nd6.M0(2131743792, null);
        sg3Var.b = nd6.M0(2131743784, null);
        sg3Var.c = (byte) 0;
        sg3Var.d = (byte) 0;
        sg3Var.e = true;
        sg3Var.f = false;
        sg3Var.g = (byte) 0;
        sg3Var.h = currentTimeMillis;
        sg3Var.i = false;
        sg3Var.j = false;
        sg3Var.k = 2;
        arrayList.add(sg3Var);
        sg3 sg3Var2 = new sg3();
        sg3Var2.a = nd6.M0(2131743791, null);
        sg3Var2.b = nd6.M0(2131743783, null);
        sg3Var2.c = (byte) 1;
        sg3Var2.d = (byte) 2;
        sg3Var2.e = false;
        sg3Var2.f = false;
        sg3Var2.g = (byte) 0;
        sg3Var2.h = currentTimeMillis - 3600;
        sg3Var2.i = false;
        sg3Var2.j = false;
        sg3Var2.k = -1;
        arrayList.add(sg3Var2);
        sg3 sg3Var3 = new sg3();
        sg3Var3.a = nd6.M0(2131743790, null);
        sg3Var3.b = nd6.M0(2131743782, null);
        sg3Var3.c = (byte) 2;
        sg3Var3.d = (byte) 3;
        sg3Var3.e = false;
        sg3Var3.f = true;
        sg3Var3.g = (byte) 0;
        sg3Var3.h = currentTimeMillis - 7200;
        sg3Var3.i = false;
        sg3Var3.j = true;
        sg3Var3.k = -1;
        arrayList.add(sg3Var3);
        sg3 sg3Var4 = new sg3();
        sg3Var4.a = nd6.M0(2131743789, null);
        sg3Var4.b = nd6.M0(2131743781, null);
        sg3Var4.c = (byte) 3;
        sg3Var4.d = (byte) 0;
        sg3Var4.e = false;
        sg3Var4.f = false;
        sg3Var4.g = (byte) 2;
        sg3Var4.h = currentTimeMillis - 10800;
        sg3Var4.i = false;
        sg3Var4.j = false;
        sg3Var4.k = -1;
        arrayList.add(sg3Var4);
        sg3 sg3Var5 = new sg3();
        sg3Var5.a = nd6.M0(2131743788, null);
        sg3Var5.b = nd6.M0(2131743780, null);
        sg3Var5.c = (byte) 4;
        sg3Var5.d = (byte) 0;
        sg3Var5.e = false;
        sg3Var5.f = false;
        sg3Var5.g = (byte) 1;
        sg3Var5.h = currentTimeMillis - 14400;
        sg3Var5.i = false;
        sg3Var5.j = false;
        sg3Var5.k = 2;
        arrayList.add(sg3Var5);
        sg3 sg3Var6 = new sg3();
        sg3Var6.a = nd6.M0(2131743787, null);
        sg3Var6.b = nd6.M0(2131743779, null);
        sg3Var6.c = (byte) 5;
        sg3Var6.d = (byte) 0;
        sg3Var6.e = false;
        sg3Var6.f = false;
        sg3Var6.g = (byte) 0;
        sg3Var6.h = currentTimeMillis - 18000;
        sg3Var6.i = false;
        sg3Var6.j = false;
        sg3Var6.k = -1;
        arrayList.add(sg3Var6);
        sg3 sg3Var7 = new sg3();
        sg3Var7.a = nd6.M0(2131743786, null);
        sg3Var7.b = nd6.M0(2131743778, null);
        sg3Var7.c = (byte) 6;
        sg3Var7.d = (byte) 0;
        sg3Var7.e = false;
        sg3Var7.f = false;
        sg3Var7.g = (byte) 0;
        sg3Var7.h = currentTimeMillis - 21600;
        sg3Var7.i = true;
        sg3Var7.j = false;
        sg3Var7.k = -1;
        arrayList.add(sg3Var7);
        sg3 sg3Var8 = new sg3();
        sg3Var8.a = nd6.M0(2131743785, null);
        sg3Var8.b = nd6.M0(2131743777, null);
        sg3Var8.c = (byte) 0;
        sg3Var8.d = (byte) 0;
        sg3Var8.e = false;
        sg3Var8.f = false;
        sg3Var8.g = (byte) 0;
        sg3Var8.h = currentTimeMillis - 25200;
        sg3Var8.i = true;
        sg3Var8.j = false;
        sg3Var8.k = -1;
        arrayList.add(sg3Var8);
    }

    private final void G(defpackage.xa9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s30.G(xa9, int):void");
    }

    private final void H(xa9 xa9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            b18 b18Var = (b18) view;
                            b18Var.a.f(2131624320, 100, 100, null);
                            b18Var.a.d();
                            return;
                        }
                        return;
                    }
                    fh5 fh5Var = (fh5) view;
                    fh5Var.setHeight(46);
                    if (i == passcodeActivity.N) {
                        fh5Var.setText(nd6.M0(2131745539, null));
                        return;
                    } else if (i == passcodeActivity.J) {
                        fh5Var.setText(nd6.M0(2131742697, null));
                        return;
                    } else {
                        return;
                    }
                }
                job jobVar = (job) view;
                if (i == passcodeActivity.H) {
                    jobVar.setText(nd6.M0(2131747350, null));
                    jobVar.setBackground(null);
                    jobVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.I) {
                    jobVar.setText(nd6.M0(2131753758, null));
                    n86 textView = jobVar.getTextView();
                    if (nd6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.M) {
                    jobVar.setText(nd6.M0(2131742696, null));
                    n86 textView2 = jobVar.getTextView();
                    if (nd6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    jobVar.setText(nd6.M0(2131745538, null));
                    n86 textView3 = jobVar.getTextView();
                    if (nd6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            rpb rpbVar = (rpb) view;
            if (i == PasscodeActivity.a0(passcodeActivity)) {
                rpbVar.b(nd6.M0(2131752493, null), true);
                if (rha.r.isEmpty()) {
                    int i4 = brb.E6;
                    rpbVar.setTag(Integer.valueOf(i4));
                    asb.X(rpbVar.getTextView(), i4, null);
                    return;
                }
                int i5 = brb.G6;
                rpbVar.setTag(Integer.valueOf(i5));
                asb.X(rpbVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.Z(passcodeActivity)) {
                int i6 = rha.x;
                if (i6 == 0) {
                    a0 = nd6.a0("AutoLockDisabled", null, 2131753760, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = nd6.a0("AutoLockInTime", null, 2131753759, nd6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = nd6.a0("AutoLockInTime", null, 2131753759, nd6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                rpbVar.c(nd6.M0(2131753761, null), a0, false, true);
                int i7 = brb.G6;
                rpbVar.setTag(Integer.valueOf(i7));
                asb.X(rpbVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.b0(passcodeActivity)) {
                rpbVar.b(nd6.M0(2131751366, null), false);
                int i8 = brb.q7;
                rpbVar.setTag(Integer.valueOf(i8));
                asb.X(rpbVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        xnb xnbVar = (xnb) view;
        if (i == PasscodeActivity.c0(passcodeActivity)) {
            xnbVar.f(nd6.M0(2131743496, null), rha.C, false);
        } else if (i == passcodeActivity.O) {
            xnbVar.f(nd6.M0(2131745537, null), rha.z, false);
        } else if (i == passcodeActivity.L) {
            String M0 = nd6.M0(2131742785, null);
            if (!c.C(PasscodeActivity.j0(passcodeActivity)).e() || !c.C(PasscodeActivity.k0(passcodeActivity)).R()) {
                z = false;
            }
            xnbVar.f(M0, z, false);
        } else if (i == passcodeActivity.K) {
            xnbVar.f(nd6.M0(2131742784, null), c.C(PasscodeActivity.l0(passcodeActivity)).S(), false);
        }
    }

    private final void I(xa9 xa9Var, int i) {
        kb8 kb8Var = (kb8) this.e;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ua8 ua8Var = (ua8) view;
                ua8Var.setTag(Integer.valueOf(i));
                if (i == kb8Var.E) {
                    ua8Var.a(kb8Var.O, nd6.M0(2131743735, null));
                    return;
                } else if (i == kb8Var.F) {
                    ua8Var.a(kb8Var.P, nd6.M0(2131743736, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        wa8 wa8Var = (wa8) view;
        wa8Var.setTag(Integer.valueOf(i));
        if (i == kb8Var.b) {
            wa8Var.a(nd6.M0(2131751059, null), 0, kb8Var.H);
        } else if (i == kb8Var.r) {
            wa8Var.a(nd6.M0(2131749024, null), -100, kb8Var.Q);
        } else if (i == kb8Var.d) {
            wa8Var.a(nd6.M0(2131751702, null), -100, kb8Var.J);
        } else if (i == kb8Var.c) {
            wa8Var.a(nd6.M0(2131750790, null), -100, kb8Var.I);
        } else if (i == kb8Var.f) {
            wa8Var.a(nd6.M0(2131742548, null), -100, kb8Var.K);
        } else if (i == kb8Var.e) {
            wa8Var.a(nd6.M0(2131745643, null), -100, kb8Var.L);
        } else if (i == kb8Var.w) {
            wa8Var.a(nd6.M0(2131743144, null), 0, kb8Var.S);
        } else if (i == kb8Var.s) {
            wa8Var.a(nd6.M0(2131745161, null), -100, kb8Var.R);
        } else if (i == kb8Var.x) {
            wa8Var.a(nd6.M0(2131749263, null), 0, kb8Var.T);
        } else if (i == kb8Var.y) {
            wa8Var.a(nd6.M0(2131745063, null), 0, kb8Var.V);
        } else if (i == kb8Var.h) {
            wa8Var.a(nd6.M0(2131750779, null), 0, kb8Var.M);
        } else if (i == kb8Var.n) {
            wa8Var.a(nd6.M0(2131744989, null), 0, kb8Var.N);
        }
    }

    private final void J(xa9 xa9Var, int i) {
        boolean Q0;
        boolean z;
        sb8 sb8Var = (sb8) this.e;
        bq6 bq6Var = sb8Var.K;
        ArrayList arrayList = sb8Var.n;
        ArrayList arrayList2 = sb8Var.c;
        HashMap hashMap = sb8Var.b;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        tnb tnbVar = (tnb) view;
                        if (i < arrayList.size()) {
                            tnbVar.o(2131232333, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            tnbVar.o(2131232100, nd6.M0(2131752000, null), false);
                            return;
                        }
                    }
                    return;
                }
                lq6 lq6Var = (lq6) bq6Var.e.get(i);
                tha thaVar = (tha) view;
                thaVar.setPhotoEntry(lq6Var);
                thaVar.b(hashMap.containsKey(Integer.valueOf(lq6Var.C)), false);
                thaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = sb8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ma8 ma8Var = (ma8) view;
        ma8Var.setItemSize(sb8Var.S);
        df0 imageView = ma8Var.getImageView();
        ma8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (bq6Var != null) {
            lq6 lq6Var2 = (lq6) bq6Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            ma8Var.d(lq6Var2, z, true, false, false);
            int i5 = lq6Var2.C;
            if (sb8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            ma8Var.b(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(lq6Var2.I);
        } else {
            pq6 pq6Var = (pq6) sb8Var.f.get(i);
            ma8Var.e(pq6Var);
            ma8Var.getVideoInfoContainer().setVisibility(4);
            if (sb8Var.e) {
                i3 = arrayList2.indexOf(pq6Var.B);
            }
            ma8Var.b(i3, hashMap.containsKey(pq6Var.B), false);
            Q0 = PhotoViewer.Q0(pq6Var.g());
        }
        imageView.getImageReceiver().v0(!Q0, true);
        ma8Var.getCheckBox().setVisibility((sb8Var.U != 0 || Q0) ? 8 : 8);
    }

    private final void K(xa9 xa9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        xb8 xb8Var = (xb8) xa9Var.a;
        int L = hm.L(85.0f);
        if (i != 0) {
            i2 = hm.L(6.0f);
        } else {
            i2 = 0;
        }
        xb8Var.f = L;
        vh2 vh2Var = xb8Var.c;
        df0 df0Var = xb8Var.a;
        wb8 wb8Var = xb8Var.e;
        xb8Var.h = i2;
        ((FrameLayout.LayoutParams) xb8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) df0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) wb8Var.getLayoutParams()).rightMargin = i2;
        df0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof lq6) {
            lq6 lq6Var = (lq6) obj;
            int i3 = lq6Var.C;
            xb8Var.setTag(lq6Var);
            wb8Var.setVisibility(4);
            String str = lq6Var.c;
            if (str != null) {
                df0Var.p(str, null, context.getResources().getDrawable(2131232467));
            } else if (lq6Var.I != null) {
                df0Var.s(lq6Var.J, lq6Var.K, true);
                if (lq6Var.b && !lq6Var.d()) {
                    wb8Var.setVisibility(0);
                    xb8Var.d.setText(hm.g0(lq6Var.E, false, false));
                    df0Var.p("vthumb://" + i3 + ":" + lq6Var.I, null, context.getResources().getDrawable(2131232467));
                } else {
                    StringBuilder m = mk9.m(i3, "thumb://", ":");
                    m.append(lq6Var.I);
                    df0Var.p(m.toString(), null, context.getResources().getDrawable(2131232467));
                }
            } else {
                df0Var.setImageResource(2131232467);
            }
            vh2Var.a.f(-1, true, false);
            vh2Var.setVisibility(0);
        } else if (obj instanceof pq6) {
            pq6 pq6Var = (pq6) obj;
            xb8Var.setTag(pq6Var);
            xb8Var.setImage(pq6Var);
            wb8Var.setVisibility(4);
            vh2Var.a.f(-1, true, false);
            vh2Var.setVisibility(0);
        }
    }

    private final void L(xa9 xa9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                rpb rpbVar = (rpb) view;
                asb.X(rpbVar.getTextView(), brb.G6, null);
                if (i == ProxyListActivity.Z(proxyListActivity)) {
                    String M0 = nd6.M0(2131754384, null);
                    if (proxyListActivity.E == -1) {
                        z2 = false;
                    }
                    rpbVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.E) {
                    asb.X(rpbVar.getTextView(), brb.p7, null);
                    rpbVar.b(nd6.M0(2131751513, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                fh5 fh5Var = (fh5) view;
                if (i == proxyListActivity.h) {
                    fh5Var.setText(nd6.M0(2131746300, null));
                    return;
                }
                return;
            case 3:
                xnb xnbVar = (xnb) view;
                if (i == ProxyListActivity.a0(proxyListActivity)) {
                    String M02 = nd6.M0(2131743406, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    xnbVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    xnbVar.f(nd6.M0(2131743408, null), rha.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                job jobVar = (job) view;
                if (i == proxyListActivity.y) {
                    jobVar.setText(nd6.M0(2131746298, null));
                    return;
                }
                return;
            case 5:
                wz8 wz8Var = (wz8) view;
                qha qhaVar = (qha) arrayList2.get(i - proxyListActivity.n);
                wz8Var.setProxy(qhaVar);
                if (rha.x1 == qhaVar) {
                    z = true;
                } else {
                    z = false;
                }
                wz8Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                wz8Var.h = contains;
                wz8Var.f.a(contains, false);
                wz8Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    upa upaVar = (upa) view;
                    ArrayList arrayList3 = new ArrayList(xz8.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = nd6.a0(null, null, 2131746297, arrayList3.get(i3));
                    }
                    upaVar.setCallback(new vr8((byte) 5));
                    upaVar.b(rha.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(xa9 xa9Var, int i) {
        TextView textView;
        yma ymaVar = (yma) this.e;
        int i2 = xa9Var.f;
        if (i2 != 0) {
            if (i2 == 1 && (textView = ymaVar.o1) != null) {
                textView.setText(nd6.a0("SharingLiveLocationTitle", null, 2131745088, nd6.G(hf6.g(), "Chats", new Object[0])));
                return;
            }
            return;
        }
        ((vma) xa9Var.a).setDialog(yma.E0(i - 1));
    }

    private final void N(xa9 xa9Var, int i) {
        String str;
        zhb zhbVar = (zhb) xa9Var.a;
        aib aibVar = (aib) this.d;
        ArrayList arrayList = aibVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((eu6) arrayList.get(i)).a;
        }
        int direction = aibVar.getDirection();
        int i2 = zhb.h;
        zhbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = zhbVar.b;
                if (!(drawable instanceof wm) || ((wm) drawable).h() != parseLong) {
                    zhbVar.setImageDrawable(wm.m(aec.t0, parseLong, null, zhbVar.f.d()));
                }
            } catch (Exception unused) {
                zhbVar.setImageDrawable(null);
            }
        } else {
            zhbVar.setImageDrawable(uw3.f(str));
        }
        if (zhbVar.d != direction) {
            zhbVar.d = direction;
            zhbVar.requestLayout();
        }
    }

    private final void O(xa9 xa9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (xa9Var.f == 0) {
            xg3 xg3Var = (xg3) xa9Var.a;
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            xg3Var.t2 = z;
            xg3Var.setDialog((sg3) arrayList.get(i));
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = xa9Var.b();
                if (b2 != 1 && (!MediaController.v0(cs9.Z((cs9) obj)) || b2 != 2)) {
                    return false;
                }
                return true;
            case 1:
                int b3 = xa9Var.b();
                d82 d82Var = (d82) obj;
                if (b3 != d82Var.v0 && b3 != d82Var.H0 && b3 != d82Var.C0 && b3 != d82Var.G0 && b3 != d82Var.D0 && b3 != d82Var.I0 && b3 != d82Var.E0 && b3 != d82Var.F0 && b3 != d82Var.J0 && b3 != d82Var.K0 && b3 != d82Var.O0.b && b3 != d82Var.N0.b && b3 != d82Var.M0) {
                    return false;
                }
                return true;
            case 2:
                int b4 = xa9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b4 != DataAutoDownloadActivity.b0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.e0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.a0(dataAutoDownloadActivity) && b4 != DataAutoDownloadActivity.c0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 3:
                int b5 = xa9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s && b5 != DataSettingsActivity.f0(dataSettingsActivity) && b5 != dataSettingsActivity.w && b5 != DataSettingsActivity.a0(dataSettingsActivity) && b5 != DataSettingsActivity.Z(dataSettingsActivity) && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n && b5 != DataSettingsActivity.d0(dataSettingsActivity) && b5 != DataSettingsActivity.e0(dataSettingsActivity) && b5 != DataSettingsActivity.c0(dataSettingsActivity) && b5 != DataSettingsActivity.b0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return true;
            case 6:
                if (um8.G(3)[xa9Var.f] != 1) {
                    return false;
                }
                return true;
            case 7:
                int b6 = xa9Var.b();
                uj6 uj6Var = (uj6) obj;
                if (b6 != uj6Var.c && b6 != uj6Var.d && b6 != uj6Var.e && b6 != uj6Var.f && b6 != uj6Var.h && b6 != uj6Var.r) {
                    return false;
                }
                return true;
            case 8:
                int b7 = xa9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 == notificationsSettingsActivity.y || b7 == notificationsSettingsActivity.E || b7 == notificationsSettingsActivity.F || b7 == notificationsSettingsActivity.L || b7 == notificationsSettingsActivity.N || b7 == notificationsSettingsActivity.T || b7 == notificationsSettingsActivity.O || b7 == notificationsSettingsActivity.M || b7 == notificationsSettingsActivity.S || b7 == notificationsSettingsActivity.G || b7 == notificationsSettingsActivity.H || b7 == notificationsSettingsActivity.P || b7 == notificationsSettingsActivity.r || b7 == notificationsSettingsActivity.s || b7 == notificationsSettingsActivity.U || b7 == notificationsSettingsActivity.K) {
                    return false;
                }
                return true;
            case 9:
                int b8 = xa9Var.b();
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
                sb8 sb8Var = (sb8) obj;
                if (sb8Var.K == null) {
                    if (TextUtils.isEmpty(sb8Var.w)) {
                        if (xa9Var.f != 3) {
                            return false;
                        }
                    } else if (xa9Var.b() >= sb8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 13:
                return false;
            case 14:
                int b9 = xa9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b9 != ProxyListActivity.a0(proxyListActivity) && b9 != proxyListActivity.w && b9 != ProxyListActivity.Z(proxyListActivity) && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 15:
                if (xa9Var.f != 0) {
                    return false;
                }
                return true;
            case 16:
                return true;
            case 17:
                if (xa9Var.f == 1) {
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
        boolean z = ProxyListActivity.b0(proxyListActivity).z();
        if (size > 0) {
            ProxyListActivity.c0(proxyListActivity).I(size, z);
            if (!z) {
                ProxyListActivity.d0(proxyListActivity).M();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (z) {
            ProxyListActivity.e0(proxyListActivity).y();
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
            qha qhaVar = (qha) proxyListActivity.G.get(i - i2);
            if (arrayList.contains(qhaVar)) {
                arrayList.remove(qhaVar);
            } else {
                arrayList.add(qhaVar);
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
                return ((d82) obj).R0;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((kh4) obj).h.size();
            case 5:
                int size = ((gi4) obj).u1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 6:
                return ((pm4) obj).F.size();
            case 7:
                return ((uj6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                fa8 fa8Var = (fa8) obj;
                ArrayList arrayList = fa8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / fa8Var.n);
            case 11:
                return ((kb8) obj).G;
            case 12:
                sb8 sb8Var = (sb8) obj;
                ArrayList arrayList2 = sb8Var.n;
                ArrayList arrayList3 = sb8Var.f;
                bq6 bq6Var = sb8Var.K;
                if (bq6Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(sb8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!sb8Var.s ? 1 : 0);
                }
                return bq6Var.e.size();
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                of8 of8Var = photoViewer.d;
                if (of8Var == null || of8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return hf6.g() + 1;
            case 16:
                ArrayList arrayList4 = ((aib) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((wlc) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((kh4) obj).m0.get(i);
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
                    return ((qha) proxyListActivity.G.get(i - i3)).hashCode();
                }
                return -7L;
            case 16:
                ArrayList arrayList = ((aib) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((eu6) arrayList.get(i)).a.hashCode();
            case 18:
                i2 = ((tlc) ((wlc) obj).h.get(i)).a;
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
                d82 d82Var = (d82) obj;
                if (i != d82Var.C0 && i != d82Var.G0 && i != d82Var.H0 && i != d82Var.D0 && i != d82Var.E0 && i != d82Var.F0 && i != d82Var.I0 && i != d82Var.N0.b && i != d82Var.O0.b) {
                    if (i == d82Var.m0 || i == d82Var.t0 || i == d82Var.x0 || i == d82Var.p0) {
                        return 0;
                    }
                    if (i == d82Var.s0) {
                        return 1;
                    }
                    if (i == d82Var.w0 || i == d82Var.y0 || i == d82Var.r0 || i == d82Var.L0) {
                        return 2;
                    }
                    if (i == d82Var.v0 || i == d82Var.J0 || i == d82Var.M0) {
                        return 3;
                    }
                    if (i == d82Var.n0) {
                        return 4;
                    }
                    if (i == d82Var.o0) {
                        return 11;
                    }
                    if (i == d82Var.q0) {
                        return 7;
                    }
                    if (i == d82Var.z0 || i == d82Var.A0 || i == d82Var.K0) {
                        return 6;
                    }
                    if (i == d82Var.B0) {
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
                return um8.F(((hm4) ((pm4) obj).F.get(i)).b);
            case 7:
                uj6 uj6Var = (uj6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == uj6Var.c || i == uj6Var.d || i == uj6Var.e || i == uj6Var.f || i == uj6Var.h) {
                    return 1;
                }
                if (i == uj6Var.n) {
                    return 2;
                }
                if (i != uj6Var.r) {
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
                kb8 kb8Var = (kb8) obj;
                if (i == kb8Var.E || i == kb8Var.F) {
                    return 1;
                }
                return 0;
            case 12:
                sb8 sb8Var = (sb8) obj;
                ArrayList arrayList = sb8Var.f;
                if (sb8Var.Z) {
                    return 2;
                }
                if (sb8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        if (i == sb8Var.n.size()) {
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
    public final void t(defpackage.xa9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s30.t(xa9, int):void");
    }

    @Override
    public final void w(xa9 xa9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i2 = xa9Var.f;
                View view = xa9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    wz8 wz8Var = (wz8) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != wz8Var.h) {
                        wz8Var.h = contains;
                        wz8Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        wz8Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (xa9Var.f == 3 && list.contains(0)) {
                    xnb xnbVar = (xnb) view;
                    if (i == ProxyListActivity.a0(proxyListActivity)) {
                        xnbVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        xnbVar.setChecked(rha.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(xa9Var, i);
                    return;
                }
            default:
                super.w(xa9Var, i, list);
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        rpb rpbVar;
        b82 fh5Var;
        upa upaVar;
        View kfaVar;
        FrameLayout frameLayout;
        eob eobVar;
        View fh5Var2;
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        wqb wqbVar4;
        wqb wqbVar5;
        View xnbVar;
        ua8 ua8Var;
        tnb tnbVar;
        View kfaVar2;
        FrameLayout frameLayout2;
        View tc6Var;
        byte b = this.c;
        int i2 = 8;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    rpbVar = new fh5(context);
                } else if (i == 1) {
                    rpbVar = new xnb(context);
                } else if (i == 2) {
                    rpb rpbVar2 = new rpb(context);
                    rpbVar2.setCanDisable(true);
                    rpbVar = rpbVar2;
                } else {
                    rpbVar = new job(context);
                }
                rpbVar.setLayoutParams(new ja9(-1, -2));
                return new xa9(rpbVar);
            case 1:
                Context context2 = (Context) obj2;
                d82 d82Var = (d82) obj;
                boolean z = d82Var.n;
                wqb wqbVar6 = d82Var.a;
                switch (i) {
                    case 0:
                        fh5Var = new fh5((Context) obj2, brb.L6, 21, 15, false, d82Var.a);
                        break;
                    case 1:
                        View kfaVar3 = new kfa(context2, (mk9) null);
                        new go2(new ColorDrawable(brb.v0(brb.a7, wqbVar6)), brb.W0(context2, 2131231233, brb.b7)).x = true;
                        fh5Var = kfaVar3;
                        break;
                    case 2:
                        fh5Var = new job(context2, wqbVar6);
                        break;
                    case 3:
                        fh5Var = new tnb(context2, wqbVar6);
                        break;
                    case 4:
                    case 11:
                        y72 y72Var = new y72(this, (Context) obj2, d82Var.J ? 1 : 0, d82Var.a, i);
                        if (i == 11 && !z) {
                            y72Var.setTextRight(98);
                            y72Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final s30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    s30 s30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((d82) s30Var.e).e0(-2);
                                            return;
                                        case 1:
                                            ((d82) s30Var.e).e0(-3);
                                            return;
                                        default:
                                            ((d82) s30Var.e).W(view, (lk8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        y72Var.e();
                        y72Var.setIconsColor(brb.o7);
                        y72Var.c(new z72(this, y72Var, i));
                        fh5Var = y72Var;
                        break;
                    case 5:
                    default:
                        b82 b82Var = new b82(this, (Context) obj2, d82Var.J ? 1 : 0, new View.OnClickListener(this) {
                            public final s30 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                s30 s30Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((d82) s30Var.e).e0(-2);
                                        return;
                                    case 1:
                                        ((d82) s30Var.e).e0(-3);
                                        return;
                                    default:
                                        ((d82) s30Var.e).W(view, (lk8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, d82Var.a);
                        if (!z) {
                            b82Var.setTextRight(140);
                            b82Var.b().setOnClickListener(new tc1(this, b82Var, (byte) 12));
                        }
                        int i3 = brb.o7;
                        b82Var.setIconsColor(i3);
                        vh2 vh2Var = b82Var.r;
                        if (vh2Var != null) {
                            vh2Var.getCheckBoxBase().i(hm.L(6.0f));
                            CheckBoxBase checkBoxBase = vh2Var.getCheckBoxBase();
                            float f = b82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        b82Var.getCheckBox().b(-1, i3, brb.k7);
                        b82Var.c(new qz(this, b82Var, (byte) 2));
                        b82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = b82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new ig(this, b82Var, (byte) 2));
                        textView.setOnKeyListener(new w6(b82Var, (byte) 2));
                        fh5Var = b82Var;
                        break;
                    case 6:
                        fh5Var = new xnb(context2, wqbVar6);
                        break;
                    case 7:
                        a82 a82Var = new a82(this, context2, d82Var.J ? 1 : 0);
                        a82Var.e();
                        if (!z) {
                            a82Var.setTextRight(98);
                            a82Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final s30 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    s30 s30Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((d82) s30Var.e).e0(-2);
                                            return;
                                        case 1:
                                            ((d82) s30Var.e).e0(-3);
                                            return;
                                        default:
                                            ((d82) s30Var.e).W(view, (lk8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        a82Var.setIconsColor(brb.o7);
                        a82Var.c(new qz(this, a82Var, (byte) 1));
                        fh5Var = a82Var;
                        break;
                    case 8:
                        View w72Var = new w72(context2, (byte) 0);
                        w72Var.setTag(-33024);
                        fh5Var = w72Var;
                        break;
                    case 9:
                        View tbVar = new tb((byte) 6, context2, this);
                        tbVar.setTag(-33024);
                        fh5Var = tbVar;
                        break;
                    case 10:
                        jk8 jk8Var = new jk8(context2, wqbVar6);
                        jk8Var.getCheckBox().setIcon(2131232530);
                        fh5Var = jk8Var;
                        break;
                }
                return ow6.h(fh5Var, fh5Var, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    upaVar = new job(context3);
                                } else {
                                    upaVar = new zq7(context3);
                                }
                            } else {
                                upa upaVar2 = new upa(context3, null);
                                upaVar2.setCallback(new uh2(this, (byte) 16));
                                upaVar = upaVar2;
                            }
                        } else {
                            upaVar = new fh5(context3);
                        }
                    } else {
                        upaVar = new kfa(context3, (mk9) null);
                    }
                } else {
                    xnb xnbVar2 = new xnb(context3);
                    xnbVar2.d(brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
                    xnbVar2.setTypeface(hm.o());
                    xnbVar2.setHeight(56);
                    upaVar = xnbVar2;
                }
                return ow6.h(upaVar, upaVar, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        kfaVar = new tnb(context4);
                                    } else {
                                        kfaVar = new zq7(context4);
                                    }
                                } else {
                                    kfaVar = new job(context4);
                                }
                            } else {
                                kfaVar = new xnb(context4);
                            }
                        } else {
                            kfaVar = new fh5(context4, 22);
                        }
                    } else {
                        kfaVar = new rpb(context4);
                    }
                } else {
                    kfaVar = new kfa(context4, (mk9) null);
                }
                return ow6.h(kfaVar, kfaVar, -1, -2);
            case 4:
                return new xa9(new ih4((kh4) obj, (Context) obj2));
            case 5:
                gy0 gy0Var = new gy0(0, null, (Activity) obj2);
                gy0Var.setBackground(null);
                gy0Var.setLayoutParams(new ja9(-1, -2));
                return new xa9(gy0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = um8.F(um8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new be(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(hm.L(16.0f));
                        n1a n1aVar = new n1a(launchActivity);
                        frameLayout3.a = n1aVar;
                        n1aVar.setReportChanges(true);
                        n1aVar.setDelegate(new tk3((Object) frameLayout3, (byte) 4));
                        n1aVar.setImportantForAccessibility(2);
                        frameLayout3.addView(n1aVar, dve.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new fh5(launchActivity);
                }
                frameLayout.setLayoutParams(new ja9(-1, -2));
                return new xa9(frameLayout);
            case 7:
                Context context5 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                eobVar = new job(context5);
                            } else {
                                View rpbVar3 = new rpb(context5);
                                asb.h(brb.d6, null, rpbVar3);
                                eobVar = rpbVar3;
                            }
                        } else {
                            eobVar = new kfa(context5, (mk9) null);
                        }
                    } else {
                        eob eobVar2 = new eob(context5);
                        eobVar2.setMultilineDetail(true);
                        asb.h(brb.d6, null, eobVar2);
                        eobVar = eobVar2;
                    }
                } else {
                    View fh5Var3 = new fh5(context5);
                    asb.h(brb.d6, null, fh5Var3);
                    eobVar = fh5Var3;
                }
                return ow6.h(eobVar, eobVar, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    wqbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    fh5Var2 = new fh5(context6, wqbVar);
                } else if (i == 1) {
                    wqbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    fh5Var2 = new xnb(context6, wqbVar2);
                } else if (i != 2) {
                    if (i == 3) {
                        wqbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        fh5Var2 = new zq7((Context) obj2, 21, 64, true, wqbVar3);
                    } else if (i != 4) {
                        if (i != 5) {
                            wqbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                            fh5Var2 = new job(context6, wqbVar5);
                        } else {
                            wqbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                            fh5Var2 = new rpb(0, wqbVar4, context6);
                        }
                    } else {
                        fh5Var2 = new kfa(context6, (mk9) null);
                    }
                } else {
                    fh5Var2 = new eob(context6);
                }
                return new xa9(fh5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                xnbVar = new job(context7);
                            } else {
                                xnbVar = new b18(context7);
                                xnbVar.setTag(-33024);
                            }
                        } else {
                            xnbVar = new fh5(context7);
                        }
                    } else {
                        xnbVar = new rpb(context7);
                    }
                } else {
                    xnbVar = new xnb(context7);
                }
                return new xa9(xnbVar);
            case 10:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new bq6[4];
                frameLayout4.a = new tb8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    frameLayout4.a[i4] = new tb8(frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new b97(frameLayout4, (byte) 16));
                }
                frameLayout4.setDelegate(new ez7(this, (byte) 6));
                return new xa9(frameLayout4);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    wqb wqbVar7 = ((kb8) obj).J0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new pk7(frameLayout5, (byte) 7);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, dve.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    asb.X(textView3, brb.qg, wqbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, dve.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context9);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = hm.L(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, dve.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new ez7(this, (byte) 7));
                    ua8Var = frameLayout5;
                } else {
                    ua8 ua8Var2 = new ua8(context9);
                    ua8Var2.setOnClickListener(new b97(this, (byte) 14));
                    ua8Var = ua8Var2;
                }
                return new xa9(ua8Var);
            case 12:
                sb8 sb8Var = (sb8) obj;
                boolean z2 = sb8Var.s0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                oq3 oq3Var = new oq3(context10, null);
                                oq3Var.setForceDarkTheme(z2);
                                tnbVar = oq3Var;
                            } else {
                                tnb tnbVar2 = new tnb(23, context10, true);
                                tnbVar2.setLayoutParams(new ja9(-1, -2));
                                tnbVar = tnbVar2;
                                if (z2) {
                                    asb.W(tnbVar2.a, sb8Var.w0, null);
                                    asb.s(tnbVar2.e, brb.ih, null, PorterDuff.Mode.MULTIPLY);
                                    tnbVar = tnbVar2;
                                }
                            }
                        } else {
                            tnbVar = new tha(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new ja9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, dve.c(-1.0f, -1));
                        tnbVar = frameLayout6;
                    }
                } else {
                    ma8 ma8Var = new ma8(context10, null);
                    ma8Var.setDelegate(new pb8(this));
                    FrameLayout checkFrame = ma8Var.getCheckFrame();
                    if (sb8Var.U == 0) {
                        i2 = 0;
                    }
                    checkFrame.setVisibility(i2);
                    tnbVar = ma8Var;
                }
                return new xa9(tnbVar);
            case 13:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                df0 df0Var = new df0(context11);
                frameLayout7.a = df0Var;
                df0Var.setRoundRadius(hm.L(4.0f));
                frameLayout7.addView(df0Var, dve.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, dve.e(42, 42, 53));
                wb8 wb8Var = new wb8(context11);
                frameLayout7.e = wb8Var;
                wb8Var.setWillNotDraw(false);
                wb8Var.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
                frameLayout7.addView(wb8Var, dve.e(-1, 16, 83));
                wb8Var.addView(te4.k(context11, 2131231467), dve.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                wb8Var.addView(textView4, dve.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                vh2 vh2Var2 = new vh2(24, null, context11);
                frameLayout7.c = vh2Var2;
                vh2Var2.setDrawBackgroundAsArc(11);
                vh2Var2.b(brb.W9, brb.X9, brb.V9);
                frameLayout7.addView(vh2Var2, dve.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                vh2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new b97(this, (byte) 18));
                return new xa9(frameLayout7);
            case 14:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        kfaVar2 = new wz8((ProxyListActivity) obj, context12);
                                        asb.h(brb.d6, null, kfaVar2);
                                    } else {
                                        kfaVar2 = new upa(context12, null);
                                        asb.h(brb.d6, null, kfaVar2);
                                    }
                                } else {
                                    kfaVar2 = new job(context12);
                                }
                            } else {
                                kfaVar2 = new xnb(context12);
                                asb.h(brb.d6, null, kfaVar2);
                            }
                        } else {
                            kfaVar2 = new fh5(context12);
                            asb.h(brb.d6, null, kfaVar2);
                        }
                    } else {
                        kfaVar2 = new rpb(context12);
                        asb.h(brb.d6, null, kfaVar2);
                    }
                } else {
                    kfaVar2 = new kfa(context12, (mk9) null);
                }
                return ow6.h(kfaVar2, kfaVar2, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                yma ymaVar = (yma) obj;
                if (i != 0) {
                    FrameLayout xt8Var = new xt8(context13, (byte) 8);
                    xt8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    ymaVar.o1 = textView5;
                    asb.X(textView5, brb.J5, ymaVar.J0);
                    ymaVar.o1.setTextSize(1, 14.0f);
                    ymaVar.o1.setGravity(17);
                    ymaVar.o1.setPadding(0, 0, 0, hm.L(8.0f));
                    xt8Var.addView(ymaVar.o1, dve.c(40.0f, -1));
                    frameLayout2 = xt8Var;
                } else {
                    frameLayout2 = new vma(54, ymaVar.J0, context13, false);
                }
                return new xa9(frameLayout2);
            case 16:
                return new xa9(new zhb((aib) obj, ((aib) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    tc6Var = new xg3(context14, false);
                } else {
                    tc6Var = new tc6(context14);
                }
                tc6Var.setLayoutParams(new ja9(-1, -2));
                return new xa9(tc6Var);
            default:
                return new xa9(new ulc((wlc) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(xa9 xa9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                d82 d82Var = (d82) obj;
                uj8 uj8Var = d82Var.n1;
                boolean z = d82Var.n;
                int i3 = xa9Var.f;
                View view = xa9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    lk8 lk8Var = (lk8) view;
                    lk8Var.setTag(1);
                    CharSequence charSequence2 = d82Var.O;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743674;
                    } else {
                        i2 = 2131746143;
                    }
                    lk8Var.o(charSequence, nd6.M0(i2, null), true);
                    lk8Var.setTag(null);
                    d82Var.i0(xa9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    lk8 lk8Var2 = (lk8) view;
                    lk8Var2.setTag(1);
                    CharSequence charSequence3 = d82Var.P;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    lk8Var2.o(charSequence, nd6.M0(2131746144, null), false);
                    lk8Var2.setTag(null);
                    lk8Var2.e.a(uj8Var.b(-2), false);
                    d82Var.i0(xa9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = xa9Var.b();
                    lk8 lk8Var3 = (lk8) view;
                    lk8Var3.setTag(1);
                    lk8Var3.a.a(d82Var.c0, false);
                    int i4 = b2 - d82Var.u0;
                    CharSequence charSequence4 = d82Var.L[i4];
                    if (z) {
                        i = 2131743676;
                    } else {
                        i = 2131747469;
                    }
                    lk8Var3.o(charSequence4, nd6.M0(i, null), true);
                    lk8Var3.setTag(null);
                    if (d82Var.l0 == b2) {
                        EditTextBoldCursor textView = lk8Var3.getTextView();
                        textView.requestFocus();
                        hm.E3(textView);
                        d82Var.l0 = -1;
                    }
                    if (!z) {
                        lk8Var3.e.a(uj8Var.b(i4), false);
                    }
                    d82Var.i0(b2, view);
                    return;
                } else if (i3 == 7) {
                    lk8 lk8Var4 = (lk8) view;
                    lk8Var4.setTag(1);
                    CharSequence charSequence5 = d82Var.Q;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    lk8Var4.o(charSequence, nd6.M0(2131754467, null), false);
                    lk8Var4.setTag(null);
                    if (!z) {
                        lk8Var4.e.a(uj8Var.b(-3), false);
                    }
                    d82Var.i0(xa9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 3:
                if (xa9Var.f == 3) {
                    xnb xnbVar = (xnb) xa9Var.a;
                    int b3 = xa9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.F) {
                        xnbVar.setChecked(rha.A0);
                        return;
                    } else if (b3 == dataSettingsActivity.E) {
                        xnbVar.setChecked(rha.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.G) {
                        xnbVar.setChecked(rha.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        xnbVar.setChecked(rha.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        boolean z2 = rha.a;
                        xnbVar.setChecked(ga6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.L) {
                        boolean z3 = rha.a;
                        xnbVar.setChecked(ga6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (xa9Var.f == 3) {
                    xnb xnbVar2 = (xnb) xa9Var.a;
                    int b4 = xa9Var.b();
                    if (b4 == ProxyListActivity.a0(proxyListActivity)) {
                        xnbVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        xnbVar2.setChecked(rha.W0);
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
    public final void z(xa9 xa9Var) {
        switch (this.c) {
            case 1:
                d82 d82Var = (d82) this.e;
                int i = xa9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((lk8) xa9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (d82Var.J) {
                            v72 v72Var = d82Var.y;
                            if (v72Var != null) {
                                v72Var.f();
                            }
                            d82Var.Z(true);
                        }
                        d82Var.h1 = null;
                        textView.clearFocus();
                        hm.t1(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public s30(pm4 pm4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = pm4Var;
        this.d = launchActivity;
    }

    public s30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public s30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
