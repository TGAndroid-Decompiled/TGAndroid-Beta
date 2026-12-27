package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q55 extends e11 {
    public final TLRPC.TL_payments_checkedGiftCode R1;
    public final boolean S1;
    public p55 T1;
    public final String U1;

    public q55(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        p55 p55Var = this.T1;
        uz0 uz0Var = this.c;
        p55Var.getClass();
        p55Var.d = tL_payments_checkedGiftCode.used_date == 0;
        p55Var.e = eVar;
        p55Var.f = tL_payments_checkedGiftCode;
        p55Var.h = str;
        p55Var.n = uz0Var;
    }

    public static boolean U0(Intent intent, f31 f31Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        V0(LaunchActivity.R(), lastPathSegment, f31Var);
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
                    V0(LaunchActivity.R(), lastPathSegment2, f31Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void V0(e eVar, String str, f31 f31Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (f31Var != null) {
            f31Var.d();
            f31Var.b = new pp0(atomicBoolean, (byte) 1);
        }
        bx0 bx0Var = new bx0(atomicBoolean, eVar, str, f31Var, (byte) 10);
        jp0 jp0Var = new jp0(atomicBoolean, f31Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
        kq7 w1 = kq7.w1(mfe.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.slug = str;
        connectionsManager.sendRequest(tLMethod, new aq0(w1, bx0Var, jp0Var));
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        p55 p55Var = new p55(this, this.K0);
        this.T1 = p55Var;
        return p55Var;
    }

    @Override
    public final CharSequence F0() {
        if (this.S1) {
            return qo6.M0(2131753455, null);
        }
        return qo6.M0(2131753128, null);
    }

    @Override
    public final void L0(b6b b6bVar) {
        q51.a(this.c, new d10((byte) 7));
    }
}
