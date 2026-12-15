package defpackage;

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
import j$.util.Objects;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
public final class lfc extends zg0 {
    public static final List O = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List P = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet Q = null;
    public final HashSet E;
    public final HashMap F;
    public final HashMap G;
    public final HashSet H;
    public final HashMap I;
    public final HashMap J;
    public final HashSet K;
    public final HashSet L;
    public final HashSet M;
    public final HashSet N;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final oj7 n;
    public Boolean r;
    public Boolean s;
    public final sv4 w;
    public final ArrayList x;
    public final HashSet y;

    public lfc(oj7 oj7Var) {
        super(oj7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new sv4(16, 0.75f, true, (byte) 4);
        this.x = new ArrayList();
        this.y = new HashSet();
        this.E = new HashSet();
        this.F = new HashMap();
        this.G = new HashMap();
        this.H = new HashSet();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new HashSet();
        this.L = new HashSet();
        this.M = new HashSet();
        this.N = new HashSet();
        this.n = oj7Var;
        bm.g3(new wrb(this, (byte) 23), 150L);
    }

    public static String E(String str) {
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

    public static String j() {
        String str = ki6.D0().B.f;
        if (str != null) {
            return str.split("_")[0];
        }
        return str;
    }

    public static ArrayList n() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = P;
            if (i >= list.size()) {
                break;
            }
            ?? obj = new Object();
            String str = (String) list.get(i);
            obj.a = str;
            if ("no".equals(str)) {
                obj.a = "nb";
            }
            obj.b = bec.A0(bec.F0(obj.a, null, null, false));
            obj.c = bec.A0(bec.N0(obj.a, true, Locale.getDefault()));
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
                    compare = collator.compare(((dfc) obj2).b, ((dfc) obj3).b);
                    return compare;
                }
            });
            return arrayList;
        }
        Collections.sort(arrayList, Comparator$CC.comparing(new h10((byte) 16)));
        return arrayList;
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = Q;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(ki6.D0().B.f);
            } catch (Exception e) {
                cg4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(bn9.d0());
            } catch (Exception e3) {
                cg4.g(e3, true);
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
                            if (bec.F0(locale, null, null, false) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                cg4.g(e4, true);
            }
            Q = linkedHashSet2;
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
                    obj.b = bec.A0(bec.F0(obj.a, null, null, false));
                    obj.c = bec.A0(bec.N0(obj.a, true, Locale.getDefault()));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean x(db7 db7Var) {
        TLRPC.Message message;
        if (db7Var != null && (message = db7Var.k) != null && message.summary_from_language != null && !db7Var.Q3() && !db7Var.G0 && !db7Var.s4()) {
            int i = db7Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(db7Var.k.message) && db7Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean y(db7 db7Var) {
        if (db7Var != null && db7Var.k != null && !db7Var.Q3() && !db7Var.G0 && !db7Var.s4() && !(db7.n1(db7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            int i = db7Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(db7Var.k.message) && !(db7.n1(db7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.Message message = db7Var.k;
                    if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !db7Var.k.voiceTranscriptionFinal)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean A(defpackage.db7 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lfc.A(db7):boolean");
    }

    public final boolean B(long j) {
        if (v(j)) {
            if (((Boolean) this.a.get(j, Boolean.valueOf(q(j)))).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void C(db7 db7Var) {
        if (db7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(db7.B0(db7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(db7.B0(db7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(db7Var.f1()), db7Var);
    }

    public final void F(db7 db7Var, String str, afc afcVar) {
        lfc lfcVar;
        Throwable th;
        ffc ffcVar;
        int i;
        if (db7Var != null && db7Var.f1() >= 0) {
            long B0 = db7.B0(db7Var.k);
            synchronized (this) {
                try {
                    try {
                        ArrayList arrayList = (ArrayList) this.I.get(Long.valueOf(B0));
                        if (arrayList == null) {
                            try {
                                HashMap hashMap = this.I;
                                Long valueOf = Long.valueOf(B0);
                                ArrayList arrayList2 = new ArrayList();
                                hashMap.put(valueOf, arrayList2);
                                arrayList = arrayList2;
                            } catch (Throwable th2) {
                                th = th2;
                                lfcVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            ffcVar = new ffc();
                            arrayList.add(ffcVar);
                        } else {
                            ffcVar = (ffc) arrayList.get(arrayList.size() - 1);
                        }
                        if (ffcVar.b.contains(Integer.valueOf(db7Var.f1()))) {
                            return;
                        }
                        TLRPC.MessageMedia n1 = db7.n1(db7Var);
                        if (!(n1 instanceof TLRPC.TL_messageMediaPoll)) {
                            return;
                        }
                        ifc a = ifc.a((TLRPC.TL_messageMediaPoll) n1);
                        ifc ifcVar = db7Var.k.translatedPoll;
                        try {
                            TLRPC.TL_textWithEntities tL_textWithEntities = a.a;
                            if (tL_textWithEntities != null) {
                                i = tL_textWithEntities.text.length();
                            } else {
                                i = 0;
                            }
                            for (int i2 = 0; i2 < a.b.size(); i2++) {
                                i += ((TLRPC.PollAnswer) a.b.get(i2)).text.text.length();
                            }
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = a.c;
                            if (tL_textWithEntities2 != null) {
                                i += tL_textWithEntities2.text.length();
                            }
                            if (ffcVar.g + i >= 25000 || ffcVar.b.size() + 1 >= 20) {
                                bm.r(ffcVar.a);
                                bm.f3(ffcVar.a);
                                ffcVar = new ffc();
                                arrayList.add(ffcVar);
                            }
                            lfb lfbVar = ffcVar.a;
                            if (lfbVar != null) {
                                bm.r(lfbVar);
                            }
                            this.y.add(Integer.valueOf(db7Var.f1()));
                            ffcVar.b.add(Integer.valueOf(db7Var.f1()));
                            cg4.b("pending translation +" + db7Var.f1() + " poll message");
                            ffcVar.c.add(new Pair(a, ifcVar));
                            ffcVar.d.add(afcVar);
                            ffcVar.e = str;
                            ffcVar.g = ffcVar.g + i;
                            ffc ffcVar2 = ffcVar;
                            lfb lfbVar2 = new lfb(this, B0, ffcVar2, (byte) 10);
                            ffcVar2.a = lfbVar2;
                            bm.g3(lfbVar2, ffcVar2.f);
                            ffcVar2.f /= 2;
                        } catch (Throwable th3) {
                            lfcVar = this;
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
                    lfcVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void G(db7 db7Var, String str, cnc cncVar) {
        int i;
        Long valueOf = Long.valueOf(db7.B0(db7Var.k));
        Integer valueOf2 = Integer.valueOf(db7Var.f1());
        if (str != null) {
            i = 1;
        } else {
            i = 0;
        }
        int hash = Objects.hash(valueOf, valueOf2, Integer.valueOf(i));
        Integer valueOf3 = Integer.valueOf(hash);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf3)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
        tL_messages_summarizeText.peer = oj7.s1(this.currentAccount).j1(db7.B0(db7Var.k));
        tL_messages_summarizeText.id = db7Var.f1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = E(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new tc((byte) 0), new yo1(this, hash, cncVar, (byte) 4));
    }

    public final void H(db7 db7Var, String str, cfc cfcVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        hfc hfcVar;
        String str2;
        if (db7Var != null && db7Var.k != null && db7Var.f1() >= 0) {
            TLRPC.Message message = db7Var.k;
            int i = 0;
            if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long B0 = db7.B0(message);
            if (z) {
                hashMap = this.G;
                hashSet = this.E;
            } else {
                hashMap = this.F;
                hashSet = this.y;
            }
            HashMap hashMap2 = hashMap;
            HashSet hashSet2 = hashSet;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = db7Var.k;
            if (z) {
                String str3 = message2.voiceTranscription;
                tL_textWithEntities.text = str3;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
            } else {
                tL_textWithEntities.text = message2.message;
                tL_textWithEntities.entities = message2.entities;
            }
            synchronized (this) {
                ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(B0));
                if (arrayList == null) {
                    Long valueOf = Long.valueOf(B0);
                    ArrayList arrayList2 = new ArrayList();
                    hashMap2.put(valueOf, arrayList2);
                    arrayList = arrayList2;
                }
                if (arrayList.isEmpty()) {
                    hfcVar = new hfc();
                    arrayList.add(hfcVar);
                } else {
                    hfcVar = (hfc) arrayList.get(arrayList.size() - 1);
                }
                if (hfcVar.b.contains(Integer.valueOf(db7Var.f1()))) {
                    return;
                }
                TLRPC.Message message3 = db7Var.k;
                if (z) {
                    String str4 = message3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (message3 != null && (str2 = message3.message) != null) {
                    i = str2.length();
                } else {
                    CharSequence charSequence = db7Var.z;
                    if (charSequence != null) {
                        i = charSequence.length();
                    } else {
                        CharSequence charSequence2 = db7Var.v;
                        if (charSequence2 != null) {
                            i = charSequence2.length();
                        }
                    }
                }
                if (hfcVar.g + i >= 25000 || hfcVar.b.size() + 1 >= 20) {
                    bm.r(hfcVar.a);
                    bm.f3(hfcVar.a);
                    hfcVar = new hfc();
                    arrayList.add(hfcVar);
                }
                hfc hfcVar2 = hfcVar;
                du0 du0Var = hfcVar2.a;
                if (du0Var != null) {
                    bm.r(du0Var);
                }
                hashSet2.add(Integer.valueOf(db7Var.f1()));
                hfcVar2.b.add(Integer.valueOf(db7Var.f1()));
                cg4.b("pending translation +" + db7Var.f1() + " message");
                hfcVar2.c.add(tL_textWithEntities);
                hfcVar2.d.add(cfcVar);
                hfcVar2.e = str;
                hfcVar2.g += i;
                du0 du0Var2 = new du0(this, hashMap2, B0, hfcVar2, z, hashSet2, (byte) 11);
                hfcVar2.a = du0Var2;
                bm.g3(du0Var2, hfcVar2.f);
                hfcVar2.f /= 2;
            }
        }
    }

    public final void I() {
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
                String m = m(keyAt);
                if (m != null) {
                    str2 = m;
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
                cg4.g(e, true);
            }
        }
        oj7.s1(this.currentAccount).a4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void J(long j, String str) {
        lfc lfcVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (B(j)) {
            lfcVar = this;
            j2 = j;
            str2 = str;
            bm.g3(new bh2(lfcVar, j2, str2, (byte) 9), 150L);
        } else {
            lfcVar = this;
            j2 = j;
            str2 = str;
            synchronized (lfcVar) {
                lfcVar.d.put(Long.valueOf(j2), str2);
            }
        }
        lfcVar.c(j2);
        synchronized (lfcVar) {
            LongSparseArray longSparseArray = lfcVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        uv7.f(lfcVar.currentAccount).k(uv7.R1, Long.valueOf(j2), bool);
        bec.K0(str2);
    }

    public final void K(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().j1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().S1(N0, true);
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            Y1.translations_disabled = z;
            getMessagesStorage().p2(Y1, true);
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
        I();
        if (!z2) {
            uv7.f(this.currentAccount).k(uv7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
        }
    }

    public final boolean L(long j, boolean z) {
        boolean B = B(j);
        int i = uv7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!B) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                uv7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (B) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                uv7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        I();
        return z2;
    }

    public final void M(db7 db7Var, hj8 hj8Var) {
        if (db7Var != null && db7Var.k != null) {
            e31 e31Var = new e31(db7Var);
            String C0 = bec.C0();
            TLRPC.Message message = db7Var.k;
            if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, C0)) {
                hj8Var.run();
                return;
            }
            HashSet hashSet = this.N;
            if (hashSet.contains(e31Var)) {
                hj8Var.run();
                return;
            }
            hashSet.add(e31Var);
            TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
            tL_messages_translateText.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = db7Var.k;
            tL_textWithEntities.text = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            tL_messages_translateText.text.add(tL_textWithEntities);
            tL_messages_translateText.to_lang = E(C0);
            getConnectionsManager().sendRequest(tL_messages_translateText, new og7(this, db7Var, C0, e31Var, hj8Var, System.currentTimeMillis(), tL_textWithEntities));
        }
    }

    public final void N(long j) {
        boolean z;
        if (v(j) && t(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null) {
                z = N0.translations_disabled;
            } else {
                TLRPC.UserFull Y1 = getMessagesController().Y1(j);
                if (Y1 != null) {
                    z = Y1.translations_disabled;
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
                I();
                uv7.f(this.currentAccount).k(uv7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
            }
        }
    }

    public final boolean a(TLRPC.Message message) {
        boolean z;
        int i;
        boolean z2;
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                efc efcVar = (efc) this.w.get(db7.B0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(db7.B0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                if (efcVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                if (efcVar == null) {
                    i = 0;
                } else {
                    i = efcVar.a;
                }
                sb.append(i);
                sb.append(" has=");
                if (message.translatedText != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(m(db7.B0(message)));
                sb.append(" translating=");
                sb.append(B(db7.B0(message)));
                Log.d("NEWSTR", sb.toString());
                if (efcVar != null && efcVar.a == message.edit_date && ((message.translatedText == null || !efcVar.c.equals(message.translatedToLanguage)) && efcVar.c.equals(m(db7.B0(message))))) {
                    message.translatedText = efcVar.d;
                    message.translatedToLanguage = efcVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = efcVar.b;
                    }
                    getMessagesStorage().c2(db7.B0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.db7 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lfc.b(db7, java.lang.String):boolean");
    }

    public final void c(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.F.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hfc hfcVar = (hfc) obj;
                    bm.r(hfcVar.a);
                    if (hfcVar.h != -1) {
                        getConnectionsManager().cancelRequest(hfcVar.h, true);
                        ArrayList arrayList2 = hfcVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.y.remove((Integer) obj2);
                        }
                    }
                }
                this.F.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.G.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    hfc hfcVar2 = (hfc) obj3;
                    bm.r(hfcVar2.a);
                    if (hfcVar2.h != -1) {
                        getConnectionsManager().cancelRequest(hfcVar2.h, true);
                        ArrayList arrayList4 = hfcVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.E.remove((Integer) obj4);
                        }
                    }
                }
                this.G.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.I.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    ffc ffcVar = (ffc) obj5;
                    bm.r(ffcVar.a);
                    if (ffcVar.h != -1) {
                        getConnectionsManager().cancelRequest(ffcVar.h, true);
                        ArrayList arrayList6 = ffcVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.y.remove((Integer) obj6);
                        }
                    }
                }
                this.I.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    gfc gfcVar = (gfc) obj7;
                    bm.r(gfcVar.a);
                    if (gfcVar.f != -1) {
                        getConnectionsManager().cancelRequest(gfcVar.f, true);
                        ArrayList arrayList8 = gfcVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.y.remove((Integer) obj8);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
        }
    }

    public final void d(long j) {
        if (v(j)) {
            e(j);
        }
    }

    public final void e(long j) {
        if (!((Boolean) this.a.get(j, Boolean.valueOf(q(j)))).booleanValue()) {
            return;
        }
        getMessagesStorage().a.b(new uec(this, j, (byte) 1));
    }

    public final void f(db7 db7Var) {
        TLRPC.Message message;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (db7Var != null && (message = db7Var.k) != null) {
            long B0 = db7.B0(message);
            Long valueOf = Long.valueOf(B0);
            HashMap hashMap = this.c;
            kfc kfcVar = (kfc) hashMap.get(valueOf);
            if (kfcVar == null) {
                Long valueOf2 = Long.valueOf(B0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                kfcVar = obj;
            }
            HashSet hashSet2 = kfcVar.c;
            HashSet hashSet3 = kfcVar.a;
            HashSet hashSet4 = kfcVar.b;
            boolean z2 = true;
            if (y(db7Var) && ((str2 = db7Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!y(db7Var) || (str = db7Var.k.originalLanguage) == null || "und".equals(str) || w(db7Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(db7Var.f1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(db7Var.f1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(B0), db7Var.k.originalLanguage);
            }
            int size2 = hashSet3.size();
            int size3 = hashSet4.size();
            int size4 = size2 + size3 + hashSet2.size();
            boolean q = q(B0);
            if (q) {
                i = 2;
            } else {
                i = 6;
            }
            if (size4 >= i) {
                if (q) {
                    if (size2 < 2.0f) {
                        return;
                    }
                } else if (size2 / (size2 + size) < 0.6f) {
                    return;
                }
                float f2 = size3 / size4;
                if (q) {
                    f = 0.8f;
                } else {
                    f = 0.65f;
                }
                if (f2 < f) {
                    this.b.add(Long.valueOf(B0));
                    hashMap.remove(Long.valueOf(B0));
                    bm.g3(new uec(this, B0, (byte) 0), 450L);
                }
            }
        }
    }

    public final void g() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && w(str)) {
                    c(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            I();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                uv7.f(this.currentAccount).k(uv7.R1, l2, Boolean.FALSE);
            }
        }
    }

    public final void h(db7 db7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final db7 db7Var2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ifc ifcVar;
        gfc gfcVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        ifc ifcVar2;
        db7 db7Var3;
        if (db7Var != null && (message = db7Var.k) != null) {
            final long B0 = db7.B0(message);
            db7 db7Var4 = null;
            r7 = null;
            r7 = null;
            String str = null;
            if (z) {
                TLRPC.Message message2 = db7Var.k;
                if (message2.summarizedOpen && message2.summaryText == null && !B(db7.B0(message2))) {
                    zec zecVar = new zec(this, db7Var, B0, (byte) 0);
                    B0 = B0;
                    G(db7Var, null, zecVar);
                }
            }
            if (v(B0)) {
                if (!z2 && (db7Var3 = db7Var.C) != null) {
                    h(db7Var3, z, true);
                }
                if (y(db7Var)) {
                    if (!B(B0)) {
                        TLRPC.Message message3 = db7Var.k;
                        if (message3 != null) {
                            if (!TextUtils.isEmpty(message3.message)) {
                                str = db7Var.k.message;
                            } else if (db7Var.D == 36 && !TextUtils.isEmpty(db7Var.v)) {
                                str = db7Var.v.toString();
                            }
                        }
                        if (y(db7Var) && db7Var.k != null && !TextUtils.isEmpty(str)) {
                            TLRPC.Message message4 = db7Var.k;
                            if (message4.originalLanguage != null) {
                                f(db7Var);
                                return;
                            }
                            long B02 = db7.B0(message4);
                            int hash = Objects.hash(Long.valueOf(db7.B0(db7Var.k)), Integer.valueOf(db7Var.f1()));
                            if (!t(B02) && !this.x.contains(Integer.valueOf(hash))) {
                                this.x.add(Integer.valueOf(hash));
                                Utilities.d.b(new rec(this, str, db7Var, B02, hash, (byte) 0));
                            }
                        }
                    } else if (!z(B0)) {
                        String m = m(B0);
                        if (!z2 && db7Var.D != 36) {
                            TLRPC.Message message5 = db7Var.k;
                            if (message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) {
                                tL_textWithEntities2 = message5.translatedVoiceTranscription;
                            } else {
                                tL_textWithEntities2 = message5.translatedText;
                            }
                            if ((tL_textWithEntities2 == null && message5.translatedPoll == null) || (((ifcVar2 = message5.translatedPoll) != null && !ifc.b(db7Var, ifcVar2)) || !m.equals(db7Var.k.translatedToLanguage))) {
                                int f1 = db7Var.f1();
                                HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                                if (hashMap != null) {
                                    db7Var4 = (db7) hashMap.get(Integer.valueOf(f1));
                                }
                                if (db7Var4 != null) {
                                    TLRPC.Message message6 = db7Var.k;
                                    TLRPC.Message message7 = db7Var4.k;
                                    message6.translatedToLanguage = message7.translatedToLanguage;
                                    message6.translatedText = message7.translatedText;
                                    message6.translatedPoll = message7.translatedPoll;
                                    db7Var2 = db7Var4;
                                    if (!z && B(B0)) {
                                        int i = db7Var2.D;
                                        TLRPC.Message message8 = db7Var2.k;
                                        if (i == 36) {
                                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                                uv7.f(this.currentAccount).k(uv7.P1, db7Var2);
                                                xmc xmcVar = new xmc(this) {
                                                    public final lfc b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3) {
                                                        byte b = r6;
                                                        long j = B0;
                                                        boolean z3 = z2;
                                                        db7 db7Var5 = db7Var2;
                                                        lfc lfcVar = this.b;
                                                        switch (b) {
                                                            case 0:
                                                                Integer num = (Integer) obj;
                                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                String str2 = (String) obj3;
                                                                if (db7Var5.f1() != num.intValue()) {
                                                                    cg4.d("wtf, asked to translate " + db7Var5.f1() + " rich message but got " + num + "!");
                                                                }
                                                                TLRPC.Message message9 = db7Var5.k;
                                                                message9.translatedToLanguage = str2;
                                                                message9.translatedText = null;
                                                                message9.translatedVoiceTranscription = null;
                                                                message9.translatedPoll = null;
                                                                message9.translatedRichMessage = richMessage;
                                                                if (z3) {
                                                                    lfcVar.C(db7Var5);
                                                                }
                                                                lfcVar.getMessagesStorage().c2(j, db7Var5.k);
                                                                uv7.f(lfcVar.currentAccount).k(131, db7Var5);
                                                                ArrayList arrayList = (ArrayList) lfcVar.n.U.f(j);
                                                                if (arrayList != null) {
                                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                        db7 db7Var6 = (db7) arrayList.get(i2);
                                                                        if (db7Var6 != null && db7Var6.f1() == db7Var5.f1()) {
                                                                            TLRPC.Message message10 = db7Var6.k;
                                                                            message10.translatedToLanguage = str2;
                                                                            message10.translatedRichMessage = richMessage;
                                                                            if (db7Var6.k6(false)) {
                                                                                uv7.f(lfcVar.currentAccount).k(2, 0);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                    }
                                                                    return;
                                                                }
                                                                return;
                                                            default:
                                                                Integer num2 = (Integer) obj;
                                                                ifc ifcVar3 = (ifc) obj2;
                                                                String str3 = (String) obj3;
                                                                if (db7Var5.f1() != num2.intValue()) {
                                                                    cg4.d("wtf, asked to translate " + db7Var5.f1() + " poll but got " + num2 + "!");
                                                                }
                                                                TLRPC.Message message11 = db7Var5.k;
                                                                message11.translatedToLanguage = str3;
                                                                message11.translatedText = null;
                                                                message11.translatedVoiceTranscription = null;
                                                                message11.translatedPoll = ifcVar3;
                                                                if (z3) {
                                                                    lfcVar.C(db7Var5);
                                                                }
                                                                lfcVar.getMessagesStorage().c2(j, db7Var5.k);
                                                                uv7.f(lfcVar.currentAccount).k(131, db7Var5);
                                                                ArrayList arrayList2 = (ArrayList) lfcVar.n.U.f(j);
                                                                if (arrayList2 != null) {
                                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                        db7 db7Var7 = (db7) arrayList2.get(i3);
                                                                        if (db7Var7 != null && db7Var7.f1() == db7Var5.f1()) {
                                                                            TLRPC.Message message12 = db7Var7.k;
                                                                            message12.translatedToLanguage = str3;
                                                                            message12.translatedText = null;
                                                                            message12.translatedVoiceTranscription = null;
                                                                            message12.translatedPoll = ifcVar3;
                                                                            if (db7Var7.k6(false)) {
                                                                                uv7.f(lfcVar.currentAccount).k(2, 0);
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                    }
                                                                    return;
                                                                }
                                                                return;
                                                        }
                                                    }
                                                };
                                                if (db7Var2.k != null && db7Var2.f1() >= 0) {
                                                    TLRPC.Message message9 = db7Var2.k;
                                                    if (message9.rich_message != null) {
                                                        long B03 = db7.B0(message9);
                                                        synchronized (this) {
                                                            ArrayList arrayList = (ArrayList) this.J.get(Long.valueOf(B03));
                                                            if (arrayList == null) {
                                                                HashMap hashMap2 = this.J;
                                                                Long valueOf = Long.valueOf(B03);
                                                                ArrayList arrayList2 = new ArrayList();
                                                                hashMap2.put(valueOf, arrayList2);
                                                                arrayList = arrayList2;
                                                            }
                                                            if (arrayList.isEmpty()) {
                                                                gfcVar = new gfc();
                                                                arrayList.add(gfcVar);
                                                            } else {
                                                                gfcVar = (gfc) arrayList.get(arrayList.size() - 1);
                                                            }
                                                            if (gfcVar.b.contains(Integer.valueOf(db7Var2.f1()))) {
                                                                return;
                                                            }
                                                            if (gfcVar.b.size() + 1 >= 20) {
                                                                bm.r(gfcVar.a);
                                                                bm.f3(gfcVar.a);
                                                                gfcVar = new gfc();
                                                                arrayList.add(gfcVar);
                                                            }
                                                            lfb lfbVar = gfcVar.a;
                                                            if (lfbVar != null) {
                                                                bm.r(lfbVar);
                                                            }
                                                            this.y.add(Integer.valueOf(db7Var2.f1()));
                                                            gfcVar.b.add(Integer.valueOf(db7Var2.f1()));
                                                            cg4.b("pending translation +" + db7Var2.f1() + " rich message");
                                                            gfcVar.c.add(xmcVar);
                                                            gfcVar.d = m;
                                                            gfc gfcVar2 = gfcVar;
                                                            lfb lfbVar2 = new lfb(this, B03, gfcVar2, (byte) 9);
                                                            gfcVar2.a = lfbVar2;
                                                            bm.g3(lfbVar2, gfcVar2.e);
                                                            gfcVar2.e /= 2;
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        } else if (message8.summarizedOpen) {
                                            if (message8.translatedSummaryText == null || !m.equals(message8.translatedSummaryLanguage)) {
                                                G(db7Var2, m, new bfc(this, db7Var2, m, B0, (byte) 0));
                                                return;
                                            }
                                            return;
                                        } else {
                                            if (message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) {
                                                tL_textWithEntities = message8.translatedVoiceTranscription;
                                            } else {
                                                tL_textWithEntities = message8.translatedText;
                                            }
                                            if ((tL_textWithEntities == null && message8.translatedPoll == null) || (((ifcVar = message8.translatedPoll) != null && !ifc.b(db7Var2, ifcVar)) || !m.equals(db7Var2.k.translatedToLanguage))) {
                                                uv7.f(this.currentAccount).k(uv7.P1, db7Var2);
                                                if (db7.n1(db7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                                    F(db7Var2, m, new xmc(this) {
                                                        public final lfc b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3) {
                                                            byte b = r6;
                                                            long j = B0;
                                                            boolean z3 = z2;
                                                            db7 db7Var5 = db7Var2;
                                                            lfc lfcVar = this.b;
                                                            switch (b) {
                                                                case 0:
                                                                    Integer num = (Integer) obj;
                                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                    String str2 = (String) obj3;
                                                                    if (db7Var5.f1() != num.intValue()) {
                                                                        cg4.d("wtf, asked to translate " + db7Var5.f1() + " rich message but got " + num + "!");
                                                                    }
                                                                    TLRPC.Message message92 = db7Var5.k;
                                                                    message92.translatedToLanguage = str2;
                                                                    message92.translatedText = null;
                                                                    message92.translatedVoiceTranscription = null;
                                                                    message92.translatedPoll = null;
                                                                    message92.translatedRichMessage = richMessage;
                                                                    if (z3) {
                                                                        lfcVar.C(db7Var5);
                                                                    }
                                                                    lfcVar.getMessagesStorage().c2(j, db7Var5.k);
                                                                    uv7.f(lfcVar.currentAccount).k(131, db7Var5);
                                                                    ArrayList arrayList3 = (ArrayList) lfcVar.n.U.f(j);
                                                                    if (arrayList3 != null) {
                                                                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                            db7 db7Var6 = (db7) arrayList3.get(i2);
                                                                            if (db7Var6 != null && db7Var6.f1() == db7Var5.f1()) {
                                                                                TLRPC.Message message10 = db7Var6.k;
                                                                                message10.translatedToLanguage = str2;
                                                                                message10.translatedRichMessage = richMessage;
                                                                                if (db7Var6.k6(false)) {
                                                                                    uv7.f(lfcVar.currentAccount).k(2, 0);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                        }
                                                                        return;
                                                                    }
                                                                    return;
                                                                default:
                                                                    Integer num2 = (Integer) obj;
                                                                    ifc ifcVar3 = (ifc) obj2;
                                                                    String str3 = (String) obj3;
                                                                    if (db7Var5.f1() != num2.intValue()) {
                                                                        cg4.d("wtf, asked to translate " + db7Var5.f1() + " poll but got " + num2 + "!");
                                                                    }
                                                                    TLRPC.Message message11 = db7Var5.k;
                                                                    message11.translatedToLanguage = str3;
                                                                    message11.translatedText = null;
                                                                    message11.translatedVoiceTranscription = null;
                                                                    message11.translatedPoll = ifcVar3;
                                                                    if (z3) {
                                                                        lfcVar.C(db7Var5);
                                                                    }
                                                                    lfcVar.getMessagesStorage().c2(j, db7Var5.k);
                                                                    uv7.f(lfcVar.currentAccount).k(131, db7Var5);
                                                                    ArrayList arrayList22 = (ArrayList) lfcVar.n.U.f(j);
                                                                    if (arrayList22 != null) {
                                                                        for (int i3 = 0; i3 < arrayList22.size(); i3++) {
                                                                            db7 db7Var7 = (db7) arrayList22.get(i3);
                                                                            if (db7Var7 != null && db7Var7.f1() == db7Var5.f1()) {
                                                                                TLRPC.Message message12 = db7Var7.k;
                                                                                message12.translatedToLanguage = str3;
                                                                                message12.translatedText = null;
                                                                                message12.translatedVoiceTranscription = null;
                                                                                message12.translatedPoll = ifcVar3;
                                                                                if (db7Var7.k6(false)) {
                                                                                    uv7.f(lfcVar.currentAccount).k(2, 0);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                        }
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                TLRPC.Message message10 = db7Var2.k;
                                                if ((!message10.voiceTranscriptionOpen || !message10.voiceTranscriptionFinal) && a(message10)) {
                                                    if (z2) {
                                                        C(db7Var2);
                                                    }
                                                    uv7.f(this.currentAccount).k(uv7.O1, db7Var2);
                                                    return;
                                                }
                                                H(db7Var2, m, new zmc() {
                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                        Boolean bool = (Boolean) obj;
                                                        Integer num = (Integer) obj2;
                                                        TLRPC.TL_textWithEntities tL_textWithEntities3 = (TLRPC.TL_textWithEntities) obj3;
                                                        String str2 = (String) obj4;
                                                        db7 db7Var5 = db7Var2;
                                                        if (db7Var5.f1() != num.intValue()) {
                                                            cg4.d("wtf, asked to translate " + db7Var5.f1() + " but got " + num + "!");
                                                        }
                                                        db7Var5.k.translatedToLanguage = str2;
                                                        boolean booleanValue = bool.booleanValue();
                                                        TLRPC.Message message11 = db7Var5.k;
                                                        if (booleanValue) {
                                                            message11.translatedVoiceTranscription = tL_textWithEntities3;
                                                        } else {
                                                            message11.translatedText = tL_textWithEntities3;
                                                        }
                                                        message11.translatedPoll = null;
                                                        lfc lfcVar = lfc.this;
                                                        if (z2) {
                                                            lfcVar.C(db7Var5);
                                                        }
                                                        cm7 messagesStorage = lfcVar.getMessagesStorage();
                                                        TLRPC.Message message12 = db7Var5.k;
                                                        long j = B0;
                                                        messagesStorage.c2(j, message12);
                                                        uv7.f(lfcVar.currentAccount).k(uv7.O1, db7Var5);
                                                        ArrayList arrayList3 = (ArrayList) lfcVar.n.U.f(j);
                                                        if (arrayList3 != null) {
                                                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                db7 db7Var6 = (db7) arrayList3.get(i2);
                                                                if (db7Var6 != null && db7Var6.f1() == db7Var5.f1()) {
                                                                    db7Var6.k.translatedToLanguage = str2;
                                                                    boolean booleanValue2 = bool.booleanValue();
                                                                    TLRPC.Message message13 = db7Var6.k;
                                                                    if (booleanValue2) {
                                                                        message13.translatedVoiceTranscription = tL_textWithEntities3;
                                                                    } else {
                                                                        message13.translatedText = tL_textWithEntities3;
                                                                    }
                                                                    message13.translatedPoll = null;
                                                                    if (db7Var6.k6(false)) {
                                                                        uv7.f(lfcVar.currentAccount).k(2, 0);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    }
                                                });
                                                return;
                                            } else if (z2) {
                                                C(db7Var2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        db7Var2 = db7Var;
                        if (!z) {
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        synchronized (this) {
            for (ArrayList arrayList : this.F.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        hfc hfcVar = (hfc) obj;
                        bm.r(hfcVar.a);
                        if (hfcVar.h != -1) {
                            getConnectionsManager().cancelRequest(hfcVar.h, true);
                            ArrayList arrayList2 = hfcVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.y.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.G.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        hfc hfcVar2 = (hfc) obj3;
                        bm.r(hfcVar2.a);
                        if (hfcVar2.h != -1) {
                            getConnectionsManager().cancelRequest(hfcVar2.h, true);
                            ArrayList arrayList4 = hfcVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.E.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.I.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        ffc ffcVar = (ffc) obj5;
                        bm.r(ffcVar.a);
                        if (ffcVar.h != -1) {
                            getConnectionsManager().cancelRequest(ffcVar.h, true);
                            ArrayList arrayList6 = ffcVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.y.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.J.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        gfc gfcVar = (gfc) obj7;
                        bm.r(gfcVar.a);
                        if (gfcVar.f != -1) {
                            getConnectionsManager().cancelRequest(gfcVar.f, true);
                            ArrayList arrayList8 = gfcVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.y.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        oj7.s1(this.currentAccount).a4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.y.clear();
        this.E.clear();
    }

    public final void k(db7 db7Var, kr2 kr2Var) {
        TLRPC.Message message = db7Var.k;
        if (message != null && !TextUtils.isEmpty(message.message)) {
            if (!TextUtils.isEmpty(db7Var.k.originalLanguage)) {
                kr2Var.a(db7Var.k.originalLanguage);
                return;
            }
            e31 e31Var = new e31(db7Var);
            HashSet hashSet = this.M;
            if (!hashSet.contains(e31Var)) {
                hashSet.add(e31Var);
                e3f.b(db7Var.k.message, new qec(this, db7Var, e31Var, kr2Var), new qec(this, db7Var, e31Var, kr2Var), false);
            }
        }
    }

    public final void l(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem != null && storyItem.detectedLng == null && (str = storyItem.caption) != null && str.length() != 0) {
            ?? obj = new Object();
            HashSet hashSet = this.K;
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                e3f.b(storyItem.caption, new yec(this, storyItem, obj), new yec(this, storyItem, obj), false);
            }
        }
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = bec.C0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final void p(db7 db7Var) {
        TLRPC.Message message = db7Var.k;
        if (message != null) {
            long B0 = db7.B0(message);
            if (!v(B0)) {
                return;
            }
            TLRPC.Message message2 = db7Var.k;
            message2.translatedToLanguage = null;
            message2.translatedText = null;
            message2.translatedVoiceTranscription = null;
            message2.translatedPoll = null;
            message2.summaryText = null;
            message2.translatedSummaryText = null;
            message2.translatedSummaryLanguage = null;
            getMessagesStorage().c2(B0, db7Var.k);
            bm.f3(new bh2(this, db7Var, B0, (byte) 8));
        }
    }

    public final boolean q(long j) {
        TLRPC.Chat M0;
        if (!t(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || !M0.autotranslation) {
            return false;
        }
        return true;
    }

    public final boolean r() {
        if (!getMessagesController().M2()) {
            return false;
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.a4.getBoolean("translate_chat_button", true));
            this.r = bool;
        }
        return bool.booleanValue();
    }

    public final boolean s() {
        if (!getMessagesController().N2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.a4.getBoolean("translate_button", oj7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t(long j) {
        if (this.b.contains(Long.valueOf(j)) && v(j) && !si3.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean u() {
        if (r() && ilc.h(this.currentAccount).p()) {
            return true;
        }
        return false;
    }

    public final boolean v(long j) {
        if (!r()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (!ilc.h(this.currentAccount).p()) {
            if (M0 == null || !M0.autotranslation) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean w(String str) {
        if (getUserConfig().p()) {
            return bn9.d0().contains(str);
        }
        try {
            return TextUtils.equals(ki6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean z(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            return N0.translations_disabled;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            return Y1.translations_disabled;
        }
        return false;
    }
}
