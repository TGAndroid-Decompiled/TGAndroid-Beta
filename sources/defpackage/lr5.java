package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public abstract class lr5 extends jtc {
    public final int T;
    public final ArrayList U;
    public boolean V;
    public iob W;
    public boolean X;
    public boolean Y;
    public int Z;
    public int a0;
    public boolean b0;
    public int c0;
    public String d0;
    public String e0;
    public int f0;
    public tf5 g0;
    public final boolean[] h0;

    public lr5(un9 un9Var, Activity activity, int i) {
        super(un9Var, activity, i, 0, false, null, null);
        this.U = new ArrayList();
        this.Z = 0;
        this.a0 = -1;
        this.h0 = new boolean[1];
        this.w = new m35(this, (byte) 12);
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
        iob iobVar = this.W;
        if (iobVar != null && iobVar.I != 0) {
            ConnectionsManager.getInstance(iobVar.c).cancelRequest(iobVar.I, true);
            iobVar.I = 0;
        }
        this.V = false;
        if (this.a0 >= 0) {
            ConnectionsManager.getInstance(this.T).cancelRequest(this.a0, true);
            this.a0 = -1;
        }
        cn.r(this.g0);
        this.Z++;
        this.Y = false;
    }

    public final void X() {
        un9 un9Var;
        if (!TextUtils.isEmpty(this.d0) && !this.b0 && !this.Y && (un9Var = this.d) != null) {
            for (int i = 0; i < un9Var.getChildCount(); i++) {
                if (un9Var.getChildAt(i) instanceof nt4) {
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
        tf5 tf5Var = new tf5(this, i, Y, (byte) 3);
        this.g0 = tf5Var;
        cn.h3(tf5Var, 300L);
    }
}
