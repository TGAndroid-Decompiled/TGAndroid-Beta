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
public final class kvc {
    public final int a;
    public final LruCache b = new LruCache(100);
    public final HashMap c = new HashMap();

    public kvc(int i) {
        this.a = i;
    }

    public final vcc a(String str, String str2, cxc cxcVar) {
        TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername;
        if (TextUtils.isEmpty(str2)) {
            LruCache lruCache = this.b;
            jvc jvcVar = (jvc) lruCache.get(str);
            if (jvcVar != null) {
                long j = jvcVar.a;
                if (System.currentTimeMillis() - jvcVar.b < 3600000) {
                    cxcVar.a(Long.valueOf(j));
                    rk4.b("resolve username from cache " + str + " " + j);
                    return null;
                }
                lruCache.remove(str);
            }
        }
        HashMap hashMap = this.c;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(cxcVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(cxcVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = cn.a;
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
        return new vcc(this, str, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_contacts_resolveUsername, new g3b(this, str, (byte) 25)), (byte) 2);
    }

    public final void b(TLRPC.User user, TLRPC.User user2) {
        String str;
        if (user != null && user2 != null && (str = user.username) != null && !TextUtils.equals(str, user2.username)) {
            String str2 = user.username;
            LruCache lruCache = this.b;
            lruCache.remove(str2);
            String str3 = user2.username;
            if (str3 != null) {
                lruCache.put(str3, new jvc(user2.id));
            }
        }
    }
}
