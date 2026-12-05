package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
public final class tl5 {
    public final sl5 a;
    public final HashMap b;
    public final ArrayList c;
    public String d;

    public tl5(sl5 sl5Var, String str, Uri uri, int i) {
        this.a = sl5Var;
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

    public final dt5 a() {
        return dt5.q(this.b.keySet());
    }

    public final Uri b() {
        Uri uri = (Uri) this.b.get(this.d);
        uri.getClass();
        return uri;
    }
}
