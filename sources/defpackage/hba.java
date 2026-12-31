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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
public final class hba extends jh0 implements ss7 {
    public static final tq3 M = new tq3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile hba[] O;
    public final bm6 H;
    public final HashMap I;
    public final HashMap J;
    public final sq K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final bm6 f;
    public final bm6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final bm6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new hba[4];
    }

    public hba(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new bm6();
        this.h = new bm6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new bm6();
        this.y = new HashMap();
        this.H = new bm6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new sq(new g88(this, (byte) 23));
        this.L = new HashMap();
        pm.h3(new d5a(this, (byte) 9));
    }

    public static void A0(fac facVar, SerializedData serializedData) {
        mfc mfcVar = facVar.media;
        if (mfcVar == null) {
            new mfc();
            serializedData.writeInt32(1038967584);
        } else {
            mfcVar.serializeToStream(serializedData);
        }
        String str = facVar.message;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        String str3 = facVar.attachPath;
        if (str3 != null) {
            str2 = str3;
        }
        serializedData.writeString(str2);
        int size = facVar.entities.size();
        serializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            facVar.entities.get(i).serializeToStream(serializedData);
        }
    }

    public static hba B(int i) {
        hba hbaVar;
        hba hbaVar2 = O[i];
        if (hbaVar2 == null) {
            synchronized (hba.class) {
                hbaVar = O[i];
                if (hbaVar == null) {
                    hba[] hbaVarArr = O;
                    hba hbaVar3 = new hba(i);
                    hbaVarArr[i] = hbaVar3;
                    hbaVar = hbaVar3;
                }
            }
            return hbaVar;
        }
        return hbaVar2;
    }

    public static String C(l5 l5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        String str;
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF Y1 = hc2.Y1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                le4.I(l5Var.a);
                File M2 = le4.M(photoSize, null, z2, true);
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
        return String.format(locale, str, Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (Y1.x / pm.p)), Integer.valueOf((int) (Y1.y / pm.p)));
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
        CharSequence q1 = pm.q1(charSequence);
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

    public static void J(java.util.ArrayList r86, final long r87, boolean r89, boolean r90, boolean r91, final defpackage.l5 r92, long r93, final defpackage.z77 r95, final defpackage.woc r96, final defpackage.z77 r97, final defpackage.z77 r98, final boolean r99, final int r100, final int r101, final defpackage.e0d r102, final defpackage.nu1 r103, final defpackage.v8a r104, final long r105, final boolean r107, final long r108, final long r110, final defpackage.ha7 r112, final defpackage.tn8 r113, boolean r114, defpackage.lh3 r115, final boolean r116) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.J(java.util.ArrayList, long, boolean, boolean, boolean, l5, long, z77, woc, z77, z77, boolean, int, int, e0d, nu1, v8a, long, boolean, long, long, ha7, tn8, boolean, lh3, boolean):void");
    }

    public static void Q(l5 l5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, z77 z77Var, z77 z77Var2, nu1 nu1Var, boolean z, int i, int i2, v8a v8aVar, long j2, long j3, long j4) {
        if (arrayList != null && !arrayList.isEmpty()) {
            trc trcVar = new trc();
            int i3 = 0;
            trcVar.rtl = false;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                wjc wjcVar = (wjc) obj;
                if (wjcVar != null) {
                    trcVar.blocks.add(wjcVar);
                }
            }
            if (!trcVar.blocks.isEmpty()) {
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    trcVar.photos.addAll(arrayList2);
                }
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    trcVar.documents.addAll(arrayList3);
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                ArrayList<wjc> arrayList5 = trcVar.blocks;
                int size2 = arrayList5.size();
                while (i3 < size2) {
                    wjc wjcVar2 = arrayList5.get(i3);
                    i3++;
                    j(wjcVar2, identityHashMap);
                }
                fba e = fba.e(null, null, null, null, null, null, null, null, null, null, j, null, z77Var, z77Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
                e.a0 = trcVar;
                e.b0 = arrayList4;
                e.J = nu1Var;
                e.K = v8aVar;
                e.Q = j2;
                e.T = j3;
                e.S = j4;
                B(l5Var.a).q0(e);
            }
        }
    }

    public static void R(final int i, final long j, final long j2, final long j3, final l5 l5Var, final nu1 nu1Var, final z77 z77Var, final z77 z77Var2, final v8a v8aVar, final pmb pmbVar, final e0d e0dVar, final HashMap hashMap, final e eVar, final boolean z) {
        fba b;
        tcd tcdVar;
        if (pmbVar != null) {
            amb ambVar = pmbVar.send_message;
            if (ambVar instanceof bmb) {
                new Thread(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.laa.run():void");
                    }
                }).run();
            } else if (ambVar instanceof nmb) {
                if (nth.B(j)) {
                    for (int i2 = 0; i2 < pmbVar.send_message.entities.size(); i2++) {
                        fec fecVar = pmbVar.send_message.entities.get(i2);
                        if (fecVar instanceof ffc) {
                            tcdVar = new tcd();
                            String str = pmbVar.send_message.message;
                            int i3 = fecVar.offset;
                            tcdVar.url = str.substring(i3, fecVar.length + i3);
                            break;
                        }
                    }
                }
                tcdVar = null;
                tcd tcdVar2 = tcdVar;
                amb ambVar2 = pmbVar.send_message;
                fba d = fba.d(ambVar2.message, j, z77Var, z77Var2, tcdVar2, !ambVar2.no_webpage, ambVar2.entities, ambVar2.reply_markup, hashMap, z, i, 0, null, false);
                d.K = v8aVar;
                d.J = nu1Var;
                d.S = j2;
                d.T = j3;
                B(l5Var.a).q0(d);
            } else if (ambVar instanceof mmb) {
                trc trcVar = ambVar.rich_message;
                fba e = fba.e(null, null, null, null, null, null, null, null, null, null, j, null, z77Var, z77Var2, null, true, null, null, ambVar.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                e.a0 = trcVar;
                e.K = v8aVar;
                e.J = nu1Var;
                e.S = j2;
                e.T = j3;
                B(l5Var.a).q0(e);
            } else if (ambVar instanceof omb) {
                omb ombVar = (omb) ambVar;
                ?? mfcVar = new mfc();
                mfcVar.width = ombVar.width;
                mfcVar.height = ombVar.height;
                mfcVar.payload = ombVar.payload;
                mfcVar.public_data = ombVar.public_data;
                mfcVar.public_data_hash = ombVar.public_data_hash;
                mfcVar.chat_data = ombVar.chat_data;
                mfcVar.widget_id = ombVar.widget_id;
                fba b2 = fba.b(mfcVar, j, z77Var, z77Var2, pmbVar.send_message.reply_markup, hashMap, z, i);
                b2.b = ombVar.message;
                b2.w = ombVar.entities;
                b2.L = ombVar.invert_media;
                b2.K = v8aVar;
                b2.J = nu1Var;
                b2.S = j2;
                b2.T = j3;
                B(l5Var.a).q0(b2);
            } else if (ambVar instanceof jmb) {
                mfc mfcVar2 = new mfc();
                amb ambVar3 = pmbVar.send_message;
                mfcVar2.geo = ambVar3.geo;
                mfcVar2.address = ambVar3.address;
                mfcVar2.title = ambVar3.title;
                mfcVar2.provider = ambVar3.provider;
                String str2 = ambVar3.venue_type;
                mfcVar2.venue_id = str2;
                mfcVar2.venue_type = str2;
                if (str2 == null) {
                    mfcVar2.venue_type = "";
                }
                fba b3 = fba.b(mfcVar2, j, z77Var, z77Var2, ambVar3.reply_markup, hashMap, z, i);
                b3.K = v8aVar;
                b3.J = nu1Var;
                b3.S = j2;
                b3.T = j3;
                B(l5Var.a).q0(b3);
            } else if (ambVar instanceof fmb) {
                if (ambVar.period == 0 && ambVar.proximity_notification_radius == 0) {
                    mfc mfcVar3 = new mfc();
                    amb ambVar4 = pmbVar.send_message;
                    mfcVar3.geo = ambVar4.geo;
                    mfcVar3.heading = ambVar4.heading;
                    b = fba.b(mfcVar3, j, z77Var, z77Var2, ambVar4.reply_markup, hashMap, z, i);
                } else {
                    mfc mfcVar4 = new mfc();
                    amb ambVar5 = pmbVar.send_message;
                    int i4 = ambVar5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    mfcVar4.period = i4;
                    mfcVar4.geo = ambVar5.geo;
                    mfcVar4.heading = ambVar5.heading;
                    mfcVar4.proximity_notification_radius = ambVar5.proximity_notification_radius;
                    b = fba.b(mfcVar4, j, z77Var, z77Var2, ambVar5.reply_markup, hashMap, z, i);
                }
                b.K = v8aVar;
                b.J = nu1Var;
                b.S = j2;
                b.T = j3;
                B(l5Var.a).q0(b);
            } else if (ambVar instanceof dmb) {
                s8d s8dVar = new s8d();
                amb ambVar6 = pmbVar.send_message;
                s8dVar.phone = ambVar6.phone_number;
                s8dVar.first_name = ambVar6.first_name;
                s8dVar.last_name = ambVar6.last_name;
                ?? tLObject = new TLObject();
                tLObject.text = pmbVar.send_message.vcard;
                tLObject.platform = "";
                tLObject.reason = "";
                s8dVar.restriction_reason.add(tLObject);
                fba c = fba.c(s8dVar, j, z77Var, z77Var2, pmbVar.send_message.reply_markup, hashMap, z, i, 0);
                c.K = v8aVar;
                c.J = nu1Var;
                c.S = j2;
                c.T = j3;
                B(l5Var.a).q0(c);
            } else if (ambVar instanceof imb) {
                if (!nth.B(j)) {
                    imb imbVar = (imb) pmbVar.send_message;
                    TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
                    tL_messageMediaInvoice.shipping_address_requested = imbVar.shipping_address_requested;
                    tL_messageMediaInvoice.test = imbVar.test;
                    tL_messageMediaInvoice.title = imbVar.title;
                    tL_messageMediaInvoice.description = imbVar.description;
                    ocd ocdVar = imbVar.photo;
                    if (ocdVar != null) {
                        tL_messageMediaInvoice.webPhoto = ocdVar;
                        tL_messageMediaInvoice.flags |= 1;
                    }
                    tL_messageMediaInvoice.currency = imbVar.currency;
                    tL_messageMediaInvoice.total_amount = imbVar.total_amount;
                    tL_messageMediaInvoice.start_param = "";
                    fba e2 = fba.e(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, z77Var, z77Var2, null, true, null, null, pmbVar.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                    e2.K = v8aVar;
                    e2.J = nu1Var;
                    e2.S = j2;
                    e2.T = j3;
                    B(l5Var.a).q0(e2);
                }
            } else if (ambVar instanceof lmb) {
                tcd tcdVar3 = new tcd();
                tcdVar3.url = ((lmb) ambVar).url;
                amb ambVar7 = pmbVar.send_message;
                fba d2 = fba.d(ambVar7.message, j, z77Var, z77Var2, tcdVar3, !ambVar7.no_webpage, ambVar7.entities, ambVar7.reply_markup, hashMap, z, i, 0, null, false);
                d2.K = v8aVar;
                d2.J = nu1Var;
                d2.S = j2;
                d2.T = j3;
                d2.L = pmbVar.send_message.invert_media;
                B(l5Var.a).q0(d2);
            }
        }
    }

    public static void S(l5 l5Var, String str, String str2, Uri uri, String str3, String str4, long j, z77 z77Var, z77 z77Var2, e0d e0dVar, nu1 nu1Var, boolean z, lh3 lh3Var, v8a v8aVar) {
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
        U(0, j, 0L, 0L, 0L, l5Var, nu1Var, lh3Var, z77Var, z77Var2, null, null, null, v8aVar, e0dVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static int T(defpackage.l5 r40, java.lang.String r41, java.lang.String r42, android.net.Uri r43, java.lang.String r44, final long r45, final defpackage.z77 r47, final defpackage.z77 r48, final defpackage.e0d r49, final defpackage.nu1 r50, final java.util.ArrayList r51, final defpackage.z77 r52, long[] r53, boolean r54, java.lang.CharSequence r55, final boolean r56, int r57, java.lang.Integer[] r58, boolean r59, final defpackage.v8a r60, final long r61, final boolean r63, final long r64, final long r66, final defpackage.ha7 r68, final defpackage.tn8 r69, final int r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.T(l5, java.lang.String, java.lang.String, android.net.Uri, java.lang.String, long, z77, z77, e0d, nu1, java.util.ArrayList, z77, long[], boolean, java.lang.CharSequence, boolean, int, java.lang.Integer[], boolean, v8a, long, boolean, long, long, ha7, tn8, int):int");
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final l5 l5Var, final nu1 nu1Var, final lh3 lh3Var, final z77 z77Var, final z77 z77Var2, final z77 z77Var3, final ha7 ha7Var, final tn8 tn8Var, final v8a v8aVar, final e0d e0dVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final boolean z, final boolean z2) {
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
                    l5 l5Var2;
                    Uri uri;
                    long j6;
                    int i4;
                    String str5;
                    ha7 ha7Var2;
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
                    boolean B = nth.B(j8);
                    ArrayList arrayList10 = arrayList;
                    String str6 = str;
                    tn8 tn8Var2 = tn8Var;
                    l5 l5Var3 = l5Var;
                    int i7 = i;
                    String str7 = str2;
                    z77 z77Var4 = z77Var;
                    z77 z77Var5 = z77Var2;
                    e0d e0dVar2 = e0dVar;
                    String str8 = str7;
                    nu1 nu1Var2 = nu1Var;
                    ArrayList arrayList11 = arrayList4;
                    z77 z77Var6 = z77Var3;
                    boolean z8 = z;
                    lh3 lh3Var2 = lh3Var;
                    v8a v8aVar2 = v8aVar;
                    lh3 lh3Var3 = lh3Var2;
                    int i8 = i7;
                    long j9 = j2;
                    boolean z9 = z2;
                    String str9 = str6;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    ha7 ha7Var3 = ha7Var;
                    if (arrayList10 != null) {
                        int size = arrayList10.size();
                        int i9 = 0;
                        i2 = 0;
                        int i10 = 0;
                        z3 = true;
                        while (i9 < size) {
                            lh3 lh3Var4 = lh3Var3;
                            if (i9 == 0) {
                                str5 = str9;
                            } else {
                                str5 = null;
                            }
                            boolean z10 = z9;
                            if (!B && size > 1 && i10 % 10 == 0 && tn8Var2 == null) {
                                ha7Var2 = ha7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i5 = i8;
                                    hba.y(l5Var3, j13, i5);
                                } else {
                                    i5 = i8;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i10 = 0;
                            } else {
                                ha7Var2 = ha7Var3;
                                j7 = j8;
                                i5 = i8;
                            }
                            int i11 = i10 + 1;
                            long j14 = jArr[0];
                            if ((tn8Var2 == null && i11 == 10) || i9 == size - 1) {
                                arrayList8 = arrayList11;
                                z6 = true;
                            } else {
                                arrayList8 = arrayList11;
                                z6 = false;
                            }
                            String str10 = (String) arrayList10.get(i9);
                            ha7 ha7Var4 = ha7Var2;
                            String str11 = (String) arrayList2.get(i9);
                            int i12 = i11;
                            String str12 = str8;
                            if (i9 == 0) {
                                arrayList9 = arrayList8;
                            } else {
                                arrayList9 = null;
                            }
                            String str13 = str9;
                            if (lh3Var4 == null) {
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
                            i2 = hba.T(l5Var3, str10, str11, null, str12, j8, z77Var4, z77Var5, e0dVar2, nu1Var2, arrayList9, z77Var6, jArr, z6, str5, z8, i15, numArr, z7, v8aVar2, j10, z10, j11, j12, ha7Var4, tn8Var2, i6);
                            l5 l5Var4 = l5Var3;
                            long j17 = jArr[0];
                            i12 = (j14 != j17 || j17 == -1) ? 1 : 1;
                            if (i2 != 0 && z6 && tn8Var2 == null && j17 != 0) {
                                hba.y(l5Var4, j17, i15);
                                jArr[0] = 0;
                                i12 = 0;
                            }
                            int i16 = i13 + 1;
                            i8 = i15;
                            l5Var3 = l5Var4;
                            str8 = str12;
                            ha7Var3 = ha7Var4;
                            z3 = false;
                            arrayList10 = arrayList13;
                            arrayList11 = arrayList14;
                            str9 = str13;
                            j10 = j15;
                            lh3Var3 = lh3Var4;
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
                    l5 l5Var5 = l5Var3;
                    ArrayList arrayList15 = arrayList10;
                    ha7 ha7Var5 = ha7Var3;
                    String str14 = str8;
                    ArrayList arrayList16 = arrayList11;
                    lh3 lh3Var5 = lh3Var3;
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
                            if (!B && size2 > 1 && i19 % 10 == 0 && tn8Var2 == null) {
                                str4 = str14;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    hba.y(l5Var5, j19, i17);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i19 = 0;
                            } else {
                                str4 = str14;
                                j5 = j8;
                            }
                            int i20 = i19 + 1;
                            long j20 = jArr[0];
                            if ((tn8Var2 == null && i20 == 10) || i18 == size2 - 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            Uri uri2 = (Uri) arrayList17.get(i18);
                            if (lh3Var5 == null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z3) {
                                i3 = size2;
                                l5Var2 = l5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = j18;
                            } else {
                                i3 = size2;
                                l5Var2 = l5Var5;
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
                            i2 = hba.T(l5Var2, null, null, uri, str14, j8, z77Var4, z77Var5, e0dVar2, nu1Var2, arrayList18, z77Var6, jArr, z4, str3, z8, i22, numArr, z5, v8aVar2, j6, z13, j11, j12, ha7Var5, tn8Var2, i4);
                            i17 = i22;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i23 = 1;
                            }
                            if (i2 != 0 && z4 && tn8Var2 == null && j21 != 0) {
                                hba.y(l5Var2, j21, i17);
                                jArr[0] = 0;
                                i19 = 0;
                            } else {
                                i19 = i23;
                            }
                            i18 = i21 + 1;
                            l5Var5 = l5Var2;
                            z12 = z13;
                            z3 = false;
                            size2 = i24;
                            arrayList17 = arrayList19;
                        }
                    }
                    l5 l5Var6 = l5Var5;
                    int i25 = i2;
                    if (lh3Var5 != null) {
                        ((qt5) lh3Var5.b).e();
                    }
                    if (i25 != 0) {
                        pm.h3(new uh7(i25, l5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(l5 l5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, z77 z77Var, z77 z77Var2, boolean z, int i) {
        l5 l5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        String str2 = null;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            l5Var2 = l5Var;
            ArrayList Z = cw6.e0(l5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            l5Var2 = l5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        if (charSequence2 != null) {
            str2 = charSequence2.toString();
        }
        U(i, j, 0L, 0L, 0L, l5Var2, null, null, z77Var, z77Var2, null, null, null, null, null, str2, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, z, false);
    }

    public static void W(final l5 l5Var, final ArrayList arrayList, final long j, final z77 z77Var, final z77 z77Var2, final e0d e0dVar, final nu1 nu1Var, final boolean z, boolean z2, final z77 z77Var3, final woc wocVar, final boolean z3, final int i, final int i2, final boolean z4, final lh3 lh3Var, final v8a v8aVar, final long j2, final boolean z5, final long j3, final long j4, final ha7 ha7Var, final tn8 tn8Var, final boolean z6) {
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
            } else if (((gba) arrayList.get(i3)).h > 0) {
                z7 = false;
                break;
            } else {
                i3++;
            }
        }
        final long j5 = tn8Var != null ? tn8Var.c : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() {
            @Override
            public final void run() {
                hba.J(arrayList, j, z, z7, z8, l5Var, j5, z77Var3, wocVar, z77Var, z77Var2, z3, i, i2, e0dVar, nu1Var, v8aVar, j2, z5, j3, j4, ha7Var, tn8Var, z6, lh3Var, z4);
            }
        });
    }

    public static void X(l5 l5Var, Uri uri, long j, z77 z77Var, z77 z77Var2, lh3 lh3Var, z77 z77Var3, boolean z, int i, v8a v8aVar) {
        Y(l5Var, null, null, uri, j, z77Var, z77Var2, null, null, null, lh3Var, 0, z77Var3, null, z, i, false, null, v8aVar, 0L, 0L, 0L, null);
    }

    public static void Y(l5 l5Var, String str, String str2, Uri uri, long j, z77 z77Var, z77 z77Var2, nu1 nu1Var, ArrayList arrayList, ArrayList arrayList2, lh3 lh3Var, int i, z77 z77Var3, bmf bmfVar, boolean z, int i2, boolean z2, CharSequence charSequence, v8a v8aVar, long j2, long j3, long j4, ha7 ha7Var) {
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
        obj.k = bmfVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(obj);
        W(l5Var, arrayList3, j, z77Var, z77Var2, null, nu1Var, z2, false, z77Var3, null, z, i2, 0, false, lh3Var, v8aVar, j2, false, j3, j4, ha7Var, null, false);
    }

    public static void Z(l5 l5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        wi7.c0(l5Var.a).a.b(new a9a(charSequence, l5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, l5 l5Var, nu1 nu1Var, z77 z77Var, z77 z77Var2, z77 z77Var3, ha7 ha7Var, v8a v8aVar, e0d e0dVar, bmf bmfVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, boolean z, boolean z2, boolean z3) {
        if (str != null && str.length() != 0) {
            new Thread(new v9a(i, i2, j, j2, j3, j4, l5Var, nu1Var, z77Var3, z77Var, z77Var2, ha7Var, v8aVar, e0dVar, bmfVar, charSequence, str, str2, arrayList, photo, z3, z, z2)).start();
        }
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (pn pnVar : (pn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), pn.class)) {
                if (pnVar.fromEmojiKeyboard) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void i(urc urcVar) {
        if (urcVar != null) {
            urcVar.parentRichText = null;
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                i(urcVar2);
            }
            ArrayList<urc> arrayList = urcVar.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    urc urcVar3 = arrayList.get(i);
                    i++;
                    i(urcVar3);
                }
            }
        }
    }

    public static void j(wjc wjcVar, IdentityHashMap identityHashMap) {
        Field[] fields;
        Field[] fields2;
        if (wjcVar != null && identityHashMap.put(wjcVar, Boolean.TRUE) == null) {
            for (Field field : wjcVar.getClass().getFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(wjcVar);
                        if (obj instanceof urc) {
                            i((urc) obj);
                        } else if (obj instanceof wjc) {
                            j((wjc) obj, identityHashMap);
                        } else if (obj instanceof ylc) {
                            i(((ylc) obj).text);
                            i(((ylc) obj).credit);
                        } else if (obj instanceof List) {
                            for (Object obj2 : (List) obj) {
                                if (obj2 instanceof wjc) {
                                    j((wjc) obj2, identityHashMap);
                                } else if (obj2 instanceof urc) {
                                    i((urc) obj2);
                                } else if ((obj2 instanceof zlc) || (obj2 instanceof emc)) {
                                    for (Field field2 : obj2.getClass().getFields()) {
                                        if (!Modifier.isStatic(field2.getModifiers())) {
                                            try {
                                                Object obj3 = field2.get(obj2);
                                                if (obj3 instanceof urc) {
                                                    i((urc) obj3);
                                                } else if (obj3 instanceof List) {
                                                    for (Object obj4 : (List) obj3) {
                                                        if (obj4 instanceof wjc) {
                                                            j((wjc) obj4, identityHashMap);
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
                jvb jvbVar = (jvb) arrayList.get(i);
                if (jvbVar instanceof qvb) {
                    TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                    tL_documentAttributeVideo_layer159.flags = jvbVar.flags;
                    tL_documentAttributeVideo_layer159.round_message = jvbVar.round_message;
                    tL_documentAttributeVideo_layer159.supports_streaming = jvbVar.supports_streaming;
                    tL_documentAttributeVideo_layer159.duration = jvbVar.duration;
                    tL_documentAttributeVideo_layer159.w = jvbVar.w;
                    tL_documentAttributeVideo_layer159.h = jvbVar.h;
                    arrayList2.add(tL_documentAttributeVideo_layer159);
                } else {
                    arrayList2.add(jvbVar);
                }
            }
        }
        return arrayList2;
    }

    public static x5c l0(trc trcVar, ArrayList arrayList) {
        x5c x5cVar = new x5c();
        if (trcVar != null) {
            x5cVar.rtl = trcVar.rtl;
            x5cVar.blocks = new ArrayList<>(trcVar.blocks.size());
            for (int i = 0; i < trcVar.blocks.size(); i++) {
                x5cVar.blocks.add(x0(trcVar.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = trcVar.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                x5cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = trcVar.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    x4c x4cVar = new x4c((byte) 0);
                    x4cVar.id = photo2.id;
                    x4cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    x4cVar.file_reference = bArr;
                    x5cVar.photos.add(x4cVar);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = trcVar.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                x5cVar.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = trcVar.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    d1c d1cVar = new d1c((byte) 0);
                    d1cVar.id = document2.id;
                    d1cVar.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    d1cVar.file_reference = bArr2;
                    x5cVar.documents.add(d1cVar);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                x5cVar.flags |= 16;
                x5cVar.users.addAll(arrayList);
            }
        }
        return x5cVar;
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

    public static bmf n(long j, String str) {
        int i;
        int i2;
        long e;
        float f;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (n21.a) {
                qe4.b("video hasn't avc1 atom");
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
        bmf bmfVar = new bmf();
        bmfVar.a = -1L;
        bmfVar.b = -1L;
        bmfVar.m = B;
        bmfVar.o = str;
        bmfVar.p = j;
        bmfVar.n = i3;
        bmfVar.r = (long) Math.ceil(f2);
        boolean z = true;
        int i4 = iArr[1];
        bmfVar.h = i4;
        bmfVar.k = i4;
        int i5 = iArr[2];
        bmfVar.i = i5;
        bmfVar.l = i5;
        bmfVar.g = iArr[8];
        bmfVar.w = f2 * 1000.0f;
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
        ls3 q = ls3.q(zhf.w0);
        int e2 = a.e();
        if (e2 == 1) {
            i2 = q.p().h;
        } else if (e2 == 2) {
            i2 = q.o().h;
        } else {
            i2 = q.n().h;
        }
        int round = Math.round(i2 / (100.0f / i));
        if (round > i) {
            round = i;
        }
        if (new File(str).length() < 1048576000) {
            if (round == i && Math.max(bmfVar.h, bmfVar.i) <= 1280) {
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
                int i6 = bmfVar.h;
                int i7 = bmfVar.i;
                if (i6 > i7) {
                    f = i6;
                } else {
                    f = i7;
                }
                float f4 = f3 / f;
                bmfVar.k = Math.round((i6 * f4) / 2.0f) << 1;
                bmfVar.l = Math.round((bmfVar.i * f4) / 2.0f) << 1;
            }
            B = MediaController.O(bmfVar.i, bmfVar.h, B, bmfVar.l, bmfVar.k);
        } else {
            z = false;
        }
        if (!z) {
            bmfVar.k = bmfVar.h;
            bmfVar.l = bmfVar.i;
            bmfVar.m = B;
            bmfVar.q = length;
            e = length;
        } else {
            bmfVar.m = B;
            e = zo6.e(f2 / 1000.0f, MediaController.q(bmfVar.k, bmfVar.l, B, false), 8.0f, (float) j2);
            bmfVar.q = e;
        }
        if (e == 0) {
            bmfVar.q = 1L;
        }
        return bmfVar;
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
            tn tnVar = new tn(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = tnVar.q(j, z);
            if (iArr != null) {
                iArr[0] = tnVar.d[2];
            }
            tnVar.u();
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

    public static void v(l5 l5Var, boolean z, TLObject tLObject, String str, Uri uri, long j, boolean z2) {
        int i;
        boolean z3;
        TLRPC.PhotoSize X;
        TLRPC.PhotoSize X2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            TLRPC.PhotoSize y = le4.y(tL_photo.sizes, 90, false, null, false);
            if (!(y instanceof TLRPC.TL_photoStrippedSize) && !(y instanceof TLRPC.TL_photoPathSize)) {
                le4.I(l5Var.a);
                z3 = le4.M(y, null, true, true).exists();
            } else {
                z3 = true;
            }
            TLRPC.PhotoSize y2 = le4.y(tL_photo.sizes, pm.b1(z2), false, null, false);
            le4.I(l5Var.a);
            boolean exists = le4.M(y2, null, false, true).exists();
            if (!z3 || !exists) {
                Bitmap H = sq5.H(str, uri, pm.b1(false), pm.b1(false), true);
                if (H == null) {
                    H = sq5.H(str, uri, 800.0f, 800.0f, true);
                }
                Bitmap bitmap = H;
                if (!exists && (X2 = sq5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(false), pm.b1(false), 80, false, 101, 101, false)) != y2) {
                    tL_photo.sizes.add(0, X2);
                }
                if (!z3 && (X = sq5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
                    tL_photo.sizes.add(0, X);
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        } else if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((z77.Y4(tL_document) || z77.a4(tL_document)) && z77.k3(tL_document)) {
                int i2 = 320;
                TLRPC.PhotoSize y3 = le4.y(tL_document.thumbs, 320, false, null, false);
                if (!(y3 instanceof TLRPC.TL_photoStrippedSize) && !(y3 instanceof TLRPC.TL_photoPathSize)) {
                    le4.I(l5Var.a);
                    if (!le4.M(y3, null, true, true).exists()) {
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
                        ThreadLocal threadLocal = sq5.I;
                        arrayList.set(0, sq5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i3, false, 0, 0, true));
                    }
                }
            }
        }
    }

    public static void w(String str, qvb qvbVar, bmf bmfVar) {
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
                qvbVar.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                qvbVar.h = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
            if (extractMetadata3 != null) {
                qvbVar.duration = Long.parseLong(extractMetadata3) / 1000.0d;
            }
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata4 != null) {
                int intValue = Utilities.A(extractMetadata4).intValue();
                if (bmfVar == null && (intValue == 90 || intValue == 270)) {
                    int i = qvbVar.w;
                    qvbVar.w = qvbVar.h;
                    qvbVar.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            qe4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    qvbVar.duration = create.getDuration() / 1000.0d;
                    qvbVar.w = create.getVideoWidth();
                    qvbVar.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                qe4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    qe4.g(e6, true);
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
                qe4.g(e, true);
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

    public static wjc x0(wjc wjcVar) {
        b2c b2cVar;
        if (wjcVar instanceof elc) {
            elc elcVar = (elc) wjcVar;
            ?? tLObject = new TLObject();
            lyb lybVar = elcVar.geo;
            if (!(lybVar instanceof nyb)) {
                b2cVar = new b2c((byte) 1);
            } else {
                b2c b2cVar2 = new b2c((byte) 0);
                b2cVar2.lat = lybVar.lat;
                b2cVar2._long = lybVar._long;
                int i = lybVar.accuracy_radius;
                if (i != 0) {
                    b2cVar2.flags |= 1;
                    b2cVar2.accuracy_radius = i;
                }
                b2cVar = b2cVar2;
            }
            tLObject.geo = b2cVar;
            tLObject.zoom = elcVar.zoom;
            tLObject.w = elcVar.w;
            tLObject.h = elcVar.h;
            tLObject.caption = elcVar.caption;
            return tLObject;
        }
        return wjcVar;
    }

    public static void y(l5 l5Var, long j, int i) {
        pm.h3(new gy1(l5Var, j, i, (byte) 5));
    }

    public final zaa A(long j) {
        return (zaa) this.H.f(j);
    }

    public final Boolean E(z77 z77Var, p1d p1dVar) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(z77.E0(z77Var.k)), Integer.valueOf(z77Var.j1()), Integer.valueOf(p1dVar.id))));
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

    public final void K(waa waaVar) {
        L(waaVar, -1);
    }

    public final void L(waa waaVar, int i) {
        boolean z;
        int i2;
        TLObject tLObject;
        boolean z2;
        k1c k1cVar;
        String str;
        v2c v2cVar;
        h4c h4cVar;
        v2c v2cVar2;
        z77 z77Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.Document document;
        gfc gfcVar;
        mfc mfcVar;
        v2c v2cVar3;
        TLRPC.PhotoSize photoSize2;
        int i3;
        v2c v2cVar4;
        h4c h4cVar2;
        String str2;
        bmf bmfVar;
        v2c d;
        v2c v2cVar5;
        String str3;
        TLRPC.PhotoSize photoSize3;
        hba hbaVar = this;
        waa waaVar2 = waaVar;
        byte b = waaVar2.e;
        boolean z3 = false;
        boolean z4 = true;
        if (b == 0) {
            String str4 = waaVar2.l;
            if (str4 != null) {
                hbaVar.d0(str4, waaVar2);
                sq5.z().I(hbaVar.currentAccount, waaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = waaVar2.c;
            int i4 = hbaVar.currentAccount;
            if (tLMethod != null) {
                le4.I(i4);
                String file = le4.L(waaVar2.g).toString();
                hbaVar.d0(file, waaVar2);
                hbaVar.getFileLoader().k0(false, 16777216, file, true);
                hbaVar.g0(waaVar2.m);
                return;
            }
            le4.I(i4);
            String file2 = le4.L(waaVar2.g).toString();
            if (waaVar2.d != null && (photoSize3 = waaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    le4.I(hbaVar.currentAccount);
                    file2 = le4.M(waaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    hbaVar.d0(le4.t(null, waaVar2.g), waaVar2);
                    hbaVar.getFileLoader().Y(tq5.f(waaVar2.g, waaVar2.h), waaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            hbaVar.d0(file2, waaVar2);
            hbaVar.getFileLoader().k0(true, 16777216, file2, true);
            hbaVar.g0(waaVar2.m);
        } else if (b == 1) {
            bmf bmfVar2 = waaVar2.o;
            if (bmfVar2 != null && bmfVar2.b() && waaVar2.p) {
                z77 z77Var2 = waaVar2.m;
                String str5 = z77Var2.k.attachPath;
                TLRPC.Document I0 = z77Var2.I0();
                if (str5 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(le4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    if (waaVar2.o.O) {
                        str3 = "webm";
                    } else {
                        str3 = "mp4";
                    }
                    sb.append(str3);
                    str5 = sb.toString();
                }
                hbaVar.d0(str5, waaVar2);
                waaVar2.o.getClass();
                MediaController.x().e0(waaVar2.m, false, true, false);
                hbaVar.g0(waaVar2.m);
                return;
            }
            bmf bmfVar3 = waaVar2.o;
            if (bmfVar3 != null) {
                k1c k1cVar2 = bmfVar3.x;
                i3 = 4;
                if (k1cVar2 != null) {
                    TLMethod tLMethod2 = waaVar2.c;
                    if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                        v2cVar5 = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
                    } else if (tLMethod2 instanceof y5e) {
                        v2cVar5 = ((y5e) tLMethod2).media;
                    } else if (tLMethod2 instanceof k7e) {
                        v2cVar5 = ((k7e) tLMethod2).answer.input_media;
                    } else {
                        v2cVar5 = ((y8e) tLMethod2).media;
                    }
                    v2cVar5.file = k1cVar2;
                    bmfVar3.x = null;
                } else if (bmfVar3.y != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) waaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = bmfVar3.q;
                    decryptedMessageMedia.key = bmfVar3.z;
                    decryptedMessageMedia.iv = bmfVar3.A;
                    t1a secretChatHelper = hbaVar.getSecretChatHelper();
                    z77 z77Var3 = waaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, z77Var3.k, waaVar2.n, waaVar2.o.y, waaVar2.f, z77Var3);
                    waaVar2.o.y = null;
                    return;
                }
            } else {
                i3 = 4;
            }
            TLMethod tLMethod3 = waaVar2.c;
            if (tLMethod3 != null) {
                if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                    v2cVar4 = tL_messages_sendMedia.media;
                    h4cVar2 = tL_messages_sendMedia.peer;
                } else if (tLMethod3 instanceof y5e) {
                    y5e y5eVar = (y5e) tLMethod3;
                    v2cVar4 = y5eVar.media;
                    h4cVar2 = y5eVar.peer;
                } else if (tLMethod3 instanceof k7e) {
                    k7e k7eVar = (k7e) tLMethod3;
                    v2cVar4 = k7eVar.answer.input_media;
                    h4cVar2 = k7eVar.peer;
                } else {
                    y8e y8eVar = (y8e) tLMethod3;
                    v2cVar4 = y8eVar.media;
                    h4cVar2 = y8eVar.peer;
                }
                if (v2cVar4 instanceof d3c) {
                    d3c d3cVar = (d3c) v2cVar4;
                    if (!d3cVar.extended_media.isEmpty()) {
                        v2cVar4 = d3cVar.extended_media.get(0);
                    }
                }
                if ((v2cVar4 instanceof i3c) && (d = sm8.d((i3c) v2cVar4)) != null) {
                    v2cVar4 = d;
                }
                k1c k1cVar3 = v2cVar4.file;
                if (k1cVar3 == null && !(v2cVar4 instanceof y2c) && waaVar2.p) {
                    z77 z77Var4 = waaVar2.m;
                    String str6 = z77Var4.k.attachPath;
                    TLRPC.Document I02 = z77Var4.I0();
                    TLRPC.TL_document tL_document = waaVar2.m.E1;
                    if (tL_document != null) {
                        I02 = tL_document;
                    }
                    if (str6 == null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(le4.B(i3));
                        sb2.append("/");
                        str6 = zo6.r(sb2, I02.id, ".mp4");
                    }
                    String str7 = str6;
                    hbaVar.d0(str7, waaVar2);
                    bmf bmfVar4 = waaVar2.m.r0;
                    if (bmfVar4 != null) {
                        if (!bmfVar4.P) {
                            if (bmfVar4.b()) {
                                hbaVar.getFileLoader().j0(str7, false, false, I02.size, 33554432, false);
                            }
                        }
                        hbaVar.g0(waaVar2.m);
                        return;
                    }
                    hbaVar.getFileLoader().k0(false, 33554432, str7, false);
                    hbaVar.g0(waaVar2.m);
                    return;
                }
                w4c w4cVar = v2cVar4.video_cover;
                if (w4cVar == null && waaVar2.j == null && waaVar2.i != null && waaVar2.q) {
                    String str8 = le4.B(i3) + "/" + waaVar2.i.location.volume_id + "_" + waaVar2.i.location.local_id + ".jpg";
                    hbaVar.d0(str8, waaVar2);
                    hbaVar.getFileLoader().k0(false, 16777216, str8, true);
                    hbaVar.g0(waaVar2.m);
                    return;
                } else if (waaVar2.k && (v2cVar4 instanceof n3c) && k1cVar3 != null && waaVar2.j != null) {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.peer = h4cVar2;
                    v2cVar4.flags &= -65;
                    v2cVar4.video_cover = null;
                    tLMethod4.media = v2cVar4;
                    hbaVar.getConnectionsManager().sendRequest(tLMethod4, new vl3(hbaVar, waaVar2, v2cVar4.spoiler, v2cVar4.ttl_seconds));
                    return;
                } else if (w4cVar == null && waaVar2.j != null && waaVar2.q) {
                    ?? tLMethod5 = new TLMethod();
                    tLMethod5.peer = h4cVar2;
                    v2c v2cVar6 = new v2c();
                    v2cVar6.file = waaVar2.j;
                    tLMethod5.media = v2cVar6;
                    hbaVar.getConnectionsManager().sendRequest(tLMethod5, new u9a(hbaVar, v2cVar4, waaVar2, (byte) 1));
                    return;
                } else {
                    z77 z77Var5 = waaVar2.m;
                    if (z77Var5 != null && (bmfVar = z77Var5.r0) != null && bmfVar.O) {
                        str2 = "webp";
                    } else {
                        str2 = "jpg";
                    }
                    String str9 = le4.B(i3) + "/" + waaVar2.g.location.volume_id + "_" + waaVar2.g.location.local_id + "." + str2;
                    hbaVar.d0(str9, waaVar2);
                    hbaVar.getFileLoader().k0(false, 16777216, str9, true);
                    hbaVar.g0(waaVar2.m);
                    return;
                }
            }
            z77 z77Var6 = waaVar2.m;
            String str10 = z77Var6.k.attachPath;
            TLRPC.Document I03 = z77Var6.I0();
            if (str10 == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(le4.B(i3));
                sb3.append("/");
                str10 = zo6.r(sb3, I03.id, ".mp4");
            }
            if (waaVar2.d != null && I03.dc_id != 0) {
                File file4 = new File(str10);
                if (!file4.exists()) {
                    le4 fileLoader = hbaVar.getFileLoader();
                    fac facVar = waaVar2.m.k;
                    fileLoader.getClass();
                    file4 = le4.P(facVar, false, true);
                    if (file4 != null && file4.exists()) {
                        fac facVar2 = waaVar2.m.k;
                        String absolutePath = file4.getAbsolutePath();
                        facVar2.attachPath = absolutePath;
                        waaVar2.m.y0 = true;
                        str10 = absolutePath;
                    }
                }
                if (file4 == null || (!file4.exists() && waaVar2.m.I0() != null)) {
                    le4 fileLoader2 = hbaVar.getFileLoader();
                    TLRPC.Document I04 = waaVar2.m.I0();
                    fileLoader2.getClass();
                    file4 = le4.M(I04, null, false, true);
                    if (file4 != null && file4.exists()) {
                        fac facVar3 = waaVar2.m.k;
                        String absolutePath2 = file4.getAbsolutePath();
                        facVar3.attachPath = absolutePath2;
                        waaVar2.m.y0 = true;
                        str10 = absolutePath2;
                    }
                }
                if (file4 == null || (!file4.exists() && waaVar2.m.I0() != null)) {
                    le4 fileLoader3 = hbaVar.getFileLoader();
                    TLRPC.Document I05 = waaVar2.m.I0();
                    fileLoader3.getClass();
                    file4 = le4.M(I05, null, true, true);
                    if (file4 != null && file4.exists()) {
                        fac facVar4 = waaVar2.m.k;
                        String absolutePath3 = file4.getAbsolutePath();
                        facVar4.attachPath = absolutePath3;
                        waaVar2.m.y0 = true;
                        str10 = absolutePath3;
                    }
                }
                if (file4 == null || !file4.exists()) {
                    hbaVar.d0(le4.t(null, I03), waaVar2);
                    hbaVar.getFileLoader().a0(I03, waaVar2.K, 3, 0);
                    return;
                }
            }
            String str11 = str10;
            hbaVar.d0(str11, waaVar2);
            bmf bmfVar5 = waaVar2.m.r0;
            if (bmfVar5 != null) {
                if (!bmfVar5.P) {
                    if (bmfVar5.b()) {
                        hbaVar.getFileLoader().j0(str11, true, false, I03.size, 33554432, false);
                    }
                }
                hbaVar.g0(waaVar2.m);
            }
            hbaVar.getFileLoader().k0(true, 33554432, str11, false);
            hbaVar.g0(waaVar2.m);
        } else if (b == 2) {
            String str12 = waaVar2.l;
            if (str12 != null) {
                hbaVar.d0(str12, waaVar2);
                sq5.z().I(hbaVar.currentAccount, waaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod6 = waaVar2.c;
            if (tLMethod6 != null) {
                if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                    v2cVar3 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                } else if (tLMethod6 instanceof y5e) {
                    v2cVar3 = ((y5e) tLMethod6).media;
                } else if (tLMethod6 instanceof k7e) {
                    v2cVar3 = ((k7e) tLMethod6).answer.input_media;
                } else {
                    v2cVar3 = ((y8e) tLMethod6).media;
                }
                if (v2cVar3.file == null) {
                    String str13 = waaVar2.m.k.attachPath;
                    hbaVar.d0(str13, waaVar2);
                    le4 fileLoader4 = hbaVar.getFileLoader();
                    if (waaVar2.c != null) {
                        z4 = false;
                    }
                    fileLoader4.k0(z4, 67108864, str13, false);
                    hbaVar.g0(waaVar2.m);
                    return;
                } else if (v2cVar3.thumb == null && (photoSize2 = waaVar2.g) != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    String str14 = le4.B(4) + "/" + waaVar2.g.location.volume_id + "_" + waaVar2.g.location.local_id + ".jpg";
                    hbaVar.d0(str14, waaVar2);
                    hbaVar.getFileLoader().k0(false, 16777216, str14, true);
                    hbaVar.g0(waaVar2.m);
                    return;
                } else {
                    return;
                }
            }
            z77 z77Var7 = waaVar2.m;
            String str15 = z77Var7.k.attachPath;
            TLRPC.Document I06 = z77Var7.I0();
            if (waaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str15);
                if (!file5.exists()) {
                    le4 fileLoader5 = hbaVar.getFileLoader();
                    fac facVar5 = waaVar2.m.k;
                    fileLoader5.getClass();
                    file5 = le4.P(facVar5, false, true);
                    if (file5 != null && file5.exists()) {
                        fac facVar6 = waaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        facVar6.attachPath = absolutePath4;
                        waaVar2.m.y0 = true;
                        str15 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && waaVar2.m.I0() != null)) {
                    le4 fileLoader6 = hbaVar.getFileLoader();
                    TLRPC.Document I07 = waaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = le4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        fac facVar7 = waaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        facVar7.attachPath = absolutePath5;
                        waaVar2.m.y0 = true;
                        str15 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && waaVar2.m.I0() != null)) {
                    le4 fileLoader7 = hbaVar.getFileLoader();
                    TLRPC.Document I08 = waaVar2.m.I0();
                    fileLoader7.getClass();
                    file5 = le4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        fac facVar8 = waaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        facVar8.attachPath = absolutePath6;
                        waaVar2.m.y0 = true;
                        str15 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    hbaVar.d0(le4.t(null, I06), waaVar2);
                    hbaVar.getFileLoader().a0(I06, waaVar2.K, 3, 0);
                    return;
                }
            }
            hbaVar.d0(str15, waaVar2);
            hbaVar.getFileLoader().k0(true, 67108864, str15, false);
            hbaVar.g0(waaVar2.m);
        } else if (b == 3) {
            String str16 = waaVar2.m.k.attachPath;
            hbaVar.d0(str16, waaVar2);
            le4 fileLoader8 = hbaVar.getFileLoader();
            if (waaVar2.c == null) {
                z3 = true;
            }
            fileLoader8.k0(z3, 50331648, str16, true);
            hbaVar.g0(waaVar2.m);
        } else if (b == 4) {
            if (i < 0) {
                z = true;
            } else {
                z = false;
            }
            if (!waaVar2.p && !waaVar2.q) {
                if (!waaVar2.x.isEmpty()) {
                    fac facVar9 = ((z77) c50.g(1, waaVar2.x)).k;
                    if (waaVar2.G != 0) {
                        z3 = true;
                    }
                    hbaVar.e0(facVar9, z3);
                }
            } else {
                if (i < 0) {
                    i2 = waaVar2.x.size() - 1;
                } else {
                    i2 = i;
                }
                z77 z77Var8 = (z77) waaVar2.x.get(i2);
                TLRPC.Document I09 = z77Var8.I0();
                if (I09 == null && (z77.r1(z77Var8) instanceof egc)) {
                    egc egcVar = (egc) z77.r1(z77Var8);
                    if (i2 >= egcVar.extended_media.size()) {
                        gfcVar = null;
                    } else {
                        gfcVar = egcVar.extended_media.get(i2);
                    }
                    if (gfcVar instanceof hfc) {
                        mfcVar = ((hfc) gfcVar).media;
                    } else {
                        mfcVar = null;
                    }
                    I09 = mfcVar == null ? null : mfcVar.document;
                }
                if (I09 == null && (z77.r1(z77Var8) instanceof hgc)) {
                    mfc f = sm8.f((hgc) z77.r1(z77Var8), ((Integer) waaVar2.C.get(i2)).intValue());
                    if (f == null) {
                        document = null;
                    } else {
                        document = f.document;
                    }
                    I09 = document;
                }
                if (I09 != null) {
                    bmf bmfVar6 = waaVar2.o;
                    if (bmfVar6 != null && bmfVar6.b() && waaVar2.p) {
                        String str17 = z77Var8.k.attachPath;
                        if (str17 == null) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(le4.B(4));
                            sb4.append("/");
                            str17 = zo6.r(sb4, I09.id, ".mp4");
                        }
                        hbaVar.d0(str17, waaVar2);
                        waaVar2.E.put(z77Var8, str17);
                        waaVar2.E.put(str17.concat("_i"), z77Var8);
                        TLRPC.PhotoSize photoSize4 = waaVar2.g;
                        if (photoSize4 != null && photoSize4.location != null) {
                            waaVar2.E.put(str17.concat("_t"), waaVar2.g);
                        }
                        TLRPC.PhotoSize photoSize5 = waaVar2.i;
                        if (photoSize5 != null && photoSize5.location != null) {
                            waaVar2.E.put(str17.concat("_ct"), waaVar2.i);
                        }
                        waaVar2.o.getClass();
                        MediaController.x().e0(z77Var8, false, true, false);
                        waaVar2.m = z77Var8;
                        hbaVar.g0(z77Var8);
                    } else {
                        String str18 = z77Var8.k.attachPath;
                        if (str18 != null) {
                            str = "_i";
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(le4.B(4));
                            sb5.append("/");
                            str = "_i";
                            str18 = zo6.r(sb5, I09.id, ".mp4");
                        }
                        TLMethod tLMethod7 = waaVar2.c;
                        if (tLMethod7 != null) {
                            if (tLMethod7 instanceof wee) {
                                wee weeVar = (wee) tLMethod7;
                                h4cVar = weeVar.peer;
                                v2cVar = weeVar.multi_media.get(i2).media;
                            } else if (tLMethod7 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod7;
                                h4cVar = tL_messages_sendMedia2.peer;
                                v2c v2cVar7 = tL_messages_sendMedia2.media;
                                if (v2cVar7 instanceof d3c) {
                                    v2cVar = ((d3c) v2cVar7).extended_media.get(i2);
                                } else {
                                    if (v2cVar7 instanceof i3c) {
                                        v2cVar = sm8.e((i3c) v2cVar7, ((Integer) waaVar2.C.get(i2)).intValue());
                                    }
                                    v2cVar = null;
                                }
                            } else if (tLMethod7 instanceof y5e) {
                                y5e y5eVar2 = (y5e) tLMethod7;
                                h4cVar = y5eVar2.peer;
                                v2c v2cVar8 = y5eVar2.media;
                                if (v2cVar8 instanceof d3c) {
                                    v2cVar = ((d3c) v2cVar8).extended_media.get(i2);
                                } else {
                                    if (v2cVar8 instanceof i3c) {
                                        v2cVar = sm8.e((i3c) v2cVar8, ((Integer) waaVar2.C.get(i2)).intValue());
                                    }
                                    v2cVar = null;
                                }
                            } else {
                                v2cVar = null;
                                h4cVar = null;
                            }
                            if (v2cVar != null && v2cVar.file == null && !(v2cVar instanceof y2c) && waaVar2.p) {
                                hbaVar.d0(str18, waaVar2);
                                waaVar2.E.put(z77Var8, str18);
                                waaVar2.E.put(str18, v2cVar);
                                waaVar2.E.put(str18.concat(str), z77Var8);
                                TLRPC.PhotoSize photoSize6 = waaVar2.g;
                                if (photoSize6 != null && photoSize6.location != null) {
                                    waaVar2.E.put(str18.concat("_t"), waaVar2.g);
                                }
                                TLRPC.PhotoSize photoSize7 = waaVar2.i;
                                if (photoSize7 != null && photoSize7.location != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(le4.B(4));
                                    sb6.append("/");
                                    sb6.append(waaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    String l = loa.l(sb6, waaVar2.i.location.local_id, ".jpg");
                                    waaVar2.E.put(str18.concat("_ct"), waaVar2.i);
                                    waaVar2.E.put(l.concat("_doc"), str18);
                                }
                                bmf bmfVar7 = z77Var8.r0;
                                if (bmfVar7 != null && bmfVar7.b()) {
                                    hbaVar.getFileLoader().j0(str18, false, false, I09.size, 33554432, false);
                                } else {
                                    hbaVar.getFileLoader().k0(false, 33554432, str18, false);
                                }
                                hbaVar.g0(z77Var8);
                            } else {
                                String str19 = str;
                                String str20 = str18;
                                TLRPC.PhotoSize photoSize8 = waaVar2.i;
                                if (photoSize8 != null) {
                                    photoSize = photoSize8;
                                    if (waaVar2.j == null && v2cVar != null && v2cVar.video_cover == null) {
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(le4.B(4));
                                        sb7.append("/");
                                        v2c v2cVar9 = v2cVar;
                                        sb7.append(waaVar2.i.location.volume_id);
                                        sb7.append("_");
                                        sb7.append(waaVar2.i.location.local_id);
                                        sb7.append(".jpg");
                                        String sb8 = sb7.toString();
                                        hbaVar.d0(sb8, waaVar2);
                                        TLRPC.PhotoSize photoSize9 = waaVar2.i;
                                        if (photoSize9 != null && photoSize9.location != null) {
                                            StringBuilder sb9 = new StringBuilder();
                                            sb9.append(le4.B(4));
                                            sb9.append("/");
                                            sb9.append(waaVar2.i.location.volume_id);
                                            sb9.append("_");
                                            String l2 = loa.l(sb9, waaVar2.i.location.local_id, ".jpg");
                                            waaVar2.E.put(str20.concat("_ct"), waaVar2.i);
                                            waaVar2.E.put(l2.concat("_doc"), str20);
                                        }
                                        waaVar2.E.put(sb8.concat("_o"), str20);
                                        waaVar2.E.put(str20.concat(str19), z77Var8);
                                        waaVar2.E.put(z77Var8, sb8);
                                        waaVar2.E.put(sb8, v2cVar9);
                                        hbaVar.getFileLoader().k0(false, 16777216, sb8, true);
                                        hbaVar.g0(z77Var8);
                                    } else {
                                        v2cVar2 = v2cVar;
                                        z77Var = z77Var8;
                                    }
                                } else {
                                    v2cVar2 = v2cVar;
                                    z77Var = z77Var8;
                                    photoSize = photoSize8;
                                }
                                if (photoSize != null && waaVar2.j != null && v2cVar2 != null && v2cVar2.video_cover == null && (v2cVar2 instanceof n3c) && v2cVar2.file != null && (waaVar2.c instanceof wee) && (arrayList = waaVar2.D) != null && i2 >= 0 && i2 < arrayList.size() && Boolean.TRUE.equals(waaVar2.D.get(i2))) {
                                    k1c k1cVar4 = waaVar2.j;
                                    v2cVar2.flags &= -65;
                                    v2cVar2.video_cover = null;
                                    ?? tLMethod8 = new TLMethod();
                                    tLMethod8.peer = h4cVar;
                                    tLMethod8.media = v2cVar2;
                                    waaVar2 = waaVar;
                                    hbaVar.getConnectionsManager().sendRequest(tLMethod8, new bv(hbaVar, k1cVar4, (n3c) v2cVar2, waaVar, i2, str20));
                                    hbaVar = this;
                                } else if (waaVar2.i != null && waaVar2.j != null && v2cVar2 != null && v2cVar2.video_cover == null) {
                                    ?? tLMethod9 = new TLMethod();
                                    tLMethod9.peer = h4cVar;
                                    v2c v2cVar10 = new v2c();
                                    v2cVar10.file = waaVar2.j;
                                    tLMethod9.media = v2cVar10;
                                    hbaVar = this;
                                    getConnectionsManager().sendRequest(tLMethod9, new zo0(hbaVar, v2cVar2, waaVar2, str20, z77Var, (byte) 16));
                                } else {
                                    hbaVar = this;
                                    v2c v2cVar11 = v2cVar2;
                                    if (waaVar2.g != null) {
                                        String str21 = le4.B(4) + "/" + waaVar2.g.location.volume_id + "_" + waaVar2.g.location.local_id + ".jpg";
                                        hbaVar.d0(str21, waaVar2);
                                        waaVar2.E.put(str21.concat("_o"), str20);
                                        waaVar2.E.put(z77Var, str21);
                                        waaVar2.E.put(str21, v2cVar11);
                                        hbaVar.getFileLoader().k0(false, 16777216, str21, true);
                                        hbaVar.g0(z77Var);
                                    }
                                }
                            }
                        } else {
                            String str22 = str18;
                            hbaVar.d0(str22, waaVar2);
                            waaVar2.E.put(z77Var8, str22);
                            waaVar2.E.put(str22, ((TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar2.d).files.get(i2));
                            waaVar2.E.put(str22.concat(str), z77Var8);
                            TLRPC.PhotoSize photoSize10 = waaVar2.g;
                            if (photoSize10 != null && photoSize10.location != null) {
                                waaVar2.E.put(str22.concat("_t"), waaVar2.g);
                            }
                            bmf bmfVar8 = z77Var8.r0;
                            if (bmfVar8 != null && bmfVar8.b()) {
                                hbaVar.getFileLoader().j0(str22, true, false, I09.size, 33554432, false);
                            } else {
                                hbaVar.getFileLoader().k0(true, 33554432, str22, false);
                            }
                            hbaVar.g0(z77Var8);
                        }
                    }
                    k1cVar = null;
                    waaVar2.o = null;
                    waaVar2.g = null;
                    waaVar2.i = null;
                } else {
                    String str23 = waaVar2.l;
                    if (str23 != null) {
                        hbaVar.d0(str23, waaVar2);
                        waaVar2.E.put(z77Var8, waaVar2.l);
                        waaVar2.E.put(waaVar2.l, z77Var8);
                        sq5.z().I(hbaVar.currentAccount, waaVar2.l, "file");
                        k1cVar = null;
                        waaVar2.l = null;
                    } else {
                        TLMethod tLMethod10 = waaVar2.c;
                        if (tLMethod10 instanceof wee) {
                            tLObject = ((wee) tLMethod10).multi_media.get(i2).media;
                        } else {
                            if (tLMethod10 instanceof TLRPC.TL_messages_sendMedia) {
                                v2c v2cVar12 = ((TLRPC.TL_messages_sendMedia) tLMethod10).media;
                                if (v2cVar12 instanceof d3c) {
                                    tLObject = ((d3c) v2cVar12).extended_media.get(i2);
                                } else {
                                    v2c v2cVar13 = ((TLRPC.TL_messages_sendMedia) tLMethod10).media;
                                    if (v2cVar13 instanceof i3c) {
                                        tLObject = sm8.e((i3c) v2cVar13, ((Integer) waaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            if (tLMethod10 instanceof y5e) {
                                v2c v2cVar14 = ((y5e) tLMethod10).media;
                                if (v2cVar14 instanceof d3c) {
                                    tLObject = ((d3c) v2cVar14).extended_media.get(i2);
                                } else {
                                    v2c v2cVar15 = ((y5e) tLMethod10).media;
                                    if (v2cVar15 instanceof i3c) {
                                        tLObject = sm8.e((i3c) v2cVar15, ((Integer) waaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            tLObject = ((TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar2.d).files.get(i2);
                        }
                        le4.I(hbaVar.currentAccount);
                        String file6 = le4.L(waaVar2.g).toString();
                        hbaVar.d0(file6, waaVar2);
                        waaVar2.E.put(file6, tLObject);
                        waaVar2.E.put(z77Var8, file6);
                        le4 fileLoader9 = hbaVar.getFileLoader();
                        if (waaVar2.d != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fileLoader9.k0(z2, 16777216, file6, true);
                        hbaVar.g0(z77Var8);
                        k1cVar = null;
                        waaVar2.g = null;
                    }
                }
                waaVar2.j = k1cVar;
                waaVar2.p = false;
                waaVar2.q = false;
            }
            hbaVar.s0(waaVar2, z);
        } else if (b == 5) {
            String str24 = "stickerset_" + waaVar2.m.j1();
            ?? tLMethod11 = new TLMethod();
            tLMethod11.stickerset = (q6c) waaVar2.K;
            hbaVar.getConnectionsManager().sendRequest(tLMethod11, new z78((ss7) hbaVar, (Object) waaVar2, str24, (byte) 12));
            hbaVar.d0(str24, waaVar2);
        }
    }

    public final void M(TLMethod tLMethod, z77 z77Var, String str, waa waaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, z77Var, str, null, false, waaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final z77 z77Var, final String str, final waa waaVar, final boolean z, final waa waaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        waa x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof k7e) {
            k7e k7eVar = (k7e) tLMethod;
            v2c v2cVar = k7eVar.answer.input_media;
            if (!(v2cVar instanceof n3c) && !(v2cVar instanceof o3c)) {
                tLMethod2 = tLMethod;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.peer = k7eVar.peer;
                tLMethod3.media = k7eVar.answer.input_media;
                getConnectionsManager().sendRequest(tLMethod3, new aaa(this, k7eVar, tLMethod, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z2));
                return;
            }
        }
        int i = 0;
        boolean z3 = false;
        if (!(tLMethod2 instanceof y8e) && z && (x = x(z77Var.j1(), z77.E0(z77Var.k))) != null) {
            if (waaVar != null) {
                z3 = waaVar.H;
            }
            ?? obj2 = new Object();
            obj2.a = tLMethod2;
            obj2.b = z77Var;
            obj2.d = str;
            obj2.g = waaVar2;
            obj2.h = obj;
            obj2.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(obj2);
            if (waaVar != null && (arrayList = waaVar.b) != null) {
                x.b.addAll(arrayList);
                return;
            }
            return;
        }
        fac facVar = z77Var.k;
        e0(facVar, z2);
        l0b v = l0b.v(this.currentAccount, false);
        baa baaVar = new baa(this, tLMethod2, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z2, (byte) 0);
        if (z77Var.k != null) {
            int j1 = z77Var.j1();
            if (l0b.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(j1))) {
                v.R.put(Integer.valueOf(j1), baaVar);
                return;
            }
        }
        if (kr0.b(this.currentAccount).a(tLMethod, Collections.singletonList(z77Var), new baa(this, tLMethod, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z2, (byte) 1))) {
            if (u54.g(this.currentAccount).a(tLMethod, Collections.singletonList(z77Var), new yjf() {
                @Override
                public final void a(Object obj3) {
                    boolean z4 = z2;
                    hba.this.N((TLMethod) obj3, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z4);
                }
            })) {
                ConnectionsManager connectionsManager = getConnectionsManager();
                aaa aaaVar = new aaa(this, tLMethod, z77Var, str, waaVar, z, waaVar2, obj, hashMap, z2, facVar);
                zs9 zs9Var = new zs9(this, facVar, (byte) 8);
                if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
                    i = 128;
                }
                facVar.reqId = connectionsManager.sendRequest(tLMethod, aaaVar, zs9Var, i | 68);
                if (waaVar != null) {
                    waaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final waa waaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((z77) arrayList.get(i)).k, z);
        }
        if (!l0b.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) {
            public final hba b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, waaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, waaVar, z);
                        return;
                }
            }
        }) || !kr0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) {
            public final hba b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, waaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, waaVar, z);
                        return;
                }
            }
        }) || !u54.g(this.currentAccount).a(tLMethod, arrayList, new hu8(this, arrayList, arrayList2, arrayList3, waaVar, z))) {
            return;
        }
        getConnectionsManager().sendRequest(tLMethod, new pk6(this, arrayList3, tLMethod, arrayList, arrayList2, waaVar, z), (QuickAckDelegate) null, 68);
    }

    public final void P(long j, Uri uri, ArrayList arrayList, u46 u46Var) {
        if (this.H.f(j) != null) {
            u46Var.run(0L);
            return;
        }
        if (nth.y(j)) {
            long j2 = -j;
            iqb O0 = getMessagesController().O0(Long.valueOf(j2));
            if (O0 != null && !O0.megagroup) {
                getMessagesController().R(null, j2, null, new zu(this, uri, arrayList, u46Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new fd7(this, arrayList, j, uri, u46Var, (byte) 14)).start();
    }

    public final void a(c9e c9eVar, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = c9eVar.reply_to;
            if (l5cVar != null) {
                if (l5cVar instanceof n5c) {
                    l5cVar.monoforum_peer_id = n1;
                    l5cVar.flags |= 32;
                    return;
                }
                return;
            }
            l5c l5cVar2 = new l5c();
            c9eVar.reply_to = l5cVar2;
            l5cVar2.monoforum_peer_id = n1;
        }
    }

    public final void b(vee veeVar, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = veeVar.reply_to;
            if (l5cVar != null) {
                if (l5cVar instanceof n5c) {
                    l5cVar.monoforum_peer_id = n1;
                    l5cVar.flags |= 32;
                    return;
                }
                return;
            }
            l5c l5cVar2 = new l5c();
            veeVar.reply_to = l5cVar2;
            l5cVar2.monoforum_peer_id = n1;
        }
    }

    public final void b0(z77 z77Var, long j, long j2, long j3, ha7 ha7Var) {
        tcd tcdVar;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            mfc mfcVar = facVar.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (mfcVar != null && !(mfcVar instanceof vfc) && !(mfcVar instanceof ogc) && !(mfcVar instanceof wfc) && !(mfcVar instanceof TLRPC.TL_messageMediaInvoice)) {
                if (nth.B(j)) {
                    fac facVar2 = z77Var.k;
                    if (facVar2.peer_id != null) {
                        mfc mfcVar2 = facVar2.media;
                        if ((mfcVar2.photo instanceof TLRPC.TL_photo) || (mfcVar2.document instanceof TLRPC.TL_document)) {
                            hashMap = new HashMap();
                            hashMap.put("parentObject", "sent_" + z77Var.k.peer_id.channel_id + "_" + z77Var.j1() + "_" + z77.E0(z77Var.k) + "_" + z77Var.D + "_" + z77Var.a2());
                        }
                    }
                }
                HashMap hashMap2 = hashMap;
                fac facVar3 = z77Var.k;
                mfc mfcVar3 = facVar3.media;
                TLRPC.Photo photo = mfcVar3.photo;
                if (photo instanceof TLRPC.TL_photo) {
                    fba e = fba.e(null, facVar3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, z77Var.C, null, null, true, null, facVar3.entities, null, hashMap2, true, 0, 0, mfcVar3.ttl_seconds, z77Var, null, false, false);
                    e.S = j2;
                    e.T = j3;
                    e.V = ha7Var;
                    q0(e);
                    return;
                }
                TLRPC.Document document = mfcVar3.document;
                if (document instanceof TLRPC.TL_document) {
                    fba g = fba.g((TLRPC.TL_document) document, null, facVar3.attachPath, j, z77Var.C, null, facVar3.message, facVar3.entities, null, hashMap2, true, 0, 0, mfcVar3.ttl_seconds, z77Var, null, false);
                    g.S = j2;
                    g.T = j3;
                    g.V = ha7Var;
                    q0(g);
                } else if (!(mfcVar3 instanceof mgc) && !(mfcVar3 instanceof xfc)) {
                    if (mfcVar3.phone_number != null) {
                        TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                        mfc mfcVar4 = z77Var.k.media;
                        tL_userContact_old2.phone = mfcVar4.phone_number;
                        tL_userContact_old2.first_name = mfcVar4.first_name;
                        tL_userContact_old2.last_name = mfcVar4.last_name;
                        tL_userContact_old2.id = mfcVar4.user_id;
                        fba c = fba.c(tL_userContact_old2, j, z77Var.C, null, null, null, true, 0, 0);
                        c.T = j3;
                        c.V = ha7Var;
                        c.S = j2;
                        q0(c);
                    } else if (!nth.B(j)) {
                        p0(zo6.t(z77Var), j, true, false, true, 0, 0, null, -1, j2, j3, ha7Var);
                    }
                } else {
                    fba b = fba.b(mfcVar3, j, z77Var.C, null, null, null, true, 0);
                    b.S = j2;
                    b.T = j3;
                    b.V = ha7Var;
                    q0(b);
                }
            } else if (facVar.message != null) {
                if (mfcVar instanceof ogc) {
                    tcdVar = mfcVar.webpage;
                } else {
                    tcdVar = null;
                }
                ArrayList<fec> arrayList2 = facVar.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < z77Var.k.entities.size(); i++) {
                        fec fecVar = z77Var.k.entities.get(i);
                        if ((fecVar instanceof jec) || (fecVar instanceof uec) || (fecVar instanceof yec) || (fecVar instanceof mec) || (fecVar instanceof bfc) || (fecVar instanceof zec) || (fecVar instanceof nec)) {
                            arrayList.add(fecVar);
                        }
                    }
                }
                fba d = fba.d(z77Var.k.message, j, z77Var.C, null, tcdVar, true, arrayList, null, null, true, 0, 0, null, false);
                d.S = j2;
                d.T = j3;
                d.V = ha7Var;
                q0(d);
            } else if (nth.B(j)) {
                p0(zo6.t(z77Var), j, true, false, true, 0, 0, null, -1, j2, j3, ha7Var);
            }
        }
    }

    public final void c(wee weeVar, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = weeVar.reply_to;
            if (l5cVar != null) {
                if (l5cVar instanceof n5c) {
                    l5cVar.monoforum_peer_id = n1;
                    l5cVar.flags |= 32;
                    return;
                }
                return;
            }
            l5c l5cVar2 = new l5c();
            weeVar.reply_to = l5cVar2;
            l5cVar2.monoforum_peer_id = n1;
            weeVar.flags |= 1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size != 0 && sparseArray.size() == 0) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new sg7(messagesStorage, (byte) 27));
        }
    }

    public final void d(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = tL_messages_sendMedia.reply_to;
            if (l5cVar != null) {
                if (l5cVar instanceof n5c) {
                    l5cVar.monoforum_peer_id = n1;
                    l5cVar.flags |= 32;
                    return;
                }
                return;
            }
            l5c l5cVar2 = new l5c();
            tL_messages_sendMedia.reply_to = l5cVar2;
            l5cVar2.monoforum_peer_id = n1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void d0(String str, waa waaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(waaVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            h4c n1 = getMessagesController().n1(j);
            l5c l5cVar = tL_messages_sendMessage.reply_to;
            if (l5cVar != null) {
                if (l5cVar instanceof n5c) {
                    l5cVar.monoforum_peer_id = n1;
                    l5cVar.flags |= 32;
                    return;
                }
                return;
            }
            l5c l5cVar2 = new l5c();
            tL_messages_sendMessage.reply_to = l5cVar2;
            l5cVar2.monoforum_peer_id = n1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void e0(fac facVar, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            pm.h3(new p9a(this, facVar, z, (byte) 2));
        } else {
            f0(facVar, z);
        }
    }

    public final void f(z77 z77Var) {
        ArrayList t = zo6.t(z77Var);
        if (z77Var != null && z77Var.D == 29) {
            waa waaVar = null;
            for (Map.Entry entry : this.a.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                for (int i = 0; i < arrayList.size(); i++) {
                    waa waaVar2 = (waa) arrayList.get(i);
                    if (waaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= waaVar2.x.size()) {
                                break;
                            } else if (((z77) waaVar2.x.get(i2)).j1() == z77Var.j1()) {
                                waaVar = waaVar2;
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (waaVar == null) {
                    }
                }
            }
            if (waaVar != null) {
                t.clear();
                t.addAll(waaVar.x);
            }
        }
        g(t);
    }

    public final void f0(fac facVar, boolean z) {
        boolean z2;
        if (facVar != null) {
            int i = facVar.id;
            if (i > 0) {
                this.d.put(i, facVar);
                return;
            }
            SparseArray sparseArray = this.c;
            if (sparseArray.indexOfKey(i) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i0(facVar.id, z);
            sparseArray.put(facVar.id, facVar);
            if (!z && !z2 && !z77.q3(facVar)) {
                long E0 = z77.E0(facVar);
                bm6 bm6Var = this.f;
                bm6Var.k(E0, Integer.valueOf(((Integer) bm6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(ws7.p1, new Object[0]);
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
        z77 z77Var;
        int i5;
        String G;
        fac facVar;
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
            z77 z77Var2 = (z77) arrayList.get(i8);
            if (z77Var2.r1) {
                i3 = 1;
            } else {
                i3 = i6;
            }
            long E0 = z77.E0(z77Var2.k);
            arrayList4.add(Integer.valueOf(z77Var2.j1()));
            if (z77.o4(z77Var2.k)) {
                i7 = z77.N1(z77Var2.k);
            }
            fac h0 = h0(z77Var2.j1(), z77Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            l0b v = l0b.v(this.currentAccount, z);
            g0b g0bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (g0bVar != null && g0bVar.b == z77.E0(z77Var2.k)) {
                g0b g0bVar2 = v.N;
                int j1 = z77Var2.j1();
                f0b f0bVar = g0bVar2.p;
                w31 w31Var = g0bVar2.d;
                i4 = i8;
                HashSet hashSet = g0bVar2.k;
                j = E0;
                if (!g0bVar2.n && !g0bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z77Var = (z77) it.next();
                            Iterator it2 = it;
                            if (z77Var.j1() == j1) {
                                hashSet.remove(z77Var);
                                break;
                            }
                            it = it2;
                        } else {
                            z77Var = null;
                            break;
                        }
                    }
                    if (hashSet.isEmpty()) {
                        g0bVar2.n = true;
                        g0bVar2.c.b();
                        v.N = null;
                    } else {
                        g0bVar2.g--;
                        if (z77Var != null && (facVar = z77Var.k) != null) {
                            g0bVar2.h -= facVar.paid_message_stars;
                        }
                        k0b k0bVar = g0bVar2.f;
                        if (k0bVar != null) {
                            k0bVar.b = 3000L;
                            pm.r(f0bVar);
                            pm.i3(f0bVar, 3000L);
                        }
                        xo xoVar = w31Var.b;
                        int i9 = g0bVar2.g;
                        if (i9 == 1) {
                            G = rf6.M0(2131747235, null);
                            i5 = 0;
                        } else {
                            i5 = 0;
                            G = rf6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        xoVar.setText(G);
                        w31Var.c.setText(pm.X2(rf6.H(',', "PaidMessageSentSubtitle", Math.max(i5, (int) g0bVar2.h))));
                        w31Var.a.d();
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
                        waa waaVar = (waa) arrayList6.get(i10);
                        if (waaVar.e == 4) {
                            z77 z77Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 < waaVar.x.size()) {
                                    z77Var3 = (z77) waaVar.x.get(i11);
                                    if (z77Var3.j1() == z77Var2.j1()) {
                                        i0(z77Var2.j1(), z77Var2.r1);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    i11 = -1;
                                    break;
                                }
                            }
                            if (i11 >= 0) {
                                waaVar.x.remove(i11);
                                waaVar.z.remove(i11);
                                waaVar.B.remove(i11);
                                if (!waaVar.y.isEmpty()) {
                                    waaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = waaVar.c;
                                if (tLMethod instanceof wee) {
                                    ((wee) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        v2c v2cVar = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (v2cVar instanceof d3c) {
                                            ((d3c) v2cVar).extended_media.remove(i11);
                                        } else {
                                            v2c v2cVar2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (v2cVar2 instanceof i3c) {
                                                sm8.i((i3c) v2cVar2, ((Integer) waaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof y5e) {
                                        v2c v2cVar3 = ((y5e) tLMethod).media;
                                        if (v2cVar3 instanceof d3c) {
                                            ((d3c) v2cVar3).extended_media.remove(i11);
                                        } else {
                                            v2c v2cVar4 = ((y5e) tLMethod).media;
                                            if (v2cVar4 instanceof i3c) {
                                                sm8.i((i3c) v2cVar4, ((Integer) waaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(z77Var2);
                                String str = (String) waaVar.E.get(z77Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (waaVar.x.isEmpty()) {
                                    waaVar.d();
                                } else {
                                    if (waaVar.G == z77Var2.j1()) {
                                        z77 z77Var4 = (z77) c50.g(1, waaVar.x);
                                        waaVar.G = z77Var4.j1();
                                        z77Var4.k.params.put("final", "1");
                                        rnd rndVar = new rnd();
                                        rndVar.messages.add(z77Var4.k);
                                        getMessagesStorage().n1(-2, 0, i3, waaVar.a, 0L, rndVar, false);
                                    }
                                    if (!arrayList3.contains(waaVar)) {
                                        arrayList3.add(waaVar);
                                    }
                                }
                            }
                        } else if (waaVar.m.j1() == z77Var2.j1()) {
                            i0(z77Var2.j1(), z77Var2.r1);
                            arrayList6.remove(i10);
                            waaVar.d();
                            MediaController.x().c(waaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (waaVar.d != null) {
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
                sq5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((waa) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((z77) arrayList.get(0)).m3() && ((z77) arrayList.get(0)).D1 != null) {
            k0((z77) arrayList.get(0));
        } else if (arrayList.size() != 1 || !((z77) arrayList.get(0)).m3() || !((z77) arrayList.get(0)).g4()) {
            if (!arrayList.isEmpty() && z77.r5(((z77) arrayList.get(0)).k)) {
                i2 = 9;
            } else if (!arrayList.isEmpty() && z77.o4(((z77) arrayList.get(0)).k)) {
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

    public final void g0(z77 z77Var) {
        boolean z;
        if (z77Var != null && z77Var.j1() <= 0 && !z77Var.r1) {
            fac facVar = z77Var.k;
            int i = facVar.id;
            SparseArray sparseArray = this.e;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            sparseArray.put(facVar.id, facVar);
            if (!z && !z77.q3(facVar)) {
                long E0 = z77.E0(facVar);
                bm6 bm6Var = this.h;
                bm6Var.k(E0, Integer.valueOf(((Integer) bm6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(ws7.p1, new Object[0]);
            }
        }
    }

    public final fac h0(int i, boolean z) {
        if (i > 0) {
            SparseArray sparseArray = this.d;
            fac facVar = (fac) sparseArray.get(i);
            if (facVar != null) {
                sparseArray.remove(i);
            }
            return facVar;
        }
        SparseArray sparseArray2 = this.c;
        fac facVar2 = (fac) sparseArray2.get(i);
        if (facVar2 != null) {
            sparseArray2.remove(i);
            if (!z) {
                long E0 = z77.E0(facVar2);
                bm6 bm6Var = this.f;
                Integer num = (Integer) bm6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        bm6Var.l(E0);
                    } else {
                        bm6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(ws7.p1, new Object[0]);
                }
            }
        }
        return facVar2;
    }

    public final void i0(int i, boolean z) {
        if (i <= 0 && !z) {
            SparseArray sparseArray = this.e;
            fac facVar = (fac) sparseArray.get(i);
            if (facVar != null) {
                sparseArray.remove(i);
                long E0 = z77.E0(facVar);
                bm6 bm6Var = this.h;
                Integer num = (Integer) bm6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        bm6Var.l(E0);
                    } else {
                        bm6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(ws7.p1, new Object[0]);
                }
            }
        }
    }

    public final boolean j0(long j, z77 z77Var, boolean z) {
        long j2;
        int i = 0;
        if (z77Var.j1() >= 0) {
            if (z77Var.m3()) {
                s(z77Var, null, null, null, null, null, null, null, true, z77Var.E2(), z77Var);
                return false;
            }
        } else {
            fac facVar = z77Var.k;
            gac gacVar = facVar.action;
            if (gacVar instanceof xbc) {
                if (z) {
                    k(z77Var, null, false);
                }
            } else {
                boolean z2 = gacVar instanceof TLRPC.TL_messageEncryptedAction;
                int i2 = ws7.r;
                if (z2) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (z77.E0(facVar) & 4294967295L)));
                    if (c1 == null) {
                        getMessagesStorage().S0(z77Var.r1 ? 1 : 0, z77Var.k);
                        z77Var.k.send_state = 2;
                        getNotificationCenter().k(ws7.L, Integer.valueOf(z77Var.j1()));
                        c0(z77Var.j1());
                        return false;
                    }
                    fac facVar2 = z77Var.k;
                    if (facVar2.random_id == 0) {
                        facVar2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = z77Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(c1, z77Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(c1, null, z77Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(c1, z77Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(c1, z77Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(c1, null, z77Var.k);
                        return true;
                    } else {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                            t1a secretChatHelper = getSecretChatHelper();
                            fac facVar3 = z77Var.k;
                            secretChatHelper.getClass();
                            if (c1 instanceof TLRPC.TL_encryptedChat) {
                                TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
                                if (facVar3 != null) {
                                    tL_decryptedMessageService.action = facVar3.action.encryptedAction;
                                } else {
                                    TLRPC.TL_decryptedMessageActionScreenshotMessages tL_decryptedMessageActionScreenshotMessages = new TLRPC.TL_decryptedMessageActionScreenshotMessages();
                                    tL_decryptedMessageService.action = tL_decryptedMessageActionScreenshotMessages;
                                    tL_decryptedMessageActionScreenshotMessages.random_ids = null;
                                    facVar3 = secretChatHelper.d(c1, tL_decryptedMessageActionScreenshotMessages);
                                    z77 z77Var2 = new z77(secretChatHelper.currentAccount, facVar3, false, false);
                                    z77Var2.k.send_state = 1;
                                    z77Var2.Y1 = true;
                                    secretChatHelper.getMessagesController().E5(0, facVar3.dialog_id, zo6.t(z77Var2));
                                    secretChatHelper.getNotificationCenter().k(i2, new Object[0]);
                                }
                                fac facVar4 = facVar3;
                                tL_decryptedMessageService.random_id = facVar4.random_id;
                                secretChatHelper.j(tL_decryptedMessageService, facVar4, c1, null, null, null);
                                return true;
                            }
                        } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                            if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                                getSecretChatHelper().y(c1, 0, 0, z77Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                                getSecretChatHelper().s(c1, z77Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                                getSecretChatHelper().p(c1, z77Var.k, 0L);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                                getSecretChatHelper().x(c1, z77Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                                getSecretChatHelper().q(c1, z77Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                                getSecretChatHelper().v(c1, z77Var.k);
                            }
                        }
                        return true;
                    }
                }
                if (gacVar instanceof ycc) {
                    s8d b2 = getMessagesController().b2(Long.valueOf(z77.E0(z77Var.k)));
                    int S1 = z77Var.S1();
                    fac facVar5 = z77Var.k;
                    if (b2 != null && S1 != 0 && b2.id != getUserConfig().e()) {
                        ?? tLMethod = new TLMethod();
                        ?? tLObject = new TLObject();
                        tLMethod.peer = tLObject;
                        tLObject.access_hash = b2.access_hash;
                        tLObject.user_id = b2.id;
                        if (facVar5 != null) {
                            l5c l5cVar = new l5c();
                            l5cVar.reply_to_msg_id = S1;
                            tLMethod.reply_to = l5cVar;
                            tLMethod.random_id = facVar5.random_id;
                        } else {
                            facVar5 = new fac();
                            facVar5.random_id = D();
                            facVar5.dialog_id = b2.id;
                            facVar5.unread = true;
                            facVar5.out = true;
                            int i3 = getUserConfig().i();
                            facVar5.id = i3;
                            facVar5.local_id = i3;
                            ?? tLObject2 = new TLObject();
                            facVar5.from_id = tLObject2;
                            tLObject2.user_id = getUserConfig().e();
                            facVar5.flags |= 264;
                            ihc ihcVar = new ihc();
                            facVar5.reply_to = ihcVar;
                            ihcVar.flags |= 16;
                            ihcVar.reply_to_msg_id = S1;
                            ?? tLObject3 = new TLObject();
                            facVar5.peer_id = tLObject3;
                            tLObject3.user_id = b2.id;
                            facVar5.date = getConnectionsManager().getCurrentTime();
                            facVar5.action = new gac();
                            getUserConfig().u(false);
                        }
                        tLMethod.random_id = facVar5.random_id;
                        z77 z77Var3 = new z77(this.currentAccount, facVar5, false, true);
                        z77Var3.k.send_state = 1;
                        z77Var3.Y1 = true;
                        getMessagesController().E5(0, facVar5.dialog_id, zo6.t(z77Var3));
                        getNotificationCenter().k(i2, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(facVar5);
                        getMessagesStorage().p1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(tLMethod, z77Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(z77Var.j1(), z77Var);
                }
                long E0 = z77.E0(z77Var.k);
                fac facVar6 = z77Var.k;
                String str = facVar6.attachPath;
                TLRPC.ReplyMarkup replyMarkup = facVar6.reply_markup;
                HashMap<String, String> hashMap = facVar6.params;
                boolean z3 = !facVar6.silent;
                if (z77Var.r1) {
                    i = facVar6.date;
                }
                fba e = fba.e(null, null, null, null, null, null, null, null, null, null, E0, str, null, null, null, true, z77Var, null, replyMarkup, hashMap, z3, i, 0, 0, null, null, false, false);
                fac facVar7 = z77Var.k;
                if (facVar7 != null) {
                    i5c i5cVar = facVar7.quick_reply_shortcut;
                    if (i5cVar instanceof j5c) {
                        e.O = ((j5c) i5cVar).shortcut;
                    }
                    e.P = z77.N1(facVar7);
                    facVar7 = z77Var.k;
                    e.S = facVar7.paid_message_stars;
                }
                if (facVar7 != null) {
                    j2 = facVar7.ephemeralReceiverBotId;
                } else {
                    j2 = 0;
                }
                e.Z = j2;
                e.S = j;
                q0(e);
                return true;
            }
        }
        return false;
    }

    public final void k(z77 z77Var, g8d g8dVar, boolean z) {
        int i;
        if (z77Var == null) {
            return;
        }
        long E0 = z77.E0(z77Var.k);
        long j = z77Var.k.random_id;
        boolean z2 = true;
        fac facVar = null;
        if (g8dVar != null) {
            ArrayList<a2d> arrayList = g8dVar.updates;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    a2d a2dVar = arrayList.get(i2);
                    i2++;
                    a2d a2dVar2 = a2dVar;
                    if (a2dVar2 instanceof v4d) {
                        v4d v4dVar = (v4d) a2dVar2;
                        if (v4dVar.random_id == j) {
                            i = v4dVar.id;
                            break;
                        }
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            for (int i3 = 0; i3 < g8dVar.updates.size(); i3++) {
                a2d a2dVar3 = g8dVar.updates.get(i3);
                if (a2dVar3 instanceof h5d) {
                    h5d h5dVar = (h5d) a2dVar3;
                    fac facVar2 = h5dVar.message;
                    if ((facVar2.action instanceof xbc) && facVar2.out && nth.n(facVar2.peer_id) == E0 && (i == 0 || facVar2.id == i)) {
                        g8dVar.updates.remove(i3);
                        Utilities.d.b(new b9a(this, h5dVar, (byte) 1));
                        facVar = facVar2;
                        break;
                    }
                }
            }
            if (facVar != null) {
                for (int size2 = g8dVar.updates.size() - 1; size2 >= 0; size2--) {
                    a2d a2dVar4 = g8dVar.updates.get(size2);
                    if ((a2dVar4 instanceof v4d) && ((v4d) a2dVar4).random_id == j) {
                        g8dVar.updates.remove(size2);
                    }
                }
            }
        } else {
            i = 0;
        }
        fac facVar3 = facVar;
        int i4 = z77Var.k.local_id;
        if (i4 >= 0) {
            i4 = z77Var.j1();
        }
        int i5 = i4;
        if (facVar3 == null) {
            if (z77Var.j1() > 0) {
                c0(i5);
                h0(i5, false);
                return;
            }
            if (!z && i == 0) {
                fac facVar4 = new fac();
                facVar4.id = i5;
                facVar4.dialog_id = E0;
                getMessagesStorage().S0(0, facVar4);
                z77Var.k.send_state = 2;
                z77Var.M1 = true;
                getNotificationCenter().k(ws7.L, Integer.valueOf(i5));
            } else {
                wi7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new hd7(messagesStorage, j, E0, Integer.valueOf(i5), i5, z77Var.k.date));
                z77Var.k.send_state = 0;
                z77Var.M1 = true;
                getNotificationCenter().k(ws7.I, Integer.valueOf(i5));
            }
            c0(i5);
            h0(i5, false);
            return;
        }
        facVar3.dialog_id = E0;
        facVar3.local_id = 0;
        facVar3.send_state = 0;
        Integer num = (Integer) getMessagesController().V.get(Long.valueOf(E0));
        if (num == null) {
            num = Integer.valueOf(getMessagesStorage().W(E0, true));
            getMessagesController().V.put(Long.valueOf(E0), num);
        }
        if (num.intValue() >= facVar3.id) {
            z2 = false;
        }
        facVar3.unread = z2;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(facVar3);
        getMessagesStorage().a.b(new pd7(this, j, E0, i5, facVar3, arrayList2, z77Var));
    }

    public final void k0(z77 z77Var) {
        z77Var.q1 = true;
        fac facVar = z77Var.k;
        facVar.media = z77Var.D1;
        facVar.message = z77Var.C1;
        ArrayList<fec> arrayList = z77Var.F1;
        facVar.entities = arrayList;
        facVar.attachPath = z77Var.G1;
        facVar.send_state = 0;
        int i = facVar.flags;
        if (arrayList != null) {
            facVar.flags = i | 128;
        } else {
            facVar.flags = i & (-129);
        }
        z77Var.D1 = null;
        z77Var.C1 = null;
        z77Var.F1 = null;
        z77Var.G1 = null;
        z77Var.r0 = null;
        z77Var.D = -1;
        z77Var.b6();
        z77Var.z = null;
        if (z77Var.D != 0) {
            z77Var.l0();
        } else {
            z77Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(z77Var.k);
        getMessagesStorage().p1(arrayList2, false, true, false, 0, false, z77Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(ws7.o0, Long.valueOf(z77.E0(z77Var.k)), zo6.t(z77Var));
    }

    public final void m0(boolean r18, defpackage.z77 r19, org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto r20, defpackage.t0c r21, org.telegram.ui.TwoStepVerificationActivity r22, defpackage.wu1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.m0(boolean, z77, org.telegram.tgnet.tl.TL_keyboard$KeyboardButtonProto, t0c, org.telegram.ui.TwoStepVerificationActivity, wu1):void");
    }

    public final void n0(z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        if (z77Var != null && keyboardButtonProto != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(z77.E0(z77Var.k));
            sb.append("_");
            sb.append(z77Var.j1());
            sb.append("_");
            sb.append(Utilities.f(keyboardButtonProto.getData()));
            sb.append("_");
            if (jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                str = "1";
            } else {
                str = "0";
            }
            sb.append(str);
            this.n.put(sb.toString(), z77Var);
            this.K.q();
        }
    }

    public final n5c o(jhc jhcVar) {
        ?? l5cVar = new l5c();
        l5cVar.reply_to_msg_id = jhcVar.reply_to_msg_id;
        int i = jhcVar.flags;
        if ((i & 2) != 0) {
            l5cVar.flags |= 1;
            l5cVar.top_msg_id = jhcVar.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            l5cVar.flags |= 2;
            l5cVar.reply_to_peer_id = gg7.w1(this.currentAccount).p1(jhcVar.reply_to_peer_id);
        }
        if (jhcVar.quote) {
            ArrayList<urc> arrayList = jhcVar.quote_rich;
            if (arrayList != null) {
                l5cVar.quote_rich = arrayList;
            } else if ((jhcVar.flags & 64) != 0) {
                l5cVar.flags |= 4;
                l5cVar.quote_text = jhcVar.quote_text;
            }
            if (arrayList == null && (jhcVar.flags & 128) != 0) {
                l5cVar.flags |= 8;
                l5cVar.quote_entities = jhcVar.quote_entities;
            }
            if ((jhcVar.flags & 1024) != 0) {
                l5cVar.flags |= 16;
                l5cVar.quote_offset = jhcVar.quote_offset;
            }
        }
        if ((jhcVar.flags & 2048) != 0) {
            l5cVar.flags |= 64;
            l5cVar.todo_item_id = jhcVar.todo_item_id;
        }
        byte[] bArr = jhcVar.poll_option;
        if (bArr != null) {
            l5cVar.poll_option = bArr;
        }
        return l5cVar;
    }

    public final void o0(h4c h4cVar, b3c b3cVar, long j, long j2) {
        long D;
        NativeByteBuffer nativeByteBuffer;
        if (h4cVar != null && b3cVar != null) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
            tL_messages_sendMedia.peer = h4cVar;
            boolean z = h4cVar instanceof j4c;
            int i = this.currentAccount;
            if (z) {
                tL_messages_sendMedia.silent = gg7.w1(i).c4.getBoolean("silent_" + (-h4cVar.channel_id), false);
            } else if (h4cVar instanceof n4c) {
                tL_messages_sendMedia.silent = gg7.w1(i).c4.getBoolean("silent_" + (-h4cVar.chat_id), false);
            } else {
                tL_messages_sendMedia.silent = gg7.w1(i).c4.getBoolean("silent_" + h4cVar.user_id, false);
            }
            if (j != 0) {
                D = j;
            } else {
                D = D();
            }
            tL_messages_sendMedia.random_id = D;
            tL_messages_sendMedia.message = "";
            tL_messages_sendMedia.media = b3cVar;
            long M2 = gd2.M(getMessagesController().O0(Long.valueOf(h4cVar.chat_id)), getMessagesController().P0(h4cVar.chat_id), false);
            if (M2 != zhf.h(this.currentAccount).e()) {
                tL_messages_sendMedia.send_as = getMessagesController().n1(M2);
            }
            long Q1 = getMessagesController().Q1(nth.m(h4cVar));
            if (Q1 <= 0) {
                Q1 = nth.j(getMessagesController().R2(nth.m(h4cVar)));
            }
            if (Q1 > 0) {
                tL_messages_sendMedia.flags |= 2097152;
                tL_messages_sendMedia.allow_paid_stars = Q1;
            }
            if (j2 == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(h4cVar.getObjectSize() + b3cVar.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                }
                try {
                    nativeByteBuffer.writeInt32(3);
                    nativeByteBuffer.writeInt64(j);
                    h4cVar.serializeToStream(nativeByteBuffer);
                    b3cVar.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    qe4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j2 = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_sendMedia, new hv2(this, j2, (byte) 7));
                }
                j2 = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_sendMedia, new hv2(this, j2, (byte) 7));
        }
    }

    public final u5c p(e0d e0dVar) {
        ?? l5cVar = new l5c();
        l5cVar.story_id = e0dVar.id;
        l5cVar.peer = getMessagesController().n1(e0dVar.dialogId);
        return l5cVar;
    }

    public final int p0(final java.util.ArrayList r61, long r62, final boolean r64, final boolean r65, final boolean r66, final int r67, final int r68, final defpackage.z77 r69, final int r70, long r71, final long r73, final defpackage.ha7 r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.p0(java.util.ArrayList, long, boolean, boolean, boolean, int, int, z77, int, long, long, ha7):int");
    }

    public final void q0(defpackage.fba r106) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.q0(fba):void");
    }

    public final void r0(z77 z77Var, ArrayList arrayList, p99 p99Var, boolean z, boolean z2, e eVar, qq1 qq1Var) {
        boolean z3;
        if (z77Var != null && eVar != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.reaction = new ArrayList<>();
            fac facVar = z77Var.k;
            if (facVar.isThreadMessage && facVar.fwd_from != null) {
                tLMethod.peer = getMessagesController().n1(z77Var.d1());
                tLMethod.msg_id = z77Var.k.fwd_from.saved_from_msg_id;
            } else {
                tLMethod.peer = getMessagesController().n1(z77.E0(z77Var.k));
                tLMethod.msg_id = z77Var.j1();
            }
            tLMethod.add_to_recent = z2;
            if (z2 && p99Var != null) {
                ArrayList arrayList2 = cw6.e0(this.currentAccount).I1;
                if (p99Var.f != null) {
                    ?? tLObject = new TLObject();
                    tLObject.emoticon = p99Var.f;
                    z3 = tLObject;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.document_id = p99Var.g;
                    z3 = tLObject2;
                }
                arrayList2.add(0, z3);
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    p99 p99Var2 = (p99) arrayList.get(i);
                    if (p99Var2.g != 0) {
                        ?? tLObject3 = new TLObject();
                        tLObject3.document_id = p99Var2.g;
                        tLMethod.reaction.add(tLObject3);
                        tLMethod.flags |= 1;
                    } else if (p99Var2.f != null) {
                        ?? tLObject4 = new TLObject();
                        tLObject4.emoticon = p99Var2.f;
                        tLMethod.reaction.add(tLObject4);
                        tLMethod.flags |= 1;
                    }
                }
            }
            if (z) {
                tLMethod.flags |= 2;
                tLMethod.big = true;
            }
            getConnectionsManager().sendRequest(tLMethod, new pa7(this, qq1Var, (byte) 23));
        }
    }

    public final void s(defpackage.z77 r31, defpackage.woc r32, org.telegram.tgnet.TLRPC.TL_photo r33, defpackage.bmf r34, org.telegram.tgnet.TLRPC.TL_document r35, java.lang.String r36, org.telegram.tgnet.TLRPC.PhotoSize r37, java.util.HashMap r38, boolean r39, boolean r40, java.lang.Object r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.s(z77, woc, org.telegram.tgnet.TLRPC$TL_photo, bmf, org.telegram.tgnet.TLRPC$TL_document, java.lang.String, org.telegram.tgnet.TLRPC$PhotoSize, java.util.HashMap, boolean, boolean, java.lang.Object):void");
    }

    public final void s0(defpackage.waa r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.s0(waa, boolean):void");
    }

    public final void t(z77 z77Var, e eVar, int i, int i2) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (z77.q3(z77Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
            tL_editMessage2.id = z77.T(z77Var.j1());
            tL_editMessage2.receiver_id = new TLObject();
            tL_editMessage2.welcome = true;
            tL_editMessage = tL_editMessage2;
        } else {
            y8e y8eVar = new y8e();
            y8eVar.id = z77Var.j1();
            tL_editMessage = y8eVar;
        }
        tL_editMessage.peer = getMessagesController().n1(z77.E0(z77Var.k));
        fac facVar = z77Var.k;
        if (facVar != null && (facVar.flags & 1073741824) != 0) {
            tL_editMessage.quick_reply_shortcut_id = facVar.quick_reply_shortcut_id;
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
        getConnectionsManager().sendRequest(tL_editMessage, new z78(this, eVar, tL_editMessage, (byte) 13));
    }

    public final void t0(TLRPC.Document document, String str, long j, z77 z77Var, z77 z77Var2, e0d e0dVar, nu1 nu1Var, v77 v77Var, boolean z, int i, int i2, boolean z2, Object obj, v8a v8aVar, long j2, long j3, ha7 ha7Var) {
        u0(document, str, j, null, null, z77Var, z77Var2, e0dVar, nu1Var, v77Var, z, i, i2, z2, obj, v8aVar, j2, j3, ha7Var, false);
    }

    public final void u(z77 z77Var, trc trcVar, ArrayList arrayList, e eVar, boolean z) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (z77Var != null && trcVar != null && z77Var.k != null) {
            if (z77Var.m3() && z77Var.k.reqId != 0) {
                getConnectionsManager().cancelRequest(z77Var.k.reqId, true);
                z77Var.k.reqId = 0;
            }
            if (z77.q3(z77Var.k)) {
                TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
                tL_editMessage2.id = z77.T(z77Var.j1());
                tL_editMessage2.receiver_id = new TLObject();
                tL_editMessage2.welcome = true;
                tL_editMessage = tL_editMessage2;
            } else {
                y8e y8eVar = new y8e();
                y8eVar.id = z77Var.j1();
                tL_editMessage = y8eVar;
            }
            y8e y8eVar2 = tL_editMessage;
            y8eVar2.peer = getMessagesController().n1(z77.E0(z77Var.k));
            y8eVar2.rich_message = l0(trcVar, arrayList);
            int i = y8eVar2.flags;
            int i2 = 8388608 | i;
            y8eVar2.flags = i2;
            if (z77Var.r1) {
                y8eVar2.schedule_date = z77Var.k.date;
                i2 = 8421376 | i;
                y8eVar2.flags = i2;
            }
            fac facVar = z77Var.k;
            if ((facVar.flags & 1073741824) != 0) {
                y8eVar2.quick_reply_shortcut_id = facVar.quick_reply_shortcut_id;
                y8eVar2.flags = i2 | 131072;
            }
            facVar.rich_message = trcVar;
            facVar.send_state = 3;
            int sendRequest = getConnectionsManager().sendRequest(y8eVar2, new pg2(this, z, z77Var, y8eVar2, eVar, (byte) 4));
            fac facVar2 = z77Var.k;
            if (facVar2 != null) {
                facVar2.reqId = sendRequest;
            }
            getNotificationCenter().k(ws7.o0, Long.valueOf(z77.E0(z77Var.k)), zo6.t(z77Var));
        }
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final bmf bmfVar, final z77 z77Var, final z77 z77Var2, final e0d e0dVar, final nu1 nu1Var, final v77 v77Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final v8a v8aVar, final long j2, final long j3, final ha7 ha7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (nth.B(j)) {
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
                    jvb jvbVar = document.attributes.get(i3);
                    if (jvbVar instanceof qvb) {
                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                        tL_documentAttributeVideo_layer159.flags = jvbVar.flags;
                        tL_documentAttributeVideo_layer159.round_message = jvbVar.round_message;
                        tL_documentAttributeVideo_layer159.supports_streaming = jvbVar.supports_streaming;
                        tL_documentAttributeVideo_layer159.duration = jvbVar.duration;
                        tL_documentAttributeVideo_layer159.w = jvbVar.w;
                        tL_documentAttributeVideo_layer159.h = jvbVar.h;
                        document2.attributes.add(tL_documentAttributeVideo_layer159);
                    } else {
                        document2.attributes.add(jvbVar);
                    }
                }
                if (document2.mime_type == null) {
                    document2.mime_type = "";
                }
                TLRPC.PhotoSize y = le4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    le4.I(this.currentAccount);
                    File M2 = le4.M(y, null, true, true);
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
                            qe4.g(e, true);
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
            if (z77.G3(document2, false)) {
                M.b(new Runnable() {
                    @Override
                    public final void run() {
                        String str2;
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = tq5.c(document3).q(null, null, false);
                        if ("video/mp4".equals(document3.mime_type)) {
                            str2 = ".mp4";
                        } else if ("video/x-matroska".equals(document3.mime_type)) {
                            str2 = ".mkv";
                        } else {
                            str2 = "";
                        }
                        File file = new File(le4.B(3), of4.r(q, str2));
                        if (!file.exists()) {
                            file = new File(le4.B(2), of4.r(q, str2));
                        }
                        final hba hbaVar = hba.this;
                        hba.v(hbaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {hba.C(hbaVar.getAccountInstance(), le4.y(document3.thumbs, 320, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final bmf bmfVar2 = bmfVar;
                        final z77 z77Var3 = z77Var;
                        final z77 z77Var4 = z77Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final v77 v77Var2 = v77Var;
                        final e0d e0dVar2 = e0dVar;
                        final nu1 nu1Var2 = nu1Var;
                        final v8a v8aVar2 = v8aVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final ha7 ha7Var2 = ha7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                bmf bmfVar3;
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        sq5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                String str3 = null;
                                if (nth.B(j7)) {
                                    bmfVar3 = null;
                                } else {
                                    bmfVar3 = bmfVar2;
                                }
                                fba g = fba.g(tL_document, bmfVar3, null, j7, z77Var3, z77Var4, null, null, null, null, z4, i4, i5, 0, obj2, v77Var2, false);
                                g.H = e0dVar2;
                                g.J = nu1Var2;
                                g.K = v8aVar2;
                                g.S = j5;
                                g.T = j6;
                                g.V = ha7Var2;
                                CharSequence charSequence3 = charSequence2;
                                if (charSequence3 != null) {
                                    str3 = charSequence3.toString();
                                }
                                g.b = str3;
                                g.L = z5;
                                hba.this.q0(g);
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
            fba g = fba.g((TLRPC.TL_document) document2, null, null, j, z77Var, z77Var2, null, null, null, hashMap, z, i, i2, 0, obj, v77Var, z2);
            g.H = e0dVar;
            g.J = nu1Var;
            g.K = v8aVar;
            g.S = j2;
            g.T = j3;
            g.V = ha7Var;
            g.L = z3;
            q0(g);
        }
    }

    public final int v0(z77 z77Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (z77Var != null) {
            String str = "poll_" + z77Var.I1();
            if (!this.r.containsKey(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.options = new ArrayList<>();
                tLMethod.msg_id = z77Var.j1();
                tLMethod.peer = getMessagesController().n1(z77.E0(z77Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        toc tocVar = (toc) arrayList.get(i);
                        if (tocVar != null) {
                            tLMethod.options.add(tocVar.option);
                            bArr[i] = tocVar.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(tLMethod, new gv0(this, z77Var, str, runnable, (byte) 19));
            }
        }
        return 0;
    }

    public final waa x(int i, long j) {
        int i2;
        waa waaVar = null;
        int i3 = Integer.MIN_VALUE;
        for (Map.Entry entry : this.a.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                waa waaVar2 = (waa) arrayList.get(i4);
                byte b = waaVar2.e;
                if ((b == 4 || b == 0) && waaVar2.a == j) {
                    z77 z77Var = waaVar2.m;
                    if (z77Var != null) {
                        i2 = z77Var.j1();
                    } else {
                        ArrayList arrayList2 = waaVar2.x;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            i2 = ((z77) c50.g(1, waaVar2.x)).j1();
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 != 0 && i2 > i && waaVar == null && i3 < i2) {
                        waaVar = waaVar2;
                        i3 = i2;
                    }
                }
            }
        }
        return waaVar;
    }

    public final void y0(defpackage.z77 r28, defpackage.fac r29, int r30, java.util.List r31, boolean r32, int r33, java.util.HashMap r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.y0(z77, fac, int, java.util.List, boolean, int, java.util.HashMap):void");
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = sq5.H(str, uri, pm.b1(z), pm.b1(z), true);
        if (H == null) {
            H = sq5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = sq5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = sq5.X(null, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(z), pm.b1(z), 99, false, 101, 101, false);
        } else {
            X = sq5.X(null, bitmap, Bitmap.CompressFormat.JPEG, pm.b1(z), pm.b1(z), 80, false, 101, 101, false);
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

    public final void z0(waa waaVar, v2c v2cVar, f1c f1cVar, String str) {
        int i = ws7.Y1;
        if (v2cVar != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.media = v2cVar;
            TLMethod tLMethod2 = waaVar.c;
            if (tLMethod2 instanceof wee) {
                wee weeVar = (wee) tLMethod2;
                tLMethod.peer = weeVar.peer;
                int i2 = 0;
                while (true) {
                    if (i2 >= weeVar.multi_media.size()) {
                        break;
                    } else if (weeVar.multi_media.get(i2).media == v2cVar) {
                        e0((fac) waaVar.z.get(i2), waaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    } else {
                        i2++;
                    }
                }
            } else {
                if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                    v2c v2cVar2 = tL_messages_sendMedia.media;
                    if (v2cVar2 instanceof d3c) {
                        tLMethod.peer = tL_messages_sendMedia.peer;
                        d3c d3cVar = (d3c) v2cVar2;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= d3cVar.extended_media.size()) {
                                break;
                            } else if (d3cVar.extended_media.get(i3) == v2cVar) {
                                e0((fac) waaVar.z.get(i3), waaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                        v2c v2cVar3 = tL_messages_sendMedia2.media;
                        if (v2cVar3 instanceof i3c) {
                            tLMethod.peer = tL_messages_sendMedia2.peer;
                            int a = sm8.a((i3c) v2cVar3, v2cVar);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= waaVar.C.size()) {
                                    break;
                                } else if (((Integer) waaVar.C.get(i4)).intValue() == a) {
                                    e0((fac) waaVar.z.get(i4), waaVar.H);
                                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                if (tLMethod2 instanceof y5e) {
                    y5e y5eVar = (y5e) tLMethod2;
                    v2c v2cVar4 = y5eVar.media;
                    if (v2cVar4 instanceof d3c) {
                        tLMethod.peer = y5eVar.peer;
                        d3c d3cVar2 = (d3c) v2cVar4;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= d3cVar2.extended_media.size()) {
                                break;
                            } else if (d3cVar2.extended_media.get(i5) == v2cVar) {
                                e0((fac) waaVar.z.get(i5), waaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        y5e y5eVar2 = (y5e) tLMethod2;
                        v2c v2cVar5 = y5eVar2.media;
                        if (v2cVar5 instanceof i3c) {
                            tLMethod.peer = y5eVar2.peer;
                            int a2 = sm8.a((i3c) v2cVar5, v2cVar);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= waaVar.C.size()) {
                                    break;
                                } else if (((Integer) waaVar.C.get(i6)).intValue() == a2) {
                                    e0((fac) waaVar.z.get(i6), waaVar.H);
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
            getConnectionsManager().sendRequest(tLMethod, new u9a(this, v2cVar, waaVar, (byte) 0));
        } else if (f1cVar != null) {
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) waaVar.d;
            int i7 = 0;
            while (true) {
                if (i7 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                    break;
                } else if (tL_messages_sendEncryptedMultiMedia.files.get(i7) == f1cVar) {
                    e0((fac) waaVar.z.get(i7), waaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                } else {
                    i7++;
                }
            }
            s0(waaVar, false);
        }
    }
}
