package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tlgen.TLMethod_agent_getModels;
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

    public fd(int i, View view, rq2 rq2Var, h8c h8cVar) {
        super(i, view, rq2Var, h8cVar);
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
        this.f.a(bdVar, mgf.o(264, -2));
    }

    public static TL_agent.agentModel e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((TL_agent.agentModel) arrayList.get(i)).id, str)) {
                return (TL_agent.agentModel) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final int getMenuAnchorTint() {
        int i = yc.h;
        return l8c.q1(0.06f, l8c.u0(l8c.Fe, this.d));
    }

    @Override
    public final int getMenuDimAlpha() {
        return 51;
    }

    public final void n(boolean z) {
        String str;
        bd bdVar = this.H;
        String str2 = null;
        if (z) {
            cn.r(this.U);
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
            ej2 ej2Var = new ej2(this, str3, (byte) 2);
            qc qcVar = this.y;
            qcVar.getClass();
            TLMethod_agent_getModels tLMethod_agent_getModels = new TLMethod_agent_getModels();
            tLMethod_agent_getModels.provider = str;
            if (TextUtils.isEmpty(str3)) {
                str3 = null;
            }
            tLMethod_agent_getModels.query = str3;
            if (!TextUtils.isEmpty(str4)) {
                str2 = str4;
            }
            tLMethod_agent_getModels.offset = str2;
            tLMethod_agent_getModels.limit = 20;
            this.O = ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_getModels, new oc((byte) 0), ej2Var);
            bdVar.c();
        }
    }
}
