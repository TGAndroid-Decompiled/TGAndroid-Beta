package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class go0 extends qy0 {
    public static go0 k1;
    public final do0 h1;
    public final w9a i1;
    public boolean j1;

    public go0(Activity activity, dp0 dp0Var, w9a w9aVar, nvb nvbVar, boolean z) {
        super(1, nvbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = w9aVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        if (qo2.h(svb.w0(svb.h5, this.H0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        ul.n3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.j1 = z3;
        do0 do0Var = new do0(this, getContext(), w9aVar, nvbVar, dp0Var);
        this.h1 = do0Var;
        do0Var.setOverScrollMode(2);
        do0Var.setClipToPadding(false);
        do0Var.setAdapter(new eo0(dp0Var, w9aVar));
        do0Var.setPosition(0);
        this.N = do0Var;
        dp0Var.k2 = new co0(this, (byte) 0);
        dp0Var.i2 = new e27(this, w9aVar, (byte) 8);
        w9aVar.l2 = new fo0(this, dp0Var, nvbVar);
        w9aVar.j2 = new co0(this, (byte) 1);
        if (!z) {
            qh7.s1(this.a).O1().T();
        }
        z31.a(this.c, new tz((byte) 1));
    }

    public static void y0(e eVar, nvb nvbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = nvbVar instanceof b83;
        if (z) {
            eVar2 = new uv0(eVar);
        } else {
            eVar2 = eVar;
        }
        go0 go0Var = new go0(eVar.getParentActivity(), new dp0(eVar2, j, prepaidGiveaway), new w9a(eVar2, j), eVar2.getResourceProvider(), z);
        go0Var.show();
        k1 = go0Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void E() {
        super.E();
        k1 = null;
    }

    @Override
    public final void W(Configuration configuration) {
        boolean z;
        this.i1.W(configuration);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        this.j1 = z;
    }

    @Override
    public final void onBackPressed() {
        String M0;
        do0 do0Var = this.h1;
        if (do0Var.getCurrentPosition() > 0) {
            w9a w9aVar = this.i1;
            HashSet hashSet = w9aVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = w9aVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    ul.v1(w9aVar.b);
                }
                do0Var.E(0);
                return;
            }
            byte b = w9aVar.i2;
            Context context = w9aVar.getContext();
            nvb nvbVar = w9aVar.H0;
            r9a r9aVar = new r9a(w9aVar, (byte) 0);
            r9a r9aVar2 = new r9a(w9aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
            String M02 = fg6.M0(2131743432, "UnsavedChanges");
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = fg6.M0(2131753582, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = fg6.M0(2131753583, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = fg6.M0(2131753581, "BoostingApplyChangesUsers");
            }
            wdVar.U = M0;
            alertDialog$Builder.j(fg6.M0(2131754201, "ApplyTheme"), new wh0(r9aVar, (byte) 3));
            alertDialog$Builder.g(fg6.M0(2131751364, "Discard"), new wh0(r9aVar2, (byte) 4));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
