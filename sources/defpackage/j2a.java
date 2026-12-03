package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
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
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.telegram.utils.twidget.w;
public final class j2a implements md, dw6, QuickAckDelegate, fj7, ac9, kv2, bc9, an8, h09, cc9, nmb, OnSuccessListener, d7d {
    public final byte a;
    public final Object b;
    public final Object c;

    public j2a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        izb izbVar = (izb) this.b;
        bw1 bw1Var = (bw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = izbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        izbVar.H.k.media = messageMedia;
        bw1Var.getSendMessagesHelper().s(izbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final void accept(Object obj) {
        long max;
        ikb ikbVar = (ikb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        o63 o63Var = (o63) obj;
        hkb hkbVar = new hkb(o63Var.b, qdf.l3(o63Var.a, o63Var.c));
        ikbVar.c.add(hkbVar);
        long j = o63Var.d;
        if (j != -9223372036854775807L) {
            if (atomicLong.get() == -9223372036854775807L) {
                max = j;
            } else {
                max = Math.max(atomicLong.get(), j);
            }
            atomicLong.set(max);
        }
        long j2 = ikbVar.l;
        if (j2 != -9223372036854775807L && j < j2) {
            return;
        }
        ikbVar.g(hkbVar);
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((cw6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = sx3.c(((cw6) arrayList.get(i)).a);
                    if (sx3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final boolean c(int i, View view) {
        String str;
        i7c i7cVar;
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
                utb utbVar = (utb) g0Var.e.get(i);
                if (utbVar.a < 100 || utbVar.z) {
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                String M0 = of6.M0(2131747511, "OpenInEditor");
                String M02 = of6.M0(2131745141, "ShareTheme");
                TLRPC.TL_theme tL_theme = utbVar.r;
                if (tL_theme != null && tL_theme.creator) {
                    str = of6.M0(2131743784, "ThemeSetUrl");
                } else {
                    str = null;
                }
                CharSequence[] charSequenceArr = {M0, M02, str, of6.M0(2131751443, "DeleteTheme")};
                nr5 nr5Var = new nr5(f0Var, utbVar, g0Var, (byte) 1);
                pd pdVar = alertDialog$Builder.a;
                pdVar.Q = charSequenceArr;
                pdVar.R = new int[]{2131232124, 2131232371, 2131232211, 2131232116};
                pdVar.N = nr5Var;
                themeActivity.showDialog(pdVar);
                pdVar.l(pdVar.O0.size() - 1, wtb.w0(null, wtb.q7, false), wtb.w0(null, wtb.p7, false));
                return true;
            default:
                ct1 ct1Var = (ct1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((g6c) ((k6c) obj2).s.c.get(i)).a;
                if (tL_forumTopic == null || (i7cVar = ct1Var.a.g2) == null || !i7cVar.l(tL_forumTopic, view, true)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void e(su7 su7Var) {
        w5c w5cVar = ((t5c) this.b).a;
        w5cVar.e.add(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
        w5cVar.a0();
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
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
                mfb mfbVar = (mfb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = mfbVar.M;
                zl6 zl6Var = mfbVar.b;
                ffb ffbVar = mfbVar.y;
                HashMap hashMap = mfbVar.d;
                ArrayList arrayList3 = mfbVar.c;
                rfb rfbVar = mfbVar.a0;
                by0 by0Var = rfbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    bfb bfbVar = (bfb) arrayList2.get(i);
                    int i6 = bfbVar.a;
                    int i7 = 0;
                    if (i6 == 3) {
                        if (bfbVar.n && rfbVar.v1) {
                            new xeb(context, rfbVar.a, rfbVar.A1, rfbVar.i1, new dfb(mfbVar, (byte) 0), rfbVar.H0).show();
                            return;
                        }
                        byte b2 = bfbVar.i;
                        if (b2 == 1) {
                            if (rfbVar.D1 == 1 || rfbVar.C0().isEmpty()) {
                                rfbVar.C1 = 1;
                                rfbVar.h1.D(1);
                            }
                            rfbVar.D1 = 1;
                            mfbVar.g(true);
                            return;
                        } else if (b2 == 3) {
                            if (rfbVar.D1 == 3 || (rfbVar.n1.isEmpty() && rfbVar.o1.isEmpty())) {
                                rfbVar.C1 = 3;
                                rfbVar.h1.D(1);
                            }
                            rfbVar.D1 = 3;
                            mfbVar.g(true);
                            return;
                        } else if (b2 == 2) {
                            if (rfbVar.D1 == 2) {
                                rfbVar.C1 = 2;
                                rfbVar.h1.D(1);
                            }
                            rfbVar.D1 = 2;
                            mfbVar.g(true);
                            return;
                        } else if (b2 == 4) {
                            if (rfbVar.D1 == 4) {
                                rfbVar.C1 = 4;
                                rfbVar.h1.D(1);
                            }
                            rfbVar.D1 = 4;
                            mfbVar.g(true);
                            return;
                        } else {
                            if (b2 > 0) {
                                arrayList3.clear();
                                hashMap.clear();
                                rfbVar.D1 = bfbVar.i;
                                ffbVar.d.a();
                            } else {
                                TLRPC.Chat chat = bfbVar.h;
                                if (chat != null) {
                                    long j = chat.id;
                                    int i8 = rfb.T1;
                                    if (rfbVar.E0(chat) > 200) {
                                        try {
                                            mfbVar.performHapticFeedback(3, 1);
                                        } catch (Throwable unused) {
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rfbVar.H0, mfbVar.getContext());
                                        String M0 = of6.M0(2131749140, null);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.S = M0;
                                        pdVar.U = of6.M0(2131749139, null);
                                        z00.u(null, 2131747545, alertDialog$Builder, null);
                                    } else if (hashMap.containsKey(Long.valueOf(j))) {
                                        ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                        if (arrayList4 != null) {
                                            int size = arrayList4.size();
                                            while (i7 < size) {
                                                Object obj3 = arrayList4.get(i7);
                                                i7++;
                                                zl6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                            }
                                        }
                                        hashMap.remove(Long.valueOf(j));
                                        mfbVar.j(true);
                                    } else {
                                        TLRPC.Chat M02 = yg7.s1(rfbVar.a).M0(Long.valueOf(j));
                                        TLRPC.ChatFull N0 = yg7.s1(rfbVar.a).N0(j);
                                        if (N0 != null && (chatParticipants = N0.participants) != null && (arrayList = chatParticipants.participants) != null && !arrayList.isEmpty() && N0.participants.participants.size() >= N0.participants_count - 1) {
                                            mfbVar.e(j, N0.participants);
                                        } else {
                                            pd pdVar2 = mfbVar.H;
                                            if (pdVar2 != null) {
                                                pdVar2.dismiss();
                                                mfbVar.H = null;
                                            }
                                            mfbVar.I = j;
                                            pd pdVar3 = new pd(3, rfbVar.H0, mfbVar.getContext());
                                            mfbVar.H = pdVar3;
                                            pdVar3.q(50L);
                                            oj7 a0 = oj7.a0(rfbVar.a);
                                            a0.a.c(new i69(mfbVar, M02, a0, j));
                                        }
                                        if (!TextUtils.isEmpty(mfbVar.J)) {
                                            ffbVar.setText("");
                                            mfbVar.J = null;
                                            mfbVar.h(false);
                                        }
                                    }
                                } else {
                                    TLRPC.User user = bfbVar.g;
                                    if (user != null) {
                                        if (mfbVar.a == 0) {
                                            rfbVar.D1 = 0;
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
                                            zl6Var.k(j2, Boolean.FALSE);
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
                                            if (!TextUtils.isEmpty(mfbVar.J)) {
                                                ffbVar.setText("");
                                                mfbVar.J = null;
                                                mfbVar.h(false);
                                            }
                                            zl6Var.k(j2, Boolean.TRUE);
                                        }
                                        arrayList3.clear();
                                        arrayList3.addAll(hashSet);
                                        mfbVar.j(true);
                                    }
                                }
                            }
                            mfbVar.g(true);
                            mfbVar.f(true);
                            ffbVar.M = true;
                            return;
                        }
                    } else if (i6 == 7) {
                        if (view instanceof pqb) {
                            pqb pqbVar = (pqb) view;
                            pqbVar.setChecked(!pqbVar.d());
                            bfbVar.k = pqbVar.d();
                            byte b3 = bfbVar.c;
                            if (b3 == 0) {
                                boolean d = pqbVar.d();
                                rfbVar.s1 = d;
                                if (rfbVar.D1 == 4) {
                                    i7 = 1;
                                }
                                rtb rtbVar = rfbVar.H0;
                                if (d) {
                                    b41 b41Var = new b41(by0Var, rtbVar);
                                    if (i7 != 0) {
                                        i5 = 2131744309;
                                    } else {
                                        i5 = 2131744310;
                                    }
                                    t31 G = b41Var.G(2131624056, 4, of6.M0(i5, null));
                                    G.j = 5000;
                                    G.k(true);
                                    return;
                                }
                                b41 b41Var2 = new b41(by0Var, rtbVar);
                                if (i7 != 0) {
                                    i4 = 2131744323;
                                } else {
                                    i4 = 2131744324;
                                }
                                t31 G2 = b41Var2.G(2131624115, 4, of6.M0(i4, null));
                                G2.j = 5000;
                                G2.k(true);
                                return;
                            } else if (b3 == 1) {
                                boolean d2 = pqbVar.d();
                                rfbVar.t1 = d2;
                                boolean z = rfbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                rtb rtbVar2 = rfbVar.H0;
                                if (d2) {
                                    b41 b41Var3 = new b41(by0Var, rtbVar2);
                                    if (z) {
                                        i3 = 2131744347;
                                    } else {
                                        i3 = 2131744311;
                                    }
                                    t31 G3 = b41Var3.G(2131624103, 4, of6.M0(i3, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                } else {
                                    b41 b41Var4 = new b41(by0Var, rtbVar2);
                                    if (z) {
                                        i2 = 2131744348;
                                    } else {
                                        i2 = 2131744325;
                                    }
                                    t31 G4 = b41Var4.G(2131624021, 4, of6.M0(i2, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                }
                                mfbVar.h(true);
                                return;
                            } else if (b3 == 2) {
                                rfbVar.r1 = pqbVar.d();
                                mfbVar.h(true);
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 9) {
                        byte b4 = bfbVar.q;
                        if (b4 == 0) {
                            wfb wfbVar = rfbVar.S1;
                            if (wfbVar != null) {
                                wfbVar.run();
                                return;
                            }
                            return;
                        } else if (b4 == 1) {
                            TLRPC.InputPeer inputPeer = rfbVar.i1;
                            if (inputPeer != null) {
                                e = uh3.m(inputPeer);
                            } else {
                                e = xgc.h(rfbVar.a).e();
                            }
                            int i9 = rfb.T1;
                            by5 I = by5.I(mfbVar, rfbVar.H0, view);
                            I.b(2131232054, of6.M0(2131744428, null), new gwa(mfbVar, e, (byte) 5), false);
                            I.k();
                            by5.e(I, yg7.s1(rfbVar.a).O1().A(e, true), rfbVar.q1, false, null, new ow9(mfbVar, I, (byte) 14));
                            I.c0();
                            return;
                        } else if (b4 == 5) {
                            Context context2 = mfbVar.getContext();
                            int i10 = rfb.T1;
                            pd pdVar4 = new pd(3, rfbVar.H0, context2);
                            pdVar4.q(500L);
                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                            getgroupcallstreamrtmpurl.live_story = true;
                            TLRPC.InputPeer inputPeer2 = rfbVar.i1;
                            if (inputPeer2 == null) {
                                inputPeer2 = new TLRPC.TL_inputPeerSelf();
                            }
                            getgroupcallstreamrtmpurl.peer = inputPeer2;
                            ConnectionsManager.getInstance(rfbVar.a).sendRequest(getgroupcallstreamrtmpurl, new ss8(mfbVar, pdVar4, getgroupcallstreamrtmpurl, (byte) 23));
                            return;
                        } else if (b4 == 6) {
                            rfbVar.w1 = false;
                            mfbVar.h(true);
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
                nic nicVar = (nic) obj;
                bec G5 = ((pfc) obj2).g3.G(i);
                if (G5 != null) {
                    nicVar.f(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    return;
                }
                return;
        }
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                toa toaVar = (toa) obj2;
                e eVar = toaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((zr7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(180, Long.valueOf(toaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().a5(false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                q5c q5cVar = ((b5c) obj2).b;
                q5cVar.getNotificationCenter().n(q5cVar, 4);
                q5cVar.getNotificationCenter().k(4, new Object[0]);
                q5cVar.finishFragment();
                q5cVar.getNotificationCenter().k(180, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                return;
        }
    }

    @Override
    public final Object m() {
        byte b = this.a;
        Object obj = this.c;
        ya0 ya0Var = (ya0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                mx9 mx9Var = (mx9) ya0Var.c;
                mx9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    mx9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(mx9.g(iterable))).execute();
                }
                return null;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((mx9) ya0Var.i).e(((Integer) entry.getValue()).intValue(), ci6.INVALID_PAYLOD, (String) entry.getKey());
                }
                return null;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        boolean z;
        boolean z2;
        qo5 qo5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = (yk3) obj2;
                yk3Var.getClass();
                pdVar.dismiss();
                yk3Var.M0.getDownloadController().j((ArrayList) obj);
                yk3Var.Q(false);
                return;
            case 3:
                m7a m7aVar = (m7a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    m7aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    n98 n98Var = new n98(m7aVar, user, twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = n98Var;
                    S.presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = gw6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_stickers_deleteStickerSet, new ng2((byte) 9));
                return;
            case 9:
                ((ThemeActivity) obj2).y0((heb) obj);
                return;
            case 12:
                f0 f0Var = (f0) obj2;
                vtb vtbVar = (vtb) obj;
                f0Var.getClass();
                yg7 s1 = yg7.s1(vtbVar.F);
                if (vtbVar == wtb.J) {
                    z = true;
                } else {
                    z = false;
                }
                s1.H4(vtbVar, null, z, true);
                HashMap hashMap = wtb.H;
                if (vtbVar.b == null) {
                    z2 = false;
                } else {
                    if (wtb.I == vtbVar) {
                        wtb.t(wtb.L, true, false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (vtbVar == wtb.J) {
                        wtb.J = (vtb) hashMap.get("Dark Blue");
                    }
                    vtbVar.s();
                    wtb.G.remove(vtbVar);
                    hashMap.remove(vtbVar.a);
                    qtb qtbVar = vtbVar.j0;
                    if (qtbVar != null) {
                        qtbVar.a();
                    }
                    wtb.F.remove(vtbVar);
                    new File(vtbVar.b).delete();
                    wtb.w1(true, false);
                }
                if (z2) {
                    qo5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) qo5Var).W(true, true);
                }
                ds7.e().k(269, new Object[0]);
                return;
            case 17:
                ((odc) obj2).y0((byte[]) obj);
                return;
            case 22:
                pqc pqcVar = (pqc) obj2;
                ((boolean[]) obj)[0] = true;
                pqcVar.p0 = 17;
                Intent intent = new Intent(pqcVar.b, VoIPService.class);
                intent.putExtra("user_id", pqcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", pqcVar.a);
                try {
                    pqcVar.b.startService(intent);
                    return;
                } catch (Throwable th) {
                    ue4.g(th, true);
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
                pdVar.dismiss();
                gzc gzcVar = new gzc();
                gzcVar.r = !((Boolean) obj).booleanValue();
                ((mzc) obj2).presentFragment(gzcVar);
                return;
            case 25:
                ((imc) obj2).run();
                ((ky0) obj).dismiss();
                return;
            case 26:
                c cVar = (c) obj;
                j11 g = pdVar.g(i, true, true);
                g.d();
                jzc jzcVar = new jzc((mzc) obj2, g, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new bb1((Object) cVar, (Object) new ty1(cVar, jzcVar, (byte) 29), true, false, (byte) 3));
                return;
            default:
                k11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        ue4.b("wear-auth: /token delivered to " + ((String) ((rn2) this.b).e));
        ((a61) this.c).setLoading(false);
        a3d.d = null;
        ky0 ky0Var = a3d.c;
        if (ky0Var != null) {
            ky0Var.dismiss();
            a3d.c = null;
        }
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

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void mo18run() {
        TLRPC.Message message = (TLRPC.Message) this.c;
        ol.d3(new gba((cda) this.b, message, message.id, (byte) 1));
    }

    private final void d(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        oic oicVar = (oic) this.c;
        bec G = ((pfc) this.b).g3.G(i);
        if (G == null) {
            return false;
        }
        return oicVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
