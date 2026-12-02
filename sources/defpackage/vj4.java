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
public final class vj4 implements ac9 {
    public final byte a;
    public final Object b;

    public vj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        fg7 fg7Var;
        boolean z;
        fg7 fg7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        t31 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        ar8 ar8Var;
        TLRPC.Document document;
        a59 a59Var;
        v89 v89Var;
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
                wj4 wj4Var = (wj4) obj;
                dv2 dv2Var = wj4Var.p1;
                ArrayList arrayList2 = ((wj4) wj4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    fg7Var = (fg7) arrayList2.get(i);
                } else {
                    fg7Var = null;
                }
                if (view instanceof ey0) {
                    z = ((ey0) view).e;
                } else {
                    z = false;
                }
                rl3 rl3Var = (rl3) ((ep2) dv2Var.b).b;
                ArrayList arrayList3 = rl3Var.K2;
                ArrayList y0 = wj4.y0(rl3Var, fg7Var, arrayList3, true, false);
                if (!z) {
                    if (fg7Var != null) {
                        i2 = fg7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > rl3Var.getMessagesController().l4.k1.f() && !rl3Var.getUserConfig().p()) || size > rl3Var.getMessagesController().l4.l1.f()) {
                        Context context = rl3Var.fragmentView.getContext();
                        i3 = ((e) rl3Var).currentAccount;
                        rl3Var.showDialog(new j86(4, i3, null, context, rl3Var));
                        wj4Var.dismiss();
                        return;
                    }
                }
                if (fg7Var != null) {
                    LongSparseIntArray longSparseIntArray = fg7Var.j;
                    if (z) {
                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                            fg7Var.i.add((Long) arrayList3.get(i9));
                            fg7Var.h.remove(arrayList3.get(i9));
                        }
                        fg7 fg7Var3 = fg7Var;
                        hi4.z0(fg7Var3, fg7Var.g, fg7Var.b, fg7Var.c, fg7Var.n, fg7Var.m, fg7Var.h, fg7Var.i, longSparseIntArray, false, false, true, true, false, rl3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView w3 = rl3Var.w3();
                        if (w3 != null) {
                            w3.k(j2, 21, Integer.valueOf(arrayList3.size()), fg7Var3, null, null);
                        }
                        rl3Var = rl3Var;
                    } else {
                        fg7 fg7Var4 = fg7Var;
                        if (!y0.isEmpty()) {
                            for (int i10 = 0; i10 < y0.size(); i10++) {
                                fg7Var4.i.remove(y0.get(i10));
                            }
                            fg7Var4.h.addAll(y0);
                            fg7Var2 = fg7Var4;
                            hi4.z0(fg7Var2, fg7Var4.g, fg7Var4.b, fg7Var4.c, fg7Var4.n, fg7Var4.m, fg7Var4.h, fg7Var4.i, longSparseIntArray, false, false, true, true, false, rl3Var, null);
                        } else {
                            fg7Var2 = fg7Var4;
                        }
                        rl3Var = rl3Var;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        }
                        long j3 = j;
                        fg7 fg7Var5 = fg7Var2;
                        UndoView w32 = rl3Var.w3();
                        if (w32 != null) {
                            w32.k(j3, 20, Integer.valueOf(y0.size()), fg7Var5, null, null);
                        }
                    }
                } else {
                    rl3Var.presentFragment(new hi4(null, y0));
                }
                rl3Var.A3(true);
                wj4Var.dismiss();
                return;
            case 1:
                eo4 eo4Var = (eo4) obj;
                Runnable runnable = ((vn4) eo4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    eo4Var.c(false);
                    return;
                }
                return;
            case 2:
                iq4 iq4Var = (iq4) obj;
                ArrayList arrayList4 = iq4Var.X1;
                ArrayList arrayList5 = iq4Var.Z1;
                if ((view instanceof vg5) && (i4 = (i - 1) - iq4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = uh3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (iq4Var.Y1.contains(Long.valueOf(n))) {
                            int i11 = -iq4Var.t2;
                            iq4Var.t2 = i11;
                            ol.B3(i11, view, null);
                            vx0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i12 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = iq4Var.n1;
                            if (i12 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (ne2.V(M02)) {
                                    M0 = pf6.M0(2131750628, null);
                                } else {
                                    M0 = pf6.M0(2131750629, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (iq4Var.u2 != n || System.currentTimeMillis() - iq4Var.v2 > 1500) {
                                iq4Var.u2 = n;
                                iq4Var.v2 = System.currentTimeMillis();
                                t31 g = new b41(iq4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((vg5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((vg5) view).c(true, true);
                    }
                    iq4Var.X0(true);
                    iq4Var.Y0();
                    iq4Var.T0(false);
                    return;
                }
                return;
            case 3:
                xg5 xg5Var = (xg5) obj;
                if (xg5Var.getParentActivity() != null) {
                    if (i != xg5Var.n && i != 0) {
                        if (i == xg5Var.s) {
                            if (xg5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", xg5Var.f.link);
                                    xg5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, pf6.M0(2131748856, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == xg5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg5Var.getParentActivity());
                            alertDialog$Builder.a.U = pf6.M0(2131745740, null);
                            alertDialog$Builder.a.S = pf6.M0(2131745737, null);
                            alertDialog$Builder.j(pf6.M0(2131745738, null), new o35(xg5Var, (byte) 9));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            xg5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (xg5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xg5Var.f.link));
                            b41.j(xg5Var).j();
                            return;
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((hh5) obj).f0(i, view);
                return;
            case 5:
                mh5 mh5Var = (mh5) obj;
                if (i == mh5Var.Y1) {
                    mh5Var.W1.a.V0(true);
                    mh5Var.dismiss();
                    return;
                } else if (view instanceof ln6) {
                    ln6 ln6Var = (ln6) view;
                    if (!mh5Var.V1.contains(Long.valueOf(ln6Var.getUserId()))) {
                        mh5Var.W1.a.Z0(ln6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 6:
                ((dw5) obj).e0(i, view);
                return;
            case 7:
                kh8 kh8Var = (kh8) obj;
                u08 u08Var = (u08) u08.a().get(i);
                kh8Var.o1.setTypeface(u08Var.a);
                ac8 e3 = ac8.e(kh8Var.J1);
                String str3 = u08Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                j64 j64Var = kh8Var.M0;
                if (j64Var instanceof qrb) {
                    ((qrb) j64Var).setTypeface(u08Var);
                }
                kh8Var.D0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 9:
                j86 j86Var = (j86) obj;
                HashSet hashSet = j86Var.p2;
                if (view instanceof kb) {
                    kb kbVar = (kb) view;
                    TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    kbVar.r.a(hashSet.contains(currentChannel), true);
                    j86Var.q1();
                    return;
                } else if (view instanceof vg5) {
                    if (j86Var.P1 || ((i5 = j86Var.Y1) != 11 && i5 != 34)) {
                        vg5 vg5Var = (vg5) view;
                        Object object = vg5Var.getObject();
                        if (vg5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i13 = -j86Var.L2;
                                j86Var.L2 = i13;
                                ol.B3(i13, vg5Var, null);
                                vx0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = mhc.l(zg7.s1(j86Var.a).X1(Long.valueOf(j4)));
                                }
                                boolean L3 = zg7.s1(j86Var.a).L3();
                                ViewGroup viewGroup = j86Var.b;
                                if (L3) {
                                    K = new b41((FrameLayout) viewGroup, j86Var.H0).Q(2131624213, 36, ol.T2(pf6.a0(null, null, 2131743401, str2)));
                                } else {
                                    K = new b41((FrameLayout) viewGroup, j86Var.H0).K(2131624213, ol.T2(pf6.a0(null, null, 2131743401, str2)), pf6.M0(2131743400, null), new t76(j86Var, (byte) 0));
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
                        vg5Var.c(hashSet.contains(object), true);
                        j86Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
            case 11:
                ((r47) obj).h(view);
                return;
            case 12:
                ((ta7) obj).onBackPressed();
                return;
            case 13:
                cb7 cb7Var = (cb7) obj;
                int i14 = cb7Var.J;
                if (i >= i14 && i < cb7Var.K) {
                    t87 t87Var = (t87) cb7Var.y.get(i - i14);
                    if (t87Var.w4()) {
                        if (!cb7Var.d0(t87Var)) {
                            cb7Var.getOrCreateStoryViewer().J(cb7Var.getParentActivity(), t87Var.l, fcb.a(cb7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = t87.B0(t87Var.k);
                    Bundle bundle = new Bundle();
                    if (uh3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", t87Var.e1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (cb7Var.getMessagesController().C(bundle, cb7Var, null, null)) {
                        cb7Var.presentFragment(new bw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                e08 e08Var = (e08) obj;
                e08Var.j3.accept(Integer.valueOf(e08Var.i3.b(i)));
                ac8 ac8Var = e08Var.i3;
                ac8Var.c.put(Integer.valueOf(ac8Var.f), Integer.valueOf(ac8Var.b(i)));
                ac8Var.e = true;
                return;
            case 15:
                sgb sgbVar = (sgb) obj;
                u08 u08Var2 = (u08) u08.a().get(i);
                sgbVar.f1.setTypeface(u08Var2.a);
                ac8 e4 = ac8.e(sgbVar.z1);
                String str4 = u08Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                j64 j64Var2 = sgbVar.D0;
                if (j64Var2 instanceof qrb) {
                    ((qrb) j64Var2).setTypeface(u08Var2);
                }
                sgbVar.Q0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 17:
                g98 g98Var = (g98) obj;
                g98Var.a(i, true);
                s88 s88Var = g98Var.h;
                if (s88Var != null) {
                    s88Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                ke8 ke8Var = (ke8) obj;
                ArrayList arrayList7 = ke8Var.n;
                ArrayList arrayList8 = ke8Var.f;
                bs6 bs6Var = ke8Var.K;
                if (bs6Var == null) {
                    boolean isEmpty = arrayList8.isEmpty();
                    arrayList = arrayList8;
                    if (isEmpty) {
                        if (i < arrayList7.size()) {
                            String str5 = (String) arrayList7.get(i);
                            je8 je8Var = ke8Var.u0;
                            if (je8Var != null) {
                                je8Var.v(str5);
                                return;
                            }
                            ke8Var.Q.getSearchField().setText(str5);
                            ke8Var.Q.getSearchField().setSelection(str5.length());
                            ke8Var.g0(ke8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList7.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ke8Var.getParentActivity());
                            alertDialog$Builder2.a.S = pf6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = pf6.M0(2131752018, null);
                            alertDialog$Builder2.j(pf6.M0(2131752056, null), new de8(ke8Var, (byte) 0));
                            alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                            pd pdVar = alertDialog$Builder2.a;
                            ke8Var.showDialog(pdVar);
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    bw4 bw4Var = bs6Var.f;
                    if (bw4Var != null) {
                        arrayList = new tw4(Collections.EMPTY_LIST, bw4Var.e, bs6Var.g);
                    } else {
                        arrayList = new ArrayList(bs6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    r7 r7Var = ke8Var.Q;
                    if (r7Var != null) {
                        ol.u1(r7Var.getSearchField());
                    }
                    if (ke8Var.Z) {
                        ke8Var.f0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = ke8Var.U;
                    if (b2 != 1) {
                        i6 = 3;
                        if (b2 != 3) {
                            if (b2 != 2) {
                                i6 = 10;
                                if (b2 != 10) {
                                    if (ke8Var.V == null) {
                                        i8 = 4;
                                    }
                                    i6 = i8;
                                }
                            }
                            PhotoViewer.r0().T1(null, ke8Var, null);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i15 = ke8Var.I;
                            boolean z5 = ke8Var.J;
                            r0.h = i15;
                            r0.n = z5;
                            PhotoViewer.r0().o1(arrayList, i, i6, ke8Var.m0, ke8Var.y0, ke8Var.V);
                            return;
                        }
                    }
                    i6 = 1;
                    PhotoViewer.r0().T1(null, ke8Var, null);
                    PhotoViewer r02 = PhotoViewer.r0();
                    int i152 = ke8Var.I;
                    boolean z52 = ke8Var.J;
                    r02.h = i152;
                    r02.n = z52;
                    PhotoViewer.r0().o1(arrayList, i, i6, ke8Var.m0, ke8Var.y0, ke8Var.V);
                    return;
                }
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof es6) {
                        ((es6) obj2).s = photoViewer.l0();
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
                cn8 cn8Var = (cn8) obj;
                boolean[] zArr = cn8Var.x;
                if (i == cn8Var.p0) {
                    cn8Var.h0();
                    return;
                } else if (view instanceof uqb) {
                    uqb uqbVar = (uqb) view;
                    boolean z6 = cn8Var.M;
                    wkb wkbVar = cn8Var.R;
                    if (wkbVar != null) {
                        wkbVar.f();
                    }
                    if (cn8Var.J) {
                        int i16 = -cn8Var.P;
                        cn8Var.P = i16;
                        ol.B3(i16, uqbVar, null);
                        vx0.APP_ERROR.a();
                        return;
                    }
                    if (i == cn8Var.s0) {
                        z2 = !cn8Var.H;
                        cn8Var.H = z2;
                    } else {
                        int i17 = cn8Var.v0;
                        if (i == i17) {
                            z2 = !cn8Var.I;
                            cn8Var.I = z2;
                        } else {
                            if (i == cn8Var.w0) {
                                z3 = !cn8Var.K;
                                cn8Var.K = z3;
                                cn8Var.v0();
                                int i18 = cn8Var.v0;
                                if (i18 >= 0 && i17 < 0) {
                                    cn8Var.b.i(i18);
                                } else if (i17 >= 0 && i18 < 0) {
                                    cn8Var.b.s(i17);
                                }
                            } else if (i == cn8Var.t0) {
                                boolean z7 = cn8Var.L;
                                z3 = !z7;
                                cn8Var.L = z3;
                                if (!z7 && cn8Var.M) {
                                    int i19 = cn8Var.k0;
                                    cn8Var.M = false;
                                    cn8Var.v0();
                                    pd9 L = cn8Var.c.L(cn8Var.u0);
                                    if (L != null) {
                                        ((uqb) L.a).setChecked(false);
                                    } else {
                                        cn8Var.b.g(cn8Var.u0);
                                    }
                                    cn8Var.b.q(i19, 2);
                                }
                            } else if (cn8Var.O == 0) {
                                z2 = !cn8Var.M;
                                cn8Var.M = z2;
                                int i20 = cn8Var.k0;
                                cn8Var.v0();
                                boolean z8 = cn8Var.M;
                                an8 an8Var = cn8Var.b;
                                if (z8) {
                                    an8Var.p(cn8Var.k0, 2);
                                } else {
                                    an8Var.q(i20, 2);
                                }
                                if (cn8Var.M && cn8Var.L) {
                                    cn8Var.L = false;
                                    pd9 L2 = cn8Var.c.L(cn8Var.t0);
                                    if (L2 != null) {
                                        ((uqb) L2.a).setChecked(false);
                                    } else {
                                        cn8Var.b.g(cn8Var.t0);
                                    }
                                }
                                if (cn8Var.M) {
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
                    if (cn8Var.N && !cn8Var.M) {
                        cn8Var.c.getChildCount();
                        cn8Var.h.a();
                    }
                    for (int i22 = cn8Var.o0; i22 < cn8Var.o0 + cn8Var.E; i22++) {
                        pd9 L4 = cn8Var.c.L(i22);
                        if (L4 != null) {
                            View view2 = L4.a;
                            if (view2 instanceof fn8) {
                                fn8 fn8Var = (fn8) view2;
                                fn8Var.n(cn8Var.M, true);
                                fn8Var.r.a(zArr[i22 - cn8Var.o0], z6);
                                if (fn8Var.getTop() > ol.M(40.0f) && i == cn8Var.u0 && !cn8Var.N) {
                                    cn8Var.h.c(fn8Var.getCheckBox());
                                    cn8Var.N = true;
                                }
                            }
                        }
                    }
                    uqbVar.setChecked(z2);
                    cn8Var.k0();
                    return;
                } else {
                    return;
                }
            case 21:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 22:
                yq8 yq8Var = (yq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = yq8Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                vq8 vq8Var = yq8Var.e;
                if (view.isEnabled() && (view instanceof lr8)) {
                    lr8 lr8Var = (lr8) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(lr8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    lr8Var.c(true, true);
                    for (int i23 = 0; i23 < vq8Var.getChildCount(); i23++) {
                        View childAt = vq8Var.getChildAt(i23);
                        if (childAt instanceof lr8) {
                            lr8 lr8Var2 = (lr8) childAt;
                            if (lr8Var2.getTier() != lr8Var.getTier()) {
                                lr8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < vq8Var.getHiddenChildCount(); i24++) {
                        View X = vq8Var.X(i24);
                        if (X instanceof lr8) {
                            lr8 lr8Var3 = (lr8) X;
                            if (lr8Var3.getTier() != lr8Var.getTier()) {
                                lr8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < vq8Var.getCachedChildCount(); i25++) {
                        View Q = vq8Var.Q(i25);
                        if (Q instanceof lr8) {
                            lr8 lr8Var4 = (lr8) Q;
                            if (lr8Var4.getTier() != lr8Var.getTier()) {
                                lr8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < vq8Var.getAttachedScrapChildCount(); i26++) {
                        View P = vq8Var.P(i26);
                        if (P instanceof lr8) {
                            lr8 lr8Var5 = (lr8) P;
                            if (lr8Var5.getTier() != lr8Var.getTier()) {
                                lr8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((ar8Var = premiumPreviewFragment.f) != null && ar8Var.a.months < ((ar8) arrayList9.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z4 = true;
                    }
                    ol.S3(frameLayout, z4);
                    return;
                }
                return;
            case 23:
                xp8 xp8Var = (xp8) obj;
                if (view != null) {
                    xp8Var.G1(view, true);
                    xp8Var.l3 = false;
                    xp8Var.A0(0, view.getTop() - ((xp8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), ol.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 25:
                dt8 dt8Var = (dt8) obj;
                boolean z10 = dt8Var.E;
                if (i == dt8Var.x) {
                    pd pdVar2 = qj.L(dt8Var.getParentActivity(), pf6.M0(2131747627, null), pf6.M0(2131747628, null), pf6.M0(2131751555, null), new rk6(dt8Var, (byte) 16), null).a;
                    pdVar2.show();
                    pdVar2.h();
                    return;
                } else if (i == dt8Var.f) {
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
                        dt8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle l = wt2.l("isNeverShare", true);
                    if (z10) {
                        l.putInt("chatAddType", 2);
                    }
                    mg5 mg5Var = new mg5(l);
                    mg5Var.x = new at8(dt8Var);
                    dt8Var.presentFragment(mg5Var);
                    return;
                } else if (i >= dt8Var.r && i < dt8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", dt8Var.getMessagesController().x0.keyAt(i - dt8Var.r));
                        dt8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 26:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).z2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            case 28:
                z49 z49Var = (z49) obj;
                if ((view instanceof g49) && (document = ((g49) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        c59 c59Var = z49Var.a;
                        if (c59Var.d != null) {
                            if (!c59Var.getUserConfig().p() && ((a59Var = c59Var.h) == null || !a59Var.I.contains(Long.valueOf(j5)))) {
                                q59 q59Var = c59Var.d;
                                q59Var.getClass();
                                q59Var.d1(0, pf6.M0(2131746189, null), pf6.M0(2131746187, null));
                                q59Var.i0();
                                return;
                            }
                            q59 q59Var2 = c59Var.d;
                            q59Var2.getClass();
                            String str6 = "c:" + j5;
                            HashMap hashMap = q59Var2.K;
                            if (!hashMap.containsKey(str6)) {
                                dm l2 = dm.l(q59Var2.b, 2, document);
                                l2.b(q59Var2);
                                hashMap.put(str6, l2);
                            }
                            if (!str6.startsWith("c:")) {
                                str6 = str6.replace("️", "");
                            }
                            ArrayList arrayList10 = q59Var2.J;
                            int indexOf2 = arrayList10.indexOf(str6);
                            if (indexOf2 >= 0) {
                                arrayList10.remove(indexOf2);
                            } else {
                                if (arrayList10.size() >= 6) {
                                    arrayList10.remove(0);
                                }
                                arrayList10.add(str6);
                            }
                            q59Var2.c();
                            q59Var2.i0();
                            a59 a59Var2 = c59Var.h;
                            if (a59Var2 != null) {
                                ArrayList a = a59Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    jg4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                for (int i27 = 0; i27 < a.size(); i27++) {
                                    if (i27 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i27));
                                }
                                zg7.s1(a59Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                a59Var2.K = true;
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
                y89 y89Var = (y89) obj;
                ArrayList arrayList11 = y89Var.n;
                int d = y89Var.f.d(i);
                if (d == 0) {
                    x89 x89Var = y89Var.F;
                    if (x89Var != null) {
                        x89Var.k(t87.B1(((TLRPC.MessagePeerReaction) arrayList11.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList11.get(i));
                        return;
                    }
                    return;
                } else if (d == 1 && (v89Var = y89Var.H) != null) {
                    v89Var.d(y89Var.J);
                    return;
                } else {
                    return;
                }
        }
    }
}
