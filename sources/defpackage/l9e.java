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
import j$.util.DesugarCollections;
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
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class l9e extends ii0 {
    public static final List S = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List T = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet U = null;
    public final HashSet H;
    public final HashSet I;
    public final HashMap J;
    public final HashMap K;
    public final HashSet L;
    public final HashMap M;
    public final HashMap N;
    public final HashSet O;
    public final HashSet P;
    public final HashSet Q;
    public final HashSet R;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final kq7 n;
    public Boolean r;
    public Boolean s;
    public final t05 w;
    public final Set x;
    public final ArrayList y;

    public l9e(kq7 kq7Var) {
        super(kq7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new t05(16, 0.75f, true, (byte) 4);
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
        this.P = new HashSet();
        this.Q = new HashSet();
        this.R = new HashSet();
        this.n = kq7Var;
        an.i3(new g8e(this, (byte) 2), 150L);
    }

    public static String F(String str) {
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
        String str = qo6.D0().B.f;
        if (str != null) {
            return str.split("_")[0];
        }
        return str;
    }

    public static ArrayList n() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = T;
            if (i >= list.size()) {
                break;
            }
            ?? obj = new Object();
            String str = (String) list.get(i);
            obj.a = str;
            if ("no".equals(str)) {
                obj.a = "nb";
            }
            obj.b = a8e.B0(a8e.G0(obj.a, null, null));
            obj.c = a8e.B0(a8e.O0(obj.a, true));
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
                    compare = collator.compare(((d9e) obj2).b, ((d9e) obj3).b);
                    return compare;
                }
            });
            return arrayList;
        }
        Collections.sort(arrayList, Comparator$CC.comparing(new k20((byte) 16)));
        return arrayList;
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = U;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(qo6.D0().B.f);
            } catch (Exception e) {
                mk4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(mv9.k0());
            } catch (Exception e3) {
                mk4.g(e3, true);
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
                            if (a8e.G0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                mk4.g(e4, true);
            }
            U = linkedHashSet2;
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
                    obj.b = a8e.B0(a8e.G0(obj.a, null, null));
                    obj.c = a8e.B0(a8e.O0(obj.a, true));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean y(vh7 vh7Var) {
        TLRPC.Message message = vh7Var.k;
        if (message != null && message.summary_from_language != null && !vh7Var.a4() && !vh7Var.G0 && !vh7Var.C4()) {
            int i = vh7Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(vh7Var.k.message) && vh7Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean z(vh7 vh7Var) {
        if (vh7Var != null && vh7Var.k != null && !vh7Var.a4() && !vh7Var.G0 && !vh7Var.C4() && !(vh7.q1(vh7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            int i = vh7Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(vh7Var.k.message) && !(vh7.q1(vh7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.Message message = vh7Var.k;
                    if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !vh7Var.k.voiceTranscriptionFinal)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean A(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        TLRPC.ChatFull P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            return P0.translations_disabled;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(j);
        if (c2 != null) {
            return c2.translations_disabled;
        }
        return false;
    }

    public final boolean B(defpackage.vh7 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9e.B(vh7):boolean");
    }

    public final boolean C(long j) {
        if (w(j)) {
            if (((Boolean) this.a.get(j, Boolean.valueOf(r(j)))).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void D(vh7 vh7Var) {
        if (vh7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(vh7.E0(vh7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(vh7.E0(vh7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(vh7Var.i1()), vh7Var);
    }

    public final void G(vh7 vh7Var, String str, a9e a9eVar) {
        l9e l9eVar;
        Throwable th;
        f9e f9eVar;
        int i;
        if (vh7Var != null && vh7Var.i1() >= 0) {
            long E0 = vh7.E0(vh7Var.k);
            synchronized (this) {
                try {
                    try {
                        ArrayList arrayList = (ArrayList) this.M.get(Long.valueOf(E0));
                        if (arrayList == null) {
                            try {
                                HashMap hashMap = this.M;
                                Long valueOf = Long.valueOf(E0);
                                ArrayList arrayList2 = new ArrayList();
                                hashMap.put(valueOf, arrayList2);
                                arrayList = arrayList2;
                            } catch (Throwable th2) {
                                th = th2;
                                l9eVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            f9eVar = new f9e();
                            arrayList.add(f9eVar);
                        } else {
                            f9eVar = (f9e) arrayList.get(arrayList.size() - 1);
                        }
                        if (f9eVar.b.contains(Integer.valueOf(vh7Var.i1()))) {
                            return;
                        }
                        TLRPC.MessageMedia q1 = vh7.q1(vh7Var);
                        if (!(q1 instanceof TLRPC.TL_messageMediaPoll)) {
                            return;
                        }
                        i9e a = i9e.a((TLRPC.TL_messageMediaPoll) q1);
                        i9e i9eVar = vh7Var.k.translatedPoll;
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
                            if (f9eVar.g + i >= 25000 || f9eVar.b.size() + 1 >= 20) {
                                an.r(f9eVar.a);
                                an.h3(f9eVar.a);
                                f9eVar = new f9e();
                                arrayList.add(f9eVar);
                            }
                            nya nyaVar = f9eVar.a;
                            if (nyaVar != null) {
                                an.r(nyaVar);
                            }
                            this.H.add(Integer.valueOf(vh7Var.i1()));
                            f9eVar.b.add(Integer.valueOf(vh7Var.i1()));
                            mk4.b("pending translation +" + vh7Var.i1() + " poll message");
                            f9eVar.c.add(new Pair(a, i9eVar));
                            f9eVar.d.add(a9eVar);
                            f9eVar.e = str;
                            f9eVar.g = f9eVar.g + i;
                            f9e f9eVar2 = f9eVar;
                            nya nyaVar2 = new nya(this, E0, f9eVar2, (byte) 15);
                            f9eVar2.a = nyaVar2;
                            an.i3(nyaVar2, f9eVar2.f);
                            f9eVar2.f /= 2;
                        } catch (Throwable th3) {
                            l9eVar = this;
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
                    l9eVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void H(vh7 vh7Var, String str, qhe qheVar) {
        int i;
        Long valueOf = Long.valueOf(vh7.E0(vh7Var.k));
        Integer valueOf2 = Integer.valueOf(vh7Var.i1());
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
        tLMethod.peer = kq7.w1(this.currentAccount).n1(vh7.E0(vh7Var.k));
        tLMethod.id = vh7Var.i1();
        if (str != null) {
            tLMethod.to_lang = F(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod, new oc((byte) 0), new hq1(this, hash, qheVar, (byte) 4));
    }

    public final void I(vh7 vh7Var, String str, c9e c9eVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        h9e h9eVar;
        String str2;
        if (vh7Var != null && vh7Var.k != null && vh7Var.i1() >= 0) {
            TLRPC.Message message = vh7Var.k;
            int i = 0;
            if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long E0 = vh7.E0(message);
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
            TLRPC.Message message2 = vh7Var.k;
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
                ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(E0));
                if (arrayList == null) {
                    Long valueOf = Long.valueOf(E0);
                    ArrayList arrayList2 = new ArrayList();
                    hashMap2.put(valueOf, arrayList2);
                    arrayList = arrayList2;
                }
                if (arrayList.isEmpty()) {
                    h9eVar = new h9e();
                    arrayList.add(h9eVar);
                } else {
                    h9eVar = (h9e) arrayList.get(arrayList.size() - 1);
                }
                if (h9eVar.b.contains(Integer.valueOf(vh7Var.i1()))) {
                    return;
                }
                TLRPC.Message message3 = vh7Var.k;
                if (z) {
                    String str4 = message3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (message3 != null && (str2 = message3.message) != null) {
                    i = str2.length();
                } else {
                    CharSequence charSequence = vh7Var.z;
                    if (charSequence != null) {
                        i = charSequence.length();
                    } else {
                        CharSequence charSequence2 = vh7Var.v;
                        if (charSequence2 != null) {
                            i = charSequence2.length();
                        }
                    }
                }
                if (h9eVar.g + i >= 25000 || h9eVar.b.size() + 1 >= 20) {
                    an.r(h9eVar.a);
                    an.h3(h9eVar.a);
                    h9eVar = new h9e();
                    arrayList.add(h9eVar);
                }
                h9e h9eVar2 = h9eVar;
                mv0 mv0Var = h9eVar2.a;
                if (mv0Var != null) {
                    an.r(mv0Var);
                }
                hashSet2.add(Integer.valueOf(vh7Var.i1()));
                h9eVar2.b.add(Integer.valueOf(vh7Var.i1()));
                mk4.b("pending translation +" + vh7Var.i1() + " message");
                h9eVar2.c.add(tL_textWithEntities);
                h9eVar2.d.add(c9eVar);
                h9eVar2.e = str;
                h9eVar2.g += i;
                mv0 mv0Var2 = new mv0(this, hashMap2, E0, h9eVar2, z, hashSet2, (byte) 11);
                h9eVar2.a = mv0Var2;
                an.i3(mv0Var2, h9eVar2.f);
                h9eVar2.f /= 2;
            }
        }
    }

    public final void J() {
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
                mk4.g(e, true);
            }
        }
        kq7.w1(this.currentAccount).d4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void K(long j, String str) {
        l9e l9eVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (C(j)) {
            l9eVar = this;
            j2 = j;
            str2 = str;
            an.i3(new zi2(l9eVar, j2, str2, (byte) 9), 150L);
        } else {
            l9eVar = this;
            j2 = j;
            str2 = str;
            synchronized (l9eVar) {
                l9eVar.d.put(Long.valueOf(j2), str2);
            }
        }
        l9eVar.c(j2);
        synchronized (l9eVar) {
            LongSparseArray longSparseArray = l9eVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        e38.f(l9eVar.currentAccount).k(e38.R1, Long.valueOf(j2), bool);
        a8e.L0(str2);
    }

    public final void L(long j, boolean z, boolean z2) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(j);
        tLMethod.disabled = z;
        getConnectionsManager().sendRequest(tLMethod, null);
        TLRPC.ChatFull P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            P0.translations_disabled = z;
            getMessagesStorage().T1(P0, true);
        }
        TLRPC.UserFull c2 = getMessagesController().c2(j);
        if (c2 != null) {
            c2.translations_disabled = z;
            getMessagesStorage().q2(c2, true);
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
        J();
        if (!z2) {
            e38.f(this.currentAccount).k(e38.R1, Long.valueOf(j), Boolean.valueOf(C(j)));
        }
    }

    public final boolean M(long j, boolean z) {
        boolean C = C(j);
        int i = e38.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!C) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                e38.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (C) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                e38.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        J();
        return z2;
    }

    public final void N(vh7 vh7Var, gr8 gr8Var) {
        if (vh7Var != null && vh7Var.k != null) {
            q41 q41Var = new q41(vh7Var);
            String D0 = a8e.D0();
            TLRPC.Message message = vh7Var.k;
            if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, D0)) {
                gr8Var.run();
                return;
            }
            HashSet hashSet = this.R;
            if (hashSet.contains(q41Var)) {
                gr8Var.run();
                return;
            }
            hashSet.add(q41Var);
            ecd ecdVar = new ecd();
            ecdVar.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = vh7Var.k;
            tL_textWithEntities.text = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            ecdVar.text.add(tL_textWithEntities);
            ecdVar.to_lang = F(D0);
            getConnectionsManager().sendRequest(ecdVar, new fn7(this, vh7Var, D0, q41Var, gr8Var, System.currentTimeMillis(), tL_textWithEntities));
        }
    }

    public final void O(long j) {
        boolean z;
        if (w(j) && u(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                z = P0.translations_disabled;
            } else {
                TLRPC.UserFull c2 = getMessagesController().c2(j);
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
                J();
                e38.f(this.currentAccount).k(e38.R1, Long.valueOf(j), Boolean.valueOf(C(j)));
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
                e9e e9eVar = (e9e) this.w.get(vh7.E0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(vh7.E0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                if (e9eVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                if (e9eVar == null) {
                    i = 0;
                } else {
                    i = e9eVar.a;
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
                sb.append(m(vh7.E0(message)));
                sb.append(" translating=");
                sb.append(C(vh7.E0(message)));
                Log.d("NEWSTR", sb.toString());
                if (e9eVar != null && e9eVar.a == message.edit_date && ((message.translatedText == null || !e9eVar.c.equals(message.translatedToLanguage)) && e9eVar.c.equals(m(vh7.E0(message))))) {
                    message.translatedText = e9eVar.d;
                    message.translatedToLanguage = e9eVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = e9eVar.b;
                    }
                    getMessagesStorage().d2(vh7.E0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.vh7 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9e.b(vh7, java.lang.String):boolean");
    }

    public final void c(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    h9e h9eVar = (h9e) obj;
                    an.r(h9eVar.a);
                    if (h9eVar.h != -1) {
                        getConnectionsManager().cancelRequest(h9eVar.h, true);
                        ArrayList arrayList2 = h9eVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.H.remove((Integer) obj2);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.K.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    h9e h9eVar2 = (h9e) obj3;
                    an.r(h9eVar2.a);
                    if (h9eVar2.h != -1) {
                        getConnectionsManager().cancelRequest(h9eVar2.h, true);
                        ArrayList arrayList4 = h9eVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.I.remove((Integer) obj4);
                        }
                    }
                }
                this.K.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.M.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    f9e f9eVar = (f9e) obj5;
                    an.r(f9eVar.a);
                    if (f9eVar.h != -1) {
                        getConnectionsManager().cancelRequest(f9eVar.h, true);
                        ArrayList arrayList6 = f9eVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.H.remove((Integer) obj6);
                        }
                    }
                }
                this.M.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.N.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    g9e g9eVar = (g9e) obj7;
                    an.r(g9eVar.a);
                    if (g9eVar.f != -1) {
                        getConnectionsManager().cancelRequest(g9eVar.f, true);
                        ArrayList arrayList8 = g9eVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.H.remove((Integer) obj8);
                        }
                    }
                }
                this.N.remove(Long.valueOf(j));
            }
        }
    }

    public final void d(long j) {
        if (w(j)) {
            e(j);
        }
    }

    public final void e(long j) {
        if (!((Boolean) this.a.get(j, Boolean.valueOf(r(j)))).booleanValue()) {
            return;
        }
        getMessagesStorage().a.b(new u8e(this, j, (byte) 1));
    }

    public final void f(vh7 vh7Var) {
        TLRPC.Message message;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (vh7Var != null && (message = vh7Var.k) != null) {
            long E0 = vh7.E0(message);
            Long valueOf = Long.valueOf(E0);
            HashMap hashMap = this.c;
            k9e k9eVar = (k9e) hashMap.get(valueOf);
            if (k9eVar == null) {
                Long valueOf2 = Long.valueOf(E0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                k9eVar = obj;
            }
            HashSet hashSet2 = k9eVar.c;
            HashSet hashSet3 = k9eVar.a;
            HashSet hashSet4 = k9eVar.b;
            boolean z2 = true;
            if (z(vh7Var) && ((str2 = vh7Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!z(vh7Var) || (str = vh7Var.k.originalLanguage) == null || "und".equals(str) || x(vh7Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(vh7Var.i1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(vh7Var.i1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(E0), vh7Var.k.originalLanguage);
            }
            int size2 = hashSet3.size();
            int size3 = hashSet4.size();
            int size4 = size2 + size3 + hashSet2.size();
            boolean r = r(E0);
            if (r) {
                i = 2;
            } else {
                i = 6;
            }
            if (size4 >= i) {
                if (r) {
                    if (size2 < 2.0f) {
                        return;
                    }
                } else if (size2 / (size2 + size) < 0.6f) {
                    return;
                }
                float f2 = size3 / size4;
                if (r) {
                    f = 0.8f;
                } else {
                    f = 0.65f;
                }
                if (f2 < f) {
                    this.b.add(Long.valueOf(E0));
                    hashMap.remove(Long.valueOf(E0));
                    an.i3(new u8e(this, E0, (byte) 0), 450L);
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
                if (str != null && x(str)) {
                    c(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            J();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                e38.f(this.currentAccount).k(e38.R1, l2, Boolean.FALSE);
            }
        }
    }

    public final void h(vh7 vh7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final vh7 vh7Var2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        i9e i9eVar;
        g9e g9eVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        i9e i9eVar2;
        vh7 vh7Var3;
        if (vh7Var != null && (message = vh7Var.k) != null) {
            final long E0 = vh7.E0(message);
            vh7 vh7Var4 = null;
            r7 = null;
            r7 = null;
            String str = null;
            if (z) {
                TLRPC.Message message2 = vh7Var.k;
                if (message2.summarizedOpen && message2.summaryText == null && !C(vh7.E0(message2))) {
                    z8e z8eVar = new z8e(this, vh7Var, E0, (byte) 0);
                    E0 = E0;
                    H(vh7Var, null, z8eVar);
                }
            }
            if (w(E0)) {
                if (!z2 && (vh7Var3 = vh7Var.C) != null) {
                    h(vh7Var3, z, true);
                }
                if (z(vh7Var)) {
                    if (!C(E0)) {
                        TLRPC.Message message3 = vh7Var.k;
                        if (message3 != null) {
                            if (!TextUtils.isEmpty(message3.message)) {
                                str = vh7Var.k.message;
                            } else if (vh7Var.D == 36 && !TextUtils.isEmpty(vh7Var.v)) {
                                str = vh7Var.v.toString();
                            }
                        }
                        if (z(vh7Var) && vh7Var.k != null && !TextUtils.isEmpty(str)) {
                            TLRPC.Message message4 = vh7Var.k;
                            if (message4.originalLanguage != null) {
                                f(vh7Var);
                                return;
                            }
                            long E02 = vh7.E0(message4);
                            int hash = Objects.hash(Long.valueOf(vh7.E0(vh7Var.k)), Integer.valueOf(vh7Var.i1()));
                            if (!u(E02) && !this.y.contains(Integer.valueOf(hash))) {
                                this.y.add(Integer.valueOf(hash));
                                Utilities.d.b(new r8e(this, str, vh7Var, E02, hash, (byte) 0));
                            }
                        }
                    } else if (!A(E0)) {
                        String m = m(E0);
                        if (!z2 && vh7Var.D != 36) {
                            TLRPC.Message message5 = vh7Var.k;
                            if (message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) {
                                tL_textWithEntities2 = message5.translatedVoiceTranscription;
                            } else {
                                tL_textWithEntities2 = message5.translatedText;
                            }
                            if ((tL_textWithEntities2 == null && message5.translatedPoll == null) || (((i9eVar2 = message5.translatedPoll) != null && !i9e.b(vh7Var, i9eVar2)) || !m.equals(vh7Var.k.translatedToLanguage))) {
                                int i1 = vh7Var.i1();
                                HashMap hashMap = (HashMap) this.f.get(Long.valueOf(E0));
                                if (hashMap != null) {
                                    vh7Var4 = (vh7) hashMap.get(Integer.valueOf(i1));
                                }
                                if (vh7Var4 != null) {
                                    TLRPC.Message message6 = vh7Var.k;
                                    TLRPC.Message message7 = vh7Var4.k;
                                    message6.translatedToLanguage = message7.translatedToLanguage;
                                    message6.translatedText = message7.translatedText;
                                    message6.translatedPoll = message7.translatedPoll;
                                    vh7Var2 = vh7Var4;
                                    if (!z && C(E0)) {
                                        int i = vh7Var2.D;
                                        TLRPC.Message message8 = vh7Var2.k;
                                        if (i == 36) {
                                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                                e38.f(this.currentAccount).k(e38.P1, vh7Var2);
                                                lhe lheVar = new lhe(this) {
                                                    public final l9e b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3) {
                                                        byte b = r6;
                                                        long j = E0;
                                                        boolean z3 = z2;
                                                        vh7 vh7Var5 = vh7Var2;
                                                        l9e l9eVar = this.b;
                                                        switch (b) {
                                                            case 0:
                                                                Integer num = (Integer) obj;
                                                                r7c r7cVar = (r7c) obj2;
                                                                String str2 = (String) obj3;
                                                                if (vh7Var5.i1() != num.intValue()) {
                                                                    mk4.d("wtf, asked to translate " + vh7Var5.i1() + " rich message but got " + num + "!");
                                                                }
                                                                TLRPC.Message message9 = vh7Var5.k;
                                                                message9.translatedToLanguage = str2;
                                                                message9.translatedText = null;
                                                                message9.translatedVoiceTranscription = null;
                                                                message9.translatedPoll = null;
                                                                message9.translatedRichMessage = r7cVar;
                                                                if (z3) {
                                                                    l9eVar.D(vh7Var5);
                                                                }
                                                                l9eVar.getMessagesStorage().d2(j, vh7Var5.k);
                                                                e38.f(l9eVar.currentAccount).k(131, vh7Var5);
                                                                ArrayList arrayList = (ArrayList) l9eVar.n.X.f(j);
                                                                if (arrayList != null) {
                                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                        vh7 vh7Var6 = (vh7) arrayList.get(i2);
                                                                        if (vh7Var6 != null && vh7Var6.i1() == vh7Var5.i1()) {
                                                                            TLRPC.Message message10 = vh7Var6.k;
                                                                            message10.translatedToLanguage = str2;
                                                                            message10.translatedRichMessage = r7cVar;
                                                                            if (vh7Var6.u6(false)) {
                                                                                e38.f(l9eVar.currentAccount).k(2, 0);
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
                                                                i9e i9eVar3 = (i9e) obj2;
                                                                String str3 = (String) obj3;
                                                                if (vh7Var5.i1() != num2.intValue()) {
                                                                    mk4.d("wtf, asked to translate " + vh7Var5.i1() + " poll but got " + num2 + "!");
                                                                }
                                                                TLRPC.Message message11 = vh7Var5.k;
                                                                message11.translatedToLanguage = str3;
                                                                message11.translatedText = null;
                                                                message11.translatedVoiceTranscription = null;
                                                                message11.translatedPoll = i9eVar3;
                                                                if (z3) {
                                                                    l9eVar.D(vh7Var5);
                                                                }
                                                                l9eVar.getMessagesStorage().d2(j, vh7Var5.k);
                                                                e38.f(l9eVar.currentAccount).k(131, vh7Var5);
                                                                ArrayList arrayList2 = (ArrayList) l9eVar.n.X.f(j);
                                                                if (arrayList2 != null) {
                                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                        vh7 vh7Var7 = (vh7) arrayList2.get(i3);
                                                                        if (vh7Var7 != null && vh7Var7.i1() == vh7Var5.i1()) {
                                                                            TLRPC.Message message12 = vh7Var7.k;
                                                                            message12.translatedToLanguage = str3;
                                                                            message12.translatedText = null;
                                                                            message12.translatedVoiceTranscription = null;
                                                                            message12.translatedPoll = i9eVar3;
                                                                            if (vh7Var7.u6(false)) {
                                                                                e38.f(l9eVar.currentAccount).k(2, 0);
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
                                                if (vh7Var2.k != null && vh7Var2.i1() >= 0) {
                                                    TLRPC.Message message9 = vh7Var2.k;
                                                    if (message9.rich_message != null) {
                                                        long E03 = vh7.E0(message9);
                                                        synchronized (this) {
                                                            ArrayList arrayList = (ArrayList) this.N.get(Long.valueOf(E03));
                                                            if (arrayList == null) {
                                                                HashMap hashMap2 = this.N;
                                                                Long valueOf = Long.valueOf(E03);
                                                                ArrayList arrayList2 = new ArrayList();
                                                                hashMap2.put(valueOf, arrayList2);
                                                                arrayList = arrayList2;
                                                            }
                                                            if (arrayList.isEmpty()) {
                                                                g9eVar = new g9e();
                                                                arrayList.add(g9eVar);
                                                            } else {
                                                                g9eVar = (g9e) arrayList.get(arrayList.size() - 1);
                                                            }
                                                            if (g9eVar.b.contains(Integer.valueOf(vh7Var2.i1()))) {
                                                                return;
                                                            }
                                                            if (g9eVar.b.size() + 1 >= 20) {
                                                                an.r(g9eVar.a);
                                                                an.h3(g9eVar.a);
                                                                g9eVar = new g9e();
                                                                arrayList.add(g9eVar);
                                                            }
                                                            nya nyaVar = g9eVar.a;
                                                            if (nyaVar != null) {
                                                                an.r(nyaVar);
                                                            }
                                                            this.H.add(Integer.valueOf(vh7Var2.i1()));
                                                            g9eVar.b.add(Integer.valueOf(vh7Var2.i1()));
                                                            mk4.b("pending translation +" + vh7Var2.i1() + " rich message");
                                                            g9eVar.c.add(lheVar);
                                                            g9eVar.d = m;
                                                            g9e g9eVar2 = g9eVar;
                                                            nya nyaVar2 = new nya(this, E03, g9eVar2, (byte) 14);
                                                            g9eVar2.a = nyaVar2;
                                                            an.i3(nyaVar2, g9eVar2.e);
                                                            g9eVar2.e /= 2;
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
                                                H(vh7Var2, m, new b9e(this, vh7Var2, m, E0, (byte) 0));
                                                return;
                                            }
                                            return;
                                        } else {
                                            if (message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) {
                                                tL_textWithEntities = message8.translatedVoiceTranscription;
                                            } else {
                                                tL_textWithEntities = message8.translatedText;
                                            }
                                            if ((tL_textWithEntities == null && message8.translatedPoll == null) || (((i9eVar = message8.translatedPoll) != null && !i9e.b(vh7Var2, i9eVar)) || !m.equals(vh7Var2.k.translatedToLanguage))) {
                                                e38.f(this.currentAccount).k(e38.P1, vh7Var2);
                                                if (vh7.q1(vh7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                                    G(vh7Var2, m, new lhe(this) {
                                                        public final l9e b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3) {
                                                            byte b = r6;
                                                            long j = E0;
                                                            boolean z3 = z2;
                                                            vh7 vh7Var5 = vh7Var2;
                                                            l9e l9eVar = this.b;
                                                            switch (b) {
                                                                case 0:
                                                                    Integer num = (Integer) obj;
                                                                    r7c r7cVar = (r7c) obj2;
                                                                    String str2 = (String) obj3;
                                                                    if (vh7Var5.i1() != num.intValue()) {
                                                                        mk4.d("wtf, asked to translate " + vh7Var5.i1() + " rich message but got " + num + "!");
                                                                    }
                                                                    TLRPC.Message message92 = vh7Var5.k;
                                                                    message92.translatedToLanguage = str2;
                                                                    message92.translatedText = null;
                                                                    message92.translatedVoiceTranscription = null;
                                                                    message92.translatedPoll = null;
                                                                    message92.translatedRichMessage = r7cVar;
                                                                    if (z3) {
                                                                        l9eVar.D(vh7Var5);
                                                                    }
                                                                    l9eVar.getMessagesStorage().d2(j, vh7Var5.k);
                                                                    e38.f(l9eVar.currentAccount).k(131, vh7Var5);
                                                                    ArrayList arrayList3 = (ArrayList) l9eVar.n.X.f(j);
                                                                    if (arrayList3 != null) {
                                                                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                            vh7 vh7Var6 = (vh7) arrayList3.get(i2);
                                                                            if (vh7Var6 != null && vh7Var6.i1() == vh7Var5.i1()) {
                                                                                TLRPC.Message message10 = vh7Var6.k;
                                                                                message10.translatedToLanguage = str2;
                                                                                message10.translatedRichMessage = r7cVar;
                                                                                if (vh7Var6.u6(false)) {
                                                                                    e38.f(l9eVar.currentAccount).k(2, 0);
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
                                                                    i9e i9eVar3 = (i9e) obj2;
                                                                    String str3 = (String) obj3;
                                                                    if (vh7Var5.i1() != num2.intValue()) {
                                                                        mk4.d("wtf, asked to translate " + vh7Var5.i1() + " poll but got " + num2 + "!");
                                                                    }
                                                                    TLRPC.Message message11 = vh7Var5.k;
                                                                    message11.translatedToLanguage = str3;
                                                                    message11.translatedText = null;
                                                                    message11.translatedVoiceTranscription = null;
                                                                    message11.translatedPoll = i9eVar3;
                                                                    if (z3) {
                                                                        l9eVar.D(vh7Var5);
                                                                    }
                                                                    l9eVar.getMessagesStorage().d2(j, vh7Var5.k);
                                                                    e38.f(l9eVar.currentAccount).k(131, vh7Var5);
                                                                    ArrayList arrayList22 = (ArrayList) l9eVar.n.X.f(j);
                                                                    if (arrayList22 != null) {
                                                                        for (int i3 = 0; i3 < arrayList22.size(); i3++) {
                                                                            vh7 vh7Var7 = (vh7) arrayList22.get(i3);
                                                                            if (vh7Var7 != null && vh7Var7.i1() == vh7Var5.i1()) {
                                                                                TLRPC.Message message12 = vh7Var7.k;
                                                                                message12.translatedToLanguage = str3;
                                                                                message12.translatedText = null;
                                                                                message12.translatedVoiceTranscription = null;
                                                                                message12.translatedPoll = i9eVar3;
                                                                                if (vh7Var7.u6(false)) {
                                                                                    e38.f(l9eVar.currentAccount).k(2, 0);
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
                                                TLRPC.Message message10 = vh7Var2.k;
                                                if ((!message10.voiceTranscriptionOpen || !message10.voiceTranscriptionFinal) && a(message10)) {
                                                    if (z2) {
                                                        D(vh7Var2);
                                                    }
                                                    e38.f(this.currentAccount).k(e38.O1, vh7Var2);
                                                    return;
                                                }
                                                I(vh7Var2, m, new nhe() {
                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                        Boolean bool = (Boolean) obj;
                                                        Integer num = (Integer) obj2;
                                                        TLRPC.TL_textWithEntities tL_textWithEntities3 = (TLRPC.TL_textWithEntities) obj3;
                                                        String str2 = (String) obj4;
                                                        vh7 vh7Var5 = vh7Var2;
                                                        if (vh7Var5.i1() != num.intValue()) {
                                                            mk4.d("wtf, asked to translate " + vh7Var5.i1() + " but got " + num + "!");
                                                        }
                                                        vh7Var5.k.translatedToLanguage = str2;
                                                        boolean booleanValue = bool.booleanValue();
                                                        TLRPC.Message message11 = vh7Var5.k;
                                                        if (booleanValue) {
                                                            message11.translatedVoiceTranscription = tL_textWithEntities3;
                                                        } else {
                                                            message11.translatedText = tL_textWithEntities3;
                                                        }
                                                        message11.translatedPoll = null;
                                                        l9e l9eVar = l9e.this;
                                                        if (z2) {
                                                            l9eVar.D(vh7Var5);
                                                        }
                                                        at7 messagesStorage = l9eVar.getMessagesStorage();
                                                        TLRPC.Message message12 = vh7Var5.k;
                                                        long j = E0;
                                                        messagesStorage.d2(j, message12);
                                                        e38.f(l9eVar.currentAccount).k(e38.O1, vh7Var5);
                                                        ArrayList arrayList3 = (ArrayList) l9eVar.n.X.f(j);
                                                        if (arrayList3 != null) {
                                                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                vh7 vh7Var6 = (vh7) arrayList3.get(i2);
                                                                if (vh7Var6 != null && vh7Var6.i1() == vh7Var5.i1()) {
                                                                    vh7Var6.k.translatedToLanguage = str2;
                                                                    boolean booleanValue2 = bool.booleanValue();
                                                                    TLRPC.Message message13 = vh7Var6.k;
                                                                    if (booleanValue2) {
                                                                        message13.translatedVoiceTranscription = tL_textWithEntities3;
                                                                    } else {
                                                                        message13.translatedText = tL_textWithEntities3;
                                                                    }
                                                                    message13.translatedPoll = null;
                                                                    if (vh7Var6.u6(false)) {
                                                                        e38.f(l9eVar.currentAccount).k(2, 0);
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
                                                D(vh7Var2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        vh7Var2 = vh7Var;
                        if (!z) {
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        synchronized (this) {
            for (ArrayList arrayList : this.J.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        h9e h9eVar = (h9e) obj;
                        an.r(h9eVar.a);
                        if (h9eVar.h != -1) {
                            getConnectionsManager().cancelRequest(h9eVar.h, true);
                            ArrayList arrayList2 = h9eVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.H.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.K.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        h9e h9eVar2 = (h9e) obj3;
                        an.r(h9eVar2.a);
                        if (h9eVar2.h != -1) {
                            getConnectionsManager().cancelRequest(h9eVar2.h, true);
                            ArrayList arrayList4 = h9eVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.I.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.M.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        f9e f9eVar = (f9e) obj5;
                        an.r(f9eVar.a);
                        if (f9eVar.h != -1) {
                            getConnectionsManager().cancelRequest(f9eVar.h, true);
                            ArrayList arrayList6 = f9eVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.H.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.N.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        g9e g9eVar = (g9e) obj7;
                        an.r(g9eVar.a);
                        if (g9eVar.f != -1) {
                            getConnectionsManager().cancelRequest(g9eVar.f, true);
                            ArrayList arrayList8 = g9eVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.H.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        kq7.w1(this.currentAccount).d4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.H.clear();
        this.I.clear();
    }

    public final void k(vh7 vh7Var, kt2 kt2Var) {
        TLRPC.Message message = vh7Var.k;
        if (message != null && !TextUtils.isEmpty(message.message)) {
            if (!TextUtils.isEmpty(vh7Var.k.originalLanguage)) {
                kt2Var.a(vh7Var.k.originalLanguage);
                return;
            }
            q41 q41Var = new q41(vh7Var);
            HashSet hashSet = this.Q;
            if (!hashSet.contains(q41Var)) {
                hashSet.add(q41Var);
                nzg.b(vh7Var.k.message, new q8e(this, vh7Var, q41Var, kt2Var), new q8e(this, vh7Var, q41Var, kt2Var), false);
            }
        }
    }

    public final void l(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem != null && storyItem.detectedLng == null && (str = storyItem.caption) != null && str.length() != 0) {
            ?? obj = new Object();
            HashSet hashSet = this.O;
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                nzg.b(storyItem.caption, new y8e(this, storyItem, obj), new y8e(this, storyItem, obj), false);
            }
        }
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = a8e.D0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final boolean p(long j) {
        TLRPC.Chat O0;
        if (getUserConfig().p() || ((O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation)) {
            return true;
        }
        if (this.x.contains(Long.valueOf(j))) {
            kq7 messagesController = getMessagesController();
            if (messagesController.getUserConfig().p() || messagesController.r4.w0.f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q(vh7 vh7Var) {
        TLRPC.Message message = vh7Var.k;
        if (message != null) {
            long E0 = vh7.E0(message);
            if (!w(E0)) {
                return;
            }
            TLRPC.Message message2 = vh7Var.k;
            message2.translatedToLanguage = null;
            message2.translatedText = null;
            message2.translatedVoiceTranscription = null;
            message2.translatedPoll = null;
            message2.summaryText = null;
            message2.translatedSummaryText = null;
            message2.translatedSummaryLanguage = null;
            getMessagesStorage().d2(E0, vh7Var.k);
            an.h3(new zi2(this, vh7Var, E0, (byte) 8));
        }
    }

    public final boolean r(long j) {
        TLRPC.Chat O0;
        if (!u(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || !O0.autotranslation) {
            return false;
        }
        return true;
    }

    public final boolean s() {
        if (!getMessagesController().Q2()) {
            return false;
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean("translate_chat_button", true));
            this.r = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t() {
        if (!getMessagesController().R2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean("translate_button", kq7.g1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean u(long j) {
        if (this.b.contains(Long.valueOf(j)) && w(j) && !dm3.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean v() {
        if (s() && mfe.h(this.currentAccount).p()) {
            return true;
        }
        return false;
    }

    public final boolean w(long j) {
        if (!s()) {
            return false;
        }
        return p(j);
    }

    public final boolean x(String str) {
        if (getUserConfig().p()) {
            return mv9.k0().contains(str);
        }
        try {
            return TextUtils.equals(qo6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }
}
