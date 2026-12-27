package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ok7 implements RequestDelegate {
    public final byte a;
    public final kq7 b;

    public ok7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.C2 = false;
                if (tLObject instanceof skc) {
                    kq7Var.D2 = ((skc) tLObject).expires;
                } else if (tLObject instanceof rkc) {
                    rkc rkcVar = (rkc) tLObject;
                    kq7Var.D2 = rkcVar.expires;
                    an.h3(new xd7(kq7Var, rkcVar, (byte) 11));
                } else {
                    kq7Var.D2 = kq7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                kq7Var.c4.edit().putInt("nextTosCheckTime", kq7Var.D2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    ukc ukcVar = (ukc) tLObject;
                    kq7Var.d4(ukcVar.pts, -1, ukcVar.pts_count);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    TLRPC.User b2 = kq7Var.b2(Long.valueOf(kq7Var.getUserConfig().e()));
                    if (b2 == null) {
                        b2 = kq7Var.getUserConfig().f();
                        kq7Var.p4(b2, true, false);
                    } else {
                        kq7Var.getUserConfig().v(b2);
                    }
                    if (b2 != null) {
                        lpc lpcVar = (lpc) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = lpcVar.photo.sizes;
                        TLRPC.PhotoSize y = hk4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = hk4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = lpcVar.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        kq7Var.W0(b2.id).f();
                        kq7Var.W0(b2.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b2);
                        kq7Var.getMessagesStorage().r1(arrayList2, null, false, true);
                        an.h3(new sl7(kq7Var, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                kq7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i2));
                        }
                    }
                    kq7Var.getMessagesController().q4(arrayList4, false);
                    return;
                }
                return;
            case 4:
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    an.h3(new dl7(kq7Var, tLObject, (byte) 3));
                    return;
                }
                return;
            case 6:
                an.h3(new dl7(kq7Var, tLObject, (byte) 4));
                return;
            case 7:
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 8:
                if (tL_error == null) {
                    kq7Var.H2 = System.currentTimeMillis();
                    kq7Var.K2 = false;
                    kq7Var.J2 = (byte) 0;
                } else {
                    long j = kq7Var.H2;
                    if (j != 0) {
                        kq7Var.H2 = j + 5000;
                    }
                }
                kq7Var.I2 = 0;
                return;
            case 9:
                if (tL_error == null) {
                    kq7Var.K2 = true;
                } else {
                    long j2 = kq7Var.H2;
                    if (j2 != 0) {
                        kq7Var.H2 = j2 + 5000;
                    }
                }
                kq7Var.I2 = 0;
                return;
            case 10:
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xn7(kq7Var, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xn7(kq7Var, (byte) 6));
                    return;
                }
                return;
            case 12:
                an.h3(new dl7(kq7Var, tLObject, (byte) 6));
                return;
            case 13:
                kq7Var.getClass();
                if (tL_error == null) {
                    ukc ukcVar2 = (ukc) tLObject;
                    kq7Var.d4(ukcVar2.pts, -1, ukcVar2.pts_count);
                    return;
                }
                return;
            case 14:
                an.h3(new dl7(kq7Var, tLObject, (byte) 5));
                return;
            case 15:
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xn7(kq7Var, (byte) 5));
                    return;
                }
                return;
            case 16:
                an.h3(new dl7(kq7Var, tLObject, (byte) 0));
                return;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(i));
                        i++;
                    }
                    at7 messagesStorage = kq7Var.getMessagesStorage();
                    messagesStorage.a.b(new rn7(messagesStorage, arrayList5, new sl7(kq7Var, (byte) 3), (byte) 12));
                    return;
                } else if (tLObject instanceof plc) {
                    plc plcVar = (plc) tLObject;
                    boolean z = kq7Var.s4;
                    boolean z2 = plcVar.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = kq7Var.d4.edit();
                        kq7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        an.h3(new sl7(kq7Var, (byte) 4));
                    }
                    at7 messagesStorage2 = kq7Var.getMessagesStorage();
                    messagesStorage2.a.b(new rn7(messagesStorage2, plcVar.filters, new sl7(kq7Var, (byte) 5), (byte) 12));
                    return;
                } else {
                    an.h3(new sl7(kq7Var, (byte) 6));
                    return;
                }
            case 18:
                kq7Var.getClass();
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 19:
                if (tLObject instanceof mkc) {
                    final mkc mkcVar = (mkc) tLObject;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r3;
                            mkc mkcVar2 = mkcVar;
                            kq7 kq7Var2 = kq7Var;
                            switch (b3) {
                                case 0:
                                    kq7Var2.Z4 = false;
                                    kq7Var2.K3 = bq7.c(0, mkcVar2);
                                    kq7Var2.d4.edit().putString("peerColors", kq7Var2.K3.toString()).apply();
                                    return;
                                default:
                                    kq7Var2.a5 = false;
                                    kq7Var2.L3 = bq7.c(1, mkcVar2);
                                    kq7Var2.d4.edit().putString("profilePeerColors", kq7Var2.L3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 20:
                if (tLObject instanceof mkc) {
                    final mkc mkcVar2 = (mkc) tLObject;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r3;
                            mkc mkcVar22 = mkcVar2;
                            kq7 kq7Var2 = kq7Var;
                            switch (b3) {
                                case 0:
                                    kq7Var2.Z4 = false;
                                    kq7Var2.K3 = bq7.c(0, mkcVar22);
                                    kq7Var2.d4.edit().putString("peerColors", kq7Var2.K3.toString()).apply();
                                    return;
                                default:
                                    kq7Var2.a5 = false;
                                    kq7Var2.L3 = bq7.c(1, mkcVar22);
                                    kq7Var2.d4.edit().putString("profilePeerColors", kq7Var2.L3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 21:
                kq7Var.f2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    kq7Var.getMessagesStorage().N1(tL_updates_state.date);
                    kq7Var.getMessagesStorage().O1(tL_updates_state.pts);
                    kq7Var.getMessagesStorage().Q1(tL_updates_state.seq);
                    kq7Var.getMessagesStorage().P1(tL_updates_state.qts);
                    while (i < 3) {
                        kq7Var.g4(i, 2);
                        i++;
                    }
                    at7 messagesStorage3 = kq7Var.getMessagesStorage();
                    at7 messagesStorage4 = kq7Var.getMessagesStorage();
                    messagesStorage4.J();
                    int i3 = messagesStorage4.w;
                    at7 messagesStorage5 = kq7Var.getMessagesStorage();
                    messagesStorage5.J();
                    int i4 = messagesStorage5.r;
                    at7 messagesStorage6 = kq7Var.getMessagesStorage();
                    messagesStorage6.J();
                    int i5 = messagesStorage6.n;
                    at7 messagesStorage7 = kq7Var.getMessagesStorage();
                    messagesStorage7.J();
                    messagesStorage3.F1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    kq7Var.h3();
                    return;
                } else {
                    return;
                }
            case 22:
                an.h3(new dl7(kq7Var, tLObject, (byte) 1));
                return;
            case 23:
                kq7 kq7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = kq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = kq7Var2.U;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < tL_messages_peerDialogs.dialogs.size()) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i);
                        dm3.w(dialog);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (dialog.peer.channel_id != 0) {
                                ?? tLObject2 = new TLObject();
                                tLObject2.channel_id = dialog.peer.channel_id;
                                tLObject2.max_id = dialog.read_inbox_max_id;
                                tLObject2.still_unread_count = dialog.unread_count;
                                arrayList6.add(tLObject2);
                            } else {
                                ?? tLObject3 = new TLObject();
                                tLObject3.peer = dialog.peer;
                                tLObject3.max_id = dialog.read_inbox_max_id;
                                arrayList6.add(tLObject3);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_outbox_max_id, num2.intValue())));
                        if (dialog.read_outbox_max_id > num2.intValue()) {
                            if (dialog.peer.channel_id != 0) {
                                ?? tLObject4 = new TLObject();
                                tLObject4.channel_id = dialog.peer.channel_id;
                                tLObject4.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tLObject4);
                            } else {
                                ?? tLObject5 = new TLObject();
                                tLObject5.peer = dialog.peer;
                                tLObject5.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tLObject5);
                            }
                        }
                        i++;
                    }
                    if (!arrayList6.isEmpty()) {
                        kq7Var2.e4(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                kq7Var.getClass();
                an.h3(new dl7(kq7Var, tLObject, (byte) 2));
                return;
            case 25:
                if (tL_error == null && (tLObject instanceof ukc)) {
                    ukc ukcVar3 = (ukc) tLObject;
                    kq7Var.d4(ukcVar3.pts, -1, ukcVar3.pts_count);
                    return;
                }
                return;
            case 26:
                kq7Var.getClass();
                an.h3(new dl7(kq7Var, tLObject, (byte) 7));
                return;
            default:
                an.h3(new xn7(kq7Var, (byte) 20));
                return;
        }
    }
}
