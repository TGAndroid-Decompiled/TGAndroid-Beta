package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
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
import org.telegram.utils.twidget.w;
public final class v7a implements ay6, vd, QuickAckDelegate, elc, dl7, we9, uv2, xe9, wp8, j39, ye9, fpb, OnSuccessListener, u9d {
    public final byte a;
    public final Object b;
    public final Object c;

    public v7a(Runnable runnable, TLRPC.StickerSet stickerSet) {
        this.a = (byte) 6;
        this.c = runnable;
        this.b = stickerSet;
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        z1c z1cVar = (z1c) this.b;
        kw1 kw1Var = (kw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = z1cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        z1cVar.H.k.media = messageMedia;
        kw1Var.getSendMessagesHelper().s(z1cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        anb anbVar = (anb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        y63 y63Var = (y63) obj;
        zmb zmbVar = new zmb(y63Var.b, egf.k3(y63Var.a, y63Var.c));
        anbVar.c.add(zmbVar);
        long j = y63Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = anbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        anbVar.g(zmbVar);
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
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
            case 7:
                fib fibVar = (fib) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = fibVar.M;
                wn6 wn6Var = fibVar.b;
                zhb zhbVar = fibVar.y;
                HashMap hashMap = fibVar.d;
                ArrayList arrayList3 = fibVar.c;
                kib kibVar = fibVar.a0;
                my0 my0Var = kibVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    uhb uhbVar = (uhb) arrayList2.get(i);
                    int i6 = uhbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (uhbVar.n && kibVar.v1) {
                            new qhb(context, kibVar.a, kibVar.A1, kibVar.i1, new xhb(fibVar, (byte) 0), kibVar.H0).show();
                            return;
                        }
                        byte b2 = uhbVar.i;
                        if (b2 == 1) {
                            if (kibVar.D1 == 1 || kibVar.C0().isEmpty()) {
                                kibVar.C1 = 1;
                                kibVar.h1.E(1);
                            }
                            kibVar.D1 = 1;
                            fibVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (kibVar.D1 == 3 || (kibVar.n1.isEmpty() && kibVar.o1.isEmpty())) {
                                kibVar.C1 = 3;
                                kibVar.h1.E(1);
                            }
                            kibVar.D1 = 3;
                            fibVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (kibVar.D1 == 2) {
                                kibVar.C1 = 2;
                                kibVar.h1.E(1);
                            }
                            kibVar.D1 = 2;
                            fibVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (kibVar.D1 == 4) {
                                kibVar.C1 = 4;
                                kibVar.h1.E(1);
                            }
                            kibVar.D1 = 4;
                            fibVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                kibVar.D1 = uhbVar.i;
                                zhbVar.d.a();
                            } else {
                                TLRPC.Chat chat = uhbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = kib.T1;
                                    if (kibVar.E0(chat) > 200) {
                                        try {
                                            fibVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kibVar.H0, fibVar.getContext());
                                        String M0 = kh6.M0(2131749132, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = kh6.M0(2131749131, null);
                                        k10.u(null, 2131747497, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                wn6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        fibVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = xi7.s1(kibVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = xi7.s1(kibVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            fibVar.e(j, N0.participants);
                                        } else {
                                            de deVar2 = fibVar.H;
                                            if (deVar2 != null) {
                                                deVar2.dismiss();
                                                fibVar.H = null;
                                            }
                                            fibVar.I = j;
                                            de deVar3 = new de(3, kibVar.H0, fibVar.getContext());
                                            fibVar.H = deVar3;
                                            deVar3.r(50L);
                                            ml7 a0 = ml7.a0(kibVar.a);
                                            a0.a.b(new g99(fibVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(fibVar.J)) {
                                            zhbVar.setText("");
                                            fibVar.J = null;
                                            fibVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = uhbVar.g;
                                    if (user != null) {
                                        if (fibVar.a == 0) {
                                            kibVar.D1 = 0;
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
                                            wn6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(fibVar.J)) {
                                                zhbVar.setText("");
                                                fibVar.J = null;
                                                fibVar.h(false);
                                            }
                                            wn6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        fibVar.j(true);
                                    }
                                }
                            }
                            fibVar.g(true);
                            fibVar.f(true);
                            zhbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof gtb) {
                            gtb gtbVar = (gtb) view;
                            gtbVar.setChecked(!gtbVar.d());
                            uhbVar.k = gtbVar.d();
                            byte b3 = uhbVar.c;
                            if (b3 == 0) {
                                boolean d = gtbVar.d();
                                kibVar.s1 = d;
                                if (kibVar.D1 == 4) {
                                    i7 = 1;
                                }
                                iwb iwbVar = kibVar.H0;
                                if (d) {
                                    m41 m41Var = new m41(my0Var, iwbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744256;
                                    } else {
                                        i5 = 2131744257;
                                    }
                                    e41 G = m41Var.G(2131624057, 4, kh6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                m41 m41Var2 = new m41(my0Var, iwbVar);
                                if (i7 != 0) {
                                    i4 = 2131744270;
                                } else {
                                    i4 = 2131744271;
                                }
                                e41 G2 = m41Var2.G(2131624116, 4, kh6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = gtbVar.d();
                                kibVar.t1 = d2;
                                boolean z = kibVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                iwb iwbVar2 = kibVar.H0;
                                if (d2) {
                                    m41 m41Var3 = new m41(my0Var, iwbVar2);
                                    if (z) {
                                        i3 = 2131744294;
                                    } else {
                                        i3 = 2131744258;
                                    }
                                    e41 G3 = m41Var3.G(2131624104, 4, kh6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    m41 m41Var4 = new m41(my0Var, iwbVar2);
                                    if (z) {
                                        i2 = 2131744295;
                                    } else {
                                        i2 = 2131744272;
                                    }
                                    e41 G4 = m41Var4.G(2131624021, 4, kh6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                fibVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                kibVar.r1 = gtbVar.d();
                                fibVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = uhbVar.q;
                        if (b4 == 0) {
                            pib pibVar = kibVar.S1;
                            if (pibVar != null) {
                                pibVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = kibVar.i1;
                            if (inputPeer != null) {
                                e = gi3.m(inputPeer);
                            } else {
                                e = njc.h(kibVar.a).e();
                            }
                            int i9 = kib.T1;
                            wz5 I = wz5.I(fibVar, kibVar.H0, view);
                            I.b(2131232056, kh6.M0(2131744375, null), new zya(fibVar, e, (byte) 5), false);
                            I.k();
                            wz5.e(I, xi7.s1(kibVar.a).O1().A(e, true), kibVar.q1, false, null, new jp9(fibVar, I, (byte) 15));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = fibVar.getContext();
                            int i10 = kib.T1;
                            de deVar4 = new de(3, kibVar.H0, context2);
                            deVar4.r(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = kibVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(kibVar.a).sendRequest(getgroupcallstreamrtmpurl, new ov8(fibVar, deVar4, getgroupcallstreamrtmpurl, (byte) 25));
                            return;
                        } else if (b4 == 6) {
                            kibVar.w1 = false;
                            fibVar.h(true);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 10:
                ((ThemeActivity) obj2).z0((Context) obj, view, i, f);
                return;
            default:
                elc elcVar = (elc) obj;
                sgc G5 = ((gic) obj2).h3.G(i);
                if (G5 != null) {
                    elcVar.i(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        String str;
        x9c x9cVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 11:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i < 0 || i >= g0Var.e.size()) {
                    return false;
                }
                lwb lwbVar = (lwb) g0Var.e.get(i);
                if (lwbVar.a < 100 || lwbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = kh6.M0(2131747463, "OpenInEditor");
                String M02 = kh6.M0(2131745090, "ShareTheme");
                TLRPC.TL_theme tL_theme = lwbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = kh6.M0(2131743731, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, kh6.M0(2131751444, "DeleteTheme")};
                ht5 ht5Var = new ht5(f0Var, lwbVar, g0Var, (byte) 1);
                de deVar = alertDialog$Builder.a;
                deVar.Q = charSequenceArr;
                deVar.R = new int[]{2131232126, 2131232373, 2131232213, 2131232118};
                deVar.N = ht5Var;
                themeActivity.showDialog(deVar);
                deVar.m(deVar.L0.size() - 1, nwb.x0(null, nwb.q7, false), nwb.x0(null, nwb.p7, false));
                return true;
            default:
                nt1 nt1Var = (nt1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((v8c) ((z8c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (x9cVar = nt1Var.a.g2) == null || !x9cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void f(px7 px7Var) {
        l8c l8cVar = ((i8c) this.b).a;
        l8cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        l8cVar.a0();
    }

    @Override
    public final void g(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                kra kraVar = (kra) obj2;
                e eVar = kraVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((zu7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(182, Long.valueOf(kraVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                f8c f8cVar = ((r7c) obj2).b;
                f8cVar.getNotificationCenter().n(f8cVar, 4);
                f8cVar.getNotificationCenter().k(4, new Object[0]);
                f8cVar.finishFragment();
                f8cVar.getNotificationCenter().k(182, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final void h(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((zx6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = dy3.c(((zx6) arrayList.get(i)).a);
                    if (dy3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jqa jqaVar = ((kra) this.b).e2;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((so4) jqaVar).b;
        RectF rectF = ProfileActivity.s7;
        profileActivity.W1((Canvas) obj, (ooa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    @Override
    public final Object l() {
        byte b = this.a;
        Object obj = this.c;
        jb0 jb0Var = (jb0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                a0a a0aVar = (a0a) jb0Var.c;
                a0aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    a0aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(a0a.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((a0a) jb0Var.i).e(((Integer) entry.getValue()).intValue(), yj6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        boolean z;
        boolean z2;
        jq5 jq5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                aaa aaaVar = (aaa) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    aaaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ic8 ic8Var = new ic8(aaaVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = ic8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = dy6.b0((TLRPC.StickerSet) obj2);
                ConnectionsManager.getInstance(njc.t0).sendRequest(tL_stickers_deleteStickerSet, new wg2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).y0((rqb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                mwb mwbVar = (mwb) obj;
                f0Var.getClass();
                xi7 s1 = xi7.s1(mwbVar.F);
                if (mwbVar == nwb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.J4(mwbVar, null, z, true);
                HashMap hashMap = nwb.H;
                if (mwbVar.b == null) {
                    z2 = false;
                } else {
                    if (nwb.I == mwbVar) {
                        nwb.t(nwb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (mwbVar == nwb.J) {
                        nwb.J = (mwb) hashMap.get("Dark Blue");
                    }
                    mwbVar.s();
                    nwb.G.remove(mwbVar);
                    hashMap.remove(mwbVar.a);
                    hwb hwbVar = mwbVar.j0;
                    if (hwbVar != null) {
                        hwbVar.a();
                    }
                    nwb.F.remove(mwbVar);
                    new File(mwbVar.b).delete();
                    nwb.y1(true, false);
                }
                if (z2) {
                    jq5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) jq5Var).W(true, true);
                }
                dv7.e().k(271, new Object[0]);
                return;
            case 17:
                ((fgc) obj2).y0((byte[]) obj);
                return;
            case 22:
                etc etcVar = (etc) obj2;
                ((boolean[]) obj)[0] = true;
                etcVar.p0 = 17;
                Intent intent = new Intent(etcVar.b, VoIPService.class);
                intent.putExtra("user_id", etcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", etcVar.a);
                try {
                    etcVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    mf4.g(th, true);
                    return;
                }
            case 23:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                return;
            case 24:
                deVar.dismiss();
                w1d w1dVar = new w1d();
                w1dVar.r = !((Boolean) obj).booleanValue();
                ((c2d) obj2).presentFragment(w1dVar);
                return;
            case 25:
                ((gwc) obj2).run();
                ((vy0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                u11 h = deVar.h(i, true, true);
                h.d();
                z1d z1dVar = new z1d((c2d) obj2, h, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new mb1((Object) cVar, (Object) new u75(cVar, z1dVar, (byte) 0), true, false, (byte) 3));
                return;
            default:
                v11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        mf4.b("wear-auth: /token delivered to " + ((String) ((ao2) this.b).e));
        ((l61) this.c).setLoading(false);
        s5d.d = null;
        vy0 vy0Var = s5d.c;
        if (vy0Var != null) {
            vy0Var.dismiss();
            s5d.c = null;
        }
    }

    @Override
    public final boolean p0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object run() {
        w wVar = (w) this.b;
        byte[] bArr = (byte[]) this.c;
        synchronized (wVar) {
            if (bArr != null) {
                if (wVar.d.size() + bArr.length <= 16777216) {
                    wVar.d.write(bArr, 0, bArr.length);
                }
            }
            wVar.d.reset();
            throw new IllegalStateException("Widget engine: argument too large");
        }
        return null;
    }

    public v7a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void mo25run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        bm.f3(new uda((qfa) this.b, message, message.id, (byte) 1));
    }

    private final void b(View view, float f, float f2) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void n(View view, float f, float f2) {
    }

    @Override
    public final boolean mo0c(float f, float f2, int i, View view) {
        flc flcVar = (flc) this.c;
        sgc G = ((gic) this.b).h3.G(i);
        if (G == null) {
            return false;
        }
        return flcVar.j(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
