package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class na7 implements RequestDelegate {
    public final byte a = 3;
    public final Object b;
    public final long c;
    public final String d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public na7(gg7 gg7Var, long j, String str, Runnable runnable, e eVar, b4e b4eVar, Runnable runnable2) {
        this.b = gg7Var;
        this.c = j;
        this.d = str;
        this.e = runnable;
        this.f = eVar;
        this.g = b4eVar;
        this.h = runnable2;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        TLRPC.Photo photo;
        dbd dbdVar;
        TLRPC.Photo photo2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj5;
                j0c j0cVar = (j0c) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                u65 u65Var = (u65) obj;
                if (jxbVar == null) {
                    g8d g8dVar = (g8d) tLObject;
                    if (j0cVar == null) {
                        int size = g8dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                a2d a2dVar = g8dVar.updates.get(i);
                                if (a2dVar instanceof e5d) {
                                    gac gacVar = ((e5d) a2dVar).message.action;
                                    if (gacVar instanceof yac) {
                                        photo = gacVar.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (a2dVar instanceof h5d) {
                                        gac gacVar2 = ((h5d) a2dVar).message.action;
                                        if (gacVar2 instanceof yac) {
                                            photo = gacVar2.photo;
                                            if (!(photo instanceof TLRPC.TL_photo)) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                }
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize y = le4.y(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                dbdVar = null;
                            } else {
                                dbdVar = photo.video_sizes.get(0);
                            }
                            if (y != null && fileLocation != null) {
                                gg7Var.getFileLoader().getClass();
                                File M = le4.M(y, null, true, true);
                                gg7Var.getFileLoader().getClass();
                                le4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = loa.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String l2 = loa.l(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                sq5.z().O(l, l2, tq5.j(y, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize y2 = le4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                gg7Var.getFileLoader().getClass();
                                File M2 = le4.M(y2, null, true, true);
                                gg7Var.getFileLoader().getClass();
                                le4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (dbdVar != null && (str = this.d) != null) {
                                gg7Var.getFileLoader().getClass();
                                new File(str).renameTo(le4.M(dbdVar, "mp4", true, true));
                            }
                            gg7Var.W0(-this.c);
                        }
                    }
                    gg7Var.d4(g8dVar, false);
                    pm.h3(new a27(gg7Var, u65Var, (byte) 17));
                    return;
                }
                return;
            case 1:
                gg7 gg7Var2 = (gg7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj3;
                b4e b4eVar = (b4e) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (!loa.d(flb.boolTrue, tLObject) && (jxbVar == null || !"USERNAME_NOT_MODIFIED".equals(jxbVar.text))) {
                    pm.h3(new vd7(gg7Var2, jxbVar, eVar, b4eVar, runnable2, (byte) 0));
                    return;
                } else {
                    pm.h3(new dd7(gg7Var2, this.c, this.d, runnable, (byte) 16));
                    return;
                }
            case 2:
                final zxa zxaVar = (zxa) obj5;
                final bf bfVar = (bf) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.d;
                final long j = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.pva.run():void");
                    }
                });
                return;
            default:
                final ecf ecfVar = (ecf) obj5;
                final z77 z77Var = (z77) obj4;
                final d31 d31Var = (d31) obj3;
                final uf8 uf8Var = (uf8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                ecfVar.getClass();
                boolean z = tLObject instanceof qpd;
                final String str5 = this.d;
                final long j2 = this.c;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((qpd) tLObject).result;
                    if (arrayList.size() <= 0) {
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                uf8 uf8Var2 = uf8Var;
                                d31 d31Var2 = d31Var;
                                String str6 = str5;
                                z77 z77Var2 = z77Var;
                                ecf ecfVar2 = ecfVar;
                                ecfVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        fac facVar = z77Var2.k;
                                        facVar.translatedToLanguage = str6;
                                        facVar.translatedText = null;
                                        ecfVar2.getMessagesStorage().e2(d31Var2.a, z77Var2.k);
                                        ecfVar2.V.remove(d31Var2);
                                        pm.i3(uf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        fac facVar2 = z77Var2.k;
                                        facVar2.translatedToLanguage = str6;
                                        facVar2.translatedText = null;
                                        ecfVar2.getMessagesStorage().e2(d31Var2.a, z77Var2.k);
                                        ecfVar2.V.remove(d31Var2);
                                        pm.i3(uf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        pm.h3(new vi3(ecfVar, z77Var, str5, tL_textWithEntities, arrayList.get(0), d31Var, uf8Var, j2));
                        return;
                    }
                }
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        uf8 uf8Var2 = uf8Var;
                        d31 d31Var2 = d31Var;
                        String str6 = str5;
                        z77 z77Var2 = z77Var;
                        ecf ecfVar2 = ecfVar;
                        ecfVar2.getClass();
                        switch (b2) {
                            case 0:
                                fac facVar = z77Var2.k;
                                facVar.translatedToLanguage = str6;
                                facVar.translatedText = null;
                                ecfVar2.getMessagesStorage().e2(d31Var2.a, z77Var2.k);
                                ecfVar2.V.remove(d31Var2);
                                pm.i3(uf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                fac facVar2 = z77Var2.k;
                                facVar2.translatedToLanguage = str6;
                                facVar2.translatedText = null;
                                ecfVar2.getMessagesStorage().e2(d31Var2.a, z77Var2.k);
                                ecfVar2.V.remove(d31Var2);
                                pm.i3(uf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public na7(gg7 gg7Var, j0c j0cVar, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, u65 u65Var) {
        this.b = gg7Var;
        this.e = j0cVar;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.d = str;
        this.c = j;
        this.h = u65Var;
    }

    public na7(zxa zxaVar, bf bfVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = zxaVar;
        this.e = bfVar;
        this.f = document;
        this.d = str;
        this.g = str2;
        this.h = str3;
        this.c = j;
    }

    public na7(ecf ecfVar, z77 z77Var, String str, d31 d31Var, uf8 uf8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = ecfVar;
        this.e = z77Var;
        this.d = str;
        this.f = d31Var;
        this.g = uf8Var;
        this.c = j;
        this.h = tL_textWithEntities;
    }
}
