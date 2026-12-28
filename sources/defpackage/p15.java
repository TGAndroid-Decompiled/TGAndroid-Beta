package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class p15 extends d01 {
    public final TLRPC.TL_payments_checkedGiftCode R1;
    public final boolean S1;
    public o15 T1;
    public final String U1;

    public p15(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        S0();
        o15 o15Var = this.T1;
        uy0 uy0Var = this.c;
        o15Var.getClass();
        o15Var.d = tL_payments_checkedGiftCode.used_date == 0;
        o15Var.e = eVar;
        o15Var.f = tL_payments_checkedGiftCode;
        o15Var.h = str;
        o15Var.n = uy0Var;
    }

    public static boolean U0(Intent intent, d21 d21Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        V0(LaunchActivity.R(), lastPathSegment, d21Var);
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
                    V0(LaunchActivity.R(), lastPathSegment2, d21Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void V0(e eVar, String str, d21 d21Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (d21Var != null) {
            d21Var.d();
            d21Var.b = new to0(atomicBoolean, (byte) 1);
        }
        bw0 bw0Var = new bw0(atomicBoolean, eVar, str, d21Var, (byte) 10);
        no0 no0Var = new no0(atomicBoolean, d21Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
        gj7 w1 = gj7.w1(b6f.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.slug = str;
        connectionsManager.sendRequest(tLMethod, new dp0(w1, bw0Var, no0Var));
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o15 o15Var = new o15(this, this.K0);
        this.T1 = o15Var;
        return o15Var;
    }

    @Override
    public final CharSequence F0() {
        if (this.S1) {
            return ki6.M0(2131753455, null);
        }
        return ki6.M0(2131753128, null);
    }

    @Override
    public final void L0(zua zuaVar) {
        n41.a(this.c, new o00((byte) 7));
    }
}
