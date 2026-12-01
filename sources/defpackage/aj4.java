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
public final class aj4 implements eb9 {
    public final byte a;
    public final Object b;

    public aj4(Object obj, byte b) {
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
        hq8 hq8Var;
        TLRPC.Document document;
        e49 e49Var;
        z79 z79Var;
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
                bj4 bj4Var = (bj4) obj;
                ku2 ku2Var = bj4Var.p1;
                ArrayList arrayList2 = ((bj4) bj4Var.j1.e).q1;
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
                ArrayList y0 = bj4.y0(yk3Var, lf7Var, arrayList3, true, false);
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
                        yk3Var.showDialog(new o76(4, i3, null, context, yk3Var));
                        bj4Var.dismiss();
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
                        lh4.y0(lf7Var3, lf7Var.g, lf7Var.b, lf7Var.c, lf7Var.n, lf7Var.m, lf7Var.h, lf7Var.i, longSparseIntArray, false, false, true, true, false, yk3Var, null);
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
                            lh4.y0(lf7Var2, lf7Var4.g, lf7Var4.b, lf7Var4.c, lf7Var4.n, lf7Var4.m, lf7Var4.h, lf7Var4.i, longSparseIntArray, false, false, true, true, false, yk3Var, null);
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
                    yk3Var.presentFragment(new lh4(null, y0));
                }
                yk3Var.z3(true);
                bj4Var.dismiss();
                return;
            case 1:
                jn4 jn4Var = (jn4) obj;
                Runnable runnable = ((bn4) jn4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    jn4Var.c(false);
                    return;
                }
                return;
            case 2:
                op4 op4Var = (op4) obj;
                ArrayList arrayList4 = op4Var.X1;
                ArrayList arrayList5 = op4Var.Z1;
                if ((view instanceof ag5) && (i4 = (i - 1) - op4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = bh3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (op4Var.Y1.contains(Long.valueOf(n))) {
                            int i11 = -op4Var.t2;
                            op4Var.t2 = i11;
                            gl.B3(i11, view, null);
                            jx0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i12 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = op4Var.n1;
                            if (i12 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (ae2.V(M02)) {
                                    M0 = ue6.M0(2131750628, null);
                                } else {
                                    M0 = ue6.M0(2131750629, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (op4Var.u2 != n || System.currentTimeMillis() - op4Var.v2 > 1500) {
                                op4Var.u2 = n;
                                op4Var.v2 = System.currentTimeMillis();
                                h31 g = new p31(op4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((ag5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((ag5) view).c(true, true);
                    }
                    op4Var.X0(true);
                    op4Var.Y0();
                    op4Var.T0(false);
                    return;
                }
                return;
            case 3:
                cg5 cg5Var = (cg5) obj;
                if (cg5Var.getParentActivity() != null) {
                    if (i != cg5Var.n && i != 0) {
                        if (i == cg5Var.s) {
                            if (cg5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", cg5Var.f.link);
                                    cg5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ue6.M0(2131748856, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == cg5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cg5Var.getParentActivity());
                            alertDialog$Builder.a.U = ue6.M0(2131745745, null);
                            alertDialog$Builder.a.S = ue6.M0(2131745742, null);
                            alertDialog$Builder.j(ue6.M0(2131745743, null), new t25(cg5Var, (byte) 9));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            cg5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (cg5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cg5Var.f.link));
                            p31.j(cg5Var).j();
                            return;
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((mg5) obj).e0(i, view);
                return;
            case 5:
                rg5 rg5Var = (rg5) obj;
                if (i == rg5Var.Y1) {
                    rg5Var.W1.a.V0(true);
                    rg5Var.dismiss();
                    return;
                } else if (view instanceof rm6) {
                    rm6 rm6Var = (rm6) view;
                    if (!rg5Var.V1.contains(Long.valueOf(rm6Var.getUserId()))) {
                        rg5Var.W1.a.Z0(rm6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 6:
                ((iv5) obj).d0(i, view);
                return;
            case 7:
                qg8 qg8Var = (qg8) obj;
                a08 a08Var = (a08) a08.a().get(i);
                qg8Var.k1.setTypeface(a08Var.a);
                gb8 e3 = gb8.e(qg8Var.F1);
                String str3 = a08Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                o54 o54Var = qg8Var.I0;
                if (o54Var instanceof sqb) {
                    ((sqb) o54Var).setTypeface(a08Var);
                }
                qg8Var.B0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).h0(i, view);
                return;
            case 9:
                o76 o76Var = (o76) obj;
                HashSet hashSet = o76Var.p2;
                if (view instanceof jb) {
                    jb jbVar = (jb) view;
                    TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    jbVar.r.a(hashSet.contains(currentChannel), true);
                    o76Var.q1();
                    return;
                } else if (view instanceof ag5) {
                    if (o76Var.P1 || ((i5 = o76Var.Y1) != 11 && i5 != 34)) {
                        ag5 ag5Var = (ag5) view;
                        Object object = ag5Var.getObject();
                        if (ag5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i13 = -o76Var.L2;
                                o76Var.L2 = i13;
                                gl.B3(i13, ag5Var, null);
                                jx0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = lgc.l(fg7.s1(o76Var.a).X1(Long.valueOf(j4)));
                                }
                                boolean M3 = fg7.s1(o76Var.a).M3();
                                ViewGroup viewGroup = o76Var.b;
                                if (M3) {
                                    K = new p31((FrameLayout) viewGroup, o76Var.H0).Q(2131624213, 36, gl.T2(ue6.a0(null, null, 2131743407, str2)));
                                } else {
                                    K = new p31((FrameLayout) viewGroup, o76Var.H0).K(2131624213, gl.T2(ue6.a0(null, null, 2131743407, str2)), ue6.M0(2131743406, null), new y66(o76Var, (byte) 0));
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
                        ag5Var.c(hashSet.contains(object), true);
                        o76Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
            case 11:
                ((x37) obj).h(view);
                return;
            case 12:
                ((z97) obj).onBackPressed();
                return;
            case 13:
                ia7 ia7Var = (ia7) obj;
                int i14 = ia7Var.J;
                if (i >= i14 && i < ia7Var.K) {
                    z77 z77Var = (z77) ia7Var.y.get(i - i14);
                    if (z77Var.w4()) {
                        if (!ia7Var.c0(z77Var)) {
                            ia7Var.getOrCreateStoryViewer().J(ia7Var.getParentActivity(), z77Var.l, ibb.a(ia7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = z77.B0(z77Var.k);
                    Bundle bundle = new Bundle();
                    if (bh3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", z77Var.e1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (ia7Var.getMessagesController().C(bundle, ia7Var, null, null)) {
                        ia7Var.presentFragment(new ov1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                kz7 kz7Var = (kz7) obj;
                kz7Var.j3.accept(Integer.valueOf(kz7Var.i3.b(i)));
                gb8 gb8Var = kz7Var.i3;
                gb8Var.c.put(Integer.valueOf(gb8Var.f), Integer.valueOf(gb8Var.b(i)));
                gb8Var.e = true;
                return;
            case 15:
                vfb vfbVar = (vfb) obj;
                a08 a08Var2 = (a08) a08.a().get(i);
                vfbVar.b1.setTypeface(a08Var2.a);
                gb8 e4 = gb8.e(vfbVar.v1);
                String str4 = a08Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                o54 o54Var2 = vfbVar.z0;
                if (o54Var2 instanceof sqb) {
                    ((sqb) o54Var2).setTypeface(a08Var2);
                }
                vfbVar.O0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).r0(i, view);
                return;
            case 17:
                m88 m88Var = (m88) obj;
                m88Var.a(i, true);
                y78 y78Var = m88Var.h;
                if (y78Var != null) {
                    y78Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                qd8 qd8Var = (qd8) obj;
                ArrayList arrayList7 = qd8Var.n;
                ArrayList arrayList8 = qd8Var.f;
                hr6 hr6Var = qd8Var.K;
                if (hr6Var == null) {
                    boolean isEmpty = arrayList8.isEmpty();
                    arrayList = arrayList8;
                    if (isEmpty) {
                        if (i < arrayList7.size()) {
                            String str5 = (String) arrayList7.get(i);
                            pd8 pd8Var = qd8Var.u0;
                            if (pd8Var != null) {
                                pd8Var.u(str5);
                                return;
                            }
                            qd8Var.Q.getSearchField().setText(str5);
                            qd8Var.Q.getSearchField().setSelection(str5.length());
                            qd8Var.f0(qd8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList7.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(qd8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ue6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = ue6.M0(2131752018, null);
                            alertDialog$Builder2.j(ue6.M0(2131752056, null), new jd8(qd8Var, (byte) 0));
                            alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder2.a;
                            qd8Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                xtb.X(textView, zsb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    hv4 hv4Var = hr6Var.f;
                    if (hv4Var != null) {
                        arrayList = new zv4(Collections.EMPTY_LIST, hv4Var.e, hr6Var.g);
                    } else {
                        arrayList = new ArrayList(hr6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    r7 r7Var = qd8Var.Q;
                    if (r7Var != null) {
                        gl.u1(r7Var.getSearchField());
                    }
                    if (qd8Var.Z) {
                        qd8Var.e0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = qd8Var.U;
                    if (b2 != 1) {
                        i6 = 3;
                        if (b2 != 3) {
                            if (b2 != 2) {
                                i6 = 10;
                                if (b2 != 10) {
                                    if (qd8Var.V == null) {
                                        i8 = 4;
                                    }
                                    i6 = i8;
                                }
                            }
                            PhotoViewer.r0().T1(null, qd8Var, null);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i15 = qd8Var.I;
                            boolean z5 = qd8Var.J;
                            r0.h = i15;
                            r0.n = z5;
                            PhotoViewer.r0().o1(arrayList, i, i6, qd8Var.m0, qd8Var.y0, qd8Var.V);
                            return;
                        }
                    }
                    i6 = 1;
                    PhotoViewer.r0().T1(null, qd8Var, null);
                    PhotoViewer r02 = PhotoViewer.r0();
                    int i152 = qd8Var.I;
                    boolean z52 = qd8Var.J;
                    r02.h = i152;
                    r02.n = z52;
                    PhotoViewer.r0().o1(arrayList, i, i6, qd8Var.m0, qd8Var.y0, qd8Var.V);
                    return;
                }
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof kr6) {
                        ((kr6) obj2).s = photoViewer.l0();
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
                im8 im8Var = (im8) obj;
                boolean[] zArr = im8Var.x;
                if (i == im8Var.p0) {
                    im8Var.g0();
                    return;
                } else if (view instanceof wpb) {
                    wpb wpbVar = (wpb) view;
                    boolean z6 = im8Var.M;
                    zjb zjbVar = im8Var.R;
                    if (zjbVar != null) {
                        zjbVar.f();
                    }
                    if (im8Var.J) {
                        int i16 = -im8Var.P;
                        im8Var.P = i16;
                        gl.B3(i16, wpbVar, null);
                        jx0.APP_ERROR.a();
                        return;
                    }
                    if (i == im8Var.s0) {
                        z2 = !im8Var.H;
                        im8Var.H = z2;
                    } else {
                        int i17 = im8Var.v0;
                        if (i == i17) {
                            z2 = !im8Var.I;
                            im8Var.I = z2;
                        } else {
                            if (i == im8Var.w0) {
                                z3 = !im8Var.K;
                                im8Var.K = z3;
                                im8Var.u0();
                                int i18 = im8Var.v0;
                                if (i18 >= 0 && i17 < 0) {
                                    im8Var.b.i(i18);
                                } else if (i17 >= 0 && i18 < 0) {
                                    im8Var.b.s(i17);
                                }
                            } else if (i == im8Var.t0) {
                                boolean z7 = im8Var.L;
                                z3 = !z7;
                                im8Var.L = z3;
                                if (!z7 && im8Var.M) {
                                    int i19 = im8Var.k0;
                                    im8Var.M = false;
                                    im8Var.u0();
                                    vc9 L = im8Var.c.L(im8Var.u0);
                                    if (L != null) {
                                        ((wpb) L.a).setChecked(false);
                                    } else {
                                        im8Var.b.g(im8Var.u0);
                                    }
                                    im8Var.b.q(i19, 2);
                                }
                            } else if (im8Var.O == 0) {
                                z2 = !im8Var.M;
                                im8Var.M = z2;
                                int i20 = im8Var.k0;
                                im8Var.u0();
                                boolean z8 = im8Var.M;
                                gm8 gm8Var = im8Var.b;
                                if (z8) {
                                    gm8Var.p(im8Var.k0, 2);
                                } else {
                                    gm8Var.q(i20, 2);
                                }
                                if (im8Var.M && im8Var.L) {
                                    im8Var.L = false;
                                    vc9 L2 = im8Var.c.L(im8Var.t0);
                                    if (L2 != null) {
                                        ((wpb) L2.a).setChecked(false);
                                    } else {
                                        im8Var.b.g(im8Var.t0);
                                    }
                                }
                                if (im8Var.M) {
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
                    if (im8Var.N && !im8Var.M) {
                        im8Var.c.getChildCount();
                        im8Var.h.a();
                    }
                    for (int i22 = im8Var.o0; i22 < im8Var.o0 + im8Var.E; i22++) {
                        vc9 L3 = im8Var.c.L(i22);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof lm8) {
                                lm8 lm8Var = (lm8) view2;
                                lm8Var.n(im8Var.M, true);
                                lm8Var.r.a(zArr[i22 - im8Var.o0], z6);
                                if (lm8Var.getTop() > gl.M(40.0f) && i == im8Var.u0 && !im8Var.N) {
                                    im8Var.h.c(lm8Var.getCheckBox());
                                    im8Var.N = true;
                                }
                            }
                        }
                    }
                    wpbVar.setChecked(z2);
                    im8Var.j0();
                    return;
                } else {
                    return;
                }
            case 21:
                ((PremiumPreviewFragment) obj).s0(i, view);
                return;
            case 22:
                fq8 fq8Var = (fq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = fq8Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                cq8 cq8Var = fq8Var.e;
                if (view.isEnabled() && (view instanceof sq8)) {
                    sq8 sq8Var = (sq8) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(sq8Var.getTier());
                    premiumPreviewFragment.x0(true);
                    sq8Var.c(true, true);
                    for (int i23 = 0; i23 < cq8Var.getChildCount(); i23++) {
                        View childAt = cq8Var.getChildAt(i23);
                        if (childAt instanceof sq8) {
                            sq8 sq8Var2 = (sq8) childAt;
                            if (sq8Var2.getTier() != sq8Var.getTier()) {
                                sq8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < cq8Var.getHiddenChildCount(); i24++) {
                        View X = cq8Var.X(i24);
                        if (X instanceof sq8) {
                            sq8 sq8Var3 = (sq8) X;
                            if (sq8Var3.getTier() != sq8Var.getTier()) {
                                sq8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < cq8Var.getCachedChildCount(); i25++) {
                        View Q = cq8Var.Q(i25);
                        if (Q instanceof sq8) {
                            sq8 sq8Var4 = (sq8) Q;
                            if (sq8Var4.getTier() != sq8Var.getTier()) {
                                sq8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < cq8Var.getAttachedScrapChildCount(); i26++) {
                        View P = cq8Var.P(i26);
                        if (P instanceof sq8) {
                            sq8 sq8Var5 = (sq8) P;
                            if (sq8Var5.getTier() != sq8Var.getTier()) {
                                sq8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((hq8Var = premiumPreviewFragment.f) != null && hq8Var.a.months < ((hq8) arrayList9.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z4 = true;
                    }
                    gl.S3(frameLayout, z4);
                    return;
                }
                return;
            case 23:
                ep8 ep8Var = (ep8) obj;
                if (view != null) {
                    ep8Var.F1(view, true);
                    ep8Var.l3 = false;
                    ep8Var.A0(0, view.getTop() - ((ep8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), gl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).G0(i, view);
                return;
            case 25:
                ks8 ks8Var = (ks8) obj;
                boolean z10 = ks8Var.E;
                if (i == ks8Var.x) {
                    hd hdVar2 = ij.L(ks8Var.getParentActivity(), ue6.M0(2131747632, null), ue6.M0(2131747633, null), ue6.M0(2131751555, null), new wj6(ks8Var, (byte) 16), null).a;
                    hdVar2.show();
                    hdVar2.h();
                    return;
                } else if (i == ks8Var.f) {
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
                        ks8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle l = et2.l("isNeverShare", true);
                    if (z10) {
                        l.putInt("chatAddType", 2);
                    }
                    rf5 rf5Var = new rf5(l);
                    rf5Var.x = new hs8(ks8Var);
                    ks8Var.presentFragment(rf5Var);
                    return;
                } else if (i >= ks8Var.r && i < ks8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", ks8Var.getMessagesController().x0.keyAt(i - ks8Var.r));
                        ks8Var.presentFragment(new ProfileActivity(bundle4, null));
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
                d49 d49Var = (d49) obj;
                if ((view instanceof l39) && (document = ((l39) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        g49 g49Var = d49Var.a;
                        if (g49Var.d != null) {
                            if (!g49Var.getUserConfig().p() && ((e49Var = g49Var.h) == null || !e49Var.I.contains(Long.valueOf(j5)))) {
                                u49 u49Var = g49Var.d;
                                u49Var.getClass();
                                u49Var.d1(0, ue6.M0(2131746194, null), ue6.M0(2131746192, null));
                                u49Var.i0();
                                return;
                            }
                            u49 u49Var2 = g49Var.d;
                            u49Var2.getClass();
                            String str6 = "c:" + j5;
                            HashMap hashMap = u49Var2.K;
                            if (!hashMap.containsKey(str6)) {
                                vl l2 = vl.l(u49Var2.b, 2, document);
                                l2.b(u49Var2);
                                hashMap.put(str6, l2);
                            }
                            if (!str6.startsWith("c:")) {
                                str6 = str6.replace("️", "");
                            }
                            ArrayList arrayList10 = u49Var2.J;
                            int indexOf2 = arrayList10.indexOf(str6);
                            if (indexOf2 >= 0) {
                                arrayList10.remove(indexOf2);
                            } else {
                                if (arrayList10.size() >= 6) {
                                    arrayList10.remove(0);
                                }
                                arrayList10.add(str6);
                            }
                            u49Var2.c();
                            u49Var2.i0();
                            e49 e49Var2 = g49Var.h;
                            if (e49Var2 != null) {
                                ArrayList a = e49Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    nf4.w(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                for (int i27 = 0; i27 < a.size(); i27++) {
                                    if (i27 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i27));
                                }
                                fg7.s1(e49Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                e49Var2.K = true;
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
                c89 c89Var = (c89) obj;
                ArrayList arrayList11 = c89Var.n;
                int d = c89Var.f.d(i);
                if (d == 0) {
                    b89 b89Var = c89Var.F;
                    if (b89Var != null) {
                        b89Var.h(z77.B1(((TLRPC.MessagePeerReaction) arrayList11.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList11.get(i));
                        return;
                    }
                    return;
                } else if (d == 1 && (z79Var = c89Var.H) != null) {
                    z79Var.d(c89Var.J);
                    return;
                } else {
                    return;
                }
        }
    }
}
