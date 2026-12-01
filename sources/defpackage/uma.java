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
public final class uma extends pb9 {
    public final Context c;
    public final i0a e;
    public tma f;
    public final TLRPC.Chat n;
    public final coa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public uma(coa coaVar, Context context) {
        this.s = coaVar;
        this.c = context;
        i0a i0aVar = new i0a(true);
        this.e = i0aVar;
        i0aVar.a = new sma(this);
        this.n = coaVar.G1.f();
    }

    @Override
    public final void A(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    public final TLObject E(int i) {
        i0a i0aVar = this.e;
        int size = i0aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) i0aVar.g.get(i);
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
        i0a i0aVar = this.e;
        if (ae2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        i0aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            wma[] wmaVarArr = this.s.n0;
            if (i >= wmaVarArr.length) {
                break;
            }
            if (wmaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            zp3 zp3Var = Utilities.g;
            tma tmaVar = new tma(this, str, (byte) 0);
            this.f = tmaVar;
            zp3Var.d(tmaVar, 300L);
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
            coa coaVar = this.s;
            if (coaVar.Y0) {
                wma wmaVar = coaVar.n0[0];
                if (wmaVar.F == 7 && wmaVar.h.getAdapter() != this) {
                    coaVar.z1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        coa coaVar = this.s;
        e eVar = coaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(z77.B1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        lgc.p(X1);
        i0a i0aVar = this.e;
        i0aVar.g.size();
        String str = i0aVar.n;
        if (str != null) {
            String r = lgc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int z1 = gl.z1(r, str);
            if (z1 != -1) {
                spannableStringBuilder.setSpan(new gq4(zsb.q6, coaVar.I1), z1, str.length() + z1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = vc9Var.a;
        if (view instanceof rm6) {
            rm6 rm6Var = (rm6) view;
            rm6Var.setTag(Integer.valueOf(i));
            rm6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        coa coaVar = this.s;
        rm6 rm6Var = new rm6(this.c, 9, 5, true, coaVar.I1);
        xtb.h(zsb.d6, coaVar.I1, rm6Var);
        rm6Var.setDelegate(new sma(this));
        return new vc9(rm6Var);
    }
}
