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
public final class m0b extends no9 {
    public final Context c;
    public final oda e;
    public l0b f;
    public final TLRPC.Chat n;
    public final s1b s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public m0b(s1b s1bVar, Context context) {
        this.s = s1bVar;
        this.c = context;
        oda odaVar = new oda(true);
        this.e = odaVar;
        odaVar.a = new k0b(this);
        this.n = s1bVar.s1.e();
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final TLObject E(int i) {
        oda odaVar = this.e;
        int size = odaVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) odaVar.g.get(i);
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
        oda odaVar = this.e;
        if (yg2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        odaVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = this.s.b0;
            if (i >= o0bVarArr.length) {
                break;
            }
            if (o0bVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            jv3 jv3Var = Utilities.g;
            l0b l0bVar = new l0b(this, str, (byte) 0);
            this.f = l0bVar;
            jv3Var.c(l0bVar, 300L);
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
            s1b s1bVar = this.s;
            if (s1bVar.M0) {
                o0b o0bVar = s1bVar.b0[0];
                if (o0bVar.y == 7 && o0bVar.h.getAdapter() != this) {
                    s1bVar.D1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        TLRPC.User b2;
        SpannableStringBuilder spannableStringBuilder;
        s1b s1bVar = this.s;
        e eVar = s1bVar.k1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(vh7.F1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        zfe.p(b2);
        oda odaVar = this.e;
        odaVar.g.size();
        String str = odaVar.n;
        if (str != null) {
            String r = zfe.r(b2);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = an.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new zw4(ord.k6, s1bVar.u1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = pp9Var.a;
        if (view instanceof sw6) {
            sw6 sw6Var = (sw6) view;
            sw6Var.setTag(Integer.valueOf(i));
            sw6Var.c(b2, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        s1b s1bVar = this.s;
        sw6 sw6Var = new sw6(9, 5, s1bVar.u1, this.c, true);
        qsd.h(ord.X5, s1bVar.u1, sw6Var);
        sw6Var.setDelegate(new k0b(this));
        return new pp9(sw6Var);
    }
}
