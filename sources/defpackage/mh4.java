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
import java.util.HashMap;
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
public final class mh4 implements i99 {
    public final byte a;
    public final Object b;

    public mh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        ee7 ee7Var;
        boolean z;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        v31 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        go8 go8Var;
        TLRPC.Document document;
        g29 g29Var;
        byte b = this.a;
        String str2 = "";
        long j = 0;
        int i8 = 1;
        r13 = true;
        boolean z4 = true;
        i8 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                fi4 fi4Var = (fi4) obj;
                if (view instanceof tha) {
                    fi4Var.e(i, view, ((tha) view).getMessage(), 0);
                    return;
                } else if (view instanceof wha) {
                    fi4Var.e(i, view, ((wha) view).getMessage(), 0);
                    return;
                } else if (view instanceof pha) {
                    fi4Var.e(i, view, ((pha) view).getMessage(), 0);
                    return;
                } else if (view instanceof by2) {
                    fi4Var.e(i, view, ((by2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof xg3) {
                    fi4Var.e(i, view, ((xg3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
            case 1:
                gi4 gi4Var = (gi4) obj;
                uh2 uh2Var = gi4Var.t1;
                ArrayList arrayList2 = ((gi4) gi4Var.n1.e).u1;
                if (i < arrayList2.size()) {
                    ee7Var = (ee7) arrayList2.get(i);
                } else {
                    ee7Var = null;
                }
                if (view instanceof gy0) {
                    z = ((gy0) view).e;
                } else {
                    z = false;
                }
                bl3 bl3Var = (bl3) ((qh2) uh2Var.b).b;
                ArrayList arrayList3 = bl3Var.K2;
                ArrayList E0 = gi4.E0(bl3Var, ee7Var, arrayList3, true, false);
                if (!z) {
                    if (ee7Var != null) {
                        i2 = ee7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = E0.size() + i2;
                    if ((size > bl3Var.getMessagesController().m4.j1.f() && !bl3Var.getUserConfig().p()) || size > bl3Var.getMessagesController().m4.k1.f()) {
                        Context context = bl3Var.fragmentView.getContext();
                        i3 = ((e) bl3Var).currentAccount;
                        bl3Var.showDialog(new j66(4, i3, null, context, bl3Var));
                        gi4Var.dismiss();
                        return;
                    }
                }
                if (ee7Var != null) {
                    LongSparseIntArray longSparseIntArray = ee7Var.j;
                    if (z) {
                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                            ee7Var.i.add((Long) arrayList3.get(i9));
                            ee7Var.h.remove(arrayList3.get(i9));
                        }
                        rg4.z0(ee7Var, ee7Var.g, ee7Var.b, ee7Var.c, ee7Var.n, ee7Var.m, ee7Var.h, ee7Var.i, longSparseIntArray, false, false, true, true, false, bl3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        ee7 ee7Var2 = ee7Var;
                        UndoView w3 = bl3Var.w3();
                        if (w3 != null) {
                            w3.k(j2, 21, Integer.valueOf(arrayList3.size()), ee7Var2, null, null);
                        }
                        bl3Var = bl3Var;
                    } else {
                        if (!E0.isEmpty()) {
                            for (int i10 = 0; i10 < E0.size(); i10++) {
                                ee7Var.i.remove(E0.get(i10));
                            }
                            ee7Var.h.addAll(E0);
                            rg4.z0(ee7Var, ee7Var.g, ee7Var.b, ee7Var.c, ee7Var.n, ee7Var.m, ee7Var.h, ee7Var.i, longSparseIntArray, false, false, true, true, false, bl3Var, null);
                        }
                        bl3Var = bl3Var;
                        if (E0.size() == 1) {
                            j = ((Long) E0.get(0)).longValue();
                        }
                        long j3 = j;
                        ee7 ee7Var3 = ee7Var;
                        UndoView w32 = bl3Var.w3();
                        if (w32 != null) {
                            w32.k(j3, 20, Integer.valueOf(E0.size()), ee7Var3, null, null);
                        }
                    }
                } else {
                    bl3Var.presentFragment(new rg4(null, E0));
                }
                bl3Var.A3(true);
                gi4Var.dismiss();
                return;
            case 2:
                pm4 pm4Var = (pm4) obj;
                Runnable runnable = ((hm4) pm4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    pm4Var.c(false);
                    return;
                }
                return;
            case 3:
                so4 so4Var = (so4) obj;
                ArrayList arrayList4 = so4Var.b2;
                ArrayList arrayList5 = so4Var.d2;
                if ((view instanceof ue5) && (i4 = (i - 1) - so4Var.m2) >= 0 && i4 < arrayList4.size()) {
                    long n = fh3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (so4Var.c2.contains(Long.valueOf(n))) {
                            int i11 = -so4Var.x2;
                            so4Var.x2 = i11;
                            hm.A3(i11, view, null);
                            xx0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i12 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = so4Var.r1;
                            if (i12 >= 0) {
                                arrayList6.add(eVar.getMessagesController().Y1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat N0 = eVar.getMessagesController().N0(Long.valueOf(-n));
                                if (de2.V(N0)) {
                                    M0 = nd6.M0(2131750604, null);
                                } else {
                                    M0 = nd6.M0(2131750605, null);
                                }
                                arrayList6.add(N0);
                                str = M0;
                            }
                            if (so4Var.y2 != n || System.currentTimeMillis() - so4Var.z2 > 1500) {
                                so4Var.y2 = n;
                                so4Var.z2 = System.currentTimeMillis();
                                v31 g = new d41(so4Var.f2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((ue5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((ue5) view).c(true, true);
                    }
                    so4Var.d1(true);
                    so4Var.e1();
                    so4Var.Z0(false);
                    return;
                }
                return;
            case 4:
                we5 we5Var = (we5) obj;
                if (we5Var.getParentActivity() != null) {
                    if (i != we5Var.n && i != 0) {
                        if (i == we5Var.s) {
                            if (we5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", we5Var.f.link);
                                    we5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, nd6.M0(2131748832, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == we5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(we5Var.getParentActivity());
                            alertDialog$Builder.a.U = nd6.M0(2131745721, null);
                            alertDialog$Builder.a.S = nd6.M0(2131745718, null);
                            alertDialog$Builder.j(nd6.M0(2131745719, null), new ux4(we5Var, (byte) 12));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            we5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (we5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", we5Var.f.link));
                            d41.j(we5Var).j();
                            return;
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ((gf5) obj).f0(i, view);
                return;
            case 6:
                lf5 lf5Var = (lf5) obj;
                if (i == lf5Var.c2) {
                    lf5Var.a2.a.b1(true);
                    lf5Var.dismiss();
                    return;
                } else if (view instanceof ll6) {
                    ll6 ll6Var = (ll6) view;
                    if (!lf5Var.Z1.contains(Long.valueOf(ll6Var.getUserId()))) {
                        lf5Var.a2.a.f1(ll6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                ((cu5) obj).e0(i, view);
                return;
            case 8:
                re8 re8Var = (re8) obj;
                dy7 dy7Var = (dy7) dy7.a().get(i);
                re8Var.k1.setTypeface(dy7Var.a);
                j98 e3 = j98.e(re8Var.F1);
                String str3 = dy7Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                m54 m54Var = re8Var.I0;
                if (m54Var instanceof tob) {
                    ((tob) m54Var).setTypeface(dy7Var);
                }
                re8Var.B0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 10:
                j66 j66Var = (j66) obj;
                HashSet hashSet = j66Var.t2;
                if (view instanceof kb) {
                    kb kbVar = (kb) view;
                    TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    kbVar.r.a(hashSet.contains(currentChannel), true);
                    j66Var.w1();
                    return;
                } else if (view instanceof ue5) {
                    if (j66Var.T1 || ((i5 = j66Var.c2) != 11 && i5 != 34)) {
                        ue5 ue5Var = (ue5) view;
                        Object object = ue5Var.getObject();
                        if (ue5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i13 = -j66Var.P2;
                                j66Var.P2 = i13;
                                hm.A3(i13, ue5Var, null);
                                xx0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = nec.l(ye7.t1(j66Var.a).Y1(Long.valueOf(j4)));
                                }
                                boolean N3 = ye7.t1(j66Var.a).N3();
                                ViewGroup viewGroup = j66Var.b;
                                if (N3) {
                                    K = new d41((FrameLayout) viewGroup, j66Var.J0).Q(2131624211, 36, hm.S2(nd6.a0(null, null, 2131743383, str2)));
                                } else {
                                    K = new d41((FrameLayout) viewGroup, j66Var.J0).K(2131624211, hm.S2(nd6.a0(null, null, 2131743383, str2)), nd6.M0(2131743382, null), new t56(j66Var, (byte) 0));
                                }
                                K.j();
                                return;
                            }
                            return;
                        }
                        if (hashSet.contains(object)) {
                            hashSet.remove(object);
                        } else {
                            hashSet.add(object);
                        }
                        ue5Var.c(hashSet.contains(object), true);
                        j66Var.w1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 11:
            case 12:
                ((r27) obj).h(view);
                return;
            case 13:
                ((r87) obj).onBackPressed();
                return;
            case 14:
                a97 a97Var = (a97) obj;
                int i14 = a97Var.J;
                if (i >= i14 && i < a97Var.K) {
                    s67 s67Var = (s67) a97Var.y.get(i - i14);
                    if (s67Var.w4()) {
                        if (!a97Var.d0(s67Var)) {
                            a97Var.getOrCreateStoryViewer().J(a97Var.getParentActivity(), s67Var.l, i9b.a(a97Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = s67.B0(s67Var.k);
                    Bundle bundle = new Bundle();
                    if (fh3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", s67Var.e1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (a97Var.getMessagesController().C(bundle, a97Var, null, null)) {
                        a97Var.presentFragment(new zv1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                nx7 nx7Var = (nx7) obj;
                nx7Var.j3.accept(Integer.valueOf(nx7Var.i3.b(i)));
                j98 j98Var = nx7Var.i3;
                j98Var.c.put(Integer.valueOf(j98Var.f), Integer.valueOf(j98Var.b(i)));
                j98Var.e = true;
                return;
            case 16:
                wdb wdbVar = (wdb) obj;
                dy7 dy7Var2 = (dy7) dy7.a().get(i);
                wdbVar.b1.setTypeface(dy7Var2.a);
                j98 e4 = j98.e(wdbVar.v1);
                String str4 = dy7Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                m54 m54Var2 = wdbVar.z0;
                if (m54Var2 instanceof tob) {
                    ((tob) m54Var2).setTypeface(dy7Var2);
                }
                wdbVar.O0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 18:
                o68 o68Var = (o68) obj;
                o68Var.a(i, true);
                a68 a68Var = o68Var.h;
                if (a68Var != null) {
                    a68Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                sb8 sb8Var = (sb8) obj;
                ArrayList arrayList7 = sb8Var.n;
                ArrayList arrayList8 = sb8Var.f;
                bq6 bq6Var = sb8Var.K;
                if (bq6Var == null) {
                    boolean isEmpty = arrayList8.isEmpty();
                    arrayList = arrayList8;
                    if (isEmpty) {
                        if (i < arrayList7.size()) {
                            String str5 = (String) arrayList7.get(i);
                            rb8 rb8Var = sb8Var.u0;
                            if (rb8Var != null) {
                                rb8Var.k(str5);
                                return;
                            }
                            sb8Var.Q.getSearchField().setText(str5);
                            sb8Var.Q.getSearchField().setSelection(str5.length());
                            sb8Var.g0(sb8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList7.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sb8Var.getParentActivity());
                            alertDialog$Builder2.a.S = nd6.M0(2131751989, null);
                            alertDialog$Builder2.a.U = nd6.M0(2131751994, null);
                            alertDialog$Builder2.j(nd6.M0(2131752032, null), new lb8(sb8Var, (byte) 0));
                            alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                            ie ieVar = alertDialog$Builder2.a;
                            sb8Var.showDialog(ieVar);
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    lu4 lu4Var = bq6Var.f;
                    if (lu4Var != null) {
                        arrayList = new dv4(Collections.EMPTY_LIST, lu4Var.e, bq6Var.g);
                    } else {
                        arrayList = new ArrayList(bq6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    r7 r7Var = sb8Var.Q;
                    if (r7Var != null) {
                        hm.t1(r7Var.getSearchField());
                    }
                    if (sb8Var.Z) {
                        sb8Var.f0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = sb8Var.U;
                    if (b2 != 1) {
                        i6 = 3;
                        if (b2 != 3) {
                            if (b2 != 2) {
                                i8 = 10;
                                if (b2 != 10) {
                                    if (sb8Var.V == null) {
                                        i8 = 4;
                                    } else {
                                        i6 = 0;
                                    }
                                }
                            }
                            PhotoViewer.r0().T1(null, sb8Var, null);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i15 = sb8Var.I;
                            boolean z5 = sb8Var.J;
                            r0.h = i15;
                            r0.n = z5;
                            PhotoViewer.r0().o1(arrayList, i, i6, sb8Var.m0, sb8Var.y0, sb8Var.V);
                            return;
                        }
                    }
                    i6 = i8;
                    PhotoViewer.r0().T1(null, sb8Var, null);
                    PhotoViewer r02 = PhotoViewer.r0();
                    int i152 = sb8Var.I;
                    boolean z52 = sb8Var.J;
                    r02.h = i152;
                    r02.n = z52;
                    PhotoViewer.r0().o1(arrayList, i, i6, sb8Var.m0, sb8Var.y0, sb8Var.V);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof eq6) {
                        ((eq6) obj2).s = photoViewer.l0();
                    }
                }
                photoViewer.j5 = true;
                int indexOf = photoViewer.g7.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.O4 = -1;
                    photoViewer.K1(indexOf);
                }
                photoViewer.j5 = false;
                return;
            case 21:
                ik8 ik8Var = (ik8) obj;
                boolean[] zArr = ik8Var.x;
                if (i == ik8Var.p0) {
                    ik8Var.h0();
                    return;
                } else if (view instanceof xnb) {
                    xnb xnbVar = (xnb) view;
                    boolean z6 = ik8Var.M;
                    aib aibVar = ik8Var.R;
                    if (aibVar != null) {
                        aibVar.f();
                    }
                    if (ik8Var.J) {
                        int i16 = -ik8Var.P;
                        ik8Var.P = i16;
                        hm.A3(i16, xnbVar, null);
                        xx0.APP_ERROR.a();
                        return;
                    }
                    if (i == ik8Var.s0) {
                        z2 = !ik8Var.H;
                        ik8Var.H = z2;
                    } else {
                        int i17 = ik8Var.v0;
                        if (i == i17) {
                            z2 = !ik8Var.I;
                            ik8Var.I = z2;
                        } else {
                            if (i == ik8Var.w0) {
                                z3 = !ik8Var.K;
                                ik8Var.K = z3;
                                ik8Var.v0();
                                int i18 = ik8Var.v0;
                                if (i18 >= 0 && i17 < 0) {
                                    ik8Var.b.i(i18);
                                } else if (i17 >= 0 && i18 < 0) {
                                    ik8Var.b.s(i17);
                                }
                            } else if (i == ik8Var.t0) {
                                boolean z7 = ik8Var.L;
                                z3 = !z7;
                                ik8Var.L = z3;
                                if (!z7 && ik8Var.M) {
                                    int i19 = ik8Var.k0;
                                    ik8Var.M = false;
                                    ik8Var.v0();
                                    xa9 L = ik8Var.c.L(ik8Var.u0);
                                    if (L != null) {
                                        ((xnb) L.a).setChecked(false);
                                    } else {
                                        ik8Var.b.g(ik8Var.u0);
                                    }
                                    ik8Var.b.q(i19, 2);
                                }
                            } else if (ik8Var.O == 0) {
                                z2 = !ik8Var.M;
                                ik8Var.M = z2;
                                int i20 = ik8Var.k0;
                                ik8Var.v0();
                                boolean z8 = ik8Var.M;
                                gk8 gk8Var = ik8Var.b;
                                if (z8) {
                                    gk8Var.p(ik8Var.k0, 2);
                                } else {
                                    gk8Var.q(i20, 2);
                                }
                                if (ik8Var.M && ik8Var.L) {
                                    ik8Var.L = false;
                                    xa9 L2 = ik8Var.c.L(ik8Var.t0);
                                    if (L2 != null) {
                                        ((xnb) L2.a).setChecked(false);
                                    } else {
                                        ik8Var.b.g(ik8Var.t0);
                                    }
                                }
                                if (ik8Var.M) {
                                    int i21 = 0;
                                    boolean z9 = false;
                                    while (i21 < zArr.length) {
                                        if (z9) {
                                            zArr[i21] = false;
                                        } else if (zArr[i21]) {
                                            z9 = true;
                                        }
                                        i21++;
                                        z9 = z9;
                                    }
                                }
                            } else {
                                return;
                            }
                            z2 = z3;
                        }
                    }
                    if (ik8Var.N && !ik8Var.M) {
                        ik8Var.c.getChildCount();
                        ik8Var.h.a();
                    }
                    for (int i22 = ik8Var.o0; i22 < ik8Var.o0 + ik8Var.E; i22++) {
                        xa9 L3 = ik8Var.c.L(i22);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof lk8) {
                                lk8 lk8Var = (lk8) view2;
                                lk8Var.n(ik8Var.M, true);
                                lk8Var.r.a(zArr[i22 - ik8Var.o0], z6);
                                if (lk8Var.getTop() > hm.L(40.0f) && i == ik8Var.u0 && !ik8Var.N) {
                                    ik8Var.h.c(lk8Var.getCheckBox());
                                    ik8Var.N = true;
                                }
                            }
                        }
                    }
                    xnbVar.setChecked(z2);
                    ik8Var.k0();
                    return;
                } else {
                    return;
                }
            case 22:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 23:
                eo8 eo8Var = (eo8) obj;
                PremiumPreviewFragment premiumPreviewFragment = eo8Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                bo8 bo8Var = eo8Var.e;
                if (view.isEnabled() && (view instanceof ro8)) {
                    ro8 ro8Var = (ro8) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(ro8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    ro8Var.c(true, true);
                    for (int i23 = 0; i23 < bo8Var.getChildCount(); i23++) {
                        View childAt = bo8Var.getChildAt(i23);
                        if (childAt instanceof ro8) {
                            ro8 ro8Var2 = (ro8) childAt;
                            if (ro8Var2.getTier() != ro8Var.getTier()) {
                                ro8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < bo8Var.getHiddenChildCount(); i24++) {
                        View X = bo8Var.X(i24);
                        if (X instanceof ro8) {
                            ro8 ro8Var3 = (ro8) X;
                            if (ro8Var3.getTier() != ro8Var.getTier()) {
                                ro8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < bo8Var.getCachedChildCount(); i25++) {
                        View Q = bo8Var.Q(i25);
                        if (Q instanceof ro8) {
                            ro8 ro8Var4 = (ro8) Q;
                            if (ro8Var4.getTier() != ro8Var.getTier()) {
                                ro8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < bo8Var.getAttachedScrapChildCount(); i26++) {
                        View P = bo8Var.P(i26);
                        if (P instanceof ro8) {
                            ro8 ro8Var5 = (ro8) P;
                            if (ro8Var5.getTier() != ro8Var.getTier()) {
                                ro8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((go8Var = premiumPreviewFragment.f) == null || go8Var.a.months >= ((go8) arrayList9.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z4 = false;
                    }
                    hm.R3(frameLayout, z4);
                    return;
                }
                return;
            case 24:
                dn8 dn8Var = (dn8) obj;
                if (view != null) {
                    dn8Var.B1(view, true);
                    dn8Var.l3 = false;
                    dn8Var.y0(0, view.getTop() - ((dn8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), hm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 26:
                iq8 iq8Var = (iq8) obj;
                boolean z10 = iq8Var.E;
                if (i == iq8Var.x) {
                    ie ieVar2 = jk.L(iq8Var.getParentActivity(), nd6.M0(2131747608, null), nd6.M0(2131747609, null), nd6.M0(2131751531, null), new qi6(iq8Var, (byte) 16), null).a;
                    ieVar2.show();
                    ieVar2.h();
                    return;
                } else if (i == iq8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new jh3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        bl3 bl3Var2 = new bl3(bundle2);
                        eVar2.a = bl3Var2;
                        bl3Var2.E2 = new gh3(eVar2);
                        bl3Var2.onFragmentCreate();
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
                        contactsActivity.V = new gh3(eVar2);
                        contactsActivity.onFragmentCreate();
                        iq8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle l = ht2.l("isNeverShare", true);
                    if (z10) {
                        l.putInt("chatAddType", 2);
                    }
                    le5 le5Var = new le5(l);
                    le5Var.x = new gq8(iq8Var);
                    iq8Var.presentFragment(le5Var);
                    return;
                } else if (i >= iq8Var.r && i < iq8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", iq8Var.getMessagesController().x0.keyAt(i - iq8Var.r));
                        iq8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 27:
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) obj).B2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            default:
                f29 f29Var = (f29) obj;
                if ((view instanceof m19) && (document = ((m19) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        i29 i29Var = f29Var.a;
                        if (i29Var.d != null) {
                            if (!i29Var.getUserConfig().p() && ((g29Var = i29Var.h) == null || !g29Var.I.contains(Long.valueOf(j5)))) {
                                w29 w29Var = i29Var.d;
                                w29Var.getClass();
                                w29Var.d1(0, nd6.M0(2131746170, null), nd6.M0(2131746168, null));
                                w29Var.i0();
                                return;
                            }
                            w29 w29Var2 = i29Var.d;
                            w29Var2.getClass();
                            String str6 = "c:" + j5;
                            HashMap hashMap = w29Var2.K;
                            if (!hashMap.containsKey(str6)) {
                                wm l2 = wm.l(w29Var2.b, 2, document);
                                l2.b(w29Var2);
                                hashMap.put(str6, l2);
                            }
                            if (!str6.startsWith("c:")) {
                                str6 = str6.replace("️", "");
                            }
                            ArrayList arrayList10 = w29Var2.J;
                            int indexOf2 = arrayList10.indexOf(str6);
                            if (indexOf2 >= 0) {
                                arrayList10.remove(indexOf2);
                            } else {
                                if (arrayList10.size() >= 6) {
                                    arrayList10.remove(0);
                                }
                                arrayList10.add(str6);
                            }
                            w29Var2.c();
                            w29Var2.i0();
                            g29 g29Var2 = i29Var.h;
                            if (g29Var2 != null) {
                                ArrayList a = g29Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    te4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                for (int i27 = 0; i27 < a.size(); i27++) {
                                    if (i27 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i27));
                                }
                                ye7.t1(g29Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                g29Var2.K = true;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
