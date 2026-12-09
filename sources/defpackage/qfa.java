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
public final class qfa extends zg0 implements zu7 {
    public static final dr3 J = new dr3("mediaSendQueue");
    public static final ThreadPoolExecutor K;
    public static volatile qfa[] L;
    public final wn6 E;
    public final HashMap F;
    public final HashMap G;
    public final dq H;
    public final HashMap I;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final wn6 f;
    public final wn6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final wn6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        K = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        L = new qfa[4];
    }

    public qfa(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new wn6();
        this.h = new wn6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new wn6();
        this.y = new HashMap();
        this.E = new wn6();
        this.F = new HashMap();
        this.G = new HashMap();
        this.H = new dq(new sm9(this, (byte) 7));
        this.I = new HashMap();
        bm.f3(new jea(this, (byte) 0));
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

    public static qfa B(int i) {
        qfa qfaVar;
        qfa qfaVar2 = L[i];
        if (qfaVar2 == null) {
            synchronized (qfa.class) {
                qfaVar = L[i];
                if (qfaVar == null) {
                    qfa[] qfaVarArr = L;
                    qfa qfaVar3 = new qfa(i);
                    qfaVarArr[i] = qfaVar3;
                    qfaVar = qfaVar3;
                }
            }
            return qfaVar;
        }
        return qfaVar2;
    }

    public static String C(k5 k5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        String str;
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF R1 = vd2.R1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                hf4.H(k5Var.a);
                File L2 = hf4.L(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(L2);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / R1.x, options.outHeight / R1.y);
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
        return String.format(locale, str, Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (R1.x / bm.p)), Integer.valueOf((int) (R1.y / bm.p)));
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
        CharSequence p1 = bm.p1(charSequence);
        if (p1.length() == 0) {
            return p1;
        }
        while (charSequence.length() > 0 && charSequence.charAt(0) == '\n') {
            charSequence = charSequence.subSequence(1, charSequence.length());
        }
        while (charSequence.length() > 0 && charSequence.charAt(charSequence.length() - 1) == '\n') {
            charSequence = charSequence.subSequence(0, charSequence.length() - 1);
        }
        return charSequence;
    }

    public static void J(java.util.ArrayList r86, final long r87, boolean r89, boolean r90, boolean r91, final defpackage.k5 r92, long r93, final defpackage.pa7 r95, final org.telegram.tgnet.TLRPC.TL_inputPollAnswer r96, final defpackage.pa7 r97, final defpackage.pa7 r98, final boolean r99, final int r100, final int r101, final org.telegram.tgnet.tl.TL_stories.StoryItem r102, final defpackage.zv1 r103, final defpackage.ada r104, final long r105, final boolean r107, final long r108, final long r110, final defpackage.bd7 r112, final defpackage.lq8 r113, boolean r114, defpackage.wr3 r115, final boolean r116) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.J(java.util.ArrayList, long, boolean, boolean, boolean, k5, long, pa7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, pa7, pa7, boolean, int, int, org.telegram.tgnet.tl.TL_stories$StoryItem, zv1, ada, long, boolean, long, long, bd7, lq8, boolean, wr3, boolean):void");
    }

    public static void Q(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, pa7 pa7Var, pa7 pa7Var2, zv1 zv1Var, boolean z, int i, int i2, ada adaVar, long j2, long j3, long j4) {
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
                ofa c = ofa.c(null, null, null, null, null, null, null, null, null, null, j, null, pa7Var, pa7Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
                c.Y = richMessage;
                c.Z = arrayList4;
                c.J = zv1Var;
                c.K = adaVar;
                c.O = j2;
                c.R = j3;
                c.Q = j4;
                B(k5Var.a).q0(c);
            }
        }
    }

    public static void R(final int i, final long j, final long j2, final long j3, final k5 k5Var, final zv1 zv1Var, final pa7 pa7Var, final pa7 pa7Var2, final ada adaVar, final HashMap hashMap, final TLRPC.BotInlineResult botInlineResult, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        ofa d;
        TLRPC.TL_webPagePending tL_webPagePending;
        if (botInlineResult != null) {
            TLRPC.BotInlineMessage botInlineMessage = botInlineResult.send_message;
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaAuto) {
                new Thread(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.qea.run():void");
                    }
                }).run();
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageText) {
                if (gi3.B(j)) {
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
                ofa b = ofa.b(botInlineMessage2.message, j, pa7Var, pa7Var2, tL_webPagePending2, !botInlineMessage2.no_webpage, botInlineMessage2.entities, botInlineMessage2.reply_markup, hashMap, z, i, 0, null, false);
                b.K = adaVar;
                b.J = zv1Var;
                b.Q = j2;
                b.R = j3;
                B(k5Var.a).q0(b);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageRichMessage) {
                TL_iv.RichMessage richMessage = botInlineMessage.rich_message;
                ofa c = ofa.c(null, null, null, null, null, null, null, null, null, null, j, null, pa7Var, pa7Var2, null, true, null, null, botInlineMessage.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                c.Y = richMessage;
                c.K = adaVar;
                c.J = zv1Var;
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
                ofa d2 = ofa.d(tL_messageMediaWidget, j, pa7Var, pa7Var2, botInlineResult.send_message.reply_markup, hashMap, z, i);
                d2.b = tL_botInlineMessageWidget.message;
                d2.w = tL_botInlineMessageWidget.entities;
                d2.L = tL_botInlineMessageWidget.invert_media;
                d2.K = adaVar;
                d2.J = zv1Var;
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
                ofa d3 = ofa.d(tL_messageMediaVenue, j, pa7Var, pa7Var2, botInlineMessage3.reply_markup, hashMap, z, i);
                d3.K = adaVar;
                d3.J = zv1Var;
                d3.Q = j2;
                d3.R = j3;
                B(k5Var.a).q0(d3);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo) {
                if (botInlineMessage.period == 0 && botInlineMessage.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.BotInlineMessage botInlineMessage4 = botInlineResult.send_message;
                    tL_messageMediaGeo.geo = botInlineMessage4.geo;
                    tL_messageMediaGeo.heading = botInlineMessage4.heading;
                    d = ofa.d(tL_messageMediaGeo, j, pa7Var, pa7Var2, botInlineMessage4.reply_markup, hashMap, z, i);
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
                    d = ofa.d(tL_messageMediaGeoLive, j, pa7Var, pa7Var2, botInlineMessage5.reply_markup, hashMap, z, i);
                }
                d.K = adaVar;
                d.J = zv1Var;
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
                ofa g = ofa.g(tL_user, j, pa7Var, pa7Var2, botInlineResult.send_message.reply_markup, hashMap, z, i, 0);
                g.K = adaVar;
                g.J = zv1Var;
                g.Q = j2;
                g.R = j3;
                B(k5Var.a).q0(g);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaInvoice) {
                if (gi3.B(j)) {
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
                ofa c2 = ofa.c(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, pa7Var, pa7Var2, null, true, null, null, botInlineResult.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                c2.K = adaVar;
                c2.J = zv1Var;
                c2.Q = j2;
                c2.R = j3;
                B(k5Var.a).q0(c2);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaWebPage) {
                TLRPC.TL_webPagePending tL_webPagePending3 = new TLRPC.TL_webPagePending();
                tL_webPagePending3.url = ((TLRPC.TL_botInlineMessageMediaWebPage) botInlineMessage).url;
                TLRPC.BotInlineMessage botInlineMessage7 = botInlineResult.send_message;
                ofa b2 = ofa.b(botInlineMessage7.message, j, pa7Var, pa7Var2, tL_webPagePending3, !botInlineMessage7.no_webpage, botInlineMessage7.entities, botInlineMessage7.reply_markup, hashMap, z, i, 0, null, false);
                b2.K = adaVar;
                b2.J = zv1Var;
                b2.Q = j2;
                b2.R = j3;
                b2.L = botInlineResult.send_message.invert_media;
                B(k5Var.a).q0(b2);
            }
        }
    }

    public static void S(k5 k5Var, String str, String str2, Uri uri, String str3, String str4, long j, pa7 pa7Var, pa7 pa7Var2, TL_stories.StoryItem storyItem, zv1 zv1Var, boolean z, wr3 wr3Var, ada adaVar) {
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
        U(0, j, 0L, 0L, 0L, k5Var, zv1Var, wr3Var, pa7Var, pa7Var2, null, null, null, adaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    public static int T(defpackage.k5 r40, java.lang.String r41, java.lang.String r42, android.net.Uri r43, java.lang.String r44, final long r45, final defpackage.pa7 r47, final defpackage.pa7 r48, final org.telegram.tgnet.tl.TL_stories.StoryItem r49, final defpackage.zv1 r50, final java.util.ArrayList r51, final defpackage.pa7 r52, long[] r53, boolean r54, java.lang.CharSequence r55, final boolean r56, int r57, java.lang.Integer[] r58, boolean r59, final defpackage.ada r60, final long r61, final boolean r63, final long r64, final long r66, final defpackage.bd7 r68, final defpackage.lq8 r69, final int r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.T(k5, java.lang.String, java.lang.String, android.net.Uri, java.lang.String, long, pa7, pa7, org.telegram.tgnet.tl.TL_stories$StoryItem, zv1, java.util.ArrayList, pa7, long[], boolean, java.lang.CharSequence, boolean, int, java.lang.Integer[], boolean, ada, long, boolean, long, long, bd7, lq8, int):int");
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final k5 k5Var, final zv1 zv1Var, final wr3 wr3Var, final pa7 pa7Var, final pa7 pa7Var2, final pa7 pa7Var3, final bd7 bd7Var, final lq8 lq8Var, final ada adaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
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
                    bd7 bd7Var2;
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
                    boolean B = gi3.B(j8);
                    ArrayList arrayList10 = arrayList;
                    String str6 = str;
                    lq8 lq8Var2 = lq8Var;
                    k5 k5Var3 = k5Var;
                    int i7 = i;
                    String str7 = str2;
                    pa7 pa7Var4 = pa7Var;
                    pa7 pa7Var5 = pa7Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str8 = str7;
                    zv1 zv1Var2 = zv1Var;
                    ArrayList arrayList11 = arrayList4;
                    pa7 pa7Var6 = pa7Var3;
                    boolean z8 = z;
                    wr3 wr3Var2 = wr3Var;
                    ada adaVar2 = adaVar;
                    wr3 wr3Var3 = wr3Var2;
                    int i8 = i7;
                    long j9 = j2;
                    boolean z9 = z2;
                    String str9 = str6;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    bd7 bd7Var3 = bd7Var;
                    if (arrayList10 != null) {
                        int size = arrayList10.size();
                        int i9 = 0;
                        i2 = 0;
                        int i10 = 0;
                        z3 = true;
                        while (i9 < size) {
                            wr3 wr3Var4 = wr3Var3;
                            if (i9 == 0) {
                                str5 = str9;
                            } else {
                                str5 = null;
                            }
                            boolean z10 = z9;
                            if (!B && size > 1 && i10 % 10 == 0 && lq8Var2 == null) {
                                bd7Var2 = bd7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i5 = i8;
                                    qfa.y(k5Var3, j13, i5);
                                } else {
                                    i5 = i8;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i10 = 0;
                            } else {
                                bd7Var2 = bd7Var3;
                                j7 = j8;
                                i5 = i8;
                            }
                            int i11 = i10 + 1;
                            long j14 = jArr[0];
                            if ((lq8Var2 == null && i11 == 10) || i9 == size - 1) {
                                arrayList8 = arrayList11;
                                z6 = true;
                            } else {
                                arrayList8 = arrayList11;
                                z6 = false;
                            }
                            String str10 = (String) arrayList10.get(i9);
                            bd7 bd7Var4 = bd7Var2;
                            String str11 = (String) arrayList2.get(i9);
                            int i12 = i11;
                            String str12 = str8;
                            if (i9 == 0) {
                                arrayList9 = arrayList8;
                            } else {
                                arrayList9 = null;
                            }
                            String str13 = str9;
                            if (wr3Var4 == null) {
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
                            i2 = qfa.T(k5Var3, str10, str11, null, str12, j8, pa7Var4, pa7Var5, storyItem2, zv1Var2, arrayList9, pa7Var6, jArr, z6, str5, z8, i15, numArr, z7, adaVar2, j10, z10, j11, j12, bd7Var4, lq8Var2, i6);
                            k5 k5Var4 = k5Var3;
                            long j17 = jArr[0];
                            i12 = (j14 != j17 || j17 == -1) ? 1 : 1;
                            if (i2 != 0 && z6 && lq8Var2 == null && j17 != 0) {
                                qfa.y(k5Var4, j17, i15);
                                jArr[0] = 0;
                                i12 = 0;
                            }
                            int i16 = i13 + 1;
                            i8 = i15;
                            k5Var3 = k5Var4;
                            str8 = str12;
                            bd7Var3 = bd7Var4;
                            z3 = false;
                            arrayList10 = arrayList13;
                            arrayList11 = arrayList14;
                            str9 = str13;
                            j10 = j15;
                            wr3Var3 = wr3Var4;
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
                    bd7 bd7Var5 = bd7Var3;
                    String str14 = str8;
                    ArrayList arrayList16 = arrayList11;
                    wr3 wr3Var5 = wr3Var3;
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
                            if (!B && size2 > 1 && i19 % 10 == 0 && lq8Var2 == null) {
                                str4 = str14;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    qfa.y(k5Var5, j19, i17);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i19 = 0;
                            } else {
                                str4 = str14;
                                j5 = j8;
                            }
                            int i20 = i19 + 1;
                            long j20 = jArr[0];
                            if ((lq8Var2 == null && i20 == 10) || i18 == size2 - 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            Uri uri2 = (Uri) arrayList17.get(i18);
                            if (wr3Var5 == null) {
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
                            i2 = qfa.T(k5Var2, null, null, uri, str14, j8, pa7Var4, pa7Var5, storyItem2, zv1Var2, arrayList18, pa7Var6, jArr, z4, str3, z8, i22, numArr, z5, adaVar2, j6, z13, j11, j12, bd7Var5, lq8Var2, i4);
                            i17 = i22;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i23 = 1;
                            }
                            if (i2 != 0 && z4 && lq8Var2 == null && j21 != 0) {
                                qfa.y(k5Var2, j21, i17);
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
                    if (wr3Var5 != null) {
                        ((vv5) wr3Var5.b).n();
                    }
                    if (i25 != 0) {
                        bm.f3(new xh7(i25, k5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, pa7 pa7Var, pa7 pa7Var2, boolean z, int i) {
        k5 k5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        String str2 = null;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            k5Var2 = k5Var;
            ArrayList Y = dy6.d0(k5Var2.a).Y(charSequenceArr, true, true);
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
        U(i, j, 0L, 0L, 0L, k5Var2, null, null, pa7Var, pa7Var2, null, null, null, null, str2, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final k5 k5Var, final ArrayList arrayList, final long j, final pa7 pa7Var, final pa7 pa7Var2, final TL_stories.StoryItem storyItem, final zv1 zv1Var, final boolean z, boolean z2, final pa7 pa7Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final wr3 wr3Var, final ada adaVar, final long j2, final boolean z5, final long j3, final long j4, final bd7 bd7Var, final lq8 lq8Var, final boolean z6) {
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
            } else if (((pfa) arrayList.get(i3)).h > 0) {
                z7 = false;
                break;
            } else {
                i3++;
            }
        }
        final long j5 = lq8Var != null ? lq8Var.c : 0L;
        final boolean z8 = j5 != 0;
        J.b(new Runnable() {
            @Override
            public final void run() {
                qfa.J(arrayList, j, z, z7, z8, k5Var, j5, pa7Var3, tL_inputPollAnswer, pa7Var, pa7Var2, z3, i, i2, storyItem, zv1Var, adaVar, j2, z5, j3, j4, bd7Var, lq8Var, z6, wr3Var, z4);
            }
        });
    }

    public static void X(k5 k5Var, Uri uri, long j, pa7 pa7Var, pa7 pa7Var2, wr3 wr3Var, pa7 pa7Var3, boolean z, int i, ada adaVar) {
        Y(k5Var, null, null, uri, j, pa7Var, pa7Var2, null, null, null, wr3Var, 0, pa7Var3, null, z, i, false, null, adaVar, 0L, 0L, 0L, null);
    }

    public static void Y(k5 k5Var, String str, String str2, Uri uri, long j, pa7 pa7Var, pa7 pa7Var2, zv1 zv1Var, ArrayList arrayList, ArrayList arrayList2, wr3 wr3Var, int i, pa7 pa7Var3, gnc gncVar, boolean z, int i2, boolean z2, CharSequence charSequence, ada adaVar, long j2, long j3, long j4, bd7 bd7Var) {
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
        obj.k = gncVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(obj);
        W(k5Var, arrayList3, j, pa7Var, pa7Var2, null, zv1Var, z2, false, pa7Var3, null, z, i2, 0, false, wr3Var, adaVar, j2, false, j3, j4, bd7Var, null, false);
    }

    public static void Z(k5 k5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        ml7.a0(k5Var.a).a.b(new kda(charSequence, k5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, zv1 zv1Var, pa7 pa7Var, pa7 pa7Var2, pa7 pa7Var3, bd7 bd7Var, ada adaVar, gnc gncVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str != null && str.length() != 0) {
            new Thread(new eea(i, i2, j, j2, j3, j4, k5Var, zv1Var, pa7Var3, pa7Var, pa7Var2, bd7Var, adaVar, gncVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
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

    public static gnc n(long j, String str) {
        int i;
        int i2;
        long d;
        float f;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (o21.a) {
                mf4.b("video hasn't avc1 atom");
                return null;
            }
            return null;
        }
        long length = new File(str).length();
        int C = MediaController.C(str);
        if (C == -1) {
            C = iArr[3];
        }
        float f2 = iArr[4];
        long j2 = iArr[5];
        int i3 = iArr[7];
        gnc gncVar = new gnc();
        gncVar.a = -1L;
        gncVar.b = -1L;
        gncVar.m = C;
        gncVar.o = str;
        gncVar.p = j;
        gncVar.n = i3;
        gncVar.r = (long) Math.ceil(f2);
        boolean z = true;
        int i4 = iArr[1];
        gncVar.h = i4;
        gncVar.k = i4;
        int i5 = iArr[2];
        gncVar.i = i5;
        gncVar.l = i5;
        gncVar.g = iArr[8];
        gncVar.v = f2 * 1000.0f;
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
        ws3 q = ws3.q(njc.t0);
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
            if (round == i && Math.max(gncVar.h, gncVar.i) <= 1280) {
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
                int i6 = gncVar.h;
                int i7 = gncVar.i;
                if (i6 > i7) {
                    f = i6;
                } else {
                    f = i7;
                }
                float f4 = f3 / f;
                gncVar.k = Math.round((i6 * f4) / 2.0f) << 1;
                gncVar.l = Math.round((gncVar.i * f4) / 2.0f) << 1;
            }
            C = MediaController.T(gncVar.i, gncVar.h, C, gncVar.l, gncVar.k);
        } else {
            z = false;
        }
        if (!z) {
            gncVar.k = gncVar.h;
            gncVar.l = gncVar.i;
            gncVar.m = C;
            gncVar.q = length;
            d = length;
        } else {
            gncVar.m = C;
            d = j07.d(f2 / 1000.0f, MediaController.s(gncVar.k, gncVar.l, C, false), 8.0f, (float) j2);
            gncVar.q = d;
        }
        if (d == 0) {
            gncVar.q = 1L;
        }
        return gncVar;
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
            TLRPC.PhotoSize x = hf4.x(tL_photo.sizes, 90, false, null, false);
            if (!(x instanceof TLRPC.TL_photoStrippedSize) && !(x instanceof TLRPC.TL_photoPathSize)) {
                hf4.H(k5Var.a);
                z3 = hf4.L(x, null, true, true).exists();
            } else {
                z3 = true;
            }
            TLRPC.PhotoSize x2 = hf4.x(tL_photo.sizes, bm.a1(z2), false, null, false);
            hf4.H(k5Var.a);
            boolean exists = hf4.L(x2, null, false, true).exists();
            if (!z3 || !exists) {
                Bitmap H = vs5.H(str, uri, bm.a1(false), bm.a1(false), true);
                if (H == null) {
                    H = vs5.H(str, uri, 800.0f, 800.0f, true);
                }
                Bitmap bitmap = H;
                if (!exists && (X2 = vs5.X(x2, bitmap, Bitmap.CompressFormat.JPEG, bm.a1(false), bm.a1(false), 80, false, 101, 101, false)) != x2) {
                    tL_photo.sizes.add(0, X2);
                }
                if (!z3 && (X = vs5.X(x, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != x) {
                    tL_photo.sizes.add(0, X);
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        } else if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((pa7.K4(tL_document) || pa7.N3(tL_document)) && pa7.X2(tL_document)) {
                int i2 = 320;
                TLRPC.PhotoSize x3 = hf4.x(tL_document.thumbs, 320, false, null, false);
                if (!(x3 instanceof TLRPC.TL_photoStrippedSize) && !(x3 instanceof TLRPC.TL_photoPathSize)) {
                    hf4.H(k5Var.a);
                    if (!hf4.L(x3, null, true, true).exists()) {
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
                        ThreadLocal threadLocal = vs5.I;
                        arrayList.set(0, vs5.X(x3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i3, false, 0, 0, true));
                    }
                }
            }
        }
    }

    public static void w(String str, TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo, gnc gncVar) {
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
                if (gncVar == null && (intValue == 90 || intValue == 270)) {
                    int i = tL_documentAttributeVideo.w;
                    tL_documentAttributeVideo.w = tL_documentAttributeVideo.h;
                    tL_documentAttributeVideo.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            mf4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    mf4.g(e4, true);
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
                mf4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    mf4.g(e6, true);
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
                mf4.g(e, true);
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
        bm.f3(new id2(k5Var, j, i, (byte) 5));
    }

    public final hfa A(long j) {
        return (hfa) this.E.f(j);
    }

    public final Boolean E(pa7 pa7Var, TLRPC.TodoItem todoItem) {
        return (Boolean) this.I.get(Integer.valueOf(Objects.hash(Long.valueOf(pa7.B0(pa7Var.k)), Integer.valueOf(pa7Var.f1()), Integer.valueOf(todoItem.id))));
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

    public final void K(cfa cfaVar) {
        L(cfaVar, -1);
    }

    public final void L(cfa cfaVar, int i) {
        boolean z;
        int i2;
        TLObject tLObject;
        boolean z2;
        TLRPC.InputFile inputFile;
        String str;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputPeer inputPeer;
        TLRPC.InputMedia inputMedia2;
        pa7 pa7Var;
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
        gnc gncVar;
        TLRPC.InputMedia d;
        TLRPC.InputMedia inputMedia5;
        String str3;
        TLRPC.PhotoSize photoSize3;
        qfa qfaVar = this;
        cfa cfaVar2 = cfaVar;
        byte b = cfaVar2.e;
        boolean z3 = false;
        boolean z4 = true;
        if (b == 0) {
            String str4 = cfaVar2.l;
            if (str4 != null) {
                qfaVar.d0(str4, cfaVar2);
                vs5.z().I(qfaVar.currentAccount, cfaVar2.l, "file");
                return;
            }
            TLObject tLObject2 = cfaVar2.c;
            int i4 = qfaVar.currentAccount;
            if (tLObject2 != null) {
                hf4.H(i4);
                String file = hf4.K(cfaVar2.g).toString();
                qfaVar.d0(file, cfaVar2);
                qfaVar.getFileLoader().j0(false, 16777216, file, true);
                qfaVar.g0(cfaVar2.m);
                return;
            }
            hf4.H(i4);
            String file2 = hf4.K(cfaVar2.g).toString();
            if (cfaVar2.d != null && (photoSize3 = cfaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    hf4.H(qfaVar.currentAccount);
                    file2 = hf4.L(cfaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    qfaVar.d0(hf4.s(null, cfaVar2.g), cfaVar2);
                    qfaVar.getFileLoader().X(ws5.f(cfaVar2.g, cfaVar2.h), cfaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            qfaVar.d0(file2, cfaVar2);
            qfaVar.getFileLoader().j0(true, 16777216, file2, true);
            qfaVar.g0(cfaVar2.m);
        } else if (b == 1) {
            gnc gncVar2 = cfaVar2.o;
            if (gncVar2 != null && gncVar2.b() && cfaVar2.p) {
                pa7 pa7Var2 = cfaVar2.m;
                String str5 = pa7Var2.k.attachPath;
                TLRPC.Document F0 = pa7Var2.F0();
                if (str5 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(hf4.A(4));
                    sb.append("/");
                    sb.append(F0.id);
                    sb.append(".");
                    if (cfaVar2.o.N) {
                        str3 = "webm";
                    } else {
                        str3 = "mp4";
                    }
                    sb.append(str3);
                    str5 = sb.toString();
                }
                qfaVar.d0(str5, cfaVar2);
                cfaVar2.o.getClass();
                MediaController.z().j0(cfaVar2.m, false, true, false);
                qfaVar.g0(cfaVar2.m);
                return;
            }
            gnc gncVar3 = cfaVar2.o;
            if (gncVar3 != null) {
                TLRPC.InputFile inputFile2 = gncVar3.w;
                i3 = 4;
                if (inputFile2 != null) {
                    TLObject tLObject3 = cfaVar2.c;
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
                    gncVar3.w = null;
                } else if (gncVar3.x != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) cfaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = gncVar3.q;
                    decryptedMessageMedia.key = gncVar3.y;
                    decryptedMessageMedia.iv = gncVar3.z;
                    t5a secretChatHelper = qfaVar.getSecretChatHelper();
                    pa7 pa7Var3 = cfaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, pa7Var3.k, cfaVar2.n, cfaVar2.o.x, cfaVar2.f, pa7Var3);
                    cfaVar2.o.x = null;
                    return;
                }
            } else {
                i3 = 4;
            }
            TLObject tLObject4 = cfaVar2.c;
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
                if ((inputMedia4 instanceof TLRPC.TL_inputMediaPoll) && (d = jp8.d((TLRPC.TL_inputMediaPoll) inputMedia4)) != null) {
                    inputMedia4 = d;
                }
                TLRPC.InputFile inputFile3 = inputMedia4.file;
                if (inputFile3 == null && !(inputMedia4 instanceof TLRPC.TL_inputMediaDocument) && cfaVar2.p) {
                    pa7 pa7Var4 = cfaVar2.m;
                    String str6 = pa7Var4.k.attachPath;
                    TLRPC.Document F02 = pa7Var4.F0();
                    TLRPC.TL_document tL_document = cfaVar2.m.E1;
                    if (tL_document != null) {
                        F02 = tL_document;
                    }
                    if (str6 == null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hf4.A(i3));
                        sb2.append("/");
                        str6 = j07.p(sb2, F02.id, ".mp4");
                    }
                    String str7 = str6;
                    qfaVar.d0(str7, cfaVar2);
                    gnc gncVar4 = cfaVar2.m.r0;
                    if (gncVar4 != null) {
                        if (!gncVar4.O) {
                            if (gncVar4.b()) {
                                qfaVar.getFileLoader().i0(str7, false, false, F02.size, 33554432, false);
                            }
                        }
                        qfaVar.g0(cfaVar2.m);
                        return;
                    }
                    qfaVar.getFileLoader().j0(false, 33554432, str7, false);
                    qfaVar.g0(cfaVar2.m);
                    return;
                }
                TLRPC.InputPhoto inputPhoto = inputMedia4.video_cover;
                if (inputPhoto == null && cfaVar2.j == null && cfaVar2.i != null && cfaVar2.q) {
                    String str8 = hf4.A(i3) + "/" + cfaVar2.i.location.volume_id + "_" + cfaVar2.i.location.local_id + ".jpg";
                    qfaVar.d0(str8, cfaVar2);
                    qfaVar.getFileLoader().j0(false, 16777216, str8, true);
                    qfaVar.g0(cfaVar2.m);
                    return;
                } else if (cfaVar2.k && (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputFile3 != null && cfaVar2.j != null) {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = inputPeer2;
                    inputMedia4.flags &= -65;
                    inputMedia4.video_cover = null;
                    tL_messages_uploadMedia.media = inputMedia4;
                    qfaVar.getConnectionsManager().sendRequest(tL_messages_uploadMedia, new pm3(qfaVar, cfaVar2, inputMedia4.spoiler, inputMedia4.ttl_seconds));
                    return;
                } else if (inputPhoto == null && cfaVar2.j != null && cfaVar2.q) {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia2 = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia2.peer = inputPeer2;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = cfaVar2.j;
                    tL_messages_uploadMedia2.media = tL_inputMediaUploadedPhoto;
                    qfaVar.getConnectionsManager().sendRequest(tL_messages_uploadMedia2, new cea(qfaVar, inputMedia4, cfaVar2, (byte) 1));
                    return;
                } else {
                    pa7 pa7Var5 = cfaVar2.m;
                    if (pa7Var5 != null && (gncVar = pa7Var5.r0) != null && gncVar.N) {
                        str2 = "webp";
                    } else {
                        str2 = "jpg";
                    }
                    String str9 = hf4.A(i3) + "/" + cfaVar2.g.location.volume_id + "_" + cfaVar2.g.location.local_id + "." + str2;
                    qfaVar.d0(str9, cfaVar2);
                    qfaVar.getFileLoader().j0(false, 16777216, str9, true);
                    qfaVar.g0(cfaVar2.m);
                    return;
                }
            }
            pa7 pa7Var6 = cfaVar2.m;
            String str10 = pa7Var6.k.attachPath;
            TLRPC.Document F03 = pa7Var6.F0();
            if (str10 == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hf4.A(i3));
                sb3.append("/");
                str10 = j07.p(sb3, F03.id, ".mp4");
            }
            if (cfaVar2.d != null && F03.dc_id != 0) {
                File file4 = new File(str10);
                if (!file4.exists()) {
                    hf4 fileLoader = qfaVar.getFileLoader();
                    TLRPC.Message message = cfaVar2.m.k;
                    fileLoader.getClass();
                    file4 = hf4.O(message, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message2 = cfaVar2.m.k;
                        String absolutePath = file4.getAbsolutePath();
                        message2.attachPath = absolutePath;
                        cfaVar2.m.y0 = true;
                        str10 = absolutePath;
                    }
                }
                if (file4 == null || (!file4.exists() && cfaVar2.m.F0() != null)) {
                    hf4 fileLoader2 = qfaVar.getFileLoader();
                    TLRPC.Document F04 = cfaVar2.m.F0();
                    fileLoader2.getClass();
                    file4 = hf4.L(F04, null, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message3 = cfaVar2.m.k;
                        String absolutePath2 = file4.getAbsolutePath();
                        message3.attachPath = absolutePath2;
                        cfaVar2.m.y0 = true;
                        str10 = absolutePath2;
                    }
                }
                if (file4 == null || (!file4.exists() && cfaVar2.m.F0() != null)) {
                    hf4 fileLoader3 = qfaVar.getFileLoader();
                    TLRPC.Document F05 = cfaVar2.m.F0();
                    fileLoader3.getClass();
                    file4 = hf4.L(F05, null, true, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message4 = cfaVar2.m.k;
                        String absolutePath3 = file4.getAbsolutePath();
                        message4.attachPath = absolutePath3;
                        cfaVar2.m.y0 = true;
                        str10 = absolutePath3;
                    }
                }
                if (file4 == null || !file4.exists()) {
                    qfaVar.d0(hf4.s(null, F03), cfaVar2);
                    qfaVar.getFileLoader().Z(F03, cfaVar2.K, 3, 0);
                    return;
                }
            }
            String str11 = str10;
            qfaVar.d0(str11, cfaVar2);
            gnc gncVar5 = cfaVar2.m.r0;
            if (gncVar5 != null) {
                if (!gncVar5.O) {
                    if (gncVar5.b()) {
                        qfaVar.getFileLoader().i0(str11, true, false, F03.size, 33554432, false);
                    }
                }
                qfaVar.g0(cfaVar2.m);
            }
            qfaVar.getFileLoader().j0(true, 33554432, str11, false);
            qfaVar.g0(cfaVar2.m);
        } else if (b == 2) {
            String str12 = cfaVar2.l;
            if (str12 != null) {
                qfaVar.d0(str12, cfaVar2);
                vs5.z().I(qfaVar.currentAccount, cfaVar2.l, "gif");
                return;
            }
            TLObject tLObject5 = cfaVar2.c;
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
                    String str13 = cfaVar2.m.k.attachPath;
                    qfaVar.d0(str13, cfaVar2);
                    hf4 fileLoader4 = qfaVar.getFileLoader();
                    if (cfaVar2.c != null) {
                        z4 = false;
                    }
                    fileLoader4.j0(z4, 67108864, str13, false);
                    qfaVar.g0(cfaVar2.m);
                    return;
                } else if (inputMedia3.thumb == null && (photoSize2 = cfaVar2.g) != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    String str14 = hf4.A(4) + "/" + cfaVar2.g.location.volume_id + "_" + cfaVar2.g.location.local_id + ".jpg";
                    qfaVar.d0(str14, cfaVar2);
                    qfaVar.getFileLoader().j0(false, 16777216, str14, true);
                    qfaVar.g0(cfaVar2.m);
                    return;
                } else {
                    return;
                }
            }
            pa7 pa7Var7 = cfaVar2.m;
            String str15 = pa7Var7.k.attachPath;
            TLRPC.Document F06 = pa7Var7.F0();
            if (cfaVar2.d != null && F06.dc_id != 0) {
                File file5 = new File(str15);
                if (!file5.exists()) {
                    hf4 fileLoader5 = qfaVar.getFileLoader();
                    TLRPC.Message message5 = cfaVar2.m.k;
                    fileLoader5.getClass();
                    file5 = hf4.O(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = cfaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        cfaVar2.m.y0 = true;
                        str15 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && cfaVar2.m.F0() != null)) {
                    hf4 fileLoader6 = qfaVar.getFileLoader();
                    TLRPC.Document F07 = cfaVar2.m.F0();
                    fileLoader6.getClass();
                    file5 = hf4.L(F07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = cfaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        cfaVar2.m.y0 = true;
                        str15 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && cfaVar2.m.F0() != null)) {
                    hf4 fileLoader7 = qfaVar.getFileLoader();
                    TLRPC.Document F08 = cfaVar2.m.F0();
                    fileLoader7.getClass();
                    file5 = hf4.L(F08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = cfaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        cfaVar2.m.y0 = true;
                        str15 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    qfaVar.d0(hf4.s(null, F06), cfaVar2);
                    qfaVar.getFileLoader().Z(F06, cfaVar2.K, 3, 0);
                    return;
                }
            }
            qfaVar.d0(str15, cfaVar2);
            qfaVar.getFileLoader().j0(true, 67108864, str15, false);
            qfaVar.g0(cfaVar2.m);
        } else if (b == 3) {
            String str16 = cfaVar2.m.k.attachPath;
            qfaVar.d0(str16, cfaVar2);
            hf4 fileLoader8 = qfaVar.getFileLoader();
            if (cfaVar2.c == null) {
                z3 = true;
            }
            fileLoader8.j0(z3, 50331648, str16, true);
            qfaVar.g0(cfaVar2.m);
        } else if (b == 4) {
            if (i < 0) {
                z = true;
            } else {
                z = false;
            }
            if (!cfaVar2.p && !cfaVar2.q) {
                if (!cfaVar2.x.isEmpty()) {
                    TLRPC.Message message9 = ((pa7) k10.g(1, cfaVar2.x)).k;
                    if (cfaVar2.G != 0) {
                        z3 = true;
                    }
                    qfaVar.e0(message9, z3);
                }
            } else {
                if (i < 0) {
                    i2 = cfaVar2.x.size() - 1;
                } else {
                    i2 = i;
                }
                pa7 pa7Var8 = (pa7) cfaVar2.x.get(i2);
                TLRPC.Document F09 = pa7Var8.F0();
                if (F09 == null && (pa7.n1(pa7Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) pa7.n1(pa7Var8);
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
                if (F09 == null && (pa7.n1(pa7Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.MessageMedia f = jp8.f((TLRPC.TL_messageMediaPoll) pa7.n1(pa7Var8), ((Integer) cfaVar2.C.get(i2)).intValue());
                    if (f == null) {
                        document = null;
                    } else {
                        document = f.document;
                    }
                    F09 = document;
                }
                if (F09 != null) {
                    gnc gncVar6 = cfaVar2.o;
                    if (gncVar6 != null && gncVar6.b() && cfaVar2.p) {
                        String str17 = pa7Var8.k.attachPath;
                        if (str17 == null) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(hf4.A(4));
                            sb4.append("/");
                            str17 = j07.p(sb4, F09.id, ".mp4");
                        }
                        qfaVar.d0(str17, cfaVar2);
                        cfaVar2.E.put(pa7Var8, str17);
                        cfaVar2.E.put(str17.concat("_i"), pa7Var8);
                        TLRPC.PhotoSize photoSize4 = cfaVar2.g;
                        if (photoSize4 != null && photoSize4.location != null) {
                            cfaVar2.E.put(str17.concat("_t"), cfaVar2.g);
                        }
                        TLRPC.PhotoSize photoSize5 = cfaVar2.i;
                        if (photoSize5 != null && photoSize5.location != null) {
                            cfaVar2.E.put(str17.concat("_ct"), cfaVar2.i);
                        }
                        cfaVar2.o.getClass();
                        MediaController.z().j0(pa7Var8, false, true, false);
                        cfaVar2.m = pa7Var8;
                        qfaVar.g0(pa7Var8);
                    } else {
                        String str18 = pa7Var8.k.attachPath;
                        if (str18 != null) {
                            str = "_i";
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(hf4.A(4));
                            sb5.append("/");
                            str = "_i";
                            str18 = j07.p(sb5, F09.id, ".mp4");
                        }
                        TLObject tLObject6 = cfaVar2.c;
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
                                        inputMedia = jp8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) cfaVar2.C.get(i2)).intValue());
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
                                        inputMedia = jp8.e((TLRPC.TL_inputMediaPoll) inputMedia7, ((Integer) cfaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else {
                                inputMedia = null;
                                inputPeer = null;
                            }
                            if (inputMedia != null && inputMedia.file == null && !(inputMedia instanceof TLRPC.TL_inputMediaDocument) && cfaVar2.p) {
                                qfaVar.d0(str18, cfaVar2);
                                cfaVar2.E.put(pa7Var8, str18);
                                cfaVar2.E.put(str18, inputMedia);
                                cfaVar2.E.put(str18.concat(str), pa7Var8);
                                TLRPC.PhotoSize photoSize6 = cfaVar2.g;
                                if (photoSize6 != null && photoSize6.location != null) {
                                    cfaVar2.E.put(str18.concat("_t"), cfaVar2.g);
                                }
                                TLRPC.PhotoSize photoSize7 = cfaVar2.i;
                                if (photoSize7 != null && photoSize7.location != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(hf4.A(4));
                                    sb6.append("/");
                                    sb6.append(cfaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    String l = op9.l(sb6, cfaVar2.i.location.local_id, ".jpg");
                                    cfaVar2.E.put(str18.concat("_ct"), cfaVar2.i);
                                    cfaVar2.E.put(l.concat("_doc"), str18);
                                }
                                gnc gncVar7 = pa7Var8.r0;
                                if (gncVar7 != null && gncVar7.b()) {
                                    qfaVar.getFileLoader().i0(str18, false, false, F09.size, 33554432, false);
                                } else {
                                    qfaVar.getFileLoader().j0(false, 33554432, str18, false);
                                }
                                qfaVar.g0(pa7Var8);
                            } else {
                                String str19 = str;
                                String str20 = str18;
                                TLRPC.PhotoSize photoSize8 = cfaVar2.i;
                                if (photoSize8 != null) {
                                    photoSize = photoSize8;
                                    if (cfaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(hf4.A(4));
                                        sb7.append("/");
                                        TLRPC.InputMedia inputMedia8 = inputMedia;
                                        sb7.append(cfaVar2.i.location.volume_id);
                                        sb7.append("_");
                                        sb7.append(cfaVar2.i.location.local_id);
                                        sb7.append(".jpg");
                                        String sb8 = sb7.toString();
                                        qfaVar.d0(sb8, cfaVar2);
                                        TLRPC.PhotoSize photoSize9 = cfaVar2.i;
                                        if (photoSize9 != null && photoSize9.location != null) {
                                            StringBuilder sb9 = new StringBuilder();
                                            sb9.append(hf4.A(4));
                                            sb9.append("/");
                                            sb9.append(cfaVar2.i.location.volume_id);
                                            sb9.append("_");
                                            String l2 = op9.l(sb9, cfaVar2.i.location.local_id, ".jpg");
                                            cfaVar2.E.put(str20.concat("_ct"), cfaVar2.i);
                                            cfaVar2.E.put(l2.concat("_doc"), str20);
                                        }
                                        cfaVar2.E.put(sb8.concat("_o"), str20);
                                        cfaVar2.E.put(str20.concat(str19), pa7Var8);
                                        cfaVar2.E.put(pa7Var8, sb8);
                                        cfaVar2.E.put(sb8, inputMedia8);
                                        qfaVar.getFileLoader().j0(false, 16777216, sb8, true);
                                        qfaVar.g0(pa7Var8);
                                    } else {
                                        inputMedia2 = inputMedia;
                                        pa7Var = pa7Var8;
                                    }
                                } else {
                                    inputMedia2 = inputMedia;
                                    pa7Var = pa7Var8;
                                    photoSize = photoSize8;
                                }
                                if (photoSize != null && cfaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (cfaVar2.c instanceof TLRPC.TL_messages_sendMultiMedia) && (arrayList = cfaVar2.D) != null && i2 >= 0 && i2 < arrayList.size() && Boolean.TRUE.equals(cfaVar2.D.get(i2))) {
                                    TLRPC.InputFile inputFile4 = cfaVar2.j;
                                    inputMedia2.flags &= -65;
                                    inputMedia2.video_cover = null;
                                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia3 = new TLRPC.TL_messages_uploadMedia();
                                    tL_messages_uploadMedia3.peer = inputPeer;
                                    tL_messages_uploadMedia3.media = inputMedia2;
                                    cfaVar2 = cfaVar;
                                    qfaVar.getConnectionsManager().sendRequest(tL_messages_uploadMedia3, new nu(qfaVar, inputFile4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, cfaVar, i2, str20));
                                    qfaVar = this;
                                } else if (cfaVar2.i != null && cfaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null) {
                                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia4 = new TLRPC.TL_messages_uploadMedia();
                                    tL_messages_uploadMedia4.peer = inputPeer;
                                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                    tL_inputMediaUploadedPhoto2.file = cfaVar2.j;
                                    tL_messages_uploadMedia4.media = tL_inputMediaUploadedPhoto2;
                                    qfaVar = this;
                                    getConnectionsManager().sendRequest(tL_messages_uploadMedia4, new qo0(qfaVar, inputMedia2, cfaVar2, str20, pa7Var, (byte) 17));
                                } else {
                                    qfaVar = this;
                                    TLRPC.InputMedia inputMedia9 = inputMedia2;
                                    if (cfaVar2.g != null) {
                                        String str21 = hf4.A(4) + "/" + cfaVar2.g.location.volume_id + "_" + cfaVar2.g.location.local_id + ".jpg";
                                        qfaVar.d0(str21, cfaVar2);
                                        cfaVar2.E.put(str21.concat("_o"), str20);
                                        cfaVar2.E.put(pa7Var, str21);
                                        cfaVar2.E.put(str21, inputMedia9);
                                        qfaVar.getFileLoader().j0(false, 16777216, str21, true);
                                        qfaVar.g0(pa7Var);
                                    }
                                }
                            }
                        } else {
                            String str22 = str18;
                            qfaVar.d0(str22, cfaVar2);
                            cfaVar2.E.put(pa7Var8, str22);
                            cfaVar2.E.put(str22, ((TLRPC.TL_messages_sendEncryptedMultiMedia) cfaVar2.d).files.get(i2));
                            cfaVar2.E.put(str22.concat(str), pa7Var8);
                            TLRPC.PhotoSize photoSize10 = cfaVar2.g;
                            if (photoSize10 != null && photoSize10.location != null) {
                                cfaVar2.E.put(str22.concat("_t"), cfaVar2.g);
                            }
                            gnc gncVar8 = pa7Var8.r0;
                            if (gncVar8 != null && gncVar8.b()) {
                                qfaVar.getFileLoader().i0(str22, true, false, F09.size, 33554432, false);
                            } else {
                                qfaVar.getFileLoader().j0(true, 33554432, str22, false);
                            }
                            qfaVar.g0(pa7Var8);
                        }
                    }
                    inputFile = null;
                    cfaVar2.o = null;
                    cfaVar2.g = null;
                    cfaVar2.i = null;
                } else {
                    String str23 = cfaVar2.l;
                    if (str23 != null) {
                        qfaVar.d0(str23, cfaVar2);
                        cfaVar2.E.put(pa7Var8, cfaVar2.l);
                        cfaVar2.E.put(cfaVar2.l, pa7Var8);
                        vs5.z().I(qfaVar.currentAccount, cfaVar2.l, "file");
                        inputFile = null;
                        cfaVar2.l = null;
                    } else {
                        TLObject tLObject7 = cfaVar2.c;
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
                                        tLObject = jp8.e((TLRPC.TL_inputMediaPoll) inputMedia11, ((Integer) cfaVar2.C.get(i2)).intValue());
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
                                        tLObject = jp8.e((TLRPC.TL_inputMediaPoll) inputMedia13, ((Integer) cfaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            tLObject = ((TLRPC.TL_messages_sendEncryptedMultiMedia) cfaVar2.d).files.get(i2);
                        }
                        hf4.H(qfaVar.currentAccount);
                        String file6 = hf4.K(cfaVar2.g).toString();
                        qfaVar.d0(file6, cfaVar2);
                        cfaVar2.E.put(file6, tLObject);
                        cfaVar2.E.put(pa7Var8, file6);
                        hf4 fileLoader9 = qfaVar.getFileLoader();
                        if (cfaVar2.d != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fileLoader9.j0(z2, 16777216, file6, true);
                        qfaVar.g0(pa7Var8);
                        inputFile = null;
                        cfaVar2.g = null;
                    }
                }
                cfaVar2.j = inputFile;
                cfaVar2.p = false;
                cfaVar2.q = false;
            }
            qfaVar.s0(cfaVar2, z);
        } else if (b == 5) {
            String str24 = "stickerset_" + cfaVar2.m.f1();
            TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
            tL_messages_getStickerSet.stickerset = (TLRPC.InputStickerSet) cfaVar2.K;
            qfaVar.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new ov8(qfaVar, cfaVar2, str24, (byte) 10));
            qfaVar.d0(str24, cfaVar2);
        }
    }

    public final void M(TLObject tLObject, pa7 pa7Var, String str, cfa cfaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLObject, pa7Var, str, null, false, cfaVar, obj, hashMap, z);
    }

    public final void N(TLObject tLObject, final pa7 pa7Var, final String str, final cfa cfaVar, final boolean z, final cfa cfaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        cfa x;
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
                getConnectionsManager().sendRequest(tL_messages_uploadMedia, new kea(this, tL_messages_addPollAnswer, tLObject, pa7Var, str, cfaVar, z, cfaVar2, obj, hashMap, z2));
                return;
            }
        }
        int i = 0;
        boolean z3 = false;
        if (!(tLObject2 instanceof TLRPC.TL_messages_editMessage) && z && (x = x(pa7Var.f1(), pa7.B0(pa7Var.k))) != null) {
            if (cfaVar != null) {
                z3 = cfaVar.H;
            }
            ?? obj2 = new Object();
            obj2.a = tLObject2;
            obj2.b = pa7Var;
            obj2.d = str;
            obj2.g = cfaVar2;
            obj2.h = obj;
            obj2.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(obj2);
            if (cfaVar != null && (arrayList = cfaVar.b) != null) {
                x.b.addAll(arrayList);
                return;
            }
            return;
        }
        TLRPC.Message message = pa7Var.k;
        e0(message, z2);
        s5b v = s5b.v(this.currentAccount, false);
        lda ldaVar = new lda(this, tLObject2, pa7Var, str, cfaVar, z, cfaVar2, obj, hashMap, z2, (byte) 1);
        if (pa7Var.k != null) {
            int f1 = pa7Var.f1();
            if (s5b.l(tLObject) > 0 && v.Q.remove(Integer.valueOf(f1))) {
                v.R.put(Integer.valueOf(f1), ldaVar);
                return;
            }
        }
        if (er0.b(this.currentAccount).a(tLObject, Collections.singletonList(pa7Var), new lda(this, tLObject, pa7Var, str, cfaVar, z, cfaVar2, obj, hashMap, z2, (byte) 2))) {
            if (y64.g(this.currentAccount).a(tLObject, Collections.singletonList(pa7Var), new glc() {
                @Override
                public final void a(Object obj3) {
                    boolean z4 = z2;
                    qfa.this.N((TLObject) obj3, pa7Var, str, cfaVar, z, cfaVar2, obj, hashMap, z4);
                }
            })) {
                ConnectionsManager connectionsManager = getConnectionsManager();
                kea keaVar = new kea(this, tLObject, pa7Var, str, cfaVar, z, cfaVar2, obj, hashMap, z2, message);
                v7a v7aVar = new v7a(this, message, (byte) 3);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    i = 128;
                }
                message.reqId = connectionsManager.sendRequest(tLObject, keaVar, v7aVar, i | 68);
                if (cfaVar != null) {
                    cfaVar.d();
                }
            }
        }
    }

    public final void O(final TLObject tLObject, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final cfa cfaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((pa7) arrayList.get(i)).k, z);
        }
        if (!s5b.v(this.currentAccount, false).a(tLObject, arrayList, new Runnable(this) {
            public final qfa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLObject, arrayList, arrayList2, arrayList3, cfaVar, z);
                        return;
                    default:
                        this.b.O(tLObject, arrayList, arrayList2, arrayList3, cfaVar, z);
                        return;
                }
            }
        }) || !er0.b(this.currentAccount).a(tLObject, arrayList, new Runnable(this) {
            public final qfa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLObject, arrayList, arrayList2, arrayList3, cfaVar, z);
                        return;
                    default:
                        this.b.O(tLObject, arrayList, arrayList2, arrayList3, cfaVar, z);
                        return;
                }
            }
        }) || !y64.g(this.currentAccount).a(tLObject, arrayList, new dx8(this, arrayList, arrayList2, arrayList3, cfaVar, z))) {
            return;
        }
        getConnectionsManager().sendRequest(tLObject, new a77(this, arrayList3, tLObject, arrayList, arrayList2, cfaVar, z), (QuickAckDelegate) null, 68);
    }

    public final void P(long j, Uri uri, ArrayList arrayList, x66 x66Var) {
        if (this.E.f(j) != null) {
            x66Var.run(0L);
            return;
        }
        if (gi3.y(j)) {
            long j2 = -j;
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j2));
            if (M0 != null && !M0.megagroup) {
                getMessagesController().R(null, j2, null, new lu(this, uri, arrayList, x66Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new gg7(this, arrayList, j, uri, x66Var, (byte) 14)).start();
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

    public final void b0(pa7 pa7Var, long j, long j2, long j3, bd7 bd7Var) {
        TLRPC.WebPage webPage;
        if (pa7Var != null) {
            TLRPC.Message message = pa7Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty) && !(messageMedia instanceof TLRPC.TL_messageMediaWebPage) && !(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (gi3.B(j)) {
                    TLRPC.Message message2 = pa7Var.k;
                    if (message2.peer_id != null) {
                        TLRPC.MessageMedia messageMedia2 = message2.media;
                        if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                            hashMap = new HashMap();
                            hashMap.put("parentObject", "sent_" + pa7Var.k.peer_id.channel_id + "_" + pa7Var.f1() + "_" + pa7.B0(pa7Var.k) + "_" + pa7Var.D + "_" + pa7Var.T1());
                        }
                    }
                }
                HashMap hashMap2 = hashMap;
                TLRPC.Message message3 = pa7Var.k;
                TLRPC.MessageMedia messageMedia3 = message3.media;
                TLRPC.Photo photo = messageMedia3.photo;
                if (photo instanceof TLRPC.TL_photo) {
                    ofa c = ofa.c(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, pa7Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, pa7Var, null, false, false);
                    c.Q = j2;
                    c.R = j3;
                    c.T = bd7Var;
                    q0(c);
                    return;
                }
                TLRPC.Document document = messageMedia3.document;
                if (document instanceof TLRPC.TL_document) {
                    ofa f = ofa.f((TLRPC.TL_document) document, null, message3.attachPath, j, pa7Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, pa7Var, null, false);
                    f.Q = j2;
                    f.R = j3;
                    f.T = bd7Var;
                    q0(f);
                } else if (!(messageMedia3 instanceof TLRPC.TL_messageMediaVenue) && !(messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                    if (messageMedia3.phone_number != null) {
                        TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                        TLRPC.MessageMedia messageMedia4 = pa7Var.k.media;
                        tL_userContact_old2.phone = messageMedia4.phone_number;
                        tL_userContact_old2.first_name = messageMedia4.first_name;
                        tL_userContact_old2.last_name = messageMedia4.last_name;
                        tL_userContact_old2.id = messageMedia4.user_id;
                        ofa g = ofa.g(tL_userContact_old2, j, pa7Var.C, null, null, null, true, 0, 0);
                        g.R = j3;
                        g.T = bd7Var;
                        g.Q = j2;
                        q0(g);
                    } else if (!gi3.B(j)) {
                        p0(bh4.t(pa7Var), j, true, false, true, 0, 0, null, -1, j2, j3, bd7Var);
                    }
                } else {
                    ofa d = ofa.d(messageMedia3, j, pa7Var.C, null, null, null, true, 0);
                    d.Q = j2;
                    d.R = j3;
                    d.T = bd7Var;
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
                    for (int i = 0; i < pa7Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = pa7Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                ofa b = ofa.b(pa7Var.k.message, j, pa7Var.C, null, webPage, true, arrayList, null, null, true, 0, 0, null, false);
                b.Q = j2;
                b.R = j3;
                b.T = bd7Var;
                q0(b);
            } else if (gi3.B(j)) {
                p0(bh4.t(pa7Var), j, true, false, true, 0, 0, null, -1, j2, j3, bd7Var);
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
            ml7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new jj7(messagesStorage, (byte) 26));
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

    public final void d0(String str, cfa cfaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(cfaVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.didReceivedNotification(int, int, java.lang.Object[]):void");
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
            bm.f3(new qda(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(pa7 pa7Var) {
        ArrayList t = bh4.t(pa7Var);
        if (pa7Var != null && pa7Var.D == 29) {
            cfa cfaVar = null;
            for (Map.Entry entry : this.a.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                for (int i = 0; i < arrayList.size(); i++) {
                    cfa cfaVar2 = (cfa) arrayList.get(i);
                    if (cfaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= cfaVar2.x.size()) {
                                break;
                            } else if (((pa7) cfaVar2.x.get(i2)).f1() == pa7Var.f1()) {
                                cfaVar = cfaVar2;
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (cfaVar == null) {
                    }
                }
            }
            if (cfaVar != null) {
                t.clear();
                t.addAll(cfaVar.x);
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
            if (!z && !z2 && !pa7.d3(message)) {
                long B0 = pa7.B0(message);
                wn6 wn6Var = this.f;
                wn6Var.k(B0, Integer.valueOf(((Integer) wn6Var.g(B0, 0)).intValue() + 1));
                getNotificationCenter().k(dv7.p1, new Object[0]);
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
        pa7 pa7Var;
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
            pa7 pa7Var2 = (pa7) arrayList.get(i8);
            if (pa7Var2.r1) {
                i3 = 1;
            } else {
                i3 = i6;
            }
            long B0 = pa7.B0(pa7Var2.k);
            arrayList4.add(Integer.valueOf(pa7Var2.f1()));
            if (pa7.b4(pa7Var2.k)) {
                i7 = pa7.J1(pa7Var2.k);
            }
            TLRPC.Message h0 = h0(pa7Var2.f1(), pa7Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            s5b v = s5b.v(this.currentAccount, z);
            n5b n5bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (n5bVar != null && n5bVar.b == pa7.B0(pa7Var2.k)) {
                n5b n5bVar2 = v.N;
                int f1 = pa7Var2.f1();
                m5b m5bVar = n5bVar2.p;
                y31 y31Var = n5bVar2.d;
                i4 = i8;
                HashSet hashSet = n5bVar2.k;
                j = B0;
                if (!n5bVar2.n && !n5bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            pa7Var = (pa7) it.next();
                            Iterator it2 = it;
                            if (pa7Var.f1() == f1) {
                                hashSet.remove(pa7Var);
                                break;
                            }
                            it = it2;
                        } else {
                            pa7Var = null;
                            break;
                        }
                    }
                    if (hashSet.isEmpty()) {
                        n5bVar2.n = true;
                        n5bVar2.c.b();
                        v.N = null;
                    } else {
                        n5bVar2.g--;
                        if (pa7Var != null && (message = pa7Var.k) != null) {
                            n5bVar2.h -= message.paid_message_stars;
                        }
                        r5b r5bVar = n5bVar2.f;
                        if (r5bVar != null) {
                            r5bVar.b = 3000L;
                            bm.r(m5bVar);
                            bm.g3(m5bVar, 3000L);
                        }
                        io ioVar = y31Var.b;
                        int i9 = n5bVar2.g;
                        if (i9 == 1) {
                            G = kh6.M0(2131747369, null);
                            i5 = 0;
                        } else {
                            i5 = 0;
                            G = kh6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        ioVar.setText(G);
                        y31Var.c.setText(bm.V2(kh6.H(',', "PaidMessageSentSubtitle", Math.max(i5, (int) n5bVar2.h))));
                        y31Var.a.d();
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
                        cfa cfaVar = (cfa) arrayList6.get(i10);
                        if (cfaVar.e == 4) {
                            pa7 pa7Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 < cfaVar.x.size()) {
                                    pa7Var3 = (pa7) cfaVar.x.get(i11);
                                    if (pa7Var3.f1() == pa7Var2.f1()) {
                                        i0(pa7Var2.f1(), pa7Var2.r1);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    i11 = -1;
                                    break;
                                }
                            }
                            if (i11 >= 0) {
                                cfaVar.x.remove(i11);
                                cfaVar.z.remove(i11);
                                cfaVar.B.remove(i11);
                                if (!cfaVar.y.isEmpty()) {
                                    cfaVar.y.remove(i11);
                                }
                                TLObject tLObject = cfaVar.c;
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
                                                jp8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) cfaVar.C.get(i11)).intValue());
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
                                                jp8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) cfaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) cfaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.z().d(pa7Var2);
                                String str = (String) cfaVar.E.get(pa7Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (cfaVar.x.isEmpty()) {
                                    cfaVar.d();
                                } else {
                                    if (cfaVar.G == pa7Var2.f1()) {
                                        pa7 pa7Var4 = (pa7) k10.g(1, cfaVar.x);
                                        cfaVar.G = pa7Var4.f1();
                                        pa7Var4.k.params.put("final", "1");
                                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                        tL_messages_messages.messages.add(pa7Var4.k);
                                        getMessagesStorage().j1(-2, 0, i3, cfaVar.a, 0L, tL_messages_messages, false);
                                    }
                                    if (!arrayList3.contains(cfaVar)) {
                                        arrayList3.add(cfaVar);
                                    }
                                }
                            }
                        } else if (cfaVar.m.f1() == pa7Var2.f1()) {
                            i0(pa7Var2.f1(), pa7Var2.r1);
                            arrayList6.remove(i10);
                            cfaVar.d();
                            MediaController.z().d(cfaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (cfaVar.d != null) {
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
                vs5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((cfa) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((pa7) arrayList.get(0)).Z2() && ((pa7) arrayList.get(0)).D1 != null) {
            k0((pa7) arrayList.get(0));
        } else if (arrayList.size() != 1 || !((pa7) arrayList.get(0)).Z2() || !((pa7) arrayList.get(0)).T3()) {
            if (!arrayList.isEmpty() && pa7.d5(((pa7) arrayList.get(0)).k)) {
                i2 = 9;
            } else if (!arrayList.isEmpty() && pa7.b4(((pa7) arrayList.get(0)).k)) {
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

    public final void g0(pa7 pa7Var) {
        boolean z;
        if (pa7Var != null && pa7Var.f1() <= 0 && !pa7Var.r1) {
            TLRPC.Message message = pa7Var.k;
            int i = message.id;
            SparseArray sparseArray = this.e;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            sparseArray.put(message.id, message);
            if (!z && !pa7.d3(message)) {
                long B0 = pa7.B0(message);
                wn6 wn6Var = this.h;
                wn6Var.k(B0, Integer.valueOf(((Integer) wn6Var.g(B0, 0)).intValue() + 1));
                getNotificationCenter().k(dv7.p1, new Object[0]);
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
                long B0 = pa7.B0(message2);
                wn6 wn6Var = this.f;
                Integer num = (Integer) wn6Var.f(B0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        wn6Var.l(B0);
                    } else {
                        wn6Var.k(B0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(dv7.p1, new Object[0]);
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
                long B0 = pa7.B0(message);
                wn6 wn6Var = this.h;
                Integer num = (Integer) wn6Var.f(B0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        wn6Var.l(B0);
                    } else {
                        wn6Var.k(B0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(dv7.p1, new Object[0]);
                }
            }
        }
    }

    public final boolean j0(long j, pa7 pa7Var, boolean z) {
        long j2;
        int i = 0;
        if (pa7Var.f1() >= 0) {
            if (pa7Var.Z2()) {
                s(pa7Var, null, null, null, null, null, null, null, true, pa7Var.u2(), pa7Var);
                return false;
            }
        } else {
            TLRPC.Message message = pa7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                if (z) {
                    k(pa7Var, null, false);
                }
            } else {
                boolean z2 = messageAction instanceof TLRPC.TL_messageEncryptedAction;
                int i2 = dv7.r;
                if (z2) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (pa7.B0(message) & 4294967295L)));
                    if (a1 == null) {
                        getMessagesStorage().O0(pa7Var.r1 ? 1 : 0, pa7Var.k);
                        pa7Var.k.send_state = 2;
                        getNotificationCenter().k(dv7.L, Integer.valueOf(pa7Var.f1()));
                        c0(pa7Var.f1());
                        return false;
                    }
                    TLRPC.Message message2 = pa7Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = pa7Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(a1, pa7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(a1, null, pa7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(a1, pa7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(a1, pa7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(a1, null, pa7Var.k);
                        return true;
                    } else {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                            t5a secretChatHelper = getSecretChatHelper();
                            TLRPC.Message message3 = pa7Var.k;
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
                                    pa7 pa7Var2 = new pa7(secretChatHelper.currentAccount, message3, false, false);
                                    pa7Var2.k.send_state = 1;
                                    pa7Var2.X1 = true;
                                    secretChatHelper.getMessagesController().A5(0, message3.dialog_id, bh4.t(pa7Var2));
                                    secretChatHelper.getNotificationCenter().k(i2, new Object[0]);
                                }
                                TLRPC.Message message4 = message3;
                                tL_decryptedMessageService.random_id = message4.random_id;
                                secretChatHelper.j(tL_decryptedMessageService, message4, a1, null, null, null);
                                return true;
                            }
                        } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                            if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                                getSecretChatHelper().y(a1, 0, 0, pa7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                                getSecretChatHelper().s(a1, pa7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                                getSecretChatHelper().p(a1, pa7Var.k, 0L);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                                getSecretChatHelper().x(a1, pa7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                                getSecretChatHelper().q(a1, pa7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                                getSecretChatHelper().v(a1, pa7Var.k);
                            }
                        }
                        return true;
                    }
                }
                if (messageAction instanceof TLRPC.TL_messageActionScreenshotTaken) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(pa7.B0(pa7Var.k)));
                    int O1 = pa7Var.O1();
                    TLRPC.Message message5 = pa7Var.k;
                    if (X1 != null && O1 != 0 && X1.id != getUserConfig().e()) {
                        TLRPC.TL_messages_sendScreenshotNotification tL_messages_sendScreenshotNotification = new TLRPC.TL_messages_sendScreenshotNotification();
                        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                        tL_messages_sendScreenshotNotification.peer = tL_inputPeerUser;
                        tL_inputPeerUser.access_hash = X1.access_hash;
                        tL_inputPeerUser.user_id = X1.id;
                        if (message5 != null) {
                            TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                            tL_inputReplyToMessage.reply_to_msg_id = O1;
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
                            tL_messageReplyHeader.reply_to_msg_id = O1;
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            message5.peer_id = tL_peerUser2;
                            tL_peerUser2.user_id = X1.id;
                            message5.date = getConnectionsManager().getCurrentTime();
                            message5.action = new TLRPC.TL_messageActionScreenshotTaken();
                            getUserConfig().u(false);
                        }
                        tL_messages_sendScreenshotNotification.random_id = message5.random_id;
                        pa7 pa7Var3 = new pa7(this.currentAccount, message5, false, true);
                        pa7Var3.k.send_state = 1;
                        pa7Var3.X1 = true;
                        getMessagesController().A5(0, message5.dialog_id, bh4.t(pa7Var3));
                        getNotificationCenter().k(i2, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().l1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(tL_messages_sendScreenshotNotification, pa7Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(pa7Var.f1(), pa7Var);
                }
                long B0 = pa7.B0(pa7Var.k);
                TLRPC.Message message6 = pa7Var.k;
                String str = message6.attachPath;
                TLRPC.ReplyMarkup replyMarkup = message6.reply_markup;
                HashMap<String, String> hashMap = message6.params;
                boolean z3 = !message6.silent;
                if (pa7Var.r1) {
                    i = message6.date;
                }
                ofa c = ofa.c(null, null, null, null, null, null, null, null, null, null, B0, str, null, null, null, true, pa7Var, null, replyMarkup, hashMap, z3, i, 0, 0, null, null, false, false);
                TLRPC.Message message7 = pa7Var.k;
                if (message7 != null) {
                    TLRPC.InputQuickReplyShortcut inputQuickReplyShortcut = message7.quick_reply_shortcut;
                    if (inputQuickReplyShortcut instanceof TLRPC.TL_inputQuickReplyShortcut) {
                        c.M = ((TLRPC.TL_inputQuickReplyShortcut) inputQuickReplyShortcut).shortcut;
                    }
                    c.N = pa7.J1(message7);
                    message7 = pa7Var.k;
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

    public final void k(pa7 pa7Var, TLRPC.Updates updates, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<TLRPC.Update> arrayList;
        if (pa7Var == null) {
            return;
        }
        long B0 = pa7.B0(pa7Var.k);
        long j = pa7Var.k.random_id;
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
                    if ((message2.action instanceof TLRPC.TL_messageActionGramTransfer) && message2.out && gi3.n(message2.peer_id) == B0 && (i == 0 || message2.id == i)) {
                        updates.updates.remove(i3);
                        Utilities.d.b(new fda(this, tL_updateNewMessage, (byte) 2));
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
        int i4 = pa7Var.k.local_id;
        if (i4 >= 0) {
            i4 = pa7Var.f1();
        }
        int i5 = i4;
        if (message == null) {
            if (pa7Var.f1() > 0) {
                c0(i5);
                h0(i5, false);
                return;
            }
            if (!z && i == 0) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.id = i5;
                tL_messageService.dialog_id = B0;
                getMessagesStorage().O0(0, tL_messageService);
                pa7Var.k.send_state = 2;
                pa7Var.M1 = true;
                getNotificationCenter().k(dv7.L, Integer.valueOf(i5));
            } else {
                ml7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new uj7(messagesStorage, j, B0, Integer.valueOf(i5), i5, pa7Var.k.date));
                pa7Var.k.send_state = 0;
                pa7Var.M1 = true;
                getNotificationCenter().k(dv7.I, Integer.valueOf(i5));
            }
            c0(i5);
            h0(i5, false);
            return;
        }
        message.dialog_id = B0;
        message.local_id = 0;
        message.send_state = 0;
        Integer num = (Integer) getMessagesController().S.get(Long.valueOf(B0));
        if (num == null) {
            num = Integer.valueOf(getMessagesStorage().U(B0, true));
            getMessagesController().S.put(Long.valueOf(B0), num);
        }
        if (num.intValue() >= message.id) {
            z2 = false;
        }
        message.unread = z2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(message);
        getMessagesStorage().a.b(new hg7(this, j, B0, i5, message, arrayList3, pa7Var));
    }

    public final void k0(pa7 pa7Var) {
        pa7Var.q1 = true;
        TLRPC.Message message = pa7Var.k;
        message.media = pa7Var.D1;
        message.message = pa7Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = pa7Var.F1;
        message.entities = arrayList;
        message.attachPath = pa7Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        pa7Var.D1 = null;
        pa7Var.C1 = null;
        pa7Var.F1 = null;
        pa7Var.G1 = null;
        pa7Var.r0 = null;
        pa7Var.D = -1;
        pa7Var.M5();
        pa7Var.z = null;
        if (pa7Var.D != 0) {
            pa7Var.k0();
        } else {
            pa7Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(pa7Var.k);
        getMessagesStorage().l1(arrayList2, false, true, false, 0, false, pa7Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(dv7.o0, Long.valueOf(pa7.B0(pa7Var.k)), bh4.t(pa7Var));
    }

    public final void m0(boolean z, pa7 pa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, kw1 kw1Var) {
        boolean z2;
        int i;
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (pa7Var != null && keyboardButtonProto != null && kw1Var != null) {
            if (rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                i = 3;
                z2 = false;
            } else if (rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                z2 = false;
                i = 1;
            } else {
                z2 = z;
                if (rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    i = 2;
                } else {
                    i = 0;
                }
            }
            String str = pa7.B0(pa7Var.k) + "_" + pa7Var.f1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
            this.r.put(str, Boolean.TRUE);
            HashMap hashMap = this.s;
            List list = (List) hashMap.get(pa7.B0(pa7Var.k) + "_" + pa7Var.f1());
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                hashMap.put(pa7.B0(pa7Var.k) + "_" + pa7Var.f1(), arrayList);
                list = arrayList;
            }
            list.add(str);
            TLObject[] tLObjectArr = new TLObject[1];
            kea keaVar = new kea(this, str, list, z2, pa7Var, keyboardButtonProto, kw1Var, twoStepVerificationActivity, tLObjectArr, tL_inputCheckPasswordSRP, z);
            if (z2) {
                getMessagesStorage().N(str, keaVar);
                return;
            }
            TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
            if (tL_inlineButtonTypeUrlAuth != null) {
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.peer = getMessagesController().j1(pa7.B0(pa7Var.k));
                tL_messages_requestUrlAuth.msg_id = pa7Var.f1();
                tL_messages_requestUrlAuth.button_id = tL_inlineButtonTypeUrlAuth.button_id;
                tL_messages_requestUrlAuth.flags |= 2;
                tLObjectArr[0] = tL_messages_requestUrlAuth;
                getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, keaVar, 2);
                return;
            }
            boolean c = rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class);
            TLRPC.Message message = pa7Var.k;
            if (c) {
                if ((message.media.flags & 4) == 0) {
                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                    TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                    tL_inputInvoiceMessage.msg_id = pa7Var.f1();
                    tL_inputInvoiceMessage.peer = getMessagesController().m1(pa7Var.k.peer_id);
                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                    JSONObject u = fy0.u(null, false);
                    if (u != null) {
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                        tL_dataJSON.data = u.toString();
                        tL_payments_getPaymentForm.flags |= 1;
                    }
                    tLObjectArr[0] = tL_payments_getPaymentForm;
                    getConnectionsManager().sendRequest(tL_payments_getPaymentForm, keaVar, 2);
                    return;
                }
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = pa7Var.k.media.receipt_msg_id;
                tL_payments_getPaymentReceipt.peer = getMessagesController().m1(pa7Var.k.peer_id);
                tLObjectArr[0] = tL_payments_getPaymentReceipt;
                getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, keaVar, 2);
            } else if (pa7.d3(message)) {
                TL_ephemeral.TL_getCallbackAnswer tL_getCallbackAnswer = new TL_ephemeral.TL_getCallbackAnswer();
                tL_getCallbackAnswer.peer = getMessagesController().j1(pa7.B0(pa7Var.k));
                tL_getCallbackAnswer.id = pa7Var.Q0();
                tL_getCallbackAnswer.data = keyboardButtonProto.getData();
                getConnectionsManager().sendRequest(tL_getCallbackAnswer, keaVar, 2);
            } else {
                TLRPC.TL_messages_getBotCallbackAnswer tL_messages_getBotCallbackAnswer = new TLRPC.TL_messages_getBotCallbackAnswer();
                tL_messages_getBotCallbackAnswer.peer = getMessagesController().j1(pa7.B0(pa7Var.k));
                tL_messages_getBotCallbackAnswer.msg_id = pa7Var.f1();
                tL_messages_getBotCallbackAnswer.game = rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class);
                TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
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
                getConnectionsManager().sendRequest(tL_messages_getBotCallbackAnswer, keaVar, 2);
            }
        }
    }

    public final void n0(pa7 pa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        if (pa7Var != null && keyboardButtonProto != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(pa7.B0(pa7Var.k));
            sb.append("_");
            sb.append(pa7Var.f1());
            sb.append("_");
            sb.append(Utilities.f(keyboardButtonProto.getData()));
            sb.append("_");
            if (rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                str = "1";
            } else {
                str = "0";
            }
            sb.append(str);
            this.n.put(sb.toString(), pa7Var);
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
            tL_inputReplyToMessage.reply_to_peer_id = xi7.s1(this.currentAccount).m1(tL_messageReplyHeader.reply_to_peer_id);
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
                tL_messages_sendMedia.silent = xi7.s1(i).Z3.getBoolean("silent_" + (-inputPeer.channel_id), false);
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                tL_messages_sendMedia.silent = xi7.s1(i).Z3.getBoolean("silent_" + (-inputPeer.chat_id), false);
            } else {
                tL_messages_sendMedia.silent = xi7.s1(i).Z3.getBoolean("silent_" + inputPeer.user_id, false);
            }
            if (j != 0) {
                D = j;
            } else {
                D = D();
            }
            tL_messages_sendMedia.random_id = D;
            tL_messages_sendMedia.message = "";
            tL_messages_sendMedia.media = tL_inputMediaGame;
            long M = we2.M(getMessagesController().M0(Long.valueOf(inputPeer.chat_id)), getMessagesController().N0(inputPeer.chat_id), false);
            if (M != njc.h(this.currentAccount).e()) {
                tL_messages_sendMedia.send_as = getMessagesController().j1(M);
            }
            long M1 = getMessagesController().M1(gi3.m(inputPeer));
            if (M1 <= 0) {
                M1 = gi3.j(getMessagesController().P2(gi3.m(inputPeer)));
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
                    mf4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j2 = getMessagesStorage().A(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_sendMedia, new fx2(this, j2, (byte) 5));
                }
                j2 = getMessagesStorage().A(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_sendMedia, new fx2(this, j2, (byte) 5));
        }
    }

    public final TLRPC.TL_inputReplyToStory p(TL_stories.StoryItem storyItem) {
        TLRPC.TL_inputReplyToStory tL_inputReplyToStory = new TLRPC.TL_inputReplyToStory();
        tL_inputReplyToStory.story_id = storyItem.id;
        tL_inputReplyToStory.peer = getMessagesController().j1(storyItem.dialogId);
        return tL_inputReplyToStory;
    }

    public final int p0(final java.util.ArrayList r62, long r63, final boolean r65, final boolean r66, final boolean r67, final int r68, final int r69, final defpackage.pa7 r70, final int r71, long r72, final long r74, final defpackage.bd7 r76) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.p0(java.util.ArrayList, long, boolean, boolean, boolean, int, int, pa7, int, long, long, bd7):int");
    }

    public final void q0(defpackage.ofa r107) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.q0(ofa):void");
    }

    public final void r0(pa7 pa7Var, ArrayList arrayList, bd9 bd9Var, boolean z, boolean z2, e eVar, kr1 kr1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (pa7Var != null && eVar != null) {
            TLRPC.TL_messages_sendReaction tL_messages_sendReaction = new TLRPC.TL_messages_sendReaction();
            TLRPC.Message message = pa7Var.k;
            if (message.isThreadMessage && message.fwd_from != null) {
                tL_messages_sendReaction.peer = getMessagesController().j1(pa7Var.a1());
                tL_messages_sendReaction.msg_id = pa7Var.k.fwd_from.saved_from_msg_id;
            } else {
                tL_messages_sendReaction.peer = getMessagesController().j1(pa7.B0(pa7Var.k));
                tL_messages_sendReaction.msg_id = pa7Var.f1();
            }
            tL_messages_sendReaction.add_to_recent = z2;
            if (z2 && bd9Var != null) {
                ArrayList arrayList2 = dy6.d0(this.currentAccount).F1;
                if (bd9Var.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji.emoticon = bd9Var.f;
                    tL_reactionCustomEmoji = tL_reactionEmoji;
                } else {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji2.document_id = bd9Var.g;
                    tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                }
                arrayList2.add(0, tL_reactionCustomEmoji);
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    bd9 bd9Var2 = (bd9) arrayList.get(i);
                    if (bd9Var2.g != 0) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji3.document_id = bd9Var2.g;
                        tL_messages_sendReaction.reaction.add(tL_reactionCustomEmoji3);
                        tL_messages_sendReaction.flags |= 1;
                    } else if (bd9Var2.f != null) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji2.emoticon = bd9Var2.f;
                        tL_messages_sendReaction.reaction.add(tL_reactionEmoji2);
                        tL_messages_sendReaction.flags |= 1;
                    }
                }
            }
            if (z) {
                tL_messages_sendReaction.flags |= 2;
                tL_messages_sendReaction.big = true;
            }
            getConnectionsManager().sendRequest(tL_messages_sendReaction, new qr7(this, kr1Var, (byte) 21));
        }
    }

    public final void s(defpackage.pa7 r31, org.telegram.tgnet.TLRPC.TL_inputPollAnswer r32, org.telegram.tgnet.TLRPC.TL_photo r33, defpackage.gnc r34, org.telegram.tgnet.TLRPC.TL_document r35, java.lang.String r36, org.telegram.tgnet.TLRPC.PhotoSize r37, java.util.HashMap r38, boolean r39, boolean r40, java.lang.Object r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.s(pa7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, org.telegram.tgnet.TLRPC$TL_photo, gnc, org.telegram.tgnet.TLRPC$TL_document, java.lang.String, org.telegram.tgnet.TLRPC$PhotoSize, java.util.HashMap, boolean, boolean, java.lang.Object):void");
    }

    public final void s0(defpackage.cfa r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.s0(cfa, boolean):void");
    }

    public final void t(pa7 pa7Var, e eVar, int i, int i2) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (pa7.d3(pa7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
            tL_editMessage2.id = pa7.S(pa7Var.f1());
            tL_editMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
            tL_editMessage2.welcome = true;
            tL_editMessage = tL_editMessage2;
        } else {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.id = pa7Var.f1();
            tL_editMessage = tL_messages_editMessage;
        }
        tL_editMessage.peer = getMessagesController().j1(pa7.B0(pa7Var.k));
        TLRPC.Message message = pa7Var.k;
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
        getConnectionsManager().sendRequest(tL_editMessage, new ov8(this, eVar, tL_editMessage, (byte) 11));
    }

    public final void t0(TLRPC.Document document, String str, long j, pa7 pa7Var, pa7 pa7Var2, TL_stories.StoryItem storyItem, zv1 zv1Var, la7 la7Var, boolean z, int i, int i2, boolean z2, Object obj, ada adaVar, long j2, long j3, bd7 bd7Var) {
        u0(document, str, j, null, null, pa7Var, pa7Var2, storyItem, zv1Var, la7Var, z, i, i2, z2, obj, adaVar, j2, j3, bd7Var, false);
    }

    public final void u(pa7 pa7Var, TL_iv.RichMessage richMessage, ArrayList arrayList, e eVar, boolean z) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (pa7Var != null && richMessage != null && pa7Var.k != null) {
            if (pa7Var.Z2() && pa7Var.k.reqId != 0) {
                getConnectionsManager().cancelRequest(pa7Var.k.reqId, true);
                pa7Var.k.reqId = 0;
            }
            if (pa7.d3(pa7Var.k)) {
                TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
                tL_editMessage2.id = pa7.S(pa7Var.f1());
                tL_editMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
                tL_editMessage2.welcome = true;
                tL_editMessage = tL_editMessage2;
            } else {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.id = pa7Var.f1();
                tL_editMessage = tL_messages_editMessage;
            }
            TLRPC.TL_messages_editMessage tL_messages_editMessage2 = tL_editMessage;
            tL_messages_editMessage2.peer = getMessagesController().j1(pa7.B0(pa7Var.k));
            tL_messages_editMessage2.rich_message = l0(arrayList, richMessage);
            int i = tL_messages_editMessage2.flags;
            int i2 = 8388608 | i;
            tL_messages_editMessage2.flags = i2;
            if (pa7Var.r1) {
                tL_messages_editMessage2.schedule_date = pa7Var.k.date;
                i2 = 8421376 | i;
                tL_messages_editMessage2.flags = i2;
            }
            TLRPC.Message message = pa7Var.k;
            if ((message.flags & 1073741824) != 0) {
                tL_messages_editMessage2.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
                tL_messages_editMessage2.flags = i2 | 131072;
            }
            message.rich_message = richMessage;
            message.send_state = 3;
            int sendRequest = getConnectionsManager().sendRequest(tL_messages_editMessage2, new fi2(this, z, pa7Var, tL_messages_editMessage2, eVar, (byte) 4));
            TLRPC.Message message2 = pa7Var.k;
            if (message2 != null) {
                message2.reqId = sendRequest;
            }
            getNotificationCenter().k(dv7.o0, Long.valueOf(pa7.B0(pa7Var.k)), bh4.t(pa7Var));
        }
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final gnc gncVar, final pa7 pa7Var, final pa7 pa7Var2, final TL_stories.StoryItem storyItem, final zv1 zv1Var, final la7 la7Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final ada adaVar, final long j2, final long j3, final bd7 bd7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (gi3.B(j)) {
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
                TLRPC.PhotoSize x = hf4.x(document.thumbs, 10, false, null, false);
                if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive) || (x instanceof TLRPC.TL_photoStrippedSize)) {
                    hf4.H(this.currentAccount);
                    File L2 = hf4.L(x, null, true, true);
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
                            mf4.g(e, true);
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
            if (pa7.t3(document2, false)) {
                J.b(new Runnable() {
                    @Override
                    public final void run() {
                        String str2;
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = ws5.b(document3).q(null, null, false);
                        if ("video/mp4".equals(document3.mime_type)) {
                            str2 = ".mp4";
                        } else if ("video/x-matroska".equals(document3.mime_type)) {
                            str2 = ".mkv";
                        } else {
                            str2 = "";
                        }
                        File file = new File(hf4.A(3), bh4.o(q, str2));
                        if (!file.exists()) {
                            file = new File(hf4.A(2), bh4.o(q, str2));
                        }
                        final qfa qfaVar = qfa.this;
                        qfa.v(qfaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {qfa.C(qfaVar.getAccountInstance(), hf4.x(document3.thumbs, 320, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final gnc gncVar2 = gncVar;
                        final pa7 pa7Var3 = pa7Var;
                        final pa7 pa7Var4 = pa7Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final la7 la7Var2 = la7Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final zv1 zv1Var2 = zv1Var;
                        final ada adaVar2 = adaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final bd7 bd7Var2 = bd7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                gnc gncVar3;
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        vs5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                String str3 = null;
                                if (gi3.B(j7)) {
                                    gncVar3 = null;
                                } else {
                                    gncVar3 = gncVar2;
                                }
                                ofa f = ofa.f(tL_document, gncVar3, null, j7, pa7Var3, pa7Var4, null, null, null, null, z4, i4, i5, 0, obj2, la7Var2, false);
                                f.H = storyItem2;
                                f.J = zv1Var2;
                                f.K = adaVar2;
                                f.Q = j5;
                                f.R = j6;
                                f.T = bd7Var2;
                                CharSequence charSequence3 = charSequence2;
                                if (charSequence3 != null) {
                                    str3 = charSequence3.toString();
                                }
                                f.b = str3;
                                f.L = z5;
                                qfa.this.q0(f);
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
            ofa f = ofa.f((TLRPC.TL_document) document2, null, null, j, pa7Var, pa7Var2, null, null, null, hashMap, z, i, i2, 0, obj, la7Var, z2);
            f.H = storyItem;
            f.J = zv1Var;
            f.K = adaVar;
            f.Q = j2;
            f.R = j3;
            f.T = bd7Var;
            f.L = z3;
            q0(f);
        }
    }

    public final int v0(pa7 pa7Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (pa7Var != null) {
            String str = "poll_" + pa7Var.E1();
            if (!this.r.containsKey(str)) {
                TLRPC.TL_messages_sendVote tL_messages_sendVote = new TLRPC.TL_messages_sendVote();
                tL_messages_sendVote.msg_id = pa7Var.f1();
                tL_messages_sendVote.peer = getMessagesController().j1(pa7.B0(pa7Var.k));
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
                return getConnectionsManager().sendRequest(tL_messages_sendVote, new jv0(this, pa7Var, str, runnable, (byte) 21));
            }
        }
        return 0;
    }

    public final cfa x(int i, long j) {
        int i2;
        cfa cfaVar = null;
        int i3 = Integer.MIN_VALUE;
        for (Map.Entry entry : this.a.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                cfa cfaVar2 = (cfa) arrayList.get(i4);
                byte b = cfaVar2.e;
                if ((b == 4 || b == 0) && cfaVar2.a == j) {
                    pa7 pa7Var = cfaVar2.m;
                    if (pa7Var != null) {
                        i2 = pa7Var.f1();
                    } else {
                        ArrayList arrayList2 = cfaVar2.x;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            i2 = ((pa7) k10.g(1, cfaVar2.x)).f1();
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 != 0 && i2 > i && cfaVar == null && i3 < i2) {
                        cfaVar = cfaVar2;
                        i3 = i2;
                    }
                }
            }
        }
        return cfaVar;
    }

    public final void y0(defpackage.pa7 r28, org.telegram.tgnet.TLRPC.Message r29, int r30, java.util.List r31, boolean r32, int r33, java.util.HashMap r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfa.y0(pa7, org.telegram.tgnet.TLRPC$Message, int, java.util.List, boolean, int, java.util.HashMap):void");
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = vs5.H(str, uri, bm.a1(z), bm.a1(z), true);
        if (H == null) {
            H = vs5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = vs5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = vs5.X(null, bitmap, Bitmap.CompressFormat.JPEG, bm.a1(z), bm.a1(z), 99, false, 101, 101, false);
        } else {
            X = vs5.X(null, bitmap, Bitmap.CompressFormat.JPEG, bm.a1(z), bm.a1(z), 80, false, 101, 101, false);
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

    public final void z0(cfa cfaVar, TLRPC.InputMedia inputMedia, TLRPC.InputEncryptedFile inputEncryptedFile, String str) {
        int i = dv7.Y1;
        if (inputMedia != null) {
            TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
            tL_messages_uploadMedia.media = inputMedia;
            TLObject tLObject = cfaVar.c;
            if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) tLObject;
                tL_messages_uploadMedia.peer = tL_messages_sendMultiMedia.peer;
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messages_sendMultiMedia.multi_media.size()) {
                        break;
                    } else if (tL_messages_sendMultiMedia.multi_media.get(i2).media == inputMedia) {
                        e0((TLRPC.Message) cfaVar.z.get(i2), cfaVar.H);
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
                                e0((TLRPC.Message) cfaVar.z.get(i3), cfaVar.H);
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
                            int a = jp8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= cfaVar.C.size()) {
                                    break;
                                } else if (((Integer) cfaVar.C.get(i4)).intValue() == a) {
                                    e0((TLRPC.Message) cfaVar.z.get(i4), cfaVar.H);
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
                                e0((TLRPC.Message) cfaVar.z.get(i5), cfaVar.H);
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
                            int a2 = jp8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= cfaVar.C.size()) {
                                    break;
                                } else if (((Integer) cfaVar.C.get(i6)).intValue() == a2) {
                                    e0((TLRPC.Message) cfaVar.z.get(i6), cfaVar.H);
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
            getConnectionsManager().sendRequest(tL_messages_uploadMedia, new cea(this, inputMedia, cfaVar, (byte) 0));
        } else if (inputEncryptedFile != null) {
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) cfaVar.d;
            int i7 = 0;
            while (true) {
                if (i7 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                    break;
                } else if (tL_messages_sendEncryptedMultiMedia.files.get(i7) == inputEncryptedFile) {
                    e0((TLRPC.Message) cfaVar.z.get(i7), cfaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                } else {
                    i7++;
                }
            }
            s0(cfaVar, false);
        }
    }
}
