package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.ui.ActionBar.e;
public final class on7 implements RequestDelegate {
    public final byte a = 3;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public on7(pq7 pq7Var, long j, String str, Runnable runnable, e eVar, TLMethod_channels_updateUsername tLMethod_channels_updateUsername, Runnable runnable2) {
        this.b = pq7Var;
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
                pq7 pq7Var = (pq7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = (TLMethod_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    cn.g3(new fo7((byte) 1, pq7Var, eVar, tLMethod_channels_updateUsername, runnable2, tL_error));
                    return;
                } else {
                    cn.g3(new qn7(pq7Var, this.d, this.c, runnable, (byte) 16));
                    return;
                }
            case 1:
                pq7 pq7Var2 = (pq7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                rb5 rb5Var = (rb5) obj;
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
                            TLRPC.PhotoSize y = ok4.y(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (y != null && fileLocation != null) {
                                pq7Var2.getFileLoader().getClass();
                                File M = ok4.M(y, null, true, true);
                                pq7Var2.getFileLoader().getClass();
                                ok4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String i2 = xyb.i(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String i3 = xyb.i(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                wz5.z().O(i2, i3, xz5.i(y, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize y2 = ok4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                pq7Var2.getFileLoader().getClass();
                                File M2 = ok4.M(y2, null, true, true);
                                pq7Var2.getFileLoader().getClass();
                                ok4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                pq7Var2.getFileLoader().getClass();
                                new File(str).renameTo(ok4.M(videoSize, "mp4", true, true));
                            }
                            pq7Var2.V0(-this.d);
                        }
                    }
                    pq7Var2.d4(updates, false);
                    cn.g3(new fe7(pq7Var2, rb5Var, (byte) 11));
                    return;
                }
                return;
            case 2:
                final meb mebVar = (meb) obj5;
                final ef efVar = (ef) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.tbb.run():void");
                    }
                });
                return;
            default:
                final hqc hqcVar = (hqc) obj5;
                final fi7 fi7Var = (fi7) obj4;
                final w41 w41Var = (w41) obj3;
                final lr8 lr8Var = (lr8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                hqcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                lr8 lr8Var2 = lr8Var;
                                w41 w41Var2 = w41Var;
                                String str6 = str5;
                                fi7 fi7Var2 = fi7Var;
                                hqc hqcVar2 = hqcVar;
                                hqcVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = fi7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        hqcVar2.getMessagesStorage().c2(w41Var2.a, fi7Var2.k);
                                        hqcVar2.Q.remove(w41Var2);
                                        cn.h3(lr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = fi7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        hqcVar2.getMessagesStorage().c2(w41Var2.a, fi7Var2.k);
                                        hqcVar2.Q.remove(w41Var2);
                                        cn.h3(lr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        cn.g3(new pn3(hqcVar, fi7Var, str5, tL_textWithEntities, arrayList.get(0), w41Var, lr8Var, j2));
                        return;
                    }
                }
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        lr8 lr8Var2 = lr8Var;
                        w41 w41Var2 = w41Var;
                        String str6 = str5;
                        fi7 fi7Var2 = fi7Var;
                        hqc hqcVar2 = hqcVar;
                        hqcVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = fi7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                hqcVar2.getMessagesStorage().c2(w41Var2.a, fi7Var2.k);
                                hqcVar2.Q.remove(w41Var2);
                                cn.h3(lr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = fi7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                hqcVar2.getMessagesStorage().c2(w41Var2.a, fi7Var2.k);
                                hqcVar2.Q.remove(w41Var2);
                                cn.h3(lr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public on7(pq7 pq7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, rb5 rb5Var) {
        this.b = pq7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = rb5Var;
    }

    public on7(meb mebVar, ef efVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = mebVar;
        this.e = efVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public on7(hqc hqcVar, fi7 fi7Var, String str, w41 w41Var, lr8 lr8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = hqcVar;
        this.e = fi7Var;
        this.c = str;
        this.f = w41Var;
        this.g = lr8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
