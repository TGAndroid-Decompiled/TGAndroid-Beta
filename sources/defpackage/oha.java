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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
public final class oha extends ph0 implements ax7 {
    public static final js3 M = new js3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile oha[] O;
    public final sp6 H;
    public final HashMap I;
    public final HashMap J;
    public final qq K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final sp6 f;
    public final sp6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final sp6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new oha[4];
    }

    public oha(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new sp6();
        this.h = new sp6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new sp6();
        this.y = new HashMap();
        this.H = new sp6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new qq(new v87(this, (byte) 24));
        this.L = new HashMap();
        nm.h3(new l8a(this, (byte) 12));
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

    public static oha B(int i) {
        oha ohaVar;
        oha ohaVar2 = O[i];
        if (ohaVar2 == null) {
            synchronized (oha.class) {
                ohaVar = O[i];
                if (ohaVar == null) {
                    oha[] ohaVarArr = O;
                    oha ohaVar3 = new oha(i);
                    ohaVarArr[i] = ohaVar3;
                    ohaVar = ohaVar3;
                }
            }
            return ohaVar;
        }
        return ohaVar2;
    }

    public static String C(j5 j5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        String str;
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF Y1 = pd2.Y1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                pg4.I(j5Var.a);
                File M2 = pg4.M(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(M2);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / Y1.x, options.outHeight / Y1.y);
                if (max < 1.0f) {
                    max = 1.0f;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = (int) max;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                FileInputStream fileInputStream2 = new FileInputStream(M2);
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
        return String.format(locale, str, Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (Y1.x / nm.p)), Integer.valueOf((int) (Y1.y / nm.p)));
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
        CharSequence q1 = nm.q1(charSequence);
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

    public static void J(java.util.ArrayList r86, final long r87, boolean r89, boolean r90, boolean r91, final defpackage.j5 r92, long r93, final defpackage.dc7 r95, final org.telegram.tgnet.TLRPC.TL_inputPollAnswer r96, final defpackage.dc7 r97, final defpackage.dc7 r98, final boolean r99, final int r100, final int r101, final org.telegram.tgnet.tl.TL_stories.StoryItem r102, final defpackage.pv1 r103, final defpackage.zea r104, final long r105, final boolean r107, final long r108, final long r110, final defpackage.ne7 r112, final defpackage.os8 r113, boolean r114, defpackage.nk4 r115, final boolean r116) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.J(java.util.ArrayList, long, boolean, boolean, boolean, j5, long, dc7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, dc7, dc7, boolean, int, int, org.telegram.tgnet.tl.TL_stories$StoryItem, pv1, zea, long, boolean, long, long, ne7, os8, boolean, nk4, boolean):void");
    }

    public static void Q(j5 j5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, dc7 dc7Var, dc7 dc7Var2, pv1 pv1Var, boolean z, int i, int i2, zea zeaVar, long j2, long j3, long j4) {
        if (arrayList != null && !arrayList.isEmpty()) {
            qoc qocVar = new qoc();
            int i3 = 0;
            qocVar.rtl = false;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    qocVar.blocks.add(pageBlock);
                }
            }
            if (!qocVar.blocks.isEmpty()) {
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    qocVar.photos.addAll(arrayList2);
                }
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    qocVar.documents.addAll(arrayList3);
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                ArrayList<TL_iv.PageBlock> arrayList5 = qocVar.blocks;
                int size2 = arrayList5.size();
                while (i3 < size2) {
                    TL_iv.PageBlock pageBlock2 = arrayList5.get(i3);
                    i3++;
                    j(pageBlock2, identityHashMap);
                }
                mha d = mha.d(null, null, null, null, null, null, null, null, null, null, j, null, dc7Var, dc7Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
                d.a0 = qocVar;
                d.b0 = arrayList4;
                d.J = pv1Var;
                d.K = zeaVar;
                d.Q = j2;
                d.T = j3;
                d.S = j4;
                B(j5Var.a).q0(d);
            }
        }
    }

    public static void R(final int i, final long j, final long j2, final long j3, final j5 j5Var, final pv1 pv1Var, final dc7 dc7Var, final dc7 dc7Var2, final zea zeaVar, final ntb ntbVar, final HashMap hashMap, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        mha e;
        d5d d5dVar;
        if (ntbVar != null) {
            btb btbVar = ntbVar.send_message;
            if (btbVar instanceof ctb) {
                new Thread(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.sga.run():void");
                    }
                }).run();
            } else if (btbVar instanceof ltb) {
                if (gj3.B(j)) {
                    for (int i2 = 0; i2 < ntbVar.send_message.entities.size(); i2++) {
                        TLRPC.MessageEntity messageEntity = ntbVar.send_message.entities.get(i2);
                        if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                            d5dVar = new d5d();
                            String str = ntbVar.send_message.message;
                            int i3 = messageEntity.offset;
                            d5dVar.url = str.substring(i3, messageEntity.length + i3);
                            break;
                        }
                    }
                }
                d5dVar = null;
                d5d d5dVar2 = d5dVar;
                btb btbVar2 = ntbVar.send_message;
                mha c = mha.c(btbVar2.message, j, dc7Var, dc7Var2, d5dVar2, !btbVar2.no_webpage, btbVar2.entities, btbVar2.reply_markup, hashMap, z, i, 0, null, false);
                c.K = zeaVar;
                c.J = pv1Var;
                c.S = j2;
                c.T = j3;
                B(j5Var.a).q0(c);
            } else if (btbVar instanceof ktb) {
                qoc qocVar = btbVar.rich_message;
                mha d = mha.d(null, null, null, null, null, null, null, null, null, null, j, null, dc7Var, dc7Var2, null, true, null, null, btbVar.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                d.a0 = qocVar;
                d.K = zeaVar;
                d.J = pv1Var;
                d.S = j2;
                d.T = j3;
                B(j5Var.a).q0(d);
            } else if (btbVar instanceof mtb) {
                mtb mtbVar = (mtb) btbVar;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = mtbVar.width;
                tL_messageMediaWidget.height = mtbVar.height;
                tL_messageMediaWidget.payload = mtbVar.payload;
                tL_messageMediaWidget.public_data = mtbVar.public_data;
                tL_messageMediaWidget.public_data_hash = mtbVar.public_data_hash;
                tL_messageMediaWidget.chat_data = mtbVar.chat_data;
                tL_messageMediaWidget.widget_id = mtbVar.widget_id;
                mha e2 = mha.e(tL_messageMediaWidget, j, dc7Var, dc7Var2, ntbVar.send_message.reply_markup, hashMap, z, i);
                e2.b = mtbVar.message;
                e2.w = mtbVar.entities;
                e2.L = mtbVar.invert_media;
                e2.K = zeaVar;
                e2.J = pv1Var;
                e2.S = j2;
                e2.T = j3;
                B(j5Var.a).q0(e2);
            } else if (btbVar instanceof itb) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                btb btbVar3 = ntbVar.send_message;
                tL_messageMediaVenue.geo = btbVar3.geo;
                tL_messageMediaVenue.address = btbVar3.address;
                tL_messageMediaVenue.title = btbVar3.title;
                tL_messageMediaVenue.provider = btbVar3.provider;
                String str2 = btbVar3.venue_type;
                tL_messageMediaVenue.venue_id = str2;
                tL_messageMediaVenue.venue_type = str2;
                if (str2 == null) {
                    tL_messageMediaVenue.venue_type = "";
                }
                mha e3 = mha.e(tL_messageMediaVenue, j, dc7Var, dc7Var2, btbVar3.reply_markup, hashMap, z, i);
                e3.K = zeaVar;
                e3.J = pv1Var;
                e3.S = j2;
                e3.T = j3;
                B(j5Var.a).q0(e3);
            } else if (btbVar instanceof etb) {
                if (btbVar.period == 0 && btbVar.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    btb btbVar4 = ntbVar.send_message;
                    tL_messageMediaGeo.geo = btbVar4.geo;
                    tL_messageMediaGeo.heading = btbVar4.heading;
                    e = mha.e(tL_messageMediaGeo, j, dc7Var, dc7Var2, btbVar4.reply_markup, hashMap, z, i);
                } else {
                    TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                    btb btbVar5 = ntbVar.send_message;
                    int i4 = btbVar5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    tL_messageMediaGeoLive.period = i4;
                    tL_messageMediaGeoLive.geo = btbVar5.geo;
                    tL_messageMediaGeoLive.heading = btbVar5.heading;
                    tL_messageMediaGeoLive.proximity_notification_radius = btbVar5.proximity_notification_radius;
                    e = mha.e(tL_messageMediaGeoLive, j, dc7Var, dc7Var2, btbVar5.reply_markup, hashMap, z, i);
                }
                e.K = zeaVar;
                e.J = pv1Var;
                e.S = j2;
                e.T = j3;
                B(j5Var.a).q0(e);
            } else if (btbVar instanceof dtb) {
                k2d k2dVar = new k2d();
                btb btbVar6 = ntbVar.send_message;
                k2dVar.phone = btbVar6.phone_number;
                k2dVar.first_name = btbVar6.first_name;
                k2dVar.last_name = btbVar6.last_name;
                ?? tLObject = new TLObject();
                tLObject.text = ntbVar.send_message.vcard;
                tLObject.platform = "";
                tLObject.reason = "";
                k2dVar.restriction_reason.add(tLObject);
                mha b = mha.b(k2dVar, j, dc7Var, dc7Var2, ntbVar.send_message.reply_markup, hashMap, z, i, 0);
                b.K = zeaVar;
                b.J = pv1Var;
                b.S = j2;
                b.T = j3;
                B(j5Var.a).q0(b);
            } else if (btbVar instanceof htb) {
                if (!gj3.B(j)) {
                    htb htbVar = (htb) ntbVar.send_message;
                    TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
                    tL_messageMediaInvoice.shipping_address_requested = htbVar.shipping_address_requested;
                    tL_messageMediaInvoice.test = htbVar.test;
                    tL_messageMediaInvoice.title = htbVar.title;
                    tL_messageMediaInvoice.description = htbVar.description;
                    z4d z4dVar = htbVar.photo;
                    if (z4dVar != null) {
                        tL_messageMediaInvoice.webPhoto = z4dVar;
                        tL_messageMediaInvoice.flags |= 1;
                    }
                    tL_messageMediaInvoice.currency = htbVar.currency;
                    tL_messageMediaInvoice.total_amount = htbVar.total_amount;
                    tL_messageMediaInvoice.start_param = "";
                    mha d2 = mha.d(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, dc7Var, dc7Var2, null, true, null, null, ntbVar.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                    d2.K = zeaVar;
                    d2.J = pv1Var;
                    d2.S = j2;
                    d2.T = j3;
                    B(j5Var.a).q0(d2);
                }
            } else if (btbVar instanceof jtb) {
                d5d d5dVar3 = new d5d();
                d5dVar3.url = ((jtb) btbVar).url;
                btb btbVar7 = ntbVar.send_message;
                mha c2 = mha.c(btbVar7.message, j, dc7Var, dc7Var2, d5dVar3, !btbVar7.no_webpage, btbVar7.entities, btbVar7.reply_markup, hashMap, z, i, 0, null, false);
                c2.K = zeaVar;
                c2.J = pv1Var;
                c2.S = j2;
                c2.T = j3;
                c2.L = ntbVar.send_message.invert_media;
                B(j5Var.a).q0(c2);
            }
        }
    }

    public static void S(j5 j5Var, String str, String str2, Uri uri, String str3, String str4, long j, dc7 dc7Var, dc7 dc7Var2, TL_stories.StoryItem storyItem, pv1 pv1Var, boolean z, nk4 nk4Var, zea zeaVar) {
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
        U(0, j, 0L, 0L, 0L, j5Var, pv1Var, nk4Var, dc7Var, dc7Var2, null, null, null, zeaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    public static int T(defpackage.j5 r40, java.lang.String r41, java.lang.String r42, android.net.Uri r43, java.lang.String r44, final long r45, final defpackage.dc7 r47, final defpackage.dc7 r48, final org.telegram.tgnet.tl.TL_stories.StoryItem r49, final defpackage.pv1 r50, final java.util.ArrayList r51, final defpackage.dc7 r52, long[] r53, boolean r54, java.lang.CharSequence r55, final boolean r56, int r57, java.lang.Integer[] r58, boolean r59, final defpackage.zea r60, final long r61, final boolean r63, final long r64, final long r66, final defpackage.ne7 r68, final defpackage.os8 r69, final int r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.T(j5, java.lang.String, java.lang.String, android.net.Uri, java.lang.String, long, dc7, dc7, org.telegram.tgnet.tl.TL_stories$StoryItem, pv1, java.util.ArrayList, dc7, long[], boolean, java.lang.CharSequence, boolean, int, java.lang.Integer[], boolean, zea, long, boolean, long, long, ne7, os8, int):int");
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final j5 j5Var, final pv1 pv1Var, final nk4 nk4Var, final dc7 dc7Var, final dc7 dc7Var2, final dc7 dc7Var3, final ne7 ne7Var, final os8 os8Var, final zea zeaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            return;
        }
        if (arrayList == null || arrayList2 == null || arrayList.size() == arrayList2.size()) {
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
                    j5 j5Var2;
                    Uri uri;
                    long j6;
                    int i4;
                    String str5;
                    ne7 ne7Var2;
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
                    boolean B = gj3.B(j8);
                    ArrayList arrayList10 = arrayList;
                    String str6 = str;
                    os8 os8Var2 = os8Var;
                    j5 j5Var3 = j5Var;
                    int i7 = i;
                    String str7 = str2;
                    dc7 dc7Var4 = dc7Var;
                    dc7 dc7Var5 = dc7Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str8 = str7;
                    pv1 pv1Var2 = pv1Var;
                    ArrayList arrayList11 = arrayList4;
                    dc7 dc7Var6 = dc7Var3;
                    boolean z8 = z;
                    nk4 nk4Var2 = nk4Var;
                    zea zeaVar2 = zeaVar;
                    nk4 nk4Var3 = nk4Var2;
                    int i8 = i7;
                    long j9 = j2;
                    boolean z9 = z2;
                    String str9 = str6;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    ne7 ne7Var3 = ne7Var;
                    if (arrayList10 != null) {
                        int size = arrayList10.size();
                        int i9 = 0;
                        i2 = 0;
                        int i10 = 0;
                        z3 = true;
                        while (i9 < size) {
                            nk4 nk4Var4 = nk4Var3;
                            if (i9 == 0) {
                                str5 = str9;
                            } else {
                                str5 = null;
                            }
                            boolean z10 = z9;
                            if (!B && size > 1 && i10 % 10 == 0 && os8Var2 == null) {
                                ne7Var2 = ne7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i5 = i8;
                                    oha.y(j5Var3, j13, i5);
                                } else {
                                    i5 = i8;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i10 = 0;
                            } else {
                                ne7Var2 = ne7Var3;
                                j7 = j8;
                                i5 = i8;
                            }
                            int i11 = i10 + 1;
                            long j14 = jArr[0];
                            if ((os8Var2 == null && i11 == 10) || i9 == size - 1) {
                                arrayList8 = arrayList11;
                                z6 = true;
                            } else {
                                arrayList8 = arrayList11;
                                z6 = false;
                            }
                            String str10 = (String) arrayList10.get(i9);
                            ne7 ne7Var4 = ne7Var2;
                            String str11 = (String) arrayList2.get(i9);
                            int i12 = i11;
                            String str12 = str8;
                            if (i9 == 0) {
                                arrayList9 = arrayList8;
                            } else {
                                arrayList9 = null;
                            }
                            String str13 = str9;
                            if (nk4Var4 == null) {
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
                            i2 = oha.T(j5Var3, str10, str11, null, str12, j8, dc7Var4, dc7Var5, storyItem2, pv1Var2, arrayList9, dc7Var6, jArr, z6, str5, z8, i15, numArr, z7, zeaVar2, j10, z10, j11, j12, ne7Var4, os8Var2, i6);
                            j5 j5Var4 = j5Var3;
                            long j17 = jArr[0];
                            i12 = (j14 != j17 || j17 == -1) ? 1 : 1;
                            if (i2 != 0 && z6 && os8Var2 == null && j17 != 0) {
                                oha.y(j5Var4, j17, i15);
                                jArr[0] = 0;
                                i12 = 0;
                            }
                            int i16 = i13 + 1;
                            i8 = i15;
                            j5Var3 = j5Var4;
                            str8 = str12;
                            ne7Var3 = ne7Var4;
                            z3 = false;
                            arrayList10 = arrayList13;
                            arrayList11 = arrayList14;
                            str9 = str13;
                            j10 = j15;
                            nk4Var3 = nk4Var4;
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
                    j5 j5Var5 = j5Var3;
                    ArrayList arrayList15 = arrayList10;
                    ne7 ne7Var5 = ne7Var3;
                    String str14 = str8;
                    ArrayList arrayList16 = arrayList11;
                    nk4 nk4Var5 = nk4Var3;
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
                            if (!B && size2 > 1 && i19 % 10 == 0 && os8Var2 == null) {
                                str4 = str14;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    oha.y(j5Var5, j19, i17);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i19 = 0;
                            } else {
                                str4 = str14;
                                j5 = j8;
                            }
                            int i20 = i19 + 1;
                            long j20 = jArr[0];
                            if ((os8Var2 == null && i20 == 10) || i18 == size2 - 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            Uri uri2 = (Uri) arrayList17.get(i18);
                            if (nk4Var5 == null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z3) {
                                i3 = size2;
                                j5Var2 = j5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = j18;
                            } else {
                                i3 = size2;
                                j5Var2 = j5Var5;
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
                            i2 = oha.T(j5Var2, null, null, uri, str14, j8, dc7Var4, dc7Var5, storyItem2, pv1Var2, arrayList18, dc7Var6, jArr, z4, str3, z8, i22, numArr, z5, zeaVar2, j6, z13, j11, j12, ne7Var5, os8Var2, i4);
                            i17 = i22;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i23 = 1;
                            }
                            if (i2 != 0 && z4 && os8Var2 == null && j21 != 0) {
                                oha.y(j5Var2, j21, i17);
                                jArr[0] = 0;
                                i19 = 0;
                            } else {
                                i19 = i23;
                            }
                            i18 = i21 + 1;
                            j5Var5 = j5Var2;
                            z12 = z13;
                            z3 = false;
                            size2 = i24;
                            arrayList17 = arrayList19;
                        }
                    }
                    j5 j5Var6 = j5Var5;
                    int i25 = i2;
                    if (nk4Var5 != null) {
                        ((ax5) nk4Var5.a).e();
                    }
                    if (i25 != 0) {
                        nm.h3(new yl7(i25, j5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(j5 j5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, dc7 dc7Var, dc7 dc7Var2, boolean z, int i) {
        j5 j5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        String str2 = null;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            j5Var2 = j5Var;
            ArrayList Z = zz6.e0(j5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            j5Var2 = j5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        if (charSequence2 != null) {
            str2 = charSequence2.toString();
        }
        U(i, j, 0L, 0L, 0L, j5Var2, null, null, dc7Var, dc7Var2, null, null, null, null, str2, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final j5 j5Var, final ArrayList arrayList, final long j, final dc7 dc7Var, final dc7 dc7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final boolean z, boolean z2, final dc7 dc7Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final nk4 nk4Var, final zea zeaVar, final long j2, final boolean z5, final long j3, final long j4, final ne7 ne7Var, final os8 os8Var, final boolean z6) {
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
            } else if (((nha) arrayList.get(i3)).h > 0) {
                z7 = false;
                break;
            } else {
                i3++;
            }
        }
        final long j5 = os8Var != null ? os8Var.c : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() {
            @Override
            public final void run() {
                oha.J(arrayList, j, z, z7, z8, j5Var, j5, dc7Var3, tL_inputPollAnswer, dc7Var, dc7Var2, z3, i, i2, storyItem, pv1Var, zeaVar, j2, z5, j3, j4, ne7Var, os8Var, z6, nk4Var, z4);
            }
        });
    }

    public static void X(j5 j5Var, Uri uri, long j, dc7 dc7Var, dc7 dc7Var2, nk4 nk4Var, dc7 dc7Var3, boolean z, int i, zea zeaVar) {
        Y(j5Var, null, null, uri, j, dc7Var, dc7Var2, null, null, null, nk4Var, 0, dc7Var3, null, z, i, false, null, zeaVar, 0L, 0L, 0L, null);
    }

    public static void Y(j5 j5Var, String str, String str2, Uri uri, long j, dc7 dc7Var, dc7 dc7Var2, pv1 pv1Var, ArrayList arrayList, ArrayList arrayList2, nk4 nk4Var, int i, dc7 dc7Var3, ydf ydfVar, boolean z, int i2, boolean z2, CharSequence charSequence, zea zeaVar, long j2, long j3, long j4, ne7 ne7Var) {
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
        obj.k = ydfVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(obj);
        W(j5Var, arrayList3, j, dc7Var, dc7Var2, null, pv1Var, z2, false, dc7Var3, null, z, i2, 0, false, nk4Var, zeaVar, j2, false, j3, j4, ne7Var, null, false);
    }

    public static void Z(j5 j5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        cn7.c0(j5Var.a).a.b(new efa(charSequence, j5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, j5 j5Var, pv1 pv1Var, dc7 dc7Var, dc7 dc7Var2, dc7 dc7Var3, ne7 ne7Var, zea zeaVar, ydf ydfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str != null && str.length() != 0) {
            new Thread(new dga(i, i2, j, j2, j3, j4, j5Var, pv1Var, dc7Var3, dc7Var, dc7Var2, ne7Var, zeaVar, ydfVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
        }
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (nn nnVar : (nn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), nn.class)) {
                if (nnVar.fromEmojiKeyboard) {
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
                        } else if (obj instanceof yjc) {
                            i(((yjc) obj).text);
                            i(((yjc) obj).credit);
                        } else if (obj instanceof List) {
                            for (Object obj2 : (List) obj) {
                                if (obj2 instanceof TL_iv.PageBlock) {
                                    j((TL_iv.PageBlock) obj2, identityHashMap);
                                } else if (obj2 instanceof TL_iv.RichText) {
                                    i((TL_iv.RichText) obj2);
                                } else if ((obj2 instanceof zjc) || (obj2 instanceof ekc)) {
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
                u0c u0cVar = (u0c) arrayList.get(i);
                if (u0cVar instanceof b1c) {
                    TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                    tL_documentAttributeVideo_layer159.flags = u0cVar.flags;
                    tL_documentAttributeVideo_layer159.round_message = u0cVar.round_message;
                    tL_documentAttributeVideo_layer159.supports_streaming = u0cVar.supports_streaming;
                    tL_documentAttributeVideo_layer159.duration = u0cVar.duration;
                    tL_documentAttributeVideo_layer159.w = u0cVar.w;
                    tL_documentAttributeVideo_layer159.h = u0cVar.h;
                    arrayList2.add(tL_documentAttributeVideo_layer159);
                } else {
                    arrayList2.add(u0cVar);
                }
            }
        }
        return arrayList2;
    }

    public static v9c l0(qoc qocVar, ArrayList arrayList) {
        v9c v9cVar = new v9c();
        if (qocVar != null) {
            v9cVar.rtl = qocVar.rtl;
            v9cVar.blocks = new ArrayList<>(qocVar.blocks.size());
            for (int i = 0; i < qocVar.blocks.size(); i++) {
                v9cVar.blocks.add(x0(qocVar.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = qocVar.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                v9cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = qocVar.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    w8c w8cVar = new w8c((byte) 0);
                    w8cVar.id = photo2.id;
                    w8cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    w8cVar.file_reference = bArr;
                    v9cVar.photos.add(w8cVar);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = qocVar.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                v9cVar.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = qocVar.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    z5c z5cVar = new z5c((byte) 0);
                    z5cVar.id = document2.id;
                    z5cVar.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    z5cVar.file_reference = bArr2;
                    v9cVar.documents.add(z5cVar);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                v9cVar.flags |= 16;
                v9cVar.users.addAll(arrayList);
            }
        }
        return v9cVar;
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

    public static ydf n(long j, String str) {
        int i;
        int i2;
        long d;
        float f;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (z21.a) {
                ug4.b("video hasn't avc1 atom");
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
        ydf ydfVar = new ydf();
        ydfVar.a = -1L;
        ydfVar.b = -1L;
        ydfVar.m = B;
        ydfVar.o = str;
        ydfVar.p = j;
        ydfVar.n = i3;
        ydfVar.r = (long) Math.ceil(f2);
        boolean z = true;
        int i4 = iArr[1];
        ydfVar.h = i4;
        ydfVar.k = i4;
        int i5 = iArr[2];
        ydfVar.i = i5;
        ydfVar.l = i5;
        ydfVar.g = iArr[8];
        ydfVar.w = f2 * 1000.0f;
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
        bu3 q = bu3.q(t9f.w0);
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
            if (round == i && Math.max(ydfVar.h, ydfVar.i) <= 1280) {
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
                int i6 = ydfVar.h;
                int i7 = ydfVar.i;
                if (i6 > i7) {
                    f = i6;
                } else {
                    f = i7;
                }
                float f4 = f3 / f;
                ydfVar.k = Math.round((i6 * f4) / 2.0f) << 1;
                ydfVar.l = Math.round((ydfVar.i * f4) / 2.0f) << 1;
            }
            B = MediaController.O(ydfVar.i, ydfVar.h, B, ydfVar.l, ydfVar.k);
        } else {
            z = false;
        }
        if (!z) {
            ydfVar.k = ydfVar.h;
            ydfVar.l = ydfVar.i;
            ydfVar.m = B;
            ydfVar.q = length;
            d = length;
        } else {
            ydfVar.m = B;
            d = zt6.d(f2 / 1000.0f, MediaController.q(ydfVar.k, ydfVar.l, B, false), 8.0f, (float) j2);
            ydfVar.q = d;
        }
        if (d == 0) {
            ydfVar.q = 1L;
        }
        return ydfVar;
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
            rn rnVar = new rn(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = rnVar.q(j, z);
            if (iArr != null) {
                iArr[0] = rnVar.d[2];
            }
            rnVar.u();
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

    public static void v(j5 j5Var, boolean z, TLObject tLObject, String str, Uri uri, long j, boolean z2) {
        int i;
        boolean z3;
        TLRPC.PhotoSize X;
        TLRPC.PhotoSize X2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            TLRPC.PhotoSize y = pg4.y(tL_photo.sizes, 90, false, null, false);
            if (!(y instanceof TLRPC.TL_photoStrippedSize) && !(y instanceof TLRPC.TL_photoPathSize)) {
                pg4.I(j5Var.a);
                z3 = pg4.M(y, null, true, true).exists();
            } else {
                z3 = true;
            }
            TLRPC.PhotoSize y2 = pg4.y(tL_photo.sizes, nm.b1(z2), false, null, false);
            pg4.I(j5Var.a);
            boolean exists = pg4.M(y2, null, false, true).exists();
            if (!z3 || !exists) {
                Bitmap H = zt5.H(str, uri, nm.b1(false), nm.b1(false), true);
                if (H == null) {
                    H = zt5.H(str, uri, 800.0f, 800.0f, true);
                }
                Bitmap bitmap = H;
                if (!exists && (X2 = zt5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(false), nm.b1(false), 80, false, 101, 101, false)) != y2) {
                    tL_photo.sizes.add(0, X2);
                }
                if (!z3 && (X = zt5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
                    tL_photo.sizes.add(0, X);
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        } else if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((dc7.Y4(tL_document) || dc7.a4(tL_document)) && dc7.k3(tL_document)) {
                int i2 = 320;
                TLRPC.PhotoSize y3 = pg4.y(tL_document.thumbs, 320, false, null, false);
                if (!(y3 instanceof TLRPC.TL_photoStrippedSize) && !(y3 instanceof TLRPC.TL_photoPathSize)) {
                    pg4.I(j5Var.a);
                    if (!pg4.M(y3, null, true, true).exists()) {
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
                        ThreadLocal threadLocal = zt5.I;
                        arrayList.set(0, zt5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i3, false, 0, 0, true));
                    }
                }
            }
        }
    }

    public static void w(String str, b1c b1cVar, ydf ydfVar) {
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
                b1cVar.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                b1cVar.h = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
            if (extractMetadata3 != null) {
                b1cVar.duration = Long.parseLong(extractMetadata3) / 1000.0d;
            }
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata4 != null) {
                int intValue = Utilities.A(extractMetadata4).intValue();
                if (ydfVar == null && (intValue == 90 || intValue == 270)) {
                    int i = b1cVar.w;
                    b1cVar.w = b1cVar.h;
                    b1cVar.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            ug4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    b1cVar.duration = create.getDuration() / 1000.0d;
                    b1cVar.w = create.getVideoWidth();
                    b1cVar.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                ug4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    ug4.g(e6, true);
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
                ug4.g(e, true);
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
        x6c x6cVar;
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
            TL_iv.inputPageBlockMap inputpageblockmap = new TL_iv.inputPageBlockMap();
            k3c k3cVar = pageblockmap.geo;
            if (!(k3cVar instanceof l3c)) {
                x6cVar = new x6c((byte) 1);
            } else {
                x6c x6cVar2 = new x6c((byte) 0);
                x6cVar2.lat = k3cVar.lat;
                x6cVar2._long = k3cVar._long;
                int i = k3cVar.accuracy_radius;
                if (i != 0) {
                    x6cVar2.flags |= 1;
                    x6cVar2.accuracy_radius = i;
                }
                x6cVar = x6cVar2;
            }
            inputpageblockmap.geo = x6cVar;
            inputpageblockmap.zoom = pageblockmap.zoom;
            inputpageblockmap.w = pageblockmap.w;
            inputpageblockmap.h = pageblockmap.h;
            inputpageblockmap.caption = pageblockmap.caption;
            return inputpageblockmap;
        }
        return pageBlock;
    }

    public static void y(j5 j5Var, long j, int i) {
        nm.h3(new hz1(j5Var, j, i, (byte) 5));
    }

    public final fha A(long j) {
        return (fha) this.H.f(j);
    }

    public final Boolean E(dc7 dc7Var, gvc gvcVar) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()), Integer.valueOf(gvcVar.id))));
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

    public final void K(aha ahaVar) {
        L(ahaVar, -1);
    }

    public final void L(aha ahaVar, int i) {
        boolean z;
        int i2;
        TLObject tLObject;
        boolean z2;
        g6c g6cVar;
        String str;
        TLRPC.InputMedia inputMedia;
        g8c g8cVar;
        TLRPC.InputMedia inputMedia2;
        dc7 dc7Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.Document document;
        whc whcVar;
        TLRPC.MessageMedia messageMedia;
        TLRPC.InputMedia inputMedia3;
        TLRPC.PhotoSize photoSize2;
        int i3;
        TLRPC.InputMedia inputMedia4;
        g8c g8cVar2;
        String str2;
        ydf ydfVar;
        TLRPC.InputMedia d;
        TLRPC.InputMedia inputMedia5;
        String str3;
        TLRPC.PhotoSize photoSize3;
        oha ohaVar = this;
        aha ahaVar2 = ahaVar;
        byte b = ahaVar2.e;
        boolean z3 = false;
        boolean z4 = true;
        if (b == 0) {
            String str4 = ahaVar2.l;
            if (str4 != null) {
                ohaVar.d0(str4, ahaVar2);
                zt5.z().I(ohaVar.currentAccount, ahaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = ahaVar2.c;
            int i4 = ohaVar.currentAccount;
            if (tLMethod != null) {
                pg4.I(i4);
                String file = pg4.L(ahaVar2.g).toString();
                ohaVar.d0(file, ahaVar2);
                ohaVar.getFileLoader().k0(false, 16777216, file, true);
                ohaVar.g0(ahaVar2.m);
                return;
            }
            pg4.I(i4);
            String file2 = pg4.L(ahaVar2.g).toString();
            if (ahaVar2.d != null && (photoSize3 = ahaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    pg4.I(ohaVar.currentAccount);
                    file2 = pg4.M(ahaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    ohaVar.d0(pg4.t(null, ahaVar2.g), ahaVar2);
                    ohaVar.getFileLoader().Y(au5.f(ahaVar2.g, ahaVar2.h), ahaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            ohaVar.d0(file2, ahaVar2);
            ohaVar.getFileLoader().k0(true, 16777216, file2, true);
            ohaVar.g0(ahaVar2.m);
        } else if (b == 1) {
            ydf ydfVar2 = ahaVar2.o;
            if (ydfVar2 != null && ydfVar2.b() && ahaVar2.p) {
                dc7 dc7Var2 = ahaVar2.m;
                String str5 = dc7Var2.k.attachPath;
                TLRPC.Document I0 = dc7Var2.I0();
                if (str5 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(pg4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    if (ahaVar2.o.O) {
                        str3 = "webm";
                    } else {
                        str3 = "mp4";
                    }
                    sb.append(str3);
                    str5 = sb.toString();
                }
                ohaVar.d0(str5, ahaVar2);
                ahaVar2.o.getClass();
                MediaController.x().e0(ahaVar2.m, false, true, false);
                ohaVar.g0(ahaVar2.m);
                return;
            }
            ydf ydfVar3 = ahaVar2.o;
            if (ydfVar3 != null) {
                g6c g6cVar2 = ydfVar3.x;
                i3 = 4;
                if (g6cVar2 != null) {
                    TLMethod tLMethod2 = ahaVar2.c;
                    if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                        inputMedia5 = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
                    } else if (tLMethod2 instanceof wwd) {
                        inputMedia5 = ((wwd) tLMethod2).media;
                    } else if (tLMethod2 instanceof jyd) {
                        inputMedia5 = ((jyd) tLMethod2).answer.input_media;
                    } else {
                        inputMedia5 = ((xzd) tLMethod2).media;
                    }
                    inputMedia5.file = g6cVar2;
                    ydfVar3.x = null;
                } else if (ydfVar3.y != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) ahaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = ydfVar3.q;
                    decryptedMessageMedia.key = ydfVar3.z;
                    decryptedMessageMedia.iv = ydfVar3.A;
                    t7a secretChatHelper = ohaVar.getSecretChatHelper();
                    dc7 dc7Var3 = ahaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, dc7Var3.k, ahaVar2.n, ahaVar2.o.y, ahaVar2.f, dc7Var3);
                    ahaVar2.o.y = null;
                    return;
                }
            } else {
                i3 = 4;
            }
            TLMethod tLMethod3 = ahaVar2.c;
            if (tLMethod3 != null) {
                if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                    inputMedia4 = tL_messages_sendMedia.media;
                    g8cVar2 = tL_messages_sendMedia.peer;
                } else if (tLMethod3 instanceof wwd) {
                    wwd wwdVar = (wwd) tLMethod3;
                    inputMedia4 = wwdVar.media;
                    g8cVar2 = wwdVar.peer;
                } else if (tLMethod3 instanceof jyd) {
                    jyd jydVar = (jyd) tLMethod3;
                    inputMedia4 = jydVar.answer.input_media;
                    g8cVar2 = jydVar.peer;
                } else {
                    xzd xzdVar = (xzd) tLMethod3;
                    inputMedia4 = xzdVar.media;
                    g8cVar2 = xzdVar.peer;
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    if (!tL_inputMediaPaidMedia.extended_media.isEmpty()) {
                        inputMedia4 = tL_inputMediaPaidMedia.extended_media.get(0);
                    }
                }
                if ((inputMedia4 instanceof TLRPC.TL_inputMediaPoll) && (d = mr8.d((TLRPC.TL_inputMediaPoll) inputMedia4)) != null) {
                    inputMedia4 = d;
                }
                g6c g6cVar3 = inputMedia4.file;
                if (g6cVar3 == null && !(inputMedia4 instanceof TLRPC.TL_inputMediaDocument) && ahaVar2.p) {
                    dc7 dc7Var4 = ahaVar2.m;
                    String str6 = dc7Var4.k.attachPath;
                    TLRPC.Document I02 = dc7Var4.I0();
                    TLRPC.TL_document tL_document = ahaVar2.m.E1;
                    if (tL_document != null) {
                        I02 = tL_document;
                    }
                    if (str6 == null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(pg4.B(i3));
                        sb2.append("/");
                        str6 = zt6.r(sb2, I02.id, ".mp4");
                    }
                    String str7 = str6;
                    ohaVar.d0(str7, ahaVar2);
                    ydf ydfVar4 = ahaVar2.m.r0;
                    if (ydfVar4 != null) {
                        if (!ydfVar4.P) {
                            if (ydfVar4.b()) {
                                ohaVar.getFileLoader().j0(str7, false, false, I02.size, 33554432, false);
                            }
                        }
                        ohaVar.g0(ahaVar2.m);
                        return;
                    }
                    ohaVar.getFileLoader().k0(false, 33554432, str7, false);
                    ohaVar.g0(ahaVar2.m);
                    return;
                }
                v8c v8cVar = inputMedia4.video_cover;
                if (v8cVar == null && ahaVar2.j == null && ahaVar2.i != null && ahaVar2.q) {
                    String str8 = pg4.B(i3) + "/" + ahaVar2.i.location.volume_id + "_" + ahaVar2.i.location.local_id + ".jpg";
                    ohaVar.d0(str8, ahaVar2);
                    ohaVar.getFileLoader().k0(false, 16777216, str8, true);
                    ohaVar.g0(ahaVar2.m);
                    return;
                } else if (ahaVar2.k && (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) && g6cVar3 != null && ahaVar2.j != null) {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.peer = g8cVar2;
                    inputMedia4.flags &= -65;
                    inputMedia4.video_cover = null;
                    tLMethod4.media = inputMedia4;
                    ohaVar.getConnectionsManager().sendRequest(tLMethod4, new mn3(ohaVar, ahaVar2, inputMedia4.spoiler, inputMedia4.ttl_seconds));
                    return;
                } else if (v8cVar == null && ahaVar2.j != null && ahaVar2.q) {
                    ?? tLMethod5 = new TLMethod();
                    tLMethod5.peer = g8cVar2;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = ahaVar2.j;
                    tLMethod5.media = tL_inputMediaUploadedPhoto;
                    ohaVar.getConnectionsManager().sendRequest(tLMethod5, new iga(ohaVar, inputMedia4, ahaVar2, (byte) 0));
                    return;
                } else {
                    dc7 dc7Var5 = ahaVar2.m;
                    if (dc7Var5 != null && (ydfVar = dc7Var5.r0) != null && ydfVar.O) {
                        str2 = "webp";
                    } else {
                        str2 = "jpg";
                    }
                    String str9 = pg4.B(i3) + "/" + ahaVar2.g.location.volume_id + "_" + ahaVar2.g.location.local_id + "." + str2;
                    ohaVar.d0(str9, ahaVar2);
                    ohaVar.getFileLoader().k0(false, 16777216, str9, true);
                    ohaVar.g0(ahaVar2.m);
                    return;
                }
            }
            dc7 dc7Var6 = ahaVar2.m;
            String str10 = dc7Var6.k.attachPath;
            TLRPC.Document I03 = dc7Var6.I0();
            if (str10 == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(pg4.B(i3));
                sb3.append("/");
                str10 = zt6.r(sb3, I03.id, ".mp4");
            }
            if (ahaVar2.d != null && I03.dc_id != 0) {
                File file4 = new File(str10);
                if (!file4.exists()) {
                    pg4 fileLoader = ohaVar.getFileLoader();
                    TLRPC.Message message = ahaVar2.m.k;
                    fileLoader.getClass();
                    file4 = pg4.P(message, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message2 = ahaVar2.m.k;
                        String absolutePath = file4.getAbsolutePath();
                        message2.attachPath = absolutePath;
                        ahaVar2.m.y0 = true;
                        str10 = absolutePath;
                    }
                }
                if (file4 == null || (!file4.exists() && ahaVar2.m.I0() != null)) {
                    pg4 fileLoader2 = ohaVar.getFileLoader();
                    TLRPC.Document I04 = ahaVar2.m.I0();
                    fileLoader2.getClass();
                    file4 = pg4.M(I04, null, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message3 = ahaVar2.m.k;
                        String absolutePath2 = file4.getAbsolutePath();
                        message3.attachPath = absolutePath2;
                        ahaVar2.m.y0 = true;
                        str10 = absolutePath2;
                    }
                }
                if (file4 == null || (!file4.exists() && ahaVar2.m.I0() != null)) {
                    pg4 fileLoader3 = ohaVar.getFileLoader();
                    TLRPC.Document I05 = ahaVar2.m.I0();
                    fileLoader3.getClass();
                    file4 = pg4.M(I05, null, true, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message4 = ahaVar2.m.k;
                        String absolutePath3 = file4.getAbsolutePath();
                        message4.attachPath = absolutePath3;
                        ahaVar2.m.y0 = true;
                        str10 = absolutePath3;
                    }
                }
                if (file4 == null || !file4.exists()) {
                    ohaVar.d0(pg4.t(null, I03), ahaVar2);
                    ohaVar.getFileLoader().a0(I03, ahaVar2.K, 3, 0);
                    return;
                }
            }
            String str11 = str10;
            ohaVar.d0(str11, ahaVar2);
            ydf ydfVar5 = ahaVar2.m.r0;
            if (ydfVar5 != null) {
                if (!ydfVar5.P) {
                    if (ydfVar5.b()) {
                        ohaVar.getFileLoader().j0(str11, true, false, I03.size, 33554432, false);
                    }
                }
                ohaVar.g0(ahaVar2.m);
            }
            ohaVar.getFileLoader().k0(true, 33554432, str11, false);
            ohaVar.g0(ahaVar2.m);
        } else if (b == 2) {
            String str12 = ahaVar2.l;
            if (str12 != null) {
                ohaVar.d0(str12, ahaVar2);
                zt5.z().I(ohaVar.currentAccount, ahaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod6 = ahaVar2.c;
            if (tLMethod6 != null) {
                if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                    inputMedia3 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                } else if (tLMethod6 instanceof wwd) {
                    inputMedia3 = ((wwd) tLMethod6).media;
                } else if (tLMethod6 instanceof jyd) {
                    inputMedia3 = ((jyd) tLMethod6).answer.input_media;
                } else {
                    inputMedia3 = ((xzd) tLMethod6).media;
                }
                if (inputMedia3.file == null) {
                    String str13 = ahaVar2.m.k.attachPath;
                    ohaVar.d0(str13, ahaVar2);
                    pg4 fileLoader4 = ohaVar.getFileLoader();
                    if (ahaVar2.c != null) {
                        z4 = false;
                    }
                    fileLoader4.k0(z4, 67108864, str13, false);
                    ohaVar.g0(ahaVar2.m);
                    return;
                } else if (inputMedia3.thumb == null && (photoSize2 = ahaVar2.g) != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    String str14 = pg4.B(4) + "/" + ahaVar2.g.location.volume_id + "_" + ahaVar2.g.location.local_id + ".jpg";
                    ohaVar.d0(str14, ahaVar2);
                    ohaVar.getFileLoader().k0(false, 16777216, str14, true);
                    ohaVar.g0(ahaVar2.m);
                    return;
                } else {
                    return;
                }
            }
            dc7 dc7Var7 = ahaVar2.m;
            String str15 = dc7Var7.k.attachPath;
            TLRPC.Document I06 = dc7Var7.I0();
            if (ahaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str15);
                if (!file5.exists()) {
                    pg4 fileLoader5 = ohaVar.getFileLoader();
                    TLRPC.Message message5 = ahaVar2.m.k;
                    fileLoader5.getClass();
                    file5 = pg4.P(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = ahaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        ahaVar2.m.y0 = true;
                        str15 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && ahaVar2.m.I0() != null)) {
                    pg4 fileLoader6 = ohaVar.getFileLoader();
                    TLRPC.Document I07 = ahaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = pg4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = ahaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        ahaVar2.m.y0 = true;
                        str15 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && ahaVar2.m.I0() != null)) {
                    pg4 fileLoader7 = ohaVar.getFileLoader();
                    TLRPC.Document I08 = ahaVar2.m.I0();
                    fileLoader7.getClass();
                    file5 = pg4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = ahaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        ahaVar2.m.y0 = true;
                        str15 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    ohaVar.d0(pg4.t(null, I06), ahaVar2);
                    ohaVar.getFileLoader().a0(I06, ahaVar2.K, 3, 0);
                    return;
                }
            }
            ohaVar.d0(str15, ahaVar2);
            ohaVar.getFileLoader().k0(true, 67108864, str15, false);
            ohaVar.g0(ahaVar2.m);
        } else if (b == 3) {
            String str16 = ahaVar2.m.k.attachPath;
            ohaVar.d0(str16, ahaVar2);
            pg4 fileLoader8 = ohaVar.getFileLoader();
            if (ahaVar2.c == null) {
                z3 = true;
            }
            fileLoader8.k0(z3, 50331648, str16, true);
            ohaVar.g0(ahaVar2.m);
        } else if (b == 4) {
            if (i < 0) {
                z = true;
            } else {
                z = false;
            }
            if (!ahaVar2.p && !ahaVar2.q) {
                if (!ahaVar2.x.isEmpty()) {
                    TLRPC.Message message9 = ((dc7) h50.g(1, ahaVar2.x)).k;
                    if (ahaVar2.G != 0) {
                        z3 = true;
                    }
                    ohaVar.e0(message9, z3);
                }
            } else {
                if (i < 0) {
                    i2 = ahaVar2.x.size() - 1;
                } else {
                    i2 = i;
                }
                dc7 dc7Var8 = (dc7) ahaVar2.x.get(i2);
                TLRPC.Document I09 = dc7Var8.I0();
                if (I09 == null && (dc7.r1(dc7Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) dc7.r1(dc7Var8);
                    if (i2 >= tL_messageMediaPaidMedia.extended_media.size()) {
                        whcVar = null;
                    } else {
                        whcVar = tL_messageMediaPaidMedia.extended_media.get(i2);
                    }
                    if (whcVar instanceof xhc) {
                        messageMedia = ((xhc) whcVar).media;
                    } else {
                        messageMedia = null;
                    }
                    I09 = messageMedia == null ? null : messageMedia.document;
                }
                if (I09 == null && (dc7.r1(dc7Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.MessageMedia f = mr8.f((TLRPC.TL_messageMediaPoll) dc7.r1(dc7Var8), ((Integer) ahaVar2.C.get(i2)).intValue());
                    if (f == null) {
                        document = null;
                    } else {
                        document = f.document;
                    }
                    I09 = document;
                }
                if (I09 != null) {
                    ydf ydfVar6 = ahaVar2.o;
                    if (ydfVar6 != null && ydfVar6.b() && ahaVar2.p) {
                        String str17 = dc7Var8.k.attachPath;
                        if (str17 == null) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(pg4.B(4));
                            sb4.append("/");
                            str17 = zt6.r(sb4, I09.id, ".mp4");
                        }
                        ohaVar.d0(str17, ahaVar2);
                        ahaVar2.E.put(dc7Var8, str17);
                        ahaVar2.E.put(str17.concat("_i"), dc7Var8);
                        TLRPC.PhotoSize photoSize4 = ahaVar2.g;
                        if (photoSize4 != null && photoSize4.location != null) {
                            ahaVar2.E.put(str17.concat("_t"), ahaVar2.g);
                        }
                        TLRPC.PhotoSize photoSize5 = ahaVar2.i;
                        if (photoSize5 != null && photoSize5.location != null) {
                            ahaVar2.E.put(str17.concat("_ct"), ahaVar2.i);
                        }
                        ahaVar2.o.getClass();
                        MediaController.x().e0(dc7Var8, false, true, false);
                        ahaVar2.m = dc7Var8;
                        ohaVar.g0(dc7Var8);
                    } else {
                        String str18 = dc7Var8.k.attachPath;
                        if (str18 != null) {
                            str = "_i";
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(pg4.B(4));
                            sb5.append("/");
                            str = "_i";
                            str18 = zt6.r(sb5, I09.id, ".mp4");
                        }
                        TLMethod tLMethod7 = ahaVar2.c;
                        if (tLMethod7 != null) {
                            if (tLMethod7 instanceof v5e) {
                                v5e v5eVar = (v5e) tLMethod7;
                                g8cVar = v5eVar.peer;
                                inputMedia = v5eVar.multi_media.get(i2).media;
                            } else if (tLMethod7 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod7;
                                g8cVar = tL_messages_sendMedia2.peer;
                                TLRPC.InputMedia inputMedia6 = tL_messages_sendMedia2.media;
                                if (inputMedia6 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia6).extended_media.get(i2);
                                } else {
                                    if (inputMedia6 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = mr8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) ahaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else if (tLMethod7 instanceof wwd) {
                                wwd wwdVar2 = (wwd) tLMethod7;
                                g8cVar = wwdVar2.peer;
                                TLRPC.InputMedia inputMedia7 = wwdVar2.media;
                                if (inputMedia7 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia7).extended_media.get(i2);
                                } else {
                                    if (inputMedia7 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = mr8.e((TLRPC.TL_inputMediaPoll) inputMedia7, ((Integer) ahaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else {
                                inputMedia = null;
                                g8cVar = null;
                            }
                            if (inputMedia != null && inputMedia.file == null && !(inputMedia instanceof TLRPC.TL_inputMediaDocument) && ahaVar2.p) {
                                ohaVar.d0(str18, ahaVar2);
                                ahaVar2.E.put(dc7Var8, str18);
                                ahaVar2.E.put(str18, inputMedia);
                                ahaVar2.E.put(str18.concat(str), dc7Var8);
                                TLRPC.PhotoSize photoSize6 = ahaVar2.g;
                                if (photoSize6 != null && photoSize6.location != null) {
                                    ahaVar2.E.put(str18.concat("_t"), ahaVar2.g);
                                }
                                TLRPC.PhotoSize photoSize7 = ahaVar2.i;
                                if (photoSize7 != null && photoSize7.location != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(pg4.B(4));
                                    sb6.append("/");
                                    sb6.append(ahaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    String k = mob.k(sb6, ahaVar2.i.location.local_id, ".jpg");
                                    ahaVar2.E.put(str18.concat("_ct"), ahaVar2.i);
                                    ahaVar2.E.put(k.concat("_doc"), str18);
                                }
                                ydf ydfVar7 = dc7Var8.r0;
                                if (ydfVar7 != null && ydfVar7.b()) {
                                    ohaVar.getFileLoader().j0(str18, false, false, I09.size, 33554432, false);
                                } else {
                                    ohaVar.getFileLoader().k0(false, 33554432, str18, false);
                                }
                                ohaVar.g0(dc7Var8);
                            } else {
                                String str19 = str;
                                String str20 = str18;
                                TLRPC.PhotoSize photoSize8 = ahaVar2.i;
                                if (photoSize8 != null) {
                                    photoSize = photoSize8;
                                    if (ahaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(pg4.B(4));
                                        sb7.append("/");
                                        TLRPC.InputMedia inputMedia8 = inputMedia;
                                        sb7.append(ahaVar2.i.location.volume_id);
                                        sb7.append("_");
                                        sb7.append(ahaVar2.i.location.local_id);
                                        sb7.append(".jpg");
                                        String sb8 = sb7.toString();
                                        ohaVar.d0(sb8, ahaVar2);
                                        TLRPC.PhotoSize photoSize9 = ahaVar2.i;
                                        if (photoSize9 != null && photoSize9.location != null) {
                                            StringBuilder sb9 = new StringBuilder();
                                            sb9.append(pg4.B(4));
                                            sb9.append("/");
                                            sb9.append(ahaVar2.i.location.volume_id);
                                            sb9.append("_");
                                            String k2 = mob.k(sb9, ahaVar2.i.location.local_id, ".jpg");
                                            ahaVar2.E.put(str20.concat("_ct"), ahaVar2.i);
                                            ahaVar2.E.put(k2.concat("_doc"), str20);
                                        }
                                        ahaVar2.E.put(sb8.concat("_o"), str20);
                                        ahaVar2.E.put(str20.concat(str19), dc7Var8);
                                        ahaVar2.E.put(dc7Var8, sb8);
                                        ahaVar2.E.put(sb8, inputMedia8);
                                        ohaVar.getFileLoader().k0(false, 16777216, sb8, true);
                                        ohaVar.g0(dc7Var8);
                                    } else {
                                        inputMedia2 = inputMedia;
                                        dc7Var = dc7Var8;
                                    }
                                } else {
                                    inputMedia2 = inputMedia;
                                    dc7Var = dc7Var8;
                                    photoSize = photoSize8;
                                }
                                if (photoSize != null && ahaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (ahaVar2.c instanceof v5e) && (arrayList = ahaVar2.D) != null && i2 >= 0 && i2 < arrayList.size() && Boolean.TRUE.equals(ahaVar2.D.get(i2))) {
                                    g6c g6cVar4 = ahaVar2.j;
                                    inputMedia2.flags &= -65;
                                    inputMedia2.video_cover = null;
                                    ?? tLMethod8 = new TLMethod();
                                    tLMethod8.peer = g8cVar;
                                    tLMethod8.media = inputMedia2;
                                    ahaVar2 = ahaVar;
                                    ohaVar.getConnectionsManager().sendRequest(tLMethod8, new av(ohaVar, g6cVar4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, ahaVar, i2, str20));
                                    ohaVar = this;
                                } else if (ahaVar2.i != null && ahaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null) {
                                    ?? tLMethod9 = new TLMethod();
                                    tLMethod9.peer = g8cVar;
                                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                    tL_inputMediaUploadedPhoto2.file = ahaVar2.j;
                                    tLMethod9.media = tL_inputMediaUploadedPhoto2;
                                    ohaVar = this;
                                    getConnectionsManager().sendRequest(tLMethod9, new hp0(ohaVar, inputMedia2, ahaVar2, str20, dc7Var, (byte) 16));
                                } else {
                                    ohaVar = this;
                                    TLRPC.InputMedia inputMedia9 = inputMedia2;
                                    if (ahaVar2.g != null) {
                                        String str21 = pg4.B(4) + "/" + ahaVar2.g.location.volume_id + "_" + ahaVar2.g.location.local_id + ".jpg";
                                        ohaVar.d0(str21, ahaVar2);
                                        ahaVar2.E.put(str21.concat("_o"), str20);
                                        ahaVar2.E.put(dc7Var, str21);
                                        ahaVar2.E.put(str21, inputMedia9);
                                        ohaVar.getFileLoader().k0(false, 16777216, str21, true);
                                        ohaVar.g0(dc7Var);
                                    }
                                }
                            }
                        } else {
                            String str22 = str18;
                            ohaVar.d0(str22, ahaVar2);
                            ahaVar2.E.put(dc7Var8, str22);
                            ahaVar2.E.put(str22, ((TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar2.d).files.get(i2));
                            ahaVar2.E.put(str22.concat(str), dc7Var8);
                            TLRPC.PhotoSize photoSize10 = ahaVar2.g;
                            if (photoSize10 != null && photoSize10.location != null) {
                                ahaVar2.E.put(str22.concat("_t"), ahaVar2.g);
                            }
                            ydf ydfVar8 = dc7Var8.r0;
                            if (ydfVar8 != null && ydfVar8.b()) {
                                ohaVar.getFileLoader().j0(str22, true, false, I09.size, 33554432, false);
                            } else {
                                ohaVar.getFileLoader().k0(true, 33554432, str22, false);
                            }
                            ohaVar.g0(dc7Var8);
                        }
                    }
                    g6cVar = null;
                    ahaVar2.o = null;
                    ahaVar2.g = null;
                    ahaVar2.i = null;
                } else {
                    String str23 = ahaVar2.l;
                    if (str23 != null) {
                        ohaVar.d0(str23, ahaVar2);
                        ahaVar2.E.put(dc7Var8, ahaVar2.l);
                        ahaVar2.E.put(ahaVar2.l, dc7Var8);
                        zt5.z().I(ohaVar.currentAccount, ahaVar2.l, "file");
                        g6cVar = null;
                        ahaVar2.l = null;
                    } else {
                        TLMethod tLMethod10 = ahaVar2.c;
                        if (tLMethod10 instanceof v5e) {
                            tLObject = ((v5e) tLMethod10).multi_media.get(i2).media;
                        } else {
                            if (tLMethod10 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.InputMedia inputMedia10 = ((TLRPC.TL_messages_sendMedia) tLMethod10).media;
                                if (inputMedia10 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia10).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia11 = ((TLRPC.TL_messages_sendMedia) tLMethod10).media;
                                    if (inputMedia11 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = mr8.e((TLRPC.TL_inputMediaPoll) inputMedia11, ((Integer) ahaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            if (tLMethod10 instanceof wwd) {
                                TLRPC.InputMedia inputMedia12 = ((wwd) tLMethod10).media;
                                if (inputMedia12 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia12).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia13 = ((wwd) tLMethod10).media;
                                    if (inputMedia13 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = mr8.e((TLRPC.TL_inputMediaPoll) inputMedia13, ((Integer) ahaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            tLObject = ((TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar2.d).files.get(i2);
                        }
                        pg4.I(ohaVar.currentAccount);
                        String file6 = pg4.L(ahaVar2.g).toString();
                        ohaVar.d0(file6, ahaVar2);
                        ahaVar2.E.put(file6, tLObject);
                        ahaVar2.E.put(dc7Var8, file6);
                        pg4 fileLoader9 = ohaVar.getFileLoader();
                        if (ahaVar2.d != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fileLoader9.k0(z2, 16777216, file6, true);
                        ohaVar.g0(dc7Var8);
                        g6cVar = null;
                        ahaVar2.g = null;
                    }
                }
                ahaVar2.j = g6cVar;
                ahaVar2.p = false;
                ahaVar2.q = false;
            }
            ohaVar.s0(ahaVar2, z);
        } else if (b == 5) {
            String str24 = "stickerset_" + ahaVar2.m.j1();
            ?? tLMethod11 = new TLMethod();
            tLMethod11.stickerset = (oac) ahaVar2.K;
            ohaVar.getConnectionsManager().sendRequest(tLMethod11, new pc8((ax7) ohaVar, (Object) ahaVar2, str24, (byte) 12));
            ohaVar.d0(str24, ahaVar2);
        }
    }

    public final void M(TLMethod tLMethod, dc7 dc7Var, String str, aha ahaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, dc7Var, str, null, false, ahaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final dc7 dc7Var, final String str, final aha ahaVar, final boolean z, final aha ahaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        aha x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof jyd) {
            jyd jydVar = (jyd) tLMethod;
            TLRPC.InputMedia inputMedia = jydVar.answer.input_media;
            if (!(inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) && !(inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto)) {
                tLMethod2 = tLMethod;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.peer = jydVar.peer;
                tLMethod3.media = jydVar.answer.input_media;
                getConnectionsManager().sendRequest(tLMethod3, new aga(this, jydVar, tLMethod, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z2));
                return;
            }
        }
        int i = 0;
        boolean z3 = false;
        if (!(tLMethod2 instanceof xzd) && z && (x = x(dc7Var.j1(), dc7.E0(dc7Var.k))) != null) {
            if (ahaVar != null) {
                z3 = ahaVar.H;
            }
            ?? obj2 = new Object();
            obj2.a = tLMethod2;
            obj2.b = dc7Var;
            obj2.d = str;
            obj2.g = ahaVar2;
            obj2.h = obj;
            obj2.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(obj2);
            if (ahaVar != null && (arrayList = ahaVar.b) != null) {
                x.b.addAll(arrayList);
                return;
            }
            return;
        }
        TLRPC.Message message = dc7Var.k;
        e0(message, z2);
        h7b v = h7b.v(this.currentAccount, false);
        ffa ffaVar = new ffa(this, tLMethod2, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z2, (byte) 1);
        if (dc7Var.k != null) {
            int j1 = dc7Var.j1();
            if (h7b.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(j1))) {
                v.R.put(Integer.valueOf(j1), ffaVar);
                return;
            }
        }
        if (sr0.b(this.currentAccount).a(tLMethod, Collections.singletonList(dc7Var), new ffa(this, tLMethod, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z2, (byte) 2))) {
            if (v74.g(this.currentAccount).a(tLMethod, Collections.singletonList(dc7Var), new ubf() {
                @Override
                public final void a(Object obj3) {
                    boolean z4 = z2;
                    oha.this.N((TLMethod) obj3, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z4);
                }
            })) {
                ConnectionsManager connectionsManager = getConnectionsManager();
                aga agaVar = new aga(this, tLMethod, dc7Var, str, ahaVar, z, ahaVar2, obj, hashMap, z2, message);
                hv9 hv9Var = new hv9(this, message, (byte) 9);
                if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
                    i = 128;
                }
                message.reqId = connectionsManager.sendRequest(tLMethod, agaVar, hv9Var, i | 68);
                if (ahaVar != null) {
                    ahaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final aha ahaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((dc7) arrayList.get(i)).k, z);
        }
        if (!h7b.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) {
            public final oha b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ahaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ahaVar, z);
                        return;
                }
            }
        }) || !sr0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) {
            public final oha b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ahaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ahaVar, z);
                        return;
                }
            }
        }) || !v74.g(this.currentAccount).a(tLMethod, arrayList, new d09(this, arrayList, arrayList2, arrayList3, ahaVar, z))) {
            return;
        }
        getConnectionsManager().sendRequest(tLMethod, new fo6(this, arrayList3, tLMethod, arrayList, arrayList2, ahaVar, z), (QuickAckDelegate) null, 68);
    }

    public final void P(long j, Uri uri, ArrayList arrayList, e86 e86Var) {
        if (this.H.f(j) != null) {
            e86Var.run(0L);
            return;
        }
        if (gj3.y(j)) {
            long j2 = -j;
            bxb O0 = getMessagesController().O0(Long.valueOf(j2));
            if (O0 != null && !O0.megagroup) {
                getMessagesController().R(null, j2, null, new yu(this, uri, arrayList, e86Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new sh7(this, arrayList, j, uri, e86Var, (byte) 14)).start();
    }

    public final void a(b0e b0eVar, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = b0eVar.reply_to;
            if (k9cVar != null) {
                if (k9cVar instanceof m9c) {
                    k9cVar.monoforum_peer_id = n1;
                    k9cVar.flags |= 32;
                    return;
                }
                return;
            }
            k9c k9cVar2 = new k9c();
            b0eVar.reply_to = k9cVar2;
            k9cVar2.monoforum_peer_id = n1;
        }
    }

    public final void b(u5e u5eVar, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = u5eVar.reply_to;
            if (k9cVar != null) {
                if (k9cVar instanceof m9c) {
                    k9cVar.monoforum_peer_id = n1;
                    k9cVar.flags |= 32;
                    return;
                }
                return;
            }
            k9c k9cVar2 = new k9c();
            u5eVar.reply_to = k9cVar2;
            k9cVar2.monoforum_peer_id = n1;
        }
    }

    public final void b0(dc7 dc7Var, long j, long j2, long j3, ne7 ne7Var) {
        d5d d5dVar;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty) && !(messageMedia instanceof TLRPC.TL_messageMediaWebPage) && !(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (gj3.B(j)) {
                    TLRPC.Message message2 = dc7Var.k;
                    if (message2.peer_id != null) {
                        TLRPC.MessageMedia messageMedia2 = message2.media;
                        if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                            hashMap = new HashMap();
                            hashMap.put("parentObject", "sent_" + dc7Var.k.peer_id.channel_id + "_" + dc7Var.j1() + "_" + dc7.E0(dc7Var.k) + "_" + dc7Var.D + "_" + dc7Var.a2());
                        }
                    }
                }
                HashMap hashMap2 = hashMap;
                TLRPC.Message message3 = dc7Var.k;
                TLRPC.MessageMedia messageMedia3 = message3.media;
                TLRPC.Photo photo = messageMedia3.photo;
                if (photo instanceof TLRPC.TL_photo) {
                    mha d = mha.d(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, dc7Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, dc7Var, null, false, false);
                    d.S = j2;
                    d.T = j3;
                    d.V = ne7Var;
                    q0(d);
                    return;
                }
                TLRPC.Document document = messageMedia3.document;
                if (document instanceof TLRPC.TL_document) {
                    mha g = mha.g((TLRPC.TL_document) document, null, message3.attachPath, j, dc7Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, dc7Var, null, false);
                    g.S = j2;
                    g.T = j3;
                    g.V = ne7Var;
                    q0(g);
                } else if (!(messageMedia3 instanceof TLRPC.TL_messageMediaVenue) && !(messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                    if (messageMedia3.phone_number != null) {
                        TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                        TLRPC.MessageMedia messageMedia4 = dc7Var.k.media;
                        tL_userContact_old2.phone = messageMedia4.phone_number;
                        tL_userContact_old2.first_name = messageMedia4.first_name;
                        tL_userContact_old2.last_name = messageMedia4.last_name;
                        tL_userContact_old2.id = messageMedia4.user_id;
                        mha b = mha.b(tL_userContact_old2, j, dc7Var.C, null, null, null, true, 0, 0);
                        b.T = j3;
                        b.V = ne7Var;
                        b.S = j2;
                        q0(b);
                    } else if (!gj3.B(j)) {
                        p0(zt6.t(dc7Var), j, true, false, true, 0, 0, null, -1, j2, j3, ne7Var);
                    }
                } else {
                    mha e = mha.e(messageMedia3, j, dc7Var.C, null, null, null, true, 0);
                    e.S = j2;
                    e.T = j3;
                    e.V = ne7Var;
                    q0(e);
                }
            } else if (message.message != null) {
                if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                    d5dVar = messageMedia.webpage;
                } else {
                    d5dVar = null;
                }
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < dc7Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = dc7Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                mha c = mha.c(dc7Var.k.message, j, dc7Var.C, null, d5dVar, true, arrayList, null, null, true, 0, 0, null, false);
                c.S = j2;
                c.T = j3;
                c.V = ne7Var;
                q0(c);
            } else if (gj3.B(j)) {
                p0(zt6.t(dc7Var), j, true, false, true, 0, 0, null, -1, j2, j3, ne7Var);
            }
        }
    }

    public final void c(v5e v5eVar, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = v5eVar.reply_to;
            if (k9cVar != null) {
                if (k9cVar instanceof m9c) {
                    k9cVar.monoforum_peer_id = n1;
                    k9cVar.flags |= 32;
                    return;
                }
                return;
            }
            k9c k9cVar2 = new k9c();
            v5eVar.reply_to = k9cVar2;
            k9cVar2.monoforum_peer_id = n1;
            v5eVar.flags |= 1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size != 0 && sparseArray.size() == 0) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new rk7(messagesStorage, (byte) 27));
        }
    }

    public final void d(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = tL_messages_sendMedia.reply_to;
            if (k9cVar != null) {
                if (k9cVar instanceof m9c) {
                    k9cVar.monoforum_peer_id = n1;
                    k9cVar.flags |= 32;
                    return;
                }
                return;
            }
            k9c k9cVar2 = new k9c();
            tL_messages_sendMedia.reply_to = k9cVar2;
            k9cVar2.monoforum_peer_id = n1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void d0(String str, aha ahaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(ahaVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            g8c n1 = getMessagesController().n1(j);
            k9c k9cVar = tL_messages_sendMessage.reply_to;
            if (k9cVar != null) {
                if (k9cVar instanceof m9c) {
                    k9cVar.monoforum_peer_id = n1;
                    k9cVar.flags |= 32;
                    return;
                }
                return;
            }
            k9c k9cVar2 = new k9c();
            tL_messages_sendMessage.reply_to = k9cVar2;
            k9cVar2.monoforum_peer_id = n1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void e0(TLRPC.Message message, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            nm.h3(new sfa(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(dc7 dc7Var) {
        ArrayList t = zt6.t(dc7Var);
        if (dc7Var != null && dc7Var.D == 29) {
            aha ahaVar = null;
            for (Map.Entry entry : this.a.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                for (int i = 0; i < arrayList.size(); i++) {
                    aha ahaVar2 = (aha) arrayList.get(i);
                    if (ahaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= ahaVar2.x.size()) {
                                break;
                            } else if (((dc7) ahaVar2.x.get(i2)).j1() == dc7Var.j1()) {
                                ahaVar = ahaVar2;
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (ahaVar == null) {
                    }
                }
            }
            if (ahaVar != null) {
                t.clear();
                t.addAll(ahaVar.x);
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
            if (!z && !z2 && !dc7.q3(message)) {
                long E0 = dc7.E0(message);
                sp6 sp6Var = this.f;
                sp6Var.k(E0, Integer.valueOf(((Integer) sp6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(ex7.p1, new Object[0]);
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
        dc7 dc7Var;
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
            dc7 dc7Var2 = (dc7) arrayList.get(i8);
            if (dc7Var2.r1) {
                i3 = 1;
            } else {
                i3 = i6;
            }
            long E0 = dc7.E0(dc7Var2.k);
            arrayList4.add(Integer.valueOf(dc7Var2.j1()));
            if (dc7.o4(dc7Var2.k)) {
                i7 = dc7.N1(dc7Var2.k);
            }
            TLRPC.Message h0 = h0(dc7Var2.j1(), dc7Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            h7b v = h7b.v(this.currentAccount, z);
            c7b c7bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (c7bVar != null && c7bVar.b == dc7.E0(dc7Var2.k)) {
                c7b c7bVar2 = v.N;
                int j1 = dc7Var2.j1();
                b7b b7bVar = c7bVar2.p;
                i41 i41Var = c7bVar2.d;
                i4 = i8;
                HashSet hashSet = c7bVar2.k;
                j = E0;
                if (!c7bVar2.n && !c7bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            dc7Var = (dc7) it.next();
                            Iterator it2 = it;
                            if (dc7Var.j1() == j1) {
                                hashSet.remove(dc7Var);
                                break;
                            }
                            it = it2;
                        } else {
                            dc7Var = null;
                            break;
                        }
                    }
                    if (hashSet.isEmpty()) {
                        c7bVar2.n = true;
                        c7bVar2.c.b();
                        v.N = null;
                    } else {
                        c7bVar2.g--;
                        if (dc7Var != null && (message = dc7Var.k) != null) {
                            c7bVar2.h -= message.paid_message_stars;
                        }
                        g7b g7bVar = c7bVar2.f;
                        if (g7bVar != null) {
                            g7bVar.b = 3000L;
                            nm.r(b7bVar);
                            nm.i3(b7bVar, 3000L);
                        }
                        vo voVar = i41Var.b;
                        int i9 = c7bVar2.g;
                        if (i9 == 1) {
                            G = fj6.M0(2131747235, null);
                            i5 = 0;
                        } else {
                            i5 = 0;
                            G = fj6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        voVar.setText(G);
                        i41Var.c.setText(nm.X2(fj6.H(',', "PaidMessageSentSubtitle", Math.max(i5, (int) c7bVar2.h))));
                        i41Var.a.d();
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
                        aha ahaVar = (aha) arrayList6.get(i10);
                        if (ahaVar.e == 4) {
                            dc7 dc7Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 < ahaVar.x.size()) {
                                    dc7Var3 = (dc7) ahaVar.x.get(i11);
                                    if (dc7Var3.j1() == dc7Var2.j1()) {
                                        i0(dc7Var2.j1(), dc7Var2.r1);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    i11 = -1;
                                    break;
                                }
                            }
                            if (i11 >= 0) {
                                ahaVar.x.remove(i11);
                                ahaVar.z.remove(i11);
                                ahaVar.B.remove(i11);
                                if (!ahaVar.y.isEmpty()) {
                                    ahaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = ahaVar.c;
                                if (tLMethod instanceof v5e) {
                                    ((v5e) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                                                mr8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) ahaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof wwd) {
                                        TLRPC.InputMedia inputMedia3 = ((wwd) tLMethod).media;
                                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia3).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia4 = ((wwd) tLMethod).media;
                                            if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                mr8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) ahaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(dc7Var2);
                                String str = (String) ahaVar.E.get(dc7Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (ahaVar.x.isEmpty()) {
                                    ahaVar.d();
                                } else {
                                    if (ahaVar.G == dc7Var2.j1()) {
                                        dc7 dc7Var4 = (dc7) h50.g(1, ahaVar.x);
                                        ahaVar.G = dc7Var4.j1();
                                        dc7Var4.k.params.put("final", "1");
                                        kfd kfdVar = new kfd();
                                        kfdVar.messages.add(dc7Var4.k);
                                        getMessagesStorage().n1(-2, 0, i3, ahaVar.a, 0L, kfdVar, false);
                                    }
                                    if (!arrayList3.contains(ahaVar)) {
                                        arrayList3.add(ahaVar);
                                    }
                                }
                            }
                        } else if (ahaVar.m.j1() == dc7Var2.j1()) {
                            i0(dc7Var2.j1(), dc7Var2.r1);
                            arrayList6.remove(i10);
                            ahaVar.d();
                            MediaController.x().c(ahaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (ahaVar.d != null) {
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
                zt5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((aha) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((dc7) arrayList.get(0)).m3() && ((dc7) arrayList.get(0)).D1 != null) {
            k0((dc7) arrayList.get(0));
        } else if (arrayList.size() != 1 || !((dc7) arrayList.get(0)).m3() || !((dc7) arrayList.get(0)).g4()) {
            if (!arrayList.isEmpty() && dc7.r5(((dc7) arrayList.get(0)).k)) {
                i2 = 9;
            } else if (!arrayList.isEmpty() && dc7.o4(((dc7) arrayList.get(0)).k)) {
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

    public final void g0(dc7 dc7Var) {
        boolean z;
        if (dc7Var != null && dc7Var.j1() <= 0 && !dc7Var.r1) {
            TLRPC.Message message = dc7Var.k;
            int i = message.id;
            SparseArray sparseArray = this.e;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            sparseArray.put(message.id, message);
            if (!z && !dc7.q3(message)) {
                long E0 = dc7.E0(message);
                sp6 sp6Var = this.h;
                sp6Var.k(E0, Integer.valueOf(((Integer) sp6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(ex7.p1, new Object[0]);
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
                long E0 = dc7.E0(message2);
                sp6 sp6Var = this.f;
                Integer num = (Integer) sp6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        sp6Var.l(E0);
                    } else {
                        sp6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(ex7.p1, new Object[0]);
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
                long E0 = dc7.E0(message);
                sp6 sp6Var = this.h;
                Integer num = (Integer) sp6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        sp6Var.l(E0);
                    } else {
                        sp6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(ex7.p1, new Object[0]);
                }
            }
        }
    }

    public final boolean j0(long j, dc7 dc7Var, boolean z) {
        long j2;
        int i = 0;
        if (dc7Var.j1() >= 0) {
            if (dc7Var.m3()) {
                s(dc7Var, null, null, null, null, null, null, null, true, dc7Var.E2(), dc7Var);
                return false;
            }
        } else {
            TLRPC.Message message = dc7Var.k;
            aec aecVar = message.action;
            if (aecVar instanceof mfc) {
                if (z) {
                    k(dc7Var, null, false);
                }
            } else {
                boolean z2 = aecVar instanceof TLRPC.TL_messageEncryptedAction;
                int i2 = ex7.r;
                if (z2) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (dc7.E0(message) & 4294967295L)));
                    if (c1 == null) {
                        getMessagesStorage().S0(dc7Var.r1 ? 1 : 0, dc7Var.k);
                        dc7Var.k.send_state = 2;
                        getNotificationCenter().k(ex7.L, Integer.valueOf(dc7Var.j1()));
                        c0(dc7Var.j1());
                        return false;
                    }
                    TLRPC.Message message2 = dc7Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = dc7Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(c1, dc7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(c1, null, dc7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(c1, dc7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(c1, dc7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(c1, null, dc7Var.k);
                        return true;
                    } else {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                            t7a secretChatHelper = getSecretChatHelper();
                            TLRPC.Message message3 = dc7Var.k;
                            secretChatHelper.getClass();
                            if (c1 instanceof TLRPC.TL_encryptedChat) {
                                TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
                                if (message3 != null) {
                                    tL_decryptedMessageService.action = message3.action.encryptedAction;
                                } else {
                                    TLRPC.TL_decryptedMessageActionScreenshotMessages tL_decryptedMessageActionScreenshotMessages = new TLRPC.TL_decryptedMessageActionScreenshotMessages();
                                    tL_decryptedMessageService.action = tL_decryptedMessageActionScreenshotMessages;
                                    tL_decryptedMessageActionScreenshotMessages.random_ids = null;
                                    message3 = secretChatHelper.d(c1, tL_decryptedMessageActionScreenshotMessages);
                                    dc7 dc7Var2 = new dc7(secretChatHelper.currentAccount, message3, false, false);
                                    dc7Var2.k.send_state = 1;
                                    dc7Var2.Y1 = true;
                                    secretChatHelper.getMessagesController().E5(0, message3.dialog_id, zt6.t(dc7Var2));
                                    secretChatHelper.getNotificationCenter().k(i2, new Object[0]);
                                }
                                TLRPC.Message message4 = message3;
                                tL_decryptedMessageService.random_id = message4.random_id;
                                secretChatHelper.j(tL_decryptedMessageService, message4, c1, null, null, null);
                                return true;
                            }
                        } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                            if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                                getSecretChatHelper().y(c1, 0, 0, dc7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                                getSecretChatHelper().s(c1, dc7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                                getSecretChatHelper().p(c1, dc7Var.k, 0L);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                                getSecretChatHelper().x(c1, dc7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                                getSecretChatHelper().q(c1, dc7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                                getSecretChatHelper().v(c1, dc7Var.k);
                            }
                        }
                        return true;
                    }
                }
                if (aecVar instanceof mgc) {
                    k2d b2 = getMessagesController().b2(Long.valueOf(dc7.E0(dc7Var.k)));
                    int S1 = dc7Var.S1();
                    TLRPC.Message message5 = dc7Var.k;
                    if (b2 != null && S1 != 0 && b2.id != getUserConfig().e()) {
                        ?? tLMethod = new TLMethod();
                        ?? tLObject = new TLObject();
                        tLMethod.peer = tLObject;
                        tLObject.access_hash = b2.access_hash;
                        tLObject.user_id = b2.id;
                        if (message5 != null) {
                            k9c k9cVar = new k9c();
                            k9cVar.reply_to_msg_id = S1;
                            tLMethod.reply_to = k9cVar;
                            tLMethod.random_id = message5.random_id;
                        } else {
                            message5 = new TLRPC.TL_messageService();
                            message5.random_id = D();
                            message5.dialog_id = b2.id;
                            message5.unread = true;
                            message5.out = true;
                            int i3 = getUserConfig().i();
                            message5.id = i3;
                            message5.local_id = i3;
                            ?? tLObject2 = new TLObject();
                            message5.from_id = tLObject2;
                            tLObject2.user_id = getUserConfig().e();
                            message5.flags |= 264;
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            message5.reply_to = tL_messageReplyHeader;
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = S1;
                            ?? tLObject3 = new TLObject();
                            message5.peer_id = tLObject3;
                            tLObject3.user_id = b2.id;
                            message5.date = getConnectionsManager().getCurrentTime();
                            message5.action = new aec();
                            getUserConfig().u(false);
                        }
                        tLMethod.random_id = message5.random_id;
                        dc7 dc7Var3 = new dc7(this.currentAccount, message5, false, true);
                        dc7Var3.k.send_state = 1;
                        dc7Var3.Y1 = true;
                        getMessagesController().E5(0, message5.dialog_id, zt6.t(dc7Var3));
                        getNotificationCenter().k(i2, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().p1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(tLMethod, dc7Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(dc7Var.j1(), dc7Var);
                }
                long E0 = dc7.E0(dc7Var.k);
                TLRPC.Message message6 = dc7Var.k;
                String str = message6.attachPath;
                TLRPC.ReplyMarkup replyMarkup = message6.reply_markup;
                HashMap<String, String> hashMap = message6.params;
                boolean z3 = !message6.silent;
                if (dc7Var.r1) {
                    i = message6.date;
                }
                mha d = mha.d(null, null, null, null, null, null, null, null, null, null, E0, str, null, null, null, true, dc7Var, null, replyMarkup, hashMap, z3, i, 0, 0, null, null, false, false);
                TLRPC.Message message7 = dc7Var.k;
                if (message7 != null) {
                    h9c h9cVar = message7.quick_reply_shortcut;
                    if (h9cVar instanceof i9c) {
                        d.O = ((i9c) h9cVar).shortcut;
                    }
                    d.P = dc7.N1(message7);
                    message7 = dc7Var.k;
                    d.S = message7.paid_message_stars;
                }
                if (message7 != null) {
                    j2 = message7.ephemeralReceiverBotId;
                } else {
                    j2 = 0;
                }
                d.Z = j2;
                d.S = j;
                q0(d);
                return true;
            }
        }
        return false;
    }

    public final void k(dc7 dc7Var, y1d y1dVar, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<rvc> arrayList;
        if (dc7Var == null) {
            return;
        }
        long E0 = dc7.E0(dc7Var.k);
        long j = dc7Var.k.random_id;
        boolean z2 = true;
        if (y1dVar != null) {
            ArrayList<rvc> arrayList2 = y1dVar.updates;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    rvc rvcVar = arrayList2.get(i2);
                    i2++;
                    rvc rvcVar2 = rvcVar;
                    if (rvcVar2 instanceof nyc) {
                        nyc nycVar = (nyc) rvcVar2;
                        arrayList = arrayList2;
                        if (nycVar.random_id == j) {
                            i = nycVar.id;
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
            for (int i3 = 0; i3 < y1dVar.updates.size(); i3++) {
                rvc rvcVar3 = y1dVar.updates.get(i3);
                if (rvcVar3 instanceof zyc) {
                    zyc zycVar = (zyc) rvcVar3;
                    message2 = zycVar.message;
                    if ((message2.action instanceof mfc) && message2.out && gj3.n(message2.peer_id) == E0 && (i == 0 || message2.id == i)) {
                        y1dVar.updates.remove(i3);
                        Utilities.d.b(new gfa(this, zycVar, (byte) 2));
                        break;
                    }
                }
            }
            message2 = null;
            if (message2 != null) {
                for (int size2 = y1dVar.updates.size() - 1; size2 >= 0; size2--) {
                    rvc rvcVar4 = y1dVar.updates.get(size2);
                    if ((rvcVar4 instanceof nyc) && ((nyc) rvcVar4).random_id == j) {
                        y1dVar.updates.remove(size2);
                    }
                }
            }
            message = message2;
        } else {
            i = 0;
            message = null;
        }
        int i4 = dc7Var.k.local_id;
        if (i4 >= 0) {
            i4 = dc7Var.j1();
        }
        int i5 = i4;
        if (message == null) {
            if (dc7Var.j1() > 0) {
                c0(i5);
                h0(i5, false);
                return;
            }
            if (!z && i == 0) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.id = i5;
                tL_messageService.dialog_id = E0;
                getMessagesStorage().S0(0, tL_messageService);
                dc7Var.k.send_state = 2;
                dc7Var.M1 = true;
                getNotificationCenter().k(ex7.L, Integer.valueOf(i5));
            } else {
                cn7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new hh7(messagesStorage, j, E0, Integer.valueOf(i5), i5, dc7Var.k.date));
                dc7Var.k.send_state = 0;
                dc7Var.M1 = true;
                getNotificationCenter().k(ex7.I, Integer.valueOf(i5));
            }
            c0(i5);
            h0(i5, false);
            return;
        }
        message.dialog_id = E0;
        message.local_id = 0;
        message.send_state = 0;
        Integer num = (Integer) getMessagesController().V.get(Long.valueOf(E0));
        if (num == null) {
            num = Integer.valueOf(getMessagesStorage().W(E0, true));
            getMessagesController().V.put(Long.valueOf(E0), num);
        }
        if (num.intValue() >= message.id) {
            z2 = false;
        }
        message.unread = z2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(message);
        getMessagesStorage().a.b(new uh7(this, j, E0, i5, message, arrayList3, dc7Var));
    }

    public final void k0(dc7 dc7Var) {
        dc7Var.q1 = true;
        TLRPC.Message message = dc7Var.k;
        message.media = dc7Var.D1;
        message.message = dc7Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = dc7Var.F1;
        message.entities = arrayList;
        message.attachPath = dc7Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        dc7Var.D1 = null;
        dc7Var.C1 = null;
        dc7Var.F1 = null;
        dc7Var.G1 = null;
        dc7Var.r0 = null;
        dc7Var.D = -1;
        dc7Var.b6();
        dc7Var.z = null;
        if (dc7Var.D != 0) {
            dc7Var.l0();
        } else {
            dc7Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(dc7Var.k);
        getMessagesStorage().p1(arrayList2, false, true, false, 0, false, dc7Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(ex7.o0, Long.valueOf(dc7.E0(dc7Var.k)), zt6.t(dc7Var));
    }

    public final void m0(boolean r18, defpackage.dc7 r19, org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto r20, defpackage.p5c r21, org.telegram.ui.TwoStepVerificationActivity r22, defpackage.yv1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.m0(boolean, dc7, org.telegram.tgnet.tl.TL_keyboard$KeyboardButtonProto, p5c, org.telegram.ui.TwoStepVerificationActivity, yv1):void");
    }

    public final void n0(dc7 dc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        if (dc7Var != null && keyboardButtonProto != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(dc7.E0(dc7Var.k));
            sb.append("_");
            sb.append(dc7Var.j1());
            sb.append("_");
            sb.append(Utilities.f(keyboardButtonProto.getData()));
            sb.append("_");
            if (hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                str = "1";
            } else {
                str = "0";
            }
            sb.append(str);
            this.n.put(sb.toString(), dc7Var);
            this.K.p();
        }
    }

    public final m9c o(TLRPC.TL_messageReplyHeader tL_messageReplyHeader) {
        ?? k9cVar = new k9c();
        k9cVar.reply_to_msg_id = tL_messageReplyHeader.reply_to_msg_id;
        int i = tL_messageReplyHeader.flags;
        if ((i & 2) != 0) {
            k9cVar.flags |= 1;
            k9cVar.top_msg_id = tL_messageReplyHeader.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            k9cVar.flags |= 2;
            k9cVar.reply_to_peer_id = mk7.w1(this.currentAccount).p1(tL_messageReplyHeader.reply_to_peer_id);
        }
        if (tL_messageReplyHeader.quote) {
            ArrayList<TL_iv.RichText> arrayList = tL_messageReplyHeader.quote_rich;
            if (arrayList != null) {
                k9cVar.quote_rich = arrayList;
            } else if ((tL_messageReplyHeader.flags & 64) != 0) {
                k9cVar.flags |= 4;
                k9cVar.quote_text = tL_messageReplyHeader.quote_text;
            }
            if (arrayList == null && (tL_messageReplyHeader.flags & 128) != 0) {
                k9cVar.flags |= 8;
                k9cVar.quote_entities = tL_messageReplyHeader.quote_entities;
            }
            if ((tL_messageReplyHeader.flags & 1024) != 0) {
                k9cVar.flags |= 16;
                k9cVar.quote_offset = tL_messageReplyHeader.quote_offset;
            }
        }
        if ((tL_messageReplyHeader.flags & 2048) != 0) {
            k9cVar.flags |= 64;
            k9cVar.todo_item_id = tL_messageReplyHeader.todo_item_id;
        }
        byte[] bArr = tL_messageReplyHeader.poll_option;
        if (bArr != null) {
            k9cVar.poll_option = bArr;
        }
        return k9cVar;
    }

    public final void o0(g8c g8cVar, TLRPC.TL_inputMediaGame tL_inputMediaGame, long j, long j2) {
        long D;
        NativeByteBuffer nativeByteBuffer;
        if (g8cVar != null && tL_inputMediaGame != null) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
            tL_messages_sendMedia.peer = g8cVar;
            boolean z = g8cVar instanceof i8c;
            int i = this.currentAccount;
            if (z) {
                tL_messages_sendMedia.silent = mk7.w1(i).c4.getBoolean("silent_" + (-g8cVar.channel_id), false);
            } else if (g8cVar instanceof m8c) {
                tL_messages_sendMedia.silent = mk7.w1(i).c4.getBoolean("silent_" + (-g8cVar.chat_id), false);
            } else {
                tL_messages_sendMedia.silent = mk7.w1(i).c4.getBoolean("silent_" + g8cVar.user_id, false);
            }
            if (j != 0) {
                D = j;
            } else {
                D = D();
            }
            tL_messages_sendMedia.random_id = D;
            tL_messages_sendMedia.message = "";
            tL_messages_sendMedia.media = tL_inputMediaGame;
            long M2 = qe2.M(getMessagesController().O0(Long.valueOf(g8cVar.chat_id)), getMessagesController().P0(g8cVar.chat_id), false);
            if (M2 != t9f.h(this.currentAccount).e()) {
                tL_messages_sendMedia.send_as = getMessagesController().n1(M2);
            }
            long Q1 = getMessagesController().Q1(gj3.m(g8cVar));
            if (Q1 <= 0) {
                Q1 = gj3.j(getMessagesController().R2(gj3.m(g8cVar)));
            }
            if (Q1 > 0) {
                tL_messages_sendMedia.flags |= 2097152;
                tL_messages_sendMedia.allow_paid_stars = Q1;
            }
            if (j2 == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(g8cVar.getObjectSize() + tL_inputMediaGame.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                }
                try {
                    nativeByteBuffer.writeInt32(3);
                    nativeByteBuffer.writeInt64(j);
                    g8cVar.serializeToStream(nativeByteBuffer);
                    tL_inputMediaGame.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    ug4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j2 = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_sendMedia, new ww2(this, j2, (byte) 7));
                }
                j2 = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_sendMedia, new ww2(this, j2, (byte) 7));
        }
    }

    public final t9c p(TL_stories.StoryItem storyItem) {
        ?? k9cVar = new k9c();
        k9cVar.story_id = storyItem.id;
        k9cVar.peer = getMessagesController().n1(storyItem.dialogId);
        return k9cVar;
    }

    public final int p0(final java.util.ArrayList r61, long r62, final boolean r64, final boolean r65, final boolean r66, final int r67, final int r68, final defpackage.dc7 r69, final int r70, long r71, final long r73, final defpackage.ne7 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.p0(java.util.ArrayList, long, boolean, boolean, boolean, int, int, dc7, int, long, long, ne7):int");
    }

    public final void q0(defpackage.mha r106) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.q0(mha):void");
    }

    public final void r0(dc7 dc7Var, ArrayList arrayList, af9 af9Var, boolean z, boolean z2, e eVar, jr1 jr1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (dc7Var != null && eVar != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.reaction = new ArrayList<>();
            TLRPC.Message message = dc7Var.k;
            if (message.isThreadMessage && message.fwd_from != null) {
                tLMethod.peer = getMessagesController().n1(dc7Var.d1());
                tLMethod.msg_id = dc7Var.k.fwd_from.saved_from_msg_id;
            } else {
                tLMethod.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
                tLMethod.msg_id = dc7Var.j1();
            }
            tLMethod.add_to_recent = z2;
            if (z2 && af9Var != null) {
                ArrayList arrayList2 = zz6.e0(this.currentAccount).I1;
                if (af9Var.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji.emoticon = af9Var.f;
                    tL_reactionCustomEmoji = tL_reactionEmoji;
                } else {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji2.document_id = af9Var.g;
                    tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                }
                arrayList2.add(0, tL_reactionCustomEmoji);
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    af9 af9Var2 = (af9) arrayList.get(i);
                    if (af9Var2.g != 0) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji3.document_id = af9Var2.g;
                        tLMethod.reaction.add(tL_reactionCustomEmoji3);
                        tLMethod.flags |= 1;
                    } else if (af9Var2.f != null) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji2.emoticon = af9Var2.f;
                        tLMethod.reaction.add(tL_reactionEmoji2);
                        tLMethod.flags |= 1;
                    }
                }
            }
            if (z) {
                tLMethod.flags |= 2;
                tLMethod.big = true;
            }
            getConnectionsManager().sendRequest(tLMethod, new se7(this, jr1Var, (byte) 23));
        }
    }

    public final void s(defpackage.dc7 r31, org.telegram.tgnet.TLRPC.TL_inputPollAnswer r32, org.telegram.tgnet.TLRPC.TL_photo r33, defpackage.ydf r34, org.telegram.tgnet.TLRPC.TL_document r35, java.lang.String r36, org.telegram.tgnet.TLRPC.PhotoSize r37, java.util.HashMap r38, boolean r39, boolean r40, java.lang.Object r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.s(dc7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, org.telegram.tgnet.TLRPC$TL_photo, ydf, org.telegram.tgnet.TLRPC$TL_document, java.lang.String, org.telegram.tgnet.TLRPC$PhotoSize, java.util.HashMap, boolean, boolean, java.lang.Object):void");
    }

    public final void s0(defpackage.aha r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.s0(aha, boolean):void");
    }

    public final void t(dc7 dc7Var, e eVar, int i, int i2) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (dc7.q3(dc7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
            tL_editMessage2.id = dc7.T(dc7Var.j1());
            tL_editMessage2.receiver_id = new TLObject();
            tL_editMessage2.welcome = true;
            tL_editMessage = tL_editMessage2;
        } else {
            xzd xzdVar = new xzd();
            xzdVar.id = dc7Var.j1();
            tL_editMessage = xzdVar;
        }
        tL_editMessage.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
        TLRPC.Message message = dc7Var.k;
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
        getConnectionsManager().sendRequest(tL_editMessage, new pc8(this, eVar, tL_editMessage, (byte) 13));
    }

    public final void t0(TLRPC.Document document, String str, long j, dc7 dc7Var, dc7 dc7Var2, TL_stories.StoryItem storyItem, pv1 pv1Var, yb7 yb7Var, boolean z, int i, int i2, boolean z2, Object obj, zea zeaVar, long j2, long j3, ne7 ne7Var) {
        u0(document, str, j, null, null, dc7Var, dc7Var2, storyItem, pv1Var, yb7Var, z, i, i2, z2, obj, zeaVar, j2, j3, ne7Var, false);
    }

    public final void u(dc7 dc7Var, qoc qocVar, ArrayList arrayList, e eVar, boolean z) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (dc7Var != null && qocVar != null && dc7Var.k != null) {
            if (dc7Var.m3() && dc7Var.k.reqId != 0) {
                getConnectionsManager().cancelRequest(dc7Var.k.reqId, true);
                dc7Var.k.reqId = 0;
            }
            if (dc7.q3(dc7Var.k)) {
                TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
                tL_editMessage2.id = dc7.T(dc7Var.j1());
                tL_editMessage2.receiver_id = new TLObject();
                tL_editMessage2.welcome = true;
                tL_editMessage = tL_editMessage2;
            } else {
                xzd xzdVar = new xzd();
                xzdVar.id = dc7Var.j1();
                tL_editMessage = xzdVar;
            }
            xzd xzdVar2 = tL_editMessage;
            xzdVar2.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
            xzdVar2.rich_message = l0(qocVar, arrayList);
            int i = xzdVar2.flags;
            int i2 = 8388608 | i;
            xzdVar2.flags = i2;
            if (dc7Var.r1) {
                xzdVar2.schedule_date = dc7Var.k.date;
                i2 = 8421376 | i;
                xzdVar2.flags = i2;
            }
            TLRPC.Message message = dc7Var.k;
            if ((message.flags & 1073741824) != 0) {
                xzdVar2.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
                xzdVar2.flags = i2 | 131072;
            }
            message.rich_message = qocVar;
            message.send_state = 3;
            int sendRequest = getConnectionsManager().sendRequest(xzdVar2, new ci2(this, z, dc7Var, xzdVar2, eVar, (byte) 4));
            TLRPC.Message message2 = dc7Var.k;
            if (message2 != null) {
                message2.reqId = sendRequest;
            }
            getNotificationCenter().k(ex7.o0, Long.valueOf(dc7.E0(dc7Var.k)), zt6.t(dc7Var));
        }
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final ydf ydfVar, final dc7 dc7Var, final dc7 dc7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final yb7 yb7Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final zea zeaVar, final long j2, final long j3, final ne7 ne7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (gj3.B(j)) {
                if (getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))) == null) {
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
                    u0c u0cVar = document.attributes.get(i3);
                    if (u0cVar instanceof b1c) {
                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                        tL_documentAttributeVideo_layer159.flags = u0cVar.flags;
                        tL_documentAttributeVideo_layer159.round_message = u0cVar.round_message;
                        tL_documentAttributeVideo_layer159.supports_streaming = u0cVar.supports_streaming;
                        tL_documentAttributeVideo_layer159.duration = u0cVar.duration;
                        tL_documentAttributeVideo_layer159.w = u0cVar.w;
                        tL_documentAttributeVideo_layer159.h = u0cVar.h;
                        document2.attributes.add(tL_documentAttributeVideo_layer159);
                    } else {
                        document2.attributes.add(u0cVar);
                    }
                }
                if (document2.mime_type == null) {
                    document2.mime_type = "";
                }
                TLRPC.PhotoSize y = pg4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    pg4.I(this.currentAccount);
                    File M2 = pg4.M(y, null, true, true);
                    if ((y instanceof TLRPC.TL_photoStrippedSize) || M2.exists()) {
                        try {
                            if (y instanceof TLRPC.TL_photoStrippedSize) {
                                photoSize = new TLRPC.TL_photoStrippedSize();
                                bArr = y.bytes;
                            } else {
                                TLRPC.TL_photoCachedSize tL_photoCachedSize = new TLRPC.TL_photoCachedSize();
                                M2.length();
                                byte[] bArr3 = new byte[(int) M2.length()];
                                new RandomAccessFile(M2, "r").readFully(bArr3);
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
                            ug4.g(e, true);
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
            if (dc7.G3(document2, false)) {
                M.b(new Runnable() {
                    @Override
                    public final void run() {
                        String str2;
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = au5.b(document3).q(null, null, false);
                        if ("video/mp4".equals(document3.mime_type)) {
                            str2 = ".mp4";
                        } else if ("video/x-matroska".equals(document3.mime_type)) {
                            str2 = ".mkv";
                        } else {
                            str2 = "";
                        }
                        File file = new File(pg4.B(3), sh4.q(q, str2));
                        if (!file.exists()) {
                            file = new File(pg4.B(2), sh4.q(q, str2));
                        }
                        final oha ohaVar = oha.this;
                        oha.v(ohaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {oha.C(ohaVar.getAccountInstance(), pg4.y(document3.thumbs, 320, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final ydf ydfVar2 = ydfVar;
                        final dc7 dc7Var3 = dc7Var;
                        final dc7 dc7Var4 = dc7Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final yb7 yb7Var2 = yb7Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final pv1 pv1Var2 = pv1Var;
                        final zea zeaVar2 = zeaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final ne7 ne7Var2 = ne7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                ydf ydfVar3;
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        zt5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                String str3 = null;
                                if (gj3.B(j7)) {
                                    ydfVar3 = null;
                                } else {
                                    ydfVar3 = ydfVar2;
                                }
                                mha g = mha.g(tL_document, ydfVar3, null, j7, dc7Var3, dc7Var4, null, null, null, null, z4, i4, i5, 0, obj2, yb7Var2, false);
                                g.H = storyItem2;
                                g.J = pv1Var2;
                                g.K = zeaVar2;
                                g.S = j5;
                                g.T = j6;
                                g.V = ne7Var2;
                                CharSequence charSequence3 = charSequence2;
                                if (charSequence3 != null) {
                                    str3 = charSequence3.toString();
                                }
                                g.b = str3;
                                g.L = z5;
                                oha.this.q0(g);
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
            mha g = mha.g((TLRPC.TL_document) document2, null, null, j, dc7Var, dc7Var2, null, null, null, hashMap, z, i, i2, 0, obj, yb7Var, z2);
            g.H = storyItem;
            g.J = pv1Var;
            g.K = zeaVar;
            g.S = j2;
            g.T = j3;
            g.V = ne7Var;
            g.L = z3;
            q0(g);
        }
    }

    public final int v0(dc7 dc7Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (dc7Var != null) {
            String str = "poll_" + dc7Var.I1();
            if (!this.r.containsKey(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.options = new ArrayList<>();
                tLMethod.msg_id = dc7Var.j1();
                tLMethod.peer = getMessagesController().n1(dc7.E0(dc7Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) arrayList.get(i);
                        if (pollAnswer != null) {
                            tLMethod.options.add(pollAnswer.option);
                            bArr[i] = pollAnswer.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(tLMethod, new rv0(this, dc7Var, str, runnable, (byte) 19));
            }
        }
        return 0;
    }

    public final aha x(int i, long j) {
        int i2;
        aha ahaVar = null;
        int i3 = Integer.MIN_VALUE;
        for (Map.Entry entry : this.a.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                aha ahaVar2 = (aha) arrayList.get(i4);
                byte b = ahaVar2.e;
                if ((b == 4 || b == 0) && ahaVar2.a == j) {
                    dc7 dc7Var = ahaVar2.m;
                    if (dc7Var != null) {
                        i2 = dc7Var.j1();
                    } else {
                        ArrayList arrayList2 = ahaVar2.x;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            i2 = ((dc7) h50.g(1, ahaVar2.x)).j1();
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 != 0 && i2 > i && ahaVar == null && i3 < i2) {
                        ahaVar = ahaVar2;
                        i3 = i2;
                    }
                }
            }
        }
        return ahaVar;
    }

    public final void y0(defpackage.dc7 r28, org.telegram.tgnet.TLRPC.Message r29, int r30, java.util.List r31, boolean r32, int r33, java.util.HashMap r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oha.y0(dc7, org.telegram.tgnet.TLRPC$Message, int, java.util.List, boolean, int, java.util.HashMap):void");
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = zt5.H(str, uri, nm.b1(z), nm.b1(z), true);
        if (H == null) {
            H = zt5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = zt5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = zt5.X(null, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(z), nm.b1(z), 99, false, 101, 101, false);
        } else {
            X = zt5.X(null, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(z), nm.b1(z), 80, false, 101, 101, false);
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

    public final void z0(aha ahaVar, TLRPC.InputMedia inputMedia, b6c b6cVar, String str) {
        int i = ex7.Y1;
        if (inputMedia != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.media = inputMedia;
            TLMethod tLMethod2 = ahaVar.c;
            if (tLMethod2 instanceof v5e) {
                v5e v5eVar = (v5e) tLMethod2;
                tLMethod.peer = v5eVar.peer;
                int i2 = 0;
                while (true) {
                    if (i2 >= v5eVar.multi_media.size()) {
                        break;
                    } else if (v5eVar.multi_media.get(i2).media == inputMedia) {
                        e0((TLRPC.Message) ahaVar.z.get(i2), ahaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    } else {
                        i2++;
                    }
                }
            } else {
                if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                    TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
                    if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tLMethod.peer = tL_messages_sendMedia.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= tL_inputMediaPaidMedia.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia.extended_media.get(i3) == inputMedia) {
                                e0((TLRPC.Message) ahaVar.z.get(i3), ahaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                        TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPoll) {
                            tLMethod.peer = tL_messages_sendMedia2.peer;
                            int a = mr8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= ahaVar.C.size()) {
                                    break;
                                } else if (((Integer) ahaVar.C.get(i4)).intValue() == a) {
                                    e0((TLRPC.Message) ahaVar.z.get(i4), ahaVar.H);
                                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                if (tLMethod2 instanceof wwd) {
                    wwd wwdVar = (wwd) tLMethod2;
                    TLRPC.InputMedia inputMedia4 = wwdVar.media;
                    if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tLMethod.peer = wwdVar.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= tL_inputMediaPaidMedia2.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia2.extended_media.get(i5) == inputMedia) {
                                e0((TLRPC.Message) ahaVar.z.get(i5), ahaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        wwd wwdVar2 = (wwd) tLMethod2;
                        TLRPC.InputMedia inputMedia5 = wwdVar2.media;
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                            tLMethod.peer = wwdVar2.peer;
                            int a2 = mr8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= ahaVar.C.size()) {
                                    break;
                                } else if (((Integer) ahaVar.C.get(i6)).intValue() == a2) {
                                    e0((TLRPC.Message) ahaVar.z.get(i6), ahaVar.H);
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
            getConnectionsManager().sendRequest(tLMethod, new iga(this, inputMedia, ahaVar, (byte) 1));
        } else if (b6cVar != null) {
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) ahaVar.d;
            int i7 = 0;
            while (true) {
                if (i7 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                    break;
                } else if (tL_messages_sendEncryptedMultiMedia.files.get(i7) == b6cVar) {
                    e0((TLRPC.Message) ahaVar.z.get(i7), ahaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                } else {
                    i7++;
                }
            }
            s0(ahaVar, false);
        }
    }
}
