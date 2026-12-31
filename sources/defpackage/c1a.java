package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class c1a extends kgf {
    public final int T;
    public final ArrayList U;
    public boolean V;
    public g8b W;
    public boolean X;
    public boolean Y;
    public int Z;
    public int a0;
    public boolean b0;
    public int c0;
    public String d0;
    public String e0;
    public int f0;
    public t85 g0;
    public final boolean[] h0;
    public final sk3 i0;

    public c1a(sk3 sk3Var, rb9 rb9Var, Activity activity, int i) {
        super(rb9Var, activity, i, 0, false, null, null);
        this.i0 = sk3Var;
        this.U = new ArrayList();
        this.Z = 0;
        this.a0 = -1;
        this.h0 = new boolean[1];
        this.w = new tw4(this, (byte) 12);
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

    @Override
    public final void O(boolean z) {
        super.O(z);
        y0a y0aVar = this.i0.y0;
        y0aVar.e(false, z);
        y0aVar.d.setText(rf6.M0(2131747703, null));
        y0aVar.e.setVisibility(8);
    }

    public final void W() {
        g8b g8bVar = this.W;
        if (g8bVar != null && g8bVar.I != 0) {
            ConnectionsManager.getInstance(g8bVar.c).cancelRequest(g8bVar.I, true);
            g8bVar.I = 0;
        }
        this.V = false;
        if (this.a0 >= 0) {
            ConnectionsManager.getInstance(this.T).cancelRequest(this.a0, true);
            this.a0 = -1;
        }
        pm.r(this.g0);
        this.Z++;
        this.Y = false;
    }

    public final void X() {
        rb9 rb9Var;
        if (!TextUtils.isEmpty(this.d0) && !this.b0 && !this.Y && (rb9Var = this.d) != null) {
            for (int i = 0; i < rb9Var.getChildCount(); i++) {
                if (rb9Var.getChildAt(i) instanceof zm4) {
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
        t85 t85Var = new t85(this, i, Y, (byte) 3);
        this.g0 = t85Var;
        pm.i3(t85Var, 300L);
    }
}
