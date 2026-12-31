package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o8b implements RequestDelegate {
    public final byte a;
    public final s8b b;

    public o8b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b;
        av6 av6Var;
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        ArrayList arrayList;
        int i6;
        switch (this.a) {
            case 0:
                s8b s8bVar = this.b;
                long j = s8bVar.N;
                String str = s8bVar.f;
                boolean z4 = s8bVar.b;
                bbb bbbVar = s8bVar.c;
                int i7 = s8bVar.Q.a;
                rcb rcbVar = null;
                if (tLObject instanceof g8d) {
                    s8bVar.M = false;
                    g8d g8dVar = (g8d) tLObject;
                    if (bbbVar.b0) {
                        gg7.w1(i7).d4(g8dVar, false);
                        pm.h3(new p8b(s8bVar, (byte) 1));
                        return;
                    }
                    int i8 = 0;
                    int i9 = 0;
                    e0d e0dVar = null;
                    while (i8 < g8dVar.updates.size()) {
                        if (g8dVar.updates.get(i8) instanceof m7d) {
                            e0d e0dVar2 = ((m7d) g8dVar.updates.get(i8)).story;
                            e0dVar2.attachPath = s8bVar.e;
                            e0dVar2.firstFramePath = str;
                            e0dVar2.justUploaded = !z4;
                            int i10 = e0dVar2.id;
                            if (e0dVar == null) {
                                e0dVar = e0dVar2;
                            } else {
                                e0dVar.media = e0dVar2.media;
                            }
                            i9 = i10;
                        }
                        if (g8dVar.updates.get(i8) instanceof o7d) {
                            o7d o7dVar = (o7d) g8dVar.updates.get(i8);
                            if (e0dVar == null) {
                                e0dVar = new e0d();
                                int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                e0dVar.date = currentTime;
                                int i11 = bbbVar.I0;
                                if (i11 == Integer.MAX_VALUE) {
                                    i11 = 86400;
                                }
                                e0dVar.expire_date = currentTime + i11;
                                e0dVar.parsedPrivacy = rcbVar;
                                ArrayList arrayList2 = bbbVar.F0;
                                ArrayList<ypc> arrayList3 = new ArrayList<>();
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    z4c z4cVar = (z4c) arrayList2.get(i12);
                                    int i13 = i8;
                                    if (z4cVar != null) {
                                        if (z4cVar instanceof a5c) {
                                            arrayList3.add(new TLObject());
                                        } else if (z4cVar instanceof d5c) {
                                            arrayList3.add(new TLObject());
                                        } else if (z4cVar instanceof e5c) {
                                            arrayList3.add(new TLObject());
                                        } else {
                                            if (z4cVar instanceof h5c) {
                                                h5c h5cVar = (h5c) z4cVar;
                                                kqc kqcVar = new kqc();
                                                z3 = z4;
                                                i4 = i9;
                                                int i14 = 0;
                                                while (i14 < h5cVar.users.size()) {
                                                    i14 = emg.f(i14, 1, h5cVar.users.get(i14).user_id, kqcVar.users);
                                                    i7 = i7;
                                                    arrayList2 = arrayList2;
                                                    i12 = i12;
                                                }
                                                i5 = i7;
                                                arrayList = arrayList2;
                                                i6 = i12;
                                                arrayList3.add(kqcVar);
                                            } else {
                                                z3 = z4;
                                                i4 = i9;
                                                i5 = i7;
                                                arrayList = arrayList2;
                                                i6 = i12;
                                                if (z4cVar instanceof f5c) {
                                                    f5c f5cVar = (f5c) z4cVar;
                                                    fqc fqcVar = new fqc();
                                                    for (int i15 = 0; i15 < f5cVar.users.size(); i15 = emg.f(i15, 1, f5cVar.users.get(i15).user_id, fqcVar.users)) {
                                                    }
                                                    arrayList3.add(fqcVar);
                                                }
                                            }
                                            i12 = i6 + 1;
                                            i8 = i13;
                                            z4 = z3;
                                            i9 = i4;
                                            i7 = i5;
                                            arrayList2 = arrayList;
                                        }
                                    }
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = i7;
                                    arrayList = arrayList2;
                                    i6 = i12;
                                    i12 = i6 + 1;
                                    i8 = i13;
                                    z4 = z3;
                                    i9 = i4;
                                    i7 = i5;
                                    arrayList2 = arrayList;
                                }
                                i = i8;
                                z = z4;
                                i2 = i9;
                                i3 = i7;
                                e0dVar.privacy = arrayList3;
                                if (bbbVar.I0 == Integer.MAX_VALUE) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                e0dVar.pinned = z2;
                                e0dVar.dialogId = zhf.h(i3).n;
                                e0dVar.attachPath = s8bVar.e;
                                e0dVar.firstFramePath = str;
                                e0dVar.id = o7dVar.id;
                                e0dVar.justUploaded = !z;
                                i8 = i + 1;
                                z4 = z;
                                i9 = i2;
                                i7 = i3;
                                rcbVar = null;
                            }
                        }
                        i = i8;
                        z = z4;
                        i2 = i9;
                        i3 = i7;
                        i8 = i + 1;
                        z4 = z;
                        i9 = i2;
                        i7 = i3;
                        rcbVar = null;
                    }
                    boolean z5 = z4;
                    int i16 = i7;
                    if (s8bVar.w) {
                        bme bmeVar = new bme();
                        bmeVar.peer = gg7.w1(i16).n1(j);
                        bmeVar.id.add(Integer.valueOf(i9));
                        ConnectionsManager.getInstance(i16).sendRequest(bmeVar, new o8b(s8bVar, (byte) 1));
                    } else {
                        if ((i9 == 0 || z5) && e0dVar != null) {
                            ?? tLObject2 = new TLObject();
                            tLObject2.peer = gg7.w1(i16).C1(j);
                            tLObject2.story = e0dVar;
                            pm.h3(new q8b(s8bVar, tLObject2, (byte) 0));
                        }
                        mfc mfcVar = e0dVar.media;
                        if (mfcVar != null && e0dVar.attachPath != null) {
                            if (mfcVar.document != null) {
                                le4.I(i16).h0(e0dVar.attachPath, e0dVar.media.document);
                            } else {
                                TLRPC.Photo photo = mfcVar.photo;
                                if (photo != null) {
                                    le4.I(i16).h0(e0dVar.attachPath, le4.y(photo.sizes, Integer.MAX_VALUE, false, null, false));
                                }
                            }
                        }
                        pm.h3(new nx9(s8bVar, j, e0dVar, (byte) 7));
                        gg7.w1(i16).c4(g8dVar.updates, g8dVar.users, g8dVar.chats, false, g8dVar.date);
                    }
                } else if (tLObject instanceof wmb) {
                    s8bVar.P = (wmb) tLObject;
                } else if (jxbVar != null && nf4.r(jxbVar.text) && bbbVar.c0 != null && (av6Var = bbbVar.d0) != null) {
                    av6Var.a(new r8b(s8bVar, (byte) 0));
                    bbbVar.d0 = null;
                    return;
                } else if (jxbVar != null && !z4) {
                    b = 1;
                    pm.h3(new q8b(s8bVar, jxbVar, (byte) 1));
                    pm.h3(new p8b(s8bVar, b));
                    return;
                }
                b = 1;
                pm.h3(new p8b(s8bVar, b));
                return;
            default:
                pm.h3(new x7b(this.b.Q, (byte) 2));
                return;
        }
    }
}
