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
public final class sh5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sh5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3;
        bu5 bu5Var;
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
                th5 th5Var = (th5) obj6;
                yye.p(th5Var.k);
                th5Var.i.remove((String) obj5);
                if (th5Var.m != null) {
                    th5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 1:
                hk4 hk4Var = ((ui5) obj6).c;
                Uri uri = ((uh5) obj5).y;
                ub3 ub3Var = (ub3) ((vh5) hk4Var.b).b.d.get(uri);
                if (ub3Var != null) {
                    ub3Var.e(uri, true);
                    return;
                }
                return;
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((fn5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 3:
                gl.d3(new sh5(((ho5) obj6).h(), (Runnable) obj5, (byte) 4));
                return;
            case 4:
                Runnable runnable = (Runnable) obj5;
                tc4.L = (SparseArray) obj6;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                ho5 ho5Var = (ho5) obj6;
                ho5Var.B.add((yn5) obj5);
                gl.d3(new oc4(ho5Var, (Object) null, 0, (byte) 4));
                return;
            case 6:
                un5 un5Var = (un5) obj6;
                vn5 vn5Var = un5Var.a;
                ho5 ho5Var2 = un5Var.e;
                co5 co5Var = new co5(ho5Var2, vn5Var, (String) obj5);
                vn5Var.t = co5Var;
                ho5Var2.n.add(co5Var);
                ho5Var2.Q(false);
                return;
            case 7:
                wn5 wn5Var = (wn5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                ho5 ho5Var3 = wn5Var.e;
                nn5 nn5Var = ho5Var3.e;
                vn5 vn5Var2 = wn5Var.c;
                if (bitmapDrawable instanceof j49) {
                    j49 j49Var = (j49) bitmapDrawable;
                    Object obj7 = (Drawable) nn5Var.f(vn5Var2.d);
                    if (obj7 == null) {
                        nn5Var.l(vn5Var2.d, j49Var);
                        obj3 = j49Var;
                    } else {
                        j49Var.x(false);
                        obj3 = obj7;
                    }
                    ho5Var3.D(vn5Var2.d);
                    obj = vn5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof km) {
                    km kmVar = (km) bitmapDrawable;
                    if (kmVar.o0) {
                        String str = vn5Var2.d;
                        ThreadLocal threadLocal = ho5.I;
                        Object u = ho5Var3.u(str);
                        if (u == null) {
                            nn5Var.l(vn5Var2.d, kmVar);
                            obj2 = kmVar;
                        } else {
                            kmVar.u();
                            obj2 = u;
                        }
                        ho5Var3.D(vn5Var2.d);
                        obj = vn5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (km8.A(bitmapDrawable)) {
                    BitmapDrawable v = ho5Var3.v(vn5Var2.d);
                    if (v == null) {
                        if (vn5Var2.d.endsWith("_f")) {
                            ho5Var3.d.l(vn5Var2.d, bitmapDrawable);
                            z = false;
                        } else if (!vn5Var2.d.endsWith("_isc") && !vn5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= gl.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= gl.p * 80.0f) {
                            ho5Var3.b.l(vn5Var2.d, bitmapDrawable);
                        } else if (!vn5Var2.d.endsWith("_nocache")) {
                            ho5Var3.c.l(vn5Var2.d, bitmapDrawable);
                        }
                    } else {
                        gl.x2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (z) {
                        ho5Var3.D(vn5Var2.d);
                        obj4 = vn5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                ho5Var3.s.d(new of4(wn5Var, obj4, obj, (byte) 27), vn5Var2.a ? 1L : 0L);
                return;
            case 8:
                ((go5) obj6).d.v.remove((String) obj5);
                return;
            case 9:
                yo5 yo5Var = (yo5) obj6;
                Uri uri2 = (Uri) obj5;
                yo5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) yo5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = yo5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    yo5Var.r(false, ho5.G(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 10:
                bu5 bu5Var2 = (bu5) obj6;
                TLObject tLObject = (TLObject) obj5;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        bu5Var2.m1.put(Long.valueOf(bu5Var2.l1.admin_id), (TLRPC.User) vector.objects.get(0));
                        bu5Var2.N1.f();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                vt5 vt5Var = (vt5) obj6;
                if (((TLRPC.TL_error) obj5) == null && (nf1Var = (bu5Var = vt5Var.a.c).d2) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = bu5Var.l1;
                    yf1 yf1Var = nf1Var.a;
                    ArrayList arrayList = yf1Var.q0;
                    int size = arrayList.size();
                    int i3 = yf1Var.F.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = pdc.h(yf1Var.getAccountInstance().a).n;
                    i = ((e) yf1Var).currentAccount;
                    if (new y57(i, tL_channelAdminLogEvent, yf1Var.p0, yf1Var.o0, yf1Var.f, yf1Var.U, true).U >= 0) {
                        yf1Var.N0();
                        int size2 = arrayList.size() - size;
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
            case 12:
                l7 l7Var = (l7) obj5;
                ((lu5) obj6).w0(true);
                l7Var.requestFocus();
                gl.d3(new cu5(l7Var, (byte) 1));
                return;
            case 13:
                int i4 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 14:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((ba2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 15:
                gl.e3(new a31((ly5) obj6, (v51) obj5, (byte) 3), 150L);
                return;
            case 16:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 17:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str2 = (String) obj5;
                if (str2.trim().toLowerCase().length() == 0) {
                    gl.d3(new sh5(languageSelectActivity2, new ArrayList(), (byte) 16));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    qc6 qc6Var = (qc6) languageSelectActivity2.h.get(i5);
                    if (qc6Var.a.toLowerCase().startsWith(str2) || qc6Var.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(qc6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    qc6 qc6Var2 = (qc6) languageSelectActivity2.f.get(i6);
                    if (qc6Var2.a.toLowerCase().startsWith(str2) || qc6Var2.b.toLowerCase().startsWith(str2)) {
                        arrayList2.add(qc6Var2);
                    }
                }
                gl.d3(new sh5(languageSelectActivity2, arrayList2, (byte) 16));
                return;
            case 18:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str3 = LaunchActivity.C1;
                ce7.s1(launchActivity2.P).j4(tL_chatInviteJoinResultWebView.users, false);
                bq0 b2 = bq0.b(launchActivity2.P);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 19:
                String str4 = LaunchActivity.C1;
                ij.r0((u8) obj6, sc6.M0(2131753879, null), sc6.M0(2131751062, null) + "\n" + ((TLRPC.TL_error) obj5).text, null);
                return;
            case 20:
                w21 w21Var = (w21) obj5;
                String str5 = LaunchActivity.C1;
                if (!((LaunchActivity) obj6).R && LaunchActivity.G1) {
                    w21Var.j();
                    return;
                }
                return;
            case 21:
                String str6 = LaunchActivity.C1;
                ((LaunchActivity) obj6).k0((TL_account.Password) obj5);
                return;
            case 22:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                ih3 ih3Var = (ih3) obj5;
                String str7 = LaunchActivity.C1;
                launchActivity3.p0.getView().setVisibility(4);
                if (gl.P1()) {
                    ActionBarLayout actionBarLayout = launchActivity3.q0;
                    if (actionBarLayout != null && actionBarLayout.getView() != null && launchActivity3.q0.getView().getVisibility() == 0) {
                        launchActivity3.q0.getView().setVisibility(4);
                    }
                    ActionBarLayout actionBarLayout2 = launchActivity3.r0;
                    if (actionBarLayout2 != null && actionBarLayout2.getView() != null) {
                        launchActivity3.r0.getView().setVisibility(4);
                    }
                }
                if (ih3Var != null) {
                    ih3Var.run();
                    return;
                }
                return;
            case 23:
                String str8 = LaunchActivity.C1;
                ((LaunchActivity) obj6).t0((ftb) obj5);
                return;
            case 24:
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
            case 25:
                m01 m01Var2 = (m01) obj6;
                hd hdVar = (hd) obj5;
                String str10 = LaunchActivity.C1;
                if (m01Var2 != null) {
                    m01Var2.b();
                }
                hdVar.dismiss();
                return;
            case 26:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                String str11 = (String) obj5;
                String str12 = LaunchActivity.C1;
                if (!launchActivity5.p0.getFragmentStack().isEmpty()) {
                    launchActivity5.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str11).getQueryParameter("ref")));
                    return;
                }
                return;
            case 27:
                LaunchActivity launchActivity6 = (LaunchActivity) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                String str13 = LaunchActivity.C1;
                if (tLObject2 instanceof TL_account.resolvedBusinessChatLinks) {
                    TL_account.resolvedBusinessChatLinks resolvedbusinesschatlinks = (TL_account.resolvedBusinessChatLinks) tLObject2;
                    ce7.s1(launchActivity6.P).j4(resolvedbusinesschatlinks.users, false);
                    ce7.s1(launchActivity6.P).c4(resolvedbusinesschatlinks.chats, false);
                    rg7.a0(launchActivity6.P).n1(resolvedbusinesschatlinks.users, resolvedbusinesschatlinks.chats, true, true);
                    Bundle bundle3 = new Bundle();
                    TLRPC.Peer peer = resolvedbusinesschatlinks.peer;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        bundle3.putLong("user_id", peer.user_id);
                    } else if ((peer instanceof TLRPC.TL_peerChat) || (peer instanceof TLRPC.TL_peerChannel)) {
                        bundle3.putLong("chat_id", peer.channel_id);
                    }
                    cv1 cv1Var = new cv1(bundle3);
                    cv1Var.Ga = resolvedbusinesschatlinks;
                    launchActivity6.u0(cv1Var, false, true);
                    return;
                }
                launchActivity6.F0(ij.K(launchActivity6, sc6.M0(2131752689, null), sc6.M0(2131752685, null)));
                return;
            case 28:
                o56 o56Var = (o56) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                ArrayList arrayList3 = o56Var.d2;
                l99 l99Var = o56Var.n1;
                if (tLObject3 != null) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.TL_messages_chats) tLObject3).chats);
                    o56Var.D2 = false;
                    o56Var.E2.b(o56Var.i2 + 4);
                    int i7 = 0;
                    while (true) {
                        if (i7 < l99Var.getChildCount()) {
                            if (l99Var.getChildAt(i7) instanceof m56) {
                                i2 = l99Var.getChildAt(i7).getTop();
                            } else {
                                i7++;
                            }
                        } else {
                            i2 = 0;
                        }
                    }
                    o56Var.y1();
                    if (o56Var.g2 >= 0 && i2 != 0) {
                        ((a66) l99Var.getLayoutManager()).g1(o56Var.g2 + 1, i2);
                    }
                }
                int max = Math.max(arrayList3.size(), o56Var.H2.e);
                o56Var.s2.j(max, false);
                o56Var.s2.setBagePosition(max / o56Var.H2.f);
                l56 l56Var = o56Var.s2;
                l56Var.I = true;
                l56Var.requestLayout();
                return;
            default:
                ((o56) obj6).Z0((ob6) obj5, true);
                return;
        }
    }
}
