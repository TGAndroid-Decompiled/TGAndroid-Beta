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
public final class uka extends qb9 {
    public final Context c;
    public final sz9 e;
    public tka f;
    public final iqb n;
    public final tla s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public uka(tla tlaVar, Context context) {
        this.s = tlaVar;
        this.c = context;
        sz9 sz9Var = new sz9(true);
        this.e = sz9Var;
        sz9Var.a = new ska(this);
        this.n = tlaVar.s1.g();
    }

    @Override
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof nn6) {
            ((nn6) view).a();
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final TLObject E(int i) {
        sz9 sz9Var = this.e;
        int size = sz9Var.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) sz9Var.g.get(i);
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
        sz9 sz9Var = this.e;
        if (gd2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        sz9Var.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.s.b0;
            if (i >= wkaVarArr.length) {
                break;
            }
            if (wkaVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            tq3 tq3Var = Utilities.g;
            tka tkaVar = new tka(this, str, (byte) 0);
            this.f = tkaVar;
            tq3Var.c(tkaVar, 300L);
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
            tla tlaVar = this.s;
            if (tlaVar.M0) {
                wka wkaVar = tlaVar.b0[0];
                if (wkaVar.y == 7 && wkaVar.h.getAdapter() != this) {
                    tlaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        s8d b2;
        SpannableStringBuilder spannableStringBuilder;
        tla tlaVar = this.s;
        e eVar = tlaVar.k1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(z77.G1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof ksb) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(((ksb) E).user_id));
        } else {
            return;
        }
        iif.p(b2);
        sz9 sz9Var = this.e;
        sz9Var.g.size();
        String str = sz9Var.n;
        if (str != null) {
            String r = iif.r(b2);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = pm.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new nq4(ave.k6, tlaVar.u1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = rc9Var.a;
        if (view instanceof nn6) {
            nn6 nn6Var = (nn6) view;
            nn6Var.setTag(Integer.valueOf(i));
            nn6Var.c(b2, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        tla tlaVar = this.s;
        nn6 nn6Var = new nn6(9, 5, tlaVar.u1, this.c, true);
        bwe.h(ave.X5, tlaVar.u1, nn6Var);
        nn6Var.setDelegate(new ska(this));
        return new rc9(nn6Var);
    }
}
