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
public final class gf implements RequestDelegate {
    public final byte a;
    public final Object b;

    public gf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator taVar;
        Locale locale;
        Comparator taVar2;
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
                    ah7.s1(k5Var.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                pl.e3(new bw6((us) obj, tL_error, tLObject, (byte) 9));
                return;
            case 2:
                pl.e3(new bw6((be0) obj, tL_error, tLObject, (byte) 15));
                return;
            case 3:
                pl.e3(new x30((ok0) obj, tLObject, (byte) 7));
                return;
            case 4:
                c8a c8aVar = (c8a) obj;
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
                        if (qf6.D0().y != null) {
                            locale = qf6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        taVar = new io0(collator, (byte) 0);
                    } else {
                        taVar = new ta((byte) 9);
                    }
                    Collections.sort(arrayList, taVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new jo0(taVar, (byte) 0));
                    }
                    pl.e3(new bw6(c8aVar, hashMap, arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                kg2 kg2Var = (kg2) obj;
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
                                String M0 = qf6.M0(2131750473, null);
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
                        if (qf6.D0().y != null) {
                            locale2 = qf6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        taVar2 = new io0(collator2, (byte) 0);
                    } else {
                        taVar2 = new ta((byte) 9);
                    }
                    Collections.sort(arrayList2, taVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new jo0(taVar2, (byte) 1));
                    }
                    pl.e3(new bw6(kg2Var, hashMap2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                pl.e3(new x30((gu0) obj, tLObject, (byte) 16));
                return;
            case 7:
                pl.e3(new x30((hu0) obj, tLObject, (byte) 17));
                return;
            case 8:
                pl.e3(new y31((x41) obj, tLObject, (byte) 1));
                return;
            case 9:
                f51 f51Var = (f51) obj;
                f51Var.getClass();
                pl.e3(new sv0(f51Var, tL_error, tLObject, (byte) 6));
                return;
            case 10:
                pl.e3(new sv0((ja1) obj, tL_error, tLObject, (byte) 13));
                return;
            case 11:
                pl.e3(new gz1((s32) obj, tL_error, (byte) 10));
                return;
            case 12:
                pl.e3(new cp1((sa2) obj, (byte) 28));
                return;
            case 13:
                pl.e3(new gz1((dc2) obj, tLObject, (byte) 29));
                return;
            case 14:
                sh2 sh2Var = (sh2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    sh2Var.getMessagesController().Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        pl.f3(new yb2(sh2Var, updates, (byte) 14), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                zv2 zv2Var = (zv2) obj;
                zv2Var.getClass();
                pl.e3(new nv2(zv2Var, (byte) 2));
                return;
            case 16:
                pl.e3(new zw2((w33) obj, tLObject, (byte) 13));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                pl.e3(new b93(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                pl.e3(new vi3((jm3) obj, tLObject, (byte) 7));
                return;
            case 19:
                s2a s2aVar = (s2a) obj;
                s2aVar.getClass();
                pl.e3(new vi3(s2aVar, tLObject, (byte) 9));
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
                    synchronized (rp3.class) {
                        rp3.a = arrayList3;
                        rp3.k(arrayList3);
                    }
                    ve4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.Z();
                    DictationAsr.o();
                } else {
                    StringBuilder sb = new StringBuilder("Dictation: speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    ep9.r(str, sb);
                }
                synchronized (rp3.class) {
                    rp3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                pl.e3(new mg2((ns3) obj, tLObject, (byte) 2));
                return;
            case 22:
                pl.e3(new vi3((ky3) obj, tLObject, (byte) 28));
                return;
            case 23:
                pl.e3(new d24((o24) obj, tLObject, (byte) 1));
                return;
            case 24:
                x34 x34Var = (x34) obj;
                if (tLObject != null) {
                    pl.e3(new d24(x34Var, tLObject, (byte) 5));
                    return;
                }
                return;
            case 25:
                kf kfVar = (kf) obj;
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
                wc4.e.postRunnable(new fn3(kfVar, i5, (byte) 8), 0L);
                return;
            case 26:
                ae4 ae4Var = (ae4) obj;
                if (tL_error != null) {
                    ae4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    ae4Var.E0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (ae4Var.q0 == null) {
                            ae4Var.q0 = new HashMap();
                        }
                        for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i6);
                            ae4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i7 = 0; i7 < ae4Var.I0.size(); i7++) {
                        zd4 zd4Var = (zd4) ae4Var.I0.get(i7);
                        if (ae4Var.M != null || ae4Var.a0 == zd4Var.e) {
                            ae4Var.I0.remove(i7);
                            if (!ae4Var.k(zd4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = zd4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = zd4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = zd4Var.h;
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
                pl.e3(new ph4((th4) obj, tL_error, tLObject, (byte) 0));
                return;
            case 28:
                xj4 xj4Var = (xj4) obj;
                if (xj4Var != null) {
                    pl.e3(xj4Var);
                    return;
                }
                return;
            default:
                pl.e3(new dv2((jic) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
