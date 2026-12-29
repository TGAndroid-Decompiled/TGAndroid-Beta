package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.c0;
import org.telegram.ui.d0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;
public final class hv9 implements mx3, d11, NativeLifecycleLock.NativePointerRunnable, y1a, re, wz6, QuickAckDelegate, tm7, rg9, ov2, ke7, sg9, zr8, i59, af6, tg9, frb {
    public final byte a;
    public final Object b;
    public final Object c;

    public hv9(hj8 hj8Var, fb4 fb4Var, cb4 cb4Var) {
        this.a = (byte) 23;
        this.b = hj8Var;
        this.c = cb4Var;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        pre preVar = (pre) this.b;
        yv1 yv1Var = (yv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = preVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        preVar.K.k.media = messageMedia;
        yv1Var.getSendMessagesHelper().s(preVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        apb apbVar = (apb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        n63 n63Var = (n63) obj;
        zob zobVar = new zob(n63Var.b, lo7.g(n63Var.a, n63Var.c));
        apbVar.c.add(zobVar);
        long j = n63Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = apbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        apbVar.g(zobVar);
    }

    @Override
    public final Object apply(Object obj) {
        ww8[] values;
        a2a a2aVar = (a2a) this.b;
        vc0 vc0Var = (vc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ub0 ub0Var = a2aVar.d;
        ArrayList e = a2aVar.e(sQLiteDatabase, vc0Var, ub0Var.b);
        for (ww8 ww8Var : ww8.values()) {
            if (ww8Var != vc0Var.c) {
                int size = ub0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(a2aVar.e(sQLiteDatabase, vc0Var.b(ww8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < e.size(); i++) {
            sb.append(((ic0) e.get(i)).a);
            if (i < e.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new z1a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = e.listIterator();
        while (listIterator.hasNext()) {
            ic0 ic0Var = (ic0) listIterator.next();
            long j2 = ic0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                sb0 c = ic0Var.c.c();
                for (z1a z1aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(z1aVar.a, z1aVar.b);
                }
                listIterator.set(new ic0(j2, ic0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((vz6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = oz3.c(((vz6) arrayList.get(i)).a);
                    if (oz3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void cancel() {
        ((p1a) this.b).b.removeCallbacks((i1a) this.c);
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        long e;
        int i2;
        int i3;
        int i4;
        int i5;
        tyb tybVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                sjb sjbVar = (sjb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = sjbVar.P;
                sp6 sp6Var = sjbVar.b;
                mjb mjbVar = sjbVar.y;
                HashMap hashMap = sjbVar.d;
                ArrayList arrayList3 = sjbVar.c;
                xjb xjbVar = sjbVar.d0;
                uy0 uy0Var = xjbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    ijb ijbVar = (ijb) arrayList2.get(i);
                    int i6 = ijbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (ijbVar.n && xjbVar.y1) {
                            new ejb(context, xjbVar.a, xjbVar.D1, xjbVar.l1, new kjb(sjbVar, (byte) 0), xjbVar.K0).show();
                            return;
                        }
                        byte b2 = ijbVar.i;
                        if (b2 == 1) {
                            if (xjbVar.G1 == 1 || xjbVar.D0().isEmpty()) {
                                xjbVar.F1 = 1;
                                xjbVar.k1.E(1);
                            }
                            xjbVar.G1 = 1;
                            sjbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (xjbVar.G1 == 3 || (xjbVar.q1.isEmpty() && xjbVar.r1.isEmpty())) {
                                xjbVar.F1 = 3;
                                xjbVar.k1.E(1);
                            }
                            xjbVar.G1 = 3;
                            sjbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (xjbVar.G1 == 2) {
                                xjbVar.F1 = 2;
                                xjbVar.k1.E(1);
                            }
                            xjbVar.G1 = 2;
                            sjbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (xjbVar.G1 == 4) {
                                xjbVar.F1 = 4;
                                xjbVar.k1.E(1);
                            }
                            xjbVar.G1 = 4;
                            sjbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                xjbVar.G1 = ijbVar.i;
                                mjbVar.d.a();
                            } else {
                                bxb bxbVar = ijbVar.h;
                                if (bxbVar != null) {
                                    long j = bxbVar.id;
                                    int i8 = xjb.W1;
                                    if (xjbVar.F0(bxbVar) > 200) {
                                        try {
                                            sjbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xjbVar.K0, sjbVar.getContext());
                                        String M0 = fj6.M0(2131749036, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        zeVar.X = fj6.M0(2131749035, null);
                                        h50.v(null, 2131747363, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                sp6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        sjbVar.j(true);
                                    } else {
                                        bxb O0 = mk7.w1(xjbVar.a).O0(Long.valueOf(j));
                                        dxb P0 = mk7.w1(xjbVar.a).P0(j);
                                        if (P0 != null && (tybVar = P0.participants) != null && (arrayList = tybVar.participants) != null && !arrayList.isEmpty() && P0.participants.participants.size() >= P0.participants_count - 1) {
                                            sjbVar.e(j, P0.participants);
                                        } else {
                                            ze zeVar2 = sjbVar.K;
                                            if (zeVar2 != null) {
                                                zeVar2.dismiss();
                                                sjbVar.K = null;
                                            }
                                            sjbVar.L = j;
                                            ze zeVar3 = new ze(3, xjbVar.K0, sjbVar.getContext());
                                            sjbVar.K = zeVar3;
                                            zeVar3.r(50L);
                                            cn7 c0 = cn7.c0(xjbVar.a);
                                            c0.a.b(new hb9(sjbVar, O0, c0, j));
                                        }
                                        if (!TextUtils.isEmpty(sjbVar.M)) {
                                            mjbVar.setText("");
                                            sjbVar.M = null;
                                            sjbVar.h(false);
                                        }
                                    }
                                } else {
                                    k2d k2dVar = ijbVar.g;
                                    if (k2dVar != null) {
                                        if (sjbVar.a == 0) {
                                            xjbVar.G1 = 0;
                                        }
                                        long j2 = k2dVar.id;
                                        HashSet hashSet = new HashSet(arrayList3);
                                        if (arrayList3.contains(Long.valueOf(j2))) {
                                            Iterator it = hashMap.entrySet().iterator();
                                            while (it.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it.next();
                                                if (((ArrayList) entry.getValue()).contains(Long.valueOf(j2))) {
                                                    it.remove();
                                                    hashSet.addAll((Collection) entry.getValue());
                                                }
                                            }
                                            hashSet.remove(Long.valueOf(j2));
                                            sp6Var.k(j2, Boolean.FALSE);
                                        } else {
                                            Iterator it2 = hashMap.entrySet().iterator();
                                            while (it2.hasNext()) {
                                                Map.Entry entry2 = (Map.Entry) it2.next();
                                                if (((ArrayList) entry2.getValue()).contains(Long.valueOf(j2))) {
                                                    it2.remove();
                                                    hashSet.addAll((Collection) entry2.getValue());
                                                }
                                            }
                                            hashSet.add(Long.valueOf(j2));
                                            if (!TextUtils.isEmpty(sjbVar.M)) {
                                                mjbVar.setText("");
                                                sjbVar.M = null;
                                                sjbVar.h(false);
                                            }
                                            sp6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        sjbVar.j(true);
                                    }
                                }
                            }
                            sjbVar.g(true);
                            sjbVar.f(true);
                            mjbVar.P = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof pie) {
                            pie pieVar = (pie) view;
                            pieVar.setChecked(!pieVar.d());
                            ijbVar.k = pieVar.d();
                            byte b3 = ijbVar.c;
                            if (b3 == 0) {
                                boolean d = pieVar.d();
                                xjbVar.v1 = d;
                                if (xjbVar.G1 == 4) {
                                    i7 = 1;
                                }
                                ule uleVar = xjbVar.K0;
                                if (d) {
                                    v41 v41Var = new v41(uy0Var, uleVar);
                                    if (i7 != 0) {
                                        i5 = 2131744085;
                                    } else {
                                        i5 = 2131744086;
                                    }
                                    o41 G = v41Var.G(2131624072, 4, fj6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                v41 v41Var2 = new v41(uy0Var, uleVar);
                                if (i7 != 0) {
                                    i4 = 2131744099;
                                } else {
                                    i4 = 2131744100;
                                }
                                o41 G2 = v41Var2.G(2131624133, 4, fj6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = pieVar.d();
                                xjbVar.w1 = d2;
                                boolean z = xjbVar.l1 instanceof i8c;
                                ule uleVar2 = xjbVar.K0;
                                if (d2) {
                                    v41 v41Var3 = new v41(uy0Var, uleVar2);
                                    if (z) {
                                        i3 = 2131744123;
                                    } else {
                                        i3 = 2131744087;
                                    }
                                    o41 G3 = v41Var3.G(2131624121, 4, fj6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    v41 v41Var4 = new v41(uy0Var, uleVar2);
                                    if (z) {
                                        i2 = 2131744124;
                                    } else {
                                        i2 = 2131744101;
                                    }
                                    o41 G4 = v41Var4.G(2131624021, 4, fj6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                sjbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                xjbVar.u1 = pieVar.d();
                                sjbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = ijbVar.q;
                        if (b4 == 0) {
                            bkb bkbVar = xjbVar.V1;
                            if (bkbVar != null) {
                                bkbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            g8c g8cVar = xjbVar.l1;
                            if (g8cVar != null) {
                                e = gj3.m(g8cVar);
                            } else {
                                e = t9f.h(xjbVar.a).e();
                            }
                            int i9 = xjb.W1;
                            h16 I = h16.I(sjbVar, xjbVar.K0, view);
                            I.b(2131232061, fj6.M0(2131744205, null), new xy9(sjbVar, e, (byte) 9), false);
                            I.k();
                            h16.e(I, mk7.w1(xjbVar.a).S1().A(e, true), xjbVar.t1, false, null, new yn9(sjbVar, I, (byte) 21));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = sjbVar.getContext();
                            int i10 = xjb.W1;
                            ze zeVar4 = new ze(3, xjbVar.K0, context2);
                            zeVar4.r(500L);
                            ?? tLMethod = new TLMethod();
                            tLMethod.live_story = true;
                            g8c g8cVar2 = xjbVar.l1;
                            g8c g8cVar3 = g8cVar2;
                            if (g8cVar2 == null) {
                                g8cVar3 = new TLObject();
                            }
                            tLMethod.peer = g8cVar3;
                            ConnectionsManager.getInstance(xjbVar.a).sendRequest(tLMethod, new pc8(sjbVar, zeVar4, (Object) tLMethod, (byte) 27));
                            return;
                        } else if (b4 == 6) {
                            xjbVar.z1 = false;
                            sjbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 15:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                return;
            default:
                sbf sbfVar = (sbf) obj;
                v6f G5 = ((l8f) obj2).j3.G(i);
                if (G5 != null) {
                    sbfVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean f(int i, View view) {
        String str;
        rze rzeVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 17:
                c0 c0Var = (c0) obj2;
                d0 d0Var = (d0) obj;
                ThemeActivity themeActivity = c0Var.e;
                if (i < 0 || i >= d0Var.e.size()) {
                    return false;
                }
                wle wleVar = (wle) d0Var.e.get(i);
                if (wleVar.a < 100 || wleVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = fj6.M0(2131747329, "OpenInEditor");
                String M02 = fj6.M0(2131744949, "ShareTheme");
                TLRPC.TL_theme tL_theme = wleVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = fj6.M0(2131743560, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, fj6.M0(2131751409, "DeleteTheme")};
                lu5 lu5Var = new lu5(c0Var, wleVar, d0Var, (byte) 1);
                ze zeVar = alertDialog$Builder.a;
                zeVar.T = charSequenceArr;
                zeVar.U = new int[]{2131232131, 2131232378, 2131232218, 2131232123};
                zeVar.Q = lu5Var;
                themeActivity.showDialog(zeVar);
                zeVar.m(zeVar.O0.size() - 1, yle.v0(null, yle.k7, false), yle.v0(null, yle.j7, false));
                return true;
            default:
                ht1 ht1Var = (ht1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((nye) ((rye) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (rzeVar = ht1Var.a.k2) == null || !rzeVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final Object h() {
        byte b = this.a;
        Object obj = this.c;
        dc0 dc0Var = (dc0) this.b;
        switch (b) {
            case 27:
                Iterable iterable = (Iterable) obj;
                a2a a2aVar = (a2a) dc0Var.c;
                a2aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    a2aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(a2a.j(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((a2a) dc0Var.i).f(((Integer) entry.getValue()).intValue(), tl6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void i(qz7 qz7Var) {
        dye dyeVar = ((aye) this.b).a;
        dyeVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        dyeVar.i0();
    }

    @Override
    public final void invoke(Object obj) {
        rx9 rx9Var = (rx9) obj;
        ((h1f) ((hj8) this.b).b).p.getClass();
        rx9Var.getClass();
        ug4.g((cb4) this.c, true);
        rx9Var.b.countDown();
    }

    @Override
    public final void l() {
        ov9 ov9Var = (ov9) this.b;
        rv9 rv9Var = (rv9) this.c;
        ikc ikcVar = rv9Var.b;
        if (ikcVar != null) {
            dhe.d(ikcVar, rv9Var.a.getText());
        }
        nr9 nr9Var = ov9Var.I;
        if (nr9Var != null && ov9Var.a != null) {
            nr9Var.a.f4();
        }
    }

    @Override
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 10:
                nsa nsaVar = (nsa) obj2;
                e eVar = nsaVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((ax7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(nsaVar.c1), (k2d) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().g5(false);
                return;
            default:
                bxb bxbVar = (bxb) obj;
                xxe xxeVar = ((jxe) obj2).b;
                xxeVar.getNotificationCenter().n(xxeVar, 4);
                xxeVar.getNotificationCenter().k(4, new Object[0]);
                xxeVar.finishFragment();
                xxeVar.getNotificationCenter().k(182, Long.valueOf(-bxbVar.id), null, bxbVar, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        nm.h3(new ofa((oha) this.b, message, message.id, (byte) 1));
    }

    @Override
    public final void u(ze zeVar, int i) {
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                im3 im3Var = (im3) obj2;
                im3Var.getClass();
                zeVar.dismiss();
                im3Var.P0.getDownloadController().j((ArrayList) obj);
                im3Var.R(false);
                return;
            case 8:
                yba ybaVar = (yba) obj2;
                k2d k2dVar = (k2d) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    ybaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ue8 ue8Var = new ue8(ybaVar, k2dVar, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = ue8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 11:
                ((Runnable) obj2).run();
                ?? tLMethod = new TLMethod();
                tLMethod.stickerset = zz6.c0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(t9f.w0).sendRequest(tLMethod, new bg1((byte) 11));
                return;
            case 14:
                ((ThemeActivity) obj2).G0((ufb) obj);
                return;
            case 18:
                c0 c0Var = (c0) obj2;
                xle xleVar = (xle) obj;
                c0Var.getClass();
                mk7 w1 = mk7.w1(xleVar.I);
                if (xleVar == yle.J) {
                    z = true;
                } else {
                    z = false;
                }
                w1.N4(xleVar, null, z, true);
                HashMap hashMap = yle.H;
                if (xleVar.b == null) {
                    z2 = false;
                } else {
                    if (yle.I == xleVar) {
                        yle.q(yle.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (xleVar == yle.J) {
                        yle.J = (xle) hashMap.get("Dark Blue");
                    }
                    xleVar.s();
                    yle.G.remove(xleVar);
                    hashMap.remove(xleVar.a);
                    tle tleVar = xleVar.m0;
                    if (tleVar != null) {
                        tleVar.a();
                    }
                    yle.F.remove(xleVar);
                    new File(xleVar.b).delete();
                    yle.x1(true, false);
                }
                if (z2) {
                    ((ActionBarLayout) ThemeActivity.C0(c0Var.e)).W(true, true);
                }
                ex7.e().k(275, new Object[0]);
                return;
            case 24:
                ((i6f) obj2).A0((byte[]) obj);
                return;
            default:
                Runnable runnable = (Runnable) obj;
                jaf jafVar = ((waf) obj2).n;
                if (jafVar != null) {
                    jafVar.run();
                }
                runnable.run();
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public hv9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void p(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }

    @Override
    public final boolean mo5e(float f, float f2, int i, View view) {
        tbf tbfVar = (tbf) this.c;
        v6f G = ((l8f) this.b).j3.G(i);
        if (G == null) {
            return false;
        }
        return tbfVar.f(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
