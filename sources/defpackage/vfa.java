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
public final class vfa extends ph0 implements uv7 {
    public static final is3 M = new is3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile vfa[] O;
    public final xo6 H;
    public final HashMap I;
    public final HashMap J;
    public final qq K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final xo6 f;
    public final xo6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final xo6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new vfa[4];
    }

    public vfa(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new xo6();
        this.h = new xo6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new xo6();
        this.y = new HashMap();
        this.H = new xo6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new qq(new p77(this, (byte) 24));
        this.L = new HashMap();
        nm.h3(new i7a(this, (byte) 10));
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

    public static vfa B(int i) {
        vfa vfaVar;
        vfa vfaVar2 = O[i];
        if (vfaVar2 == null) {
            synchronized (vfa.class) {
                vfaVar = O[i];
                if (vfaVar == null) {
                    vfa[] vfaVarArr = O;
                    vfa vfaVar3 = new vfa(i);
                    vfaVarArr[i] = vfaVar3;
                    vfaVar = vfaVar3;
                }
            }
            return vfaVar;
        }
        return vfaVar2;
    }

    public static String C(j5 j5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        String str;
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF W1 = od2.W1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                og4.I(j5Var.a);
                File M2 = og4.M(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(M2);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / W1.x, options.outHeight / W1.y);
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
        return String.format(locale, str, Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (W1.x / nm.p)), Integer.valueOf((int) (W1.y / nm.p)));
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

    public static void J(java.util.ArrayList r86, final long r87, boolean r89, boolean r90, boolean r91, final defpackage.j5 r92, long r93, final defpackage.xa7 r95, final org.telegram.tgnet.TLRPC.TL_inputPollAnswer r96, final defpackage.xa7 r97, final defpackage.xa7 r98, final boolean r99, final int r100, final int r101, final org.telegram.tgnet.tl.TL_stories.StoryItem r102, final defpackage.pv1 r103, final defpackage.fda r104, final long r105, final boolean r107, final long r108, final long r110, final defpackage.hd7 r112, final defpackage.wq8 r113, boolean r114, defpackage.mk4 r115, final boolean r116) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.J(java.util.ArrayList, long, boolean, boolean, boolean, j5, long, xa7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, xa7, xa7, boolean, int, int, org.telegram.tgnet.tl.TL_stories$StoryItem, pv1, fda, long, boolean, long, long, hd7, wq8, boolean, mk4, boolean):void");
    }

    public static void Q(j5 j5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, xa7 xa7Var, xa7 xa7Var2, pv1 pv1Var, boolean z, int i, int i2, fda fdaVar, long j2, long j3, long j4) {
        if (arrayList != null && !arrayList.isEmpty()) {
            ylc ylcVar = new ylc();
            int i3 = 0;
            ylcVar.rtl = false;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    ylcVar.blocks.add(pageBlock);
                }
            }
            if (!ylcVar.blocks.isEmpty()) {
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ylcVar.photos.addAll(arrayList2);
                }
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    ylcVar.documents.addAll(arrayList3);
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                ArrayList<TL_iv.PageBlock> arrayList5 = ylcVar.blocks;
                int size2 = arrayList5.size();
                while (i3 < size2) {
                    TL_iv.PageBlock pageBlock2 = arrayList5.get(i3);
                    i3++;
                    j(pageBlock2, identityHashMap);
                }
                tfa d = tfa.d(null, null, null, null, null, null, null, null, null, null, j, null, xa7Var, xa7Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
                d.a0 = ylcVar;
                d.b0 = arrayList4;
                d.J = pv1Var;
                d.K = fdaVar;
                d.Q = j2;
                d.T = j3;
                d.S = j4;
                B(j5Var.a).q0(d);
            }
        }
    }

    public static void R(final int i, final long j, final long j2, final long j3, final j5 j5Var, final pv1 pv1Var, final xa7 xa7Var, final xa7 xa7Var2, final fda fdaVar, final frb frbVar, final HashMap hashMap, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        tfa e;
        j2d j2dVar;
        if (frbVar != null) {
            tqb tqbVar = frbVar.send_message;
            if (tqbVar instanceof uqb) {
                new Thread(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.zea.run():void");
                    }
                }).run();
            } else if (tqbVar instanceof drb) {
                if (fj3.B(j)) {
                    for (int i2 = 0; i2 < frbVar.send_message.entities.size(); i2++) {
                        TLRPC.MessageEntity messageEntity = frbVar.send_message.entities.get(i2);
                        if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                            j2dVar = new j2d();
                            String str = frbVar.send_message.message;
                            int i3 = messageEntity.offset;
                            j2dVar.url = str.substring(i3, messageEntity.length + i3);
                            break;
                        }
                    }
                }
                j2dVar = null;
                j2d j2dVar2 = j2dVar;
                tqb tqbVar2 = frbVar.send_message;
                tfa c = tfa.c(tqbVar2.message, j, xa7Var, xa7Var2, j2dVar2, !tqbVar2.no_webpage, tqbVar2.entities, tqbVar2.reply_markup, hashMap, z, i, 0, null, false);
                c.K = fdaVar;
                c.J = pv1Var;
                c.S = j2;
                c.T = j3;
                B(j5Var.a).q0(c);
            } else if (tqbVar instanceof crb) {
                ylc ylcVar = tqbVar.rich_message;
                tfa d = tfa.d(null, null, null, null, null, null, null, null, null, null, j, null, xa7Var, xa7Var2, null, true, null, null, tqbVar.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                d.a0 = ylcVar;
                d.K = fdaVar;
                d.J = pv1Var;
                d.S = j2;
                d.T = j3;
                B(j5Var.a).q0(d);
            } else if (tqbVar instanceof erb) {
                erb erbVar = (erb) tqbVar;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = erbVar.width;
                tL_messageMediaWidget.height = erbVar.height;
                tL_messageMediaWidget.payload = erbVar.payload;
                tL_messageMediaWidget.public_data = erbVar.public_data;
                tL_messageMediaWidget.public_data_hash = erbVar.public_data_hash;
                tL_messageMediaWidget.chat_data = erbVar.chat_data;
                tL_messageMediaWidget.widget_id = erbVar.widget_id;
                tfa e2 = tfa.e(tL_messageMediaWidget, j, xa7Var, xa7Var2, frbVar.send_message.reply_markup, hashMap, z, i);
                e2.b = erbVar.message;
                e2.w = erbVar.entities;
                e2.L = erbVar.invert_media;
                e2.K = fdaVar;
                e2.J = pv1Var;
                e2.S = j2;
                e2.T = j3;
                B(j5Var.a).q0(e2);
            } else if (tqbVar instanceof arb) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                tqb tqbVar3 = frbVar.send_message;
                tL_messageMediaVenue.geo = tqbVar3.geo;
                tL_messageMediaVenue.address = tqbVar3.address;
                tL_messageMediaVenue.title = tqbVar3.title;
                tL_messageMediaVenue.provider = tqbVar3.provider;
                String str2 = tqbVar3.venue_type;
                tL_messageMediaVenue.venue_id = str2;
                tL_messageMediaVenue.venue_type = str2;
                if (str2 == null) {
                    tL_messageMediaVenue.venue_type = "";
                }
                tfa e3 = tfa.e(tL_messageMediaVenue, j, xa7Var, xa7Var2, tqbVar3.reply_markup, hashMap, z, i);
                e3.K = fdaVar;
                e3.J = pv1Var;
                e3.S = j2;
                e3.T = j3;
                B(j5Var.a).q0(e3);
            } else if (tqbVar instanceof wqb) {
                if (tqbVar.period == 0 && tqbVar.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tqb tqbVar4 = frbVar.send_message;
                    tL_messageMediaGeo.geo = tqbVar4.geo;
                    tL_messageMediaGeo.heading = tqbVar4.heading;
                    e = tfa.e(tL_messageMediaGeo, j, xa7Var, xa7Var2, tqbVar4.reply_markup, hashMap, z, i);
                } else {
                    TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                    tqb tqbVar5 = frbVar.send_message;
                    int i4 = tqbVar5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    tL_messageMediaGeoLive.period = i4;
                    tL_messageMediaGeoLive.geo = tqbVar5.geo;
                    tL_messageMediaGeoLive.heading = tqbVar5.heading;
                    tL_messageMediaGeoLive.proximity_notification_radius = tqbVar5.proximity_notification_radius;
                    e = tfa.e(tL_messageMediaGeoLive, j, xa7Var, xa7Var2, tqbVar5.reply_markup, hashMap, z, i);
                }
                e.K = fdaVar;
                e.J = pv1Var;
                e.S = j2;
                e.T = j3;
                B(j5Var.a).q0(e);
            } else if (tqbVar instanceof vqb) {
                qzc qzcVar = new qzc();
                tqb tqbVar6 = frbVar.send_message;
                qzcVar.phone = tqbVar6.phone_number;
                qzcVar.first_name = tqbVar6.first_name;
                qzcVar.last_name = tqbVar6.last_name;
                ?? tLObject = new TLObject();
                tLObject.text = frbVar.send_message.vcard;
                tLObject.platform = "";
                tLObject.reason = "";
                qzcVar.restriction_reason.add(tLObject);
                tfa b = tfa.b(qzcVar, j, xa7Var, xa7Var2, frbVar.send_message.reply_markup, hashMap, z, i, 0);
                b.K = fdaVar;
                b.J = pv1Var;
                b.S = j2;
                b.T = j3;
                B(j5Var.a).q0(b);
            } else if (tqbVar instanceof zqb) {
                if (!fj3.B(j)) {
                    zqb zqbVar = (zqb) frbVar.send_message;
                    TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
                    tL_messageMediaInvoice.shipping_address_requested = zqbVar.shipping_address_requested;
                    tL_messageMediaInvoice.test = zqbVar.test;
                    tL_messageMediaInvoice.title = zqbVar.title;
                    tL_messageMediaInvoice.description = zqbVar.description;
                    f2d f2dVar = zqbVar.photo;
                    if (f2dVar != null) {
                        tL_messageMediaInvoice.webPhoto = f2dVar;
                        tL_messageMediaInvoice.flags |= 1;
                    }
                    tL_messageMediaInvoice.currency = zqbVar.currency;
                    tL_messageMediaInvoice.total_amount = zqbVar.total_amount;
                    tL_messageMediaInvoice.start_param = "";
                    tfa d2 = tfa.d(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, xa7Var, xa7Var2, null, true, null, null, frbVar.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                    d2.K = fdaVar;
                    d2.J = pv1Var;
                    d2.S = j2;
                    d2.T = j3;
                    B(j5Var.a).q0(d2);
                }
            } else if (tqbVar instanceof brb) {
                j2d j2dVar3 = new j2d();
                j2dVar3.url = ((brb) tqbVar).url;
                tqb tqbVar7 = frbVar.send_message;
                tfa c2 = tfa.c(tqbVar7.message, j, xa7Var, xa7Var2, j2dVar3, !tqbVar7.no_webpage, tqbVar7.entities, tqbVar7.reply_markup, hashMap, z, i, 0, null, false);
                c2.K = fdaVar;
                c2.J = pv1Var;
                c2.S = j2;
                c2.T = j3;
                c2.L = frbVar.send_message.invert_media;
                B(j5Var.a).q0(c2);
            }
        }
    }

    public static void S(j5 j5Var, String str, String str2, Uri uri, String str3, String str4, long j, xa7 xa7Var, xa7 xa7Var2, TL_stories.StoryItem storyItem, pv1 pv1Var, boolean z, mk4 mk4Var, fda fdaVar) {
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
        U(0, j, 0L, 0L, 0L, j5Var, pv1Var, mk4Var, xa7Var, xa7Var2, null, null, null, fdaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    public static int T(defpackage.j5 r40, java.lang.String r41, java.lang.String r42, android.net.Uri r43, java.lang.String r44, final long r45, final defpackage.xa7 r47, final defpackage.xa7 r48, final org.telegram.tgnet.tl.TL_stories.StoryItem r49, final defpackage.pv1 r50, final java.util.ArrayList r51, final defpackage.xa7 r52, long[] r53, boolean r54, java.lang.CharSequence r55, final boolean r56, int r57, java.lang.Integer[] r58, boolean r59, final defpackage.fda r60, final long r61, final boolean r63, final long r64, final long r66, final defpackage.hd7 r68, final defpackage.wq8 r69, final int r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.T(j5, java.lang.String, java.lang.String, android.net.Uri, java.lang.String, long, xa7, xa7, org.telegram.tgnet.tl.TL_stories$StoryItem, pv1, java.util.ArrayList, xa7, long[], boolean, java.lang.CharSequence, boolean, int, java.lang.Integer[], boolean, fda, long, boolean, long, long, hd7, wq8, int):int");
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final j5 j5Var, final pv1 pv1Var, final mk4 mk4Var, final xa7 xa7Var, final xa7 xa7Var2, final xa7 xa7Var3, final hd7 hd7Var, final wq8 wq8Var, final fda fdaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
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
                    hd7 hd7Var2;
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
                    boolean B = fj3.B(j8);
                    ArrayList arrayList10 = arrayList;
                    String str6 = str;
                    wq8 wq8Var2 = wq8Var;
                    j5 j5Var3 = j5Var;
                    int i7 = i;
                    String str7 = str2;
                    xa7 xa7Var4 = xa7Var;
                    xa7 xa7Var5 = xa7Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str8 = str7;
                    pv1 pv1Var2 = pv1Var;
                    ArrayList arrayList11 = arrayList4;
                    xa7 xa7Var6 = xa7Var3;
                    boolean z8 = z;
                    mk4 mk4Var2 = mk4Var;
                    fda fdaVar2 = fdaVar;
                    mk4 mk4Var3 = mk4Var2;
                    int i8 = i7;
                    long j9 = j2;
                    boolean z9 = z2;
                    String str9 = str6;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    hd7 hd7Var3 = hd7Var;
                    if (arrayList10 != null) {
                        int size = arrayList10.size();
                        int i9 = 0;
                        i2 = 0;
                        int i10 = 0;
                        z3 = true;
                        while (i9 < size) {
                            mk4 mk4Var4 = mk4Var3;
                            if (i9 == 0) {
                                str5 = str9;
                            } else {
                                str5 = null;
                            }
                            boolean z10 = z9;
                            if (!B && size > 1 && i10 % 10 == 0 && wq8Var2 == null) {
                                hd7Var2 = hd7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i5 = i8;
                                    vfa.y(j5Var3, j13, i5);
                                } else {
                                    i5 = i8;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i10 = 0;
                            } else {
                                hd7Var2 = hd7Var3;
                                j7 = j8;
                                i5 = i8;
                            }
                            int i11 = i10 + 1;
                            long j14 = jArr[0];
                            if ((wq8Var2 == null && i11 == 10) || i9 == size - 1) {
                                arrayList8 = arrayList11;
                                z6 = true;
                            } else {
                                arrayList8 = arrayList11;
                                z6 = false;
                            }
                            String str10 = (String) arrayList10.get(i9);
                            hd7 hd7Var4 = hd7Var2;
                            String str11 = (String) arrayList2.get(i9);
                            int i12 = i11;
                            String str12 = str8;
                            if (i9 == 0) {
                                arrayList9 = arrayList8;
                            } else {
                                arrayList9 = null;
                            }
                            String str13 = str9;
                            if (mk4Var4 == null) {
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
                            i2 = vfa.T(j5Var3, str10, str11, null, str12, j8, xa7Var4, xa7Var5, storyItem2, pv1Var2, arrayList9, xa7Var6, jArr, z6, str5, z8, i15, numArr, z7, fdaVar2, j10, z10, j11, j12, hd7Var4, wq8Var2, i6);
                            j5 j5Var4 = j5Var3;
                            long j17 = jArr[0];
                            i12 = (j14 != j17 || j17 == -1) ? 1 : 1;
                            if (i2 != 0 && z6 && wq8Var2 == null && j17 != 0) {
                                vfa.y(j5Var4, j17, i15);
                                jArr[0] = 0;
                                i12 = 0;
                            }
                            int i16 = i13 + 1;
                            i8 = i15;
                            j5Var3 = j5Var4;
                            str8 = str12;
                            hd7Var3 = hd7Var4;
                            z3 = false;
                            arrayList10 = arrayList13;
                            arrayList11 = arrayList14;
                            str9 = str13;
                            j10 = j15;
                            mk4Var3 = mk4Var4;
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
                    hd7 hd7Var5 = hd7Var3;
                    String str14 = str8;
                    ArrayList arrayList16 = arrayList11;
                    mk4 mk4Var5 = mk4Var3;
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
                            if (!B && size2 > 1 && i19 % 10 == 0 && wq8Var2 == null) {
                                str4 = str14;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    vfa.y(j5Var5, j19, i17);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i19 = 0;
                            } else {
                                str4 = str14;
                                j5 = j8;
                            }
                            int i20 = i19 + 1;
                            long j20 = jArr[0];
                            if ((wq8Var2 == null && i20 == 10) || i18 == size2 - 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            Uri uri2 = (Uri) arrayList17.get(i18);
                            if (mk4Var5 == null) {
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
                            i2 = vfa.T(j5Var2, null, null, uri, str14, j8, xa7Var4, xa7Var5, storyItem2, pv1Var2, arrayList18, xa7Var6, jArr, z4, str3, z8, i22, numArr, z5, fdaVar2, j6, z13, j11, j12, hd7Var5, wq8Var2, i4);
                            i17 = i22;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i23 = 1;
                            }
                            if (i2 != 0 && z4 && wq8Var2 == null && j21 != 0) {
                                vfa.y(j5Var2, j21, i17);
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
                    if (mk4Var5 != null) {
                        ((yw5) mk4Var5.a).e();
                    }
                    if (i25 != 0) {
                        nm.h3(new sk7(i25, j5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(j5 j5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, xa7 xa7Var, xa7 xa7Var2, boolean z, int i) {
        j5 j5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        String str2 = null;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            j5Var2 = j5Var;
            ArrayList Z = sy6.e0(j5Var2.a).Z(charSequenceArr, true, true);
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
        U(i, j, 0L, 0L, 0L, j5Var2, null, null, xa7Var, xa7Var2, null, null, null, null, str2, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final j5 j5Var, final ArrayList arrayList, final long j, final xa7 xa7Var, final xa7 xa7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final boolean z, boolean z2, final xa7 xa7Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final mk4 mk4Var, final fda fdaVar, final long j2, final boolean z5, final long j3, final long j4, final hd7 hd7Var, final wq8 wq8Var, final boolean z6) {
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
            } else if (((ufa) arrayList.get(i3)).h > 0) {
                z7 = false;
                break;
            } else {
                i3++;
            }
        }
        final long j5 = wq8Var != null ? wq8Var.c : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() {
            @Override
            public final void run() {
                vfa.J(arrayList, j, z, z7, z8, j5Var, j5, xa7Var3, tL_inputPollAnswer, xa7Var, xa7Var2, z3, i, i2, storyItem, pv1Var, fdaVar, j2, z5, j3, j4, hd7Var, wq8Var, z6, mk4Var, z4);
            }
        });
    }

    public static void X(j5 j5Var, Uri uri, long j, xa7 xa7Var, xa7 xa7Var2, mk4 mk4Var, xa7 xa7Var3, boolean z, int i, fda fdaVar) {
        Y(j5Var, null, null, uri, j, xa7Var, xa7Var2, null, null, null, mk4Var, 0, xa7Var3, null, z, i, false, null, fdaVar, 0L, 0L, 0L, null);
    }

    public static void Y(j5 j5Var, String str, String str2, Uri uri, long j, xa7 xa7Var, xa7 xa7Var2, pv1 pv1Var, ArrayList arrayList, ArrayList arrayList2, mk4 mk4Var, int i, xa7 xa7Var3, daf dafVar, boolean z, int i2, boolean z2, CharSequence charSequence, fda fdaVar, long j2, long j3, long j4, hd7 hd7Var) {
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
        obj.k = dafVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(obj);
        W(j5Var, arrayList3, j, xa7Var, xa7Var2, null, pv1Var, z2, false, xa7Var3, null, z, i2, 0, false, mk4Var, fdaVar, j2, false, j3, j4, hd7Var, null, false);
    }

    public static void Z(j5 j5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        xl7.b0(j5Var.a).a.b(new kda(charSequence, j5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, j5 j5Var, pv1 pv1Var, xa7 xa7Var, xa7 xa7Var2, xa7 xa7Var3, hd7 hd7Var, fda fdaVar, daf dafVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str != null && str.length() != 0) {
            new Thread(new kea(i, i2, j, j2, j3, j4, j5Var, pv1Var, xa7Var3, xa7Var, xa7Var2, hd7Var, fdaVar, dafVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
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
                        } else if (obj instanceof ghc) {
                            i(((ghc) obj).text);
                            i(((ghc) obj).credit);
                        } else if (obj instanceof List) {
                            for (Object obj2 : (List) obj) {
                                if (obj2 instanceof TL_iv.PageBlock) {
                                    j((TL_iv.PageBlock) obj2, identityHashMap);
                                } else if (obj2 instanceof TL_iv.RichText) {
                                    i((TL_iv.RichText) obj2);
                                } else if ((obj2 instanceof hhc) || (obj2 instanceof mhc)) {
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

    public static e7c l0(ylc ylcVar, ArrayList arrayList) {
        e7c e7cVar = new e7c();
        if (ylcVar != null) {
            e7cVar.rtl = ylcVar.rtl;
            e7cVar.blocks = new ArrayList<>(ylcVar.blocks.size());
            for (int i = 0; i < ylcVar.blocks.size(); i++) {
                e7cVar.blocks.add(x0(ylcVar.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = ylcVar.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                e7cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = ylcVar.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    f6c f6cVar = new f6c((byte) 0);
                    f6cVar.id = photo2.id;
                    f6cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    f6cVar.file_reference = bArr;
                    e7cVar.photos.add(f6cVar);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = ylcVar.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                e7cVar.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = ylcVar.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    i3c i3cVar = new i3c((byte) 0);
                    i3cVar.id = document2.id;
                    i3cVar.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    i3cVar.file_reference = bArr2;
                    e7cVar.documents.add(i3cVar);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                e7cVar.flags |= 16;
                e7cVar.users.addAll(arrayList);
            }
        }
        return e7cVar;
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

    public static daf n(long j, String str) {
        int i;
        int i2;
        long d;
        float f;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (y21.a) {
                tg4.b("video hasn't avc1 atom");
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
        daf dafVar = new daf();
        dafVar.a = -1L;
        dafVar.b = -1L;
        dafVar.m = B;
        dafVar.o = str;
        dafVar.p = j;
        dafVar.n = i3;
        dafVar.r = (long) Math.ceil(f2);
        boolean z = true;
        int i4 = iArr[1];
        dafVar.h = i4;
        dafVar.k = i4;
        int i5 = iArr[2];
        dafVar.i = i5;
        dafVar.l = i5;
        dafVar.g = iArr[8];
        dafVar.w = f2 * 1000.0f;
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
        au3 q = au3.q(b6f.w0);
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
            if (round == i && Math.max(dafVar.h, dafVar.i) <= 1280) {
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
                int i6 = dafVar.h;
                int i7 = dafVar.i;
                if (i6 > i7) {
                    f = i6;
                } else {
                    f = i7;
                }
                float f4 = f3 / f;
                dafVar.k = Math.round((i6 * f4) / 2.0f) << 1;
                dafVar.l = Math.round((dafVar.i * f4) / 2.0f) << 1;
            }
            B = MediaController.O(dafVar.i, dafVar.h, B, dafVar.l, dafVar.k);
        } else {
            z = false;
        }
        if (!z) {
            dafVar.k = dafVar.h;
            dafVar.l = dafVar.i;
            dafVar.m = B;
            dafVar.q = length;
            d = length;
        } else {
            dafVar.m = B;
            d = ss6.d(f2 / 1000.0f, MediaController.q(dafVar.k, dafVar.l, B, false), 8.0f, (float) j2);
            dafVar.q = d;
        }
        if (d == 0) {
            dafVar.q = 1L;
        }
        return dafVar;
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
            TLRPC.PhotoSize y = og4.y(tL_photo.sizes, 90, false, null, false);
            if (!(y instanceof TLRPC.TL_photoStrippedSize) && !(y instanceof TLRPC.TL_photoPathSize)) {
                og4.I(j5Var.a);
                z3 = og4.M(y, null, true, true).exists();
            } else {
                z3 = true;
            }
            TLRPC.PhotoSize y2 = og4.y(tL_photo.sizes, nm.b1(z2), false, null, false);
            og4.I(j5Var.a);
            boolean exists = og4.M(y2, null, false, true).exists();
            if (!z3 || !exists) {
                Bitmap H = xt5.H(str, uri, nm.b1(false), nm.b1(false), true);
                if (H == null) {
                    H = xt5.H(str, uri, 800.0f, 800.0f, true);
                }
                Bitmap bitmap = H;
                if (!exists && (X2 = xt5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(false), nm.b1(false), 80, false, 101, 101, false)) != y2) {
                    tL_photo.sizes.add(0, X2);
                }
                if (!z3 && (X = xt5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
                    tL_photo.sizes.add(0, X);
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        } else if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((xa7.X4(tL_document) || xa7.Z3(tL_document)) && xa7.j3(tL_document)) {
                int i2 = 320;
                TLRPC.PhotoSize y3 = og4.y(tL_document.thumbs, 320, false, null, false);
                if (!(y3 instanceof TLRPC.TL_photoStrippedSize) && !(y3 instanceof TLRPC.TL_photoPathSize)) {
                    og4.I(j5Var.a);
                    if (!og4.M(y3, null, true, true).exists()) {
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
                        ThreadLocal threadLocal = xt5.I;
                        arrayList.set(0, xt5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i3, false, 0, 0, true));
                    }
                }
            }
        }
    }

    public static void w(String str, TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo, daf dafVar) {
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
                int intValue = Utilities.A(extractMetadata4).intValue();
                if (dafVar == null && (intValue == 90 || intValue == 270)) {
                    int i = tL_documentAttributeVideo.w;
                    tL_documentAttributeVideo.w = tL_documentAttributeVideo.h;
                    tL_documentAttributeVideo.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            tg4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    tg4.g(e4, true);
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
                tg4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    tg4.g(e6, true);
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
                tg4.g(e, true);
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
        g4c g4cVar;
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
            TL_iv.inputPageBlockMap inputpageblockmap = new TL_iv.inputPageBlockMap();
            t0c t0cVar = pageblockmap.geo;
            if (!(t0cVar instanceof u0c)) {
                g4cVar = new g4c((byte) 1);
            } else {
                g4c g4cVar2 = new g4c((byte) 0);
                g4cVar2.lat = t0cVar.lat;
                g4cVar2._long = t0cVar._long;
                int i = t0cVar.accuracy_radius;
                if (i != 0) {
                    g4cVar2.flags |= 1;
                    g4cVar2.accuracy_radius = i;
                }
                g4cVar = g4cVar2;
            }
            inputpageblockmap.geo = g4cVar;
            inputpageblockmap.zoom = pageblockmap.zoom;
            inputpageblockmap.w = pageblockmap.w;
            inputpageblockmap.h = pageblockmap.h;
            inputpageblockmap.caption = pageblockmap.caption;
            return inputpageblockmap;
        }
        return pageBlock;
    }

    public static void y(j5 j5Var, long j, int i) {
        nm.h3(new gz1(j5Var, j, i, (byte) 5));
    }

    public final mfa A(long j) {
        return (mfa) this.H.f(j);
    }

    public final Boolean E(xa7 xa7Var, nsc nscVar) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()), Integer.valueOf(nscVar.id))));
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

    public final void K(hfa hfaVar) {
        L(hfaVar, -1);
    }

    public final void L(hfa hfaVar, int i) {
        boolean z;
        int i2;
        TLObject tLObject;
        boolean z2;
        p3c p3cVar;
        String str;
        TLRPC.InputMedia inputMedia;
        p5c p5cVar;
        TLRPC.InputMedia inputMedia2;
        xa7 xa7Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.Document document;
        efc efcVar;
        TLRPC.MessageMedia messageMedia;
        TLRPC.InputMedia inputMedia3;
        TLRPC.PhotoSize photoSize2;
        int i3;
        TLRPC.InputMedia inputMedia4;
        p5c p5cVar2;
        String str2;
        daf dafVar;
        TLRPC.InputMedia d;
        TLRPC.InputMedia inputMedia5;
        String str3;
        TLRPC.PhotoSize photoSize3;
        vfa vfaVar = this;
        hfa hfaVar2 = hfaVar;
        byte b = hfaVar2.e;
        boolean z3 = false;
        boolean z4 = true;
        if (b == 0) {
            String str4 = hfaVar2.l;
            if (str4 != null) {
                vfaVar.d0(str4, hfaVar2);
                xt5.z().I(vfaVar.currentAccount, hfaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = hfaVar2.c;
            int i4 = vfaVar.currentAccount;
            if (tLMethod != null) {
                og4.I(i4);
                String file = og4.L(hfaVar2.g).toString();
                vfaVar.d0(file, hfaVar2);
                vfaVar.getFileLoader().k0(false, 16777216, file, true);
                vfaVar.g0(hfaVar2.m);
                return;
            }
            og4.I(i4);
            String file2 = og4.L(hfaVar2.g).toString();
            if (hfaVar2.d != null && (photoSize3 = hfaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    og4.I(vfaVar.currentAccount);
                    file2 = og4.M(hfaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    vfaVar.d0(og4.t(null, hfaVar2.g), hfaVar2);
                    vfaVar.getFileLoader().Y(yt5.f(hfaVar2.g, hfaVar2.h), hfaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            vfaVar.d0(file2, hfaVar2);
            vfaVar.getFileLoader().k0(true, 16777216, file2, true);
            vfaVar.g0(hfaVar2.m);
        } else if (b == 1) {
            daf dafVar2 = hfaVar2.o;
            if (dafVar2 != null && dafVar2.b() && hfaVar2.p) {
                xa7 xa7Var2 = hfaVar2.m;
                String str5 = xa7Var2.k.attachPath;
                TLRPC.Document I0 = xa7Var2.I0();
                if (str5 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(og4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    if (hfaVar2.o.O) {
                        str3 = "webm";
                    } else {
                        str3 = "mp4";
                    }
                    sb.append(str3);
                    str5 = sb.toString();
                }
                vfaVar.d0(str5, hfaVar2);
                hfaVar2.o.getClass();
                MediaController.x().e0(hfaVar2.m, false, true, false);
                vfaVar.g0(hfaVar2.m);
                return;
            }
            daf dafVar3 = hfaVar2.o;
            if (dafVar3 != null) {
                p3c p3cVar2 = dafVar3.x;
                i3 = 4;
                if (p3cVar2 != null) {
                    TLMethod tLMethod2 = hfaVar2.c;
                    if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                        inputMedia5 = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
                    } else if (tLMethod2 instanceof bud) {
                        inputMedia5 = ((bud) tLMethod2).media;
                    } else if (tLMethod2 instanceof ovd) {
                        inputMedia5 = ((ovd) tLMethod2).answer.input_media;
                    } else {
                        inputMedia5 = ((cxd) tLMethod2).media;
                    }
                    inputMedia5.file = p3cVar2;
                    dafVar3.x = null;
                } else if (dafVar3.y != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) hfaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = dafVar3.q;
                    decryptedMessageMedia.key = dafVar3.z;
                    decryptedMessageMedia.iv = dafVar3.A;
                    y5a secretChatHelper = vfaVar.getSecretChatHelper();
                    xa7 xa7Var3 = hfaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, xa7Var3.k, hfaVar2.n, hfaVar2.o.y, hfaVar2.f, xa7Var3);
                    hfaVar2.o.y = null;
                    return;
                }
            } else {
                i3 = 4;
            }
            TLMethod tLMethod3 = hfaVar2.c;
            if (tLMethod3 != null) {
                if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                    inputMedia4 = tL_messages_sendMedia.media;
                    p5cVar2 = tL_messages_sendMedia.peer;
                } else if (tLMethod3 instanceof bud) {
                    bud budVar = (bud) tLMethod3;
                    inputMedia4 = budVar.media;
                    p5cVar2 = budVar.peer;
                } else if (tLMethod3 instanceof ovd) {
                    ovd ovdVar = (ovd) tLMethod3;
                    inputMedia4 = ovdVar.answer.input_media;
                    p5cVar2 = ovdVar.peer;
                } else {
                    cxd cxdVar = (cxd) tLMethod3;
                    inputMedia4 = cxdVar.media;
                    p5cVar2 = cxdVar.peer;
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    if (!tL_inputMediaPaidMedia.extended_media.isEmpty()) {
                        inputMedia4 = tL_inputMediaPaidMedia.extended_media.get(0);
                    }
                }
                if ((inputMedia4 instanceof TLRPC.TL_inputMediaPoll) && (d = up8.d((TLRPC.TL_inputMediaPoll) inputMedia4)) != null) {
                    inputMedia4 = d;
                }
                p3c p3cVar3 = inputMedia4.file;
                if (p3cVar3 == null && !(inputMedia4 instanceof TLRPC.TL_inputMediaDocument) && hfaVar2.p) {
                    xa7 xa7Var4 = hfaVar2.m;
                    String str6 = xa7Var4.k.attachPath;
                    TLRPC.Document I02 = xa7Var4.I0();
                    TLRPC.TL_document tL_document = hfaVar2.m.E1;
                    if (tL_document != null) {
                        I02 = tL_document;
                    }
                    if (str6 == null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(og4.B(i3));
                        sb2.append("/");
                        str6 = ss6.r(sb2, I02.id, ".mp4");
                    }
                    String str7 = str6;
                    vfaVar.d0(str7, hfaVar2);
                    daf dafVar4 = hfaVar2.m.r0;
                    if (dafVar4 != null) {
                        if (!dafVar4.P) {
                            if (dafVar4.b()) {
                                vfaVar.getFileLoader().j0(str7, false, false, I02.size, 33554432, false);
                            }
                        }
                        vfaVar.g0(hfaVar2.m);
                        return;
                    }
                    vfaVar.getFileLoader().k0(false, 33554432, str7, false);
                    vfaVar.g0(hfaVar2.m);
                    return;
                }
                e6c e6cVar = inputMedia4.video_cover;
                if (e6cVar == null && hfaVar2.j == null && hfaVar2.i != null && hfaVar2.q) {
                    String str8 = og4.B(i3) + "/" + hfaVar2.i.location.volume_id + "_" + hfaVar2.i.location.local_id + ".jpg";
                    vfaVar.d0(str8, hfaVar2);
                    vfaVar.getFileLoader().k0(false, 16777216, str8, true);
                    vfaVar.g0(hfaVar2.m);
                    return;
                } else if (hfaVar2.k && (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) && p3cVar3 != null && hfaVar2.j != null) {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.peer = p5cVar2;
                    inputMedia4.flags &= -65;
                    inputMedia4.video_cover = null;
                    tLMethod4.media = inputMedia4;
                    vfaVar.getConnectionsManager().sendRequest(tLMethod4, new ln3(vfaVar, hfaVar2, inputMedia4.spoiler, inputMedia4.ttl_seconds));
                    return;
                } else if (e6cVar == null && hfaVar2.j != null && hfaVar2.q) {
                    ?? tLMethod5 = new TLMethod();
                    tLMethod5.peer = p5cVar2;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = hfaVar2.j;
                    tLMethod5.media = tL_inputMediaUploadedPhoto;
                    vfaVar.getConnectionsManager().sendRequest(tLMethod5, new pea(vfaVar, inputMedia4, hfaVar2, (byte) 0));
                    return;
                } else {
                    xa7 xa7Var5 = hfaVar2.m;
                    if (xa7Var5 != null && (dafVar = xa7Var5.r0) != null && dafVar.O) {
                        str2 = "webp";
                    } else {
                        str2 = "jpg";
                    }
                    String str9 = og4.B(i3) + "/" + hfaVar2.g.location.volume_id + "_" + hfaVar2.g.location.local_id + "." + str2;
                    vfaVar.d0(str9, hfaVar2);
                    vfaVar.getFileLoader().k0(false, 16777216, str9, true);
                    vfaVar.g0(hfaVar2.m);
                    return;
                }
            }
            xa7 xa7Var6 = hfaVar2.m;
            String str10 = xa7Var6.k.attachPath;
            TLRPC.Document I03 = xa7Var6.I0();
            if (str10 == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(og4.B(i3));
                sb3.append("/");
                str10 = ss6.r(sb3, I03.id, ".mp4");
            }
            if (hfaVar2.d != null && I03.dc_id != 0) {
                File file4 = new File(str10);
                if (!file4.exists()) {
                    og4 fileLoader = vfaVar.getFileLoader();
                    TLRPC.Message message = hfaVar2.m.k;
                    fileLoader.getClass();
                    file4 = og4.P(message, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message2 = hfaVar2.m.k;
                        String absolutePath = file4.getAbsolutePath();
                        message2.attachPath = absolutePath;
                        hfaVar2.m.y0 = true;
                        str10 = absolutePath;
                    }
                }
                if (file4 == null || (!file4.exists() && hfaVar2.m.I0() != null)) {
                    og4 fileLoader2 = vfaVar.getFileLoader();
                    TLRPC.Document I04 = hfaVar2.m.I0();
                    fileLoader2.getClass();
                    file4 = og4.M(I04, null, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message3 = hfaVar2.m.k;
                        String absolutePath2 = file4.getAbsolutePath();
                        message3.attachPath = absolutePath2;
                        hfaVar2.m.y0 = true;
                        str10 = absolutePath2;
                    }
                }
                if (file4 == null || (!file4.exists() && hfaVar2.m.I0() != null)) {
                    og4 fileLoader3 = vfaVar.getFileLoader();
                    TLRPC.Document I05 = hfaVar2.m.I0();
                    fileLoader3.getClass();
                    file4 = og4.M(I05, null, true, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message4 = hfaVar2.m.k;
                        String absolutePath3 = file4.getAbsolutePath();
                        message4.attachPath = absolutePath3;
                        hfaVar2.m.y0 = true;
                        str10 = absolutePath3;
                    }
                }
                if (file4 == null || !file4.exists()) {
                    vfaVar.d0(og4.t(null, I03), hfaVar2);
                    vfaVar.getFileLoader().a0(I03, hfaVar2.K, 3, 0);
                    return;
                }
            }
            String str11 = str10;
            vfaVar.d0(str11, hfaVar2);
            daf dafVar5 = hfaVar2.m.r0;
            if (dafVar5 != null) {
                if (!dafVar5.P) {
                    if (dafVar5.b()) {
                        vfaVar.getFileLoader().j0(str11, true, false, I03.size, 33554432, false);
                    }
                }
                vfaVar.g0(hfaVar2.m);
            }
            vfaVar.getFileLoader().k0(true, 33554432, str11, false);
            vfaVar.g0(hfaVar2.m);
        } else if (b == 2) {
            String str12 = hfaVar2.l;
            if (str12 != null) {
                vfaVar.d0(str12, hfaVar2);
                xt5.z().I(vfaVar.currentAccount, hfaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod6 = hfaVar2.c;
            if (tLMethod6 != null) {
                if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                    inputMedia3 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                } else if (tLMethod6 instanceof bud) {
                    inputMedia3 = ((bud) tLMethod6).media;
                } else if (tLMethod6 instanceof ovd) {
                    inputMedia3 = ((ovd) tLMethod6).answer.input_media;
                } else {
                    inputMedia3 = ((cxd) tLMethod6).media;
                }
                if (inputMedia3.file == null) {
                    String str13 = hfaVar2.m.k.attachPath;
                    vfaVar.d0(str13, hfaVar2);
                    og4 fileLoader4 = vfaVar.getFileLoader();
                    if (hfaVar2.c != null) {
                        z4 = false;
                    }
                    fileLoader4.k0(z4, 67108864, str13, false);
                    vfaVar.g0(hfaVar2.m);
                    return;
                } else if (inputMedia3.thumb == null && (photoSize2 = hfaVar2.g) != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    String str14 = og4.B(4) + "/" + hfaVar2.g.location.volume_id + "_" + hfaVar2.g.location.local_id + ".jpg";
                    vfaVar.d0(str14, hfaVar2);
                    vfaVar.getFileLoader().k0(false, 16777216, str14, true);
                    vfaVar.g0(hfaVar2.m);
                    return;
                } else {
                    return;
                }
            }
            xa7 xa7Var7 = hfaVar2.m;
            String str15 = xa7Var7.k.attachPath;
            TLRPC.Document I06 = xa7Var7.I0();
            if (hfaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str15);
                if (!file5.exists()) {
                    og4 fileLoader5 = vfaVar.getFileLoader();
                    TLRPC.Message message5 = hfaVar2.m.k;
                    fileLoader5.getClass();
                    file5 = og4.P(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = hfaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        hfaVar2.m.y0 = true;
                        str15 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && hfaVar2.m.I0() != null)) {
                    og4 fileLoader6 = vfaVar.getFileLoader();
                    TLRPC.Document I07 = hfaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = og4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = hfaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        hfaVar2.m.y0 = true;
                        str15 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && hfaVar2.m.I0() != null)) {
                    og4 fileLoader7 = vfaVar.getFileLoader();
                    TLRPC.Document I08 = hfaVar2.m.I0();
                    fileLoader7.getClass();
                    file5 = og4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = hfaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        hfaVar2.m.y0 = true;
                        str15 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    vfaVar.d0(og4.t(null, I06), hfaVar2);
                    vfaVar.getFileLoader().a0(I06, hfaVar2.K, 3, 0);
                    return;
                }
            }
            vfaVar.d0(str15, hfaVar2);
            vfaVar.getFileLoader().k0(true, 67108864, str15, false);
            vfaVar.g0(hfaVar2.m);
        } else if (b == 3) {
            String str16 = hfaVar2.m.k.attachPath;
            vfaVar.d0(str16, hfaVar2);
            og4 fileLoader8 = vfaVar.getFileLoader();
            if (hfaVar2.c == null) {
                z3 = true;
            }
            fileLoader8.k0(z3, 50331648, str16, true);
            vfaVar.g0(hfaVar2.m);
        } else if (b == 4) {
            if (i < 0) {
                z = true;
            } else {
                z = false;
            }
            if (!hfaVar2.p && !hfaVar2.q) {
                if (!hfaVar2.x.isEmpty()) {
                    TLRPC.Message message9 = ((xa7) h50.g(1, hfaVar2.x)).k;
                    if (hfaVar2.G != 0) {
                        z3 = true;
                    }
                    vfaVar.e0(message9, z3);
                }
            } else {
                if (i < 0) {
                    i2 = hfaVar2.x.size() - 1;
                } else {
                    i2 = i;
                }
                xa7 xa7Var8 = (xa7) hfaVar2.x.get(i2);
                TLRPC.Document I09 = xa7Var8.I0();
                if (I09 == null && (xa7.r1(xa7Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7.r1(xa7Var8);
                    if (i2 >= tL_messageMediaPaidMedia.extended_media.size()) {
                        efcVar = null;
                    } else {
                        efcVar = tL_messageMediaPaidMedia.extended_media.get(i2);
                    }
                    if (efcVar instanceof ffc) {
                        messageMedia = ((ffc) efcVar).media;
                    } else {
                        messageMedia = null;
                    }
                    I09 = messageMedia == null ? null : messageMedia.document;
                }
                if (I09 == null && (xa7.r1(xa7Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.MessageMedia f = up8.f((TLRPC.TL_messageMediaPoll) xa7.r1(xa7Var8), ((Integer) hfaVar2.C.get(i2)).intValue());
                    if (f == null) {
                        document = null;
                    } else {
                        document = f.document;
                    }
                    I09 = document;
                }
                if (I09 != null) {
                    daf dafVar6 = hfaVar2.o;
                    if (dafVar6 != null && dafVar6.b() && hfaVar2.p) {
                        String str17 = xa7Var8.k.attachPath;
                        if (str17 == null) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(og4.B(4));
                            sb4.append("/");
                            str17 = ss6.r(sb4, I09.id, ".mp4");
                        }
                        vfaVar.d0(str17, hfaVar2);
                        hfaVar2.E.put(xa7Var8, str17);
                        hfaVar2.E.put(str17.concat("_i"), xa7Var8);
                        TLRPC.PhotoSize photoSize4 = hfaVar2.g;
                        if (photoSize4 != null && photoSize4.location != null) {
                            hfaVar2.E.put(str17.concat("_t"), hfaVar2.g);
                        }
                        TLRPC.PhotoSize photoSize5 = hfaVar2.i;
                        if (photoSize5 != null && photoSize5.location != null) {
                            hfaVar2.E.put(str17.concat("_ct"), hfaVar2.i);
                        }
                        hfaVar2.o.getClass();
                        MediaController.x().e0(xa7Var8, false, true, false);
                        hfaVar2.m = xa7Var8;
                        vfaVar.g0(xa7Var8);
                    } else {
                        String str18 = xa7Var8.k.attachPath;
                        if (str18 != null) {
                            str = "_i";
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(og4.B(4));
                            sb5.append("/");
                            str = "_i";
                            str18 = ss6.r(sb5, I09.id, ".mp4");
                        }
                        TLMethod tLMethod7 = hfaVar2.c;
                        if (tLMethod7 != null) {
                            if (tLMethod7 instanceof y2e) {
                                y2e y2eVar = (y2e) tLMethod7;
                                p5cVar = y2eVar.peer;
                                inputMedia = y2eVar.multi_media.get(i2).media;
                            } else if (tLMethod7 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod7;
                                p5cVar = tL_messages_sendMedia2.peer;
                                TLRPC.InputMedia inputMedia6 = tL_messages_sendMedia2.media;
                                if (inputMedia6 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia6).extended_media.get(i2);
                                } else {
                                    if (inputMedia6 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = up8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) hfaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else if (tLMethod7 instanceof bud) {
                                bud budVar2 = (bud) tLMethod7;
                                p5cVar = budVar2.peer;
                                TLRPC.InputMedia inputMedia7 = budVar2.media;
                                if (inputMedia7 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia7).extended_media.get(i2);
                                } else {
                                    if (inputMedia7 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = up8.e((TLRPC.TL_inputMediaPoll) inputMedia7, ((Integer) hfaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else {
                                inputMedia = null;
                                p5cVar = null;
                            }
                            if (inputMedia != null && inputMedia.file == null && !(inputMedia instanceof TLRPC.TL_inputMediaDocument) && hfaVar2.p) {
                                vfaVar.d0(str18, hfaVar2);
                                hfaVar2.E.put(xa7Var8, str18);
                                hfaVar2.E.put(str18, inputMedia);
                                hfaVar2.E.put(str18.concat(str), xa7Var8);
                                TLRPC.PhotoSize photoSize6 = hfaVar2.g;
                                if (photoSize6 != null && photoSize6.location != null) {
                                    hfaVar2.E.put(str18.concat("_t"), hfaVar2.g);
                                }
                                TLRPC.PhotoSize photoSize7 = hfaVar2.i;
                                if (photoSize7 != null && photoSize7.location != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(og4.B(4));
                                    sb6.append("/");
                                    sb6.append(hfaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    String k = emb.k(sb6, hfaVar2.i.location.local_id, ".jpg");
                                    hfaVar2.E.put(str18.concat("_ct"), hfaVar2.i);
                                    hfaVar2.E.put(k.concat("_doc"), str18);
                                }
                                daf dafVar7 = xa7Var8.r0;
                                if (dafVar7 != null && dafVar7.b()) {
                                    vfaVar.getFileLoader().j0(str18, false, false, I09.size, 33554432, false);
                                } else {
                                    vfaVar.getFileLoader().k0(false, 33554432, str18, false);
                                }
                                vfaVar.g0(xa7Var8);
                            } else {
                                String str19 = str;
                                String str20 = str18;
                                TLRPC.PhotoSize photoSize8 = hfaVar2.i;
                                if (photoSize8 != null) {
                                    photoSize = photoSize8;
                                    if (hfaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(og4.B(4));
                                        sb7.append("/");
                                        TLRPC.InputMedia inputMedia8 = inputMedia;
                                        sb7.append(hfaVar2.i.location.volume_id);
                                        sb7.append("_");
                                        sb7.append(hfaVar2.i.location.local_id);
                                        sb7.append(".jpg");
                                        String sb8 = sb7.toString();
                                        vfaVar.d0(sb8, hfaVar2);
                                        TLRPC.PhotoSize photoSize9 = hfaVar2.i;
                                        if (photoSize9 != null && photoSize9.location != null) {
                                            StringBuilder sb9 = new StringBuilder();
                                            sb9.append(og4.B(4));
                                            sb9.append("/");
                                            sb9.append(hfaVar2.i.location.volume_id);
                                            sb9.append("_");
                                            String k2 = emb.k(sb9, hfaVar2.i.location.local_id, ".jpg");
                                            hfaVar2.E.put(str20.concat("_ct"), hfaVar2.i);
                                            hfaVar2.E.put(k2.concat("_doc"), str20);
                                        }
                                        hfaVar2.E.put(sb8.concat("_o"), str20);
                                        hfaVar2.E.put(str20.concat(str19), xa7Var8);
                                        hfaVar2.E.put(xa7Var8, sb8);
                                        hfaVar2.E.put(sb8, inputMedia8);
                                        vfaVar.getFileLoader().k0(false, 16777216, sb8, true);
                                        vfaVar.g0(xa7Var8);
                                    } else {
                                        inputMedia2 = inputMedia;
                                        xa7Var = xa7Var8;
                                    }
                                } else {
                                    inputMedia2 = inputMedia;
                                    xa7Var = xa7Var8;
                                    photoSize = photoSize8;
                                }
                                if (photoSize != null && hfaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (hfaVar2.c instanceof y2e) && (arrayList = hfaVar2.D) != null && i2 >= 0 && i2 < arrayList.size() && Boolean.TRUE.equals(hfaVar2.D.get(i2))) {
                                    p3c p3cVar4 = hfaVar2.j;
                                    inputMedia2.flags &= -65;
                                    inputMedia2.video_cover = null;
                                    ?? tLMethod8 = new TLMethod();
                                    tLMethod8.peer = p5cVar;
                                    tLMethod8.media = inputMedia2;
                                    hfaVar2 = hfaVar;
                                    vfaVar.getConnectionsManager().sendRequest(tLMethod8, new av(vfaVar, p3cVar4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, hfaVar, i2, str20));
                                    vfaVar = this;
                                } else if (hfaVar2.i != null && hfaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null) {
                                    ?? tLMethod9 = new TLMethod();
                                    tLMethod9.peer = p5cVar;
                                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                    tL_inputMediaUploadedPhoto2.file = hfaVar2.j;
                                    tLMethod9.media = tL_inputMediaUploadedPhoto2;
                                    vfaVar = this;
                                    getConnectionsManager().sendRequest(tLMethod9, new hp0(vfaVar, inputMedia2, hfaVar2, str20, xa7Var, (byte) 16));
                                } else {
                                    vfaVar = this;
                                    TLRPC.InputMedia inputMedia9 = inputMedia2;
                                    if (hfaVar2.g != null) {
                                        String str21 = og4.B(4) + "/" + hfaVar2.g.location.volume_id + "_" + hfaVar2.g.location.local_id + ".jpg";
                                        vfaVar.d0(str21, hfaVar2);
                                        hfaVar2.E.put(str21.concat("_o"), str20);
                                        hfaVar2.E.put(xa7Var, str21);
                                        hfaVar2.E.put(str21, inputMedia9);
                                        vfaVar.getFileLoader().k0(false, 16777216, str21, true);
                                        vfaVar.g0(xa7Var);
                                    }
                                }
                            }
                        } else {
                            String str22 = str18;
                            vfaVar.d0(str22, hfaVar2);
                            hfaVar2.E.put(xa7Var8, str22);
                            hfaVar2.E.put(str22, ((TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar2.d).files.get(i2));
                            hfaVar2.E.put(str22.concat(str), xa7Var8);
                            TLRPC.PhotoSize photoSize10 = hfaVar2.g;
                            if (photoSize10 != null && photoSize10.location != null) {
                                hfaVar2.E.put(str22.concat("_t"), hfaVar2.g);
                            }
                            daf dafVar8 = xa7Var8.r0;
                            if (dafVar8 != null && dafVar8.b()) {
                                vfaVar.getFileLoader().j0(str22, true, false, I09.size, 33554432, false);
                            } else {
                                vfaVar.getFileLoader().k0(true, 33554432, str22, false);
                            }
                            vfaVar.g0(xa7Var8);
                        }
                    }
                    p3cVar = null;
                    hfaVar2.o = null;
                    hfaVar2.g = null;
                    hfaVar2.i = null;
                } else {
                    String str23 = hfaVar2.l;
                    if (str23 != null) {
                        vfaVar.d0(str23, hfaVar2);
                        hfaVar2.E.put(xa7Var8, hfaVar2.l);
                        hfaVar2.E.put(hfaVar2.l, xa7Var8);
                        xt5.z().I(vfaVar.currentAccount, hfaVar2.l, "file");
                        p3cVar = null;
                        hfaVar2.l = null;
                    } else {
                        TLMethod tLMethod10 = hfaVar2.c;
                        if (tLMethod10 instanceof y2e) {
                            tLObject = ((y2e) tLMethod10).multi_media.get(i2).media;
                        } else {
                            if (tLMethod10 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.InputMedia inputMedia10 = ((TLRPC.TL_messages_sendMedia) tLMethod10).media;
                                if (inputMedia10 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia10).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia11 = ((TLRPC.TL_messages_sendMedia) tLMethod10).media;
                                    if (inputMedia11 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = up8.e((TLRPC.TL_inputMediaPoll) inputMedia11, ((Integer) hfaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            if (tLMethod10 instanceof bud) {
                                TLRPC.InputMedia inputMedia12 = ((bud) tLMethod10).media;
                                if (inputMedia12 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia12).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia13 = ((bud) tLMethod10).media;
                                    if (inputMedia13 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = up8.e((TLRPC.TL_inputMediaPoll) inputMedia13, ((Integer) hfaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            tLObject = ((TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar2.d).files.get(i2);
                        }
                        og4.I(vfaVar.currentAccount);
                        String file6 = og4.L(hfaVar2.g).toString();
                        vfaVar.d0(file6, hfaVar2);
                        hfaVar2.E.put(file6, tLObject);
                        hfaVar2.E.put(xa7Var8, file6);
                        og4 fileLoader9 = vfaVar.getFileLoader();
                        if (hfaVar2.d != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fileLoader9.k0(z2, 16777216, file6, true);
                        vfaVar.g0(xa7Var8);
                        p3cVar = null;
                        hfaVar2.g = null;
                    }
                }
                hfaVar2.j = p3cVar;
                hfaVar2.p = false;
                hfaVar2.q = false;
            }
            vfaVar.s0(hfaVar2, z);
        } else if (b == 5) {
            String str24 = "stickerset_" + hfaVar2.m.j1();
            ?? tLMethod11 = new TLMethod();
            tLMethod11.stickerset = (x7c) hfaVar2.K;
            vfaVar.getConnectionsManager().sendRequest(tLMethod11, new zv8(vfaVar, hfaVar2, str24, (byte) 9));
            vfaVar.d0(str24, hfaVar2);
        }
    }

    public final void M(TLMethod tLMethod, xa7 xa7Var, String str, hfa hfaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, xa7Var, str, null, false, hfaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final xa7 xa7Var, final String str, final hfa hfaVar, final boolean z, final hfa hfaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        hfa x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof ovd) {
            ovd ovdVar = (ovd) tLMethod;
            TLRPC.InputMedia inputMedia = ovdVar.answer.input_media;
            if (!(inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) && !(inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto)) {
                tLMethod2 = tLMethod;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.peer = ovdVar.peer;
                tLMethod3.media = ovdVar.answer.input_media;
                getConnectionsManager().sendRequest(tLMethod3, new hea(this, ovdVar, tLMethod, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z2));
                return;
            }
        }
        int i = 0;
        boolean z3 = false;
        if (!(tLMethod2 instanceof cxd) && z && (x = x(xa7Var.j1(), xa7.E0(xa7Var.k))) != null) {
            if (hfaVar != null) {
                z3 = hfaVar.H;
            }
            ?? obj2 = new Object();
            obj2.a = tLMethod2;
            obj2.b = xa7Var;
            obj2.d = str;
            obj2.g = hfaVar2;
            obj2.h = obj;
            obj2.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(obj2);
            if (hfaVar != null && (arrayList = hfaVar.b) != null) {
                x.b.addAll(arrayList);
                return;
            }
            return;
        }
        TLRPC.Message message = xa7Var.k;
        e0(message, z2);
        o5b v = o5b.v(this.currentAccount, false);
        lda ldaVar = new lda(this, tLMethod2, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z2, (byte) 1);
        if (xa7Var.k != null) {
            int j1 = xa7Var.j1();
            if (o5b.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(j1))) {
                v.R.put(Integer.valueOf(j1), ldaVar);
                return;
            }
        }
        if (sr0.b(this.currentAccount).a(tLMethod, Collections.singletonList(xa7Var), new lda(this, tLMethod, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z2, (byte) 2))) {
            if (u74.g(this.currentAccount).a(tLMethod, Collections.singletonList(xa7Var), new d8f() {
                @Override
                public final void a(Object obj3) {
                    boolean z4 = z2;
                    vfa.this.N((TLMethod) obj3, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z4);
                }
            })) {
                ConnectionsManager connectionsManager = getConnectionsManager();
                hea heaVar = new hea(this, tLMethod, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z2, message);
                dx9 dx9Var = new dx9(this, message, (byte) 8);
                if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
                    i = 128;
                }
                message.reqId = connectionsManager.sendRequest(tLMethod, heaVar, dx9Var, i | 68);
                if (hfaVar != null) {
                    hfaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final hfa hfaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((xa7) arrayList.get(i)).k, z);
        }
        if (!o5b.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) {
            public final vfa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, hfaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, hfaVar, z);
                        return;
                }
            }
        }) || !sr0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) {
            public final vfa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, hfaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, hfaVar, z);
                        return;
                }
            }
        }) || !u74.g(this.currentAccount).a(tLMethod, arrayList, new ly8(this, arrayList, arrayList2, arrayList3, hfaVar, z))) {
            return;
        }
        getConnectionsManager().sendRequest(tLMethod, new jn6(this, arrayList3, tLMethod, arrayList, arrayList2, hfaVar, z), (QuickAckDelegate) null, 68);
    }

    public final void P(long j, Uri uri, ArrayList arrayList, b86 b86Var) {
        if (this.H.f(j) != null) {
            b86Var.run(0L);
            return;
        }
        if (fj3.y(j)) {
            long j2 = -j;
            tub O0 = getMessagesController().O0(Long.valueOf(j2));
            if (O0 != null && !O0.megagroup) {
                getMessagesController().R(null, j2, null, new yu(this, uri, arrayList, b86Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new mg7(this, arrayList, j, uri, b86Var, (byte) 14)).start();
    }

    public final void a(gxd gxdVar, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = gxdVar.reply_to;
            if (t6cVar != null) {
                if (t6cVar instanceof v6c) {
                    t6cVar.monoforum_peer_id = n1;
                    t6cVar.flags |= 32;
                    return;
                }
                return;
            }
            t6c t6cVar2 = new t6c();
            gxdVar.reply_to = t6cVar2;
            t6cVar2.monoforum_peer_id = n1;
        }
    }

    public final void b(x2e x2eVar, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = x2eVar.reply_to;
            if (t6cVar != null) {
                if (t6cVar instanceof v6c) {
                    t6cVar.monoforum_peer_id = n1;
                    t6cVar.flags |= 32;
                    return;
                }
                return;
            }
            t6c t6cVar2 = new t6c();
            x2eVar.reply_to = t6cVar2;
            t6cVar2.monoforum_peer_id = n1;
        }
    }

    public final void b0(xa7 xa7Var, long j, long j2, long j3, hd7 hd7Var) {
        j2d j2dVar;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty) && !(messageMedia instanceof TLRPC.TL_messageMediaWebPage) && !(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (fj3.B(j)) {
                    TLRPC.Message message2 = xa7Var.k;
                    if (message2.peer_id != null) {
                        TLRPC.MessageMedia messageMedia2 = message2.media;
                        if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                            hashMap = new HashMap();
                            hashMap.put("parentObject", "sent_" + xa7Var.k.peer_id.channel_id + "_" + xa7Var.j1() + "_" + xa7.E0(xa7Var.k) + "_" + xa7Var.D + "_" + xa7Var.a2());
                        }
                    }
                }
                HashMap hashMap2 = hashMap;
                TLRPC.Message message3 = xa7Var.k;
                TLRPC.MessageMedia messageMedia3 = message3.media;
                TLRPC.Photo photo = messageMedia3.photo;
                if (photo instanceof TLRPC.TL_photo) {
                    tfa d = tfa.d(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, xa7Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, xa7Var, null, false, false);
                    d.S = j2;
                    d.T = j3;
                    d.V = hd7Var;
                    q0(d);
                    return;
                }
                TLRPC.Document document = messageMedia3.document;
                if (document instanceof TLRPC.TL_document) {
                    tfa g = tfa.g((TLRPC.TL_document) document, null, message3.attachPath, j, xa7Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, xa7Var, null, false);
                    g.S = j2;
                    g.T = j3;
                    g.V = hd7Var;
                    q0(g);
                } else if (!(messageMedia3 instanceof TLRPC.TL_messageMediaVenue) && !(messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                    if (messageMedia3.phone_number != null) {
                        TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                        TLRPC.MessageMedia messageMedia4 = xa7Var.k.media;
                        tL_userContact_old2.phone = messageMedia4.phone_number;
                        tL_userContact_old2.first_name = messageMedia4.first_name;
                        tL_userContact_old2.last_name = messageMedia4.last_name;
                        tL_userContact_old2.id = messageMedia4.user_id;
                        tfa b = tfa.b(tL_userContact_old2, j, xa7Var.C, null, null, null, true, 0, 0);
                        b.T = j3;
                        b.V = hd7Var;
                        b.S = j2;
                        q0(b);
                    } else if (!fj3.B(j)) {
                        p0(ss6.t(xa7Var), j, true, false, true, 0, 0, null, -1, j2, j3, hd7Var);
                    }
                } else {
                    tfa e = tfa.e(messageMedia3, j, xa7Var.C, null, null, null, true, 0);
                    e.S = j2;
                    e.T = j3;
                    e.V = hd7Var;
                    q0(e);
                }
            } else if (message.message != null) {
                if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                    j2dVar = messageMedia.webpage;
                } else {
                    j2dVar = null;
                }
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < xa7Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = xa7Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                tfa c = tfa.c(xa7Var.k.message, j, xa7Var.C, null, j2dVar, true, arrayList, null, null, true, 0, 0, null, false);
                c.S = j2;
                c.T = j3;
                c.V = hd7Var;
                q0(c);
            } else if (fj3.B(j)) {
                p0(ss6.t(xa7Var), j, true, false, true, 0, 0, null, -1, j2, j3, hd7Var);
            }
        }
    }

    public final void c(y2e y2eVar, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = y2eVar.reply_to;
            if (t6cVar != null) {
                if (t6cVar instanceof v6c) {
                    t6cVar.monoforum_peer_id = n1;
                    t6cVar.flags |= 32;
                    return;
                }
                return;
            }
            t6c t6cVar2 = new t6c();
            y2eVar.reply_to = t6cVar2;
            t6cVar2.monoforum_peer_id = n1;
            y2eVar.flags |= 1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size != 0 && sparseArray.size() == 0) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new lj7(messagesStorage, (byte) 27));
        }
    }

    public final void d(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = tL_messages_sendMedia.reply_to;
            if (t6cVar != null) {
                if (t6cVar instanceof v6c) {
                    t6cVar.monoforum_peer_id = n1;
                    t6cVar.flags |= 32;
                    return;
                }
                return;
            }
            t6c t6cVar2 = new t6c();
            tL_messages_sendMedia.reply_to = t6cVar2;
            t6cVar2.monoforum_peer_id = n1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void d0(String str, hfa hfaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(hfaVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = tL_messages_sendMessage.reply_to;
            if (t6cVar != null) {
                if (t6cVar instanceof v6c) {
                    t6cVar.monoforum_peer_id = n1;
                    t6cVar.flags |= 32;
                    return;
                }
                return;
            }
            t6c t6cVar2 = new t6c();
            tL_messages_sendMessage.reply_to = t6cVar2;
            t6cVar2.monoforum_peer_id = n1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void e0(TLRPC.Message message, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            nm.h3(new zda(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(xa7 xa7Var) {
        ArrayList t = ss6.t(xa7Var);
        if (xa7Var != null && xa7Var.D == 29) {
            hfa hfaVar = null;
            for (Map.Entry entry : this.a.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                for (int i = 0; i < arrayList.size(); i++) {
                    hfa hfaVar2 = (hfa) arrayList.get(i);
                    if (hfaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= hfaVar2.x.size()) {
                                break;
                            } else if (((xa7) hfaVar2.x.get(i2)).j1() == xa7Var.j1()) {
                                hfaVar = hfaVar2;
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (hfaVar == null) {
                    }
                }
            }
            if (hfaVar != null) {
                t.clear();
                t.addAll(hfaVar.x);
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
            if (!z && !z2 && !xa7.p3(message)) {
                long E0 = xa7.E0(message);
                xo6 xo6Var = this.f;
                xo6Var.k(E0, Integer.valueOf(((Integer) xo6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(yv7.p1, new Object[0]);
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
        xa7 xa7Var;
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
            xa7 xa7Var2 = (xa7) arrayList.get(i8);
            if (xa7Var2.r1) {
                i3 = 1;
            } else {
                i3 = i6;
            }
            long E0 = xa7.E0(xa7Var2.k);
            arrayList4.add(Integer.valueOf(xa7Var2.j1()));
            if (xa7.n4(xa7Var2.k)) {
                i7 = xa7.N1(xa7Var2.k);
            }
            TLRPC.Message h0 = h0(xa7Var2.j1(), xa7Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            o5b v = o5b.v(this.currentAccount, z);
            j5b j5bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (j5bVar != null && j5bVar.b == xa7.E0(xa7Var2.k)) {
                j5b j5bVar2 = v.N;
                int j1 = xa7Var2.j1();
                i5b i5bVar = j5bVar2.p;
                h41 h41Var = j5bVar2.d;
                i4 = i8;
                HashSet hashSet = j5bVar2.k;
                j = E0;
                if (!j5bVar2.n && !j5bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            xa7Var = (xa7) it.next();
                            Iterator it2 = it;
                            if (xa7Var.j1() == j1) {
                                hashSet.remove(xa7Var);
                                break;
                            }
                            it = it2;
                        } else {
                            xa7Var = null;
                            break;
                        }
                    }
                    if (hashSet.isEmpty()) {
                        j5bVar2.n = true;
                        j5bVar2.c.b();
                        v.N = null;
                    } else {
                        j5bVar2.g--;
                        if (xa7Var != null && (message = xa7Var.k) != null) {
                            j5bVar2.h -= message.paid_message_stars;
                        }
                        n5b n5bVar = j5bVar2.f;
                        if (n5bVar != null) {
                            n5bVar.b = 3000L;
                            nm.r(i5bVar);
                            nm.i3(i5bVar, 3000L);
                        }
                        vo voVar = h41Var.b;
                        int i9 = j5bVar2.g;
                        if (i9 == 1) {
                            G = ki6.M0(2131747268, null);
                            i5 = 0;
                        } else {
                            i5 = 0;
                            G = ki6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        voVar.setText(G);
                        h41Var.c.setText(nm.X2(ki6.H(',', "PaidMessageSentSubtitle", Math.max(i5, (int) j5bVar2.h))));
                        h41Var.a.d();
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
                        hfa hfaVar = (hfa) arrayList6.get(i10);
                        if (hfaVar.e == 4) {
                            xa7 xa7Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 < hfaVar.x.size()) {
                                    xa7Var3 = (xa7) hfaVar.x.get(i11);
                                    if (xa7Var3.j1() == xa7Var2.j1()) {
                                        i0(xa7Var2.j1(), xa7Var2.r1);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    i11 = -1;
                                    break;
                                }
                            }
                            if (i11 >= 0) {
                                hfaVar.x.remove(i11);
                                hfaVar.z.remove(i11);
                                hfaVar.B.remove(i11);
                                if (!hfaVar.y.isEmpty()) {
                                    hfaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = hfaVar.c;
                                if (tLMethod instanceof y2e) {
                                    ((y2e) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                                                up8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) hfaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof bud) {
                                        TLRPC.InputMedia inputMedia3 = ((bud) tLMethod).media;
                                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia3).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia4 = ((bud) tLMethod).media;
                                            if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                up8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) hfaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(xa7Var2);
                                String str = (String) hfaVar.E.get(xa7Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (hfaVar.x.isEmpty()) {
                                    hfaVar.d();
                                } else {
                                    if (hfaVar.G == xa7Var2.j1()) {
                                        xa7 xa7Var4 = (xa7) h50.g(1, hfaVar.x);
                                        hfaVar.G = xa7Var4.j1();
                                        xa7Var4.k.params.put("final", "1");
                                        rcd rcdVar = new rcd();
                                        rcdVar.messages.add(xa7Var4.k);
                                        getMessagesStorage().m1(-2, 0, i3, hfaVar.a, 0L, rcdVar, false);
                                    }
                                    if (!arrayList3.contains(hfaVar)) {
                                        arrayList3.add(hfaVar);
                                    }
                                }
                            }
                        } else if (hfaVar.m.j1() == xa7Var2.j1()) {
                            i0(xa7Var2.j1(), xa7Var2.r1);
                            arrayList6.remove(i10);
                            hfaVar.d();
                            MediaController.x().c(hfaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (hfaVar.d != null) {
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
                xt5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((hfa) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((xa7) arrayList.get(0)).l3() && ((xa7) arrayList.get(0)).D1 != null) {
            k0((xa7) arrayList.get(0));
        } else if (arrayList.size() != 1 || !((xa7) arrayList.get(0)).l3() || !((xa7) arrayList.get(0)).f4()) {
            if (!arrayList.isEmpty() && xa7.q5(((xa7) arrayList.get(0)).k)) {
                i2 = 9;
            } else if (!arrayList.isEmpty() && xa7.n4(((xa7) arrayList.get(0)).k)) {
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

    public final void g0(xa7 xa7Var) {
        boolean z;
        if (xa7Var != null && xa7Var.j1() <= 0 && !xa7Var.r1) {
            TLRPC.Message message = xa7Var.k;
            int i = message.id;
            SparseArray sparseArray = this.e;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            sparseArray.put(message.id, message);
            if (!z && !xa7.p3(message)) {
                long E0 = xa7.E0(message);
                xo6 xo6Var = this.h;
                xo6Var.k(E0, Integer.valueOf(((Integer) xo6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(yv7.p1, new Object[0]);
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
                long E0 = xa7.E0(message2);
                xo6 xo6Var = this.f;
                Integer num = (Integer) xo6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        xo6Var.l(E0);
                    } else {
                        xo6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(yv7.p1, new Object[0]);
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
                long E0 = xa7.E0(message);
                xo6 xo6Var = this.h;
                Integer num = (Integer) xo6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        xo6Var.l(E0);
                    } else {
                        xo6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(yv7.p1, new Object[0]);
                }
            }
        }
    }

    public final boolean j0(long j, xa7 xa7Var, boolean z) {
        long j2;
        int i = 0;
        if (xa7Var.j1() >= 0) {
            if (xa7Var.l3()) {
                s(xa7Var, null, null, null, null, null, null, null, true, xa7Var.D2(), xa7Var);
                return false;
            }
        } else {
            TLRPC.Message message = xa7Var.k;
            ibc ibcVar = message.action;
            if (ibcVar instanceof ucc) {
                if (z) {
                    k(xa7Var, null, false);
                }
            } else {
                boolean z2 = ibcVar instanceof TLRPC.TL_messageEncryptedAction;
                int i2 = yv7.r;
                if (z2) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (xa7.E0(message) & 4294967295L)));
                    if (c1 == null) {
                        getMessagesStorage().R0(xa7Var.r1 ? 1 : 0, xa7Var.k);
                        xa7Var.k.send_state = 2;
                        getNotificationCenter().k(yv7.L, Integer.valueOf(xa7Var.j1()));
                        c0(xa7Var.j1());
                        return false;
                    }
                    TLRPC.Message message2 = xa7Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = xa7Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(c1, xa7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(c1, null, xa7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(c1, xa7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(c1, xa7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(c1, null, xa7Var.k);
                        return true;
                    } else {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                            y5a secretChatHelper = getSecretChatHelper();
                            TLRPC.Message message3 = xa7Var.k;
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
                                    xa7 xa7Var2 = new xa7(secretChatHelper.currentAccount, message3, false, false);
                                    xa7Var2.k.send_state = 1;
                                    xa7Var2.Y1 = true;
                                    secretChatHelper.getMessagesController().G5(0, message3.dialog_id, ss6.t(xa7Var2));
                                    secretChatHelper.getNotificationCenter().k(i2, new Object[0]);
                                }
                                TLRPC.Message message4 = message3;
                                tL_decryptedMessageService.random_id = message4.random_id;
                                secretChatHelper.j(tL_decryptedMessageService, message4, c1, null, null, null);
                                return true;
                            }
                        } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                            if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                                getSecretChatHelper().y(c1, 0, 0, xa7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                                getSecretChatHelper().s(c1, xa7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                                getSecretChatHelper().p(c1, xa7Var.k, 0L);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                                getSecretChatHelper().x(c1, xa7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                                getSecretChatHelper().q(c1, xa7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                                getSecretChatHelper().v(c1, xa7Var.k);
                            }
                        }
                        return true;
                    }
                }
                if (ibcVar instanceof udc) {
                    qzc b2 = getMessagesController().b2(Long.valueOf(xa7.E0(xa7Var.k)));
                    int S1 = xa7Var.S1();
                    TLRPC.Message message5 = xa7Var.k;
                    if (b2 != null && S1 != 0 && b2.id != getUserConfig().e()) {
                        ?? tLMethod = new TLMethod();
                        ?? tLObject = new TLObject();
                        tLMethod.peer = tLObject;
                        tLObject.access_hash = b2.access_hash;
                        tLObject.user_id = b2.id;
                        if (message5 != null) {
                            t6c t6cVar = new t6c();
                            t6cVar.reply_to_msg_id = S1;
                            tLMethod.reply_to = t6cVar;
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
                            message5.action = new ibc();
                            getUserConfig().u(false);
                        }
                        tLMethod.random_id = message5.random_id;
                        xa7 xa7Var3 = new xa7(this.currentAccount, message5, false, true);
                        xa7Var3.k.send_state = 1;
                        xa7Var3.Y1 = true;
                        getMessagesController().G5(0, message5.dialog_id, ss6.t(xa7Var3));
                        getNotificationCenter().k(i2, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().o1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(tLMethod, xa7Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(xa7Var.j1(), xa7Var);
                }
                long E0 = xa7.E0(xa7Var.k);
                TLRPC.Message message6 = xa7Var.k;
                String str = message6.attachPath;
                TLRPC.ReplyMarkup replyMarkup = message6.reply_markup;
                HashMap<String, String> hashMap = message6.params;
                boolean z3 = !message6.silent;
                if (xa7Var.r1) {
                    i = message6.date;
                }
                tfa d = tfa.d(null, null, null, null, null, null, null, null, null, null, E0, str, null, null, null, true, xa7Var, null, replyMarkup, hashMap, z3, i, 0, 0, null, null, false, false);
                TLRPC.Message message7 = xa7Var.k;
                if (message7 != null) {
                    q6c q6cVar = message7.quick_reply_shortcut;
                    if (q6cVar instanceof r6c) {
                        d.O = ((r6c) q6cVar).shortcut;
                    }
                    d.P = xa7.N1(message7);
                    message7 = xa7Var.k;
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

    public final void k(xa7 xa7Var, ezc ezcVar, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<zsc> arrayList;
        if (xa7Var == null) {
            return;
        }
        long E0 = xa7.E0(xa7Var.k);
        long j = xa7Var.k.random_id;
        boolean z2 = true;
        if (ezcVar != null) {
            ArrayList<zsc> arrayList2 = ezcVar.updates;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    zsc zscVar = arrayList2.get(i2);
                    i2++;
                    zsc zscVar2 = zscVar;
                    if (zscVar2 instanceof uvc) {
                        uvc uvcVar = (uvc) zscVar2;
                        arrayList = arrayList2;
                        if (uvcVar.random_id == j) {
                            i = uvcVar.id;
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
            for (int i3 = 0; i3 < ezcVar.updates.size(); i3++) {
                zsc zscVar3 = ezcVar.updates.get(i3);
                if (zscVar3 instanceof gwc) {
                    gwc gwcVar = (gwc) zscVar3;
                    message2 = gwcVar.message;
                    if ((message2.action instanceof ucc) && message2.out && fj3.n(message2.peer_id) == E0 && (i == 0 || message2.id == i)) {
                        ezcVar.updates.remove(i3);
                        Utilities.d.b(new nda(this, gwcVar, (byte) 2));
                        break;
                    }
                }
            }
            message2 = null;
            if (message2 != null) {
                for (int size2 = ezcVar.updates.size() - 1; size2 >= 0; size2--) {
                    zsc zscVar4 = ezcVar.updates.get(size2);
                    if ((zscVar4 instanceof uvc) && ((uvc) zscVar4).random_id == j) {
                        ezcVar.updates.remove(size2);
                    }
                }
            }
            message = message2;
        } else {
            i = 0;
            message = null;
        }
        int i4 = xa7Var.k.local_id;
        if (i4 >= 0) {
            i4 = xa7Var.j1();
        }
        int i5 = i4;
        if (message == null) {
            if (xa7Var.j1() > 0) {
                c0(i5);
                h0(i5, false);
                return;
            }
            if (!z && i == 0) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.id = i5;
                tL_messageService.dialog_id = E0;
                getMessagesStorage().R0(0, tL_messageService);
                xa7Var.k.send_state = 2;
                xa7Var.M1 = true;
                getNotificationCenter().k(yv7.L, Integer.valueOf(i5));
            } else {
                xl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ag7(messagesStorage, j, E0, Integer.valueOf(i5), i5, xa7Var.k.date));
                xa7Var.k.send_state = 0;
                xa7Var.M1 = true;
                getNotificationCenter().k(yv7.I, Integer.valueOf(i5));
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
            num = Integer.valueOf(getMessagesStorage().V(E0, true));
            getMessagesController().V.put(Long.valueOf(E0), num);
        }
        if (num.intValue() >= message.id) {
            z2 = false;
        }
        message.unread = z2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(message);
        getMessagesStorage().a.b(new og7(this, j, E0, i5, message, arrayList3, xa7Var));
    }

    public final void k0(xa7 xa7Var) {
        xa7Var.q1 = true;
        TLRPC.Message message = xa7Var.k;
        message.media = xa7Var.D1;
        message.message = xa7Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = xa7Var.F1;
        message.entities = arrayList;
        message.attachPath = xa7Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        xa7Var.D1 = null;
        xa7Var.C1 = null;
        xa7Var.F1 = null;
        xa7Var.G1 = null;
        xa7Var.r0 = null;
        xa7Var.D = -1;
        xa7Var.a6();
        xa7Var.z = null;
        if (xa7Var.D != 0) {
            xa7Var.l0();
        } else {
            xa7Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(xa7Var.k);
        getMessagesStorage().o1(arrayList2, false, true, false, 0, false, xa7Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(yv7.o0, Long.valueOf(xa7.E0(xa7Var.k)), ss6.t(xa7Var));
    }

    public final void m0(boolean r18, defpackage.xa7 r19, org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto r20, defpackage.y2c r21, org.telegram.ui.TwoStepVerificationActivity r22, defpackage.yv1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.m0(boolean, xa7, org.telegram.tgnet.tl.TL_keyboard$KeyboardButtonProto, y2c, org.telegram.ui.TwoStepVerificationActivity, yv1):void");
    }

    public final void n0(xa7 xa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        if (xa7Var != null && keyboardButtonProto != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(xa7.E0(xa7Var.k));
            sb.append("_");
            sb.append(xa7Var.j1());
            sb.append("_");
            sb.append(Utilities.f(keyboardButtonProto.getData()));
            sb.append("_");
            if (njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                str = "1";
            } else {
                str = "0";
            }
            sb.append(str);
            this.n.put(sb.toString(), xa7Var);
            this.K.p();
        }
    }

    public final v6c o(TLRPC.TL_messageReplyHeader tL_messageReplyHeader) {
        ?? t6cVar = new t6c();
        t6cVar.reply_to_msg_id = tL_messageReplyHeader.reply_to_msg_id;
        int i = tL_messageReplyHeader.flags;
        if ((i & 2) != 0) {
            t6cVar.flags |= 1;
            t6cVar.top_msg_id = tL_messageReplyHeader.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            t6cVar.flags |= 2;
            t6cVar.reply_to_peer_id = gj7.w1(this.currentAccount).p1(tL_messageReplyHeader.reply_to_peer_id);
        }
        if (tL_messageReplyHeader.quote) {
            ArrayList<TL_iv.RichText> arrayList = tL_messageReplyHeader.quote_rich;
            if (arrayList != null) {
                t6cVar.quote_rich = arrayList;
            } else if ((tL_messageReplyHeader.flags & 64) != 0) {
                t6cVar.flags |= 4;
                t6cVar.quote_text = tL_messageReplyHeader.quote_text;
            }
            if (arrayList == null && (tL_messageReplyHeader.flags & 128) != 0) {
                t6cVar.flags |= 8;
                t6cVar.quote_entities = tL_messageReplyHeader.quote_entities;
            }
            if ((tL_messageReplyHeader.flags & 1024) != 0) {
                t6cVar.flags |= 16;
                t6cVar.quote_offset = tL_messageReplyHeader.quote_offset;
            }
        }
        if ((tL_messageReplyHeader.flags & 2048) != 0) {
            t6cVar.flags |= 64;
            t6cVar.todo_item_id = tL_messageReplyHeader.todo_item_id;
        }
        byte[] bArr = tL_messageReplyHeader.poll_option;
        if (bArr != null) {
            t6cVar.poll_option = bArr;
        }
        return t6cVar;
    }

    public final void o0(p5c p5cVar, TLRPC.TL_inputMediaGame tL_inputMediaGame, long j, long j2) {
        long D;
        NativeByteBuffer nativeByteBuffer;
        if (p5cVar != null && tL_inputMediaGame != null) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
            tL_messages_sendMedia.peer = p5cVar;
            boolean z = p5cVar instanceof r5c;
            int i = this.currentAccount;
            if (z) {
                tL_messages_sendMedia.silent = gj7.w1(i).c4.getBoolean("silent_" + (-p5cVar.channel_id), false);
            } else if (p5cVar instanceof v5c) {
                tL_messages_sendMedia.silent = gj7.w1(i).c4.getBoolean("silent_" + (-p5cVar.chat_id), false);
            } else {
                tL_messages_sendMedia.silent = gj7.w1(i).c4.getBoolean("silent_" + p5cVar.user_id, false);
            }
            if (j != 0) {
                D = j;
            } else {
                D = D();
            }
            tL_messages_sendMedia.random_id = D;
            tL_messages_sendMedia.message = "";
            tL_messages_sendMedia.media = tL_inputMediaGame;
            long M2 = pe2.M(getMessagesController().O0(Long.valueOf(p5cVar.chat_id)), getMessagesController().P0(p5cVar.chat_id), false);
            if (M2 != b6f.h(this.currentAccount).e()) {
                tL_messages_sendMedia.send_as = getMessagesController().n1(M2);
            }
            long Q1 = getMessagesController().Q1(fj3.m(p5cVar));
            if (Q1 <= 0) {
                Q1 = fj3.j(getMessagesController().T2(fj3.m(p5cVar)));
            }
            if (Q1 > 0) {
                tL_messages_sendMedia.flags |= 2097152;
                tL_messages_sendMedia.allow_paid_stars = Q1;
            }
            if (j2 == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(p5cVar.getObjectSize() + tL_inputMediaGame.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                }
                try {
                    nativeByteBuffer.writeInt32(3);
                    nativeByteBuffer.writeInt64(j);
                    p5cVar.serializeToStream(nativeByteBuffer);
                    tL_inputMediaGame.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    tg4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j2 = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_sendMedia, new vw2(this, j2, (byte) 6));
                }
                j2 = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_sendMedia, new vw2(this, j2, (byte) 6));
        }
    }

    public final c7c p(TL_stories.StoryItem storyItem) {
        ?? t6cVar = new t6c();
        t6cVar.story_id = storyItem.id;
        t6cVar.peer = getMessagesController().n1(storyItem.dialogId);
        return t6cVar;
    }

    public final int p0(final java.util.ArrayList r61, long r62, final boolean r64, final boolean r65, final boolean r66, final int r67, final int r68, final defpackage.xa7 r69, final int r70, long r71, final long r73, final defpackage.hd7 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.p0(java.util.ArrayList, long, boolean, boolean, boolean, int, int, xa7, int, long, long, hd7):int");
    }

    public final void q0(defpackage.tfa r107) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.q0(tfa):void");
    }

    public final void r0(xa7 xa7Var, ArrayList arrayList, id9 id9Var, boolean z, boolean z2, e eVar, hr1 hr1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (xa7Var != null && eVar != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.reaction = new ArrayList<>();
            TLRPC.Message message = xa7Var.k;
            if (message.isThreadMessage && message.fwd_from != null) {
                tLMethod.peer = getMessagesController().n1(xa7Var.d1());
                tLMethod.msg_id = xa7Var.k.fwd_from.saved_from_msg_id;
            } else {
                tLMethod.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
                tLMethod.msg_id = xa7Var.j1();
            }
            tLMethod.add_to_recent = z2;
            if (z2 && id9Var != null) {
                ArrayList arrayList2 = sy6.e0(this.currentAccount).I1;
                if (id9Var.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji.emoticon = id9Var.f;
                    tL_reactionCustomEmoji = tL_reactionEmoji;
                } else {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji2.document_id = id9Var.g;
                    tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                }
                arrayList2.add(0, tL_reactionCustomEmoji);
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    id9 id9Var2 = (id9) arrayList.get(i);
                    if (id9Var2.g != 0) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji3.document_id = id9Var2.g;
                        tLMethod.reaction.add(tL_reactionCustomEmoji3);
                        tLMethod.flags |= 1;
                    } else if (id9Var2.f != null) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji2.emoticon = id9Var2.f;
                        tLMethod.reaction.add(tL_reactionEmoji2);
                        tLMethod.flags |= 1;
                    }
                }
            }
            if (z) {
                tLMethod.flags |= 2;
                tLMethod.big = true;
            }
            getConnectionsManager().sendRequest(tLMethod, new eh7(this, hr1Var, (byte) 22));
        }
    }

    public final void s(defpackage.xa7 r31, org.telegram.tgnet.TLRPC.TL_inputPollAnswer r32, org.telegram.tgnet.TLRPC.TL_photo r33, defpackage.daf r34, org.telegram.tgnet.TLRPC.TL_document r35, java.lang.String r36, org.telegram.tgnet.TLRPC.PhotoSize r37, java.util.HashMap r38, boolean r39, boolean r40, java.lang.Object r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.s(xa7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, org.telegram.tgnet.TLRPC$TL_photo, daf, org.telegram.tgnet.TLRPC$TL_document, java.lang.String, org.telegram.tgnet.TLRPC$PhotoSize, java.util.HashMap, boolean, boolean, java.lang.Object):void");
    }

    public final void s0(defpackage.hfa r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.s0(hfa, boolean):void");
    }

    public final void t(xa7 xa7Var, e eVar, int i, int i2) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (xa7.p3(xa7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
            tL_editMessage2.id = xa7.T(xa7Var.j1());
            tL_editMessage2.receiver_id = new TLObject();
            tL_editMessage2.welcome = true;
            tL_editMessage = tL_editMessage2;
        } else {
            cxd cxdVar = new cxd();
            cxdVar.id = xa7Var.j1();
            tL_editMessage = cxdVar;
        }
        tL_editMessage.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
        TLRPC.Message message = xa7Var.k;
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
        getConnectionsManager().sendRequest(tL_editMessage, new zv8(this, eVar, tL_editMessage, (byte) 10));
    }

    public final void t0(TLRPC.Document document, String str, long j, xa7 xa7Var, xa7 xa7Var2, TL_stories.StoryItem storyItem, pv1 pv1Var, sa7 sa7Var, boolean z, int i, int i2, boolean z2, Object obj, fda fdaVar, long j2, long j3, hd7 hd7Var) {
        u0(document, str, j, null, null, xa7Var, xa7Var2, storyItem, pv1Var, sa7Var, z, i, i2, z2, obj, fdaVar, j2, j3, hd7Var, false);
    }

    public final void u(xa7 xa7Var, ylc ylcVar, ArrayList arrayList, e eVar, boolean z) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (xa7Var != null && ylcVar != null && xa7Var.k != null) {
            if (xa7Var.l3() && xa7Var.k.reqId != 0) {
                getConnectionsManager().cancelRequest(xa7Var.k.reqId, true);
                xa7Var.k.reqId = 0;
            }
            if (xa7.p3(xa7Var.k)) {
                TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
                tL_editMessage2.id = xa7.T(xa7Var.j1());
                tL_editMessage2.receiver_id = new TLObject();
                tL_editMessage2.welcome = true;
                tL_editMessage = tL_editMessage2;
            } else {
                cxd cxdVar = new cxd();
                cxdVar.id = xa7Var.j1();
                tL_editMessage = cxdVar;
            }
            cxd cxdVar2 = tL_editMessage;
            cxdVar2.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
            cxdVar2.rich_message = l0(ylcVar, arrayList);
            int i = cxdVar2.flags;
            int i2 = 8388608 | i;
            cxdVar2.flags = i2;
            if (xa7Var.r1) {
                cxdVar2.schedule_date = xa7Var.k.date;
                i2 = 8421376 | i;
                cxdVar2.flags = i2;
            }
            TLRPC.Message message = xa7Var.k;
            if ((message.flags & 1073741824) != 0) {
                cxdVar2.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
                cxdVar2.flags = i2 | 131072;
            }
            message.rich_message = ylcVar;
            message.send_state = 3;
            int sendRequest = getConnectionsManager().sendRequest(cxdVar2, new bi2(this, z, xa7Var, cxdVar2, eVar, (byte) 4));
            TLRPC.Message message2 = xa7Var.k;
            if (message2 != null) {
                message2.reqId = sendRequest;
            }
            getNotificationCenter().k(yv7.o0, Long.valueOf(xa7.E0(xa7Var.k)), ss6.t(xa7Var));
        }
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final daf dafVar, final xa7 xa7Var, final xa7 xa7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final sa7 sa7Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final fda fdaVar, final long j2, final long j3, final hd7 hd7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (fj3.B(j)) {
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
                TLRPC.PhotoSize y = og4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    og4.I(this.currentAccount);
                    File M2 = og4.M(y, null, true, true);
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
                            tg4.g(e, true);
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
            if (xa7.F3(document2, false)) {
                M.b(new Runnable() {
                    @Override
                    public final void run() {
                        String str2;
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = yt5.b(document3).q(null, null, false);
                        if ("video/mp4".equals(document3.mime_type)) {
                            str2 = ".mp4";
                        } else if ("video/x-matroska".equals(document3.mime_type)) {
                            str2 = ".mkv";
                        } else {
                            str2 = "";
                        }
                        File file = new File(og4.B(3), rh4.q(q, str2));
                        if (!file.exists()) {
                            file = new File(og4.B(2), rh4.q(q, str2));
                        }
                        final vfa vfaVar = vfa.this;
                        vfa.v(vfaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {vfa.C(vfaVar.getAccountInstance(), og4.y(document3.thumbs, 320, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final daf dafVar2 = dafVar;
                        final xa7 xa7Var3 = xa7Var;
                        final xa7 xa7Var4 = xa7Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final sa7 sa7Var2 = sa7Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final pv1 pv1Var2 = pv1Var;
                        final fda fdaVar2 = fdaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final hd7 hd7Var2 = hd7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                daf dafVar3;
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        xt5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                String str3 = null;
                                if (fj3.B(j7)) {
                                    dafVar3 = null;
                                } else {
                                    dafVar3 = dafVar2;
                                }
                                tfa g = tfa.g(tL_document, dafVar3, null, j7, xa7Var3, xa7Var4, null, null, null, null, z4, i4, i5, 0, obj2, sa7Var2, false);
                                g.H = storyItem2;
                                g.J = pv1Var2;
                                g.K = fdaVar2;
                                g.S = j5;
                                g.T = j6;
                                g.V = hd7Var2;
                                CharSequence charSequence3 = charSequence2;
                                if (charSequence3 != null) {
                                    str3 = charSequence3.toString();
                                }
                                g.b = str3;
                                g.L = z5;
                                vfa.this.q0(g);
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
            tfa g = tfa.g((TLRPC.TL_document) document2, null, null, j, xa7Var, xa7Var2, null, null, null, hashMap, z, i, i2, 0, obj, sa7Var, z2);
            g.H = storyItem;
            g.J = pv1Var;
            g.K = fdaVar;
            g.S = j2;
            g.T = j3;
            g.V = hd7Var;
            g.L = z3;
            q0(g);
        }
    }

    public final int v0(xa7 xa7Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (xa7Var != null) {
            String str = "poll_" + xa7Var.I1();
            if (!this.r.containsKey(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.options = new ArrayList<>();
                tLMethod.msg_id = xa7Var.j1();
                tLMethod.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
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
                return getConnectionsManager().sendRequest(tLMethod, new rv0(this, xa7Var, str, runnable, (byte) 19));
            }
        }
        return 0;
    }

    public final hfa x(int i, long j) {
        int i2;
        hfa hfaVar = null;
        int i3 = Integer.MIN_VALUE;
        for (Map.Entry entry : this.a.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                hfa hfaVar2 = (hfa) arrayList.get(i4);
                byte b = hfaVar2.e;
                if ((b == 4 || b == 0) && hfaVar2.a == j) {
                    xa7 xa7Var = hfaVar2.m;
                    if (xa7Var != null) {
                        i2 = xa7Var.j1();
                    } else {
                        ArrayList arrayList2 = hfaVar2.x;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            i2 = ((xa7) h50.g(1, hfaVar2.x)).j1();
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 != 0 && i2 > i && hfaVar == null && i3 < i2) {
                        hfaVar = hfaVar2;
                        i3 = i2;
                    }
                }
            }
        }
        return hfaVar;
    }

    public final void y0(defpackage.xa7 r28, org.telegram.tgnet.TLRPC.Message r29, int r30, java.util.List r31, boolean r32, int r33, java.util.HashMap r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.y0(xa7, org.telegram.tgnet.TLRPC$Message, int, java.util.List, boolean, int, java.util.HashMap):void");
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = xt5.H(str, uri, nm.b1(z), nm.b1(z), true);
        if (H == null) {
            H = xt5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = xt5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = xt5.X(null, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(z), nm.b1(z), 99, false, 101, 101, false);
        } else {
            X = xt5.X(null, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(z), nm.b1(z), 80, false, 101, 101, false);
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

    public final void z0(hfa hfaVar, TLRPC.InputMedia inputMedia, k3c k3cVar, String str) {
        int i = yv7.Y1;
        if (inputMedia != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.media = inputMedia;
            TLMethod tLMethod2 = hfaVar.c;
            if (tLMethod2 instanceof y2e) {
                y2e y2eVar = (y2e) tLMethod2;
                tLMethod.peer = y2eVar.peer;
                int i2 = 0;
                while (true) {
                    if (i2 >= y2eVar.multi_media.size()) {
                        break;
                    } else if (y2eVar.multi_media.get(i2).media == inputMedia) {
                        e0((TLRPC.Message) hfaVar.z.get(i2), hfaVar.H);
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
                                e0((TLRPC.Message) hfaVar.z.get(i3), hfaVar.H);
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
                            int a = up8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= hfaVar.C.size()) {
                                    break;
                                } else if (((Integer) hfaVar.C.get(i4)).intValue() == a) {
                                    e0((TLRPC.Message) hfaVar.z.get(i4), hfaVar.H);
                                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                if (tLMethod2 instanceof bud) {
                    bud budVar = (bud) tLMethod2;
                    TLRPC.InputMedia inputMedia4 = budVar.media;
                    if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tLMethod.peer = budVar.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= tL_inputMediaPaidMedia2.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia2.extended_media.get(i5) == inputMedia) {
                                e0((TLRPC.Message) hfaVar.z.get(i5), hfaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        bud budVar2 = (bud) tLMethod2;
                        TLRPC.InputMedia inputMedia5 = budVar2.media;
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                            tLMethod.peer = budVar2.peer;
                            int a2 = up8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= hfaVar.C.size()) {
                                    break;
                                } else if (((Integer) hfaVar.C.get(i6)).intValue() == a2) {
                                    e0((TLRPC.Message) hfaVar.z.get(i6), hfaVar.H);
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
            getConnectionsManager().sendRequest(tLMethod, new pea(this, inputMedia, hfaVar, (byte) 1));
        } else if (k3cVar != null) {
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar.d;
            int i7 = 0;
            while (true) {
                if (i7 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                    break;
                } else if (tL_messages_sendEncryptedMultiMedia.files.get(i7) == k3cVar) {
                    e0((TLRPC.Message) hfaVar.z.get(i7), hfaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                } else {
                    i7++;
                }
            }
            s0(hfaVar, false);
        }
    }
}
