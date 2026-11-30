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
public final class qi5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qi5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        ev5 ev5Var;
        nf1 nf1Var;
        int i;
        int i2;
        byte b = this.a;
        Object obj4 = null;
        boolean z = true;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ri5 ri5Var = (ri5) ((cm0) obj6).c;
                ArrayList arrayList = ri5Var.h;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj5);
                ri5Var.n = false;
                wa waVar = ri5Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                xi5 xi5Var = (xi5) obj6;
                u0f.p(xi5Var.k);
                xi5Var.i.remove((String) obj5);
                if (xi5Var.m != null) {
                    xi5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 2:
                bj4 bj4Var = ((yj5) obj6).c;
                Uri uri = ((yi5) obj5).y;
                xb3 xb3Var = (xb3) ((zi5) bj4Var.b).b.d.get(uri);
                if (xb3Var != null) {
                    xb3Var.e(uri, true);
                    return;
                }
                return;
            case 3:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((jo5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 4:
                hl.d3(new qi5(((lp5) obj6).h(), (Runnable) obj5, (byte) 5));
                return;
            case 5:
                Runnable runnable = (Runnable) obj5;
                zc4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                lp5 lp5Var = (lp5) obj6;
                lp5Var.B.add((cp5) obj5);
                hl.d3(new uc4(lp5Var, (Object) null, 0, (byte) 4));
                return;
            case 7:
                yo5 yo5Var = (yo5) obj6;
                zo5 zo5Var = yo5Var.a;
                lp5 lp5Var2 = yo5Var.e;
                gp5 gp5Var = new gp5(lp5Var2, zo5Var, (String) obj5);
                zo5Var.t = gp5Var;
                lp5Var2.n.add(gp5Var);
                lp5Var2.Q(false);
                return;
            case 8:
                ap5 ap5Var = (ap5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                lp5 lp5Var3 = ap5Var.e;
                ro5 ro5Var = lp5Var3.e;
                zo5 zo5Var2 = ap5Var.c;
                if (bitmapDrawable instanceof p59) {
                    p59 p59Var = (p59) bitmapDrawable;
                    Object obj7 = (Drawable) ro5Var.f(zo5Var2.d);
                    if (obj7 == null) {
                        ro5Var.l(zo5Var2.d, p59Var);
                        obj3 = p59Var;
                    } else {
                        p59Var.x(false);
                        obj3 = obj7;
                    }
                    lp5Var3.D(zo5Var2.d);
                    obj = zo5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof lm) {
                    lm lmVar = (lm) bitmapDrawable;
                    if (lmVar.o0) {
                        String str = zo5Var2.d;
                        ThreadLocal threadLocal = lp5.I;
                        Object u = lp5Var3.u(str);
                        if (u == null) {
                            ro5Var.l(zo5Var2.d, lmVar);
                            obj2 = lmVar;
                        } else {
                            lmVar.u();
                            obj2 = u;
                        }
                        lp5Var3.D(zo5Var2.d);
                        obj = zo5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (tn8.A(bitmapDrawable)) {
                    BitmapDrawable v = lp5Var3.v(zo5Var2.d);
                    if (v == null) {
                        if (zo5Var2.d.endsWith("_f")) {
                            lp5Var3.d.l(zo5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!zo5Var2.d.endsWith("_isc") && !zo5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= hl.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= hl.p * 80.0f) {
                            lp5Var3.b.l(zo5Var2.d, bitmapDrawable);
                        } else if (!zo5Var2.d.endsWith("_nocache")) {
                            lp5Var3.c.l(zo5Var2.d, bitmapDrawable);
                        }
                    } else {
                        hl.x2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        lp5Var3.D(zo5Var2.d);
                        obj4 = zo5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                lp5Var3.s.d(new uf4(ap5Var, obj4, obj, (byte) 27), zo5Var2.a ? 1L : 0L);
                return;
            case 9:
                ((kp5) obj6).d.v.remove((String) obj5);
                return;
            case 10:
                cq5 cq5Var = (cq5) obj6;
                Uri uri2 = (Uri) obj5;
                cq5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) cq5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = cq5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    cq5Var.r(false, lp5.G(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 11:
                ev5 ev5Var2 = (ev5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        ev5Var2.m1.put(Long.valueOf(ev5Var2.l1.admin_id), (TLRPC.User) vector.objects.get(0));
                        ev5Var2.N1.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                yu5 yu5Var = (yu5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (nf1Var = (ev5Var = yu5Var.a.c).d2) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = ev5Var.l1;
                    yf1 yf1Var = nf1Var.a;
                    ArrayList arrayList2 = yf1Var.q0;
                    int size = arrayList2.size();
                    int i3 = yf1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = wec.h(yf1Var.getAccountInstance().a).n;
                    i = ((e) yf1Var).currentAccount;
                    if (new a77(i, tL_channelAdminLogEvent, yf1Var.p0, yf1Var.o0, yf1Var.f, yf1Var.U, true).U >= 0) {
                        yf1Var.N0();
                        int size2 = arrayList2.size() - size;
                        if (size2 > 0) {
                            yf1Var.E0.N = true;
                            vf1 vf1Var = yf1Var.F;
                            vf1Var.p(vf1Var.h, size2);
                            yf1Var.X0();
                        }
                        yf1Var.A0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                l7 l7Var = (l7) obj5;
                ((ov5) obj6).w0(true);
                l7Var.requestFocus();
                hl.d3(new fv5(l7Var, (byte) 1));
                return;
            case 14:
                int i4 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 15:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((ca2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 16:
                hl.e3(new a31((oz5) obj6, (v51) obj5, (byte) 3), 150L);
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
                    hl.d3(new qi5(languageSelectActivity2, new ArrayList(), (byte) 17));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    ud6 ud6Var = (ud6) languageSelectActivity2.h.get(i5);
                    if (ud6Var.a.toLowerCase().startsWith(str2) || ud6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList3.add(ud6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    ud6 ud6Var2 = (ud6) languageSelectActivity2.f.get(i6);
                    if (ud6Var2.a.toLowerCase().startsWith(str2) || ud6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList3.add(ud6Var2);
                    }
                }
                hl.d3(new qi5(languageSelectActivity2, arrayList3, (byte) 17));
                return;
            case 19:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str3 = LaunchActivity.C1;
                ef7.s1(launchActivity2.P).j4(tL_chatInviteJoinResultWebView.users, false);
                bq0 b2 = bq0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 20:
                String str4 = LaunchActivity.C1;
                jj.r0((u8) obj6, xd6.M0(2131753879, null), xd6.M0(2131751062, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 21:
                w21 w21Var = (w21) obj5;
                String str5 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    w21Var.j();
                    return;
                }
                return;
            case 22:
                String str6 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 23:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                lh3 lh3Var = (lh3) obj5;
                String str7 = LaunchActivity.C1;
                launchActivity3.p0.getView().setVisibility(4);
                if (hl.P1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity3.q0.getView().getVisibility() == 0) {
                        launchActivity3.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.r0.getView().setVisibility(4);
                    }
                }
                if (lh3Var != null) {
                    lh3Var.run();
                    return;
                }
                return;
            case 24:
                String str8 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((nub) obj5);
                return;
            case 25:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                m01 m01Var = (m01) obj5;
                String str9 = LaunchActivity.C1;
                launchActivity4.P0 = null;
                launchActivity4.Q0 = null;
                launchActivity4.R0 = null;
                launchActivity4.S0 = null;
                launchActivity4.V0 = null;
                launchActivity4.T0 = null;
                if (m01Var != null) {
                    m01Var.b();
                    return;
                }
                return;
            case 26:
                m01 m01Var2 = (m01) obj6;
                id idVar = (id) obj5;
                String str10 = LaunchActivity.C1;
                if (m01Var2 != null) {
                    m01Var2.b();
                }
                idVar.dismiss();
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
                    ef7.s1(launchActivity6.P).j4(resolvedbusinesschatlinks.users, false);
                    ef7.s1(launchActivity6.P).c4(resolvedbusinesschatlinks.chats, false);
                    uh7.a0(launchActivity6.P).n1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    cv1 cv1Var = new cv1(bundle3);
                    cv1Var.Ha = resolvedbusinesschatlinks;
                    launchActivity6.u0(cv1Var, false, true);
                    return;
                }
                launchActivity6.F0(jj.K(launchActivity6, xd6.M0(2131752689, null), xd6.M0(2131752685, null)));
                return;
            default:
                s66 s66Var = (s66) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                ArrayList arrayList4 = s66Var.d2;
                ra9 ra9Var = s66Var.n1;
                if (tLObject3 != null) {
                    arrayList4.clear();
                    arrayList4.addAll(((TLRPC.TL_messages_chats) tLObject3).chats);
                    s66Var.D2 = false;
                    s66Var.E2.b(s66Var.i2 + 4);
                    int i7 = 0;
                    while (true) {
                        if (i7 < ra9Var.getChildCount()) {
                            if (ra9Var.getChildAt(i7) instanceof q66) {
                                i2 = ra9Var.getChildAt(i7).getTop();
                            } else {
                                i7++;
                            }
                        } else {
                            i2 = 0;
                        }
                    }
                    s66Var.y1();
                    if (s66Var.g2 >= 0 && i2 != 0) {
                        ((e76) ra9Var.getLayoutManager()).g1(s66Var.g2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList4.size(), s66Var.H2.e);
                s66Var.s2.j(max, false);
                s66Var.s2.setBagePosition(max / s66Var.H2.f);
                p66 p66Var = s66Var.s2;
                p66Var.I = true;
                p66Var.requestLayout();
                return;
        }
    }
}
