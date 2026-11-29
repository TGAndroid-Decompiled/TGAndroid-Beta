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
public final class qs9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public qs9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String G;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                vs9 vs9Var = (vs9) obj;
                int i2 = vs9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ye7.t1(i2).k4(groupcall.users, false);
                    ye7.t1(i2).d4(groupcall.chats, false);
                    if (vs9Var.P != null && !vs9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (fh3.n(groupcall.participants.get(i).peer) == vs9Var.b) {
                                    vs9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = vs9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = vs9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = vs9.J(tL_groupCallParticipantVideo);
                            vs9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, vs9Var.Q, fh3.n(vs9Var.y.peer));
                            hm.c3(new op9(vs9Var, vs9Var.y.video.endpoint, (byte) 8));
                            return;
                        }
                        hm.c3(new ps9(vs9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                hm.c3(new op9((k4a) obj, tLObject, (byte) 22));
                return;
            case 2:
                hm.c3(new cu9((nka) obj, tL_error, tLObject, (byte) 15));
                return;
            case 3:
                hm.c3(new naa(tLObject, (kk9) obj, (byte) 25));
                return;
            case 4:
                hm.c3(new naa((vza) obj, tLObject, (byte) 27));
                return;
            case 5:
                y2b y2bVar = (y2b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    nh7.a0(y2bVar.m1).k1(new ArrayList(Arrays.asList(y2bVar.F1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 6:
                hm.c3(new u6b((StickersActivity) obj, (byte) 1));
                return;
            case 7:
                hm.c3(new kza((p7b) obj, tL_error, tLObject, (byte) 5));
                return;
            case 8:
                hm.c3(new e5b((xw1) obj, tL_error, (byte) 5));
                return;
            case 9:
                hm.c3(new mma((hcb) obj, (byte) 25));
                return;
            case 10:
                hm.c3(new e5b((n8b) obj, tLObject, (byte) 6));
                return;
            case 11:
                hm.c3(new e5b((o8b) obj, tLObject, (byte) 8));
                return;
            case 12:
                hm.c3(new e5b((zab) obj, tLObject, (byte) 24));
                return;
            case 13:
                hm.c3(new e5b((pbb) obj, tLObject, (byte) 25));
                return;
            case 14:
                b0c b0cVar = (b0c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (b0cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = nd6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = nd6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = nd6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (de2.n0(chat)) {
                            arrayList.add(nd6.a0("InactiveChatSignature", null, 2131748933, nd6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (de2.T(chat)) {
                            arrayList.add(nd6.a0("InactiveChannelSignature", null, 2131748934, G));
                        } else {
                            arrayList.add(nd6.a0("InactiveChatSignature", null, 2131748933, nd6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    hm.c3(new kza(b0cVar, arrayList, tL_messages_inactiveChats, (byte) 26));
                    return;
                }
                return;
            case 15:
                s1c s1cVar = (s1c) obj;
                if (tLObject != null) {
                    s1cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    s1cVar.getClass();
                    return;
                }
            case 16:
                m4c m4cVar = (m4c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ye7.t1(m4cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        hm.d3(new wbb(m4cVar, updates, (byte) 21), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                hm.c3(new wbb((s6c) obj, tLObject, (byte) 24));
                return;
            case 18:
                d9c d9cVar = (d9c) obj;
                d9cVar.getClass();
                hm.c3(new c9c(d9cVar, tL_error, tLObject, (byte) 0));
                return;
            case 19:
                int i4 = UndoView.j0;
                hm.c3(new mac((UndoView) obj, tLObject, (byte) 2));
                return;
            case 20:
                aec aecVar = (aec) obj;
                aecVar.getClass();
                hm.c3(new mac(aecVar, tLObject, (byte) 4));
                return;
            case 21:
                eec eecVar = (eec) obj;
                eecVar.getClass();
                hm.c3(new mac(eecVar, tLObject, (byte) 5));
                return;
            case 22:
                hm.c3(new mac((uec) obj, tLObject, (byte) 6));
                return;
            case 23:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                return;
            case 24:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                return;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                hm.c3(new boc(wallpapersListActivity, (byte) 20));
                return;
            case 26:
                izc izcVar = (izc) obj;
                if (tLObject != null) {
                    hm.c3(new hzc(izcVar, tLObject, (byte) 0));
                    return;
                }
                return;
            case 27:
                hm.c3(new hzc((x0d) obj, tLObject, (byte) 5));
                return;
            default:
                hm.c3(new hzc(tLObject, (q3d) obj));
                return;
        }
    }
}
