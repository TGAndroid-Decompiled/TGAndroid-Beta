package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
public final class pi5 {
    public final oi5 a;
    public final HashMap b;
    public final ArrayList c;
    public String d;

    public pi5(oi5 oi5Var, String str, Uri uri, int i) {
        this.a = oi5Var;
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

    public final aq5 a() {
        return aq5.q(this.b.keySet());
    }

    public final Uri b() {
        Uri uri = (Uri) this.b.get(this.d);
        uri.getClass();
        return uri;
    }
}
