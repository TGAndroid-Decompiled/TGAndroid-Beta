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
public final class si4 implements fb9 {
    public final byte a;
    public final Object b;

    public si4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void f(int i, View view) {
        mf7 mf7Var;
        boolean z;
        mf7 mf7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        ke keVar;
        String str2;
        c41 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        br8 br8Var;
        byte b = this.a;
        int i8 = 3;
        long j = 0;
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                hj4 hj4Var = (hj4) obj;
                if (view instanceof qia) {
                    hj4Var.e(i, view, ((qia) view).getMessage(), 0);
                    return;
                } else if (view instanceof tia) {
                    hj4Var.e(i, view, ((tia) view).getMessage(), 0);
                    return;
                } else if (view instanceof mia) {
                    hj4Var.e(i, view, ((mia) view).getMessage(), 0);
                    return;
                } else if (view instanceof dx2) {
                    hj4Var.e(i, view, ((dx2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof hh3) {
                    hj4Var.e(i, view, ((hh3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
            case 1:
                jj4 jj4Var = (jj4) obj;
                mm2 mm2Var = jj4Var.s1;
                ArrayList arrayList2 = ((jj4) jj4Var.m1.e).t1;
                if (i < arrayList2.size()) {
                    mf7Var = (mf7) arrayList2.get(i);
                } else {
                    mf7Var = null;
                }
                if (view instanceof my0) {
                    z = ((my0) view).e;
                } else {
                    z = false;
                }
                jl3 jl3Var = (jl3) ((tg2) mm2Var.b).b;
                ArrayList arrayList3 = jl3Var.N2;
                ArrayList y0 = jj4.y0(jl3Var, mf7Var, arrayList3, true, false);
                if (!z) {
                    if (mf7Var != null) {
                        i2 = mf7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > jl3Var.getMessagesController().r4.t1.f() && !jl3Var.getUserConfig().p()) || size > jl3Var.getMessagesController().r4.u1.f()) {
                        Context context = jl3Var.fragmentView.getContext();
                        i3 = ((e) jl3Var).currentAccount;
                        jl3Var.showDialog(new z76(4, i3, null, context, jl3Var));
                        jj4Var.dismiss();
                        return;
                    }
                }
                if (mf7Var != null) {
                    LongSparseIntArray longSparseIntArray = mf7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            mf7Var.i.add((Long) arrayList3.get(i10));
                            mf7Var.h.remove(arrayList3.get(i10));
                        }
                        mf7 mf7Var3 = mf7Var;
                        yh4.H0(mf7Var3, mf7Var.g, mf7Var.b, mf7Var.c, mf7Var.n, mf7Var.m, mf7Var.h, mf7Var.i, longSparseIntArray, false, false, true, true, false, jl3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView D3 = jl3Var.D3();
                        if (D3 != null) {
                            D3.k(j2, 21, Integer.valueOf(arrayList3.size()), mf7Var3, null, null);
                        }
                        jl3Var = jl3Var;
                    } else {
                        mf7 mf7Var4 = mf7Var;
                        if (!y0.isEmpty()) {
                            for (int i11 = 0; i11 < y0.size(); i11++) {
                                mf7Var4.i.remove(y0.get(i11));
                            }
                            mf7Var4.h.addAll(y0);
                            mf7Var2 = mf7Var4;
                            yh4.H0(mf7Var2, mf7Var4.g, mf7Var4.b, mf7Var4.c, mf7Var4.n, mf7Var4.m, mf7Var4.h, mf7Var4.i, longSparseIntArray, false, false, true, true, false, jl3Var, null);
                        } else {
                            mf7Var2 = mf7Var4;
                        }
                        jl3Var = jl3Var;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        }
                        long j3 = j;
                        mf7 mf7Var5 = mf7Var2;
                        UndoView D32 = jl3Var.D3();
                        if (D32 != null) {
                            D32.k(j3, 20, Integer.valueOf(y0.size()), mf7Var5, null, null);
                        }
                    }
                } else {
                    jl3Var.presentFragment(new yh4(null, y0));
                }
                jl3Var.H3(true);
                jj4Var.dismiss();
                return;
            case 2:
                rn4 rn4Var = (rn4) obj;
                Runnable runnable = ((jn4) rn4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    rn4Var.c(false);
                    return;
                }
                return;
            case 3:
                vp4 vp4Var = (vp4) obj;
                ArrayList arrayList4 = vp4Var.a2;
                ArrayList arrayList5 = vp4Var.c2;
                if ((view instanceof tg5) && (i4 = (i - 1) - vp4Var.l2) >= 0 && i4 < arrayList4.size()) {
                    long n = nth.n((bnc) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (vp4Var.b2.contains(Long.valueOf(n))) {
                            int i12 = -vp4Var.w2;
                            vp4Var.w2 = i12;
                            pm.F3(i12, view, null);
                            dy0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = vp4Var.q1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                iqb O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                                if (gd2.V(O0)) {
                                    M0 = rf6.M0(2131750594, null);
                                } else {
                                    M0 = rf6.M0(2131750595, null);
                                }
                                arrayList6.add(O0);
                                str = M0;
                            }
                            if (vp4Var.x2 != n || System.currentTimeMillis() - vp4Var.y2 > 1500) {
                                vp4Var.x2 = n;
                                vp4Var.y2 = System.currentTimeMillis();
                                c41 g = new j41(vp4Var.e2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((tg5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((tg5) view).c(true, true);
                    }
                    vp4Var.Y0(true);
                    vp4Var.Z0();
                    vp4Var.U0(false);
                    return;
                }
                return;
            case 4:
                nz4 nz4Var = (nz4) obj;
                byte b2 = nz4Var.k1;
                ArrayList arrayList7 = nz4Var.l1;
                ArrayList arrayList8 = nz4Var.m1;
                HashSet hashSet = nz4Var.n1;
                if (!nz4Var.Q1 && !(view instanceof jz4)) {
                    if (i == 0) {
                        if (b2 == 0 || nz4Var.o1 == Integer.MAX_VALUE) {
                            if (b2 == 0) {
                                nz4Var.T1 = (!hashSet.isEmpty() || nz4Var.T1) ? false : false;
                                hashSet.clear();
                            } else {
                                boolean y02 = nz4Var.y0();
                                int size2 = arrayList8.size();
                                while (i9 < size2) {
                                    Object obj2 = arrayList8.get(i9);
                                    i9++;
                                    Long valueOf = Long.valueOf(((kz4) obj2).a);
                                    if (y02) {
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
                        nz4Var.T1 = false;
                        kz4 kz4Var = (kz4) arrayList8.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(kz4Var.a))) {
                            if (hashSet.size() >= nz4Var.o1) {
                                pm.F3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = nz4Var.p1;
                                if (str3 != null && (keVar = nz4Var.K1) != null) {
                                    new j41(keVar, nz4Var.K0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(kz4Var.a));
                            if (b2 == 0 && arrayList7.size() > 1 && hashSet.size() == arrayList7.size()) {
                                hashSet.clear();
                            }
                        }
                    }
                    nz4Var.B0();
                    return;
                }
                return;
            case 5:
                ug5 ug5Var = (ug5) obj;
                if (ug5Var.getParentActivity() != null) {
                    if (i != ug5Var.n && i != 0) {
                        if (i == ug5Var.s) {
                            if (ug5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", ug5Var.f.link);
                                    ug5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131748752, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == ug5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ug5Var.getParentActivity());
                            alertDialog$Builder.a.X = rf6.M0(2131745554, null);
                            alertDialog$Builder.a.V = rf6.M0(2131745551, null);
                            alertDialog$Builder.j(rf6.M0(2131745552, null), new dz4(ug5Var, (byte) 13));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            ug5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (ug5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ug5Var.f.link));
                            j41.j(ug5Var).j();
                            return;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 6:
                ((ch5) obj).m0(i, view);
                return;
            case 7:
                gh5 gh5Var = (gh5) obj;
                if (i == gh5Var.b2) {
                    gh5Var.Z1.a.W0(true);
                    gh5Var.dismiss();
                    return;
                } else if (view instanceof nn6) {
                    nn6 nn6Var = (nn6) view;
                    if (!gh5Var.Y1.contains(Long.valueOf(nn6Var.getUserId()))) {
                        gh5Var.Z1.a.a1(nn6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                ((bw5) obj).l0(i, view);
                return;
            case 9:
                oh8 oh8Var = (oh8) obj;
                y18 y18Var = (y18) y18.a().get(i);
                oh8Var.Y0.setTypeface(y18Var.a);
                jc8 e3 = jc8.e(oh8Var.u1);
                String str4 = y18Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                p54 p54Var = oh8Var.w0;
                if (p54Var instanceof rse) {
                    ((rse) p54Var).setTypeface(y18Var);
                }
                oh8Var.v0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).k0(i, view);
                return;
            case 11:
                z76 z76Var = (z76) obj;
                HashSet hashSet2 = z76Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    iqb currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    z76Var.r1();
                    return;
                } else if (view instanceof tg5) {
                    if (z76Var.S1 || ((i5 = z76Var.b2) != 11 && i5 != 34)) {
                        tg5 tg5Var = (tg5) view;
                        Object object = tg5Var.getObject();
                        if (tg5Var.S) {
                            if (object instanceof s8d) {
                                long j4 = ((s8d) object).id;
                                int i14 = -z76Var.O2;
                                z76Var.O2 = i14;
                                pm.F3(i14, tg5Var, null);
                                dy0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = iif.l(gg7.w1(z76Var.a).b2(Long.valueOf(j4)));
                                } else {
                                    str2 = "";
                                }
                                boolean R3 = gg7.w1(z76Var.a).R3();
                                ViewGroup viewGroup = z76Var.b;
                                if (R3) {
                                    K = new j41((FrameLayout) viewGroup, z76Var.K0).Q(2131624228, 36, pm.X2(rf6.a0(null, null, 2131743173, str2)));
                                } else {
                                    K = new j41((FrameLayout) viewGroup, z76Var.K0).K(2131624228, pm.X2(rf6.a0(null, null, 2131743173, str2)), rf6.M0(2131743172, null), new m76(z76Var, (byte) 0));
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
                        tg5Var.c(hashSet2.contains(object), true);
                        z76Var.r1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 12:
            case 13:
                ((i47) obj).i(view);
                return;
            case 14:
                ((w97) obj).onBackPressed();
                return;
            case 15:
                da7 da7Var = (da7) obj;
                int i15 = da7Var.M;
                if (i >= i15 && i < da7Var.N) {
                    z77 z77Var = (z77) da7Var.y.get(i - i15);
                    if (z77Var.K4()) {
                        if (!da7Var.k0(z77Var)) {
                            da7Var.getOrCreateStoryViewer().J(da7Var.getParentActivity(), z77Var.l, b9b.a(da7Var.f));
                            return;
                        }
                        return;
                    }
                    long E0 = z77.E0(z77Var.k);
                    Bundle bundle = new Bundle();
                    if (nth.D(E0)) {
                        bundle.putLong("user_id", E0);
                    } else {
                        bundle.putLong("chat_id", -E0);
                    }
                    bundle.putInt("message_id", z77Var.j1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (da7Var.getMessagesController().C(bundle, da7Var, null, null)) {
                        da7Var.presentFragment(new wu1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 16:
                i18 i18Var = (i18) obj;
                i18Var.m3.accept(Integer.valueOf(i18Var.l3.b(i)));
                jc8 jc8Var = i18Var.l3;
                jc8Var.c.put(Integer.valueOf(jc8Var.f), Integer.valueOf(jc8Var.b(i)));
                jc8Var.e = true;
                return;
            case 17:
                sdb sdbVar = (sdb) obj;
                y18 y18Var2 = (y18) y18.a().get(i);
                sdbVar.P0.setTypeface(y18Var2.a);
                jc8 e4 = jc8.e(sdbVar.l1);
                String str5 = y18Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                p54 p54Var2 = sdbVar.n0;
                if (p54Var2 instanceof rse) {
                    ((rse) p54Var2).setTypeface(y18Var2);
                }
                sdbVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).z0(i, view);
                return;
            case 19:
                v98 v98Var = (v98) obj;
                v98Var.a(i, true);
                h98 h98Var = v98Var.h;
                if (h98Var != null) {
                    h98Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                pe8 pe8Var = (pe8) obj;
                ArrayList arrayList9 = pe8Var.n;
                ArrayList arrayList10 = pe8Var.f;
                ur6 ur6Var = pe8Var.N;
                if (ur6Var == null) {
                    boolean isEmpty = arrayList10.isEmpty();
                    arrayList = arrayList10;
                    if (isEmpty) {
                        if (i < arrayList9.size()) {
                            String str6 = (String) arrayList9.get(i);
                            oe8 oe8Var = pe8Var.x0;
                            if (oe8Var != null) {
                                oe8Var.K(str6);
                                return;
                            }
                            pe8Var.T.getSearchField().setText(str6);
                            pe8Var.T.getSearchField().setSelection(str6.length());
                            pe8Var.n0(pe8Var.T.getSearchField());
                            return;
                        } else if (i == arrayList9.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pe8Var.getParentActivity());
                            alertDialog$Builder2.a.V = rf6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = rf6.M0(2131751984, null);
                            alertDialog$Builder2.j(rf6.M0(2131752022, null), new he8(pe8Var, (byte) 0));
                            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                            bf bfVar = alertDialog$Builder2.a;
                            pe8Var.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    wv4 wv4Var = ur6Var.f;
                    if (wv4Var != null) {
                        arrayList = new ow4(Collections.EMPTY_LIST, wv4Var.e, ur6Var.g);
                    } else {
                        arrayList = new ArrayList(ur6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = pe8Var.T;
                    if (t7Var != null) {
                        pm.x1(t7Var.getSearchField());
                    }
                    if (pe8Var.c0) {
                        pe8Var.m0(view, arrayList.get(i));
                        return;
                    }
                    byte b3 = pe8Var.X;
                    if (b3 != 1 && b3 != 3) {
                        if (b3 != 2) {
                            i8 = 10;
                            if (b3 != 10) {
                                if (pe8Var.Y == null) {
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
                    PhotoViewer.q0().U1(null, pe8Var, null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    int i16 = pe8Var.L;
                    boolean z5 = pe8Var.M;
                    q0.h = i16;
                    q0.n = z5;
                    PhotoViewer.q0().p1(arrayList, i, i6, pe8Var.p0, pe8Var.B0, pe8Var.Y);
                    return;
                }
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!photoViewer.j7.isEmpty() && (i7 = photoViewer.R4) >= 0 && i7 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof xr6) {
                        ((xr6) obj3).s = photoViewer.k0();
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
                fn8 fn8Var = (fn8) obj;
                boolean[] zArr = fn8Var.x;
                if (i == fn8Var.s0) {
                    fn8Var.o0();
                    return;
                } else if (view instanceof vre) {
                    vre vreVar = (vre) view;
                    boolean z6 = fn8Var.P;
                    bib bibVar = fn8Var.U;
                    if (bibVar != null) {
                        bibVar.f();
                    }
                    if (fn8Var.M) {
                        int i17 = -fn8Var.S;
                        fn8Var.S = i17;
                        pm.F3(i17, vreVar, null);
                        dy0.APP_ERROR.a();
                        return;
                    }
                    if (i == fn8Var.v0) {
                        z2 = !fn8Var.K;
                        fn8Var.K = z2;
                    } else {
                        int i18 = fn8Var.y0;
                        if (i == i18) {
                            z2 = !fn8Var.L;
                            fn8Var.L = z2;
                        } else {
                            if (i == fn8Var.z0) {
                                z3 = !fn8Var.N;
                                fn8Var.N = z3;
                                fn8Var.C0();
                                int i19 = fn8Var.y0;
                                if (i19 >= 0 && i18 < 0) {
                                    fn8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    fn8Var.b.s(i18);
                                }
                            } else if (i == fn8Var.w0) {
                                boolean z7 = fn8Var.O;
                                z3 = !z7;
                                fn8Var.O = z3;
                                if (!z7 && fn8Var.P) {
                                    int i20 = fn8Var.n0;
                                    fn8Var.P = false;
                                    fn8Var.C0();
                                    rc9 N = fn8Var.c.N(fn8Var.x0);
                                    if (N != null) {
                                        ((vre) N.a).setChecked(false);
                                    } else {
                                        fn8Var.b.g(fn8Var.x0);
                                    }
                                    fn8Var.b.q(i20, 2);
                                }
                            } else if (fn8Var.R == 0) {
                                z2 = !fn8Var.P;
                                fn8Var.P = z2;
                                int i21 = fn8Var.n0;
                                fn8Var.C0();
                                boolean z8 = fn8Var.P;
                                st stVar = fn8Var.b;
                                if (z8) {
                                    stVar.p(fn8Var.n0, 2);
                                } else {
                                    stVar.q(i21, 2);
                                }
                                if (fn8Var.P && fn8Var.O) {
                                    fn8Var.O = false;
                                    rc9 N2 = fn8Var.c.N(fn8Var.w0);
                                    if (N2 != null) {
                                        ((vre) N2.a).setChecked(false);
                                    } else {
                                        fn8Var.b.g(fn8Var.w0);
                                    }
                                }
                                if (fn8Var.P) {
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
                    if (fn8Var.Q && !fn8Var.P) {
                        fn8Var.c.getChildCount();
                        fn8Var.h.a();
                    }
                    for (int i23 = fn8Var.r0; i23 < fn8Var.r0 + fn8Var.H; i23++) {
                        rc9 N3 = fn8Var.c.N(i23);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof in8) {
                                in8 in8Var = (in8) view2;
                                in8Var.n(fn8Var.P, true);
                                in8Var.r.a(zArr[i23 - fn8Var.r0], z6);
                                if (in8Var.getTop() > pm.M(40.0f) && i == fn8Var.x0 && !fn8Var.Q) {
                                    fn8Var.h.c(in8Var.getCheckBox());
                                    fn8Var.Q = true;
                                }
                            }
                        }
                    }
                    vreVar.setChecked(z2);
                    fn8Var.r0();
                    return;
                } else {
                    return;
                }
            case 23:
                ((PremiumPreviewFragment) obj).A0(i, view);
                return;
            case 24:
                zq8 zq8Var = (zq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = zq8Var.n;
                ArrayList arrayList11 = premiumPreviewFragment.d;
                xq8 xq8Var = zq8Var.e;
                if (view.isEnabled() && (view instanceof lr8)) {
                    lr8 lr8Var = (lr8) view;
                    premiumPreviewFragment.e = arrayList11.indexOf(lr8Var.getTier());
                    premiumPreviewFragment.F0(true);
                    lr8Var.c(true, true);
                    for (int i24 = 0; i24 < xq8Var.getChildCount(); i24++) {
                        View childAt = xq8Var.getChildAt(i24);
                        if (childAt instanceof lr8) {
                            lr8 lr8Var2 = (lr8) childAt;
                            if (lr8Var2.getTier() != lr8Var.getTier()) {
                                lr8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < xq8Var.getHiddenChildCount(); i25++) {
                        View Z = xq8Var.Z(i25);
                        if (Z instanceof lr8) {
                            lr8 lr8Var3 = (lr8) Z;
                            if (lr8Var3.getTier() != lr8Var.getTier()) {
                                lr8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < xq8Var.getCachedChildCount(); i26++) {
                        View S = xq8Var.S(i26);
                        if (S instanceof lr8) {
                            lr8 lr8Var4 = (lr8) S;
                            if (lr8Var4.getTier() != lr8Var.getTier()) {
                                lr8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < xq8Var.getAttachedScrapChildCount(); i27++) {
                        View R = xq8Var.R(i27);
                        if (R instanceof lr8) {
                            lr8 lr8Var5 = (lr8) R;
                            if (lr8Var5.getTier() != lr8Var.getTier()) {
                                lr8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((br8Var = premiumPreviewFragment.f) == null || br8Var.a.months >= ((br8) arrayList11.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        z4 = false;
                    }
                    pm.W3(frameLayout, z4);
                    return;
                }
                return;
            case 25:
                aq8 aq8Var = (aq8) obj;
                if (view != null) {
                    aq8Var.I1(view, true);
                    aq8Var.o3 = false;
                    aq8Var.C0(0, view.getTop() - ((aq8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), pm.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                xs8 xs8Var = (xs8) obj;
                boolean z10 = xs8Var.H;
                if (i == xs8Var.x) {
                    bf bfVar2 = sk.L(xs8Var.getParentActivity(), rf6.M0(2131747445, null), rf6.M0(2131747446, null), rf6.M0(2131751521, null), new uj6(xs8Var, (byte) 18), null).a;
                    bfVar2.show();
                    bfVar2.i();
                    return;
                } else if (i == xs8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new th3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        jl3 jl3Var2 = new jl3(bundle2);
                        eVar2.a = jl3Var2;
                        jl3Var2.H2 = new qh3(eVar2);
                        jl3Var2.onFragmentCreate();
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
                        contactsActivity.Y = new qh3(eVar2);
                        contactsActivity.onFragmentCreate();
                        xs8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle m = os2.m("isNeverShare", true);
                    if (z10) {
                        m.putInt("chatAddType", 2);
                    }
                    mg5 mg5Var = new mg5(m);
                    mg5Var.x = new ws8(xs8Var);
                    xs8Var.presentFragment(mg5Var);
                    return;
                } else if (i >= xs8Var.r && i < xs8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", xs8Var.getMessagesController().C0.keyAt(i - xs8Var.r));
                        xs8Var.presentFragment(new ProfileActivity(bundle4, null));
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
