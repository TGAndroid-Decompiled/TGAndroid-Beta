package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_addPollAnswer;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_sendInlineBotResult;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
import org.telegram.tlgen.TLMethod_messages_sendReaction;
import org.telegram.tlgen.TLMethod_messages_sendScreenshotNotification;
import org.telegram.tlgen.TLMethod_messages_sendVote;
import org.telegram.tlgen.TLMethod_messages_uploadMedia;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
public final class pia extends zg0 implements tw7 {
    public static final wr3 J = new wr3("mediaSendQueue");
    public static final ThreadPoolExecutor K;
    public static volatile pia[] L;
    public final kp6 E;
    public final HashMap F;
    public final HashMap G;
    public final eq H;
    public final HashMap I;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final kp6 f;
    public final kp6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final kp6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        K = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        L = new pia[4];
    }

    public pia(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new kp6();
        this.h = new kp6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new kp6();
        this.y = new HashMap();
        this.E = new kp6();
        this.F = new HashMap();
        this.G = new HashMap();
        this.H = new eq(new hm8(this, (byte) 16));
        this.I = new HashMap();
        bm.g3(new jha(this, (byte) 0));
    }

    public static void A0(TLRPC.Message message, SerializedData serializedData) {
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia == null) {
            new TLRPC.TL_messageMediaEmpty().serializeToStream(serializedData);
        } else {
            messageMedia.serializeToStream(serializedData);
        }
        String str = message.message;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        String str3 = message.attachPath;
        if (str3 != null) {
            str2 = str3;
        }
        serializedData.writeString(str2);
        int size = message.entities.size();
        serializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            message.entities.get(i).serializeToStream(serializedData);
        }
    }

    public static pia B(int i) {
        pia piaVar;
        pia piaVar2 = L[i];
        if (piaVar2 == null) {
            synchronized (pia.class) {
                piaVar = L[i];
                if (piaVar == null) {
                    pia[] piaVarArr = L;
                    pia piaVar3 = new pia(i);
                    piaVarArr[i] = piaVar3;
                    piaVar = piaVar3;
                }
            }
            return piaVar;
        }
        return piaVar2;
    }

    public static String C(k5 k5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        String str;
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF U1 = yd2.U1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                uf4.I(k5Var.a);
                File M = uf4.M(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(M);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / U1.x, options.outHeight / U1.y);
                if (max < 1.0f) {
                    max = 1.0f;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = (int) max;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                FileInputStream fileInputStream2 = new FileInputStream(M);
                bitmapArr[0] = BitmapFactory.decodeStream(fileInputStream2, null, options);
                fileInputStream2.close();
            } catch (Throwable unused) {
            }
        }
        Locale locale = Locale.US;
        if (z) {
            str = "%d_%d@%d_%d_b";
        } else {
            str = "%d_%d@%d_%d";
        }
        return String.format(locale, str, Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (U1.x / bm.p)), Integer.valueOf((int) (U1.y / bm.p)));
    }

    public static long D() {
        long j = 0;
        while (j == 0) {
            j = Utilities.b.nextLong();
        }
        return j;
    }

    public static TLRPC.PhotoSize F(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
                if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoPathSize) && !(photoSize instanceof TLRPC.TL_photoSizeEmpty) && photoSize.location != null) {
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        return photoSize;
                    }
                    TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
                    tL_photoSize_layer127.type = photoSize.type;
                    tL_photoSize_layer127.w = photoSize.w;
                    tL_photoSize_layer127.h = photoSize.h;
                    tL_photoSize_layer127.size = photoSize.size;
                    byte[] bArr = photoSize.bytes;
                    tL_photoSize_layer127.bytes = bArr;
                    if (bArr == null) {
                        tL_photoSize_layer127.bytes = new byte[0];
                    }
                    TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                    tL_photoSize_layer127.location = tL_fileLocation_layer82;
                    TLRPC.FileLocation fileLocation = photoSize.location;
                    tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                    tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                    tL_fileLocation_layer82.local_id = fileLocation.local_id;
                    tL_fileLocation_layer82.secret = fileLocation.secret;
                    return tL_photoSize_layer127;
                }
            }
            return null;
        }
        return null;
    }

    public static CharSequence G(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        CharSequence q1 = bm.q1(charSequence);
        if (q1.length() == 0) {
            return q1;
        }
        while (charSequence.length() > 0 && charSequence.charAt(0) == '\n') {
            charSequence = charSequence.subSequence(1, charSequence.length());
        }
        while (charSequence.length() > 0 && charSequence.charAt(charSequence.length() - 1) == '\n') {
            charSequence = charSequence.subSequence(0, charSequence.length() - 1);
        }
        return charSequence;
    }

    public static void J(java.util.ArrayList r86, final long r87, boolean r89, boolean r90, boolean r91, final defpackage.k5 r92, long r93, final defpackage.fc7 r95, final org.telegram.tgnet.TLRPC.TL_inputPollAnswer r96, final defpackage.fc7 r97, final defpackage.fc7 r98, final boolean r99, final int r100, final int r101, final org.telegram.tgnet.tl.TL_stories.StoryItem r102, final defpackage.ov1 r103, final defpackage.zfa r104, final long r105, final boolean r107, final long r108, final long r110, final defpackage.te7 r112, final defpackage.xs8 r113, boolean r114, defpackage.pr4 r115, final boolean r116) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.J(java.util.ArrayList, long, boolean, boolean, boolean, k5, long, fc7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, fc7, fc7, boolean, int, int, org.telegram.tgnet.tl.TL_stories$StoryItem, ov1, zfa, long, boolean, long, long, te7, xs8, boolean, pr4, boolean):void");
    }

    public static void Q(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, fc7 fc7Var, fc7 fc7Var2, ov1 ov1Var, boolean z, int i, int i2, zfa zfaVar, long j2, long j3, long j4) {
        if (arrayList != null && !arrayList.isEmpty()) {
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            int i3 = 0;
            richMessage.rtl = false;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    richMessage.blocks.add(pageBlock);
                }
            }
            if (!richMessage.blocks.isEmpty()) {
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    richMessage.photos.addAll(arrayList2);
                }
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    richMessage.documents.addAll(arrayList3);
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                ArrayList<TL_iv.PageBlock> arrayList5 = richMessage.blocks;
                int size2 = arrayList5.size();
                while (i3 < size2) {
                    TL_iv.PageBlock pageBlock2 = arrayList5.get(i3);
                    i3++;
                    j(pageBlock2, identityHashMap);
                }
                nia c = nia.c(null, null, null, null, null, null, null, null, null, null, j, null, fc7Var, fc7Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
                c.a0 = richMessage;
                c.b0 = arrayList4;
                c.J = ov1Var;
                c.K = zfaVar;
                c.Q = j2;
                c.T = j3;
                c.S = j4;
                B(k5Var.a).q0(c);
            }
        }
    }

    public static void R(final int i, final long j, final long j2, final long j3, final k5 k5Var, final ov1 ov1Var, final fc7 fc7Var, final fc7 fc7Var2, final zfa zfaVar, final HashMap hashMap, final TLRPC.BotInlineResult botInlineResult, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        nia d;
        TLRPC.TL_webPagePending tL_webPagePending;
        if (botInlineResult != null) {
            TLRPC.BotInlineMessage botInlineMessage = botInlineResult.send_message;
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaAuto) {
                new Thread(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.run():void");
                    }
                }).run();
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageText) {
                if (qi3.B(j)) {
                    for (int i2 = 0; i2 < botInlineResult.send_message.entities.size(); i2++) {
                        TLRPC.MessageEntity messageEntity = botInlineResult.send_message.entities.get(i2);
                        if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                            tL_webPagePending = new TLRPC.TL_webPagePending();
                            String str = botInlineResult.send_message.message;
                            int i3 = messageEntity.offset;
                            tL_webPagePending.url = str.substring(i3, messageEntity.length + i3);
                            break;
                        }
                    }
                }
                tL_webPagePending = null;
                TLRPC.TL_webPagePending tL_webPagePending2 = tL_webPagePending;
                TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult.send_message;
                nia b = nia.b(botInlineMessage2.message, j, fc7Var, fc7Var2, tL_webPagePending2, !botInlineMessage2.no_webpage, botInlineMessage2.entities, botInlineMessage2.reply_markup, hashMap, z, i, 0, null, false);
                b.K = zfaVar;
                b.J = ov1Var;
                b.S = j2;
                b.T = j3;
                B(k5Var.a).q0(b);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageRichMessage) {
                TL_iv.RichMessage richMessage = botInlineMessage.rich_message;
                nia c = nia.c(null, null, null, null, null, null, null, null, null, null, j, null, fc7Var, fc7Var2, null, true, null, null, botInlineMessage.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                c.a0 = richMessage;
                c.K = zfaVar;
                c.J = ov1Var;
                c.S = j2;
                c.T = j3;
                B(k5Var.a).q0(c);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageWidget) {
                TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineMessage;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = tL_botInlineMessageWidget.width;
                tL_messageMediaWidget.height = tL_botInlineMessageWidget.height;
                tL_messageMediaWidget.payload = tL_botInlineMessageWidget.payload;
                tL_messageMediaWidget.public_data = tL_botInlineMessageWidget.public_data;
                tL_messageMediaWidget.public_data_hash = tL_botInlineMessageWidget.public_data_hash;
                tL_messageMediaWidget.chat_data = tL_botInlineMessageWidget.chat_data;
                tL_messageMediaWidget.widget_id = tL_botInlineMessageWidget.widget_id;
                nia d2 = nia.d(tL_messageMediaWidget, j, fc7Var, fc7Var2, botInlineResult.send_message.reply_markup, hashMap, z, i);
                d2.b = tL_botInlineMessageWidget.message;
                d2.w = tL_botInlineMessageWidget.entities;
                d2.L = tL_botInlineMessageWidget.invert_media;
                d2.K = zfaVar;
                d2.J = ov1Var;
                d2.S = j2;
                d2.T = j3;
                B(k5Var.a).q0(d2);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                TLRPC.BotInlineMessage botInlineMessage3 = botInlineResult.send_message;
                tL_messageMediaVenue.geo = botInlineMessage3.geo;
                tL_messageMediaVenue.address = botInlineMessage3.address;
                tL_messageMediaVenue.title = botInlineMessage3.title;
                tL_messageMediaVenue.provider = botInlineMessage3.provider;
                String str2 = botInlineMessage3.venue_type;
                tL_messageMediaVenue.venue_id = str2;
                tL_messageMediaVenue.venue_type = str2;
                if (str2 == null) {
                    tL_messageMediaVenue.venue_type = "";
                }
                nia d3 = nia.d(tL_messageMediaVenue, j, fc7Var, fc7Var2, botInlineMessage3.reply_markup, hashMap, z, i);
                d3.K = zfaVar;
                d3.J = ov1Var;
                d3.S = j2;
                d3.T = j3;
                B(k5Var.a).q0(d3);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo) {
                if (botInlineMessage.period == 0 && botInlineMessage.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.BotInlineMessage botInlineMessage4 = botInlineResult.send_message;
                    tL_messageMediaGeo.geo = botInlineMessage4.geo;
                    tL_messageMediaGeo.heading = botInlineMessage4.heading;
                    d = nia.d(tL_messageMediaGeo, j, fc7Var, fc7Var2, botInlineMessage4.reply_markup, hashMap, z, i);
                } else {
                    TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                    TLRPC.BotInlineMessage botInlineMessage5 = botInlineResult.send_message;
                    int i4 = botInlineMessage5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    tL_messageMediaGeoLive.period = i4;
                    tL_messageMediaGeoLive.geo = botInlineMessage5.geo;
                    tL_messageMediaGeoLive.heading = botInlineMessage5.heading;
                    tL_messageMediaGeoLive.proximity_notification_radius = botInlineMessage5.proximity_notification_radius;
                    d = nia.d(tL_messageMediaGeoLive, j, fc7Var, fc7Var2, botInlineMessage5.reply_markup, hashMap, z, i);
                }
                d.K = zfaVar;
                d.J = ov1Var;
                d.S = j2;
                d.T = j3;
                B(k5Var.a).q0(d);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaContact) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                TLRPC.BotInlineMessage botInlineMessage6 = botInlineResult.send_message;
                tL_user.phone = botInlineMessage6.phone_number;
                tL_user.first_name = botInlineMessage6.first_name;
                tL_user.last_name = botInlineMessage6.last_name;
                TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                restrictionReason.text = botInlineResult.send_message.vcard;
                restrictionReason.platform = "";
                restrictionReason.reason = "";
                tL_user.restriction_reason.add(restrictionReason);
                nia g = nia.g(tL_user, j, fc7Var, fc7Var2, botInlineResult.send_message.reply_markup, hashMap, z, i, 0);
                g.K = zfaVar;
                g.J = ov1Var;
                g.S = j2;
                g.T = j3;
                B(k5Var.a).q0(g);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaInvoice) {
                if (qi3.B(j)) {
                    return;
                }
                TLRPC.TL_botInlineMessageMediaInvoice tL_botInlineMessageMediaInvoice = (TLRPC.TL_botInlineMessageMediaInvoice) botInlineResult.send_message;
                TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
                tL_messageMediaInvoice.shipping_address_requested = tL_botInlineMessageMediaInvoice.shipping_address_requested;
                tL_messageMediaInvoice.test = tL_botInlineMessageMediaInvoice.test;
                tL_messageMediaInvoice.title = tL_botInlineMessageMediaInvoice.title;
                tL_messageMediaInvoice.description = tL_botInlineMessageMediaInvoice.description;
                TLRPC.WebDocument webDocument = tL_botInlineMessageMediaInvoice.photo;
                if (webDocument != null) {
                    tL_messageMediaInvoice.webPhoto = webDocument;
                    tL_messageMediaInvoice.flags |= 1;
                }
                tL_messageMediaInvoice.currency = tL_botInlineMessageMediaInvoice.currency;
                tL_messageMediaInvoice.total_amount = tL_botInlineMessageMediaInvoice.total_amount;
                tL_messageMediaInvoice.start_param = "";
                nia c2 = nia.c(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, fc7Var, fc7Var2, null, true, null, null, botInlineResult.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                c2.K = zfaVar;
                c2.J = ov1Var;
                c2.S = j2;
                c2.T = j3;
                B(k5Var.a).q0(c2);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaWebPage) {
                TLRPC.TL_webPagePending tL_webPagePending3 = new TLRPC.TL_webPagePending();
                tL_webPagePending3.url = ((TLRPC.TL_botInlineMessageMediaWebPage) botInlineMessage).url;
                TLRPC.BotInlineMessage botInlineMessage7 = botInlineResult.send_message;
                nia b2 = nia.b(botInlineMessage7.message, j, fc7Var, fc7Var2, tL_webPagePending3, !botInlineMessage7.no_webpage, botInlineMessage7.entities, botInlineMessage7.reply_markup, hashMap, z, i, 0, null, false);
                b2.K = zfaVar;
                b2.J = ov1Var;
                b2.S = j2;
                b2.T = j3;
                b2.L = botInlineResult.send_message.invert_media;
                B(k5Var.a).q0(b2);
            }
        }
    }

    public static void S(k5 k5Var, String str, String str2, Uri uri, String str3, String str4, long j, fc7 fc7Var, fc7 fc7Var2, TL_stories.StoryItem storyItem, ov1 ov1Var, boolean z, pr4 pr4Var, zfa zfaVar) {
        ArrayList arrayList;
        if ((str == null || str2 == null) && uri == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (uri != null) {
            arrayList = new ArrayList();
            arrayList.add(uri);
        } else {
            arrayList = null;
        }
        ArrayList arrayList4 = arrayList;
        if (str != null) {
            arrayList2.add(str);
            arrayList3.add(str2);
        }
        U(0, j, 0L, 0L, 0L, k5Var, ov1Var, pr4Var, fc7Var, fc7Var2, null, null, null, zfaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    public static int T(defpackage.k5 r40, java.lang.String r41, java.lang.String r42, android.net.Uri r43, java.lang.String r44, final long r45, final defpackage.fc7 r47, final defpackage.fc7 r48, final org.telegram.tgnet.tl.TL_stories.StoryItem r49, final defpackage.ov1 r50, final java.util.ArrayList r51, final defpackage.fc7 r52, long[] r53, boolean r54, java.lang.CharSequence r55, final boolean r56, int r57, java.lang.Integer[] r58, boolean r59, final defpackage.zfa r60, final long r61, final boolean r63, final long r64, final long r66, final defpackage.te7 r68, final defpackage.xs8 r69, final int r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.T(k5, java.lang.String, java.lang.String, android.net.Uri, java.lang.String, long, fc7, fc7, org.telegram.tgnet.tl.TL_stories$StoryItem, ov1, java.util.ArrayList, fc7, long[], boolean, java.lang.CharSequence, boolean, int, java.lang.Integer[], boolean, zfa, long, boolean, long, long, te7, xs8, int):int");
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final k5 k5Var, final ov1 ov1Var, final pr4 pr4Var, final fc7 fc7Var, final fc7 fc7Var2, final fc7 fc7Var3, final te7 te7Var, final xs8 xs8Var, final zfa zfaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
        if (arrayList != null || arrayList2 != null || arrayList3 != null) {
            if (arrayList != null && arrayList2 != null && arrayList.size() != arrayList2.size()) {
                return;
            }
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    int i2;
                    boolean z3;
                    String str3;
                    ArrayList arrayList7;
                    String str4;
                    long j5;
                    boolean z4;
                    boolean z5;
                    int i3;
                    k5 k5Var2;
                    Uri uri;
                    long j6;
                    int i4;
                    String str5;
                    te7 te7Var2;
                    long j7;
                    int i5;
                    ArrayList arrayList8;
                    boolean z6;
                    ArrayList arrayList9;
                    boolean z7;
                    int i6;
                    long[] jArr = new long[1];
                    Integer[] numArr = new Integer[1];
                    long j8 = j;
                    boolean B = qi3.B(j8);
                    ArrayList arrayList10 = arrayList;
                    String str6 = str;
                    xs8 xs8Var2 = xs8Var;
                    k5 k5Var3 = k5Var;
                    int i7 = i;
                    String str7 = str2;
                    fc7 fc7Var4 = fc7Var;
                    fc7 fc7Var5 = fc7Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str8 = str7;
                    ov1 ov1Var2 = ov1Var;
                    ArrayList arrayList11 = arrayList4;
                    fc7 fc7Var6 = fc7Var3;
                    boolean z8 = z;
                    pr4 pr4Var2 = pr4Var;
                    zfa zfaVar2 = zfaVar;
                    pr4 pr4Var3 = pr4Var2;
                    int i8 = i7;
                    long j9 = j2;
                    boolean z9 = z2;
                    String str9 = str6;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    te7 te7Var3 = te7Var;
                    if (arrayList10 != null) {
                        int size = arrayList10.size();
                        int i9 = 0;
                        i2 = 0;
                        int i10 = 0;
                        z3 = true;
                        while (i9 < size) {
                            pr4 pr4Var4 = pr4Var3;
                            if (i9 == 0) {
                                str5 = str9;
                            } else {
                                str5 = null;
                            }
                            boolean z10 = z9;
                            if (!B && size > 1 && i10 % 10 == 0 && xs8Var2 == null) {
                                te7Var2 = te7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i5 = i8;
                                    pia.y(k5Var3, j13, i5);
                                } else {
                                    i5 = i8;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i10 = 0;
                            } else {
                                te7Var2 = te7Var3;
                                j7 = j8;
                                i5 = i8;
                            }
                            int i11 = i10 + 1;
                            long j14 = jArr[0];
                            if ((xs8Var2 == null && i11 == 10) || i9 == size - 1) {
                                arrayList8 = arrayList11;
                                z6 = true;
                            } else {
                                arrayList8 = arrayList11;
                                z6 = false;
                            }
                            String str10 = (String) arrayList10.get(i9);
                            te7 te7Var4 = te7Var2;
                            String str11 = (String) arrayList2.get(i9);
                            int i12 = i11;
                            String str12 = str8;
                            if (i9 == 0) {
                                arrayList9 = arrayList8;
                            } else {
                                arrayList9 = null;
                            }
                            String str13 = str9;
                            if (pr4Var4 == null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            long j15 = j10;
                            if (!z3) {
                                j10 = 0;
                            }
                            ArrayList arrayList12 = arrayList5;
                            if (arrayList12 != null) {
                                i6 = ((Integer) arrayList12.get(i9)).intValue();
                            } else {
                                i6 = -1;
                            }
                            int i13 = i9;
                            int i14 = size;
                            long j16 = j7;
                            ArrayList arrayList13 = arrayList10;
                            ArrayList arrayList14 = arrayList8;
                            int i15 = i5;
                            j8 = j16;
                            i2 = pia.T(k5Var3, str10, str11, null, str12, j8, fc7Var4, fc7Var5, storyItem2, ov1Var2, arrayList9, fc7Var6, jArr, z6, str5, z8, i15, numArr, z7, zfaVar2, j10, z10, j11, j12, te7Var4, xs8Var2, i6);
                            k5 k5Var4 = k5Var3;
                            long j17 = jArr[0];
                            i12 = (j14 != j17 || j17 == -1) ? 1 : 1;
                            if (i2 != 0 && z6 && xs8Var2 == null && j17 != 0) {
                                pia.y(k5Var4, j17, i15);
                                jArr[0] = 0;
                                i12 = 0;
                            }
                            int i16 = i13 + 1;
                            i8 = i15;
                            k5Var3 = k5Var4;
                            str8 = str12;
                            te7Var3 = te7Var4;
                            z3 = false;
                            arrayList10 = arrayList13;
                            arrayList11 = arrayList14;
                            str9 = str13;
                            j10 = j15;
                            pr4Var3 = pr4Var4;
                            i9 = i16;
                            z9 = z10;
                            size = i14;
                            i10 = i12;
                        }
                    } else {
                        i2 = 0;
                        z3 = true;
                    }
                    boolean z11 = z9;
                    k5 k5Var5 = k5Var3;
                    ArrayList arrayList15 = arrayList10;
                    te7 te7Var5 = te7Var3;
                    String str14 = str8;
                    ArrayList arrayList16 = arrayList11;
                    pr4 pr4Var5 = pr4Var3;
                    int i17 = i8;
                    String str15 = str9;
                    long j18 = j10;
                    ArrayList arrayList17 = arrayList3;
                    if (arrayList17 != null) {
                        jArr[0] = 0;
                        int size2 = arrayList17.size();
                        boolean z12 = z11;
                        int i18 = 0;
                        int i19 = 0;
                        while (i18 < arrayList17.size()) {
                            if (i18 == 0 && (arrayList15 == null || arrayList15.size() == 0)) {
                                str3 = str15;
                            } else {
                                str3 = null;
                            }
                            if (i18 == 0 && (arrayList15 == null || arrayList15.size() == 0)) {
                                arrayList7 = arrayList16;
                            } else {
                                arrayList7 = null;
                            }
                            ArrayList arrayList18 = arrayList7;
                            if (!B && size2 > 1 && i19 % 10 == 0 && xs8Var2 == null) {
                                str4 = str14;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    pia.y(k5Var5, j19, i17);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i19 = 0;
                            } else {
                                str4 = str14;
                                j5 = j8;
                            }
                            int i20 = i19 + 1;
                            long j20 = jArr[0];
                            if ((xs8Var2 == null && i20 == 10) || i18 == size2 - 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            Uri uri2 = (Uri) arrayList17.get(i18);
                            if (pr4Var5 == null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z3) {
                                i3 = size2;
                                k5Var2 = k5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = j18;
                            } else {
                                i3 = size2;
                                k5Var2 = k5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = 0;
                            }
                            ArrayList arrayList19 = arrayList17;
                            ArrayList arrayList20 = arrayList6;
                            if (arrayList20 != null) {
                                i4 = ((Integer) arrayList20.get(i18)).intValue();
                            } else {
                                i4 = -1;
                            }
                            int i21 = i18;
                            int i22 = i17;
                            int i23 = i20;
                            str14 = str4;
                            boolean z13 = z12;
                            int i24 = i3;
                            i2 = pia.T(k5Var2, null, null, uri, str14, j8, fc7Var4, fc7Var5, storyItem2, ov1Var2, arrayList18, fc7Var6, jArr, z4, str3, z8, i22, numArr, z5, zfaVar2, j6, z13, j11, j12, te7Var5, xs8Var2, i4);
                            i17 = i22;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i23 = 1;
                            }
                            if (i2 != 0 && z4 && xs8Var2 == null && j21 != 0) {
                                pia.y(k5Var2, j21, i17);
                                jArr[0] = 0;
                                i19 = 0;
                            } else {
                                i19 = i23;
                            }
                            i18 = i21 + 1;
                            k5Var5 = k5Var2;
                            z12 = z13;
                            z3 = false;
                            size2 = i24;
                            arrayList17 = arrayList19;
                        }
                    }
                    k5 k5Var6 = k5Var5;
                    int i25 = i2;
                    if (pr4Var5 != null) {
                        ((ex5) pr4Var5.b).n();
                    }
                    if (i25 != 0) {
                        bm.g3(new cm7(i25, k5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, fc7 fc7Var, fc7 fc7Var2, boolean z, int i) {
        k5 k5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        String str2 = null;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            k5Var2 = k5Var;
            ArrayList Z = uz6.e0(k5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            k5Var2 = k5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        if (charSequence2 != null) {
            str2 = charSequence2.toString();
        }
        U(i, j, 0L, 0L, 0L, k5Var2, null, null, fc7Var, fc7Var2, null, null, null, null, str2, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final k5 k5Var, final ArrayList arrayList, final long j, final fc7 fc7Var, final fc7 fc7Var2, final TL_stories.StoryItem storyItem, final ov1 ov1Var, final boolean z, boolean z2, final fc7 fc7Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final pr4 pr4Var, final zfa zfaVar, final long j2, final boolean z5, final long j3, final long j4, final te7 te7Var, final xs8 xs8Var, final boolean z6) {
        final boolean z7;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z7 = z2;
                break;
            } else if (((oia) arrayList.get(i3)).h > 0) {
                z7 = false;
                break;
            } else {
                i3++;
            }
        }
        final long j5 = xs8Var != null ? xs8Var.c : 0L;
        final boolean z8 = j5 != 0;
        J.b(new Runnable() {
            @Override
            public final void run() {
                pia.J(arrayList, j, z, z7, z8, k5Var, j5, fc7Var3, tL_inputPollAnswer, fc7Var, fc7Var2, z3, i, i2, storyItem, ov1Var, zfaVar, j2, z5, j3, j4, te7Var, xs8Var, z6, pr4Var, z4);
            }
        });
    }

    public static void X(k5 k5Var, Uri uri, long j, fc7 fc7Var, fc7 fc7Var2, pr4 pr4Var, fc7 fc7Var3, boolean z, int i, zfa zfaVar) {
        Y(k5Var, null, null, uri, j, fc7Var, fc7Var2, null, null, null, pr4Var, 0, fc7Var3, null, z, i, false, null, zfaVar, 0L, 0L, 0L, null);
    }

    public static void Y(k5 k5Var, String str, String str2, Uri uri, long j, fc7 fc7Var, fc7 fc7Var2, ov1 ov1Var, ArrayList arrayList, ArrayList arrayList2, pr4 pr4Var, int i, fc7 fc7Var3, fsc fscVar, boolean z, int i2, boolean z2, CharSequence charSequence, zfa zfaVar, long j2, long j3, long j4, te7 te7Var) {
        ?? obj = new Object();
        obj.c = str;
        obj.e = str2;
        obj.a = uri;
        if (charSequence != null) {
            obj.d = charSequence.toString();
        }
        obj.i = arrayList;
        obj.h = i;
        if (arrayList2 != null) {
            obj.j = new ArrayList(arrayList2);
        }
        obj.k = fscVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(obj);
        W(k5Var, arrayList3, j, fc7Var, fc7Var2, null, ov1Var, z2, false, fc7Var3, null, z, i2, 0, false, pr4Var, zfaVar, j2, false, j3, j4, te7Var, null, false);
    }

    public static void Z(k5 k5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        en7.a0(k5Var.a).a.b(new ega(charSequence, k5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, ov1 ov1Var, fc7 fc7Var, fc7 fc7Var2, fc7 fc7Var3, te7 te7Var, zfa zfaVar, fsc fscVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str != null && str.length() != 0) {
            new Thread(new eha(i, i2, j, j2, j3, j4, k5Var, ov1Var, fc7Var3, fc7Var, fc7Var2, te7Var, zfaVar, fscVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
        }
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (bn bnVar : (bn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), bn.class)) {
                if (bnVar.fromEmojiKeyboard) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void i(TL_iv.RichText richText) {
        if (richText != null) {
            richText.parentRichText = null;
            TL_iv.RichText richText2 = richText.text;
            if (richText2 != null) {
                i(richText2);
            }
            ArrayList<TL_iv.RichText> arrayList = richText.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_iv.RichText richText3 = arrayList.get(i);
                    i++;
                    i(richText3);
                }
            }
        }
    }

    public static void j(TL_iv.PageBlock pageBlock, IdentityHashMap identityHashMap) {
        Field[] fields;
        Field[] fields2;
        if (pageBlock != null && identityHashMap.put(pageBlock, Boolean.TRUE) == null) {
            for (Field field : pageBlock.getClass().getFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(pageBlock);
                        if (obj instanceof TL_iv.RichText) {
                            i((TL_iv.RichText) obj);
                        } else if (obj instanceof TL_iv.PageBlock) {
                            j((TL_iv.PageBlock) obj, identityHashMap);
                        } else if (obj instanceof TL_iv.PageCaption) {
                            i(((TL_iv.PageCaption) obj).text);
                            i(((TL_iv.PageCaption) obj).credit);
                        } else if (obj instanceof List) {
                            for (Object obj2 : (List) obj) {
                                if (obj2 instanceof TL_iv.PageBlock) {
                                    j((TL_iv.PageBlock) obj2, identityHashMap);
                                } else if (obj2 instanceof TL_iv.RichText) {
                                    i((TL_iv.RichText) obj2);
                                } else if ((obj2 instanceof TL_iv.PageListItem) || (obj2 instanceof TL_iv.PageListOrderedItem)) {
                                    for (Field field2 : obj2.getClass().getFields()) {
                                        if (!Modifier.isStatic(field2.getModifiers())) {
                                            try {
                                                Object obj3 = field2.get(obj2);
                                                if (obj3 instanceof TL_iv.RichText) {
                                                    i((TL_iv.RichText) obj3);
                                                } else if (obj3 instanceof List) {
                                                    for (Object obj4 : (List) obj3) {
                                                        if (obj4 instanceof TL_iv.PageBlock) {
                                                            j((TL_iv.PageBlock) obj4, identityHashMap);
                                                        }
                                                    }
                                                }
                                            } catch (IllegalAccessException unused) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (IllegalAccessException unused2) {
                    }
                }
            }
        }
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) arrayList.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                    tL_documentAttributeVideo_layer159.flags = documentAttribute.flags;
                    tL_documentAttributeVideo_layer159.round_message = documentAttribute.round_message;
                    tL_documentAttributeVideo_layer159.supports_streaming = documentAttribute.supports_streaming;
                    tL_documentAttributeVideo_layer159.duration = documentAttribute.duration;
                    tL_documentAttributeVideo_layer159.w = documentAttribute.w;
                    tL_documentAttributeVideo_layer159.h = documentAttribute.h;
                    arrayList2.add(tL_documentAttributeVideo_layer159);
                } else {
                    arrayList2.add(documentAttribute);
                }
            }
        }
        return arrayList2;
    }

    public static TL_iv.TL_inputRichMessage l0(ArrayList arrayList, TL_iv.RichMessage richMessage) {
        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
        if (richMessage != null) {
            tL_inputRichMessage.rtl = richMessage.rtl;
            tL_inputRichMessage.blocks = new ArrayList<>(richMessage.blocks.size());
            for (int i = 0; i < richMessage.blocks.size(); i++) {
                tL_inputRichMessage.blocks.add(x0(richMessage.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputRichMessage.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = richMessage.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo2.id;
                    tL_inputPhoto.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    tL_inputPhoto.file_reference = bArr;
                    tL_inputRichMessage.photos.add(tL_inputPhoto);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = richMessage.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                tL_inputRichMessage.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = richMessage.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    tL_inputDocument.file_reference = bArr2;
                    tL_inputRichMessage.documents.add(tL_inputDocument);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputRichMessage.flags |= 16;
                tL_inputRichMessage.users.addAll(arrayList);
            }
        }
        return tL_inputRichMessage;
    }

    public static void m(long j, long j2, File file, File file2) {
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(file2).getChannel();
            channel.position(j);
            ByteBuffer allocate = ByteBuffer.allocate(262144);
            while (j2 > 0) {
                allocate.clear();
                allocate.limit((int) Math.min(allocate.capacity(), j2));
                int read = channel.read(allocate);
                if (read <= 0) {
                    break;
                }
                allocate.flip();
                channel2.write(allocate);
                j2 -= read;
            }
            channel2.force(true);
            channel2.close();
            channel.close();
        } catch (Throwable th) {
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static fsc n(long j, String str) {
        int i;
        int i2;
        long A;
        float f;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (l21.a) {
                zf4.b("video hasn't avc1 atom");
                return null;
            }
            return null;
        }
        long length = new File(str).length();
        int B = MediaController.B(str);
        if (B == -1) {
            B = iArr[3];
        }
        float f2 = iArr[4];
        long j2 = iArr[5];
        int i3 = iArr[7];
        fsc fscVar = new fsc();
        fscVar.a = -1L;
        fscVar.b = -1L;
        fscVar.m = B;
        fscVar.o = str;
        fscVar.p = j;
        fscVar.n = i3;
        fscVar.r = (long) Math.ceil(f2);
        boolean z = true;
        int i4 = iArr[1];
        fscVar.h = i4;
        fscVar.k = i4;
        int i5 = iArr[2];
        fscVar.i = i5;
        fscVar.l = i5;
        fscVar.g = iArr[8];
        fscVar.v = f2 * 1000.0f;
        float max = Math.max(i4, i5);
        float f3 = 1280.0f;
        if (max > 1280.0f) {
            i = 4;
        } else if (max > 854.0f) {
            i = 3;
        } else if (max > 640.0f) {
            i = 2;
        } else {
            i = 1;
        }
        ot3 q = ot3.q(znc.t0);
        int e = a.e();
        if (e == 1) {
            i2 = q.p().h;
        } else if (e == 2) {
            i2 = q.o().h;
        } else {
            i2 = q.n().h;
        }
        int round = Math.round(i2 / (100.0f / i));
        if (round > i) {
            round = i;
        }
        if (new File(str).length() < 1048576000) {
            if (round == i && Math.max(fscVar.h, fscVar.i) <= 1280) {
                z = false;
            } else {
                if (round != 1) {
                    if (round != 2) {
                        if (round == 3) {
                            f3 = 848.0f;
                        }
                    } else {
                        f3 = 640.0f;
                    }
                } else {
                    f3 = 432.0f;
                }
                int i6 = fscVar.h;
                int i7 = fscVar.i;
                if (i6 > i7) {
                    f = i6;
                } else {
                    f = i7;
                }
                float f4 = f3 / f;
                fscVar.k = Math.round((i6 * f4) / 2.0f) << 1;
                fscVar.l = Math.round((fscVar.i * f4) / 2.0f) << 1;
            }
            B = MediaController.O(fscVar.i, fscVar.h, B, fscVar.l, fscVar.k);
        } else {
            z = false;
        }
        if (!z) {
            fscVar.k = fscVar.h;
            fscVar.l = fscVar.i;
            fscVar.m = B;
            fscVar.q = length;
            A = length;
        } else {
            fscVar.m = B;
            A = ho4.A(f2 / 1000.0f, MediaController.r(fscVar.k, fscVar.l, B, false), 8.0f, (float) j2);
            fscVar.q = A;
        }
        if (A == 0) {
            fscVar.q = 1L;
        }
        return fscVar;
    }

    public static Bitmap q(int i, String str) {
        float f;
        if (i == 2) {
            f = 1920.0f;
        } else if (i == 3) {
            f = 96.0f;
        } else {
            f = 512.0f;
        }
        Bitmap r = r(str, 0L, null, false);
        if (r != null) {
            int width = r.getWidth();
            int height = r.getHeight();
            float f2 = width;
            if (f2 > f || height > f) {
                float max = Math.max(width, height) / f;
                return Bitmap.createScaledBitmap(r, (int) (f2 / max), (int) (height / max), true);
            }
        }
        return r;
    }

    public static Bitmap r(String str, long j, int[] iArr, boolean z) {
        if (z) {
            fn fnVar = new fn(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = fnVar.q(j, z);
            if (iArr != null) {
                iArr[0] = fnVar.d[2];
            }
            fnVar.u();
            if (q == null) {
                return r(str, j, iArr, false);
            }
            return q;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        Bitmap bitmap = null;
        try {
            mediaMetadataRetriever.setDataSource(str);
            bitmap = mediaMetadataRetriever.getFrameAtTime(j, 1);
            if (bitmap == null) {
                bitmap = mediaMetadataRetriever.getFrameAtTime(j, 3);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused2) {
            }
            throw th;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable unused3) {
        }
        return bitmap;
    }

    public static void v(k5 k5Var, boolean z, TLObject tLObject, String str, Uri uri, long j, boolean z2) {
        int i;
        boolean z3;
        TLRPC.PhotoSize X;
        TLRPC.PhotoSize X2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            TLRPC.PhotoSize y = uf4.y(tL_photo.sizes, 90, false, null, false);
            if (!(y instanceof TLRPC.TL_photoStrippedSize) && !(y instanceof TLRPC.TL_photoPathSize)) {
                uf4.I(k5Var.a);
                z3 = uf4.M(y, null, true, true).exists();
            } else {
                z3 = true;
            }
            TLRPC.PhotoSize y2 = uf4.y(tL_photo.sizes, bm.b1(z2), false, null, false);
            uf4.I(k5Var.a);
            boolean exists = uf4.M(y2, null, false, true).exists();
            if (!z3 || !exists) {
                Bitmap H = fu5.H(str, uri, bm.b1(false), bm.b1(false), true);
                if (H == null) {
                    H = fu5.H(str, uri, 800.0f, 800.0f, true);
                }
                Bitmap bitmap = H;
                if (!exists && (X2 = fu5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, bm.b1(false), bm.b1(false), 80, false, 101, 101, false)) != y2) {
                    tL_photo.sizes.add(0, X2);
                }
                if (!z3 && (X = fu5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
                    tL_photo.sizes.add(0, X);
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        } else if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((fc7.U4(tL_document) || fc7.W3(tL_document)) && fc7.g3(tL_document)) {
                int i2 = 320;
                TLRPC.PhotoSize y3 = uf4.y(tL_document.thumbs, 320, false, null, false);
                if (!(y3 instanceof TLRPC.TL_photoStrippedSize) && !(y3 instanceof TLRPC.TL_photoPathSize)) {
                    uf4.I(k5Var.a);
                    if (!uf4.M(y3, null, true, true).exists()) {
                        Bitmap r = r(str, j, null, false);
                        if (r == null) {
                            r = q(1, str);
                        }
                        Bitmap bitmap2 = r;
                        if (z) {
                            i2 = 90;
                        }
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_document.thumbs;
                        float f = i2;
                        if (i2 > 90) {
                            i = 80;
                        } else {
                            i = 55;
                        }
                        int i3 = i;
                        ThreadLocal threadLocal = fu5.I;
                        arrayList.set(0, fu5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i3, false, 0, 0, true));
                    }
                }
            }
        }
    }

    public static void w(String str, TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo, fsc fscVar) {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            mediaMetadataRetriever.setDataSource(str);
            String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
            if (extractMetadata != null) {
                tL_documentAttributeVideo.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                tL_documentAttributeVideo.h = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
            if (extractMetadata3 != null) {
                tL_documentAttributeVideo.duration = Long.parseLong(extractMetadata3) / 1000.0d;
            }
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata4 != null) {
                int intValue = Utilities.z(extractMetadata4).intValue();
                if (fscVar == null && (intValue == 90 || intValue == 270)) {
                    int i = tL_documentAttributeVideo.w;
                    tL_documentAttributeVideo.w = tL_documentAttributeVideo.h;
                    tL_documentAttributeVideo.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            zf4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    tL_documentAttributeVideo.duration = create.getDuration() / 1000.0d;
                    tL_documentAttributeVideo.w = create.getVideoWidth();
                    tL_documentAttributeVideo.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                zf4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    zf4.g(e6, true);
                }
            }
            throw th;
        }
    }

    public static boolean w0(Uri uri, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str != null) {
            try {
                BitmapFactory.decodeFile(str, options);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else {
            try {
                InputStream openInputStream = a.b.getContentResolver().openInputStream(uri);
                BitmapFactory.decodeStream(openInputStream, null, options);
                if (openInputStream != null) {
                    openInputStream.close();
                }
            } catch (Exception unused) {
            }
        }
        if (options.outWidth < 800 && options.outHeight < 800) {
            return true;
        }
        return false;
    }

    public static TL_iv.PageBlock x0(TL_iv.PageBlock pageBlock) {
        TLRPC.InputGeoPoint inputGeoPoint;
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
            TL_iv.inputPageBlockMap inputpageblockmap = new TL_iv.inputPageBlockMap();
            TLRPC.GeoPoint geoPoint = pageblockmap.geo;
            if (!(geoPoint instanceof TLRPC.TL_geoPoint)) {
                inputGeoPoint = new TLRPC.TL_inputGeoPointEmpty();
            } else {
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                tL_inputGeoPoint.lat = geoPoint.lat;
                tL_inputGeoPoint._long = geoPoint._long;
                int i = geoPoint.accuracy_radius;
                if (i != 0) {
                    tL_inputGeoPoint.flags |= 1;
                    tL_inputGeoPoint.accuracy_radius = i;
                }
                inputGeoPoint = tL_inputGeoPoint;
            }
            inputpageblockmap.geo = inputGeoPoint;
            inputpageblockmap.zoom = pageblockmap.zoom;
            inputpageblockmap.w = pageblockmap.w;
            inputpageblockmap.h = pageblockmap.h;
            inputpageblockmap.caption = pageblockmap.caption;
            return inputpageblockmap;
        }
        return pageBlock;
    }

    public static void y(k5 k5Var, long j, int i) {
        bm.g3(new kd2(k5Var, j, i, (byte) 4));
    }

    public final gia A(long j) {
        return (gia) this.E.f(j);
    }

    public final Boolean E(fc7 fc7Var, TLRPC.TodoItem todoItem) {
        return (Boolean) this.I.get(Integer.valueOf(Objects.hash(Long.valueOf(fc7.E0(fc7Var.k)), Integer.valueOf(fc7Var.i1()), Integer.valueOf(todoItem.id))));
    }

    public final long H(long j) {
        return ((Long) this.x.g(j, 0L)).longValue();
    }

    public final boolean I(int i) {
        if (this.c.indexOfKey(i) < 0 && this.d.indexOfKey(i) < 0) {
            return false;
        }
        return true;
    }

    public final void K(bia biaVar) {
        L(biaVar, -1);
    }

    public final void L(bia biaVar, int i) {
        boolean z;
        int i2;
        TLObject tLObject;
        boolean z2;
        TLRPC.InputFile inputFile;
        String str;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputPeer inputPeer;
        TLRPC.InputMedia inputMedia2;
        fc7 fc7Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.Document document;
        TLRPC.MessageExtendedMedia messageExtendedMedia;
        TLRPC.MessageMedia messageMedia;
        TLRPC.InputMedia inputMedia3;
        TLRPC.PhotoSize photoSize2;
        int i3;
        TLRPC.InputMedia inputMedia4;
        TLRPC.InputPeer inputPeer2;
        String str2;
        fsc fscVar;
        TLRPC.InputMedia d;
        TLRPC.InputMedia inputMedia5;
        String str3;
        TLRPC.PhotoSize photoSize3;
        pia piaVar = this;
        bia biaVar2 = biaVar;
        byte b = biaVar2.e;
        boolean z3 = false;
        boolean z4 = true;
        if (b == 0) {
            String str4 = biaVar2.l;
            if (str4 != null) {
                piaVar.d0(str4, biaVar2);
                fu5.z().I(piaVar.currentAccount, biaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = biaVar2.c;
            int i4 = piaVar.currentAccount;
            if (tLMethod != null) {
                uf4.I(i4);
                String file = uf4.L(biaVar2.g).toString();
                piaVar.d0(file, biaVar2);
                piaVar.getFileLoader().k0(false, 16777216, file, true);
                piaVar.g0(biaVar2.m);
                return;
            }
            uf4.I(i4);
            String file2 = uf4.L(biaVar2.g).toString();
            if (biaVar2.d != null && (photoSize3 = biaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    uf4.I(piaVar.currentAccount);
                    file2 = uf4.M(biaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    piaVar.d0(uf4.t(null, biaVar2.g), biaVar2);
                    piaVar.getFileLoader().Y(gu5.f(biaVar2.g, biaVar2.h), biaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            piaVar.d0(file2, biaVar2);
            piaVar.getFileLoader().k0(true, 16777216, file2, true);
            piaVar.g0(biaVar2.m);
        } else if (b == 1) {
            fsc fscVar2 = biaVar2.o;
            if (fscVar2 != null && fscVar2.b() && biaVar2.p) {
                fc7 fc7Var2 = biaVar2.m;
                String str5 = fc7Var2.k.attachPath;
                TLRPC.Document I0 = fc7Var2.I0();
                if (str5 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(uf4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    if (biaVar2.o.N) {
                        str3 = "webm";
                    } else {
                        str3 = "mp4";
                    }
                    sb.append(str3);
                    str5 = sb.toString();
                }
                piaVar.d0(str5, biaVar2);
                biaVar2.o.getClass();
                MediaController.y().e0(biaVar2.m, false, true, false);
                piaVar.g0(biaVar2.m);
                return;
            }
            fsc fscVar3 = biaVar2.o;
            if (fscVar3 != null) {
                TLRPC.InputFile inputFile2 = fscVar3.w;
                i3 = 4;
                if (inputFile2 != null) {
                    TLMethod tLMethod2 = biaVar2.c;
                    if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                        inputMedia5 = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
                    } else if (tLMethod2 instanceof TLMethod_ephemeral_sendMessage) {
                        inputMedia5 = ((TLMethod_ephemeral_sendMessage) tLMethod2).media;
                    } else if (tLMethod2 instanceof TLMethod_messages_addPollAnswer) {
                        inputMedia5 = ((TLMethod_messages_addPollAnswer) tLMethod2).answer.input_media;
                    } else {
                        inputMedia5 = ((TLMethod_messages_editMessage) tLMethod2).media;
                    }
                    inputMedia5.file = inputFile2;
                    fscVar3.w = null;
                } else if (fscVar3.x != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) biaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = fscVar3.q;
                    decryptedMessageMedia.key = fscVar3.y;
                    decryptedMessageMedia.iv = fscVar3.z;
                    q8a secretChatHelper = piaVar.getSecretChatHelper();
                    fc7 fc7Var3 = biaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, fc7Var3.k, biaVar2.n, biaVar2.o.x, biaVar2.f, fc7Var3);
                    biaVar2.o.x = null;
                    return;
                }
            } else {
                i3 = 4;
            }
            TLMethod tLMethod3 = biaVar2.c;
            if (tLMethod3 != null) {
                if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                    inputMedia4 = tL_messages_sendMedia.media;
                    inputPeer2 = tL_messages_sendMedia.peer;
                } else if (tLMethod3 instanceof TLMethod_ephemeral_sendMessage) {
                    TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod3;
                    inputMedia4 = tLMethod_ephemeral_sendMessage.media;
                    inputPeer2 = tLMethod_ephemeral_sendMessage.peer;
                } else if (tLMethod3 instanceof TLMethod_messages_addPollAnswer) {
                    TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer = (TLMethod_messages_addPollAnswer) tLMethod3;
                    inputMedia4 = tLMethod_messages_addPollAnswer.answer.input_media;
                    inputPeer2 = tLMethod_messages_addPollAnswer.peer;
                } else {
                    TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) tLMethod3;
                    inputMedia4 = tLMethod_messages_editMessage.media;
                    inputPeer2 = tLMethod_messages_editMessage.peer;
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    if (!tL_inputMediaPaidMedia.extended_media.isEmpty()) {
                        inputMedia4 = tL_inputMediaPaidMedia.extended_media.get(0);
                    }
                }
                if ((inputMedia4 instanceof TLRPC.TL_inputMediaPoll) && (d = vr8.d((TLRPC.TL_inputMediaPoll) inputMedia4)) != null) {
                    inputMedia4 = d;
                }
                TLRPC.InputFile inputFile3 = inputMedia4.file;
                if (inputFile3 == null && !(inputMedia4 instanceof TLRPC.TL_inputMediaDocument) && biaVar2.p) {
                    fc7 fc7Var4 = biaVar2.m;
                    String str6 = fc7Var4.k.attachPath;
                    TLRPC.Document I02 = fc7Var4.I0();
                    TLRPC.TL_document tL_document = biaVar2.m.E1;
                    if (tL_document != null) {
                        I02 = tL_document;
                    }
                    if (str6 == null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(uf4.B(i3));
                        sb2.append("/");
                        str6 = j47.p(sb2, I02.id, ".mp4");
                    }
                    String str7 = str6;
                    piaVar.d0(str7, biaVar2);
                    fsc fscVar4 = biaVar2.m.r0;
                    if (fscVar4 != null) {
                        if (!fscVar4.O) {
                            if (fscVar4.b()) {
                                piaVar.getFileLoader().j0(str7, false, false, I02.size, 33554432, false);
                            }
                        }
                        piaVar.g0(biaVar2.m);
                        return;
                    }
                    piaVar.getFileLoader().k0(false, 33554432, str7, false);
                    piaVar.g0(biaVar2.m);
                    return;
                }
                TLRPC.InputPhoto inputPhoto = inputMedia4.video_cover;
                if (inputPhoto == null && biaVar2.j == null && biaVar2.i != null && biaVar2.q) {
                    String str8 = uf4.B(i3) + "/" + biaVar2.i.location.volume_id + "_" + biaVar2.i.location.local_id + ".jpg";
                    piaVar.d0(str8, biaVar2);
                    piaVar.getFileLoader().k0(false, 16777216, str8, true);
                    piaVar.g0(biaVar2.m);
                    return;
                } else if (biaVar2.k && (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputFile3 != null && biaVar2.j != null) {
                    TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
                    tLMethod_messages_uploadMedia.peer = inputPeer2;
                    inputMedia4.flags &= -65;
                    inputMedia4.video_cover = null;
                    tLMethod_messages_uploadMedia.media = inputMedia4;
                    piaVar.getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia, new zm3(piaVar, biaVar2, inputMedia4.spoiler, inputMedia4.ttl_seconds));
                    return;
                } else if (inputPhoto == null && biaVar2.j != null && biaVar2.q) {
                    TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia2 = new TLMethod_messages_uploadMedia();
                    tLMethod_messages_uploadMedia2.peer = inputPeer2;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = biaVar2.j;
                    tLMethod_messages_uploadMedia2.media = tL_inputMediaUploadedPhoto;
                    piaVar.getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia2, new cha(piaVar, inputMedia4, biaVar2, (byte) 1));
                    return;
                } else {
                    fc7 fc7Var5 = biaVar2.m;
                    if (fc7Var5 != null && (fscVar = fc7Var5.r0) != null && fscVar.N) {
                        str2 = "webp";
                    } else {
                        str2 = "jpg";
                    }
                    String str9 = uf4.B(i3) + "/" + biaVar2.g.location.volume_id + "_" + biaVar2.g.location.local_id + "." + str2;
                    piaVar.d0(str9, biaVar2);
                    piaVar.getFileLoader().k0(false, 16777216, str9, true);
                    piaVar.g0(biaVar2.m);
                    return;
                }
            }
            fc7 fc7Var6 = biaVar2.m;
            String str10 = fc7Var6.k.attachPath;
            TLRPC.Document I03 = fc7Var6.I0();
            if (str10 == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(uf4.B(i3));
                sb3.append("/");
                str10 = j47.p(sb3, I03.id, ".mp4");
            }
            if (biaVar2.d != null && I03.dc_id != 0) {
                File file4 = new File(str10);
                if (!file4.exists()) {
                    uf4 fileLoader = piaVar.getFileLoader();
                    TLRPC.Message message = biaVar2.m.k;
                    fileLoader.getClass();
                    file4 = uf4.P(message, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message2 = biaVar2.m.k;
                        String absolutePath = file4.getAbsolutePath();
                        message2.attachPath = absolutePath;
                        biaVar2.m.y0 = true;
                        str10 = absolutePath;
                    }
                }
                if (file4 == null || (!file4.exists() && biaVar2.m.I0() != null)) {
                    uf4 fileLoader2 = piaVar.getFileLoader();
                    TLRPC.Document I04 = biaVar2.m.I0();
                    fileLoader2.getClass();
                    file4 = uf4.M(I04, null, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message3 = biaVar2.m.k;
                        String absolutePath2 = file4.getAbsolutePath();
                        message3.attachPath = absolutePath2;
                        biaVar2.m.y0 = true;
                        str10 = absolutePath2;
                    }
                }
                if (file4 == null || (!file4.exists() && biaVar2.m.I0() != null)) {
                    uf4 fileLoader3 = piaVar.getFileLoader();
                    TLRPC.Document I05 = biaVar2.m.I0();
                    fileLoader3.getClass();
                    file4 = uf4.M(I05, null, true, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message4 = biaVar2.m.k;
                        String absolutePath3 = file4.getAbsolutePath();
                        message4.attachPath = absolutePath3;
                        biaVar2.m.y0 = true;
                        str10 = absolutePath3;
                    }
                }
                if (file4 == null || !file4.exists()) {
                    piaVar.d0(uf4.t(null, I03), biaVar2);
                    piaVar.getFileLoader().a0(I03, biaVar2.K, 3, 0);
                    return;
                }
            }
            String str11 = str10;
            piaVar.d0(str11, biaVar2);
            fsc fscVar5 = biaVar2.m.r0;
            if (fscVar5 != null) {
                if (!fscVar5.O) {
                    if (fscVar5.b()) {
                        piaVar.getFileLoader().j0(str11, true, false, I03.size, 33554432, false);
                    }
                }
                piaVar.g0(biaVar2.m);
            }
            piaVar.getFileLoader().k0(true, 33554432, str11, false);
            piaVar.g0(biaVar2.m);
        } else if (b == 2) {
            String str12 = biaVar2.l;
            if (str12 != null) {
                piaVar.d0(str12, biaVar2);
                fu5.z().I(piaVar.currentAccount, biaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod4 = biaVar2.c;
            if (tLMethod4 != null) {
                if (tLMethod4 instanceof TLRPC.TL_messages_sendMedia) {
                    inputMedia3 = ((TLRPC.TL_messages_sendMedia) tLMethod4).media;
                } else if (tLMethod4 instanceof TLMethod_ephemeral_sendMessage) {
                    inputMedia3 = ((TLMethod_ephemeral_sendMessage) tLMethod4).media;
                } else if (tLMethod4 instanceof TLMethod_messages_addPollAnswer) {
                    inputMedia3 = ((TLMethod_messages_addPollAnswer) tLMethod4).answer.input_media;
                } else {
                    inputMedia3 = ((TLMethod_messages_editMessage) tLMethod4).media;
                }
                if (inputMedia3.file == null) {
                    String str13 = biaVar2.m.k.attachPath;
                    piaVar.d0(str13, biaVar2);
                    uf4 fileLoader4 = piaVar.getFileLoader();
                    if (biaVar2.c != null) {
                        z4 = false;
                    }
                    fileLoader4.k0(z4, 67108864, str13, false);
                    piaVar.g0(biaVar2.m);
                    return;
                } else if (inputMedia3.thumb == null && (photoSize2 = biaVar2.g) != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    String str14 = uf4.B(4) + "/" + biaVar2.g.location.volume_id + "_" + biaVar2.g.location.local_id + ".jpg";
                    piaVar.d0(str14, biaVar2);
                    piaVar.getFileLoader().k0(false, 16777216, str14, true);
                    piaVar.g0(biaVar2.m);
                    return;
                } else {
                    return;
                }
            }
            fc7 fc7Var7 = biaVar2.m;
            String str15 = fc7Var7.k.attachPath;
            TLRPC.Document I06 = fc7Var7.I0();
            if (biaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str15);
                if (!file5.exists()) {
                    uf4 fileLoader5 = piaVar.getFileLoader();
                    TLRPC.Message message5 = biaVar2.m.k;
                    fileLoader5.getClass();
                    file5 = uf4.P(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = biaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        biaVar2.m.y0 = true;
                        str15 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && biaVar2.m.I0() != null)) {
                    uf4 fileLoader6 = piaVar.getFileLoader();
                    TLRPC.Document I07 = biaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = uf4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = biaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        biaVar2.m.y0 = true;
                        str15 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && biaVar2.m.I0() != null)) {
                    uf4 fileLoader7 = piaVar.getFileLoader();
                    TLRPC.Document I08 = biaVar2.m.I0();
                    fileLoader7.getClass();
                    file5 = uf4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = biaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        biaVar2.m.y0 = true;
                        str15 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    piaVar.d0(uf4.t(null, I06), biaVar2);
                    piaVar.getFileLoader().a0(I06, biaVar2.K, 3, 0);
                    return;
                }
            }
            piaVar.d0(str15, biaVar2);
            piaVar.getFileLoader().k0(true, 67108864, str15, false);
            piaVar.g0(biaVar2.m);
        } else if (b == 3) {
            String str16 = biaVar2.m.k.attachPath;
            piaVar.d0(str16, biaVar2);
            uf4 fileLoader8 = piaVar.getFileLoader();
            if (biaVar2.c == null) {
                z3 = true;
            }
            fileLoader8.k0(z3, 50331648, str16, true);
            piaVar.g0(biaVar2.m);
        } else if (b == 4) {
            if (i < 0) {
                z = true;
            } else {
                z = false;
            }
            if (!biaVar2.p && !biaVar2.q) {
                if (!biaVar2.x.isEmpty()) {
                    TLRPC.Message message9 = ((fc7) o40.h(1, biaVar2.x)).k;
                    if (biaVar2.G != 0) {
                        z3 = true;
                    }
                    piaVar.e0(message9, z3);
                }
            } else {
                if (i < 0) {
                    i2 = biaVar2.x.size() - 1;
                } else {
                    i2 = i;
                }
                fc7 fc7Var8 = (fc7) biaVar2.x.get(i2);
                TLRPC.Document I09 = fc7Var8.I0();
                if (I09 == null && (fc7.q1(fc7Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) fc7.q1(fc7Var8);
                    if (i2 >= tL_messageMediaPaidMedia.extended_media.size()) {
                        messageExtendedMedia = null;
                    } else {
                        messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i2);
                    }
                    if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                        messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                    } else {
                        messageMedia = null;
                    }
                    I09 = messageMedia == null ? null : messageMedia.document;
                }
                if (I09 == null && (fc7.q1(fc7Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.MessageMedia f = vr8.f((TLRPC.TL_messageMediaPoll) fc7.q1(fc7Var8), ((Integer) biaVar2.C.get(i2)).intValue());
                    if (f == null) {
                        document = null;
                    } else {
                        document = f.document;
                    }
                    I09 = document;
                }
                if (I09 != null) {
                    fsc fscVar6 = biaVar2.o;
                    if (fscVar6 != null && fscVar6.b() && biaVar2.p) {
                        String str17 = fc7Var8.k.attachPath;
                        if (str17 == null) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(uf4.B(4));
                            sb4.append("/");
                            str17 = j47.p(sb4, I09.id, ".mp4");
                        }
                        piaVar.d0(str17, biaVar2);
                        biaVar2.E.put(fc7Var8, str17);
                        biaVar2.E.put(str17.concat("_i"), fc7Var8);
                        TLRPC.PhotoSize photoSize4 = biaVar2.g;
                        if (photoSize4 != null && photoSize4.location != null) {
                            biaVar2.E.put(str17.concat("_t"), biaVar2.g);
                        }
                        TLRPC.PhotoSize photoSize5 = biaVar2.i;
                        if (photoSize5 != null && photoSize5.location != null) {
                            biaVar2.E.put(str17.concat("_ct"), biaVar2.i);
                        }
                        biaVar2.o.getClass();
                        MediaController.y().e0(fc7Var8, false, true, false);
                        biaVar2.m = fc7Var8;
                        piaVar.g0(fc7Var8);
                    } else {
                        String str18 = fc7Var8.k.attachPath;
                        if (str18 != null) {
                            str = "_i";
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(uf4.B(4));
                            sb5.append("/");
                            str = "_i";
                            str18 = j47.p(sb5, I09.id, ".mp4");
                        }
                        TLMethod tLMethod5 = biaVar2.c;
                        if (tLMethod5 != null) {
                            if (tLMethod5 instanceof TLMethod_messages_sendMultiMedia) {
                                TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) tLMethod5;
                                inputPeer = tLMethod_messages_sendMultiMedia.peer;
                                inputMedia = tLMethod_messages_sendMultiMedia.multi_media.get(i2).media;
                            } else if (tLMethod5 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod5;
                                inputPeer = tL_messages_sendMedia2.peer;
                                TLRPC.InputMedia inputMedia6 = tL_messages_sendMedia2.media;
                                if (inputMedia6 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia6).extended_media.get(i2);
                                } else {
                                    if (inputMedia6 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = vr8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) biaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else if (tLMethod5 instanceof TLMethod_ephemeral_sendMessage) {
                                TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage2 = (TLMethod_ephemeral_sendMessage) tLMethod5;
                                inputPeer = tLMethod_ephemeral_sendMessage2.peer;
                                TLRPC.InputMedia inputMedia7 = tLMethod_ephemeral_sendMessage2.media;
                                if (inputMedia7 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia7).extended_media.get(i2);
                                } else {
                                    if (inputMedia7 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = vr8.e((TLRPC.TL_inputMediaPoll) inputMedia7, ((Integer) biaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else {
                                inputMedia = null;
                                inputPeer = null;
                            }
                            if (inputMedia != null && inputMedia.file == null && !(inputMedia instanceof TLRPC.TL_inputMediaDocument) && biaVar2.p) {
                                piaVar.d0(str18, biaVar2);
                                biaVar2.E.put(fc7Var8, str18);
                                biaVar2.E.put(str18, inputMedia);
                                biaVar2.E.put(str18.concat(str), fc7Var8);
                                TLRPC.PhotoSize photoSize6 = biaVar2.g;
                                if (photoSize6 != null && photoSize6.location != null) {
                                    biaVar2.E.put(str18.concat("_t"), biaVar2.g);
                                }
                                TLRPC.PhotoSize photoSize7 = biaVar2.i;
                                if (photoSize7 != null && photoSize7.location != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(uf4.B(4));
                                    sb6.append("/");
                                    sb6.append(biaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    String l = nu9.l(sb6, biaVar2.i.location.local_id, ".jpg");
                                    biaVar2.E.put(str18.concat("_ct"), biaVar2.i);
                                    biaVar2.E.put(l.concat("_doc"), str18);
                                }
                                fsc fscVar7 = fc7Var8.r0;
                                if (fscVar7 != null && fscVar7.b()) {
                                    piaVar.getFileLoader().j0(str18, false, false, I09.size, 33554432, false);
                                } else {
                                    piaVar.getFileLoader().k0(false, 33554432, str18, false);
                                }
                                piaVar.g0(fc7Var8);
                            } else {
                                String str19 = str;
                                String str20 = str18;
                                TLRPC.PhotoSize photoSize8 = biaVar2.i;
                                if (photoSize8 != null) {
                                    photoSize = photoSize8;
                                    if (biaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(uf4.B(4));
                                        sb7.append("/");
                                        TLRPC.InputMedia inputMedia8 = inputMedia;
                                        sb7.append(biaVar2.i.location.volume_id);
                                        sb7.append("_");
                                        sb7.append(biaVar2.i.location.local_id);
                                        sb7.append(".jpg");
                                        String sb8 = sb7.toString();
                                        piaVar.d0(sb8, biaVar2);
                                        TLRPC.PhotoSize photoSize9 = biaVar2.i;
                                        if (photoSize9 != null && photoSize9.location != null) {
                                            StringBuilder sb9 = new StringBuilder();
                                            sb9.append(uf4.B(4));
                                            sb9.append("/");
                                            sb9.append(biaVar2.i.location.volume_id);
                                            sb9.append("_");
                                            String l2 = nu9.l(sb9, biaVar2.i.location.local_id, ".jpg");
                                            biaVar2.E.put(str20.concat("_ct"), biaVar2.i);
                                            biaVar2.E.put(l2.concat("_doc"), str20);
                                        }
                                        biaVar2.E.put(sb8.concat("_o"), str20);
                                        biaVar2.E.put(str20.concat(str19), fc7Var8);
                                        biaVar2.E.put(fc7Var8, sb8);
                                        biaVar2.E.put(sb8, inputMedia8);
                                        piaVar.getFileLoader().k0(false, 16777216, sb8, true);
                                        piaVar.g0(fc7Var8);
                                    } else {
                                        inputMedia2 = inputMedia;
                                        fc7Var = fc7Var8;
                                    }
                                } else {
                                    inputMedia2 = inputMedia;
                                    fc7Var = fc7Var8;
                                    photoSize = photoSize8;
                                }
                                if (photoSize != null && biaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (biaVar2.c instanceof TLMethod_messages_sendMultiMedia) && (arrayList = biaVar2.D) != null && i2 >= 0 && i2 < arrayList.size() && Boolean.TRUE.equals(biaVar2.D.get(i2))) {
                                    TLRPC.InputFile inputFile4 = biaVar2.j;
                                    inputMedia2.flags &= -65;
                                    inputMedia2.video_cover = null;
                                    TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia3 = new TLMethod_messages_uploadMedia();
                                    tLMethod_messages_uploadMedia3.peer = inputPeer;
                                    tLMethod_messages_uploadMedia3.media = inputMedia2;
                                    biaVar2 = biaVar;
                                    piaVar.getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia3, new ou(piaVar, inputFile4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, biaVar, i2, str20));
                                    piaVar = this;
                                } else if (biaVar2.i != null && biaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null) {
                                    TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia4 = new TLMethod_messages_uploadMedia();
                                    tLMethod_messages_uploadMedia4.peer = inputPeer;
                                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                    tL_inputMediaUploadedPhoto2.file = biaVar2.j;
                                    tLMethod_messages_uploadMedia4.media = tL_inputMediaUploadedPhoto2;
                                    piaVar = this;
                                    getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia4, new po0(piaVar, inputMedia2, biaVar2, str20, fc7Var, (byte) 16));
                                } else {
                                    piaVar = this;
                                    TLRPC.InputMedia inputMedia9 = inputMedia2;
                                    if (biaVar2.g != null) {
                                        String str21 = uf4.B(4) + "/" + biaVar2.g.location.volume_id + "_" + biaVar2.g.location.local_id + ".jpg";
                                        piaVar.d0(str21, biaVar2);
                                        biaVar2.E.put(str21.concat("_o"), str20);
                                        biaVar2.E.put(fc7Var, str21);
                                        biaVar2.E.put(str21, inputMedia9);
                                        piaVar.getFileLoader().k0(false, 16777216, str21, true);
                                        piaVar.g0(fc7Var);
                                    }
                                }
                            }
                        } else {
                            String str22 = str18;
                            piaVar.d0(str22, biaVar2);
                            biaVar2.E.put(fc7Var8, str22);
                            biaVar2.E.put(str22, ((TLRPC.TL_messages_sendEncryptedMultiMedia) biaVar2.d).files.get(i2));
                            biaVar2.E.put(str22.concat(str), fc7Var8);
                            TLRPC.PhotoSize photoSize10 = biaVar2.g;
                            if (photoSize10 != null && photoSize10.location != null) {
                                biaVar2.E.put(str22.concat("_t"), biaVar2.g);
                            }
                            fsc fscVar8 = fc7Var8.r0;
                            if (fscVar8 != null && fscVar8.b()) {
                                piaVar.getFileLoader().j0(str22, true, false, I09.size, 33554432, false);
                            } else {
                                piaVar.getFileLoader().k0(true, 33554432, str22, false);
                            }
                            piaVar.g0(fc7Var8);
                        }
                    }
                    inputFile = null;
                    biaVar2.o = null;
                    biaVar2.g = null;
                    biaVar2.i = null;
                } else {
                    String str23 = biaVar2.l;
                    if (str23 != null) {
                        piaVar.d0(str23, biaVar2);
                        biaVar2.E.put(fc7Var8, biaVar2.l);
                        biaVar2.E.put(biaVar2.l, fc7Var8);
                        fu5.z().I(piaVar.currentAccount, biaVar2.l, "file");
                        inputFile = null;
                        biaVar2.l = null;
                    } else {
                        TLMethod tLMethod6 = biaVar2.c;
                        if (tLMethod6 instanceof TLMethod_messages_sendMultiMedia) {
                            tLObject = ((TLMethod_messages_sendMultiMedia) tLMethod6).multi_media.get(i2).media;
                        } else {
                            if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.InputMedia inputMedia10 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                                if (inputMedia10 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia10).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia11 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                                    if (inputMedia11 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = vr8.e((TLRPC.TL_inputMediaPoll) inputMedia11, ((Integer) biaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            if (tLMethod6 instanceof TLMethod_ephemeral_sendMessage) {
                                TLRPC.InputMedia inputMedia12 = ((TLMethod_ephemeral_sendMessage) tLMethod6).media;
                                if (inputMedia12 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia12).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia13 = ((TLMethod_ephemeral_sendMessage) tLMethod6).media;
                                    if (inputMedia13 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = vr8.e((TLRPC.TL_inputMediaPoll) inputMedia13, ((Integer) biaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            tLObject = ((TLRPC.TL_messages_sendEncryptedMultiMedia) biaVar2.d).files.get(i2);
                        }
                        uf4.I(piaVar.currentAccount);
                        String file6 = uf4.L(biaVar2.g).toString();
                        piaVar.d0(file6, biaVar2);
                        biaVar2.E.put(file6, tLObject);
                        biaVar2.E.put(fc7Var8, file6);
                        uf4 fileLoader9 = piaVar.getFileLoader();
                        if (biaVar2.d != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fileLoader9.k0(z2, 16777216, file6, true);
                        piaVar.g0(fc7Var8);
                        inputFile = null;
                        biaVar2.g = null;
                    }
                }
                biaVar2.j = inputFile;
                biaVar2.p = false;
                biaVar2.q = false;
            }
            piaVar.s0(biaVar2, z);
        } else if (b == 5) {
            String str24 = "stickerset_" + biaVar2.m.i1();
            TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
            tLMethod_messages_getStickerSet.stickerset = (TLRPC.InputStickerSet) biaVar2.K;
            piaVar.getConnectionsManager().sendRequest(tLMethod_messages_getStickerSet, new lc8((tw7) piaVar, (Object) biaVar2, str24, (byte) 13));
            piaVar.d0(str24, biaVar2);
        }
    }

    public final void M(TLMethod tLMethod, fc7 fc7Var, String str, bia biaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, fc7Var, str, null, false, biaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final fc7 fc7Var, final String str, final bia biaVar, final boolean z, final bia biaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        bia x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof TLMethod_messages_addPollAnswer) {
            TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer = (TLMethod_messages_addPollAnswer) tLMethod;
            TLRPC.InputMedia inputMedia = tLMethod_messages_addPollAnswer.answer.input_media;
            if (!(inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) && !(inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto)) {
                tLMethod2 = tLMethod;
            } else {
                TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
                tLMethod_messages_uploadMedia.peer = tLMethod_messages_addPollAnswer.peer;
                tLMethod_messages_uploadMedia.media = tLMethod_messages_addPollAnswer.answer.input_media;
                getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia, new aha(this, tLMethod_messages_addPollAnswer, tLMethod, fc7Var, str, biaVar, z, biaVar2, obj, hashMap, z2));
                return;
            }
        }
        int i = 0;
        boolean z3 = false;
        if (!(tLMethod2 instanceof TLMethod_messages_editMessage) && z && (x = x(fc7Var.i1(), fc7.E0(fc7Var.k))) != null) {
            if (biaVar != null) {
                z3 = biaVar.H;
            }
            ?? obj2 = new Object();
            obj2.a = tLMethod2;
            obj2.b = fc7Var;
            obj2.d = str;
            obj2.g = biaVar2;
            obj2.h = obj;
            obj2.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(obj2);
            if (biaVar != null && (arrayList = biaVar.b) != null) {
                x.b.addAll(arrayList);
                return;
            }
            return;
        }
        TLRPC.Message message = fc7Var.k;
        e0(message, z2);
        a9b v = a9b.v(this.currentAccount, false);
        fga fgaVar = new fga(this, tLMethod2, fc7Var, str, biaVar, z, biaVar2, obj, hashMap, z2, (byte) 1);
        if (fc7Var.k != null) {
            int i1 = fc7Var.i1();
            if (a9b.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(i1))) {
                v.R.put(Integer.valueOf(i1), fgaVar);
                return;
            }
        }
        if (dr0.b(this.currentAccount).a(tLMethod, Collections.singletonList(fc7Var), new fga(this, tLMethod, fc7Var, str, biaVar, z, biaVar2, obj, hashMap, z2, (byte) 2))) {
            if (l74.g(this.currentAccount).a(tLMethod, Collections.singletonList(fc7Var), new cqc() {
                @Override
                public final void a(Object obj3) {
                    boolean z4 = z2;
                    pia.this.N((TLMethod) obj3, fc7Var, str, biaVar, z, biaVar2, obj, hashMap, z4);
                }
            })) {
                ConnectionsManager connectionsManager = getConnectionsManager();
                aha ahaVar = new aha(this, tLMethod, fc7Var, str, biaVar, z, biaVar2, obj, hashMap, z2, message);
                n2a n2aVar = new n2a(this, message, (byte) 6);
                if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
                    i = 128;
                }
                message.reqId = connectionsManager.sendRequest(tLMethod, ahaVar, n2aVar, i | 68);
                if (biaVar != null) {
                    biaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final bia biaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((fc7) arrayList.get(i)).k, z);
        }
        if (!a9b.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) {
            public final pia b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, biaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, biaVar, z);
                        return;
                }
            }
        }) || !dr0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) {
            public final pia b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, biaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, biaVar, z);
                        return;
                }
            }
        }) || !l74.g(this.currentAccount).a(tLMethod, arrayList, new pz8(this, arrayList, arrayList2, arrayList3, biaVar, z))) {
            return;
        }
        getConnectionsManager().sendRequest(tLMethod, new un6(this, arrayList3, tLMethod, arrayList, arrayList2, biaVar, z), (QuickAckDelegate) null, 68);
    }

    public final void P(long j, Uri uri, ArrayList arrayList, d86 d86Var) {
        if (this.E.f(j) != null) {
            d86Var.run(0L);
            return;
        }
        if (qi3.y(j)) {
            long j2 = -j;
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
            if (M0 != null && !M0.megagroup) {
                getMessagesController().R(null, j2, null, new mu(this, uri, arrayList, d86Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new rh7(this, arrayList, j, uri, d86Var, (byte) 14)).start();
    }

    public final void a(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            TLRPC.InputPeer l1 = getMessagesController().l1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMedia.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = l1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMedia.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = l1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void b(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            TLRPC.InputPeer l1 = getMessagesController().l1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMessage.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = l1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMessage.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = l1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void b0(fc7 fc7Var, long j, long j2, long j3, te7 te7Var) {
        TLRPC.WebPage webPage;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty) && !(messageMedia instanceof TLRPC.TL_messageMediaWebPage) && !(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (qi3.B(j)) {
                    TLRPC.Message message2 = fc7Var.k;
                    if (message2.peer_id != null) {
                        TLRPC.MessageMedia messageMedia2 = message2.media;
                        if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                            hashMap = new HashMap();
                            hashMap.put("parentObject", "sent_" + fc7Var.k.peer_id.channel_id + "_" + fc7Var.i1() + "_" + fc7.E0(fc7Var.k) + "_" + fc7Var.D + "_" + fc7Var.W1());
                        }
                    }
                }
                HashMap hashMap2 = hashMap;
                TLRPC.Message message3 = fc7Var.k;
                TLRPC.MessageMedia messageMedia3 = message3.media;
                TLRPC.Photo photo = messageMedia3.photo;
                if (photo instanceof TLRPC.TL_photo) {
                    nia c = nia.c(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, fc7Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, fc7Var, null, false, false);
                    c.S = j2;
                    c.T = j3;
                    c.V = te7Var;
                    q0(c);
                    return;
                }
                TLRPC.Document document = messageMedia3.document;
                if (document instanceof TLRPC.TL_document) {
                    nia f = nia.f((TLRPC.TL_document) document, null, message3.attachPath, j, fc7Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, fc7Var, null, false);
                    f.S = j2;
                    f.T = j3;
                    f.V = te7Var;
                    q0(f);
                } else if (!(messageMedia3 instanceof TLRPC.TL_messageMediaVenue) && !(messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                    if (messageMedia3.phone_number != null) {
                        TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                        TLRPC.MessageMedia messageMedia4 = fc7Var.k.media;
                        tL_userContact_old2.phone = messageMedia4.phone_number;
                        tL_userContact_old2.first_name = messageMedia4.first_name;
                        tL_userContact_old2.last_name = messageMedia4.last_name;
                        tL_userContact_old2.id = messageMedia4.user_id;
                        nia g = nia.g(tL_userContact_old2, j, fc7Var.C, null, null, null, true, 0, 0);
                        g.T = j3;
                        g.V = te7Var;
                        g.S = j2;
                        q0(g);
                    } else if (!qi3.B(j)) {
                        p0(ho4.t(fc7Var), j, true, false, true, 0, 0, null, -1, j2, j3, te7Var);
                    }
                } else {
                    nia d = nia.d(messageMedia3, j, fc7Var.C, null, null, null, true, 0);
                    d.S = j2;
                    d.T = j3;
                    d.V = te7Var;
                    q0(d);
                }
            } else if (message.message != null) {
                if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                    webPage = messageMedia.webpage;
                } else {
                    webPage = null;
                }
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < fc7Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = fc7Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                nia b = nia.b(fc7Var.k.message, j, fc7Var.C, null, webPage, true, arrayList, null, null, true, 0, 0, null, false);
                b.S = j2;
                b.T = j3;
                b.V = te7Var;
                q0(b);
            } else if (qi3.B(j)) {
                p0(ho4.t(fc7Var), j, true, false, true, 0, 0, null, -1, j2, j3, te7Var);
            }
        }
    }

    public final void c(TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages, long j) {
        if (j != 0) {
            TLRPC.InputPeer l1 = getMessagesController().l1(j);
            TLRPC.InputReplyTo inputReplyTo = tLMethod_messages_forwardMessages.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = l1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tLMethod_messages_forwardMessages.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = l1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size != 0 && sparseArray.size() == 0) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new bl7(messagesStorage, (byte) 27));
        }
    }

    public final void d(TLMethod_messages_sendInlineBotResult tLMethod_messages_sendInlineBotResult, long j) {
        if (j != 0) {
            TLRPC.InputPeer l1 = getMessagesController().l1(j);
            TLRPC.InputReplyTo inputReplyTo = tLMethod_messages_sendInlineBotResult.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = l1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tLMethod_messages_sendInlineBotResult.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = l1;
        }
    }

    public final void d0(String str, bia biaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(biaVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia, long j) {
        if (j != 0) {
            TLRPC.InputPeer l1 = getMessagesController().l1(j);
            TLRPC.InputReplyTo inputReplyTo = tLMethod_messages_sendMultiMedia.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = l1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tLMethod_messages_sendMultiMedia.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = l1;
            tLMethod_messages_sendMultiMedia.flags |= 1;
        }
    }

    public final void e0(TLRPC.Message message, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            bm.g3(new sga(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(fc7 fc7Var) {
        ArrayList t = ho4.t(fc7Var);
        if (fc7Var != null && fc7Var.D == 29) {
            bia biaVar = null;
            for (Map.Entry entry : this.a.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                for (int i = 0; i < arrayList.size(); i++) {
                    bia biaVar2 = (bia) arrayList.get(i);
                    if (biaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= biaVar2.x.size()) {
                                break;
                            } else if (((fc7) biaVar2.x.get(i2)).i1() == fc7Var.i1()) {
                                biaVar = biaVar2;
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (biaVar == null) {
                    }
                }
            }
            if (biaVar != null) {
                t.clear();
                t.addAll(biaVar.x);
            }
        }
        g(t);
    }

    public final void f0(TLRPC.Message message, boolean z) {
        boolean z2;
        if (message != null) {
            int i = message.id;
            if (i > 0) {
                this.d.put(i, message);
                return;
            }
            SparseArray sparseArray = this.c;
            if (sparseArray.indexOfKey(i) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i0(message.id, z);
            sparseArray.put(message.id, message);
            if (!z && !z2 && !fc7.m3(message)) {
                long E0 = fc7.E0(message);
                kp6 kp6Var = this.f;
                kp6Var.k(E0, Integer.valueOf(((Integer) kp6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(xw7.p1, new Object[0]);
            }
        }
    }

    public final void g(ArrayList arrayList) {
        HashMap hashMap;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        fc7 fc7Var;
        int i5;
        String G;
        TLRPC.Message message;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        long j2 = 0;
        int i8 = 0;
        boolean z2 = false;
        while (true) {
            int size = arrayList.size();
            hashMap = this.a;
            if (i8 >= size) {
                break;
            }
            fc7 fc7Var2 = (fc7) arrayList.get(i8);
            if (fc7Var2.r1) {
                i3 = 1;
            } else {
                i3 = i6;
            }
            long E0 = fc7.E0(fc7Var2.k);
            arrayList4.add(Integer.valueOf(fc7Var2.i1()));
            if (fc7.k4(fc7Var2.k)) {
                i7 = fc7.M1(fc7Var2.k);
            }
            TLRPC.Message h0 = h0(fc7Var2.i1(), fc7Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            a9b v = a9b.v(this.currentAccount, z);
            v8b v8bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (v8bVar != null && v8bVar.b == fc7.E0(fc7Var2.k)) {
                v8b v8bVar2 = v.N;
                int i1 = fc7Var2.i1();
                u8b u8bVar = v8bVar2.p;
                v31 v31Var = v8bVar2.d;
                i4 = i8;
                HashSet hashSet = v8bVar2.k;
                j = E0;
                if (!v8bVar2.n && !v8bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            fc7Var = (fc7) it.next();
                            Iterator it2 = it;
                            if (fc7Var.i1() == i1) {
                                hashSet.remove(fc7Var);
                                break;
                            }
                            it = it2;
                        } else {
                            fc7Var = null;
                            break;
                        }
                    }
                    if (hashSet.isEmpty()) {
                        v8bVar2.n = true;
                        v8bVar2.c.b();
                        v.N = null;
                    } else {
                        v8bVar2.g--;
                        if (fc7Var != null && (message = fc7Var.k) != null) {
                            v8bVar2.h -= message.paid_message_stars;
                        }
                        z8b z8bVar = v8bVar2.f;
                        if (z8bVar != null) {
                            z8bVar.b = 3000L;
                            bm.r(u8bVar);
                            bm.h3(u8bVar, 3000L);
                        }
                        jo joVar = v31Var.b;
                        int i9 = v8bVar2.g;
                        if (i9 == 1) {
                            G = wi6.M0(2131747296, null);
                            i5 = 0;
                        } else {
                            i5 = 0;
                            G = wi6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        joVar.setText(G);
                        v31Var.c.setText(bm.W2(wi6.H(',', "PaidMessageSentSubtitle", Math.max(i5, (int) v8bVar2.h))));
                        v31Var.a.d();
                    }
                }
            } else {
                i4 = i8;
                j = E0;
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ArrayList arrayList6 = (ArrayList) entry.getValue();
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList6.size()) {
                        bia biaVar = (bia) arrayList6.get(i10);
                        if (biaVar.e == 4) {
                            fc7 fc7Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 < biaVar.x.size()) {
                                    fc7Var3 = (fc7) biaVar.x.get(i11);
                                    if (fc7Var3.i1() == fc7Var2.i1()) {
                                        i0(fc7Var2.i1(), fc7Var2.r1);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    i11 = -1;
                                    break;
                                }
                            }
                            if (i11 >= 0) {
                                biaVar.x.remove(i11);
                                biaVar.z.remove(i11);
                                biaVar.B.remove(i11);
                                if (!biaVar.y.isEmpty()) {
                                    biaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = biaVar.c;
                                if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                                    ((TLMethod_messages_sendMultiMedia) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                                                vr8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) biaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                                        TLRPC.InputMedia inputMedia3 = ((TLMethod_ephemeral_sendMessage) tLMethod).media;
                                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia3).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia4 = ((TLMethod_ephemeral_sendMessage) tLMethod).media;
                                            if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                vr8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) biaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) biaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.y().c(fc7Var2);
                                String str = (String) biaVar.E.get(fc7Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (biaVar.x.isEmpty()) {
                                    biaVar.d();
                                } else {
                                    if (biaVar.G == fc7Var2.i1()) {
                                        fc7 fc7Var4 = (fc7) o40.h(1, biaVar.x);
                                        biaVar.G = fc7Var4.i1();
                                        fc7Var4.k.params.put("final", "1");
                                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                        tL_messages_messages.messages.add(fc7Var4.k);
                                        getMessagesStorage().l1(-2, 0, i3, biaVar.a, 0L, tL_messages_messages, false);
                                    }
                                    if (!arrayList3.contains(biaVar)) {
                                        arrayList3.add(biaVar);
                                    }
                                }
                            }
                        } else if (biaVar.m.i1() == fc7Var2.i1()) {
                            i0(fc7Var2.i1(), fc7Var2.r1);
                            arrayList6.remove(i10);
                            biaVar.d();
                            MediaController.y().c(biaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (biaVar.d != null) {
                                    z2 = true;
                                }
                            }
                        } else {
                            i10++;
                        }
                    }
                }
            }
            i8 = i4 + 1;
            i6 = i3;
            arrayList4 = arrayList5;
            j2 = j;
            z = false;
        }
        ArrayList arrayList7 = arrayList4;
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            String str2 = (String) arrayList2.get(i12);
            if (str2.startsWith("http")) {
                fu5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((bia) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((fc7) arrayList.get(0)).i3() && ((fc7) arrayList.get(0)).D1 != null) {
            k0((fc7) arrayList.get(0));
        } else if (arrayList.size() != 1 || !((fc7) arrayList.get(0)).i3() || !((fc7) arrayList.get(0)).c4()) {
            if (!arrayList.isEmpty() && fc7.n5(((fc7) arrayList.get(0)).k)) {
                i2 = 9;
            } else if (!arrayList.isEmpty() && fc7.k4(((fc7) arrayList.get(0)).k)) {
                i2 = 5;
            } else {
                if (i6 != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                getMessagesController().X(arrayList7, null, null, j2, i7, false, i);
            }
            i = i2;
            getMessagesController().X(arrayList7, null, null, j2, i7, false, i);
        }
    }

    public final void g0(fc7 fc7Var) {
        boolean z;
        if (fc7Var != null && fc7Var.i1() <= 0 && !fc7Var.r1) {
            TLRPC.Message message = fc7Var.k;
            int i = message.id;
            SparseArray sparseArray = this.e;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            sparseArray.put(message.id, message);
            if (!z && !fc7.m3(message)) {
                long E0 = fc7.E0(message);
                kp6 kp6Var = this.h;
                kp6Var.k(E0, Integer.valueOf(((Integer) kp6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(xw7.p1, new Object[0]);
            }
        }
    }

    public final TLRPC.Message h0(int i, boolean z) {
        if (i > 0) {
            SparseArray sparseArray = this.d;
            TLRPC.Message message = (TLRPC.Message) sparseArray.get(i);
            if (message != null) {
                sparseArray.remove(i);
            }
            return message;
        }
        SparseArray sparseArray2 = this.c;
        TLRPC.Message message2 = (TLRPC.Message) sparseArray2.get(i);
        if (message2 != null) {
            sparseArray2.remove(i);
            if (!z) {
                long E0 = fc7.E0(message2);
                kp6 kp6Var = this.f;
                Integer num = (Integer) kp6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        kp6Var.l(E0);
                    } else {
                        kp6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(xw7.p1, new Object[0]);
                }
            }
        }
        return message2;
    }

    public final void i0(int i, boolean z) {
        if (i <= 0 && !z) {
            SparseArray sparseArray = this.e;
            TLRPC.Message message = (TLRPC.Message) sparseArray.get(i);
            if (message != null) {
                sparseArray.remove(i);
                long E0 = fc7.E0(message);
                kp6 kp6Var = this.h;
                Integer num = (Integer) kp6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        kp6Var.l(E0);
                    } else {
                        kp6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(xw7.p1, new Object[0]);
                }
            }
        }
    }

    public final boolean j0(long j, fc7 fc7Var, boolean z) {
        long j2;
        int i = 0;
        if (fc7Var.i1() >= 0) {
            if (fc7Var.i3()) {
                s(fc7Var, null, null, null, null, null, null, null, true, fc7Var.y2(), fc7Var);
                return false;
            }
        } else {
            TLRPC.Message message = fc7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                if (z) {
                    k(fc7Var, null, false);
                }
            } else {
                boolean z2 = messageAction instanceof TLRPC.TL_messageEncryptedAction;
                int i2 = xw7.r;
                if (z2) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (fc7.E0(message) & 4294967295L)));
                    if (a1 == null) {
                        getMessagesStorage().Q0(fc7Var.r1 ? 1 : 0, fc7Var.k);
                        fc7Var.k.send_state = 2;
                        getNotificationCenter().k(xw7.L, Integer.valueOf(fc7Var.i1()));
                        c0(fc7Var.i1());
                        return false;
                    }
                    TLRPC.Message message2 = fc7Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = fc7Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(a1, fc7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(a1, null, fc7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(a1, fc7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(a1, fc7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(a1, null, fc7Var.k);
                        return true;
                    } else {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                            q8a secretChatHelper = getSecretChatHelper();
                            TLRPC.Message message3 = fc7Var.k;
                            secretChatHelper.getClass();
                            if (a1 instanceof TLRPC.TL_encryptedChat) {
                                TLRPC.DecryptedMessage tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
                                if (message3 != null) {
                                    tL_decryptedMessageService.action = message3.action.encryptedAction;
                                } else {
                                    TLRPC.DecryptedMessageAction tL_decryptedMessageActionScreenshotMessages = new TLRPC.TL_decryptedMessageActionScreenshotMessages();
                                    tL_decryptedMessageService.action = tL_decryptedMessageActionScreenshotMessages;
                                    tL_decryptedMessageActionScreenshotMessages.random_ids = null;
                                    message3 = secretChatHelper.d(a1, tL_decryptedMessageActionScreenshotMessages);
                                    fc7 fc7Var2 = new fc7(secretChatHelper.currentAccount, message3, false, false);
                                    fc7Var2.k.send_state = 1;
                                    fc7Var2.Y1 = true;
                                    secretChatHelper.getMessagesController().C5(0, message3.dialog_id, ho4.t(fc7Var2));
                                    secretChatHelper.getNotificationCenter().k(i2, new Object[0]);
                                }
                                TLRPC.Message message4 = message3;
                                tL_decryptedMessageService.random_id = message4.random_id;
                                secretChatHelper.j(tL_decryptedMessageService, message4, a1, null, null, null);
                                return true;
                            }
                        } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                            if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                                getSecretChatHelper().y(a1, 0, 0, fc7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                                getSecretChatHelper().s(a1, fc7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                                getSecretChatHelper().p(a1, fc7Var.k, 0L);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                                getSecretChatHelper().x(a1, fc7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                                getSecretChatHelper().q(a1, fc7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                                getSecretChatHelper().v(a1, fc7Var.k);
                            }
                        }
                        return true;
                    }
                }
                if (messageAction instanceof TLRPC.TL_messageActionScreenshotTaken) {
                    TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(fc7.E0(fc7Var.k)));
                    int R1 = fc7Var.R1();
                    TLRPC.Message message5 = fc7Var.k;
                    if (Z1 != null && R1 != 0 && Z1.id != getUserConfig().e()) {
                        TLMethod_messages_sendScreenshotNotification tLMethod_messages_sendScreenshotNotification = new TLMethod_messages_sendScreenshotNotification();
                        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                        tLMethod_messages_sendScreenshotNotification.peer = tL_inputPeerUser;
                        tL_inputPeerUser.access_hash = Z1.access_hash;
                        tL_inputPeerUser.user_id = Z1.id;
                        if (message5 != null) {
                            TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                            tL_inputReplyToMessage.reply_to_msg_id = R1;
                            tLMethod_messages_sendScreenshotNotification.reply_to = tL_inputReplyToMessage;
                            tLMethod_messages_sendScreenshotNotification.random_id = message5.random_id;
                        } else {
                            message5 = new TLRPC.TL_messageService();
                            message5.random_id = D();
                            message5.dialog_id = Z1.id;
                            message5.unread = true;
                            message5.out = true;
                            int i3 = getUserConfig().i();
                            message5.id = i3;
                            message5.local_id = i3;
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            message5.from_id = tL_peerUser;
                            tL_peerUser.user_id = getUserConfig().e();
                            message5.flags |= 264;
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            message5.reply_to = tL_messageReplyHeader;
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = R1;
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            message5.peer_id = tL_peerUser2;
                            tL_peerUser2.user_id = Z1.id;
                            message5.date = getConnectionsManager().getCurrentTime();
                            message5.action = new TLRPC.TL_messageActionScreenshotTaken();
                            getUserConfig().u(false);
                        }
                        tLMethod_messages_sendScreenshotNotification.random_id = message5.random_id;
                        fc7 fc7Var3 = new fc7(this.currentAccount, message5, false, true);
                        fc7Var3.k.send_state = 1;
                        fc7Var3.Y1 = true;
                        getMessagesController().C5(0, message5.dialog_id, ho4.t(fc7Var3));
                        getNotificationCenter().k(i2, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().n1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(tLMethod_messages_sendScreenshotNotification, fc7Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(fc7Var.i1(), fc7Var);
                }
                long E0 = fc7.E0(fc7Var.k);
                TLRPC.Message message6 = fc7Var.k;
                String str = message6.attachPath;
                TLRPC.ReplyMarkup replyMarkup = message6.reply_markup;
                HashMap<String, String> hashMap = message6.params;
                boolean z3 = !message6.silent;
                if (fc7Var.r1) {
                    i = message6.date;
                }
                nia c = nia.c(null, null, null, null, null, null, null, null, null, null, E0, str, null, null, null, true, fc7Var, null, replyMarkup, hashMap, z3, i, 0, 0, null, null, false, false);
                TLRPC.Message message7 = fc7Var.k;
                if (message7 != null) {
                    TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message7.quick_reply_shortcut;
                    if (inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcut) {
                        c.O = ((TLRPC.TL_inputQuickReplyShortcut) inputQuickReplyShortcut).shortcut;
                    }
                    c.P = fc7.M1(message7);
                    message7 = fc7Var.k;
                    c.S = message7.paid_message_stars;
                }
                if (message7 != null) {
                    j2 = message7.ephemeralReceiverBotId;
                } else {
                    j2 = 0;
                }
                c.Z = j2;
                c.S = j;
                q0(c);
                return true;
            }
        }
        return false;
    }

    public final void k(fc7 fc7Var, TLRPC.Updates updates, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<TLRPC.Update> arrayList;
        if (fc7Var == null) {
            return;
        }
        long E0 = fc7.E0(fc7Var.k);
        long j = fc7Var.k.random_id;
        boolean z2 = true;
        if (updates != null) {
            ArrayList<TLRPC.Update> arrayList2 = updates.updates;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    TLRPC.Update update = arrayList2.get(i2);
                    i2++;
                    TLRPC.Update update2 = update;
                    if (update2 instanceof TL_update.TL_updateMessageID) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update2;
                        arrayList = arrayList2;
                        if (tL_updateMessageID.random_id == j) {
                            i = tL_updateMessageID.id;
                            break;
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    arrayList2 = arrayList;
                } else {
                    i = 0;
                    break;
                }
            }
            for (int i3 = 0; i3 < updates.updates.size(); i3++) {
                TLRPC.Update update3 = updates.updates.get(i3);
                if (update3 instanceof TL_update.TL_updateNewMessage) {
                    TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update3;
                    message2 = tL_updateNewMessage.message;
                    if ((message2.action instanceof TLRPC.TL_messageActionGramTransfer) && message2.out && qi3.n(message2.peer_id) == E0 && (i == 0 || message2.id == i)) {
                        updates.updates.remove(i3);
                        Utilities.d.b(new gga(this, tL_updateNewMessage, (byte) 2));
                        break;
                    }
                }
            }
            message2 = null;
            if (message2 != null) {
                for (int size2 = updates.updates.size() - 1; size2 >= 0; size2--) {
                    TLRPC.Update update4 = updates.updates.get(size2);
                    if ((update4 instanceof TL_update.TL_updateMessageID) && ((TL_update.TL_updateMessageID) update4).random_id == j) {
                        updates.updates.remove(size2);
                    }
                }
            }
            message = message2;
        } else {
            i = 0;
            message = null;
        }
        int i4 = fc7Var.k.local_id;
        if (i4 >= 0) {
            i4 = fc7Var.i1();
        }
        int i5 = i4;
        if (message == null) {
            if (fc7Var.i1() > 0) {
                c0(i5);
                h0(i5, false);
                return;
            }
            if (!z && i == 0) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.id = i5;
                tL_messageService.dialog_id = E0;
                getMessagesStorage().Q0(0, tL_messageService);
                fc7Var.k.send_state = 2;
                fc7Var.M1 = true;
                getNotificationCenter().k(xw7.L, Integer.valueOf(i5));
            } else {
                en7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new nl7(messagesStorage, j, E0, Integer.valueOf(i5), i5, fc7Var.k.date));
                fc7Var.k.send_state = 0;
                fc7Var.M1 = true;
                getNotificationCenter().k(xw7.I, Integer.valueOf(i5));
            }
            c0(i5);
            h0(i5, false);
            return;
        }
        message.dialog_id = E0;
        message.local_id = 0;
        message.send_state = 0;
        Integer num = (Integer) getMessagesController().S.get(Long.valueOf(E0));
        if (num == null) {
            num = Integer.valueOf(getMessagesStorage().U(E0, true));
            getMessagesController().S.put(Long.valueOf(E0), num);
        }
        if (num.intValue() >= message.id) {
            z2 = false;
        }
        message.unread = z2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(message);
        getMessagesStorage().a.b(new uh7(this, j, E0, i5, message, arrayList3, fc7Var));
    }

    public final void k0(fc7 fc7Var) {
        fc7Var.q1 = true;
        TLRPC.Message message = fc7Var.k;
        message.media = fc7Var.D1;
        message.message = fc7Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = fc7Var.F1;
        message.entities = arrayList;
        message.attachPath = fc7Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        fc7Var.D1 = null;
        fc7Var.C1 = null;
        fc7Var.F1 = null;
        fc7Var.G1 = null;
        fc7Var.r0 = null;
        fc7Var.D = -1;
        fc7Var.X5();
        fc7Var.z = null;
        if (fc7Var.D != 0) {
            fc7Var.l0();
        } else {
            fc7Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(fc7Var.k);
        getMessagesStorage().n1(arrayList2, false, true, false, 0, false, fc7Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(xw7.o0, Long.valueOf(fc7.E0(fc7Var.k)), ho4.t(fc7Var));
    }

    public final void m0(boolean r18, defpackage.fc7 r19, org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto r20, org.telegram.tgnet.TLRPC.TL_inputCheckPasswordSRP r21, org.telegram.ui.TwoStepVerificationActivity r22, defpackage.zv1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.m0(boolean, fc7, org.telegram.tgnet.tl.TL_keyboard$KeyboardButtonProto, org.telegram.tgnet.TLRPC$TL_inputCheckPasswordSRP, org.telegram.ui.TwoStepVerificationActivity, zv1):void");
    }

    public final void n0(fc7 fc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        if (fc7Var != null && keyboardButtonProto != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(fc7.E0(fc7Var.k));
            sb.append("_");
            sb.append(fc7Var.i1());
            sb.append("_");
            sb.append(Utilities.f(keyboardButtonProto.getData()));
            sb.append("_");
            if (rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                str = "1";
            } else {
                str = "0";
            }
            sb.append(str);
            this.n.put(sb.toString(), fc7Var);
            this.H.n();
        }
    }

    public final TLRPC.TL_inputReplyToMessage o(TLRPC.TL_messageReplyHeader tL_messageReplyHeader) {
        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
        tL_inputReplyToMessage.reply_to_msg_id = tL_messageReplyHeader.reply_to_msg_id;
        int i = tL_messageReplyHeader.flags;
        if ((i & 2) != 0) {
            tL_inputReplyToMessage.flags |= 1;
            tL_inputReplyToMessage.top_msg_id = tL_messageReplyHeader.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            tL_inputReplyToMessage.flags |= 2;
            tL_inputReplyToMessage.reply_to_peer_id = pk7.u1(this.currentAccount).o1(tL_messageReplyHeader.reply_to_peer_id);
        }
        if (tL_messageReplyHeader.quote) {
            ArrayList<TL_iv.RichText> arrayList = tL_messageReplyHeader.quote_rich;
            if (arrayList != null) {
                tL_inputReplyToMessage.quote_rich = arrayList;
            } else if ((tL_messageReplyHeader.flags & 64) != 0) {
                tL_inputReplyToMessage.flags |= 4;
                tL_inputReplyToMessage.quote_text = tL_messageReplyHeader.quote_text;
            }
            if (arrayList == null && (tL_messageReplyHeader.flags & 128) != 0) {
                tL_inputReplyToMessage.flags |= 8;
                tL_inputReplyToMessage.quote_entities = tL_messageReplyHeader.quote_entities;
            }
            if ((tL_messageReplyHeader.flags & 1024) != 0) {
                tL_inputReplyToMessage.flags |= 16;
                tL_inputReplyToMessage.quote_offset = tL_messageReplyHeader.quote_offset;
            }
        }
        if ((tL_messageReplyHeader.flags & 2048) != 0) {
            tL_inputReplyToMessage.flags |= 64;
            tL_inputReplyToMessage.todo_item_id = tL_messageReplyHeader.todo_item_id;
        }
        byte[] bArr = tL_messageReplyHeader.poll_option;
        if (bArr != null) {
            tL_inputReplyToMessage.poll_option = bArr;
        }
        return tL_inputReplyToMessage;
    }

    public final void o0(TLRPC.InputPeer inputPeer, TLRPC.TL_inputMediaGame tL_inputMediaGame, long j, long j2) {
        long D;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null && tL_inputMediaGame != null) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
            tL_messages_sendMedia.peer = inputPeer;
            boolean z = inputPeer instanceof TLRPC.TL_inputPeerChannel;
            int i = this.currentAccount;
            if (z) {
                tL_messages_sendMedia.silent = pk7.u1(i).Z3.getBoolean("silent_" + (-inputPeer.channel_id), false);
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                tL_messages_sendMedia.silent = pk7.u1(i).Z3.getBoolean("silent_" + (-inputPeer.chat_id), false);
            } else {
                tL_messages_sendMedia.silent = pk7.u1(i).Z3.getBoolean("silent_" + inputPeer.user_id, false);
            }
            if (j != 0) {
                D = j;
            } else {
                D = D();
            }
            tL_messages_sendMedia.random_id = D;
            tL_messages_sendMedia.message = "";
            tL_messages_sendMedia.media = tL_inputMediaGame;
            long M = bf2.M(getMessagesController().M0(Long.valueOf(inputPeer.chat_id)), getMessagesController().N0(inputPeer.chat_id), false);
            if (M != znc.h(this.currentAccount).e()) {
                tL_messages_sendMedia.send_as = getMessagesController().l1(M);
            }
            long O1 = getMessagesController().O1(qi3.m(inputPeer));
            if (O1 <= 0) {
                O1 = qi3.j(getMessagesController().Q2(qi3.m(inputPeer)));
            }
            if (O1 > 0) {
                tL_messages_sendMedia.flags |= 2097152;
                tL_messages_sendMedia.allow_paid_stars = O1;
            }
            if (j2 == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + tL_inputMediaGame.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                }
                try {
                    nativeByteBuffer.writeInt32(3);
                    nativeByteBuffer.writeInt64(j);
                    inputPeer.serializeToStream(nativeByteBuffer);
                    tL_inputMediaGame.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    zf4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j2 = getMessagesStorage().A(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_sendMedia, new nx2(this, j2, (byte) 5));
                }
                j2 = getMessagesStorage().A(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_sendMedia, new nx2(this, j2, (byte) 5));
        }
    }

    public final TLRPC.TL_inputReplyToStory p(TL_stories.StoryItem storyItem) {
        TLRPC.TL_inputReplyToStory tL_inputReplyToStory = new TLRPC.TL_inputReplyToStory();
        tL_inputReplyToStory.story_id = storyItem.id;
        tL_inputReplyToStory.peer = getMessagesController().l1(storyItem.dialogId);
        return tL_inputReplyToStory;
    }

    public final int p0(final java.util.ArrayList r62, long r63, final boolean r65, final boolean r66, final boolean r67, final int r68, final int r69, final defpackage.fc7 r70, final int r71, long r72, final long r74, final defpackage.te7 r76) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.p0(java.util.ArrayList, long, boolean, boolean, boolean, int, int, fc7, int, long, long, te7):int");
    }

    public final void q0(defpackage.nia r107) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.q0(nia):void");
    }

    public final void r0(fc7 fc7Var, ArrayList arrayList, vf9 vf9Var, boolean z, boolean z2, e eVar, br1 br1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (fc7Var != null && eVar != null) {
            TLMethod_messages_sendReaction tLMethod_messages_sendReaction = new TLMethod_messages_sendReaction();
            TLRPC.Message message = fc7Var.k;
            if (message.isThreadMessage && message.fwd_from != null) {
                tLMethod_messages_sendReaction.peer = getMessagesController().l1(fc7Var.d1());
                tLMethod_messages_sendReaction.msg_id = fc7Var.k.fwd_from.saved_from_msg_id;
            } else {
                tLMethod_messages_sendReaction.peer = getMessagesController().l1(fc7.E0(fc7Var.k));
                tLMethod_messages_sendReaction.msg_id = fc7Var.i1();
            }
            tLMethod_messages_sendReaction.add_to_recent = z2;
            if (z2 && vf9Var != null) {
                ArrayList arrayList2 = uz6.e0(this.currentAccount).F1;
                if (vf9Var.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji.emoticon = vf9Var.f;
                    tL_reactionCustomEmoji = tL_reactionEmoji;
                } else {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji2.document_id = vf9Var.g;
                    tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                }
                arrayList2.add(0, tL_reactionCustomEmoji);
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    vf9 vf9Var2 = (vf9) arrayList.get(i);
                    if (vf9Var2.g != 0) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji3.document_id = vf9Var2.g;
                        tLMethod_messages_sendReaction.reaction.add(tL_reactionCustomEmoji3);
                        tLMethod_messages_sendReaction.flags |= 1;
                    } else if (vf9Var2.f != null) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji2.emoticon = vf9Var2.f;
                        tLMethod_messages_sendReaction.reaction.add(tL_reactionEmoji2);
                        tLMethod_messages_sendReaction.flags |= 1;
                    }
                }
            }
            if (z) {
                tLMethod_messages_sendReaction.flags |= 2;
                tLMethod_messages_sendReaction.big = true;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_sendReaction, new ze7(this, br1Var, (byte) 23));
        }
    }

    public final void s(defpackage.fc7 r31, org.telegram.tgnet.TLRPC.TL_inputPollAnswer r32, org.telegram.tgnet.TLRPC.TL_photo r33, defpackage.fsc r34, org.telegram.tgnet.TLRPC.TL_document r35, java.lang.String r36, org.telegram.tgnet.TLRPC.PhotoSize r37, java.util.HashMap r38, boolean r39, boolean r40, java.lang.Object r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.s(fc7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, org.telegram.tgnet.TLRPC$TL_photo, fsc, org.telegram.tgnet.TLRPC$TL_document, java.lang.String, org.telegram.tgnet.TLRPC$PhotoSize, java.util.HashMap, boolean, boolean, java.lang.Object):void");
    }

    public final void s0(defpackage.bia r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.s0(bia, boolean):void");
    }

    public final void t(fc7 fc7Var, e eVar, int i, int i2) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (fc7.m3(fc7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
            tL_editMessage2.id = fc7.T(fc7Var.i1());
            tL_editMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
            tL_editMessage2.welcome = true;
            tL_editMessage = tL_editMessage2;
        } else {
            TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
            tLMethod_messages_editMessage.id = fc7Var.i1();
            tL_editMessage = tLMethod_messages_editMessage;
        }
        tL_editMessage.peer = getMessagesController().l1(fc7.E0(fc7Var.k));
        TLRPC.Message message = fc7Var.k;
        if (message != null && (message.flags & 1073741824) != 0) {
            tL_editMessage.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
            tL_editMessage.flags |= 131072;
        }
        if (i != 0) {
            tL_editMessage.schedule_date = i;
            int i3 = tL_editMessage.flags;
            tL_editMessage.flags = 32768 | i3;
            if (i2 != 0) {
                tL_editMessage.schedule_repeat_period = i2;
                tL_editMessage.flags = i3 | 294912;
            }
        }
        getConnectionsManager().sendRequest(tL_editMessage, new lc8(this, eVar, tL_editMessage, (byte) 14));
    }

    public final void t0(TLRPC.Document document, String str, long j, fc7 fc7Var, fc7 fc7Var2, TL_stories.StoryItem storyItem, ov1 ov1Var, bc7 bc7Var, boolean z, int i, int i2, boolean z2, Object obj, zfa zfaVar, long j2, long j3, te7 te7Var) {
        u0(document, str, j, null, null, fc7Var, fc7Var2, storyItem, ov1Var, bc7Var, z, i, i2, z2, obj, zfaVar, j2, j3, te7Var, false);
    }

    public final void u(fc7 fc7Var, TL_iv.RichMessage richMessage, ArrayList arrayList, e eVar, boolean z) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (fc7Var != null && richMessage != null && fc7Var.k != null) {
            if (fc7Var.i3() && fc7Var.k.reqId != 0) {
                getConnectionsManager().cancelRequest(fc7Var.k.reqId, true);
                fc7Var.k.reqId = 0;
            }
            if (fc7.m3(fc7Var.k)) {
                TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
                tL_editMessage2.id = fc7.T(fc7Var.i1());
                tL_editMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
                tL_editMessage2.welcome = true;
                tL_editMessage = tL_editMessage2;
            } else {
                TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                tLMethod_messages_editMessage.id = fc7Var.i1();
                tL_editMessage = tLMethod_messages_editMessage;
            }
            TLMethod_messages_editMessage tLMethod_messages_editMessage2 = tL_editMessage;
            tLMethod_messages_editMessage2.peer = getMessagesController().l1(fc7.E0(fc7Var.k));
            tLMethod_messages_editMessage2.rich_message = l0(arrayList, richMessage);
            int i = tLMethod_messages_editMessage2.flags;
            int i2 = 8388608 | i;
            tLMethod_messages_editMessage2.flags = i2;
            if (fc7Var.r1) {
                tLMethod_messages_editMessage2.schedule_date = fc7Var.k.date;
                i2 = 8421376 | i;
                tLMethod_messages_editMessage2.flags = i2;
            }
            TLRPC.Message message = fc7Var.k;
            if ((message.flags & 1073741824) != 0) {
                tLMethod_messages_editMessage2.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
                tLMethod_messages_editMessage2.flags = i2 | 131072;
            }
            message.rich_message = richMessage;
            message.send_state = 3;
            int sendRequest = getConnectionsManager().sendRequest(tLMethod_messages_editMessage2, new qi2(this, z, fc7Var, tLMethod_messages_editMessage2, eVar, (byte) 4));
            TLRPC.Message message2 = fc7Var.k;
            if (message2 != null) {
                message2.reqId = sendRequest;
            }
            getNotificationCenter().k(xw7.o0, Long.valueOf(fc7.E0(fc7Var.k)), ho4.t(fc7Var));
        }
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final fsc fscVar, final fc7 fc7Var, final fc7 fc7Var2, final TL_stories.StoryItem storyItem, final ov1 ov1Var, final bc7 bc7Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final zfa zfaVar, final long j2, final long j3, final te7 te7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (qi3.B(j)) {
                if (getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L))) == null) {
                    return;
                }
                document2 = new TLRPC.TL_document_layer82();
                document2.id = document.id;
                document2.access_hash = document.access_hash;
                document2.date = document.date;
                document2.mime_type = document.mime_type;
                byte[] bArr2 = document.file_reference;
                document2.file_reference = bArr2;
                if (bArr2 == null) {
                    document2.file_reference = new byte[0];
                }
                document2.size = document.size;
                document2.dc_id = document.dc_id;
                document2.attributes = new ArrayList<>();
                for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                        tL_documentAttributeVideo_layer159.flags = documentAttribute.flags;
                        tL_documentAttributeVideo_layer159.round_message = documentAttribute.round_message;
                        tL_documentAttributeVideo_layer159.supports_streaming = documentAttribute.supports_streaming;
                        tL_documentAttributeVideo_layer159.duration = documentAttribute.duration;
                        tL_documentAttributeVideo_layer159.w = documentAttribute.w;
                        tL_documentAttributeVideo_layer159.h = documentAttribute.h;
                        document2.attributes.add(tL_documentAttributeVideo_layer159);
                    } else {
                        document2.attributes.add(documentAttribute);
                    }
                }
                if (document2.mime_type == null) {
                    document2.mime_type = "";
                }
                TLRPC.PhotoSize y = uf4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    uf4.I(this.currentAccount);
                    File M = uf4.M(y, null, true, true);
                    if ((y instanceof TLRPC.TL_photoStrippedSize) || M.exists()) {
                        try {
                            if (y instanceof TLRPC.TL_photoStrippedSize) {
                                photoSize = new TLRPC.TL_photoStrippedSize();
                                bArr = y.bytes;
                            } else {
                                TLRPC.TL_photoCachedSize tL_photoCachedSize = new TLRPC.TL_photoCachedSize();
                                M.length();
                                byte[] bArr3 = new byte[(int) M.length()];
                                new RandomAccessFile(M, "r").readFully(bArr3);
                                photoSize = tL_photoCachedSize;
                                bArr = bArr3;
                            }
                            TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                            TLRPC.FileLocation fileLocation = y.location;
                            tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                            tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                            tL_fileLocation_layer82.local_id = fileLocation.local_id;
                            tL_fileLocation_layer82.secret = fileLocation.secret;
                            photoSize.location = tL_fileLocation_layer82;
                            photoSize.size = y.size;
                            photoSize.w = y.w;
                            photoSize.h = y.h;
                            photoSize.type = y.type;
                            photoSize.bytes = bArr;
                            document2.thumbs.add(photoSize);
                            document2.flags |= 1;
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                }
                if (document2.thumbs.isEmpty()) {
                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                    tL_photoSizeEmpty.type = "s";
                    document2.thumbs.add(tL_photoSizeEmpty);
                }
            } else {
                document2 = document;
            }
            if (fc7.C3(document2, false)) {
                J.b(new Runnable() {
                    @Override
                    public final void run() {
                        String str2;
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = gu5.b(document3).q(null, null, false);
                        if ("video/mp4".equals(document3.mime_type)) {
                            str2 = ".mp4";
                        } else if ("video/x-matroska".equals(document3.mime_type)) {
                            str2 = ".mkv";
                        } else {
                            str2 = "";
                        }
                        File file = new File(uf4.B(3), ho4.o(q, str2));
                        if (!file.exists()) {
                            file = new File(uf4.B(2), ho4.o(q, str2));
                        }
                        final pia piaVar = pia.this;
                        pia.v(piaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {pia.C(piaVar.getAccountInstance(), uf4.y(document3.thumbs, 320, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final fsc fscVar2 = fscVar;
                        final fc7 fc7Var3 = fc7Var;
                        final fc7 fc7Var4 = fc7Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final bc7 bc7Var2 = bc7Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final ov1 ov1Var2 = ov1Var;
                        final zfa zfaVar2 = zfaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final te7 te7Var2 = te7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                fsc fscVar3;
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        fu5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                String str3 = null;
                                if (qi3.B(j7)) {
                                    fscVar3 = null;
                                } else {
                                    fscVar3 = fscVar2;
                                }
                                nia f = nia.f(tL_document, fscVar3, null, j7, fc7Var3, fc7Var4, null, null, null, null, z4, i4, i5, 0, obj2, bc7Var2, false);
                                f.H = storyItem2;
                                f.J = ov1Var2;
                                f.K = zfaVar2;
                                f.S = j5;
                                f.T = j6;
                                f.V = te7Var2;
                                CharSequence charSequence3 = charSequence2;
                                if (charSequence3 != null) {
                                    str3 = charSequence3.toString();
                                }
                                f.b = str3;
                                f.L = z5;
                                pia.this.q0(f);
                            }
                        });
                    }
                });
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap = new HashMap();
                hashMap.put("query", str);
            }
            nia f = nia.f((TLRPC.TL_document) document2, null, null, j, fc7Var, fc7Var2, null, null, null, hashMap, z, i, i2, 0, obj, bc7Var, z2);
            f.H = storyItem;
            f.J = ov1Var;
            f.K = zfaVar;
            f.S = j2;
            f.T = j3;
            f.V = te7Var;
            f.L = z3;
            q0(f);
        }
    }

    public final int v0(fc7 fc7Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (fc7Var != null) {
            String str = "poll_" + fc7Var.H1();
            if (!this.r.containsKey(str)) {
                TLMethod_messages_sendVote tLMethod_messages_sendVote = new TLMethod_messages_sendVote();
                tLMethod_messages_sendVote.msg_id = fc7Var.i1();
                tLMethod_messages_sendVote.peer = getMessagesController().l1(fc7.E0(fc7Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) arrayList.get(i);
                        if (pollAnswer != null) {
                            tLMethod_messages_sendVote.options.add(pollAnswer.option);
                            bArr[i] = pollAnswer.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(tLMethod_messages_sendVote, new fv0(this, fc7Var, str, runnable, (byte) 20));
            }
        }
        return 0;
    }

    public final bia x(int i, long j) {
        int i2;
        bia biaVar = null;
        int i3 = Integer.MIN_VALUE;
        for (Map.Entry entry : this.a.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                bia biaVar2 = (bia) arrayList.get(i4);
                byte b = biaVar2.e;
                if ((b == 4 || b == 0) && biaVar2.a == j) {
                    fc7 fc7Var = biaVar2.m;
                    if (fc7Var != null) {
                        i2 = fc7Var.i1();
                    } else {
                        ArrayList arrayList2 = biaVar2.x;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            i2 = ((fc7) o40.h(1, biaVar2.x)).i1();
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 != 0 && i2 > i && biaVar == null && i3 < i2) {
                        biaVar = biaVar2;
                        i3 = i2;
                    }
                }
            }
        }
        return biaVar;
    }

    public final void y0(defpackage.fc7 r28, org.telegram.tgnet.TLRPC.Message r29, int r30, java.util.List r31, boolean r32, int r33, java.util.HashMap r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pia.y0(fc7, org.telegram.tgnet.TLRPC$Message, int, java.util.List, boolean, int, java.util.HashMap):void");
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = fu5.H(str, uri, bm.b1(z), bm.b1(z), true);
        if (H == null) {
            H = fu5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = fu5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = fu5.X(null, bitmap, Bitmap.CompressFormat.JPEG, bm.b1(z), bm.b1(z), 99, false, 101, 101, false);
        } else {
            X = fu5.X(null, bitmap, Bitmap.CompressFormat.JPEG, bm.b1(z), bm.b1(z), 80, false, 101, 101, false);
        }
        if (X != null) {
            arrayList.add(X);
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        getUserConfig().u(false);
        TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
        tL_photo.date = getConnectionsManager().getCurrentTime();
        tL_photo.sizes = arrayList;
        tL_photo.file_reference = new byte[0];
        return tL_photo;
    }

    public final void z0(bia biaVar, TLRPC.InputMedia inputMedia, TLRPC.InputEncryptedFile inputEncryptedFile, String str) {
        int i = xw7.Y1;
        if (inputMedia != null) {
            TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
            tLMethod_messages_uploadMedia.media = inputMedia;
            TLMethod tLMethod = biaVar.c;
            if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) tLMethod;
                tLMethod_messages_uploadMedia.peer = tLMethod_messages_sendMultiMedia.peer;
                int i2 = 0;
                while (true) {
                    if (i2 >= tLMethod_messages_sendMultiMedia.multi_media.size()) {
                        break;
                    } else if (tLMethod_messages_sendMultiMedia.multi_media.get(i2).media == inputMedia) {
                        e0((TLRPC.Message) biaVar.z.get(i2), biaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    } else {
                        i2++;
                    }
                }
            } else {
                if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                    TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
                    if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tLMethod_messages_uploadMedia.peer = tL_messages_sendMedia.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= tL_inputMediaPaidMedia.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia.extended_media.get(i3) == inputMedia) {
                                e0((TLRPC.Message) biaVar.z.get(i3), biaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                        TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPoll) {
                            tLMethod_messages_uploadMedia.peer = tL_messages_sendMedia2.peer;
                            int a = vr8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= biaVar.C.size()) {
                                    break;
                                } else if (((Integer) biaVar.C.get(i4)).intValue() == a) {
                                    e0((TLRPC.Message) biaVar.z.get(i4), biaVar.H);
                                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                    TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = (TLMethod_ephemeral_sendMessage) tLMethod;
                    TLRPC.InputMedia inputMedia4 = tLMethod_ephemeral_sendMessage.media;
                    if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tLMethod_messages_uploadMedia.peer = tLMethod_ephemeral_sendMessage.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= tL_inputMediaPaidMedia2.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia2.extended_media.get(i5) == inputMedia) {
                                e0((TLRPC.Message) biaVar.z.get(i5), biaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage2 = (TLMethod_ephemeral_sendMessage) tLMethod;
                        TLRPC.InputMedia inputMedia5 = tLMethod_ephemeral_sendMessage2.media;
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                            tLMethod_messages_uploadMedia.peer = tLMethod_ephemeral_sendMessage2.peer;
                            int a2 = vr8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= biaVar.C.size()) {
                                    break;
                                } else if (((Integer) biaVar.C.get(i6)).intValue() == a2) {
                                    e0((TLRPC.Message) biaVar.z.get(i6), biaVar.H);
                                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                    break;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                }
            }
            getConnectionsManager().sendRequest(tLMethod_messages_uploadMedia, new cha(this, inputMedia, biaVar, (byte) 0));
        } else if (inputEncryptedFile != null) {
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) biaVar.d;
            int i7 = 0;
            while (true) {
                if (i7 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                    break;
                } else if (tL_messages_sendEncryptedMultiMedia.files.get(i7) == inputEncryptedFile) {
                    e0((TLRPC.Message) biaVar.z.get(i7), biaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                } else {
                    i7++;
                }
            }
            s0(biaVar, false);
        }
    }
}
