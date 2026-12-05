package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class ie7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ie7(kh7 kh7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = kh7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tL_channels_updateUsername;
        this.f = runnable2;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.Photo photo;
        TLRPC.VideoSize videoSize;
        boolean z2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                kh7 kh7Var = (kh7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    pl.e3(new ze7(kh7Var, tL_error, eVar, tL_channels_updateUsername, runnable2, (byte) 0));
                    return;
                } else {
                    pl.e3(new ke7(kh7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                kh7 kh7Var2 = (kh7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                xc5 xc5Var = (xc5) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (tL_inputChatPhoto == null) {
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewChannelMessage) update).message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                        photo = messageAction.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (update instanceof TL_update.TL_updateNewMessage) {
                                        TLRPC.MessageAction messageAction2 = ((TL_update.TL_updateNewMessage) update).message.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                            photo = messageAction2.photo;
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
                                kh7Var2.Z3(updates, z);
                                pl.e3(new fd7(kh7Var2, xc5Var, (byte) 1));
                                return;
                            }
                            photo = null;
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize x = ze4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                kh7Var2.getFileLoader().getClass();
                                File L = ze4.L(x, null, true, true);
                                kh7Var2.getFileLoader().getClass();
                                ze4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = io9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = io9.k(sb2, x.location.local_id, "@50_50");
                                z2 = true;
                                kr5.z().O(k, k2, lr5.i(x, photo), true);
                            } else {
                                z2 = true;
                            }
                            TLRPC.PhotoSize x2 = ze4.x(photo.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                kh7Var2.getFileLoader().getClass();
                                File L2 = ze4.L(x2, null, z2, z2);
                                kh7Var2.getFileLoader().getClass();
                                ze4.L(fileLocation2, null, z2, z2).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                kh7Var2.getFileLoader().getClass();
                                new File(str).renameTo(ze4.L(videoSize, "mp4", z2, z2));
                            }
                            kh7Var2.U0(-this.d);
                            z = false;
                            kh7Var2.Z3(updates, z);
                            pl.e3(new fd7(kh7Var2, xc5Var, (byte) 1));
                            return;
                        }
                    }
                    z = false;
                    kh7Var2.Z3(updates, z);
                    pl.e3(new fd7(kh7Var2, xc5Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                final d2b d2bVar = (d2b) obj5;
                final qd qdVar = (qd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.kza.run():void");
                    }
                });
                return;
            default:
                final ncc nccVar = (ncc) obj5;
                final e97 e97Var = (e97) obj4;
                final u21 u21Var = (u21) obj3;
                final xg8 xg8Var = (xg8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                nccVar.getClass();
                boolean z3 = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z3) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                xg8 xg8Var2 = xg8Var;
                                u21 u21Var2 = u21Var;
                                String str6 = str5;
                                e97 e97Var2 = e97Var;
                                ncc nccVar2 = nccVar;
                                nccVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = e97Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        nccVar2.getMessagesStorage().a2(u21Var2.a, e97Var2.k);
                                        nccVar2.N.remove(u21Var2);
                                        pl.f3(xg8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = e97Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        nccVar2.getMessagesStorage().a2(u21Var2.a, e97Var2.k);
                                        nccVar2.N.remove(u21Var2);
                                        pl.f3(xg8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        pl.e3(new cj3(nccVar, e97Var, str5, tL_textWithEntities, arrayList.get(0), u21Var, xg8Var, j2));
                        return;
                    }
                }
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        xg8 xg8Var2 = xg8Var;
                        u21 u21Var2 = u21Var;
                        String str6 = str5;
                        e97 e97Var2 = e97Var;
                        ncc nccVar2 = nccVar;
                        nccVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = e97Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                nccVar2.getMessagesStorage().a2(u21Var2.a, e97Var2.k);
                                nccVar2.N.remove(u21Var2);
                                pl.f3(xg8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = e97Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                nccVar2.getMessagesStorage().a2(u21Var2.a, e97Var2.k);
                                nccVar2.N.remove(u21Var2);
                                pl.f3(xg8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public ie7(kh7 kh7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, xc5 xc5Var) {
        this.b = kh7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = xc5Var;
    }

    public ie7(d2b d2bVar, qd qdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = d2bVar;
        this.e = qdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public ie7(ncc nccVar, e97 e97Var, String str, u21 u21Var, xg8 xg8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = nccVar;
        this.e = e97Var;
        this.c = str;
        this.f = u21Var;
        this.g = xg8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
