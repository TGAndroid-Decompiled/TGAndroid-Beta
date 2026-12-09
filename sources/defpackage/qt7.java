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
public final class qt7 {
    public static final qt7[] j = new qt7[4];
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
                bm.f3(new xh7(i, feedSettings, (byte) 4));
                return;
            }
            if (feedSettings.exclude_archive && !xi7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
                xi7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!feedSettings.filter_ids.isEmpty() && !xi7.s1(i).a4.getBoolean("news_src_folders_answered", false)) {
                xi7.s1(i).a4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(feedSettings.for_you_translate_to_lang) && !xi7.s1(i).a4.getBoolean("news_tr_answered", false)) {
                xi7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
            }
            qt7 e = e(i);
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
            dv7.f(i).k(dv7.R, new Object[0]);
        }
    }

    public static int b(int i) {
        xi7 s1 = xi7.s1(i);
        ArrayList W0 = s1.W0(1);
        int size = W0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = W0.get(i3);
            i3++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dialog != null) {
                long j2 = dialog.id;
                if (j2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j2));
                    if (we2.V(M0) && !we2.r0(M0)) {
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
                        String i2 = fu7.i(locale);
                        if (!i2.isEmpty() && dcc.F0(i2, null, null, false) != null) {
                            hashSet.add(i2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
        hashSet.remove(fu7.l(i));
        return hashSet;
    }

    public static ArrayList d(int i) {
        xi7 s1 = xi7.s1(i);
        k5 a = k5.a(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(s1.y);
        ArrayList T0 = s1.T0();
        int size = T0.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            di7 di7Var = (di7) T0.get(i2);
            if (i(di7Var)) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        int i5 = i4 + 1;
                        TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                        if (dialog != null) {
                            long j2 = dialog.id;
                            if (j2 < 0 && we2.V(s1.M0(Long.valueOf(-j2))) && di7Var.b(a, dialog.id, dialog, true)) {
                                arrayList.add(di7Var);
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

    public static qt7 e(int i) {
        qt7[] qt7VarArr = j;
        if (qt7VarArr[i] == null) {
            qt7 qt7Var = new qt7();
            qt7VarArr[i] = qt7Var;
            String str = null;
            String string = xi7.s1(i).a4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    qt7Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        qt7Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    qt7Var.c = serializedData.readBool(false);
                    qt7Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    if (!readString.isEmpty()) {
                        str = readString;
                    }
                    qt7Var.e = str;
                    if (serializedData.readBool(false)) {
                        qt7Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i3 = 0; i3 < readInt322; i3++) {
                            qt7Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
        return qt7VarArr[i];
    }

    public static TL_feed.TL_interestCategories f(int i) {
        qt7 e = e(i);
        if (!e.i) {
            e.i = true;
            String string = xi7.s1(i).a4.getString("news_interests_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    TL_feed.InterestCategories TLdeserialize = TL_feed.InterestCategories.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    if (TLdeserialize instanceof TL_feed.TL_interestCategories) {
                        e.h = (TL_feed.TL_interestCategories) TLdeserialize;
                    }
                    serializedData.cleanup();
                } catch (Exception e2) {
                    mf4.g(e2, true);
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
        xi7 s1 = xi7.s1(i);
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j2));
        if (M0 != null && !M0.in_news && (dialog = (TLRPC.Dialog) s1.T.f(j2)) != null) {
            if (dialog.folder_id != 1 || e(i).a) {
                HashSet hashSet = e(i).b;
                if (!hashSet.isEmpty()) {
                    k5 a = k5.a(i);
                    ArrayList T0 = s1.T0();
                    int size = T0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        di7 di7Var = (di7) T0.get(i2);
                        if (di7Var != null && hashSet.contains(Integer.valueOf(di7Var.a))) {
                            long j3 = j2;
                            if (!di7Var.b(a, j3, dialog, true)) {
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

    public static boolean i(di7 di7Var) {
        if (di7Var != null && !di7Var.d() && !di7Var.p) {
            if ((di7Var.g & (xi7.x5 | 96)) == 0) {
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

    public static void k(int i, glc glcVar) {
        ArrayList<String> arrayList;
        qt7 e = e(i);
        TL_feed.TL_feed_setForYouSettings tL_feed_setForYouSettings = new TL_feed.TL_feed_setForYouSettings();
        if (e.d) {
            tL_feed_setForYouSettings.translate_to_lang = fu7.l(i);
        }
        if (e.f == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = new ArrayList<>(e.f);
        }
        tL_feed_setForYouSettings.do_not_translate_langs = arrayList;
        ConnectionsManager.getInstance(i).sendRequest(tL_feed_setForYouSettings, new ot7(i, glcVar, (byte) 1));
    }

    public static void l(int i, glc glcVar) {
        qt7 e = e(i);
        TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
        tL_feed_getFeed.filter_id = 0;
        tL_feed_getFeed.limit = 1;
        TL_feed.FeedSourcesSettings feedSourcesSettings = new TL_feed.FeedSourcesSettings();
        tL_feed_getFeed.settings = feedSourcesSettings;
        feedSourcesSettings.exclude_archive = !e.a;
        feedSourcesSettings.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i).sendRequest(tL_feed_getFeed, new ot7(i, glcVar, (byte) 0));
    }

    public static void m(int i, long j2, glc glcVar, boolean z) {
        TLRPC.Chat Q;
        if (z) {
            ArrayList arrayList = e(i).g;
            arrayList.remove(Long.valueOf(j2));
            arrayList.add(0, Long.valueOf(j2));
        } else {
            e(i).g.remove(Long.valueOf(j2));
        }
        xi7 s1 = xi7.s1(i);
        if (s1.M0(Long.valueOf(j2)) == null && (Q = ml7.a0(i).Q(j2)) != null) {
            s1.b4(Q, true);
        }
        TLRPC.InputChannel h1 = s1.h1(j2);
        if (h1 instanceof TLRPC.TL_inputChannelEmpty) {
            return;
        }
        TL_feed.TL_feed_setChannelHidden tL_feed_setChannelHidden = new TL_feed.TL_feed_setChannelHidden();
        tL_feed_setChannelHidden.channel = h1;
        tL_feed_setChannelHidden.hidden = z;
        ConnectionsManager.getInstance(i).sendRequest(tL_feed_setChannelHidden, new b76(i, j2, glcVar, z));
    }

    public static void n(int i, HashSet hashSet, HashSet hashSet2) {
        if (!xi7.s1(i).a4.getBoolean("news_src_folders_answered", false)) {
            xi7.s1(i).a4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        qt7 e = e(i);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.q(i);
    }

    public static void o(int i, HashSet hashSet) {
        qt7 e = e(i);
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
        xi7.s1(i).a4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }

    public final void r(int i) {
        SerializedData serializedData = new SerializedData();
        this.h.serializeToStream(serializedData);
        xi7.s1(i).a4.edit().putString("news_interests_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
