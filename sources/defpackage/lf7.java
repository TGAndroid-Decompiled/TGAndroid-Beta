package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class lf7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public lf7(li7 li7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = li7Var;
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
                li7 li7Var = (li7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    am.f3(new vf7(li7Var, tL_error, eVar, tL_channels_updateUsername, runnable2, (byte) 0));
                    return;
                } else {
                    am.f3(new rf7(li7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                li7 li7Var2 = (li7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                cb5 cb5Var = (cb5) obj;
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
                            TLRPC.PhotoSize x = gf4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                li7Var2.getFileLoader().getClass();
                                File L = gf4.L(x, null, true, true);
                                li7Var2.getFileLoader().getClass();
                                gf4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = gp9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = gp9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                us5.z().O(l, l2, vs5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = gf4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                li7Var2.getFileLoader().getClass();
                                File L2 = gf4.L(x2, null, true, true);
                                li7Var2.getFileLoader().getClass();
                                gf4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                li7Var2.getFileLoader().getClass();
                                new File(str).renameTo(gf4.L(videoSize, "mp4", true, true));
                            }
                            li7Var2.U0(-this.d);
                        }
                    }
                    li7Var2.Z3(updates, false);
                    am.f3(new zd7(li7Var2, cb5Var, (byte) 3));
                    return;
                }
                return;
            case 2:
                final d3b d3bVar = (d3b) obj5;
                final ce ceVar = (ce) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.i0b.run():void");
                    }
                });
                return;
            default:
                final hdc hdcVar = (hdc) obj5;
                final ca7 ca7Var = (ca7) obj4;
                final e31 e31Var = (e31) obj3;
                final ai8 ai8Var = (ai8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                hdcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                ai8 ai8Var2 = ai8Var;
                                e31 e31Var2 = e31Var;
                                String str6 = str5;
                                ca7 ca7Var2 = ca7Var;
                                hdc hdcVar2 = hdcVar;
                                hdcVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = ca7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        hdcVar2.getMessagesStorage().a2(e31Var2.a, ca7Var2.k);
                                        hdcVar2.N.remove(e31Var2);
                                        am.g3(ai8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = ca7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        hdcVar2.getMessagesStorage().a2(e31Var2.a, ca7Var2.k);
                                        hdcVar2.N.remove(e31Var2);
                                        am.g3(ai8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        am.f3(new mj3(hdcVar, ca7Var, str5, tL_textWithEntities, arrayList.get(0), e31Var, ai8Var, j2));
                        return;
                    }
                }
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        ai8 ai8Var2 = ai8Var;
                        e31 e31Var2 = e31Var;
                        String str6 = str5;
                        ca7 ca7Var2 = ca7Var;
                        hdc hdcVar2 = hdcVar;
                        hdcVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = ca7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                hdcVar2.getMessagesStorage().a2(e31Var2.a, ca7Var2.k);
                                hdcVar2.N.remove(e31Var2);
                                am.g3(ai8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = ca7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                hdcVar2.getMessagesStorage().a2(e31Var2.a, ca7Var2.k);
                                hdcVar2.N.remove(e31Var2);
                                am.g3(ai8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public lf7(li7 li7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, cb5 cb5Var) {
        this.b = li7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = cb5Var;
    }

    public lf7(d3b d3bVar, ce ceVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = d3bVar;
        this.e = ceVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public lf7(hdc hdcVar, ca7 ca7Var, String str, e31 e31Var, ai8 ai8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = hdcVar;
        this.e = ca7Var;
        this.c = str;
        this.f = e31Var;
        this.g = ai8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
