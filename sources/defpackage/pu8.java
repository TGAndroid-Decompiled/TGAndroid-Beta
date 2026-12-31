package defpackage;

import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class pu8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pu8(yaa yaaVar, jxb jxbVar, rle rleVar, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = yaaVar;
        this.d = jxbVar;
        this.e = rleVar;
        this.c = tLObject;
    }

    private final void a() {
        l6c l6cVar;
        int i;
        String str;
        String str2;
        hoa hoaVar = (hoa) this.b;
        TLObject tLObject = (TLObject) this.c;
        jxb jxbVar = (jxb) this.d;
        pk9 pk9Var = (pk9) this.e;
        String str3 = "fallback";
        if (!(tLObject instanceof gfd)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            if (jxbVar != null) {
                str2 = jxbVar.text;
            } else {
                str2 = null;
            }
            sb.append(str2);
            hoaVar.v(sb.toString());
            if (jxbVar != null && !"SIM_BIND_UNAVAILABLE".equals(jxbVar.text)) {
                str3 = jxbVar.text;
            }
            pk9Var.a(str3);
            return;
        }
        String str4 = ((gfd) tLObject).nonce;
        t41 m = v4.m(hoaVar.d, a.b, hoaVar.a());
        if (!m.b && (l6cVar = (l6c) m.c) != null && l6cVar.status == bwc.simMatchStatusMatched && !l6cVar.ambiguous) {
            if (l6cVar != null && (l6cVar.flags & 2) != 0) {
                i = l6cVar.matched_subscription_id;
            } else {
                i = -1;
            }
            if (i > 0) {
                if (hoaVar.a) {
                    str = "recovery";
                } else {
                    str = "bind";
                }
                l6cVar.trigger = str;
                l6cVar.seq = hoaVar.w();
                l6cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                l6cVar.fresh = true;
                ?? tLMethod = new TLMethod();
                tLMethod.nonce = str4;
                tLMethod.status = l6cVar;
                hoaVar.getConnectionsManager().sendRequest(tLMethod, new pg2((Object) hoaVar, (Object) l6cVar, (Object) pk9Var, true, (Object) str4, (byte) 5), 2);
                return;
            }
        }
        hoaVar.v("native: no match on the live check");
        pk9Var.a("fallback");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu8.run():void");
    }

    public pu8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public pu8(Object obj, TLObject tLObject, Object obj2, jxb jxbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = jxbVar;
    }

    public pu8(TLObject tLObject, boolean[] zArr, ev0 ev0Var, t8d t8dVar) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = ev0Var;
        this.e = t8dVar;
    }

    public pu8(e eVar, jxb jxbVar, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = jxbVar;
        this.c = tLObject;
        this.e = str;
    }
}
