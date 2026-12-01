package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class iy4 extends zy0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public hy4 Q1;
    public final String R1;

    public iy4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        hy4 hy4Var = this.Q1;
        px0 px0Var = this.c;
        hy4Var.getClass();
        hy4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        hy4Var.e = eVar;
        hy4Var.f = tL_payments_checkedGiftCode;
        hy4Var.h = str;
        hy4Var.n = px0Var;
    }

    public static boolean T0(Intent intent, x01 x01Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        U0(LaunchActivity.Q(), lastPathSegment, x01Var);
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
                    U0(LaunchActivity.Q(), lastPathSegment2, x01Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void U0(e eVar, String str, x01 x01Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (x01Var != null) {
            x01Var.d();
            x01Var.b = new fn0(atomicBoolean, (byte) 1);
        }
        wu0 wu0Var = new wu0(atomicBoolean, eVar, str, x01Var, (byte) 10);
        ym0 ym0Var = new ym0(atomicBoolean, x01Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(bgc.t0);
        fg7 s1 = fg7.s1(bgc.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new qn0(s1, wu0Var, ym0Var));
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        hy4 hy4Var = new hy4(this, this.H0);
        this.Q1 = hy4Var;
        return hy4Var;
    }

    @Override
    public final CharSequence E0() {
        if (this.P1) {
            return ve6.M0(2131753485, null);
        }
        return ve6.M0(2131753158, null);
    }

    @Override
    public final void K0(vra vraVar) {
        h31.a(this.c, new az((byte) 8));
    }
}
