package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.ui.ActionBar.e;
public final class nh7 implements RequestDelegate {
    public final byte a = 3;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public nh7(pk7 pk7Var, long j, String str, Runnable runnable, e eVar, TLMethod_channels_updateUsername tLMethod_channels_updateUsername, Runnable runnable2) {
        this.b = pk7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tLMethod_channels_updateUsername;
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
                pk7 pk7Var = (pk7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = (TLMethod_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    bm.g3(new di7((byte) 1, pk7Var, eVar, tLMethod_channels_updateUsername, runnable2, tL_error));
                    return;
                } else {
                    bm.g3(new ph7(pk7Var, this.d, this.c, runnable, (byte) 16));
                    return;
                }
            case 1:
                pk7 pk7Var2 = (pk7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                ya5 ya5Var = (ya5) obj;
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
                            TLRPC.PhotoSize y = uf4.y(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (y != null && fileLocation != null) {
                                pk7Var2.getFileLoader().getClass();
                                File M = uf4.M(y, null, true, true);
                                pk7Var2.getFileLoader().getClass();
                                uf4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = nu9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String l2 = nu9.l(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                fu5.z().O(l, l2, gu5.i(y, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize y2 = uf4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                pk7Var2.getFileLoader().getClass();
                                File M2 = uf4.M(y2, null, true, true);
                                pk7Var2.getFileLoader().getClass();
                                uf4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                pk7Var2.getFileLoader().getClass();
                                new File(str).renameTo(uf4.M(videoSize, "mp4", true, true));
                            }
                            pk7Var2.U0(-this.d);
                        }
                    }
                    pk7Var2.b4(updates, false);
                    bm.g3(new uf7(pk7Var2, ya5Var, (byte) 2));
                    return;
                }
                return;
            case 2:
                final o6b o6bVar = (o6b) obj5;
                final de deVar = (de) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.w3b.run():void");
                    }
                });
                return;
            default:
                final aic aicVar = (aic) obj5;
                final fc7 fc7Var = (fc7) obj4;
                final b31 b31Var = (b31) obj3;
                final xk8 xk8Var = (xk8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                aicVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                xk8 xk8Var2 = xk8Var;
                                b31 b31Var2 = b31Var;
                                String str6 = str5;
                                fc7 fc7Var2 = fc7Var;
                                aic aicVar2 = aicVar;
                                aicVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = fc7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        aicVar2.getMessagesStorage().c2(b31Var2.a, fc7Var2.k);
                                        aicVar2.N.remove(b31Var2);
                                        bm.h3(xk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = fc7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        aicVar2.getMessagesStorage().c2(b31Var2.a, fc7Var2.k);
                                        aicVar2.N.remove(b31Var2);
                                        bm.h3(xk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        bm.g3(new wj3(aicVar, fc7Var, str5, tL_textWithEntities, arrayList.get(0), b31Var, xk8Var, j2));
                        return;
                    }
                }
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        xk8 xk8Var2 = xk8Var;
                        b31 b31Var2 = b31Var;
                        String str6 = str5;
                        fc7 fc7Var2 = fc7Var;
                        aic aicVar2 = aicVar;
                        aicVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = fc7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                aicVar2.getMessagesStorage().c2(b31Var2.a, fc7Var2.k);
                                aicVar2.N.remove(b31Var2);
                                bm.h3(xk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = fc7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                aicVar2.getMessagesStorage().c2(b31Var2.a, fc7Var2.k);
                                aicVar2.N.remove(b31Var2);
                                bm.h3(xk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public nh7(pk7 pk7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, ya5 ya5Var) {
        this.b = pk7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = ya5Var;
    }

    public nh7(o6b o6bVar, de deVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = o6bVar;
        this.e = deVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public nh7(aic aicVar, fc7 fc7Var, String str, b31 b31Var, xk8 xk8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = aicVar;
        this.e = fc7Var;
        this.c = str;
        this.f = b31Var;
        this.g = xk8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
