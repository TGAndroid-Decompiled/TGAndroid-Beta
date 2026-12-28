package defpackage;

import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
public final class lq4 {
    public static lq4 b;
    public static lq4 c;
    public final SharedPreferences a;

    public lq4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(h50.h(i, i2, str, "_"), 0);
    }

    public static lq4 c(boolean z) {
        if (z) {
            lq4 lq4Var = c;
            if (lq4Var == null) {
                Point point = nm.q;
                lq4 lq4Var2 = new lq4("pip_round_", point.x, point.y);
                c = lq4Var2;
                return lq4Var2;
            }
            return lq4Var;
        }
        lq4 lq4Var3 = b;
        if (lq4Var3 == null) {
            Point point2 = nm.q;
            lq4 lq4Var4 = new lq4("pip_floating_", point2.x, point2.y);
            b = lq4Var4;
            return lq4Var4;
        }
        return lq4Var3;
    }

    public final void a(long j) {
        HashMap b2 = b();
        Integer num = (Integer) b2.get(Long.valueOf(j));
        Long valueOf = Long.valueOf(j);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        b2.put(valueOf, Integer.valueOf(i));
        f(b2);
    }

    public final HashMap b() {
        String[] split;
        HashMap hashMap = new HashMap();
        String string = this.a.getString("market_search_collections", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                int indexOf = str.indexOf(58);
                if (indexOf > 0) {
                    try {
                        hashMap.put(Long.valueOf(Long.parseLong(str.substring(0, indexOf))), Integer.valueOf(Integer.parseInt(str.substring(indexOf + 1))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashMap;
    }

    public final ArrayList d() {
        String[] split;
        ArrayList arrayList = new ArrayList();
        String string = this.a.getString("market_search_recent", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final void e(String str) {
        ArrayList d = d();
        boolean z = false;
        for (int size = d.size() - 1; size >= 0; size--) {
            if (((String) d.get(size)).equalsIgnoreCase(str)) {
                d.remove(size);
                z = true;
            }
        }
        if (z) {
            this.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
        }
    }

    public final void f(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
        }
        this.a.edit().putString("market_search_collections", sb.toString()).apply();
    }

    public lq4(int i) {
        this.a = gj7.w1(i).d4;
    }
}
