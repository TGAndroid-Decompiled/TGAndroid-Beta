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
public final class ou9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public ou9(Object obj, byte b) {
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
                tu9 tu9Var = (tu9) obj;
                int i2 = tu9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    fg7.s1(i2).j4(groupcall.users, false);
                    fg7.s1(i2).c4(groupcall.chats, false);
                    if (tu9Var.P != null && !tu9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (bh3.n(groupcall.participants.get(i).peer) == tu9Var.b) {
                                    tu9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = tu9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = tu9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = tu9.J(tL_groupCallParticipantVideo);
                            tu9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, tu9Var.Q, bh3.n(tu9Var.y.peer));
                            gl.d3(new fq9(tu9Var, tu9Var.y.video.endpoint, (byte) 11));
                            return;
                        }
                        gl.d3(new nu9(tu9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gl.d3(new fq9((i6a) obj, tLObject, (byte) 25));
                return;
            case 2:
                gl.d3(new ls9((pma) obj, tL_error, tLObject, (byte) 20));
                return;
            case 3:
                gl.d3(new yba(tLObject, (hm9) obj, (byte) 28));
                return;
            case 4:
                gl.d3(new v1b((w1b) obj, tLObject, (byte) 0));
                return;
            case 5:
                z4b z4bVar = (z4b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ui7.a0(z4bVar.i1).k1(new ArrayList(Arrays.asList(z4bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 6:
                gl.d3(new v8b((StickersActivity) obj, (byte) 1));
                return;
            case 7:
                gl.d3(new mxa((q9b) obj, tL_error, tLObject, (byte) 10));
                return;
            case 8:
                gl.d3(new v1b((lw1) obj, tL_error, (byte) 8));
                return;
            case 9:
                gl.d3(new lna((geb) obj, (byte) 28));
                return;
            case 10:
                gl.d3(new v1b((oab) obj, tLObject, (byte) 9));
                return;
            case 11:
                gl.d3(new v1b((pab) obj, tLObject, (byte) 11));
                return;
            case 12:
                gl.d3(new v1b((zcb) obj, tLObject, (byte) 27));
                return;
            case 13:
                gl.d3(new v1b((odb) obj, tLObject, (byte) 28));
                return;
            case 14:
                c2c c2cVar = (c2c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (c2cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = ue6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = ue6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = ue6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (ae2.n0(chat)) {
                            arrayList.add(ue6.a0("InactiveChatSignature", null, 2131748957, ue6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (ae2.T(chat)) {
                            arrayList.add(ue6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(ue6.a0("InactiveChatSignature", null, 2131748957, ue6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    gl.d3(new gyb(c2cVar, arrayList, tL_messages_inactiveChats, (byte) 1));
                    return;
                }
                return;
            case 15:
                s3c s3cVar = (s3c) obj;
                if (tLObject != null) {
                    s3cVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    s3cVar.getClass();
                    return;
                }
            case 16:
                l6c l6cVar = (l6c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(l6cVar.e).Y3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        gl.e3(new pdb(l6cVar, updates, (byte) 24), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                gl.d3(new pdb((r8c) obj, tLObject, (byte) 27));
                return;
            case 18:
                bbc bbcVar = (bbc) obj;
                bbcVar.getClass();
                gl.d3(new gyb(bbcVar, tL_error, tLObject, (byte) 5));
                return;
            case 19:
                int i4 = UndoView.j0;
                gl.d3(new ubc((UndoView) obj, tLObject, (byte) 5));
                return;
            case 20:
                yfc yfcVar = (yfc) obj;
                yfcVar.getClass();
                gl.d3(new ubc(yfcVar, tLObject, (byte) 7));
                return;
            case 21:
                cgc cgcVar = (cgc) obj;
                cgcVar.getClass();
                gl.d3(new ubc(cgcVar, tLObject, (byte) 8));
                return;
            case 22:
                gl.d3(new ubc((sgc) obj, tLObject, (byte) 9));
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
                gl.d3(new gpc(wallpapersListActivity, (byte) 24));
                return;
            case 26:
                p1d p1dVar = (p1d) obj;
                if (tLObject != null) {
                    gl.d3(new uzc(p1dVar, tLObject, (byte) 3));
                    return;
                }
                return;
            case 27:
                gl.d3(new uzc((e3d) obj, tLObject, (byte) 8));
                return;
            default:
                gl.d3(new uzc(tLObject, (z5d) obj, (byte) 19));
                return;
        }
    }
}
