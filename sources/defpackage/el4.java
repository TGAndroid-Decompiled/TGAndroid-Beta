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
public final class el4 implements qg9 {
    public final byte a;
    public final Object b;

    public el4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void f(int i, View view) {
        sj7 sj7Var;
        boolean z;
        sj7 sj7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        ie ieVar;
        String str2;
        o41 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        aw8 aw8Var;
        byte b = this.a;
        int i8 = 3;
        long j = 0;
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                vl4 vl4Var = (vl4) obj;
                if (view instanceof cpa) {
                    vl4Var.e(i, view, ((cpa) view).getMessage(), 0);
                    return;
                } else if (view instanceof fpa) {
                    vl4Var.e(i, view, ((fpa) view).getMessage(), 0);
                    return;
                } else if (view instanceof yoa) {
                    vl4Var.e(i, view, ((yoa) view).getMessage(), 0);
                    return;
                } else if (view instanceof sy2) {
                    vl4Var.e(i, view, ((sy2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof yi3) {
                    vl4Var.e(i, view, ((yi3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
            case 1:
                xl4 xl4Var = (xl4) obj;
                ao2 ao2Var = xl4Var.s1;
                ArrayList arrayList2 = ((xl4) xl4Var.m1.e).t1;
                if (i < arrayList2.size()) {
                    sj7Var = (sj7) arrayList2.get(i);
                } else {
                    sj7Var = null;
                }
                if (view instanceof xy0) {
                    z = ((xy0) view).e;
                } else {
                    z = false;
                }
                an3 an3Var = (an3) ((gi2) ao2Var.b).b;
                ArrayList arrayList3 = an3Var.N2;
                ArrayList z0 = xl4.z0(an3Var, sj7Var, arrayList3, true, false);
                if (!z) {
                    if (sj7Var != null) {
                        i2 = sj7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = z0.size() + i2;
                    if ((size > an3Var.getMessagesController().r4.t1.f() && !an3Var.getUserConfig().p()) || size > an3Var.getMessagesController().r4.u1.f()) {
                        Context context = an3Var.fragmentView.getContext();
                        i3 = ((e) an3Var).currentAccount;
                        an3Var.showDialog(new kb6(4, i3, null, context, an3Var));
                        xl4Var.dismiss();
                        return;
                    }
                }
                if (sj7Var != null) {
                    LongSparseIntArray longSparseIntArray = sj7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            sj7Var.i.add((Long) arrayList3.get(i10));
                            sj7Var.h.remove(arrayList3.get(i10));
                        }
                        sj7 sj7Var3 = sj7Var;
                        ik4.H0(sj7Var3, sj7Var.g, sj7Var.b, sj7Var.c, sj7Var.n, sj7Var.m, sj7Var.h, sj7Var.i, longSparseIntArray, false, false, true, true, false, an3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView D3 = an3Var.D3();
                        if (D3 != null) {
                            D3.k(j2, 21, Integer.valueOf(arrayList3.size()), sj7Var3, null, null);
                        }
                        an3Var = an3Var;
                    } else {
                        sj7 sj7Var4 = sj7Var;
                        if (!z0.isEmpty()) {
                            for (int i11 = 0; i11 < z0.size(); i11++) {
                                sj7Var4.i.remove(z0.get(i11));
                            }
                            sj7Var4.h.addAll(z0);
                            sj7Var2 = sj7Var4;
                            ik4.H0(sj7Var2, sj7Var4.g, sj7Var4.b, sj7Var4.c, sj7Var4.n, sj7Var4.m, sj7Var4.h, sj7Var4.i, longSparseIntArray, false, false, true, true, false, an3Var, null);
                        } else {
                            sj7Var2 = sj7Var4;
                        }
                        an3Var = an3Var;
                        if (z0.size() == 1) {
                            j = ((Long) z0.get(0)).longValue();
                        }
                        long j3 = j;
                        sj7 sj7Var5 = sj7Var2;
                        UndoView D32 = an3Var.D3();
                        if (D32 != null) {
                            D32.k(j3, 20, Integer.valueOf(z0.size()), sj7Var5, null, null);
                        }
                    }
                } else {
                    an3Var.presentFragment(new ik4(null, z0));
                }
                an3Var.H3(true);
                xl4Var.dismiss();
                return;
            case 2:
                dq4 dq4Var = (dq4) obj;
                Runnable runnable = ((vp4) dq4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    dq4Var.c(false);
                    return;
                }
                return;
            case 3:
                js4 js4Var = (js4) obj;
                ArrayList arrayList4 = js4Var.a2;
                ArrayList arrayList5 = js4Var.c2;
                if ((view instanceof sj5) && (i4 = (i - 1) - js4Var.l2) >= 0 && i4 < arrayList4.size()) {
                    long n = gj3.n((ukc) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (js4Var.b2.contains(Long.valueOf(n))) {
                            int i12 = -js4Var.w2;
                            js4Var.w2 = i12;
                            nm.F3(i12, view, null);
                            oy0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = js4Var.q1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                bxb O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                                if (qe2.V(O0)) {
                                    M0 = fj6.M0(2131750594, null);
                                } else {
                                    M0 = fj6.M0(2131750595, null);
                                }
                                arrayList6.add(O0);
                                str = M0;
                            }
                            if (js4Var.x2 != n || System.currentTimeMillis() - js4Var.y2 > 1500) {
                                js4Var.x2 = n;
                                js4Var.y2 = System.currentTimeMillis();
                                o41 g = new v41(js4Var.e2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((sj5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((sj5) view).c(true, true);
                    }
                    js4Var.Y0(true);
                    js4Var.Z0();
                    js4Var.U0(false);
                    return;
                }
                return;
            case 4:
                c25 c25Var = (c25) obj;
                byte b2 = c25Var.k1;
                ArrayList arrayList7 = c25Var.l1;
                ArrayList arrayList8 = c25Var.m1;
                HashSet hashSet = c25Var.n1;
                if (!c25Var.Q1 && !(view instanceof y15)) {
                    if (i == 0) {
                        if (b2 == 0 || c25Var.o1 == Integer.MAX_VALUE) {
                            if (b2 == 0) {
                                c25Var.T1 = (!hashSet.isEmpty() || c25Var.T1) ? false : false;
                                hashSet.clear();
                            } else {
                                boolean z02 = c25Var.z0();
                                int size2 = arrayList8.size();
                                while (i9 < size2) {
                                    Object obj2 = arrayList8.get(i9);
                                    i9++;
                                    Long valueOf = Long.valueOf(((z15) obj2).a);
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
                        c25Var.T1 = false;
                        z15 z15Var = (z15) arrayList8.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(z15Var.a))) {
                            if (hashSet.size() >= c25Var.o1) {
                                nm.F3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = c25Var.p1;
                                if (str3 != null && (ieVar = c25Var.K1) != null) {
                                    new v41(ieVar, c25Var.K0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(z15Var.a));
                            if (b2 == 0 && arrayList7.size() > 1 && hashSet.size() == arrayList7.size()) {
                                hashSet.clear();
                            }
                        }
                    }
                    c25Var.C0();
                    return;
                }
                return;
            case 5:
                tj5 tj5Var = (tj5) obj;
                if (tj5Var.getParentActivity() != null) {
                    if (i != tj5Var.n && i != 0) {
                        if (i == tj5Var.s) {
                            if (tj5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", tj5Var.f.link);
                                    tj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131748752, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == tj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tj5Var.getParentActivity());
                            alertDialog$Builder.a.X = fj6.M0(2131745554, null);
                            alertDialog$Builder.a.V = fj6.M0(2131745551, null);
                            alertDialog$Builder.j(fj6.M0(2131745552, null), new t15(tj5Var, (byte) 13));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            tj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (tj5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tj5Var.f.link));
                            v41.j(tj5Var).j();
                            return;
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                ((ek5) obj).n0(i, view);
                return;
            case 7:
                ik5 ik5Var = (ik5) obj;
                if (i == ik5Var.b2) {
                    ik5Var.Z1.a.W0(true);
                    ik5Var.dismiss();
                    return;
                } else if (view instanceof fr6) {
                    fr6 fr6Var = (fr6) view;
                    if (!ik5Var.Y1.contains(Long.valueOf(fr6Var.getUserId()))) {
                        ik5Var.Z1.a.a1(fr6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                ((mz5) obj).m0(i, view);
                return;
            case 9:
                jm8 jm8Var = (jm8) obj;
                i68 i68Var = (i68) i68.a().get(i);
                jm8Var.Y0.setTypeface(i68Var.a);
                fh8 e3 = fh8.e(jm8Var.u1);
                String str4 = i68Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                o74 o74Var = jm8Var.w0;
                if (o74Var instanceof pje) {
                    ((pje) o74Var).setTypeface(i68Var);
                }
                jm8Var.v0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).l0(i, view);
                return;
            case 11:
                kb6 kb6Var = (kb6) obj;
                HashSet hashSet2 = kb6Var.s2;
                if (view instanceof lb) {
                    lb lbVar = (lb) view;
                    bxb currentChannel = lbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    lbVar.r.a(hashSet2.contains(currentChannel), true);
                    kb6Var.r1();
                    return;
                } else if (view instanceof sj5) {
                    if (kb6Var.S1 || ((i5 = kb6Var.b2) != 11 && i5 != 34)) {
                        sj5 sj5Var = (sj5) view;
                        Object object = sj5Var.getObject();
                        if (sj5Var.S) {
                            if (object instanceof k2d) {
                                long j4 = ((k2d) object).id;
                                int i14 = -kb6Var.O2;
                                kb6Var.O2 = i14;
                                nm.F3(i14, sj5Var, null);
                                oy0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = faf.l(mk7.w1(kb6Var.a).b2(Long.valueOf(j4)));
                                } else {
                                    str2 = "";
                                }
                                boolean R3 = mk7.w1(kb6Var.a).R3();
                                ViewGroup viewGroup = kb6Var.b;
                                if (R3) {
                                    K = new v41((FrameLayout) viewGroup, kb6Var.K0).Q(2131624228, 36, nm.X2(fj6.a0(null, null, 2131743175, str2)));
                                } else {
                                    K = new v41((FrameLayout) viewGroup, kb6Var.K0).K(2131624228, nm.X2(fj6.a0(null, null, 2131743175, str2)), fj6.M0(2131743174, null), new wa6(kb6Var, (byte) 0));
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
                        sj5Var.c(hashSet2.contains(object), true);
                        kb6Var.r1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 12:
            case 13:
                ((g87) obj).h(view);
                return;
            case 14:
                ((be7) obj).onBackPressed();
                return;
            case 15:
                je7 je7Var = (je7) obj;
                int i15 = je7Var.M;
                if (i >= i15 && i < je7Var.N) {
                    dc7 dc7Var = (dc7) je7Var.y.get(i - i15);
                    if (dc7Var.K4()) {
                        if (!je7Var.l0(dc7Var)) {
                            je7Var.getOrCreateStoryViewer().J(je7Var.getParentActivity(), dc7Var.l, fgb.a(je7Var.f));
                            return;
                        }
                        return;
                    }
                    long E0 = dc7.E0(dc7Var.k);
                    Bundle bundle = new Bundle();
                    if (gj3.D(E0)) {
                        bundle.putLong("user_id", E0);
                    } else {
                        bundle.putLong("chat_id", -E0);
                    }
                    bundle.putInt("message_id", dc7Var.j1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (je7Var.getMessagesController().C(bundle, je7Var, null, null)) {
                        je7Var.presentFragment(new yv1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 16:
                s58 s58Var = (s58) obj;
                s58Var.m3.accept(Integer.valueOf(s58Var.l3.b(i)));
                fh8 fh8Var = s58Var.l3;
                fh8Var.c.put(Integer.valueOf(fh8Var.f), Integer.valueOf(fh8Var.b(i)));
                fh8Var.e = true;
                return;
            case 17:
                wkb wkbVar = (wkb) obj;
                i68 i68Var2 = (i68) i68.a().get(i);
                wkbVar.P0.setTypeface(i68Var2.a);
                fh8 e4 = fh8.e(wkbVar.l1);
                String str5 = i68Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                o74 o74Var2 = wkbVar.n0;
                if (o74Var2 instanceof pje) {
                    ((pje) o74Var2).setTypeface(i68Var2);
                }
                wkbVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                me8 me8Var = (me8) obj;
                me8Var.a(i, true);
                xd8 xd8Var = me8Var.h;
                if (xd8Var != null) {
                    xd8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                kj8 kj8Var = (kj8) obj;
                ArrayList arrayList9 = kj8Var.n;
                ArrayList arrayList10 = kj8Var.f;
                rv6 rv6Var = kj8Var.N;
                if (rv6Var == null) {
                    boolean isEmpty = arrayList10.isEmpty();
                    arrayList = arrayList10;
                    if (isEmpty) {
                        if (i < arrayList9.size()) {
                            String str6 = (String) arrayList9.get(i);
                            jj8 jj8Var = kj8Var.x0;
                            if (jj8Var != null) {
                                jj8Var.n0(str6);
                                return;
                            }
                            kj8Var.T.getSearchField().setText(str6);
                            kj8Var.T.getSearchField().setSelection(str6.length());
                            kj8Var.o0(kj8Var.T.getSearchField());
                            return;
                        } else if (i == arrayList9.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kj8Var.getParentActivity());
                            alertDialog$Builder2.a.V = fj6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = fj6.M0(2131751984, null);
                            alertDialog$Builder2.j(fj6.M0(2131752022, null), new dj8(kj8Var, (byte) 0));
                            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                            ze zeVar = alertDialog$Builder2.a;
                            kj8Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    my4 my4Var = rv6Var.f;
                    if (my4Var != null) {
                        arrayList = new ez4(Collections.EMPTY_LIST, my4Var.e, rv6Var.g);
                    } else {
                        arrayList = new ArrayList(rv6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    r7 r7Var = kj8Var.T;
                    if (r7Var != null) {
                        nm.x1(r7Var.getSearchField());
                    }
                    if (kj8Var.c0) {
                        kj8Var.n0(view, arrayList.get(i));
                        return;
                    }
                    byte b3 = kj8Var.X;
                    if (b3 != 1 && b3 != 3) {
                        if (b3 != 2) {
                            i8 = 10;
                            if (b3 != 10) {
                                if (kj8Var.Y == null) {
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
                    PhotoViewer.s0().U1(null, kj8Var, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    int i16 = kj8Var.L;
                    boolean z5 = kj8Var.M;
                    s0.h = i16;
                    s0.n = z5;
                    PhotoViewer.s0().p1(arrayList, i, i6, kj8Var.p0, kj8Var.B0, kj8Var.Y);
                    return;
                }
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!photoViewer.j7.isEmpty() && (i7 = photoViewer.R4) >= 0 && i7 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof uv6) {
                        ((uv6) obj3).s = photoViewer.m0();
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
                as8 as8Var = (as8) obj;
                boolean[] zArr = as8Var.x;
                if (i == as8Var.s0) {
                    as8Var.p0();
                    return;
                } else if (view instanceof tie) {
                    tie tieVar = (tie) view;
                    boolean z6 = as8Var.P;
                    mpb mpbVar = as8Var.U;
                    if (mpbVar != null) {
                        mpbVar.f();
                    }
                    if (as8Var.M) {
                        int i17 = -as8Var.S;
                        as8Var.S = i17;
                        nm.F3(i17, tieVar, null);
                        oy0.APP_ERROR.a();
                        return;
                    }
                    if (i == as8Var.v0) {
                        z2 = !as8Var.K;
                        as8Var.K = z2;
                    } else {
                        int i18 = as8Var.y0;
                        if (i == i18) {
                            z2 = !as8Var.L;
                            as8Var.L = z2;
                        } else {
                            if (i == as8Var.z0) {
                                z3 = !as8Var.N;
                                as8Var.N = z3;
                                as8Var.D0();
                                int i19 = as8Var.y0;
                                if (i19 >= 0 && i18 < 0) {
                                    as8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    as8Var.b.s(i18);
                                }
                            } else if (i == as8Var.w0) {
                                boolean z7 = as8Var.O;
                                z3 = !z7;
                                as8Var.O = z3;
                                if (!z7 && as8Var.P) {
                                    int i20 = as8Var.n0;
                                    as8Var.P = false;
                                    as8Var.D0();
                                    ci9 N = as8Var.c.N(as8Var.x0);
                                    if (N != null) {
                                        ((tie) N.a).setChecked(false);
                                    } else {
                                        as8Var.b.g(as8Var.x0);
                                    }
                                    as8Var.b.q(i20, 2);
                                }
                            } else if (as8Var.R == 0) {
                                z2 = !as8Var.P;
                                as8Var.P = z2;
                                int i21 = as8Var.n0;
                                as8Var.D0();
                                boolean z8 = as8Var.P;
                                yr8 yr8Var = as8Var.b;
                                if (z8) {
                                    yr8Var.p(as8Var.n0, 2);
                                } else {
                                    yr8Var.q(i21, 2);
                                }
                                if (as8Var.P && as8Var.O) {
                                    as8Var.O = false;
                                    ci9 N2 = as8Var.c.N(as8Var.w0);
                                    if (N2 != null) {
                                        ((tie) N2.a).setChecked(false);
                                    } else {
                                        as8Var.b.g(as8Var.w0);
                                    }
                                }
                                if (as8Var.P) {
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
                    if (as8Var.Q && !as8Var.P) {
                        as8Var.c.getChildCount();
                        as8Var.h.a();
                    }
                    for (int i23 = as8Var.r0; i23 < as8Var.r0 + as8Var.H; i23++) {
                        ci9 N3 = as8Var.c.N(i23);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof ds8) {
                                ds8 ds8Var = (ds8) view2;
                                ds8Var.n(as8Var.P, true);
                                ds8Var.r.a(zArr[i23 - as8Var.r0], z6);
                                if (ds8Var.getTop() > nm.M(40.0f) && i == as8Var.x0 && !as8Var.Q) {
                                    as8Var.h.c(ds8Var.getCheckBox());
                                    as8Var.Q = true;
                                }
                            }
                        }
                    }
                    tieVar.setChecked(z2);
                    as8Var.s0();
                    return;
                } else {
                    return;
                }
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                yv8 yv8Var = (yv8) obj;
                PremiumPreviewFragment premiumPreviewFragment = yv8Var.n;
                ArrayList arrayList11 = premiumPreviewFragment.d;
                wv8 wv8Var = yv8Var.e;
                if (view.isEnabled() && (view instanceof kw8)) {
                    kw8 kw8Var = (kw8) view;
                    premiumPreviewFragment.e = arrayList11.indexOf(kw8Var.getTier());
                    premiumPreviewFragment.G0(true);
                    kw8Var.c(true, true);
                    for (int i24 = 0; i24 < wv8Var.getChildCount(); i24++) {
                        View childAt = wv8Var.getChildAt(i24);
                        if (childAt instanceof kw8) {
                            kw8 kw8Var2 = (kw8) childAt;
                            if (kw8Var2.getTier() != kw8Var.getTier()) {
                                kw8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < wv8Var.getHiddenChildCount(); i25++) {
                        View Z = wv8Var.Z(i25);
                        if (Z instanceof kw8) {
                            kw8 kw8Var3 = (kw8) Z;
                            if (kw8Var3.getTier() != kw8Var.getTier()) {
                                kw8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < wv8Var.getCachedChildCount(); i26++) {
                        View S = wv8Var.S(i26);
                        if (S instanceof kw8) {
                            kw8 kw8Var4 = (kw8) S;
                            if (kw8Var4.getTier() != kw8Var.getTier()) {
                                kw8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < wv8Var.getAttachedScrapChildCount(); i27++) {
                        View R = wv8Var.R(i27);
                        if (R instanceof kw8) {
                            kw8 kw8Var5 = (kw8) R;
                            if (kw8Var5.getTier() != kw8Var.getTier()) {
                                kw8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((aw8Var = premiumPreviewFragment.f) == null || aw8Var.a.months >= ((aw8) arrayList11.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        z4 = false;
                    }
                    nm.W3(frameLayout, z4);
                    return;
                }
                return;
            case 25:
                xu8 xu8Var = (xu8) obj;
                if (view != null) {
                    xu8Var.I1(view, true);
                    xu8Var.o3 = false;
                    xu8Var.C0(0, view.getTop() - ((xu8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), nm.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                xx8 xx8Var = (xx8) obj;
                boolean z10 = xx8Var.H;
                if (i == xx8Var.x) {
                    ze zeVar2 = qk.L(xx8Var.getParentActivity(), fj6.M0(2131747445, null), fj6.M0(2131747446, null), fj6.M0(2131751521, null), new ln6(xx8Var, (byte) 18), null).a;
                    zeVar2.show();
                    zeVar2.i();
                    return;
                } else if (i == xx8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new kj3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        an3 an3Var2 = new an3(bundle2);
                        eVar2.a = an3Var2;
                        an3Var2.H2 = new hj3(eVar2);
                        an3Var2.onFragmentCreate();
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
                        contactsActivity.Y = new hj3(eVar2);
                        contactsActivity.onFragmentCreate();
                        xx8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle m = eu2.m("isNeverShare", true);
                    if (z10) {
                        m.putInt("chatAddType", 2);
                    }
                    lj5 lj5Var = new lj5(m);
                    lj5Var.x = new wx8(xx8Var);
                    xx8Var.presentFragment(lj5Var);
                    return;
                } else if (i >= xx8Var.r && i < xx8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", xx8Var.getMessagesController().C0.keyAt(i - xx8Var.r));
                        xx8Var.presentFragment(new ProfileActivity(bundle4, null));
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
