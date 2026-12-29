package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class bd extends fc {
    public final xc H;
    public String I;
    public final ArrayList J;
    public String K;
    public String L;
    public boolean M;
    public boolean N;
    public int O;
    public String P;
    public final ArrayList Q;
    public String R;
    public boolean S;
    public final ArrayList T;
    public final b1 U;
    public final ArrayList V;
    public final nc y;

    public bd(int i, View view, vn2 vn2Var, ule uleVar) {
        super(i, view, vn2Var, uleVar);
        this.J = new ArrayList();
        this.K = "";
        this.O = -1;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.U = new b1(this, (byte) 8);
        this.V = new ArrayList();
        this.y = nc.c(i);
        xc xcVar = new xc(this, view.getContext());
        this.H = xcVar;
        this.f.a(xcVar, euh.o(264, -2));
    }

    public static r7d e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((r7d) arrayList.get(i)).id, str)) {
                return (r7d) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final int getMenuAnchorTint() {
        int i = uc.h;
        return yle.q1(0.06f, yle.u0(yle.Fe, this.d));
    }

    @Override
    public final int getMenuDimAlpha() {
        return 51;
    }

    public final void o(boolean z) {
        String str;
        xc xcVar = this.H;
        String str2 = null;
        if (z) {
            nm.r(this.U);
            if (this.O >= 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
                this.O = -1;
            }
            ArrayList arrayList = this.J;
            arrayList.clear();
            this.L = null;
            this.M = false;
            this.N = false;
            if (TextUtils.isEmpty(this.K)) {
                ArrayList arrayList2 = this.Q;
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    this.L = this.R;
                    this.M = this.S;
                    xcVar.c();
                    return;
                }
            }
        }
        if (!this.N && !this.M && (str = this.I) != null) {
            this.N = true;
            String str3 = this.K;
            String str4 = this.L;
            kg2 kg2Var = new kg2(this, str3, (byte) 2);
            nc ncVar = this.y;
            ncVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.provider = str;
            if (TextUtils.isEmpty(str3)) {
                str3 = null;
            }
            tLMethod.query = str3;
            if (!TextUtils.isEmpty(str4)) {
                str2 = str4;
            }
            tLMethod.offset = str2;
            tLMethod.limit = 20;
            this.O = ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(tLMethod, new lc((byte) 0), kg2Var);
            xcVar.c();
        }
    }
}
