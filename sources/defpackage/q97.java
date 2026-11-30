package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;
public final class q97 implements RequestDelegate {
    public final byte a;
    public final ef7 b;

    public q97(ef7 ef7Var, byte b) {
        this.a = b;
        this.b = ef7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.x2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    ef7Var.y2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    ef7Var.y2 = tL_help_termsOfServiceUpdate.expires;
                    hl.d3(new vp6(ef7Var, tL_help_termsOfServiceUpdate, (byte) 28));
                } else {
                    ef7Var.y2 = ef7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                ef7Var.X3.edit().putInt("nextTosCheckTime", ef7Var.y2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ef7Var.W3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    TLRPC.User X1 = ef7Var.X1(Long.valueOf(ef7Var.getUserConfig().e()));
                    if (X1 == null) {
                        X1 = ef7Var.getUserConfig().f();
                        ef7Var.i4(X1, true, false);
                    } else {
                        ef7Var.getUserConfig().v(X1);
                    }
                    if (X1 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize x = zc4.x(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize x2 = zc4.x(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (x != null) {
                            tL_userProfilePhoto.photo_small = x.location;
                        }
                        if (x2 != null) {
                            tL_userProfilePhoto.photo_big = x2.location;
                        }
                        ef7Var.U0(X1.id).f();
                        ef7Var.U0(X1.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(X1);
                        ef7Var.getMessagesStorage().n1(arrayList2, null, false, true);
                        hl.d3(new ua7(ef7Var, (byte) 10));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ef7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i2));
                        }
                    }
                    ef7Var.getMessagesController().j4(arrayList4, false);
                    return;
                }
                return;
            case 4:
                ef7Var.getClass();
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    hl.d3(new la7(ef7Var, tLObject, (byte) 2));
                    return;
                }
                return;
            case 6:
                ef7Var.getClass();
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 7:
                hl.d3(new la7(ef7Var, tLObject, (byte) 3));
                return;
            case 8:
                if (tL_error == null) {
                    ef7Var.C2 = System.currentTimeMillis();
                    ef7Var.F2 = false;
                    ef7Var.E2 = (byte) 0;
                } else {
                    long j = ef7Var.C2;
                    if (j != 0) {
                        ef7Var.C2 = j + 5000;
                    }
                }
                ef7Var.D2 = 0;
                return;
            case 9:
                if (tL_error == null) {
                    ef7Var.F2 = true;
                } else {
                    long j2 = ef7Var.C2;
                    if (j2 != 0) {
                        ef7Var.C2 = j2 + 5000;
                    }
                }
                ef7Var.D2 = 0;
                return;
            case 10:
                ef7Var.getClass();
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new zc7(ef7Var, (byte) 6));
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new zc7(ef7Var, (byte) 5));
                    return;
                }
                return;
            case 12:
                hl.d3(new la7(ef7Var, tLObject, (byte) 4));
                return;
            case 13:
                hl.d3(new la7(ef7Var, tLObject, (byte) 0));
                return;
            case 14:
                ef7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ef7Var.W3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    return;
                }
                return;
            case 15:
                ef7Var.getClass();
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new zc7(ef7Var, (byte) 3));
                    return;
                }
                return;
            case 16:
                hl.d3(new la7(ef7Var, tLObject, (byte) 5));
                return;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(i));
                        i++;
                    }
                    uh7 messagesStorage = ef7Var.getMessagesStorage();
                    messagesStorage.a.c(new qf7(messagesStorage, arrayList5, new ua7(ef7Var, (byte) 2), (byte) 6));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = ef7Var.m4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = ef7Var.Y3.edit();
                        ef7Var.m4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        hl.d3(new ua7(ef7Var, (byte) 3));
                    }
                    uh7 messagesStorage2 = ef7Var.getMessagesStorage();
                    messagesStorage2.a.c(new qf7(messagesStorage2, tL_messages_dialogFilters.filters, new ua7(ef7Var, (byte) 4), (byte) 6));
                    return;
                } else {
                    hl.d3(new ua7(ef7Var, (byte) 5));
                    return;
                }
            case 18:
                ef7Var.getConnectionsManager().cleanup(false);
                hl.d3(new ma7(tLObject, (byte) 0));
                return;
            case 19:
                ef7Var.getClass();
                if (tL_error == null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 20:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            ef7 ef7Var2 = ef7Var;
                            switch (b2) {
                                case 0:
                                    ef7Var2.R4 = false;
                                    ef7Var2.F3 = ve7.c(0, tL_help_peerColors2);
                                    ef7Var2.Y3.edit().putString("peerColors", ef7Var2.F3.toString()).apply();
                                    return;
                                default:
                                    ef7Var2.S4 = false;
                                    ef7Var2.G3 = ve7.c(1, tL_help_peerColors2);
                                    ef7Var2.Y3.edit().putString("profilePeerColors", ef7Var2.G3.toString()).apply();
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
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            ef7 ef7Var2 = ef7Var;
                            switch (b2) {
                                case 0:
                                    ef7Var2.R4 = false;
                                    ef7Var2.F3 = ve7.c(0, tL_help_peerColors22);
                                    ef7Var2.Y3.edit().putString("peerColors", ef7Var2.F3.toString()).apply();
                                    return;
                                default:
                                    ef7Var2.S4 = false;
                                    ef7Var2.G3 = ve7.c(1, tL_help_peerColors22);
                                    ef7Var2.Y3.edit().putString("profilePeerColors", ef7Var2.G3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 22:
                ef7Var.a2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    ef7Var.getMessagesStorage().J1(tL_updates_state.date);
                    ef7Var.getMessagesStorage().K1(tL_updates_state.pts);
                    ef7Var.getMessagesStorage().M1(tL_updates_state.seq);
                    ef7Var.getMessagesStorage().L1(tL_updates_state.qts);
                    while (i < 3) {
                        ef7Var.Z3(i, 2);
                        i++;
                    }
                    uh7 messagesStorage3 = ef7Var.getMessagesStorage();
                    uh7 messagesStorage4 = ef7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    uh7 messagesStorage5 = ef7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    uh7 messagesStorage6 = ef7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    uh7 messagesStorage7 = ef7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.B1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    ef7Var.a2 = true;
                    ef7Var.getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new q97(ef7Var, (byte) 22));
                    return;
                } else {
                    return;
                }
            case 23:
                hl.d3(new la7(ef7Var, tLObject, (byte) 1));
                return;
            case 24:
                ef7 ef7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = ef7Var2.Q;
                ConcurrentHashMap concurrentHashMap2 = ef7Var2.P;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < tL_messages_peerDialogs.dialogs.size()) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i);
                        ig3.w(dialog);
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
                        ef7Var2.X3(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ef7Var.W3(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    return;
                }
                return;
            default:
                ef7Var.getClass();
                hl.d3(new la7(ef7Var, tLObject, (byte) 6));
                return;
        }
    }
}
