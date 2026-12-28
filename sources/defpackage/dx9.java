package defpackage;

import android.content.Context;
import android.content.Intent;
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
import org.telegram.messenger.voip.VoIPService;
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
public final class dx9 implements c11, NativeLifecycleLock.NativePointerRunnable, f0a, re, py6, QuickAckDelegate, ol7, ze9, nv2, ed7, af9, hq8, q39, we6, bf9, xob {
    public final byte a;
    public final Object b;
    public final Object c;

    public dx9(ph8 ph8Var, eb4 eb4Var, bb4 bb4Var) {
        this.a = (byte) 22;
        this.b = ph8Var;
        this.c = bb4Var;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        ooe ooeVar = (ooe) this.b;
        yv1 yv1Var = (yv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = ooeVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        ooeVar.K.k.media = messageMedia;
        yv1Var.getSendMessagesHelper().s(ooeVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        smb smbVar = (smb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        m63 m63Var = (m63) obj;
        rmb rmbVar = new rmb(m63Var.b, gn7.g(m63Var.a, m63Var.c));
        smbVar.c.add(rmbVar);
        long j = m63Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = smbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        smbVar.g(rmbVar);
    }

    @Override
    public final Object apply(Object obj) {
        dv8[] values;
        h0a h0aVar = (h0a) this.b;
        vc0 vc0Var = (vc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ub0 ub0Var = h0aVar.d;
        ArrayList e = h0aVar.e(sQLiteDatabase, vc0Var, ub0Var.b);
        for (dv8 dv8Var : dv8.values()) {
            if (dv8Var != vc0Var.c) {
                int size = ub0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(h0aVar.e(sQLiteDatabase, vc0Var.b(dv8Var), size));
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
                set.add(new g0a(query.getString(1), query.getString(2)));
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
                for (g0a g0aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(g0aVar.a, g0aVar.b);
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
                if (!((oy6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = nz3.c(((oy6) arrayList.get(i)).a);
                    if (nz3.g(c) != null) {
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
        ((wz9) this.b).b.removeCallbacks((pz9) this.c);
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        long e;
        int i2;
        int i3;
        int i4;
        int i5;
        lwb lwbVar;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 11:
                xhb xhbVar = (xhb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = xhbVar.P;
                xo6 xo6Var = xhbVar.b;
                rhb rhbVar = xhbVar.y;
                HashMap hashMap = xhbVar.d;
                ArrayList arrayList3 = xhbVar.c;
                cib cibVar = xhbVar.d0;
                uy0 uy0Var = cibVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    nhb nhbVar = (nhb) arrayList2.get(i);
                    int i6 = nhbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (nhbVar.n && cibVar.y1) {
                            new jhb(context, cibVar.a, cibVar.D1, cibVar.l1, new phb(xhbVar, (byte) 0), cibVar.K0).show();
                            return;
                        }
                        byte b2 = nhbVar.i;
                        if (b2 == 1) {
                            if (cibVar.G1 == 1 || cibVar.D0().isEmpty()) {
                                cibVar.F1 = 1;
                                cibVar.k1.E(1);
                            }
                            cibVar.G1 = 1;
                            xhbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (cibVar.G1 == 3 || (cibVar.q1.isEmpty() && cibVar.r1.isEmpty())) {
                                cibVar.F1 = 3;
                                cibVar.k1.E(1);
                            }
                            cibVar.G1 = 3;
                            xhbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (cibVar.G1 == 2) {
                                cibVar.F1 = 2;
                                cibVar.k1.E(1);
                            }
                            cibVar.G1 = 2;
                            xhbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (cibVar.G1 == 4) {
                                cibVar.F1 = 4;
                                cibVar.k1.E(1);
                            }
                            cibVar.G1 = 4;
                            xhbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                cibVar.G1 = nhbVar.i;
                                rhbVar.d.a();
                            } else {
                                tub tubVar = nhbVar.h;
                                if (tubVar != null) {
                                    long j = tubVar.id;
                                    int i8 = cib.W1;
                                    if (cibVar.F0(tubVar) > 200) {
                                        try {
                                            xhbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cibVar.K0, xhbVar.getContext());
                                        String M0 = ki6.M0(2131749036, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        zeVar.X = ki6.M0(2131749035, null);
                                        h50.v(null, 2131747396, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                xo6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        xhbVar.j(true);
                                    } else {
                                        tub O0 = gj7.w1(cibVar.a).O0(Long.valueOf(j));
                                        vub P0 = gj7.w1(cibVar.a).P0(j);
                                        if (P0 != null && (lwbVar = P0.participants) != null && (arrayList = lwbVar.participants) != null && !arrayList.isEmpty() && P0.participants.participants.size() >= P0.participants_count - 1) {
                                            xhbVar.e(j, P0.participants);
                                        } else {
                                            ze zeVar2 = xhbVar.K;
                                            if (zeVar2 != null) {
                                                zeVar2.dismiss();
                                                xhbVar.K = null;
                                            }
                                            xhbVar.L = j;
                                            ze zeVar3 = new ze(3, cibVar.K0, xhbVar.getContext());
                                            xhbVar.K = zeVar3;
                                            zeVar3.r(50L);
                                            xl7 b0 = xl7.b0(cibVar.a);
                                            b0.a.b(new o99(xhbVar, O0, b0, j));
                                        }
                                        if (!TextUtils.isEmpty(xhbVar.M)) {
                                            rhbVar.setText("");
                                            xhbVar.M = null;
                                            xhbVar.h(false);
                                        }
                                    }
                                } else {
                                    qzc qzcVar = nhbVar.g;
                                    if (qzcVar != null) {
                                        if (xhbVar.a == 0) {
                                            cibVar.G1 = 0;
                                        }
                                        long j2 = qzcVar.id;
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
                                            xo6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(xhbVar.M)) {
                                                rhbVar.setText("");
                                                xhbVar.M = null;
                                                xhbVar.h(false);
                                            }
                                            xo6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        xhbVar.j(true);
                                    }
                                }
                            }
                            xhbVar.g(true);
                            xhbVar.f(true);
                            rhbVar.P = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof tfe) {
                            tfe tfeVar = (tfe) view;
                            tfeVar.setChecked(!tfeVar.d());
                            nhbVar.k = tfeVar.d();
                            byte b3 = nhbVar.c;
                            if (b3 == 0) {
                                boolean d = tfeVar.d();
                                cibVar.v1 = d;
                                if (cibVar.G1 == 4) {
                                    i7 = 1;
                                }
                                wie wieVar = cibVar.K0;
                                if (d) {
                                    u41 u41Var = new u41(uy0Var, wieVar);
                                    if (i7 != 0) {
                                        i5 = 2131744119;
                                    } else {
                                        i5 = 2131744120;
                                    }
                                    n41 G = u41Var.G(2131624072, 4, ki6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                u41 u41Var2 = new u41(uy0Var, wieVar);
                                if (i7 != 0) {
                                    i4 = 2131744133;
                                } else {
                                    i4 = 2131744134;
                                }
                                n41 G2 = u41Var2.G(2131624133, 4, ki6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = tfeVar.d();
                                cibVar.w1 = d2;
                                boolean z = cibVar.l1 instanceof r5c;
                                wie wieVar2 = cibVar.K0;
                                if (d2) {
                                    u41 u41Var3 = new u41(uy0Var, wieVar2);
                                    if (z) {
                                        i3 = 2131744157;
                                    } else {
                                        i3 = 2131744121;
                                    }
                                    n41 G3 = u41Var3.G(2131624121, 4, ki6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    u41 u41Var4 = new u41(uy0Var, wieVar2);
                                    if (z) {
                                        i2 = 2131744158;
                                    } else {
                                        i2 = 2131744135;
                                    }
                                    n41 G4 = u41Var4.G(2131624021, 4, ki6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                xhbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                cibVar.u1 = tfeVar.d();
                                xhbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = nhbVar.q;
                        if (b4 == 0) {
                            gib gibVar = cibVar.V1;
                            if (gibVar != null) {
                                gibVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            p5c p5cVar = cibVar.l1;
                            if (p5cVar != null) {
                                e = fj3.m(p5cVar);
                            } else {
                                e = b6f.h(cibVar.a).e();
                            }
                            int i9 = cib.W1;
                            g16 I = g16.I(xhbVar, cibVar.K0, view);
                            I.b(2131232061, ki6.M0(2131744238, null), new vx9(xhbVar, e, (byte) 8), false);
                            I.k();
                            g16.e(I, gj7.w1(cibVar.a).S1().A(e, true), cibVar.t1, false, null, new jl9(xhbVar, I, (byte) 22));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = xhbVar.getContext();
                            int i10 = cib.W1;
                            ze zeVar4 = new ze(3, cibVar.K0, context2);
                            zeVar4.r(500L);
                            ?? tLMethod = new TLMethod();
                            tLMethod.live_story = true;
                            p5c p5cVar2 = cibVar.l1;
                            p5c p5cVar3 = p5cVar2;
                            if (p5cVar2 == null) {
                                p5cVar3 = new TLObject();
                            }
                            tLMethod.peer = p5cVar3;
                            ConnectionsManager.getInstance(cibVar.a).sendRequest(tLMethod, new zv8(xhbVar, zeVar4, tLMethod, (byte) 24));
                            return;
                        } else if (b4 == 6) {
                            cibVar.z1 = false;
                            xhbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 14:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                return;
            default:
                b8f b8fVar = (b8f) obj;
                d3f G5 = ((t4f) obj2).j3.G(i);
                if (G5 != null) {
                    b8fVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean f(int i, View view) {
        String str;
        nwe nweVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                c0 c0Var = (c0) obj2;
                d0 d0Var = (d0) obj;
                ThemeActivity themeActivity = c0Var.e;
                if (i < 0 || i >= d0Var.e.size()) {
                    return false;
                }
                yie yieVar = (yie) d0Var.e.get(i);
                if (yieVar.a < 100 || yieVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = ki6.M0(2131747362, "OpenInEditor");
                String M02 = ki6.M0(2131744982, "ShareTheme");
                TLRPC.TL_theme tL_theme = yieVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = ki6.M0(2131743594, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, ki6.M0(2131751409, "DeleteTheme")};
                ju5 ju5Var = new ju5(c0Var, yieVar, d0Var, (byte) 1);
                ze zeVar = alertDialog$Builder.a;
                zeVar.T = charSequenceArr;
                zeVar.U = new int[]{2131232131, 2131232378, 2131232218, 2131232123};
                zeVar.Q = ju5Var;
                themeActivity.showDialog(zeVar);
                zeVar.m(zeVar.O0.size() - 1, aje.v0(null, aje.k7, false), aje.v0(null, aje.j7, false));
                return true;
            default:
                ft1 ft1Var = (ft1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((jve) ((nve) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (nweVar = ft1Var.a.k2) == null || !nweVar.l(tL_forumTopic, view, true)) {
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
            case 26:
                Iterable iterable = (Iterable) obj;
                h0a h0aVar = (h0a) dc0Var.c;
                h0aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    h0aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(h0a.j(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((h0a) dc0Var.i).f(((Integer) entry.getValue()).intValue(), yk6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void i(ky7 ky7Var) {
        ave aveVar = ((xue) this.b).a;
        aveVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        aveVar.i0();
    }

    @Override
    public final void invoke(Object obj) {
        xv9 xv9Var = (xv9) obj;
        ((eye) ((ph8) this.b).b).p.getClass();
        xv9Var.getClass();
        tg4.g((bb4) this.c, true);
        xv9Var.b.countDown();
    }

    @Override
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                uqa uqaVar = (uqa) obj2;
                e eVar = uqaVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((uv7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(uqaVar.c1), (qzc) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().i5(false);
                return;
            default:
                tub tubVar = (tub) obj;
                uue uueVar = ((gue) obj2).b;
                uueVar.getNotificationCenter().n(uueVar, 4);
                uueVar.getNotificationCenter().k(4, new Object[0]);
                uueVar.finishFragment();
                uueVar.getNotificationCenter().k(182, Long.valueOf(-tubVar.id), null, tubVar, Boolean.valueOf(z));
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
        nm.h3(new vda((vfa) this.b, message, message.id, (byte) 1));
    }

    @Override
    public final void u(ze zeVar, int i) {
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                hm3 hm3Var = (hm3) obj2;
                hm3Var.getClass();
                zeVar.dismiss();
                hm3Var.P0.getDownloadController().j((ArrayList) obj);
                hm3Var.R(false);
                return;
            case 7:
                daa daaVar = (daa) obj2;
                qzc qzcVar = (qzc) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    daaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    bd8 bd8Var = new bd8(daaVar, qzcVar, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = bd8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                ((Runnable) obj2).run();
                ?? tLMethod = new TLMethod();
                tLMethod.stickerset = sy6.c0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(b6f.w0).sendRequest(tLMethod, new ag1((byte) 11));
                return;
            case 13:
                ((ThemeActivity) obj2).G0((oeb) obj);
                return;
            case 17:
                c0 c0Var = (c0) obj2;
                zie zieVar = (zie) obj;
                c0Var.getClass();
                gj7 w1 = gj7.w1(zieVar.I);
                if (zieVar == aje.J) {
                    z = true;
                } else {
                    z = false;
                }
                w1.P4(zieVar, null, z, true);
                HashMap hashMap = aje.H;
                if (zieVar.b == null) {
                    z2 = false;
                } else {
                    if (aje.I == zieVar) {
                        aje.q(aje.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (zieVar == aje.J) {
                        aje.J = (zie) hashMap.get("Dark Blue");
                    }
                    zieVar.s();
                    aje.G.remove(zieVar);
                    hashMap.remove(zieVar.a);
                    vie vieVar = zieVar.m0;
                    if (vieVar != null) {
                        vieVar.a();
                    }
                    aje.F.remove(zieVar);
                    new File(zieVar.b).delete();
                    aje.x1(true, false);
                }
                if (z2) {
                    ((ActionBarLayout) ThemeActivity.C0(c0Var.e)).W(true, true);
                }
                yv7.e().k(275, new Object[0]);
                return;
            case 23:
                ((q2f) obj2).A0((byte[]) obj);
                return;
            case 28:
                Runnable runnable = (Runnable) obj;
                joe joeVar = ((d7f) obj2).n;
                if (joeVar != null) {
                    joeVar.run();
                }
                runnable.run();
                return;
            default:
                lhf lhfVar = (lhf) obj2;
                ((boolean[]) obj)[0] = true;
                lhfVar.s0 = 17;
                Intent intent = new Intent(lhfVar.b, VoIPService.class);
                intent.putExtra("user_id", lhfVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", lhfVar.a);
                try {
                    lhfVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    tg4.g(th, true);
                    return;
                }
        }
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public dx9(Object obj, Object obj2, byte b) {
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
    public final boolean mo11e(float f, float f2, int i, View view) {
        c8f c8fVar = (c8f) this.c;
        d3f G = ((t4f) this.b).j3.G(i);
        if (G == null) {
            return false;
        }
        return c8fVar.f(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
