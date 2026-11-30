package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class ec7 implements RequestDelegate {
    public final byte a = 0;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ec7(ef7 ef7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ef7Var;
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
                ef7 ef7Var = (ef7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    hl.d3(new vc7((Object) ef7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    return;
                } else {
                    hl.d3(new lc7(ef7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                ef7 ef7Var2 = (ef7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                qm4 qm4Var = (qm4) obj;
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
                            TLRPC.PhotoSize x = zc4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                ef7Var2.getFileLoader().getClass();
                                File K = zc4.K(x, null, true, true);
                                ef7Var2.getFileLoader().getClass();
                                zc4.K(fileLocation, null, true, true).renameTo(K);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = jl9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = jl9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                lp5.z().N(k, k2, mp5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = zc4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                ef7Var2.getFileLoader().getClass();
                                File K2 = zc4.K(x2, null, true, true);
                                ef7Var2.getFileLoader().getClass();
                                zc4.K(fileLocation2, null, true, true).renameTo(K2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ef7Var2.getFileLoader().getClass();
                                new File(str).renameTo(zc4.K(videoSize, "mp4", true, true));
                            }
                            ef7Var2.U0(-this.d);
                        }
                    }
                    ef7Var2.Y3(updates, false);
                    hl.d3(new vp6(ef7Var2, qm4Var, (byte) 29));
                    return;
                }
                return;
            case 2:
                final sya syaVar = (sya) obj5;
                final id idVar = (id) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.yva.run():void");
                    }
                });
                return;
            default:
                final y8c y8cVar = (y8c) obj5;
                final a77 a77Var = (a77) obj4;
                final w11 w11Var = (w11) obj3;
                final ud8 ud8Var = (ud8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                y8cVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        hl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                ud8 ud8Var2 = ud8Var;
                                w11 w11Var2 = w11Var;
                                String str6 = str5;
                                a77 a77Var2 = a77Var;
                                y8c y8cVar2 = y8cVar;
                                y8cVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = a77Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        y8cVar2.getMessagesStorage().Z1(w11Var2.a, a77Var2.k);
                                        y8cVar2.M.remove(w11Var2);
                                        hl.e3(ud8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = a77Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        y8cVar2.getMessagesStorage().Z1(w11Var2.a, a77Var2.k);
                                        y8cVar2.M.remove(w11Var2);
                                        hl.e3(ud8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        hl.d3(new qh3(y8cVar, a77Var, str5, tL_textWithEntities, arrayList.get(0), w11Var, ud8Var, j2));
                        return;
                    }
                }
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        ud8 ud8Var2 = ud8Var;
                        w11 w11Var2 = w11Var;
                        String str6 = str5;
                        a77 a77Var2 = a77Var;
                        y8c y8cVar2 = y8cVar;
                        y8cVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = a77Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                y8cVar2.getMessagesStorage().Z1(w11Var2.a, a77Var2.k);
                                y8cVar2.M.remove(w11Var2);
                                hl.e3(ud8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = a77Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                y8cVar2.getMessagesStorage().Z1(w11Var2.a, a77Var2.k);
                                y8cVar2.M.remove(w11Var2);
                                hl.e3(ud8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public ec7(ef7 ef7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, qm4 qm4Var) {
        this.b = ef7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = qm4Var;
    }

    public ec7(sya syaVar, id idVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = syaVar;
        this.e = idVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public ec7(y8c y8cVar, a77 a77Var, String str, w11 w11Var, ud8 ud8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = y8cVar;
        this.e = a77Var;
        this.c = str;
        this.f = w11Var;
        this.g = ud8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
