package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.io.Serializable;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
public final class u0a implements v0a, vd, jy6, QuickAckDelegate, omc, nl7, pf9, ew2, jd7, qf9, mq8, a49, rf9, mqb {
    public final byte a;
    public final Object b;
    public final Object c;

    public u0a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        l3c l3cVar = (l3c) this.b;
        gw1 gw1Var = (gw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = l3cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        l3cVar.H.k.media = messageMedia;
        gw1Var.getSendMessagesHelper().s(l3cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        hob hobVar = (hob) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        k73 k73Var = (k73) obj;
        gob gobVar = new gob(k73Var.b, ohf.l3(k73Var.a, k73Var.c));
        hobVar.c.add(gobVar);
        long j = k73Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = hobVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        hobVar.g(gobVar);
    }

    @Override
    public final Object apply(Object obj) {
        jv8[] values;
        x0a x0aVar = (x0a) this.b;
        cc0 cc0Var = (cc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        bb0 bb0Var = x0aVar.d;
        ArrayList d = x0aVar.d(sQLiteDatabase, cc0Var, bb0Var.b);
        for (jv8 jv8Var : jv8.values()) {
            if (jv8Var != cc0Var.c) {
                int size = bb0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(x0aVar.d(sQLiteDatabase, cc0Var.b(jv8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((pb0) d.get(i)).a);
            if (i < d.size() - 1) {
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
                set.add(new w0a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            pb0 pb0Var = (pb0) listIterator.next();
            long j2 = pb0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                za0 c = pb0Var.c.c();
                for (w0a w0aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(w0aVar.a, w0aVar.b);
                }
                listIterator.set(new pb0(j2, pb0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override
    public final void b(zx7 zx7Var) {
        y9c y9cVar = ((v9c) this.b).a;
        y9cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        y9cVar.b0();
    }

    @Override
    public final boolean c(int i, View view) {
        String str;
        kbc kbcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i < 0 || i >= g0Var.e.size()) {
                    return false;
                }
                txb txbVar = (txb) g0Var.e.get(i);
                if (txbVar.a < 100 || txbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = fi6.M0(2131747439, "OpenInEditor");
                String M02 = fi6.M0(2131745060, "ShareTheme");
                TLRPC.TL_theme tL_theme = txbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = fi6.M0(2131743701, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, fi6.M0(2131751445, "DeleteTheme")};
                bu5 bu5Var = new bu5(f0Var, txbVar, g0Var, (byte) 1);
                de deVar = alertDialog$Builder.a;
                deVar.Q = charSequenceArr;
                deVar.R = new int[]{2131232126, 2131232373, 2131232213, 2131232118};
                deVar.N = bu5Var;
                themeActivity.showDialog(deVar);
                deVar.m(deVar.L0.size() - 1, vxb.v0(null, vxb.k7, false), vxb.v0(null, vxb.j7, false));
                return true;
            default:
                kt1 kt1Var = (kt1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((hac) ((lac) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (kbcVar = kt1Var.a.g2) == null || !kbcVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        long e;
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ljb ljbVar = (ljb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = ljbVar.M;
                ro6 ro6Var = ljbVar.b;
                fjb fjbVar = ljbVar.y;
                HashMap hashMap = ljbVar.d;
                ArrayList arrayList3 = ljbVar.c;
                rjb rjbVar = ljbVar.a0;
                my0 my0Var = rjbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    bjb bjbVar = (bjb) arrayList2.get(i);
                    int i6 = bjbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (bjbVar.n && rjbVar.v1) {
                            new xib(context, rjbVar.a, rjbVar.A1, rjbVar.i1, new djb(ljbVar, (byte) 0), rjbVar.H0).show();
                            return;
                        }
                        byte b2 = bjbVar.i;
                        if (b2 == 1) {
                            if (rjbVar.D1 == 1 || rjbVar.C0().isEmpty()) {
                                rjbVar.C1 = 1;
                                rjbVar.h1.E(1);
                            }
                            rjbVar.D1 = 1;
                            ljbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (rjbVar.D1 == 3 || (rjbVar.n1.isEmpty() && rjbVar.o1.isEmpty())) {
                                rjbVar.C1 = 3;
                                rjbVar.h1.E(1);
                            }
                            rjbVar.D1 = 3;
                            ljbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (rjbVar.D1 == 2) {
                                rjbVar.C1 = 2;
                                rjbVar.h1.E(1);
                            }
                            rjbVar.D1 = 2;
                            ljbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (rjbVar.D1 == 4) {
                                rjbVar.C1 = 4;
                                rjbVar.h1.E(1);
                            }
                            rjbVar.D1 = 4;
                            ljbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                rjbVar.D1 = bjbVar.i;
                                fjbVar.d.a();
                            } else {
                                TLRPC.Chat chat = bjbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = rjb.T1;
                                    if (rjbVar.E0(chat) > 200) {
                                        try {
                                            ljbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rjbVar.H0, ljbVar.getContext());
                                        String M0 = fi6.M0(2131749115, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = fi6.M0(2131749114, null);
                                        o40.v(null, 2131747473, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                ro6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        ljbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = ij7.s1(rjbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = ij7.s1(rjbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            ljbVar.e(j, N0.participants);
                                        } else {
                                            de deVar2 = ljbVar.H;
                                            if (deVar2 != null) {
                                                deVar2.dismiss();
                                                ljbVar.H = null;
                                            }
                                            ljbVar.I = j;
                                            de deVar3 = new de(3, rjbVar.H0, ljbVar.getContext());
                                            ljbVar.H = deVar3;
                                            deVar3.r(50L);
                                            wl7 a0 = wl7.a0(rjbVar.a);
                                            a0.a.b(new y99(ljbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(ljbVar.J)) {
                                            fjbVar.setText("");
                                            ljbVar.J = null;
                                            ljbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = bjbVar.g;
                                    if (user != null) {
                                        if (ljbVar.a == 0) {
                                            rjbVar.D1 = 0;
                                        }
                                        long j2 = user.id;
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
                                            ro6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(ljbVar.J)) {
                                                fjbVar.setText("");
                                                ljbVar.J = null;
                                                ljbVar.h(false);
                                            }
                                            ro6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        ljbVar.j(true);
                                    }
                                }
                            }
                            ljbVar.g(true);
                            ljbVar.f(true);
                            fjbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof pub) {
                            pub pubVar = (pub) view;
                            pubVar.setChecked(!pubVar.d());
                            bjbVar.k = pubVar.d();
                            byte b3 = bjbVar.c;
                            if (b3 == 0) {
                                boolean d = pubVar.d();
                                rjbVar.s1 = d;
                                if (rjbVar.D1 == 4) {
                                    i7 = 1;
                                }
                                rxb rxbVar = rjbVar.H0;
                                if (d) {
                                    m41 m41Var = new m41(my0Var, rxbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744226;
                                    } else {
                                        i5 = 2131744227;
                                    }
                                    e41 G = m41Var.G(2131624057, 4, fi6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                m41 m41Var2 = new m41(my0Var, rxbVar);
                                if (i7 != 0) {
                                    i4 = 2131744240;
                                } else {
                                    i4 = 2131744241;
                                }
                                e41 G2 = m41Var2.G(2131624116, 4, fi6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = pubVar.d();
                                rjbVar.t1 = d2;
                                boolean z = rjbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                rxb rxbVar2 = rjbVar.H0;
                                if (d2) {
                                    m41 m41Var3 = new m41(my0Var, rxbVar2);
                                    if (z) {
                                        i3 = 2131744264;
                                    } else {
                                        i3 = 2131744228;
                                    }
                                    e41 G3 = m41Var3.G(2131624104, 4, fi6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    m41 m41Var4 = new m41(my0Var, rxbVar2);
                                    if (z) {
                                        i2 = 2131744265;
                                    } else {
                                        i2 = 2131744242;
                                    }
                                    e41 G4 = m41Var4.G(2131624021, 4, fi6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                ljbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                rjbVar.r1 = pubVar.d();
                                ljbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = bjbVar.q;
                        if (b4 == 0) {
                            wjb wjbVar = rjbVar.S1;
                            if (wjbVar != null) {
                                wjbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = rjbVar.i1;
                            if (inputPeer != null) {
                                e = ri3.m(inputPeer);
                            } else {
                                e = wkc.h(rjbVar.a).e();
                            }
                            int i9 = rjb.T1;
                            q06 I = q06.I(ljbVar, rjbVar.H0, view);
                            I.b(2131232056, fi6.M0(2131744345, null), new d0b(ljbVar, e, (byte) 5), false);
                            I.k();
                            q06.e(I, ij7.s1(rjbVar.a).O1().A(e, true), rjbVar.q1, false, null, new qo9(ljbVar, I, (byte) 17));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = ljbVar.getContext();
                            int i10 = rjb.T1;
                            de deVar4 = new de(3, rjbVar.H0, context2);
                            deVar4.r(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = rjbVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(rjbVar.a).sendRequest(getgroupcallstreamrtmpurl, new ew8(ljbVar, deVar4, getgroupcallstreamrtmpurl, (byte) 25));
                            return;
                        } else if (b4 == 6) {
                            rjbVar.w1 = false;
                            ljbVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 12:
                ((ThemeActivity) obj2).A0((Context) obj, view, i, f);
                return;
            default:
                omc omcVar = (omc) obj;
                zhc G5 = ((pjc) obj2).h3.G(i);
                if (G5 != null) {
                    omcVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((iy6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = oy3.c(((iy6) arrayList.get(i)).a);
                    if (oy3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        mra mraVar = ((nsa) this.b).e2;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((uz8) mraVar).b;
        RectF rectF = ProfileActivity.s7;
        profileActivity.X1((Canvas) obj, (qpa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    @Override
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object m() {
        byte b = this.a;
        Object obj = this.c;
        kb0 kb0Var = (kb0) this.b;
        switch (b) {
            case 23:
                Iterable iterable = (Iterable) obj;
                x0a x0aVar = (x0a) kb0Var.c;
                x0aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    x0aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(x0a.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((x0a) kb0Var.i).e(((Integer) entry.getValue()).intValue(), tk6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                nsa nsaVar = (nsa) obj2;
                e eVar = nsaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((kv7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(nsaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                s9c s9cVar = ((e9c) obj2).b;
                s9cVar.getNotificationCenter().n(s9cVar, 4);
                s9cVar.getNotificationCenter().k(4, new Object[0]);
                s9cVar.finishFragment();
                s9cVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        boolean z;
        boolean z2;
        dr5 dr5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ul3 ul3Var = (ul3) obj2;
                ul3Var.getClass();
                deVar.dismiss();
                ul3Var.M0.getDownloadController().j((ArrayList) obj);
                ul3Var.R(false);
                return;
            case 4:
                xaa xaaVar = (xaa) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    xaaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    bd8 bd8Var = new bd8(xaaVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.Z = (byte) 0;
                    twoStepVerificationActivity.b0 = bd8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 8:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = my6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(wkc.t0).sendRequest(tL_stickers_deleteStickerSet, new eh2((byte) 9));
                return;
            case 11:
                ((ThemeActivity) obj2).z0((zrb) obj);
                return;
            case 15:
                f0 f0Var = (f0) obj2;
                uxb uxbVar = (uxb) obj;
                f0Var.getClass();
                ij7 s1 = ij7.s1(uxbVar.F);
                if (uxbVar == vxb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.J4(uxbVar, null, z, true);
                HashMap hashMap = vxb.H;
                if (uxbVar.b == null) {
                    z2 = false;
                } else {
                    if (vxb.I == uxbVar) {
                        vxb.q(vxb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (uxbVar == vxb.J) {
                        vxb.J = (uxb) hashMap.get("Dark Blue");
                    }
                    uxbVar.s();
                    vxb.G.remove(uxbVar);
                    hashMap.remove(uxbVar.a);
                    qxb qxbVar = uxbVar.j0;
                    if (qxbVar != null) {
                        qxbVar.a();
                    }
                    vxb.F.remove(uxbVar);
                    new File(uxbVar.b).delete();
                    vxb.w1(true, false);
                }
                if (z2) {
                    dr5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) dr5Var).V(true, true);
                }
                ov7.e().k(271, new Object[0]);
                return;
            case 20:
                ((mhc) obj2).t0((byte[]) obj);
                return;
            case 25:
                ouc oucVar = (ouc) obj2;
                ((boolean[]) obj)[0] = true;
                oucVar.p0 = 17;
                Intent intent = new Intent(oucVar.b, VoIPService.class);
                intent.putExtra("user_id", oucVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", oucVar.a);
                try {
                    oucVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 26:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                return;
            case 27:
                deVar.dismiss();
                h3d h3dVar = new h3d();
                h3dVar.r = !((Boolean) obj).booleanValue();
                ((n3d) obj2).presentFragment(h3dVar);
                return;
            case 28:
                ((qxc) obj2).run();
                ((vy0) obj).dismiss();
                return;
            default:
                c cVar = (c) obj;
                u11 h = deVar.h(i, true, true);
                h.d();
                k3d k3dVar = new k3d((n3d) obj2, h, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.E0(new pb1((Object) cVar, (Object) new j85(cVar, k3dVar, (byte) 0), true, false, (byte) 3));
                return;
        }
    }

    @Override
    public final void run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        bm.f3(new rea((nga) this.b, message, message.id, (byte) 1));
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void h(float f) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }

    @Override
    public final boolean mo23g(float f, float f2, int i, View view) {
        pmc pmcVar = (pmc) this.c;
        zhc G = ((pjc) this.b).h3.G(i);
        if (G == null) {
            return false;
        }
        return pmcVar.i(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
