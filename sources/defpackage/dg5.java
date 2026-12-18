package defpackage;

import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class dg5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dg5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        Object obj;
        Object obj2;
        Object obj3;
        r46 r46Var;
        sh1 sh1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                lg5 lg5Var = (lg5) obj6;
                mx7 mx7Var = (mx7) obj5;
                if (!lg5Var.e) {
                    mx7Var.f0 = true;
                    Runnable runnable = lg5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((rk5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((rl5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((rl5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    cg2 cg2Var = (cg2) arrayList.get(i2);
                    if (cg2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, cg2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(cg2Var.a, cg2Var.b);
                    }
                    i2++;
                }
                return;
            case 2:
                rk5 rk5Var = (rk5) obj6;
                v18.f(rk5Var.m1.a).k(78, 6, ((TLRPC.TL_error) obj5).text);
                rk5Var.dismiss();
                return;
            case 3:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                return;
            case 4:
                rl5 rl5Var = (rl5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = rl5Var.J.h;
                cg2 cg2Var2 = rl5Var.x;
                boolean z = cg2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = cg2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 5:
                rl5 rl5Var2 = (rl5) obj5;
                ((sm5) obj6).getClass();
                rl5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new pl5(rl5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 6:
                ((ro5) obj6).n0((TLRPC.TL_error) obj5);
                return;
            case 7:
                TLObject tLObject = (TLObject) obj5;
                ro5 ro5Var = ((no5) obj6).a.h;
                if (tLObject != null) {
                    ro5Var.p0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    ro5Var.p0(null);
                    return;
                }
            case 8:
                no5 no5Var = (no5) obj6;
                String str2 = (String) obj5;
                oo5 oo5Var = no5Var.a;
                oo5Var.e = str2;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str2;
                oo5Var.c = oo5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new i24(no5Var, str2, (byte) 10), 66);
                return;
            case 9:
                qo5 qo5Var = (qo5) obj6;
                String str3 = (String) obj5;
                qo5Var.h = str3;
                ro5 ro5Var2 = qo5Var.r;
                if (ro5Var2.R) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str3;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str3;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                qo5Var.n = ro5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new sh5(qo5Var, str3, str3, (byte) 1), 66);
                return;
            case 10:
                sr5 sr5Var = (sr5) ((co0) obj6).c;
                ArrayList arrayList3 = sr5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                sr5Var.n = false;
                za zaVar = sr5Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    return;
                }
                return;
            case 11:
                yr5 yr5Var = (yr5) obj6;
                nif.q(yr5Var.k);
                yr5Var.i.remove((String) obj5);
                if (yr5Var.m != null) {
                    yr5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 12:
                hn4 hn4Var = ((zs5) obj6).c;
                Uri uri = ((zr5) obj5).y;
                cg3 cg3Var = (cg3) ((as5) hn4Var.b).b.d.get(uri);
                if (cg3Var != null) {
                    cg3Var.e(uri, true);
                    return;
                }
                return;
            case 13:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((nx5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 14:
                cm.f3(new dg5(((py5) obj6).h(), (Runnable) obj5, (byte) 15));
                return;
            case 15:
                Runnable runnable2 = (Runnable) obj5;
                kj4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 16:
                py5 py5Var = (py5) obj6;
                py5Var.B.add((gy5) obj5);
                cm.f3(new fj4(py5Var, (Object) null, 0, (byte) 4));
                return;
            case 17:
                cy5 cy5Var = (cy5) obj6;
                dy5 dy5Var = cy5Var.a;
                py5 py5Var2 = cy5Var.e;
                ky5 ky5Var = new ky5(py5Var2, dy5Var, (String) obj5);
                dy5Var.t = ky5Var;
                py5Var2.n.add(ky5Var);
                py5Var2.R(false);
                return;
            case 18:
                ey5 ey5Var = (ey5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                py5 py5Var3 = ey5Var.e;
                vx5 vx5Var = py5Var3.e;
                dy5 dy5Var2 = ey5Var.c;
                if (bitmapDrawable instanceof bi9) {
                    bi9 bi9Var = (bi9) bitmapDrawable;
                    Object obj7 = (Drawable) vx5Var.j(dy5Var2.d);
                    if (obj7 == null) {
                        vx5Var.p(dy5Var2.d, bi9Var);
                        obj3 = bi9Var;
                    } else {
                        bi9Var.y(false);
                        obj3 = obj7;
                    }
                    py5Var3.D(dy5Var2.d);
                    obj = dy5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof gn) {
                    gn gnVar = (gn) bitmapDrawable;
                    if (gnVar.r0) {
                        String str4 = dy5Var2.d;
                        ThreadLocal threadLocal = py5.I;
                        Object u = py5Var3.u(str4);
                        if (u == null) {
                            vx5Var.p(dy5Var2.d, gnVar);
                            obj2 = gnVar;
                        } else {
                            gnVar.u();
                            obj2 = u;
                        }
                        py5Var3.D(dy5Var2.d);
                        obj = dy5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (wz8.B(bitmapDrawable)) {
                    BitmapDrawable v = py5Var3.v(dy5Var2.d);
                    if (v == null) {
                        if (dy5Var2.d.endsWith("_f")) {
                            py5Var3.d.p(dy5Var2.d, bitmapDrawable);
                        } else {
                            if (!dy5Var2.d.endsWith("_isc") && !dy5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= cm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= cm.p * 80.0f) {
                                py5Var3.b.p(dy5Var2.d, bitmapDrawable);
                            } else if (!dy5Var2.d.endsWith("_nocache")) {
                                py5Var3.c.p(dy5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        cm.z2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        py5Var3.D(dy5Var2.d);
                        obj4 = dy5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                py5Var3.s.c(new dn4(ey5Var, obj4, obj, (byte) 25), dy5Var2.a ? 1L : 0L);
                return;
            case 19:
                ((oy5) obj6).d.v.remove((String) obj5);
                return;
            case 20:
                fz5 fz5Var = (fz5) obj6;
                Uri uri2 = (Uri) obj5;
                fz5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) fz5Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = fz5Var;
                        launchActivity.t0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    fz5Var.r(false, py5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 21:
                r46 r46Var2 = (r46) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        r46Var2.l1.put(Long.valueOf(r46Var2.k1.admin_id), (TLRPC.User) vector.objects.get(0));
                        r46Var2.M1.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                l46 l46Var = (l46) obj6;
                if (((TLRPC.TL_error) obj5) == null && (sh1Var = (r46Var = l46Var.a.c).c2) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = r46Var.k1;
                    ci1 ci1Var = sh1Var.a;
                    ArrayList arrayList4 = ci1Var.t0;
                    int size = arrayList4.size();
                    int i5 = ci1Var.I.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = ztc.h(ci1Var.getAccountInstance().a).n;
                    i = ((e) ci1Var).currentAccount;
                    if (new ug7(i, tL_channelAdminLogEvent, ci1Var.s0, ci1Var.r0, ci1Var.f, ci1Var.X, true).U != ed2.y) {
                        ci1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            ci1Var.H0.N = true;
                            zh1 zh1Var = ci1Var.I;
                            zh1Var.p(zh1Var.h, size2);
                            ci1Var.g1();
                        }
                        ci1Var.D0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                n7 n7Var = (n7) obj5;
                ((c56) obj6).q0(true);
                n7Var.requestFocus();
                cm.f3(new s46(n7Var, (byte) 1));
                return;
            case 24:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 25:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((xc2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 26:
                cm.g3(new m21((d96) obj6, (x71) obj5, (byte) 5), 150L);
                return;
            case 27:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
            case 28:
                LanguageSelectActivity languageSelectActivity2 = (LanguageSelectActivity) obj6;
                String str5 = (String) obj5;
                if (str5.trim().toLowerCase().length() == 0) {
                    cm.f3(new dg5(languageSelectActivity2, new ArrayList(), (byte) 27));
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList5 = new ArrayList();
                int size3 = languageSelectActivity2.h.size();
                for (int i7 = 0; i7 < size3; i7++) {
                    ln6 ln6Var = (ln6) languageSelectActivity2.h.get(i7);
                    if (ln6Var.a.toLowerCase().startsWith(str5) || ln6Var.b.toLowerCase().startsWith(str5)) {
                        arrayList5.add(ln6Var);
                    }
                }
                int size4 = languageSelectActivity2.f.size();
                while (i2 < size4) {
                    ln6 ln6Var2 = (ln6) languageSelectActivity2.f.get(i2);
                    if (ln6Var2.a.toLowerCase().startsWith(str5) || ln6Var2.b.toLowerCase().startsWith(str5)) {
                        arrayList5.add(ln6Var2);
                    }
                    i2++;
                }
                cm.f3(new dg5(languageSelectActivity2, arrayList5, (byte) 27));
                return;
            default:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) obj5;
                String str6 = LaunchActivity.G1;
                ep7.s1(launchActivity2.S).k4(tL_chatInviteJoinResultWebView.users, false);
                as0 b2 = as0.b(launchActivity2.S);
                long j = tL_chatInviteJoinResultWebView.bot_id;
                b2.c(j, j, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}
