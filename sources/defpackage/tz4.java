package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tz4 extends wz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public sz4 Q1;
    public final String R1;

    public tz4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        sz4 sz4Var = this.Q1;
        my0 my0Var = this.c;
        sz4Var.getClass();
        sz4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        sz4Var.e = eVar;
        sz4Var.f = tL_payments_checkedGiftCode;
        sz4Var.h = str;
        sz4Var.n = my0Var;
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
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djc.t0);
        li7 s1 = li7.s1(djc.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new oo0(s1, tv0Var, wn0Var));
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        sz4 sz4Var = new sz4(this, this.H0);
        this.Q1 = sz4Var;
        return sz4Var;
    }

    @Override
    public final CharSequence E0() {
        if (this.P1) {
            return jh6.M0(2131753487, null);
        }
        return jh6.M0(2131753160, null);
    }

    @Override
    public final void K0(bva bvaVar) {
        e41.a(this.c, new yz((byte) 8));
    }
}
