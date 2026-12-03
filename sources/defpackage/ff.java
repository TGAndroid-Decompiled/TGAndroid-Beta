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
public final class ff implements RequestDelegate {
    public final byte a;
    public final Object b;

    public ff(Object obj, byte b) {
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
                    yg7.s1(k5Var.a).X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                ol.d3(new zv6((ts) obj, tL_error, tLObject, (byte) 9));
                return;
            case 2:
                ol.d3(new zv6((ae0) obj, tL_error, tLObject, (byte) 15));
                return;
            case 3:
                ol.d3(new w30((nk0) obj, tLObject, (byte) 7));
                return;
            case 4:
                b8a b8aVar = (b8a) obj;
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
                        if (of6.D0().y != null) {
                            locale = of6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        taVar = new ho0(collator, (byte) 0);
                    } else {
                        taVar = new ta((byte) 9);
                    }
                    Collections.sort(arrayList, taVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new io0(taVar, (byte) 0));
                    }
                    ol.d3(new zv6(b8aVar, hashMap, arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                jg2 jg2Var = (jg2) obj;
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
                                String M0 = of6.M0(2131750473, null);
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
                        if (of6.D0().y != null) {
                            locale2 = of6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        taVar2 = new ho0(collator2, (byte) 0);
                    } else {
                        taVar2 = new ta((byte) 9);
                    }
                    Collections.sort(arrayList2, taVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new io0(taVar2, (byte) 1));
                    }
                    ol.d3(new zv6(jg2Var, hashMap2, arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                ol.d3(new w30((fu0) obj, tLObject, (byte) 16));
                return;
            case 7:
                ol.d3(new w30((gu0) obj, tLObject, (byte) 17));
                return;
            case 8:
                ol.d3(new x31((w41) obj, tLObject, (byte) 1));
                return;
            case 9:
                e51 e51Var = (e51) obj;
                e51Var.getClass();
                ol.d3(new rv0(e51Var, tL_error, tLObject, (byte) 6));
                return;
            case 10:
                ol.d3(new rv0((ia1) obj, tL_error, tLObject, (byte) 13));
                return;
            case 11:
                ol.d3(new fz1((r32) obj, tL_error, (byte) 10));
                return;
            case 12:
                ol.d3(new ap1((ra2) obj, (byte) 28));
                return;
            case 13:
                ol.d3(new fz1((cc2) obj, tLObject, (byte) 29));
                return;
            case 14:
                rh2 rh2Var = (rh2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    rh2Var.getMessagesController().X3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        ol.e3(new xb2(rh2Var, updates, (byte) 14), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                yv2 yv2Var = (yv2) obj;
                yv2Var.getClass();
                ol.d3(new mv2(yv2Var, (byte) 2));
                return;
            case 16:
                ol.d3(new yw2((v33) obj, tLObject, (byte) 13));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                ol.d3(new a93(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                ol.d3(new ui3((im3) obj, tLObject, (byte) 7));
                return;
            case 19:
                r2a r2aVar = (r2a) obj;
                r2aVar.getClass();
                ol.d3(new ui3(r2aVar, tLObject, (byte) 9));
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
                    synchronized (qp3.class) {
                        qp3.a = arrayList3;
                        qp3.k(arrayList3);
                    }
                    ue4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.Y();
                    DictationAsr.o();
                } else {
                    StringBuilder sb = new StringBuilder("Dictation: speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    cn9.s(str, sb);
                }
                synchronized (qp3.class) {
                    qp3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                ol.d3(new lg2((ms3) obj, tLObject, (byte) 2));
                return;
            case 22:
                ol.d3(new ui3((jy3) obj, tLObject, (byte) 28));
                return;
            case 23:
                ol.d3(new c24((n24) obj, tLObject, (byte) 1));
                return;
            case 24:
                w34 w34Var = (w34) obj;
                if (tLObject != null) {
                    ol.d3(new c24(w34Var, tLObject, (byte) 5));
                    return;
                }
                return;
            case 25:
                jf jfVar = (jf) obj;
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
                vc4.e.postRunnable(new en3(jfVar, i5, (byte) 8), 0L);
                return;
            case 26:
                zd4 zd4Var = (zd4) obj;
                if (tL_error != null) {
                    zd4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    zd4Var.E0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (zd4Var.q0 == null) {
                            zd4Var.q0 = new HashMap();
                        }
                        for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i6);
                            zd4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i7 = 0; i7 < zd4Var.I0.size(); i7++) {
                        yd4 yd4Var = (yd4) zd4Var.I0.get(i7);
                        if (zd4Var.M != null || zd4Var.a0 == yd4Var.e) {
                            zd4Var.I0.remove(i7);
                            if (!zd4Var.k(yd4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = yd4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = yd4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = yd4Var.h;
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
                ol.d3(new oh4((sh4) obj, tL_error, tLObject, (byte) 0));
                return;
            case 28:
                wj4 wj4Var = (wj4) obj;
                if (wj4Var != null) {
                    ol.d3(wj4Var);
                    return;
                }
                return;
            default:
                ol.d3(new cv2((iic) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
