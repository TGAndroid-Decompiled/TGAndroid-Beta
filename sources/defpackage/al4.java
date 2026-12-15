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
public final class al4 implements sf9 {
    public final byte a;
    public final Object b;

    public al4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        ri7 ri7Var;
        boolean z;
        om3 om3Var;
        ri7 ri7Var2;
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
        pu8 pu8Var;
        TLRPC.Document document;
        u89 u89Var;
        byte b = this.a;
        int i8 = 3;
        String str2 = "";
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bl4 bl4Var = (bl4) obj;
                ow2 ow2Var = bl4Var.p1;
                ArrayList arrayList2 = ((bl4) bl4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    ri7Var = (ri7) arrayList2.get(i);
                } else {
                    ri7Var = null;
                }
                if (view instanceof py0) {
                    z = ((py0) view).e;
                } else {
                    z = false;
                }
                om3 om3Var2 = (om3) ((ui2) ow2Var.b).b;
                ArrayList arrayList3 = om3Var2.K2;
                ArrayList y0 = bl4.y0(om3Var2, ri7Var, arrayList3, true, false);
                if (!z) {
                    if (ri7Var != null) {
                        i2 = ri7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > om3Var2.getMessagesController().n4.k1.f() && !om3Var2.getUserConfig().p()) || size > om3Var2.getMessagesController().n4.l1.f()) {
                        Context context = om3Var2.fragmentView.getContext();
                        i3 = ((e) om3Var2).currentAccount;
                        om3Var2.showDialog(new cb6(4, i3, null, context, om3Var2));
                        bl4Var.dismiss();
                        return;
                    }
                }
                if (ri7Var != null) {
                    LongSparseIntArray longSparseIntArray = ri7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            ri7Var.i.add((Long) arrayList3.get(i10));
                            ri7Var.h.remove(arrayList3.get(i10));
                        }
                        ri7 ri7Var3 = ri7Var;
                        nj4.A0(ri7Var3, ri7Var.g, ri7Var.b, ri7Var.c, ri7Var.n, ri7Var.m, ri7Var.h, ri7Var.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        if (arrayList3.size() == 1) {
                            j2 = ((Long) arrayList3.get(0)).longValue();
                        } else {
                            j2 = 0;
                        }
                        UndoView w3 = om3Var2.w3();
                        if (w3 != null) {
                            w3.k(j2, 21, Integer.valueOf(arrayList3.size()), ri7Var3, null, null);
                        }
                        om3Var = om3Var2;
                    } else {
                        if (!y0.isEmpty()) {
                            for (int i11 = 0; i11 < y0.size(); i11++) {
                                ri7Var.i.remove(y0.get(i11));
                            }
                            ri7Var.h.addAll(y0);
                            ri7Var2 = ri7Var;
                            nj4.A0(ri7Var2, ri7Var.g, ri7Var.b, ri7Var.c, ri7Var.n, ri7Var.m, ri7Var.h, ri7Var.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        } else {
                            ri7Var2 = ri7Var;
                        }
                        om3Var = om3Var2;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        } else {
                            j = 0;
                        }
                        UndoView w32 = om3Var.w3();
                        if (w32 != null) {
                            w32.k(j, 20, Integer.valueOf(y0.size()), ri7Var2, null, null);
                        }
                    }
                } else {
                    om3Var = om3Var2;
                    om3Var.presentFragment(new nj4(null, y0));
                }
                om3Var.A3(true);
                bl4Var.dismiss();
                return;
            case 1:
                jp4 jp4Var = (jp4) obj;
                Runnable runnable = ((bp4) jp4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    jp4Var.c(false);
                    return;
                }
                return;
            case 2:
                nr4 nr4Var = (nr4) obj;
                ArrayList arrayList4 = nr4Var.X1;
                ArrayList arrayList5 = nr4Var.Z1;
                if ((view instanceof kj5) && (i4 = (i - 1) - nr4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = si3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (nr4Var.Y1.contains(Long.valueOf(n))) {
                            int i12 = -nr4Var.t2;
                            nr4Var.t2 = i12;
                            bm.D3(i12, view, null);
                            gy0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = nr4Var.n1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (bf2.V(M02)) {
                                    M0 = ii6.M0(2131750630, null);
                                } else {
                                    M0 = ii6.M0(2131750631, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (nr4Var.u2 != n || System.currentTimeMillis() - nr4Var.v2 > 1500) {
                                nr4Var.u2 = n;
                                nr4Var.v2 = System.currentTimeMillis();
                                e41 g = new m41(nr4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((kj5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((kj5) view).c(true, true);
                    }
                    nr4Var.X0(true);
                    nr4Var.Y0();
                    nr4Var.T0(false);
                    return;
                }
                return;
            case 3:
                z05 z05Var = (z05) obj;
                ArrayList arrayList7 = z05Var.j1;
                HashSet hashSet = z05Var.k1;
                if (!z05Var.K1 && !(view instanceof u05)) {
                    if (i == 0) {
                        if (z05Var.n1 == Integer.MAX_VALUE) {
                            boolean y02 = z05Var.y0();
                            int size2 = arrayList7.size();
                            while (i9 < size2) {
                                Object obj2 = arrayList7.get(i9);
                                i9++;
                                Long valueOf = Long.valueOf(((v05) obj2).a);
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
                        v05 v05Var = (v05) arrayList7.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(v05Var.a))) {
                            if (hashSet.size() >= z05Var.n1) {
                                bm.D3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = z05Var.o1;
                                if (str3 != null && (kdVar = z05Var.E1) != null) {
                                    new m41(kdVar, z05Var.H0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(v05Var.a));
                        }
                    }
                    z05Var.C0();
                    return;
                }
                return;
            case 4:
                mj5 mj5Var = (mj5) obj;
                if (mj5Var.getParentActivity() != null) {
                    if (i != mj5Var.n && i != 0) {
                        if (i == mj5Var.s) {
                            if (mj5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", mj5Var.f.link);
                                    mj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ii6.M0(2131748831, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == mj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj5Var.getParentActivity());
                            alertDialog$Builder.a.U = ii6.M0(2131745665, null);
                            alertDialog$Builder.a.S = ii6.M0(2131745662, null);
                            alertDialog$Builder.j(ii6.M0(2131745663, null), new a65(mj5Var, (byte) 9));
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            mj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (mj5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", mj5Var.f.link));
                            m41.j(mj5Var).j();
                            return;
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ((xj5) obj).g0(i, view);
                return;
            case 6:
                ck5 ck5Var = (ck5) obj;
                if (i == ck5Var.Y1) {
                    ck5Var.W1.a.V0(true);
                    ck5Var.dismiss();
                    return;
                } else if (view instanceof fq6) {
                    fq6 fq6Var = (fq6) view;
                    if (!ck5Var.V1.contains(Long.valueOf(fq6Var.getUserId()))) {
                        ck5Var.W1.a.Z0(fq6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                ((ty5) obj).f0(i, view);
                return;
            case 8:
                zk8 zk8Var = (zk8) obj;
                k48 k48Var = (k48) k48.a().get(i);
                zk8Var.V0.setTypeface(k48Var.a);
                rf8 e3 = rf8.e(zk8Var.q1);
                String str4 = k48Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                h74 h74Var = zk8Var.t0;
                if (h74Var instanceof yvb) {
                    ((yvb) h74Var).setTypeface(k48Var);
                }
                zk8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).j0(i, view);
                return;
            case 10:
                cb6 cb6Var = (cb6) obj;
                HashSet hashSet2 = cb6Var.p2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    cb6Var.q1();
                    return;
                } else if (view instanceof kj5) {
                    if (cb6Var.P1 || ((i5 = cb6Var.Y1) != 11 && i5 != 34)) {
                        kj5 kj5Var = (kj5) view;
                        Object object = kj5Var.getObject();
                        if (kj5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j3 = ((TLRPC.User) object).id;
                                int i14 = -cb6Var.L2;
                                cb6Var.L2 = i14;
                                bm.D3(i14, kj5Var, null);
                                gy0.APP_ERROR.a();
                                if (j3 >= 0) {
                                    str2 = tlc.l(mj7.s1(cb6Var.a).X1(Long.valueOf(j3)));
                                }
                                boolean N3 = mj7.s1(cb6Var.a).N3();
                                ViewGroup viewGroup = cb6Var.b;
                                if (N3) {
                                    K = new m41((FrameLayout) viewGroup, cb6Var.H0).Q(2131624214, 36, bm.V2(ii6.a0(null, null, 2131743318, str2)));
                                } else {
                                    K = new m41((FrameLayout) viewGroup, cb6Var.H0).K(2131624214, bm.V2(ii6.a0(null, null, 2131743318, str2)), ii6.M0(2131743317, null), new ma6(cb6Var, (byte) 0));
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
                        kj5Var.c(hashSet2.contains(object), true);
                        cb6Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 11:
            case 12:
                ((z67) obj).h(view);
                return;
            case 13:
                ((cd7) obj).onBackPressed();
                return;
            case 14:
                md7 md7Var = (md7) obj;
                int i15 = md7Var.J;
                if (i >= i15 && i < md7Var.K) {
                    bb7 bb7Var = (bb7) md7Var.y.get(i - i15);
                    if (bb7Var.y4()) {
                        if (!md7Var.e0(bb7Var)) {
                            md7Var.getOrCreateStoryViewer().J(md7Var.getParentActivity(), bb7Var.l, kgb.a(md7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = bb7.B0(bb7Var.k);
                    Bundle bundle = new Bundle();
                    if (si3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", bb7Var.f1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (md7Var.getMessagesController().C(bundle, md7Var, null, null)) {
                        md7Var.presentFragment(new gw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                t38 t38Var = (t38) obj;
                t38Var.k3.accept(Integer.valueOf(t38Var.j3.b(i)));
                rf8 rf8Var = t38Var.j3;
                rf8Var.c.put(Integer.valueOf(rf8Var.f), Integer.valueOf(rf8Var.b(i)));
                rf8Var.e = true;
                return;
            case 16:
                blb blbVar = (blb) obj;
                k48 k48Var2 = (k48) k48.a().get(i);
                blbVar.M0.setTypeface(k48Var2.a);
                rf8 e4 = rf8.e(blbVar.g1);
                String str5 = k48Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                h74 h74Var2 = blbVar.k0;
                if (h74Var2 instanceof yvb) {
                    ((yvb) h74Var2).setTypeface(k48Var2);
                }
                blbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).t0(i, view);
                return;
            case 18:
                xc8 xc8Var = (xc8) obj;
                xc8Var.a(i, true);
                jc8 jc8Var = xc8Var.h;
                if (jc8Var != null) {
                    jc8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                ai8 ai8Var = (ai8) obj;
                ArrayList arrayList8 = ai8Var.n;
                ArrayList arrayList9 = ai8Var.f;
                ju6 ju6Var = ai8Var.K;
                if (ju6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    arrayList = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str6 = (String) arrayList8.get(i);
                            zh8 zh8Var = ai8Var.u0;
                            if (zh8Var != null) {
                                zh8Var.n(str6);
                                return;
                            }
                            ai8Var.Q.getSearchField().setText(str6);
                            ai8Var.Q.getSearchField().setSelection(str6.length());
                            ai8Var.h0(ai8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ai8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ii6.M0(2131752015, null);
                            alertDialog$Builder2.a.U = ii6.M0(2131752020, null);
                            alertDialog$Builder2.j(ii6.M0(2131752058, null), new th8(ai8Var, (byte) 0));
                            alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder2.a;
                            ai8Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                gzb.X(textView, eyb.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    ix4 ix4Var = ju6Var.f;
                    if (ix4Var != null) {
                        arrayList = new cy4(Collections.EMPTY_LIST, ix4Var.e, ju6Var.g);
                    } else {
                        arrayList = new ArrayList(ju6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = ai8Var.Q;
                    if (t7Var != null) {
                        bm.w1(t7Var.getSearchField());
                    }
                    if (ai8Var.Z) {
                        ai8Var.g0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = ai8Var.U;
                    if (b2 != 1 && b2 != 3) {
                        if (b2 != 2) {
                            i8 = 10;
                            if (b2 != 10) {
                                if (ai8Var.V == null) {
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
                    PhotoViewer.r0().T1(null, ai8Var, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    int i16 = ai8Var.I;
                    boolean z5 = ai8Var.J;
                    r0.h = i16;
                    r0.n = z5;
                    PhotoViewer.r0().o1(arrayList, i, i6, ai8Var.m0, ai8Var.y0, ai8Var.V);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof mu6) {
                        ((mu6) obj3).s = photoViewer.l0();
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
                rq8 rq8Var = (rq8) obj;
                boolean[] zArr = rq8Var.x;
                if (i == rq8Var.p0) {
                    rq8Var.i0();
                    return;
                } else if (view instanceof cvb) {
                    cvb cvbVar = (cvb) view;
                    boolean z6 = rq8Var.M;
                    fpb fpbVar = rq8Var.R;
                    if (fpbVar != null) {
                        fpbVar.f();
                    }
                    if (rq8Var.J) {
                        int i17 = -rq8Var.P;
                        rq8Var.P = i17;
                        bm.D3(i17, cvbVar, null);
                        gy0.APP_ERROR.a();
                        return;
                    }
                    if (i == rq8Var.s0) {
                        z2 = !rq8Var.H;
                        rq8Var.H = z2;
                    } else {
                        int i18 = rq8Var.v0;
                        if (i == i18) {
                            z2 = !rq8Var.I;
                            rq8Var.I = z2;
                        } else {
                            if (i == rq8Var.w0) {
                                z3 = !rq8Var.K;
                                rq8Var.K = z3;
                                rq8Var.w0();
                                int i19 = rq8Var.v0;
                                if (i19 >= 0 && i18 < 0) {
                                    rq8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    rq8Var.b.s(i18);
                                }
                            } else if (i == rq8Var.t0) {
                                boolean z7 = rq8Var.L;
                                z3 = !z7;
                                rq8Var.L = z3;
                                if (!z7 && rq8Var.M) {
                                    int i20 = rq8Var.k0;
                                    rq8Var.M = false;
                                    rq8Var.w0();
                                    fh9 M = rq8Var.c.M(rq8Var.u0);
                                    if (M != null) {
                                        ((cvb) M.a).setChecked(false);
                                    } else {
                                        rq8Var.b.g(rq8Var.u0);
                                    }
                                    rq8Var.b.q(i20, 2);
                                }
                            } else if (rq8Var.O == 0) {
                                z2 = !rq8Var.M;
                                rq8Var.M = z2;
                                int i21 = rq8Var.k0;
                                rq8Var.w0();
                                boolean z8 = rq8Var.M;
                                pq8 pq8Var = rq8Var.b;
                                if (z8) {
                                    pq8Var.p(rq8Var.k0, 2);
                                } else {
                                    pq8Var.q(i21, 2);
                                }
                                if (rq8Var.M && rq8Var.L) {
                                    rq8Var.L = false;
                                    fh9 M2 = rq8Var.c.M(rq8Var.t0);
                                    if (M2 != null) {
                                        ((cvb) M2.a).setChecked(false);
                                    } else {
                                        rq8Var.b.g(rq8Var.t0);
                                    }
                                }
                                if (rq8Var.M) {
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
                    if (rq8Var.N && !rq8Var.M) {
                        rq8Var.c.getChildCount();
                        rq8Var.h.a();
                    }
                    for (int i23 = rq8Var.o0; i23 < rq8Var.o0 + rq8Var.E; i23++) {
                        fh9 M3 = rq8Var.c.M(i23);
                        if (M3 != null) {
                            View view2 = M3.a;
                            if (view2 instanceof uq8) {
                                uq8 uq8Var = (uq8) view2;
                                uq8Var.n(rq8Var.M, true);
                                uq8Var.r.a(zArr[i23 - rq8Var.o0], z6);
                                if (uq8Var.getTop() > bm.M(40.0f) && i == rq8Var.u0 && !rq8Var.N) {
                                    rq8Var.h.c(uq8Var.getCheckBox());
                                    rq8Var.N = true;
                                }
                            }
                        }
                    }
                    cvbVar.setChecked(z2);
                    rq8Var.l0();
                    return;
                } else {
                    return;
                }
            case 22:
                ((PremiumPreviewFragment) obj).u0(i, view);
                return;
            case 23:
                nu8 nu8Var = (nu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = nu8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                ku8 ku8Var = nu8Var.e;
                if (view.isEnabled() && (view instanceof bv8)) {
                    bv8 bv8Var = (bv8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(bv8Var.getTier());
                    premiumPreviewFragment.z0(true);
                    bv8Var.c(true, true);
                    for (int i24 = 0; i24 < ku8Var.getChildCount(); i24++) {
                        View childAt = ku8Var.getChildAt(i24);
                        if (childAt instanceof bv8) {
                            bv8 bv8Var2 = (bv8) childAt;
                            if (bv8Var2.getTier() != bv8Var.getTier()) {
                                bv8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < ku8Var.getHiddenChildCount(); i25++) {
                        View Y = ku8Var.Y(i25);
                        if (Y instanceof bv8) {
                            bv8 bv8Var3 = (bv8) Y;
                            if (bv8Var3.getTier() != bv8Var.getTier()) {
                                bv8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < ku8Var.getCachedChildCount(); i26++) {
                        View R = ku8Var.R(i26);
                        if (R instanceof bv8) {
                            bv8 bv8Var4 = (bv8) R;
                            if (bv8Var4.getTier() != bv8Var.getTier()) {
                                bv8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < ku8Var.getAttachedScrapChildCount(); i27++) {
                        View Q = ku8Var.Q(i27);
                        if (Q instanceof bv8) {
                            bv8 bv8Var5 = (bv8) Q;
                            if (bv8Var5.getTier() != bv8Var.getTier()) {
                                bv8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((pu8Var = premiumPreviewFragment.f) == null || pu8Var.a.months >= ((pu8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z4 = false;
                    }
                    bm.U3(frameLayout, z4);
                    return;
                }
                return;
            case 24:
                mt8 mt8Var = (mt8) obj;
                if (view != null) {
                    mt8Var.G1(view, true);
                    mt8Var.m3 = false;
                    mt8Var.B0(0, view.getTop() - ((mt8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), bm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).I0(i, view);
                return;
            case 26:
                rw8 rw8Var = (rw8) obj;
                boolean z10 = rw8Var.E;
                if (i == rw8Var.x) {
                    de deVar2 = dk.L(rw8Var.getParentActivity(), ii6.M0(2131747555, null), ii6.M0(2131747556, null), ii6.M0(2131751557, null), new ln6(rw8Var, (byte) 16), null).a;
                    deVar2.show();
                    deVar2.i();
                    return;
                } else if (i == rw8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new wi3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        om3 om3Var3 = new om3(bundle2);
                        eVar2.a = om3Var3;
                        om3Var3.E2 = new ti3(eVar2);
                        om3Var3.onFragmentCreate();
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
                        contactsActivity.V = new ti3(eVar2);
                        contactsActivity.onFragmentCreate();
                        rw8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle j4 = zu2.j("isNeverShare", true);
                    if (z10) {
                        j4.putInt("chatAddType", 2);
                    }
                    cj5 cj5Var = new cj5(j4);
                    cj5Var.x = new ow8(rw8Var);
                    rw8Var.presentFragment(cj5Var);
                    return;
                } else if (i >= rw8Var.r && i < rw8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", rw8Var.getMessagesController().z0.keyAt(i - rw8Var.r));
                        rw8Var.presentFragment(new ProfileActivity(bundle4, null));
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
                t89 t89Var = (t89) obj;
                if ((view instanceof b89) && (document = ((b89) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        w89 w89Var = t89Var.a;
                        if (w89Var.d != null) {
                            if (!w89Var.getUserConfig().p() && ((u89Var = w89Var.h) == null || !u89Var.I.contains(Long.valueOf(j5)))) {
                                k99 k99Var = w89Var.d;
                                k99Var.getClass();
                                k99Var.d1(0, ii6.M0(2131746117, null), ii6.M0(2131746115, null));
                                k99Var.i0();
                                return;
                            }
                            k99 k99Var2 = w89Var.d;
                            k99Var2.getClass();
                            String str7 = "c:" + j5;
                            HashMap hashMap = k99Var2.K;
                            if (!hashMap.containsKey(str7)) {
                                qm l = qm.l(k99Var2.b, 2, document);
                                l.b(k99Var2);
                                hashMap.put(str7, l);
                            }
                            if (!str7.startsWith("c:")) {
                                str7 = str7.replace("️", "");
                            }
                            ArrayList arrayList11 = k99Var2.J;
                            int indexOf2 = arrayList11.indexOf(str7);
                            if (indexOf2 >= 0) {
                                arrayList11.remove(indexOf2);
                            } else {
                                if (arrayList11.size() >= 6) {
                                    arrayList11.remove(0);
                                }
                                arrayList11.add(str7);
                            }
                            k99Var2.c();
                            k99Var2.i0();
                            u89 u89Var2 = w89Var.h;
                            if (u89Var2 != null) {
                                ArrayList a = u89Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    jo4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                while (i9 < a.size()) {
                                    if (i9 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i9));
                                    i9++;
                                }
                                mj7.s1(u89Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                u89Var2.K = true;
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
