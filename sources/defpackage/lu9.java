package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;
public final class lu9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public lu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String G;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                am.f3(new ep9((mu9) obj, tLObject, tL_error, (byte) 2));
                return;
            case 1:
                tx9 tx9Var = (tx9) obj;
                int i = tx9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    li7.s1(i).k4(groupcall.users, false);
                    li7.s1(i).d4(groupcall.chats, false);
                    if (tx9Var.P != null && !tx9Var.w) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (fi3.n(groupcall.participants.get(i2).peer) == tx9Var.b) {
                                    tx9Var.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = tx9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = tx9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = tx9.J(tL_groupCallParticipantVideo);
                            tx9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, tx9Var.Q, fi3.n(tx9Var.y.peer));
                            am.f3(new nx9(tx9Var, tx9Var.y.video.endpoint, (byte) 0));
                            return;
                        }
                        am.f3(new mx9(tx9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                am.f3(new nx9((i9a) obj, tLObject, (byte) 14));
                return;
            case 3:
                am.f3(new ep9((rpa) obj, tL_error, tLObject, (byte) 23));
                return;
            case 4:
                am.f3(new zpa(tLObject, (ox9) obj, (byte) 20));
                return;
            case 5:
                am.f3(new zpa((f5b) obj, tLObject, (byte) 22));
                return;
            case 6:
                k8b k8bVar = (k8b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    zk7.a0(k8bVar.i1).l1(new ArrayList(Arrays.asList(k8bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 7:
                am.f3(new fcb((StickersActivity) obj, (byte) 1));
                return;
            case 8:
                am.f3(new j0b((adb) obj, tL_error, tLObject, (byte) 14));
                return;
            case 9:
                am.f3(new sdb((ex1) obj, tL_error, (byte) 0));
                return;
            case 10:
                am.f3(new lab((qhb) obj, (byte) 6));
                return;
            case 11:
                am.f3(new sdb((aeb) obj, tLObject, (byte) 1));
                return;
            case 12:
                am.f3(new sdb((beb) obj, tLObject, (byte) 3));
                return;
            case 13:
                am.f3(new sdb((kgb) obj, tLObject, (byte) 19));
                return;
            case 14:
                am.f3(new sdb((zgb) obj, tLObject, (byte) 20));
                return;
            case 15:
                j5c j5cVar = (j5c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (j5cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = jh6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = jh6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = jh6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (ve2.n0(chat)) {
                            arrayList.add(jh6.a0("InactiveChatSignature", null, 2131748941, jh6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (ve2.T(chat)) {
                            arrayList.add(jh6.a0("InactiveChannelSignature", null, 2131748942, G));
                        } else {
                            arrayList.add(jh6.a0("InactiveChatSignature", null, 2131748941, jh6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    am.f3(new ezb(j5cVar, arrayList, tL_messages_inactiveChats, (byte) 5));
                    return;
                }
                return;
            case 16:
                z6c z6cVar = (z6c) obj;
                if (tLObject != null) {
                    z6cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    z6cVar.getClass();
                    return;
                }
            case 17:
                r9c r9cVar = (r9c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    li7.s1(r9cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        am.g3(new nqb(r9cVar, updates, (byte) 16), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                am.f3(new nqb((xbc) obj, tLObject, (byte) 19));
                return;
            case 19:
                jec jecVar = (jec) obj;
                jecVar.getClass();
                am.f3(new ezb(jecVar, tL_error, tLObject, (byte) 9));
                return;
            case 20:
                int i4 = UndoView.j0;
                am.f3(new nqb((UndoView) obj, tLObject, (byte) 27));
                return;
            case 21:
                djc djcVar = (djc) obj;
                djcVar.getClass();
                am.f3(new nqb(djcVar, tLObject, (byte) 29));
                return;
            case 22:
                ijc ijcVar = (ijc) obj;
                ijcVar.getClass();
                am.f3(new hjc(ijcVar, tLObject, (byte) 0));
                return;
            case 23:
                am.f3(new hjc((yjc) obj, tLObject, (byte) 1));
                return;
            case 24:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                return;
            case 25:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                return;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                am.f3(new j2d(wallpapersListActivity, (byte) 3));
                return;
            case 27:
                z4d z4dVar = (z4d) obj;
                if (tLObject != null) {
                    am.f3(new xvc(z4dVar, tLObject, (byte) 25));
                    return;
                }
                return;
            case 28:
                am.f3(new m6d((n6d) obj, tLObject, (byte) 0));
                return;
            default:
                am.f3(new m6d(tLObject, (i9d) obj));
                return;
        }
    }
}
