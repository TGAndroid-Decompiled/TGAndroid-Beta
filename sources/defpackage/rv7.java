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
import org.telegram.tgnet.TLObject;
public final class rv7 {
    public static final rv7[] j = new rv7[4];
    public static final String[] k = {"ai", "psychology", "politics", "crypto", "biotech", "games", "sport", "health", "inspiration"};
    public boolean c;
    public boolean d;
    public String e;
    public HashSet f;
    public xad h;
    public boolean i;
    public boolean a = true;
    public final HashSet b = new HashSet();
    public final ArrayList g = new ArrayList();

    public static void a(int i, d3c d3cVar) {
        HashSet hashSet;
        if (d3cVar != null) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                nm.h3(new yl7(i, d3cVar, (byte) 3));
                return;
            }
            if (d3cVar.exclude_archive && !mk7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
                mk7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!d3cVar.filter_ids.isEmpty() && !mk7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
                mk7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(d3cVar.for_you_translate_to_lang) && !mk7.w1(i).d4.getBoolean("news_tr_answered", false)) {
                mk7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            rv7 e = e(i);
            boolean z = !d3cVar.exclude_archive;
            HashSet hashSet2 = new HashSet(d3cVar.filter_ids);
            String str = d3cVar.for_you_translate_to_lang;
            boolean isEmpty = TextUtils.isEmpty(str);
            boolean z2 = !isEmpty;
            if (d3cVar.for_you_do_not_translate_langs == null) {
                hashSet = null;
            } else {
                hashSet = new HashSet(d3cVar.for_you_do_not_translate_langs);
            }
            boolean z3 = e.a;
            HashSet hashSet3 = e.b;
            if (z == z3 && hashSet2.equals(hashSet3) && d3cVar.open_added == e.c && z2 == e.d && (isEmpty || str.equals(e.e))) {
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
            e.c = d3cVar.open_added;
            e.d = z2;
            if (!isEmpty) {
                e.e = str;
            }
            e.f = hashSet;
            e.q(i);
            ex7.f(i).k(ex7.R, new Object[0]);
        }
    }

    public static int b(int i) {
        mk7 w1 = mk7.w1(i);
        ArrayList Y0 = w1.Y0(1);
        int size = Y0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = Y0.get(i3);
            i3++;
            g0c g0cVar = (g0c) obj;
            if (g0cVar != null) {
                long j2 = g0cVar.id;
                if (j2 < 0) {
                    bxb O0 = w1.O0(Long.valueOf(-j2));
                    if (qe2.V(O0) && !qe2.r0(O0)) {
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
                        String i2 = fw7.i(locale);
                        if (!i2.isEmpty() && h2f.H0(i2, null, null) != null) {
                            hashSet.add(i2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
        hashSet.remove(fw7.l(i));
        return hashSet;
    }

    public static ArrayList d(int i) {
        mk7 w1 = mk7.w1(i);
        j5 a = j5.a(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(w1.y);
        ArrayList V0 = w1.V0();
        int size = V0.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            sj7 sj7Var = (sj7) V0.get(i2);
            if (i(sj7Var)) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        int i5 = i4 + 1;
                        g0c g0cVar = (g0c) arrayList2.get(i4);
                        if (g0cVar != null) {
                            long j2 = g0cVar.id;
                            if (j2 < 0 && qe2.V(w1.O0(Long.valueOf(-j2))) && sj7Var.b(a, g0cVar.id, g0cVar, true)) {
                                arrayList.add(sj7Var);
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

    public static rv7 e(int i) {
        rv7[] rv7VarArr = j;
        if (rv7VarArr[i] == null) {
            rv7 rv7Var = new rv7();
            rv7VarArr[i] = rv7Var;
            String str = null;
            String string = mk7.w1(i).d4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    rv7Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        rv7Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    rv7Var.c = serializedData.readBool(false);
                    rv7Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    if (!readString.isEmpty()) {
                        str = readString;
                    }
                    rv7Var.e = str;
                    if (serializedData.readBool(false)) {
                        rv7Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i3 = 0; i3 < readInt322; i3++) {
                            rv7Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        return rv7VarArr[i];
    }

    public static xad f(int i) {
        rv7 e = e(i);
        if (!e.i) {
            e.i = true;
            String string = mk7.w1(i).d4.getString("news_interests_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    wad a = wad.a(serializedData, serializedData.readInt32(false), false);
                    if (a instanceof xad) {
                        e.h = (xad) a;
                    }
                    serializedData.cleanup();
                } catch (Exception e2) {
                    ug4.g(e2, true);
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
        g0c g0cVar;
        mk7 w1 = mk7.w1(i);
        bxb O0 = w1.O0(Long.valueOf(-j2));
        if (O0 != null && !O0.in_news && (g0cVar = (g0c) w1.W.f(j2)) != null) {
            if (g0cVar.folder_id != 1 || e(i).a) {
                HashSet hashSet = e(i).b;
                if (!hashSet.isEmpty()) {
                    j5 a = j5.a(i);
                    ArrayList V0 = w1.V0();
                    int size = V0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        sj7 sj7Var = (sj7) V0.get(i2);
                        if (sj7Var != null && hashSet.contains(Integer.valueOf(sj7Var.a))) {
                            long j3 = j2;
                            if (!sj7Var.b(a, j3, g0cVar, true)) {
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

    public static boolean i(sj7 sj7Var) {
        if (sj7Var != null && !sj7Var.d() && !sj7Var.p) {
            if ((sj7Var.g & (mk7.B5 | 96)) == 0) {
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
                zad zadVar = (zad) arrayList2.get(i2);
                String str2 = zadVar.title;
                if (str2 != null && str2.trim().equalsIgnoreCase(str)) {
                    arrayList.add(zadVar);
                    arrayList2.remove(i2);
                    break;
                }
                i2++;
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static void k(int i, ubf ubfVar) {
        ArrayList<String> arrayList;
        rv7 e = e(i);
        ?? tLMethod = new TLMethod();
        if (e.d) {
            tLMethod.translate_to_lang = fw7.l(i);
        }
        if (e.f == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = new ArrayList<>(e.f);
        }
        tLMethod.do_not_translate_langs = arrayList;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pv7(i, ubfVar, (byte) 1));
    }

    public static void l(int i, ubf ubfVar) {
        rv7 e = e(i);
        ?? tLMethod = new TLMethod();
        tLMethod.filter_id = 0;
        tLMethod.limit = 1;
        ?? tLObject = new TLObject();
        tLMethod.settings = tLObject;
        tLObject.exclude_archive = !e.a;
        tLObject.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pv7(i, ubfVar, (byte) 0));
    }

    public static void m(int i, long j2, ubf ubfVar, boolean z) {
        bxb S;
        if (z) {
            ArrayList arrayList = e(i).g;
            arrayList.remove(Long.valueOf(j2));
            arrayList.add(0, Long.valueOf(j2));
        } else {
            e(i).g.remove(Long.valueOf(j2));
        }
        mk7 w1 = mk7.w1(i);
        if (w1.O0(Long.valueOf(j2)) == null && (S = cn7.c0(i).S(j2)) != null) {
            w1.f4(S, true);
        }
        y4c j1 = w1.j1(j2);
        if (j1 instanceof a5c) {
            ubfVar.a(null);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1;
        tLMethod.hidden = z;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new j86(i, j2, ubfVar, z));
    }

    public static void n(int i, HashSet hashSet, HashSet hashSet2) {
        if (!mk7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
            mk7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        rv7 e = e(i);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.q(i);
    }

    public static void o(int i, HashSet hashSet) {
        rv7 e = e(i);
        e.f = new HashSet(hashSet);
        e.q(i);
    }

    public static d3c p(qad qadVar) {
        if (qadVar instanceof rad) {
            return ((rad) qadVar).settings;
        }
        if (qadVar instanceof sad) {
            return ((sad) qadVar).settings;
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
        mk7.w1(i).d4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }

    public final void r(int i) {
        SerializedData serializedData = new SerializedData();
        this.h.serializeToStream(serializedData);
        mk7.w1(i).d4.edit().putString("news_interests_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
