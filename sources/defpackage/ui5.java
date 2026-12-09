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
public final class ui5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ui5(Object obj, Object obj2, byte b) {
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
        py5 py5Var;
        wg1 wg1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((aj5) obj6).g0((TLRPC.TL_error) obj5);
                return;
            case 1:
                TLObject tLObject = (TLObject) obj5;
                aj5 aj5Var = ((wi5) obj6).a.h;
                if (tLObject != null) {
                    aj5Var.i0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    aj5Var.i0(null);
                    return;
                }
            case 2:
                wi5 wi5Var = (wi5) obj6;
                String str = (String) obj5;
                xi5 xi5Var = wi5Var.a;
                xi5Var.e = str;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str;
                xi5Var.c = xi5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new zy3(wi5Var, str, (byte) 10), 66);
                return;
            case 3:
                zi5 zi5Var = (zi5) obj6;
                String str2 = (String) obj5;
                zi5Var.h = str2;
                aj5 aj5Var2 = zi5Var.r;
                if (aj5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str2;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                zi5Var.n = aj5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new zb5(zi5Var, str2, str2, (byte) 1), 66);
                return;
            case 4:
                bm5 bm5Var = (bm5) ((kn0) obj6).c;
                ArrayList arrayList = bm5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                bm5Var.n = false;
                za zaVar = bm5Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
            case 5:
                hm5 hm5Var = (hm5) obj6;
                p5f.p(hm5Var.k);
                hm5Var.i.remove((String) obj5);
                if (hm5Var.m != null) {
                    hm5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 6:
                wr3 wr3Var = ((in5) obj6).c;
                Uri uri = ((im5) obj5).y;
                vd3 vd3Var = (vd3) ((jm5) wr3Var.b).b.d.get(uri);
                if (vd3Var != null) {
                    vd3Var.e(uri, true);
                    return;
                }
                return;
            case 7:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((tr5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 8:
                bm.f3(new ui5(((vs5) obj6).h(), (Runnable) obj5, (byte) 9));
                return;
            case 9:
                Runnable runnable = (Runnable) obj5;
                hf4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 10:
                vs5 vs5Var = (vs5) obj6;
                vs5Var.B.add((ms5) obj5);
                bm.f3(new cf4(vs5Var, (Object) null, 0, (byte) 4));
                return;
            case 11:
                is5 is5Var = (is5) obj6;
                js5 js5Var = is5Var.a;
                vs5 vs5Var2 = is5Var.e;
                qs5 qs5Var = new qs5(vs5Var2, js5Var, (String) obj5);
                js5Var.t = qs5Var;
                vs5Var2.n.add(qs5Var);
                vs5Var2.R(false);
                return;
            case 12:
                ks5 ks5Var = (ks5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                vs5 vs5Var3 = ks5Var.e;
                bs5 bs5Var = vs5Var3.e;
                js5 js5Var2 = ks5Var.c;
                if (bitmapDrawable instanceof ia9) {
                    ia9 ia9Var = (ia9) bitmapDrawable;
                    Object obj7 = (Drawable) bs5Var.i(js5Var2.d);
                    if (obj7 == null) {
                        bs5Var.o(js5Var2.d, ia9Var);
                        obj3 = ia9Var;
                    } else {
                        ia9Var.y(false);
                        obj3 = obj7;
                    }
                    vs5Var3.D(js5Var2.d);
                    obj = js5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof fn) {
                    fn fnVar = (fn) bitmapDrawable;
                    if (fnVar.o0) {
                        String str3 = js5Var2.d;
                        ThreadLocal threadLocal = vs5.I;
                        Object u = vs5Var3.u(str3);
                        if (u == null) {
                            bs5Var.o(js5Var2.d, fnVar);
                            obj2 = fnVar;
                        } else {
                            fnVar.u();
                            obj2 = u;
                        }
                        vs5Var3.D(js5Var2.d);
                        obj = js5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (js8.A(bitmapDrawable)) {
                    BitmapDrawable v = vs5Var3.v(js5Var2.d);
                    if (v == null) {
                        if (js5Var2.d.endsWith("_f")) {
                            vs5Var3.d.o(js5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!js5Var2.d.endsWith("_isc") && !js5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= bm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= bm.p * 80.0f) {
                            vs5Var3.b.o(js5Var2.d, bitmapDrawable);
                        } else if (!js5Var2.d.endsWith("_nocache")) {
                            vs5Var3.c.o(js5Var2.d, bitmapDrawable);
                        }
                    } else {
                        bm.z2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        vs5Var3.D(js5Var2.d);
                        obj4 = js5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                vs5Var3.s.c(new ii4(ks5Var, obj4, obj, (byte) 25), js5Var2.a ? 1L : 0L);
                return;
            case 13:
                ((us5) obj6).d.v.remove((String) obj5);
                return;
            case 14:
                mt5 mt5Var = (mt5) obj6;
                Uri uri2 = (Uri) obj5;
                mt5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) mt5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = mt5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    mt5Var.r(false, vs5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 15:
                py5 py5Var2 = (py5) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        py5Var2.i1.put(Long.valueOf(py5Var2.h1.admin_id), (TLRPC.User) vector.objects.get(0));
                        py5Var2.J1.f();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                jy5 jy5Var = (jy5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (wg1Var = (py5Var = jy5Var.a.c).Z1) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = py5Var.h1;
                    hh1 hh1Var = wg1Var.a;
                    ArrayList arrayList2 = hh1Var.q0;
                    int size = arrayList2.size();
                    int i2 = hh1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = njc.h(hh1Var.getAccountInstance().a).n;
                    i = ((e) hh1Var).currentAccount;
                    if (new pa7(i, tL_channelAdminLogEvent, hh1Var.p0, hh1Var.o0, hh1Var.f, hh1Var.U, true).U >= 0) {
                        hh1Var.O0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            hh1Var.E0.N = true;
                            eh1 eh1Var = hh1Var.F;
                            eh1Var.p(eh1Var.h, size2);
                            hh1Var.Y0();
                        }
                        hh1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                n7 n7Var = (n7) obj5;
                ((az5) obj6).r0(true);
                n7Var.requestFocus();
                bm.f3(new qy5(n7Var, (byte) 1));
                return;
            case 18:
                int i3 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 19:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((tb2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 20:
                bm.g3(new i41((a36) obj6, (d71) obj5, (byte) 4), 150L);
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
                    bm.f3(new ui5(languageSelectActivity2, new ArrayList(), (byte) 21));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    hh6 hh6Var = (hh6) languageSelectActivity2.h.get(i4);
                    if (hh6Var.a.toLowerCase().startsWith(str4) || hh6Var.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(hh6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    hh6 hh6Var2 = (hh6) languageSelectActivity2.f.get(i5);
                    if (hh6Var2.a.toLowerCase().startsWith(str4) || hh6Var2.b.toLowerCase().startsWith(str4)) {
                        arrayList3.add(hh6Var2);
                    }
                }
                bm.f3(new ui5(languageSelectActivity2, arrayList3, (byte) 21));
                return;
            case 23:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str5 = LaunchActivity.C1;
                xi7.s1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
                jr0 b2 = jr0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 24:
                String str6 = LaunchActivity.C1;
                dk.r0((w8) obj6, kh6.M0(2131753879, null), kh6.M0(2131751063, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 25:
                e41 e41Var = (e41) obj5;
                String str7 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    e41Var.j();
                    return;
                }
                return;
            case 26:
                String str8 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 27:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                ed3 ed3Var = (ed3) obj5;
                String str9 = LaunchActivity.C1;
                launchActivity3.p0.getView().setVisibility(4);
                if (bm.R1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity3.q0.getView().getVisibility() == 0) {
                        launchActivity3.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.r0.getView().setVisibility(4);
                    }
                }
                if (ed3Var != null) {
                    ed3Var.run();
                    return;
                }
                return;
            case 28:
                String str10 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((dzb) obj5);
                return;
            default:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                u11 u11Var = (u11) obj5;
                String str11 = LaunchActivity.C1;
                launchActivity4.P0 = null;
                launchActivity4.Q0 = null;
                launchActivity4.R0 = null;
                launchActivity4.S0 = null;
                launchActivity4.V0 = null;
                launchActivity4.T0 = null;
                if (u11Var != null) {
                    u11Var.b();
                    return;
                }
                return;
        }
    }
}
