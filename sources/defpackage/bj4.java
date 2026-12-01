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
public final class bj4 implements hb9 {
    public final byte a;
    public final Object b;

    public bj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        lf7 lf7Var;
        boolean z;
        lf7 lf7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        h31 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        kq8 kq8Var;
        TLRPC.Document document;
        h49 h49Var;
        c89 c89Var;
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
                cj4 cj4Var = (cj4) obj;
                ku2 ku2Var = cj4Var.p1;
                ArrayList arrayList2 = ((cj4) cj4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    lf7Var = (lf7) arrayList2.get(i);
                } else {
                    lf7Var = null;
                }
                if (view instanceof sx0) {
                    z = ((sx0) view).e;
                } else {
                    z = false;
                }
                yk3 yk3Var = (yk3) ((ro2) ku2Var.b).b;
                ArrayList arrayList3 = yk3Var.K2;
                ArrayList y0 = cj4.y0(yk3Var, lf7Var, arrayList3, true, false);
                if (!z) {
                    if (lf7Var != null) {
                        i2 = lf7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > yk3Var.getMessagesController().l4.k1.f() && !yk3Var.getUserConfig().p()) || size > yk3Var.getMessagesController().l4.l1.f()) {
                        Context context = yk3Var.fragmentView.getContext();
                        i3 = ((e) yk3Var).currentAccount;
                        yk3Var.showDialog(new p76(4, i3, null, context, yk3Var));
                        cj4Var.dismiss();
                        return;
                    }
                }
                if (lf7Var != null) {
                    LongSparseIntArray longSparseIntArray = lf7Var.j;
                    if (z) {
                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                            lf7Var.i.add((Long) arrayList3.get(i9));
                            lf7Var.h.remove(arrayList3.get(i9));
                        }
                        lf7 lf7Var3 = lf7Var;
                        mh4.y0(lf7Var3, lf7Var.g, lf7Var.b, lf7Var.c, lf7Var.n, lf7Var.m, lf7Var.h, lf7Var.i, longSparseIntArray, false, false, true, true, false, yk3Var, null);
                        if (arrayList3.size() == 1) {
                            j = ((Long) arrayList3.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView v3 = yk3Var.v3();
                        if (v3 != null) {
                            v3.k(j2, 21, Integer.valueOf(arrayList3.size()), lf7Var3, null, null);
                        }
                        yk3Var = yk3Var;
                    } else {
                        lf7 lf7Var4 = lf7Var;
                        if (!y0.isEmpty()) {
                            for (int i10 = 0; i10 < y0.size(); i10++) {
                                lf7Var4.i.remove(y0.get(i10));
                            }
                            lf7Var4.h.addAll(y0);
                            lf7Var2 = lf7Var4;
                            mh4.y0(lf7Var2, lf7Var4.g, lf7Var4.b, lf7Var4.c, lf7Var4.n, lf7Var4.m, lf7Var4.h, lf7Var4.i, longSparseIntArray, false, false, true, true, false, yk3Var, null);
                        } else {
                            lf7Var2 = lf7Var4;
                        }
                        yk3Var = yk3Var;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        }
                        long j3 = j;
                        lf7 lf7Var5 = lf7Var2;
                        UndoView v32 = yk3Var.v3();
                        if (v32 != null) {
                            v32.k(j3, 20, Integer.valueOf(y0.size()), lf7Var5, null, null);
                        }
                    }
                } else {
                    yk3Var.presentFragment(new mh4(null, y0));
                }
                yk3Var.z3(true);
                cj4Var.dismiss();
                return;
            case 1:
                kn4 kn4Var = (kn4) obj;
                Runnable runnable = ((cn4) kn4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    kn4Var.c(false);
                    return;
                }
                return;
            case 2:
                pp4 pp4Var = (pp4) obj;
                ArrayList arrayList4 = pp4Var.X1;
                ArrayList arrayList5 = pp4Var.Z1;
                if ((view instanceof bg5) && (i4 = (i - 1) - pp4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = bh3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (pp4Var.Y1.contains(Long.valueOf(n))) {
                            int i11 = -pp4Var.t2;
                            pp4Var.t2 = i11;
                            gl.B3(i11, view, null);
                            jx0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i12 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = pp4Var.n1;
                            if (i12 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (ae2.V(M02)) {
                                    M0 = ve6.M0(2131750628, null);
                                } else {
                                    M0 = ve6.M0(2131750629, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (pp4Var.u2 != n || System.currentTimeMillis() - pp4Var.v2 > 1500) {
                                pp4Var.u2 = n;
                                pp4Var.v2 = System.currentTimeMillis();
                                h31 g = new p31(pp4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((bg5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((bg5) view).c(true, true);
                    }
                    pp4Var.X0(true);
                    pp4Var.Y0();
                    pp4Var.T0(false);
                    return;
                }
                return;
            case 3:
                dg5 dg5Var = (dg5) obj;
                if (dg5Var.getParentActivity() != null) {
                    if (i != dg5Var.n && i != 0) {
                        if (i == dg5Var.s) {
                            if (dg5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", dg5Var.f.link);
                                    dg5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131748856, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    ae4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == dg5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dg5Var.getParentActivity());
                            alertDialog$Builder.a.U = ve6.M0(2131745745, null);
                            alertDialog$Builder.a.S = ve6.M0(2131745742, null);
                            alertDialog$Builder.j(ve6.M0(2131745743, null), new u25(dg5Var, (byte) 9));
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            dg5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (dg5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", dg5Var.f.link));
                            p31.j(dg5Var).j();
                            return;
                        } catch (Exception e2) {
                            ae4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((ng5) obj).e0(i, view);
                return;
            case 5:
                sg5 sg5Var = (sg5) obj;
                if (i == sg5Var.Y1) {
                    sg5Var.W1.a.V0(true);
                    sg5Var.dismiss();
                    return;
                } else if (view instanceof sm6) {
                    sm6 sm6Var = (sm6) view;
                    if (!sg5Var.V1.contains(Long.valueOf(sm6Var.getUserId()))) {
                        sg5Var.W1.a.Z0(sm6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 6:
                ((jv5) obj).d0(i, view);
                return;
            case 7:
                tg8 tg8Var = (tg8) obj;
                d08 d08Var = (d08) d08.a().get(i);
                tg8Var.k1.setTypeface(d08Var.a);
                jb8 e3 = jb8.e(tg8Var.F1);
                String str3 = d08Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                p54 p54Var = tg8Var.I0;
                if (p54Var instanceof vqb) {
                    ((vqb) p54Var).setTypeface(d08Var);
                }
                tg8Var.C0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).h0(i, view);
                return;
            case 9:
                p76 p76Var = (p76) obj;
                HashSet hashSet = p76Var.p2;
                if (view instanceof jb) {
                    jb jbVar = (jb) view;
                    TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    jbVar.r.a(hashSet.contains(currentChannel), true);
                    p76Var.q1();
                    return;
                } else if (view instanceof bg5) {
                    if (p76Var.P1 || ((i5 = p76Var.Y1) != 11 && i5 != 34)) {
                        bg5 bg5Var = (bg5) view;
                        Object object = bg5Var.getObject();
                        if (bg5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i13 = -p76Var.L2;
                                p76Var.L2 = i13;
                                gl.B3(i13, bg5Var, null);
                                jx0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = ogc.l(fg7.s1(p76Var.a).X1(Long.valueOf(j4)));
                                }
                                boolean M3 = fg7.s1(p76Var.a).M3();
                                ViewGroup viewGroup = p76Var.b;
                                if (M3) {
                                    K = new p31((FrameLayout) viewGroup, p76Var.H0).Q(2131624213, 36, gl.T2(ve6.a0(null, null, 2131743407, str2)));
                                } else {
                                    K = new p31((FrameLayout) viewGroup, p76Var.H0).K(2131624213, gl.T2(ve6.a0(null, null, 2131743407, str2)), ve6.M0(2131743406, null), new z66(p76Var, (byte) 0));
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
                        bg5Var.c(hashSet.contains(object), true);
                        p76Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
            case 11:
                ((y37) obj).h(view);
                return;
            case 12:
                ((aa7) obj).onBackPressed();
                return;
            case 13:
                ja7 ja7Var = (ja7) obj;
                int i14 = ja7Var.J;
                if (i >= i14 && i < ja7Var.K) {
                    a87 a87Var = (a87) ja7Var.y.get(i - i14);
                    if (a87Var.w4()) {
                        if (!ja7Var.c0(a87Var)) {
                            ja7Var.getOrCreateStoryViewer().J(ja7Var.getParentActivity(), a87Var.l, lbb.a(ja7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = a87.B0(a87Var.k);
                    Bundle bundle = new Bundle();
                    if (bh3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", a87Var.e1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (ja7Var.getMessagesController().C(bundle, ja7Var, null, null)) {
                        ja7Var.presentFragment(new ov1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                nz7 nz7Var = (nz7) obj;
                nz7Var.j3.accept(Integer.valueOf(nz7Var.i3.b(i)));
                jb8 jb8Var = nz7Var.i3;
                jb8Var.c.put(Integer.valueOf(jb8Var.f), Integer.valueOf(jb8Var.b(i)));
                jb8Var.e = true;
                return;
            case 15:
                yfb yfbVar = (yfb) obj;
                d08 d08Var2 = (d08) d08.a().get(i);
                yfbVar.b1.setTypeface(d08Var2.a);
                jb8 e4 = jb8.e(yfbVar.v1);
                String str4 = d08Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                p54 p54Var2 = yfbVar.z0;
                if (p54Var2 instanceof vqb) {
                    ((vqb) p54Var2).setTypeface(d08Var2);
                }
                yfbVar.O0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).r0(i, view);
                return;
            case 17:
                p88 p88Var = (p88) obj;
                p88Var.a(i, true);
                b88 b88Var = p88Var.h;
                if (b88Var != null) {
                    b88Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                td8 td8Var = (td8) obj;
                ArrayList arrayList7 = td8Var.n;
                ArrayList arrayList8 = td8Var.f;
                ir6 ir6Var = td8Var.K;
                if (ir6Var == null) {
                    boolean isEmpty = arrayList8.isEmpty();
                    arrayList = arrayList8;
                    if (isEmpty) {
                        if (i < arrayList7.size()) {
                            String str5 = (String) arrayList7.get(i);
                            sd8 sd8Var = td8Var.u0;
                            if (sd8Var != null) {
                                sd8Var.u(str5);
                                return;
                            }
                            td8Var.Q.getSearchField().setText(str5);
                            td8Var.Q.getSearchField().setSelection(str5.length());
                            td8Var.f0(td8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList7.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(td8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ve6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = ve6.M0(2131752018, null);
                            alertDialog$Builder2.j(ve6.M0(2131752056, null), new md8(td8Var, (byte) 0));
                            alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder2.a;
                            td8Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                aub.X(textView, ctb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    iv4 iv4Var = ir6Var.f;
                    if (iv4Var != null) {
                        arrayList = new aw4(Collections.EMPTY_LIST, iv4Var.e, ir6Var.g);
                    } else {
                        arrayList = new ArrayList(ir6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    r7 r7Var = td8Var.Q;
                    if (r7Var != null) {
                        gl.u1(r7Var.getSearchField());
                    }
                    if (td8Var.Z) {
                        td8Var.e0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = td8Var.U;
                    if (b2 != 1) {
                        i6 = 3;
                        if (b2 != 3) {
                            if (b2 != 2) {
                                i6 = 10;
                                if (b2 != 10) {
                                    if (td8Var.V == null) {
                                        i8 = 4;
                                    }
                                    i6 = i8;
                                }
                            }
                            PhotoViewer.r0().T1(null, td8Var, null);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i15 = td8Var.I;
                            boolean z5 = td8Var.J;
                            r0.h = i15;
                            r0.n = z5;
                            PhotoViewer.r0().o1(arrayList, i, i6, td8Var.m0, td8Var.y0, td8Var.V);
                            return;
                        }
                    }
                    i6 = 1;
                    PhotoViewer.r0().T1(null, td8Var, null);
                    PhotoViewer r02 = PhotoViewer.r0();
                    int i152 = td8Var.I;
                    boolean z52 = td8Var.J;
                    r02.h = i152;
                    r02.n = z52;
                    PhotoViewer.r0().o1(arrayList, i, i6, td8Var.m0, td8Var.y0, td8Var.V);
                    return;
                }
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof lr6) {
                        ((lr6) obj2).s = photoViewer.l0();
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
                lm8 lm8Var = (lm8) obj;
                boolean[] zArr = lm8Var.x;
                if (i == lm8Var.p0) {
                    lm8Var.g0();
                    return;
                } else if (view instanceof zpb) {
                    zpb zpbVar = (zpb) view;
                    boolean z6 = lm8Var.M;
                    ckb ckbVar = lm8Var.R;
                    if (ckbVar != null) {
                        ckbVar.f();
                    }
                    if (lm8Var.J) {
                        int i16 = -lm8Var.P;
                        lm8Var.P = i16;
                        gl.B3(i16, zpbVar, null);
                        jx0.APP_ERROR.a();
                        return;
                    }
                    if (i == lm8Var.s0) {
                        z2 = !lm8Var.H;
                        lm8Var.H = z2;
                    } else {
                        int i17 = lm8Var.v0;
                        if (i == i17) {
                            z2 = !lm8Var.I;
                            lm8Var.I = z2;
                        } else {
                            if (i == lm8Var.w0) {
                                z3 = !lm8Var.K;
                                lm8Var.K = z3;
                                lm8Var.u0();
                                int i18 = lm8Var.v0;
                                if (i18 >= 0 && i17 < 0) {
                                    lm8Var.b.i(i18);
                                } else if (i17 >= 0 && i18 < 0) {
                                    lm8Var.b.s(i17);
                                }
                            } else if (i == lm8Var.t0) {
                                boolean z7 = lm8Var.L;
                                z3 = !z7;
                                lm8Var.L = z3;
                                if (!z7 && lm8Var.M) {
                                    int i19 = lm8Var.k0;
                                    lm8Var.M = false;
                                    lm8Var.u0();
                                    yc9 L = lm8Var.c.L(lm8Var.u0);
                                    if (L != null) {
                                        ((zpb) L.a).setChecked(false);
                                    } else {
                                        lm8Var.b.g(lm8Var.u0);
                                    }
                                    lm8Var.b.q(i19, 2);
                                }
                            } else if (lm8Var.O == 0) {
                                z2 = !lm8Var.M;
                                lm8Var.M = z2;
                                int i20 = lm8Var.k0;
                                lm8Var.u0();
                                boolean z8 = lm8Var.M;
                                jm8 jm8Var = lm8Var.b;
                                if (z8) {
                                    jm8Var.p(lm8Var.k0, 2);
                                } else {
                                    jm8Var.q(i20, 2);
                                }
                                if (lm8Var.M && lm8Var.L) {
                                    lm8Var.L = false;
                                    yc9 L2 = lm8Var.c.L(lm8Var.t0);
                                    if (L2 != null) {
                                        ((zpb) L2.a).setChecked(false);
                                    } else {
                                        lm8Var.b.g(lm8Var.t0);
                                    }
                                }
                                if (lm8Var.M) {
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
                    if (lm8Var.N && !lm8Var.M) {
                        lm8Var.c.getChildCount();
                        lm8Var.h.a();
                    }
                    for (int i22 = lm8Var.o0; i22 < lm8Var.o0 + lm8Var.E; i22++) {
                        yc9 L3 = lm8Var.c.L(i22);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof om8) {
                                om8 om8Var = (om8) view2;
                                om8Var.n(lm8Var.M, true);
                                om8Var.r.a(zArr[i22 - lm8Var.o0], z6);
                                if (om8Var.getTop() > gl.M(40.0f) && i == lm8Var.u0 && !lm8Var.N) {
                                    lm8Var.h.c(om8Var.getCheckBox());
                                    lm8Var.N = true;
                                }
                            }
                        }
                    }
                    zpbVar.setChecked(z2);
                    lm8Var.j0();
                    return;
                } else {
                    return;
                }
            case 21:
                ((PremiumPreviewFragment) obj).s0(i, view);
                return;
            case 22:
                iq8 iq8Var = (iq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = iq8Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                fq8 fq8Var = iq8Var.e;
                if (view.isEnabled() && (view instanceof vq8)) {
                    vq8 vq8Var = (vq8) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(vq8Var.getTier());
                    premiumPreviewFragment.x0(true);
                    vq8Var.c(true, true);
                    for (int i23 = 0; i23 < fq8Var.getChildCount(); i23++) {
                        View childAt = fq8Var.getChildAt(i23);
                        if (childAt instanceof vq8) {
                            vq8 vq8Var2 = (vq8) childAt;
                            if (vq8Var2.getTier() != vq8Var.getTier()) {
                                vq8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < fq8Var.getHiddenChildCount(); i24++) {
                        View X = fq8Var.X(i24);
                        if (X instanceof vq8) {
                            vq8 vq8Var3 = (vq8) X;
                            if (vq8Var3.getTier() != vq8Var.getTier()) {
                                vq8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < fq8Var.getCachedChildCount(); i25++) {
                        View Q = fq8Var.Q(i25);
                        if (Q instanceof vq8) {
                            vq8 vq8Var4 = (vq8) Q;
                            if (vq8Var4.getTier() != vq8Var.getTier()) {
                                vq8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < fq8Var.getAttachedScrapChildCount(); i26++) {
                        View P = fq8Var.P(i26);
                        if (P instanceof vq8) {
                            vq8 vq8Var5 = (vq8) P;
                            if (vq8Var5.getTier() != vq8Var.getTier()) {
                                vq8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((kq8Var = premiumPreviewFragment.f) != null && kq8Var.a.months < ((kq8) arrayList9.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z4 = true;
                    }
                    gl.S3(frameLayout, z4);
                    return;
                }
                return;
            case 23:
                hp8 hp8Var = (hp8) obj;
                if (view != null) {
                    hp8Var.F1(view, true);
                    hp8Var.l3 = false;
                    hp8Var.A0(0, view.getTop() - ((hp8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), gl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).G0(i, view);
                return;
            case 25:
                ns8 ns8Var = (ns8) obj;
                boolean z10 = ns8Var.E;
                if (i == ns8Var.x) {
                    hd hdVar2 = ij.L(ns8Var.getParentActivity(), ve6.M0(2131747632, null), ve6.M0(2131747633, null), ve6.M0(2131751555, null), new xj6(ns8Var, (byte) 16), null).a;
                    hdVar2.show();
                    hdVar2.h();
                    return;
                } else if (i == ns8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new fh3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        yk3 yk3Var2 = new yk3(bundle2);
                        eVar2.a = yk3Var2;
                        yk3Var2.E2 = new ch3(eVar2);
                        yk3Var2.onFragmentCreate();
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
                        contactsActivity.V = new ch3(eVar2);
                        contactsActivity.onFragmentCreate();
                        ns8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle l = et2.l("isNeverShare", true);
                    if (z10) {
                        l.putInt("chatAddType", 2);
                    }
                    sf5 sf5Var = new sf5(l);
                    sf5Var.x = new ks8(ns8Var);
                    ns8Var.presentFragment(sf5Var);
                    return;
                } else if (i >= ns8Var.r && i < ns8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", ns8Var.getMessagesController().x0.keyAt(i - ns8Var.r));
                        ns8Var.presentFragment(new ProfileActivity(bundle4, null));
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
                g49 g49Var = (g49) obj;
                if ((view instanceof o39) && (document = ((o39) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        j49 j49Var = g49Var.a;
                        if (j49Var.d != null) {
                            if (!j49Var.getUserConfig().p() && ((h49Var = j49Var.h) == null || !h49Var.I.contains(Long.valueOf(j5)))) {
                                x49 x49Var = j49Var.d;
                                x49Var.getClass();
                                x49Var.d1(0, ve6.M0(2131746194, null), ve6.M0(2131746192, null));
                                x49Var.i0();
                                return;
                            }
                            x49 x49Var2 = j49Var.d;
                            x49Var2.getClass();
                            String str6 = "c:" + j5;
                            HashMap hashMap = x49Var2.K;
                            if (!hashMap.containsKey(str6)) {
                                vl l2 = vl.l(x49Var2.b, 2, document);
                                l2.b(x49Var2);
                                hashMap.put(str6, l2);
                            }
                            if (!str6.startsWith("c:")) {
                                str6 = str6.replace("️", "");
                            }
                            ArrayList arrayList10 = x49Var2.J;
                            int indexOf2 = arrayList10.indexOf(str6);
                            if (indexOf2 >= 0) {
                                arrayList10.remove(indexOf2);
                            } else {
                                if (arrayList10.size() >= 6) {
                                    arrayList10.remove(0);
                                }
                                arrayList10.add(str6);
                            }
                            x49Var2.c();
                            x49Var2.i0();
                            h49 h49Var2 = j49Var.h;
                            if (h49Var2 != null) {
                                ArrayList a = h49Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    of4.w(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                for (int i27 = 0; i27 < a.size(); i27++) {
                                    if (i27 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i27));
                                }
                                fg7.s1(h49Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                h49Var2.K = true;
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
                f89 f89Var = (f89) obj;
                ArrayList arrayList11 = f89Var.n;
                int d = f89Var.f.d(i);
                if (d == 0) {
                    e89 e89Var = f89Var.F;
                    if (e89Var != null) {
                        e89Var.h(a87.B1(((TLRPC.MessagePeerReaction) arrayList11.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList11.get(i));
                        return;
                    }
                    return;
                } else if (d == 1 && (c89Var = f89Var.H) != null) {
                    c89Var.d(f89Var.J);
                    return;
                } else {
                    return;
                }
        }
    }
}
