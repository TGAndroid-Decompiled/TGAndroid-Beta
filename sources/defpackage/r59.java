package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_confirmSimBindNative;
import org.telegram.ui.ActionBar.e;
public final class r59 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public r59(k3b k3bVar, String str, TL_account.inputSimStatus inputsimstatus, yw9 yw9Var) {
        this.a = (byte) 28;
        this.b = k3bVar;
        this.d = str;
        this.c = inputsimstatus;
        this.e = yw9Var;
    }

    private final void a() {
        k3b k3bVar = (k3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.e;
        boolean z = false;
        k3bVar.y = false;
        int currentTime = k3bVar.getConnectionsManager().getCurrentTime();
        boolean z2 = true;
        if (tLObject instanceof TLRPC.Updates) {
            k3bVar.w = 0;
            k3bVar.h = currentTime;
            k3bVar.S = "ok";
            k3bVar.b((TLRPC.Updates) tLObject, "report");
            if (k3bVar.c != null && k3bVar.c.restricted) {
                k3bVar.S = "restricted";
            }
            z = true;
        } else {
            if (tL_error != null) {
                k3bVar.v("report error " + tL_error.text);
                String h = m3b.h(tL_error);
                if (h != null) {
                    k3bVar.S = h;
                }
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    k3bVar.s = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else {
                    int i = tL_error.code;
                    if (i != 400 && i != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                        k3bVar.w = currentTime + 60;
                    } else {
                        z2 = false;
                        z = true;
                    }
                }
            }
            z2 = false;
        }
        if (z) {
            k3bVar.f.remove(inputsimstatus);
        }
        k3bVar.D();
        cxc cxcVar = k3bVar.L;
        if (cxcVar != null && k3bVar.K == inputsimstatus.seq) {
            k3bVar.L = null;
            k3bVar.K = 0L;
            cxcVar.a(Boolean.valueOf(z2));
        }
        if (z) {
            k3bVar.m();
        }
    }

    private final void b() {
        TL_account.inputSimStatus inputsimstatus;
        int i;
        String str;
        String str2;
        k3b k3bVar = (k3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        yw9 yw9Var = (yw9) this.e;
        String str3 = "fallback";
        if (!(tLObject instanceof TL_account.simBindNonce)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            if (tL_error != null) {
                str2 = tL_error.text;
            } else {
                str2 = null;
            }
            sb.append(str2);
            k3bVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str3 = tL_error.text;
            }
            yw9Var.a(str3);
            return;
        }
        String str4 = ((TL_account.simBindNonce) tLObject).nonce;
        o3b d = p3b.d(k3bVar.d, a.b, k3bVar.a());
        if (!d.b && (inputsimstatus = d.a) != null && (inputsimstatus.status instanceof TL_account.simMatchStatusMatched) && !inputsimstatus.ambiguous) {
            if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                i = inputsimstatus.matched_subscription_id;
            } else {
                i = -1;
            }
            if (i > 0) {
                if (k3bVar.a) {
                    str = "recovery";
                } else {
                    str = "bind";
                }
                inputsimstatus.trigger = str;
                inputsimstatus.seq = k3bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
                tLMethod_account_confirmSimBindNative.nonce = str4;
                tLMethod_account_confirmSimBindNative.status = inputsimstatus;
                k3bVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new vk2((Object) k3bVar, (Object) inputsimstatus, (Object) yw9Var, true, (Object) str4, (byte) 5), 2);
                return;
            }
        }
        k3bVar.v("native: no match on the live check");
        yw9Var.a("fallback");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r59.run():void");
    }

    public r59(r28 r28Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = r28Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public r59(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public r59(String str, dxc dxcVar, e eVar, cxc cxcVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = dxcVar;
        this.c = eVar;
        this.e = cxcVar;
    }
}
