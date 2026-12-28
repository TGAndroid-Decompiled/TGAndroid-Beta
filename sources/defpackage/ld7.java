package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ld7 implements RequestDelegate {
    public final byte a;
    public final gj7 b;

    public ld7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.C2 = false;
                if (tLObject instanceof r9d) {
                    gj7Var.D2 = ((r9d) tLObject).expires;
                } else if (tLObject instanceof q9d) {
                    q9d q9dVar = (q9d) tLObject;
                    gj7Var.D2 = q9dVar.expires;
                    nm.h3(new d77(gj7Var, q9dVar, (byte) 11));
                } else {
                    gj7Var.D2 = gj7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                gj7Var.c4.edit().putInt("nextTosCheckTime", gj7Var.D2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    x9d x9dVar = (x9d) tLObject;
                    gj7Var.d4(x9dVar.pts, -1, x9dVar.pts_count);
                    return;
                }
                return;
            case 2:
                gj7Var.getClass();
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    qzc b2 = gj7Var.b2(Long.valueOf(gj7Var.getUserConfig().e()));
                    if (b2 == null) {
                        b2 = gj7Var.getUserConfig().f();
                        gj7Var.p4(b2, true, false);
                    } else {
                        gj7Var.getUserConfig().v(b2);
                    }
                    if (b2 != null) {
                        vgd vgdVar = (vgd) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = vgdVar.photo.sizes;
                        TLRPC.PhotoSize y = og4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = og4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = vgdVar.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        gj7Var.W0(b2.id).f();
                        gj7Var.W0(b2.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b2);
                        gj7Var.getMessagesStorage().r1(arrayList2, null, false, true);
                        nm.h3(new sd7(gj7Var, (byte) 22));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                gj7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof qzc) {
                            arrayList4.add((qzc) arrayList3.get(i2));
                        }
                    }
                    gj7Var.getMessagesController().q4(arrayList4, false);
                    return;
                }
                return;
            case 5:
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    nm.h3(new ae7(gj7Var, tLObject, (byte) 3));
                    return;
                }
                return;
            case 7:
                nm.h3(new ae7(gj7Var, tLObject, (byte) 4));
                return;
            case 8:
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    return;
                }
                return;
            case 9:
                if (tL_error == null) {
                    gj7Var.H2 = System.currentTimeMillis();
                    gj7Var.K2 = false;
                    gj7Var.J2 = (byte) 0;
                } else {
                    long j = gj7Var.H2;
                    if (j != 0) {
                        gj7Var.H2 = j + 5000;
                    }
                }
                gj7Var.I2 = 0;
                return;
            case 10:
                if (tL_error == null) {
                    gj7Var.K2 = true;
                } else {
                    long j2 = gj7Var.H2;
                    if (j2 != 0) {
                        gj7Var.H2 = j2 + 5000;
                    }
                }
                gj7Var.I2 = 0;
                return;
            case 11:
                gj7Var.getClass();
                nm.h3(new ae7(gj7Var, tLObject, (byte) 7));
                return;
            case 12:
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    nm.h3(new yg7(gj7Var, (byte) 6));
                    return;
                }
                return;
            case 13:
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    nm.h3(new yg7(gj7Var, (byte) 4));
                    return;
                }
                return;
            case 14:
                nm.h3(new ae7(gj7Var, tLObject, (byte) 6));
                return;
            case 15:
                nm.h3(new ae7(gj7Var, tLObject, (byte) 5));
                return;
            case 16:
                gj7Var.getClass();
                if (tL_error == null) {
                    x9d x9dVar2 = (x9d) tLObject;
                    gj7Var.d4(x9dVar2.pts, -1, x9dVar2.pts_count);
                    return;
                }
                return;
            case 17:
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    nm.h3(new yg7(gj7Var, (byte) 3));
                    return;
                }
                return;
            case 18:
                nm.h3(new ae7(gj7Var, tLObject, (byte) 0));
                return;
            case 19:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((zxb) vector.objects.get(i));
                        i++;
                    }
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    messagesStorage.a.b(new jg7(messagesStorage, arrayList5, new sd7(gj7Var, (byte) 3), (byte) 12));
                    return;
                } else if (tLObject instanceof dbd) {
                    dbd dbdVar = (dbd) tLObject;
                    boolean z = gj7Var.s4;
                    boolean z2 = dbdVar.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = gj7Var.d4.edit();
                        gj7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        nm.h3(new sd7(gj7Var, (byte) 4));
                    }
                    xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                    messagesStorage2.a.b(new jg7(messagesStorage2, dbdVar.filters, new sd7(gj7Var, (byte) 5), (byte) 12));
                    return;
                } else {
                    nm.h3(new sd7(gj7Var, (byte) 6));
                    return;
                }
            case 20:
                if (tLObject instanceof h9d) {
                    final h9d h9dVar = (h9d) tLObject;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r3;
                            h9d h9dVar2 = h9dVar;
                            gj7 gj7Var2 = gj7Var;
                            switch (b3) {
                                case 0:
                                    gj7Var2.Z4 = false;
                                    gj7Var2.K3 = l01.f(0, h9dVar2);
                                    gj7Var2.d4.edit().putString("peerColors", gj7Var2.K3.toString()).apply();
                                    return;
                                default:
                                    gj7Var2.a5 = false;
                                    gj7Var2.L3 = l01.f(1, h9dVar2);
                                    gj7Var2.d4.edit().putString("profilePeerColors", gj7Var2.L3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 21:
                if (tLObject instanceof h9d) {
                    final h9d h9dVar2 = (h9d) tLObject;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r3;
                            h9d h9dVar22 = h9dVar2;
                            gj7 gj7Var2 = gj7Var;
                            switch (b3) {
                                case 0:
                                    gj7Var2.Z4 = false;
                                    gj7Var2.K3 = l01.f(0, h9dVar22);
                                    gj7Var2.d4.edit().putString("peerColors", gj7Var2.K3.toString()).apply();
                                    return;
                                default:
                                    gj7Var2.a5 = false;
                                    gj7Var2.L3 = l01.f(1, h9dVar22);
                                    gj7Var2.d4.edit().putString("profilePeerColors", gj7Var2.L3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 22:
                gj7Var.f2 = false;
                if (tL_error == null) {
                    kid kidVar = (kid) tLObject;
                    gj7Var.getMessagesStorage().N1(kidVar.date);
                    gj7Var.getMessagesStorage().O1(kidVar.pts);
                    gj7Var.getMessagesStorage().Q1(kidVar.seq);
                    gj7Var.getMessagesStorage().P1(kidVar.qts);
                    while (i < 3) {
                        gj7Var.g4(i, 2);
                        i++;
                    }
                    xl7 messagesStorage3 = gj7Var.getMessagesStorage();
                    xl7 messagesStorage4 = gj7Var.getMessagesStorage();
                    messagesStorage4.J();
                    int i3 = messagesStorage4.w;
                    xl7 messagesStorage5 = gj7Var.getMessagesStorage();
                    messagesStorage5.J();
                    int i4 = messagesStorage5.r;
                    xl7 messagesStorage6 = gj7Var.getMessagesStorage();
                    messagesStorage6.J();
                    int i5 = messagesStorage6.n;
                    xl7 messagesStorage7 = gj7Var.getMessagesStorage();
                    messagesStorage7.J();
                    messagesStorage3.F1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    gj7Var.h3();
                    return;
                } else {
                    return;
                }
            case 23:
                nm.h3(new ae7(gj7Var, tLObject, (byte) 1));
                return;
            case 24:
                gj7 gj7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = gj7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = gj7Var2.U;
                if (tLObject != null) {
                    vcd vcdVar = (vcd) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < vcdVar.dialogs.size()) {
                        yxb yxbVar = vcdVar.dialogs.get(i);
                        fj3.w(yxbVar);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(yxbVar.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(yxbVar.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (yxbVar.peer.channel_id != 0) {
                                ?? tLObject2 = new TLObject();
                                tLObject2.channel_id = yxbVar.peer.channel_id;
                                tLObject2.max_id = yxbVar.read_inbox_max_id;
                                tLObject2.still_unread_count = yxbVar.unread_count;
                                arrayList6.add(tLObject2);
                            } else {
                                ?? tLObject3 = new TLObject();
                                tLObject3.peer = yxbVar.peer;
                                tLObject3.max_id = yxbVar.read_inbox_max_id;
                                arrayList6.add(tLObject3);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(yxbVar.read_outbox_max_id, num2.intValue())));
                        if (yxbVar.read_outbox_max_id > num2.intValue()) {
                            if (yxbVar.peer.channel_id != 0) {
                                ?? tLObject4 = new TLObject();
                                tLObject4.channel_id = yxbVar.peer.channel_id;
                                tLObject4.max_id = yxbVar.read_outbox_max_id;
                                arrayList6.add(tLObject4);
                            } else {
                                ?? tLObject5 = new TLObject();
                                tLObject5.peer = yxbVar.peer;
                                tLObject5.max_id = yxbVar.read_outbox_max_id;
                                arrayList6.add(tLObject5);
                            }
                        }
                        i++;
                    }
                    if (!arrayList6.isEmpty()) {
                        gj7Var2.e4(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                gj7Var.getClass();
                nm.h3(new ae7(gj7Var, tLObject, (byte) 2));
                return;
            case 26:
                if (tL_error == null && (tLObject instanceof x9d)) {
                    x9d x9dVar3 = (x9d) tLObject;
                    gj7Var.d4(x9dVar3.pts, -1, x9dVar3.pts_count);
                    return;
                }
                return;
            default:
                nm.h3(new yg7(gj7Var, (byte) 20));
                return;
        }
    }
}
