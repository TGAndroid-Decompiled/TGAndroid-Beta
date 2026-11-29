package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;
public final class k97 implements RequestDelegate {
    public final byte a;
    public final ye7 b;

    public k97(ye7 ye7Var, byte b) {
        this.a = b;
        this.b = ye7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.x2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    ye7Var.y2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    ye7Var.y2 = tL_help_termsOfServiceUpdate.expires;
                    hm.c3(new mp6(ye7Var, tL_help_termsOfServiceUpdate, (byte) 28));
                } else {
                    ye7Var.y2 = ye7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                ye7Var.X3.edit().putInt("nextTosCheckTime", ye7Var.y2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ye7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    TLRPC.User Y1 = ye7Var.Y1(Long.valueOf(ye7Var.getUserConfig().e()));
                    if (Y1 == null) {
                        Y1 = ye7Var.getUserConfig().f();
                        ye7Var.j4(Y1, true, false);
                    } else {
                        ye7Var.getUserConfig().v(Y1);
                    }
                    if (Y1 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize w = ad4.w(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize w2 = ad4.w(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        Y1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (w != null) {
                            tL_userProfilePhoto.photo_small = w.location;
                        }
                        if (w2 != null) {
                            tL_userProfilePhoto.photo_big = w2.location;
                        }
                        ye7Var.V0(Y1.id).f();
                        ye7Var.V0(Y1.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Y1);
                        ye7Var.getMessagesStorage().n1(arrayList2, null, false, true);
                        hm.c3(new oa7(ye7Var, (byte) 10));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ye7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i2));
                        }
                    }
                    ye7Var.getMessagesController().k4(arrayList4, false);
                    return;
                }
                return;
            case 4:
                ye7Var.getClass();
                if (tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    hm.c3(new fa7(ye7Var, tLObject, (byte) 2));
                    return;
                }
                return;
            case 6:
                ye7Var.getClass();
                if (tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 7:
                hm.c3(new fa7(ye7Var, tLObject, (byte) 3));
                return;
            case 8:
                if (tL_error == null) {
                    ye7Var.C2 = System.currentTimeMillis();
                    ye7Var.F2 = false;
                    ye7Var.E2 = (byte) 0;
                } else {
                    long j = ye7Var.C2;
                    if (j != 0) {
                        ye7Var.C2 = j + 5000;
                    }
                }
                ye7Var.D2 = 0;
                return;
            case 9:
                if (tL_error == null) {
                    ye7Var.F2 = true;
                } else {
                    long j2 = ye7Var.C2;
                    if (j2 != 0) {
                        ye7Var.C2 = j2 + 5000;
                    }
                }
                ye7Var.D2 = 0;
                return;
            case 10:
                ye7Var.getClass();
                if (tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new tc7(ye7Var, (byte) 6));
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new tc7(ye7Var, (byte) 5));
                    return;
                }
                return;
            case 12:
                hm.c3(new fa7(ye7Var, tLObject, (byte) 4));
                return;
            case 13:
                hm.c3(new fa7(ye7Var, tLObject, (byte) 0));
                return;
            case 14:
                ye7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ye7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    return;
                }
                return;
            case 15:
                ye7Var.getClass();
                if (tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new tc7(ye7Var, (byte) 3));
                    return;
                }
                return;
            case 16:
                hm.c3(new fa7(ye7Var, tLObject, (byte) 5));
                return;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(i));
                        i++;
                    }
                    nh7 messagesStorage = ye7Var.getMessagesStorage();
                    messagesStorage.a.c(new kf7(messagesStorage, arrayList5, new oa7(ye7Var, (byte) 2), (byte) 6));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = ye7Var.n4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = ye7Var.Y3.edit();
                        ye7Var.n4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        hm.c3(new oa7(ye7Var, (byte) 3));
                    }
                    nh7 messagesStorage2 = ye7Var.getMessagesStorage();
                    messagesStorage2.a.c(new kf7(messagesStorage2, tL_messages_dialogFilters.filters, new oa7(ye7Var, (byte) 4), (byte) 6));
                    return;
                } else {
                    hm.c3(new oa7(ye7Var, (byte) 5));
                    return;
                }
            case 18:
                ye7Var.getConnectionsManager().cleanup(false);
                hm.c3(new ga7(tLObject, (byte) 0));
                return;
            case 19:
                ye7Var.getClass();
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 20:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            ye7 ye7Var2 = ye7Var;
                            switch (b2) {
                                case 0:
                                    ye7Var2.S4 = false;
                                    ye7Var2.F3 = pe7.c(0, tL_help_peerColors2);
                                    ye7Var2.Y3.edit().putString("peerColors", ye7Var2.F3.toString()).apply();
                                    return;
                                default:
                                    ye7Var2.T4 = false;
                                    ye7Var2.G3 = pe7.c(1, tL_help_peerColors2);
                                    ye7Var2.Y3.edit().putString("profilePeerColors", ye7Var2.G3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 21:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors2 = (TLRPC.TL_help_peerColors) tLObject;
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            ye7 ye7Var2 = ye7Var;
                            switch (b2) {
                                case 0:
                                    ye7Var2.S4 = false;
                                    ye7Var2.F3 = pe7.c(0, tL_help_peerColors22);
                                    ye7Var2.Y3.edit().putString("peerColors", ye7Var2.F3.toString()).apply();
                                    return;
                                default:
                                    ye7Var2.T4 = false;
                                    ye7Var2.G3 = pe7.c(1, tL_help_peerColors22);
                                    ye7Var2.Y3.edit().putString("profilePeerColors", ye7Var2.G3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 22:
                ye7Var.a2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    ye7Var.getMessagesStorage().J1(tL_updates_state.date);
                    ye7Var.getMessagesStorage().K1(tL_updates_state.pts);
                    ye7Var.getMessagesStorage().M1(tL_updates_state.seq);
                    ye7Var.getMessagesStorage().L1(tL_updates_state.qts);
                    while (i < 3) {
                        ye7Var.a4(i, 2);
                        i++;
                    }
                    nh7 messagesStorage3 = ye7Var.getMessagesStorage();
                    nh7 messagesStorage4 = ye7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    nh7 messagesStorage5 = ye7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    nh7 messagesStorage6 = ye7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    nh7 messagesStorage7 = ye7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.B1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    ye7Var.a2 = true;
                    ye7Var.getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new k97(ye7Var, (byte) 22));
                    return;
                } else {
                    return;
                }
            case 23:
                hm.c3(new fa7(ye7Var, tLObject, (byte) 1));
                return;
            case 24:
                ye7 ye7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = ye7Var2.Q;
                ConcurrentHashMap concurrentHashMap2 = ye7Var2.P;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < tL_messages_peerDialogs.dialogs.size()) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i);
                        fh3.w(dialog);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (dialog.peer.channel_id != 0) {
                                TL_update.TL_updateReadChannelInbox tL_updateReadChannelInbox = new TL_update.TL_updateReadChannelInbox();
                                tL_updateReadChannelInbox.channel_id = dialog.peer.channel_id;
                                tL_updateReadChannelInbox.max_id = dialog.read_inbox_max_id;
                                tL_updateReadChannelInbox.still_unread_count = dialog.unread_count;
                                arrayList6.add(tL_updateReadChannelInbox);
                            } else {
                                TL_update.TL_updateReadHistoryInbox tL_updateReadHistoryInbox = new TL_update.TL_updateReadHistoryInbox();
                                tL_updateReadHistoryInbox.peer = dialog.peer;
                                tL_updateReadHistoryInbox.max_id = dialog.read_inbox_max_id;
                                arrayList6.add(tL_updateReadHistoryInbox);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_outbox_max_id, num2.intValue())));
                        if (dialog.read_outbox_max_id > num2.intValue()) {
                            if (dialog.peer.channel_id != 0) {
                                TL_update.TL_updateReadChannelOutbox tL_updateReadChannelOutbox = new TL_update.TL_updateReadChannelOutbox();
                                tL_updateReadChannelOutbox.channel_id = dialog.peer.channel_id;
                                tL_updateReadChannelOutbox.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tL_updateReadChannelOutbox);
                            } else {
                                TL_update.TL_updateReadHistoryOutbox tL_updateReadHistoryOutbox = new TL_update.TL_updateReadHistoryOutbox();
                                tL_updateReadHistoryOutbox.peer = dialog.peer;
                                tL_updateReadHistoryOutbox.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tL_updateReadHistoryOutbox);
                            }
                        }
                        i++;
                    }
                    if (!arrayList6.isEmpty()) {
                        ye7Var2.Y3(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ye7Var.X3(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    return;
                }
                return;
            default:
                ye7Var.getClass();
                hm.c3(new fa7(ye7Var, tLObject, (byte) 6));
                return;
        }
    }
}
