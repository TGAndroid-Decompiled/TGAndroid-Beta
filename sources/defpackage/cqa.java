package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cqa extends gf9 {
    public final Context c;
    public final p3a e;
    public bqa f;
    public final TLRPC.Chat n;
    public final kra s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public cqa(kra kraVar, Context context) {
        this.s = kraVar;
        this.c = context;
        p3a p3aVar = new p3a(true);
        this.e = p3aVar;
        p3aVar.a = new aqa(this);
        this.n = kraVar.G1.f();
    }

    @Override
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final TLObject E(int i) {
        p3a p3aVar = this.e;
        int size = p3aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) p3aVar.g.get(i);
        }
        return null;
    }

    public final void F(String str, boolean z) {
        long j;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        p3a p3aVar = this.e;
        if (we2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        p3aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = this.s.n0;
            if (i >= eqaVarArr.length) {
                break;
            }
            if (eqaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            dr3 dr3Var = Utilities.g;
            bqa bqaVar = new bqa(this, str, (byte) 0);
            this.f = bqaVar;
            dr3Var.c(bqaVar, 300L);
        }
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        return 22;
    }

    @Override
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            kra kraVar = this.s;
            if (kraVar.Y0) {
                eqa eqaVar = kraVar.n0[0];
                if (eqaVar.F == 7 && eqaVar.h.getAdapter() != this) {
                    kraVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        kra kraVar = this.s;
        e eVar = kraVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(pa7.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        bkc.p(X1);
        p3a p3aVar = this.e;
        p3aVar.g.size();
        String str = p3aVar.n;
        if (str != null) {
            String r = bkc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int B1 = bm.B1(r, str);
            if (B1 != -1) {
                spannableStringBuilder.setSpan(new rr4(nwb.q6, kraVar.I1), B1, str.length() + B1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = ig9Var.a;
        if (view instanceof jp6) {
            jp6 jp6Var = (jp6) view;
            jp6Var.setTag(Integer.valueOf(i));
            jp6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.s;
        jp6 jp6Var = new jp6(this.c, 9, 5, true, kraVar.I1);
        lxb.h(nwb.d6, kraVar.I1, jp6Var);
        jp6Var.setDelegate(new aqa(this));
        return new ig9(jp6Var);
    }
}
