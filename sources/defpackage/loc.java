package defpackage;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolvePhone;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
public final class loc {
    public final int a;
    public final LruCache b = new LruCache(100);
    public final HashMap c = new HashMap();

    public loc(int i) {
        this.a = i;
    }

    public final h6c a(String str, String str2, cqc cqcVar) {
        TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername;
        if (TextUtils.isEmpty(str2)) {
            LruCache lruCache = this.b;
            koc kocVar = (koc) lruCache.get(str);
            if (kocVar != null) {
                long j = kocVar.a;
                if (System.currentTimeMillis() - kocVar.b < 3600000) {
                    cqcVar.a(Long.valueOf(j));
                    zf4.b("resolve username from cache " + str + " " + j);
                    return null;
                }
                lruCache.remove(str);
            }
        }
        HashMap hashMap = this.c;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(cqcVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(cqcVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = bm.a;
        try {
            Double.parseDouble(str);
            TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
            tLMethod_contacts_resolvePhone.phone = str;
            tLMethod_contacts_resolveUsername = tLMethod_contacts_resolvePhone;
        } catch (NumberFormatException unused) {
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername2 = new TLMethod_contacts_resolveUsername();
            tLMethod_contacts_resolveUsername2.username = str;
            if (!TextUtils.isEmpty(str2)) {
                tLMethod_contacts_resolveUsername2.referer = str2;
            }
            tLMethod_contacts_resolveUsername = tLMethod_contacts_resolveUsername2;
        }
        return new h6c(this, str, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_contacts_resolveUsername, new nwa(this, str, (byte) 26)), (byte) 2);
    }

    public final void b(TLRPC.User user, TLRPC.User user2) {
        String str;
        if (user != null && user2 != null && (str = user.username) != null && !TextUtils.equals(str, user2.username)) {
            String str2 = user.username;
            LruCache lruCache = this.b;
            lruCache.remove(str2);
            String str3 = user2.username;
            if (str3 != null) {
                lruCache.put(str3, new koc(user2.id));
            }
        }
    }
}
