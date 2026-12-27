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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class p18 {
    public static final p18[] j = new p18[4];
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

    public static void a(int i, i3c i3cVar) {
        HashSet hashSet;
        if (i3cVar != null) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                an.h3(new xr7(i, i3cVar, (byte) 3));
                return;
            }
            if (i3cVar.exclude_archive && !kq7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
                kq7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!i3cVar.filter_ids.isEmpty() && !kq7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
                kq7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(i3cVar.for_you_translate_to_lang) && !kq7.w1(i).d4.getBoolean("news_tr_answered", false)) {
                kq7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            p18 e = e(i);
            boolean z = !i3cVar.exclude_archive;
            HashSet hashSet2 = new HashSet(i3cVar.filter_ids);
            String str = i3cVar.for_you_translate_to_lang;
            boolean isEmpty = TextUtils.isEmpty(str);
            boolean z2 = !isEmpty;
            if (i3cVar.for_you_do_not_translate_langs == null) {
                hashSet = null;
            } else {
                hashSet = new HashSet(i3cVar.for_you_do_not_translate_langs);
            }
            boolean z3 = e.a;
            HashSet hashSet3 = e.b;
            if (z == z3 && hashSet2.equals(hashSet3) && i3cVar.open_added == e.c && z2 == e.d && (isEmpty || str.equals(e.e))) {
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
            e.c = i3cVar.open_added;
            e.d = z2;
            if (!isEmpty) {
                e.e = str;
            }
            e.f = hashSet;
            e.q(i);
            e38.f(i).k(e38.R, new Object[0]);
        }
    }

    public static int b(int i) {
        kq7 w1 = kq7.w1(i);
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
                    if (yg2.V(O0) && !yg2.r0(O0)) {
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
                        String i2 = e28.i(locale);
                        if (!i2.isEmpty() && a8e.G0(i2, null, null) != null) {
                            hashSet.add(i2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
        hashSet.remove(e28.l(i));
        return hashSet;
    }

    public static ArrayList d(int i) {
        kq7 w1 = kq7.w1(i);
        k5 a = k5.a(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(w1.y);
        ArrayList V0 = w1.V0();
        int size = V0.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            qp7 qp7Var = (qp7) V0.get(i2);
            if (i(qp7Var)) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        int i5 = i4 + 1;
                        TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                        if (dialog != null) {
                            long j2 = dialog.id;
                            if (j2 < 0 && yg2.V(w1.O0(Long.valueOf(-j2))) && qp7Var.b(a, dialog.id, dialog, true)) {
                                arrayList.add(qp7Var);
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

    public static p18 e(int i) {
        p18[] p18VarArr = j;
        if (p18VarArr[i] == null) {
            p18 p18Var = new p18();
            p18VarArr[i] = p18Var;
            String str = null;
            String string = kq7.w1(i).d4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    p18Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        p18Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    p18Var.c = serializedData.readBool(false);
                    p18Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    if (!readString.isEmpty()) {
                        str = readString;
                    }
                    p18Var.e = str;
                    if (serializedData.readBool(false)) {
                        p18Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i3 = 0; i3 < readInt322; i3++) {
                            p18Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        return p18VarArr[i];
    }

    public static TL_feed.TL_interestCategories f(int i) {
        p18 e = e(i);
        if (!e.i) {
            e.i = true;
            String string = kq7.w1(i).d4.getString("news_interests_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    TL_feed.InterestCategories TLdeserialize = TL_feed.InterestCategories.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    if (TLdeserialize instanceof TL_feed.TL_interestCategories) {
                        e.h = (TL_feed.TL_interestCategories) TLdeserialize;
                    }
                    serializedData.cleanup();
                } catch (Exception e2) {
                    mk4.g(e2, true);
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
        kq7 w1 = kq7.w1(i);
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
                        qp7 qp7Var = (qp7) V0.get(i2);
                        if (qp7Var != null && hashSet.contains(Integer.valueOf(qp7Var.a))) {
                            long j3 = j2;
                            if (!qp7Var.b(a, j3, dialog, true)) {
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

    public static boolean i(qp7 qp7Var) {
        if (qp7Var != null && !qp7Var.d() && !qp7Var.p) {
            if ((qp7Var.g & (kq7.B5 | 96)) == 0) {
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

    public static void k(int i, qhe qheVar) {
        ArrayList<String> arrayList;
        p18 e = e(i);
        ?? tLMethod = new TLMethod();
        if (e.d) {
            tLMethod.translate_to_lang = e28.l(i);
        }
        if (e.f == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = new ArrayList<>(e.f);
        }
        tLMethod.do_not_translate_langs = arrayList;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new n18(i, qheVar, (byte) 1));
    }

    public static void l(int i, qhe qheVar) {
        p18 e = e(i);
        ?? tLMethod = new TLMethod();
        tLMethod.filter_id = 0;
        tLMethod.limit = 1;
        TL_feed.FeedSourcesSettings feedSourcesSettings = new TL_feed.FeedSourcesSettings();
        tLMethod.settings = feedSourcesSettings;
        feedSourcesSettings.exclude_archive = !e.a;
        feedSourcesSettings.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new n18(i, qheVar, (byte) 0));
    }

    public static void m(int i, long j2, qhe qheVar, boolean z) {
        TLRPC.Chat R;
        if (z) {
            ArrayList arrayList = e(i).g;
            arrayList.remove(Long.valueOf(j2));
            arrayList.add(0, Long.valueOf(j2));
        } else {
            e(i).g.remove(Long.valueOf(j2));
        }
        kq7 w1 = kq7.w1(i);
        if (w1.O0(Long.valueOf(j2)) == null && (R = at7.b0(i).R(j2)) != null) {
            w1.h4(R, true);
        }
        TLRPC.InputChannel j1 = w1.j1(j2);
        if (j1 instanceof TLRPC.TL_inputChannelEmpty) {
            qheVar.a(null);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1;
        tLMethod.hidden = z;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new fe6(i, j2, qheVar, z));
    }

    public static void n(int i, HashSet hashSet, HashSet hashSet2) {
        if (!kq7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
            kq7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        p18 e = e(i);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.q(i);
    }

    public static void o(int i, HashSet hashSet) {
        p18 e = e(i);
        e.f = new HashSet(hashSet);
        e.q(i);
    }

    public static i3c p(tjc tjcVar) {
        if (tjcVar instanceof ujc) {
            return ((ujc) tjcVar).settings;
        }
        if (tjcVar instanceof vjc) {
            return ((vjc) tjcVar).settings;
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
        kq7.w1(i).d4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }

    public final void r(int i) {
        SerializedData serializedData = new SerializedData();
        this.h.serializeToStream(serializedData);
        kq7.w1(i).d4.edit().putString("news_interests_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
