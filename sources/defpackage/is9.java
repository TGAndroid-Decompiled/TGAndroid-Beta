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
public final class is9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public is9(Object obj, byte b) {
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
                ns9 ns9Var = (ns9) obj;
                int i2 = ns9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ce7.s1(i2).j4(groupcall.users, false);
                    ce7.s1(i2).c4(groupcall.chats, false);
                    if (ns9Var.P != null && !ns9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (fg3.n(groupcall.participants.get(i).peer) == ns9Var.b) {
                                    ns9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = ns9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = ns9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = ns9.J(tL_groupCallParticipantVideo);
                            ns9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, ns9Var.Q, fg3.n(ns9Var.y.peer));
                            gl.d3(new ep9(ns9Var, ns9Var.y.video.endpoint, (byte) 10));
                            return;
                        }
                        gl.d3(new hs9(ns9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gl.d3(new ep9((c4a) obj, tLObject, (byte) 24));
                return;
            case 2:
                gl.d3(new hp9((Object) ((gka) obj), tL_error, tLObject, (byte) 21));
                return;
            case 3:
                gl.d3(new x9a(tLObject, (ak9) obj, (byte) 27));
                return;
            case 4:
                gl.d3(new x9a((nza) obj, tLObject, (byte) 29));
                return;
            case 5:
                s2b s2bVar = (s2b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    rg7.a0(s2bVar.m1).k1(new ArrayList(Arrays.asList(s2bVar.F1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 6:
                gl.d3(new n6b((StickersActivity) obj, (byte) 1));
                return;
            case 7:
                gl.d3(new dva((i7b) obj, tL_error, tLObject, (byte) 11));
                return;
            case 8:
                gl.d3(new h0b((zv1) obj, tL_error, (byte) 7));
                return;
            case 9:
                gl.d3(new epa((acb) obj, (byte) 23));
                return;
            case 10:
                gl.d3(new h0b((g8b) obj, tLObject, (byte) 8));
                return;
            case 11:
                gl.d3(new h0b((h8b) obj, tLObject, (byte) 10));
                return;
            case 12:
                gl.d3(new h0b((rab) obj, tLObject, (byte) 26));
                return;
            case 13:
                gl.d3(new h0b((hbb) obj, tLObject, (byte) 27));
                return;
            case 14:
                rzb rzbVar = (rzb) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (rzbVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = sc6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = sc6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = sc6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (fd2.n0(chat)) {
                            arrayList.add(sc6.a0("InactiveChatSignature", null, 2131748957, sc6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (fd2.T(chat)) {
                            arrayList.add(sc6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(sc6.a0("InactiveChatSignature", null, 2131748957, sc6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    gl.d3(new nvb(rzbVar, arrayList, tL_messages_inactiveChats, (byte) 2));
                    return;
                }
                return;
            case 15:
                h1c h1cVar = (h1c) obj;
                if (tLObject != null) {
                    h1cVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    h1cVar.getClass();
                    return;
                }
            case 16:
                c4c c4cVar = (c4c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ce7.s1(c4cVar.e).Y3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        gl.e3(new pbb(c4cVar, updates, (byte) 23), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                gl.d3(new pbb((i6c) obj, tLObject, (byte) 26));
                return;
            case 18:
                s8c s8cVar = (s8c) obj;
                s8cVar.getClass();
                gl.d3(new nvb((byte) 6, s8cVar, tL_error, tLObject));
                return;
            case 19:
                int i4 = UndoView.j0;
                gl.d3(new n9c((UndoView) obj, tLObject, (byte) 4));
                return;
            case 20:
                pdc pdcVar = (pdc) obj;
                pdcVar.getClass();
                gl.d3(new n9c(pdcVar, tLObject, (byte) 6));
                return;
            case 21:
                tdc tdcVar = (tdc) obj;
                tdcVar.getClass();
                gl.d3(new n9c(tdcVar, tLObject, (byte) 7));
                return;
            case 22:
                gl.d3(new n9c((jec) obj, tLObject, (byte) 8));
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
                gl.d3(new snc(wallpapersListActivity, (byte) 18));
                return;
            case 26:
                yyc yycVar = (yyc) obj;
                if (tLObject != null) {
                    gl.d3(new ryc(yycVar, tLObject, (byte) 2));
                    return;
                }
                return;
            case 27:
                gl.d3(new ryc((m0d) obj, tLObject, (byte) 7));
                return;
            default:
                gl.d3(new ryc(tLObject, (g3d) obj, (byte) 18));
                return;
        }
    }
}
