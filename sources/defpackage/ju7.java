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
public final class ju7 {
    public static final ju7[] j = new ju7[4];
    public static final String[] k = {"ai", "psychology", "politics", "crypto", "biotech", "games", "sport", "health", "inspiration"};
    public boolean c;
    public boolean d;
    public String e;
    public HashSet f;
    public d8d h;
    public boolean i;
    public boolean a = true;
    public final HashSet b = new HashSet();
    public final ArrayList g = new ArrayList();

    public static void a(int i, m0c m0cVar) {
        HashSet hashSet;
        if (m0cVar != null) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                nm.h3(new sk7(i, m0cVar, (byte) 3));
                return;
            }
            if (m0cVar.exclude_archive && !gj7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
                gj7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!m0cVar.filter_ids.isEmpty() && !gj7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
                gj7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(m0cVar.for_you_translate_to_lang) && !gj7.w1(i).d4.getBoolean("news_tr_answered", false)) {
                gj7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            ju7 e = e(i);
            boolean z = !m0cVar.exclude_archive;
            HashSet hashSet2 = new HashSet(m0cVar.filter_ids);
            String str = m0cVar.for_you_translate_to_lang;
            boolean isEmpty = TextUtils.isEmpty(str);
            boolean z2 = !isEmpty;
            if (m0cVar.for_you_do_not_translate_langs == null) {
                hashSet = null;
            } else {
                hashSet = new HashSet(m0cVar.for_you_do_not_translate_langs);
            }
            boolean z3 = e.a;
            HashSet hashSet3 = e.b;
            if (z == z3 && hashSet2.equals(hashSet3) && m0cVar.open_added == e.c && z2 == e.d && (isEmpty || str.equals(e.e))) {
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
            e.c = m0cVar.open_added;
            e.d = z2;
            if (!isEmpty) {
                e.e = str;
            }
            e.f = hashSet;
            e.q(i);
            yv7.f(i).k(yv7.R, new Object[0]);
        }
    }

    public static int b(int i) {
        gj7 w1 = gj7.w1(i);
        ArrayList Y0 = w1.Y0(1);
        int size = Y0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = Y0.get(i3);
            i3++;
            yxb yxbVar = (yxb) obj;
            if (yxbVar != null) {
                long j2 = yxbVar.id;
                if (j2 < 0) {
                    tub O0 = w1.O0(Long.valueOf(-j2));
                    if (pe2.V(O0) && !pe2.r0(O0)) {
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
                        String i2 = zu7.i(locale);
                        if (!i2.isEmpty() && yye.G0(i2, null, null) != null) {
                            hashSet.add(i2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
        hashSet.remove(zu7.l(i));
        return hashSet;
    }

    public static ArrayList d(int i) {
        gj7 w1 = gj7.w1(i);
        j5 a = j5.a(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(w1.y);
        ArrayList V0 = w1.V0();
        int size = V0.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            ni7 ni7Var = (ni7) V0.get(i2);
            if (i(ni7Var)) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        int i5 = i4 + 1;
                        yxb yxbVar = (yxb) arrayList2.get(i4);
                        if (yxbVar != null) {
                            long j2 = yxbVar.id;
                            if (j2 < 0 && pe2.V(w1.O0(Long.valueOf(-j2))) && ni7Var.b(a, yxbVar.id, yxbVar, true)) {
                                arrayList.add(ni7Var);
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

    public static ju7 e(int i) {
        ju7[] ju7VarArr = j;
        if (ju7VarArr[i] == null) {
            ju7 ju7Var = new ju7();
            ju7VarArr[i] = ju7Var;
            String str = null;
            String string = gj7.w1(i).d4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    ju7Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        ju7Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    ju7Var.c = serializedData.readBool(false);
                    ju7Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    if (!readString.isEmpty()) {
                        str = readString;
                    }
                    ju7Var.e = str;
                    if (serializedData.readBool(false)) {
                        ju7Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i3 = 0; i3 < readInt322; i3++) {
                            ju7Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
        return ju7VarArr[i];
    }

    public static d8d f(int i) {
        ju7 e = e(i);
        if (!e.i) {
            e.i = true;
            String string = gj7.w1(i).d4.getString("news_interests_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    c8d a = c8d.a(serializedData, serializedData.readInt32(false), false);
                    if (a instanceof d8d) {
                        e.h = (d8d) a;
                    }
                    serializedData.cleanup();
                } catch (Exception e2) {
                    tg4.g(e2, true);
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
        yxb yxbVar;
        gj7 w1 = gj7.w1(i);
        tub O0 = w1.O0(Long.valueOf(-j2));
        if (O0 != null && !O0.in_news && (yxbVar = (yxb) w1.W.f(j2)) != null) {
            if (yxbVar.folder_id != 1 || e(i).a) {
                HashSet hashSet = e(i).b;
                if (!hashSet.isEmpty()) {
                    j5 a = j5.a(i);
                    ArrayList V0 = w1.V0();
                    int size = V0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        ni7 ni7Var = (ni7) V0.get(i2);
                        if (ni7Var != null && hashSet.contains(Integer.valueOf(ni7Var.a))) {
                            long j3 = j2;
                            if (!ni7Var.b(a, j3, yxbVar, true)) {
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

    public static boolean i(ni7 ni7Var) {
        if (ni7Var != null && !ni7Var.d() && !ni7Var.p) {
            if ((ni7Var.g & (gj7.B5 | 96)) == 0) {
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
                f8d f8dVar = (f8d) arrayList2.get(i2);
                String str2 = f8dVar.title;
                if (str2 != null && str2.trim().equalsIgnoreCase(str)) {
                    arrayList.add(f8dVar);
                    arrayList2.remove(i2);
                    break;
                }
                i2++;
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static void k(int i, d8f d8fVar) {
        ArrayList<String> arrayList;
        ju7 e = e(i);
        ?? tLMethod = new TLMethod();
        if (e.d) {
            tLMethod.translate_to_lang = zu7.l(i);
        }
        if (e.f == null) {
            arrayList = new ArrayList<>();
        } else {
            arrayList = new ArrayList<>(e.f);
        }
        tLMethod.do_not_translate_langs = arrayList;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hu7(i, d8fVar, (byte) 1));
    }

    public static void l(int i, d8f d8fVar) {
        ju7 e = e(i);
        ?? tLMethod = new TLMethod();
        tLMethod.filter_id = 0;
        tLMethod.limit = 1;
        ?? tLObject = new TLObject();
        tLMethod.settings = tLObject;
        tLObject.exclude_archive = !e.a;
        tLObject.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hu7(i, d8fVar, (byte) 0));
    }

    public static void m(int i, long j2, d8f d8fVar, boolean z) {
        tub R;
        if (z) {
            ArrayList arrayList = e(i).g;
            arrayList.remove(Long.valueOf(j2));
            arrayList.add(0, Long.valueOf(j2));
        } else {
            e(i).g.remove(Long.valueOf(j2));
        }
        gj7 w1 = gj7.w1(i);
        if (w1.O0(Long.valueOf(j2)) == null && (R = xl7.b0(i).R(j2)) != null) {
            w1.h4(R, true);
        }
        h2c j1 = w1.j1(j2);
        if (j1 instanceof j2c) {
            d8fVar.a(null);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.channel = j1;
        tLMethod.hidden = z;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new g86(i, j2, d8fVar, z));
    }

    public static void n(int i, HashSet hashSet, HashSet hashSet2) {
        if (!gj7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
            gj7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        ju7 e = e(i);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.q(i);
    }

    public static void o(int i, HashSet hashSet) {
        ju7 e = e(i);
        e.f = new HashSet(hashSet);
        e.q(i);
    }

    public static m0c p(w7d w7dVar) {
        if (w7dVar instanceof x7d) {
            return ((x7d) w7dVar).settings;
        }
        if (w7dVar instanceof y7d) {
            return ((y7d) w7dVar).settings;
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
        gj7.w1(i).d4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }

    public final void r(int i) {
        SerializedData serializedData = new SerializedData();
        this.h.serializeToStream(serializedData);
        gj7.w1(i).d4.edit().putString("news_interests_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
