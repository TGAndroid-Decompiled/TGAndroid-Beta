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
public final class di4 implements fa9 {
    public final byte a;
    public final Object b;

    public di4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        ke7 ke7Var;
        boolean z;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        w21 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        gp8 gp8Var;
        TLRPC.Document document;
        f39 f39Var;
        z69 z69Var;
        byte b = this.a;
        String str2 = "";
        long j = 0;
        int i8 = 0;
        r13 = false;
        r13 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ei4 ei4Var = (ei4) obj;
                hu2 hu2Var = ei4Var.t1;
                ArrayList arrayList2 = ((ei4) ei4Var.n1.e).u1;
                if (i < arrayList2.size()) {
                    ke7Var = (ke7) arrayList2.get(i);
                } else {
                    ke7Var = null;
                }
                if (view instanceof hx0) {
                    z = ((hx0) view).e;
                } else {
                    z = false;
                }
                gk3 gk3Var = (gk3) ((ug2) hu2Var.b).b;
                ArrayList arrayList3 = gk3Var.K2;
                ArrayList E0 = ei4.E0(gk3Var, ke7Var, arrayList3, true, false);
                if (!z) {
                    if (ke7Var != null) {
                        i2 = ke7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = E0.size() + i2;
                    if ((size > gk3Var.getMessagesController().l4.k1.f() && !gk3Var.getUserConfig().p()) || size > gk3Var.getMessagesController().l4.l1.f()) {
                        Context context = gk3Var.fragmentView.getContext();
                        i3 = ((e) gk3Var).currentAccount;
                        gk3Var.showDialog(new s66(4, i3, null, context, gk3Var));
                        ei4Var.dismiss();
                        return;
                    }
                }
                if (ke7Var != null) {
                    LongSparseIntArray longSparseIntArray = ke7Var.j;
                    if (z) {
                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                            ke7Var.i.add((Long) arrayList3.get(i9));
                            ke7Var.h.remove(arrayList3.get(i9));
                        }
                        qg4.y0(ke7Var, ke7Var.g, ke7Var.b, ke7Var.c, ke7Var.n, ke7Var.m, ke7Var.h, ke7Var.i, longSparseIntArray, false, false, true, true, false, gk3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        ke7 ke7Var2 = ke7Var;
                        UndoView v3 = gk3Var.v3();
                        if (v3 != null) {
                            v3.k(j2, 21, Integer.valueOf(arrayList3.size()), ke7Var2, null, null);
                        }
                        gk3Var = gk3Var;
                    } else {
                        if (!E0.isEmpty()) {
                            for (int i10 = 0; i10 < E0.size(); i10++) {
                                ke7Var.i.remove(E0.get(i10));
                            }
                            ke7Var.h.addAll(E0);
                            qg4.y0(ke7Var, ke7Var.g, ke7Var.b, ke7Var.c, ke7Var.n, ke7Var.m, ke7Var.h, ke7Var.i, longSparseIntArray, false, false, true, true, false, gk3Var, null);
                        }
                        gk3Var = gk3Var;
                        if (E0.size() == 1) {
                            j = ((Long) E0.get(0)).longValue();
                        }
                        long j3 = j;
                        ke7 ke7Var3 = ke7Var;
                        UndoView v32 = gk3Var.v3();
                        if (v32 != null) {
                            v32.k(j3, 20, Integer.valueOf(E0.size()), ke7Var3, null, null);
                        }
                    }
                } else {
                    gk3Var.presentFragment(new qg4(null, E0));
                }
                gk3Var.z3(true);
                ei4Var.dismiss();
                return;
            case 1:
                mm4 mm4Var = (mm4) obj;
                Runnable runnable = ((em4) mm4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    mm4Var.c(false);
                    return;
                }
                return;
            case 2:
                so4 so4Var = (so4) obj;
                ArrayList arrayList4 = so4Var.b2;
                ArrayList arrayList5 = so4Var.d2;
                if ((view instanceof df5) && (i4 = (i - 1) - so4Var.m2) >= 0 && i4 < arrayList4.size()) {
                    long n = ig3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (so4Var.c2.contains(Long.valueOf(n))) {
                            int i11 = -so4Var.x2;
                            so4Var.x2 = i11;
                            hl.B3(i11, view, null);
                            yw0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i12 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = so4Var.r1;
                            if (i12 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (gd2.V(M02)) {
                                    M0 = xd6.M0(2131750628, null);
                                } else {
                                    M0 = xd6.M0(2131750629, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (so4Var.y2 != n || System.currentTimeMillis() - so4Var.z2 > 1500) {
                                so4Var.y2 = n;
                                so4Var.z2 = System.currentTimeMillis();
                                w21 g = new e31(so4Var.f2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((df5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((df5) view).c(true, true);
                    }
                    so4Var.d1(true);
                    so4Var.e1();
                    so4Var.Z0(false);
                    return;
                }
                return;
            case 3:
                ff5 ff5Var = (ff5) obj;
                if (ff5Var.getParentActivity() != null) {
                    if (i != ff5Var.n && i != 0) {
                        if (i == ff5Var.s) {
                            if (ff5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", ff5Var.f.link);
                                    ff5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131748856, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == ff5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ff5Var.getParentActivity());
                            alertDialog$Builder.a.U = xd6.M0(2131745745, null);
                            alertDialog$Builder.a.S = xd6.M0(2131745742, null);
                            alertDialog$Builder.j(xd6.M0(2131745743, null), new n25(ff5Var, (byte) 8));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            ff5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (ff5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ff5Var.f.link));
                            e31.j(ff5Var).j();
                            return;
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((pf5) obj).e0(i, view);
                return;
            case 5:
                uf5 uf5Var = (uf5) obj;
                if (i == uf5Var.c2) {
                    uf5Var.a2.a.b1(true);
                    uf5Var.dismiss();
                    return;
                } else if (view instanceof ul6) {
                    ul6 ul6Var = (ul6) view;
                    if (!uf5Var.Z1.contains(Long.valueOf(ul6Var.getUserId()))) {
                        uf5Var.a2.a.f1(ul6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 6:
                ((ku5) obj).d0(i, view);
                return;
            case 7:
                pf8 pf8Var = (pf8) obj;
                zy7 zy7Var = (zy7) zy7.a().get(i);
                pf8Var.k1.setTypeface(zy7Var.a);
                fa8 e3 = fa8.e(pf8Var.F1);
                String str3 = zy7Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                t44 t44Var = pf8Var.I0;
                if (t44Var instanceof ppb) {
                    ((ppb) t44Var).setTypeface(zy7Var);
                }
                pf8Var.B0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).h0(i, view);
                return;
            case 9:
                s66 s66Var = (s66) obj;
                HashSet hashSet = s66Var.t2;
                if (view instanceof kb) {
                    kb kbVar = (kb) view;
                    TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    kbVar.r.a(hashSet.contains(currentChannel), true);
                    s66Var.w1();
                    return;
                } else if (view instanceof df5) {
                    if (s66Var.T1 || ((i5 = s66Var.c2) != 11 && i5 != 34)) {
                        df5 df5Var = (df5) view;
                        Object object = df5Var.getObject();
                        if (df5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i13 = -s66Var.P2;
                                s66Var.P2 = i13;
                                hl.B3(i13, df5Var, null);
                                yw0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = jfc.l(ef7.s1(s66Var.a).X1(Long.valueOf(j4)));
                                }
                                boolean M3 = ef7.s1(s66Var.a).M3();
                                ViewGroup viewGroup = s66Var.b;
                                if (M3) {
                                    K = new e31((FrameLayout) viewGroup, s66Var.J0).Q(2131624213, 36, hl.T2(xd6.a0(null, null, 2131743407, str2)));
                                } else {
                                    K = new e31((FrameLayout) viewGroup, s66Var.J0).K(2131624213, hl.T2(xd6.a0(null, null, 2131743407, str2)), xd6.M0(2131743406, null), new b66(s66Var, (byte) 0));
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
                        df5Var.c(hashSet.contains(object), true);
                        s66Var.w1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
            case 11:
                ((z27) obj).h(view);
                return;
            case 12:
                ((z87) obj).onBackPressed();
                return;
            case 13:
                i97 i97Var = (i97) obj;
                int i14 = i97Var.J;
                if (i >= i14 && i < i97Var.K) {
                    a77 a77Var = (a77) i97Var.y.get(i - i14);
                    if (a77Var.w4()) {
                        if (!i97Var.c0(a77Var)) {
                            i97Var.getOrCreateStoryViewer().J(i97Var.getParentActivity(), a77Var.l, hab.a(i97Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = a77.B0(a77Var.k);
                    Bundle bundle = new Bundle();
                    if (ig3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", a77Var.e1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (i97Var.getMessagesController().C(bundle, i97Var, null, null)) {
                        i97Var.presentFragment(new cv1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                jy7 jy7Var = (jy7) obj;
                jy7Var.j3.accept(Integer.valueOf(jy7Var.i3.b(i)));
                fa8 fa8Var = jy7Var.i3;
                fa8Var.c.put(Integer.valueOf(fa8Var.f), Integer.valueOf(fa8Var.b(i)));
                fa8Var.e = true;
                return;
            case 15:
                ueb uebVar = (ueb) obj;
                zy7 zy7Var2 = (zy7) zy7.a().get(i);
                uebVar.b1.setTypeface(zy7Var2.a);
                fa8 e4 = fa8.e(uebVar.v1);
                String str4 = zy7Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                t44 t44Var2 = uebVar.z0;
                if (t44Var2 instanceof ppb) {
                    ((ppb) t44Var2).setTypeface(zy7Var2);
                }
                uebVar.O0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).r0(i, view);
                return;
            case 17:
                m78 m78Var = (m78) obj;
                m78Var.a(i, true);
                y68 y68Var = m78Var.h;
                if (y68Var != null) {
                    y68Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                qc8 qc8Var = (qc8) obj;
                ArrayList arrayList7 = qc8Var.n;
                ArrayList arrayList8 = qc8Var.f;
                kq6 kq6Var = qc8Var.K;
                if (kq6Var == null) {
                    boolean isEmpty = arrayList8.isEmpty();
                    arrayList = arrayList8;
                    if (isEmpty) {
                        if (i < arrayList7.size()) {
                            String str5 = (String) arrayList7.get(i);
                            pc8 pc8Var = qc8Var.u0;
                            if (pc8Var != null) {
                                pc8Var.A(str5);
                                return;
                            }
                            qc8Var.Q.getSearchField().setText(str5);
                            qc8Var.Q.getSearchField().setSelection(str5.length());
                            qc8Var.f0(qc8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList7.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(qc8Var.getParentActivity());
                            alertDialog$Builder2.a.S = xd6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = xd6.M0(2131752018, null);
                            alertDialog$Builder2.j(xd6.M0(2131752056, null), new ic8(qc8Var, (byte) 0));
                            alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                            id idVar = alertDialog$Builder2.a;
                            qc8Var.showDialog(idVar);
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    lu4 lu4Var = kq6Var.f;
                    if (lu4Var != null) {
                        arrayList = new dv4(Collections.EMPTY_LIST, lu4Var.e, kq6Var.g);
                    } else {
                        arrayList = new ArrayList(kq6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    r7 r7Var = qc8Var.Q;
                    if (r7Var != null) {
                        hl.u1(r7Var.getSearchField());
                    }
                    if (qc8Var.Z) {
                        qc8Var.e0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = qc8Var.U;
                    if (b2 != 1) {
                        i6 = 3;
                        if (b2 != 3) {
                            if (b2 != 2) {
                                i6 = 10;
                                if (b2 != 10) {
                                    if (qc8Var.V == null) {
                                        i8 = 4;
                                    }
                                    i6 = i8;
                                }
                            }
                            PhotoViewer.r0().T1(null, qc8Var, null);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i15 = qc8Var.I;
                            boolean z5 = qc8Var.J;
                            r0.h = i15;
                            r0.n = z5;
                            PhotoViewer.r0().o1(arrayList, i, i6, qc8Var.m0, qc8Var.y0, qc8Var.V);
                            return;
                        }
                    }
                    i6 = 1;
                    PhotoViewer.r0().T1(null, qc8Var, null);
                    PhotoViewer r02 = PhotoViewer.r0();
                    int i152 = qc8Var.I;
                    boolean z52 = qc8Var.J;
                    r02.h = i152;
                    r02.n = z52;
                    PhotoViewer.r0().o1(arrayList, i, i6, qc8Var.m0, qc8Var.y0, qc8Var.V);
                    return;
                }
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof nq6) {
                        ((nq6) obj2).s = photoViewer.l0();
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
                hl8 hl8Var = (hl8) obj;
                boolean[] zArr = hl8Var.x;
                if (i == hl8Var.p0) {
                    hl8Var.g0();
                    return;
                } else if (view instanceof tob) {
                    tob tobVar = (tob) view;
                    boolean z6 = hl8Var.M;
                    xib xibVar = hl8Var.R;
                    if (xibVar != null) {
                        xibVar.f();
                    }
                    if (hl8Var.J) {
                        int i16 = -hl8Var.P;
                        hl8Var.P = i16;
                        hl.B3(i16, tobVar, null);
                        yw0.APP_ERROR.a();
                        return;
                    }
                    if (i == hl8Var.s0) {
                        z2 = !hl8Var.H;
                        hl8Var.H = z2;
                    } else {
                        int i17 = hl8Var.v0;
                        if (i == i17) {
                            z2 = !hl8Var.I;
                            hl8Var.I = z2;
                        } else {
                            if (i == hl8Var.w0) {
                                z3 = !hl8Var.K;
                                hl8Var.K = z3;
                                hl8Var.u0();
                                int i18 = hl8Var.v0;
                                if (i18 >= 0 && i17 < 0) {
                                    hl8Var.b.i(i18);
                                } else if (i17 >= 0 && i18 < 0) {
                                    hl8Var.b.s(i17);
                                }
                            } else if (i == hl8Var.t0) {
                                boolean z7 = hl8Var.L;
                                z3 = !z7;
                                hl8Var.L = z3;
                                if (!z7 && hl8Var.M) {
                                    int i19 = hl8Var.k0;
                                    hl8Var.M = false;
                                    hl8Var.u0();
                                    ub9 L = hl8Var.c.L(hl8Var.u0);
                                    if (L != null) {
                                        ((tob) L.a).setChecked(false);
                                    } else {
                                        hl8Var.b.g(hl8Var.u0);
                                    }
                                    hl8Var.b.q(i19, 2);
                                }
                            } else if (hl8Var.O == 0) {
                                z2 = !hl8Var.M;
                                hl8Var.M = z2;
                                int i20 = hl8Var.k0;
                                hl8Var.u0();
                                boolean z8 = hl8Var.M;
                                fl8 fl8Var = hl8Var.b;
                                if (z8) {
                                    fl8Var.p(hl8Var.k0, 2);
                                } else {
                                    fl8Var.q(i20, 2);
                                }
                                if (hl8Var.M && hl8Var.L) {
                                    hl8Var.L = false;
                                    ub9 L2 = hl8Var.c.L(hl8Var.t0);
                                    if (L2 != null) {
                                        ((tob) L2.a).setChecked(false);
                                    } else {
                                        hl8Var.b.g(hl8Var.t0);
                                    }
                                }
                                if (hl8Var.M) {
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
                    if (hl8Var.N && !hl8Var.M) {
                        hl8Var.c.getChildCount();
                        hl8Var.h.a();
                    }
                    for (int i22 = hl8Var.o0; i22 < hl8Var.o0 + hl8Var.E; i22++) {
                        ub9 L3 = hl8Var.c.L(i22);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof kl8) {
                                kl8 kl8Var = (kl8) view2;
                                kl8Var.n(hl8Var.M, true);
                                kl8Var.r.a(zArr[i22 - hl8Var.o0], z6);
                                if (kl8Var.getTop() > hl.M(40.0f) && i == hl8Var.u0 && !hl8Var.N) {
                                    hl8Var.h.c(kl8Var.getCheckBox());
                                    hl8Var.N = true;
                                }
                            }
                        }
                    }
                    tobVar.setChecked(z2);
                    hl8Var.j0();
                    return;
                } else {
                    return;
                }
            case 21:
                ((PremiumPreviewFragment) obj).s0(i, view);
                return;
            case 22:
                ep8 ep8Var = (ep8) obj;
                PremiumPreviewFragment premiumPreviewFragment = ep8Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                bp8 bp8Var = ep8Var.e;
                if (view.isEnabled() && (view instanceof rp8)) {
                    rp8 rp8Var = (rp8) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(rp8Var.getTier());
                    premiumPreviewFragment.x0(true);
                    rp8Var.c(true, true);
                    for (int i23 = 0; i23 < bp8Var.getChildCount(); i23++) {
                        View childAt = bp8Var.getChildAt(i23);
                        if (childAt instanceof rp8) {
                            rp8 rp8Var2 = (rp8) childAt;
                            if (rp8Var2.getTier() != rp8Var.getTier()) {
                                rp8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < bp8Var.getHiddenChildCount(); i24++) {
                        View X = bp8Var.X(i24);
                        if (X instanceof rp8) {
                            rp8 rp8Var3 = (rp8) X;
                            if (rp8Var3.getTier() != rp8Var.getTier()) {
                                rp8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < bp8Var.getCachedChildCount(); i25++) {
                        View Q = bp8Var.Q(i25);
                        if (Q instanceof rp8) {
                            rp8 rp8Var4 = (rp8) Q;
                            if (rp8Var4.getTier() != rp8Var.getTier()) {
                                rp8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < bp8Var.getAttachedScrapChildCount(); i26++) {
                        View P = bp8Var.P(i26);
                        if (P instanceof rp8) {
                            rp8 rp8Var5 = (rp8) P;
                            if (rp8Var5.getTier() != rp8Var.getTier()) {
                                rp8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((gp8Var = premiumPreviewFragment.f) != null && gp8Var.a.months < ((gp8) arrayList9.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z4 = true;
                    }
                    hl.S3(frameLayout, z4);
                    return;
                }
                return;
            case 23:
                co8 co8Var = (co8) obj;
                if (view != null) {
                    co8Var.C1(view, true);
                    co8Var.l3 = false;
                    co8Var.z0(0, view.getTop() - ((co8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), hl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).G0(i, view);
                return;
            case 25:
                jr8 jr8Var = (jr8) obj;
                boolean z10 = jr8Var.E;
                if (i == jr8Var.x) {
                    id idVar2 = jj.L(jr8Var.getParentActivity(), xd6.M0(2131747632, null), xd6.M0(2131747633, null), xd6.M0(2131751555, null), new zi6(jr8Var, (byte) 16), null).a;
                    idVar2.show();
                    idVar2.h();
                    return;
                } else if (i == jr8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new mg3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        gk3 gk3Var2 = new gk3(bundle2);
                        eVar2.a = gk3Var2;
                        gk3Var2.E2 = new jg3(eVar2);
                        gk3Var2.onFragmentCreate();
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
                        contactsActivity.V = new jg3(eVar2);
                        contactsActivity.onFragmentCreate();
                        jr8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle l = ls2.l("isNeverShare", true);
                    if (z10) {
                        l.putInt("chatAddType", 2);
                    }
                    te5 te5Var = new te5(l);
                    te5Var.x = new hr8(jr8Var);
                    jr8Var.presentFragment(te5Var);
                    return;
                } else if (i >= jr8Var.r && i < jr8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", jr8Var.getMessagesController().x0.keyAt(i - jr8Var.r));
                        jr8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 26:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).y2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).f0(i, view);
                return;
            case 28:
                e39 e39Var = (e39) obj;
                if ((view instanceof l29) && (document = ((l29) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        h39 h39Var = e39Var.a;
                        if (h39Var.d != null) {
                            if (!h39Var.getUserConfig().p() && ((f39Var = h39Var.h) == null || !f39Var.I.contains(Long.valueOf(j5)))) {
                                v39 v39Var = h39Var.d;
                                v39Var.getClass();
                                v39Var.d1(0, xd6.M0(2131746194, null), xd6.M0(2131746192, null));
                                v39Var.i0();
                                return;
                            }
                            v39 v39Var2 = h39Var.d;
                            v39Var2.getClass();
                            String str6 = "c:" + j5;
                            HashMap hashMap = v39Var2.K;
                            if (!hashMap.containsKey(str6)) {
                                wl l2 = wl.l(v39Var2.b, 2, document);
                                l2.b(v39Var2);
                                hashMap.put(str6, l2);
                            }
                            if (!str6.startsWith("c:")) {
                                str6 = str6.replace("️", "");
                            }
                            ArrayList arrayList10 = v39Var2.J;
                            int indexOf2 = arrayList10.indexOf(str6);
                            if (indexOf2 >= 0) {
                                arrayList10.remove(indexOf2);
                            } else {
                                if (arrayList10.size() >= 6) {
                                    arrayList10.remove(0);
                                }
                                arrayList10.add(str6);
                            }
                            v39Var2.c();
                            v39Var2.i0();
                            f39 f39Var2 = h39Var.h;
                            if (f39Var2 != null) {
                                ArrayList a = f39Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    se4.w(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                for (int i27 = 0; i27 < a.size(); i27++) {
                                    if (i27 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i27));
                                }
                                ef7.s1(f39Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                f39Var2.K = true;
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
                c79 c79Var = (c79) obj;
                ArrayList arrayList11 = c79Var.n;
                int d = c79Var.f.d(i);
                if (d == 0) {
                    b79 b79Var = c79Var.F;
                    if (b79Var != null) {
                        b79Var.h(a77.B1(((TLRPC.MessagePeerReaction) arrayList11.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList11.get(i));
                        return;
                    }
                    return;
                } else if (d == 1 && (z69Var = c79Var.H) != null) {
                    z69Var.c(c79Var.J);
                    return;
                } else {
                    return;
                }
        }
    }
}
