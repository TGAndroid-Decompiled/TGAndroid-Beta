package defpackage;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class eaf {
    public final int a;
    public final LruCache b = new LruCache(100);
    public final HashMap c = new HashMap();

    public eaf(int i) {
        this.a = i;
    }

    public final mre a(String str, String str2, ubf ubfVar) {
        TLMethod<?> tLMethod;
        if (TextUtils.isEmpty(str2)) {
            LruCache lruCache = this.b;
            daf dafVar = (daf) lruCache.get(str);
            if (dafVar != null) {
                long j = dafVar.a;
                if (System.currentTimeMillis() - dafVar.b < 3600000) {
                    ubfVar.a(Long.valueOf(j));
                    ug4.b("resolve username from cache " + str + " " + j);
                    return null;
                }
                lruCache.remove(str);
            }
        }
        HashMap hashMap = this.c;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(ubfVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(ubfVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = nm.a;
        try {
            Double.parseDouble(str);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.phone = str;
            tLMethod = tLMethod2;
        } catch (NumberFormatException unused) {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.username = str;
            if (!TextUtils.isEmpty(str2)) {
                tLMethod3.referer = str2;
            }
            tLMethod = tLMethod3;
        }
        return new mre(this, str, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sua(this, str, (byte) 26)), (byte) 3);
    }

    public final void b(k2d k2dVar, k2d k2dVar2) {
        String str;
        if (k2dVar != null && k2dVar2 != null && (str = k2dVar.username) != null && !TextUtils.equals(str, k2dVar2.username)) {
            String str2 = k2dVar.username;
            LruCache lruCache = this.b;
            lruCache.remove(str2);
            String str3 = k2dVar2.username;
            if (str3 != null) {
                lruCache.put(str3, new daf(k2dVar2.id));
            }
        }
    }
}
