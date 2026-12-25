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
public final class ug implements RequestDelegate {
    public final byte a;
    public final Object b;

    public ug(Object obj, byte b) {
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
                    cq7.w1(k5Var.a).e4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                cn.g3(new z47((Object) ((iu) obj), (Object) tL_error, (Object) tLObject, (byte) 9));
                return;
            case 2:
                cn.g3(new z47((Object) ((xf0) obj), (Object) tL_error, (Object) tLObject, (byte) 14));
                return;
            case 3:
                cn.g3(new a30((km0) obj, tLObject, (byte) 10));
                return;
            case 4:
                dka dkaVar = (dka) obj;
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
                        if (uo6.D0().y != null) {
                            locale = uo6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        waVar = new iq0(collator, (byte) 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new jq0(waVar, (byte) 0));
                    }
                    cn.g3(new z47(dkaVar, hashMap, arrayList, (byte) 20));
                    return;
                }
                return;
            case 5:
                fj2 fj2Var = (fj2) obj;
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
                                String M0 = uo6.M0(2131750439, null);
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
                        if (uo6.D0().y != null) {
                            locale2 = uo6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        waVar2 = new iq0(collator2, (byte) 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new jq0(waVar2, (byte) 1));
                    }
                    cn.g3(new z47(fj2Var, hashMap2, arrayList2, (byte) 22));
                    return;
                }
                return;
            case 6:
                cn.g3(new a30((cw0) obj, tLObject, (byte) 19));
                return;
            case 7:
                cn.g3(new a30((dw0) obj, tLObject, (byte) 20));
                return;
            case 8:
                cn.g3(new f31((w61) obj, tLObject, (byte) 4));
                return;
            case 9:
                e71 e71Var = (e71) obj;
                e71Var.getClass();
                cn.g3(new jy0(e71Var, tL_error, tLObject, (byte) 5));
                return;
            case 10:
                cn.g3(new jy0((kc1) obj, tL_error, tLObject, (byte) 12));
                return;
            case 11:
                cn.g3(new a12((s52) obj, tL_error, (byte) 11));
                return;
            case 12:
                cn.g3(new dd2((ed2) obj, (byte) 0));
                return;
            case 13:
                cn.g3(new je2((se2) obj, tLObject, (byte) 0));
                return;
            case 14:
                ok2 ok2Var = (ok2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ok2Var.getMessagesController().e4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        cn.h3(new je2(ok2Var, updates, (byte) 15), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                zy2 zy2Var = (zy2) obj;
                zy2Var.getClass();
                cn.g3(new ny2(zy2Var, (byte) 2));
                return;
            case 16:
                cn.g3(new yz2((w63) obj, tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                cn.g3(new ec3(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                cn.g3(new bk3((vq3) obj, tLObject, (byte) 9));
                return;
            case 19:
                lea leaVar = (lea) obj;
                leaVar.getClass();
                cn.g3(new bk3(leaVar, tLObject, (byte) 11));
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
                    synchronized (hu3.class) {
                        hu3.a = arrayList3;
                        hu3.l(arrayList3);
                    }
                    rk4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    StringBuilder sb = new StringBuilder("Dictation: speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    hd9.r(str, sb);
                }
                synchronized (hu3.class) {
                    hu3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                cn.g3(new hj2((gx3) obj, tLObject, (byte) 2));
                return;
            case 22:
                cn.g3(new h34((i34) obj, tLObject, (byte) 0));
                return;
            case 23:
                cn.g3(new h34((k74) obj, tLObject, (byte) 3));
                return;
            case 24:
                s84 s84Var = (s84) obj;
                if (tLObject != null) {
                    cn.g3(new h34(s84Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                wj4 wj4Var = (wj4) obj;
                if (tL_error != null) {
                    wj4Var.h(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    wj4Var.F0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (wj4Var.r0 == null) {
                            wj4Var.r0 = new HashMap();
                        }
                        for (int i4 = 0; i4 < vector.objects.size(); i4++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i4);
                            wj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i5 = 0; i5 < wj4Var.J0.size(); i5++) {
                        vj4 vj4Var = (vj4) wj4Var.J0.get(i5);
                        if (wj4Var.N != null || wj4Var.b0 == vj4Var.e) {
                            wj4Var.J0.remove(i5);
                            if (!wj4Var.k(vj4Var, null)) {
                                TLRPC.TL_upload_file tL_upload_file = vj4Var.f;
                                if (tL_upload_file != null) {
                                    tL_upload_file.disableFree = false;
                                    tL_upload_file.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_webFile tL_upload_webFile = vj4Var.g;
                                if (tL_upload_webFile != null) {
                                    tL_upload_webFile.disableFree = false;
                                    tL_upload_webFile.freeResources();
                                    return;
                                }
                                TLRPC.TL_upload_cdnFile tL_upload_cdnFile = vj4Var.h;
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
                cn.g3(new on4((sn4) obj, tL_error, tLObject, (byte) 0));
                return;
            case 27:
                yp4 yp4Var = (yp4) obj;
                if (yp4Var != null) {
                    cn.g3(yp4Var);
                    return;
                }
                return;
            case 28:
                cn.g3(new jn4((pd5) obj, tLObject, (byte) 25));
                return;
            default:
                cn.g3(new on4((th5) obj, tL_error, tLObject, (byte) 21));
                return;
        }
    }
}
