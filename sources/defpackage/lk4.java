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
public final class lk4 implements ve9 {
    public final byte a;
    public final Object b;

    public lk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        di7 di7Var;
        boolean z;
        bm3 bm3Var;
        di7 di7Var2;
        long j;
        long j2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        kd kdVar;
        e41 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        vt8 vt8Var;
        TLRPC.Document document;
        y79 y79Var;
        byte b = this.a;
        int i8 = 3;
        String str2 = "";
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                mk4 mk4Var = (mk4) obj;
                nv2 nv2Var = mk4Var.p1;
                ArrayList arrayList2 = ((mk4) mk4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    di7Var = (di7) arrayList2.get(i);
                } else {
                    di7Var = null;
                }
                if (view instanceof py0) {
                    z = ((py0) view).e;
                } else {
                    z = false;
                }
                bm3 bm3Var2 = (bm3) ((op2) nv2Var.b).b;
                ArrayList arrayList3 = bm3Var2.K2;
                ArrayList y0 = mk4.y0(bm3Var2, di7Var, arrayList3, true, false);
                if (!z) {
                    if (di7Var != null) {
                        i2 = di7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > bm3Var2.getMessagesController().n4.m1.f() && !bm3Var2.getUserConfig().p()) || size > bm3Var2.getMessagesController().n4.n1.f()) {
                        Context context = bm3Var2.fragmentView.getContext();
                        i3 = ((e) bm3Var2).currentAccount;
                        bm3Var2.showDialog(new fa6(4, i3, null, context, bm3Var2));
                        mk4Var.dismiss();
                        return;
                    }
                }
                if (di7Var != null) {
                    LongSparseIntArray longSparseIntArray = di7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            di7Var.i.add((Long) arrayList3.get(i10));
                            di7Var.h.remove(arrayList3.get(i10));
                        }
                        di7 di7Var3 = di7Var;
                        zi4.z0(di7Var3, di7Var.g, di7Var.b, di7Var.c, di7Var.n, di7Var.m, di7Var.h, di7Var.i, longSparseIntArray, false, false, true, true, false, bm3Var2, null);
                        if (arrayList3.size() == 1) {
                            j2 = ((Long) arrayList3.get(0)).longValue();
                        } else {
                            j2 = 0;
                        }
                        UndoView v3 = bm3Var2.v3();
                        if (v3 != null) {
                            v3.k(j2, 21, Integer.valueOf(arrayList3.size()), di7Var3, null, null);
                        }
                        bm3Var = bm3Var2;
                    } else {
                        if (!y0.isEmpty()) {
                            for (int i11 = 0; i11 < y0.size(); i11++) {
                                di7Var.i.remove(y0.get(i11));
                            }
                            di7Var.h.addAll(y0);
                            di7Var2 = di7Var;
                            zi4.z0(di7Var2, di7Var.g, di7Var.b, di7Var.c, di7Var.n, di7Var.m, di7Var.h, di7Var.i, longSparseIntArray, false, false, true, true, false, bm3Var2, null);
                        } else {
                            di7Var2 = di7Var;
                        }
                        bm3Var = bm3Var2;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        } else {
                            j = 0;
                        }
                        UndoView v32 = bm3Var.v3();
                        if (v32 != null) {
                            v32.k(j, 20, Integer.valueOf(y0.size()), di7Var2, null, null);
                        }
                    }
                } else {
                    bm3Var = bm3Var2;
                    bm3Var.presentFragment(new zi4(null, y0));
                }
                bm3Var.z3(true);
                mk4Var.dismiss();
                return;
            case 1:
                uo4 uo4Var = (uo4) obj;
                Runnable runnable = ((lo4) uo4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    uo4Var.c(false);
                    return;
                }
                return;
            case 2:
                zq4 zq4Var = (zq4) obj;
                ArrayList arrayList4 = zq4Var.X1;
                ArrayList arrayList5 = zq4Var.Z1;
                if ((view instanceof ni5) && (i4 = (i - 1) - zq4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = gi3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (zq4Var.Y1.contains(Long.valueOf(n))) {
                            int i12 = -zq4Var.t2;
                            zq4Var.t2 = i12;
                            bm.D3(i12, view, null);
                            gy0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = zq4Var.n1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (we2.V(M02)) {
                                    M0 = kh6.M0(2131750629, null);
                                } else {
                                    M0 = kh6.M0(2131750630, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (zq4Var.u2 != n || System.currentTimeMillis() - zq4Var.v2 > 1500) {
                                zq4Var.u2 = n;
                                zq4Var.v2 = System.currentTimeMillis();
                                e41 g = new m41(zq4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((ni5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((ni5) view).c(true, true);
                    }
                    zq4Var.X0(true);
                    zq4Var.Y0();
                    zq4Var.T0(false);
                    return;
                }
                return;
            case 3:
                g05 g05Var = (g05) obj;
                ArrayList arrayList7 = g05Var.j1;
                HashSet hashSet = g05Var.k1;
                if (!g05Var.J1 && !(view instanceof b05)) {
                    if (i == 0) {
                        if (g05Var.m1 == Integer.MAX_VALUE) {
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
                            if (hashSet.size() >= g05Var.m1) {
                                bm.D3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = g05Var.n1;
                                if (str3 != null && (kdVar = g05Var.D1) != null) {
                                    new m41(kdVar, g05Var.H0).Q(2131623982, 36, str3).j();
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
                pi5 pi5Var = (pi5) obj;
                if (pi5Var.getParentActivity() != null) {
                    if (i != pi5Var.n && i != 0) {
                        if (i == pi5Var.s) {
                            if (pi5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", pi5Var.f.link);
                                    pi5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, kh6.M0(2131748848, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == pi5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pi5Var.getParentActivity());
                            alertDialog$Builder.a.U = kh6.M0(2131745689, null);
                            alertDialog$Builder.a.S = kh6.M0(2131745686, null);
                            alertDialog$Builder.j(kh6.M0(2131745687, null), new c35(pi5Var, (byte) 10));
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            pi5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (pi5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", pi5Var.f.link));
                            m41.j(pi5Var).j();
                            return;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ((aj5) obj).f0(i, view);
                return;
            case 6:
                fj5 fj5Var = (fj5) obj;
                if (i == fj5Var.Y1) {
                    fj5Var.W1.a.V0(true);
                    fj5Var.dismiss();
                    return;
                } else if (view instanceof jp6) {
                    jp6 jp6Var = (jp6) view;
                    if (!fj5Var.V1.contains(Long.valueOf(jp6Var.getUserId()))) {
                        fj5Var.W1.a.Z0(jp6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                ((wx5) obj).e0(i, view);
                return;
            case 8:
                ek8 ek8Var = (ek8) obj;
                o38 o38Var = (o38) o38.a().get(i);
                ek8Var.U0.setTypeface(o38Var.a);
                ue8 e3 = ue8.e(ek8Var.p1);
                String str4 = o38Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                r64 r64Var = ek8Var.s0;
                if (r64Var instanceof gub) {
                    ((gub) r64Var).setTypeface(o38Var);
                }
                ek8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 10:
                fa6 fa6Var = (fa6) obj;
                HashSet hashSet2 = fa6Var.p2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    fa6Var.q1();
                    return;
                } else if (view instanceof ni5) {
                    if (fa6Var.P1 || ((i5 = fa6Var.Y1) != 11 && i5 != 34)) {
                        ni5 ni5Var = (ni5) view;
                        Object object = ni5Var.getObject();
                        if (ni5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j3 = ((TLRPC.User) object).id;
                                int i14 = -fa6Var.L2;
                                fa6Var.L2 = i14;
                                bm.D3(i14, ni5Var, null);
                                gy0.APP_ERROR.a();
                                if (j3 >= 0) {
                                    str2 = bkc.l(xi7.s1(fa6Var.a).X1(Long.valueOf(j3)));
                                }
                                boolean N3 = xi7.s1(fa6Var.a).N3();
                                ViewGroup viewGroup = fa6Var.b;
                                if (N3) {
                                    K = new m41((FrameLayout) viewGroup, fa6Var.H0).Q(2131624214, 36, bm.V2(kh6.a0(null, null, 2131743348, str2)));
                                } else {
                                    K = new m41((FrameLayout) viewGroup, fa6Var.H0).K(2131624214, bm.V2(kh6.a0(null, null, 2131743348, str2)), kh6.M0(2131743347, null), new p96(fa6Var, (byte) 0));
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
                        ni5Var.c(hashSet2.contains(object), true);
                        fa6Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 11:
            case 12:
                ((m67) obj).h(view);
                return;
            case 13:
                ((pc7) obj).onBackPressed();
                return;
            case 14:
                zc7 zc7Var = (zc7) obj;
                int i15 = zc7Var.J;
                if (i >= i15 && i < zc7Var.K) {
                    pa7 pa7Var = (pa7) zc7Var.y.get(i - i15);
                    if (pa7Var.x4()) {
                        if (!zc7Var.d0(pa7Var)) {
                            zc7Var.getOrCreateStoryViewer().J(zc7Var.getParentActivity(), pa7Var.l, zeb.a(zc7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = pa7.B0(pa7Var.k);
                    Bundle bundle = new Bundle();
                    if (gi3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", pa7Var.f1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (zc7Var.getMessagesController().C(bundle, zc7Var, null, null)) {
                        zc7Var.presentFragment(new kw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                y28 y28Var = (y28) obj;
                y28Var.k3.accept(Integer.valueOf(y28Var.j3.b(i)));
                ue8 ue8Var = y28Var.j3;
                ue8Var.c.put(Integer.valueOf(ue8Var.f), Integer.valueOf(ue8Var.b(i)));
                ue8Var.e = true;
                return;
            case 16:
                kjb kjbVar = (kjb) obj;
                o38 o38Var2 = (o38) o38.a().get(i);
                kjbVar.L0.setTypeface(o38Var2.a);
                ue8 e4 = ue8.e(kjbVar.f1);
                String str5 = o38Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                r64 r64Var2 = kjbVar.j0;
                if (r64Var2 instanceof gub) {
                    ((gub) r64Var2).setTypeface(o38Var2);
                }
                kjbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 18:
                ac8 ac8Var = (ac8) obj;
                ac8Var.a(i, true);
                mb8 mb8Var = ac8Var.h;
                if (mb8Var != null) {
                    mb8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                eh8 eh8Var = (eh8) obj;
                ArrayList arrayList8 = eh8Var.n;
                ArrayList arrayList9 = eh8Var.f;
                xt6 xt6Var = eh8Var.K;
                if (xt6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    arrayList = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str6 = (String) arrayList8.get(i);
                            dh8 dh8Var = eh8Var.u0;
                            if (dh8Var != null) {
                                dh8Var.u(str6);
                                return;
                            }
                            eh8Var.Q.getSearchField().setText(str6);
                            eh8Var.Q.getSearchField().setSelection(str6.length());
                            eh8Var.g0(eh8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eh8Var.getParentActivity());
                            alertDialog$Builder2.a.S = kh6.M0(2131752014, null);
                            alertDialog$Builder2.a.U = kh6.M0(2131752019, null);
                            alertDialog$Builder2.j(kh6.M0(2131752057, null), new xg8(eh8Var, (byte) 0));
                            alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                            de deVar = alertDialog$Builder2.a;
                            eh8Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    uw4 uw4Var = xt6Var.f;
                    if (uw4Var != null) {
                        arrayList = new nx4(Collections.EMPTY_LIST, uw4Var.e, xt6Var.g);
                    } else {
                        arrayList = new ArrayList(xt6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = eh8Var.Q;
                    if (t7Var != null) {
                        bm.w1(t7Var.getSearchField());
                    }
                    if (eh8Var.Z) {
                        eh8Var.f0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = eh8Var.U;
                    if (b2 != 1 && b2 != 3) {
                        if (b2 != 2) {
                            if (b2 == 10) {
                                i6 = 10;
                            } else if (eh8Var.V == null) {
                                i8 = 4;
                            } else {
                                i6 = 0;
                            }
                        }
                        i6 = i8;
                    } else {
                        i6 = 1;
                    }
                    PhotoViewer.r0().T1(null, eh8Var, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    int i16 = eh8Var.I;
                    boolean z5 = eh8Var.J;
                    r0.h = i16;
                    r0.n = z5;
                    PhotoViewer.r0().o1(arrayList, i, i6, eh8Var.m0, eh8Var.y0, eh8Var.V);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof au6) {
                        ((au6) obj3).s = photoViewer.l0();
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
                xp8 xp8Var = (xp8) obj;
                boolean[] zArr = xp8Var.x;
                if (i == xp8Var.p0) {
                    xp8Var.h0();
                    return;
                } else if (view instanceof ktb) {
                    ktb ktbVar = (ktb) view;
                    boolean z6 = xp8Var.M;
                    nnb nnbVar = xp8Var.R;
                    if (nnbVar != null) {
                        nnbVar.f();
                    }
                    if (xp8Var.J) {
                        int i17 = -xp8Var.P;
                        xp8Var.P = i17;
                        bm.D3(i17, ktbVar, null);
                        gy0.APP_ERROR.a();
                        return;
                    }
                    if (i == xp8Var.s0) {
                        z2 = !xp8Var.H;
                        xp8Var.H = z2;
                    } else {
                        int i18 = xp8Var.v0;
                        if (i == i18) {
                            z2 = !xp8Var.I;
                            xp8Var.I = z2;
                        } else {
                            if (i == xp8Var.w0) {
                                z3 = !xp8Var.K;
                                xp8Var.K = z3;
                                xp8Var.v0();
                                int i19 = xp8Var.v0;
                                if (i19 >= 0 && i18 < 0) {
                                    xp8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    xp8Var.b.s(i18);
                                }
                            } else if (i == xp8Var.t0) {
                                boolean z7 = xp8Var.L;
                                z3 = !z7;
                                xp8Var.L = z3;
                                if (!z7 && xp8Var.M) {
                                    int i20 = xp8Var.k0;
                                    xp8Var.M = false;
                                    xp8Var.v0();
                                    ig9 L = xp8Var.c.L(xp8Var.u0);
                                    if (L != null) {
                                        ((ktb) L.a).setChecked(false);
                                    } else {
                                        xp8Var.b.g(xp8Var.u0);
                                    }
                                    xp8Var.b.q(i20, 2);
                                }
                            } else if (xp8Var.O == 0) {
                                z2 = !xp8Var.M;
                                xp8Var.M = z2;
                                int i21 = xp8Var.k0;
                                xp8Var.v0();
                                boolean z8 = xp8Var.M;
                                vp8 vp8Var = xp8Var.b;
                                if (z8) {
                                    vp8Var.p(xp8Var.k0, 2);
                                } else {
                                    vp8Var.q(i21, 2);
                                }
                                if (xp8Var.M && xp8Var.L) {
                                    xp8Var.L = false;
                                    ig9 L2 = xp8Var.c.L(xp8Var.t0);
                                    if (L2 != null) {
                                        ((ktb) L2.a).setChecked(false);
                                    } else {
                                        xp8Var.b.g(xp8Var.t0);
                                    }
                                }
                                if (xp8Var.M) {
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
                    if (xp8Var.N && !xp8Var.M) {
                        xp8Var.c.getChildCount();
                        xp8Var.h.a();
                    }
                    for (int i23 = xp8Var.o0; i23 < xp8Var.o0 + xp8Var.E; i23++) {
                        ig9 L3 = xp8Var.c.L(i23);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof aq8) {
                                aq8 aq8Var = (aq8) view2;
                                aq8Var.n(xp8Var.M, true);
                                aq8Var.r.a(zArr[i23 - xp8Var.o0], z6);
                                if (aq8Var.getTop() > bm.M(40.0f) && i == xp8Var.u0 && !xp8Var.N) {
                                    xp8Var.h.c(aq8Var.getCheckBox());
                                    xp8Var.N = true;
                                }
                            }
                        }
                    }
                    ktbVar.setChecked(z2);
                    xp8Var.k0();
                    return;
                } else {
                    return;
                }
            case 22:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 23:
                tt8 tt8Var = (tt8) obj;
                PremiumPreviewFragment premiumPreviewFragment = tt8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                qt8 qt8Var = tt8Var.e;
                if (view.isEnabled() && (view instanceof hu8)) {
                    hu8 hu8Var = (hu8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(hu8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    hu8Var.c(true, true);
                    for (int i24 = 0; i24 < qt8Var.getChildCount(); i24++) {
                        View childAt = qt8Var.getChildAt(i24);
                        if (childAt instanceof hu8) {
                            hu8 hu8Var2 = (hu8) childAt;
                            if (hu8Var2.getTier() != hu8Var.getTier()) {
                                hu8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < qt8Var.getHiddenChildCount(); i25++) {
                        View X = qt8Var.X(i25);
                        if (X instanceof hu8) {
                            hu8 hu8Var3 = (hu8) X;
                            if (hu8Var3.getTier() != hu8Var.getTier()) {
                                hu8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < qt8Var.getCachedChildCount(); i26++) {
                        View Q = qt8Var.Q(i26);
                        if (Q instanceof hu8) {
                            hu8 hu8Var4 = (hu8) Q;
                            if (hu8Var4.getTier() != hu8Var.getTier()) {
                                hu8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < qt8Var.getAttachedScrapChildCount(); i27++) {
                        View P = qt8Var.P(i27);
                        if (P instanceof hu8) {
                            hu8 hu8Var5 = (hu8) P;
                            if (hu8Var5.getTier() != hu8Var.getTier()) {
                                hu8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((vt8Var = premiumPreviewFragment.f) == null || vt8Var.a.months >= ((vt8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z4 = false;
                    }
                    bm.U3(frameLayout, z4);
                    return;
                }
                return;
            case 24:
                ss8 ss8Var = (ss8) obj;
                if (view != null) {
                    ss8Var.G1(view, true);
                    ss8Var.m3 = false;
                    ss8Var.A0(0, view.getTop() - ((ss8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), bm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 26:
                xv8 xv8Var = (xv8) obj;
                boolean z10 = xv8Var.E;
                if (i == xv8Var.x) {
                    de deVar2 = dk.L(xv8Var.getParentActivity(), kh6.M0(2131747579, null), kh6.M0(2131747580, null), kh6.M0(2131751556, null), new lm6(xv8Var, (byte) 17), null).a;
                    deVar2.show();
                    deVar2.i();
                    return;
                } else if (i == xv8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new ki3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        bm3 bm3Var3 = new bm3(bundle2);
                        eVar2.a = bm3Var3;
                        bm3Var3.E2 = new hi3(eVar2);
                        bm3Var3.onFragmentCreate();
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
                        contactsActivity.V = new hi3(eVar2);
                        contactsActivity.onFragmentCreate();
                        xv8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle k = lu2.k("isNeverShare", true);
                    if (z10) {
                        k.putInt("chatAddType", 2);
                    }
                    ei5 ei5Var = new ei5(k);
                    ei5Var.x = new uv8(xv8Var);
                    xv8Var.presentFragment(ei5Var);
                    return;
                } else if (i >= xv8Var.r && i < xv8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", xv8Var.getMessagesController().z0.keyAt(i - xv8Var.r));
                        xv8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 27:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).J2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            default:
                x79 x79Var = (x79) obj;
                if ((view instanceof g79) && (document = ((g79) view).e) != null) {
                    long j4 = document.id;
                    if (j4 != 0) {
                        a89 a89Var = x79Var.a;
                        if (a89Var.d != null) {
                            if (!a89Var.getUserConfig().p() && ((y79Var = a89Var.h) == null || !y79Var.I.contains(Long.valueOf(j4)))) {
                                o89 o89Var = a89Var.d;
                                o89Var.getClass();
                                o89Var.d1(0, kh6.M0(2131746141, null), kh6.M0(2131746139, null));
                                o89Var.i0();
                                return;
                            }
                            o89 o89Var2 = a89Var.d;
                            o89Var2.getClass();
                            String str7 = "c:" + j4;
                            HashMap hashMap = o89Var2.K;
                            if (!hashMap.containsKey(str7)) {
                                qm l = qm.l(o89Var2.b, 2, document);
                                l.b(o89Var2);
                                hashMap.put(str7, l);
                            }
                            if (!str7.startsWith("c:")) {
                                str7 = str7.replace("️", "");
                            }
                            ArrayList arrayList11 = o89Var2.J;
                            int indexOf2 = arrayList11.indexOf(str7);
                            if (indexOf2 >= 0) {
                                arrayList11.remove(indexOf2);
                            } else {
                                if (arrayList11.size() >= 6) {
                                    arrayList11.remove(0);
                                }
                                arrayList11.add(str7);
                            }
                            o89Var2.c();
                            o89Var2.i0();
                            y79 y79Var2 = a89Var.h;
                            if (y79Var2 != null) {
                                ArrayList a = y79Var2.a();
                                a.remove(Long.valueOf(j4));
                                a.add(0, Long.valueOf(j4));
                                while (a.size() > 21) {
                                    bh4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                while (i9 < a.size()) {
                                    if (i9 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i9));
                                    i9++;
                                }
                                xi7.s1(y79Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                y79Var2.K = true;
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
