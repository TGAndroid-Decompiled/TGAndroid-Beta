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
public final class su9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public su9(Object obj, byte b) {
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
                xu9 xu9Var = (xu9) obj;
                int i2 = xu9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    fg7.s1(i2).j4(groupcall.users, false);
                    fg7.s1(i2).c4(groupcall.chats, false);
                    if (xu9Var.P != null && !xu9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (bh3.n(groupcall.participants.get(i).peer) == xu9Var.b) {
                                    xu9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = xu9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = xu9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = xu9.J(tL_groupCallParticipantVideo);
                            xu9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, xu9Var.Q, bh3.n(xu9Var.y.peer));
                            gl.d3(new ko9(xu9Var, xu9Var.y.video.endpoint, (byte) 12));
                            return;
                        }
                        gl.d3(new ru9(xu9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gl.d3(new ko9((m6a) obj, tLObject, (byte) 26));
                return;
            case 2:
                gl.d3(new sr9((Object) ((sma) obj), tL_error, tLObject, (byte) 21));
                return;
            case 3:
                gl.d3(new vba(tLObject, (lm9) obj, (byte) 29));
                return;
            case 4:
                gl.d3(new w1b((a2b) obj, tLObject, (byte) 1));
                return;
            case 5:
                d5b d5bVar = (d5b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    vi7.a0(d5bVar.i1).k1(new ArrayList(Arrays.asList(d5bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 6:
                gl.d3(new z8b((StickersActivity) obj, (byte) 1));
                return;
            case 7:
                gl.d3(new qxa((u9b) obj, tL_error, tLObject, (byte) 11));
                return;
            case 8:
                gl.d3(new w1b((lw1) obj, tL_error, (byte) 9));
                return;
            case 9:
                gl.d3(new ona((keb) obj, (byte) 28));
                return;
            case 10:
                gl.d3(new w1b((sab) obj, tLObject, (byte) 10));
                return;
            case 11:
                gl.d3(new w1b((tab) obj, tLObject, (byte) 12));
                return;
            case 12:
                gl.d3(new w1b((ddb) obj, tLObject, (byte) 28));
                return;
            case 13:
                gl.d3(new w1b((tdb) obj, tLObject, (byte) 29));
                return;
            case 14:
                h2c h2cVar = (h2c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (h2cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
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
                    gl.d3(new byb(h2cVar, arrayList, tL_messages_inactiveChats, (byte) 2));
                    return;
                }
                return;
            case 15:
                x3c x3cVar = (x3c) obj;
                if (tLObject != null) {
                    x3cVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    x3cVar.getClass();
                    return;
                }
            case 16:
                q6c q6cVar = (q6c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(q6cVar.e).Y3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        gl.e3(new pdb(q6cVar, updates, (byte) 25), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                gl.d3(new pdb((w8c) obj, tLObject, (byte) 28));
                return;
            case 18:
                hbc hbcVar = (hbc) obj;
                hbcVar.getClass();
                gl.d3(new byb((byte) 6, hbcVar, tL_error, tLObject));
                return;
            case 19:
                int i4 = UndoView.j0;
                gl.d3(new j9c((UndoView) obj, tLObject, (byte) 6));
                return;
            case 20:
                dgc dgcVar = (dgc) obj;
                dgcVar.getClass();
                gl.d3(new j9c(dgcVar, tLObject, (byte) 8));
                return;
            case 21:
                hgc hgcVar = (hgc) obj;
                hgcVar.getClass();
                gl.d3(new j9c(hgcVar, tLObject, (byte) 9));
                return;
            case 22:
                gl.d3(new j9c((ygc) obj, tLObject, (byte) 10));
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
                gl.d3(new lpc(wallpapersListActivity, (byte) 25));
                return;
            case 26:
                t1d t1dVar = (t1d) obj;
                if (tLObject != null) {
                    gl.d3(new vyc(t1dVar, tLObject, (byte) 4));
                    return;
                }
                return;
            case 27:
                gl.d3(new vyc((i3d) obj, tLObject, (byte) 9));
                return;
            default:
                gl.d3(new vyc(tLObject, (d6d) obj, (byte) 20));
                return;
        }
    }
}
