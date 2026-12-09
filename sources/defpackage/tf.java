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
        int i;
        byte b = this.a;
        String str2 = null;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                k5 k5Var = (k5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    xi7.s1(k5Var.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.f3(new wx6((ft) obj, tL_error, tLObject, (byte) 9));
                return;
            case 2:
                bm.f3(new wx6((le0) obj, tL_error, tLObject, (byte) 15));
                return;
            case 3:
                bm.f3(new f40((yk0) obj, tLObject, (byte) 8));
                return;
            case 4:
                paa paaVar = (paa) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_help_countriesList.countries.size(); i3++) {
                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i3);
                        String str3 = tL_help_country.name;
                        if (str3 != null) {
                            tL_help_country.default_name = str3;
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
                        if (kh6.D0().y != null) {
                            locale = kh6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        waVar = new so0(collator, (byte) 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new to0(waVar, (byte) 0));
                    }
                    bm.f3(new wx6(paaVar, hashMap, arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                sg2 sg2Var = (sg2) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList2 = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < tL_help_countriesList2.countries.size(); i4++) {
                        TLRPC.TL_help_country tL_help_country2 = tL_help_countriesList2.countries.get(i4);
                        boolean equalsIgnoreCase = tL_help_country2.iso2.equalsIgnoreCase("FT");
                        String str4 = tL_help_country2.name;
                        if (str4 != null) {
                            tL_help_country2.default_name = str4;
                        }
                        if (!tL_help_country2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = kh6.M0(2131750474, null);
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
                        if (kh6.D0().y != null) {
                            locale2 = kh6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        waVar2 = new so0(collator2, (byte) 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new to0(waVar2, (byte) 1));
                    }
                    bm.f3(new wx6(sg2Var, hashMap2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                bm.f3(new f40((qu0) obj, tLObject, (byte) 17));
                return;
            case 7:
                bm.f3(new f40((ru0) obj, tLObject, (byte) 18));
                return;
            case 8:
                bm.f3(new i41((h51) obj, tLObject, (byte) 2));
                return;
            case 9:
                p51 p51Var = (p51) obj;
                p51Var.getClass();
                bm.f3(new cw0(p51Var, tL_error, tLObject, (byte) 6));
                return;
            case 10:
                bm.f3(new cw0((ta1) obj, tL_error, tLObject, (byte) 13));
                return;
            case 11:
                bm.f3(new kz1((a42) obj, tL_error, (byte) 11));
                return;
            case 12:
                bm.f3(new ab2((bb2) obj, (byte) 0));
                return;
            case 13:
                bm.f3(new dc2((mc2) obj, tLObject, (byte) 0));
                return;
            case 14:
                ai2 ai2Var = (ai2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ai2Var.getMessagesController().Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new dc2(ai2Var, updates, (byte) 15), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                iw2 iw2Var = (iw2) obj;
                iw2Var.getClass();
                bm.f3(new wv2(iw2Var, (byte) 2));
                return;
            case 16:
                bm.f3(new ix2((g43) obj, tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                bm.f3(new k93(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                bm.f3(new gg3((sm3) obj, tLObject, (byte) 8));
                return;
            case 19:
                d5a d5aVar = (d5a) obj;
                d5aVar.getClass();
                bm.f3(new gg3(d5aVar, tLObject, (byte) 10));
                return;
            case 20:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<T> arrayList4 = ((Vector) tLObject).objects;
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        if (obj2 instanceof TLRPC.TL_transcriptionModel) {
                            TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) obj2;
                            if (tL_transcriptionModel.document instanceof TLRPC.TL_document) {
                                arrayList3.add(tL_transcriptionModel);
                            }
                        }
                    }
                    synchronized (zp3.class) {
                        zp3.a = arrayList3;
                        zp3.l(arrayList3);
                    }
                    mf4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.c0();
                    DictationAsr.p();
                } else {
                    StringBuilder sb = new StringBuilder("Dictation: speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    op9.s(str, sb);
                }
                synchronized (zp3.class) {
                    zp3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                bm.f3(new ug2((ws3) obj, tLObject, (byte) 2));
                return;
            case 22:
                bm.f3(new gg3((ty3) obj, tLObject, (byte) 29));
                return;
            case 23:
                bm.f3(new i04((w24) obj, tLObject, (byte) 2));
                return;
            case 24:
                f44 f44Var = (f44) obj;
                if (tLObject != null) {
                    bm.f3(new i04(f44Var, tLObject, (byte) 6));
                    return;
                }
                return;
            case 25:
                wf wfVar = (wf) obj;
                if (tL_error != null) {
                    str2 = tL_error.text;
                    i = tL_error.code;
                } else {
                    i = 0;
                }
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i5 = -3;
                if (str2 == null) {
                    if (z) {
                        i5 = -1;
                    }
                } else if (str2.equals("ACCESS_DENIED")) {
                    i5 = -2;
                } else {
                    if (i == 420) {
                        try {
                            i5 = Math.max(0, Integer.parseInt(str2.substring(str2.lastIndexOf(95) + 1)));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (i < 0 || i >= 500 || str2.contains("TIMEOUT") || str2.equals("ENGINE_SWITCHED") || str2.equals("TL_VERIFICATION_ERROR")) {
                        i5 = -4;
                    }
                }
                od4.e.postRunnable(new v23(wfVar, i5, (byte) 9), 0L);
                return;
            case 26:
                re4 re4Var = (re4) obj;
                if (tL_error != null) {
                    re4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    re4Var.E0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (re4Var.q0 == null) {
                            re4Var.q0 = new HashMap();
                        }
                        for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i6);
                            re4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i7 = 0; i7 < re4Var.I0.size(); i7++) {
                        qe4 qe4Var = (qe4) re4Var.I0.get(i7);
                        if (re4Var.M != null || re4Var.a0 == qe4Var.e) {
                            re4Var.I0.remove(i7);
                            if (!re4Var.k(qe4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = qe4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = qe4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = qe4Var.h;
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
            case 27:
                bm.f3(new ii4((mi4) obj, tL_error, tLObject, (byte) 0));
                return;
            case 28:
                nk4 nk4Var = (nk4) obj;
                if (nk4Var != null) {
                    bm.f3(nk4Var);
                    return;
                }
                return;
            default:
                bm.f3(new mv2((zkc) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
