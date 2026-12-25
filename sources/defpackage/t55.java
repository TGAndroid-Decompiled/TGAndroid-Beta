package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_checkGiftCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t55 extends j11 {
    public final TLRPC.TL_payments_checkedGiftCode R1;
    public final boolean S1;
    public s55 T1;
    public final String U1;

    public t55(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        E();
        S0();
        s55 s55Var = this.T1;
        yz0 yz0Var = this.c;
        s55Var.getClass();
        s55Var.d = tL_payments_checkedGiftCode.used_date == 0;
        s55Var.e = eVar;
        s55Var.f = tL_payments_checkedGiftCode;
        s55Var.h = str;
        s55Var.n = yz0Var;
    }

    public static boolean U0(Intent intent, j31 j31Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        V0(LaunchActivity.R(), lastPathSegment, j31Var);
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
                    V0(LaunchActivity.R(), lastPathSegment2, j31Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void V0(e eVar, String str, j31 j31Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (j31Var != null) {
            j31Var.d();
            j31Var.b = new sp0(atomicBoolean, (byte) 1);
        }
        fx0 fx0Var = new fx0(atomicBoolean, eVar, str, j31Var, (byte) 10);
        mp0 mp0Var = new mp0(atomicBoolean, j31Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
        cq7 w1 = cq7.w1(yuc.w0);
        TLMethod_payments_checkGiftCode tLMethod_payments_checkGiftCode = new TLMethod_payments_checkGiftCode();
        tLMethod_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tLMethod_payments_checkGiftCode, new dq0(w1, fx0Var, mp0Var));
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        s55 s55Var = new s55(this, this.K0);
        this.T1 = s55Var;
        return s55Var;
    }

    @Override
    public final CharSequence F0() {
        if (this.S1) {
            return uo6.M0(2131753455, null);
        }
        return uo6.M0(2131753128, null);
    }

    @Override
    public final void L0(j5b j5bVar) {
        u51.a(this.c, new f10((byte) 7));
    }
}
