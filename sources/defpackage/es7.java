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
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class es7 {
    public static final es7[] h = new es7[4];
    public static final String[] i = {"ai", "psychology", "politics", "crypto", "biotech", "games", "sport", "health", "inspiration"};
    public boolean c;
    public boolean d;
    public String e;
    public HashSet f;
    public boolean a = true;
    public final HashSet b = new HashSet();
    public final ArrayList g = new ArrayList();

    public static void a(int i2, TL_feed.FeedSettings feedSettings) {
        HashSet hashSet;
        if (feedSettings != null) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                pl.e3(new yi7(i2, feedSettings, (byte) 3));
                return;
            }
            if (feedSettings.exclude_archive && !kh7.s1(i2).a4.getBoolean("news_src_archive_answered", false)) {
                kh7.s1(i2).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!feedSettings.filter_ids.isEmpty() && !kh7.s1(i2).a4.getBoolean("news_src_folders_answered", false)) {
                kh7.s1(i2).a4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(feedSettings.for_you_translate_to_lang) && !kh7.s1(i2).a4.getBoolean("news_tr_answered", false)) {
                kh7.s1(i2).a4.edit().putBoolean("news_tr_answered", true).apply();
            }
            es7 e = e(i2);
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
            e.o(i2);
            rt7.f(i2).k(rt7.R, new Object[0]);
        }
    }

    public static int b(int i2) {
        kh7 s1 = kh7.s1(i2);
        ArrayList W0 = s1.W0(1);
        int size = W0.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = W0.get(i4);
            i4++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dialog != null) {
                long j = dialog.id;
                if (j < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    if (ne2.V(M0) && !ne2.r0(M0)) {
                        i3++;
                    }
                }
            }
        }
        return i3;
    }

    public static HashSet c(int i2) {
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
                        String i3 = ts7.i(locale);
                        if (!i3.isEmpty() && dbc.F0(i3, null, null) != null) {
                            hashSet.add(i3);
                        }
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
        hashSet.remove(ts7.l(i2));
        return hashSet;
    }

    public static ArrayList d(int i2) {
        kh7 s1 = kh7.s1(i2);
        k5 a = k5.a(i2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(s1.y);
        ArrayList T0 = s1.T0();
        int size = T0.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            qg7 qg7Var = (qg7) T0.get(i3);
            if (qg7Var != null && !qg7Var.d() && !qg7Var.p) {
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        int i6 = i5 + 1;
                        TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i5);
                        if (dialog != null) {
                            long j = dialog.id;
                            if (j < 0 && ne2.V(s1.M0(Long.valueOf(-j))) && qg7Var.b(a, dialog.id, dialog, true)) {
                                arrayList.add(qg7Var);
                                break;
                            }
                        }
                        i5 = i6;
                    }
                }
            }
            i3 = i4;
        }
        return arrayList;
    }

    public static es7 e(int i2) {
        es7[] es7VarArr = h;
        if (es7VarArr[i2] == null) {
            es7 es7Var = new es7();
            es7VarArr[i2] = es7Var;
            String str = null;
            String string = kh7.s1(i2).a4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    es7Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i3 = 0; i3 < readInt32; i3++) {
                        es7Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    es7Var.c = serializedData.readBool(false);
                    es7Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    if (!readString.isEmpty()) {
                        str = readString;
                    }
                    es7Var.e = str;
                    if (serializedData.readBool(false)) {
                        es7Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i4 = 0; i4 < readInt322; i4++) {
                            es7Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        }
        return es7VarArr[i2];
    }

    public static HashSet f(int i2) {
        HashSet hashSet = e(i2).f;
        if (hashSet == null) {
            return null;
        }
        return new HashSet(hashSet);
    }

    public static boolean g(int i2, long j) {
        TLRPC.Dialog dialog;
        kh7 s1 = kh7.s1(i2);
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        if (M0 != null && !M0.in_news && (dialog = (TLRPC.Dialog) s1.T.f(j)) != null) {
            if (dialog.folder_id != 1 || e(i2).a) {
                HashSet hashSet = e(i2).b;
                if (!hashSet.isEmpty()) {
                    k5 a = k5.a(i2);
                    ArrayList T0 = s1.T0();
                    int size = T0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        int i4 = i3 + 1;
                        qg7 qg7Var = (qg7) T0.get(i3);
                        if (qg7Var != null && hashSet.contains(Integer.valueOf(qg7Var.a))) {
                            long j2 = j;
                            if (!qg7Var.b(a, j2, dialog, true)) {
                                j = j2;
                            }
                        }
                        i3 = i4;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static ArrayList h(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList);
        for (int i2 = 0; i2 < 9; i2++) {
            String str = i[i2];
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList3.size()) {
                    break;
                }
                TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) arrayList3.get(i3);
                String str2 = interestCategory.title;
                if (str2 != null && str2.trim().equalsIgnoreCase(str)) {
                    arrayList2.add(interestCategory);
                    arrayList3.remove(i3);
                    break;
                }
                i3++;
            }
        }
        arrayList2.addAll(arrayList3);
        return arrayList2;
    }

    public static void i(int i2, fkc fkcVar) {
        ArrayList<String> arrayList;
        es7 e = e(i2);
        TL_feed.TL_feed_setForYouSettings tL_feed_setForYouSettings = new TL_feed.TL_feed_setForYouSettings();
        if (e.d) {
            tL_feed_setForYouSettings.translate_to_lang = ts7.l(i2);
        }
        if (e.f == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = new ArrayList<>(e.f);
        }
        tL_feed_setForYouSettings.do_not_translate_langs = arrayList;
        ConnectionsManager.getInstance(i2).sendRequest(tL_feed_setForYouSettings, new cs7(i2, fkcVar, (byte) 1));
    }

    public static void j(int i2, fkc fkcVar) {
        es7 e = e(i2);
        TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
        tL_feed_getFeed.filter_id = 0;
        tL_feed_getFeed.limit = 1;
        TL_feed.FeedSourcesSettings feedSourcesSettings = new TL_feed.FeedSourcesSettings();
        tL_feed_getFeed.settings = feedSourcesSettings;
        feedSourcesSettings.exclude_archive = !e.a;
        feedSourcesSettings.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i2).sendRequest(tL_feed_getFeed, new cs7(i2, fkcVar, (byte) 0));
    }

    public static void k(int i2, long j, fkc fkcVar, boolean z) {
        TLRPC.Chat Q;
        if (z) {
            ArrayList arrayList = e(i2).g;
            arrayList.remove(Long.valueOf(j));
            arrayList.add(0, Long.valueOf(j));
        } else {
            e(i2).g.remove(Long.valueOf(j));
        }
        kh7 s1 = kh7.s1(i2);
        if (s1.M0(Long.valueOf(j)) == null && (Q = ak7.a0(i2).Q(j)) != null) {
            s1.b4(Q, true);
        }
        TLRPC.InputChannel h1 = s1.h1(j);
        if (h1 instanceof TLRPC.TL_inputChannelEmpty) {
            return;
        }
        TL_feed.TL_feed_setChannelHidden tL_feed_setChannelHidden = new TL_feed.TL_feed_setChannelHidden();
        tL_feed_setChannelHidden.channel = h1;
        tL_feed_setChannelHidden.hidden = z;
        ConnectionsManager.getInstance(i2).sendRequest(tL_feed_setChannelHidden, new p56(i2, j, fkcVar, z));
    }

    public static void l(int i2, HashSet hashSet, HashSet hashSet2) {
        if (!kh7.s1(i2).a4.getBoolean("news_src_folders_answered", false)) {
            kh7.s1(i2).a4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        es7 e = e(i2);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.o(i2);
    }

    public static void m(int i2, HashSet hashSet) {
        es7 e = e(i2);
        e.f = new HashSet(hashSet);
        e.o(i2);
    }

    public static TL_feed.FeedSettings n(TL_feed.FeedMessages feedMessages) {
        if (feedMessages instanceof TL_feed.TL_feedMessages) {
            return ((TL_feed.TL_feedMessages) feedMessages).settings;
        }
        if (feedMessages instanceof TL_feed.TL_feedMessagesNotModified) {
            return ((TL_feed.TL_feedMessagesNotModified) feedMessages).settings;
        }
        return null;
    }

    public final void o(int i2) {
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
        kh7.s1(i2).a4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
