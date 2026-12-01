package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class fd7 implements RequestDelegate {
    public final byte a = 3;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public fd7(fg7 fg7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = fg7Var;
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
                fg7 fg7Var = (fg7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    gl.d3(new wd7((Object) fg7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    return;
                } else {
                    gl.d3(new md7(fg7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                fg7 fg7Var2 = (fg7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                ql4 ql4Var = (ql4) obj;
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
                            TLRPC.PhotoSize x = vd4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                fg7Var2.getFileLoader().getClass();
                                File L = vd4.L(x, null, true, true);
                                fg7Var2.getFileLoader().getClass();
                                vd4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = mm9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = mm9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                iq5.z().N(k, k2, jq5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = vd4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                fg7Var2.getFileLoader().getClass();
                                File L2 = vd4.L(x2, null, true, true);
                                fg7Var2.getFileLoader().getClass();
                                vd4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                fg7Var2.getFileLoader().getClass();
                                new File(str).renameTo(vd4.L(videoSize, "mp4", true, true));
                            }
                            fg7Var2.U0(-this.d);
                        }
                    }
                    fg7Var2.Y3(updates, false);
                    gl.d3(new tq6(fg7Var2, ql4Var, (byte) 28));
                    return;
                }
                return;
            case 2:
                final wza wzaVar = (wza) obj5;
                final hd hdVar = (hd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.cxa.run():void");
                    }
                });
                return;
            default:
                final dac dacVar = (dac) obj5;
                final a87 a87Var = (a87) obj4;
                final h21 h21Var = (h21) obj3;
                final ye8 ye8Var = (ye8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                dacVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                ye8 ye8Var2 = ye8Var;
                                h21 h21Var2 = h21Var;
                                String str6 = str5;
                                a87 a87Var2 = a87Var;
                                dac dacVar2 = dacVar;
                                dacVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = a87Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        dacVar2.getMessagesStorage().Z1(h21Var2.a, a87Var2.k);
                                        dacVar2.M.remove(h21Var2);
                                        gl.e3(ye8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = a87Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        dacVar2.getMessagesStorage().Z1(h21Var2.a, a87Var2.k);
                                        dacVar2.M.remove(h21Var2);
                                        gl.e3(ye8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        gl.d3(new ji3(dacVar, a87Var, str5, tL_textWithEntities, arrayList.get(0), h21Var, ye8Var, j2));
                        return;
                    }
                }
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        ye8 ye8Var2 = ye8Var;
                        h21 h21Var2 = h21Var;
                        String str6 = str5;
                        a87 a87Var2 = a87Var;
                        dac dacVar2 = dacVar;
                        dacVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = a87Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                dacVar2.getMessagesStorage().Z1(h21Var2.a, a87Var2.k);
                                dacVar2.M.remove(h21Var2);
                                gl.e3(ye8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = a87Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                dacVar2.getMessagesStorage().Z1(h21Var2.a, a87Var2.k);
                                dacVar2.M.remove(h21Var2);
                                gl.e3(ye8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public fd7(fg7 fg7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, ql4 ql4Var) {
        this.b = fg7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = ql4Var;
    }

    public fd7(wza wzaVar, hd hdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = wzaVar;
        this.e = hdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public fd7(dac dacVar, a87 a87Var, String str, h21 h21Var, ye8 ye8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = dacVar;
        this.e = a87Var;
        this.c = str;
        this.f = h21Var;
        this.g = ye8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
