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
public final class afc extends zg0 {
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
    public final ij7 n;
    public Boolean r;
    public Boolean s;
    public final nv4 w;
    public final ArrayList x;
    public final HashSet y;

    public afc(ij7 ij7Var) {
        super(ij7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new nv4(16, 0.75f, true, (byte) 4);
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
        this.n = ij7Var;
        bm.g3(new vtb(this, (byte) 22), 150L);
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
        String str = fi6.D0().B.f;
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
            obj.b = qdc.A0(qdc.F0(obj.a, null, null, false));
            obj.c = qdc.A0(qdc.N0(obj.a, true, Locale.getDefault()));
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
                    compare = collator.compare(((sec) obj2).b, ((sec) obj3).b);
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
                linkedHashSet2.add(fi6.D0().B.f);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(vm9.d0());
            } catch (Exception e3) {
                zf4.g(e3, true);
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
                            if (qdc.F0(locale, null, null, false) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                zf4.g(e4, true);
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
                    obj.b = qdc.A0(qdc.F0(obj.a, null, null, false));
                    obj.c = qdc.A0(qdc.N0(obj.a, true, Locale.getDefault()));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean x(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var != null && (message = xa7Var.k) != null && message.summary_from_language != null && !xa7Var.Q3() && !xa7Var.G0 && !xa7Var.s4()) {
            int i = xa7Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(xa7Var.k.message) && xa7Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean y(xa7 xa7Var) {
        if (xa7Var != null && xa7Var.k != null && !xa7Var.Q3() && !xa7Var.G0 && !xa7Var.s4() && !(xa7.n1(xa7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            int i = xa7Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(xa7Var.k.message) && !(xa7.n1(xa7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.Message message = xa7Var.k;
                    if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !xa7Var.k.voiceTranscriptionFinal)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean A(defpackage.xa7 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.afc.A(xa7):boolean");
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

    public final void C(xa7 xa7Var) {
        if (xa7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(xa7.B0(xa7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(xa7.B0(xa7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(xa7Var.f1()), xa7Var);
    }

    public final void F(xa7 xa7Var, String str, pec pecVar) {
        afc afcVar;
        Throwable th;
        uec uecVar;
        int i;
        if (xa7Var != null && xa7Var.f1() >= 0) {
            long B0 = xa7.B0(xa7Var.k);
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
                                afcVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            uecVar = new uec();
                            arrayList.add(uecVar);
                        } else {
                            uecVar = (uec) arrayList.get(arrayList.size() - 1);
                        }
                        if (uecVar.b.contains(Integer.valueOf(xa7Var.f1()))) {
                            return;
                        }
                        TLRPC.MessageMedia n1 = xa7.n1(xa7Var);
                        if (!(n1 instanceof TLRPC.TL_messageMediaPoll)) {
                            return;
                        }
                        xec a = xec.a((TLRPC.TL_messageMediaPoll) n1);
                        xec xecVar = xa7Var.k.translatedPoll;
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
                            if (uecVar.g + i >= 25000 || uecVar.b.size() + 1 >= 20) {
                                bm.r(uecVar.a);
                                bm.f3(uecVar.a);
                                uecVar = new uec();
                                arrayList.add(uecVar);
                            }
                            ffb ffbVar = uecVar.a;
                            if (ffbVar != null) {
                                bm.r(ffbVar);
                            }
                            this.y.add(Integer.valueOf(xa7Var.f1()));
                            uecVar.b.add(Integer.valueOf(xa7Var.f1()));
                            zf4.b("pending translation +" + xa7Var.f1() + " poll message");
                            uecVar.c.add(new Pair(a, xecVar));
                            uecVar.d.add(pecVar);
                            uecVar.e = str;
                            uecVar.g = uecVar.g + i;
                            uec uecVar2 = uecVar;
                            ffb ffbVar2 = new ffb(this, B0, uecVar2, (byte) 10);
                            uecVar2.a = ffbVar2;
                            bm.g3(ffbVar2, uecVar2.f);
                            uecVar2.f /= 2;
                        } catch (Throwable th3) {
                            afcVar = this;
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
                    afcVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void G(xa7 xa7Var, String str, qmc qmcVar) {
        int i;
        Long valueOf = Long.valueOf(xa7.B0(xa7Var.k));
        Integer valueOf2 = Integer.valueOf(xa7Var.f1());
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
        tL_messages_summarizeText.peer = ij7.s1(this.currentAccount).j1(xa7.B0(xa7Var.k));
        tL_messages_summarizeText.id = xa7Var.f1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = E(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new tc((byte) 0), new yo1(this, hash, qmcVar, (byte) 4));
    }

    public final void H(xa7 xa7Var, String str, rec recVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        wec wecVar;
        String str2;
        if (xa7Var != null && xa7Var.k != null && xa7Var.f1() >= 0) {
            TLRPC.Message message = xa7Var.k;
            int i = 0;
            if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long B0 = xa7.B0(message);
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
            TLRPC.Message message2 = xa7Var.k;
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
                    wecVar = new wec();
                    arrayList.add(wecVar);
                } else {
                    wecVar = (wec) arrayList.get(arrayList.size() - 1);
                }
                if (wecVar.b.contains(Integer.valueOf(xa7Var.f1()))) {
                    return;
                }
                TLRPC.Message message3 = xa7Var.k;
                if (z) {
                    String str4 = message3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (message3 != null && (str2 = message3.message) != null) {
                    i = str2.length();
                } else {
                    CharSequence charSequence = xa7Var.z;
                    if (charSequence != null) {
                        i = charSequence.length();
                    } else {
                        CharSequence charSequence2 = xa7Var.v;
                        if (charSequence2 != null) {
                            i = charSequence2.length();
                        }
                    }
                }
                if (wecVar.g + i >= 25000 || wecVar.b.size() + 1 >= 20) {
                    bm.r(wecVar.a);
                    bm.f3(wecVar.a);
                    wecVar = new wec();
                    arrayList.add(wecVar);
                }
                wec wecVar2 = wecVar;
                du0 du0Var = wecVar2.a;
                if (du0Var != null) {
                    bm.r(du0Var);
                }
                hashSet2.add(Integer.valueOf(xa7Var.f1()));
                wecVar2.b.add(Integer.valueOf(xa7Var.f1()));
                zf4.b("pending translation +" + xa7Var.f1() + " message");
                wecVar2.c.add(tL_textWithEntities);
                wecVar2.d.add(recVar);
                wecVar2.e = str;
                wecVar2.g += i;
                du0 du0Var2 = new du0(this, hashMap2, B0, wecVar2, z, hashSet2, (byte) 11);
                wecVar2.a = du0Var2;
                bm.g3(du0Var2, wecVar2.f);
                wecVar2.f /= 2;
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
                zf4.g(e, true);
            }
        }
        ij7.s1(this.currentAccount).a4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void J(long j, String str) {
        afc afcVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (B(j)) {
            afcVar = this;
            j2 = j;
            str2 = str;
            bm.g3(new bh2(afcVar, j2, str2, (byte) 9), 150L);
        } else {
            afcVar = this;
            j2 = j;
            str2 = str;
            synchronized (afcVar) {
                afcVar.d.put(Long.valueOf(j2), str2);
            }
        }
        afcVar.c(j2);
        synchronized (afcVar) {
            LongSparseArray longSparseArray = afcVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        ov7.f(afcVar.currentAccount).k(ov7.R1, Long.valueOf(j2), bool);
        qdc.K0(str2);
    }

    public final void K(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().j1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().R1(N0, true);
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            Y1.translations_disabled = z;
            getMessagesStorage().o2(Y1, true);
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
            ov7.f(this.currentAccount).k(ov7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
        }
    }

    public final boolean L(long j, boolean z) {
        boolean B = B(j);
        int i = ov7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!B) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                ov7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (B) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                ov7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        I();
        return z2;
    }

    public final void M(xa7 xa7Var, bj8 bj8Var) {
        if (xa7Var != null && xa7Var.k != null) {
            e31 e31Var = new e31(xa7Var);
            String C0 = qdc.C0();
            TLRPC.Message message = xa7Var.k;
            if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, C0)) {
                bj8Var.run();
                return;
            }
            HashSet hashSet = this.N;
            if (hashSet.contains(e31Var)) {
                bj8Var.run();
                return;
            }
            hashSet.add(e31Var);
            TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
            tL_messages_translateText.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = xa7Var.k;
            tL_textWithEntities.text = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            tL_messages_translateText.text.add(tL_textWithEntities);
            tL_messages_translateText.to_lang = E(C0);
            getConnectionsManager().sendRequest(tL_messages_translateText, new ig7(this, xa7Var, C0, e31Var, bj8Var, System.currentTimeMillis(), tL_textWithEntities));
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
                ov7.f(this.currentAccount).k(ov7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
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
                tec tecVar = (tec) this.w.get(xa7.B0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(xa7.B0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                if (tecVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                if (tecVar == null) {
                    i = 0;
                } else {
                    i = tecVar.a;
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
                sb.append(m(xa7.B0(message)));
                sb.append(" translating=");
                sb.append(B(xa7.B0(message)));
                Log.d("NEWSTR", sb.toString());
                if (tecVar != null && tecVar.a == message.edit_date && ((message.translatedText == null || !tecVar.c.equals(message.translatedToLanguage)) && tecVar.c.equals(m(xa7.B0(message))))) {
                    message.translatedText = tecVar.d;
                    message.translatedToLanguage = tecVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = tecVar.b;
                    }
                    getMessagesStorage().b2(xa7.B0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.xa7 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.afc.b(xa7, java.lang.String):boolean");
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
                    wec wecVar = (wec) obj;
                    bm.r(wecVar.a);
                    if (wecVar.h != -1) {
                        getConnectionsManager().cancelRequest(wecVar.h, true);
                        ArrayList arrayList2 = wecVar.b;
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
                    wec wecVar2 = (wec) obj3;
                    bm.r(wecVar2.a);
                    if (wecVar2.h != -1) {
                        getConnectionsManager().cancelRequest(wecVar2.h, true);
                        ArrayList arrayList4 = wecVar2.b;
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
                    uec uecVar = (uec) obj5;
                    bm.r(uecVar.a);
                    if (uecVar.h != -1) {
                        getConnectionsManager().cancelRequest(uecVar.h, true);
                        ArrayList arrayList6 = uecVar.b;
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
                    vec vecVar = (vec) obj7;
                    bm.r(vecVar.a);
                    if (vecVar.f != -1) {
                        getConnectionsManager().cancelRequest(vecVar.f, true);
                        ArrayList arrayList8 = vecVar.b;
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
        getMessagesStorage().a.b(new jec(this, j, (byte) 1));
    }

    public final void f(xa7 xa7Var) {
        TLRPC.Message message;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            long B0 = xa7.B0(message);
            Long valueOf = Long.valueOf(B0);
            HashMap hashMap = this.c;
            zec zecVar = (zec) hashMap.get(valueOf);
            if (zecVar == null) {
                Long valueOf2 = Long.valueOf(B0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                zecVar = obj;
            }
            HashSet hashSet2 = zecVar.c;
            HashSet hashSet3 = zecVar.a;
            HashSet hashSet4 = zecVar.b;
            boolean z2 = true;
            if (y(xa7Var) && ((str2 = xa7Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!y(xa7Var) || (str = xa7Var.k.originalLanguage) == null || "und".equals(str) || w(xa7Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(xa7Var.f1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(xa7Var.f1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(B0), xa7Var.k.originalLanguage);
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
                    bm.g3(new jec(this, B0, (byte) 0), 450L);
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
                ov7.f(this.currentAccount).k(ov7.R1, l2, Boolean.FALSE);
            }
        }
    }

    public final void h(xa7 xa7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final xa7 xa7Var2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xec xecVar;
        vec vecVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        xec xecVar2;
        xa7 xa7Var3;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            final long B0 = xa7.B0(message);
            xa7 xa7Var4 = null;
            r7 = null;
            r7 = null;
            String str = null;
            if (z) {
                TLRPC.Message message2 = xa7Var.k;
                if (message2.summarizedOpen && message2.summaryText == null && !B(xa7.B0(message2))) {
                    oec oecVar = new oec(this, xa7Var, B0, (byte) 0);
                    B0 = B0;
                    G(xa7Var, null, oecVar);
                }
            }
            if (v(B0)) {
                if (!z2 && (xa7Var3 = xa7Var.C) != null) {
                    h(xa7Var3, z, true);
                }
                if (y(xa7Var)) {
                    if (!B(B0)) {
                        TLRPC.Message message3 = xa7Var.k;
                        if (message3 != null) {
                            if (!TextUtils.isEmpty(message3.message)) {
                                str = xa7Var.k.message;
                            } else if (xa7Var.D == 36 && !TextUtils.isEmpty(xa7Var.v)) {
                                str = xa7Var.v.toString();
                            }
                        }
                        if (y(xa7Var) && xa7Var.k != null && !TextUtils.isEmpty(str)) {
                            TLRPC.Message message4 = xa7Var.k;
                            if (message4.originalLanguage != null) {
                                f(xa7Var);
                                return;
                            }
                            long B02 = xa7.B0(message4);
                            int hash = Objects.hash(Long.valueOf(xa7.B0(xa7Var.k)), Integer.valueOf(xa7Var.f1()));
                            if (!t(B02) && !this.x.contains(Integer.valueOf(hash))) {
                                this.x.add(Integer.valueOf(hash));
                                Utilities.d.b(new gec(this, str, xa7Var, B02, hash, (byte) 0));
                            }
                        }
                    } else if (!z(B0)) {
                        String m = m(B0);
                        if (!z2 && xa7Var.D != 36) {
                            TLRPC.Message message5 = xa7Var.k;
                            if (message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) {
                                tL_textWithEntities2 = message5.translatedVoiceTranscription;
                            } else {
                                tL_textWithEntities2 = message5.translatedText;
                            }
                            if ((tL_textWithEntities2 == null && message5.translatedPoll == null) || (((xecVar2 = message5.translatedPoll) != null && !xec.b(xa7Var, xecVar2)) || !m.equals(xa7Var.k.translatedToLanguage))) {
                                int f1 = xa7Var.f1();
                                HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                                if (hashMap != null) {
                                    xa7Var4 = (xa7) hashMap.get(Integer.valueOf(f1));
                                }
                                if (xa7Var4 != null) {
                                    TLRPC.Message message6 = xa7Var.k;
                                    TLRPC.Message message7 = xa7Var4.k;
                                    message6.translatedToLanguage = message7.translatedToLanguage;
                                    message6.translatedText = message7.translatedText;
                                    message6.translatedPoll = message7.translatedPoll;
                                    xa7Var2 = xa7Var4;
                                    if (!z && B(B0)) {
                                        int i = xa7Var2.D;
                                        TLRPC.Message message8 = xa7Var2.k;
                                        if (i == 36) {
                                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                                ov7.f(this.currentAccount).k(ov7.P1, xa7Var2);
                                                lmc lmcVar = new lmc(this) {
                                                    public final afc b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3) {
                                                        byte b = r6;
                                                        long j = B0;
                                                        boolean z3 = z2;
                                                        xa7 xa7Var5 = xa7Var2;
                                                        afc afcVar = this.b;
                                                        switch (b) {
                                                            case 0:
                                                                Integer num = (Integer) obj;
                                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                String str2 = (String) obj3;
                                                                if (xa7Var5.f1() != num.intValue()) {
                                                                    zf4.d("wtf, asked to translate " + xa7Var5.f1() + " rich message but got " + num + "!");
                                                                }
                                                                TLRPC.Message message9 = xa7Var5.k;
                                                                message9.translatedToLanguage = str2;
                                                                message9.translatedText = null;
                                                                message9.translatedVoiceTranscription = null;
                                                                message9.translatedPoll = null;
                                                                message9.translatedRichMessage = richMessage;
                                                                if (z3) {
                                                                    afcVar.C(xa7Var5);
                                                                }
                                                                afcVar.getMessagesStorage().b2(j, xa7Var5.k);
                                                                ov7.f(afcVar.currentAccount).k(131, xa7Var5);
                                                                ArrayList arrayList = (ArrayList) afcVar.n.U.f(j);
                                                                if (arrayList != null) {
                                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                        xa7 xa7Var6 = (xa7) arrayList.get(i2);
                                                                        if (xa7Var6 != null && xa7Var6.f1() == xa7Var5.f1()) {
                                                                            TLRPC.Message message10 = xa7Var6.k;
                                                                            message10.translatedToLanguage = str2;
                                                                            message10.translatedRichMessage = richMessage;
                                                                            if (xa7Var6.k6(false)) {
                                                                                ov7.f(afcVar.currentAccount).k(2, 0);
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
                                                                xec xecVar3 = (xec) obj2;
                                                                String str3 = (String) obj3;
                                                                if (xa7Var5.f1() != num2.intValue()) {
                                                                    zf4.d("wtf, asked to translate " + xa7Var5.f1() + " poll but got " + num2 + "!");
                                                                }
                                                                TLRPC.Message message11 = xa7Var5.k;
                                                                message11.translatedToLanguage = str3;
                                                                message11.translatedText = null;
                                                                message11.translatedVoiceTranscription = null;
                                                                message11.translatedPoll = xecVar3;
                                                                if (z3) {
                                                                    afcVar.C(xa7Var5);
                                                                }
                                                                afcVar.getMessagesStorage().b2(j, xa7Var5.k);
                                                                ov7.f(afcVar.currentAccount).k(131, xa7Var5);
                                                                ArrayList arrayList2 = (ArrayList) afcVar.n.U.f(j);
                                                                if (arrayList2 != null) {
                                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                        xa7 xa7Var7 = (xa7) arrayList2.get(i3);
                                                                        if (xa7Var7 != null && xa7Var7.f1() == xa7Var5.f1()) {
                                                                            TLRPC.Message message12 = xa7Var7.k;
                                                                            message12.translatedToLanguage = str3;
                                                                            message12.translatedText = null;
                                                                            message12.translatedVoiceTranscription = null;
                                                                            message12.translatedPoll = xecVar3;
                                                                            if (xa7Var7.k6(false)) {
                                                                                ov7.f(afcVar.currentAccount).k(2, 0);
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
                                                if (xa7Var2.k != null && xa7Var2.f1() >= 0) {
                                                    TLRPC.Message message9 = xa7Var2.k;
                                                    if (message9.rich_message != null) {
                                                        long B03 = xa7.B0(message9);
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
                                                                vecVar = new vec();
                                                                arrayList.add(vecVar);
                                                            } else {
                                                                vecVar = (vec) arrayList.get(arrayList.size() - 1);
                                                            }
                                                            if (vecVar.b.contains(Integer.valueOf(xa7Var2.f1()))) {
                                                                return;
                                                            }
                                                            if (vecVar.b.size() + 1 >= 20) {
                                                                bm.r(vecVar.a);
                                                                bm.f3(vecVar.a);
                                                                vecVar = new vec();
                                                                arrayList.add(vecVar);
                                                            }
                                                            ffb ffbVar = vecVar.a;
                                                            if (ffbVar != null) {
                                                                bm.r(ffbVar);
                                                            }
                                                            this.y.add(Integer.valueOf(xa7Var2.f1()));
                                                            vecVar.b.add(Integer.valueOf(xa7Var2.f1()));
                                                            zf4.b("pending translation +" + xa7Var2.f1() + " rich message");
                                                            vecVar.c.add(lmcVar);
                                                            vecVar.d = m;
                                                            vec vecVar2 = vecVar;
                                                            ffb ffbVar2 = new ffb(this, B03, vecVar2, (byte) 9);
                                                            vecVar2.a = ffbVar2;
                                                            bm.g3(ffbVar2, vecVar2.e);
                                                            vecVar2.e /= 2;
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
                                                G(xa7Var2, m, new qec(this, xa7Var2, m, B0, (byte) 0));
                                                return;
                                            }
                                            return;
                                        } else {
                                            if (message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) {
                                                tL_textWithEntities = message8.translatedVoiceTranscription;
                                            } else {
                                                tL_textWithEntities = message8.translatedText;
                                            }
                                            if ((tL_textWithEntities == null && message8.translatedPoll == null) || (((xecVar = message8.translatedPoll) != null && !xec.b(xa7Var2, xecVar)) || !m.equals(xa7Var2.k.translatedToLanguage))) {
                                                ov7.f(this.currentAccount).k(ov7.P1, xa7Var2);
                                                if (xa7.n1(xa7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                                    F(xa7Var2, m, new lmc(this) {
                                                        public final afc b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3) {
                                                            byte b = r6;
                                                            long j = B0;
                                                            boolean z3 = z2;
                                                            xa7 xa7Var5 = xa7Var2;
                                                            afc afcVar = this.b;
                                                            switch (b) {
                                                                case 0:
                                                                    Integer num = (Integer) obj;
                                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                    String str2 = (String) obj3;
                                                                    if (xa7Var5.f1() != num.intValue()) {
                                                                        zf4.d("wtf, asked to translate " + xa7Var5.f1() + " rich message but got " + num + "!");
                                                                    }
                                                                    TLRPC.Message message92 = xa7Var5.k;
                                                                    message92.translatedToLanguage = str2;
                                                                    message92.translatedText = null;
                                                                    message92.translatedVoiceTranscription = null;
                                                                    message92.translatedPoll = null;
                                                                    message92.translatedRichMessage = richMessage;
                                                                    if (z3) {
                                                                        afcVar.C(xa7Var5);
                                                                    }
                                                                    afcVar.getMessagesStorage().b2(j, xa7Var5.k);
                                                                    ov7.f(afcVar.currentAccount).k(131, xa7Var5);
                                                                    ArrayList arrayList3 = (ArrayList) afcVar.n.U.f(j);
                                                                    if (arrayList3 != null) {
                                                                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                            xa7 xa7Var6 = (xa7) arrayList3.get(i2);
                                                                            if (xa7Var6 != null && xa7Var6.f1() == xa7Var5.f1()) {
                                                                                TLRPC.Message message10 = xa7Var6.k;
                                                                                message10.translatedToLanguage = str2;
                                                                                message10.translatedRichMessage = richMessage;
                                                                                if (xa7Var6.k6(false)) {
                                                                                    ov7.f(afcVar.currentAccount).k(2, 0);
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
                                                                    xec xecVar3 = (xec) obj2;
                                                                    String str3 = (String) obj3;
                                                                    if (xa7Var5.f1() != num2.intValue()) {
                                                                        zf4.d("wtf, asked to translate " + xa7Var5.f1() + " poll but got " + num2 + "!");
                                                                    }
                                                                    TLRPC.Message message11 = xa7Var5.k;
                                                                    message11.translatedToLanguage = str3;
                                                                    message11.translatedText = null;
                                                                    message11.translatedVoiceTranscription = null;
                                                                    message11.translatedPoll = xecVar3;
                                                                    if (z3) {
                                                                        afcVar.C(xa7Var5);
                                                                    }
                                                                    afcVar.getMessagesStorage().b2(j, xa7Var5.k);
                                                                    ov7.f(afcVar.currentAccount).k(131, xa7Var5);
                                                                    ArrayList arrayList22 = (ArrayList) afcVar.n.U.f(j);
                                                                    if (arrayList22 != null) {
                                                                        for (int i3 = 0; i3 < arrayList22.size(); i3++) {
                                                                            xa7 xa7Var7 = (xa7) arrayList22.get(i3);
                                                                            if (xa7Var7 != null && xa7Var7.f1() == xa7Var5.f1()) {
                                                                                TLRPC.Message message12 = xa7Var7.k;
                                                                                message12.translatedToLanguage = str3;
                                                                                message12.translatedText = null;
                                                                                message12.translatedVoiceTranscription = null;
                                                                                message12.translatedPoll = xecVar3;
                                                                                if (xa7Var7.k6(false)) {
                                                                                    ov7.f(afcVar.currentAccount).k(2, 0);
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
                                                TLRPC.Message message10 = xa7Var2.k;
                                                if ((!message10.voiceTranscriptionOpen || !message10.voiceTranscriptionFinal) && a(message10)) {
                                                    if (z2) {
                                                        C(xa7Var2);
                                                    }
                                                    ov7.f(this.currentAccount).k(ov7.O1, xa7Var2);
                                                    return;
                                                }
                                                H(xa7Var2, m, new nmc() {
                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                        Boolean bool = (Boolean) obj;
                                                        Integer num = (Integer) obj2;
                                                        TLRPC.TL_textWithEntities tL_textWithEntities3 = (TLRPC.TL_textWithEntities) obj3;
                                                        String str2 = (String) obj4;
                                                        xa7 xa7Var5 = xa7Var2;
                                                        if (xa7Var5.f1() != num.intValue()) {
                                                            zf4.d("wtf, asked to translate " + xa7Var5.f1() + " but got " + num + "!");
                                                        }
                                                        xa7Var5.k.translatedToLanguage = str2;
                                                        boolean booleanValue = bool.booleanValue();
                                                        TLRPC.Message message11 = xa7Var5.k;
                                                        if (booleanValue) {
                                                            message11.translatedVoiceTranscription = tL_textWithEntities3;
                                                        } else {
                                                            message11.translatedText = tL_textWithEntities3;
                                                        }
                                                        message11.translatedPoll = null;
                                                        afc afcVar = afc.this;
                                                        if (z2) {
                                                            afcVar.C(xa7Var5);
                                                        }
                                                        wl7 messagesStorage = afcVar.getMessagesStorage();
                                                        TLRPC.Message message12 = xa7Var5.k;
                                                        long j = B0;
                                                        messagesStorage.b2(j, message12);
                                                        ov7.f(afcVar.currentAccount).k(ov7.O1, xa7Var5);
                                                        ArrayList arrayList3 = (ArrayList) afcVar.n.U.f(j);
                                                        if (arrayList3 != null) {
                                                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                xa7 xa7Var6 = (xa7) arrayList3.get(i2);
                                                                if (xa7Var6 != null && xa7Var6.f1() == xa7Var5.f1()) {
                                                                    xa7Var6.k.translatedToLanguage = str2;
                                                                    boolean booleanValue2 = bool.booleanValue();
                                                                    TLRPC.Message message13 = xa7Var6.k;
                                                                    if (booleanValue2) {
                                                                        message13.translatedVoiceTranscription = tL_textWithEntities3;
                                                                    } else {
                                                                        message13.translatedText = tL_textWithEntities3;
                                                                    }
                                                                    message13.translatedPoll = null;
                                                                    if (xa7Var6.k6(false)) {
                                                                        ov7.f(afcVar.currentAccount).k(2, 0);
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
                                                C(xa7Var2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        xa7Var2 = xa7Var;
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
                        wec wecVar = (wec) obj;
                        bm.r(wecVar.a);
                        if (wecVar.h != -1) {
                            getConnectionsManager().cancelRequest(wecVar.h, true);
                            ArrayList arrayList2 = wecVar.b;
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
                        wec wecVar2 = (wec) obj3;
                        bm.r(wecVar2.a);
                        if (wecVar2.h != -1) {
                            getConnectionsManager().cancelRequest(wecVar2.h, true);
                            ArrayList arrayList4 = wecVar2.b;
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
                        uec uecVar = (uec) obj5;
                        bm.r(uecVar.a);
                        if (uecVar.h != -1) {
                            getConnectionsManager().cancelRequest(uecVar.h, true);
                            ArrayList arrayList6 = uecVar.b;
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
                        vec vecVar = (vec) obj7;
                        bm.r(vecVar.a);
                        if (vecVar.f != -1) {
                            getConnectionsManager().cancelRequest(vecVar.f, true);
                            ArrayList arrayList8 = vecVar.b;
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
        ij7.s1(this.currentAccount).a4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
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

    public final void k(xa7 xa7Var, kr2 kr2Var) {
        TLRPC.Message message = xa7Var.k;
        if (message != null && !TextUtils.isEmpty(message.message)) {
            if (!TextUtils.isEmpty(xa7Var.k.originalLanguage)) {
                kr2Var.a(xa7Var.k.originalLanguage);
                return;
            }
            e31 e31Var = new e31(xa7Var);
            HashSet hashSet = this.M;
            if (!hashSet.contains(e31Var)) {
                hashSet.add(e31Var);
                q2f.b(xa7Var.k.message, new fec(this, xa7Var, e31Var, kr2Var), new fec(this, xa7Var, e31Var, kr2Var), false);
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
                q2f.b(storyItem.caption, new nec(this, storyItem, obj), new nec(this, storyItem, obj), false);
            }
        }
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = qdc.C0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final void p(xa7 xa7Var) {
        TLRPC.Message message = xa7Var.k;
        if (message != null) {
            long B0 = xa7.B0(message);
            if (!v(B0)) {
                return;
            }
            TLRPC.Message message2 = xa7Var.k;
            message2.translatedToLanguage = null;
            message2.translatedText = null;
            message2.translatedVoiceTranscription = null;
            message2.translatedPoll = null;
            message2.summaryText = null;
            message2.translatedSummaryText = null;
            message2.translatedSummaryLanguage = null;
            getMessagesStorage().b2(B0, xa7Var.k);
            bm.f3(new bh2(this, xa7Var, B0, (byte) 8));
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
            bool = Boolean.valueOf(this.n.a4.getBoolean("translate_button", ij7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t(long j) {
        if (this.b.contains(Long.valueOf(j)) && v(j) && !ri3.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean u() {
        if (r() && wkc.h(this.currentAccount).p()) {
            return true;
        }
        return false;
    }

    public final boolean v(long j) {
        if (!r()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (!wkc.h(this.currentAccount).p()) {
            if (M0 == null || !M0.autotranslation) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean w(String str) {
        if (getUserConfig().p()) {
            return vm9.d0().contains(str);
        }
        try {
            return TextUtils.equals(fi6.D0().B.f, str);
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
