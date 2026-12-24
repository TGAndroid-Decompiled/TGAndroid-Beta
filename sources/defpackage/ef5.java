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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_searchEmojiStickerSets;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ef5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ef5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        String str;
        TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets;
        Object obj;
        Object obj2;
        Object obj3;
        a66 a66Var;
        qi1 qi1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((lf5) obj6).k((TL_wallet.walletStakingInfo) obj5);
                return;
            case 1:
                pq7.v1(((fh5) obj6).a).d4((TLRPC.Updates) obj5, false);
                return;
            case 2:
                sh5 sh5Var = (sh5) obj6;
                xy7 xy7Var = (xy7) obj5;
                if (!sh5Var.e) {
                    xy7Var.f0 = true;
                    Runnable runnable = sh5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((yl5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((ym5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((ym5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    gh2 gh2Var = (gh2) arrayList.get(i2);
                    if (gh2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, gh2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(gh2Var.a, gh2Var.b);
                    }
                    i2++;
                }
                return;
            case 4:
                yl5 yl5Var = (yl5) obj6;
                j38.f(yl5Var.m1.a).k(78, 6, ((TLRPC.TL_error) obj5).text);
                yl5Var.dismiss();
                return;
            case 5:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                return;
            case 6:
                ym5 ym5Var = (ym5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = ym5Var.J.h;
                gh2 gh2Var2 = ym5Var.x;
                boolean z = gh2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = gh2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 7:
                ym5 ym5Var2 = (ym5) obj5;
                ((zn5) obj6).getClass();
                ym5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new wm5(ym5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 8:
                ((yp5) obj6).n0((TLRPC.TL_error) obj5);
                return;
            case 9:
                TLObject tLObject = (TLObject) obj5;
                yp5 yp5Var = ((up5) obj6).a.h;
                if (tLObject != null) {
                    yp5Var.p0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    yp5Var.p0(null);
                    return;
                }
            case 10:
                up5 up5Var = (up5) obj6;
                String str2 = (String) obj5;
                vp5 vp5Var = up5Var.a;
                vp5Var.e = str2;
                TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str2;
                vp5Var.c = vp5Var.h.getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new q34(up5Var, str2, (byte) 11), 66);
                return;
            case 11:
                xp5 xp5Var = (xp5) obj6;
                String str3 = (String) obj5;
                xp5Var.h = str3;
                yp5 yp5Var2 = xp5Var.r;
                if (yp5Var2.R) {
                    TLMethod_messages_searchEmojiStickerSets tLMethod_messages_searchEmojiStickerSets = new TLMethod_messages_searchEmojiStickerSets();
                    tLMethod_messages_searchEmojiStickerSets.q = str3;
                    tLMethod_messages_searchStickerSets = tLMethod_messages_searchEmojiStickerSets;
                } else {
                    TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets2 = new TLMethod_messages_searchStickerSets();
                    tLMethod_messages_searchStickerSets2.q = str3;
                    tLMethod_messages_searchStickerSets = tLMethod_messages_searchStickerSets2;
                }
                xp5Var.n = yp5Var2.getConnectionsManager().sendRequest(tLMethod_messages_searchStickerSets, new zi5(xp5Var, str3, str3, (byte) 1), 66);
                return;
            case 12:
                zs5 zs5Var = (zs5) ((cp0) obj6).c;
                ArrayList arrayList3 = zs5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                zs5Var.n = false;
                za zaVar = zs5Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            case 13:
                ft5 ft5Var = (ft5) obj6;
                alf.q(ft5Var.k);
                ft5Var.i.remove((String) obj5);
                if (ft5Var.m != null) {
                    ft5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 14:
                lo4 lo4Var = ((gu5) obj6).c;
                Uri uri = ((gt5) obj5).y;
                gh3 gh3Var = (gh3) ((ht5) lo4Var.b).b.d.get(uri);
                if (gh3Var != null) {
                    gh3Var.e(uri, true);
                    return;
                }
                return;
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((uy5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 16:
                cn.g3(new ef5(((wz5) obj6).h(), (Runnable) obj5, (byte) 17));
                return;
            case 17:
                Runnable runnable2 = (Runnable) obj5;
                ok4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                wz5 wz5Var = (wz5) obj6;
                wz5Var.B.add((nz5) obj5);
                cn.g3(new jk4(wz5Var, (Object) null, 0, (byte) 4));
                return;
            case 19:
                jz5 jz5Var = (jz5) obj6;
                kz5 kz5Var = jz5Var.a;
                wz5 wz5Var2 = jz5Var.e;
                rz5 rz5Var = new rz5(wz5Var2, kz5Var, (String) obj5);
                kz5Var.t = rz5Var;
                wz5Var2.n.add(rz5Var);
                wz5Var2.R(false);
                return;
            case 20:
                lz5 lz5Var = (lz5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                wz5 wz5Var3 = lz5Var.e;
                cz5 cz5Var = wz5Var3.e;
                kz5 kz5Var2 = lz5Var.c;
                if (bitmapDrawable instanceof vj9) {
                    vj9 vj9Var = (vj9) bitmapDrawable;
                    Object obj7 = (Drawable) cz5Var.j(kz5Var2.d);
                    if (obj7 == null) {
                        cz5Var.p(kz5Var2.d, vj9Var);
                        obj3 = vj9Var;
                    } else {
                        vj9Var.y(false);
                        obj3 = obj7;
                    }
                    wz5Var3.D(kz5Var2.d);
                    obj = kz5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof ho) {
                    ho hoVar = (ho) bitmapDrawable;
                    if (hoVar.r0) {
                        String str4 = kz5Var2.d;
                        ThreadLocal threadLocal = wz5.I;
                        Object u = wz5Var3.u(str4);
                        if (u == null) {
                            cz5Var.p(kz5Var2.d, hoVar);
                            obj2 = hoVar;
                        } else {
                            hoVar.u();
                            obj2 = u;
                        }
                        wz5Var3.D(kz5Var2.d);
                        obj = kz5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (j19.B(bitmapDrawable)) {
                    BitmapDrawable v = wz5Var3.v(kz5Var2.d);
                    if (v == null) {
                        if (kz5Var2.d.endsWith("_f")) {
                            wz5Var3.d.p(kz5Var2.d, bitmapDrawable);
                        } else {
                            if (!kz5Var2.d.endsWith("_isc") && !kz5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= cn.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= cn.p * 80.0f) {
                                wz5Var3.b.p(kz5Var2.d, bitmapDrawable);
                            } else if (!kz5Var2.d.endsWith("_nocache")) {
                                wz5Var3.c.p(kz5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        cn.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        wz5Var3.D(kz5Var2.d);
                        obj4 = kz5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                wz5Var3.s.c(new qn4(lz5Var, obj4, obj, (byte) 27), kz5Var2.a ? 1L : 0L);
                return;
            case 21:
                ((vz5) obj6).d.v.remove((String) obj5);
                return;
            case 22:
                m06 m06Var = (m06) obj6;
                Uri uri2 = (Uri) obj5;
                m06Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) m06Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = m06Var;
                        launchActivity.u0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    m06Var.r(false, wz5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 23:
                a66 a66Var2 = (a66) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        a66Var2.l1.put(Long.valueOf(a66Var2.k1.admin_id), (TLRPC.User) vector.objects.get(0));
                        a66Var2.M1.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                u56 u56Var = (u56) obj6;
                if (((TLRPC.TL_error) obj5) == null && (qi1Var = (a66Var = u56Var.a.c).c2) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = a66Var.k1;
                    aj1 aj1Var = qi1Var.a;
                    ArrayList arrayList4 = aj1Var.t0;
                    int size = arrayList4.size();
                    int i5 = aj1Var.I.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = hwc.h(aj1Var.getAccountInstance().a).n;
                    i = ((e) aj1Var).currentAccount;
                    if (new fi7(i, tL_channelAdminLogEvent, aj1Var.s0, aj1Var.r0, aj1Var.f, aj1Var.X, true).U != fe2.y) {
                        aj1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            aj1Var.H0.N = true;
                            xi1 xi1Var = aj1Var.I;
                            xi1Var.p(xi1Var.h, size2);
                            aj1Var.g1();
                        }
                        aj1Var.D0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                n7 n7Var = (n7) obj5;
                ((k66) obj6).r0(true);
                n7Var.requestFocus();
                cn.g3(new b66(n7Var, (byte) 1));
                return;
            case 26:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 27:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((yd2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 28:
                cn.h3(new h31((la6) obj6, (x81) obj5, (byte) 6), 150L);
                return;
            default:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
        }
    }
}
