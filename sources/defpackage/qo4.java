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
public final class qo4 implements pm9 {
    public final byte a;
    public final Object b;

    public qo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        ko7 ko7Var;
        boolean z;
        bp3 bp3Var;
        ko7 ko7Var2;
        long j;
        long j2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        ld ldVar;
        w41 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        k19 k19Var;
        TLRPC.Document document;
        rf9 rf9Var;
        byte b = this.a;
        int i8 = 3;
        String str2 = "";
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                so4 so4Var = (so4) obj;
                lz2 lz2Var = so4Var.s1;
                ArrayList arrayList2 = ((so4) so4Var.m1.e).t1;
                if (i < arrayList2.size()) {
                    ko7Var = (ko7) arrayList2.get(i);
                } else {
                    ko7Var = null;
                }
                if (view instanceof dz0) {
                    z = ((dz0) view).e;
                } else {
                    z = false;
                }
                bp3 bp3Var2 = (bp3) ((xj2) lz2Var.b).b;
                ArrayList arrayList3 = bp3Var2.N2;
                ArrayList x0 = so4.x0(bp3Var2, ko7Var, arrayList3, true, false);
                if (!z) {
                    if (ko7Var != null) {
                        i2 = ko7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = x0.size() + i2;
                    if ((size > bp3Var2.getMessagesController().q4.l1.f() && !bp3Var2.getUserConfig().p()) || size > bp3Var2.getMessagesController().q4.m1.f()) {
                        Context context = bp3Var2.fragmentView.getContext();
                        i3 = ((e) bp3Var2).currentAccount;
                        bp3Var2.showDialog(new ig6(4, i3, null, context, bp3Var2));
                        so4Var.dismiss();
                        return;
                    }
                }
                if (ko7Var != null) {
                    LongSparseIntArray longSparseIntArray = ko7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            ko7Var.i.add((Long) arrayList3.get(i10));
                            ko7Var.h.remove(arrayList3.get(i10));
                        }
                        ko7 ko7Var3 = ko7Var;
                        bn4.H0(ko7Var3, ko7Var.g, ko7Var.b, ko7Var.c, ko7Var.n, ko7Var.m, ko7Var.h, ko7Var.i, longSparseIntArray, false, false, true, true, false, bp3Var2, null);
                        if (arrayList3.size() == 1) {
                            j2 = ((Long) arrayList3.get(0)).longValue();
                        } else {
                            j2 = 0;
                        }
                        UndoView D3 = bp3Var2.D3();
                        if (D3 != null) {
                            D3.k(j2, 21, Integer.valueOf(arrayList3.size()), ko7Var3, null, null);
                        }
                        bp3Var = bp3Var2;
                    } else {
                        if (!x0.isEmpty()) {
                            for (int i11 = 0; i11 < x0.size(); i11++) {
                                ko7Var.i.remove(x0.get(i11));
                            }
                            ko7Var.h.addAll(x0);
                            ko7Var2 = ko7Var;
                            bn4.H0(ko7Var2, ko7Var.g, ko7Var.b, ko7Var.c, ko7Var.n, ko7Var.m, ko7Var.h, ko7Var.i, longSparseIntArray, false, false, true, true, false, bp3Var2, null);
                        } else {
                            ko7Var2 = ko7Var;
                        }
                        bp3Var = bp3Var2;
                        if (x0.size() == 1) {
                            j = ((Long) x0.get(0)).longValue();
                        } else {
                            j = 0;
                        }
                        UndoView D32 = bp3Var.D3();
                        if (D32 != null) {
                            D32.k(j, 20, Integer.valueOf(x0.size()), ko7Var2, null, null);
                        }
                    }
                } else {
                    bp3Var = bp3Var2;
                    bp3Var.presentFragment(new bn4(null, x0));
                }
                bp3Var.H3(true);
                so4Var.dismiss();
                return;
            case 1:
                bt4 bt4Var = (bt4) obj;
                Runnable runnable = ((ts4) bt4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    bt4Var.c(false);
                    return;
                }
                return;
            case 2:
                jv4 jv4Var = (jv4) obj;
                ArrayList arrayList4 = jv4Var.a2;
                ArrayList arrayList5 = jv4Var.c2;
                if ((view instanceof fo5) && (i4 = (i - 1) - jv4Var.l2) >= 0 && i4 < arrayList4.size()) {
                    long n = gl3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (jv4Var.b2.contains(Long.valueOf(n))) {
                            int i12 = -jv4Var.w2;
                            jv4Var.w2 = i12;
                            cm.D3(i12, view, null);
                            uy0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = jv4Var.q1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (dg2.V(M02)) {
                                    M0 = on6.M0(2131750630, null);
                                } else {
                                    M0 = on6.M0(2131750631, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (jv4Var.x2 != n || System.currentTimeMillis() - jv4Var.y2 > 1500) {
                                jv4Var.x2 = n;
                                jv4Var.y2 = System.currentTimeMillis();
                                w41 g = new d51(jv4Var.e2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((fo5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((fo5) view).c(true, true);
                    }
                    jv4Var.X0(true);
                    jv4Var.Y0();
                    jv4Var.T0(false);
                    return;
                }
                return;
            case 3:
                c55 c55Var = (c55) obj;
                ArrayList arrayList7 = c55Var.m1;
                HashSet hashSet = c55Var.n1;
                if (!c55Var.N1 && !(view instanceof x45)) {
                    if (i == 0) {
                        if (c55Var.q1 == Integer.MAX_VALUE) {
                            boolean x02 = c55Var.x0();
                            int size2 = arrayList7.size();
                            while (i9 < size2) {
                                Object obj2 = arrayList7.get(i9);
                                i9++;
                                Long valueOf = Long.valueOf(((y45) obj2).a);
                                if (x02) {
                                    hashSet.remove(valueOf);
                                } else {
                                    hashSet.add(valueOf);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        y45 y45Var = (y45) arrayList7.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(y45Var.a))) {
                            if (hashSet.size() >= c55Var.q1) {
                                cm.D3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = c55Var.r1;
                                if (str3 != null && (ldVar = c55Var.H1) != null) {
                                    new d51(ldVar, c55Var.K0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(y45Var.a));
                        }
                    }
                    c55Var.C0();
                    return;
                }
                return;
            case 4:
                ho5 ho5Var = (ho5) obj;
                if (ho5Var.getParentActivity() != null) {
                    if (i != ho5Var.n && i != 0) {
                        if (i == ho5Var.s) {
                            if (ho5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", ho5Var.f.link);
                                    ho5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131748795, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == ho5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ho5Var.getParentActivity());
                            alertDialog$Builder.a.X = on6.M0(2131745629, null);
                            alertDialog$Builder.a.V = on6.M0(2131745626, null);
                            alertDialog$Builder.j(on6.M0(2131745627, null), new qa5(ho5Var, (byte) 9));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            ho5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (ho5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ho5Var.f.link));
                            d51.j(ho5Var).j();
                            return;
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ((ro5) obj).m0(i, view);
                return;
            case 6:
                wo5 wo5Var = (wo5) obj;
                if (i == wo5Var.b2) {
                    wo5Var.Z1.a.V0(true);
                    wo5Var.dismiss();
                    return;
                } else if (view instanceof ov6) {
                    ov6 ov6Var = (ov6) view;
                    if (!wo5Var.Y1.contains(Long.valueOf(ov6Var.getUserId()))) {
                        wo5Var.Z1.a.Z0(ov6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                ((y36) obj).l0(i, view);
                return;
            case 8:
                sr8 sr8Var = (sr8) obj;
                za8 za8Var = (za8) za8.a().get(i);
                sr8Var.Y0.setTypeface(za8Var.a);
                jm8 e3 = jm8.e(sr8Var.t1);
                String str4 = za8Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                ca4 ca4Var = sr8Var.w0;
                if (ca4Var instanceof b4c) {
                    ((b4c) ca4Var).setTypeface(za8Var);
                }
                sr8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).p0(i, view);
                return;
            case 10:
                ig6 ig6Var = (ig6) obj;
                HashSet hashSet2 = ig6Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    ig6Var.q1();
                    return;
                } else if (view instanceof fo5) {
                    if (ig6Var.S1 || ((i5 = ig6Var.b2) != 11 && i5 != 34)) {
                        fo5 fo5Var = (fo5) view;
                        Object object = fo5Var.getObject();
                        if (fo5Var.S) {
                            if (object instanceof TLRPC.User) {
                                long j3 = ((TLRPC.User) object).id;
                                int i14 = -ig6Var.O2;
                                ig6Var.O2 = i14;
                                cm.D3(i14, fo5Var, null);
                                uy0.APP_ERROR.a();
                                if (j3 >= 0) {
                                    str2 = muc.l(ep7.s1(ig6Var.a).X1(Long.valueOf(j3)));
                                }
                                boolean N3 = ep7.s1(ig6Var.a).N3();
                                ViewGroup viewGroup = ig6Var.b;
                                if (N3) {
                                    K = new d51((FrameLayout) viewGroup, ig6Var.K0).Q(2131624227, 36, cm.V2(on6.a0(null, null, 2131743282, str2)));
                                } else {
                                    K = new d51((FrameLayout) viewGroup, ig6Var.K0).K(2131624227, cm.V2(on6.a0(null, null, 2131743282, str2)), on6.M0(2131743281, null), new sf6(ig6Var, (byte) 0));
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
                        fo5Var.c(hashSet2.contains(object), true);
                        ig6Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 11:
            case 12:
                ((rc7) obj).h(view);
                return;
            case 13:
                ((ui7) obj).onBackPressed();
                return;
            case 14:
                ej7 ej7Var = (ej7) obj;
                int i15 = ej7Var.M;
                if (i >= i15 && i < ej7Var.N) {
                    ug7 ug7Var = (ug7) ej7Var.y.get(i - i15);
                    if (ug7Var.B4()) {
                        if (!ej7Var.k0(ug7Var)) {
                            ej7Var.getOrCreateStoryViewer().J(ej7Var.getParentActivity(), ug7Var.l, dob.a(ej7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = ug7.B0(ug7Var.k);
                    Bundle bundle = new Bundle();
                    if (gl3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", ug7Var.f1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (ej7Var.getMessagesController().C(bundle, ej7Var, null, null)) {
                        ej7Var.presentFragment(new zw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ia8 ia8Var = (ia8) obj;
                ia8Var.n3.accept(Integer.valueOf(ia8Var.m3.b(i)));
                jm8 jm8Var = ia8Var.m3;
                jm8Var.c.put(Integer.valueOf(jm8Var.f), Integer.valueOf(jm8Var.b(i)));
                jm8Var.e = true;
                return;
            case 16:
                vsb vsbVar = (vsb) obj;
                za8 za8Var2 = (za8) za8.a().get(i);
                vsbVar.P0.setTypeface(za8Var2.a);
                jm8 e4 = jm8.e(vsbVar.j1);
                String str5 = za8Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                ca4 ca4Var2 = vsbVar.n0;
                if (ca4Var2 instanceof b4c) {
                    ((b4c) ca4Var2).setTypeface(za8Var2);
                }
                vsbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 18:
                pj8 pj8Var = (pj8) obj;
                pj8Var.a(i, true);
                bj8 bj8Var = pj8Var.h;
                if (bj8Var != null) {
                    bj8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                so8 so8Var = (so8) obj;
                ArrayList arrayList8 = so8Var.n;
                ArrayList arrayList9 = so8Var.f;
                f07 f07Var = so8Var.N;
                if (f07Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    arrayList = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str6 = (String) arrayList8.get(i);
                            ro8 ro8Var = so8Var.x0;
                            if (ro8Var != null) {
                                ro8Var.i(str6);
                                return;
                            }
                            so8Var.T.getSearchField().setText(str6);
                            so8Var.T.getSearchField().setSelection(str6.length());
                            so8Var.n0(so8Var.T.getSearchField());
                            return;
                        } else if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(so8Var.getParentActivity());
                            alertDialog$Builder2.a.V = on6.M0(2131752015, null);
                            alertDialog$Builder2.a.X = on6.M0(2131752020, null);
                            alertDialog$Builder2.j(on6.M0(2131752058, null), new lo8(so8Var, (byte) 0));
                            alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                            ee eeVar = alertDialog$Builder2.a;
                            so8Var.showDialog(eeVar);
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    n15 n15Var = f07Var.f;
                    if (n15Var != null) {
                        arrayList = new f25(Collections.EMPTY_LIST, n15Var.e, f07Var.g);
                    } else {
                        arrayList = new ArrayList(f07Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = so8Var.T;
                    if (t7Var != null) {
                        cm.w1(t7Var.getSearchField());
                    }
                    if (so8Var.c0) {
                        so8Var.m0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = so8Var.X;
                    if (b2 != 1 && b2 != 3) {
                        if (b2 != 2) {
                            i8 = 10;
                            if (b2 != 10) {
                                if (so8Var.Y == null) {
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
                    PhotoViewer.q0().T1(null, so8Var, null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    int i16 = so8Var.L;
                    boolean z5 = so8Var.M;
                    q0.h = i16;
                    q0.n = z5;
                    PhotoViewer.q0().o1(arrayList, i, i6, so8Var.p0, so8Var.B0, so8Var.Y);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i7 = photoViewer.R4) >= 0 && i7 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof i07) {
                        ((i07) obj3).s = photoViewer.k0();
                    }
                }
                photoViewer.m5 = true;
                int indexOf = photoViewer.j7.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.R4 = -1;
                    photoViewer.K1(indexOf);
                }
                photoViewer.m5 = false;
                return;
            case 21:
                kx8 kx8Var = (kx8) obj;
                boolean[] zArr = kx8Var.x;
                if (i == kx8Var.s0) {
                    kx8Var.o0();
                    return;
                } else if (view instanceof f3c) {
                    f3c f3cVar = (f3c) view;
                    boolean z6 = kx8Var.P;
                    gxb gxbVar = kx8Var.U;
                    if (gxbVar != null) {
                        gxbVar.f();
                    }
                    if (kx8Var.M) {
                        int i17 = -kx8Var.S;
                        kx8Var.S = i17;
                        cm.D3(i17, f3cVar, null);
                        uy0.APP_ERROR.a();
                        return;
                    }
                    if (i == kx8Var.v0) {
                        z2 = !kx8Var.K;
                        kx8Var.K = z2;
                    } else {
                        int i18 = kx8Var.y0;
                        if (i == i18) {
                            z2 = !kx8Var.L;
                            kx8Var.L = z2;
                        } else {
                            if (i == kx8Var.z0) {
                                z3 = !kx8Var.N;
                                kx8Var.N = z3;
                                kx8Var.D0();
                                int i19 = kx8Var.y0;
                                if (i19 >= 0 && i18 < 0) {
                                    kx8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    kx8Var.b.s(i18);
                                }
                            } else if (i == kx8Var.w0) {
                                boolean z7 = kx8Var.O;
                                z3 = !z7;
                                kx8Var.O = z3;
                                if (!z7 && kx8Var.P) {
                                    int i20 = kx8Var.n0;
                                    kx8Var.P = false;
                                    kx8Var.D0();
                                    co9 N = kx8Var.c.N(kx8Var.x0);
                                    if (N != null) {
                                        ((f3c) N.a).setChecked(false);
                                    } else {
                                        kx8Var.b.g(kx8Var.x0);
                                    }
                                    kx8Var.b.q(i20, 2);
                                }
                            } else if (kx8Var.R == 0) {
                                z2 = !kx8Var.P;
                                kx8Var.P = z2;
                                int i21 = kx8Var.n0;
                                kx8Var.D0();
                                boolean z8 = kx8Var.P;
                                ix8 ix8Var = kx8Var.b;
                                if (z8) {
                                    ix8Var.p(kx8Var.n0, 2);
                                } else {
                                    ix8Var.q(i21, 2);
                                }
                                if (kx8Var.P && kx8Var.O) {
                                    kx8Var.O = false;
                                    co9 N2 = kx8Var.c.N(kx8Var.w0);
                                    if (N2 != null) {
                                        ((f3c) N2.a).setChecked(false);
                                    } else {
                                        kx8Var.b.g(kx8Var.w0);
                                    }
                                }
                                if (kx8Var.P) {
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
                    if (kx8Var.Q && !kx8Var.P) {
                        kx8Var.c.getChildCount();
                        kx8Var.h.a();
                    }
                    for (int i23 = kx8Var.r0; i23 < kx8Var.r0 + kx8Var.H; i23++) {
                        co9 N4 = kx8Var.c.N(i23);
                        if (N4 != null) {
                            View view2 = N4.a;
                            if (view2 instanceof nx8) {
                                nx8 nx8Var = (nx8) view2;
                                nx8Var.n(kx8Var.P, true);
                                nx8Var.r.a(zArr[i23 - kx8Var.r0], z6);
                                if (nx8Var.getTop() > cm.M(40.0f) && i == kx8Var.x0 && !kx8Var.Q) {
                                    kx8Var.h.c(nx8Var.getCheckBox());
                                    kx8Var.Q = true;
                                }
                            }
                        }
                    }
                    f3cVar.setChecked(z2);
                    kx8Var.r0();
                    return;
                } else {
                    return;
                }
            case 22:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 23:
                i19 i19Var = (i19) obj;
                PremiumPreviewFragment premiumPreviewFragment = i19Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                f19 f19Var = i19Var.e;
                if (view.isEnabled() && (view instanceof v19)) {
                    v19 v19Var = (v19) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(v19Var.getTier());
                    premiumPreviewFragment.G0(true);
                    v19Var.c(true, true);
                    for (int i24 = 0; i24 < f19Var.getChildCount(); i24++) {
                        View childAt = f19Var.getChildAt(i24);
                        if (childAt instanceof v19) {
                            v19 v19Var2 = (v19) childAt;
                            if (v19Var2.getTier() != v19Var.getTier()) {
                                v19Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < f19Var.getHiddenChildCount(); i25++) {
                        View Z = f19Var.Z(i25);
                        if (Z instanceof v19) {
                            v19 v19Var3 = (v19) Z;
                            if (v19Var3.getTier() != v19Var.getTier()) {
                                v19Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < f19Var.getCachedChildCount(); i26++) {
                        View S = f19Var.S(i26);
                        if (S instanceof v19) {
                            v19 v19Var4 = (v19) S;
                            if (v19Var4.getTier() != v19Var.getTier()) {
                                v19Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < f19Var.getAttachedScrapChildCount(); i27++) {
                        View R = f19Var.R(i27);
                        if (R instanceof v19) {
                            v19 v19Var5 = (v19) R;
                            if (v19Var5.getTier() != v19Var.getTier()) {
                                v19Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((k19Var = premiumPreviewFragment.f) == null || k19Var.a.months >= ((k19) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        z4 = false;
                    }
                    cm.U3(frameLayout, z4);
                    return;
                }
                return;
            case 24:
                g09 g09Var = (g09) obj;
                if (view != null) {
                    g09Var.G1(view, true);
                    g09Var.p3 = false;
                    g09Var.C0(0, view.getTop() - ((g09Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), cm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 26:
                m39 m39Var = (m39) obj;
                boolean z10 = m39Var.H;
                if (i == m39Var.x) {
                    ee eeVar2 = ek.L(m39Var.getParentActivity(), on6.M0(2131747519, null), on6.M0(2131747520, null), on6.M0(2131751557, null), new us6(m39Var, (byte) 16), null).a;
                    eeVar2.show();
                    eeVar2.i();
                    return;
                } else if (i == m39Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new kl3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        bp3 bp3Var3 = new bp3(bundle2);
                        eVar2.a = bp3Var3;
                        bp3Var3.H2 = new hl3(eVar2);
                        bp3Var3.onFragmentCreate();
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
                        contactsActivity.Y = new hl3(eVar2);
                        contactsActivity.onFragmentCreate();
                        m39Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle m = xv2.m("isNeverShare", true);
                    if (z10) {
                        m.putInt("chatAddType", 2);
                    }
                    xn5 xn5Var = new xn5(m);
                    xn5Var.x = new j39(m39Var);
                    m39Var.presentFragment(xn5Var);
                    return;
                } else if (i >= m39Var.r && i < m39Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", m39Var.getMessagesController().C0.keyAt(i - m39Var.r));
                        m39Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 27:
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj).R2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).n0(i, view);
                return;
            default:
                qf9 qf9Var = (qf9) obj;
                if ((view instanceof xe9) && (document = ((xe9) view).e) != null) {
                    long j4 = document.id;
                    if (j4 != 0) {
                        tf9 tf9Var = qf9Var.a;
                        if (tf9Var.d != null) {
                            if (!tf9Var.getUserConfig().p() && ((rf9Var = tf9Var.h) == null || !rf9Var.L.contains(Long.valueOf(j4)))) {
                                hg9 hg9Var = tf9Var.d;
                                hg9Var.getClass();
                                hg9Var.d1(0, on6.M0(2131746081, null), on6.M0(2131746079, null));
                                hg9Var.i0();
                                return;
                            }
                            hg9 hg9Var2 = tf9Var.d;
                            hg9Var2.getClass();
                            String str7 = "c:" + j4;
                            HashMap hashMap = hg9Var2.N;
                            if (!hashMap.containsKey(str7)) {
                                rm l = rm.l(hg9Var2.b, 2, document);
                                l.b(hg9Var2);
                                hashMap.put(str7, l);
                            }
                            if (!str7.startsWith("c:")) {
                                str7 = str7.replace("️", "");
                            }
                            ArrayList arrayList11 = hg9Var2.M;
                            int indexOf2 = arrayList11.indexOf(str7);
                            if (indexOf2 >= 0) {
                                arrayList11.remove(indexOf2);
                            } else {
                                if (arrayList11.size() >= 6) {
                                    arrayList11.remove(0);
                                }
                                arrayList11.add(str7);
                            }
                            hg9Var2.c();
                            hg9Var2.i0();
                            rf9 rf9Var2 = tf9Var.h;
                            if (rf9Var2 != null) {
                                ArrayList a = rf9Var2.a();
                                a.remove(Long.valueOf(j4));
                                a.add(0, Long.valueOf(j4));
                                while (a.size() > 21) {
                                    nk4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                while (i9 < a.size()) {
                                    if (i9 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i9));
                                    i9++;
                                }
                                ep7.s1(rf9Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                rf9Var2.N = true;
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
