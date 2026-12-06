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
public final class hpa extends be9 {
    public final Context c;
    public final u2a e;
    public gpa f;
    public final TLRPC.Chat n;
    public final oqa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public hpa(oqa oqaVar, Context context) {
        this.s = oqaVar;
        this.c = context;
        u2a u2aVar = new u2a(true);
        this.e = u2aVar;
        u2aVar.a = new fpa(this);
        this.n = oqaVar.G1.f();
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final TLObject E(int i) {
        u2a u2aVar = this.e;
        int size = u2aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) u2aVar.g.get(i);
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
        u2a u2aVar = this.e;
        if (se2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        u2aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = this.s.n0;
            if (i >= jpaVarArr.length) {
                break;
            }
            if (jpaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            ar3 ar3Var = Utilities.g;
            gpa gpaVar = new gpa(this, str, (byte) 0);
            this.f = gpaVar;
            ar3Var.c(gpaVar, 300L);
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
            oqa oqaVar = this.s;
            if (oqaVar.Y0) {
                jpa jpaVar = oqaVar.n0[0];
                if (jpaVar.F == 7 && jpaVar.h.getAdapter() != this) {
                    oqaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        oqa oqaVar = this.s;
        e eVar = oqaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(k97.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        ijc.p(X1);
        u2a u2aVar = this.e;
        u2aVar.g.size();
        String str = u2aVar.n;
        if (str != null) {
            String r = ijc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int A1 = ul.A1(r, str);
            if (A1 != -1) {
                spannableStringBuilder.setSpan(new lr4(svb.q6, oqaVar.I1), A1, str.length() + A1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = ef9Var.a;
        if (view instanceof co6) {
            co6 co6Var = (co6) view;
            co6Var.setTag(Integer.valueOf(i));
            co6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        oqa oqaVar = this.s;
        co6 co6Var = new co6(this.c, 9, 5, true, oqaVar.I1);
        qwb.h(svb.d6, oqaVar.I1, co6Var);
        co6Var.setDelegate(new fpa(this));
        return new ef9(co6Var);
    }
}
