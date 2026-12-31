package defpackage;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.icu.text.Collator;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import j$.util.Comparator$CC;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.Character;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class ecf extends jh0 {
    public static final List W = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List X = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet Y = null;
    public final HashSet H;
    public final HashSet I;
    public final HashMap J;
    public final HashMap K;
    public final HashSet L;
    public final HashMap M;
    public final HashMap N;
    public final HashSet O;
    public final eu4 P;
    public final HashMap Q;
    public final HashMap R;
    public final HashSet S;
    public final HashSet T;
    public final HashSet U;
    public final HashSet V;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final gg7 n;
    public final Boolean[] r;
    public final Boolean[] s;
    public final eu4 w;
    public final Set x;
    public final ArrayList y;

    public ecf(gg7 gg7Var) {
        super(gg7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.r = new Boolean[2];
        this.s = new Boolean[2];
        this.w = new eu4(16, 0.75f, true, (byte) 4);
        this.x = DesugarCollections.synchronizedSet(new HashSet());
        this.y = new ArrayList();
        this.H = new HashSet();
        this.I = new HashSet();
        this.J = new HashMap();
        this.K = new HashMap();
        this.L = new HashSet();
        this.M = new HashMap();
        this.N = new HashMap();
        this.O = new HashSet();
        this.P = new eu4(16, 0.75f, true, (byte) 5);
        this.Q = new HashMap();
        this.R = new HashMap();
        this.S = new HashSet();
        this.T = new HashSet();
        this.U = new HashSet();
        this.V = new HashSet();
        this.n = gg7Var;
        pm.i3(new u8f(this, (byte) 6), 150L);
    }

    public static boolean B(z77 z77Var) {
        fac facVar = z77Var.k;
        if (facVar != null && facVar.summary_from_language != null && !z77Var.c4() && !z77Var.G0 && !z77Var.E4()) {
            int i = z77Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(z77Var.k.message) && z77Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean C(z77 z77Var) {
        if (z77Var != null && z77Var.k != null && !z77Var.c4() && !z77Var.G0 && !z77Var.E4() && !(z77.r1(z77Var) instanceof qgc)) {
            int i = z77Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(z77Var.k.message) && !(z77.r1(z77Var) instanceof hgc)) {
                    fac facVar = z77Var.k;
                    if (facVar.rich_message == null && (!facVar.voiceTranscriptionOpen || TextUtils.isEmpty(facVar.voiceTranscription) || !z77Var.k.voiceTranscriptionFinal)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static String I(z77 z77Var) {
        return z77.E0(z77Var.k) + "_" + z77Var.j1();
    }

    public static String J(String str) {
        if (str == null) {
            return null;
        }
        if (str.contains("_")) {
            String[] split = str.split("_", 2);
            return split[0].toLowerCase() + "-" + split[1].toUpperCase();
        } else if (str.contains("-")) {
            String[] split2 = str.split("-", 2);
            return split2[0].toLowerCase() + "-" + split2[1].toUpperCase();
        } else {
            return str;
        }
    }

    public static String V(int i, String str) {
        if (i == 1) {
            return str.concat("_on_device");
        }
        return str;
    }

    public static String l() {
        String str = rf6.D0().B.f;
        if (str != null) {
            return str.split("_")[0];
        }
        return str;
    }

    public static ArrayList p() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = X;
            if (i >= list.size()) {
                break;
            }
            ?? obj = new Object();
            String str = (String) list.get(i);
            obj.a = str;
            if ("no".equals(str)) {
                obj.a = "nb";
            }
            obj.b = paf.A0(paf.H0(obj.a, null, null));
            obj.c = paf.A0(paf.T0(obj.a, true));
            if (obj.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(obj.b);
                sb.append(" ");
                String str2 = obj.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                obj.d = sb.toString().toLowerCase();
                arrayList.add(obj);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            final Collator collator = Collator.getInstance(Locale.getDefault());
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(Object obj2, Object obj3) {
                    int compare;
                    compare = collator.compare(((xbf) obj2).b, ((xbf) obj3).b);
                    return compare;
                }
            });
            return arrayList;
        }
        Collections.sort(arrayList, Comparator$CC.comparing(new q10((byte) 16)));
        return arrayList;
    }

    public static ArrayList q(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = Y;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(rf6.D0().B.f);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(mi9.j0());
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                        if ("keyboard".equals(inputMethodSubtype.getMode())) {
                            String locale = inputMethodSubtype.getLocale();
                            if (locale != null && locale.contains("_")) {
                                locale = locale.split("_")[0];
                            }
                            if (paf.H0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                qe4.g(e4, true);
            }
            Y = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    ?? obj = new Object();
                    obj.a = str2;
                    if ("no".equals(str2)) {
                        obj.a = "nb";
                    }
                    obj.b = paf.A0(paf.H0(obj.a, null, null));
                    obj.c = paf.A0(paf.T0(obj.a, true));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean A(String str) {
        if (!getUserConfig().p() && !LocalTranslate.g()) {
            try {
                return TextUtils.equals(rf6.D0().B.f, str);
            } catch (Exception unused) {
                return false;
            }
        }
        return mi9.j0().contains(str);
    }

    public final boolean D(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        lqb P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            return P0.translations_disabled;
        }
        t8d c2 = getMessagesController().c2(j);
        if (c2 != null) {
            return c2.translations_disabled;
        }
        return false;
    }

    public final boolean E(defpackage.z77 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ecf.E(z77):boolean");
    }

    public final boolean F(long j) {
        if (z(j)) {
            if (((Boolean) this.a.get(j, Boolean.valueOf(u(j)))).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void G(z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(z77.E0(z77Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(z77.E0(z77Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(z77Var.j1()), z77Var);
    }

    public final void K() {
        d();
        HashMap hashMap = this.M;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        hashMap.clear();
        LongSparseArray longSparseArray = this.a;
        for (int size2 = longSparseArray.size() - 1; size2 >= 0; size2--) {
            long keyAt = longSparseArray.keyAt(size2);
            if (((Boolean) longSparseArray.valueAt(size2)).booleanValue()) {
                ws7.f(this.currentAccount).k(ws7.R1, Long.valueOf(keyAt), Boolean.valueOf(F(keyAt)));
            }
        }
    }

    public final void L(z77 z77Var, String str, rbf rbfVar) {
        ecf ecfVar;
        Throwable th;
        zbf zbfVar;
        int i;
        if (z77Var != null && z77Var.j1() >= 0) {
            long E0 = z77.E0(z77Var.k);
            synchronized (this) {
                try {
                    try {
                        ArrayList arrayList = (ArrayList) this.Q.get(Long.valueOf(E0));
                        if (arrayList == null) {
                            try {
                                HashMap hashMap = this.Q;
                                Long valueOf = Long.valueOf(E0);
                                ArrayList arrayList2 = new ArrayList();
                                hashMap.put(valueOf, arrayList2);
                                arrayList = arrayList2;
                            } catch (Throwable th2) {
                                th = th2;
                                ecfVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            zbfVar = new zbf();
                            arrayList.add(zbfVar);
                        } else {
                            zbfVar = (zbf) arrayList.get(arrayList.size() - 1);
                        }
                        if (zbfVar.b.contains(Integer.valueOf(z77Var.j1()))) {
                            return;
                        }
                        mfc r1 = z77.r1(z77Var);
                        if (!(r1 instanceof hgc)) {
                            return;
                        }
                        ccf a = ccf.a((hgc) r1);
                        ccf ccfVar = z77Var.k.translatedPoll;
                        try {
                            TLRPC.TL_textWithEntities tL_textWithEntities = a.a;
                            if (tL_textWithEntities != null) {
                                i = tL_textWithEntities.text.length();
                            } else {
                                i = 0;
                            }
                            for (int i2 = 0; i2 < a.b.size(); i2++) {
                                i += ((toc) a.b.get(i2)).text.text.length();
                            }
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = a.c;
                            if (tL_textWithEntities2 != null) {
                                i += tL_textWithEntities2.text.length();
                            }
                            if (zbfVar.g + i >= 25000 || zbfVar.b.size() + 1 >= 20) {
                                pm.r(zbfVar.a);
                                pm.h3(zbfVar.a);
                                zbfVar = new zbf();
                                arrayList.add(zbfVar);
                            }
                            nx9 nx9Var = zbfVar.a;
                            if (nx9Var != null) {
                                pm.r(nx9Var);
                            }
                            this.H.add(Integer.valueOf(z77Var.j1()));
                            zbfVar.b.add(Integer.valueOf(z77Var.j1()));
                            qe4.b("pending translation +" + z77Var.j1() + " poll message");
                            zbfVar.c.add(new Pair(a, ccfVar));
                            zbfVar.d.add(rbfVar);
                            zbfVar.e = str;
                            zbfVar.g = zbfVar.g + i;
                            zbf zbfVar2 = zbfVar;
                            nx9 nx9Var2 = new nx9(this, E0, zbfVar2, (byte) 16);
                            zbfVar2.a = nx9Var2;
                            pm.i3(nx9Var2, zbfVar2.f);
                            zbfVar2.f /= 2;
                        } catch (Throwable th3) {
                            ecfVar = this;
                            th = th3;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    ecfVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void M(z77 z77Var, String str, yjf yjfVar) {
        int i;
        Long valueOf = Long.valueOf(z77.E0(z77Var.k));
        Integer valueOf2 = Integer.valueOf(z77Var.j1());
        if (str != null) {
            i = 1;
        } else {
            i = 0;
        }
        int hash = Objects.hash(valueOf, valueOf2, Integer.valueOf(i));
        Integer valueOf3 = Integer.valueOf(hash);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf3)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(this.currentAccount).n1(z77.E0(z77Var.k));
        tLMethod.id = z77Var.j1();
        if (str != null) {
            tLMethod.to_lang = J(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod, new mc((byte) 0), new jo1(this, hash, yjfVar, (byte) 4));
    }

    public final void N(z77 z77Var, String str, tbf tbfVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        bcf bcfVar;
        String str2;
        if (z77Var != null && z77Var.k != null && z77Var.j1() >= 0) {
            fac facVar = z77Var.k;
            int i = 0;
            if (facVar.voiceTranscription != null && facVar.voiceTranscriptionFinal && facVar.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long E0 = z77.E0(facVar);
            if (z) {
                hashMap = this.K;
                hashSet = this.I;
            } else {
                hashMap = this.J;
                hashSet = this.H;
            }
            HashMap hashMap2 = hashMap;
            HashSet hashSet2 = hashSet;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            fac facVar2 = z77Var.k;
            if (z) {
                String str3 = facVar2.voiceTranscription;
                tL_textWithEntities.text = str3;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
            } else {
                tL_textWithEntities.text = facVar2.message;
                tL_textWithEntities.entities = facVar2.entities;
            }
            synchronized (this) {
                ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(E0));
                if (arrayList == null) {
                    Long valueOf = Long.valueOf(E0);
                    ArrayList arrayList2 = new ArrayList();
                    hashMap2.put(valueOf, arrayList2);
                    arrayList = arrayList2;
                }
                if (arrayList.isEmpty()) {
                    bcfVar = new bcf();
                    arrayList.add(bcfVar);
                } else {
                    bcfVar = (bcf) arrayList.get(arrayList.size() - 1);
                }
                if (bcfVar.b.contains(Integer.valueOf(z77Var.j1()))) {
                    return;
                }
                fac facVar3 = z77Var.k;
                if (z) {
                    String str4 = facVar3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (facVar3 != null && (str2 = facVar3.message) != null) {
                    i = str2.length();
                } else {
                    CharSequence charSequence = z77Var.z;
                    if (charSequence != null) {
                        i = charSequence.length();
                    } else {
                        CharSequence charSequence2 = z77Var.v;
                        if (charSequence2 != null) {
                            i = charSequence2.length();
                        }
                    }
                }
                if (bcfVar.g + i >= 25000 || bcfVar.b.size() + 1 >= 20) {
                    pm.r(bcfVar.a);
                    pm.h3(bcfVar.a);
                    bcfVar = new bcf();
                    arrayList.add(bcfVar);
                }
                bcf bcfVar2 = bcfVar;
                bu0 bu0Var = bcfVar2.a;
                if (bu0Var != null) {
                    pm.r(bu0Var);
                }
                hashSet2.add(Integer.valueOf(z77Var.j1()));
                bcfVar2.b.add(Integer.valueOf(z77Var.j1()));
                qe4.b("pending translation +" + z77Var.j1() + " message");
                bcfVar2.c.add(tL_textWithEntities);
                bcfVar2.d.add(tbfVar);
                bcfVar2.e = str;
                bcfVar2.g += i;
                bu0 bu0Var2 = new bu0(this, hashMap2, E0, bcfVar2, z, hashSet2, (byte) 11);
                bcfVar2.a = bu0Var2;
                pm.i3(bu0Var2, bcfVar2.f);
                bcfVar2.f /= 2;
            }
        }
    }

    public final void O(z77 z77Var, String str, boolean z) {
        boolean z2;
        HashSet hashSet;
        String str2;
        wbf wbfVar;
        boolean z3;
        String str3;
        String str4;
        String str5;
        boolean z4;
        String str6;
        vbf vbfVar;
        String str7;
        int i;
        int intValue;
        int i2;
        int i3;
        Float valueOf = Float.valueOf(1.0f);
        if (z77Var != null && z77Var.k != null && z77Var.j1() >= 0) {
            String I = I(z77Var);
            HashMap hashMap = this.M;
            if (!hashMap.containsKey(I)) {
                fac facVar = z77Var.k;
                if (facVar.voiceTranscription != null && facVar.voiceTranscriptionFinal && facVar.voiceTranscriptionOpen) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long E0 = z77.E0(facVar);
                int j1 = z77Var.j1();
                if (z2) {
                    hashSet = this.I;
                } else {
                    hashSet = this.H;
                }
                HashSet hashSet2 = hashSet;
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                fac facVar2 = z77Var.k;
                if (z2) {
                    str2 = facVar2.voiceTranscription;
                    tL_textWithEntities.text = str2;
                } else {
                    String str8 = facVar2.message;
                    tL_textWithEntities.text = str8;
                    tL_textWithEntities.entities = facVar2.entities;
                    str2 = str8;
                }
                if (!TextUtils.isEmpty(str2)) {
                    String i4 = LocalTranslate.i(str);
                    if (i4 == null) {
                        U(E0, false);
                        return;
                    }
                    String d = t26.d(tL_textWithEntities.text, tL_textWithEntities.entities);
                    if (!d.isEmpty()) {
                        Long valueOf2 = Long.valueOf(E0);
                        eu4 eu4Var = this.P;
                        wbf wbfVar2 = (wbf) eu4Var.get(valueOf2);
                        if (wbfVar2 == null) {
                            Long valueOf3 = Long.valueOf(E0);
                            wbfVar = new wbf();
                            eu4Var.put(valueOf3, wbfVar);
                        } else {
                            wbfVar = wbfVar2;
                        }
                        HashMap hashMap2 = wbfVar.c;
                        HashMap hashMap3 = wbfVar.b;
                        HashMap hashMap4 = wbfVar.a;
                        ArrayList arrayList = new ArrayList(hashMap4.values());
                        int size = arrayList.size();
                        int i5 = 0;
                        boolean z5 = false;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            vbf vbfVar2 = (vbf) obj;
                            ArrayList arrayList2 = arrayList;
                            if (vbfVar2.d) {
                                arrayList = arrayList2;
                            } else {
                                if (vbfVar2.c) {
                                    i2 = size;
                                    i3 = i5;
                                } else {
                                    vbfVar2.c = true;
                                    i2 = size;
                                    i3 = i5;
                                    LocalTranslate.b(new cd7(vbfVar2, wbfVar, (byte) 19), vbfVar2.a);
                                }
                                arrayList = arrayList2;
                                size = i2;
                                i5 = i3;
                                z5 = true;
                            }
                        }
                        if (z5) {
                            if (!hashMap3.containsKey(Integer.valueOf(j1))) {
                                hashMap3.put(Integer.valueOf(j1), new q71(this, E0, z77Var, z, (byte) 10));
                                return;
                            }
                            return;
                        }
                        int i6 = j1;
                        boolean z6 = z2;
                        int i7 = 0;
                        if (d.codePointCount(0, d.length()) < 16) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        HashMap hashMap5 = new HashMap();
                        Iterator it = hashMap4.values().iterator();
                        int i8 = 0;
                        String str9 = null;
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            vbf vbfVar3 = (vbf) it.next();
                            int i9 = i6;
                            String str10 = vbfVar3.e;
                            if (str10 == null) {
                                i6 = i9;
                                it = it2;
                            } else {
                                Integer num = (Integer) hashMap5.get(str10);
                                if (num == null) {
                                    intValue = 0;
                                } else {
                                    intValue = num.intValue();
                                }
                                int i10 = intValue + 1;
                                String str11 = d;
                                HashMap hashMap6 = hashMap4;
                                hashMap5.put(vbfVar3.e, Integer.valueOf(i10));
                                i7++;
                                if (i10 > i8) {
                                    str9 = vbfVar3.e;
                                    i8 = i10;
                                }
                                i6 = i9;
                                it = it2;
                                d = str11;
                                hashMap4 = hashMap6;
                            }
                        }
                        int i11 = i6;
                        String str12 = d;
                        HashMap hashMap7 = hashMap4;
                        if (i8 >= 5 && i8 >= i7 * 0.8f) {
                            str3 = str9;
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            Character.UnicodeScript b = wbf.b(str12);
                            for (vbf vbfVar4 : hashMap7.values()) {
                                if (str3.equals(vbfVar4.e) && vbfVar4.b == b) {
                                    str4 = str3;
                                    break;
                                }
                            }
                        }
                        str4 = null;
                        if ((str4 != null && z3) || !hashMap2.containsKey(Integer.valueOf(i11)) || (((str5 = (String) hashMap2.get(Integer.valueOf(i11))) != null && (str5.equals(i4) || cf6.b(cf6.o(str5, i4)))) || wbfVar.a(str5))) {
                            if (!z6 && ((i = z77Var.D) == 0 || i == 19)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            boolean[] zArr = new boolean[1];
                            Runnable[] runnableArr = new Runnable[1];
                            mga mgaVar = new mga(this, I, hashSet2, i11, (byte) 18);
                            wbf wbfVar3 = wbfVar;
                            ft6 ft6Var = new ft6(this, I, z77Var, (byte) 5);
                            hashMap.put(I, new rg(this, zArr, runnableArr, hashSet2, i11, ft6Var, (byte) 14));
                            String str13 = str4;
                            boolean z7 = z3;
                            fbf fbfVar = new fbf(this, zArr, z7, i4, wbfVar3, str13, z6, i11, mgaVar, z77Var, tL_textWithEntities, str, z, hashSet2, runnableArr, z4, I, ft6Var, E0);
                            if (z6) {
                                str6 = null;
                                vbfVar = null;
                            } else {
                                vbf vbfVar5 = (vbf) hashMap7.get(Integer.valueOf(i11));
                                str6 = z77Var.k.originalLanguage;
                                vbfVar = vbfVar5;
                            }
                            if (z7 && str13 != null) {
                                fbfVar.a(str13, valueOf);
                            } else if (vbfVar != null && (str7 = vbfVar.e) != null) {
                                z77Var.k.originalLanguage = str7;
                                fbfVar.a(str7, Float.valueOf(vbfVar.f));
                            } else if (!TextUtils.isEmpty(str6) && !"und".equals(str6)) {
                                fbfVar.a(str6, valueOf);
                            } else {
                                LocalTranslate.b(new ze2(z6, z77Var, fbfVar), str12);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void P() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.a;
            if (i >= longSparseArray.size()) {
                break;
            }
            try {
                long keyAt = longSparseArray.keyAt(i);
                if (!z) {
                    sb.append(";");
                } else {
                    z = false;
                }
                String str = (String) this.e.get(Long.valueOf(keyAt));
                String str2 = "null";
                if (str == null) {
                    str = "null";
                }
                String o = o(keyAt);
                if (o != null) {
                    str2 = o;
                }
                sb.append(keyAt);
                sb.append("=");
                sb.append(str);
                sb.append(">");
                sb.append(str2);
                if (!((Boolean) longSparseArray.valueAt(i)).booleanValue()) {
                    sb.append("!");
                }
            } catch (Exception unused) {
            }
            i++;
        }
        HashSet hashSet = new HashSet();
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                hashSet.add("" + it.next());
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        gg7.w1(this.currentAccount).d4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void Q(boolean z) {
        boolean g = LocalTranslate.g();
        SharedPreferences.Editor edit = this.n.d4.edit();
        String V = V(g ? 1 : 0, "translate_chat_button");
        this.r[g ? 1 : 0] = Boolean.valueOf(z);
        edit.putBoolean(V, z).apply();
    }

    public final void R(boolean z) {
        boolean g = LocalTranslate.g();
        SharedPreferences.Editor edit = this.n.d4.edit();
        String V = V(g ? 1 : 0, "translate_button");
        this.s[g ? 1 : 0] = Boolean.valueOf(z);
        edit.putBoolean(V, z).apply();
    }

    public final void S(long j, String str) {
        ecf ecfVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(o(j), str)) {
            return;
        }
        if (F(j)) {
            ecfVar = this;
            j2 = j;
            str2 = str;
            pm.i3(new bf2(ecfVar, j2, str2, (byte) 9), 150L);
        } else {
            ecfVar = this;
            j2 = j;
            str2 = str;
            synchronized (ecfVar) {
                ecfVar.d.put(Long.valueOf(j2), str2);
            }
        }
        ecfVar.e(j2);
        synchronized (ecfVar) {
            LongSparseArray longSparseArray = ecfVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        ws7.f(ecfVar.currentAccount).k(ws7.R1, Long.valueOf(j2), bool);
        paf.P0(str2);
    }

    public final void T(long j, boolean z, boolean z2) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(j);
        tLMethod.disabled = z;
        getConnectionsManager().sendRequest(tLMethod, null);
        lqb P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            P0.translations_disabled = z;
            getMessagesStorage().U1(P0, true);
        }
        t8d c2 = getMessagesController().c2(j);
        if (c2 != null) {
            c2.translations_disabled = z;
            getMessagesStorage().r2(c2, true);
        }
        synchronized (this) {
            HashSet hashSet = this.h;
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.a.remove(j);
            } else {
                hashSet.remove(Long.valueOf(j));
            }
        }
        P();
        if (!z2) {
            ws7.f(this.currentAccount).k(ws7.R1, Long.valueOf(j), Boolean.valueOf(F(j)));
        }
    }

    public final boolean U(long j, boolean z) {
        boolean F = F(j);
        int i = ws7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!F) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                ws7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (F) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                ws7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                e(j);
            }
            z2 = false;
        }
        P();
        return z2;
    }

    public final void W(z77 z77Var, uf8 uf8Var) {
        if (z77Var != null && z77Var.k != null) {
            d31 d31Var = new d31(z77Var);
            String D0 = paf.D0();
            fac facVar = z77Var.k;
            if (facVar.translatedText != null && TextUtils.equals(facVar.translatedToLanguage, D0)) {
                uf8Var.run();
                return;
            }
            HashSet hashSet = this.V;
            if (hashSet.contains(d31Var)) {
                uf8Var.run();
                return;
            }
            hashSet.add(d31Var);
            age ageVar = new age();
            ageVar.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            fac facVar2 = z77Var.k;
            tL_textWithEntities.text = facVar2.message;
            ArrayList<fec> arrayList = facVar2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            ageVar.text.add(tL_textWithEntities);
            ageVar.to_lang = J(D0);
            getConnectionsManager().sendRequest(ageVar, new na7(this, z77Var, D0, d31Var, uf8Var, System.currentTimeMillis(), tL_textWithEntities));
        }
    }

    public final void X(long j) {
        boolean z;
        if (z(j) && x(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            lqb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                z = P0.translations_disabled;
            } else {
                t8d c2 = getMessagesController().c2(j);
                if (c2 != null) {
                    z = c2.translations_disabled;
                } else {
                    z = false;
                }
            }
            synchronized (this) {
                HashSet hashSet = this.h;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    this.a.remove(j);
                } else {
                    hashSet.remove(Long.valueOf(j));
                }
            }
            if (contains != z) {
                P();
                ws7.f(this.currentAccount).k(ws7.R1, Long.valueOf(j), Boolean.valueOf(F(j)));
            }
        }
    }

    public final void a(z77 z77Var, boolean z, TLRPC.TL_textWithEntities tL_textWithEntities, int i, String str, boolean z2, boolean z3) {
        long E0 = z77.E0(z77Var.k);
        fac facVar = z77Var.k;
        facVar.translatedToLanguage = str;
        if (z) {
            facVar.translatedVoiceTranscription = tL_textWithEntities;
        } else {
            facVar.translatedText = tL_textWithEntities;
            facVar.translatedUntranslatedStart = i;
        }
        facVar.translatedPoll = null;
        if (z2) {
            G(z77Var);
        }
        if (z3) {
            getMessagesStorage().e2(E0, z77Var.k);
        }
        ws7.f(this.currentAccount).k(ws7.O1, z77Var);
        ArrayList arrayList = (ArrayList) this.n.X.f(E0);
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                z77 z77Var2 = (z77) arrayList.get(i2);
                if (z77Var2 != null && z77Var2.j1() == z77Var.j1() && z77Var2 != z77Var) {
                    if (i < 0) {
                        fac facVar2 = z77Var2.k;
                        facVar2.translatedToLanguage = str;
                        if (z) {
                            facVar2.translatedVoiceTranscription = tL_textWithEntities;
                        } else {
                            facVar2.translatedText = tL_textWithEntities;
                            facVar2.translatedUntranslatedStart = -1;
                        }
                        facVar2.translatedPoll = null;
                        if (z77Var2.w6(false)) {
                            ws7.f(this.currentAccount).k(2, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final boolean b(fac facVar) {
        boolean z;
        int i;
        boolean z2;
        if (facVar != null && facVar.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                ybf ybfVar = (ybf) this.w.get(z77.E0(facVar) + "_" + facVar.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(z77.E0(facVar));
                sb.append("_");
                sb.append(facVar.id);
                sb.append(" found=");
                if (ybfVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" edit=");
                sb.append(facVar.edit_date);
                sb.append("/");
                if (ybfVar == null) {
                    i = 0;
                } else {
                    i = ybfVar.a;
                }
                sb.append(i);
                sb.append(" has=");
                if (facVar.translatedText != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(" tlang=");
                sb.append(facVar.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(o(z77.E0(facVar)));
                sb.append(" translating=");
                sb.append(F(z77.E0(facVar)));
                Log.d("NEWSTR", sb.toString());
                if (ybfVar != null && ybfVar.a == facVar.edit_date && ((facVar.translatedText == null || !ybfVar.c.equals(facVar.translatedToLanguage)) && ybfVar.c.equals(o(z77.E0(facVar))))) {
                    facVar.translatedText = ybfVar.d;
                    facVar.translatedToLanguage = ybfVar.c;
                    facVar.translatedPoll = null;
                    if (facVar.originalLanguage == null) {
                        facVar.originalLanguage = ybfVar.b;
                    }
                    getMessagesStorage().e2(z77.E0(facVar), facVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c(defpackage.z77 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ecf.c(z77, java.lang.String):boolean");
    }

    public final void d() {
        ArrayList arrayList = new ArrayList(this.M.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        this.M.clear();
        synchronized (this) {
            for (ArrayList arrayList2 : this.J.values()) {
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        bcf bcfVar = (bcf) obj2;
                        pm.r(bcfVar.a);
                        if (bcfVar.h != -1) {
                            getConnectionsManager().cancelRequest(bcfVar.h, true);
                            ArrayList arrayList3 = bcfVar.b;
                            int size3 = arrayList3.size();
                            int i3 = 0;
                            while (i3 < size3) {
                                Object obj3 = arrayList3.get(i3);
                                i3++;
                                this.H.remove((Integer) obj3);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList4 : this.K.values()) {
                if (arrayList4 != null) {
                    int size4 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        bcf bcfVar2 = (bcf) obj4;
                        pm.r(bcfVar2.a);
                        if (bcfVar2.h != -1) {
                            getConnectionsManager().cancelRequest(bcfVar2.h, true);
                            ArrayList arrayList5 = bcfVar2.b;
                            int size5 = arrayList5.size();
                            int i5 = 0;
                            while (i5 < size5) {
                                Object obj5 = arrayList5.get(i5);
                                i5++;
                                this.I.remove((Integer) obj5);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList6 : this.Q.values()) {
                if (arrayList6 != null) {
                    int size6 = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size6) {
                        Object obj6 = arrayList6.get(i6);
                        i6++;
                        zbf zbfVar = (zbf) obj6;
                        pm.r(zbfVar.a);
                        if (zbfVar.h != -1) {
                            getConnectionsManager().cancelRequest(zbfVar.h, true);
                            ArrayList arrayList7 = zbfVar.b;
                            int size7 = arrayList7.size();
                            int i7 = 0;
                            while (i7 < size7) {
                                Object obj7 = arrayList7.get(i7);
                                i7++;
                                this.H.remove((Integer) obj7);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList8 : this.R.values()) {
                if (arrayList8 != null) {
                    int size8 = arrayList8.size();
                    int i8 = 0;
                    while (i8 < size8) {
                        Object obj8 = arrayList8.get(i8);
                        i8++;
                        acf acfVar = (acf) obj8;
                        pm.r(acfVar.a);
                        if (acfVar.f != -1) {
                            getConnectionsManager().cancelRequest(acfVar.f, true);
                            ArrayList arrayList9 = acfVar.b;
                            int size9 = arrayList9.size();
                            int i9 = 0;
                            while (i9 < size9) {
                                Object obj9 = arrayList9.get(i9);
                                i9++;
                                this.H.remove((Integer) obj9);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void e(long j) {
        Runnable runnable;
        String str = j + "_";
        HashMap hashMap = this.M;
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.startsWith(str) && (runnable = (Runnable) hashMap.remove(str2)) != null) {
                runnable.run();
            }
        }
        synchronized (this) {
            ArrayList arrayList2 = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    bcf bcfVar = (bcf) obj2;
                    pm.r(bcfVar.a);
                    if (bcfVar.h != -1) {
                        getConnectionsManager().cancelRequest(bcfVar.h, true);
                        ArrayList arrayList3 = bcfVar.b;
                        int size3 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj3 = arrayList3.get(i3);
                            i3++;
                            this.H.remove((Integer) obj3);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
            ArrayList arrayList4 = (ArrayList) this.K.get(Long.valueOf(j));
            if (arrayList4 != null) {
                int size4 = arrayList4.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    bcf bcfVar2 = (bcf) obj4;
                    pm.r(bcfVar2.a);
                    if (bcfVar2.h != -1) {
                        getConnectionsManager().cancelRequest(bcfVar2.h, true);
                        ArrayList arrayList5 = bcfVar2.b;
                        int size5 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            this.I.remove((Integer) obj5);
                        }
                    }
                }
                this.K.remove(Long.valueOf(j));
            }
            ArrayList arrayList6 = (ArrayList) this.Q.get(Long.valueOf(j));
            if (arrayList6 != null) {
                int size6 = arrayList6.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList6.get(i6);
                    i6++;
                    zbf zbfVar = (zbf) obj6;
                    pm.r(zbfVar.a);
                    if (zbfVar.h != -1) {
                        getConnectionsManager().cancelRequest(zbfVar.h, true);
                        ArrayList arrayList7 = zbfVar.b;
                        int size7 = arrayList7.size();
                        int i7 = 0;
                        while (i7 < size7) {
                            Object obj7 = arrayList7.get(i7);
                            i7++;
                            this.H.remove((Integer) obj7);
                        }
                    }
                }
                this.Q.remove(Long.valueOf(j));
            }
            ArrayList arrayList8 = (ArrayList) this.R.get(Long.valueOf(j));
            if (arrayList8 != null) {
                int size8 = arrayList8.size();
                int i8 = 0;
                while (i8 < size8) {
                    Object obj8 = arrayList8.get(i8);
                    i8++;
                    acf acfVar = (acf) obj8;
                    pm.r(acfVar.a);
                    if (acfVar.f != -1) {
                        getConnectionsManager().cancelRequest(acfVar.f, true);
                        ArrayList arrayList9 = acfVar.b;
                        int size9 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size9) {
                            Object obj9 = arrayList9.get(i9);
                            i9++;
                            this.H.remove((Integer) obj9);
                        }
                    }
                }
                this.R.remove(Long.valueOf(j));
            }
        }
    }

    public final void f(long j) {
        if (z(j)) {
            g(j);
        }
    }

    public final void g(long j) {
        if (!((Boolean) this.a.get(j, Boolean.valueOf(u(j)))).booleanValue()) {
            return;
        }
        getMessagesStorage().a.b(new lbf(this, j, (byte) 1));
    }

    public final void h(z77 z77Var) {
        fac facVar;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            long E0 = z77.E0(facVar);
            Long valueOf = Long.valueOf(E0);
            HashMap hashMap = this.c;
            dcf dcfVar = (dcf) hashMap.get(valueOf);
            if (dcfVar == null) {
                Long valueOf2 = Long.valueOf(E0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                dcfVar = obj;
            }
            HashSet hashSet2 = dcfVar.c;
            HashSet hashSet3 = dcfVar.a;
            HashSet hashSet4 = dcfVar.b;
            boolean z2 = true;
            if (C(z77Var) && ((str2 = z77Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!C(z77Var) || (str = z77Var.k.originalLanguage) == null || "und".equals(str) || A(z77Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(z77Var.j1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(z77Var.j1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(E0), z77Var.k.originalLanguage);
            }
            int size2 = hashSet3.size();
            int size3 = hashSet4.size();
            int size4 = size2 + size3 + hashSet2.size();
            boolean u = u(E0);
            if (u) {
                i = 2;
            } else {
                i = 6;
            }
            if (size4 >= i) {
                if (u) {
                    if (size2 < 2.0f) {
                        return;
                    }
                } else if (size2 / (size2 + size) < 0.6f) {
                    return;
                }
                float f2 = size3 / size4;
                if (u) {
                    f = 0.8f;
                } else {
                    f = 0.65f;
                }
                if (f2 < f) {
                    this.b.add(Long.valueOf(E0));
                    hashMap.remove(Long.valueOf(E0));
                    pm.i3(new lbf(this, E0, (byte) 0), 450L);
                }
            }
        }
    }

    public final void i() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && A(str)) {
                    e(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            P();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                ws7.f(this.currentAccount).k(ws7.R1, l2, Boolean.FALSE);
            }
        }
    }

    public final void j(defpackage.z77 r15, boolean r16, final boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ecf.j(z77, boolean, boolean):void");
    }

    public final void k() {
        d();
        gg7.w1(this.currentAccount).d4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.P.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.H.clear();
        this.I.clear();
    }

    public final void m(z77 z77Var, hp2 hp2Var) {
        fac facVar = z77Var.k;
        if (facVar != null) {
            Pattern pattern = t26.a;
            if (!TextUtils.isEmpty(facVar.message)) {
                if (!TextUtils.isEmpty(z77Var.k.originalLanguage)) {
                    hp2Var.a(z77Var.k.originalLanguage);
                    return;
                }
                d31 d31Var = new d31(z77Var);
                HashSet hashSet = this.U;
                if (!hashSet.contains(d31Var)) {
                    hashSet.add(d31Var);
                    t26.b(z77Var.k.message, new gbf(this, z77Var, d31Var, hp2Var), new gbf(this, z77Var, d31Var, hp2Var), false);
                }
            }
        }
    }

    public final void n(e0d e0dVar) {
        String str;
        if (e0dVar != null && e0dVar.detectedLng == null && (str = e0dVar.caption) != null && str.length() != 0) {
            Pattern pattern = t26.a;
            qci qciVar = new qci((byte) 29);
            HashSet hashSet = this.S;
            if (!hashSet.contains(qciVar)) {
                hashSet.add(qciVar);
                t26.b(e0dVar.caption, new pbf(this, e0dVar, qciVar), new pbf(this, e0dVar, qciVar), false);
            }
        }
    }

    public final String o(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = paf.D0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = l();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final boolean r(long j) {
        iqb O0;
        if (getUserConfig().p() || ((O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation)) {
            return true;
        }
        if (this.x.contains(Long.valueOf(j))) {
            gg7 messagesController = getMessagesController();
            if (messagesController.getUserConfig().p() || messagesController.r4.w0.f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean s(long j) {
        if (!LocalTranslate.g() && !r(j)) {
            return false;
        }
        return true;
    }

    public final void t(z77 z77Var) {
        fac facVar = z77Var.k;
        if (facVar != null) {
            long E0 = z77.E0(facVar);
            if (!z(E0)) {
                return;
            }
            fac facVar2 = z77Var.k;
            facVar2.translatedToLanguage = null;
            facVar2.translatedText = null;
            facVar2.translatedVoiceTranscription = null;
            facVar2.translatedPoll = null;
            facVar2.summaryText = null;
            facVar2.translatedSummaryText = null;
            facVar2.translatedSummaryLanguage = null;
            getMessagesStorage().e2(E0, z77Var.k);
            pm.h3(new bf2(this, z77Var, E0, (byte) 8));
        }
    }

    public final boolean u(long j) {
        iqb O0;
        if (!x(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || !O0.autotranslation) {
            return false;
        }
        return true;
    }

    public final boolean v() {
        if ("disabled".equals((String) getMessagesController().r4.c3.g)) {
            return false;
        }
        boolean g = LocalTranslate.g();
        Boolean[] boolArr = this.r;
        Boolean bool = boolArr[g ? 1 : 0];
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean(V(g ? 1 : 0, "translate_chat_button"), true));
            boolArr[g ? 1 : 0] = bool;
        }
        return bool.booleanValue();
    }

    public final boolean w() {
        Boolean[] boolArr = this.s;
        boolean z = false;
        if ("disabled".equals((String) getMessagesController().r4.b3.g)) {
            return false;
        }
        boolean g = LocalTranslate.g();
        Boolean bool = boolArr[g ? 1 : 0];
        if (bool == null) {
            if (g || gg7.g1().getBoolean("translate_button", false)) {
                z = true;
            }
            bool = Boolean.valueOf(this.n.d4.getBoolean(V(g ? 1 : 0, "translate_button"), z));
            boolArr[g ? 1 : 0] = bool;
        }
        return bool.booleanValue();
    }

    public final boolean x(long j) {
        if (this.b.contains(Long.valueOf(j)) && z(j) && !nth.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean y() {
        if (v()) {
            if (zhf.h(this.currentAccount).p() || LocalTranslate.g()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean z(long j) {
        if (!v()) {
            return false;
        }
        return s(j);
    }
}
