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
public final class hk4 implements qd9 {
    public final byte a;
    public final Object b;

    public hk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        wg7 wg7Var;
        boolean z;
        wg7 wg7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        z31 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        qs8 qs8Var;
        TLRPC.Document document;
        s69 s69Var;
        ma9 ma9Var;
        byte b = this.a;
        String str2 = "";
        long j = 0;
        int i8 = 0;
        r14 = false;
        r14 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ik4 ik4Var = (ik4) obj;
                yv2 yv2Var = ik4Var.p1;
                ArrayList arrayList2 = ((ik4) ik4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    wg7Var = (wg7) arrayList2.get(i);
                } else {
                    wg7Var = null;
                }
                if (view instanceof ky0) {
                    z = ((ky0) view).e;
                } else {
                    z = false;
                }
                xl3 xl3Var = (xl3) ((jp2) yv2Var.b).b;
                ArrayList arrayList3 = xl3Var.K2;
                ArrayList y0 = ik4.y0(xl3Var, wg7Var, arrayList3, true, false);
                if (!z) {
                    if (wg7Var != null) {
                        i2 = wg7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > xl3Var.getMessagesController().n4.m1.f() && !xl3Var.getUserConfig().p()) || size > xl3Var.getMessagesController().n4.n1.f()) {
                        Context context = xl3Var.fragmentView.getContext();
                        i3 = ((e) xl3Var).currentAccount;
                        xl3Var.showDialog(new z86(4, i3, null, context, xl3Var));
                        ik4Var.dismiss();
                        return;
                    }
                }
                if (wg7Var != null) {
                    LongSparseIntArray longSparseIntArray = wg7Var.j;
                    if (z) {
                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                            wg7Var.i.add((Long) arrayList3.get(i9));
                            wg7Var.h.remove(arrayList3.get(i9));
                        }
                        wg7 wg7Var3 = wg7Var;
                        vi4.z0(wg7Var3, wg7Var.g, wg7Var.b, wg7Var.c, wg7Var.n, wg7Var.m, wg7Var.h, wg7Var.i, longSparseIntArray, false, false, true, true, false, xl3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView v3 = xl3Var.v3();
                        if (v3 != null) {
                            v3.k(j2, 21, Integer.valueOf(arrayList3.size()), wg7Var3, null, null);
                        }
                        xl3Var = xl3Var;
                    } else {
                        wg7 wg7Var4 = wg7Var;
                        if (!y0.isEmpty()) {
                            for (int i10 = 0; i10 < y0.size(); i10++) {
                                wg7Var4.i.remove(y0.get(i10));
                            }
                            wg7Var4.h.addAll(y0);
                            wg7Var2 = wg7Var4;
                            vi4.z0(wg7Var2, wg7Var4.g, wg7Var4.b, wg7Var4.c, wg7Var4.n, wg7Var4.m, wg7Var4.h, wg7Var4.i, longSparseIntArray, false, false, true, true, false, xl3Var, null);
                        } else {
                            wg7Var2 = wg7Var4;
                        }
                        xl3Var = xl3Var;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        }
                        long j3 = j;
                        wg7 wg7Var5 = wg7Var2;
                        UndoView v32 = xl3Var.v3();
                        if (v32 != null) {
                            v32.k(j3, 20, Integer.valueOf(y0.size()), wg7Var5, null, null);
                        }
                    }
                } else {
                    xl3Var.presentFragment(new vi4(null, y0));
                }
                xl3Var.z3(true);
                ik4Var.dismiss();
                return;
            case 1:
                oo4 oo4Var = (oo4) obj;
                Runnable runnable = ((go4) oo4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    oo4Var.c(false);
                    return;
                }
                return;
            case 2:
                tq4 tq4Var = (tq4) obj;
                ArrayList arrayList4 = tq4Var.X1;
                ArrayList arrayList5 = tq4Var.Z1;
                if ((view instanceof jh5) && (i4 = (i - 1) - tq4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = ai3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (tq4Var.Y1.contains(Long.valueOf(n))) {
                            int i11 = -tq4Var.t2;
                            tq4Var.t2 = i11;
                            ul.C3(i11, view, null);
                            by0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i12 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = tq4Var.n1;
                            if (i12 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (se2.V(M02)) {
                                    M0 = fg6.M0(2131750629, null);
                                } else {
                                    M0 = fg6.M0(2131750630, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (tq4Var.u2 != n || System.currentTimeMillis() - tq4Var.v2 > 1500) {
                                tq4Var.u2 = n;
                                tq4Var.v2 = System.currentTimeMillis();
                                z31 g = new h41(tq4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((jh5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((jh5) view).c(true, true);
                    }
                    tq4Var.X0(true);
                    tq4Var.Y0();
                    tq4Var.T0(false);
                    return;
                }
                return;
            case 3:
                lh5 lh5Var = (lh5) obj;
                if (lh5Var.getParentActivity() != null) {
                    if (i != lh5Var.n && i != 0) {
                        if (i == lh5Var.s) {
                            if (lh5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", lh5Var.f.link);
                                    lh5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, fg6.M0(2131748857, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == lh5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lh5Var.getParentActivity());
                            alertDialog$Builder.a.U = fg6.M0(2131745698, null);
                            alertDialog$Builder.a.S = fg6.M0(2131745695, null);
                            alertDialog$Builder.j(fg6.M0(2131745696, null), new d45(lh5Var, (byte) 9));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            lh5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (lh5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lh5Var.f.link));
                            h41.j(lh5Var).j();
                            return;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((wh5) obj).f0(i, view);
                return;
            case 5:
                bi5 bi5Var = (bi5) obj;
                if (i == bi5Var.Y1) {
                    bi5Var.W1.a.V0(true);
                    bi5Var.dismiss();
                    return;
                } else if (view instanceof co6) {
                    co6 co6Var = (co6) view;
                    if (!bi5Var.V1.contains(Long.valueOf(co6Var.getUserId()))) {
                        bi5Var.W1.a.Z0(co6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 6:
                ((rw5) obj).e0(i, view);
                return;
            case 7:
                zi8 zi8Var = (zi8) obj;
                i28 i28Var = (i28) i28.a().get(i);
                zi8Var.U0.setTypeface(i28Var.a);
                pd8 e3 = pd8.e(zi8Var.p1);
                String str3 = i28Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                n64 n64Var = zi8Var.s0;
                if (n64Var instanceof ktb) {
                    ((ktb) n64Var).setTypeface(i28Var);
                }
                zi8Var.v0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 9:
                z86 z86Var = (z86) obj;
                HashSet hashSet = z86Var.p2;
                if (view instanceof mb) {
                    mb mbVar = (mb) view;
                    TLRPC.Chat currentChannel = mbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    mbVar.r.a(hashSet.contains(currentChannel), true);
                    z86Var.q1();
                    return;
                } else if (view instanceof jh5) {
                    if (z86Var.P1 || ((i5 = z86Var.Y1) != 11 && i5 != 34)) {
                        jh5 jh5Var = (jh5) view;
                        Object object = jh5Var.getObject();
                        if (jh5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i13 = -z86Var.L2;
                                z86Var.L2 = i13;
                                ul.C3(i13, jh5Var, null);
                                by0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = ijc.l(qh7.s1(z86Var.a).X1(Long.valueOf(j4)));
                                }
                                boolean N3 = qh7.s1(z86Var.a).N3();
                                ViewGroup viewGroup = z86Var.b;
                                if (N3) {
                                    K = new h41((FrameLayout) viewGroup, z86Var.H0).Q(2131624214, 36, ul.U2(fg6.a0(null, null, 2131743357, str2)));
                                } else {
                                    K = new h41((FrameLayout) viewGroup, z86Var.H0).K(2131624214, ul.U2(fg6.a0(null, null, 2131743357, str2)), fg6.M0(2131743356, null), new i86(z86Var, (byte) 0));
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
                        jh5Var.c(hashSet.contains(object), true);
                        z86Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
            case 11:
                ((i57) obj).h(view);
                return;
            case 12:
                ((kb7) obj).onBackPressed();
                return;
            case 13:
                tb7 tb7Var = (tb7) obj;
                int i14 = tb7Var.J;
                if (i >= i14 && i < tb7Var.K) {
                    k97 k97Var = (k97) tb7Var.y.get(i - i14);
                    if (k97Var.x4()) {
                        if (!tb7Var.d0(k97Var)) {
                            tb7Var.getOrCreateStoryViewer().J(tb7Var.getParentActivity(), k97Var.l, deb.a(tb7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = k97.B0(k97Var.k);
                    Bundle bundle = new Bundle();
                    if (ai3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", k97Var.f1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (tb7Var.getMessagesController().C(bundle, tb7Var, null, null)) {
                        tb7Var.presentFragment(new gw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                s18 s18Var = (s18) obj;
                s18Var.k3.accept(Integer.valueOf(s18Var.j3.b(i)));
                pd8 pd8Var = s18Var.j3;
                pd8Var.c.put(Integer.valueOf(pd8Var.f), Integer.valueOf(pd8Var.b(i)));
                pd8Var.e = true;
                return;
            case 15:
                oib oibVar = (oib) obj;
                i28 i28Var2 = (i28) i28.a().get(i);
                oibVar.L0.setTypeface(i28Var2.a);
                pd8 e4 = pd8.e(oibVar.f1);
                String str4 = i28Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                n64 n64Var2 = oibVar.j0;
                if (n64Var2 instanceof ktb) {
                    ((ktb) n64Var2).setTypeface(i28Var2);
                }
                oibVar.J0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 17:
                va8 va8Var = (va8) obj;
                va8Var.a(i, true);
                ha8 ha8Var = va8Var.h;
                if (ha8Var != null) {
                    ha8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                zf8 zf8Var = (zf8) obj;
                ArrayList arrayList7 = zf8Var.n;
                ArrayList arrayList8 = zf8Var.f;
                ss6 ss6Var = zf8Var.K;
                if (ss6Var == null) {
                    boolean isEmpty = arrayList8.isEmpty();
                    arrayList = arrayList8;
                    if (isEmpty) {
                        if (i < arrayList7.size()) {
                            String str5 = (String) arrayList7.get(i);
                            yf8 yf8Var = zf8Var.u0;
                            if (yf8Var != null) {
                                yf8Var.r(str5);
                                return;
                            }
                            zf8Var.Q.getSearchField().setText(str5);
                            zf8Var.Q.getSearchField().setSelection(str5.length());
                            zf8Var.g0(zf8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList7.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zf8Var.getParentActivity());
                            alertDialog$Builder2.a.S = fg6.M0(2131752014, null);
                            alertDialog$Builder2.a.U = fg6.M0(2131752019, null);
                            alertDialog$Builder2.j(fg6.M0(2131752057, null), new sf8(zf8Var, (byte) 0));
                            alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                            wd wdVar = alertDialog$Builder2.a;
                            zf8Var.showDialog(wdVar);
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    pw4 pw4Var = ss6Var.f;
                    if (pw4Var != null) {
                        arrayList = new ix4(Collections.EMPTY_LIST, pw4Var.e, ss6Var.g);
                    } else {
                        arrayList = new ArrayList(ss6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = zf8Var.Q;
                    if (t7Var != null) {
                        ul.v1(t7Var.getSearchField());
                    }
                    if (zf8Var.Z) {
                        zf8Var.f0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = zf8Var.U;
                    if (b2 != 1) {
                        i6 = 3;
                        if (b2 != 3) {
                            if (b2 != 2) {
                                i6 = 10;
                                if (b2 != 10) {
                                    if (zf8Var.V == null) {
                                        i8 = 4;
                                    }
                                    i6 = i8;
                                }
                            }
                            PhotoViewer.r0().T1(null, zf8Var, null);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i15 = zf8Var.I;
                            boolean z5 = zf8Var.J;
                            r0.h = i15;
                            r0.n = z5;
                            PhotoViewer.r0().o1(arrayList, i, i6, zf8Var.m0, zf8Var.y0, zf8Var.V);
                            return;
                        }
                    }
                    i6 = 1;
                    PhotoViewer.r0().T1(null, zf8Var, null);
                    PhotoViewer r02 = PhotoViewer.r0();
                    int i152 = zf8Var.I;
                    boolean z52 = zf8Var.J;
                    r02.h = i152;
                    r02.n = z52;
                    PhotoViewer.r0().o1(arrayList, i, i6, zf8Var.m0, zf8Var.y0, zf8Var.V);
                    return;
                }
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof vs6) {
                        ((vs6) obj2).s = photoViewer.l0();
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
            case 20:
                qo8 qo8Var = (qo8) obj;
                boolean[] zArr = qo8Var.x;
                if (i == qo8Var.p0) {
                    qo8Var.h0();
                    return;
                } else if (view instanceof osb) {
                    osb osbVar = (osb) view;
                    boolean z6 = qo8Var.M;
                    rmb rmbVar = qo8Var.R;
                    if (rmbVar != null) {
                        rmbVar.f();
                    }
                    if (qo8Var.J) {
                        int i16 = -qo8Var.P;
                        qo8Var.P = i16;
                        ul.C3(i16, osbVar, null);
                        by0.APP_ERROR.a();
                        return;
                    }
                    if (i == qo8Var.s0) {
                        z2 = !qo8Var.H;
                        qo8Var.H = z2;
                    } else {
                        int i17 = qo8Var.v0;
                        if (i == i17) {
                            z2 = !qo8Var.I;
                            qo8Var.I = z2;
                        } else {
                            if (i == qo8Var.w0) {
                                z3 = !qo8Var.K;
                                qo8Var.K = z3;
                                qo8Var.v0();
                                int i18 = qo8Var.v0;
                                if (i18 >= 0 && i17 < 0) {
                                    qo8Var.b.i(i18);
                                } else if (i17 >= 0 && i18 < 0) {
                                    qo8Var.b.r(i17);
                                }
                            } else if (i == qo8Var.t0) {
                                boolean z7 = qo8Var.L;
                                z3 = !z7;
                                qo8Var.L = z3;
                                if (!z7 && qo8Var.M) {
                                    int i19 = qo8Var.k0;
                                    qo8Var.M = false;
                                    qo8Var.v0();
                                    ef9 L = qo8Var.c.L(qo8Var.u0);
                                    if (L != null) {
                                        ((osb) L.a).setChecked(false);
                                    } else {
                                        qo8Var.b.g(qo8Var.u0);
                                    }
                                    qo8Var.b.q(i19, 2);
                                }
                            } else if (qo8Var.O == 0) {
                                z2 = !qo8Var.M;
                                qo8Var.M = z2;
                                int i20 = qo8Var.k0;
                                qo8Var.v0();
                                boolean z8 = qo8Var.M;
                                oo8 oo8Var = qo8Var.b;
                                if (z8) {
                                    oo8Var.p(qo8Var.k0, 2);
                                } else {
                                    oo8Var.q(i20, 2);
                                }
                                if (qo8Var.M && qo8Var.L) {
                                    qo8Var.L = false;
                                    ef9 L2 = qo8Var.c.L(qo8Var.t0);
                                    if (L2 != null) {
                                        ((osb) L2.a).setChecked(false);
                                    } else {
                                        qo8Var.b.g(qo8Var.t0);
                                    }
                                }
                                if (qo8Var.M) {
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
                    if (qo8Var.N && !qo8Var.M) {
                        qo8Var.c.getChildCount();
                        qo8Var.h.a();
                    }
                    for (int i22 = qo8Var.o0; i22 < qo8Var.o0 + qo8Var.E; i22++) {
                        ef9 L3 = qo8Var.c.L(i22);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof to8) {
                                to8 to8Var = (to8) view2;
                                to8Var.n(qo8Var.M, true);
                                to8Var.r.a(zArr[i22 - qo8Var.o0], z6);
                                if (to8Var.getTop() > ul.M(40.0f) && i == qo8Var.u0 && !qo8Var.N) {
                                    qo8Var.h.c(to8Var.getCheckBox());
                                    qo8Var.N = true;
                                }
                            }
                        }
                    }
                    osbVar.setChecked(z2);
                    qo8Var.k0();
                    return;
                } else {
                    return;
                }
            case 21:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 22:
                os8 os8Var = (os8) obj;
                PremiumPreviewFragment premiumPreviewFragment = os8Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                ls8 ls8Var = os8Var.e;
                if (view.isEnabled() && (view instanceof bt8)) {
                    bt8 bt8Var = (bt8) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(bt8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    bt8Var.c(true, true);
                    for (int i23 = 0; i23 < ls8Var.getChildCount(); i23++) {
                        View childAt = ls8Var.getChildAt(i23);
                        if (childAt instanceof bt8) {
                            bt8 bt8Var2 = (bt8) childAt;
                            if (bt8Var2.getTier() != bt8Var.getTier()) {
                                bt8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < ls8Var.getHiddenChildCount(); i24++) {
                        View X = ls8Var.X(i24);
                        if (X instanceof bt8) {
                            bt8 bt8Var3 = (bt8) X;
                            if (bt8Var3.getTier() != bt8Var.getTier()) {
                                bt8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < ls8Var.getCachedChildCount(); i25++) {
                        View Q = ls8Var.Q(i25);
                        if (Q instanceof bt8) {
                            bt8 bt8Var4 = (bt8) Q;
                            if (bt8Var4.getTier() != bt8Var.getTier()) {
                                bt8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < ls8Var.getAttachedScrapChildCount(); i26++) {
                        View P = ls8Var.P(i26);
                        if (P instanceof bt8) {
                            bt8 bt8Var5 = (bt8) P;
                            if (bt8Var5.getTier() != bt8Var.getTier()) {
                                bt8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((qs8Var = premiumPreviewFragment.f) != null && qs8Var.a.months < ((qs8) arrayList9.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z4 = true;
                    }
                    ul.T3(frameLayout, z4);
                    return;
                }
                return;
            case 23:
                nr8 nr8Var = (nr8) obj;
                if (view != null) {
                    nr8Var.G1(view, true);
                    nr8Var.m3 = false;
                    nr8Var.A0(0, view.getTop() - ((nr8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), ul.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 25:
                su8 su8Var = (su8) obj;
                boolean z10 = su8Var.E;
                if (i == su8Var.x) {
                    wd wdVar2 = xj.L(su8Var.getParentActivity(), fg6.M0(2131747588, null), fg6.M0(2131747589, null), fg6.M0(2131751556, null), new hl6(su8Var, (byte) 16), null).a;
                    wdVar2.show();
                    wdVar2.k();
                    return;
                } else if (i == su8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new ei3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        xl3 xl3Var2 = new xl3(bundle2);
                        eVar2.a = xl3Var2;
                        xl3Var2.E2 = new bi3(eVar2);
                        xl3Var2.onFragmentCreate();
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
                        contactsActivity.V = new bi3(eVar2);
                        contactsActivity.onFragmentCreate();
                        su8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle k = gu2.k("isNeverShare", true);
                    if (z10) {
                        k.putInt("chatAddType", 2);
                    }
                    ah5 ah5Var = new ah5(k);
                    ah5Var.x = new pu8(su8Var);
                    su8Var.presentFragment(ah5Var);
                    return;
                } else if (i >= su8Var.r && i < su8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", su8Var.getMessagesController().z0.keyAt(i - su8Var.r));
                        su8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 26:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).J2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            case 28:
                r69 r69Var = (r69) obj;
                if ((view instanceof z59) && (document = ((z59) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        u69 u69Var = r69Var.a;
                        if (u69Var.d != null) {
                            if (!u69Var.getUserConfig().p() && ((s69Var = u69Var.h) == null || !s69Var.I.contains(Long.valueOf(j5)))) {
                                i79 i79Var = u69Var.d;
                                i79Var.getClass();
                                i79Var.d1(0, fg6.M0(2131746150, null), fg6.M0(2131746148, null));
                                i79Var.i0();
                                return;
                            }
                            i79 i79Var2 = u69Var.d;
                            i79Var2.getClass();
                            String str6 = "c:" + j5;
                            HashMap hashMap = i79Var2.K;
                            if (!hashMap.containsKey(str6)) {
                                jm l = jm.l(i79Var2.b, 2, document);
                                l.b(i79Var2);
                                hashMap.put(str6, l);
                            }
                            if (!str6.startsWith("c:")) {
                                str6 = str6.replace("️", "");
                            }
                            ArrayList arrayList10 = i79Var2.J;
                            int indexOf2 = arrayList10.indexOf(str6);
                            if (indexOf2 >= 0) {
                                arrayList10.remove(indexOf2);
                            } else {
                                if (arrayList10.size() >= 6) {
                                    arrayList10.remove(0);
                                }
                                arrayList10.add(str6);
                            }
                            i79Var2.c();
                            i79Var2.i0();
                            s69 s69Var2 = u69Var.h;
                            if (s69Var2 != null) {
                                ArrayList a = s69Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    xg4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                for (int i27 = 0; i27 < a.size(); i27++) {
                                    if (i27 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i27));
                                }
                                qh7.s1(s69Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                s69Var2.K = true;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                pa9 pa9Var = (pa9) obj;
                ArrayList arrayList11 = pa9Var.n;
                int d = pa9Var.f.d(i);
                if (d == 0) {
                    oa9 oa9Var = pa9Var.F;
                    if (oa9Var != null) {
                        oa9Var.h(k97.C1(((TLRPC.MessagePeerReaction) arrayList11.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList11.get(i));
                        return;
                    }
                    return;
                } else if (d == 1 && (ma9Var = pa9Var.H) != null) {
                    ma9Var.b(pa9Var.J);
                    return;
                } else {
                    return;
                }
        }
    }
}
