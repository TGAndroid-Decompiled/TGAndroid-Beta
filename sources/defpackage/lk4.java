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
public final class lk4 implements me9 {
    public final byte a;
    public final Object b;

    public lk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        qh7 qh7Var;
        boolean z;
        am3 am3Var;
        qh7 qh7Var2;
        long j;
        long j2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        jd jdVar;
        e41 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        lt8 lt8Var;
        TLRPC.Document document;
        o79 o79Var;
        byte b = this.a;
        int i8 = 3;
        String str2 = "";
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                mk4 mk4Var = (mk4) obj;
                lv2 lv2Var = mk4Var.p1;
                ArrayList arrayList2 = ((mk4) mk4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    qh7Var = (qh7) arrayList2.get(i);
                } else {
                    qh7Var = null;
                }
                if (view instanceof py0) {
                    z = ((py0) view).e;
                } else {
                    z = false;
                }
                am3 am3Var2 = (am3) ((ii2) lv2Var.b).b;
                ArrayList arrayList3 = am3Var2.K2;
                ArrayList y0 = mk4.y0(am3Var2, qh7Var, arrayList3, true, false);
                if (!z) {
                    if (qh7Var != null) {
                        i2 = qh7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > am3Var2.getMessagesController().n4.l1.f() && !am3Var2.getUserConfig().p()) || size > am3Var2.getMessagesController().n4.m1.f()) {
                        Context context = am3Var2.fragmentView.getContext();
                        i3 = ((e) am3Var2).currentAccount;
                        am3Var2.showDialog(new da6(4, i3, null, context, am3Var2));
                        mk4Var.dismiss();
                        return;
                    }
                }
                if (qh7Var != null) {
                    LongSparseIntArray longSparseIntArray = qh7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            qh7Var.i.add((Long) arrayList3.get(i10));
                            qh7Var.h.remove(arrayList3.get(i10));
                        }
                        qh7 qh7Var3 = qh7Var;
                        yi4.A0(qh7Var3, qh7Var.g, qh7Var.b, qh7Var.c, qh7Var.n, qh7Var.m, qh7Var.h, qh7Var.i, longSparseIntArray, false, false, true, true, false, am3Var2, null);
                        if (arrayList3.size() == 1) {
                            j2 = ((Long) arrayList3.get(0)).longValue();
                        } else {
                            j2 = 0;
                        }
                        UndoView w3 = am3Var2.w3();
                        if (w3 != null) {
                            w3.k(j2, 21, Integer.valueOf(arrayList3.size()), qh7Var3, null, null);
                        }
                        am3Var = am3Var2;
                    } else {
                        if (!y0.isEmpty()) {
                            for (int i11 = 0; i11 < y0.size(); i11++) {
                                qh7Var.i.remove(y0.get(i11));
                            }
                            qh7Var.h.addAll(y0);
                            qh7Var2 = qh7Var;
                            yi4.A0(qh7Var2, qh7Var.g, qh7Var.b, qh7Var.c, qh7Var.n, qh7Var.m, qh7Var.h, qh7Var.i, longSparseIntArray, false, false, true, true, false, am3Var2, null);
                        } else {
                            qh7Var2 = qh7Var;
                        }
                        am3Var = am3Var2;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        } else {
                            j = 0;
                        }
                        UndoView w32 = am3Var.w3();
                        if (w32 != null) {
                            w32.k(j, 20, Integer.valueOf(y0.size()), qh7Var2, null, null);
                        }
                    }
                } else {
                    am3Var = am3Var2;
                    am3Var.presentFragment(new yi4(null, y0));
                }
                am3Var.A3(true);
                mk4Var.dismiss();
                return;
            case 1:
                so4 so4Var = (so4) obj;
                Runnable runnable = ((ko4) so4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    so4Var.c(false);
                    return;
                }
                return;
            case 2:
                xq4 xq4Var = (xq4) obj;
                ArrayList arrayList4 = xq4Var.X1;
                ArrayList arrayList5 = xq4Var.Z1;
                if ((view instanceof mi5) && (i4 = (i - 1) - xq4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = fi3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (xq4Var.Y1.contains(Long.valueOf(n))) {
                            int i12 = -xq4Var.t2;
                            xq4Var.t2 = i12;
                            am.D3(i12, view, null);
                            gy0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = xq4Var.n1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (ve2.V(M02)) {
                                    M0 = jh6.M0(2131750630, null);
                                } else {
                                    M0 = jh6.M0(2131750631, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (xq4Var.u2 != n || System.currentTimeMillis() - xq4Var.v2 > 1500) {
                                xq4Var.u2 = n;
                                xq4Var.v2 = System.currentTimeMillis();
                                e41 g = new m41(xq4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((mi5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((mi5) view).c(true, true);
                    }
                    xq4Var.X0(true);
                    xq4Var.Y0();
                    xq4Var.T0(false);
                    return;
                }
                return;
            case 3:
                g05 g05Var = (g05) obj;
                ArrayList arrayList7 = g05Var.j1;
                HashSet hashSet = g05Var.k1;
                if (!g05Var.K1 && !(view instanceof b05)) {
                    if (i == 0) {
                        if (g05Var.n1 == Integer.MAX_VALUE) {
                            boolean y02 = g05Var.y0();
                            int size2 = arrayList7.size();
                            while (i9 < size2) {
                                Object obj2 = arrayList7.get(i9);
                                i9++;
                                Long valueOf = Long.valueOf(((c05) obj2).a);
                                if (y02) {
                                    hashSet.remove(valueOf);
                                } else {
                                    hashSet.add(valueOf);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        c05 c05Var = (c05) arrayList7.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(c05Var.a))) {
                            if (hashSet.size() >= g05Var.n1) {
                                am.D3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = g05Var.o1;
                                if (str3 != null && (jdVar = g05Var.E1) != null) {
                                    new m41(jdVar, g05Var.H0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(c05Var.a));
                        }
                    }
                    g05Var.C0();
                    return;
                }
                return;
            case 4:
                oi5 oi5Var = (oi5) obj;
                if (oi5Var.getParentActivity() != null) {
                    if (i != oi5Var.n && i != 0) {
                        if (i == oi5Var.s) {
                            if (oi5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", oi5Var.f.link);
                                    oi5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, jh6.M0(2131748840, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == oi5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oi5Var.getParentActivity());
                            alertDialog$Builder.a.U = jh6.M0(2131745681, null);
                            alertDialog$Builder.a.S = jh6.M0(2131745678, null);
                            alertDialog$Builder.j(jh6.M0(2131745679, null), new c35(oi5Var, (byte) 10));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            oi5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (oi5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", oi5Var.f.link));
                            m41.j(oi5Var).j();
                            return;
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ((zi5) obj).g0(i, view);
                return;
            case 6:
                ej5 ej5Var = (ej5) obj;
                if (i == ej5Var.Y1) {
                    ej5Var.W1.a.V0(true);
                    ej5Var.dismiss();
                    return;
                } else if (view instanceof ip6) {
                    ip6 ip6Var = (ip6) view;
                    if (!ej5Var.V1.contains(Long.valueOf(ip6Var.getUserId()))) {
                        ej5Var.W1.a.Z0(ip6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                ((ux5) obj).f0(i, view);
                return;
            case 8:
                vj8 vj8Var = (vj8) obj;
                c38 c38Var = (c38) c38.a().get(i);
                vj8Var.U0.setTypeface(c38Var.a);
                le8 e3 = le8.e(vj8Var.p1);
                String str4 = c38Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                p64 p64Var = vj8Var.s0;
                if (p64Var instanceof bub) {
                    ((bub) p64Var).setTypeface(c38Var);
                }
                vj8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).j0(i, view);
                return;
            case 10:
                da6 da6Var = (da6) obj;
                HashSet hashSet2 = da6Var.p2;
                if (view instanceof mb) {
                    mb mbVar = (mb) view;
                    TLRPC.Chat currentChannel = mbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    mbVar.r.a(hashSet2.contains(currentChannel), true);
                    da6Var.q1();
                    return;
                } else if (view instanceof mi5) {
                    if (da6Var.P1 || ((i5 = da6Var.Y1) != 11 && i5 != 34)) {
                        mi5 mi5Var = (mi5) view;
                        Object object = mi5Var.getObject();
                        if (mi5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j3 = ((TLRPC.User) object).id;
                                int i14 = -da6Var.L2;
                                da6Var.L2 = i14;
                                am.D3(i14, mi5Var, null);
                                gy0.APP_ERROR.a();
                                if (j3 >= 0) {
                                    str2 = rjc.l(li7.s1(da6Var.a).X1(Long.valueOf(j3)));
                                }
                                boolean N3 = li7.s1(da6Var.a).N3();
                                ViewGroup viewGroup = da6Var.b;
                                if (N3) {
                                    K = new m41((FrameLayout) viewGroup, da6Var.H0).Q(2131624214, 36, am.V2(jh6.a0(null, null, 2131743334, str2)));
                                } else {
                                    K = new m41((FrameLayout) viewGroup, da6Var.H0).K(2131624214, am.V2(jh6.a0(null, null, 2131743334, str2)), jh6.M0(2131743333, null), new n96(da6Var, (byte) 0));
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
                        mi5Var.c(hashSet2.contains(object), true);
                        da6Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 11:
            case 12:
                ((a67) obj).h(view);
                return;
            case 13:
                ((dc7) obj).onBackPressed();
                return;
            case 14:
                nc7 nc7Var = (nc7) obj;
                int i15 = nc7Var.J;
                if (i >= i15 && i < nc7Var.K) {
                    ca7 ca7Var = (ca7) nc7Var.y.get(i - i15);
                    if (ca7Var.x4()) {
                        if (!nc7Var.e0(ca7Var)) {
                            nc7Var.getOrCreateStoryViewer().J(nc7Var.getParentActivity(), ca7Var.l, ueb.a(nc7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = ca7.B0(ca7Var.k);
                    Bundle bundle = new Bundle();
                    if (fi3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", ca7Var.f1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (nc7Var.getMessagesController().C(bundle, nc7Var, null, null)) {
                        nc7Var.presentFragment(new hw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                m28 m28Var = (m28) obj;
                m28Var.k3.accept(Integer.valueOf(m28Var.j3.b(i)));
                le8 le8Var = m28Var.j3;
                le8Var.c.put(Integer.valueOf(le8Var.f), Integer.valueOf(le8Var.b(i)));
                le8Var.e = true;
                return;
            case 16:
                fjb fjbVar = (fjb) obj;
                c38 c38Var2 = (c38) c38.a().get(i);
                fjbVar.L0.setTypeface(c38Var2.a);
                le8 e4 = le8.e(fjbVar.f1);
                String str5 = c38Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                p64 p64Var2 = fjbVar.j0;
                if (p64Var2 instanceof bub) {
                    ((bub) p64Var2).setTypeface(c38Var2);
                }
                fjbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).t0(i, view);
                return;
            case 18:
                rb8 rb8Var = (rb8) obj;
                rb8Var.a(i, true);
                db8 db8Var = rb8Var.h;
                if (db8Var != null) {
                    db8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                vg8 vg8Var = (vg8) obj;
                ArrayList arrayList8 = vg8Var.n;
                ArrayList arrayList9 = vg8Var.f;
                lt6 lt6Var = vg8Var.K;
                if (lt6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    arrayList = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str6 = (String) arrayList8.get(i);
                            ug8 ug8Var = vg8Var.u0;
                            if (ug8Var != null) {
                                ug8Var.s(str6);
                                return;
                            }
                            vg8Var.Q.getSearchField().setText(str6);
                            vg8Var.Q.getSearchField().setSelection(str6.length());
                            vg8Var.h0(vg8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vg8Var.getParentActivity());
                            alertDialog$Builder2.a.S = jh6.M0(2131752015, null);
                            alertDialog$Builder2.a.U = jh6.M0(2131752020, null);
                            alertDialog$Builder2.j(jh6.M0(2131752058, null), new og8(vg8Var, (byte) 0));
                            alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                            ce ceVar = alertDialog$Builder2.a;
                            vg8Var.showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    sw4 sw4Var = lt6Var.f;
                    if (sw4Var != null) {
                        arrayList = new lx4(Collections.EMPTY_LIST, sw4Var.e, lt6Var.g);
                    } else {
                        arrayList = new ArrayList(lt6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = vg8Var.Q;
                    if (t7Var != null) {
                        am.w1(t7Var.getSearchField());
                    }
                    if (vg8Var.Z) {
                        vg8Var.g0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = vg8Var.U;
                    if (b2 != 1 && b2 != 3) {
                        if (b2 != 2) {
                            if (b2 == 10) {
                                i6 = 10;
                            } else if (vg8Var.V == null) {
                                i8 = 4;
                            } else {
                                i6 = 0;
                            }
                        }
                        i6 = i8;
                    } else {
                        i6 = 1;
                    }
                    PhotoViewer.r0().T1(null, vg8Var, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    int i16 = vg8Var.I;
                    boolean z5 = vg8Var.J;
                    r0.h = i16;
                    r0.n = z5;
                    PhotoViewer.r0().o1(arrayList, i, i6, vg8Var.m0, vg8Var.y0, vg8Var.V);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof ot6) {
                        ((ot6) obj3).s = photoViewer.l0();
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
                np8 np8Var = (np8) obj;
                boolean[] zArr = np8Var.x;
                if (i == np8Var.p0) {
                    np8Var.i0();
                    return;
                } else if (view instanceof ftb) {
                    ftb ftbVar = (ftb) view;
                    boolean z6 = np8Var.M;
                    jnb jnbVar = np8Var.R;
                    if (jnbVar != null) {
                        jnbVar.f();
                    }
                    if (np8Var.J) {
                        int i17 = -np8Var.P;
                        np8Var.P = i17;
                        am.D3(i17, ftbVar, null);
                        gy0.APP_ERROR.a();
                        return;
                    }
                    if (i == np8Var.s0) {
                        z2 = !np8Var.H;
                        np8Var.H = z2;
                    } else {
                        int i18 = np8Var.v0;
                        if (i == i18) {
                            z2 = !np8Var.I;
                            np8Var.I = z2;
                        } else {
                            if (i == np8Var.w0) {
                                z3 = !np8Var.K;
                                np8Var.K = z3;
                                np8Var.w0();
                                int i19 = np8Var.v0;
                                if (i19 >= 0 && i18 < 0) {
                                    np8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    np8Var.b.r(i18);
                                }
                            } else if (i == np8Var.t0) {
                                boolean z7 = np8Var.L;
                                z3 = !z7;
                                np8Var.L = z3;
                                if (!z7 && np8Var.M) {
                                    int i20 = np8Var.k0;
                                    np8Var.M = false;
                                    np8Var.w0();
                                    zf9 L = np8Var.c.L(np8Var.u0);
                                    if (L != null) {
                                        ((ftb) L.a).setChecked(false);
                                    } else {
                                        np8Var.b.g(np8Var.u0);
                                    }
                                    np8Var.b.q(i20, 2);
                                }
                            } else if (np8Var.O == 0) {
                                z2 = !np8Var.M;
                                np8Var.M = z2;
                                int i21 = np8Var.k0;
                                np8Var.w0();
                                boolean z8 = np8Var.M;
                                lp8 lp8Var = np8Var.b;
                                if (z8) {
                                    lp8Var.p(np8Var.k0, 2);
                                } else {
                                    lp8Var.q(i21, 2);
                                }
                                if (np8Var.M && np8Var.L) {
                                    np8Var.L = false;
                                    zf9 L2 = np8Var.c.L(np8Var.t0);
                                    if (L2 != null) {
                                        ((ftb) L2.a).setChecked(false);
                                    } else {
                                        np8Var.b.g(np8Var.t0);
                                    }
                                }
                                if (np8Var.M) {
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
                    if (np8Var.N && !np8Var.M) {
                        np8Var.c.getChildCount();
                        np8Var.h.a();
                    }
                    for (int i23 = np8Var.o0; i23 < np8Var.o0 + np8Var.E; i23++) {
                        zf9 L3 = np8Var.c.L(i23);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof qp8) {
                                qp8 qp8Var = (qp8) view2;
                                qp8Var.n(np8Var.M, true);
                                qp8Var.r.a(zArr[i23 - np8Var.o0], z6);
                                if (qp8Var.getTop() > am.M(40.0f) && i == np8Var.u0 && !np8Var.N) {
                                    np8Var.h.c(qp8Var.getCheckBox());
                                    np8Var.N = true;
                                }
                            }
                        }
                    }
                    ftbVar.setChecked(z2);
                    np8Var.l0();
                    return;
                } else {
                    return;
                }
            case 22:
                ((PremiumPreviewFragment) obj).u0(i, view);
                return;
            case 23:
                jt8 jt8Var = (jt8) obj;
                PremiumPreviewFragment premiumPreviewFragment = jt8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                gt8 gt8Var = jt8Var.e;
                if (view.isEnabled() && (view instanceof xt8)) {
                    xt8 xt8Var = (xt8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(xt8Var.getTier());
                    premiumPreviewFragment.z0(true);
                    xt8Var.c(true, true);
                    for (int i24 = 0; i24 < gt8Var.getChildCount(); i24++) {
                        View childAt = gt8Var.getChildAt(i24);
                        if (childAt instanceof xt8) {
                            xt8 xt8Var2 = (xt8) childAt;
                            if (xt8Var2.getTier() != xt8Var.getTier()) {
                                xt8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < gt8Var.getHiddenChildCount(); i25++) {
                        View X = gt8Var.X(i25);
                        if (X instanceof xt8) {
                            xt8 xt8Var3 = (xt8) X;
                            if (xt8Var3.getTier() != xt8Var.getTier()) {
                                xt8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < gt8Var.getCachedChildCount(); i26++) {
                        View Q = gt8Var.Q(i26);
                        if (Q instanceof xt8) {
                            xt8 xt8Var4 = (xt8) Q;
                            if (xt8Var4.getTier() != xt8Var.getTier()) {
                                xt8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < gt8Var.getAttachedScrapChildCount(); i27++) {
                        View P = gt8Var.P(i27);
                        if (P instanceof xt8) {
                            xt8 xt8Var5 = (xt8) P;
                            if (xt8Var5.getTier() != xt8Var.getTier()) {
                                xt8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((lt8Var = premiumPreviewFragment.f) == null || lt8Var.a.months >= ((lt8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z4 = false;
                    }
                    am.U3(frameLayout, z4);
                    return;
                }
                return;
            case 24:
                is8 is8Var = (is8) obj;
                if (view != null) {
                    is8Var.G1(view, true);
                    is8Var.m3 = false;
                    is8Var.A0(0, view.getTop() - ((is8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), am.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).I0(i, view);
                return;
            case 26:
                ov8 ov8Var = (ov8) obj;
                boolean z10 = ov8Var.E;
                if (i == ov8Var.x) {
                    ce ceVar2 = ck.L(ov8Var.getParentActivity(), jh6.M0(2131747571, null), jh6.M0(2131747572, null), jh6.M0(2131751557, null), new km6(ov8Var, (byte) 17), null).a;
                    ceVar2.show();
                    ceVar2.i();
                    return;
                } else if (i == ov8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new ji3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        am3 am3Var3 = new am3(bundle2);
                        eVar2.a = am3Var3;
                        am3Var3.E2 = new gi3(eVar2);
                        am3Var3.onFragmentCreate();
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
                        contactsActivity.V = new gi3(eVar2);
                        contactsActivity.onFragmentCreate();
                        ov8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle k = ku2.k("isNeverShare", true);
                    if (z10) {
                        k.putInt("chatAddType", 2);
                    }
                    ei5 ei5Var = new ei5(k);
                    ei5Var.x = new lv8(ov8Var);
                    ov8Var.presentFragment(ei5Var);
                    return;
                } else if (i >= ov8Var.r && i < ov8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", ov8Var.getMessagesController().z0.keyAt(i - ov8Var.r));
                        ov8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 27:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).K2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).h0(i, view);
                return;
            default:
                n79 n79Var = (n79) obj;
                if ((view instanceof w69) && (document = ((w69) view).e) != null) {
                    long j4 = document.id;
                    if (j4 != 0) {
                        r79 r79Var = n79Var.a;
                        if (r79Var.d != null) {
                            if (!r79Var.getUserConfig().p() && ((o79Var = r79Var.h) == null || !o79Var.I.contains(Long.valueOf(j4)))) {
                                f89 f89Var = r79Var.d;
                                f89Var.getClass();
                                f89Var.d1(0, jh6.M0(2131746133, null), jh6.M0(2131746131, null));
                                f89Var.i0();
                                return;
                            }
                            f89 f89Var2 = r79Var.d;
                            f89Var2.getClass();
                            String str7 = "c:" + j4;
                            HashMap hashMap = f89Var2.K;
                            if (!hashMap.containsKey(str7)) {
                                pm l = pm.l(f89Var2.b, 2, document);
                                l.b(f89Var2);
                                hashMap.put(str7, l);
                            }
                            if (!str7.startsWith("c:")) {
                                str7 = str7.replace("️", "");
                            }
                            ArrayList arrayList11 = f89Var2.J;
                            int indexOf2 = arrayList11.indexOf(str7);
                            if (indexOf2 >= 0) {
                                arrayList11.remove(indexOf2);
                            } else {
                                if (arrayList11.size() >= 6) {
                                    arrayList11.remove(0);
                                }
                                arrayList11.add(str7);
                            }
                            f89Var2.c();
                            f89Var2.i0();
                            o79 o79Var2 = r79Var.h;
                            if (o79Var2 != null) {
                                ArrayList a = o79Var2.a();
                                a.remove(Long.valueOf(j4));
                                a.add(0, Long.valueOf(j4));
                                while (a.size() > 21) {
                                    ah4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                while (i9 < a.size()) {
                                    if (i9 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i9));
                                    i9++;
                                }
                                li7.s1(o79Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                o79Var2.K = true;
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
