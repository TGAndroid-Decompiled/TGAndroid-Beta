package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class az4 extends sz0 {
    public final bqd R1;
    public final boolean S1;
    public zy4 T1;
    public final String U1;

    public az4(e eVar, bqd bqdVar, String str) {
        super(eVar, true);
        boolean z;
        if (bqdVar.used_date == 0) {
            z = true;
        } else {
            z = false;
        }
        this.S1 = z;
        this.R1 = bqdVar;
        this.U1 = str;
        this.w0 = false;
        this.x0 = false;
        D();
        S0();
        zy4 zy4Var = this.T1;
        jy0 jy0Var = this.c;
        zy4Var.getClass();
        zy4Var.d = bqdVar.used_date == 0;
        zy4Var.e = eVar;
        zy4Var.f = bqdVar;
        zy4Var.h = str;
        zy4Var.n = jy0Var;
    }

    public static boolean U0(Intent intent, t11 t11Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    String lastPathSegment = data.getLastPathSegment();
                    if ((uri.startsWith("tg:giftcode") || uri.startsWith("tg://giftcode")) && lastPathSegment != null) {
                        V0(LaunchActivity.R(), lastPathSegment, t11Var);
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
                    V0(LaunchActivity.R(), lastPathSegment2, t11Var);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void V0(e eVar, String str, t11 t11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (t11Var != null) {
            t11Var.d();
            t11Var.b = new no0(atomicBoolean, (byte) 1);
        }
        qv0 qv0Var = new qv0(atomicBoolean, eVar, str, t11Var, (byte) 10);
        ho0 ho0Var = new ho0(atomicBoolean, t11Var, (byte) 1);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
        gg7 w1 = gg7.w1(zhf.w0);
        ?? tLMethod = new TLMethod();
        tLMethod.slug = str;
        connectionsManager.sendRequest(tLMethod, new wo0(w1, qv0Var, ho0Var));
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        zy4 zy4Var = new zy4(this, this.K0);
        this.T1 = zy4Var;
        return zy4Var;
    }

    @Override
    public final CharSequence E0() {
        if (this.S1) {
            return rf6.M0(2131753455, null);
        }
        return rf6.M0(2131753128, null);
    }

    @Override
    public final void L0(cqa cqaVar) {
        c41.a(this.c, new k00((byte) 7));
    }
}
