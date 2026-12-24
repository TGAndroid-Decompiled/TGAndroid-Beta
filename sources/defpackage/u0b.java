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
public final class u0b extends to9 {
    public final Context c;
    public final wda e;
    public t0b f;
    public final TLRPC.Chat n;
    public final a2b s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public u0b(a2b a2bVar, Context context) {
        this.s = a2bVar;
        this.c = context;
        wda wdaVar = new wda(true);
        this.e = wdaVar;
        wdaVar.a = new s0b(this);
        this.n = a2bVar.s1.e();
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final TLObject E(int i) {
        wda wdaVar = this.e;
        int size = wdaVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) wdaVar.g.get(i);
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
        wda wdaVar = this.e;
        if (hh2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        wdaVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.s.b0;
            if (i >= w0bVarArr.length) {
                break;
            }
            if (w0bVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            pv3 pv3Var = Utilities.g;
            t0b t0bVar = new t0b(this, str, (byte) 0);
            this.f = t0bVar;
            pv3Var.c(t0bVar, 300L);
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
            a2b a2bVar = this.s;
            if (a2bVar.M0) {
                w0b w0bVar = a2bVar.b0[0];
                if (w0bVar.y == 7 && w0bVar.h.getAdapter() != this) {
                    a2bVar.D1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        TLRPC.User a2;
        SpannableStringBuilder spannableStringBuilder;
        a2b a2bVar = this.s;
        e eVar = a2bVar.k1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            a2 = eVar.getMessagesController().a2(Long.valueOf(fi7.F1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            a2 = eVar.getMessagesController().a2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        uwc.p(a2);
        wda wdaVar = this.e;
        wdaVar.g.size();
        String str = wdaVar.n;
        if (str != null) {
            String r = uwc.r(a2);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = cn.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new fx4(l8c.k6, a2bVar.u1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = vp9Var.a;
        if (view instanceof yw6) {
            yw6 yw6Var = (yw6) view;
            yw6Var.setTag(Integer.valueOf(i));
            yw6Var.c(a2, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        a2b a2bVar = this.s;
        yw6 yw6Var = new yw6(9, 5, a2bVar.u1, this.c, true);
        n9c.h(l8c.X5, a2bVar.u1, yw6Var);
        yw6Var.setDelegate(new s0b(this));
        return new vp9(yw6Var);
    }
}
