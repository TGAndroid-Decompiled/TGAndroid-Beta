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
public final class jra extends bh9 {
    public final Context c;
    public final q5a e;
    public ira f;
    public final bxb n;
    public final nsa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public jra(nsa nsaVar, Context context) {
        this.s = nsaVar;
        this.c = context;
        q5a q5aVar = new q5a(true);
        this.e = q5aVar;
        q5aVar.a = new hra(this);
        this.n = nsaVar.s1.e();
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final TLObject E(int i) {
        q5a q5aVar = this.e;
        int size = q5aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) q5aVar.g.get(i);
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
        q5a q5aVar = this.e;
        if (qe2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        q5aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.s.b0;
            if (i >= lraVarArr.length) {
                break;
            }
            if (lraVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            js3 js3Var = Utilities.g;
            ira iraVar = new ira(this, str, (byte) 0);
            this.f = iraVar;
            js3Var.c(iraVar, 300L);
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
            nsa nsaVar = this.s;
            if (nsaVar.M0) {
                lra lraVar = nsaVar.b0[0];
                if (lraVar.y == 7 && lraVar.h.getAdapter() != this) {
                    nsaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        k2d b2;
        SpannableStringBuilder spannableStringBuilder;
        nsa nsaVar = this.s;
        e eVar = nsaVar.k1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(dc7.G1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        faf.p(b2);
        q5a q5aVar = this.e;
        q5aVar.g.size();
        String str = q5aVar.n;
        if (str != null) {
            String r = faf.r(b2);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = nm.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new bt4(yle.k6, nsaVar.u1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = ci9Var.a;
        if (view instanceof fr6) {
            fr6 fr6Var = (fr6) view;
            fr6Var.setTag(Integer.valueOf(i));
            fr6Var.c(b2, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.s;
        fr6 fr6Var = new fr6(9, 5, nsaVar.u1, this.c, true);
        ane.h(yle.X5, nsaVar.u1, fr6Var);
        fr6Var.setDelegate(new hra(this));
        return new ci9(fr6Var);
    }
}
