package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_checkGiftCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v55 extends k11 {
    public final TLRPC.TL_payments_checkedGiftCode R1;
    public final boolean S1;
    public u55 T1;
    public final String U1;

    public v55(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        u55 u55Var = this.T1;
        zz0 zz0Var = this.c;
        u55Var.getClass();
        u55Var.d = tL_payments_checkedGiftCode.used_date == 0;
        u55Var.e = eVar;
        u55Var.f = tL_payments_checkedGiftCode;
        u55Var.h = str;
        u55Var.n = zz0Var;
    }

    public static boolean U0(Intent intent, l31 l31Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        V0(LaunchActivity.R(), lastPathSegment, l31Var);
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
                    V0(LaunchActivity.R(), lastPathSegment2, l31Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void V0(e eVar, String str, l31 l31Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (l31Var != null) {
            l31Var.d();
            l31Var.b = new tp0(atomicBoolean, (byte) 1);
        }
        gx0 gx0Var = new gx0(atomicBoolean, eVar, str, l31Var, (byte) 10);
        np0 np0Var = new np0(atomicBoolean, l31Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
        pq7 v1 = pq7.v1(hwc.w0);
        TLMethod_payments_checkGiftCode tLMethod_payments_checkGiftCode = new TLMethod_payments_checkGiftCode();
        tLMethod_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tLMethod_payments_checkGiftCode, new eq0(v1, gx0Var, np0Var));
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        u55 u55Var = new u55(this, this.K0);
        this.T1 = u55Var;
        return u55Var;
    }

    @Override
    public final CharSequence F0() {
        if (this.S1) {
            return xo6.M0(2131753455, null);
        }
        return xo6.M0(2131753128, null);
    }

    @Override
    public final void L0(i6b i6bVar) {
        w51.a(this.c, new f10((byte) 7));
    }
}
