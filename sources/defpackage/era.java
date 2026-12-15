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
public final class era extends zf9 {
    public final Context c;
    public final m4a e;
    public dra f;
    public final TLRPC.Chat n;
    public final nsa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public era(nsa nsaVar, Context context) {
        this.s = nsaVar;
        this.c = context;
        m4a m4aVar = new m4a(true);
        this.e = m4aVar;
        m4aVar.a = new cra(this);
        this.n = nsaVar.G1.f();
    }

    @Override
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final TLObject E(int i) {
        m4a m4aVar = this.e;
        int size = m4aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) m4aVar.g.get(i);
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
        m4a m4aVar = this.e;
        if (bf2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        m4aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            gra[] graVarArr = this.s.n0;
            if (i >= graVarArr.length) {
                break;
            }
            if (graVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            qr3 qr3Var = Utilities.g;
            dra draVar = new dra(this, str, (byte) 0);
            this.f = draVar;
            qr3Var.c(draVar, 300L);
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
            if (nsaVar.Y0) {
                gra graVar = nsaVar.n0[0];
                if (graVar.F == 7 && graVar.h.getAdapter() != this) {
                    nsaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        nsa nsaVar = this.s;
        e eVar = nsaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(xa7.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        klc.p(X1);
        m4a m4aVar = this.e;
        m4aVar.g.size();
        String str = m4aVar.n;
        if (str != null) {
            String r = klc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int B1 = bm.B1(r, str);
            if (B1 != -1) {
                spannableStringBuilder.setSpan(new cs4(vxb.k6, nsaVar.I1), B1, str.length() + B1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = bh9Var.a;
        if (view instanceof cq6) {
            cq6 cq6Var = (cq6) view;
            cq6Var.setTag(Integer.valueOf(i));
            cq6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.s;
        cq6 cq6Var = new cq6(this.c, 9, 5, true, nsaVar.I1);
        xyb.h(vxb.X5, nsaVar.I1, cq6Var);
        cq6Var.setDelegate(new cra(this));
        return new bh9(cq6Var);
    }
}
