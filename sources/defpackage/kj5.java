package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
public final class kj5 {
    public final jj5 a;
    public final HashMap b;
    public final ArrayList c;
    public String d;

    public kj5(jj5 jj5Var, String str, Uri uri, int i) {
        this.a = jj5Var;
        HashMap hashMap = new HashMap();
        this.b = hashMap;
        hashMap.put(str, uri);
        this.d = str;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        if (i != -1) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    public final wq5 a() {
        return wq5.q(this.b.keySet());
    }

    public final Uri b() {
        Uri uri = (Uri) this.b.get(this.d);
        uri.getClass();
        return uri;
    }
}
