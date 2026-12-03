package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
public final class kl5 {
    public final jl5 a;
    public final HashMap b;
    public final ArrayList c;
    public String d;

    public kl5(jl5 jl5Var, String str, Uri uri, int i) {
        this.a = jl5Var;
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

    public final us5 a() {
        return us5.q(this.b.keySet());
    }

    public final Uri b() {
        Uri uri = (Uri) this.b.get(this.d);
        uri.getClass();
        return uri;
    }
}
