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
public final class ti5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ti5(Object obj, Object obj2, byte b) {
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
        ny5 ny5Var;
        ug1 ug1Var;
        byte b = this.a;
        Object obj4 = null;
        int i = 0;
        int i2 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((zi5) obj6).h0((TLRPC.TL_error) obj5);
                return;
            case 1:
                TLObject tLObject = (TLObject) obj5;
                zi5 zi5Var = ((vi5) obj6).a.h;
                if (tLObject != null) {
                    zi5Var.j0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    zi5Var.j0(null);
                    return;
                }
            case 2:
                vi5 vi5Var = (vi5) obj6;
                String str = (String) obj5;
                wi5 wi5Var = vi5Var.a;
                wi5Var.e = str;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str;
                wi5Var.c = wi5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new xy3(vi5Var, str, (byte) 10), 66);
                return;
            case 3:
                yi5 yi5Var = (yi5) obj6;
                String str2 = (String) obj5;
                yi5Var.h = str2;
                zi5 zi5Var2 = yi5Var.r;
                if (zi5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                yi5Var.n = zi5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new zb5(yi5Var, str2, str2, (byte) 1), 66);
                return;
            case 4:
                am5 am5Var = (am5) ((ln0) obj6).c;
                ArrayList arrayList = am5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                am5Var.n = false;
                ya yaVar = am5Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    return;
                }
                return;
            case 5:
                gm5 gm5Var = (gm5) obj6;
                g5f.p(gm5Var.k);
                gm5Var.i.remove((String) obj5);
                if (gm5Var.m != null) {
                    gm5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 6:
                dd3 dd3Var = ((hn5) obj6).c;
                Uri uri = ((hm5) obj5).y;
                td3 td3Var = (td3) ((im5) dd3Var.b).b.d.get(uri);
                if (td3Var != null) {
                    td3Var.e(uri, true);
                    return;
                }
                return;
            case 7:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((sr5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 8:
                am.f3(new ti5(((us5) obj6).h(), (Runnable) obj5, (byte) 9));
                return;
            case 9:
                Runnable runnable = (Runnable) obj5;
                gf4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 10:
                us5 us5Var = (us5) obj6;
                us5Var.B.add((ls5) obj5);
                am.f3(new bf4(us5Var, (Object) null, 0, (byte) 4));
                return;
            case 11:
                hs5 hs5Var = (hs5) obj6;
                is5 is5Var = hs5Var.a;
                us5 us5Var2 = hs5Var.e;
                ps5 ps5Var = new ps5(us5Var2, is5Var, (String) obj5);
                is5Var.t = ps5Var;
                us5Var2.n.add(ps5Var);
                us5Var2.R(false);
                return;
            case 12:
                js5 js5Var = (js5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                us5 us5Var3 = js5Var.e;
                as5 as5Var = us5Var3.e;
                is5 is5Var2 = js5Var.c;
                if (bitmapDrawable instanceof z99) {
                    z99 z99Var = (z99) bitmapDrawable;
                    Object obj7 = (Drawable) as5Var.i(is5Var2.d);
                    if (obj7 == null) {
                        as5Var.o(is5Var2.d, z99Var);
                        obj3 = z99Var;
                    } else {
                        z99Var.y(false);
                        obj3 = obj7;
                    }
                    us5Var3.D(is5Var2.d);
                    obj = is5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof en) {
                    en enVar = (en) bitmapDrawable;
                    if (enVar.o0) {
                        String str3 = is5Var2.d;
                        ThreadLocal threadLocal = us5.I;
                        Object u = us5Var3.u(str3);
                        if (u == null) {
                            as5Var.o(is5Var2.d, enVar);
                            obj2 = enVar;
                        } else {
                            enVar.u();
                            obj2 = u;
                        }
                        us5Var3.D(is5Var2.d);
                        obj = is5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (zr8.A(bitmapDrawable)) {
                    BitmapDrawable v = us5Var3.v(is5Var2.d);
                    if (v == null) {
                        if (is5Var2.d.endsWith("_f")) {
                            us5Var3.d.o(is5Var2.d, bitmapDrawable);
                        } else {
                            if (!is5Var2.d.endsWith("_isc") && !is5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= am.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= am.p * 80.0f) {
                                us5Var3.b.o(is5Var2.d, bitmapDrawable);
                            } else if (!is5Var2.d.endsWith("_nocache")) {
                                us5Var3.c.o(is5Var2.d, bitmapDrawable);
                            }
                            i = 1;
                        }
                        i2 = i;
                    } else {
                        am.z2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i2 != 0) {
                        us5Var3.D(is5Var2.d);
                        obj4 = is5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                us5Var3.s.c(new qi4(js5Var, obj4, obj, (byte) 24), is5Var2.a ? 1L : 0L);
                return;
            case 13:
                ((ts5) obj6).d.v.remove((String) obj5);
                return;
            case 14:
                lt5 lt5Var = (lt5) obj6;
                Uri uri2 = (Uri) obj5;
                lt5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) lt5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = lt5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    lt5Var.r(false, us5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 15:
                ny5 ny5Var2 = (ny5) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        ny5Var2.i1.put(Long.valueOf(ny5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        ny5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                hy5 hy5Var = (hy5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (ug1Var = (ny5Var = hy5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = ny5Var.h1;
                    fh1 fh1Var = ug1Var.a;
                    ArrayList arrayList2 = fh1Var.q0;
                    int size = arrayList2.size();
                    int i3 = fh1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = djc.h(fh1Var.getAccountInstance().a).n;
                    if (new ca7(fh1.B0(fh1Var), tL_channelAdminLogEvent, fh1Var.p0, fh1Var.o0, fh1Var.f, fh1Var.U, true).U >= 0) {
                        fh1Var.P0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            fh1Var.E0.N = true;
                            ch1 ch1Var = fh1Var.F;
                            ch1Var.p(ch1Var.h, size2);
                            fh1Var.Z0();
                        }
                        fh1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                n7 n7Var = (n7) obj5;
                ((yy5) obj6).r0(true);
                n7Var.requestFocus();
                am.f3(new oy5(n7Var, (byte) 1));
                return;
            case 18:
                int i4 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 19:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((rb2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 20:
                am.g3(new i41((y26) obj6, (d71) obj5, (byte) 4), 150L);
                return;
            case 21:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 22:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str4 = (String) obj5;
                if (str4.trim().toLowerCase().length() == 0) {
                    am.f3(new ti5(languageSelectActivity2, new ArrayList(), (byte) 21));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    gh6 gh6Var = (gh6) languageSelectActivity2.h.get(i5);
                    if (gh6Var.a.toLowerCase().startsWith(str4) || gh6Var.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(gh6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                while (i < size4) {
                    gh6 gh6Var2 = (gh6) languageSelectActivity2.f.get(i);
                    if (gh6Var2.a.toLowerCase().startsWith(str4) || gh6Var2.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(gh6Var2);
                    }
                    i++;
                }
                am.f3(new ti5(languageSelectActivity2, arrayList3, (byte) 21));
                return;
            case 23:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str5 = LaunchActivity.D1;
                li7.s1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0 b2 = kr0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 24:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str6 = LaunchActivity.D1;
                if (tLObject3 instanceof TL_account.resolvedBusinessChatLinks) {
                    TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject3;
                    li7.s1(launchActivity3.P).k4(resolvedbusinesschatlinks.users, false);
                    li7.s1(launchActivity3.P).d4(resolvedbusinesschatlinks.chats, false);
                    zk7.a0(launchActivity3.P).o1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    hw1 hw1Var = new hw1(bundle3);
                    hw1Var.La = resolvedbusinesschatlinks;
                    launchActivity3.u0(hw1Var, false, true);
                    return;
                }
                launchActivity3.F0(ck.K(launchActivity3, jh6.M0(2131752691, null), jh6.M0(2131752687, null)));
                return;
            case 25:
                String str7 = LaunchActivity.D1;
                ck.r0((w8) obj6, jh6.M0(2131753880, null), jh6.M0(2131751064, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 26:
                String str8 = LaunchActivity.D1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 27:
                e41 e41Var = (e41) obj5;
                String str9 = LaunchActivity.D1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.H1) {
                    e41Var.j();
                    return;
                }
                return;
            case 28:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                kf3 kf3Var = (kf3) obj5;
                String str10 = LaunchActivity.D1;
                launchActivity4.p0.getView().setVisibility(4);
                if (am.R1()) {
                    ActionBarLayout actionBarLayout = launchActivity4.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity4.q0.getView().getVisibility() == 0) {
                        launchActivity4.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity4.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity4.r0.getView().setVisibility(4);
                    }
                }
                if (kf3Var != null) {
                    kf3Var.run();
                    return;
                }
                return;
            default:
                String str11 = LaunchActivity.D1;
                ((LaunchActivity) obj6).t0((zyb) obj5);
                return;
        }
    }
}
