package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public abstract class nl5 extends rjc {
    public final int Q;
    public final ArrayList R;
    public boolean S;
    public pfb T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public boolean Y;
    public int Z;
    public String a0;
    public String b0;
    public int c0;
    public vc5 d0;
    public final boolean[] e0;

    public nl5(dg9 dg9Var, Activity activity, int i) {
        super(dg9Var, activity, i, 0, false, null, null);
        this.R = new ArrayList();
        this.W = 0;
        this.X = -1;
        this.e0 = new boolean[1];
        this.w = new gy4(this, (byte) 12);
        this.Q = i;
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
        pfb pfbVar = this.T;
        if (pfbVar != null && pfbVar.I != 0) {
            ConnectionsManager.getInstance(pfbVar.c).cancelRequest(pfbVar.I, true);
            pfbVar.I = 0;
        }
        this.S = false;
        if (this.X >= 0) {
            ConnectionsManager.getInstance(this.Q).cancelRequest(this.X, true);
            this.X = -1;
        }
        bm.r(this.d0);
        this.W++;
        this.V = false;
    }

    public final void X() {
        dg9 dg9Var;
        if (!TextUtils.isEmpty(this.a0) && !this.Y && !this.V && (dg9Var = this.d) != null) {
            for (int i = 0; i < dg9Var.getChildCount(); i++) {
                if (dg9Var.getChildAt(i) instanceof qo4) {
                    Z(this.a0);
                    return;
                }
            }
        }
    }

    public final void Z(String str) {
        this.a0 = str;
        String Y = Y(str, this.e0);
        if (!TextUtils.equals(this.b0, Y)) {
            this.R.clear();
            this.Y = false;
            this.Z = 0;
            W();
        } else if (this.V) {
            return;
        }
        int i = this.W + 1;
        this.W = i;
        if (Y == null) {
            return;
        }
        this.V = true;
        O(true);
        vc5 vc5Var = new vc5(this, i, Y, (byte) 2);
        this.d0 = vc5Var;
        bm.g3(vc5Var, 300L);
    }
}
