package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class se7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public se7(qh7 qh7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = qh7Var;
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
                qh7 qh7Var = (qh7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    ul.e3(new cf7(qh7Var, tL_error, eVar, tL_channels_updateUsername, runnable2, (byte) 0));
                    return;
                } else {
                    ul.e3(new ye7(qh7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                qh7 qh7Var2 = (qh7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                dd5 dd5Var = (dd5) obj;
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
                            TLRPC.PhotoSize x = df4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                qh7Var2.getFileLoader().getClass();
                                File L = df4.L(x, null, true, true);
                                qh7Var2.getFileLoader().getClass();
                                df4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = to9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = to9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                rr5.z().O(l, l2, sr5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = df4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                qh7Var2.getFileLoader().getClass();
                                File L2 = df4.L(x2, null, true, true);
                                qh7Var2.getFileLoader().getClass();
                                df4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                qh7Var2.getFileLoader().getClass();
                                new File(str).renameTo(df4.L(videoSize, "mp4", true, true));
                            }
                            qh7Var2.U0(-this.d);
                        }
                    }
                    qh7Var2.Z3(updates, false);
                    ul.e3(new od7(qh7Var2, dd5Var, (byte) 0));
                    return;
                }
                return;
            case 2:
                final m2b m2bVar = (m2b) obj5;
                final wd wdVar = (wd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.tza.run():void");
                    }
                });
                return;
            default:
                final tcc tccVar = (tcc) obj5;
                final k97 k97Var = (k97) obj4;
                final z21 z21Var = (z21) obj3;
                final eh8 eh8Var = (eh8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                tccVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        ul.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                eh8 eh8Var2 = eh8Var;
                                z21 z21Var2 = z21Var;
                                String str6 = str5;
                                k97 k97Var2 = k97Var;
                                tcc tccVar2 = tccVar;
                                tccVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = k97Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        tccVar2.getMessagesStorage().a2(z21Var2.a, k97Var2.k);
                                        tccVar2.N.remove(z21Var2);
                                        ul.f3(eh8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = k97Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        tccVar2.getMessagesStorage().a2(z21Var2.a, k97Var2.k);
                                        tccVar2.N.remove(z21Var2);
                                        ul.f3(eh8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        ul.e3(new ij3(tccVar, k97Var, str5, tL_textWithEntities, arrayList.get(0), z21Var, eh8Var, j2));
                        return;
                    }
                }
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        eh8 eh8Var2 = eh8Var;
                        z21 z21Var2 = z21Var;
                        String str6 = str5;
                        k97 k97Var2 = k97Var;
                        tcc tccVar2 = tccVar;
                        tccVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = k97Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                tccVar2.getMessagesStorage().a2(z21Var2.a, k97Var2.k);
                                tccVar2.N.remove(z21Var2);
                                ul.f3(eh8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = k97Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                tccVar2.getMessagesStorage().a2(z21Var2.a, k97Var2.k);
                                tccVar2.N.remove(z21Var2);
                                ul.f3(eh8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public se7(qh7 qh7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, dd5 dd5Var) {
        this.b = qh7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = dd5Var;
    }

    public se7(m2b m2bVar, wd wdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = m2bVar;
        this.e = wdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public se7(tcc tccVar, k97 k97Var, String str, z21 z21Var, eh8 eh8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = tccVar;
        this.e = k97Var;
        this.c = str;
        this.f = z21Var;
        this.g = eh8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
