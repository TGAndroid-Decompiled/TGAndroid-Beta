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
public final class qpa extends jf9 {
    public final Context c;
    public final v3a e;
    public ppa f;
    public final tub n;
    public final uqa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public qpa(uqa uqaVar, Context context) {
        this.s = uqaVar;
        this.c = context;
        v3a v3aVar = new v3a(true);
        this.e = v3aVar;
        v3aVar.a = new opa(this);
        this.n = uqaVar.s1.e();
    }

    @Override
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof kq6) {
            ((kq6) view).a();
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final TLObject E(int i) {
        v3a v3aVar = this.e;
        int size = v3aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) v3aVar.g.get(i);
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
        v3a v3aVar = this.e;
        if (pe2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        v3aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.s.b0;
            if (i >= spaVarArr.length) {
                break;
            }
            if (spaVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            is3 is3Var = Utilities.g;
            ppa ppaVar = new ppa(this, str, (byte) 0);
            this.f = ppaVar;
            is3Var.c(ppaVar, 300L);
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
            uqa uqaVar = this.s;
            if (uqaVar.M0) {
                spa spaVar = uqaVar.b0[0];
                if (spaVar.y == 7 && spaVar.h.getAdapter() != this) {
                    uqaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        qzc b2;
        SpannableStringBuilder spannableStringBuilder;
        uqa uqaVar = this.s;
        e eVar = uqaVar.k1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(xa7.G1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        n6f.p(b2);
        v3a v3aVar = this.e;
        v3aVar.g.size();
        String str = v3aVar.n;
        if (str != null) {
            String r = n6f.r(b2);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = nm.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new at4(aje.k6, uqaVar.u1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = kg9Var.a;
        if (view instanceof kq6) {
            kq6 kq6Var = (kq6) view;
            kq6Var.setTag(Integer.valueOf(i));
            kq6Var.c(b2, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.s;
        kq6 kq6Var = new kq6(9, 5, uqaVar.u1, this.c, true);
        cke.h(aje.X5, uqaVar.u1, kq6Var);
        kq6Var.setDelegate(new opa(this));
        return new kg9(kq6Var);
    }
}
