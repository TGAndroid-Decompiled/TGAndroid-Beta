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
public final class uo4 implements co9 {
    public final byte a;
    public final Object b;

    public uo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void e(int i, View view) {
        qp7 qp7Var;
        boolean z;
        qp7 qp7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        me meVar;
        String str2;
        q51 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        t29 t29Var;
        byte b = this.a;
        int i8 = 3;
        long j = 0;
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                op4 op4Var = (op4) obj;
                if (view instanceof rxa) {
                    op4Var.e(i, view, ((rxa) view).getMessage(), 0);
                    return;
                } else if (view instanceof uxa) {
                    op4Var.e(i, view, ((uxa) view).getMessage(), 0);
                    return;
                } else if (view instanceof nxa) {
                    op4Var.e(i, view, ((nxa) view).getMessage(), 0);
                    return;
                } else if (view instanceof l13) {
                    op4Var.e(i, view, ((l13) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof vl3) {
                    op4Var.e(i, view, ((vl3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
            case 1:
                qp4 qp4Var = (qp4) obj;
                oq2 oq2Var = qp4Var.s1;
                ArrayList arrayList2 = ((qp4) qp4Var.m1.e).t1;
                if (i < arrayList2.size()) {
                    qp7Var = (qp7) arrayList2.get(i);
                } else {
                    qp7Var = null;
                }
                if (view instanceof xz0) {
                    z = ((xz0) view).e;
                } else {
                    z = false;
                }
                zp3 zp3Var = (zp3) ((sk2) oq2Var.b).b;
                ArrayList arrayList3 = zp3Var.N2;
                ArrayList z0 = qp4.z0(zp3Var, qp7Var, arrayList3, true, false);
                if (!z) {
                    if (qp7Var != null) {
                        i2 = qp7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = z0.size() + i2;
                    if ((size > zp3Var.getMessagesController().r4.s1.f() && !zp3Var.getUserConfig().p()) || size > zp3Var.getMessagesController().r4.t1.f()) {
                        Context context = zp3Var.fragmentView.getContext();
                        i3 = ((e) zp3Var).currentAccount;
                        zp3Var.showDialog(new kh6(4, i3, null, context, zp3Var));
                        qp4Var.dismiss();
                        return;
                    }
                }
                if (qp7Var != null) {
                    LongSparseIntArray longSparseIntArray = qp7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            qp7Var.i.add((Long) arrayList3.get(i10));
                            qp7Var.h.remove(arrayList3.get(i10));
                        }
                        qp7 qp7Var3 = qp7Var;
                        zn4.H0(qp7Var3, qp7Var.g, qp7Var.b, qp7Var.c, qp7Var.n, qp7Var.m, qp7Var.h, qp7Var.i, longSparseIntArray, false, false, true, true, false, zp3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView D3 = zp3Var.D3();
                        if (D3 != null) {
                            D3.k(j2, 21, Integer.valueOf(arrayList3.size()), qp7Var3, null, null);
                        }
                        zp3Var = zp3Var;
                    } else {
                        qp7 qp7Var4 = qp7Var;
                        if (!z0.isEmpty()) {
                            for (int i11 = 0; i11 < z0.size(); i11++) {
                                qp7Var4.i.remove(z0.get(i11));
                            }
                            qp7Var4.h.addAll(z0);
                            qp7Var2 = qp7Var4;
                            zn4.H0(qp7Var2, qp7Var4.g, qp7Var4.b, qp7Var4.c, qp7Var4.n, qp7Var4.m, qp7Var4.h, qp7Var4.i, longSparseIntArray, false, false, true, true, false, zp3Var, null);
                        } else {
                            qp7Var2 = qp7Var4;
                        }
                        zp3Var = zp3Var;
                        if (z0.size() == 1) {
                            j = ((Long) z0.get(0)).longValue();
                        }
                        long j3 = j;
                        qp7 qp7Var5 = qp7Var2;
                        UndoView D32 = zp3Var.D3();
                        if (D32 != null) {
                            D32.k(j3, 20, Integer.valueOf(z0.size()), qp7Var5, null, null);
                        }
                    }
                } else {
                    zp3Var.presentFragment(new zn4(null, z0));
                }
                zp3Var.H3(true);
                qp4Var.dismiss();
                return;
            case 2:
                au4 au4Var = (au4) obj;
                Runnable runnable = ((st4) au4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    au4Var.c(false);
                    return;
                }
                return;
            case 3:
                hw4 hw4Var = (hw4) obj;
                ArrayList arrayList4 = hw4Var.a2;
                ArrayList arrayList5 = hw4Var.c2;
                if ((view instanceof dp5) && (i4 = (i - 1) - hw4Var.l2) >= 0 && i4 < arrayList4.size()) {
                    long n = dm3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (hw4Var.b2.contains(Long.valueOf(n))) {
                            int i12 = -hw4Var.w2;
                            hw4Var.w2 = i12;
                            an.F3(i12, view, null);
                            oz0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = hw4Var.q1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                                if (yg2.V(O0)) {
                                    M0 = qo6.M0(2131750594, null);
                                } else {
                                    M0 = qo6.M0(2131750595, null);
                                }
                                arrayList6.add(O0);
                                str = M0;
                            }
                            if (hw4Var.x2 != n || System.currentTimeMillis() - hw4Var.y2 > 1500) {
                                hw4Var.x2 = n;
                                hw4Var.y2 = System.currentTimeMillis();
                                q51 g = new x51(hw4Var.e2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((dp5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((dp5) view).c(true, true);
                    }
                    hw4Var.Y0(true);
                    hw4Var.Z0();
                    hw4Var.U0(false);
                    return;
                }
                return;
            case 4:
                d65 d65Var = (d65) obj;
                byte b2 = d65Var.k1;
                ArrayList arrayList7 = d65Var.l1;
                ArrayList arrayList8 = d65Var.m1;
                HashSet hashSet = d65Var.n1;
                if (!d65Var.Q1 && !(view instanceof y55)) {
                    if (i == 0) {
                        if (b2 == 0 || d65Var.o1 == Integer.MAX_VALUE) {
                            if (b2 == 0) {
                                d65Var.T1 = (!hashSet.isEmpty() || d65Var.T1) ? false : false;
                                hashSet.clear();
                            } else {
                                boolean z02 = d65Var.z0();
                                int size2 = arrayList8.size();
                                while (i9 < size2) {
                                    Object obj2 = arrayList8.get(i9);
                                    i9++;
                                    Long valueOf = Long.valueOf(((z55) obj2).a);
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
                        d65Var.T1 = false;
                        z55 z55Var = (z55) arrayList8.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(z55Var.a))) {
                            if (hashSet.size() >= d65Var.o1) {
                                an.F3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = d65Var.p1;
                                if (str3 != null && (meVar = d65Var.K1) != null) {
                                    new x51(meVar, d65Var.K0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(z55Var.a));
                            if (b2 == 0 && arrayList7.size() > 1 && hashSet.size() == arrayList7.size()) {
                                hashSet.clear();
                            }
                        }
                    }
                    d65Var.C0();
                    return;
                }
                return;
            case 5:
                fp5 fp5Var = (fp5) obj;
                if (fp5Var.getParentActivity() != null) {
                    if (i != fp5Var.n && i != 0) {
                        if (i == fp5Var.s) {
                            if (fp5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", fp5Var.f.link);
                                    fp5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, qo6.M0(2131748752, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == fp5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fp5Var.getParentActivity());
                            alertDialog$Builder.a.X = qo6.M0(2131745587, null);
                            alertDialog$Builder.a.V = qo6.M0(2131745584, null);
                            alertDialog$Builder.j(qo6.M0(2131745585, null), new t55(fp5Var, (byte) 13));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            fp5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (fp5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fp5Var.f.link));
                            x51.j(fp5Var).j();
                            return;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                ((pp5) obj).n0(i, view);
                return;
            case 7:
                up5 up5Var = (up5) obj;
                if (i == up5Var.b2) {
                    up5Var.Z1.a.W0(true);
                    up5Var.dismiss();
                    return;
                } else if (view instanceof sw6) {
                    sw6 sw6Var = (sw6) view;
                    if (!up5Var.Y1.contains(Long.valueOf(sw6Var.getUserId()))) {
                        up5Var.Z1.a.a1(sw6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                ((y46) obj).m0(i, view);
                return;
            case 9:
                bt8 bt8Var = (bt8) obj;
                jc8 jc8Var = (jc8) jc8.a().get(i);
                bt8Var.Y0.setTypeface(jc8Var.a);
                rn8 e3 = rn8.e(bt8Var.u1);
                String str4 = jc8Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                db4 db4Var = bt8Var.w0;
                if (db4Var instanceof hpd) {
                    ((hpd) db4Var).setTypeface(jc8Var);
                }
                bt8Var.w0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).q0(i, view);
                return;
            case 11:
                kh6 kh6Var = (kh6) obj;
                HashSet hashSet2 = kh6Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    kh6Var.r1();
                    return;
                } else if (view instanceof dp5) {
                    if (kh6Var.S1 || ((i5 = kh6Var.b2) != 11 && i5 != 34)) {
                        dp5 dp5Var = (dp5) view;
                        Object object = dp5Var.getObject();
                        if (dp5Var.S) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i14 = -kh6Var.O2;
                                kh6Var.O2 = i14;
                                an.F3(i14, dp5Var, null);
                                oz0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = zfe.l(kq7.w1(kh6Var.a).b2(Long.valueOf(j4)));
                                } else {
                                    str2 = "";
                                }
                                boolean T3 = kq7.w1(kh6Var.a).T3();
                                ViewGroup viewGroup = kh6Var.b;
                                if (T3) {
                                    K = new x51((FrameLayout) viewGroup, kh6Var.K0).Q(2131624228, 36, an.X2(qo6.a0(null, null, 2131743209, str2)));
                                } else {
                                    K = new x51((FrameLayout) viewGroup, kh6Var.K0).K(2131624228, an.X2(qo6.a0(null, null, 2131743209, str2)), qo6.M0(2131743208, null), new ug6(kh6Var, (byte) 0));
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
                        dp5Var.c(hashSet2.contains(object), true);
                        kh6Var.r1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 12:
            case 13:
                ((wd7) obj).h(view);
                return;
            case 14:
                ((vj7) obj).onBackPressed();
                return;
            case 15:
                gk7 gk7Var = (gk7) obj;
                int i15 = gk7Var.M;
                if (i >= i15 && i < gk7Var.N) {
                    vh7 vh7Var = (vh7) gk7Var.y.get(i - i15);
                    if (vh7Var.I4()) {
                        if (!gk7Var.l0(vh7Var)) {
                            gk7Var.getOrCreateStoryViewer().J(gk7Var.getParentActivity(), vh7Var.l, vpb.a(gk7Var.f));
                            return;
                        }
                        return;
                    }
                    long E0 = vh7.E0(vh7Var.k);
                    Bundle bundle = new Bundle();
                    if (dm3.D(E0)) {
                        bundle.putLong("user_id", E0);
                    } else {
                        bundle.putLong("chat_id", -E0);
                    }
                    bundle.putInt("message_id", vh7Var.i1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (gk7Var.getMessagesController().C(bundle, gk7Var, null, null)) {
                        gk7Var.presentFragment(new rx1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 16:
                tb8 tb8Var = (tb8) obj;
                tb8Var.m3.accept(Integer.valueOf(tb8Var.l3.b(i)));
                rn8 rn8Var = tb8Var.l3;
                rn8Var.c.put(Integer.valueOf(rn8Var.f), Integer.valueOf(rn8Var.b(i)));
                rn8Var.e = true;
                return;
            case 17:
                qub qubVar = (qub) obj;
                jc8 jc8Var2 = (jc8) jc8.a().get(i);
                qubVar.P0.setTypeface(jc8Var2.a);
                rn8 e4 = rn8.e(qubVar.l1);
                String str5 = jc8Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                db4 db4Var2 = qubVar.n0;
                if (db4Var2 instanceof hpd) {
                    ((hpd) db4Var2).setTypeface(jc8Var2);
                }
                qubVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                xk8 xk8Var = (xk8) obj;
                xk8Var.a(i, true);
                jk8 jk8Var = xk8Var.h;
                if (jk8Var != null) {
                    jk8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                bq8 bq8Var = (bq8) obj;
                ArrayList arrayList9 = bq8Var.n;
                ArrayList arrayList10 = bq8Var.f;
                j17 j17Var = bq8Var.N;
                if (j17Var == null) {
                    boolean isEmpty = arrayList10.isEmpty();
                    arrayList = arrayList10;
                    if (isEmpty) {
                        if (i < arrayList9.size()) {
                            String str6 = (String) arrayList9.get(i);
                            aq8 aq8Var = bq8Var.x0;
                            if (aq8Var != null) {
                                aq8Var.i(str6);
                                return;
                            }
                            bq8Var.T.getSearchField().setText(str6);
                            bq8Var.T.getSearchField().setSelection(str6.length());
                            bq8Var.o0(bq8Var.T.getSearchField());
                            return;
                        } else if (i == arrayList9.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bq8Var.getParentActivity());
                            alertDialog$Builder2.a.V = qo6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = qo6.M0(2131751984, null);
                            alertDialog$Builder2.j(qo6.M0(2131752022, null), new tp8(bq8Var, (byte) 0));
                            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                            df dfVar = alertDialog$Builder2.a;
                            bq8Var.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    l25 l25Var = j17Var.f;
                    if (l25Var != null) {
                        arrayList = new d35(Collections.EMPTY_LIST, l25Var.e, j17Var.g);
                    } else {
                        arrayList = new ArrayList(j17Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = bq8Var.T;
                    if (t7Var != null) {
                        an.x1(t7Var.getSearchField());
                    }
                    if (bq8Var.c0) {
                        bq8Var.n0(view, arrayList.get(i));
                        return;
                    }
                    byte b3 = bq8Var.X;
                    if (b3 != 1 && b3 != 3) {
                        if (b3 != 2) {
                            i8 = 10;
                            if (b3 != 10) {
                                if (bq8Var.Y == null) {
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
                    PhotoViewer.s0().U1(null, bq8Var, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    int i16 = bq8Var.L;
                    boolean z5 = bq8Var.M;
                    s0.h = i16;
                    s0.n = z5;
                    PhotoViewer.s0().p1(arrayList, i, i6, bq8Var.p0, bq8Var.B0, bq8Var.Y);
                    return;
                }
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i7 = photoViewer.R4) >= 0 && i7 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof m17) {
                        ((m17) obj3).s = photoViewer.m0();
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
                sy8 sy8Var = (sy8) obj;
                boolean[] zArr = sy8Var.x;
                if (i == sy8Var.s0) {
                    sy8Var.p0();
                    return;
                } else if (view instanceof lod) {
                    lod lodVar = (lod) view;
                    boolean z6 = sy8Var.P;
                    czb czbVar = sy8Var.U;
                    if (czbVar != null) {
                        czbVar.f();
                    }
                    if (sy8Var.M) {
                        int i17 = -sy8Var.S;
                        sy8Var.S = i17;
                        an.F3(i17, lodVar, null);
                        oz0.APP_ERROR.a();
                        return;
                    }
                    if (i == sy8Var.v0) {
                        z2 = !sy8Var.K;
                        sy8Var.K = z2;
                    } else {
                        int i18 = sy8Var.y0;
                        if (i == i18) {
                            z2 = !sy8Var.L;
                            sy8Var.L = z2;
                        } else {
                            if (i == sy8Var.z0) {
                                z3 = !sy8Var.N;
                                sy8Var.N = z3;
                                sy8Var.D0();
                                int i19 = sy8Var.y0;
                                if (i19 >= 0 && i18 < 0) {
                                    sy8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    sy8Var.b.s(i18);
                                }
                            } else if (i == sy8Var.w0) {
                                boolean z7 = sy8Var.O;
                                z3 = !z7;
                                sy8Var.O = z3;
                                if (!z7 && sy8Var.P) {
                                    int i20 = sy8Var.n0;
                                    sy8Var.P = false;
                                    sy8Var.D0();
                                    pp9 N = sy8Var.c.N(sy8Var.x0);
                                    if (N != null) {
                                        ((lod) N.a).setChecked(false);
                                    } else {
                                        sy8Var.b.g(sy8Var.x0);
                                    }
                                    sy8Var.b.q(i20, 2);
                                }
                            } else if (sy8Var.R == 0) {
                                z2 = !sy8Var.P;
                                sy8Var.P = z2;
                                int i21 = sy8Var.n0;
                                sy8Var.D0();
                                boolean z8 = sy8Var.P;
                                qy8 qy8Var = sy8Var.b;
                                if (z8) {
                                    qy8Var.p(sy8Var.n0, 2);
                                } else {
                                    qy8Var.q(i21, 2);
                                }
                                if (sy8Var.P && sy8Var.O) {
                                    sy8Var.O = false;
                                    pp9 N2 = sy8Var.c.N(sy8Var.w0);
                                    if (N2 != null) {
                                        ((lod) N2.a).setChecked(false);
                                    } else {
                                        sy8Var.b.g(sy8Var.w0);
                                    }
                                }
                                if (sy8Var.P) {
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
                    if (sy8Var.Q && !sy8Var.P) {
                        sy8Var.c.getChildCount();
                        sy8Var.h.a();
                    }
                    for (int i23 = sy8Var.r0; i23 < sy8Var.r0 + sy8Var.H; i23++) {
                        pp9 N3 = sy8Var.c.N(i23);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof vy8) {
                                vy8 vy8Var = (vy8) view2;
                                vy8Var.n(sy8Var.P, true);
                                vy8Var.r.a(zArr[i23 - sy8Var.r0], z6);
                                if (vy8Var.getTop() > an.M(40.0f) && i == sy8Var.x0 && !sy8Var.Q) {
                                    sy8Var.h.c(vy8Var.getCheckBox());
                                    sy8Var.Q = true;
                                }
                            }
                        }
                    }
                    lodVar.setChecked(z2);
                    sy8Var.s0();
                    return;
                } else {
                    return;
                }
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                r29 r29Var = (r29) obj;
                PremiumPreviewFragment premiumPreviewFragment = r29Var.n;
                ArrayList arrayList11 = premiumPreviewFragment.d;
                o29 o29Var = r29Var.e;
                if (view.isEnabled() && (view instanceof e39)) {
                    e39 e39Var = (e39) view;
                    premiumPreviewFragment.e = arrayList11.indexOf(e39Var.getTier());
                    premiumPreviewFragment.G0(true);
                    e39Var.c(true, true);
                    for (int i24 = 0; i24 < o29Var.getChildCount(); i24++) {
                        View childAt = o29Var.getChildAt(i24);
                        if (childAt instanceof e39) {
                            e39 e39Var2 = (e39) childAt;
                            if (e39Var2.getTier() != e39Var.getTier()) {
                                e39Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < o29Var.getHiddenChildCount(); i25++) {
                        View Z = o29Var.Z(i25);
                        if (Z instanceof e39) {
                            e39 e39Var3 = (e39) Z;
                            if (e39Var3.getTier() != e39Var.getTier()) {
                                e39Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < o29Var.getCachedChildCount(); i26++) {
                        View S = o29Var.S(i26);
                        if (S instanceof e39) {
                            e39 e39Var4 = (e39) S;
                            if (e39Var4.getTier() != e39Var.getTier()) {
                                e39Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < o29Var.getAttachedScrapChildCount(); i27++) {
                        View R = o29Var.R(i27);
                        if (R instanceof e39) {
                            e39 e39Var5 = (e39) R;
                            if (e39Var5.getTier() != e39Var.getTier()) {
                                e39Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((t29Var = premiumPreviewFragment.f) == null || t29Var.a.months >= ((t29) arrayList11.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        z4 = false;
                    }
                    an.W3(frameLayout, z4);
                    return;
                }
                return;
            case 25:
                q19 q19Var = (q19) obj;
                if (view != null) {
                    q19Var.I1(view, true);
                    q19Var.o3 = false;
                    q19Var.C0(0, view.getTop() - ((q19Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), an.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                u49 u49Var = (u49) obj;
                boolean z10 = u49Var.H;
                if (i == u49Var.x) {
                    df dfVar2 = dl.L(u49Var.getParentActivity(), qo6.M0(2131747478, null), qo6.M0(2131747479, null), qo6.M0(2131751521, null), new w07(u49Var, (byte) 14), null).a;
                    dfVar2.show();
                    dfVar2.i();
                    return;
                } else if (i == u49Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new hm3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        zp3 zp3Var2 = new zp3(bundle2);
                        eVar2.a = zp3Var2;
                        zp3Var2.H2 = new em3(eVar2);
                        zp3Var2.onFragmentCreate();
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
                        contactsActivity.Y = new em3(eVar2);
                        contactsActivity.onFragmentCreate();
                        u49Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle m = sw2.m("isNeverShare", true);
                    if (z10) {
                        m.putInt("chatAddType", 2);
                    }
                    vo5 vo5Var = new vo5(m);
                    vo5Var.x = new s49(u49Var);
                    u49Var.presentFragment(vo5Var);
                    return;
                } else if (i >= u49Var.r && i < u49Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", u49Var.getMessagesController().C0.keyAt(i - u49Var.r));
                        u49Var.presentFragment(new ProfileActivity(bundle4, null));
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
                ((ProxyListActivity) obj).o0(i, view);
                return;
        }
    }
}
