package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class fd7 implements RequestDelegate {
    public final byte a = 0;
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
                tb5 tb5Var = (tb5) obj;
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
                            TLRPC.PhotoSize x = ud4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                fg7Var2.getFileLoader().getClass();
                                File L = ud4.L(x, null, true, true);
                                fg7Var2.getFileLoader().getClass();
                                ud4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = nm9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = nm9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                hq5.z().N(k, k2, iq5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = ud4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                fg7Var2.getFileLoader().getClass();
                                File L2 = ud4.L(x2, null, true, true);
                                fg7Var2.getFileLoader().getClass();
                                ud4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                fg7Var2.getFileLoader().getClass();
                                new File(str).renameTo(ud4.L(videoSize, "mp4", true, true));
                            }
                            fg7Var2.U0(-this.d);
                        }
                    }
                    fg7Var2.Y3(updates, false);
                    gl.d3(new sq6(fg7Var2, tb5Var, (byte) 28));
                    return;
                }
                return;
            case 2:
                final xza xzaVar = (xza) obj5;
                final hd hdVar = (hd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.dxa.run():void");
                    }
                });
                return;
            default:
                final gac gacVar = (gac) obj5;
                final z77 z77Var = (z77) obj4;
                final h21 h21Var = (h21) obj3;
                final ze8 ze8Var = (ze8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                gacVar.getClass();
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
                                ze8 ze8Var2 = ze8Var;
                                h21 h21Var2 = h21Var;
                                String str6 = str5;
                                z77 z77Var2 = z77Var;
                                gac gacVar2 = gacVar;
                                gacVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = z77Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        gacVar2.getMessagesStorage().Z1(h21Var2.a, z77Var2.k);
                                        gacVar2.M.remove(h21Var2);
                                        gl.e3(ze8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = z77Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        gacVar2.getMessagesStorage().Z1(h21Var2.a, z77Var2.k);
                                        gacVar2.M.remove(h21Var2);
                                        gl.e3(ze8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        gl.d3(new ji3(gacVar, z77Var, str5, tL_textWithEntities, arrayList.get(0), h21Var, ze8Var, j2));
                        return;
                    }
                }
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        ze8 ze8Var2 = ze8Var;
                        h21 h21Var2 = h21Var;
                        String str6 = str5;
                        z77 z77Var2 = z77Var;
                        gac gacVar2 = gacVar;
                        gacVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = z77Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                gacVar2.getMessagesStorage().Z1(h21Var2.a, z77Var2.k);
                                gacVar2.M.remove(h21Var2);
                                gl.e3(ze8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = z77Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                gacVar2.getMessagesStorage().Z1(h21Var2.a, z77Var2.k);
                                gacVar2.M.remove(h21Var2);
                                gl.e3(ze8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public fd7(fg7 fg7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, tb5 tb5Var) {
        this.b = fg7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = tb5Var;
    }

    public fd7(xza xzaVar, hd hdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = xzaVar;
        this.e = hdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public fd7(gac gacVar, z77 z77Var, String str, h21 h21Var, ze8 ze8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = gacVar;
        this.e = z77Var;
        this.c = str;
        this.f = h21Var;
        this.g = ze8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
