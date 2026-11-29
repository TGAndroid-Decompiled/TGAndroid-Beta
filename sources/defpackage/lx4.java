package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lx4 extends nz0 {
    public final TLRPC.TL_payments_checkedGiftCode S1;
    public final boolean T1;
    public kx4 U1;
    public final String V1;

    public lx4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        boolean z;
        if (tL_payments_checkedGiftCode.used_date == 0) {
            z = true;
        } else {
            z = false;
        }
        this.T1 = z;
        this.S1 = tL_payments_checkedGiftCode;
        this.V1 = str;
        this.v0 = false;
        this.w0 = false;
        J();
        X0();
        kx4 kx4Var = this.U1;
        dy0 dy0Var = this.c;
        kx4Var.getClass();
        kx4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        kx4Var.e = eVar;
        kx4Var.f = tL_payments_checkedGiftCode;
        kx4Var.h = str;
        kx4Var.n = dy0Var;
    }

    public static boolean Z0(Intent intent, l11 l11Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        a1(LaunchActivity.Q(), lastPathSegment, l11Var);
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
                    a1(LaunchActivity.Q(), lastPathSegment2, l11Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void a1(e eVar, String str, l11 l11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (l11Var != null) {
            l11Var.d();
            l11Var.b = new un0(atomicBoolean, (byte) 1);
        }
        kv0 kv0Var = new kv0(atomicBoolean, eVar, str, l11Var, (byte) 10);
        nn0 nn0Var = new nn0(atomicBoolean, l11Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
        ye7 t1 = ye7.t1(aec.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new fo0(t1, kv0Var, nn0Var));
    }

    @Override
    public final t99 H0(u99 u99Var) {
        kx4 kx4Var = new kx4(this, this.J0);
        this.U1 = kx4Var;
        return kx4Var;
    }

    @Override
    public final CharSequence K0() {
        if (this.T1) {
            return nd6.M0(2131753461, null);
        }
        return nd6.M0(2131753134, null);
    }

    @Override
    public final void Q0(rpa rpaVar) {
        v31.a(this.c, new oz((byte) 7));
    }
}
