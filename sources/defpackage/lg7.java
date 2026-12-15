package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class lg7 implements RequestDelegate {
    public final byte a = 3;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public lg7(lj7 lj7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = lj7Var;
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
                lj7 lj7Var = (lj7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    bm.f3(new vg7(lj7Var, tL_error, eVar, tL_channels_updateUsername, runnable2, (byte) 0));
                    return;
                } else {
                    bm.f3(new rg7(lj7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                lj7 lj7Var2 = (lj7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                wb5 wb5Var = (wb5) obj;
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
                            TLRPC.PhotoSize x = wf4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                lj7Var2.getFileLoader().getClass();
                                File L = wf4.L(x, null, true, true);
                                lj7Var2.getFileLoader().getClass();
                                wf4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = ps9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = ps9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                rt5.z().O(k, k2, st5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = wf4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                lj7Var2.getFileLoader().getClass();
                                File L2 = wf4.L(x2, null, true, true);
                                lj7Var2.getFileLoader().getClass();
                                wf4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                lj7Var2.getFileLoader().getClass();
                                new File(str).renameTo(wf4.L(videoSize, "mp4", true, true));
                            }
                            lj7Var2.U0(-this.d);
                        }
                    }
                    lj7Var2.Z3(updates, false);
                    bm.f3(new af7(lj7Var2, wb5Var, (byte) 2));
                    return;
                }
                return;
            case 2:
                final s4b s4bVar = (s4b) obj5;
                final de deVar = (de) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1b.run():void");
                    }
                });
                return;
            default:
                final hfc hfcVar = (hfc) obj5;
                final ab7 ab7Var = (ab7) obj4;
                final e31 e31Var = (e31) obj3;
                final ej8 ej8Var = (ej8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                hfcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                ej8 ej8Var2 = ej8Var;
                                e31 e31Var2 = e31Var;
                                String str6 = str5;
                                ab7 ab7Var2 = ab7Var;
                                hfc hfcVar2 = hfcVar;
                                hfcVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = ab7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        hfcVar2.getMessagesStorage().c2(e31Var2.a, ab7Var2.k);
                                        hfcVar2.N.remove(e31Var2);
                                        bm.g3(ej8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = ab7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        hfcVar2.getMessagesStorage().c2(e31Var2.a, ab7Var2.k);
                                        hfcVar2.N.remove(e31Var2);
                                        bm.g3(ej8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        bm.f3(new ak3(hfcVar, ab7Var, str5, tL_textWithEntities, arrayList.get(0), e31Var, ej8Var, j2));
                        return;
                    }
                }
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        ej8 ej8Var2 = ej8Var;
                        e31 e31Var2 = e31Var;
                        String str6 = str5;
                        ab7 ab7Var2 = ab7Var;
                        hfc hfcVar2 = hfcVar;
                        hfcVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = ab7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                hfcVar2.getMessagesStorage().c2(e31Var2.a, ab7Var2.k);
                                hfcVar2.N.remove(e31Var2);
                                bm.g3(ej8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = ab7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                hfcVar2.getMessagesStorage().c2(e31Var2.a, ab7Var2.k);
                                hfcVar2.N.remove(e31Var2);
                                bm.g3(ej8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public lg7(lj7 lj7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, wb5 wb5Var) {
        this.b = lj7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = wb5Var;
    }

    public lg7(s4b s4bVar, de deVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = s4bVar;
        this.e = deVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public lg7(hfc hfcVar, ab7 ab7Var, String str, e31 e31Var, ej8 ej8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = hfcVar;
        this.e = ab7Var;
        this.c = str;
        this.f = e31Var;
        this.g = ej8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
