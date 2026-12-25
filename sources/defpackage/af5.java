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
public final class af5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public af5(Object obj, Object obj2, byte b) {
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
        x56 x56Var;
        oi1 oi1Var;
        int i;
        byte b = this.a;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((hf5) obj6).k((TL_wallet.walletStakingInfo) obj5);
                return;
            case 1:
                cq7.w1(((bh5) obj6).a).e4((TLRPC.Updates) obj5, false);
                return;
            case 2:
                oh5 oh5Var = (oh5) obj6;
                jy7 jy7Var = (jy7) obj5;
                if (!oh5Var.e) {
                    jy7Var.f0 = true;
                    Runnable runnable = oh5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((ul5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((um5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((um5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    eh2 eh2Var = (eh2) arrayList.get(i2);
                    if (eh2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, eh2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(eh2Var.a, eh2Var.b);
                    }
                    i2++;
                }
                return;
            case 4:
                ul5 ul5Var = (ul5) obj6;
                v28.f(ul5Var.m1.a).k(78, 6, ((TLRPC.TL_error) obj5).text);
                ul5Var.dismiss();
                return;
            case 5:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                return;
            case 6:
                um5 um5Var = (um5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = um5Var.J.h;
                eh2 eh2Var2 = um5Var.x;
                boolean z = eh2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = eh2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 7:
                um5 um5Var2 = (um5) obj5;
                ((vn5) obj6).getClass();
                um5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new sm5(um5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 8:
                ((up5) obj6).n0((TLRPC.TL_error) obj5);
                return;
            case 9:
                TLObject tLObject = (TLObject) obj5;
                up5 up5Var = ((qp5) obj6).a.h;
                if (tLObject != null) {
                    up5Var.p0((TLRPC.TL_messages_stickerSet) tLObject);
                    return;
                } else {
                    up5Var.p0(null);
                    return;
                }
            case 10:
                qp5 qp5Var = (qp5) obj6;
                String str2 = (String) obj5;
                rp5 rp5Var = qp5Var.a;
                rp5Var.e = str2;
                TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str2;
                rp5Var.c = rp5Var.h.getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new o34(qp5Var, str2, (byte) 11), 66);
                return;
            case 11:
                tp5 tp5Var = (tp5) obj6;
                String str3 = (String) obj5;
                tp5Var.h = str3;
                up5 up5Var2 = tp5Var.r;
                if (up5Var2.R) {
                    TLMethod_messages_searchEmojiStickerSets tLMethod_messages_searchEmojiStickerSets = new TLMethod_messages_searchEmojiStickerSets();
                    tLMethod_messages_searchEmojiStickerSets.q = str3;
                    tLMethod_messages_searchStickerSets = tLMethod_messages_searchEmojiStickerSets;
                } else {
                    TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets2 = new TLMethod_messages_searchStickerSets();
                    tLMethod_messages_searchStickerSets2.q = str3;
                    tLMethod_messages_searchStickerSets = tLMethod_messages_searchStickerSets2;
                }
                tp5Var.n = up5Var2.getConnectionsManager().sendRequest(tLMethod_messages_searchStickerSets, new vi5(tp5Var, str3, str3, (byte) 1), 66);
                return;
            case 12:
                vs5 vs5Var = (vs5) ((bp0) obj6).c;
                ArrayList arrayList3 = vs5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                vs5Var.n = false;
                za zaVar = vs5Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            case 13:
                bt5 bt5Var = (bt5) obj6;
                tjf.q(bt5Var.k);
                bt5Var.i.remove((String) obj5);
                if (bt5Var.m != null) {
                    bt5Var.e(-9223372036854775807L);
                    return;
                }
                return;
            case 14:
                jo4 jo4Var = ((cu5) obj6).c;
                Uri uri = ((ct5) obj5).y;
                eh3 eh3Var = (eh3) ((dt5) jo4Var.b).b.d.get(uri);
                if (eh3Var != null) {
                    eh3Var.e(uri, true);
                    return;
                }
                return;
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((qy5) obj6).a());
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 16:
                cn.g3(new af5(((sz5) obj6).h(), (Runnable) obj5, (byte) 17));
                return;
            case 17:
                Runnable runnable2 = (Runnable) obj5;
                mk4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                sz5 sz5Var = (sz5) obj6;
                sz5Var.B.add((jz5) obj5);
                cn.g3(new hk4(sz5Var, (Object) null, 0, (byte) 4));
                return;
            case 19:
                fz5 fz5Var = (fz5) obj6;
                gz5 gz5Var = fz5Var.a;
                sz5 sz5Var2 = fz5Var.e;
                nz5 nz5Var = new nz5(sz5Var2, gz5Var, (String) obj5);
                gz5Var.t = nz5Var;
                sz5Var2.n.add(nz5Var);
                sz5Var2.R(false);
                return;
            case 20:
                hz5 hz5Var = (hz5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                sz5 sz5Var3 = hz5Var.e;
                yy5 yy5Var = sz5Var3.e;
                gz5 gz5Var2 = hz5Var.c;
                if (bitmapDrawable instanceof vi9) {
                    vi9 vi9Var = (vi9) bitmapDrawable;
                    Object obj7 = (Drawable) yy5Var.j(gz5Var2.d);
                    if (obj7 == null) {
                        yy5Var.p(gz5Var2.d, vi9Var);
                        obj3 = vi9Var;
                    } else {
                        vi9Var.y(false);
                        obj3 = obj7;
                    }
                    sz5Var3.D(gz5Var2.d);
                    obj = gz5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof ho) {
                    ho hoVar = (ho) bitmapDrawable;
                    if (hoVar.r0) {
                        String str4 = gz5Var2.d;
                        ThreadLocal threadLocal = sz5.I;
                        Object u = sz5Var3.u(str4);
                        if (u == null) {
                            yy5Var.p(gz5Var2.d, hoVar);
                            obj2 = hoVar;
                        } else {
                            hoVar.u();
                            obj2 = u;
                        }
                        sz5Var3.D(gz5Var2.d);
                        obj = gz5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (k09.B(bitmapDrawable)) {
                    BitmapDrawable v = sz5Var3.v(gz5Var2.d);
                    if (v == null) {
                        if (gz5Var2.d.endsWith("_f")) {
                            sz5Var3.d.p(gz5Var2.d, bitmapDrawable);
                        } else {
                            if (!gz5Var2.d.endsWith("_isc") && !gz5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= cn.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= cn.p * 80.0f) {
                                sz5Var3.b.p(gz5Var2.d, bitmapDrawable);
                            } else if (!gz5Var2.d.endsWith("_nocache")) {
                                sz5Var3.c.p(gz5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        cn.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        sz5Var3.D(gz5Var2.d);
                        obj4 = gz5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                sz5Var3.s.c(new on4(hz5Var, obj4, obj, (byte) 27), gz5Var2.a ? 1L : 0L);
                return;
            case 21:
                ((rz5) obj6).d.v.remove((String) obj5);
                return;
            case 22:
                i06 i06Var = (i06) obj6;
                Uri uri2 = (Uri) obj5;
                i06Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) i06Var.a.getParentActivity();
                    if (launchActivity != 0) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ?? eVar = new e(bundle);
                        eVar.e = false;
                        eVar.f = false;
                        eVar.c = i06Var;
                        launchActivity.u0(eVar);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    i06Var.r(false, sz5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
            case 23:
                x56 x56Var2 = (x56) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        x56Var2.l1.put(Long.valueOf(x56Var2.k1.admin_id), (TLRPC.User) vector.objects.get(0));
                        x56Var2.M1.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                r56 r56Var = (r56) obj6;
                if (((TLRPC.TL_error) obj5) == null && (oi1Var = (x56Var = r56Var.a.c).c2) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = x56Var.k1;
                    yi1 yi1Var = oi1Var.a;
                    ArrayList arrayList4 = yi1Var.t0;
                    int size = arrayList4.size();
                    int i5 = yi1Var.I.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = yuc.h(yi1Var.getAccountInstance().a).n;
                    i = ((e) yi1Var).currentAccount;
                    if (new qh7(i, tL_channelAdminLogEvent, yi1Var.s0, yi1Var.r0, yi1Var.f, yi1Var.X, true).U != ee2.y) {
                        yi1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            yi1Var.H0.N = true;
                            vi1 vi1Var = yi1Var.I;
                            vi1Var.p(vi1Var.h, size2);
                            yi1Var.g1();
                        }
                        yi1Var.D0.remove(tL_chatInviteExported.link);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                n7 n7Var = (n7) obj5;
                ((h66) obj6).r0(true);
                n7Var.requestFocus();
                cn.g3(new y56(n7Var, (byte) 1));
                return;
            case 26:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                return;
            case 27:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((xd2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                return;
            case 28:
                cn.h3(new f31((ia6) obj6, (v81) obj5, (byte) 6), 150L);
                return;
            default:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                return;
        }
    }
}
