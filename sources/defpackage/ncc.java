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
public final class ncc extends pg0 {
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
    public final kh7 n;
    public Boolean r;
    public Boolean s;
    public final su4 w;
    public final ArrayList x;
    public final HashSet y;

    public ncc(kh7 kh7Var) {
        super(kh7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new su4(16, 0.75f, true, (byte) 4);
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
        this.n = kh7Var;
        pl.f3(new pub(this, (byte) 15), 150L);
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
        String str = ag6.D0().B.f;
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
            obj.b = dbc.A0(dbc.F0(obj.a, null, null));
            obj.c = dbc.A0(dbc.N0(obj.a, true));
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
                    compare = collator.compare(((fcc) obj2).b, ((fcc) obj3).b);
                    return compare;
                }
            });
            return arrayList;
        }
        Collections.sort(arrayList, Comparator$CC.comparing(new x00((byte) 16)));
        return arrayList;
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = Q;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(ag6.D0().B.f);
            } catch (Exception e) {
                ef4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(vk9.c0());
            } catch (Exception e3) {
                ef4.g(e3, true);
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
                            if (dbc.F0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                ef4.g(e4, true);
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
                    obj.b = dbc.A0(dbc.F0(obj.a, null, null));
                    obj.c = dbc.A0(dbc.N0(obj.a, true));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean x(e97 e97Var) {
        TLRPC.Message message;
        if (e97Var != null && (message = e97Var.k) != null && message.summary_from_language != null && !e97Var.P3() && !e97Var.G0 && !e97Var.r4()) {
            int i = e97Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(e97Var.k.message) && e97Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean y(e97 e97Var) {
        if (e97Var != null && e97Var.k != null && !e97Var.P3() && !e97Var.G0 && !e97Var.r4() && !(e97.n1(e97Var) instanceof TLRPC.TL_messageMediaWidget)) {
            int i = e97Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(e97Var.k.message) && !(e97.n1(e97Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.Message message = e97Var.k;
                    if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !e97Var.k.voiceTranscriptionFinal)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean A(defpackage.e97 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ncc.A(e97):boolean");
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

    public final void C(e97 e97Var) {
        if (e97Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(e97.B0(e97Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(e97.B0(e97Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(e97Var.f1()), e97Var);
    }

    public final void F(e97 e97Var, String str, ccc cccVar) {
        ncc nccVar;
        Throwable th;
        hcc hccVar;
        int i;
        if (e97Var != null && e97Var.f1() >= 0) {
            long B0 = e97.B0(e97Var.k);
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
                                nccVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            hccVar = new hcc();
                            arrayList.add(hccVar);
                        } else {
                            hccVar = (hcc) arrayList.get(arrayList.size() - 1);
                        }
                        if (hccVar.b.contains(Integer.valueOf(e97Var.f1()))) {
                            return;
                        }
                        TLRPC.MessageMedia n1 = e97.n1(e97Var);
                        if (!(n1 instanceof TLRPC.TL_messageMediaPoll)) {
                            return;
                        }
                        kcc a = kcc.a((TLRPC.TL_messageMediaPoll) n1);
                        kcc kccVar = e97Var.k.translatedPoll;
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
                            if (hccVar.g + i >= 25000 || hccVar.b.size() + 1 >= 20) {
                                pl.r(hccVar.a);
                                pl.e3(hccVar.a);
                                hccVar = new hcc();
                                arrayList.add(hccVar);
                            }
                            tcb tcbVar = hccVar.a;
                            if (tcbVar != null) {
                                pl.r(tcbVar);
                            }
                            this.y.add(Integer.valueOf(e97Var.f1()));
                            hccVar.b.add(Integer.valueOf(e97Var.f1()));
                            ef4.b("pending translation +" + e97Var.f1() + " poll message");
                            hccVar.c.add(new Pair(a, kccVar));
                            hccVar.d.add(cccVar);
                            hccVar.e = str;
                            hccVar.g = hccVar.g + i;
                            hcc hccVar2 = hccVar;
                            tcb tcbVar2 = new tcb(this, B0, hccVar2, (byte) 10);
                            hccVar2.a = tcbVar2;
                            pl.f3(tcbVar2, hccVar2.f);
                            hccVar2.f /= 2;
                        } catch (Throwable th3) {
                            nccVar = this;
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
                    nccVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void G(e97 e97Var, String str, fkc fkcVar) {
        int i;
        Long valueOf = Long.valueOf(e97.B0(e97Var.k));
        Integer valueOf2 = Integer.valueOf(e97Var.f1());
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
        tL_messages_summarizeText.peer = kh7.s1(this.currentAccount).j1(e97.B0(e97Var.k));
        tL_messages_summarizeText.id = e97Var.f1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = E(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new qc((byte) 0), new so1(this, hash, fkcVar, (byte) 4));
    }

    public final void H(e97 e97Var, String str, ecc eccVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        jcc jccVar;
        String str2;
        if (e97Var != null && e97Var.k != null && e97Var.f1() >= 0) {
            TLRPC.Message message = e97Var.k;
            int i = 0;
            if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long B0 = e97.B0(message);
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
            TLRPC.Message message2 = e97Var.k;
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
                    jccVar = new jcc();
                    arrayList.add(jccVar);
                } else {
                    jccVar = (jcc) arrayList.get(arrayList.size() - 1);
                }
                if (jccVar.b.contains(Integer.valueOf(e97Var.f1()))) {
                    return;
                }
                TLRPC.Message message3 = e97Var.k;
                if (z) {
                    String str4 = message3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (message3 != null && (str2 = message3.message) != null) {
                    i = str2.length();
                } else {
                    CharSequence charSequence = e97Var.z;
                    if (charSequence != null) {
                        i = charSequence.length();
                    } else {
                        CharSequence charSequence2 = e97Var.v;
                        if (charSequence2 != null) {
                            i = charSequence2.length();
                        }
                    }
                }
                if (jccVar.g + i >= 25000 || jccVar.b.size() + 1 >= 20) {
                    pl.r(jccVar.a);
                    pl.e3(jccVar.a);
                    jccVar = new jcc();
                    arrayList.add(jccVar);
                }
                jcc jccVar2 = jccVar;
                tt0 tt0Var = jccVar2.a;
                if (tt0Var != null) {
                    pl.r(tt0Var);
                }
                hashSet2.add(Integer.valueOf(e97Var.f1()));
                jccVar2.b.add(Integer.valueOf(e97Var.f1()));
                ef4.b("pending translation +" + e97Var.f1() + " message");
                jccVar2.c.add(tL_textWithEntities);
                jccVar2.d.add(eccVar);
                jccVar2.e = str;
                jccVar2.g += i;
                tt0 tt0Var2 = new tt0(this, hashMap2, B0, jccVar2, z, hashSet2, (byte) 11);
                jccVar2.a = tt0Var2;
                pl.f3(tt0Var2, jccVar2.f);
                jccVar2.f /= 2;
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
                ef4.g(e, true);
            }
        }
        kh7.s1(this.currentAccount).a4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void J(long j, String str) {
        ncc nccVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (B(j)) {
            nccVar = this;
            j2 = j;
            str2 = str;
            pl.f3(new kg2(nccVar, j2, str2, (byte) 9), 150L);
        } else {
            nccVar = this;
            j2 = j;
            str2 = str;
            synchronized (nccVar) {
                nccVar.d.put(Long.valueOf(j2), str2);
            }
        }
        nccVar.c(j2);
        synchronized (nccVar) {
            LongSparseArray longSparseArray = nccVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        rt7.f(nccVar.currentAccount).k(rt7.R1, Long.valueOf(j2), bool);
        dbc.K0(str2);
    }

    public final void K(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().j1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().Q1(N0, true);
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            Y1.translations_disabled = z;
            getMessagesStorage().m2(Y1, true);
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
            rt7.f(this.currentAccount).k(rt7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
        }
    }

    public final boolean L(long j, boolean z) {
        boolean B = B(j);
        int i = rt7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!B) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                rt7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (B) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                rt7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        I();
        return z2;
    }

    public final void M(e97 e97Var, xg8 xg8Var) {
        if (e97Var != null && e97Var.k != null) {
            u21 u21Var = new u21(e97Var);
            String C0 = dbc.C0();
            TLRPC.Message message = e97Var.k;
            if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, C0)) {
                xg8Var.run();
                return;
            }
            HashSet hashSet = this.N;
            if (hashSet.contains(u21Var)) {
                xg8Var.run();
                return;
            }
            hashSet.add(u21Var);
            TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
            tL_messages_translateText.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = e97Var.k;
            tL_textWithEntities.text = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            tL_messages_translateText.text.add(tL_textWithEntities);
            tL_messages_translateText.to_lang = E(C0);
            getConnectionsManager().sendRequest(tL_messages_translateText, new ie7(this, e97Var, C0, u21Var, xg8Var, System.currentTimeMillis(), tL_textWithEntities));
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
                rt7.f(this.currentAccount).k(rt7.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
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
                gcc gccVar = (gcc) this.w.get(e97.B0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(e97.B0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                if (gccVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                if (gccVar == null) {
                    i = 0;
                } else {
                    i = gccVar.a;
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
                sb.append(m(e97.B0(message)));
                sb.append(" translating=");
                sb.append(B(e97.B0(message)));
                Log.d("NEWSTR", sb.toString());
                if (gccVar != null && gccVar.a == message.edit_date && ((message.translatedText == null || !gccVar.c.equals(message.translatedToLanguage)) && gccVar.c.equals(m(e97.B0(message))))) {
                    message.translatedText = gccVar.d;
                    message.translatedToLanguage = gccVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = gccVar.b;
                    }
                    getMessagesStorage().a2(e97.B0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.e97 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ncc.b(e97, java.lang.String):boolean");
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
                    jcc jccVar = (jcc) obj;
                    pl.r(jccVar.a);
                    if (jccVar.h != -1) {
                        getConnectionsManager().cancelRequest(jccVar.h, true);
                        ArrayList arrayList2 = jccVar.b;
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
                    jcc jccVar2 = (jcc) obj3;
                    pl.r(jccVar2.a);
                    if (jccVar2.h != -1) {
                        getConnectionsManager().cancelRequest(jccVar2.h, true);
                        ArrayList arrayList4 = jccVar2.b;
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
                    hcc hccVar = (hcc) obj5;
                    pl.r(hccVar.a);
                    if (hccVar.h != -1) {
                        getConnectionsManager().cancelRequest(hccVar.h, true);
                        ArrayList arrayList6 = hccVar.b;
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
                    icc iccVar = (icc) obj7;
                    pl.r(iccVar.a);
                    if (iccVar.f != -1) {
                        getConnectionsManager().cancelRequest(iccVar.f, true);
                        ArrayList arrayList8 = iccVar.b;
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
        getMessagesStorage().a.b(new wbc(this, j, (byte) 1));
    }

    public final void f(e97 e97Var) {
        TLRPC.Message message;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (e97Var != null && (message = e97Var.k) != null) {
            long B0 = e97.B0(message);
            Long valueOf = Long.valueOf(B0);
            HashMap hashMap = this.c;
            mcc mccVar = (mcc) hashMap.get(valueOf);
            if (mccVar == null) {
                Long valueOf2 = Long.valueOf(B0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                mccVar = obj;
            }
            HashSet hashSet2 = mccVar.c;
            HashSet hashSet3 = mccVar.a;
            HashSet hashSet4 = mccVar.b;
            boolean z2 = true;
            if (y(e97Var) && ((str2 = e97Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!y(e97Var) || (str = e97Var.k.originalLanguage) == null || "und".equals(str) || w(e97Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(e97Var.f1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(e97Var.f1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(B0), e97Var.k.originalLanguage);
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
                    pl.f3(new wbc(this, B0, (byte) 0), 450L);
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
                rt7.f(this.currentAccount).k(rt7.R1, l2, Boolean.FALSE);
            }
        }
    }

    public final void h(e97 e97Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final e97 e97Var2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        kcc kccVar;
        icc iccVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        kcc kccVar2;
        e97 e97Var3;
        if (e97Var != null && (message = e97Var.k) != null) {
            final long B0 = e97.B0(message);
            e97 e97Var4 = null;
            r7 = null;
            r7 = null;
            String str = null;
            if (z) {
                TLRPC.Message message2 = e97Var.k;
                if (message2.summarizedOpen && message2.summaryText == null && !B(e97.B0(message2))) {
                    bcc bccVar = new bcc(this, e97Var, B0, (byte) 0);
                    B0 = B0;
                    G(e97Var, null, bccVar);
                }
            }
            if (v(B0)) {
                if (!z2 && (e97Var3 = e97Var.C) != null) {
                    h(e97Var3, z, true);
                }
                if (y(e97Var)) {
                    if (!B(B0)) {
                        TLRPC.Message message3 = e97Var.k;
                        if (message3 != null) {
                            if (!TextUtils.isEmpty(message3.message)) {
                                str = e97Var.k.message;
                            } else if (e97Var.D == 36 && !TextUtils.isEmpty(e97Var.v)) {
                                str = e97Var.v.toString();
                            }
                        }
                        if (y(e97Var) && e97Var.k != null && !TextUtils.isEmpty(str)) {
                            TLRPC.Message message4 = e97Var.k;
                            if (message4.originalLanguage != null) {
                                f(e97Var);
                                return;
                            }
                            long B02 = e97.B0(message4);
                            int hash = Objects.hash(Long.valueOf(e97.B0(e97Var.k)), Integer.valueOf(e97Var.f1()));
                            if (!t(B02) && !this.x.contains(Integer.valueOf(hash))) {
                                this.x.add(Integer.valueOf(hash));
                                Utilities.d.b(new tbc(this, str, e97Var, B02, hash, (byte) 0));
                            }
                        }
                    } else if (!z(B0)) {
                        String m = m(B0);
                        if (!z2 && e97Var.D != 36) {
                            TLRPC.Message message5 = e97Var.k;
                            if (message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) {
                                tL_textWithEntities2 = message5.translatedVoiceTranscription;
                            } else {
                                tL_textWithEntities2 = message5.translatedText;
                            }
                            if ((tL_textWithEntities2 == null && message5.translatedPoll == null) || (((kccVar2 = message5.translatedPoll) != null && !kcc.b(e97Var, kccVar2)) || !m.equals(e97Var.k.translatedToLanguage))) {
                                int f1 = e97Var.f1();
                                HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                                if (hashMap != null) {
                                    e97Var4 = (e97) hashMap.get(Integer.valueOf(f1));
                                }
                                if (e97Var4 != null) {
                                    TLRPC.Message message6 = e97Var.k;
                                    TLRPC.Message message7 = e97Var4.k;
                                    message6.translatedToLanguage = message7.translatedToLanguage;
                                    message6.translatedText = message7.translatedText;
                                    message6.translatedPoll = message7.translatedPoll;
                                    e97Var2 = e97Var4;
                                    if (!z && B(B0)) {
                                        int i = e97Var2.D;
                                        TLRPC.Message message8 = e97Var2.k;
                                        if (i == 36) {
                                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                                rt7.f(this.currentAccount).k(rt7.P1, e97Var2);
                                                akc akcVar = new akc(this) {
                                                    public final ncc b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3) {
                                                        byte b = r6;
                                                        long j = B0;
                                                        boolean z3 = z2;
                                                        e97 e97Var5 = e97Var2;
                                                        ncc nccVar = this.b;
                                                        switch (b) {
                                                            case 0:
                                                                Integer num = (Integer) obj;
                                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                String str2 = (String) obj3;
                                                                if (e97Var5.f1() != num.intValue()) {
                                                                    ef4.d("wtf, asked to translate " + e97Var5.f1() + " rich message but got " + num + "!");
                                                                }
                                                                TLRPC.Message message9 = e97Var5.k;
                                                                message9.translatedToLanguage = str2;
                                                                message9.translatedText = null;
                                                                message9.translatedVoiceTranscription = null;
                                                                message9.translatedPoll = null;
                                                                message9.translatedRichMessage = richMessage;
                                                                if (z3) {
                                                                    nccVar.C(e97Var5);
                                                                }
                                                                nccVar.getMessagesStorage().a2(j, e97Var5.k);
                                                                rt7.f(nccVar.currentAccount).k(131, e97Var5);
                                                                ArrayList arrayList = (ArrayList) nccVar.n.U.f(j);
                                                                if (arrayList != null) {
                                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                        e97 e97Var6 = (e97) arrayList.get(i2);
                                                                        if (e97Var6 != null && e97Var6.f1() == e97Var5.f1()) {
                                                                            TLRPC.Message message10 = e97Var6.k;
                                                                            message10.translatedToLanguage = str2;
                                                                            message10.translatedRichMessage = richMessage;
                                                                            if (e97Var6.h6(false)) {
                                                                                rt7.f(nccVar.currentAccount).k(2, 0);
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
                                                                kcc kccVar3 = (kcc) obj2;
                                                                String str3 = (String) obj3;
                                                                if (e97Var5.f1() != num2.intValue()) {
                                                                    ef4.d("wtf, asked to translate " + e97Var5.f1() + " poll but got " + num2 + "!");
                                                                }
                                                                TLRPC.Message message11 = e97Var5.k;
                                                                message11.translatedToLanguage = str3;
                                                                message11.translatedText = null;
                                                                message11.translatedVoiceTranscription = null;
                                                                message11.translatedPoll = kccVar3;
                                                                if (z3) {
                                                                    nccVar.C(e97Var5);
                                                                }
                                                                nccVar.getMessagesStorage().a2(j, e97Var5.k);
                                                                rt7.f(nccVar.currentAccount).k(131, e97Var5);
                                                                ArrayList arrayList2 = (ArrayList) nccVar.n.U.f(j);
                                                                if (arrayList2 != null) {
                                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                        e97 e97Var7 = (e97) arrayList2.get(i3);
                                                                        if (e97Var7 != null && e97Var7.f1() == e97Var5.f1()) {
                                                                            TLRPC.Message message12 = e97Var7.k;
                                                                            message12.translatedToLanguage = str3;
                                                                            message12.translatedText = null;
                                                                            message12.translatedVoiceTranscription = null;
                                                                            message12.translatedPoll = kccVar3;
                                                                            if (e97Var7.h6(false)) {
                                                                                rt7.f(nccVar.currentAccount).k(2, 0);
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
                                                if (e97Var2.k != null && e97Var2.f1() >= 0) {
                                                    TLRPC.Message message9 = e97Var2.k;
                                                    if (message9.rich_message != null) {
                                                        long B03 = e97.B0(message9);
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
                                                                iccVar = new icc();
                                                                arrayList.add(iccVar);
                                                            } else {
                                                                iccVar = (icc) arrayList.get(arrayList.size() - 1);
                                                            }
                                                            if (iccVar.b.contains(Integer.valueOf(e97Var2.f1()))) {
                                                                return;
                                                            }
                                                            if (iccVar.b.size() + 1 >= 20) {
                                                                pl.r(iccVar.a);
                                                                pl.e3(iccVar.a);
                                                                iccVar = new icc();
                                                                arrayList.add(iccVar);
                                                            }
                                                            tcb tcbVar = iccVar.a;
                                                            if (tcbVar != null) {
                                                                pl.r(tcbVar);
                                                            }
                                                            this.y.add(Integer.valueOf(e97Var2.f1()));
                                                            iccVar.b.add(Integer.valueOf(e97Var2.f1()));
                                                            ef4.b("pending translation +" + e97Var2.f1() + " rich message");
                                                            iccVar.c.add(akcVar);
                                                            iccVar.d = m;
                                                            icc iccVar2 = iccVar;
                                                            tcb tcbVar2 = new tcb(this, B03, iccVar2, (byte) 9);
                                                            iccVar2.a = tcbVar2;
                                                            pl.f3(tcbVar2, iccVar2.e);
                                                            iccVar2.e /= 2;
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
                                                G(e97Var2, m, new dcc(this, e97Var2, m, B0, (byte) 0));
                                                return;
                                            }
                                            return;
                                        } else {
                                            if (message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) {
                                                tL_textWithEntities = message8.translatedVoiceTranscription;
                                            } else {
                                                tL_textWithEntities = message8.translatedText;
                                            }
                                            if ((tL_textWithEntities == null && message8.translatedPoll == null) || (((kccVar = message8.translatedPoll) != null && !kcc.b(e97Var2, kccVar)) || !m.equals(e97Var2.k.translatedToLanguage))) {
                                                rt7.f(this.currentAccount).k(rt7.P1, e97Var2);
                                                if (e97.n1(e97Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                                    F(e97Var2, m, new akc(this) {
                                                        public final ncc b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3) {
                                                            byte b = r6;
                                                            long j = B0;
                                                            boolean z3 = z2;
                                                            e97 e97Var5 = e97Var2;
                                                            ncc nccVar = this.b;
                                                            switch (b) {
                                                                case 0:
                                                                    Integer num = (Integer) obj;
                                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                    String str2 = (String) obj3;
                                                                    if (e97Var5.f1() != num.intValue()) {
                                                                        ef4.d("wtf, asked to translate " + e97Var5.f1() + " rich message but got " + num + "!");
                                                                    }
                                                                    TLRPC.Message message92 = e97Var5.k;
                                                                    message92.translatedToLanguage = str2;
                                                                    message92.translatedText = null;
                                                                    message92.translatedVoiceTranscription = null;
                                                                    message92.translatedPoll = null;
                                                                    message92.translatedRichMessage = richMessage;
                                                                    if (z3) {
                                                                        nccVar.C(e97Var5);
                                                                    }
                                                                    nccVar.getMessagesStorage().a2(j, e97Var5.k);
                                                                    rt7.f(nccVar.currentAccount).k(131, e97Var5);
                                                                    ArrayList arrayList3 = (ArrayList) nccVar.n.U.f(j);
                                                                    if (arrayList3 != null) {
                                                                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                            e97 e97Var6 = (e97) arrayList3.get(i2);
                                                                            if (e97Var6 != null && e97Var6.f1() == e97Var5.f1()) {
                                                                                TLRPC.Message message10 = e97Var6.k;
                                                                                message10.translatedToLanguage = str2;
                                                                                message10.translatedRichMessage = richMessage;
                                                                                if (e97Var6.h6(false)) {
                                                                                    rt7.f(nccVar.currentAccount).k(2, 0);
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
                                                                    kcc kccVar3 = (kcc) obj2;
                                                                    String str3 = (String) obj3;
                                                                    if (e97Var5.f1() != num2.intValue()) {
                                                                        ef4.d("wtf, asked to translate " + e97Var5.f1() + " poll but got " + num2 + "!");
                                                                    }
                                                                    TLRPC.Message message11 = e97Var5.k;
                                                                    message11.translatedToLanguage = str3;
                                                                    message11.translatedText = null;
                                                                    message11.translatedVoiceTranscription = null;
                                                                    message11.translatedPoll = kccVar3;
                                                                    if (z3) {
                                                                        nccVar.C(e97Var5);
                                                                    }
                                                                    nccVar.getMessagesStorage().a2(j, e97Var5.k);
                                                                    rt7.f(nccVar.currentAccount).k(131, e97Var5);
                                                                    ArrayList arrayList22 = (ArrayList) nccVar.n.U.f(j);
                                                                    if (arrayList22 != null) {
                                                                        for (int i3 = 0; i3 < arrayList22.size(); i3++) {
                                                                            e97 e97Var7 = (e97) arrayList22.get(i3);
                                                                            if (e97Var7 != null && e97Var7.f1() == e97Var5.f1()) {
                                                                                TLRPC.Message message12 = e97Var7.k;
                                                                                message12.translatedToLanguage = str3;
                                                                                message12.translatedText = null;
                                                                                message12.translatedVoiceTranscription = null;
                                                                                message12.translatedPoll = kccVar3;
                                                                                if (e97Var7.h6(false)) {
                                                                                    rt7.f(nccVar.currentAccount).k(2, 0);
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
                                                TLRPC.Message message10 = e97Var2.k;
                                                if ((!message10.voiceTranscriptionOpen || !message10.voiceTranscriptionFinal) && a(message10)) {
                                                    if (z2) {
                                                        C(e97Var2);
                                                    }
                                                    rt7.f(this.currentAccount).k(rt7.O1, e97Var2);
                                                    return;
                                                }
                                                H(e97Var2, m, new ckc() {
                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                        Boolean bool = (Boolean) obj;
                                                        Integer num = (Integer) obj2;
                                                        TLRPC.TL_textWithEntities tL_textWithEntities3 = (TLRPC.TL_textWithEntities) obj3;
                                                        String str2 = (String) obj4;
                                                        e97 e97Var5 = e97Var2;
                                                        if (e97Var5.f1() != num.intValue()) {
                                                            ef4.d("wtf, asked to translate " + e97Var5.f1() + " but got " + num + "!");
                                                        }
                                                        e97Var5.k.translatedToLanguage = str2;
                                                        boolean booleanValue = bool.booleanValue();
                                                        TLRPC.Message message11 = e97Var5.k;
                                                        if (booleanValue) {
                                                            message11.translatedVoiceTranscription = tL_textWithEntities3;
                                                        } else {
                                                            message11.translatedText = tL_textWithEntities3;
                                                        }
                                                        message11.translatedPoll = null;
                                                        ncc nccVar = ncc.this;
                                                        if (z2) {
                                                            nccVar.C(e97Var5);
                                                        }
                                                        ak7 messagesStorage = nccVar.getMessagesStorage();
                                                        TLRPC.Message message12 = e97Var5.k;
                                                        long j = B0;
                                                        messagesStorage.a2(j, message12);
                                                        rt7.f(nccVar.currentAccount).k(rt7.O1, e97Var5);
                                                        ArrayList arrayList3 = (ArrayList) nccVar.n.U.f(j);
                                                        if (arrayList3 != null) {
                                                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                e97 e97Var6 = (e97) arrayList3.get(i2);
                                                                if (e97Var6 != null && e97Var6.f1() == e97Var5.f1()) {
                                                                    e97Var6.k.translatedToLanguage = str2;
                                                                    boolean booleanValue2 = bool.booleanValue();
                                                                    TLRPC.Message message13 = e97Var6.k;
                                                                    if (booleanValue2) {
                                                                        message13.translatedVoiceTranscription = tL_textWithEntities3;
                                                                    } else {
                                                                        message13.translatedText = tL_textWithEntities3;
                                                                    }
                                                                    message13.translatedPoll = null;
                                                                    if (e97Var6.h6(false)) {
                                                                        rt7.f(nccVar.currentAccount).k(2, 0);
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
                                                C(e97Var2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        e97Var2 = e97Var;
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
                        jcc jccVar = (jcc) obj;
                        pl.r(jccVar.a);
                        if (jccVar.h != -1) {
                            getConnectionsManager().cancelRequest(jccVar.h, true);
                            ArrayList arrayList2 = jccVar.b;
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
                        jcc jccVar2 = (jcc) obj3;
                        pl.r(jccVar2.a);
                        if (jccVar2.h != -1) {
                            getConnectionsManager().cancelRequest(jccVar2.h, true);
                            ArrayList arrayList4 = jccVar2.b;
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
                        hcc hccVar = (hcc) obj5;
                        pl.r(hccVar.a);
                        if (hccVar.h != -1) {
                            getConnectionsManager().cancelRequest(hccVar.h, true);
                            ArrayList arrayList6 = hccVar.b;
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
                        icc iccVar = (icc) obj7;
                        pl.r(iccVar.a);
                        if (iccVar.f != -1) {
                            getConnectionsManager().cancelRequest(iccVar.f, true);
                            ArrayList arrayList8 = iccVar.b;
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
        kh7.s1(this.currentAccount).a4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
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

    public final void k(e97 e97Var, qq2 qq2Var) {
        TLRPC.Message message = e97Var.k;
        if (message != null && !TextUtils.isEmpty(message.message)) {
            if (!TextUtils.isEmpty(e97Var.k.originalLanguage)) {
                qq2Var.a(e97Var.k.originalLanguage);
                return;
            }
            u21 u21Var = new u21(e97Var);
            HashSet hashSet = this.M;
            if (!hashSet.contains(u21Var)) {
                hashSet.add(u21Var);
                a0f.b(e97Var.k.message, new sbc(this, e97Var, u21Var, qq2Var), new sbc(this, e97Var, u21Var, qq2Var), false);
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
                a0f.b(storyItem.caption, new acc(this, storyItem, obj), new acc(this, storyItem, obj), false);
            }
        }
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = dbc.C0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final void p(e97 e97Var) {
        TLRPC.Message message = e97Var.k;
        if (message != null) {
            long B0 = e97.B0(message);
            if (!v(B0)) {
                return;
            }
            TLRPC.Message message2 = e97Var.k;
            message2.translatedToLanguage = null;
            message2.translatedText = null;
            message2.translatedVoiceTranscription = null;
            message2.translatedPoll = null;
            message2.summaryText = null;
            message2.translatedSummaryText = null;
            message2.translatedSummaryLanguage = null;
            getMessagesStorage().a2(B0, e97Var.k);
            pl.e3(new kg2(this, e97Var, B0, (byte) 8));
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
            bool = Boolean.valueOf(this.n.a4.getBoolean("translate_button", kh7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t(long j) {
        if (this.b.contains(Long.valueOf(j)) && v(j) && !uh3.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean u() {
        if (r() && nic.h(this.currentAccount).p()) {
            return true;
        }
        return false;
    }

    public final boolean v(long j) {
        if (!r()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (!nic.h(this.currentAccount).p()) {
            if (M0 == null || !M0.autotranslation) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean w(String str) {
        if (getUserConfig().p()) {
            return vk9.c0().contains(str);
        }
        try {
            return TextUtils.equals(ag6.D0().B.f, str);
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
