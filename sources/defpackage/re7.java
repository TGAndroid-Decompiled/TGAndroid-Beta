package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class re7 implements RequestDelegate {
    public final byte a;
    public final mk7 b;

    public re7(mk7 mk7Var, byte b) {
        this.a = b;
        this.b = mk7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.C2 = false;
                if (tLObject instanceof lcd) {
                    mk7Var.D2 = ((lcd) tLObject).expires;
                } else if (tLObject instanceof kcd) {
                    kcd kcdVar = (kcd) tLObject;
                    mk7Var.D2 = kcdVar.expires;
                    nm.h3(new y57(mk7Var, kcdVar, (byte) 14));
                } else {
                    mk7Var.D2 = mk7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                mk7Var.c4.edit().putInt("nextTosCheckTime", mk7Var.D2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    rcd rcdVar = (rcd) tLObject;
                    mk7Var.b4(rcdVar.pts, -1, rcdVar.pts_count);
                    return;
                }
                return;
            case 2:
                mk7Var.getClass();
                if (tL_error == null) {
                    mk7Var.d4((y1d) tLObject, false);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    k2d b2 = mk7Var.b2(Long.valueOf(mk7Var.getUserConfig().e()));
                    if (b2 == null) {
                        b2 = mk7Var.getUserConfig().f();
                        mk7Var.n4(b2, true, false);
                    } else {
                        mk7Var.getUserConfig().v(b2);
                    }
                    if (b2 != null) {
                        pjd pjdVar = (pjd) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = pjdVar.photo.sizes;
                        TLRPC.PhotoSize y = pg4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = pg4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = pjdVar.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        mk7Var.W0(b2.id).f();
                        mk7Var.W0(b2.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b2);
                        mk7Var.getMessagesStorage().s1(arrayList2, null, false, true);
                        nm.h3(new ze7(mk7Var, (byte) 22));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                mk7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof k2d) {
                            arrayList4.add((k2d) arrayList3.get(i2));
                        }
                    }
                    mk7Var.getMessagesController().o4(arrayList4, false);
                    return;
                }
                return;
            case 5:
                mk7Var.getClass();
                if (tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    nm.h3(new hf7(mk7Var, tLObject, (byte) 3));
                    return;
                }
                return;
            case 7:
                nm.h3(new hf7(mk7Var, tLObject, (byte) 4));
                return;
            case 8:
                mk7Var.getClass();
                if (tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
                    return;
                }
                return;
            case 9:
                if (tL_error == null) {
                    mk7Var.H2 = System.currentTimeMillis();
                    mk7Var.K2 = false;
                    mk7Var.J2 = (byte) 0;
                } else {
                    long j = mk7Var.H2;
                    if (j != 0) {
                        mk7Var.H2 = j + 5000;
                    }
                }
                mk7Var.I2 = 0;
                return;
            case 10:
                if (tL_error == null) {
                    mk7Var.K2 = true;
                } else {
                    long j2 = mk7Var.H2;
                    if (j2 != 0) {
                        mk7Var.H2 = j2 + 5000;
                    }
                }
                mk7Var.I2 = 0;
                return;
            case 11:
                mk7Var.getClass();
                nm.h3(new hf7(mk7Var, tLObject, (byte) 7));
                return;
            case 12:
                mk7Var.getClass();
                if (tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
                    nm.h3(new ei7(mk7Var, (byte) 6));
                    return;
                }
                return;
            case 13:
                if (tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
                    nm.h3(new ei7(mk7Var, (byte) 4));
                    return;
                }
                return;
            case 14:
                nm.h3(new hf7(mk7Var, tLObject, (byte) 6));
                return;
            case 15:
                nm.h3(new hf7(mk7Var, tLObject, (byte) 5));
                return;
            case 16:
                mk7Var.getClass();
                if (tL_error == null) {
                    rcd rcdVar2 = (rcd) tLObject;
                    mk7Var.b4(rcdVar2.pts, -1, rcdVar2.pts_count);
                    return;
                }
                return;
            case 17:
                mk7Var.getClass();
                if (tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
                    nm.h3(new ei7(mk7Var, (byte) 3));
                    return;
                }
                return;
            case 18:
                nm.h3(new hf7(mk7Var, tLObject, (byte) 0));
                return;
            case 19:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((h0c) vector.objects.get(i));
                        i++;
                    }
                    cn7 messagesStorage = mk7Var.getMessagesStorage();
                    messagesStorage.a.b(new kh7(messagesStorage, arrayList5, new ze7(mk7Var, (byte) 3), (byte) 13));
                    return;
                } else if (tLObject instanceof xdd) {
                    xdd xddVar = (xdd) tLObject;
                    boolean z = mk7Var.s4;
                    boolean z2 = xddVar.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = mk7Var.d4.edit();
                        mk7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        nm.h3(new ze7(mk7Var, (byte) 4));
                    }
                    cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                    messagesStorage2.a.b(new kh7(messagesStorage2, xddVar.filters, new ze7(mk7Var, (byte) 5), (byte) 13));
                    return;
                } else {
                    nm.h3(new ze7(mk7Var, (byte) 6));
                    return;
                }
            case 20:
                if (tLObject instanceof bcd) {
                    final bcd bcdVar = (bcd) tLObject;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r3;
                            bcd bcdVar2 = bcdVar;
                            mk7 mk7Var2 = mk7Var;
                            switch (b3) {
                                case 0:
                                    mk7Var2.Z4 = false;
                                    mk7Var2.K3 = l01.f(0, bcdVar2);
                                    mk7Var2.d4.edit().putString("peerColors", mk7Var2.K3.toString()).apply();
                                    return;
                                default:
                                    mk7Var2.a5 = false;
                                    mk7Var2.L3 = l01.f(1, bcdVar2);
                                    mk7Var2.d4.edit().putString("profilePeerColors", mk7Var2.L3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 21:
                if (tLObject instanceof bcd) {
                    final bcd bcdVar2 = (bcd) tLObject;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r3;
                            bcd bcdVar22 = bcdVar2;
                            mk7 mk7Var2 = mk7Var;
                            switch (b3) {
                                case 0:
                                    mk7Var2.Z4 = false;
                                    mk7Var2.K3 = l01.f(0, bcdVar22);
                                    mk7Var2.d4.edit().putString("peerColors", mk7Var2.K3.toString()).apply();
                                    return;
                                default:
                                    mk7Var2.a5 = false;
                                    mk7Var2.L3 = l01.f(1, bcdVar22);
                                    mk7Var2.d4.edit().putString("profilePeerColors", mk7Var2.L3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 22:
                mk7Var.f2 = false;
                if (tL_error == null) {
                    eld eldVar = (eld) tLObject;
                    mk7Var.getMessagesStorage().O1(eldVar.date);
                    mk7Var.getMessagesStorage().P1(eldVar.pts);
                    mk7Var.getMessagesStorage().R1(eldVar.seq);
                    mk7Var.getMessagesStorage().Q1(eldVar.qts);
                    while (i < 3) {
                        mk7Var.e4(i, 2);
                        i++;
                    }
                    cn7 messagesStorage3 = mk7Var.getMessagesStorage();
                    cn7 messagesStorage4 = mk7Var.getMessagesStorage();
                    messagesStorage4.K();
                    int i3 = messagesStorage4.w;
                    cn7 messagesStorage5 = mk7Var.getMessagesStorage();
                    messagesStorage5.K();
                    int i4 = messagesStorage5.r;
                    cn7 messagesStorage6 = mk7Var.getMessagesStorage();
                    messagesStorage6.K();
                    int i5 = messagesStorage6.n;
                    cn7 messagesStorage7 = mk7Var.getMessagesStorage();
                    messagesStorage7.K();
                    messagesStorage3.G1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    mk7Var.f3();
                    return;
                } else {
                    return;
                }
            case 23:
                nm.h3(new hf7(mk7Var, tLObject, (byte) 1));
                return;
            case 24:
                mk7 mk7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = mk7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = mk7Var2.U;
                if (tLObject != null) {
                    ofd ofdVar = (ofd) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < ofdVar.dialogs.size()) {
                        g0c g0cVar = ofdVar.dialogs.get(i);
                        gj3.w(g0cVar);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(g0cVar.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(g0cVar.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (g0cVar.peer.channel_id != 0) {
                                ?? tLObject2 = new TLObject();
                                tLObject2.channel_id = g0cVar.peer.channel_id;
                                tLObject2.max_id = g0cVar.read_inbox_max_id;
                                tLObject2.still_unread_count = g0cVar.unread_count;
                                arrayList6.add(tLObject2);
                            } else {
                                ?? tLObject3 = new TLObject();
                                tLObject3.peer = g0cVar.peer;
                                tLObject3.max_id = g0cVar.read_inbox_max_id;
                                arrayList6.add(tLObject3);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(g0cVar.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(g0cVar.read_outbox_max_id, num2.intValue())));
                        if (g0cVar.read_outbox_max_id > num2.intValue()) {
                            if (g0cVar.peer.channel_id != 0) {
                                ?? tLObject4 = new TLObject();
                                tLObject4.channel_id = g0cVar.peer.channel_id;
                                tLObject4.max_id = g0cVar.read_outbox_max_id;
                                arrayList6.add(tLObject4);
                            } else {
                                ?? tLObject5 = new TLObject();
                                tLObject5.peer = g0cVar.peer;
                                tLObject5.max_id = g0cVar.read_outbox_max_id;
                                arrayList6.add(tLObject5);
                            }
                        }
                        i++;
                    }
                    if (!arrayList6.isEmpty()) {
                        mk7Var2.c4(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                mk7Var.getClass();
                nm.h3(new hf7(mk7Var, tLObject, (byte) 2));
                return;
            case 26:
                if (tL_error == null && (tLObject instanceof rcd)) {
                    rcd rcdVar3 = (rcd) tLObject;
                    mk7Var.b4(rcdVar3.pts, -1, rcdVar3.pts_count);
                    return;
                }
                return;
            default:
                nm.h3(new ei7(mk7Var, (byte) 20));
                return;
        }
    }
}
