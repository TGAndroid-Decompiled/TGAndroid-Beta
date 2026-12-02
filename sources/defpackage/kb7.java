package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;
public final class kb7 implements RequestDelegate {
    public final byte a;
    public final zg7 b;

    public kb7(zg7 zg7Var, byte b) {
        this.a = b;
        this.b = zg7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.x2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    zg7Var.y2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    zg7Var.y2 = tL_help_termsOfServiceUpdate.expires;
                    ol.d3(new mr6(zg7Var, tL_help_termsOfServiceUpdate, (byte) 27));
                } else {
                    zg7Var.y2 = zg7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                zg7Var.X3.edit().putInt("nextTosCheckTime", zg7Var.y2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    zg7Var.V3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    TLRPC.User X1 = zg7Var.X1(Long.valueOf(zg7Var.getUserConfig().e()));
                    if (X1 == null) {
                        X1 = zg7Var.getUserConfig().f();
                        zg7Var.h4(X1, true, false);
                    } else {
                        zg7Var.getUserConfig().v(X1);
                    }
                    if (X1 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize x = qe4.x(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize x2 = qe4.x(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (x != null) {
                            tL_userProfilePhoto.photo_small = x.location;
                        }
                        if (x2 != null) {
                            tL_userProfilePhoto.photo_big = x2.location;
                        }
                        zg7Var.U0(X1.id).f();
                        zg7Var.U0(X1.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(X1);
                        zg7Var.getMessagesStorage().n1(arrayList2, null, false, true);
                        ol.d3(new oc7(zg7Var, (byte) 10));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zg7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i2));
                        }
                    }
                    zg7Var.getMessagesController().i4(arrayList4, false);
                    return;
                }
                return;
            case 4:
                zg7Var.getClass();
                if (tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    ol.d3(new fc7(zg7Var, tLObject, (byte) 2));
                    return;
                }
                return;
            case 6:
                zg7Var.getClass();
                if (tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 7:
                ol.d3(new fc7(zg7Var, tLObject, (byte) 3));
                return;
            case 8:
                if (tL_error == null) {
                    zg7Var.C2 = System.currentTimeMillis();
                    zg7Var.F2 = false;
                    zg7Var.E2 = (byte) 0;
                } else {
                    long j = zg7Var.C2;
                    if (j != 0) {
                        zg7Var.C2 = j + 5000;
                    }
                }
                zg7Var.D2 = 0;
                return;
            case 9:
                if (tL_error == null) {
                    zg7Var.F2 = true;
                } else {
                    long j2 = zg7Var.C2;
                    if (j2 != 0) {
                        zg7Var.C2 = j2 + 5000;
                    }
                }
                zg7Var.D2 = 0;
                return;
            case 10:
                zg7Var.getClass();
                if (tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new te7(zg7Var, (byte) 6));
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new te7(zg7Var, (byte) 5));
                    return;
                }
                return;
            case 12:
                ol.d3(new fc7(zg7Var, tLObject, (byte) 4));
                return;
            case 13:
                ol.d3(new fc7(zg7Var, tLObject, (byte) 0));
                return;
            case 14:
                zg7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    zg7Var.V3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    return;
                }
                return;
            case 15:
                zg7Var.getClass();
                if (tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new te7(zg7Var, (byte) 3));
                    return;
                }
                return;
            case 16:
                ol.d3(new fc7(zg7Var, tLObject, (byte) 5));
                return;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(i));
                        i++;
                    }
                    pj7 messagesStorage = zg7Var.getMessagesStorage();
                    messagesStorage.a.c(new uh7(messagesStorage, arrayList5, new oc7(zg7Var, (byte) 2), (byte) 6));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = zg7Var.m4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = zg7Var.Y3.edit();
                        zg7Var.m4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        ol.d3(new oc7(zg7Var, (byte) 3));
                    }
                    pj7 messagesStorage2 = zg7Var.getMessagesStorage();
                    messagesStorage2.a.c(new uh7(messagesStorage2, tL_messages_dialogFilters.filters, new oc7(zg7Var, (byte) 4), (byte) 6));
                    return;
                } else {
                    ol.d3(new oc7(zg7Var, (byte) 5));
                    return;
                }
            case 18:
                zg7Var.getConnectionsManager().cleanup(false);
                ol.d3(new gc7(tLObject, (byte) 0));
                return;
            case 19:
                zg7Var.getClass();
                if (tL_error == null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 20:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    ol.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            zg7 zg7Var2 = zg7Var;
                            switch (b2) {
                                case 0:
                                    zg7Var2.R4 = false;
                                    zg7Var2.F3 = qg7.c(0, tL_help_peerColors2);
                                    zg7Var2.Y3.edit().putString("peerColors", zg7Var2.F3.toString()).apply();
                                    return;
                                default:
                                    zg7Var2.S4 = false;
                                    zg7Var2.G3 = qg7.c(1, tL_help_peerColors2);
                                    zg7Var2.Y3.edit().putString("profilePeerColors", zg7Var2.G3.toString()).apply();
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
                    ol.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            zg7 zg7Var2 = zg7Var;
                            switch (b2) {
                                case 0:
                                    zg7Var2.R4 = false;
                                    zg7Var2.F3 = qg7.c(0, tL_help_peerColors22);
                                    zg7Var2.Y3.edit().putString("peerColors", zg7Var2.F3.toString()).apply();
                                    return;
                                default:
                                    zg7Var2.S4 = false;
                                    zg7Var2.G3 = qg7.c(1, tL_help_peerColors22);
                                    zg7Var2.Y3.edit().putString("profilePeerColors", zg7Var2.G3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 22:
                zg7Var.a2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    zg7Var.getMessagesStorage().J1(tL_updates_state.date);
                    zg7Var.getMessagesStorage().K1(tL_updates_state.pts);
                    zg7Var.getMessagesStorage().M1(tL_updates_state.seq);
                    zg7Var.getMessagesStorage().L1(tL_updates_state.qts);
                    while (i < 3) {
                        zg7Var.Y3(i, 2);
                        i++;
                    }
                    pj7 messagesStorage3 = zg7Var.getMessagesStorage();
                    pj7 messagesStorage4 = zg7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    pj7 messagesStorage5 = zg7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    pj7 messagesStorage6 = zg7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    pj7 messagesStorage7 = zg7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.B1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    zg7Var.a2 = true;
                    zg7Var.getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new kb7(zg7Var, (byte) 22));
                    return;
                } else {
                    return;
                }
            case 23:
                ol.d3(new fc7(zg7Var, tLObject, (byte) 1));
                return;
            case 24:
                zg7 zg7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = zg7Var2.Q;
                ConcurrentHashMap concurrentHashMap2 = zg7Var2.P;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < tL_messages_peerDialogs.dialogs.size()) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i);
                        uh3.w(dialog);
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
                        zg7Var2.W3(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    zg7Var.V3(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    return;
                }
                return;
            default:
                zg7Var.getClass();
                ol.d3(new fc7(zg7Var, tLObject, (byte) 6));
                return;
        }
    }
}
