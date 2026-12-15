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
public final class ira extends cg9 {
    public final Context c;
    public final p4a e;
    public hra f;
    public final TLRPC.Chat n;
    public final qsa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public ira(qsa qsaVar, Context context) {
        this.s = qsaVar;
        this.c = context;
        p4a p4aVar = new p4a(true);
        this.e = p4aVar;
        p4aVar.a = new gra(this);
        this.n = qsaVar.G1.f();
    }

    @Override
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    public final TLObject E(int i) {
        p4a p4aVar = this.e;
        int size = p4aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) p4aVar.g.get(i);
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
        p4a p4aVar = this.e;
        if (bf2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        p4aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            kra[] kraVarArr = this.s.n0;
            if (i >= kraVarArr.length) {
                break;
            }
            if (kraVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            sr3 sr3Var = Utilities.g;
            hra hraVar = new hra(this, str, (byte) 0);
            this.f = hraVar;
            sr3Var.c(hraVar, 300L);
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
            qsa qsaVar = this.s;
            if (qsaVar.Y0) {
                kra kraVar = qsaVar.n0[0];
                if (kraVar.F == 7 && kraVar.h.getAdapter() != this) {
                    qsaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        qsa qsaVar = this.s;
        e eVar = qsaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(ab7.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        rlc.p(X1);
        p4a p4aVar = this.e;
        p4aVar.g.size();
        String str = p4aVar.n;
        if (str != null) {
            String r = rlc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int B1 = bm.B1(r, str);
            if (B1 != -1) {
                spannableStringBuilder.setSpan(new es4(cyb.k6, qsaVar.I1), B1, str.length() + B1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = eh9Var.a;
        if (view instanceof eq6) {
            eq6 eq6Var = (eq6) view;
            eq6Var.setTag(Integer.valueOf(i));
            eq6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        qsa qsaVar = this.s;
        eq6 eq6Var = new eq6(this.c, 9, 5, true, qsaVar.I1);
        ezb.h(cyb.X5, qsaVar.I1, eq6Var);
        eq6Var.setDelegate(new gra(this));
        return new eh9(eq6Var);
    }
}
