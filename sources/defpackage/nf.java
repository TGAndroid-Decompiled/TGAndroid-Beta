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
public final class nf implements RequestDelegate {
    public final byte a;
    public final Object b;

    public nf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator vaVar;
        Locale locale;
        Comparator vaVar2;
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
                    qh7.s1(k5Var.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                ul.e3(new rw6((Object) ((zs) obj), (Object) tL_error, (Object) tLObject, (byte) 9));
                return;
            case 2:
                ul.e3(new rw6((Object) ((ge0) obj), (Object) tL_error, (Object) tLObject, (byte) 15));
                return;
            case 3:
                ul.e3(new c40((tk0) obj, tLObject, (byte) 7));
                return;
            case 4:
                u9a u9aVar = (u9a) obj;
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
                        if (fg6.D0().y != null) {
                            locale = fg6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        vaVar = new no0(collator, (byte) 0);
                    } else {
                        vaVar = new va((byte) 9);
                    }
                    Collections.sort(arrayList, vaVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new oo0(vaVar, (byte) 0));
                    }
                    ul.e3(new rw6(u9aVar, hashMap, arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                og2 og2Var = (og2) obj;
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
                                String M0 = fg6.M0(2131750474, null);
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
                        if (fg6.D0().y != null) {
                            locale2 = fg6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        vaVar2 = new no0(collator2, (byte) 0);
                    } else {
                        vaVar2 = new va((byte) 9);
                    }
                    Collections.sort(arrayList2, vaVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new oo0(vaVar2, (byte) 1));
                    }
                    ul.e3(new rw6(og2Var, hashMap2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                ul.e3(new c40((lu0) obj, tLObject, (byte) 16));
                return;
            case 7:
                ul.e3(new c40((mu0) obj, tLObject, (byte) 17));
                return;
            case 8:
                ul.e3(new d41((c51) obj, tLObject, (byte) 1));
                return;
            case 9:
                k51 k51Var = (k51) obj;
                k51Var.getClass();
                ul.e3(new xv0(k51Var, tL_error, tLObject, (byte) 6));
                return;
            case 10:
                ul.e3(new xv0((oa1) obj, tL_error, tLObject, (byte) 13));
                return;
            case 11:
                ul.e3(new kz1((w32) obj, tL_error, (byte) 10));
                return;
            case 12:
                ul.e3(new hp1((wa2) obj, (byte) 28));
                return;
            case 13:
                ul.e3(new kz1((hc2) obj, tLObject, (byte) 29));
                return;
            case 14:
                wh2 wh2Var = (wh2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wh2Var.getMessagesController().Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        ul.f3(new cc2(wh2Var, updates, (byte) 14), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                dw2 dw2Var = (dw2) obj;
                dw2Var.getClass();
                ul.e3(new qv2(dw2Var, (byte) 2));
                return;
            case 16:
                ul.e3(new dx2((a43) obj, tLObject, (byte) 13));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                ul.e3(new f93(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                ul.e3(new aj3((om3) obj, tLObject, (byte) 7));
                return;
            case 19:
                j4a j4aVar = (j4a) obj;
                j4aVar.getClass();
                ul.e3(new aj3(j4aVar, tLObject, (byte) 9));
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
                    synchronized (wp3.class) {
                        wp3.a = arrayList3;
                        wp3.l(arrayList3);
                    }
                    if4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.c0();
                    DictationAsr.p();
                } else {
                    StringBuilder sb = new StringBuilder("Dictation: speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    to9.s(str, sb);
                }
                synchronized (wp3.class) {
                    wp3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                ul.e3(new qg2((ss3) obj, tLObject, (byte) 2));
                return;
            case 22:
                ul.e3(new aj3((py3) obj, tLObject, (byte) 28));
                return;
            case 23:
                ul.e3(new h24((s24) obj, tLObject, (byte) 1));
                return;
            case 24:
                b44 b44Var = (b44) obj;
                if (tLObject != null) {
                    ul.e3(new h24(b44Var, tLObject, (byte) 5));
                    return;
                }
                return;
            case 25:
                qf qfVar = (qf) obj;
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
                kd4.e.postRunnable(new kn3(qfVar, i5, (byte) 8), 0L);
                return;
            case 26:
                ne4 ne4Var = (ne4) obj;
                if (tL_error != null) {
                    ne4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    ne4Var.E0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (ne4Var.q0 == null) {
                            ne4Var.q0 = new HashMap();
                        }
                        for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i6);
                            ne4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i7 = 0; i7 < ne4Var.I0.size(); i7++) {
                        me4 me4Var = (me4) ne4Var.I0.get(i7);
                        if (ne4Var.M != null || ne4Var.a0 == me4Var.e) {
                            ne4Var.I0.remove(i7);
                            if (!ne4Var.k(me4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = me4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = me4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = me4Var.h;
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
                ul.e3(new ei4((Object) ((ii4) obj), (Object) tL_error, (Object) tLObject, (byte) 0));
                return;
            case 28:
                jk4 jk4Var = (jk4) obj;
                if (jk4Var != null) {
                    ul.e3(jk4Var);
                    return;
                }
                return;
            default:
                ul.e3(new hv2((fkc) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
