package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dz4 extends mz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public cz4 Q1;
    public final String R1;

    public dz4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        boolean z;
        if (tL_payments_checkedGiftCode.used_date == 0) {
            z = true;
        } else {
            z = false;
        }
        this.P1 = z;
        this.O1 = tL_payments_checkedGiftCode;
        this.R1 = str;
        this.t0 = false;
        this.u0 = false;
        F();
        R0();
        cz4 cz4Var = this.Q1;
        cy0 cy0Var = this.c;
        cz4Var.getClass();
        cz4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        cz4Var.e = eVar;
        cz4Var.f = tL_payments_checkedGiftCode;
        cz4Var.h = str;
        cz4Var.n = cy0Var;
    }

    public static boolean T0(Intent intent, k11 k11Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        U0(LaunchActivity.Q(), lastPathSegment, k11Var);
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
                    U0(LaunchActivity.Q(), lastPathSegment2, k11Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void U0(e eVar, String str, k11 k11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (k11Var != null) {
            k11Var.d();
            k11Var.b = new sn0(atomicBoolean, (byte) 1);
        }
        jv0 jv0Var = new jv0(atomicBoolean, eVar, str, k11Var, (byte) 10);
        ln0 ln0Var = new ln0(atomicBoolean, k11Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
        ah7 s1 = ah7.s1(ygc.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new do0(s1, jv0Var, ln0Var));
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        cz4 cz4Var = new cz4(this, this.H0);
        this.Q1 = cz4Var;
        return cz4Var;
    }

    @Override
    public final CharSequence E0() {
        if (this.P1) {
            return qf6.M0(2131753485, null);
        }
        return qf6.M0(2131753158, null);
    }

    @Override
    public final void K0(psa psaVar) {
        u31.a(this.c, new oz((byte) 8));
    }
}
