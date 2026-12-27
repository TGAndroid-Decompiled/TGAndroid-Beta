package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fn7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public fn7(kq7 kq7Var, long j, String str, Runnable runnable, e eVar, b0d b0dVar, Runnable runnable2) {
        this.b = kq7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = b0dVar;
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
                kq7 kq7Var = (kq7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                b0d b0dVar = (b0d) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    an.h3(new yn7(kq7Var, tL_error, eVar, b0dVar, runnable2, (byte) 0));
                    return;
                } else {
                    an.h3(new sn7(kq7Var, this.d, this.c, runnable, (byte) 16));
                    return;
                }
            case 1:
                kq7 kq7Var2 = (kq7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                lb5 lb5Var = (lb5) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (tL_inputChatPhoto == null) {
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                x9c x9cVar = updates.updates.get(i);
                                if (x9cVar instanceof bdc) {
                                    TLRPC.MessageAction messageAction = ((bdc) x9cVar).message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                        photo = messageAction.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (x9cVar instanceof edc) {
                                        TLRPC.MessageAction messageAction2 = ((edc) x9cVar).message.action;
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
                            TLRPC.PhotoSize y = hk4.y(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (y != null && fileLocation != null) {
                                kq7Var2.getFileLoader().getClass();
                                File M = hk4.M(y, null, true, true);
                                kq7Var2.getFileLoader().getClass();
                                hk4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String j = ayb.j(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String j2 = ayb.j(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                nz5.z().O(j, j2, oz5.i(y, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize y2 = hk4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                kq7Var2.getFileLoader().getClass();
                                File M2 = hk4.M(y2, null, true, true);
                                kq7Var2.getFileLoader().getClass();
                                hk4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                kq7Var2.getFileLoader().getClass();
                                new File(str).renameTo(hk4.M(videoSize, "mp4", true, true));
                            }
                            kq7Var2.W0(-this.d);
                        }
                    }
                    kq7Var2.f4(updates, false);
                    an.h3(new xd7(kq7Var2, lb5Var, (byte) 14));
                    return;
                }
                return;
            case 2:
                final geb gebVar = (geb) obj5;
                final df dfVar = (df) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j3 = this.d;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.mbb.run():void");
                    }
                });
                return;
            default:
                final l9e l9eVar = (l9e) obj5;
                final vh7 vh7Var = (vh7) obj4;
                final q41 q41Var = (q41) obj3;
                final gr8 gr8Var = (gr8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                l9eVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j4 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j5 = j4;
                                gr8 gr8Var2 = gr8Var;
                                q41 q41Var2 = q41Var;
                                String str6 = str5;
                                vh7 vh7Var2 = vh7Var;
                                l9e l9eVar2 = l9eVar;
                                l9eVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = vh7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        l9eVar2.getMessagesStorage().d2(q41Var2.a, vh7Var2.k);
                                        l9eVar2.R.remove(q41Var2);
                                        an.i3(gr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = vh7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        l9eVar2.getMessagesStorage().d2(q41Var2.a, vh7Var2.k);
                                        l9eVar2.R.remove(q41Var2);
                                        an.i3(gr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        an.h3(new in3(l9eVar, vh7Var, str5, tL_textWithEntities, arrayList.get(0), q41Var, gr8Var, j4));
                        return;
                    }
                }
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j5 = j4;
                        gr8 gr8Var2 = gr8Var;
                        q41 q41Var2 = q41Var;
                        String str6 = str5;
                        vh7 vh7Var2 = vh7Var;
                        l9e l9eVar2 = l9eVar;
                        l9eVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = vh7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                l9eVar2.getMessagesStorage().d2(q41Var2.a, vh7Var2.k);
                                l9eVar2.R.remove(q41Var2);
                                an.i3(gr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                return;
                            default:
                                TLRPC.Message message2 = vh7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                l9eVar2.getMessagesStorage().d2(q41Var2.a, vh7Var2.k);
                                l9eVar2.R.remove(q41Var2);
                                an.i3(gr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public fn7(kq7 kq7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, lb5 lb5Var) {
        this.b = kq7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = lb5Var;
    }

    public fn7(geb gebVar, df dfVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = gebVar;
        this.e = dfVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public fn7(l9e l9eVar, vh7 vh7Var, String str, q41 q41Var, gr8 gr8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = l9eVar;
        this.e = vh7Var;
        this.c = str;
        this.f = q41Var;
        this.g = gr8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
