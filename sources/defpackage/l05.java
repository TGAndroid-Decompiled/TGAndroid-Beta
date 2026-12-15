package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l05 extends wz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public k05 Q1;
    public final String R1;

    public l05(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        G();
        R0();
        k05 k05Var = this.Q1;
        my0 my0Var = this.c;
        k05Var.getClass();
        k05Var.d = tL_payments_checkedGiftCode.used_date == 0;
        k05Var.e = eVar;
        k05Var.f = tL_payments_checkedGiftCode;
        k05Var.h = str;
        k05Var.n = my0Var;
    }

    public static boolean T0(Intent intent, u11 u11Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        U0(LaunchActivity.Q(), lastPathSegment, u11Var);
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
                    U0(LaunchActivity.Q(), lastPathSegment2, u11Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void U0(e eVar, String str, u11 u11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (u11Var != null) {
            u11Var.d();
            u11Var.b = new do0(atomicBoolean, (byte) 1);
        }
        tv0 tv0Var = new tv0(atomicBoolean, eVar, str, u11Var, (byte) 10);
        wn0 wn0Var = new wn0(atomicBoolean, u11Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dlc.t0);
        lj7 s1 = lj7.s1(dlc.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new oo0(s1, tv0Var, wn0Var));
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        k05 k05Var = new k05(this, this.H0);
        this.Q1 = k05Var;
        return k05Var;
    }

    @Override
    public final CharSequence E0() {
        if (this.P1) {
            return hi6.M0(2131753487, null);
        }
        return hi6.M0(2131753160, null);
    }

    @Override
    public final void K0(mwa mwaVar) {
        e41.a(this.c, new zz((byte) 8));
    }
}
