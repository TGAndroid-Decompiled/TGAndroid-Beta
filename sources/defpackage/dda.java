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
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dda extends og0 implements as7 {
    public static final uq3 J = new uq3("mediaSendQueue");
    public static final ThreadPoolExecutor K;
    public static volatile dda[] L;
    public final am6 E;
    public final HashMap F;
    public final HashMap G;
    public final qp H;
    public final HashMap I;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final am6 f;
    public final am6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final am6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        K = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        L = new dda[4];
    }

    public dda(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new am6();
        this.h = new am6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new am6();
        this.y = new HashMap();
        this.E = new am6();
        this.F = new HashMap();
        this.G = new HashMap();
        this.H = new qp(new yt8(this, (byte) 14));
        this.I = new HashMap();
        ol.d3(new f1a(this, (byte) 19));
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

    public static dda B(int i) {
        dda ddaVar;
        dda ddaVar2 = L[i];
        if (ddaVar2 == null) {
            synchronized (dda.class) {
                ddaVar = L[i];
                if (ddaVar == null) {
                    dda[] ddaVarArr = L;
                    dda ddaVar3 = new dda(i);
                    ddaVarArr[i] = ddaVar3;
                    ddaVar = ddaVar3;
                }
            }
            return ddaVar;
        }
        return ddaVar2;
    }

    public static String C(k5 k5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        String str;
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF S1 = ld2.S1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                qe4.H(k5Var.a);
                File L2 = qe4.L(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(L2);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / S1.x, options.outHeight / S1.y);
                if (max < 1.0f) {
                    max = 1.0f;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = (int) max;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                FileInputStream fileInputStream2 = new FileInputStream(L2);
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
        return String.format(locale, str, Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (S1.x / ol.p)), Integer.valueOf((int) (S1.y / ol.p)));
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
        CharSequence n1 = ol.n1(charSequence);
        if (n1.length() == 0) {
            return n1;
        }
        while (charSequence.length() > 0 && charSequence.charAt(0) == '\n') {
            charSequence = charSequence.subSequence(1, charSequence.length());
        }
        while (charSequence.length() > 0 && charSequence.charAt(charSequence.length() - 1) == '\n') {
            charSequence = charSequence.subSequence(0, charSequence.length() - 1);
        }
        return charSequence;
    }

    public static void J(java.util.ArrayList r85, final long r86, boolean r88, boolean r89, boolean r90, final defpackage.k5 r91, long r92, final defpackage.t87 r94, final org.telegram.tgnet.TLRPC.TL_inputPollAnswer r95, final defpackage.t87 r96, final defpackage.t87 r97, final boolean r98, final int r99, final int r100, final org.telegram.tgnet.tl.TL_stories.StoryItem r101, final defpackage.qv1 r102, final defpackage.naa r103, final long r104, final boolean r106, final long r107, final long r109, final defpackage.eb7 r111, final defpackage.qn8 r112, boolean r113, defpackage.co4 r114, final boolean r115) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.J(java.util.ArrayList, long, boolean, boolean, boolean, k5, long, t87, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, t87, t87, boolean, int, int, org.telegram.tgnet.tl.TL_stories$StoryItem, qv1, naa, long, boolean, long, long, eb7, qn8, boolean, co4, boolean):void");
    }

    public static void Q(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, t87 t87Var, t87 t87Var2, qv1 qv1Var, boolean z, int i, int i2, naa naaVar, long j2, long j3, long j4) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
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
        if (richMessage.blocks.isEmpty()) {
            return;
        }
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
        bda c = bda.c(null, null, null, null, null, null, null, null, null, null, j, null, t87Var, t87Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
        c.Y = richMessage;
        c.Z = arrayList4;
        c.J = qv1Var;
        c.K = naaVar;
        c.O = j2;
        c.R = j3;
        c.Q = j4;
        B(k5Var.a).q0(c);
    }

    public static void R(final int i, final long j, final long j2, final long j3, final k5 k5Var, final qv1 qv1Var, final t87 t87Var, final t87 t87Var2, final naa naaVar, final HashMap hashMap, final TLRPC.BotInlineResult botInlineResult, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        bda d;
        TLRPC.TL_webPagePending tL_webPagePending;
        if (botInlineResult != null) {
            TLRPC.BotInlineMessage botInlineMessage = botInlineResult.send_message;
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaAuto) {
                new Thread(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.cca.run():void");
                    }
                }).run();
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageText) {
                if (uh3.B(j)) {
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
                bda b = bda.b(botInlineMessage2.message, j, t87Var, t87Var2, tL_webPagePending2, !botInlineMessage2.no_webpage, botInlineMessage2.entities, botInlineMessage2.reply_markup, hashMap, z, i, 0, null, false);
                b.K = naaVar;
                b.J = qv1Var;
                b.Q = j2;
                b.R = j3;
                B(k5Var.a).q0(b);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageRichMessage) {
                TL_iv.RichMessage richMessage = botInlineMessage.rich_message;
                bda c = bda.c(null, null, null, null, null, null, null, null, null, null, j, null, t87Var, t87Var2, null, true, null, null, botInlineMessage.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                c.Y = richMessage;
                c.K = naaVar;
                c.J = qv1Var;
                c.Q = j2;
                c.R = j3;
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
                bda d2 = bda.d(tL_messageMediaWidget, j, t87Var, t87Var2, botInlineResult.send_message.reply_markup, hashMap, z, i);
                d2.b = tL_botInlineMessageWidget.message;
                d2.w = tL_botInlineMessageWidget.entities;
                d2.L = tL_botInlineMessageWidget.invert_media;
                d2.K = naaVar;
                d2.J = qv1Var;
                d2.Q = j2;
                d2.R = j3;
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
                bda d3 = bda.d(tL_messageMediaVenue, j, t87Var, t87Var2, botInlineMessage3.reply_markup, hashMap, z, i);
                d3.K = naaVar;
                d3.J = qv1Var;
                d3.Q = j2;
                d3.R = j3;
                B(k5Var.a).q0(d3);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo) {
                if (botInlineMessage.period == 0 && botInlineMessage.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.BotInlineMessage botInlineMessage4 = botInlineResult.send_message;
                    tL_messageMediaGeo.geo = botInlineMessage4.geo;
                    tL_messageMediaGeo.heading = botInlineMessage4.heading;
                    d = bda.d(tL_messageMediaGeo, j, t87Var, t87Var2, botInlineMessage4.reply_markup, hashMap, z, i);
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
                    d = bda.d(tL_messageMediaGeoLive, j, t87Var, t87Var2, botInlineMessage5.reply_markup, hashMap, z, i);
                }
                d.K = naaVar;
                d.J = qv1Var;
                d.Q = j2;
                d.R = j3;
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
                bda g = bda.g(tL_user, j, t87Var, t87Var2, botInlineResult.send_message.reply_markup, hashMap, z, i, 0);
                g.K = naaVar;
                g.J = qv1Var;
                g.Q = j2;
                g.R = j3;
                B(k5Var.a).q0(g);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaInvoice) {
                if (uh3.B(j)) {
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
                bda c2 = bda.c(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, t87Var, t87Var2, null, true, null, null, botInlineResult.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                c2.K = naaVar;
                c2.J = qv1Var;
                c2.Q = j2;
                c2.R = j3;
                B(k5Var.a).q0(c2);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaWebPage) {
                TLRPC.TL_webPagePending tL_webPagePending3 = new TLRPC.TL_webPagePending();
                tL_webPagePending3.url = ((TLRPC.TL_botInlineMessageMediaWebPage) botInlineMessage).url;
                TLRPC.BotInlineMessage botInlineMessage7 = botInlineResult.send_message;
                bda b2 = bda.b(botInlineMessage7.message, j, t87Var, t87Var2, tL_webPagePending3, !botInlineMessage7.no_webpage, botInlineMessage7.entities, botInlineMessage7.reply_markup, hashMap, z, i, 0, null, false);
                b2.K = naaVar;
                b2.J = qv1Var;
                b2.Q = j2;
                b2.R = j3;
                b2.L = botInlineResult.send_message.invert_media;
                B(k5Var.a).q0(b2);
            }
        }
    }

    public static void S(k5 k5Var, String str, String str2, Uri uri, String str3, String str4, long j, t87 t87Var, t87 t87Var2, TL_stories.StoryItem storyItem, qv1 qv1Var, boolean z, co4 co4Var, naa naaVar) {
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
        U(0, j, 0L, 0L, 0L, k5Var, qv1Var, co4Var, t87Var, t87Var2, null, null, null, naaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    public static int T(defpackage.k5 r40, java.lang.String r41, java.lang.String r42, android.net.Uri r43, java.lang.String r44, final long r45, final defpackage.t87 r47, final defpackage.t87 r48, final org.telegram.tgnet.tl.TL_stories.StoryItem r49, final defpackage.qv1 r50, final java.util.ArrayList r51, final defpackage.t87 r52, long[] r53, boolean r54, java.lang.CharSequence r55, final boolean r56, int r57, java.lang.Integer[] r58, boolean r59, final defpackage.naa r60, final long r61, final boolean r63, final long r64, final long r66, final defpackage.eb7 r68, final defpackage.qn8 r69, final int r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.T(k5, java.lang.String, java.lang.String, android.net.Uri, java.lang.String, long, t87, t87, org.telegram.tgnet.tl.TL_stories$StoryItem, qv1, java.util.ArrayList, t87, long[], boolean, java.lang.CharSequence, boolean, int, java.lang.Integer[], boolean, naa, long, boolean, long, long, eb7, qn8, int):int");
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final k5 k5Var, final qv1 qv1Var, final co4 co4Var, final t87 t87Var, final t87 t87Var2, final t87 t87Var3, final eb7 eb7Var, final qn8 qn8Var, final naa naaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
        if (arrayList != null || arrayList2 != null || arrayList3 != null) {
            if (arrayList != null && arrayList2 != null && arrayList.size() != arrayList2.size()) {
                return;
            }
            Utilities.e.c(new Runnable() {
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
                    eb7 eb7Var2;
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
                    boolean B = uh3.B(j8);
                    ArrayList arrayList10 = arrayList;
                    String str6 = str;
                    qn8 qn8Var2 = qn8Var;
                    k5 k5Var3 = k5Var;
                    int i7 = i;
                    String str7 = str2;
                    t87 t87Var4 = t87Var;
                    t87 t87Var5 = t87Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str8 = str7;
                    qv1 qv1Var2 = qv1Var;
                    ArrayList arrayList11 = arrayList4;
                    t87 t87Var6 = t87Var3;
                    boolean z8 = z;
                    co4 co4Var2 = co4Var;
                    naa naaVar2 = naaVar;
                    co4 co4Var3 = co4Var2;
                    int i8 = i7;
                    long j9 = j2;
                    boolean z9 = z2;
                    String str9 = str6;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    eb7 eb7Var3 = eb7Var;
                    if (arrayList10 != null) {
                        int size = arrayList10.size();
                        int i9 = 0;
                        i2 = 0;
                        int i10 = 0;
                        z3 = true;
                        while (i9 < size) {
                            co4 co4Var4 = co4Var3;
                            if (i9 == 0) {
                                str5 = str9;
                            } else {
                                str5 = null;
                            }
                            boolean z10 = z9;
                            if (!B && size > 1 && i10 % 10 == 0 && qn8Var2 == null) {
                                eb7Var2 = eb7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i5 = i8;
                                    dda.y(k5Var3, j13, i5);
                                } else {
                                    i5 = i8;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i10 = 0;
                            } else {
                                eb7Var2 = eb7Var3;
                                j7 = j8;
                                i5 = i8;
                            }
                            int i11 = i10 + 1;
                            long j14 = jArr[0];
                            if ((qn8Var2 == null && i11 == 10) || i9 == size - 1) {
                                arrayList8 = arrayList11;
                                z6 = true;
                            } else {
                                arrayList8 = arrayList11;
                                z6 = false;
                            }
                            String str10 = (String) arrayList10.get(i9);
                            eb7 eb7Var4 = eb7Var2;
                            String str11 = (String) arrayList2.get(i9);
                            int i12 = i11;
                            String str12 = str8;
                            if (i9 == 0) {
                                arrayList9 = arrayList8;
                            } else {
                                arrayList9 = null;
                            }
                            String str13 = str9;
                            if (co4Var4 == null) {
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
                            i2 = dda.T(k5Var3, str10, str11, null, str12, j8, t87Var4, t87Var5, storyItem2, qv1Var2, arrayList9, t87Var6, jArr, z6, str5, z8, i15, numArr, z7, naaVar2, j10, z10, j11, j12, eb7Var4, qn8Var2, i6);
                            k5 k5Var4 = k5Var3;
                            long j17 = jArr[0];
                            i12 = (j14 != j17 || j17 == -1) ? 1 : 1;
                            if (i2 != 0 && z6 && qn8Var2 == null && j17 != 0) {
                                dda.y(k5Var4, j17, i15);
                                jArr[0] = 0;
                                i12 = 0;
                            }
                            int i16 = i13 + 1;
                            i8 = i15;
                            k5Var3 = k5Var4;
                            str8 = str12;
                            eb7Var3 = eb7Var4;
                            z3 = false;
                            arrayList10 = arrayList13;
                            arrayList11 = arrayList14;
                            str9 = str13;
                            j10 = j15;
                            co4Var3 = co4Var4;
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
                    eb7 eb7Var5 = eb7Var3;
                    String str14 = str8;
                    ArrayList arrayList16 = arrayList11;
                    co4 co4Var5 = co4Var3;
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
                            if (!B && size2 > 1 && i19 % 10 == 0 && qn8Var2 == null) {
                                str4 = str14;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    dda.y(k5Var5, j19, i17);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i19 = 0;
                            } else {
                                str4 = str14;
                                j5 = j8;
                            }
                            int i20 = i19 + 1;
                            long j20 = jArr[0];
                            if ((qn8Var2 == null && i20 == 10) || i18 == size2 - 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            Uri uri2 = (Uri) arrayList17.get(i18);
                            if (co4Var5 == null) {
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
                            i2 = dda.T(k5Var2, null, null, uri, str14, j8, t87Var4, t87Var5, storyItem2, qv1Var2, arrayList18, t87Var6, jArr, z4, str3, z8, i22, numArr, z5, naaVar2, j6, z13, j11, j12, eb7Var5, qn8Var2, i4);
                            i17 = i22;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i23 = 1;
                            }
                            if (i2 != 0 && z4 && qn8Var2 == null && j21 != 0) {
                                dda.y(k5Var2, j21, i17);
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
                    if (co4Var5 != null) {
                        ((cu5) co4Var5.b).n();
                    }
                    if (i25 != 0) {
                        ol.d3(new ni7(i25, k5Var6, (byte) 17));
                    }
                }
            });
        }
    }

    public static void V(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, t87 t87Var, t87 t87Var2, boolean z, int i) {
        k5 k5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        String str2 = null;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            k5Var2 = k5Var;
            ArrayList Y = hw6.d0(k5Var2.a).Y(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Y;
        } else {
            k5Var2 = k5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        if (charSequence2 != null) {
            str2 = charSequence2.toString();
        }
        U(i, j, 0L, 0L, 0L, k5Var2, null, null, t87Var, t87Var2, null, null, null, null, str2, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final k5 k5Var, final ArrayList arrayList, final long j, final t87 t87Var, final t87 t87Var2, final TL_stories.StoryItem storyItem, final qv1 qv1Var, final boolean z, boolean z2, final t87 t87Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final co4 co4Var, final naa naaVar, final long j2, final boolean z5, final long j3, final long j4, final eb7 eb7Var, final qn8 qn8Var, final boolean z6) {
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
            } else if (((cda) arrayList.get(i3)).h > 0) {
                z7 = false;
                break;
            } else {
                i3++;
            }
        }
        final long j5 = qn8Var != null ? qn8Var.c : 0L;
        final boolean z8 = j5 != 0;
        J.c(new Runnable() {
            @Override
            public final void run() {
                dda.J(arrayList, j, z, z7, z8, k5Var, j5, t87Var3, tL_inputPollAnswer, t87Var, t87Var2, z3, i, i2, storyItem, qv1Var, naaVar, j2, z5, j3, j4, eb7Var, qn8Var, z6, co4Var, z4);
            }
        });
    }

    public static void X(k5 k5Var, Uri uri, long j, t87 t87Var, t87 t87Var2, co4 co4Var, t87 t87Var3, boolean z, int i, naa naaVar) {
        Y(k5Var, null, null, uri, j, t87Var, t87Var2, null, null, null, co4Var, 0, t87Var3, null, z, i, false, null, naaVar, 0L, 0L, 0L, null);
    }

    public static void Y(k5 k5Var, String str, String str2, Uri uri, long j, t87 t87Var, t87 t87Var2, qv1 qv1Var, ArrayList arrayList, ArrayList arrayList2, co4 co4Var, int i, t87 t87Var3, pkc pkcVar, boolean z, int i2, boolean z2, CharSequence charSequence, naa naaVar, long j2, long j3, long j4, eb7 eb7Var) {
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
        obj.k = pkcVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(obj);
        W(k5Var, arrayList3, j, t87Var, t87Var2, null, qv1Var, z2, false, t87Var3, null, z, i2, 0, false, co4Var, naaVar, j2, false, j3, j4, eb7Var, null, false);
    }

    public static void Z(k5 k5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        pj7.a0(k5Var.a).a.c(new xaa(charSequence, k5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, qv1 qv1Var, t87 t87Var, t87 t87Var2, t87 t87Var3, eb7 eb7Var, naa naaVar, pkc pkcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str != null && str.length() != 0) {
            new Thread(new rba(i, i2, j, j2, j3, j4, k5Var, qv1Var, t87Var3, t87Var, t87Var2, eb7Var, naaVar, pkcVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
        }
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (om omVar : (om[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), om.class)) {
                if (omVar.fromEmojiKeyboard) {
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

    public static pkc n(long j, String str) {
        int i;
        int i2;
        long d;
        float f;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (d21.a) {
                ve4.b("video hasn't avc1 atom");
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
        pkc pkcVar = new pkc();
        pkcVar.a = -1L;
        pkcVar.b = -1L;
        pkcVar.m = B;
        pkcVar.o = str;
        pkcVar.p = j;
        pkcVar.n = i3;
        pkcVar.r = (long) Math.ceil(f2);
        boolean z = true;
        int i4 = iArr[1];
        pkcVar.h = i4;
        pkcVar.k = i4;
        int i5 = iArr[2];
        pkcVar.i = i5;
        pkcVar.l = i5;
        pkcVar.g = iArr[8];
        pkcVar.v = f2 * 1000.0f;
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
        ms3 q = ms3.q(ygc.t0);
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
            if (round == i && Math.max(pkcVar.h, pkcVar.i) <= 1280) {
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
                int i6 = pkcVar.h;
                int i7 = pkcVar.i;
                if (i6 > i7) {
                    f = i6;
                } else {
                    f = i7;
                }
                float f4 = f3 / f;
                pkcVar.k = Math.round((i6 * f4) / 2.0f) << 1;
                pkcVar.l = Math.round((pkcVar.i * f4) / 2.0f) << 1;
            }
            B = MediaController.S(pkcVar.i, pkcVar.h, B, pkcVar.l, pkcVar.k);
        } else {
            z = false;
        }
        if (!z) {
            pkcVar.k = pkcVar.h;
            pkcVar.l = pkcVar.i;
            pkcVar.m = B;
            pkcVar.q = length;
            d = length;
        } else {
            pkcVar.m = B;
            d = ny6.d(f2 / 1000.0f, MediaController.r(pkcVar.k, pkcVar.l, B, false), 8.0f, (float) j2);
            pkcVar.q = d;
        }
        if (d == 0) {
            pkcVar.q = 1L;
        }
        return pkcVar;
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
            sm smVar = new sm(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = smVar.q(j, z);
            if (iArr != null) {
                iArr[0] = smVar.d[2];
            }
            smVar.u();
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
            TLRPC.PhotoSize x = qe4.x(tL_photo.sizes, 90, false, null, false);
            if (!(x instanceof TLRPC.TL_photoStrippedSize) && !(x instanceof TLRPC.TL_photoPathSize)) {
                qe4.H(k5Var.a);
                z3 = qe4.L(x, null, true, true).exists();
            } else {
                z3 = true;
            }
            TLRPC.PhotoSize x2 = qe4.x(tL_photo.sizes, ol.Z0(z2), false, null, false);
            qe4.H(k5Var.a);
            boolean exists = qe4.L(x2, null, false, true).exists();
            if (!z3 || !exists) {
                Bitmap H = cr5.H(str, uri, ol.Z0(false), ol.Z0(false), true);
                if (H == null) {
                    H = cr5.H(str, uri, 800.0f, 800.0f, true);
                }
                Bitmap bitmap = H;
                if (!exists && (X2 = cr5.X(x2, bitmap, Bitmap.CompressFormat.JPEG, ol.Z0(false), ol.Z0(false), 80, false, 101, 101, false)) != x2) {
                    tL_photo.sizes.add(0, X2);
                }
                if (!z3 && (X = cr5.X(x, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != x) {
                    tL_photo.sizes.add(0, X);
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        } else if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((t87.J4(tL_document) || t87.M3(tL_document)) && t87.W2(tL_document)) {
                int i2 = 320;
                TLRPC.PhotoSize x3 = qe4.x(tL_document.thumbs, 320, false, null, false);
                if (!(x3 instanceof TLRPC.TL_photoStrippedSize) && !(x3 instanceof TLRPC.TL_photoPathSize)) {
                    qe4.H(k5Var.a);
                    if (!qe4.L(x3, null, true, true).exists()) {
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
                        ThreadLocal threadLocal = cr5.I;
                        arrayList.set(0, cr5.X(x3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i3, false, 0, 0, true));
                    }
                }
            }
        }
    }

    public static void w(String str, TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo, pkc pkcVar) {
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
                if (pkcVar == null && (intValue == 90 || intValue == 270)) {
                    int i = tL_documentAttributeVideo.w;
                    tL_documentAttributeVideo.w = tL_documentAttributeVideo.h;
                    tL_documentAttributeVideo.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            ve4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    ve4.g(e4, true);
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
                ve4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    ve4.g(e6, true);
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
                ve4.g(e, true);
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
        ol.d3(new yc2(k5Var, j, i, (byte) 4));
    }

    public final uca A(long j) {
        return (uca) this.E.f(j);
    }

    public final Boolean E(t87 t87Var, TLRPC.TodoItem todoItem) {
        return (Boolean) this.I.get(Integer.valueOf(Objects.hash(Long.valueOf(t87.B0(t87Var.k)), Integer.valueOf(t87Var.e1()), Integer.valueOf(todoItem.id))));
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

    public final void K(pca pcaVar) {
        L(pcaVar, -1);
    }

    public final void L(pca pcaVar, int i) {
        boolean z;
        int i2;
        TLObject tLObject;
        boolean z2;
        TLRPC.InputFile inputFile;
        String str;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputPeer inputPeer;
        TLRPC.InputMedia inputMedia2;
        t87 t87Var;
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
        pkc pkcVar;
        TLRPC.InputMedia d;
        TLRPC.InputMedia inputMedia5;
        String str3;
        TLRPC.PhotoSize photoSize3;
        dda ddaVar = this;
        pca pcaVar2 = pcaVar;
        byte b = pcaVar2.e;
        boolean z3 = false;
        boolean z4 = true;
        if (b == 0) {
            String str4 = pcaVar2.l;
            if (str4 != null) {
                ddaVar.d0(str4, pcaVar2);
                cr5.z().I(ddaVar.currentAccount, pcaVar2.l, "file");
                return;
            }
            TLObject tLObject2 = pcaVar2.c;
            int i4 = ddaVar.currentAccount;
            if (tLObject2 != null) {
                qe4.H(i4);
                String file = qe4.J(pcaVar2.g).toString();
                ddaVar.d0(file, pcaVar2);
                ddaVar.getFileLoader().j0(false, 16777216, file, true);
                ddaVar.g0(pcaVar2.m);
                return;
            }
            qe4.H(i4);
            String file2 = qe4.J(pcaVar2.g).toString();
            if (pcaVar2.d != null && (photoSize3 = pcaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    qe4.H(ddaVar.currentAccount);
                    file2 = qe4.L(pcaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    ddaVar.d0(qe4.s(null, pcaVar2.g), pcaVar2);
                    ddaVar.getFileLoader().X(dr5.f(pcaVar2.g, pcaVar2.h), pcaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            ddaVar.d0(file2, pcaVar2);
            ddaVar.getFileLoader().j0(true, 16777216, file2, true);
            ddaVar.g0(pcaVar2.m);
        } else if (b == 1) {
            pkc pkcVar2 = pcaVar2.o;
            if (pkcVar2 != null && pkcVar2.b() && pcaVar2.p) {
                t87 t87Var2 = pcaVar2.m;
                String str5 = t87Var2.k.attachPath;
                TLRPC.Document F0 = t87Var2.F0();
                if (str5 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(qe4.A(4));
                    sb.append("/");
                    sb.append(F0.id);
                    sb.append(".");
                    if (pcaVar2.o.N) {
                        str3 = "webm";
                    } else {
                        str3 = "mp4";
                    }
                    sb.append(str3);
                    str5 = sb.toString();
                }
                ddaVar.d0(str5, pcaVar2);
                pcaVar2.o.getClass();
                MediaController.y().i0(pcaVar2.m, false, true, false);
                ddaVar.g0(pcaVar2.m);
                return;
            }
            pkc pkcVar3 = pcaVar2.o;
            if (pkcVar3 != null) {
                TLRPC.InputFile inputFile2 = pkcVar3.w;
                i3 = 4;
                if (inputFile2 != null) {
                    TLObject tLObject3 = pcaVar2.c;
                    if (tLObject3 instanceof TLRPC.TL_messages_sendMedia) {
                        inputMedia5 = ((TLRPC.TL_messages_sendMedia) tLObject3).media;
                    } else if (tLObject3 instanceof TL_ephemeral.TL_sendMessage) {
                        inputMedia5 = ((TL_ephemeral.TL_sendMessage) tLObject3).media;
                    } else if (tLObject3 instanceof TLRPC.TL_messages_addPollAnswer) {
                        inputMedia5 = ((TLRPC.TL_messages_addPollAnswer) tLObject3).answer.input_media;
                    } else {
                        inputMedia5 = ((TLRPC.TL_messages_editMessage) tLObject3).media;
                    }
                    inputMedia5.file = inputFile2;
                    pkcVar3.w = null;
                } else if (pkcVar3.x != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) pcaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = pkcVar3.q;
                    decryptedMessageMedia.key = pkcVar3.y;
                    decryptedMessageMedia.iv = pkcVar3.z;
                    h3a secretChatHelper = ddaVar.getSecretChatHelper();
                    t87 t87Var3 = pcaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, t87Var3.k, pcaVar2.n, pcaVar2.o.x, pcaVar2.f, t87Var3);
                    pcaVar2.o.x = null;
                    return;
                }
            } else {
                i3 = 4;
            }
            TLObject tLObject4 = pcaVar2.c;
            if (tLObject4 != null) {
                if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject4;
                    inputMedia4 = tL_messages_sendMedia.media;
                    inputPeer2 = tL_messages_sendMedia.peer;
                } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                    TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject4;
                    inputMedia4 = tL_sendMessage.media;
                    inputPeer2 = tL_sendMessage.peer;
                } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                    TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer = (TLRPC.TL_messages_addPollAnswer) tLObject4;
                    inputMedia4 = tL_messages_addPollAnswer.answer.input_media;
                    inputPeer2 = tL_messages_addPollAnswer.peer;
                } else {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) tLObject4;
                    inputMedia4 = tL_messages_editMessage.media;
                    inputPeer2 = tL_messages_editMessage.peer;
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    if (!tL_inputMediaPaidMedia.extended_media.isEmpty()) {
                        inputMedia4 = tL_inputMediaPaidMedia.extended_media.get(0);
                    }
                }
                if ((inputMedia4 instanceof TLRPC.TL_inputMediaPoll) && (d = om8.d((TLRPC.TL_inputMediaPoll) inputMedia4)) != null) {
                    inputMedia4 = d;
                }
                TLRPC.InputFile inputFile3 = inputMedia4.file;
                if (inputFile3 == null && !(inputMedia4 instanceof TLRPC.TL_inputMediaDocument) && pcaVar2.p) {
                    t87 t87Var4 = pcaVar2.m;
                    String str6 = t87Var4.k.attachPath;
                    TLRPC.Document F02 = t87Var4.F0();
                    TLRPC.TL_document tL_document = pcaVar2.m.E1;
                    if (tL_document != null) {
                        F02 = tL_document;
                    }
                    if (str6 == null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(qe4.A(i3));
                        sb2.append("/");
                        str6 = ny6.p(sb2, F02.id, ".mp4");
                    }
                    String str7 = str6;
                    ddaVar.d0(str7, pcaVar2);
                    pkc pkcVar4 = pcaVar2.m.r0;
                    if (pkcVar4 != null) {
                        if (!pkcVar4.O) {
                            if (pkcVar4.b()) {
                                ddaVar.getFileLoader().i0(str7, false, false, F02.size, 33554432, false);
                            }
                        }
                        ddaVar.g0(pcaVar2.m);
                        return;
                    }
                    ddaVar.getFileLoader().j0(false, 33554432, str7, false);
                    ddaVar.g0(pcaVar2.m);
                    return;
                }
                TLRPC.InputPhoto inputPhoto = inputMedia4.video_cover;
                if (inputPhoto == null && pcaVar2.j == null && pcaVar2.i != null && pcaVar2.q) {
                    String str8 = qe4.A(i3) + "/" + pcaVar2.i.location.volume_id + "_" + pcaVar2.i.location.local_id + ".jpg";
                    ddaVar.d0(str8, pcaVar2);
                    ddaVar.getFileLoader().j0(false, 16777216, str8, true);
                    ddaVar.g0(pcaVar2.m);
                    return;
                } else if (pcaVar2.k && (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputFile3 != null && pcaVar2.j != null) {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = inputPeer2;
                    inputMedia4.flags &= -65;
                    inputMedia4.video_cover = null;
                    tL_messages_uploadMedia.media = inputMedia4;
                    ddaVar.getConnectionsManager().sendRequest(tL_messages_uploadMedia, new fm3(ddaVar, pcaVar2, inputMedia4.spoiler, inputMedia4.ttl_seconds));
                    return;
                } else if (inputPhoto == null && pcaVar2.j != null && pcaVar2.q) {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia2 = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia2.peer = inputPeer2;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = pcaVar2.j;
                    tL_messages_uploadMedia2.media = tL_inputMediaUploadedPhoto;
                    ddaVar.getConnectionsManager().sendRequest(tL_messages_uploadMedia2, new pba(ddaVar, inputMedia4, pcaVar2, (byte) 1));
                    return;
                } else {
                    t87 t87Var5 = pcaVar2.m;
                    if (t87Var5 != null && (pkcVar = t87Var5.r0) != null && pkcVar.N) {
                        str2 = "webp";
                    } else {
                        str2 = "jpg";
                    }
                    String str9 = qe4.A(i3) + "/" + pcaVar2.g.location.volume_id + "_" + pcaVar2.g.location.local_id + "." + str2;
                    ddaVar.d0(str9, pcaVar2);
                    ddaVar.getFileLoader().j0(false, 16777216, str9, true);
                    ddaVar.g0(pcaVar2.m);
                    return;
                }
            }
            t87 t87Var6 = pcaVar2.m;
            String str10 = t87Var6.k.attachPath;
            TLRPC.Document F03 = t87Var6.F0();
            if (str10 == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(qe4.A(i3));
                sb3.append("/");
                str10 = ny6.p(sb3, F03.id, ".mp4");
            }
            if (pcaVar2.d != null && F03.dc_id != 0) {
                File file4 = new File(str10);
                if (!file4.exists()) {
                    qe4 fileLoader = ddaVar.getFileLoader();
                    TLRPC.Message message = pcaVar2.m.k;
                    fileLoader.getClass();
                    file4 = qe4.O(message, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message2 = pcaVar2.m.k;
                        String absolutePath = file4.getAbsolutePath();
                        message2.attachPath = absolutePath;
                        pcaVar2.m.y0 = true;
                        str10 = absolutePath;
                    }
                }
                if (file4 == null || (!file4.exists() && pcaVar2.m.F0() != null)) {
                    qe4 fileLoader2 = ddaVar.getFileLoader();
                    TLRPC.Document F04 = pcaVar2.m.F0();
                    fileLoader2.getClass();
                    file4 = qe4.L(F04, null, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message3 = pcaVar2.m.k;
                        String absolutePath2 = file4.getAbsolutePath();
                        message3.attachPath = absolutePath2;
                        pcaVar2.m.y0 = true;
                        str10 = absolutePath2;
                    }
                }
                if (file4 == null || (!file4.exists() && pcaVar2.m.F0() != null)) {
                    qe4 fileLoader3 = ddaVar.getFileLoader();
                    TLRPC.Document F05 = pcaVar2.m.F0();
                    fileLoader3.getClass();
                    file4 = qe4.L(F05, null, true, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message4 = pcaVar2.m.k;
                        String absolutePath3 = file4.getAbsolutePath();
                        message4.attachPath = absolutePath3;
                        pcaVar2.m.y0 = true;
                        str10 = absolutePath3;
                    }
                }
                if (file4 == null || !file4.exists()) {
                    ddaVar.d0(qe4.s(null, F03), pcaVar2);
                    ddaVar.getFileLoader().Z(F03, pcaVar2.K, 3, 0);
                    return;
                }
            }
            String str11 = str10;
            ddaVar.d0(str11, pcaVar2);
            pkc pkcVar5 = pcaVar2.m.r0;
            if (pkcVar5 != null) {
                if (!pkcVar5.O) {
                    if (pkcVar5.b()) {
                        ddaVar.getFileLoader().i0(str11, true, false, F03.size, 33554432, false);
                    }
                }
                ddaVar.g0(pcaVar2.m);
            }
            ddaVar.getFileLoader().j0(true, 33554432, str11, false);
            ddaVar.g0(pcaVar2.m);
        } else if (b == 2) {
            String str12 = pcaVar2.l;
            if (str12 != null) {
                ddaVar.d0(str12, pcaVar2);
                cr5.z().I(ddaVar.currentAccount, pcaVar2.l, "gif");
                return;
            }
            TLObject tLObject5 = pcaVar2.c;
            if (tLObject5 != null) {
                if (tLObject5 instanceof TLRPC.TL_messages_sendMedia) {
                    inputMedia3 = ((TLRPC.TL_messages_sendMedia) tLObject5).media;
                } else if (tLObject5 instanceof TL_ephemeral.TL_sendMessage) {
                    inputMedia3 = ((TL_ephemeral.TL_sendMessage) tLObject5).media;
                } else if (tLObject5 instanceof TLRPC.TL_messages_addPollAnswer) {
                    inputMedia3 = ((TLRPC.TL_messages_addPollAnswer) tLObject5).answer.input_media;
                } else {
                    inputMedia3 = ((TLRPC.TL_messages_editMessage) tLObject5).media;
                }
                if (inputMedia3.file == null) {
                    String str13 = pcaVar2.m.k.attachPath;
                    ddaVar.d0(str13, pcaVar2);
                    qe4 fileLoader4 = ddaVar.getFileLoader();
                    if (pcaVar2.c != null) {
                        z4 = false;
                    }
                    fileLoader4.j0(z4, 67108864, str13, false);
                    ddaVar.g0(pcaVar2.m);
                    return;
                } else if (inputMedia3.thumb == null && (photoSize2 = pcaVar2.g) != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    String str14 = qe4.A(4) + "/" + pcaVar2.g.location.volume_id + "_" + pcaVar2.g.location.local_id + ".jpg";
                    ddaVar.d0(str14, pcaVar2);
                    ddaVar.getFileLoader().j0(false, 16777216, str14, true);
                    ddaVar.g0(pcaVar2.m);
                    return;
                } else {
                    return;
                }
            }
            t87 t87Var7 = pcaVar2.m;
            String str15 = t87Var7.k.attachPath;
            TLRPC.Document F06 = t87Var7.F0();
            if (pcaVar2.d != null && F06.dc_id != 0) {
                File file5 = new File(str15);
                if (!file5.exists()) {
                    qe4 fileLoader5 = ddaVar.getFileLoader();
                    TLRPC.Message message5 = pcaVar2.m.k;
                    fileLoader5.getClass();
                    file5 = qe4.O(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = pcaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        pcaVar2.m.y0 = true;
                        str15 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && pcaVar2.m.F0() != null)) {
                    qe4 fileLoader6 = ddaVar.getFileLoader();
                    TLRPC.Document F07 = pcaVar2.m.F0();
                    fileLoader6.getClass();
                    file5 = qe4.L(F07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = pcaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        pcaVar2.m.y0 = true;
                        str15 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && pcaVar2.m.F0() != null)) {
                    qe4 fileLoader7 = ddaVar.getFileLoader();
                    TLRPC.Document F08 = pcaVar2.m.F0();
                    fileLoader7.getClass();
                    file5 = qe4.L(F08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = pcaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        pcaVar2.m.y0 = true;
                        str15 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    ddaVar.d0(qe4.s(null, F06), pcaVar2);
                    ddaVar.getFileLoader().Z(F06, pcaVar2.K, 3, 0);
                    return;
                }
            }
            ddaVar.d0(str15, pcaVar2);
            ddaVar.getFileLoader().j0(true, 67108864, str15, false);
            ddaVar.g0(pcaVar2.m);
        } else if (b == 3) {
            String str16 = pcaVar2.m.k.attachPath;
            ddaVar.d0(str16, pcaVar2);
            qe4 fileLoader8 = ddaVar.getFileLoader();
            if (pcaVar2.c == null) {
                z3 = true;
            }
            fileLoader8.j0(z3, 50331648, str16, true);
            ddaVar.g0(pcaVar2.m);
        } else if (b == 4) {
            if (i < 0) {
                z = true;
            } else {
                z = false;
            }
            if (!pcaVar2.p && !pcaVar2.q) {
                if (!pcaVar2.x.isEmpty()) {
                    TLRPC.Message message9 = ((t87) z00.g(1, pcaVar2.x)).k;
                    if (pcaVar2.G != 0) {
                        z3 = true;
                    }
                    ddaVar.e0(message9, z3);
                }
            } else {
                if (i < 0) {
                    i2 = pcaVar2.x.size() - 1;
                } else {
                    i2 = i;
                }
                t87 t87Var8 = (t87) pcaVar2.x.get(i2);
                TLRPC.Document F09 = t87Var8.F0();
                if (F09 == null && (t87.m1(t87Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) t87.m1(t87Var8);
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
                    F09 = messageMedia == null ? null : messageMedia.document;
                }
                if (F09 == null && (t87.m1(t87Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.MessageMedia f = om8.f((TLRPC.TL_messageMediaPoll) t87.m1(t87Var8), ((Integer) pcaVar2.C.get(i2)).intValue());
                    if (f == null) {
                        document = null;
                    } else {
                        document = f.document;
                    }
                    F09 = document;
                }
                if (F09 != null) {
                    pkc pkcVar6 = pcaVar2.o;
                    if (pkcVar6 != null && pkcVar6.b() && pcaVar2.p) {
                        String str17 = t87Var8.k.attachPath;
                        if (str17 == null) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(qe4.A(4));
                            sb4.append("/");
                            str17 = ny6.p(sb4, F09.id, ".mp4");
                        }
                        ddaVar.d0(str17, pcaVar2);
                        pcaVar2.E.put(t87Var8, str17);
                        pcaVar2.E.put(str17.concat("_i"), t87Var8);
                        TLRPC.PhotoSize photoSize4 = pcaVar2.g;
                        if (photoSize4 != null && photoSize4.location != null) {
                            pcaVar2.E.put(str17.concat("_t"), pcaVar2.g);
                        }
                        TLRPC.PhotoSize photoSize5 = pcaVar2.i;
                        if (photoSize5 != null && photoSize5.location != null) {
                            pcaVar2.E.put(str17.concat("_ct"), pcaVar2.i);
                        }
                        pcaVar2.o.getClass();
                        MediaController.y().i0(t87Var8, false, true, false);
                        pcaVar2.m = t87Var8;
                        ddaVar.g0(t87Var8);
                    } else {
                        String str18 = t87Var8.k.attachPath;
                        if (str18 != null) {
                            str = "_i";
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(qe4.A(4));
                            sb5.append("/");
                            str = "_i";
                            str18 = ny6.p(sb5, F09.id, ".mp4");
                        }
                        TLObject tLObject6 = pcaVar2.c;
                        if (tLObject6 != null) {
                            if (tLObject6 instanceof TLRPC.TL_messages_sendMultiMedia) {
                                TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject6;
                                inputPeer = tL_messages_sendMultiMedia.peer;
                                inputMedia = tL_messages_sendMultiMedia.multi_media.get(i2).media;
                            } else if (tLObject6 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject6;
                                inputPeer = tL_messages_sendMedia2.peer;
                                TLRPC.InputMedia inputMedia6 = tL_messages_sendMedia2.media;
                                if (inputMedia6 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia6).extended_media.get(i2);
                                } else {
                                    if (inputMedia6 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = om8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) pcaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else if (tLObject6 instanceof TL_ephemeral.TL_sendMessage) {
                                TL_ephemeral.TL_sendMessage tL_sendMessage2 = (TL_ephemeral.TL_sendMessage) tLObject6;
                                inputPeer = tL_sendMessage2.peer;
                                TLRPC.InputMedia inputMedia7 = tL_sendMessage2.media;
                                if (inputMedia7 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia7).extended_media.get(i2);
                                } else {
                                    if (inputMedia7 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = om8.e((TLRPC.TL_inputMediaPoll) inputMedia7, ((Integer) pcaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else {
                                inputMedia = null;
                                inputPeer = null;
                            }
                            if (inputMedia != null && inputMedia.file == null && !(inputMedia instanceof TLRPC.TL_inputMediaDocument) && pcaVar2.p) {
                                ddaVar.d0(str18, pcaVar2);
                                pcaVar2.E.put(t87Var8, str18);
                                pcaVar2.E.put(str18, inputMedia);
                                pcaVar2.E.put(str18.concat(str), t87Var8);
                                TLRPC.PhotoSize photoSize6 = pcaVar2.g;
                                if (photoSize6 != null && photoSize6.location != null) {
                                    pcaVar2.E.put(str18.concat("_t"), pcaVar2.g);
                                }
                                TLRPC.PhotoSize photoSize7 = pcaVar2.i;
                                if (photoSize7 != null && photoSize7.location != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(qe4.A(4));
                                    sb6.append("/");
                                    sb6.append(pcaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    String l = dn9.l(sb6, pcaVar2.i.location.local_id, ".jpg");
                                    pcaVar2.E.put(str18.concat("_ct"), pcaVar2.i);
                                    pcaVar2.E.put(l.concat("_doc"), str18);
                                }
                                pkc pkcVar7 = t87Var8.r0;
                                if (pkcVar7 != null && pkcVar7.b()) {
                                    ddaVar.getFileLoader().i0(str18, false, false, F09.size, 33554432, false);
                                } else {
                                    ddaVar.getFileLoader().j0(false, 33554432, str18, false);
                                }
                                ddaVar.g0(t87Var8);
                            } else {
                                String str19 = str;
                                String str20 = str18;
                                TLRPC.PhotoSize photoSize8 = pcaVar2.i;
                                if (photoSize8 != null) {
                                    photoSize = photoSize8;
                                    if (pcaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(qe4.A(4));
                                        sb7.append("/");
                                        TLRPC.InputMedia inputMedia8 = inputMedia;
                                        sb7.append(pcaVar2.i.location.volume_id);
                                        sb7.append("_");
                                        sb7.append(pcaVar2.i.location.local_id);
                                        sb7.append(".jpg");
                                        String sb8 = sb7.toString();
                                        ddaVar.d0(sb8, pcaVar2);
                                        TLRPC.PhotoSize photoSize9 = pcaVar2.i;
                                        if (photoSize9 != null && photoSize9.location != null) {
                                            StringBuilder sb9 = new StringBuilder();
                                            sb9.append(qe4.A(4));
                                            sb9.append("/");
                                            sb9.append(pcaVar2.i.location.volume_id);
                                            sb9.append("_");
                                            String l2 = dn9.l(sb9, pcaVar2.i.location.local_id, ".jpg");
                                            pcaVar2.E.put(str20.concat("_ct"), pcaVar2.i);
                                            pcaVar2.E.put(l2.concat("_doc"), str20);
                                        }
                                        pcaVar2.E.put(sb8.concat("_o"), str20);
                                        pcaVar2.E.put(str20.concat(str19), t87Var8);
                                        pcaVar2.E.put(t87Var8, sb8);
                                        pcaVar2.E.put(sb8, inputMedia8);
                                        ddaVar.getFileLoader().j0(false, 16777216, sb8, true);
                                        ddaVar.g0(t87Var8);
                                    } else {
                                        inputMedia2 = inputMedia;
                                        t87Var = t87Var8;
                                    }
                                } else {
                                    inputMedia2 = inputMedia;
                                    t87Var = t87Var8;
                                    photoSize = photoSize8;
                                }
                                if (photoSize != null && pcaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (pcaVar2.c instanceof TLRPC.TL_messages_sendMultiMedia) && (arrayList = pcaVar2.D) != null && i2 >= 0 && i2 < arrayList.size() && Boolean.TRUE.equals(pcaVar2.D.get(i2))) {
                                    TLRPC.InputFile inputFile4 = pcaVar2.j;
                                    inputMedia2.flags &= -65;
                                    inputMedia2.video_cover = null;
                                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia3 = new TLRPC.TL_messages_uploadMedia();
                                    tL_messages_uploadMedia3.peer = inputPeer;
                                    tL_messages_uploadMedia3.media = inputMedia2;
                                    pcaVar2 = pcaVar;
                                    ddaVar.getConnectionsManager().sendRequest(tL_messages_uploadMedia3, new cu(ddaVar, inputFile4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, pcaVar, i2, str20));
                                    ddaVar = this;
                                } else if (pcaVar2.i != null && pcaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null) {
                                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia4 = new TLRPC.TL_messages_uploadMedia();
                                    tL_messages_uploadMedia4.peer = inputPeer;
                                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                    tL_inputMediaUploadedPhoto2.file = pcaVar2.j;
                                    tL_messages_uploadMedia4.media = tL_inputMediaUploadedPhoto2;
                                    ddaVar = this;
                                    getConnectionsManager().sendRequest(tL_messages_uploadMedia4, new fo0(ddaVar, inputMedia2, pcaVar2, str20, t87Var, (byte) 17));
                                } else {
                                    ddaVar = this;
                                    TLRPC.InputMedia inputMedia9 = inputMedia2;
                                    if (pcaVar2.g != null) {
                                        String str21 = qe4.A(4) + "/" + pcaVar2.g.location.volume_id + "_" + pcaVar2.g.location.local_id + ".jpg";
                                        ddaVar.d0(str21, pcaVar2);
                                        pcaVar2.E.put(str21.concat("_o"), str20);
                                        pcaVar2.E.put(t87Var, str21);
                                        pcaVar2.E.put(str21, inputMedia9);
                                        ddaVar.getFileLoader().j0(false, 16777216, str21, true);
                                        ddaVar.g0(t87Var);
                                    }
                                }
                            }
                        } else {
                            String str22 = str18;
                            ddaVar.d0(str22, pcaVar2);
                            pcaVar2.E.put(t87Var8, str22);
                            pcaVar2.E.put(str22, ((TLRPC.TL_messages_sendEncryptedMultiMedia) pcaVar2.d).files.get(i2));
                            pcaVar2.E.put(str22.concat(str), t87Var8);
                            TLRPC.PhotoSize photoSize10 = pcaVar2.g;
                            if (photoSize10 != null && photoSize10.location != null) {
                                pcaVar2.E.put(str22.concat("_t"), pcaVar2.g);
                            }
                            pkc pkcVar8 = t87Var8.r0;
                            if (pkcVar8 != null && pkcVar8.b()) {
                                ddaVar.getFileLoader().i0(str22, true, false, F09.size, 33554432, false);
                            } else {
                                ddaVar.getFileLoader().j0(true, 33554432, str22, false);
                            }
                            ddaVar.g0(t87Var8);
                        }
                    }
                    inputFile = null;
                    pcaVar2.o = null;
                    pcaVar2.g = null;
                    pcaVar2.i = null;
                } else {
                    String str23 = pcaVar2.l;
                    if (str23 != null) {
                        ddaVar.d0(str23, pcaVar2);
                        pcaVar2.E.put(t87Var8, pcaVar2.l);
                        pcaVar2.E.put(pcaVar2.l, t87Var8);
                        cr5.z().I(ddaVar.currentAccount, pcaVar2.l, "file");
                        inputFile = null;
                        pcaVar2.l = null;
                    } else {
                        TLObject tLObject7 = pcaVar2.c;
                        if (tLObject7 instanceof TLRPC.TL_messages_sendMultiMedia) {
                            tLObject = ((TLRPC.TL_messages_sendMultiMedia) tLObject7).multi_media.get(i2).media;
                        } else {
                            if (tLObject7 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.InputMedia inputMedia10 = ((TLRPC.TL_messages_sendMedia) tLObject7).media;
                                if (inputMedia10 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia10).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia11 = ((TLRPC.TL_messages_sendMedia) tLObject7).media;
                                    if (inputMedia11 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = om8.e((TLRPC.TL_inputMediaPoll) inputMedia11, ((Integer) pcaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            if (tLObject7 instanceof TL_ephemeral.TL_sendMessage) {
                                TLRPC.InputMedia inputMedia12 = ((TL_ephemeral.TL_sendMessage) tLObject7).media;
                                if (inputMedia12 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia12).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia13 = ((TL_ephemeral.TL_sendMessage) tLObject7).media;
                                    if (inputMedia13 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = om8.e((TLRPC.TL_inputMediaPoll) inputMedia13, ((Integer) pcaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            tLObject = ((TLRPC.TL_messages_sendEncryptedMultiMedia) pcaVar2.d).files.get(i2);
                        }
                        qe4.H(ddaVar.currentAccount);
                        String file6 = qe4.J(pcaVar2.g).toString();
                        ddaVar.d0(file6, pcaVar2);
                        pcaVar2.E.put(file6, tLObject);
                        pcaVar2.E.put(t87Var8, file6);
                        qe4 fileLoader9 = ddaVar.getFileLoader();
                        if (pcaVar2.d != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fileLoader9.j0(z2, 16777216, file6, true);
                        ddaVar.g0(t87Var8);
                        inputFile = null;
                        pcaVar2.g = null;
                    }
                }
                pcaVar2.j = inputFile;
                pcaVar2.p = false;
                pcaVar2.q = false;
            }
            ddaVar.s0(pcaVar2, z);
        } else if (b == 5) {
            String str24 = "stickerset_" + pcaVar2.m.e1();
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            tL_messages_getStickerSet.stickerset = (TLRPC.InputStickerSet) pcaVar2.K;
            ddaVar.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new ts8(ddaVar, pcaVar2, str24, (byte) 9));
            ddaVar.d0(str24, pcaVar2);
        }
    }

    public final void M(TLObject tLObject, t87 t87Var, String str, pca pcaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLObject, t87Var, str, null, false, pcaVar, obj, hashMap, z);
    }

    public final void N(TLObject tLObject, final t87 t87Var, final String str, final pca pcaVar, final boolean z, final pca pcaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        pca x;
        ArrayList arrayList;
        TLObject tLObject2 = tLObject;
        if (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer) {
            TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer = (TLRPC.TL_messages_addPollAnswer) tLObject;
            TLRPC.InputMedia inputMedia = tL_messages_addPollAnswer.answer.input_media;
            if (!(inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) && !(inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto)) {
                tLObject2 = tLObject;
            } else {
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = tL_messages_addPollAnswer.peer;
                tL_messages_uploadMedia.media = tL_messages_addPollAnswer.answer.input_media;
                getConnectionsManager().sendRequest(tL_messages_uploadMedia, new wba(this, tL_messages_addPollAnswer, tLObject, t87Var, str, pcaVar, z, pcaVar2, obj, hashMap, z2));
                return;
            }
        }
        int i = 0;
        boolean z3 = false;
        if (!(tLObject2 instanceof TLRPC.TL_messages_editMessage) && z && (x = x(t87Var.e1(), t87.B0(t87Var.k))) != null) {
            if (pcaVar != null) {
                z3 = pcaVar.H;
            }
            ?? obj2 = new Object();
            obj2.a = tLObject2;
            obj2.b = t87Var;
            obj2.d = str;
            obj2.g = pcaVar2;
            obj2.h = obj;
            obj2.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(obj2);
            if (pcaVar != null && (arrayList = pcaVar.b) != null) {
                x.b.addAll(arrayList);
                return;
            }
            return;
        }
        TLRPC.Message message = t87Var.k;
        e0(message, z2);
        c3b v = c3b.v(this.currentAccount, false);
        yaa yaaVar = new yaa(this, tLObject2, t87Var, str, pcaVar, z, pcaVar2, obj, hashMap, z2, (byte) 1);
        if (t87Var.k != null) {
            int e1 = t87Var.e1();
            if (c3b.l(tLObject) > 0 && v.Q.remove(Integer.valueOf(e1))) {
                v.R.put(Integer.valueOf(e1), yaaVar);
                return;
            }
        }
        if (tq0.b(this.currentAccount).a(tLObject, Collections.singletonList(t87Var), new yaa(this, tLObject, t87Var, str, pcaVar, z, pcaVar2, obj, hashMap, z2, (byte) 2))) {
            if (q64.g(this.currentAccount).a(tLObject, Collections.singletonList(t87Var), new qic() {
                @Override
                public final void a(Object obj3) {
                    boolean z4 = z2;
                    dda.this.N((TLObject) obj3, t87Var, str, pcaVar, z, pcaVar2, obj, hashMap, z4);
                }
            })) {
                ConnectionsManager connectionsManager = getConnectionsManager();
                wba wbaVar = new wba(this, tLObject, t87Var, str, pcaVar, z, pcaVar2, obj, hashMap, z2, message);
                k2a k2aVar = new k2a(this, message, (byte) 4);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    i = 128;
                }
                message.reqId = connectionsManager.sendRequest(tLObject, wbaVar, k2aVar, i | 68);
                if (pcaVar != null) {
                    pcaVar.d();
                }
            }
        }
    }

    public final void O(final TLObject tLObject, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final pca pcaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((t87) arrayList.get(i)).k, z);
        }
        if (!c3b.v(this.currentAccount, false).a(tLObject, arrayList, new Runnable(this) {
            public final dda b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLObject, arrayList, arrayList2, arrayList3, pcaVar, z);
                        return;
                    default:
                        this.b.O(tLObject, arrayList, arrayList2, arrayList3, pcaVar, z);
                        return;
                }
            }
        }) || !tq0.b(this.currentAccount).a(tLObject, arrayList, new Runnable(this) {
            public final dda b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLObject, arrayList, arrayList2, arrayList3, pcaVar, z);
                        return;
                    default:
                        this.b.O(tLObject, arrayList, arrayList2, arrayList3, pcaVar, z);
                        return;
                }
            }
        }) || !q64.g(this.currentAccount).a(tLObject, arrayList, new mu8(this, arrayList, arrayList2, arrayList3, pcaVar, z))) {
            return;
        }
        getConnectionsManager().sendRequest(tLObject, new f57(this, arrayList3, tLObject, arrayList, arrayList2, pcaVar, z), (QuickAckDelegate) null, 68);
    }

    public final void P(long j, Uri uri, ArrayList arrayList, b56 b56Var) {
        if (this.E.f(j) != null) {
            b56Var.run(0L);
            return;
        }
        if (uh3.y(j)) {
            long j2 = -j;
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
            if (M0 != null && !M0.megagroup) {
                getMessagesController().R(null, j2, null, new au(this, uri, arrayList, b56Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new he7(this, arrayList, j, uri, b56Var, (byte) 14)).start();
    }

    public final void a(TLRPC.TL_messages_forwardMessages tL_messages_forwardMessages, long j) {
        if (j != 0) {
            TLRPC.InputPeer j1 = getMessagesController().j1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_forwardMessages.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = j1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_forwardMessages.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = j1;
        }
    }

    public final void b(TLRPC.TL_messages_sendInlineBotResult tL_messages_sendInlineBotResult, long j) {
        if (j != 0) {
            TLRPC.InputPeer j1 = getMessagesController().j1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendInlineBotResult.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = j1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendInlineBotResult.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = j1;
            tL_messages_sendInlineBotResult.flags |= 1;
        }
    }

    public final void b0(t87 t87Var, long j, long j2, long j3, eb7 eb7Var) {
        TLRPC.WebPage webPage;
        if (t87Var != null) {
            TLRPC.Message message = t87Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty) && !(messageMedia instanceof TLRPC.TL_messageMediaWebPage) && !(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (uh3.B(j)) {
                    TLRPC.Message message2 = t87Var.k;
                    if (message2.peer_id != null) {
                        TLRPC.MessageMedia messageMedia2 = message2.media;
                        if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                            hashMap = new HashMap();
                            hashMap.put("parentObject", "sent_" + t87Var.k.peer_id.channel_id + "_" + t87Var.e1() + "_" + t87.B0(t87Var.k) + "_" + t87Var.D + "_" + t87Var.S1());
                        }
                    }
                }
                HashMap hashMap2 = hashMap;
                TLRPC.Message message3 = t87Var.k;
                TLRPC.MessageMedia messageMedia3 = message3.media;
                TLRPC.Photo photo = messageMedia3.photo;
                if (photo instanceof TLRPC.TL_photo) {
                    bda c = bda.c(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, t87Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, t87Var, null, false, false);
                    c.Q = j2;
                    c.R = j3;
                    c.T = eb7Var;
                    q0(c);
                    return;
                }
                TLRPC.Document document = messageMedia3.document;
                if (document instanceof TLRPC.TL_document) {
                    bda f = bda.f((TLRPC.TL_document) document, null, message3.attachPath, j, t87Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, t87Var, null, false);
                    f.Q = j2;
                    f.R = j3;
                    f.T = eb7Var;
                    q0(f);
                } else if (!(messageMedia3 instanceof TLRPC.TL_messageMediaVenue) && !(messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                    if (messageMedia3.phone_number != null) {
                        TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                        TLRPC.MessageMedia messageMedia4 = t87Var.k.media;
                        tL_userContact_old2.phone = messageMedia4.phone_number;
                        tL_userContact_old2.first_name = messageMedia4.first_name;
                        tL_userContact_old2.last_name = messageMedia4.last_name;
                        tL_userContact_old2.id = messageMedia4.user_id;
                        bda g = bda.g(tL_userContact_old2, j, t87Var.C, null, null, null, true, 0, 0);
                        g.R = j3;
                        g.T = eb7Var;
                        g.Q = j2;
                        q0(g);
                    } else if (!uh3.B(j)) {
                        p0(jg4.t(t87Var), j, true, false, true, 0, 0, null, -1, j2, j3, eb7Var);
                    }
                } else {
                    bda d = bda.d(messageMedia3, j, t87Var.C, null, null, null, true, 0);
                    d.Q = j2;
                    d.R = j3;
                    d.T = eb7Var;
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
                    for (int i = 0; i < t87Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = t87Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                bda b = bda.b(t87Var.k.message, j, t87Var.C, null, webPage, true, arrayList, null, null, true, 0, 0, null, false);
                b.Q = j2;
                b.R = j3;
                b.T = eb7Var;
                q0(b);
            } else if (uh3.B(j)) {
                p0(jg4.t(t87Var), j, true, false, true, 0, 0, null, -1, j2, j3, eb7Var);
            }
        }
    }

    public final void c(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            TLRPC.InputPeer j1 = getMessagesController().j1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMedia.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = j1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMedia.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = j1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size != 0 && sparseArray.size() == 0) {
            pj7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new lh7(messagesStorage, (byte) 25));
        }
    }

    public final void d(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            TLRPC.InputPeer j1 = getMessagesController().j1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMessage.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = j1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMessage.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = j1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void d0(String str, pca pcaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(pcaVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia, long j) {
        if (j != 0) {
            TLRPC.InputPeer j1 = getMessagesController().j1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMultiMedia.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = j1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMultiMedia.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = j1;
            tL_messages_sendMultiMedia.flags |= 1;
        }
    }

    public final void e0(TLRPC.Message message, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            ol.d3(new dba(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(t87 t87Var) {
        ArrayList t = jg4.t(t87Var);
        if (t87Var != null && t87Var.D == 29) {
            pca pcaVar = null;
            for (Map.Entry entry : this.a.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                for (int i = 0; i < arrayList.size(); i++) {
                    pca pcaVar2 = (pca) arrayList.get(i);
                    if (pcaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= pcaVar2.x.size()) {
                                break;
                            } else if (((t87) pcaVar2.x.get(i2)).e1() == t87Var.e1()) {
                                pcaVar = pcaVar2;
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (pcaVar == null) {
                    }
                }
            }
            if (pcaVar != null) {
                t.clear();
                t.addAll(pcaVar.x);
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
            if (!z && !z2 && !t87.c3(message)) {
                long B0 = t87.B0(message);
                am6 am6Var = this.f;
                am6Var.k(B0, Integer.valueOf(((Integer) am6Var.g(B0, 0)).intValue() + 1));
                getNotificationCenter().k(es7.n1, new Object[0]);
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
        t87 t87Var;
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
            t87 t87Var2 = (t87) arrayList.get(i8);
            if (t87Var2.r1) {
                i3 = 1;
            } else {
                i3 = i6;
            }
            long B0 = t87.B0(t87Var2.k);
            arrayList4.add(Integer.valueOf(t87Var2.e1()));
            if (t87.a4(t87Var2.k)) {
                i7 = t87.I1(t87Var2.k);
            }
            TLRPC.Message h0 = h0(t87Var2.e1(), t87Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            c3b v = c3b.v(this.currentAccount, z);
            x2b x2bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (x2bVar != null && x2bVar.b == t87.B0(t87Var2.k)) {
                x2b x2bVar2 = v.N;
                int e1 = t87Var2.e1();
                w2b w2bVar = x2bVar2.p;
                n31 n31Var = x2bVar2.d;
                i4 = i8;
                HashSet hashSet = x2bVar2.k;
                j = B0;
                if (!x2bVar2.n && !x2bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            t87Var = (t87) it.next();
                            Iterator it2 = it;
                            if (t87Var.e1() == e1) {
                                hashSet.remove(t87Var);
                                break;
                            }
                            it = it2;
                        } else {
                            t87Var = null;
                            break;
                        }
                    }
                    if (hashSet.isEmpty()) {
                        x2bVar2.n = true;
                        x2bVar2.c.b();
                        v.N = null;
                    } else {
                        x2bVar2.g--;
                        if (t87Var != null && (message = t87Var.k) != null) {
                            x2bVar2.h -= message.paid_message_stars;
                        }
                        b3b b3bVar = x2bVar2.f;
                        if (b3bVar != null) {
                            b3bVar.b = 3000L;
                            ol.r(w2bVar);
                            ol.e3(w2bVar, 3000L);
                        }
                        un unVar = n31Var.b;
                        int i9 = x2bVar2.g;
                        if (i9 == 1) {
                            G = pf6.M0(2131747417, null);
                            i5 = 0;
                        } else {
                            i5 = 0;
                            G = pf6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        unVar.setText(G);
                        n31Var.c.setText(ol.T2(pf6.H(',', "PaidMessageSentSubtitle", Math.max(i5, (int) x2bVar2.h))));
                        n31Var.a.d();
                    }
                }
            } else {
                i4 = i8;
                j = B0;
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ArrayList arrayList6 = (ArrayList) entry.getValue();
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList6.size()) {
                        pca pcaVar = (pca) arrayList6.get(i10);
                        if (pcaVar.e == 4) {
                            t87 t87Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 < pcaVar.x.size()) {
                                    t87Var3 = (t87) pcaVar.x.get(i11);
                                    if (t87Var3.e1() == t87Var2.e1()) {
                                        i0(t87Var2.e1(), t87Var2.r1);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    i11 = -1;
                                    break;
                                }
                            }
                            if (i11 >= 0) {
                                pcaVar.x.remove(i11);
                                pcaVar.z.remove(i11);
                                pcaVar.B.remove(i11);
                                if (!pcaVar.y.isEmpty()) {
                                    pcaVar.y.remove(i11);
                                }
                                TLObject tLObject = pcaVar.c;
                                if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                                    ((TLRPC.TL_messages_sendMultiMedia) tLObject).multi_media.remove(i11);
                                } else {
                                    if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                                        TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLObject).media;
                                        if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLObject).media;
                                            if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                                                om8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) pcaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
                                        TLRPC.InputMedia inputMedia3 = ((TL_ephemeral.TL_sendMessage) tLObject).media;
                                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia3).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia4 = ((TL_ephemeral.TL_sendMessage) tLObject).media;
                                            if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                om8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) pcaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) pcaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.y().d(t87Var2);
                                String str = (String) pcaVar.E.get(t87Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (pcaVar.x.isEmpty()) {
                                    pcaVar.d();
                                } else {
                                    if (pcaVar.G == t87Var2.e1()) {
                                        t87 t87Var4 = (t87) z00.g(1, pcaVar.x);
                                        pcaVar.G = t87Var4.e1();
                                        t87Var4.k.params.put("final", "1");
                                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                        tL_messages_messages.messages.add(t87Var4.k);
                                        getMessagesStorage().i1(-2, 0, i3, pcaVar.a, 0L, tL_messages_messages, false);
                                    }
                                    if (!arrayList3.contains(pcaVar)) {
                                        arrayList3.add(pcaVar);
                                    }
                                }
                            }
                        } else if (pcaVar.m.e1() == t87Var2.e1()) {
                            i0(t87Var2.e1(), t87Var2.r1);
                            arrayList6.remove(i10);
                            pcaVar.d();
                            MediaController.y().d(pcaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (pcaVar.d != null) {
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
                cr5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((pca) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((t87) arrayList.get(0)).Y2() && ((t87) arrayList.get(0)).D1 != null) {
            k0((t87) arrayList.get(0));
        } else if (arrayList.size() != 1 || !((t87) arrayList.get(0)).Y2() || !((t87) arrayList.get(0)).S3()) {
            if (!arrayList.isEmpty() && t87.c5(((t87) arrayList.get(0)).k)) {
                i2 = 9;
            } else if (!arrayList.isEmpty() && t87.a4(((t87) arrayList.get(0)).k)) {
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

    public final void g0(t87 t87Var) {
        boolean z;
        if (t87Var != null && t87Var.e1() <= 0 && !t87Var.r1) {
            TLRPC.Message message = t87Var.k;
            int i = message.id;
            SparseArray sparseArray = this.e;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            sparseArray.put(message.id, message);
            if (!z && !t87.c3(message)) {
                long B0 = t87.B0(message);
                am6 am6Var = this.h;
                am6Var.k(B0, Integer.valueOf(((Integer) am6Var.g(B0, 0)).intValue() + 1));
                getNotificationCenter().k(es7.n1, new Object[0]);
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
                long B0 = t87.B0(message2);
                am6 am6Var = this.f;
                Integer num = (Integer) am6Var.f(B0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        am6Var.l(B0);
                    } else {
                        am6Var.k(B0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(es7.n1, new Object[0]);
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
                long B0 = t87.B0(message);
                am6 am6Var = this.h;
                Integer num = (Integer) am6Var.f(B0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        am6Var.l(B0);
                    } else {
                        am6Var.k(B0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(es7.n1, new Object[0]);
                }
            }
        }
    }

    public final boolean j0(long j, t87 t87Var, boolean z) {
        long j2;
        int i = 0;
        if (t87Var.e1() >= 0) {
            if (t87Var.Y2()) {
                s(t87Var, null, null, null, null, null, null, null, true, t87Var.t2(), t87Var);
                return false;
            }
        } else {
            TLRPC.Message message = t87Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                if (z) {
                    k(t87Var, null, false);
                }
            } else {
                boolean z2 = messageAction instanceof TLRPC.TL_messageEncryptedAction;
                int i2 = es7.r;
                if (z2) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (t87.B0(message) & 4294967295L)));
                    if (a1 == null) {
                        getMessagesStorage().N0(t87Var.r1 ? 1 : 0, t87Var.k);
                        t87Var.k.send_state = 2;
                        getNotificationCenter().k(es7.L, Integer.valueOf(t87Var.e1()));
                        c0(t87Var.e1());
                        return false;
                    }
                    TLRPC.Message message2 = t87Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = t87Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(a1, t87Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(a1, null, t87Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(a1, t87Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(a1, t87Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(a1, null, t87Var.k);
                        return true;
                    } else {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                            h3a secretChatHelper = getSecretChatHelper();
                            TLRPC.Message message3 = t87Var.k;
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
                                    t87 t87Var2 = new t87(secretChatHelper.currentAccount, message3, false, false);
                                    t87Var2.k.send_state = 1;
                                    t87Var2.X1 = true;
                                    secretChatHelper.getMessagesController().y5(0, message3.dialog_id, jg4.t(t87Var2));
                                    secretChatHelper.getNotificationCenter().k(i2, new Object[0]);
                                }
                                TLRPC.Message message4 = message3;
                                tL_decryptedMessageService.random_id = message4.random_id;
                                secretChatHelper.j(tL_decryptedMessageService, message4, a1, null, null, null);
                                return true;
                            }
                        } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                            if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                                getSecretChatHelper().y(a1, 0, 0, t87Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                                getSecretChatHelper().s(a1, t87Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                                getSecretChatHelper().p(a1, t87Var.k, 0L);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                                getSecretChatHelper().x(a1, t87Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                                getSecretChatHelper().q(a1, t87Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                                getSecretChatHelper().v(a1, t87Var.k);
                            }
                        }
                        return true;
                    }
                }
                if (messageAction instanceof TLRPC.TL_messageActionScreenshotTaken) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(t87.B0(t87Var.k)));
                    int N1 = t87Var.N1();
                    TLRPC.Message message5 = t87Var.k;
                    if (X1 != null && N1 != 0 && X1.id != getUserConfig().e()) {
                        TLRPC.TL_messages_sendScreenshotNotification tL_messages_sendScreenshotNotification = new TLRPC.TL_messages_sendScreenshotNotification();
                        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                        tL_messages_sendScreenshotNotification.peer = tL_inputPeerUser;
                        tL_inputPeerUser.access_hash = X1.access_hash;
                        tL_inputPeerUser.user_id = X1.id;
                        if (message5 != null) {
                            TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                            tL_inputReplyToMessage.reply_to_msg_id = N1;
                            tL_messages_sendScreenshotNotification.reply_to = tL_inputReplyToMessage;
                            tL_messages_sendScreenshotNotification.random_id = message5.random_id;
                        } else {
                            message5 = new TLRPC.TL_messageService();
                            message5.random_id = D();
                            message5.dialog_id = X1.id;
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
                            tL_messageReplyHeader.reply_to_msg_id = N1;
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            message5.peer_id = tL_peerUser2;
                            tL_peerUser2.user_id = X1.id;
                            message5.date = getConnectionsManager().getCurrentTime();
                            message5.action = new TLRPC.TL_messageActionScreenshotTaken();
                            getUserConfig().u(false);
                        }
                        tL_messages_sendScreenshotNotification.random_id = message5.random_id;
                        t87 t87Var3 = new t87(this.currentAccount, message5, false, true);
                        t87Var3.k.send_state = 1;
                        t87Var3.X1 = true;
                        getMessagesController().y5(0, message5.dialog_id, jg4.t(t87Var3));
                        getNotificationCenter().k(i2, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().k1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(tL_messages_sendScreenshotNotification, t87Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(t87Var.e1(), t87Var);
                }
                long B0 = t87.B0(t87Var.k);
                TLRPC.Message message6 = t87Var.k;
                String str = message6.attachPath;
                TLRPC.ReplyMarkup replyMarkup = message6.reply_markup;
                HashMap<String, String> hashMap = message6.params;
                boolean z3 = !message6.silent;
                if (t87Var.r1) {
                    i = message6.date;
                }
                bda c = bda.c(null, null, null, null, null, null, null, null, null, null, B0, str, null, null, null, true, t87Var, null, replyMarkup, hashMap, z3, i, 0, 0, null, null, false, false);
                TLRPC.Message message7 = t87Var.k;
                if (message7 != null) {
                    TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message7.quick_reply_shortcut;
                    if (inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcut) {
                        c.M = ((TLRPC.TL_inputQuickReplyShortcut) inputQuickReplyShortcut).shortcut;
                    }
                    c.N = t87.I1(message7);
                    message7 = t87Var.k;
                    c.Q = message7.paid_message_stars;
                }
                if (message7 != null) {
                    j2 = message7.ephemeralReceiverBotId;
                } else {
                    j2 = 0;
                }
                c.X = j2;
                c.Q = j;
                q0(c);
                return true;
            }
        }
        return false;
    }

    public final void k(t87 t87Var, TLRPC.Updates updates, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<TLRPC.Update> arrayList;
        if (t87Var == null) {
            return;
        }
        long B0 = t87.B0(t87Var.k);
        long j = t87Var.k.random_id;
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
                    if ((message2.action instanceof TLRPC.TL_messageActionGramTransfer) && message2.out && uh3.n(message2.peer_id) == B0 && (i == 0 || message2.id == i)) {
                        updates.updates.remove(i3);
                        Utilities.d.c(new saa(this, tL_updateNewMessage, (byte) 2));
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
        int i4 = t87Var.k.local_id;
        if (i4 >= 0) {
            i4 = t87Var.e1();
        }
        int i5 = i4;
        if (message == null) {
            if (t87Var.e1() > 0) {
                c0(i5);
                h0(i5, false);
                return;
            }
            if (!z && i == 0) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.id = i5;
                tL_messageService.dialog_id = B0;
                getMessagesStorage().N0(0, tL_messageService);
                t87Var.k.send_state = 2;
                t87Var.M1 = true;
                getNotificationCenter().k(es7.L, Integer.valueOf(i5));
            } else {
                pj7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new wh7(messagesStorage, j, B0, Integer.valueOf(i5), i5, t87Var.k.date));
                t87Var.k.send_state = 0;
                t87Var.M1 = true;
                getNotificationCenter().k(es7.I, Integer.valueOf(i5));
            }
            c0(i5);
            h0(i5, false);
            return;
        }
        message.dialog_id = B0;
        message.local_id = 0;
        message.send_state = 0;
        Integer num = (Integer) getMessagesController().Q.get(Long.valueOf(B0));
        if (num == null) {
            num = Integer.valueOf(getMessagesStorage().U(B0, true));
            getMessagesController().Q.put(Long.valueOf(B0), num);
        }
        if (num.intValue() >= message.id) {
            z2 = false;
        }
        message.unread = z2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(message);
        getMessagesStorage().a.c(new ke7(this, j, B0, i5, message, arrayList3, t87Var));
    }

    public final void k0(t87 t87Var) {
        t87Var.q1 = true;
        TLRPC.Message message = t87Var.k;
        message.media = t87Var.D1;
        message.message = t87Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = t87Var.F1;
        message.entities = arrayList;
        message.attachPath = t87Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        t87Var.D1 = null;
        t87Var.C1 = null;
        t87Var.F1 = null;
        t87Var.G1 = null;
        t87Var.r0 = null;
        t87Var.D = -1;
        t87Var.L5();
        t87Var.z = null;
        if (t87Var.D != 0) {
            t87Var.k0();
        } else {
            t87Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(t87Var.k);
        getMessagesStorage().k1(arrayList2, false, true, false, 0, false, t87Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(es7.m0, Long.valueOf(t87.B0(t87Var.k)), jg4.t(t87Var));
    }

    public final void m0(boolean z, t87 t87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, bw1 bw1Var) {
        boolean z2;
        int i;
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (t87Var != null && keyboardButtonProto != null && bw1Var != null) {
            if (anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                i = 3;
                z2 = false;
            } else if (anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                z2 = false;
                i = 1;
            } else {
                z2 = z;
                if (anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    i = 2;
                } else {
                    i = 0;
                }
            }
            String str = t87.B0(t87Var.k) + "_" + t87Var.e1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
            this.r.put(str, Boolean.TRUE);
            HashMap hashMap = this.s;
            List list = (List) hashMap.get(t87.B0(t87Var.k) + "_" + t87Var.e1());
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                hashMap.put(t87.B0(t87Var.k) + "_" + t87Var.e1(), arrayList);
                list = arrayList;
            }
            list.add(str);
            TLObject[] tLObjectArr = new TLObject[1];
            wba wbaVar = new wba(this, str, list, z2, t87Var, keyboardButtonProto, bw1Var, twoStepVerificationActivity, tLObjectArr, tL_inputCheckPasswordSRP, z);
            if (z2) {
                getMessagesStorage().N(str, wbaVar);
                return;
            }
            TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
            if (tL_inlineButtonTypeUrlAuth != null) {
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.peer = getMessagesController().j1(t87.B0(t87Var.k));
                tL_messages_requestUrlAuth.msg_id = t87Var.e1();
                tL_messages_requestUrlAuth.button_id = tL_inlineButtonTypeUrlAuth.button_id;
                tL_messages_requestUrlAuth.flags |= 2;
                tLObjectArr[0] = tL_messages_requestUrlAuth;
                getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, wbaVar, 2);
                return;
            }
            boolean c = anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class);
            TLRPC.Message message = t87Var.k;
            if (c) {
                if ((message.media.flags & 4) == 0) {
                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                    TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                    tL_inputInvoiceMessage.msg_id = t87Var.e1();
                    tL_inputInvoiceMessage.peer = getMessagesController().m1(t87Var.k.peer_id);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                    JSONObject u = ux0.u(null, false);
                    if (u != null) {
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                        tL_dataJSON.data = u.toString();
                        tL_payments_getPaymentForm.flags |= 1;
                    }
                    tLObjectArr[0] = tL_payments_getPaymentForm;
                    getConnectionsManager().sendRequest(tL_payments_getPaymentForm, wbaVar, 2);
                    return;
                }
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = t87Var.k.media.receipt_msg_id;
                tL_payments_getPaymentReceipt.peer = getMessagesController().m1(t87Var.k.peer_id);
                tLObjectArr[0] = tL_payments_getPaymentReceipt;
                getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, wbaVar, 2);
            } else if (t87.c3(message)) {
                TL_ephemeral.TL_getCallbackAnswer tL_getCallbackAnswer = new TL_ephemeral.TL_getCallbackAnswer();
                tL_getCallbackAnswer.peer = getMessagesController().j1(t87.B0(t87Var.k));
                tL_getCallbackAnswer.id = t87Var.P0();
                tL_getCallbackAnswer.data = keyboardButtonProto.getData();
                getConnectionsManager().sendRequest(tL_getCallbackAnswer, wbaVar, 2);
            } else {
                TLRPC.TL_messages_getBotCallbackAnswer tL_messages_getBotCallbackAnswer = new TLRPC.TL_messages_getBotCallbackAnswer();
                tL_messages_getBotCallbackAnswer.peer = getMessagesController().j1(t87.B0(t87Var.k));
                tL_messages_getBotCallbackAnswer.msg_id = t87Var.e1();
                tL_messages_getBotCallbackAnswer.game = anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class);
                TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
                if (tL_inlineButtonTypeCallback != null && tL_inlineButtonTypeCallback.requires_password) {
                    if (tL_inputCheckPasswordSRP != null) {
                        tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
                    } else {
                        tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_messages_getBotCallbackAnswer.password = tL_inputCheckPasswordEmpty;
                    tL_messages_getBotCallbackAnswer.flags |= 4;
                }
                if (keyboardButtonProto.getData() != null) {
                    tL_messages_getBotCallbackAnswer.flags |= 1;
                    tL_messages_getBotCallbackAnswer.data = keyboardButtonProto.getData();
                }
                getConnectionsManager().sendRequest(tL_messages_getBotCallbackAnswer, wbaVar, 2);
            }
        }
    }

    public final void n0(t87 t87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        if (t87Var != null && keyboardButtonProto != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(t87.B0(t87Var.k));
            sb.append("_");
            sb.append(t87Var.e1());
            sb.append("_");
            sb.append(Utilities.f(keyboardButtonProto.getData()));
            sb.append("_");
            if (anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                str = "1";
            } else {
                str = "0";
            }
            sb.append(str);
            this.n.put(sb.toString(), t87Var);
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
            tL_inputReplyToMessage.reply_to_peer_id = zg7.s1(this.currentAccount).m1(tL_messageReplyHeader.reply_to_peer_id);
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
                tL_messages_sendMedia.silent = zg7.s1(i).X3.getBoolean("silent_" + (-inputPeer.channel_id), false);
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                tL_messages_sendMedia.silent = zg7.s1(i).X3.getBoolean("silent_" + (-inputPeer.chat_id), false);
            } else {
                tL_messages_sendMedia.silent = zg7.s1(i).X3.getBoolean("silent_" + inputPeer.user_id, false);
            }
            if (j != 0) {
                D = j;
            } else {
                D = D();
            }
            tL_messages_sendMedia.random_id = D;
            tL_messages_sendMedia.message = "";
            tL_messages_sendMedia.media = tL_inputMediaGame;
            long M = ne2.M(getMessagesController().M0(Long.valueOf(inputPeer.chat_id)), getMessagesController().N0(inputPeer.chat_id), false);
            if (M != ygc.h(this.currentAccount).e()) {
                tL_messages_sendMedia.send_as = getMessagesController().j1(M);
            }
            long M1 = getMessagesController().M1(uh3.m(inputPeer));
            if (M1 <= 0) {
                M1 = uh3.j(getMessagesController().O2(uh3.m(inputPeer)));
            }
            if (M1 > 0) {
                tL_messages_sendMedia.flags |= 2097152;
                tL_messages_sendMedia.allow_paid_stars = M1;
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
                    ve4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j2 = getMessagesStorage().A(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_sendMedia, new vw2(this, j2, (byte) 5));
                }
                j2 = getMessagesStorage().A(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_sendMedia, new vw2(this, j2, (byte) 5));
        }
    }

    public final TLRPC.TL_inputReplyToStory p(TL_stories.StoryItem storyItem) {
        TLRPC.TL_inputReplyToStory tL_inputReplyToStory = new TLRPC.TL_inputReplyToStory();
        tL_inputReplyToStory.story_id = storyItem.id;
        tL_inputReplyToStory.peer = getMessagesController().j1(storyItem.dialogId);
        return tL_inputReplyToStory;
    }

    public final int p0(final java.util.ArrayList r62, long r63, final boolean r65, final boolean r66, final boolean r67, final int r68, final int r69, final defpackage.t87 r70, final int r71, long r72, final long r74, final defpackage.eb7 r76) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.p0(java.util.ArrayList, long, boolean, boolean, boolean, int, int, t87, int, long, long, eb7):int");
    }

    public final void q0(defpackage.bda r106) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.q0(bda):void");
    }

    public final void r0(t87 t87Var, ArrayList arrayList, fa9 fa9Var, boolean z, boolean z2, e eVar, zq1 zq1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (t87Var != null && eVar != null) {
            TLRPC.TL_messages_sendReaction tL_messages_sendReaction = new TLRPC.TL_messages_sendReaction();
            TLRPC.Message message = t87Var.k;
            if (message.isThreadMessage && message.fwd_from != null) {
                tL_messages_sendReaction.peer = getMessagesController().j1(t87Var.Z0());
                tL_messages_sendReaction.msg_id = t87Var.k.fwd_from.saved_from_msg_id;
            } else {
                tL_messages_sendReaction.peer = getMessagesController().j1(t87.B0(t87Var.k));
                tL_messages_sendReaction.msg_id = t87Var.e1();
            }
            tL_messages_sendReaction.add_to_recent = z2;
            if (z2 && fa9Var != null) {
                ArrayList arrayList2 = hw6.d0(this.currentAccount).F1;
                if (fa9Var.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji.emoticon = fa9Var.f;
                    tL_reactionCustomEmoji = tL_reactionEmoji;
                } else {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji2.document_id = fa9Var.g;
                    tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                }
                arrayList2.add(0, tL_reactionCustomEmoji);
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    fa9 fa9Var2 = (fa9) arrayList.get(i);
                    if (fa9Var2.g != 0) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji3.document_id = fa9Var2.g;
                        tL_messages_sendReaction.reaction.add(tL_reactionCustomEmoji3);
                        tL_messages_sendReaction.flags |= 1;
                    } else if (fa9Var2.f != null) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji2.emoticon = fa9Var2.f;
                        tL_messages_sendReaction.reaction.add(tL_reactionEmoji2);
                        tL_messages_sendReaction.flags |= 1;
                    }
                }
            }
            if (z) {
                tL_messages_sendReaction.flags |= 2;
                tL_messages_sendReaction.big = true;
            }
            getConnectionsManager().sendRequest(tL_messages_sendReaction, new rp7(this, zq1Var, (byte) 21));
        }
    }

    public final void s(defpackage.t87 r31, org.telegram.tgnet.TLRPC.TL_inputPollAnswer r32, org.telegram.tgnet.TLRPC.TL_photo r33, defpackage.pkc r34, org.telegram.tgnet.TLRPC.TL_document r35, java.lang.String r36, org.telegram.tgnet.TLRPC.PhotoSize r37, java.util.HashMap r38, boolean r39, boolean r40, java.lang.Object r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.s(t87, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, org.telegram.tgnet.TLRPC$TL_photo, pkc, org.telegram.tgnet.TLRPC$TL_document, java.lang.String, org.telegram.tgnet.TLRPC$PhotoSize, java.util.HashMap, boolean, boolean, java.lang.Object):void");
    }

    public final void s0(defpackage.pca r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.s0(pca, boolean):void");
    }

    public final void t(t87 t87Var, e eVar, int i, int i2) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (t87.c3(t87Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
            tL_editMessage2.id = t87.S(t87Var.e1());
            tL_editMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
            tL_editMessage2.welcome = true;
            tL_editMessage = tL_editMessage2;
        } else {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.id = t87Var.e1();
            tL_editMessage = tL_messages_editMessage;
        }
        tL_editMessage.peer = getMessagesController().j1(t87.B0(t87Var.k));
        TLRPC.Message message = t87Var.k;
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
        getConnectionsManager().sendRequest(tL_editMessage, new ts8(this, eVar, tL_editMessage, (byte) 10));
    }

    public final void t0(TLRPC.Document document, String str, long j, t87 t87Var, t87 t87Var2, TL_stories.StoryItem storyItem, qv1 qv1Var, p87 p87Var, boolean z, int i, int i2, boolean z2, Object obj, naa naaVar, long j2, long j3, eb7 eb7Var) {
        u0(document, str, j, null, null, t87Var, t87Var2, storyItem, qv1Var, p87Var, z, i, i2, z2, obj, naaVar, j2, j3, eb7Var, false);
    }

    public final void u(t87 t87Var, TL_iv.RichMessage richMessage, ArrayList arrayList, e eVar, boolean z) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (t87Var != null && richMessage != null && t87Var.k != null) {
            if (t87Var.Y2() && t87Var.k.reqId != 0) {
                getConnectionsManager().cancelRequest(t87Var.k.reqId, true);
                t87Var.k.reqId = 0;
            }
            if (t87.c3(t87Var.k)) {
                TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
                tL_editMessage2.id = t87.S(t87Var.e1());
                tL_editMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
                tL_editMessage2.welcome = true;
                tL_editMessage = tL_editMessage2;
            } else {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.id = t87Var.e1();
                tL_editMessage = tL_messages_editMessage;
            }
            TLRPC.TL_messages_editMessage tL_messages_editMessage2 = tL_editMessage;
            tL_messages_editMessage2.peer = getMessagesController().j1(t87.B0(t87Var.k));
            tL_messages_editMessage2.rich_message = l0(arrayList, richMessage);
            int i = tL_messages_editMessage2.flags;
            int i2 = 8388608 | i;
            tL_messages_editMessage2.flags = i2;
            if (t87Var.r1) {
                tL_messages_editMessage2.schedule_date = t87Var.k.date;
                i2 = 8421376 | i;
                tL_messages_editMessage2.flags = i2;
            }
            TLRPC.Message message = t87Var.k;
            if ((message.flags & 1073741824) != 0) {
                tL_messages_editMessage2.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
                tL_messages_editMessage2.flags = i2 | 131072;
            }
            message.rich_message = richMessage;
            message.send_state = 3;
            int sendRequest = getConnectionsManager().sendRequest(tL_messages_editMessage2, new wh2(this, z, t87Var, tL_messages_editMessage2, eVar, (byte) 4));
            TLRPC.Message message2 = t87Var.k;
            if (message2 != null) {
                message2.reqId = sendRequest;
            }
            getNotificationCenter().k(es7.m0, Long.valueOf(t87.B0(t87Var.k)), jg4.t(t87Var));
        }
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final pkc pkcVar, final t87 t87Var, final t87 t87Var2, final TL_stories.StoryItem storyItem, final qv1 qv1Var, final p87 p87Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final naa naaVar, final long j2, final long j3, final eb7 eb7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (uh3.B(j)) {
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
                TLRPC.PhotoSize x = qe4.x(document.thumbs, 10, false, null, false);
                if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive) || (x instanceof TLRPC.TL_photoStrippedSize)) {
                    qe4.H(this.currentAccount);
                    File L2 = qe4.L(x, null, true, true);
                    if ((x instanceof TLRPC.TL_photoStrippedSize) || L2.exists()) {
                        try {
                            if (x instanceof TLRPC.TL_photoStrippedSize) {
                                photoSize = new TLRPC.TL_photoStrippedSize();
                                bArr = x.bytes;
                            } else {
                                TLRPC.TL_photoCachedSize tL_photoCachedSize = new TLRPC.TL_photoCachedSize();
                                L2.length();
                                byte[] bArr3 = new byte[(int) L2.length()];
                                new RandomAccessFile(L2, "r").readFully(bArr3);
                                photoSize = tL_photoCachedSize;
                                bArr = bArr3;
                            }
                            TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                            TLRPC.FileLocation fileLocation = x.location;
                            tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                            tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                            tL_fileLocation_layer82.local_id = fileLocation.local_id;
                            tL_fileLocation_layer82.secret = fileLocation.secret;
                            photoSize.location = tL_fileLocation_layer82;
                            photoSize.size = x.size;
                            photoSize.w = x.w;
                            photoSize.h = x.h;
                            photoSize.type = x.type;
                            photoSize.bytes = bArr;
                            document2.thumbs.add(photoSize);
                            document2.flags |= 1;
                        } catch (Exception e) {
                            ve4.g(e, true);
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
            if (t87.s3(document2, false)) {
                J.c(new Runnable() {
                    @Override
                    public final void run() {
                        String str2;
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = dr5.b(document3).q(null, null, false);
                        if ("video/mp4".equals(document3.mime_type)) {
                            str2 = ".mp4";
                        } else if ("video/x-matroska".equals(document3.mime_type)) {
                            str2 = ".mkv";
                        } else {
                            str2 = "";
                        }
                        File file = new File(qe4.A(3), jg4.o(q, str2));
                        if (!file.exists()) {
                            file = new File(qe4.A(2), jg4.o(q, str2));
                        }
                        final dda ddaVar = dda.this;
                        dda.v(ddaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {dda.C(ddaVar.getAccountInstance(), qe4.x(document3.thumbs, 320, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final pkc pkcVar2 = pkcVar;
                        final t87 t87Var3 = t87Var;
                        final t87 t87Var4 = t87Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final p87 p87Var2 = p87Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final qv1 qv1Var2 = qv1Var;
                        final naa naaVar2 = naaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final eb7 eb7Var2 = eb7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                pkc pkcVar3;
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        cr5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                String str3 = null;
                                if (uh3.B(j7)) {
                                    pkcVar3 = null;
                                } else {
                                    pkcVar3 = pkcVar2;
                                }
                                bda f = bda.f(tL_document, pkcVar3, null, j7, t87Var3, t87Var4, null, null, null, null, z4, i4, i5, 0, obj2, p87Var2, false);
                                f.H = storyItem2;
                                f.J = qv1Var2;
                                f.K = naaVar2;
                                f.Q = j5;
                                f.R = j6;
                                f.T = eb7Var2;
                                CharSequence charSequence3 = charSequence2;
                                if (charSequence3 != null) {
                                    str3 = charSequence3.toString();
                                }
                                f.b = str3;
                                f.L = z5;
                                dda.this.q0(f);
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
            bda f = bda.f((TLRPC.TL_document) document2, null, null, j, t87Var, t87Var2, null, null, null, hashMap, z, i, i2, 0, obj, p87Var, z2);
            f.H = storyItem;
            f.J = qv1Var;
            f.K = naaVar;
            f.Q = j2;
            f.R = j3;
            f.T = eb7Var;
            f.L = z3;
            q0(f);
        }
    }

    public final int v0(t87 t87Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (t87Var != null) {
            String str = "poll_" + t87Var.D1();
            if (!this.r.containsKey(str)) {
                TLRPC.TL_messages_sendVote tL_messages_sendVote = new TLRPC.TL_messages_sendVote();
                tL_messages_sendVote.msg_id = t87Var.e1();
                tL_messages_sendVote.peer = getMessagesController().j1(t87.B0(t87Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) arrayList.get(i);
                        if (pollAnswer != null) {
                            tL_messages_sendVote.options.add(pollAnswer.option);
                            bArr[i] = pollAnswer.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(tL_messages_sendVote, new yu0(this, t87Var, str, runnable, (byte) 18));
            }
        }
        return 0;
    }

    public final pca x(int i, long j) {
        int i2;
        pca pcaVar = null;
        int i3 = Integer.MIN_VALUE;
        for (Map.Entry entry : this.a.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                pca pcaVar2 = (pca) arrayList.get(i4);
                byte b = pcaVar2.e;
                if ((b == 4 || b == 0) && pcaVar2.a == j) {
                    t87 t87Var = pcaVar2.m;
                    if (t87Var != null) {
                        i2 = t87Var.e1();
                    } else {
                        ArrayList arrayList2 = pcaVar2.x;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            i2 = ((t87) z00.g(1, pcaVar2.x)).e1();
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 != 0 && i2 > i && pcaVar == null && i3 < i2) {
                        pcaVar = pcaVar2;
                        i3 = i2;
                    }
                }
            }
        }
        return pcaVar;
    }

    public final void y0(defpackage.t87 r28, org.telegram.tgnet.TLRPC.Message r29, int r30, java.util.List r31, boolean r32, int r33, java.util.HashMap r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.y0(t87, org.telegram.tgnet.TLRPC$Message, int, java.util.List, boolean, int, java.util.HashMap):void");
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = cr5.H(str, uri, ol.Z0(z), ol.Z0(z), true);
        if (H == null) {
            H = cr5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = cr5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = cr5.X(null, bitmap, Bitmap.CompressFormat.JPEG, ol.Z0(z), ol.Z0(z), 99, false, 101, 101, false);
        } else {
            X = cr5.X(null, bitmap, Bitmap.CompressFormat.JPEG, ol.Z0(z), ol.Z0(z), 80, false, 101, 101, false);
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

    public final void z0(pca pcaVar, TLRPC.InputMedia inputMedia, TLRPC.InputEncryptedFile inputEncryptedFile, String str) {
        int i = es7.W1;
        if (inputMedia != null) {
            TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
            tL_messages_uploadMedia.media = inputMedia;
            TLObject tLObject = pcaVar.c;
            if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject;
                tL_messages_uploadMedia.peer = tL_messages_sendMultiMedia.peer;
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messages_sendMultiMedia.multi_media.size()) {
                        break;
                    } else if (tL_messages_sendMultiMedia.multi_media.get(i2).media == inputMedia) {
                        e0((TLRPC.Message) pcaVar.z.get(i2), pcaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    } else {
                        i2++;
                    }
                }
            } else {
                if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                    TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
                    if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tL_messages_uploadMedia.peer = tL_messages_sendMedia.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= tL_inputMediaPaidMedia.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia.extended_media.get(i3) == inputMedia) {
                                e0((TLRPC.Message) pcaVar.z.get(i3), pcaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                        TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPoll) {
                            tL_messages_uploadMedia.peer = tL_messages_sendMedia2.peer;
                            int a = om8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= pcaVar.C.size()) {
                                    break;
                                } else if (((Integer) pcaVar.C.get(i4)).intValue() == a) {
                                    e0((TLRPC.Message) pcaVar.z.get(i4), pcaVar.H);
                                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                if (tLObject instanceof TL_ephemeral.TL_sendMessage) {
                    TL_ephemeral.TL_sendMessage tL_sendMessage = (TL_ephemeral.TL_sendMessage) tLObject;
                    TLRPC.InputMedia inputMedia4 = tL_sendMessage.media;
                    if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tL_messages_uploadMedia.peer = tL_sendMessage.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= tL_inputMediaPaidMedia2.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia2.extended_media.get(i5) == inputMedia) {
                                e0((TLRPC.Message) pcaVar.z.get(i5), pcaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        TL_ephemeral.TL_sendMessage tL_sendMessage2 = (TL_ephemeral.TL_sendMessage) tLObject;
                        TLRPC.InputMedia inputMedia5 = tL_sendMessage2.media;
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                            tL_messages_uploadMedia.peer = tL_sendMessage2.peer;
                            int a2 = om8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= pcaVar.C.size()) {
                                    break;
                                } else if (((Integer) pcaVar.C.get(i6)).intValue() == a2) {
                                    e0((TLRPC.Message) pcaVar.z.get(i6), pcaVar.H);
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
            getConnectionsManager().sendRequest(tL_messages_uploadMedia, new pba(this, inputMedia, pcaVar, (byte) 0));
        } else if (inputEncryptedFile != null) {
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) pcaVar.d;
            int i7 = 0;
            while (true) {
                if (i7 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                    break;
                } else if (tL_messages_sendEncryptedMultiMedia.files.get(i7) == inputEncryptedFile) {
                    e0((TLRPC.Message) pcaVar.z.get(i7), pcaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                } else {
                    i7++;
                }
            }
            s0(pcaVar, false);
        }
    }
}
