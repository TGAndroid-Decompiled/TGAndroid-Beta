package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
public final class bd extends ec {
    public final xc E;
    public String F;
    public final ArrayList G;
    public String H;
    public String I;
    public boolean J;
    public boolean K;
    public int L;
    public String M;
    public final ArrayList N;
    public String O;
    public boolean P;
    public final ArrayList Q;
    public final c1 R;
    public final ArrayList S;
    public final nc y;

    public bd(int i, View view, hn2 hn2Var, wqb wqbVar) {
        super(i, view, hn2Var, wqbVar);
        this.G = new ArrayList();
        this.H = "";
        this.L = -1;
        this.N = new ArrayList();
        this.Q = new ArrayList();
        this.R = new c1(this, (byte) 8);
        this.S = new ArrayList();
        this.y = nc.c(i);
        xc xcVar = new xc(this, view.getContext());
        this.E = xcVar;
        this.f.a(xcVar, dve.o(264, -2));
    }

    public static TL_agent.agentModel f(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((TL_agent.agentModel) arrayList.get(i)).id, str)) {
                return (TL_agent.agentModel) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final int getMenuAnchorTint() {
        int i = uc.h;
        return brb.p1(0.06f, brb.v0(brb.Le, this.d));
    }

    @Override
    public final int getMenuDimAlpha() {
        return 51;
    }

    public final void k(boolean z) {
        String str;
        xc xcVar = this.E;
        String str2 = null;
        if (z) {
            hm.r(this.R);
            if (this.L >= 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.L, true);
                this.L = -1;
            }
            ArrayList arrayList = this.G;
            arrayList.clear();
            this.I = null;
            this.J = false;
            this.K = false;
            if (TextUtils.isEmpty(this.H)) {
                ArrayList arrayList2 = this.N;
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    this.I = this.O;
                    this.J = this.P;
                    xcVar.c();
                    return;
                }
            }
        }
        if (!this.K && !this.J && (str = this.F) != null) {
            this.K = true;
            String str3 = this.H;
            String str4 = this.I;
            wf2 wf2Var = new wf2(this, str3, (byte) 2);
            nc ncVar = this.y;
            ncVar.getClass();
            TL_agent.getModels getmodels = new TL_agent.getModels();
            getmodels.provider = str;
            if (TextUtils.isEmpty(str3)) {
                str3 = null;
            }
            getmodels.query = str3;
            if (!TextUtils.isEmpty(str4)) {
                str2 = str4;
            }
            getmodels.offset = str2;
            getmodels.limit = 20;
            this.L = ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(getmodels, new lc((byte) 0), wf2Var);
            xcVar.c();
        }
    }
}
