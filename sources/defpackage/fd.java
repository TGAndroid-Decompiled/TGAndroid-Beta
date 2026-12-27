package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class fd extends hc {
    public final bd H;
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
    public final qc y;

    public fd(int i, View view, jq2 jq2Var, krd krdVar) {
        super(i, view, jq2Var, krdVar);
        this.J = new ArrayList();
        this.K = "";
        this.O = -1;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.U = new b1(this, (byte) 8);
        this.V = new ArrayList();
        this.y = qc.c(i);
        bd bdVar = new bd(this, view.getContext());
        this.H = bdVar;
        this.f.a(bdVar, tzg.o(264, -2));
    }

    public static bic e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((bic) arrayList.get(i)).id, str)) {
                return (bic) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final int getMenuAnchorTint() {
        int i = yc.h;
        return ord.q1(0.06f, ord.u0(ord.Fe, this.d));
    }

    @Override
    public final int getMenuDimAlpha() {
        return 51;
    }

    public final void o(boolean z) {
        String str;
        bd bdVar = this.H;
        String str2 = null;
        if (z) {
            an.r(this.U);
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
                    bdVar.c();
                    return;
                }
            }
        }
        if (!this.N && !this.M && (str = this.I) != null) {
            this.N = true;
            String str3 = this.K;
            String str4 = this.L;
            vi2 vi2Var = new vi2(this, str3, (byte) 2);
            qc qcVar = this.y;
            qcVar.getClass();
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
            this.O = ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod, new oc((byte) 0), vi2Var);
            bdVar.c();
        }
    }
}
