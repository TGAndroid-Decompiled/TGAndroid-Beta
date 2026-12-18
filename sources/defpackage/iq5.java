package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public abstract class iq5 extends ksc {
    public final int T;
    public final ArrayList U;
    public boolean V;
    public jnb W;
    public boolean X;
    public boolean Y;
    public int Z;
    public int a0;
    public boolean b0;
    public int c0;
    public String d0;
    public String e0;
    public int f0;
    public rh5 g0;
    public final boolean[] h0;

    public iq5(bn9 bn9Var, Activity activity, int i) {
        super(bn9Var, activity, i, 0, false, null, null);
        this.U = new ArrayList();
        this.Z = 0;
        this.a0 = -1;
        this.h0 = new boolean[1];
        this.w = new k25(this, (byte) 12);
        this.T = i;
    }

    public static String Y(String str, boolean[] zArr) {
        boolean z;
        if (zArr != null) {
            zArr[0] = false;
        }
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (trim.length() > 1) {
                if ((trim.charAt(0) == '#' || trim.charAt(0) == '$') && trim.indexOf(64) < 0) {
                    if (zArr != null) {
                        if (trim.charAt(0) == '$') {
                            z = true;
                        } else {
                            z = false;
                        }
                        zArr[0] = z;
                    }
                    return trim.substring(1);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void W() {
        jnb jnbVar = this.W;
        if (jnbVar != null && jnbVar.I != 0) {
            ConnectionsManager.getInstance(jnbVar.c).cancelRequest(jnbVar.I, true);
            jnbVar.I = 0;
        }
        this.V = false;
        if (this.a0 >= 0) {
            ConnectionsManager.getInstance(this.T).cancelRequest(this.a0, true);
            this.a0 = -1;
        }
        cm.r(this.g0);
        this.Z++;
        this.Y = false;
    }

    public final void X() {
        bn9 bn9Var;
        if (!TextUtils.isEmpty(this.d0) && !this.b0 && !this.Y && (bn9Var = this.d) != null) {
            for (int i = 0; i < bn9Var.getChildCount(); i++) {
                if (bn9Var.getChildAt(i) instanceof js4) {
                    Z(this.d0);
                    return;
                }
            }
        }
    }

    public final void Z(String str) {
        this.d0 = str;
        String Y = Y(str, this.h0);
        if (!TextUtils.equals(this.e0, Y)) {
            this.U.clear();
            this.b0 = false;
            this.c0 = 0;
            W();
        } else if (this.Y) {
            return;
        }
        int i = this.Z + 1;
        this.Z = i;
        if (Y == null) {
            return;
        }
        this.Y = true;
        O(true);
        rh5 rh5Var = new rh5(this, i, Y, (byte) 2);
        this.g0 = rh5Var;
        cm.g3(rh5Var, 300L);
    }
}
