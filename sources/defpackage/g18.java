package defpackage;

import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tlgen.TLMethod_feed_getFeed;
import org.telegram.tlgen.TLMethod_feed_setChannelHidden;
import org.telegram.tlgen.TLMethod_feed_setForYouSettings;
public final class g18 {
    public static final g18[] j = new g18[4];
    public static final String[] k = {"ai", "psychology", "politics", "crypto", "biotech", "games", "sport", "health", "inspiration"};
    public boolean c;
    public boolean d;
    public String e;
    public HashSet f;
    public TL_feed.TL_interestCategories h;
    public boolean i;
    public boolean a = true;
    public final HashSet b = new HashSet();
    public final ArrayList g = new ArrayList();

    public static void a(int i, TL_feed.FeedSettings feedSettings) {
        HashSet hashSet;
        if (feedSettings != null) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                cn.g3(new pr7(i, feedSettings, (byte) 3));
                return;
            }
            if (feedSettings.exclude_archive && !cq7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
                cq7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!feedSettings.filter_ids.isEmpty() && !cq7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
                cq7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(feedSettings.for_you_translate_to_lang) && !cq7.w1(i).d4.getBoolean("news_tr_answered", false)) {
                cq7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            g18 e = e(i);
            boolean z = !feedSettings.exclude_archive;
            HashSet hashSet2 = new HashSet(feedSettings.filter_ids);
            String str = feedSettings.for_you_translate_to_lang;
            boolean isEmpty = TextUtils.isEmpty(str);
            boolean z2 = !isEmpty;
            if (feedSettings.for_you_do_not_translate_langs == null) {
                hashSet = null;
            } else {
                hashSet = new HashSet(feedSettings.for_you_do_not_translate_langs);
            }
            boolean z3 = e.a;
            HashSet hashSet3 = e.b;
            if (z == z3 && hashSet2.equals(hashSet3) && feedSettings.open_added == e.c && z2 == e.d && (isEmpty || str.equals(e.e))) {
                HashSet hashSet4 = e.f;
                if (hashSet == null) {
                    if (hashSet4 == null) {
                        return;
                    }
                } else if (hashSet.equals(hashSet4)) {
                    return;
                }
            }
            e.a = z;
            hashSet3.clear();
            hashSet3.addAll(hashSet2);
            e.c = feedSettings.open_added;
            e.d = z2;
            if (!isEmpty) {
                e.e = str;
            }
            e.f = hashSet;
            e.q(i);
            v28.f(i).k(v28.R, new Object[0]);
        }
    }

    public static int b(int i) {
        cq7 w1 = cq7.w1(i);
        ArrayList Y0 = w1.Y0(1);
        int size = Y0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = Y0.get(i3);
            i3++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dialog != null) {
                long j2 = dialog.id;
                if (j2 < 0) {
                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-j2));
                    if (fh2.V(O0) && !fh2.r0(O0)) {
                        i2++;
                    }
                }
            }
        }
        return i2;
    }

    public static HashSet c(int i) {
        String lowerCase;
        String locale;
        HashSet hashSet = new HashSet();
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
            for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                        if (Build.VERSION.SDK_INT >= 24 && !TextUtils.isEmpty(inputMethodSubtype.getLanguageTag())) {
                            locale = inputMethodSubtype.getLanguageTag();
                        } else {
                            locale = inputMethodSubtype.getLocale();
                        }
                        String i2 = w18.i(locale);
                        if (!i2.isEmpty() && onc.G0(i2, null, null) != null) {
                            hashSet.add(i2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (hashSet.isEmpty()) {
            String language = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(language)) {
                lowerCase = "en";
            } else {
                lowerCase = language.toLowerCase();
            }
            hashSet.add(lowerCase);
        }
        hashSet.remove(w18.l(i));
        return hashSet;
    }

    public static ArrayList d(int i) {
        cq7 w1 = cq7.w1(i);
        k5 a = k5.a(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(w1.y);
        ArrayList V0 = w1.V0();
        int size = V0.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            ip7 ip7Var = (ip7) V0.get(i2);
            if (i(ip7Var)) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        int i5 = i4 + 1;
                        TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                        if (dialog != null) {
                            long j2 = dialog.id;
                            if (j2 < 0 && fh2.V(w1.O0(Long.valueOf(-j2))) && ip7Var.b(a, dialog.id, dialog, true)) {
                                arrayList.add(ip7Var);
                                break;
                            }
                        }
                        i4 = i5;
                    }
                }
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static g18 e(int i) {
        g18[] g18VarArr = j;
        if (g18VarArr[i] == null) {
            g18 g18Var = new g18();
            g18VarArr[i] = g18Var;
            String str = null;
            String string = cq7.w1(i).d4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    g18Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        g18Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    g18Var.c = serializedData.readBool(false);
                    g18Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    if (!readString.isEmpty()) {
                        str = readString;
                    }
                    g18Var.e = str;
                    if (serializedData.readBool(false)) {
                        g18Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i3 = 0; i3 < readInt322; i3++) {
                            g18Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
        return g18VarArr[i];
    }

    public static TL_feed.TL_interestCategories f(int i) {
        g18 e = e(i);
        if (!e.i) {
            e.i = true;
            String string = cq7.w1(i).d4.getString("news_interests_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    TL_feed.InterestCategories TLdeserialize = TL_feed.InterestCategories.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    if (TLdeserialize instanceof TL_feed.TL_interestCategories) {
                        e.h = (TL_feed.TL_interestCategories) TLdeserialize;
                    }
                    serializedData.cleanup();
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
        }
        return e.h;
    }

    public static HashSet g(int i) {
        HashSet hashSet = e(i).f;
        if (hashSet == null) {
            return null;
        }
        return new HashSet(hashSet);
    }

    public static boolean h(int i, long j2) {
        TLRPC.Dialog dialog;
        cq7 w1 = cq7.w1(i);
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j2));
        if (O0 != null && !O0.in_news && (dialog = (TLRPC.Dialog) w1.W.f(j2)) != null) {
            if (dialog.folder_id != 1 || e(i).a) {
                HashSet hashSet = e(i).b;
                if (!hashSet.isEmpty()) {
                    k5 a = k5.a(i);
                    ArrayList V0 = w1.V0();
                    int size = V0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        ip7 ip7Var = (ip7) V0.get(i2);
                        if (ip7Var != null && hashSet.contains(Integer.valueOf(ip7Var.a))) {
                            long j3 = j2;
                            if (!ip7Var.b(a, j3, dialog, true)) {
                                j2 = j3;
                            }
                        }
                        i2 = i3;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean i(ip7 ip7Var) {
        if (ip7Var != null && !ip7Var.d() && !ip7Var.p) {
            if ((ip7Var.g & (cq7.B5 | 96)) == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList j(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        for (int i = 0; i < 9; i++) {
            String str = k[i];
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList2.size()) {
                    break;
                }
                TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) arrayList2.get(i2);
                String str2 = interestCategory.title;
                if (str2 != null && str2.trim().equalsIgnoreCase(str)) {
                    arrayList.add(interestCategory);
                    arrayList2.remove(i2);
                    break;
                }
                i2++;
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static void k(int i, cxc cxcVar) {
        ArrayList<String> arrayList;
        g18 e = e(i);
        TLMethod_feed_setForYouSettings tLMethod_feed_setForYouSettings = new TLMethod_feed_setForYouSettings();
        if (e.d) {
            tLMethod_feed_setForYouSettings.translate_to_lang = w18.l(i);
        }
        if (e.f == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = new ArrayList<>(e.f);
        }
        tLMethod_feed_setForYouSettings.do_not_translate_langs = arrayList;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setForYouSettings, new e18(i, cxcVar, (byte) 1));
    }

    public static void l(int i, cxc cxcVar) {
        g18 e = e(i);
        TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
        tLMethod_feed_getFeed.filter_id = 0;
        tLMethod_feed_getFeed.limit = 1;
        TL_feed.FeedSourcesSettings feedSourcesSettings = new TL_feed.FeedSourcesSettings();
        tLMethod_feed_getFeed.settings = feedSourcesSettings;
        feedSourcesSettings.exclude_archive = !e.a;
        feedSourcesSettings.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_getFeed, new e18(i, cxcVar, (byte) 0));
    }

    public static void m(int i, long j2, cxc cxcVar, boolean z) {
        TLRPC.Chat Q;
        if (z) {
            ArrayList arrayList = e(i).g;
            arrayList.remove(Long.valueOf(j2));
            arrayList.add(0, Long.valueOf(j2));
        } else {
            e(i).g.remove(Long.valueOf(j2));
        }
        cq7 w1 = cq7.w1(i);
        if (w1.O0(Long.valueOf(j2)) == null && (Q = qs7.a0(i).Q(j2)) != null) {
            w1.g4(Q, true);
        }
        TLRPC.InputChannel j1 = w1.j1(j2);
        if (j1 instanceof TLRPC.TL_inputChannelEmpty) {
            cxcVar.a(null);
            return;
        }
        TLMethod_feed_setChannelHidden tLMethod_feed_setChannelHidden = new TLMethod_feed_setChannelHidden();
        tLMethod_feed_setChannelHidden.channel = j1;
        tLMethod_feed_setChannelHidden.hidden = z;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setChannelHidden, new ke6(i, j2, cxcVar, z));
    }

    public static void n(int i, HashSet hashSet, HashSet hashSet2) {
        if (!cq7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
            cq7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        g18 e = e(i);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.q(i);
    }

    public static void o(int i, HashSet hashSet) {
        g18 e = e(i);
        e.f = new HashSet(hashSet);
        e.q(i);
    }

    public static TL_feed.FeedSettings p(TL_feed.FeedMessages feedMessages) {
        if (feedMessages instanceof TL_feed.TL_feedMessages) {
            return ((TL_feed.TL_feedMessages) feedMessages).settings;
        }
        if (feedMessages instanceof TL_feed.TL_feedMessagesNotModified) {
            return ((TL_feed.TL_feedMessagesNotModified) feedMessages).settings;
        }
        return null;
    }

    public final void q(int i) {
        boolean z;
        SerializedData serializedData = new SerializedData();
        serializedData.writeBool(this.a);
        HashSet hashSet = this.b;
        serializedData.writeInt32(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            serializedData.writeInt32(((Integer) it.next()).intValue());
        }
        serializedData.writeBool(this.c);
        serializedData.writeBool(this.d);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        if (this.f != null) {
            z = true;
        } else {
            z = false;
        }
        serializedData.writeBool(z);
        HashSet hashSet2 = this.f;
        if (hashSet2 != null) {
            serializedData.writeInt32(hashSet2.size());
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                serializedData.writeString((String) it2.next());
            }
        }
        cq7.w1(i).d4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }

    public final void r(int i) {
        SerializedData serializedData = new SerializedData();
        this.h.serializeToStream(serializedData);
        cq7.w1(i).d4.edit().putString("news_interests_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
