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
public final class sg implements RequestDelegate {
    public final byte a;
    public final Object b;

    public sg(Object obj, byte b) {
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
                    kq7.w1(k5Var.a).f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                an.h3(new h57((gu) obj, tL_error, tLObject, (byte) 9));
                return;
            case 2:
                an.h3(new h57((vf0) obj, tL_error, tLObject, (byte) 14));
                return;
            case 3:
                an.h3(new y20((hm0) obj, tLObject, (byte) 10));
                return;
            case 4:
                wka wkaVar = (wka) obj;
                if (tLObject != null) {
                    ckc ckcVar = (ckc) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < ckcVar.countries.size(); i2++) {
                        TLRPC.TL_help_country tL_help_country = ckcVar.countries.get(i2);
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
                        if (qo6.D0().y != null) {
                            locale = qo6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        waVar = new fq0(collator, (byte) 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new gq0(waVar, (byte) 0));
                    }
                    an.h3(new h57(wkaVar, hashMap, arrayList, (byte) 20));
                    return;
                }
                return;
            case 5:
                yi2 yi2Var = (yi2) obj;
                if (tLObject != null) {
                    ckc ckcVar2 = (ckc) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < ckcVar2.countries.size(); i3++) {
                        TLRPC.TL_help_country tL_help_country2 = ckcVar2.countries.get(i3);
                        boolean equalsIgnoreCase = tL_help_country2.iso2.equalsIgnoreCase("FT");
                        String str3 = tL_help_country2.name;
                        if (str3 != null) {
                            tL_help_country2.default_name = str3;
                        }
                        if (!tL_help_country2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = qo6.M0(2131750439, null);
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
                        if (qo6.D0().y != null) {
                            locale2 = qo6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        waVar2 = new fq0(collator2, (byte) 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new gq0(waVar2, (byte) 1));
                    }
                    an.h3(new h57(yi2Var, hashMap2, arrayList2, (byte) 22));
                    return;
                }
                return;
            case 6:
                an.h3(new y20((yv0) obj, tLObject, (byte) 19));
                return;
            case 7:
                an.h3(new y20((zv0) obj, tLObject, (byte) 20));
                return;
            case 8:
                an.h3(new b31((s61) obj, tLObject, (byte) 4));
                return;
            case 9:
                a71 a71Var = (a71) obj;
                a71Var.getClass();
                an.h3(new fy0(a71Var, tL_error, tLObject, (byte) 5));
                return;
            case 10:
                an.h3(new fy0((gc1) obj, tL_error, tLObject, (byte) 12));
                return;
            case 11:
                an.h3(new v02((n52) obj, tL_error, (byte) 11));
                return;
            case 12:
                an.h3(new xc2((yc2) obj, (byte) 0));
                return;
            case 13:
                an.h3(new ce2((le2) obj, tLObject, (byte) 0));
                return;
            case 14:
                hk2 hk2Var = (hk2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    hk2Var.getMessagesController().f4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        an.i3(new ce2(hk2Var, updates, (byte) 15), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ty2 ty2Var = (ty2) obj;
                ty2Var.getClass();
                an.h3(new hy2(ty2Var, (byte) 2));
                return;
            case 16:
                an.h3(new sz2((q63) obj, tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                an.h3(new yb3(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                an.h3(new uj3((qq3) obj, tLObject, (byte) 9));
                return;
            case 19:
                yr3 yr3Var = (yr3) obj;
                yr3Var.getClass();
                an.h3(new uj3(yr3Var, tLObject, (byte) 11));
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
                        if (obj2 instanceof w9c) {
                            w9c w9cVar = (w9c) obj2;
                            if (w9cVar.document instanceof TLRPC.TL_document) {
                                arrayList3.add(w9cVar);
                            }
                        }
                    }
                    synchronized (du3.class) {
                        du3.a = arrayList3;
                        du3.l(arrayList3);
                    }
                    mk4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    StringBuilder sb = new StringBuilder("Dictation: speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    de9.r(str, sb);
                }
                synchronized (du3.class) {
                    du3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                an.h3(new aj2((cx3) obj, tLObject, (byte) 2));
                return;
            case 22:
                an.h3(new e34((f34) obj, tLObject, (byte) 0));
                return;
            case 23:
                an.h3(new e34((g74) obj, tLObject, (byte) 3));
                return;
            case 24:
                o84 o84Var = (o84) obj;
                if (tLObject != null) {
                    an.h3(new e34(o84Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                rj4 rj4Var = (rj4) obj;
                if (tL_error != null) {
                    rj4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    rj4Var.F0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (rj4Var.r0 == null) {
                            rj4Var.r0 = new HashMap();
                        }
                        for (int i4 = 0; i4 < vector.objects.size(); i4++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i4);
                            rj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i5 = 0; i5 < rj4Var.J0.size(); i5++) {
                        qj4 qj4Var = (qj4) rj4Var.J0.get(i5);
                        if (rj4Var.N != null || rj4Var.b0 == qj4Var.e) {
                            rj4Var.J0.remove(i5);
                            if (!rj4Var.k(qj4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = qj4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = qj4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = qj4Var.h;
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
                an.h3(new jn4((nn4) obj, tL_error, tLObject, (byte) 0));
                return;
            case 27:
                rp4 rp4Var = (rp4) obj;
                if (rp4Var != null) {
                    an.h3(rp4Var);
                    return;
                }
                return;
            case 28:
                an.h3(new en4((md5) obj, tLObject, (byte) 25));
                return;
            default:
                an.h3(new jn4((oh5) obj, tL_error, tLObject, (byte) 21));
                return;
        }
    }
}
