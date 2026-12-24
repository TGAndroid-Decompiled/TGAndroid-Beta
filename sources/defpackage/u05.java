package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_checkGiftCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class u05 extends sz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public t05 Q1;
    public final String R1;

    public u05(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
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
        S0();
        t05 t05Var = this.Q1;
        iy0 iy0Var = this.c;
        t05Var.getClass();
        t05Var.d = tL_payments_checkedGiftCode.used_date == 0;
        t05Var.e = eVar;
        t05Var.f = tL_payments_checkedGiftCode;
        t05Var.h = str;
        t05Var.n = iy0Var;
    }

    public static boolean U0(Intent intent, r11 r11Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        V0(LaunchActivity.R(), lastPathSegment, r11Var);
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
                    V0(LaunchActivity.R(), lastPathSegment2, r11Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void V0(e eVar, String str, r11 r11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (r11Var != null) {
            r11Var.d();
            r11Var.b = new bo0(atomicBoolean, (byte) 1);
        }
        pv0 pv0Var = new pv0(atomicBoolean, eVar, str, r11Var, (byte) 10);
        un0 un0Var = new un0(atomicBoolean, r11Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
        pk7 u1 = pk7.u1(znc.t0);
        TLMethod_payments_checkGiftCode tLMethod_payments_checkGiftCode = new TLMethod_payments_checkGiftCode();
        tLMethod_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tLMethod_payments_checkGiftCode, new mo0(u1, pv0Var, un0Var));
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        t05 t05Var = new t05(this, this.H0);
        this.Q1 = t05Var;
        return t05Var;
    }

    @Override
    public final CharSequence F0() {
        if (this.P1) {
            return wi6.M0(2131753487, null);
        }
        return wi6.M0(2131753160, null);
    }

    @Override
    public final void L0(oya oyaVar) {
        b41.a(this.c, new a00((byte) 7));
    }
}
