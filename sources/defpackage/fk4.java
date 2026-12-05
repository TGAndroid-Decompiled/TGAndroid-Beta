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
public final class fk4 implements hd9 {
    public final byte a;
    public final Object b;

    public fk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        qg7 qg7Var;
        boolean z;
        qg7 qg7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        u31 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        js8 js8Var;
        TLRPC.Document document;
        j69 j69Var;
        da9 da9Var;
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
                gk4 gk4Var = (gk4) obj;
                dv2 dv2Var = gk4Var.p1;
                ArrayList arrayList2 = ((gk4) gk4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    qg7Var = (qg7) arrayList2.get(i);
                } else {
                    qg7Var = null;
                }
                if (view instanceof fy0) {
                    z = ((fy0) view).e;
                } else {
                    z = false;
                }
                rl3 rl3Var = (rl3) ((fp2) dv2Var.b).b;
                ArrayList arrayList3 = rl3Var.K2;
                ArrayList y0 = gk4.y0(rl3Var, qg7Var, arrayList3, true, false);
                if (!z) {
                    if (qg7Var != null) {
                        i2 = qg7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > rl3Var.getMessagesController().n4.m1.f() && !rl3Var.getUserConfig().p()) || size > rl3Var.getMessagesController().n4.n1.f()) {
                        Context context = rl3Var.fragmentView.getContext();
                        i3 = ((e) rl3Var).currentAccount;
                        rl3Var.showDialog(new u86(4, i3, null, context, rl3Var));
                        gk4Var.dismiss();
                        return;
                    }
                }
                if (qg7Var != null) {
                    LongSparseIntArray longSparseIntArray = qg7Var.j;
                    if (z) {
                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                            qg7Var.i.add((Long) arrayList3.get(i9));
                            qg7Var.h.remove(arrayList3.get(i9));
                        }
                        qg7 qg7Var3 = qg7Var;
                        ri4.z0(qg7Var3, qg7Var.g, qg7Var.b, qg7Var.c, qg7Var.n, qg7Var.m, qg7Var.h, qg7Var.i, longSparseIntArray, false, false, true, true, false, rl3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView w3 = rl3Var.w3();
                        if (w3 != null) {
                            w3.k(j2, 21, Integer.valueOf(arrayList3.size()), qg7Var3, null, null);
                        }
                        rl3Var = rl3Var;
                    } else {
                        qg7 qg7Var4 = qg7Var;
                        if (!y0.isEmpty()) {
                            for (int i10 = 0; i10 < y0.size(); i10++) {
                                qg7Var4.i.remove(y0.get(i10));
                            }
                            qg7Var4.h.addAll(y0);
                            qg7Var2 = qg7Var4;
                            ri4.z0(qg7Var2, qg7Var4.g, qg7Var4.b, qg7Var4.c, qg7Var4.n, qg7Var4.m, qg7Var4.h, qg7Var4.i, longSparseIntArray, false, false, true, true, false, rl3Var, null);
                        } else {
                            qg7Var2 = qg7Var4;
                        }
                        rl3Var = rl3Var;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        }
                        long j3 = j;
                        qg7 qg7Var5 = qg7Var2;
                        UndoView w32 = rl3Var.w3();
                        if (w32 != null) {
                            w32.k(j3, 20, Integer.valueOf(y0.size()), qg7Var5, null, null);
                        }
                    }
                } else {
                    rl3Var.presentFragment(new ri4(null, y0));
                }
                rl3Var.A3(true);
                gk4Var.dismiss();
                return;
            case 1:
                no4 no4Var = (no4) obj;
                Runnable runnable = ((fo4) no4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    no4Var.c(false);
                    return;
                }
                return;
            case 2:
                rq4 rq4Var = (rq4) obj;
                ArrayList arrayList4 = rq4Var.X1;
                ArrayList arrayList5 = rq4Var.Z1;
                if ((view instanceof dh5) && (i4 = (i - 1) - rq4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = uh3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (rq4Var.Y1.contains(Long.valueOf(n))) {
                            int i11 = -rq4Var.t2;
                            rq4Var.t2 = i11;
                            pl.C3(i11, view, null);
                            wx0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i12 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = rq4Var.n1;
                            if (i12 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (ne2.V(M02)) {
                                    M0 = ag6.M0(2131750628, null);
                                } else {
                                    M0 = ag6.M0(2131750629, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (rq4Var.u2 != n || System.currentTimeMillis() - rq4Var.v2 > 1500) {
                                rq4Var.u2 = n;
                                rq4Var.v2 = System.currentTimeMillis();
                                u31 g = new c41(rq4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((dh5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((dh5) view).c(true, true);
                    }
                    rq4Var.X0(true);
                    rq4Var.Y0();
                    rq4Var.T0(false);
                    return;
                }
                return;
            case 3:
                fh5 fh5Var = (fh5) obj;
                if (fh5Var.getParentActivity() != null) {
                    if (i != fh5Var.n && i != 0) {
                        if (i == fh5Var.s) {
                            if (fh5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", fh5Var.f.link);
                                    fh5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131748856, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == fh5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh5Var.getParentActivity());
                            alertDialog$Builder.a.U = ag6.M0(2131745697, null);
                            alertDialog$Builder.a.S = ag6.M0(2131745694, null);
                            alertDialog$Builder.j(ag6.M0(2131745695, null), new x35(fh5Var, (byte) 9));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            fh5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (fh5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fh5Var.f.link));
                            c41.j(fh5Var).j();
                            return;
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((qh5) obj).f0(i, view);
                return;
            case 5:
                vh5 vh5Var = (vh5) obj;
                if (i == vh5Var.Y1) {
                    vh5Var.W1.a.V0(true);
                    vh5Var.dismiss();
                    return;
                } else if (view instanceof wn6) {
                    wn6 wn6Var = (wn6) view;
                    if (!vh5Var.V1.contains(Long.valueOf(wn6Var.getUserId()))) {
                        vh5Var.W1.a.Z0(wn6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 6:
                ((mw5) obj).e0(i, view);
                return;
            case 7:
                ri8 ri8Var = (ri8) obj;
                b28 b28Var = (b28) b28.a().get(i);
                ri8Var.o1.setTypeface(b28Var.a);
                id8 e3 = id8.e(ri8Var.J1);
                String str3 = b28Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                j64 j64Var = ri8Var.M0;
                if (j64Var instanceof dtb) {
                    ((dtb) j64Var).setTypeface(b28Var);
                }
                ri8Var.D0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 9:
                u86 u86Var = (u86) obj;
                HashSet hashSet = u86Var.p2;
                if (view instanceof kb) {
                    kb kbVar = (kb) view;
                    TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    kbVar.r.a(hashSet.contains(currentChannel), true);
                    u86Var.q1();
                    return;
                } else if (view instanceof dh5) {
                    if (u86Var.P1 || ((i5 = u86Var.Y1) != 11 && i5 != 34)) {
                        dh5 dh5Var = (dh5) view;
                        Object object = dh5Var.getObject();
                        if (dh5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i13 = -u86Var.L2;
                                u86Var.L2 = i13;
                                pl.C3(i13, dh5Var, null);
                                wx0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = bjc.l(kh7.s1(u86Var.a).X1(Long.valueOf(j4)));
                                }
                                boolean N3 = kh7.s1(u86Var.a).N3();
                                ViewGroup viewGroup = u86Var.b;
                                if (N3) {
                                    K = new c41((FrameLayout) viewGroup, u86Var.H0).Q(2131624213, 36, pl.U2(ag6.a0(null, null, 2131743356, str2)));
                                } else {
                                    K = new c41((FrameLayout) viewGroup, u86Var.H0).K(2131624213, pl.U2(ag6.a0(null, null, 2131743356, str2)), ag6.M0(2131743355, null), new d86(u86Var, (byte) 0));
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
                        dh5Var.c(hashSet.contains(object), true);
                        u86Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
            case 11:
                ((c57) obj).h(view);
                return;
            case 12:
                ((eb7) obj).onBackPressed();
                return;
            case 13:
                nb7 nb7Var = (nb7) obj;
                int i14 = nb7Var.J;
                if (i >= i14 && i < nb7Var.K) {
                    e97 e97Var = (e97) nb7Var.y.get(i - i14);
                    if (e97Var.x4()) {
                        if (!nb7Var.d0(e97Var)) {
                            nb7Var.getOrCreateStoryViewer().J(nb7Var.getParentActivity(), e97Var.l, udb.a(nb7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = e97.B0(e97Var.k);
                    Bundle bundle = new Bundle();
                    if (uh3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", e97Var.f1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (nb7Var.getMessagesController().C(bundle, nb7Var, null, null)) {
                        nb7Var.presentFragment(new bw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                l18 l18Var = (l18) obj;
                l18Var.j3.accept(Integer.valueOf(l18Var.i3.b(i)));
                id8 id8Var = l18Var.i3;
                id8Var.c.put(Integer.valueOf(id8Var.f), Integer.valueOf(id8Var.b(i)));
                id8Var.e = true;
                return;
            case 15:
                fib fibVar = (fib) obj;
                b28 b28Var2 = (b28) b28.a().get(i);
                fibVar.f1.setTypeface(b28Var2.a);
                id8 e4 = id8.e(fibVar.z1);
                String str4 = b28Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                j64 j64Var2 = fibVar.D0;
                if (j64Var2 instanceof dtb) {
                    ((dtb) j64Var2).setTypeface(b28Var2);
                }
                fibVar.Q0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 17:
                oa8 oa8Var = (oa8) obj;
                oa8Var.a(i, true);
                aa8 aa8Var = oa8Var.h;
                if (aa8Var != null) {
                    aa8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                sf8 sf8Var = (sf8) obj;
                ArrayList arrayList7 = sf8Var.n;
                ArrayList arrayList8 = sf8Var.f;
                ms6 ms6Var = sf8Var.K;
                if (ms6Var == null) {
                    boolean isEmpty = arrayList8.isEmpty();
                    arrayList = arrayList8;
                    if (isEmpty) {
                        if (i < arrayList7.size()) {
                            String str5 = (String) arrayList7.get(i);
                            rf8 rf8Var = sf8Var.u0;
                            if (rf8Var != null) {
                                rf8Var.t(str5);
                                return;
                            }
                            sf8Var.Q.getSearchField().setText(str5);
                            sf8Var.Q.getSearchField().setSelection(str5.length());
                            sf8Var.g0(sf8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList7.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sf8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ag6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = ag6.M0(2131752018, null);
                            alertDialog$Builder2.j(ag6.M0(2131752056, null), new lf8(sf8Var, (byte) 0));
                            alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                            qd qdVar = alertDialog$Builder2.a;
                            sf8Var.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    kw4 kw4Var = ms6Var.f;
                    if (kw4Var != null) {
                        arrayList = new dx4(Collections.EMPTY_LIST, kw4Var.e, ms6Var.g);
                    } else {
                        arrayList = new ArrayList(ms6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    s7 s7Var = sf8Var.Q;
                    if (s7Var != null) {
                        pl.v1(s7Var.getSearchField());
                    }
                    if (sf8Var.Z) {
                        sf8Var.f0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = sf8Var.U;
                    if (b2 != 1) {
                        i6 = 3;
                        if (b2 != 3) {
                            if (b2 != 2) {
                                i6 = 10;
                                if (b2 != 10) {
                                    if (sf8Var.V == null) {
                                        i8 = 4;
                                    }
                                    i6 = i8;
                                }
                            }
                            PhotoViewer.r0().T1(null, sf8Var, null);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i15 = sf8Var.I;
                            boolean z5 = sf8Var.J;
                            r0.h = i15;
                            r0.n = z5;
                            PhotoViewer.r0().o1(arrayList, i, i6, sf8Var.m0, sf8Var.y0, sf8Var.V);
                            return;
                        }
                    }
                    i6 = 1;
                    PhotoViewer.r0().T1(null, sf8Var, null);
                    PhotoViewer r02 = PhotoViewer.r0();
                    int i152 = sf8Var.I;
                    boolean z52 = sf8Var.J;
                    r02.h = i152;
                    r02.n = z52;
                    PhotoViewer.r0().o1(arrayList, i, i6, sf8Var.m0, sf8Var.y0, sf8Var.V);
                    return;
                }
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof ps6) {
                        ((ps6) obj2).s = photoViewer.l0();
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
                jo8 jo8Var = (jo8) obj;
                boolean[] zArr = jo8Var.x;
                if (i == jo8Var.p0) {
                    jo8Var.h0();
                    return;
                } else if (view instanceof hsb) {
                    hsb hsbVar = (hsb) view;
                    boolean z6 = jo8Var.M;
                    jmb jmbVar = jo8Var.R;
                    if (jmbVar != null) {
                        jmbVar.f();
                    }
                    if (jo8Var.J) {
                        int i16 = -jo8Var.P;
                        jo8Var.P = i16;
                        pl.C3(i16, hsbVar, null);
                        wx0.APP_ERROR.a();
                        return;
                    }
                    if (i == jo8Var.s0) {
                        z2 = !jo8Var.H;
                        jo8Var.H = z2;
                    } else {
                        int i17 = jo8Var.v0;
                        if (i == i17) {
                            z2 = !jo8Var.I;
                            jo8Var.I = z2;
                        } else {
                            if (i == jo8Var.w0) {
                                z3 = !jo8Var.K;
                                jo8Var.K = z3;
                                jo8Var.v0();
                                int i18 = jo8Var.v0;
                                if (i18 >= 0 && i17 < 0) {
                                    jo8Var.b.i(i18);
                                } else if (i17 >= 0 && i18 < 0) {
                                    jo8Var.b.s(i17);
                                }
                            } else if (i == jo8Var.t0) {
                                boolean z7 = jo8Var.L;
                                z3 = !z7;
                                jo8Var.L = z3;
                                if (!z7 && jo8Var.M) {
                                    int i19 = jo8Var.k0;
                                    jo8Var.M = false;
                                    jo8Var.v0();
                                    ue9 L = jo8Var.c.L(jo8Var.u0);
                                    if (L != null) {
                                        ((hsb) L.a).setChecked(false);
                                    } else {
                                        jo8Var.b.g(jo8Var.u0);
                                    }
                                    jo8Var.b.q(i19, 2);
                                }
                            } else if (jo8Var.O == 0) {
                                z2 = !jo8Var.M;
                                jo8Var.M = z2;
                                int i20 = jo8Var.k0;
                                jo8Var.v0();
                                boolean z8 = jo8Var.M;
                                ho8 ho8Var = jo8Var.b;
                                if (z8) {
                                    ho8Var.p(jo8Var.k0, 2);
                                } else {
                                    ho8Var.q(i20, 2);
                                }
                                if (jo8Var.M && jo8Var.L) {
                                    jo8Var.L = false;
                                    ue9 L2 = jo8Var.c.L(jo8Var.t0);
                                    if (L2 != null) {
                                        ((hsb) L2.a).setChecked(false);
                                    } else {
                                        jo8Var.b.g(jo8Var.t0);
                                    }
                                }
                                if (jo8Var.M) {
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
                    if (jo8Var.N && !jo8Var.M) {
                        jo8Var.c.getChildCount();
                        jo8Var.h.a();
                    }
                    for (int i22 = jo8Var.o0; i22 < jo8Var.o0 + jo8Var.E; i22++) {
                        ue9 L3 = jo8Var.c.L(i22);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof mo8) {
                                mo8 mo8Var = (mo8) view2;
                                mo8Var.n(jo8Var.M, true);
                                mo8Var.r.a(zArr[i22 - jo8Var.o0], z6);
                                if (mo8Var.getTop() > pl.M(40.0f) && i == jo8Var.u0 && !jo8Var.N) {
                                    jo8Var.h.c(mo8Var.getCheckBox());
                                    jo8Var.N = true;
                                }
                            }
                        }
                    }
                    hsbVar.setChecked(z2);
                    jo8Var.k0();
                    return;
                } else {
                    return;
                }
            case 21:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 22:
                hs8 hs8Var = (hs8) obj;
                PremiumPreviewFragment premiumPreviewFragment = hs8Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                es8 es8Var = hs8Var.e;
                if (view.isEnabled() && (view instanceof us8)) {
                    us8 us8Var = (us8) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(us8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    us8Var.c(true, true);
                    for (int i23 = 0; i23 < es8Var.getChildCount(); i23++) {
                        View childAt = es8Var.getChildAt(i23);
                        if (childAt instanceof us8) {
                            us8 us8Var2 = (us8) childAt;
                            if (us8Var2.getTier() != us8Var.getTier()) {
                                us8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < es8Var.getHiddenChildCount(); i24++) {
                        View X = es8Var.X(i24);
                        if (X instanceof us8) {
                            us8 us8Var3 = (us8) X;
                            if (us8Var3.getTier() != us8Var.getTier()) {
                                us8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < es8Var.getCachedChildCount(); i25++) {
                        View Q = es8Var.Q(i25);
                        if (Q instanceof us8) {
                            us8 us8Var4 = (us8) Q;
                            if (us8Var4.getTier() != us8Var.getTier()) {
                                us8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < es8Var.getAttachedScrapChildCount(); i26++) {
                        View P = es8Var.P(i26);
                        if (P instanceof us8) {
                            us8 us8Var5 = (us8) P;
                            if (us8Var5.getTier() != us8Var.getTier()) {
                                us8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((js8Var = premiumPreviewFragment.f) != null && js8Var.a.months < ((js8) arrayList9.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z4 = true;
                    }
                    pl.T3(frameLayout, z4);
                    return;
                }
                return;
            case 23:
                gr8 gr8Var = (gr8) obj;
                if (view != null) {
                    gr8Var.F1(view, true);
                    gr8Var.l3 = false;
                    gr8Var.A0(0, view.getTop() - ((gr8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), pl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 25:
                mu8 mu8Var = (mu8) obj;
                boolean z10 = mu8Var.E;
                if (i == mu8Var.x) {
                    qd qdVar2 = rj.L(mu8Var.getParentActivity(), ag6.M0(2131747587, null), ag6.M0(2131747588, null), ag6.M0(2131751555, null), new cl6(mu8Var, (byte) 16), null).a;
                    qdVar2.show();
                    qdVar2.h();
                    return;
                } else if (i == mu8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new yh3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        rl3 rl3Var2 = new rl3(bundle2);
                        eVar2.a = rl3Var2;
                        rl3Var2.E2 = new vh3(eVar2);
                        rl3Var2.onFragmentCreate();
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
                        contactsActivity.V = new vh3(eVar2);
                        contactsActivity.onFragmentCreate();
                        mu8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle l = zt2.l("isNeverShare", true);
                    if (z10) {
                        l.putInt("chatAddType", 2);
                    }
                    ug5 ug5Var = new ug5(l);
                    ug5Var.x = new ju8(mu8Var);
                    mu8Var.presentFragment(ug5Var);
                    return;
                } else if (i >= mu8Var.r && i < mu8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", mu8Var.getMessagesController().z0.keyAt(i - mu8Var.r));
                        mu8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 26:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj).z2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            case 28:
                i69 i69Var = (i69) obj;
                if ((view instanceof q59) && (document = ((q59) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        l69 l69Var = i69Var.a;
                        if (l69Var.d != null) {
                            if (!l69Var.getUserConfig().p() && ((j69Var = l69Var.h) == null || !j69Var.I.contains(Long.valueOf(j5)))) {
                                z69 z69Var = l69Var.d;
                                z69Var.getClass();
                                z69Var.d1(0, ag6.M0(2131746149, null), ag6.M0(2131746147, null));
                                z69Var.i0();
                                return;
                            }
                            z69 z69Var2 = l69Var.d;
                            z69Var2.getClass();
                            String str6 = "c:" + j5;
                            HashMap hashMap = z69Var2.K;
                            if (!hashMap.containsKey(str6)) {
                                em l2 = em.l(z69Var2.b, 2, document);
                                l2.b(z69Var2);
                                hashMap.put(str6, l2);
                            }
                            if (!str6.startsWith("c:")) {
                                str6 = str6.replace("️", "");
                            }
                            ArrayList arrayList10 = z69Var2.J;
                            int indexOf2 = arrayList10.indexOf(str6);
                            if (indexOf2 >= 0) {
                                arrayList10.remove(indexOf2);
                            } else {
                                if (arrayList10.size() >= 6) {
                                    arrayList10.remove(0);
                                }
                                arrayList10.add(str6);
                            }
                            z69Var2.c();
                            z69Var2.i0();
                            j69 j69Var2 = l69Var.h;
                            if (j69Var2 != null) {
                                ArrayList a = j69Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    tg4.w(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                for (int i27 = 0; i27 < a.size(); i27++) {
                                    if (i27 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i27));
                                }
                                kh7.s1(j69Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                j69Var2.K = true;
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
                ga9 ga9Var = (ga9) obj;
                ArrayList arrayList11 = ga9Var.n;
                int d = ga9Var.f.d(i);
                if (d == 0) {
                    fa9 fa9Var = ga9Var.F;
                    if (fa9Var != null) {
                        fa9Var.i(e97.C1(((TLRPC.MessagePeerReaction) arrayList11.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList11.get(i));
                        return;
                    }
                    return;
                } else if (d == 1 && (da9Var = ga9Var.H) != null) {
                    da9Var.b(ga9Var.J);
                    return;
                } else {
                    return;
                }
        }
    }
}
