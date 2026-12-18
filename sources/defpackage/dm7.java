package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class dm7 implements RequestDelegate {
    public final byte a = 3;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public dm7(ep7 ep7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ep7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tL_channels_updateUsername;
        this.f = runnable2;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        TLRPC.Photo photo;
        TLRPC.VideoSize videoSize;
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
                ep7 ep7Var = (ep7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    cm.f3(new nm7(ep7Var, tL_error, eVar, tL_channels_updateUsername, runnable2, (byte) 0));
                    return;
                } else {
                    cm.f3(new jm7(ep7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                ep7 ep7Var2 = (ep7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                ff5 ff5Var = (ff5) obj;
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
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize x = kj4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                ep7Var2.getFileLoader().getClass();
                                File L = kj4.L(x, null, true, true);
                                ep7Var2.getFileLoader().getClass();
                                kj4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String h = cyb.h(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String h2 = cyb.h(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                py5.z().O(h, h2, qy5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = kj4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                ep7Var2.getFileLoader().getClass();
                                File L2 = kj4.L(x2, null, true, true);
                                ep7Var2.getFileLoader().getClass();
                                kj4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ep7Var2.getFileLoader().getClass();
                                new File(str).renameTo(kj4.L(videoSize, "mp4", true, true));
                            }
                            ep7Var2.U0(-this.d);
                        }
                    }
                    ep7Var2.Z3(updates, false);
                    cm.f3(new kg7(ep7Var2, ff5Var, (byte) 11));
                    return;
                }
                return;
            case 2:
                final pcb pcbVar = (pcb) obj5;
                final ee eeVar = (ee) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.u9b.run():void");
                    }
                });
                return;
            default:
                final boc bocVar = (boc) obj5;
                final ug7 ug7Var = (ug7) obj4;
                final w31 w31Var = (w31) obj3;
                final xp8 xp8Var = (xp8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                bocVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                xp8 xp8Var2 = xp8Var;
                                w31 w31Var2 = w31Var;
                                String str6 = str5;
                                ug7 ug7Var2 = ug7Var;
                                boc bocVar2 = bocVar;
                                bocVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = ug7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        bocVar2.getMessagesStorage().c2(w31Var2.a, ug7Var2.k);
                                        bocVar2.Q.remove(w31Var2);
                                        cm.g3(xp8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = ug7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        bocVar2.getMessagesStorage().c2(w31Var2.a, ug7Var2.k);
                                        bocVar2.Q.remove(w31Var2);
                                        cm.g3(xp8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        cm.f3(new nm3(bocVar, ug7Var, str5, tL_textWithEntities, arrayList.get(0), w31Var, xp8Var, j2));
                        return;
                    }
                }
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        xp8 xp8Var2 = xp8Var;
                        w31 w31Var2 = w31Var;
                        String str6 = str5;
                        ug7 ug7Var2 = ug7Var;
                        boc bocVar2 = bocVar;
                        bocVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = ug7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                bocVar2.getMessagesStorage().c2(w31Var2.a, ug7Var2.k);
                                bocVar2.Q.remove(w31Var2);
                                cm.g3(xp8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = ug7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                bocVar2.getMessagesStorage().c2(w31Var2.a, ug7Var2.k);
                                bocVar2.Q.remove(w31Var2);
                                cm.g3(xp8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public dm7(ep7 ep7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, ff5 ff5Var) {
        this.b = ep7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = ff5Var;
    }

    public dm7(pcb pcbVar, ee eeVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = pcbVar;
        this.e = eeVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public dm7(boc bocVar, ug7 ug7Var, String str, w31 w31Var, xp8 xp8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = bocVar;
        this.e = ug7Var;
        this.c = str;
        this.f = w31Var;
        this.g = xp8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
