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
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class hi5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hi5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        wu5 wu5Var;
        lg1 lg1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ii5 ii5Var = (ii5) ((cn0) obj6).c;
                ArrayList arrayList = ii5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                ii5Var.n = false;
                wa waVar = ii5Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                oi5 oi5Var = (oi5) obj6;
                kze.p(oi5Var.k);
                oi5Var.i.remove((String) obj5);
                if (oi5Var.m != null) {
                    oi5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 2:
                dj4 dj4Var = ((pj5) obj6).c;
                Uri uri = ((pi5) obj5).y;
                tc3 tc3Var = (tc3) ((qi5) dj4Var.b).b.d.get(uri);
                if (tc3Var != null) {
                    tc3Var.e(uri, true);
                    return;
                }
                return;
            case 3:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((ao5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 4:
                hm.c3(new hi5(((dp5) obj6).h(), (Runnable) obj5, (byte) 5));
                return;
            case 5:
                Runnable runnable = (Runnable) obj5;
                ad4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                dp5 dp5Var = (dp5) obj6;
                dp5Var.B.add((uo5) obj5);
                hm.c3(new vc4(dp5Var, (Object) null, 0, (byte) 4));
                return;
            case 7:
                qo5 qo5Var = (qo5) obj6;
                ro5 ro5Var = qo5Var.a;
                dp5 dp5Var2 = qo5Var.e;
                yo5 yo5Var = new yo5(dp5Var2, ro5Var, (String) obj5);
                ro5Var.t = yo5Var;
                dp5Var2.n.add(yo5Var);
                dp5Var2.Q(false);
                return;
            case 8:
                so5 so5Var = (so5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                dp5 dp5Var3 = so5Var.e;
                io5 io5Var = dp5Var3.e;
                ro5 ro5Var2 = so5Var.c;
                if (bitmapDrawable instanceof q49) {
                    q49 q49Var = (q49) bitmapDrawable;
                    Object obj7 = (Drawable) io5Var.f(ro5Var2.d);
                    if (obj7 == null) {
                        io5Var.l(ro5Var2.d, q49Var);
                        obj3 = q49Var;
                    } else {
                        q49Var.x(false);
                        obj3 = obj7;
                    }
                    dp5Var3.D(ro5Var2.d);
                    obj = ro5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof ln) {
                    ln lnVar = (ln) bitmapDrawable;
                    if (lnVar.o0) {
                        String str = ro5Var2.d;
                        ThreadLocal threadLocal = dp5.I;
                        Object u = dp5Var3.u(str);
                        if (u == null) {
                            io5Var.l(ro5Var2.d, lnVar);
                            obj2 = lnVar;
                        } else {
                            lnVar.u();
                            obj2 = u;
                        }
                        dp5Var3.D(ro5Var2.d);
                        obj = ro5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (um8.A(bitmapDrawable)) {
                    BitmapDrawable v = dp5Var3.v(ro5Var2.d);
                    if (v == null) {
                        if (ro5Var2.d.endsWith("_f")) {
                            dp5Var3.d.l(ro5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!ro5Var2.d.endsWith("_isc") && !ro5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= hm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= hm.p * 80.0f) {
                            dp5Var3.b.l(ro5Var2.d, bitmapDrawable);
                        } else if (!ro5Var2.d.endsWith("_nocache")) {
                            dp5Var3.c.l(ro5Var2.d, bitmapDrawable);
                        }
                    } else {
                        hm.w2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        dp5Var3.D(ro5Var2.d);
                        obj4 = ro5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                dp5Var3.s.d(new wf4(so5Var, obj4, obj, (byte) 27), ro5Var2.a ? 1L : 0L);
                return;
            case 9:
                ((cp5) obj6).d.v.remove((String) obj5);
                return;
            case 10:
                up5 up5Var = (up5) obj6;
                Uri uri2 = (Uri) obj5;
                up5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) up5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = up5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    up5Var.r(false, dp5.G(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 11:
                wu5 wu5Var2 = (wu5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        wu5Var2.m1.put(Long.valueOf(wu5Var2.l1.admin_id), (TLRPC.User) vector.objects.get(0));
                        wu5Var2.N1.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                qu5 qu5Var = (qu5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (lg1Var = (wu5Var = qu5Var.a.c).d2) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = wu5Var.l1;
                    wg1 wg1Var = lg1Var.a;
                    ArrayList arrayList2 = wg1Var.q0;
                    int size = arrayList2.size();
                    int i2 = wg1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = aec.h(wg1Var.getAccountInstance().a).n;
                    if (new s67(wg1.A0(wg1Var), tL_channelAdminLogEvent, wg1Var.p0, wg1Var.o0, wg1Var.f, wg1Var.U, true).U >= 0) {
                        wg1Var.O0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            wg1Var.E0.N = true;
                            tg1 tg1Var = wg1Var.F;
                            tg1Var.p(tg1Var.h, size2);
                            wg1Var.Y0();
                        }
                        wg1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                l7 l7Var = (l7) obj5;
                ((gv5) obj6).w0(true);
                l7Var.requestFocus();
                hm.c3(new xu5(l7Var, (byte) 1));
                return;
            case 14:
                int i3 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 15:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((ya2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 16:
                hm.d3(new z31((gz5) obj6, (u61) obj5, (byte) 4), 150L);
                return;
            case 17:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 18:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str2 = (String) obj5;
                if (str2.trim().toLowerCase().length() == 0) {
                    hm.c3(new hi5(languageSelectActivity2, new ArrayList(), (byte) 17));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    ld6 ld6Var = (ld6) languageSelectActivity2.h.get(i4);
                    if (ld6Var.a.toLowerCase().startsWith(str2) || ld6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList3.add(ld6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    ld6 ld6Var2 = (ld6) languageSelectActivity2.f.get(i5);
                    if (ld6Var2.a.toLowerCase().startsWith(str2) || ld6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList3.add(ld6Var2);
                    }
                }
                hm.c3(new hi5(languageSelectActivity2, arrayList3, (byte) 17));
                return;
            case 19:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str3 = LaunchActivity.C1;
                ye7.t1(launchActivity2.P).k4(tL_chatInviteJoinResultWebView.users, false);
                br0 b2 = br0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 20:
                String str4 = LaunchActivity.C1;
                jk.r0((u8) obj6, nd6.M0(2131753855, null), nd6.M0(2131751038, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 21:
                v31 v31Var = (v31) obj5;
                String str5 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    v31Var.j();
                    return;
                }
                return;
            case 22:
                String str6 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 23:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                ke3 ke3Var = (ke3) obj5;
                String str7 = LaunchActivity.C1;
                launchActivity3.p0.getView().setVisibility(4);
                if (hm.O1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity3.q0.getView().getVisibility() == 0) {
                        launchActivity3.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.r0.getView().setVisibility(4);
                    }
                }
                if (ke3Var != null) {
                    ke3Var.run();
                    return;
                }
                return;
            case 24:
                String str8 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((stb) obj5);
                return;
            case 25:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                l11 l11Var = (l11) obj5;
                String str9 = LaunchActivity.C1;
                launchActivity4.P0 = null;
                launchActivity4.Q0 = null;
                launchActivity4.R0 = null;
                launchActivity4.S0 = null;
                launchActivity4.V0 = null;
                launchActivity4.T0 = null;
                if (l11Var != null) {
                    l11Var.b();
                    return;
                }
                return;
            case 26:
                l11 l11Var2 = (l11) obj6;
                ie ieVar = (ie) obj5;
                String str10 = LaunchActivity.C1;
                if (l11Var2 != null) {
                    l11Var2.b();
                }
                ieVar.dismiss();
                return;
            case 27:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                String str11 = (String) obj5;
                String str12 = LaunchActivity.C1;
                if (!launchActivity5.p0.getFragmentStack().isEmpty()) {
                    launchActivity5.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str11).getQueryParameter("ref")));
                    return;
                }
                return;
            case 28:
                LaunchActivity launchActivity6 = (LaunchActivity) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                String str13 = LaunchActivity.C1;
                if (tLObject2 instanceof TL_account.resolvedBusinessChatLinks) {
                    TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject2;
                    ye7.t1(launchActivity6.P).k4(resolvedbusinesschatlinks.users, false);
                    ye7.t1(launchActivity6.P).d4(resolvedbusinesschatlinks.chats, false);
                    nh7.a0(launchActivity6.P).n1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    zv1 zv1Var = new zv1(bundle3);
                    zv1Var.Ga = resolvedbusinesschatlinks;
                    launchActivity6.u0(zv1Var, false, true);
                    return;
                }
                launchActivity6.F0(jk.K(launchActivity6, nd6.M0(2131752665, null), nd6.M0(2131752661, null)));
                return;
            default:
                j66 j66Var = (j66) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                ArrayList arrayList4 = j66Var.d2;
                u99 u99Var = j66Var.n1;
                if (tLObject3 != null) {
                    arrayList4.clear();
                    arrayList4.addAll(((TLRPC.TL_messages_chats) tLObject3).chats);
                    j66Var.D2 = false;
                    j66Var.E2.b(j66Var.i2 + 4);
                    int i6 = 0;
                    while (true) {
                        if (i6 < u99Var.getChildCount()) {
                            if (u99Var.getChildAt(i6) instanceof h66) {
                                i = u99Var.getChildAt(i6).getTop();
                            } else {
                                i6++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    j66Var.y1();
                    if (j66Var.g2 >= 0 && i != 0) {
                        ((v66) u99Var.getLayoutManager()).g1(j66Var.g2 + 1, i);
                    }
                }
                int max = Math.max(arrayList4.size(), j66Var.H2.e);
                j66Var.s2.j(max, false);
                j66Var.s2.setBagePosition(max / j66Var.H2.f);
                g66 g66Var = j66Var.s2;
                g66Var.I = true;
                g66Var.requestLayout();
                return;
        }
    }
}
