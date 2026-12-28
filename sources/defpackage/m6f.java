package defpackage;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class m6f {
    public final int a;
    public final LruCache b = new LruCache(100);
    public final HashMap c = new HashMap();

    public m6f(int i) {
        this.a = i;
    }

    public final ame a(String str, String str2, d8f d8fVar) {
        TLMethod<?> tLMethod;
        if (TextUtils.isEmpty(str2)) {
            LruCache lruCache = this.b;
            l6f l6fVar = (l6f) lruCache.get(str);
            if (l6fVar != null) {
                long j = l6fVar.a;
                if (System.currentTimeMillis() - l6fVar.b < 3600000) {
                    d8fVar.a(Long.valueOf(j));
                    tg4.b("resolve username from cache " + str + " " + j);
                    return null;
                }
                lruCache.remove(str);
            }
        }
        HashMap hashMap = this.c;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(d8fVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(d8fVar);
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
        return new ame(this, str, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ata(this, str, (byte) 25)), (byte) 4);
    }

    public final void b(qzc qzcVar, qzc qzcVar2) {
        String str;
        if (qzcVar != null && qzcVar2 != null && (str = qzcVar.username) != null && !TextUtils.equals(str, qzcVar2.username)) {
            String str2 = qzcVar.username;
            LruCache lruCache = this.b;
            lruCache.remove(str2);
            String str3 = qzcVar2.username;
            if (str3 != null) {
                lruCache.put(str3, new l6f(qzcVar2.id));
            }
        }
    }
}
