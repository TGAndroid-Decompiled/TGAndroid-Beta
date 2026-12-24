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
public final class u18 {
    public static final u18[] j = new u18[4];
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
                cn.g3(new ds7(i, feedSettings, (byte) 3));
                return;
            }
            if (feedSettings.exclude_archive && !pq7.v1(i).d4.getBoolean("news_src_archive_answered", false)) {
                pq7.v1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!feedSettings.filter_ids.isEmpty() && !pq7.v1(i).d4.getBoolean("news_src_folders_answered", false)) {
                pq7.v1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(feedSettings.for_you_translate_to_lang) && !pq7.v1(i).d4.getBoolean("news_tr_answered", false)) {
                pq7.v1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            u18 e = e(i);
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
            j38.f(i).k(j38.R, new Object[0]);
        }
    }

    public static int b(int i) {
        pq7 v1 = pq7.v1(i);
        ArrayList X0 = v1.X0(1);
        int size = X0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = X0.get(i3);
            i3++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dialog != null) {
                long j2 = dialog.id;
                if (j2 < 0) {
                    TLRPC.Chat N0 = v1.N0(Long.valueOf(-j2));
                    if (hh2.V(N0) && !hh2.r0(N0)) {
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
                        String i2 = j28.i(locale);
                        if (!i2.isEmpty() && voc.G0(i2, null, null) != null) {
                            hashSet.add(i2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
        hashSet.remove(j28.l(i));
        return hashSet;
    }

    public static ArrayList d(int i) {
        pq7 v1 = pq7.v1(i);
        k5 a = k5.a(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(v1.y);
        ArrayList U0 = v1.U0();
        int size = U0.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            vp7 vp7Var = (vp7) U0.get(i2);
            if (i(vp7Var)) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        int i5 = i4 + 1;
                        TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                        if (dialog != null) {
                            long j2 = dialog.id;
                            if (j2 < 0 && hh2.V(v1.N0(Long.valueOf(-j2))) && vp7Var.b(a, dialog.id, dialog, true)) {
                                arrayList.add(vp7Var);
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

    public static u18 e(int i) {
        u18[] u18VarArr = j;
        if (u18VarArr[i] == null) {
            u18 u18Var = new u18();
            u18VarArr[i] = u18Var;
            String str = null;
            String string = pq7.v1(i).d4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    u18Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        u18Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    u18Var.c = serializedData.readBool(false);
                    u18Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    if (!readString.isEmpty()) {
                        str = readString;
                    }
                    u18Var.e = str;
                    if (serializedData.readBool(false)) {
                        u18Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i3 = 0; i3 < readInt322; i3++) {
                            u18Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
        return u18VarArr[i];
    }

    public static TL_feed.TL_interestCategories f(int i) {
        u18 e = e(i);
        if (!e.i) {
            e.i = true;
            String string = pq7.v1(i).d4.getString("news_interests_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    TL_feed.InterestCategories TLdeserialize = TL_feed.InterestCategories.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    if (TLdeserialize instanceof TL_feed.TL_interestCategories) {
                        e.h = (TL_feed.TL_interestCategories) TLdeserialize;
                    }
                    serializedData.cleanup();
                } catch (Exception e2) {
                    tk4.g(e2, true);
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
        pq7 v1 = pq7.v1(i);
        TLRPC.Chat N0 = v1.N0(Long.valueOf(-j2));
        if (N0 != null && !N0.in_news && (dialog = (TLRPC.Dialog) v1.W.f(j2)) != null) {
            if (dialog.folder_id != 1 || e(i).a) {
                HashSet hashSet = e(i).b;
                if (!hashSet.isEmpty()) {
                    k5 a = k5.a(i);
                    ArrayList U0 = v1.U0();
                    int size = U0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        vp7 vp7Var = (vp7) U0.get(i2);
                        if (vp7Var != null && hashSet.contains(Integer.valueOf(vp7Var.a))) {
                            long j3 = j2;
                            if (!vp7Var.b(a, j3, dialog, true)) {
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

    public static boolean i(vp7 vp7Var) {
        if (vp7Var != null && !vp7Var.d() && !vp7Var.p) {
            if ((vp7Var.g & (pq7.B5 | 96)) == 0) {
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

    public static void k(int i, kyc kycVar) {
        ArrayList<String> arrayList;
        u18 e = e(i);
        TLMethod_feed_setForYouSettings tLMethod_feed_setForYouSettings = new TLMethod_feed_setForYouSettings();
        if (e.d) {
            tLMethod_feed_setForYouSettings.translate_to_lang = j28.l(i);
        }
        if (e.f == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = new ArrayList<>(e.f);
        }
        tLMethod_feed_setForYouSettings.do_not_translate_langs = arrayList;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setForYouSettings, new s18(i, kycVar, (byte) 1));
    }

    public static void l(int i, kyc kycVar) {
        u18 e = e(i);
        TLMethod_feed_getFeed tLMethod_feed_getFeed = new TLMethod_feed_getFeed();
        tLMethod_feed_getFeed.filter_id = 0;
        tLMethod_feed_getFeed.limit = 1;
        TL_feed.FeedSourcesSettings feedSourcesSettings = new TL_feed.FeedSourcesSettings();
        tLMethod_feed_getFeed.settings = feedSourcesSettings;
        feedSourcesSettings.exclude_archive = !e.a;
        feedSourcesSettings.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_getFeed, new s18(i, kycVar, (byte) 0));
    }

    public static void m(int i, long j2, kyc kycVar, boolean z) {
        TLRPC.Chat Q;
        if (z) {
            ArrayList arrayList = e(i).g;
            arrayList.remove(Long.valueOf(j2));
            arrayList.add(0, Long.valueOf(j2));
        } else {
            e(i).g.remove(Long.valueOf(j2));
        }
        pq7 v1 = pq7.v1(i);
        if (v1.N0(Long.valueOf(j2)) == null && (Q = et7.a0(i).Q(j2)) != null) {
            v1.f4(Q, true);
        }
        TLRPC.InputChannel i1 = v1.i1(j2);
        if (i1 instanceof TLRPC.TL_inputChannelEmpty) {
            kycVar.a(null);
            return;
        }
        TLMethod_feed_setChannelHidden tLMethod_feed_setChannelHidden = new TLMethod_feed_setChannelHidden();
        tLMethod_feed_setChannelHidden.channel = i1;
        tLMethod_feed_setChannelHidden.hidden = z;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setChannelHidden, new ke6(i, j2, kycVar, z));
    }

    public static void n(int i, HashSet hashSet, HashSet hashSet2) {
        if (!pq7.v1(i).d4.getBoolean("news_src_folders_answered", false)) {
            pq7.v1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        u18 e = e(i);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.q(i);
    }

    public static void o(int i, HashSet hashSet) {
        u18 e = e(i);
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
        pq7.v1(i).d4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }

    public final void r(int i) {
        SerializedData serializedData = new SerializedData();
        this.h.serializeToStream(serializedData);
        pq7.v1(i).d4.edit().putString("news_interests_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
