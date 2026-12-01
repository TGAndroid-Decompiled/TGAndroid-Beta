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
public final class aac extends bg0 {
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
    public final fg7 n;
    public Boolean r;
    public Boolean s;
    public final ArrayList w;
    public final HashSet x;
    public final HashSet y;

    public aac(fg7 fg7Var) {
        super(fg7Var.currentAccount);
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
        this.n = fg7Var;
        gl.e3(new cxb(this, (byte) 11), 150L);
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
        String str = ue6.D0().B.f;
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
            obj.b = r8c.z0(r8c.E0(obj.a, null, null));
            obj.c = r8c.z0(r8c.M0(obj.a, true));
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
                    compare = collator.compare(((t9c) obj2).b, ((t9c) obj3).b);
                    return compare;
                }
            });
            return arrayList;
        }
        Collections.sort(arrayList, Comparator$CC.comparing(new j00((byte) 16)));
        return arrayList;
    }

    public static ArrayList n(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = P;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(ue6.D0().B.f);
            } catch (Exception e) {
                zd4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(wi9.b0());
            } catch (Exception e3) {
                zd4.g(e3, true);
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
                            if (r8c.E0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                zd4.g(e4, true);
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
                    obj.b = r8c.z0(r8c.E0(obj.a, null, null));
                    obj.c = r8c.z0(r8c.M0(obj.a, true));
                    if (obj.b != null) {
                        obj.d = (obj.b + " " + obj.c).toLowerCase();
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean w(z77 z77Var) {
        TLRPC.Message message = z77Var.k;
        if (message != null && message.summary_from_language != null && !z77Var.O3() && !z77Var.G0 && !z77Var.q4()) {
            int i = z77Var.D;
            if ((i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(z77Var.k.message) && z77Var.k.message.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean x(z77 z77Var) {
        if (z77Var != null && z77Var.k != null && !z77Var.O3() && !z77Var.G0 && !z77Var.q4() && !(z77.m1(z77Var) instanceof TLRPC.TL_messageMediaWidget)) {
            int i = z77Var.D;
            if (i == 0 || i == 3 || i == 1 || i == 2 || i == 5 || i == 9 || i == 14 || i == 17 || i == 36) {
                if (TextUtils.isEmpty(z77Var.k.message) && !(z77.m1(z77Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.Message message = z77Var.k;
                    if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !z77Var.k.voiceTranscriptionFinal)) {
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

    public final void B(z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(z77.B0(z77Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(z77.B0(z77Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(z77Var.e1()), z77Var);
    }

    public final void E(z77 z77Var, String str, q9c q9cVar) {
        aac aacVar;
        Throwable th;
        u9c u9cVar;
        int i;
        if (z77Var != null && z77Var.e1() >= 0) {
            long B0 = z77.B0(z77Var.k);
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
                                aacVar = this;
                                throw th;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            u9cVar = new u9c();
                            arrayList.add(u9cVar);
                        } else {
                            u9cVar = (u9c) arrayList.get(arrayList.size() - 1);
                        }
                        if (u9cVar.b.contains(Integer.valueOf(z77Var.e1()))) {
                            return;
                        }
                        TLRPC.MessageMedia m1 = z77.m1(z77Var);
                        if (!(m1 instanceof TLRPC.TL_messageMediaPoll)) {
                            return;
                        }
                        x9c a = x9c.a((TLRPC.TL_messageMediaPoll) m1);
                        x9c x9cVar = z77Var.k.translatedPoll;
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
                            if (u9cVar.g + i >= 25000 || u9cVar.b.size() + 1 >= 20) {
                                gl.r(u9cVar.a);
                                gl.d3(u9cVar.a);
                                u9cVar = new u9c();
                                arrayList.add(u9cVar);
                            }
                            hab habVar = u9cVar.a;
                            if (habVar != null) {
                                gl.r(habVar);
                            }
                            this.x.add(Integer.valueOf(z77Var.e1()));
                            u9cVar.b.add(Integer.valueOf(z77Var.e1()));
                            zd4.b("pending translation +" + z77Var.e1() + " poll message");
                            u9cVar.c.add(new Pair(a, x9cVar));
                            u9cVar.d.add(q9cVar);
                            u9cVar.e = str;
                            u9cVar.g = u9cVar.g + i;
                            u9c u9cVar2 = u9cVar;
                            hab habVar2 = new hab(this, B0, u9cVar2, (byte) 10);
                            u9cVar2.a = habVar2;
                            gl.e3(habVar2, u9cVar2.f);
                            u9cVar2.f /= 2;
                        } catch (Throwable th3) {
                            aacVar = this;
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
                    aacVar = this;
                    th = th;
                    throw th;
                }
            }
        }
    }

    public final void F(z77 z77Var, String str, phc phcVar) {
        int i;
        Long valueOf = Long.valueOf(z77.B0(z77Var.k));
        Integer valueOf2 = Integer.valueOf(z77Var.e1());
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
        tL_messages_summarizeText.peer = fg7.s1(this.currentAccount).j1(z77.B0(z77Var.k));
        tL_messages_summarizeText.id = z77Var.e1();
        if (str != null) {
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.to_lang = D(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tL_messages_summarizeText, new hc((byte) 0), new do1(this, hash, phcVar, (byte) 4));
    }

    public final void G(z77 z77Var, String str, s9c s9cVar) {
        boolean z;
        HashMap hashMap;
        HashSet hashSet;
        w9c w9cVar;
        String str2;
        if (z77Var != null && z77Var.k != null && z77Var.e1() >= 0) {
            TLRPC.Message message = z77Var.k;
            int i = 0;
            if (message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen) {
                z = true;
            } else {
                z = false;
            }
            long B0 = z77.B0(message);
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
            TLRPC.Message message2 = z77Var.k;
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
                    w9cVar = new w9c();
                    arrayList.add(w9cVar);
                } else {
                    w9cVar = (w9c) arrayList.get(arrayList.size() - 1);
                }
                if (w9cVar.b.contains(Integer.valueOf(z77Var.e1()))) {
                    return;
                }
                TLRPC.Message message3 = z77Var.k;
                if (z) {
                    String str4 = message3.voiceTranscription;
                    if (str4 != null) {
                        i = str4.length();
                    }
                } else if (message3 != null && (str2 = message3.message) != null) {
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
                if (w9cVar.g + i >= 25000 || w9cVar.b.size() + 1 >= 20) {
                    gl.r(w9cVar.a);
                    gl.d3(w9cVar.a);
                    w9cVar = new w9c();
                    arrayList.add(w9cVar);
                }
                w9c w9cVar2 = w9cVar;
                gt0 gt0Var = w9cVar2.a;
                if (gt0Var != null) {
                    gl.r(gt0Var);
                }
                hashSet2.add(Integer.valueOf(z77Var.e1()));
                w9cVar2.b.add(Integer.valueOf(z77Var.e1()));
                zd4.b("pending translation +" + z77Var.e1() + " message");
                w9cVar2.c.add(tL_textWithEntities);
                w9cVar2.d.add(s9cVar);
                w9cVar2.e = str;
                w9cVar2.g += i;
                gt0 gt0Var2 = new gt0(this, hashMap2, B0, w9cVar2, z, hashSet2, (byte) 11);
                w9cVar2.a = gt0Var2;
                gl.e3(gt0Var2, w9cVar2.f);
                w9cVar2.f /= 2;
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
                zd4.g(e, true);
            }
        }
        fg7.s1(this.currentAccount).Y3.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void I(long j, String str) {
        aac aacVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(l(j), str)) {
            return;
        }
        if (A(j)) {
            aacVar = this;
            j2 = j;
            str2 = str;
            gl.e3(new xf2(aacVar, j2, str2, (byte) 9), 150L);
        } else {
            aacVar = this;
            j2 = j;
            str2 = str;
            synchronized (aacVar) {
                aacVar.d.put(Long.valueOf(j2), str2);
            }
        }
        aacVar.b(j2);
        synchronized (aacVar) {
            LongSparseArray longSparseArray = aacVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        kr7.f(aacVar.currentAccount).k(kr7.P1, Long.valueOf(j2), bool);
        r8c.J0(str2);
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
            kr7.f(this.currentAccount).k(kr7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
        }
    }

    public final boolean K(long j, boolean z) {
        boolean A = A(j);
        int i = kr7.P1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!A) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                kr7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (A) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                kr7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                b(j);
            }
            z2 = false;
        }
        H();
        return z2;
    }

    public final void L(z77 z77Var, ve8 ve8Var) {
        if (z77Var != null && z77Var.k != null) {
            h21 h21Var = new h21(z77Var);
            String B0 = r8c.B0();
            TLRPC.Message message = z77Var.k;
            if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, B0)) {
                ve8Var.run();
                return;
            }
            HashSet hashSet = this.M;
            if (hashSet.contains(h21Var)) {
                ve8Var.run();
                return;
            }
            hashSet.add(h21Var);
            TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
            tL_messages_translateText.flags |= 2;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            TLRPC.Message message2 = z77Var.k;
            tL_textWithEntities.text = message2.message;
            ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
            tL_textWithEntities.entities = arrayList;
            if (arrayList == null) {
                tL_textWithEntities.entities = new ArrayList<>();
            }
            tL_messages_translateText.text.add(tL_textWithEntities);
            tL_messages_translateText.to_lang = D(B0);
            getConnectionsManager().sendRequest(tL_messages_translateText, new fd7(this, z77Var, B0, h21Var, ve8Var, System.currentTimeMillis(), tL_textWithEntities));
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
                kr7.f(this.currentAccount).k(kr7.P1, Long.valueOf(j), Boolean.valueOf(A(j)));
            }
        }
    }

    public final boolean a(defpackage.z77 r3, java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aac.a(z77, java.lang.String):boolean");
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
                    w9c w9cVar = (w9c) obj;
                    gl.r(w9cVar.a);
                    if (w9cVar.h != -1) {
                        getConnectionsManager().cancelRequest(w9cVar.h, true);
                        ArrayList arrayList2 = w9cVar.b;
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
                    w9c w9cVar2 = (w9c) obj3;
                    gl.r(w9cVar2.a);
                    if (w9cVar2.h != -1) {
                        getConnectionsManager().cancelRequest(w9cVar2.h, true);
                        ArrayList arrayList4 = w9cVar2.b;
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
                    u9c u9cVar = (u9c) obj5;
                    gl.r(u9cVar.a);
                    if (u9cVar.h != -1) {
                        getConnectionsManager().cancelRequest(u9cVar.h, true);
                        ArrayList arrayList6 = u9cVar.b;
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
                    v9c v9cVar = (v9c) obj7;
                    gl.r(v9cVar.a);
                    if (v9cVar.f != -1) {
                        getConnectionsManager().cancelRequest(v9cVar.f, true);
                        ArrayList arrayList8 = v9cVar.b;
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
        getMessagesStorage().a.c(new k9c(this, j, (byte) 1));
    }

    public final void e(z77 z77Var) {
        TLRPC.Message message;
        boolean z;
        HashSet hashSet;
        int size;
        int i;
        float f;
        String str;
        String str2;
        if (z77Var != null && (message = z77Var.k) != null) {
            long B0 = z77.B0(message);
            Long valueOf = Long.valueOf(B0);
            HashMap hashMap = this.c;
            z9c z9cVar = (z9c) hashMap.get(valueOf);
            if (z9cVar == null) {
                Long valueOf2 = Long.valueOf(B0);
                ?? obj = new Object();
                obj.a = new HashSet();
                obj.b = new HashSet();
                obj.c = new HashSet();
                hashMap.put(valueOf2, obj);
                z9cVar = obj;
            }
            HashSet hashSet2 = z9cVar.c;
            HashSet hashSet3 = z9cVar.a;
            HashSet hashSet4 = z9cVar.b;
            boolean z2 = true;
            if (x(z77Var) && ((str2 = z77Var.k.originalLanguage) == null || "und".equals(str2))) {
                z = true;
            } else {
                z = false;
            }
            if (!x(z77Var) || (str = z77Var.k.originalLanguage) == null || "und".equals(str) || v(z77Var.k.originalLanguage)) {
                z2 = false;
            }
            if (z) {
                hashSet4.add(Integer.valueOf(z77Var.e1()));
            } else {
                if (z2) {
                    hashSet = hashSet3;
                } else {
                    hashSet = hashSet2;
                }
                hashSet.add(Integer.valueOf(z77Var.e1()));
            }
            if (!z) {
                this.e.put(Long.valueOf(B0), z77Var.k.originalLanguage);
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
                    gl.e3(new k9c(this, B0, (byte) 0), 450L);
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
                kr7.f(this.currentAccount).k(kr7.P1, l2, Boolean.FALSE);
            }
        }
    }

    public final void g(z77 z77Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final z77 z77Var2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        x9c x9cVar;
        v9c v9cVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        x9c x9cVar2;
        z77 z77Var3;
        if (z77Var != null && (message = z77Var.k) != null) {
            final long B0 = z77.B0(message);
            z77 z77Var4 = null;
            r7 = null;
            r7 = null;
            String str = null;
            if (z) {
                TLRPC.Message message2 = z77Var.k;
                if (message2.summarizedOpen && message2.summaryText == null && !A(z77.B0(message2))) {
                    p9c p9cVar = new p9c(this, z77Var, B0, (byte) 0);
                    B0 = B0;
                    F(z77Var, null, p9cVar);
                }
            }
            if (u(B0)) {
                if (!z2 && (z77Var3 = z77Var.C) != null) {
                    g(z77Var3, z, true);
                }
                if (x(z77Var)) {
                    if (!A(B0)) {
                        TLRPC.Message message3 = z77Var.k;
                        if (message3 != null) {
                            if (!TextUtils.isEmpty(message3.message)) {
                                str = z77Var.k.message;
                            } else if (z77Var.D == 36 && !TextUtils.isEmpty(z77Var.v)) {
                                str = z77Var.v.toString();
                            }
                        }
                        if (x(z77Var) && z77Var.k != null && !TextUtils.isEmpty(str)) {
                            TLRPC.Message message4 = z77Var.k;
                            if (message4.originalLanguage != null) {
                                e(z77Var);
                                return;
                            }
                            long B02 = z77.B0(message4);
                            int hash = Objects.hash(Long.valueOf(z77.B0(z77Var.k)), Integer.valueOf(z77Var.e1()));
                            if (!s(B02) && !this.w.contains(Integer.valueOf(hash))) {
                                this.w.add(Integer.valueOf(hash));
                                Utilities.d.c(new h9c(this, str, z77Var, B02, hash, (byte) 0));
                            }
                        }
                    } else if (!y(B0)) {
                        String l = l(B0);
                        if (!z2 && z77Var.D != 36) {
                            TLRPC.Message message5 = z77Var.k;
                            if (message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) {
                                tL_textWithEntities2 = message5.translatedVoiceTranscription;
                            } else {
                                tL_textWithEntities2 = message5.translatedText;
                            }
                            if ((tL_textWithEntities2 == null && message5.translatedPoll == null) || (((x9cVar2 = message5.translatedPoll) != null && !x9c.b(z77Var, x9cVar2)) || !l.equals(z77Var.k.translatedToLanguage))) {
                                int e1 = z77Var.e1();
                                HashMap hashMap = (HashMap) this.f.get(Long.valueOf(B0));
                                if (hashMap != null) {
                                    z77Var4 = (z77) hashMap.get(Integer.valueOf(e1));
                                }
                                if (z77Var4 != null) {
                                    TLRPC.Message message6 = z77Var.k;
                                    TLRPC.Message message7 = z77Var4.k;
                                    message6.translatedToLanguage = message7.translatedToLanguage;
                                    message6.translatedText = message7.translatedText;
                                    message6.translatedPoll = message7.translatedPoll;
                                    z77Var2 = z77Var4;
                                    if (!z && A(B0)) {
                                        int i = z77Var2.D;
                                        TLRPC.Message message8 = z77Var2.k;
                                        if (i == 36) {
                                            if (message8.translatedRichMessage == null || !l.equals(message8.translatedToLanguage)) {
                                                kr7.f(this.currentAccount).k(kr7.N1, z77Var2);
                                                khc khcVar = new khc(this) {
                                                    public final aac b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override
                                                    public final void a(Object obj, Object obj2, Object obj3) {
                                                        byte b = r6;
                                                        long j = B0;
                                                        boolean z3 = z2;
                                                        z77 z77Var5 = z77Var2;
                                                        aac aacVar = this.b;
                                                        switch (b) {
                                                            case 0:
                                                                Integer num = (Integer) obj;
                                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                String str2 = (String) obj3;
                                                                if (z77Var5.e1() != num.intValue()) {
                                                                    zd4.d("wtf, asked to translate " + z77Var5.e1() + " rich message but got " + num + "!");
                                                                }
                                                                TLRPC.Message message9 = z77Var5.k;
                                                                message9.translatedToLanguage = str2;
                                                                message9.translatedText = null;
                                                                message9.translatedVoiceTranscription = null;
                                                                message9.translatedPoll = null;
                                                                message9.translatedRichMessage = richMessage;
                                                                if (z3) {
                                                                    aacVar.B(z77Var5);
                                                                }
                                                                aacVar.getMessagesStorage().Z1(j, z77Var5.k);
                                                                kr7.f(aacVar.currentAccount).k(129, z77Var5);
                                                                ArrayList arrayList = (ArrayList) aacVar.n.S.f(j);
                                                                if (arrayList != null) {
                                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                        z77 z77Var6 = (z77) arrayList.get(i2);
                                                                        if (z77Var6 != null && z77Var6.e1() == z77Var5.e1()) {
                                                                            TLRPC.Message message10 = z77Var6.k;
                                                                            message10.translatedToLanguage = str2;
                                                                            message10.translatedRichMessage = richMessage;
                                                                            if (z77Var6.f6(false)) {
                                                                                kr7.f(aacVar.currentAccount).k(2, 0);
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
                                                                x9c x9cVar3 = (x9c) obj2;
                                                                String str3 = (String) obj3;
                                                                if (z77Var5.e1() != num2.intValue()) {
                                                                    zd4.d("wtf, asked to translate " + z77Var5.e1() + " poll but got " + num2 + "!");
                                                                }
                                                                TLRPC.Message message11 = z77Var5.k;
                                                                message11.translatedToLanguage = str3;
                                                                message11.translatedText = null;
                                                                message11.translatedVoiceTranscription = null;
                                                                message11.translatedPoll = x9cVar3;
                                                                if (z3) {
                                                                    aacVar.B(z77Var5);
                                                                }
                                                                aacVar.getMessagesStorage().Z1(j, z77Var5.k);
                                                                kr7.f(aacVar.currentAccount).k(129, z77Var5);
                                                                ArrayList arrayList2 = (ArrayList) aacVar.n.S.f(j);
                                                                if (arrayList2 != null) {
                                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                        z77 z77Var7 = (z77) arrayList2.get(i3);
                                                                        if (z77Var7 != null && z77Var7.e1() == z77Var5.e1()) {
                                                                            TLRPC.Message message12 = z77Var7.k;
                                                                            message12.translatedToLanguage = str3;
                                                                            message12.translatedText = null;
                                                                            message12.translatedVoiceTranscription = null;
                                                                            message12.translatedPoll = x9cVar3;
                                                                            if (z77Var7.f6(false)) {
                                                                                kr7.f(aacVar.currentAccount).k(2, 0);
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
                                                if (z77Var2.k != null && z77Var2.e1() >= 0) {
                                                    TLRPC.Message message9 = z77Var2.k;
                                                    if (message9.rich_message != null) {
                                                        long B03 = z77.B0(message9);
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
                                                                v9cVar = new v9c();
                                                                arrayList.add(v9cVar);
                                                            } else {
                                                                v9cVar = (v9c) arrayList.get(arrayList.size() - 1);
                                                            }
                                                            if (v9cVar.b.contains(Integer.valueOf(z77Var2.e1()))) {
                                                                return;
                                                            }
                                                            if (v9cVar.b.size() + 1 >= 20) {
                                                                gl.r(v9cVar.a);
                                                                gl.d3(v9cVar.a);
                                                                v9cVar = new v9c();
                                                                arrayList.add(v9cVar);
                                                            }
                                                            hab habVar = v9cVar.a;
                                                            if (habVar != null) {
                                                                gl.r(habVar);
                                                            }
                                                            this.x.add(Integer.valueOf(z77Var2.e1()));
                                                            v9cVar.b.add(Integer.valueOf(z77Var2.e1()));
                                                            zd4.b("pending translation +" + z77Var2.e1() + " rich message");
                                                            v9cVar.c.add(khcVar);
                                                            v9cVar.d = l;
                                                            v9c v9cVar2 = v9cVar;
                                                            hab habVar2 = new hab(this, B03, v9cVar2, (byte) 9);
                                                            v9cVar2.a = habVar2;
                                                            gl.e3(habVar2, v9cVar2.e);
                                                            v9cVar2.e /= 2;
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
                                                F(z77Var2, l, new r9c(this, z77Var2, l, B0, (byte) 0));
                                                return;
                                            }
                                            return;
                                        } else {
                                            if (message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) {
                                                tL_textWithEntities = message8.translatedVoiceTranscription;
                                            } else {
                                                tL_textWithEntities = message8.translatedText;
                                            }
                                            if ((tL_textWithEntities == null && message8.translatedPoll == null) || (((x9cVar = message8.translatedPoll) != null && !x9c.b(z77Var2, x9cVar)) || !l.equals(z77Var2.k.translatedToLanguage))) {
                                                kr7.f(this.currentAccount).k(kr7.N1, z77Var2);
                                                if (z77.m1(z77Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                                    E(z77Var2, l, new khc(this) {
                                                        public final aac b;

                                                        {
                                                            this.b = this;
                                                        }

                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3) {
                                                            byte b = r6;
                                                            long j = B0;
                                                            boolean z3 = z2;
                                                            z77 z77Var5 = z77Var2;
                                                            aac aacVar = this.b;
                                                            switch (b) {
                                                                case 0:
                                                                    Integer num = (Integer) obj;
                                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                                    String str2 = (String) obj3;
                                                                    if (z77Var5.e1() != num.intValue()) {
                                                                        zd4.d("wtf, asked to translate " + z77Var5.e1() + " rich message but got " + num + "!");
                                                                    }
                                                                    TLRPC.Message message92 = z77Var5.k;
                                                                    message92.translatedToLanguage = str2;
                                                                    message92.translatedText = null;
                                                                    message92.translatedVoiceTranscription = null;
                                                                    message92.translatedPoll = null;
                                                                    message92.translatedRichMessage = richMessage;
                                                                    if (z3) {
                                                                        aacVar.B(z77Var5);
                                                                    }
                                                                    aacVar.getMessagesStorage().Z1(j, z77Var5.k);
                                                                    kr7.f(aacVar.currentAccount).k(129, z77Var5);
                                                                    ArrayList arrayList3 = (ArrayList) aacVar.n.S.f(j);
                                                                    if (arrayList3 != null) {
                                                                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                            z77 z77Var6 = (z77) arrayList3.get(i2);
                                                                            if (z77Var6 != null && z77Var6.e1() == z77Var5.e1()) {
                                                                                TLRPC.Message message10 = z77Var6.k;
                                                                                message10.translatedToLanguage = str2;
                                                                                message10.translatedRichMessage = richMessage;
                                                                                if (z77Var6.f6(false)) {
                                                                                    kr7.f(aacVar.currentAccount).k(2, 0);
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
                                                                    x9c x9cVar3 = (x9c) obj2;
                                                                    String str3 = (String) obj3;
                                                                    if (z77Var5.e1() != num2.intValue()) {
                                                                        zd4.d("wtf, asked to translate " + z77Var5.e1() + " poll but got " + num2 + "!");
                                                                    }
                                                                    TLRPC.Message message11 = z77Var5.k;
                                                                    message11.translatedToLanguage = str3;
                                                                    message11.translatedText = null;
                                                                    message11.translatedVoiceTranscription = null;
                                                                    message11.translatedPoll = x9cVar3;
                                                                    if (z3) {
                                                                        aacVar.B(z77Var5);
                                                                    }
                                                                    aacVar.getMessagesStorage().Z1(j, z77Var5.k);
                                                                    kr7.f(aacVar.currentAccount).k(129, z77Var5);
                                                                    ArrayList arrayList22 = (ArrayList) aacVar.n.S.f(j);
                                                                    if (arrayList22 != null) {
                                                                        for (int i3 = 0; i3 < arrayList22.size(); i3++) {
                                                                            z77 z77Var7 = (z77) arrayList22.get(i3);
                                                                            if (z77Var7 != null && z77Var7.e1() == z77Var5.e1()) {
                                                                                TLRPC.Message message12 = z77Var7.k;
                                                                                message12.translatedToLanguage = str3;
                                                                                message12.translatedText = null;
                                                                                message12.translatedVoiceTranscription = null;
                                                                                message12.translatedPoll = x9cVar3;
                                                                                if (z77Var7.f6(false)) {
                                                                                    kr7.f(aacVar.currentAccount).k(2, 0);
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
                                                    G(z77Var2, l, new mhc() {
                                                        @Override
                                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                            Boolean bool = (Boolean) obj;
                                                            Integer num = (Integer) obj2;
                                                            TLRPC.TL_textWithEntities tL_textWithEntities3 = (TLRPC.TL_textWithEntities) obj3;
                                                            String str2 = (String) obj4;
                                                            z77 z77Var5 = z77Var2;
                                                            if (z77Var5.e1() != num.intValue()) {
                                                                zd4.d("wtf, asked to translate " + z77Var5.e1() + " but got " + num + "!");
                                                            }
                                                            z77Var5.k.translatedToLanguage = str2;
                                                            boolean booleanValue = bool.booleanValue();
                                                            TLRPC.Message message10 = z77Var5.k;
                                                            if (booleanValue) {
                                                                message10.translatedVoiceTranscription = tL_textWithEntities3;
                                                            } else {
                                                                message10.translatedText = tL_textWithEntities3;
                                                            }
                                                            message10.translatedPoll = null;
                                                            aac aacVar = aac.this;
                                                            if (z2) {
                                                                aacVar.B(z77Var5);
                                                            }
                                                            ui7 messagesStorage = aacVar.getMessagesStorage();
                                                            TLRPC.Message message11 = z77Var5.k;
                                                            long j = B0;
                                                            messagesStorage.Z1(j, message11);
                                                            kr7.f(aacVar.currentAccount).k(kr7.M1, z77Var5);
                                                            ArrayList arrayList3 = (ArrayList) aacVar.n.S.f(j);
                                                            if (arrayList3 != null) {
                                                                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                                                    z77 z77Var6 = (z77) arrayList3.get(i2);
                                                                    if (z77Var6 != null && z77Var6.e1() == z77Var5.e1()) {
                                                                        z77Var6.k.translatedToLanguage = str2;
                                                                        boolean booleanValue2 = bool.booleanValue();
                                                                        TLRPC.Message message12 = z77Var6.k;
                                                                        if (booleanValue2) {
                                                                            message12.translatedVoiceTranscription = tL_textWithEntities3;
                                                                        } else {
                                                                            message12.translatedText = tL_textWithEntities3;
                                                                        }
                                                                        message12.translatedPoll = null;
                                                                        if (z77Var6.f6(false)) {
                                                                            kr7.f(aacVar.currentAccount).k(2, 0);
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
                                                B(z77Var2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z77Var2 = z77Var;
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
                        w9c w9cVar = (w9c) obj;
                        gl.r(w9cVar.a);
                        if (w9cVar.h != -1) {
                            getConnectionsManager().cancelRequest(w9cVar.h, true);
                            ArrayList arrayList2 = w9cVar.b;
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
                        w9c w9cVar2 = (w9c) obj3;
                        gl.r(w9cVar2.a);
                        if (w9cVar2.h != -1) {
                            getConnectionsManager().cancelRequest(w9cVar2.h, true);
                            ArrayList arrayList4 = w9cVar2.b;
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
                        u9c u9cVar = (u9c) obj5;
                        gl.r(u9cVar.a);
                        if (u9cVar.h != -1) {
                            getConnectionsManager().cancelRequest(u9cVar.h, true);
                            ArrayList arrayList6 = u9cVar.b;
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
                        v9c v9cVar = (v9c) obj7;
                        gl.r(v9cVar.a);
                        if (v9cVar.f != -1) {
                            getConnectionsManager().cancelRequest(v9cVar.f, true);
                            ArrayList arrayList8 = v9cVar.b;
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
        fg7.s1(this.currentAccount).Y3.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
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

    public final void j(z77 z77Var, cq2 cq2Var) {
        TLRPC.Message message = z77Var.k;
        if (message != null && !TextUtils.isEmpty(message.message)) {
            if (!TextUtils.isEmpty(z77Var.k.originalLanguage)) {
                cq2Var.a(z77Var.k.originalLanguage);
                return;
            }
            h21 h21Var = new h21(z77Var);
            HashSet hashSet = this.L;
            if (!hashSet.contains(h21Var)) {
                hashSet.add(h21Var);
                ixe.b(z77Var.k.message, new g9c(this, z77Var, h21Var, cq2Var), new g9c(this, z77Var, h21Var, cq2Var), false);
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
                ixe.b(storyItem.caption, new o9c(this, storyItem, obj), new o9c(this, storyItem, obj), false);
            }
        }
    }

    public final String l(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = r8c.B0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = i();
        }
        if ("nb".equals(str)) {
            return "no";
        }
        return str;
    }

    public final void o(z77 z77Var) {
        TLRPC.Message message = z77Var.k;
        if (message != null) {
            long B0 = z77.B0(message);
            if (!u(B0)) {
                return;
            }
            TLRPC.Message message2 = z77Var.k;
            message2.translatedToLanguage = null;
            message2.translatedText = null;
            message2.translatedVoiceTranscription = null;
            message2.translatedPoll = null;
            message2.summaryText = null;
            message2.translatedSummaryText = null;
            message2.translatedSummaryLanguage = null;
            getMessagesStorage().Z1(B0, z77Var.k);
            gl.d3(new xf2(this, z77Var, B0, (byte) 8));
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
            bool = Boolean.valueOf(this.n.Y3.getBoolean("translate_button", fg7.e1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean s(long j) {
        if (this.b.contains(Long.valueOf(j)) && u(j) && !bh3.B(j) && getUserConfig().e() != j) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        if (q() && yfc.h(this.currentAccount).p()) {
            return true;
        }
        return false;
    }

    public final boolean u(long j) {
        if (!q()) {
            return false;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (!yfc.h(this.currentAccount).p()) {
            if (M0 == null || !M0.autotranslation) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean v(String str) {
        if (getUserConfig().p()) {
            return wi9.b0().contains(str);
        }
        try {
            return TextUtils.equals(ue6.D0().B.f, str);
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

    public final boolean z(defpackage.z77 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aac.z(z77):boolean");
    }
}
