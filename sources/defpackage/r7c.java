package defpackage;

import android.content.res.Resources;
import android.icu.text.Collator;
import android.os.Build;
import android.text.TextUtils;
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
public final class r7c extends rf0 {
    public static final List N = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List O = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet P = null;
    public final HashMap E;
    public final HashMap F;
    public final HashSet G;
    public final HashMap H;
    public final HashMap I;
    public final HashSet J;
    public final HashSet K;
    public final HashSet L;
    public final HashSet M;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final ce7 n;
    public Boolean r;
    public Boolean s;
    public final ArrayList w;
    public final HashSet x;
    public final HashSet y;

    public r7c(ce7 ce7Var) {
        super(ce7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new ArrayList();
        this.x = new HashSet();
        this.y = new HashSet();
        this.E = new HashMap();
        this.F = new HashMap();
        this.G = new HashSet();
        this.H = new HashMap();
        this.I = new HashMap();
        this.J = new HashSet();
        this.K = new HashSet();
        this.L = new HashSet();
        this.M = new HashSet();
        this.n = ce7Var;
        gl.e3(new l1c(this, (byte) 5), 150L);
    }

    public static String D(String str) {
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

    public static String i() {
        String str = sc6.D0().B.f;
        if (str != null) {
            return str.split("_")[0];
        }
        return str;
    }

    public static ArrayList m() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = O;
            if (i >= list.size()) {
                break;
            }
            ?? obj = new Object();
            String str = (String) list.get(i);
            obj.a = str;
            if ("no".equals(str)) {
                obj.a = "nb";
            }
            obj.b = i6c.F0(i6c.K0(obj.a, null, null));
            obj.c = i6c.F0(i6c.S0(obj.a, true));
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
                    compare = collator.compare(((k7c) obj2).b, ((k7c) obj3).b);
                    return compare;
                }
            });
            return arrayList;
        }
        Collections.sort(arrayList, Comparator$CC.comparing(new xz((byte) 16)));
        return arrayList;
    }

    public static ArrayList n(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = P;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(sc6.D0().B.f);
            } catch (Exception e) {
                yc4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(og9.a0());
            } catch (Exception e3) {
                yc4.g(e3, true);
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
                            if (i6c.K0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                yc4.g(e4, true);
            }
            P = linkedHashSet2;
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
                    obj.b = i6c.F0(i6c.K0(obj.a, null, null));
                    obj.c = i6c.F0(i6c.S0(obj.a, true));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean w(y57 y57Var) {
        TLRPC.Message message;
        if (y57Var != null && (message = y57Var.k) != null && message.summary_from_language != null && !y57Var.O3() && !y57Var.G0 && !y57Var.q4()) {
            int i = y57Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(y57Var.k.message) && y57Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean x(y57 y57Var) {
        if (y57Var != null && y57Var.k != null && !y57Var.O3() && !y57Var.G0 && !y57Var.q4() && !(y57.m1(y57Var) instanceof TLRPC.TL_messageMediaWidget)) {
            int i = y57Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(y57Var.k.message) && !(y57.m1(y57Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.Message message = y57Var.k;
                    if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !y57Var.k.voiceTranscriptionFinal)) {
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
        if (u(j)) {
            if (((Boolean) this.a.get(j, Boolean.valueOf(p(j)))).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(y57 y57Var) {
        if (y57Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(y57.B0(y57Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(y57.B0(y57Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(y57Var.e1()), y57Var);
    }

    public final void E(y57 y57Var, String str, h7c h7cVar) {
        r7c r7cVar;
        Throwable th;
        l7c l7cVar;
        int i;
        if (y57Var != null && y57Var.e1() >= 0) {
            long B0 = y57.B0(y57Var.k);
            synchronized (this) {
                try {
                    try {
                        ArrayList arrayList = (ArrayList) this.H.get(Long.valueOf(B0));
                        if (arrayList == null) {
                            try {
                                HashMap hashMap = this.H;
                                Long valueOf = Long.valueOf(B0);
                                ArrayList arrayList2 = new ArrayList();
                                hashMap.put(valueOf, arrayList2);
                                arrayList = arrayList2;
                            } catch (Throwable th2) {
                                th = th2;
                                r7cVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            l7cVar = new l7c();
                            arrayList.add(l7cVar);
                        } else {
                            l7cVar = (l7c) arrayList.get(arrayList.size() - 1);
                        }
                        if (l7cVar.b.contains(Integer.valueOf(y57Var.e1()))) {
                            return;
                        }
                        TLRPC.MessageMedia m1 = y57.m1(y57Var);
                        if (!(m1 instanceof TLRPC.TL_messageMediaPoll)) {
                            return;
                        }
                        o7c a = o7c.a((TLRPC.TL_messageMediaPoll) m1);
                        o7c o7cVar = y57Var.k.translatedPoll;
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
                            if (l7cVar.g + i >= 25000 || l7cVar.b.size() + 1 >= 20) {
                                gl.r(l7cVar.a);
                                gl.d3(l7cVar.a);
                                l7cVar = new l7c();
                                arrayList.add(l7cVar);
                            }
                            z7b z7bVar = l7cVar.a;
                            if (z7bVar != null) {
                                gl.r(z7bVar);
                            }
                            this.x.add(Integer.valueOf(y57Var.e1()));
                            l7cVar.b.add(Integer.valueOf(y57Var.e1()));
                            yc4.b("pending translation +" + y57Var.e1() + " poll message");
                            l7cVar.c.add(new Pair(a, o7cVar));
                            l7cVar.d.add(h7cVar);
                            l7cVar.e = str;
                            l7cVar.g = l7cVar.g + i;
                            l7c l7cVar2 = l7cVar;
                            z7b z7bVar2 = new z7b(this, B0, l7cVar2, (byte) 10);
                            l7cVar2.a = z7bVar2;
                            gl.e3(z7bVar2, l7cVar2.f);
                            l7cVar2.f /= 2;
                        } catch (Throwable th3) {
                            r7cVar = this;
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
                    r7cVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void F(y57 y57Var, String str, gfc gfcVar) {
        int i;
        Long valueOf = Long.valueOf(y57.B0(y57Var.k));
        Integer valueOf2 = Integer.valueOf(y57Var.e1());
        if (str != null) {
            i = 1;
        } else {
            i = 0;
        }
        int hash = Objects.hash(valueOf, valueOf2, Integer.valueOf(i));
        Integer valueOf3 = Integer.valueOf(hash);
        HashSet hashSet = this.G;
        if (hashSet.contains(valueOf3)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
        tL_messages_summarizeText.peer = ce7.s1(this.currentAccount).j1(y57.B0(y57Var.k));
        tL_messages_summarizeText.id = y57Var.e1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = D(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new hc((byte) 0), new rn1(this, hash, gfcVar, (byte) 4));
    }

    public final void G(y57 y57Var, String str, j7c j7cVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        n7c n7cVar;
        String str2;
        if (y57Var != null && y57Var.k != null && y57Var.e1() >= 0) {
            TLRPC.Message message = y57Var.k;
            int i = 0;
            if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long B0 = y57.B0(message);
            if (z) {
                hashMap = this.F;
                hashSet = this.y;
            } else {
                hashMap = this.E;
                hashSet = this.x;
            }
            HashMap hashMap2 = hashMap;
            HashSet hashSet2 = hashSet;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = y57Var.k;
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
                    n7cVar = new n7c();
                    arrayList.add(n7cVar);
                } else {
                    n7cVar = (n7c) arrayList.get(arrayList.size() - 1);
                }
                if (n7cVar.b.contains(Integer.valueOf(y57Var.e1()))) {
                    return;
                }
                TLRPC.Message message3 = y57Var.k;
                if (z) {
                    String str4 = message3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (message3 != null && (str2 = message3.message) != null) {
                    i = str2.length();
                } else {
                    CharSequence charSequence = y57Var.z;
                    if (charSequence != null) {
                        i = charSequence.length();
                    } else {
                        CharSequence charSequence2 = y57Var.v;
                        if (charSequence2 != null) {
                            i = charSequence2.length();
                        }
                    }
                }
                if (n7cVar.g + i >= 25000 || n7cVar.b.size() + 1 >= 20) {
                    gl.r(n7cVar.a);
                    gl.d3(n7cVar.a);
                    n7cVar = new n7c();
                    arrayList.add(n7cVar);
                }
                n7c n7cVar2 = n7cVar;
                us0 us0Var = n7cVar2.a;
                if (us0Var != null) {
                    gl.r(us0Var);
                }
                hashSet2.add(Integer.valueOf(y57Var.e1()));
                n7cVar2.b.add(Integer.valueOf(y57Var.e1()));
                yc4.b("pending translation +" + y57Var.e1() + " message");
                n7cVar2.c.add(tL_textWithEntities);
                n7cVar2.d.add(j7cVar);
                n7cVar2.e = str;
                n7cVar2.g += i;
                us0 us0Var2 = new us0(this, hashMap2, B0, n7cVar2, z, hashSet2, (byte) 11);
                n7cVar2.a = us0Var2;
                gl.e3(us0Var2, n7cVar2.f);
                n7cVar2.f /= 2;
            }
        }
    }

    public final void H() {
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
                String l = l(keyAt);
                if (l != null) {
                    str2 = l;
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
                yc4.g(e, true);
            }
        }
        ce7.s1(this.currentAccount).Y3.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void I(long j, String str) {
        r7c r7cVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(l(j), str)) {
            return;
        }
        if (A(j)) {
            r7cVar = this;
            j2 = j;
            str2 = str;
            gl.e3(new df2(r7cVar, j2, str2, (byte) 9), 150L);
        } else {
            r7cVar = this;
            j2 = j;
            str2 = str;
            synchronized (r7cVar) {
                r7cVar.d.put(Long.valueOf(j2), str2);
            }
        }
        r7cVar.b(j2);
        synchronized (r7cVar) {
            LongSparseArray longSparseArray = r7cVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        ep7.f(r7cVar.currentAccount).k(ep7.P1, Long.valueOf(j2), bool);
        i6c.P0(str2);
    }

    public final void J(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_togglePeerTranslations tL_messages_togglePeerTranslations = new TLRPC.TL_messages_togglePeerTranslations();
        tL_messages_togglePeerTranslations.peer = getMessagesController().j1(j);
        tL_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tL_messages_togglePeerTranslations, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(-j);
        if (N0 != null) {
            N0.translations_disabled = z;
            getMessagesStorage().P1(N0, true);
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        if (Y1 != null) {
            Y1.translations_disabled = z;
            getMessagesStorage().l2(Y1, true);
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
        H();
        if (!z2) {
            ep7.f(this.currentAccount).k(ep7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
        }
    }

    public final boolean K(long j, boolean z) {
        boolean A = A(j);
        int i = ep7.P1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!A) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                ep7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (A) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                ep7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                b(j);
            }
            z2 = false;
        }
        H();
        return z2;
    }

    public final void L(y57 y57Var, nc8 nc8Var) {
        if (y57Var != null && y57Var.k != null) {
            w11 w11Var = new w11(y57Var);
            String H0 = i6c.H0();
            TLRPC.Message message = y57Var.k;
            if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, H0)) {
                nc8Var.run();
                return;
            }
            HashSet hashSet = this.M;
            if (hashSet.contains(w11Var)) {
                nc8Var.run();
                return;
            }
            hashSet.add(w11Var);
            TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
            tL_messages_translateText.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = y57Var.k;
            tL_textWithEntities.text = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            tL_messages_translateText.text.add(tL_textWithEntities);
            tL_messages_translateText.to_lang = D(H0);
            getConnectionsManager().sendRequest(tL_messages_translateText, new cb7(this, y57Var, H0, w11Var, nc8Var, System.currentTimeMillis(), tL_textWithEntities));
        }
    }

    public final void M(long j) {
        boolean z;
        if (u(j) && s(j)) {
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
                H();
                ep7.f(this.currentAccount).k(ep7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
            }
        }
    }

    public final boolean a(defpackage.y57 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7c.a(y57, java.lang.String):boolean");
    }

    public final void b(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.E.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    n7c n7cVar = (n7c) obj;
                    gl.r(n7cVar.a);
                    if (n7cVar.h != -1) {
                        getConnectionsManager().cancelRequest(n7cVar.h, true);
                        ArrayList arrayList2 = n7cVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.x.remove((Integer) obj2);
                        }
                    }
                }
                this.E.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.F.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    n7c n7cVar2 = (n7c) obj3;
                    gl.r(n7cVar2.a);
                    if (n7cVar2.h != -1) {
                        getConnectionsManager().cancelRequest(n7cVar2.h, true);
                        ArrayList arrayList4 = n7cVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.y.remove((Integer) obj4);
                        }
                    }
                }
                this.F.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.H.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    l7c l7cVar = (l7c) obj5;
                    gl.r(l7cVar.a);
                    if (l7cVar.h != -1) {
                        getConnectionsManager().cancelRequest(l7cVar.h, true);
                        ArrayList arrayList6 = l7cVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.x.remove((Integer) obj6);
                        }
                    }
                }
                this.H.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.I.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    m7c m7cVar = (m7c) obj7;
                    gl.r(m7cVar.a);
                    if (m7cVar.f != -1) {
                        getConnectionsManager().cancelRequest(m7cVar.f, true);
                        ArrayList arrayList8 = m7cVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.x.remove((Integer) obj8);
                        }
                    }
                }
                this.I.remove(Long.valueOf(j));
            }
        }
    }

    public final void c(long j) {
        if (u(j)) {
            d(j);
        }
    }

    public final void d(long j) {
        if (!((Boolean) this.a.get(j, Boolean.valueOf(p(j)))).booleanValue()) {
            return;
        }
        getMessagesStorage().a.c(new b7c(this, j, (byte) 1));
    }

    public final void e(y57 y57Var) {
        TLRPC.Message message;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (y57Var != null && (message = y57Var.k) != null) {
            long B0 = y57.B0(message);
            Long valueOf = Long.valueOf(B0);
            HashMap hashMap = this.c;
            q7c q7cVar = (q7c) hashMap.get(valueOf);
            if (q7cVar == null) {
                Long valueOf2 = Long.valueOf(B0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                q7cVar = obj;
            }
            HashSet hashSet2 = q7cVar.c;
            HashSet hashSet3 = q7cVar.a;
            HashSet hashSet4 = q7cVar.b;
            boolean z2 = true;
            if (x(y57Var) && ((str2 = y57Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!x(y57Var) || (str = y57Var.k.originalLanguage) == null || "und".equals(str) || v(y57Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(y57Var.e1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(y57Var.e1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(B0), y57Var.k.originalLanguage);
            }
            int size2 = hashSet3.size();
            int size3 = hashSet4.size();
            int size4 = size2 + size3 + hashSet2.size();
            boolean p = p(B0);
            if (p) {
                i = 2;
            } else {
                i = 6;
            }
            if (size4 >= i) {
                if (p) {
                    if (size2 < 2.0f) {
                        return;
                    }
                } else if (size2 / (size2 + size) < 0.6f) {
                    return;
                }
                float f2 = size3 / size4;
                if (p) {
                    f = 0.8f;
                } else {
                    f = 0.65f;
                }
                if (f2 < f) {
                    this.b.add(Long.valueOf(B0));
                    hashMap.remove(Long.valueOf(B0));
                    gl.e3(new b7c(this, B0, (byte) 0), 450L);
                }
            }
        }
    }

    public final void f() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && v(str)) {
                    b(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            H();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                ep7.f(this.currentAccount).k(ep7.P1, l2, Boolean.FALSE);
            }
        }
    }

    public final void g(y57 y57Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final y57 y57Var2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        o7c o7cVar;
        m7c m7cVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        o7c o7cVar2;
        y57 y57Var3;
        if (y57Var != null && (message = y57Var.k) != null) {
            final long B0 = y57.B0(message);
            y57 y57Var4 = null;
            r7 = null;
            r7 = null;
            String str = null;
            if (z) {
                TLRPC.Message message2 = y57Var.k;
                if (message2.summarizedOpen && message2.summaryText == null && !A(y57.B0(message2))) {
                    g7c g7cVar = new g7c(this, y57Var, B0, (byte) 0);
                    B0 = B0;
                    F(y57Var, null, g7cVar);
                }
            }
            if (u(B0)) {
                if (!z2 && (y57Var3 = y57Var.C) != null) {
                    g(y57Var3, z, true);
                }
                if (x(y57Var)) {
                    if (!A(B0)) {
                        TLRPC.Message message3 = y57Var.k;
                        if (message3 != null) {
                            if (!TextUtils.isEmpty(message3.message)) {
                                str = y57Var.k.message;
                            } else if (y57Var.D == 36 && !TextUtils.isEmpty(y57Var.v)) {
                                str = y57Var.v.toString();
                            }
                        }
                        if (x(y57Var) && y57Var.k != null && !TextUtils.isEmpty(str)) {
                            TLRPC.Message message4 = y57Var.k;
                            if (message4.originalLanguage != null) {
                                e(y57Var);
                                return;
                            }
                            long B02 = y57.B0(message4);
                            int hash = Objects.hash(Long.valueOf(y57.B0(y57Var.k)), Integer.valueOf(y57Var.e1()));
                            if (!s(B02) && !this.w.contains(Integer.valueOf(hash))) {
                                this.w.add(Integer.valueOf(hash));
                                Utilities.d.c(new y6c(this, str, y57Var, B02, hash, (byte) 0));
                            }
                        }
                    } else if (!y(B0)) {
                        String l = l(B0);
                        if (!z2 && y57Var.D != 36) {
                            TLRPC.Message message5 = y57Var.k;
                            if (message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) {
                                tL_textWithEntities2 = message5.translatedVoiceTranscription;
                            } else {
                                tL_textWithEntities2 = message5.translatedText;
                            }
                            if ((tL_textWithEntities2 == null && message5.translatedPoll == null) || (((o7cVar2 = message5.translatedPoll) != null && !o7c.b(y57Var, o7cVar2)) || !l.equals(y57Var.k.translatedToLanguage))) {
                                int e1 = y57Var.e1();
                                HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                                if (hashMap != null) {
                                    y57Var4 = (y57) hashMap.get(Integer.valueOf(e1));
                                }
                                if (y57Var4 != null) {
                                    TLRPC.Message message6 = y57Var.k;
                                    TLRPC.Message message7 = y57Var4.k;
                                    message6.translatedToLanguage = message7.translatedToLanguage;
                                    message6.translatedText = message7.translatedText;
                                    message6.translatedPoll = message7.translatedPoll;
                                    y57Var2 = y57Var4;
                                    if (!z && A(B0)) {
                                        int i = y57Var2.D;
                                        TLRPC.Message message8 = y57Var2.k;
                                        if (i == 36) {
                                            if (message8.translatedRichMessage == null || !l.equals(message8.translatedToLanguage)) {
                                                ep7.f(this.currentAccount).k(ep7.N1, y57Var2);
                                                bfc bfcVar = new bfc(this) {
                                                    public final r7c b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3) {
                                                        byte b = r6;
                                                        long j = B0;
                                                        boolean z3 = z2;
                                                        y57 y57Var5 = y57Var2;
                                                        r7c r7cVar = this.b;
                                                        switch (b) {
                                                            case 0:
                                                                Integer num = (Integer) obj;
                                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                String str2 = (String) obj3;
                                                                if (y57Var5.e1() != num.intValue()) {
                                                                    yc4.d("wtf, asked to translate " + y57Var5.e1() + " rich message but got " + num + "!");
                                                                }
                                                                TLRPC.Message message9 = y57Var5.k;
                                                                message9.translatedToLanguage = str2;
                                                                message9.translatedText = null;
                                                                message9.translatedVoiceTranscription = null;
                                                                message9.translatedPoll = null;
                                                                message9.translatedRichMessage = richMessage;
                                                                if (z3) {
                                                                    r7cVar.B(y57Var5);
                                                                }
                                                                r7cVar.getMessagesStorage().Z1(j, y57Var5.k);
                                                                ep7.f(r7cVar.currentAccount).k(129, y57Var5);
                                                                ArrayList arrayList = (ArrayList) r7cVar.n.S.f(j);
                                                                if (arrayList != null) {
                                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                        y57 y57Var6 = (y57) arrayList.get(i2);
                                                                        if (y57Var6 != null && y57Var6.e1() == y57Var5.e1()) {
                                                                            TLRPC.Message message10 = y57Var6.k;
                                                                            message10.translatedToLanguage = str2;
                                                                            message10.translatedRichMessage = richMessage;
                                                                            if (y57Var6.f6(false)) {
                                                                                ep7.f(r7cVar.currentAccount).k(2, 0);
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
                                                                o7c o7cVar3 = (o7c) obj2;
                                                                String str3 = (String) obj3;
                                                                if (y57Var5.e1() != num2.intValue()) {
                                                                    yc4.d("wtf, asked to translate " + y57Var5.e1() + " poll but got " + num2 + "!");
                                                                }
                                                                TLRPC.Message message11 = y57Var5.k;
                                                                message11.translatedToLanguage = str3;
                                                                message11.translatedText = null;
                                                                message11.translatedVoiceTranscription = null;
                                                                message11.translatedPoll = o7cVar3;
                                                                if (z3) {
                                                                    r7cVar.B(y57Var5);
                                                                }
                                                                r7cVar.getMessagesStorage().Z1(j, y57Var5.k);
                                                                ep7.f(r7cVar.currentAccount).k(129, y57Var5);
                                                                ArrayList arrayList2 = (ArrayList) r7cVar.n.S.f(j);
                                                                if (arrayList2 != null) {
                                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                        y57 y57Var7 = (y57) arrayList2.get(i3);
                                                                        if (y57Var7 != null && y57Var7.e1() == y57Var5.e1()) {
                                                                            TLRPC.Message message12 = y57Var7.k;
                                                                            message12.translatedToLanguage = str3;
                                                                            message12.translatedText = null;
                                                                            message12.translatedVoiceTranscription = null;
                                                                            message12.translatedPoll = o7cVar3;
                                                                            if (y57Var7.f6(false)) {
                                                                                ep7.f(r7cVar.currentAccount).k(2, 0);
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
                                                if (y57Var2.k != null && y57Var2.e1() >= 0) {
                                                    TLRPC.Message message9 = y57Var2.k;
                                                    if (message9.rich_message != null) {
                                                        long B03 = y57.B0(message9);
                                                        synchronized (this) {
                                                            ArrayList arrayList = (ArrayList) this.I.get(Long.valueOf(B03));
                                                            if (arrayList == null) {
                                                                HashMap hashMap2 = this.I;
                                                                Long valueOf = Long.valueOf(B03);
                                                                ArrayList arrayList2 = new ArrayList();
                                                                hashMap2.put(valueOf, arrayList2);
                                                                arrayList = arrayList2;
                                                            }
                                                            if (arrayList.isEmpty()) {
                                                                m7cVar = new m7c();
                                                                arrayList.add(m7cVar);
                                                            } else {
                                                                m7cVar = (m7c) arrayList.get(arrayList.size() - 1);
                                                            }
                                                            if (m7cVar.b.contains(Integer.valueOf(y57Var2.e1()))) {
                                                                return;
                                                            }
                                                            if (m7cVar.b.size() + 1 >= 20) {
                                                                gl.r(m7cVar.a);
                                                                gl.d3(m7cVar.a);
                                                                m7cVar = new m7c();
                                                                arrayList.add(m7cVar);
                                                            }
                                                            z7b z7bVar = m7cVar.a;
                                                            if (z7bVar != null) {
                                                                gl.r(z7bVar);
                                                            }
                                                            this.x.add(Integer.valueOf(y57Var2.e1()));
                                                            m7cVar.b.add(Integer.valueOf(y57Var2.e1()));
                                                            yc4.b("pending translation +" + y57Var2.e1() + " rich message");
                                                            m7cVar.c.add(bfcVar);
                                                            m7cVar.d = l;
                                                            m7c m7cVar2 = m7cVar;
                                                            z7b z7bVar2 = new z7b(this, B03, m7cVar2, (byte) 9);
                                                            m7cVar2.a = z7bVar2;
                                                            gl.e3(z7bVar2, m7cVar2.e);
                                                            m7cVar2.e /= 2;
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        } else if (message8.summarizedOpen) {
                                            if (message8.translatedSummaryText == null || !l.equals(message8.translatedSummaryLanguage)) {
                                                F(y57Var2, l, new i7c(this, y57Var2, l, B0, (byte) 0));
                                                return;
                                            }
                                            return;
                                        } else {
                                            if (message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) {
                                                tL_textWithEntities = message8.translatedVoiceTranscription;
                                            } else {
                                                tL_textWithEntities = message8.translatedText;
                                            }
                                            if ((tL_textWithEntities == null && message8.translatedPoll == null) || (((o7cVar = message8.translatedPoll) != null && !o7c.b(y57Var2, o7cVar)) || !l.equals(y57Var2.k.translatedToLanguage))) {
                                                ep7.f(this.currentAccount).k(ep7.N1, y57Var2);
                                                if (y57.m1(y57Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                                    E(y57Var2, l, new bfc(this) {
                                                        public final r7c b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3) {
                                                            byte b = r6;
                                                            long j = B0;
                                                            boolean z3 = z2;
                                                            y57 y57Var5 = y57Var2;
                                                            r7c r7cVar = this.b;
                                                            switch (b) {
                                                                case 0:
                                                                    Integer num = (Integer) obj;
                                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                    String str2 = (String) obj3;
                                                                    if (y57Var5.e1() != num.intValue()) {
                                                                        yc4.d("wtf, asked to translate " + y57Var5.e1() + " rich message but got " + num + "!");
                                                                    }
                                                                    TLRPC.Message message92 = y57Var5.k;
                                                                    message92.translatedToLanguage = str2;
                                                                    message92.translatedText = null;
                                                                    message92.translatedVoiceTranscription = null;
                                                                    message92.translatedPoll = null;
                                                                    message92.translatedRichMessage = richMessage;
                                                                    if (z3) {
                                                                        r7cVar.B(y57Var5);
                                                                    }
                                                                    r7cVar.getMessagesStorage().Z1(j, y57Var5.k);
                                                                    ep7.f(r7cVar.currentAccount).k(129, y57Var5);
                                                                    ArrayList arrayList3 = (ArrayList) r7cVar.n.S.f(j);
                                                                    if (arrayList3 != null) {
                                                                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                            y57 y57Var6 = (y57) arrayList3.get(i2);
                                                                            if (y57Var6 != null && y57Var6.e1() == y57Var5.e1()) {
                                                                                TLRPC.Message message10 = y57Var6.k;
                                                                                message10.translatedToLanguage = str2;
                                                                                message10.translatedRichMessage = richMessage;
                                                                                if (y57Var6.f6(false)) {
                                                                                    ep7.f(r7cVar.currentAccount).k(2, 0);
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
                                                                    o7c o7cVar3 = (o7c) obj2;
                                                                    String str3 = (String) obj3;
                                                                    if (y57Var5.e1() != num2.intValue()) {
                                                                        yc4.d("wtf, asked to translate " + y57Var5.e1() + " poll but got " + num2 + "!");
                                                                    }
                                                                    TLRPC.Message message11 = y57Var5.k;
                                                                    message11.translatedToLanguage = str3;
                                                                    message11.translatedText = null;
                                                                    message11.translatedVoiceTranscription = null;
                                                                    message11.translatedPoll = o7cVar3;
                                                                    if (z3) {
                                                                        r7cVar.B(y57Var5);
                                                                    }
                                                                    r7cVar.getMessagesStorage().Z1(j, y57Var5.k);
                                                                    ep7.f(r7cVar.currentAccount).k(129, y57Var5);
                                                                    ArrayList arrayList22 = (ArrayList) r7cVar.n.S.f(j);
                                                                    if (arrayList22 != null) {
                                                                        for (int i3 = 0; i3 < arrayList22.size(); i3++) {
                                                                            y57 y57Var7 = (y57) arrayList22.get(i3);
                                                                            if (y57Var7 != null && y57Var7.e1() == y57Var5.e1()) {
                                                                                TLRPC.Message message12 = y57Var7.k;
                                                                                message12.translatedToLanguage = str3;
                                                                                message12.translatedText = null;
                                                                                message12.translatedVoiceTranscription = null;
                                                                                message12.translatedPoll = o7cVar3;
                                                                                if (y57Var7.f6(false)) {
                                                                                    ep7.f(r7cVar.currentAccount).k(2, 0);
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
                                                } else {
                                                    G(y57Var2, l, new dfc() {
                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                            Boolean bool = (Boolean) obj;
                                                            Integer num = (Integer) obj2;
                                                            TLRPC.TL_textWithEntities tL_textWithEntities3 = (TLRPC.TL_textWithEntities) obj3;
                                                            String str2 = (String) obj4;
                                                            y57 y57Var5 = y57Var2;
                                                            if (y57Var5.e1() != num.intValue()) {
                                                                yc4.d("wtf, asked to translate " + y57Var5.e1() + " but got " + num + "!");
                                                            }
                                                            y57Var5.k.translatedToLanguage = str2;
                                                            boolean booleanValue = bool.booleanValue();
                                                            TLRPC.Message message10 = y57Var5.k;
                                                            if (booleanValue) {
                                                                message10.translatedVoiceTranscription = tL_textWithEntities3;
                                                            } else {
                                                                message10.translatedText = tL_textWithEntities3;
                                                            }
                                                            message10.translatedPoll = null;
                                                            r7c r7cVar = r7c.this;
                                                            if (z2) {
                                                                r7cVar.B(y57Var5);
                                                            }
                                                            rg7 messagesStorage = r7cVar.getMessagesStorage();
                                                            TLRPC.Message message11 = y57Var5.k;
                                                            long j = B0;
                                                            messagesStorage.Z1(j, message11);
                                                            ep7.f(r7cVar.currentAccount).k(ep7.M1, y57Var5);
                                                            ArrayList arrayList3 = (ArrayList) r7cVar.n.S.f(j);
                                                            if (arrayList3 != null) {
                                                                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                    y57 y57Var6 = (y57) arrayList3.get(i2);
                                                                    if (y57Var6 != null && y57Var6.e1() == y57Var5.e1()) {
                                                                        y57Var6.k.translatedToLanguage = str2;
                                                                        boolean booleanValue2 = bool.booleanValue();
                                                                        TLRPC.Message message12 = y57Var6.k;
                                                                        if (booleanValue2) {
                                                                            message12.translatedVoiceTranscription = tL_textWithEntities3;
                                                                        } else {
                                                                            message12.translatedText = tL_textWithEntities3;
                                                                        }
                                                                        message12.translatedPoll = null;
                                                                        if (y57Var6.f6(false)) {
                                                                            ep7.f(r7cVar.currentAccount).k(2, 0);
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (z2) {
                                                B(y57Var2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        y57Var2 = y57Var;
                        if (!z) {
                        }
                    }
                }
            }
        }
    }

    public final void h() {
        synchronized (this) {
            for (ArrayList arrayList : this.E.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        n7c n7cVar = (n7c) obj;
                        gl.r(n7cVar.a);
                        if (n7cVar.h != -1) {
                            getConnectionsManager().cancelRequest(n7cVar.h, true);
                            ArrayList arrayList2 = n7cVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.x.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.F.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        n7c n7cVar2 = (n7c) obj3;
                        gl.r(n7cVar2.a);
                        if (n7cVar2.h != -1) {
                            getConnectionsManager().cancelRequest(n7cVar2.h, true);
                            ArrayList arrayList4 = n7cVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.y.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.H.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        l7c l7cVar = (l7c) obj5;
                        gl.r(l7cVar.a);
                        if (l7cVar.h != -1) {
                            getConnectionsManager().cancelRequest(l7cVar.h, true);
                            ArrayList arrayList6 = l7cVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.x.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.I.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        m7c m7cVar = (m7c) obj7;
                        gl.r(m7cVar.a);
                        if (m7cVar.f != -1) {
                            getConnectionsManager().cancelRequest(m7cVar.f, true);
                            ArrayList arrayList8 = m7cVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.x.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        ce7.s1(this.currentAccount).Y3.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.y.clear();
    }

    public final void j(y57 y57Var, ip2 ip2Var) {
        TLRPC.Message message = y57Var.k;
        if (message != null && !TextUtils.isEmpty(message.message)) {
            if (!TextUtils.isEmpty(y57Var.k.originalLanguage)) {
                ip2Var.a(y57Var.k.originalLanguage);
                return;
            }
            w11 w11Var = new w11(y57Var);
            HashSet hashSet = this.L;
            if (!hashSet.contains(w11Var)) {
                hashSet.add(w11Var);
                ute.b(y57Var.k.message, new x6c(this, y57Var, w11Var, ip2Var), new x6c(this, y57Var, w11Var, ip2Var), false);
            }
        }
    }

    public final void k(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem != null && storyItem.detectedLng == null && (str = storyItem.caption) != null && str.length() != 0) {
            ?? obj = new Object();
            HashSet hashSet = this.J;
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                ute.b(storyItem.caption, new f7c(this, storyItem, obj), new f7c(this, storyItem, obj), false);
            }
        }
    }

    public final String l(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = i6c.H0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = i();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final void o(y57 y57Var) {
        TLRPC.Message message = y57Var.k;
        if (message != null) {
            long B0 = y57.B0(message);
            if (!u(B0)) {
                return;
            }
            TLRPC.Message message2 = y57Var.k;
            message2.translatedToLanguage = null;
            message2.translatedText = null;
            message2.translatedVoiceTranscription = null;
            message2.translatedPoll = null;
            message2.summaryText = null;
            message2.translatedSummaryText = null;
            message2.translatedSummaryLanguage = null;
            getMessagesStorage().Z1(B0, y57Var.k);
            gl.d3(new df2(this, y57Var, B0, (byte) 8));
        }
    }

    public final boolean p(long j) {
        TLRPC.Chat M0;
        if (!s(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || !M0.autotranslation) {
            return false;
        }
        return true;
    }

    public final boolean q() {
        if (!getMessagesController().M2()) {
            return false;
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.Y3.getBoolean("translate_chat_button", true));
            this.r = bool;
        }
        return bool.booleanValue();
    }

    public final boolean r() {
        if (!getMessagesController().N2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.Y3.getBoolean("translate_button", ce7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean s(long j) {
        if (this.b.contains(Long.valueOf(j)) && u(j) && !fg3.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        if (q() && pdc.h(this.currentAccount).p()) {
            return true;
        }
        return false;
    }

    public final boolean u(long j) {
        if (!q()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (!pdc.h(this.currentAccount).p()) {
            if (M0 == null || !M0.autotranslation) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean v(String str) {
        if (getUserConfig().p()) {
            return og9.a0().contains(str);
        }
        try {
            return TextUtils.equals(sc6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean y(long j) {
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

    public final boolean z(defpackage.y57 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7c.z(y57):boolean");
    }
}
