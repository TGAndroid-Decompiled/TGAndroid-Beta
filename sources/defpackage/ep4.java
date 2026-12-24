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
public final class ep4 implements io9 {
    public final byte a;
    public final Object b;

    public ep4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        vp7 vp7Var;
        boolean z;
        vp7 vp7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        me meVar;
        String str2;
        w51 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        x29 x29Var;
        byte b = this.a;
        int i8 = 3;
        long j = 0;
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                xp4 xp4Var = (xp4) obj;
                if (view instanceof aya) {
                    xp4Var.e(i, view, ((aya) view).getMessage(), 0);
                    return;
                } else if (view instanceof dya) {
                    xp4Var.e(i, view, ((dya) view).getMessage(), 0);
                    return;
                } else if (view instanceof wxa) {
                    xp4Var.e(i, view, ((wxa) view).getMessage(), 0);
                    return;
                } else if (view instanceof t13) {
                    xp4Var.e(i, view, ((t13) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof cm3) {
                    xp4Var.e(i, view, ((cm3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
            case 1:
                zp4 zp4Var = (zp4) obj;
                wq2 wq2Var = zp4Var.s1;
                ArrayList arrayList2 = ((zp4) zp4Var.m1.e).t1;
                if (i < arrayList2.size()) {
                    vp7Var = (vp7) arrayList2.get(i);
                } else {
                    vp7Var = null;
                }
                if (view instanceof c01) {
                    z = ((c01) view).e;
                } else {
                    z = false;
                }
                gq3 gq3Var = (gq3) ((bl2) wq2Var.b).b;
                ArrayList arrayList3 = gq3Var.N2;
                ArrayList z0 = zp4.z0(gq3Var, vp7Var, arrayList3, true, false);
                if (!z) {
                    if (vp7Var != null) {
                        i2 = vp7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = z0.size() + i2;
                    if ((size > gq3Var.getMessagesController().r4.q1.f() && !gq3Var.getUserConfig().p()) || size > gq3Var.getMessagesController().r4.r1.f()) {
                        Context context = gq3Var.fragmentView.getContext();
                        i3 = ((e) gq3Var).currentAccount;
                        gq3Var.showDialog(new rh6(4, i3, null, context, gq3Var));
                        zp4Var.dismiss();
                        return;
                    }
                }
                if (vp7Var != null) {
                    LongSparseIntArray longSparseIntArray = vp7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            vp7Var.i.add((Long) arrayList3.get(i10));
                            vp7Var.h.remove(arrayList3.get(i10));
                        }
                        vp7 vp7Var3 = vp7Var;
                        go4.H0(vp7Var3, vp7Var.g, vp7Var.b, vp7Var.c, vp7Var.n, vp7Var.m, vp7Var.h, vp7Var.i, longSparseIntArray, false, false, true, true, false, gq3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView D3 = gq3Var.D3();
                        if (D3 != null) {
                            D3.k(j2, 21, Integer.valueOf(arrayList3.size()), vp7Var3, null, null);
                        }
                        gq3Var = gq3Var;
                    } else {
                        vp7 vp7Var4 = vp7Var;
                        if (!z0.isEmpty()) {
                            for (int i11 = 0; i11 < z0.size(); i11++) {
                                vp7Var4.i.remove(z0.get(i11));
                            }
                            vp7Var4.h.addAll(z0);
                            vp7Var2 = vp7Var4;
                            go4.H0(vp7Var2, vp7Var4.g, vp7Var4.b, vp7Var4.c, vp7Var4.n, vp7Var4.m, vp7Var4.h, vp7Var4.i, longSparseIntArray, false, false, true, true, false, gq3Var, null);
                        } else {
                            vp7Var2 = vp7Var4;
                        }
                        gq3Var = gq3Var;
                        if (z0.size() == 1) {
                            j = ((Long) z0.get(0)).longValue();
                        }
                        long j3 = j;
                        vp7 vp7Var5 = vp7Var2;
                        UndoView D32 = gq3Var.D3();
                        if (D32 != null) {
                            D32.k(j3, 20, Integer.valueOf(z0.size()), vp7Var5, null, null);
                        }
                    }
                } else {
                    gq3Var.presentFragment(new go4(null, z0));
                }
                gq3Var.H3(true);
                zp4Var.dismiss();
                return;
            case 2:
                hu4 hu4Var = (hu4) obj;
                Runnable runnable = ((zt4) hu4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    hu4Var.c(false);
                    return;
                }
                return;
            case 3:
                nw4 nw4Var = (nw4) obj;
                ArrayList arrayList4 = nw4Var.a2;
                ArrayList arrayList5 = nw4Var.c2;
                if ((view instanceof mp5) && (i4 = (i - 1) - nw4Var.l2) >= 0 && i4 < arrayList4.size()) {
                    long n = km3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (nw4Var.b2.contains(Long.valueOf(n))) {
                            int i12 = -nw4Var.w2;
                            nw4Var.w2 = i12;
                            cn.E3(i12, view, null);
                            tz0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = nw4Var.q1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().a2(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat N0 = eVar.getMessagesController().N0(Long.valueOf(-n));
                                if (hh2.V(N0)) {
                                    M0 = xo6.M0(2131750594, null);
                                } else {
                                    M0 = xo6.M0(2131750595, null);
                                }
                                arrayList6.add(N0);
                                str = M0;
                            }
                            if (nw4Var.x2 != n || System.currentTimeMillis() - nw4Var.y2 > 1500) {
                                nw4Var.x2 = n;
                                nw4Var.y2 = System.currentTimeMillis();
                                w51 g = new d61(nw4Var.e2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((mp5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((mp5) view).c(true, true);
                    }
                    nw4Var.Y0(true);
                    nw4Var.Z0();
                    nw4Var.U0(false);
                    return;
                }
                return;
            case 4:
                j65 j65Var = (j65) obj;
                ArrayList arrayList7 = j65Var.m1;
                HashSet hashSet = j65Var.n1;
                if (!j65Var.N1 && !(view instanceof e65)) {
                    if (i == 0) {
                        if (j65Var.q1 == Integer.MAX_VALUE) {
                            boolean z02 = j65Var.z0();
                            int size2 = arrayList7.size();
                            while (i9 < size2) {
                                Object obj2 = arrayList7.get(i9);
                                i9++;
                                Long valueOf = Long.valueOf(((f65) obj2).a);
                                if (z02) {
                                    hashSet.remove(valueOf);
                                } else {
                                    hashSet.add(valueOf);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        f65 f65Var = (f65) arrayList7.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(f65Var.a))) {
                            if (hashSet.size() >= j65Var.q1) {
                                cn.E3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = j65Var.r1;
                                if (str3 != null && (meVar = j65Var.H1) != null) {
                                    new d61(meVar, j65Var.K0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(f65Var.a));
                        }
                    }
                    j65Var.D0();
                    return;
                }
                return;
            case 5:
                op5 op5Var = (op5) obj;
                if (op5Var.getParentActivity() != null) {
                    if (i != op5Var.n && i != 0) {
                        if (i == op5Var.s) {
                            if (op5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", op5Var.f.link);
                                    op5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131748749, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == op5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(op5Var.getParentActivity());
                            alertDialog$Builder.a.X = xo6.M0(2131745584, null);
                            alertDialog$Builder.a.V = xo6.M0(2131745581, null);
                            alertDialog$Builder.j(xo6.M0(2131745582, null), new g75(op5Var, (byte) 12));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            op5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (op5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", op5Var.f.link));
                            d61.j(op5Var).j();
                            return;
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                ((yp5) obj).m0(i, view);
                return;
            case 7:
                dq5 dq5Var = (dq5) obj;
                if (i == dq5Var.b2) {
                    dq5Var.Z1.a.W0(true);
                    dq5Var.dismiss();
                    return;
                } else if (view instanceof yw6) {
                    yw6 yw6Var = (yw6) view;
                    if (!dq5Var.Y1.contains(Long.valueOf(yw6Var.getUserId()))) {
                        dq5Var.Z1.a.a1(yw6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                ((g56) obj).l0(i, view);
                return;
            case 9:
                ft8 ft8Var = (ft8) obj;
                nc8 nc8Var = (nc8) nc8.a().get(i);
                ft8Var.Y0.setTypeface(nc8Var.a);
                vn8 e3 = vn8.e(ft8Var.u1);
                String str4 = nc8Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                jb4 jb4Var = ft8Var.w0;
                if (jb4Var instanceof d6c) {
                    ((d6c) jb4Var).setTypeface(nc8Var);
                }
                ft8Var.v0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).p0(i, view);
                return;
            case 11:
                rh6 rh6Var = (rh6) obj;
                HashSet hashSet2 = rh6Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    rh6Var.r1();
                    return;
                } else if (view instanceof mp5) {
                    if (rh6Var.S1 || ((i5 = rh6Var.b2) != 11 && i5 != 34)) {
                        mp5 mp5Var = (mp5) view;
                        Object object = mp5Var.getObject();
                        if (mp5Var.S) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i14 = -rh6Var.O2;
                                rh6Var.O2 = i14;
                                cn.E3(i14, mp5Var, null);
                                tz0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = uwc.l(pq7.v1(rh6Var.a).a2(Long.valueOf(j4)));
                                } else {
                                    str2 = "";
                                }
                                boolean R3 = pq7.v1(rh6Var.a).R3();
                                ViewGroup viewGroup = rh6Var.b;
                                if (R3) {
                                    K = new d61((FrameLayout) viewGroup, rh6Var.K0).Q(2131624228, 36, cn.W2(xo6.a0(null, null, 2131743206, str2)));
                                } else {
                                    K = new d61((FrameLayout) viewGroup, rh6Var.K0).K(2131624228, cn.W2(xo6.a0(null, null, 2131743206, str2)), xo6.M0(2131743205, null), new bh6(rh6Var, (byte) 0));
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
                        mp5Var.c(hashSet2.contains(object), true);
                        rh6Var.r1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 12:
            case 13:
                ((ee7) obj).h(view);
                return;
            case 14:
                ((fk7) obj).onBackPressed();
                return;
            case 15:
                qk7 qk7Var = (qk7) obj;
                int i15 = qk7Var.M;
                if (i >= i15 && i < qk7Var.N) {
                    fi7 fi7Var = (fi7) qk7Var.y.get(i - i15);
                    if (fi7Var.I4()) {
                        if (!qk7Var.k0(fi7Var)) {
                            qk7Var.getOrCreateStoryViewer().J(qk7Var.getParentActivity(), fi7Var.l, cqb.a(qk7Var.f));
                            return;
                        }
                        return;
                    }
                    long E0 = fi7.E0(fi7Var.k);
                    Bundle bundle = new Bundle();
                    if (km3.D(E0)) {
                        bundle.putLong("user_id", E0);
                    } else {
                        bundle.putLong("chat_id", -E0);
                    }
                    bundle.putInt("message_id", fi7Var.i1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (qk7Var.getMessagesController().C(bundle, qk7Var, null, null)) {
                        qk7Var.presentFragment(new yx1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 16:
                xb8 xb8Var = (xb8) obj;
                xb8Var.m3.accept(Integer.valueOf(xb8Var.l3.b(i)));
                vn8 vn8Var = xb8Var.l3;
                vn8Var.c.put(Integer.valueOf(vn8Var.f), Integer.valueOf(vn8Var.b(i)));
                vn8Var.e = true;
                return;
            case 17:
                xub xubVar = (xub) obj;
                nc8 nc8Var2 = (nc8) nc8.a().get(i);
                xubVar.P0.setTypeface(nc8Var2.a);
                vn8 e4 = vn8.e(xubVar.l1);
                String str5 = nc8Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                jb4 jb4Var2 = xubVar.n0;
                if (jb4Var2 instanceof d6c) {
                    ((d6c) jb4Var2).setTypeface(nc8Var2);
                }
                xubVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                cl8 cl8Var = (cl8) obj;
                cl8Var.a(i, true);
                ok8 ok8Var = cl8Var.h;
                if (ok8Var != null) {
                    ok8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                gq8 gq8Var = (gq8) obj;
                ArrayList arrayList8 = gq8Var.n;
                ArrayList arrayList9 = gq8Var.f;
                q17 q17Var = gq8Var.N;
                if (q17Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    arrayList = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str6 = (String) arrayList8.get(i);
                            fq8 fq8Var = gq8Var.x0;
                            if (fq8Var != null) {
                                fq8Var.k(str6);
                                return;
                            }
                            gq8Var.T.getSearchField().setText(str6);
                            gq8Var.T.getSearchField().setSelection(str6.length());
                            gq8Var.n0(gq8Var.T.getSearchField());
                            return;
                        } else if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gq8Var.getParentActivity());
                            alertDialog$Builder2.a.V = xo6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = xo6.M0(2131751984, null);
                            alertDialog$Builder2.j(xo6.M0(2131752022, null), new xp8(gq8Var, (byte) 0));
                            alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                            ef efVar = alertDialog$Builder2.a;
                            gq8Var.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    r25 r25Var = q17Var.f;
                    if (r25Var != null) {
                        arrayList = new j35(Collections.EMPTY_LIST, r25Var.e, q17Var.g);
                    } else {
                        arrayList = new ArrayList(q17Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = gq8Var.T;
                    if (t7Var != null) {
                        cn.x1(t7Var.getSearchField());
                    }
                    if (gq8Var.c0) {
                        gq8Var.m0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = gq8Var.X;
                    if (b2 != 1 && b2 != 3) {
                        if (b2 != 2) {
                            i8 = 10;
                            if (b2 != 10) {
                                if (gq8Var.Y == null) {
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
                    PhotoViewer.r0().U1(null, gq8Var, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    int i16 = gq8Var.L;
                    boolean z5 = gq8Var.M;
                    r0.h = i16;
                    r0.n = z5;
                    PhotoViewer.r0().p1(arrayList, i, i6, gq8Var.p0, gq8Var.B0, gq8Var.Y);
                    return;
                }
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i7 = photoViewer.R4) >= 0 && i7 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof t17) {
                        ((t17) obj3).s = photoViewer.l0();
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
                xy8 xy8Var = (xy8) obj;
                boolean[] zArr = xy8Var.x;
                if (i == xy8Var.s0) {
                    xy8Var.o0();
                    return;
                } else if (view instanceof g5c) {
                    g5c g5cVar = (g5c) view;
                    boolean z6 = xy8Var.P;
                    izb izbVar = xy8Var.U;
                    if (izbVar != null) {
                        izbVar.f();
                    }
                    if (xy8Var.M) {
                        int i17 = -xy8Var.S;
                        xy8Var.S = i17;
                        cn.E3(i17, g5cVar, null);
                        tz0.APP_ERROR.a();
                        return;
                    }
                    if (i == xy8Var.v0) {
                        z2 = !xy8Var.K;
                        xy8Var.K = z2;
                    } else {
                        int i18 = xy8Var.y0;
                        if (i == i18) {
                            z2 = !xy8Var.L;
                            xy8Var.L = z2;
                        } else {
                            if (i == xy8Var.z0) {
                                z3 = !xy8Var.N;
                                xy8Var.N = z3;
                                xy8Var.D0();
                                int i19 = xy8Var.y0;
                                if (i19 >= 0 && i18 < 0) {
                                    xy8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    xy8Var.b.s(i18);
                                }
                            } else if (i == xy8Var.w0) {
                                boolean z7 = xy8Var.O;
                                z3 = !z7;
                                xy8Var.O = z3;
                                if (!z7 && xy8Var.P) {
                                    int i20 = xy8Var.n0;
                                    xy8Var.P = false;
                                    xy8Var.D0();
                                    vp9 N = xy8Var.c.N(xy8Var.x0);
                                    if (N != null) {
                                        ((g5c) N.a).setChecked(false);
                                    } else {
                                        xy8Var.b.g(xy8Var.x0);
                                    }
                                    xy8Var.b.q(i20, 2);
                                }
                            } else if (xy8Var.R == 0) {
                                z2 = !xy8Var.P;
                                xy8Var.P = z2;
                                int i21 = xy8Var.n0;
                                xy8Var.D0();
                                boolean z8 = xy8Var.P;
                                vy8 vy8Var = xy8Var.b;
                                if (z8) {
                                    vy8Var.p(xy8Var.n0, 2);
                                } else {
                                    vy8Var.q(i21, 2);
                                }
                                if (xy8Var.P && xy8Var.O) {
                                    xy8Var.O = false;
                                    vp9 N2 = xy8Var.c.N(xy8Var.w0);
                                    if (N2 != null) {
                                        ((g5c) N2.a).setChecked(false);
                                    } else {
                                        xy8Var.b.g(xy8Var.w0);
                                    }
                                }
                                if (xy8Var.P) {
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
                    if (xy8Var.Q && !xy8Var.P) {
                        xy8Var.c.getChildCount();
                        xy8Var.h.a();
                    }
                    for (int i23 = xy8Var.r0; i23 < xy8Var.r0 + xy8Var.H; i23++) {
                        vp9 N3 = xy8Var.c.N(i23);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof az8) {
                                az8 az8Var = (az8) view2;
                                az8Var.n(xy8Var.P, true);
                                az8Var.r.a(zArr[i23 - xy8Var.r0], z6);
                                if (az8Var.getTop() > cn.M(40.0f) && i == xy8Var.x0 && !xy8Var.Q) {
                                    xy8Var.h.c(az8Var.getCheckBox());
                                    xy8Var.Q = true;
                                }
                            }
                        }
                    }
                    g5cVar.setChecked(z2);
                    xy8Var.r0();
                    return;
                } else {
                    return;
                }
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                v29 v29Var = (v29) obj;
                PremiumPreviewFragment premiumPreviewFragment = v29Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                s29 s29Var = v29Var.e;
                if (view.isEnabled() && (view instanceof i39)) {
                    i39 i39Var = (i39) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(i39Var.getTier());
                    premiumPreviewFragment.G0(true);
                    i39Var.c(true, true);
                    for (int i24 = 0; i24 < s29Var.getChildCount(); i24++) {
                        View childAt = s29Var.getChildAt(i24);
                        if (childAt instanceof i39) {
                            i39 i39Var2 = (i39) childAt;
                            if (i39Var2.getTier() != i39Var.getTier()) {
                                i39Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < s29Var.getHiddenChildCount(); i25++) {
                        View Z = s29Var.Z(i25);
                        if (Z instanceof i39) {
                            i39 i39Var3 = (i39) Z;
                            if (i39Var3.getTier() != i39Var.getTier()) {
                                i39Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < s29Var.getCachedChildCount(); i26++) {
                        View S = s29Var.S(i26);
                        if (S instanceof i39) {
                            i39 i39Var4 = (i39) S;
                            if (i39Var4.getTier() != i39Var.getTier()) {
                                i39Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < s29Var.getAttachedScrapChildCount(); i27++) {
                        View R = s29Var.R(i27);
                        if (R instanceof i39) {
                            i39 i39Var5 = (i39) R;
                            if (i39Var5.getTier() != i39Var.getTier()) {
                                i39Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((x29Var = premiumPreviewFragment.f) == null || x29Var.a.months >= ((x29) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        z4 = false;
                    }
                    cn.V3(frameLayout, z4);
                    return;
                }
                return;
            case 25:
                t19 t19Var = (t19) obj;
                if (view != null) {
                    t19Var.H1(view, true);
                    t19Var.o3 = false;
                    t19Var.C0(0, view.getTop() - ((t19Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), cn.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                z49 z49Var = (z49) obj;
                boolean z10 = z49Var.H;
                if (i == z49Var.x) {
                    ef efVar2 = el.L(z49Var.getParentActivity(), xo6.M0(2131747475, null), xo6.M0(2131747476, null), xo6.M0(2131751521, null), new hz6(z49Var, (byte) 15), null).a;
                    efVar2.show();
                    efVar2.i();
                    return;
                } else if (i == z49Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new om3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        gq3 gq3Var2 = new gq3(bundle2);
                        eVar2.a = gq3Var2;
                        gq3Var2.H2 = new lm3(eVar2);
                        gq3Var2.onFragmentCreate();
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
                        contactsActivity.Y = new lm3(eVar2);
                        contactsActivity.onFragmentCreate();
                        z49Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle m = ax2.m("isNeverShare", true);
                    if (z10) {
                        m.putInt("chatAddType", 2);
                    }
                    ep5 ep5Var = new ep5(m);
                    ep5Var.x = new x49(z49Var);
                    z49Var.presentFragment(ep5Var);
                    return;
                } else if (i >= z49Var.r && i < z49Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", z49Var.getMessagesController().C0.keyAt(i - z49Var.r));
                        z49Var.presentFragment(new ProfileActivity(bundle4, null));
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
