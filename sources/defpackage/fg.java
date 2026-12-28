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
public final class fg implements RequestDelegate {
    public final byte a;
    public final Object b;

    public fg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator uaVar;
        Locale locale;
        Comparator uaVar2;
        Locale locale2;
        String str;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                j5 j5Var = (j5) obj;
                if (tLObject instanceof ezc) {
                    gj7.w1(j5Var.a).f4((ezc) tLObject, false);
                    return;
                }
                return;
            case 1:
                nm.h3(new jy6((Object) ((st) obj), (Object) tL_error, (Object) tLObject, (byte) 9));
                return;
            case 2:
                nm.h3(new jy6((Object) ((cf0) obj), (Object) tL_error, (Object) tLObject, (byte) 14));
                return;
            case 3:
                nm.h3(new j20((ml0) obj, tLObject, (byte) 10));
                return;
            case 4:
                taa taaVar = (taa) obj;
                if (tLObject != null) {
                    r8d r8dVar = (r8d) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < r8dVar.countries.size(); i2++) {
                        t8d t8dVar = r8dVar.countries.get(i2);
                        String str2 = t8dVar.name;
                        if (str2 != null) {
                            t8dVar.default_name = str2;
                        }
                        if (!t8dVar.hidden && !t8dVar.iso2.equalsIgnoreCase("FT")) {
                            String upperCase = t8dVar.default_name.substring(0, 1).toUpperCase();
                            List list = (List) hashMap.get(upperCase);
                            if (list == null) {
                                list = new ArrayList();
                                hashMap.put(upperCase, list);
                                arrayList.add(upperCase);
                            }
                            list.add(t8dVar);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        if (ki6.D0().y != null) {
                            locale = ki6.D0().y;
                        } else {
                            locale = Locale.getDefault();
                        }
                        Collator collator = Collator.getInstance(locale);
                        Objects.requireNonNull(collator);
                        uaVar = new jp0(collator, (byte) 0);
                    } else {
                        uaVar = new ua((byte) 9);
                    }
                    Collections.sort(arrayList, uaVar);
                    for (List list2 : hashMap.values()) {
                        Collections.sort(list2, new kp0(uaVar, (byte) 0));
                    }
                    nm.h3(new jy6(taaVar, hashMap, arrayList, (byte) 20));
                    return;
                }
                return;
            case 5:
                mg2 mg2Var = (mg2) obj;
                if (tLObject != null) {
                    r8d r8dVar2 = (r8d) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < r8dVar2.countries.size(); i3++) {
                        t8d t8dVar2 = r8dVar2.countries.get(i3);
                        boolean equalsIgnoreCase = t8dVar2.iso2.equalsIgnoreCase("FT");
                        String str3 = t8dVar2.name;
                        if (str3 != null) {
                            t8dVar2.default_name = str3;
                        }
                        if (!t8dVar2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = ki6.M0(2131750439, null);
                                t8dVar2.default_name = M0;
                                t8dVar2.name = M0;
                            }
                            String upperCase2 = t8dVar2.default_name.substring(0, 1).toUpperCase();
                            List list3 = (List) hashMap2.get(upperCase2);
                            if (list3 == null) {
                                list3 = new ArrayList();
                                hashMap2.put(upperCase2, list3);
                                arrayList2.add(upperCase2);
                            }
                            list3.add(t8dVar2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        if (ki6.D0().y != null) {
                            locale2 = ki6.D0().y;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        Collator collator2 = Collator.getInstance(locale2);
                        Objects.requireNonNull(collator2);
                        uaVar2 = new jp0(collator2, (byte) 0);
                    } else {
                        uaVar2 = new ua((byte) 9);
                    }
                    Collections.sort(arrayList2, uaVar2);
                    for (List list4 : hashMap2.values()) {
                        Collections.sort(list4, new kp0(uaVar2, (byte) 1));
                    }
                    nm.h3(new jy6(mg2Var, hashMap2, arrayList2, (byte) 22));
                    return;
                }
                return;
            case 6:
                nm.h3(new j20((yu0) obj, tLObject, (byte) 19));
                return;
            case 7:
                nm.h3(new j20((zu0) obj, tLObject, (byte) 20));
                return;
            case 8:
                nm.h3(new z11((p51) obj, tLObject, (byte) 4));
                return;
            case 9:
                x51 x51Var = (x51) obj;
                x51Var.getClass();
                nm.h3(new fx0(x51Var, tL_error, tLObject, (byte) 5));
                return;
            case 10:
                nm.h3(new fx0((za1) obj, tL_error, tLObject, (byte) 12));
                return;
            case 11:
                nm.h3(new az1((p32) obj, tL_error, (byte) 11));
                return;
            case 12:
                nm.h3(new va2((wa2) obj, (byte) 0));
                return;
            case 13:
                nm.h3(new zb2((dc2) obj, tLObject, (byte) 0));
                return;
            case 14:
                uh2 uh2Var = (uh2) obj;
                if (tLObject != null) {
                    ezc ezcVar = (ezc) tLObject;
                    uh2Var.getMessagesController().f4(ezcVar, false);
                    if (!ezcVar.chats.isEmpty()) {
                        nm.i3(new zb2(uh2Var, ezcVar, (byte) 15), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                bw2 bw2Var = (bw2) obj;
                bw2Var.getClass();
                nm.h3(new pv2(bw2Var, (byte) 2));
                return;
            case 16:
                nm.h3(new yw2((t33) obj, tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                nm.h3(new b93(dataSettingsActivity, (byte) 0));
                return;
            case 18:
                nm.h3(new zg3((qn3) obj, tLObject, (byte) 9));
                return;
            case 19:
                i5a i5aVar = (i5a) obj;
                i5aVar.getClass();
                nm.h3(new zg3(i5aVar, tLObject, (byte) 11));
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
                        if (obj2 instanceof xsc) {
                            xsc xscVar = (xsc) obj2;
                            if (xscVar.document instanceof TLRPC.TL_document) {
                                arrayList3.add(xscVar);
                            }
                        }
                    }
                    synchronized (cr3.class) {
                        cr3.a = arrayList3;
                        cr3.l(arrayList3);
                    }
                    tg4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    StringBuilder sb = new StringBuilder("Dictation: speech models: list failed: ");
                    if (tL_error != null) {
                        str = tL_error.text;
                    } else {
                        str = null;
                    }
                    g59.r(str, sb);
                }
                synchronized (cr3.class) {
                    cr3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                nm.h3(new og2((au3) obj, tLObject, (byte) 2));
                return;
            case 22:
                nm.h3(new b04((c04) obj, tLObject, (byte) 0));
                return;
            case 23:
                nm.h3(new b04((v34) obj, tLObject, (byte) 3));
                return;
            case 24:
                z44 z44Var = (z44) obj;
                if (tLObject != null) {
                    nm.h3(new b04(z44Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                nm.h3(new rj4((vj4) obj, tL_error, tLObject, (byte) 0));
                return;
            case 26:
                xl4 xl4Var = (xl4) obj;
                if (xl4Var != null) {
                    nm.h3(xl4Var);
                    return;
                }
                return;
            case 27:
                nm.h3(new mj4((j95) obj, tLObject, (byte) 25));
                return;
            case 28:
                nm.h3(new rj4((kd5) obj, tL_error, tLObject, (byte) 21));
                return;
            default:
                rf5 rf5Var = (rf5) obj;
                if (tLObject instanceof jzc) {
                    gj7.w1(rf5Var.b.m1.a).f4((jzc) tLObject, false);
                    return;
                }
                return;
        }
    }
}
