package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
public final class cp4 implements in9 {
    public final byte a;
    public final Object b;

    public cp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        ip7 ip7Var;
        boolean z;
        ip7 ip7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        me meVar;
        String str2;
        u51 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        x19 x19Var;
        byte b = this.a;
        int i8 = 3;
        long j = 0;
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                vp4 vp4Var = (vp4) obj;
                if (view instanceof zwa) {
                    vp4Var.e(i, view, ((zwa) view).getMessage(), 0);
                    return;
                } else if (view instanceof cxa) {
                    vp4Var.e(i, view, ((cxa) view).getMessage(), 0);
                    return;
                } else if (view instanceof vwa) {
                    vp4Var.e(i, view, ((vwa) view).getMessage(), 0);
                    return;
                } else if (view instanceof r13) {
                    vp4Var.e(i, view, ((r13) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof am3) {
                    vp4Var.e(i, view, ((am3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
            case 1:
                xp4 xp4Var = (xp4) obj;
                uq2 uq2Var = xp4Var.s1;
                ArrayList arrayList2 = ((xp4) xp4Var.m1.e).t1;
                if (i < arrayList2.size()) {
                    ip7Var = (ip7) arrayList2.get(i);
                } else {
                    ip7Var = null;
                }
                if (view instanceof b01) {
                    z = ((b01) view).e;
                } else {
                    z = false;
                }
                eq3 eq3Var = (eq3) ((zk2) uq2Var.b).b;
                ArrayList arrayList3 = eq3Var.N2;
                ArrayList z0 = xp4.z0(eq3Var, ip7Var, arrayList3, true, false);
                if (!z) {
                    if (ip7Var != null) {
                        i2 = ip7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = z0.size() + i2;
                    if ((size > eq3Var.getMessagesController().r4.q1.f() && !eq3Var.getUserConfig().p()) || size > eq3Var.getMessagesController().r4.r1.f()) {
                        Context context = eq3Var.fragmentView.getContext();
                        i3 = ((e) eq3Var).currentAccount;
                        eq3Var.showDialog(new ph6(4, i3, null, context, eq3Var));
                        xp4Var.dismiss();
                        return;
                    }
                }
                if (ip7Var != null) {
                    LongSparseIntArray longSparseIntArray = ip7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            ip7Var.i.add((Long) arrayList3.get(i10));
                            ip7Var.h.remove(arrayList3.get(i10));
                        }
                        ip7 ip7Var3 = ip7Var;
                        eo4.H0(ip7Var3, ip7Var.g, ip7Var.b, ip7Var.c, ip7Var.n, ip7Var.m, ip7Var.h, ip7Var.i, longSparseIntArray, false, false, true, true, false, eq3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView D3 = eq3Var.D3();
                        if (D3 != null) {
                            D3.k(j2, 21, Integer.valueOf(arrayList3.size()), ip7Var3, null, null);
                        }
                        eq3Var = eq3Var;
                    } else {
                        ip7 ip7Var4 = ip7Var;
                        if (!z0.isEmpty()) {
                            for (int i11 = 0; i11 < z0.size(); i11++) {
                                ip7Var4.i.remove(z0.get(i11));
                            }
                            ip7Var4.h.addAll(z0);
                            ip7Var2 = ip7Var4;
                            eo4.H0(ip7Var2, ip7Var4.g, ip7Var4.b, ip7Var4.c, ip7Var4.n, ip7Var4.m, ip7Var4.h, ip7Var4.i, longSparseIntArray, false, false, true, true, false, eq3Var, null);
                        } else {
                            ip7Var2 = ip7Var4;
                        }
                        eq3Var = eq3Var;
                        if (z0.size() == 1) {
                            j = ((Long) z0.get(0)).longValue();
                        }
                        long j3 = j;
                        ip7 ip7Var5 = ip7Var2;
                        UndoView D32 = eq3Var.D3();
                        if (D32 != null) {
                            D32.k(j3, 20, Integer.valueOf(z0.size()), ip7Var5, null, null);
                        }
                    }
                } else {
                    eq3Var.presentFragment(new eo4(null, z0));
                }
                eq3Var.H3(true);
                xp4Var.dismiss();
                return;
            case 2:
                fu4 fu4Var = (fu4) obj;
                Runnable runnable = ((xt4) fu4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    fu4Var.c(false);
                    return;
                }
                return;
            case 3:
                lw4 lw4Var = (lw4) obj;
                ArrayList arrayList4 = lw4Var.a2;
                ArrayList arrayList5 = lw4Var.c2;
                if ((view instanceof ip5) && (i4 = (i - 1) - lw4Var.l2) >= 0 && i4 < arrayList4.size()) {
                    long n = im3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (lw4Var.b2.contains(Long.valueOf(n))) {
                            int i12 = -lw4Var.w2;
                            lw4Var.w2 = i12;
                            cn.E3(i12, view, null);
                            sz0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = lw4Var.q1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                                if (fh2.V(O0)) {
                                    M0 = uo6.M0(2131750594, null);
                                } else {
                                    M0 = uo6.M0(2131750595, null);
                                }
                                arrayList6.add(O0);
                                str = M0;
                            }
                            if (lw4Var.x2 != n || System.currentTimeMillis() - lw4Var.y2 > 1500) {
                                lw4Var.x2 = n;
                                lw4Var.y2 = System.currentTimeMillis();
                                u51 g = new b61(lw4Var.e2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((ip5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((ip5) view).c(true, true);
                    }
                    lw4Var.Y0(true);
                    lw4Var.Z0();
                    lw4Var.U0(false);
                    return;
                }
                return;
            case 4:
                g65 g65Var = (g65) obj;
                byte b2 = g65Var.k1;
                ArrayList arrayList7 = g65Var.l1;
                ArrayList arrayList8 = g65Var.m1;
                HashSet hashSet = g65Var.n1;
                if (!g65Var.S1 && !(view instanceof b65)) {
                    if (i == 0) {
                        if (b2 == 0 || g65Var.p1 == Integer.MAX_VALUE) {
                            if (b2 == 0) {
                                g65Var.V1 = (!hashSet.isEmpty() || g65Var.V1) ? false : false;
                                hashSet.clear();
                            } else {
                                boolean z02 = g65Var.z0();
                                int size2 = arrayList8.size();
                                while (i9 < size2) {
                                    Object obj2 = arrayList8.get(i9);
                                    i9++;
                                    Long valueOf = Long.valueOf(((c65) obj2).a);
                                    if (z02) {
                                        hashSet.remove(valueOf);
                                    } else {
                                        hashSet.add(valueOf);
                                    }
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        g65Var.V1 = false;
                        c65 c65Var = (c65) arrayList8.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(c65Var.a))) {
                            if (hashSet.size() >= g65Var.p1) {
                                cn.E3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = g65Var.q1;
                                if (str3 != null && (meVar = g65Var.M1) != null) {
                                    new b61(meVar, g65Var.K0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(c65Var.a));
                            if (b2 == 0 && arrayList7.size() > 1 && hashSet.size() == arrayList7.size()) {
                                hashSet.clear();
                            }
                        }
                    }
                    g65Var.E0();
                    return;
                }
                return;
            case 5:
                kp5 kp5Var = (kp5) obj;
                if (kp5Var.getParentActivity() != null) {
                    if (i != kp5Var.n && i != 0) {
                        if (i == kp5Var.s) {
                            if (kp5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", kp5Var.f.link);
                                    kp5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131748752, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == kp5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp5Var.getParentActivity());
                            alertDialog$Builder.a.X = uo6.M0(2131745587, null);
                            alertDialog$Builder.a.V = uo6.M0(2131745584, null);
                            alertDialog$Builder.j(uo6.M0(2131745585, null), new w55(kp5Var, (byte) 13));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            kp5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (kp5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", kp5Var.f.link));
                            b61.j(kp5Var).j();
                            return;
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                ((up5) obj).m0(i, view);
                return;
            case 7:
                zp5 zp5Var = (zp5) obj;
                if (i == zp5Var.b2) {
                    zp5Var.Z1.a.W0(true);
                    zp5Var.dismiss();
                    return;
                } else if (view instanceof ww6) {
                    ww6 ww6Var = (ww6) view;
                    if (!zp5Var.Y1.contains(Long.valueOf(ww6Var.getUserId()))) {
                        zp5Var.Z1.a.a1(ww6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                ((d56) obj).l0(i, view);
                return;
            case 9:
                fs8 fs8Var = (fs8) obj;
                ob8 ob8Var = (ob8) ob8.a().get(i);
                fs8Var.Y0.setTypeface(ob8Var.a);
                vm8 e3 = vm8.e(fs8Var.u1);
                String str4 = ob8Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                hb4 hb4Var = fs8Var.w0;
                if (hb4Var instanceof w4c) {
                    ((w4c) hb4Var).setTypeface(ob8Var);
                }
                fs8Var.w0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).p0(i, view);
                return;
            case 11:
                ph6 ph6Var = (ph6) obj;
                HashSet hashSet2 = ph6Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    ph6Var.r1();
                    return;
                } else if (view instanceof ip5) {
                    if (ph6Var.S1 || ((i5 = ph6Var.b2) != 11 && i5 != 34)) {
                        ip5 ip5Var = (ip5) view;
                        Object object = ip5Var.getObject();
                        if (ip5Var.S) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i14 = -ph6Var.O2;
                                ph6Var.O2 = i14;
                                cn.E3(i14, ip5Var, null);
                                sz0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = lvc.l(cq7.w1(ph6Var.a).b2(Long.valueOf(j4)));
                                } else {
                                    str2 = "";
                                }
                                boolean S3 = cq7.w1(ph6Var.a).S3();
                                ViewGroup viewGroup = ph6Var.b;
                                if (S3) {
                                    K = new b61((FrameLayout) viewGroup, ph6Var.K0).Q(2131624228, 36, cn.W2(uo6.a0(null, null, 2131743209, str2)));
                                } else {
                                    K = new b61((FrameLayout) viewGroup, ph6Var.K0).K(2131624228, cn.W2(uo6.a0(null, null, 2131743209, str2)), uo6.M0(2131743208, null), new zg6(ph6Var, (byte) 0));
                                }
                                K.j();
                                return;
                            }
                            return;
                        }
                        if (hashSet2.contains(object)) {
                            hashSet2.remove(object);
                        } else {
                            hashSet2.add(object);
                        }
                        ip5Var.c(hashSet2.contains(object), true);
                        ph6Var.r1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 12:
            case 13:
                ((pd7) obj).h(view);
                return;
            case 14:
                ((qj7) obj).onBackPressed();
                return;
            case 15:
                bk7 bk7Var = (bk7) obj;
                int i15 = bk7Var.M;
                if (i >= i15 && i < bk7Var.N) {
                    qh7 qh7Var = (qh7) bk7Var.y.get(i - i15);
                    if (qh7Var.I4()) {
                        if (!bk7Var.k0(qh7Var)) {
                            bk7Var.getOrCreateStoryViewer().J(bk7Var.getParentActivity(), qh7Var.l, cpb.a(bk7Var.f));
                            return;
                        }
                        return;
                    }
                    long E0 = qh7.E0(qh7Var.k);
                    Bundle bundle = new Bundle();
                    if (im3.D(E0)) {
                        bundle.putLong("user_id", E0);
                    } else {
                        bundle.putLong("chat_id", -E0);
                    }
                    bundle.putInt("message_id", qh7Var.i1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (bk7Var.getMessagesController().C(bundle, bk7Var, null, null)) {
                        bk7Var.presentFragment(new wx1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ya8 ya8Var = (ya8) obj;
                ya8Var.m3.accept(Integer.valueOf(ya8Var.l3.b(i)));
                vm8 vm8Var = ya8Var.l3;
                vm8Var.c.put(Integer.valueOf(vm8Var.f), Integer.valueOf(vm8Var.b(i)));
                vm8Var.e = true;
                return;
            case 17:
                ytb ytbVar = (ytb) obj;
                ob8 ob8Var2 = (ob8) ob8.a().get(i);
                ytbVar.P0.setTypeface(ob8Var2.a);
                vm8 e4 = vm8.e(ytbVar.l1);
                String str5 = ob8Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                hb4 hb4Var2 = ytbVar.n0;
                if (hb4Var2 instanceof w4c) {
                    ((w4c) hb4Var2).setTypeface(ob8Var2);
                }
                ytbVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                bk8 bk8Var = (bk8) obj;
                bk8Var.a(i, true);
                nj8 nj8Var = bk8Var.h;
                if (nj8Var != null) {
                    nj8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                gp8 gp8Var = (gp8) obj;
                ArrayList arrayList9 = gp8Var.n;
                ArrayList arrayList10 = gp8Var.f;
                b17 b17Var = gp8Var.N;
                if (b17Var == null) {
                    boolean isEmpty = arrayList10.isEmpty();
                    arrayList = arrayList10;
                    if (isEmpty) {
                        if (i < arrayList9.size()) {
                            String str6 = (String) arrayList9.get(i);
                            fp8 fp8Var = gp8Var.x0;
                            if (fp8Var != null) {
                                fp8Var.k(str6);
                                return;
                            }
                            gp8Var.T.getSearchField().setText(str6);
                            gp8Var.T.getSearchField().setSelection(str6.length());
                            gp8Var.n0(gp8Var.T.getSearchField());
                            return;
                        } else if (i == arrayList9.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gp8Var.getParentActivity());
                            alertDialog$Builder2.a.V = uo6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = uo6.M0(2131751984, null);
                            alertDialog$Builder2.j(uo6.M0(2131752022, null), new yo8(gp8Var, (byte) 0));
                            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                            ef efVar = alertDialog$Builder2.a;
                            gp8Var.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    p25 p25Var = b17Var.f;
                    if (p25Var != null) {
                        arrayList = new h35(Collections.EMPTY_LIST, p25Var.e, b17Var.g);
                    } else {
                        arrayList = new ArrayList(b17Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = gp8Var.T;
                    if (t7Var != null) {
                        cn.x1(t7Var.getSearchField());
                    }
                    if (gp8Var.c0) {
                        gp8Var.m0(view, arrayList.get(i));
                        return;
                    }
                    byte b3 = gp8Var.X;
                    if (b3 != 1 && b3 != 3) {
                        if (b3 != 2) {
                            i8 = 10;
                            if (b3 != 10) {
                                if (gp8Var.Y == null) {
                                    i8 = 4;
                                } else {
                                    i6 = 0;
                                }
                            }
                        }
                        i6 = i8;
                    } else {
                        i6 = 1;
                    }
                    PhotoViewer.r0().U1(null, gp8Var, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    int i16 = gp8Var.L;
                    boolean z5 = gp8Var.M;
                    r0.h = i16;
                    r0.n = z5;
                    PhotoViewer.r0().p1(arrayList, i, i6, gp8Var.p0, gp8Var.B0, gp8Var.Y);
                    return;
                }
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i7 = photoViewer.R4) >= 0 && i7 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof e17) {
                        ((e17) obj3).s = photoViewer.l0();
                    }
                }
                photoViewer.m5 = true;
                int indexOf = photoViewer.j7.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.R4 = -1;
                    photoViewer.L1(indexOf);
                }
                photoViewer.m5 = false;
                return;
            case 22:
                xx8 xx8Var = (xx8) obj;
                boolean[] zArr = xx8Var.x;
                if (i == xx8Var.s0) {
                    xx8Var.o0();
                    return;
                } else if (view instanceof a4c) {
                    a4c a4cVar = (a4c) view;
                    boolean z6 = xx8Var.P;
                    cyb cybVar = xx8Var.U;
                    if (cybVar != null) {
                        cybVar.f();
                    }
                    if (xx8Var.M) {
                        int i17 = -xx8Var.S;
                        xx8Var.S = i17;
                        cn.E3(i17, a4cVar, null);
                        sz0.APP_ERROR.a();
                        return;
                    }
                    if (i == xx8Var.v0) {
                        z2 = !xx8Var.K;
                        xx8Var.K = z2;
                    } else {
                        int i18 = xx8Var.y0;
                        if (i == i18) {
                            z2 = !xx8Var.L;
                            xx8Var.L = z2;
                        } else {
                            if (i == xx8Var.z0) {
                                z3 = !xx8Var.N;
                                xx8Var.N = z3;
                                xx8Var.D0();
                                int i19 = xx8Var.y0;
                                if (i19 >= 0 && i18 < 0) {
                                    xx8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    xx8Var.b.s(i18);
                                }
                            } else if (i == xx8Var.w0) {
                                boolean z7 = xx8Var.O;
                                z3 = !z7;
                                xx8Var.O = z3;
                                if (!z7 && xx8Var.P) {
                                    int i20 = xx8Var.n0;
                                    xx8Var.P = false;
                                    xx8Var.D0();
                                    vo9 N = xx8Var.c.N(xx8Var.x0);
                                    if (N != null) {
                                        ((a4c) N.a).setChecked(false);
                                    } else {
                                        xx8Var.b.g(xx8Var.x0);
                                    }
                                    xx8Var.b.q(i20, 2);
                                }
                            } else if (xx8Var.R == 0) {
                                z2 = !xx8Var.P;
                                xx8Var.P = z2;
                                int i21 = xx8Var.n0;
                                xx8Var.D0();
                                boolean z8 = xx8Var.P;
                                vx8 vx8Var = xx8Var.b;
                                if (z8) {
                                    vx8Var.p(xx8Var.n0, 2);
                                } else {
                                    vx8Var.q(i21, 2);
                                }
                                if (xx8Var.P && xx8Var.O) {
                                    xx8Var.O = false;
                                    vo9 N2 = xx8Var.c.N(xx8Var.w0);
                                    if (N2 != null) {
                                        ((a4c) N2.a).setChecked(false);
                                    } else {
                                        xx8Var.b.g(xx8Var.w0);
                                    }
                                }
                                if (xx8Var.P) {
                                    boolean z9 = false;
                                    for (int i22 = 0; i22 < zArr.length; i22++) {
                                        if (z9) {
                                            zArr[i22] = false;
                                        } else if (zArr[i22]) {
                                            z9 = true;
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                            z2 = z3;
                        }
                    }
                    if (xx8Var.Q && !xx8Var.P) {
                        xx8Var.c.getChildCount();
                        xx8Var.h.a();
                    }
                    for (int i23 = xx8Var.r0; i23 < xx8Var.r0 + xx8Var.H; i23++) {
                        vo9 N3 = xx8Var.c.N(i23);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof ay8) {
                                ay8 ay8Var = (ay8) view2;
                                ay8Var.n(xx8Var.P, true);
                                ay8Var.r.a(zArr[i23 - xx8Var.r0], z6);
                                if (ay8Var.getTop() > cn.M(40.0f) && i == xx8Var.x0 && !xx8Var.Q) {
                                    xx8Var.h.c(ay8Var.getCheckBox());
                                    xx8Var.Q = true;
                                }
                            }
                        }
                    }
                    a4cVar.setChecked(z2);
                    xx8Var.r0();
                    return;
                } else {
                    return;
                }
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                v19 v19Var = (v19) obj;
                PremiumPreviewFragment premiumPreviewFragment = v19Var.n;
                ArrayList arrayList11 = premiumPreviewFragment.d;
                s19 s19Var = v19Var.e;
                if (view.isEnabled() && (view instanceof i29)) {
                    i29 i29Var = (i29) view;
                    premiumPreviewFragment.e = arrayList11.indexOf(i29Var.getTier());
                    premiumPreviewFragment.G0(true);
                    i29Var.c(true, true);
                    for (int i24 = 0; i24 < s19Var.getChildCount(); i24++) {
                        View childAt = s19Var.getChildAt(i24);
                        if (childAt instanceof i29) {
                            i29 i29Var2 = (i29) childAt;
                            if (i29Var2.getTier() != i29Var.getTier()) {
                                i29Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < s19Var.getHiddenChildCount(); i25++) {
                        View Z = s19Var.Z(i25);
                        if (Z instanceof i29) {
                            i29 i29Var3 = (i29) Z;
                            if (i29Var3.getTier() != i29Var.getTier()) {
                                i29Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < s19Var.getCachedChildCount(); i26++) {
                        View S = s19Var.S(i26);
                        if (S instanceof i29) {
                            i29 i29Var4 = (i29) S;
                            if (i29Var4.getTier() != i29Var.getTier()) {
                                i29Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < s19Var.getAttachedScrapChildCount(); i27++) {
                        View R = s19Var.R(i27);
                        if (R instanceof i29) {
                            i29 i29Var5 = (i29) R;
                            if (i29Var5.getTier() != i29Var.getTier()) {
                                i29Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((x19Var = premiumPreviewFragment.f) == null || x19Var.a.months >= ((x19) arrayList11.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        z4 = false;
                    }
                    cn.V3(frameLayout, z4);
                    return;
                }
                return;
            case 25:
                u09 u09Var = (u09) obj;
                if (view != null) {
                    u09Var.I1(view, true);
                    u09Var.o3 = false;
                    u09Var.C0(0, view.getTop() - ((u09Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), cn.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                a49 a49Var = (a49) obj;
                boolean z10 = a49Var.H;
                if (i == a49Var.x) {
                    ef efVar2 = el.L(a49Var.getParentActivity(), uo6.M0(2131747478, null), uo6.M0(2131747479, null), uo6.M0(2131751521, null), new sy6(a49Var, (byte) 15), null).a;
                    efVar2.show();
                    efVar2.i();
                    return;
                } else if (i == a49Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new mm3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        eq3 eq3Var2 = new eq3(bundle2);
                        eVar2.a = eq3Var2;
                        eq3Var2.H2 = new jm3(eVar2);
                        eq3Var2.onFragmentCreate();
                        Bundle bundle3 = new Bundle();
                        bundle3.putBoolean("onlyUsers", true);
                        bundle3.putBoolean("destroyAfterSelect", true);
                        bundle3.putBoolean("returnAsResult", true);
                        bundle3.putBoolean("disableSections", true);
                        bundle3.putBoolean("needFinishFragment", false);
                        bundle3.putBoolean("resetDelegate", false);
                        bundle3.putBoolean("allowSelf", false);
                        ContactsActivity contactsActivity = new ContactsActivity(bundle3);
                        eVar2.b = contactsActivity;
                        contactsActivity.Y = new jm3(eVar2);
                        contactsActivity.onFragmentCreate();
                        a49Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle m = yw2.m("isNeverShare", true);
                    if (z10) {
                        m.putInt("chatAddType", 2);
                    }
                    ap5 ap5Var = new ap5(m);
                    ap5Var.x = new w39(a49Var);
                    a49Var.presentFragment(ap5Var);
                    return;
                } else if (i >= a49Var.r && i < a49Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", a49Var.getMessagesController().C0.keyAt(i - a49Var.r));
                        a49Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 28:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).V2(i);
                return;
            default:
                ((ProxyListActivity) obj).n0(i, view);
                return;
        }
    }
}
