package defpackage;

import android.app.job.JobParameters;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class pj5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public pj5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        Object obj;
        Object obj2;
        Object obj3;
        jz5 jz5Var;
        yg1 yg1Var;
        byte b = this.a;
        Object obj4 = null;
        int i = 0;
        int i2 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj5;
                uj5 uj5Var = ((qj5) obj6).a.h;
                if (tLObject != null) {
                    uj5Var.j0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    uj5Var.j0(null);
                    return;
                }
            case 1:
                qj5 qj5Var = (qj5) obj6;
                String str = (String) obj5;
                rj5 rj5Var = qj5Var.a;
                rj5Var.e = str;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str;
                rj5Var.c = rj5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new lz3(qj5Var, str, (byte) 10), 66);
                return;
            case 2:
                tj5 tj5Var = (tj5) obj6;
                String str2 = (String) obj5;
                tj5Var.h = str2;
                uj5 uj5Var2 = tj5Var.r;
                if (uj5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                tj5Var.n = uj5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new uc5(tj5Var, str2, str2, (byte) 1), 66);
                return;
            case 3:
                vm5 vm5Var = (vm5) ((ln0) obj6).c;
                ArrayList arrayList = vm5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                vm5Var.n = false;
                za zaVar = vm5Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
            case 4:
                bn5 bn5Var = (bn5) obj6;
                a7f.p(bn5Var.k);
                bn5Var.i.remove((String) obj5);
                if (bn5Var.m != null) {
                    bn5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 5:
                ul4 ul4Var = ((co5) obj6).c;
                Uri uri = ((cn5) obj5).y;
                he3 he3Var = (he3) ((dn5) ul4Var.b).b.d.get(uri);
                if (he3Var != null) {
                    he3Var.e(uri, true);
                    return;
                }
                return;
            case 6:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((ns5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 7:
                bm.f3(new pj5(((pt5) obj6).h(), (Runnable) obj5, (byte) 8));
                return;
            case 8:
                Runnable runnable = (Runnable) obj5;
                uf4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                pt5 pt5Var = (pt5) obj6;
                pt5Var.B.add((gt5) obj5);
                bm.f3(new pf4(pt5Var, (Object) null, 0, (byte) 4));
                return;
            case 10:
                ct5 ct5Var = (ct5) obj6;
                dt5 dt5Var = ct5Var.a;
                pt5 pt5Var2 = ct5Var.e;
                kt5 kt5Var = new kt5(pt5Var2, dt5Var, (String) obj5);
                dt5Var.t = kt5Var;
                pt5Var2.n.add(kt5Var);
                pt5Var2.R(false);
                return;
            case 11:
                et5 et5Var = (et5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                pt5 pt5Var3 = et5Var.e;
                vs5 vs5Var = pt5Var3.e;
                dt5 dt5Var2 = et5Var.c;
                if (bitmapDrawable instanceof ab9) {
                    ab9 ab9Var = (ab9) bitmapDrawable;
                    Object obj7 = (Drawable) vs5Var.i(dt5Var2.d);
                    if (obj7 == null) {
                        vs5Var.o(dt5Var2.d, ab9Var);
                        obj3 = ab9Var;
                    } else {
                        ab9Var.y(false);
                        obj3 = obj7;
                    }
                    pt5Var3.D(dt5Var2.d);
                    obj = dt5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof fn) {
                    fn fnVar = (fn) bitmapDrawable;
                    if (fnVar.o0) {
                        String str3 = dt5Var2.d;
                        ThreadLocal threadLocal = pt5.I;
                        Object u = pt5Var3.u(str3);
                        if (u == null) {
                            vs5Var.o(dt5Var2.d, fnVar);
                            obj2 = fnVar;
                        } else {
                            fnVar.u();
                            obj2 = u;
                        }
                        pt5Var3.D(dt5Var2.d);
                        obj = dt5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (zs8.B(bitmapDrawable)) {
                    BitmapDrawable v = pt5Var3.v(dt5Var2.d);
                    if (v == null) {
                        if (dt5Var2.d.endsWith("_f")) {
                            pt5Var3.d.o(dt5Var2.d, bitmapDrawable);
                        } else {
                            if (!dt5Var2.d.endsWith("_isc") && !dt5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= bm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= bm.p * 80.0f) {
                                pt5Var3.b.o(dt5Var2.d, bitmapDrawable);
                            } else if (!dt5Var2.d.endsWith("_nocache")) {
                                pt5Var3.c.o(dt5Var2.d, bitmapDrawable);
                            }
                            i = 1;
                        }
                        i2 = i;
                    } else {
                        bm.z2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i2 != 0) {
                        pt5Var3.D(dt5Var2.d);
                        obj4 = dt5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                pt5Var3.s.c(new mj4(et5Var, obj4, obj, (byte) 24), dt5Var2.a ? 1L : 0L);
                return;
            case 12:
                ((ot5) obj6).d.v.remove((String) obj5);
                return;
            case 13:
                gu5 gu5Var = (gu5) obj6;
                Uri uri2 = (Uri) obj5;
                gu5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) gu5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = gu5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    gu5Var.r(false, pt5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 14:
                jz5 jz5Var2 = (jz5) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        jz5Var2.i1.put(Long.valueOf(jz5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        jz5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                dz5 dz5Var = (dz5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (yg1Var = (jz5Var = dz5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = jz5Var.h1;
                    ih1 ih1Var = yg1Var.a;
                    ArrayList arrayList2 = ih1Var.q0;
                    int size = arrayList2.size();
                    int i3 = ih1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = wkc.h(ih1Var.getAccountInstance().a).n;
                    if (new xa7(ih1.B0(ih1Var), tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
                        ih1Var.P0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            ih1Var.E0.N = true;
                            fh1 fh1Var = ih1Var.F;
                            fh1Var.p(fh1Var.h, size2);
                            ih1Var.Z0();
                        }
                        ih1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                n7 n7Var = (n7) obj5;
                ((uz5) obj6).r0(true);
                n7Var.requestFocus();
                bm.f3(new kz5(n7Var, (byte) 1));
                return;
            case 17:
                int i4 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 18:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((ub2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 19:
                bm.g3(new i41((u36) obj6, (g71) obj5, (byte) 4), 150L);
                return;
            case 20:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 21:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str4 = (String) obj5;
                if (str4.trim().toLowerCase().length() == 0) {
                    bm.f3(new pj5(languageSelectActivity2, new ArrayList(), (byte) 20));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    ci6 ci6Var = (ci6) languageSelectActivity2.h.get(i5);
                    if (ci6Var.a.toLowerCase().startsWith(str4) || ci6Var.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(ci6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                while (i < size4) {
                    ci6 ci6Var2 = (ci6) languageSelectActivity2.f.get(i);
                    if (ci6Var2.a.toLowerCase().startsWith(str4) || ci6Var2.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(ci6Var2);
                    }
                    i++;
                }
                bm.f3(new pj5(languageSelectActivity2, arrayList3, (byte) 20));
                return;
            case 22:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str5 = LaunchActivity.D1;
                ij7.s1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0 b2 = kr0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 23:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str6 = LaunchActivity.D1;
                if (tLObject3 instanceof TL_account.resolvedBusinessChatLinks) {
                    TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject3;
                    ij7.s1(launchActivity3.P).k4(resolvedbusinesschatlinks.users, false);
                    ij7.s1(launchActivity3.P).d4(resolvedbusinesschatlinks.chats, false);
                    wl7.a0(launchActivity3.P).p1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    gw1 gw1Var = new gw1(bundle3);
                    gw1Var.Ka = resolvedbusinesschatlinks;
                    launchActivity3.u0(gw1Var, false, true);
                    return;
                }
                launchActivity3.F0(dk.K(launchActivity3, fi6.M0(2131752691, null), fi6.M0(2131752687, null)));
                return;
            case 24:
                String str7 = LaunchActivity.D1;
                dk.r0((x8) obj6, fi6.M0(2131753880, null), fi6.M0(2131751064, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 25:
                String str8 = LaunchActivity.D1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 26:
                e41 e41Var = (e41) obj5;
                String str9 = LaunchActivity.D1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.H1) {
                    e41Var.j();
                    return;
                }
                return;
            case 27:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                xf3 xf3Var = (xf3) obj5;
                String str10 = LaunchActivity.D1;
                launchActivity4.p0.getView().setVisibility(4);
                if (bm.R1()) {
                    ActionBarLayout actionBarLayout = launchActivity4.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity4.q0.getView().getVisibility() == 0) {
                        launchActivity4.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity4.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity4.r0.getView().setVisibility(4);
                    }
                }
                if (xf3Var != null) {
                    xf3Var.run();
                    return;
                }
                return;
            case 28:
                String str11 = LaunchActivity.D1;
                ((LaunchActivity) obj6).t0((p0c) obj5);
                return;
            default:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                u11 u11Var = (u11) obj5;
                String str12 = LaunchActivity.D1;
                launchActivity5.P0 = null;
                launchActivity5.Q0 = null;
                launchActivity5.R0 = null;
                launchActivity5.S0 = null;
                launchActivity5.V0 = null;
                launchActivity5.T0 = null;
                if (u11Var != null) {
                    u11Var.b();
                    return;
                }
                return;
        }
    }
}
