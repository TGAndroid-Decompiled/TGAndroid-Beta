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
public final class ru9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public ru9(Object obj, byte b) {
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
                wu9 wu9Var = (wu9) obj;
                int i2 = wu9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    fg7.s1(i2).j4(groupcall.users, false);
                    fg7.s1(i2).c4(groupcall.chats, false);
                    if (wu9Var.P != null && !wu9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (bh3.n(groupcall.participants.get(i).peer) == wu9Var.b) {
                                    wu9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = wu9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = wu9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = wu9.J(tL_groupCallParticipantVideo);
                            wu9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, wu9Var.Q, bh3.n(wu9Var.y.peer));
                            gl.d3(new iq9(wu9Var, wu9Var.y.video.endpoint, (byte) 11));
                            return;
                        }
                        gl.d3(new qu9(wu9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gl.d3(new iq9((l6a) obj, tLObject, (byte) 25));
                return;
            case 2:
                gl.d3(new os9((sma) obj, tL_error, tLObject, (byte) 20));
                return;
            case 3:
                gl.d3(new bca(tLObject, (km9) obj, (byte) 28));
                return;
            case 4:
                gl.d3(new y1b((z1b) obj, tLObject, (byte) 0));
                return;
            case 5:
                c5b c5bVar = (c5b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    vi7.a0(c5bVar.i1).k1(new ArrayList(Arrays.asList(c5bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 6:
                gl.d3(new y8b((StickersActivity) obj, (byte) 1));
                return;
            case 7:
                gl.d3(new pxa((t9b) obj, tL_error, tLObject, (byte) 10));
                return;
            case 8:
                gl.d3(new y1b((lw1) obj, tL_error, (byte) 8));
                return;
            case 9:
                gl.d3(new hoa((jeb) obj, (byte) 26));
                return;
            case 10:
                gl.d3(new y1b((rab) obj, tLObject, (byte) 9));
                return;
            case 11:
                gl.d3(new y1b((sab) obj, tLObject, (byte) 11));
                return;
            case 12:
                gl.d3(new y1b((cdb) obj, tLObject, (byte) 27));
                return;
            case 13:
                gl.d3(new y1b((rdb) obj, tLObject, (byte) 28));
                return;
            case 14:
                f2c f2cVar = (f2c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (f2cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = ve6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = ve6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = ve6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (ae2.n0(chat)) {
                            arrayList.add(ve6.a0("InactiveChatSignature", null, 2131748957, ve6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (ae2.T(chat)) {
                            arrayList.add(ve6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(ve6.a0("InactiveChatSignature", null, 2131748957, ve6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    gl.d3(new jyb(f2cVar, arrayList, tL_messages_inactiveChats, (byte) 1));
                    return;
                }
                return;
            case 15:
                v3c v3cVar = (v3c) obj;
                if (tLObject != null) {
                    v3cVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    v3cVar.getClass();
                    return;
                }
            case 16:
                o6c o6cVar = (o6c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(o6cVar.e).Y3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        gl.e3(new sdb(o6cVar, updates, (byte) 24), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                gl.d3(new sdb((u8c) obj, tLObject, (byte) 27));
                return;
            case 18:
                ebc ebcVar = (ebc) obj;
                ebcVar.getClass();
                gl.d3(new jyb(ebcVar, tL_error, tLObject, (byte) 5));
                return;
            case 19:
                int i4 = UndoView.j0;
                gl.d3(new xbc((UndoView) obj, tLObject, (byte) 5));
                return;
            case 20:
                bgc bgcVar = (bgc) obj;
                bgcVar.getClass();
                gl.d3(new xbc(bgcVar, tLObject, (byte) 7));
                return;
            case 21:
                fgc fgcVar = (fgc) obj;
                fgcVar.getClass();
                gl.d3(new xbc(fgcVar, tLObject, (byte) 8));
                return;
            case 22:
                gl.d3(new xbc((vgc) obj, tLObject, (byte) 9));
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
                gl.d3(new kpc(wallpapersListActivity, (byte) 23));
                return;
            case 26:
                s1d s1dVar = (s1d) obj;
                if (tLObject != null) {
                    gl.d3(new xzc(s1dVar, tLObject, (byte) 3));
                    return;
                }
                return;
            case 27:
                gl.d3(new xzc((h3d) obj, tLObject, (byte) 8));
                return;
            default:
                gl.d3(new xzc(tLObject, (c6d) obj, (byte) 19));
                return;
        }
    }
}
