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
public final class u2a implements RequestDelegate {
    public final byte a;
    public final Object b;

    public u2a(Object obj, byte b) {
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
                cm.f3(new es9((v2a) obj, tLObject, tL_error, (byte) 7));
                return;
            case 1:
                q6a q6aVar = (q6a) obj;
                int i2 = q6aVar.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ep7.s1(i2).k4(groupcall.users, false);
                    ep7.s1(i2).d4(groupcall.chats, false);
                    if (q6aVar.S != null && !q6aVar.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (gl3.n(groupcall.participants.get(i).peer) == q6aVar.b) {
                                    q6aVar.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = q6aVar.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = q6aVar.S;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = q6a.J(tL_groupCallParticipantVideo);
                            q6aVar.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, q6aVar.T, gl3.n(q6aVar.y.peer));
                            cm.f3(new ay9(q6aVar, q6aVar.y.video.endpoint, (byte) 14));
                            return;
                        }
                        cm.f3(new l6a(q6aVar, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                cm.f3(new ay9((mia) obj, tLObject, (byte) 28));
                return;
            case 3:
                cm.f3(new es9((zya) obj, tL_error, tLObject, (byte) 28));
                return;
            case 4:
                cm.f3(new gab(tLObject, (nx9) obj, (byte) 6));
                return;
            case 5:
                cm.f3(new gab((reb) obj, tLObject, (byte) 8));
                return;
            case 6:
                whb whbVar = (whb) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    sr7.a0(whbVar.l1).n1(new ArrayList(Arrays.asList(whbVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 7:
                cm.f3(new qlb((StickersActivity) obj, (byte) 1));
                return;
            case 8:
                cm.f3(new eza((lmb) obj, tL_error, tLObject, (byte) 19));
                return;
            case 9:
                cm.f3(new gab((ay1) obj, tL_error, (byte) 16));
                return;
            case 10:
                cm.f3(new ibb((frb) obj, (byte) 15));
                return;
            case 11:
                cm.f3(new gab((jnb) obj, tLObject, (byte) 17));
                return;
            case 12:
                cm.f3(new gab((knb) obj, tLObject, (byte) 19));
                return;
            case 13:
                cm.f3(new hob((aqb) obj, tLObject, (byte) 5));
                return;
            case 14:
                cm.f3(new hob((oqb) obj, tLObject, (byte) 6));
                return;
            case 15:
                ufc ufcVar = (ufc) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (ufcVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = on6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = on6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = on6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (dg2.n0(chat)) {
                            arrayList.add(on6.a0("InactiveChatSignature", null, 2131748896, on6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (dg2.T(chat)) {
                            arrayList.add(on6.a0("InactiveChannelSignature", null, 2131748897, G));
                        } else {
                            arrayList.add(on6.a0("InactiveChatSignature", null, 2131748896, on6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    cm.f3(new hsb(ufcVar, arrayList, tL_messages_inactiveChats, (byte) 10));
                    return;
                }
                return;
            case 16:
                khc khcVar = (khc) obj;
                if (tLObject != null) {
                    khcVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    khcVar.getClass();
                    return;
                }
            case 17:
                ekc ekcVar = (ekc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7.s1(ekcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        cm.g3(new nic(ekcVar, updates, (byte) 2), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                cm.f3(new nic((rmc) obj, tLObject, (byte) 6));
                return;
            case 19:
                dpc dpcVar = (dpc) obj;
                dpcVar.getClass();
                cm.f3(new hsb(dpcVar, tL_error, tLObject, (byte) 15));
                return;
            case 20:
                int i4 = UndoView.m0;
                cm.f3(new nic((UndoView) obj, tLObject, (byte) 14));
                return;
            case 21:
                cm.f3(new nic((vsc) obj, tLObject, (byte) 16));
                return;
            case 22:
                ztc ztcVar = (ztc) obj;
                ztcVar.getClass();
                cm.f3(new nic(ztcVar, tLObject, (byte) 17));
                return;
            case 23:
                duc ducVar = (duc) obj;
                ducVar.getClass();
                cm.f3(new nic(ducVar, tLObject, (byte) 18));
                return;
            case 24:
                cm.f3(new nic((tuc) obj, tLObject, (byte) 19));
                return;
            case 25:
                cm.f3(new hsb(tLObject, (yuc) obj, tL_error, (byte) 16));
                return;
            case 26:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                return;
            case 27:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                return;
            case 28:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                cm.f3(new m6d(wallpapersListActivity, (byte) 18));
                return;
            default:
                ohd ohdVar = (ohd) obj;
                if (tLObject != null) {
                    cm.f3(new mad(ohdVar, tLObject, (byte) 17));
                    return;
                }
                return;
        }
    }
}
