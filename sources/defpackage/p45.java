package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class p45 extends k01 {
    public final TLRPC.TL_payments_checkedGiftCode R1;
    public final boolean S1;
    public o45 T1;
    public final String U1;

    public p45(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        boolean z;
        if (tL_payments_checkedGiftCode.used_date == 0) {
            z = true;
        } else {
            z = false;
        }
        this.S1 = z;
        this.R1 = tL_payments_checkedGiftCode;
        this.U1 = str;
        this.w0 = false;
        this.x0 = false;
        D();
        R0();
        o45 o45Var = this.T1;
        az0 az0Var = this.c;
        o45Var.getClass();
        o45Var.d = tL_payments_checkedGiftCode.used_date == 0;
        o45Var.e = eVar;
        o45Var.f = tL_payments_checkedGiftCode;
        o45Var.h = str;
        o45Var.n = az0Var;
    }

    public static boolean T0(Intent intent, k21 k21Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        U0(LaunchActivity.Q(), lastPathSegment, k21Var);
                        return true;
                    }
                    return false;
                }
                return false;
            }
            String lowerCase = data.getHost().toLowerCase();
            if ((lowerCase.equals("telegram.me") || lowerCase.equals("t.me") || lowerCase.equals("telegram.dog")) && (path = data.getPath()) != null) {
                String lastPathSegment2 = data.getLastPathSegment();
                if (path.startsWith("/giftcode") && lastPathSegment2 != null) {
                    U0(LaunchActivity.Q(), lastPathSegment2, k21Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void U0(e eVar, String str, k21 k21Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (k21Var != null) {
            k21Var.d();
            k21Var.b = new to0(atomicBoolean, (byte) 1);
        }
        hw0 hw0Var = new hw0(atomicBoolean, eVar, str, k21Var, (byte) 10);
        no0 no0Var = new no0(atomicBoolean, k21Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
        ep7 s1 = ep7.s1(ztc.w0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new ep0(s1, hw0Var, no0Var));
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        o45 o45Var = new o45(this, this.K0);
        this.T1 = o45Var;
        return o45Var;
    }

    @Override
    public final CharSequence E0() {
        if (this.S1) {
            return on6.M0(2131753487, null);
        }
        return on6.M0(2131753160, null);
    }

    @Override
    public final void K0(l4b l4bVar) {
        w41.a(this.c, new f00((byte) 8));
    }
}
