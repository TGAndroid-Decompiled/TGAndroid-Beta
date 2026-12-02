package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cz4 extends lz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public bz4 Q1;
    public final String R1;

    public cz4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        bz4 bz4Var = this.Q1;
        by0 by0Var = this.c;
        bz4Var.getClass();
        bz4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        bz4Var.e = eVar;
        bz4Var.f = tL_payments_checkedGiftCode;
        bz4Var.h = str;
        bz4Var.n = by0Var;
    }

    public static boolean T0(Intent intent, j11 j11Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        U0(LaunchActivity.Q(), lastPathSegment, j11Var);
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
                    U0(LaunchActivity.Q(), lastPathSegment2, j11Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void U0(e eVar, String str, j11 j11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (j11Var != null) {
            j11Var.d();
            j11Var.b = new rn0(atomicBoolean, (byte) 1);
        }
        iv0 iv0Var = new iv0(atomicBoolean, eVar, str, j11Var, (byte) 10);
        kn0 kn0Var = new kn0(atomicBoolean, j11Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
        zg7 s1 = zg7.s1(ygc.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new co0(s1, iv0Var, kn0Var));
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        bz4 bz4Var = new bz4(this, this.H0);
        this.Q1 = bz4Var;
        return bz4Var;
    }

    @Override
    public final CharSequence E0() {
        if (this.P1) {
            return pf6.M0(2131753485, null);
        }
        return pf6.M0(2131753158, null);
    }

    @Override
    public final void K0(psa psaVar) {
        t31.a(this.c, new nz((byte) 8));
    }
}
