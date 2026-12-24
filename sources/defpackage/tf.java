package defpackage;

import android.os.Build;
import j$.util.Objects;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
public final class tf implements RequestDelegate {
    public final byte a;
    public final Object b;

    public tf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator waVar;
        Locale locale;
        Comparator waVar2;
        Locale locale2;
        String str;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                k5 k5Var = (k5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    pk7.u1(k5Var.a).b4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.g3(new lz6((Object) ((gt) obj), (Object) tL_error, (Object) tLObject, (byte) 9));
                return;
            case 2:
                bm.g3(new lz6((Object) ((me0) obj), (Object) tL_error, (Object) tLObject, (byte) 14));
                return;
            case 3:
                bm.g3(new d40((yk0) obj, tLObject, (byte) 8));
                return;
            case 4:
                nda ndaVar = (nda) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
                        String str2 = tL_help_country.name;
                        if (str2 != null) {
                            tL_help_country.default_name = str2;
                        }
                        if (!tL_help_country.hidden && !tL_help_country.iso2.equalsIgnoreCase("FT")) {
                            String upperCase = tL_help_country.default_name.substring(0, 1).toUpperCase();
                            List list = (List) hashMap.get(upperCase);
                            if (list == null) {
                                list = new ArrayList();
                                hashMap.put(upperCase, list);
                                arrayList.add(upperCase);
                            }
                            list.add(tL_help_country);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        if (wi6.D0().y != null) {
                            locale = wi6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        waVar = new ro0(collator, (byte) 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new so0(waVar, (byte) 0));
                    }
                    bm.g3(new lz6(ndaVar, hashMap, arrayList, (byte) 20));
                    return;
                }
                return;
            case 5:
                ah2 ah2Var = (ah2) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList2 = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < tL_help_countriesList2.countries.size(); i3++) {
                        TLRPC.TL_help_country tL_help_country2 = tL_help_countriesList2.countries.get(i3);
                        boolean equalsIgnoreCase = tL_help_country2.iso2.equalsIgnoreCase("FT");
                        String str3 = tL_help_country2.name;
                        if (str3 != null) {
                            tL_help_country2.default_name = str3;
                        }
                        if (!tL_help_country2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = wi6.M0(2131750472, null);
                                tL_help_country2.default_name = M0;
                                tL_help_country2.name = M0;
                            }
                            String upperCase2 = tL_help_country2.default_name.substring(0, 1).toUpperCase();
                            List list3 = (List) hashMap2.get(upperCase2);
                            if (list3 == null) {
                                list3 = new ArrayList();
                                hashMap2.put(upperCase2, list3);
                                arrayList2.add(upperCase2);
                            }
                            list3.add(tL_help_country2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        if (wi6.D0().y != null) {
                            locale2 = wi6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        waVar2 = new ro0(collator2, (byte) 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new so0(waVar2, (byte) 1));
                    }
                    bm.g3(new lz6(ah2Var, hashMap2, arrayList2, (byte) 22));
                    return;
                }
                return;
            case 6:
                bm.g3(new d40((mu0) obj, tLObject, (byte) 17));
                return;
            case 7:
                bm.g3(new d40((nu0) obj, tLObject, (byte) 18));
                return;
            case 8:
                bm.g3(new f41((e51) obj, tLObject, (byte) 2));
                return;
            case 9:
                m51 m51Var = (m51) obj;
                m51Var.getClass();
                bm.g3(new tw0(m51Var, tL_error, tLObject, (byte) 5));
                return;
            case 10:
                bm.g3(new tw0((ta1) obj, tL_error, tLObject, (byte) 12));
                return;
            case 11:
                bm.g3(new dz1((p32) obj, tL_error, (byte) 9));
                return;
            case 12:
                bm.g3(new ep1((ab2) obj, (byte) 28));
                return;
            case 13:
                bm.g3(new dz1((oc2) obj, tLObject, (byte) 28));
                return;
            case 14:
                ji2 ji2Var = (ji2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ji2Var.getMessagesController().b4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.h3(new jc2(ji2Var, updates, (byte) 13), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qw2 qw2Var = (qw2) obj;
                qw2Var.getClass();
                bm.g3(new ew2(qw2Var, (byte) 2));
                return;
            case 16:
                bm.g3(new qy2((n43) obj, tLObject, (byte) 12));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                bm.g3(new r93(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                bm.g3(new uj3((en3) obj, tLObject, (byte) 6));
                return;
            case 19:
                mo3 mo3Var = (mo3) obj;
                mo3Var.getClass();
                bm.g3(new uj3(mo3Var, tLObject, (byte) 8));
                return;
            case 20:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<T> arrayList4 = ((Vector) tLObject).objects;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj2 = arrayList4.get(i);
                        i++;
                        if (obj2 instanceof TLRPC.TL_transcriptionModel) {
                            TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) obj2;
                            if (tL_transcriptionModel.document instanceof TLRPC.TL_document) {
                                arrayList3.add(tL_transcriptionModel);
                            }
                        }
                    }
                    synchronized (rq3.class) {
                        rq3.a = arrayList3;
                        rq3.l(arrayList3);
                    }
                    zf4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    StringBuilder sb = new StringBuilder("Dictation: speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    nu9.s(str, sb);
                }
                synchronized (rq3.class) {
                    rq3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                bm.g3(new ch2((ot3) obj, tLObject, (byte) 2));
                return;
            case 22:
                bm.g3(new uj3((hz3) obj, tLObject, (byte) 27));
                return;
            case 23:
                bm.g3(new z24((k34) obj, tLObject, (byte) 0));
                return;
            case 24:
                s44 s44Var = (s44) obj;
                if (tLObject != null) {
                    bm.g3(new z24(s44Var, tLObject, (byte) 4));
                    return;
                }
                return;
            case 25:
                ef4 ef4Var = (ef4) obj;
                if (tL_error != null) {
                    ef4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    ef4Var.F0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (ef4Var.r0 == null) {
                            ef4Var.r0 = new HashMap();
                        }
                        for (int i4 = 0; i4 < vector.objects.size(); i4++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i4);
                            ef4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i5 = 0; i5 < ef4Var.J0.size(); i5++) {
                        df4 df4Var = (df4) ef4Var.J0.get(i5);
                        if (ef4Var.N != null || ef4Var.b0 == df4Var.e) {
                            ef4Var.J0.remove(i5);
                            if (!ef4Var.k(df4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = df4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = df4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = df4Var.h;
                                if (tL_upload_cdnFile != null) {
                                    tL_upload_cdnFile.disableFree = false;
                                    tL_upload_cdnFile.freeResources();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 26:
                bm.g3(new ui4((yi4) obj, tL_error, tLObject, (byte) 0));
                return;
            case 27:
                zk4 zk4Var = (zk4) obj;
                if (zk4Var != null) {
                    bm.g3(zk4Var);
                    return;
                }
                return;
            case 28:
                bm.g3(new pi4((e85) obj, tLObject, (byte) 17));
                return;
            default:
                bm.g3(new ui4((gc5) obj, tL_error, tLObject, (byte) 21));
                return;
        }
    }
}
