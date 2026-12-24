package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_confirmSimBindNative;
import org.telegram.ui.ActionBar.e;
public final class q69 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public q69(k4b k4bVar, String str, TL_account.inputSimStatus inputsimstatus, fz9 fz9Var) {
        this.a = (byte) 28;
        this.b = k4bVar;
        this.d = str;
        this.c = inputsimstatus;
        this.e = fz9Var;
    }

    private final void a() {
        k4b k4bVar = (k4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.e;
        boolean z = false;
        k4bVar.y = false;
        int currentTime = k4bVar.getConnectionsManager().getCurrentTime();
        boolean z2 = true;
        if (tLObject instanceof TLRPC.Updates) {
            k4bVar.w = 0;
            k4bVar.h = currentTime;
            k4bVar.S = "ok";
            k4bVar.b((TLRPC.Updates) tLObject, "report");
            if (k4bVar.c != null && k4bVar.c.restricted) {
                k4bVar.S = "restricted";
            }
            z = true;
        } else {
            if (tL_error != null) {
                k4bVar.v("report error " + tL_error.text);
                String h = m4b.h(tL_error);
                if (h != null) {
                    k4bVar.S = h;
                }
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    k4bVar.s = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else {
                    int i = tL_error.code;
                    if (i != 400 && i != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                        k4bVar.w = currentTime + 60;
                    } else {
                        z2 = false;
                        z = true;
                    }
                }
            }
            z2 = false;
        }
        if (z) {
            k4bVar.f.remove(inputsimstatus);
        }
        k4bVar.D();
        kyc kycVar = k4bVar.L;
        if (kycVar != null && k4bVar.K == inputsimstatus.seq) {
            k4bVar.L = null;
            k4bVar.K = 0L;
            kycVar.a(Boolean.valueOf(z2));
        }
        if (z) {
            k4bVar.m();
        }
    }

    private final void b() {
        TL_account.inputSimStatus inputsimstatus;
        int i;
        String str;
        String str2;
        k4b k4bVar = (k4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        fz9 fz9Var = (fz9) this.e;
        String str3 = "fallback";
        if (!(tLObject instanceof TL_account.simBindNonce)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            if (tL_error != null) {
                str2 = tL_error.text;
            } else {
                str2 = null;
            }
            sb.append(str2);
            k4bVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str3 = tL_error.text;
            }
            fz9Var.a(str3);
            return;
        }
        String str4 = ((TL_account.simBindNonce) tLObject).nonce;
        o4b d = p4b.d(k4bVar.d, a.b, k4bVar.a());
        if (!d.b && (inputsimstatus = d.a) != null && (inputsimstatus.status instanceof TL_account.simMatchStatusMatched) && !inputsimstatus.ambiguous) {
            if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                i = inputsimstatus.matched_subscription_id;
            } else {
                i = -1;
            }
            if (i > 0) {
                if (k4bVar.a) {
                    str = "recovery";
                } else {
                    str = "bind";
                }
                inputsimstatus.trigger = str;
                inputsimstatus.seq = k4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
                tLMethod_account_confirmSimBindNative.nonce = str4;
                tLMethod_account_confirmSimBindNative.status = inputsimstatus;
                k4bVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new xk2((Object) k4bVar, (Object) inputsimstatus, (Object) fz9Var, true, (Object) str4, (byte) 5), 2);
                return;
            }
        }
        k4bVar.v("native: no match on the live check");
        fz9Var.a("fallback");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q69.run():void");
    }

    public q69(f38 f38Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = f38Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public q69(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public q69(String str, lyc lycVar, e eVar, kyc kycVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = lycVar;
        this.c = eVar;
        this.e = kycVar;
    }
}
