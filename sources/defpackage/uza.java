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
public final class uza extends tn9 {
    public final Context c;
    public final wca e;
    public tza f;
    public final TLRPC.Chat n;
    public final a1b s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public uza(a1b a1bVar, Context context) {
        this.s = a1bVar;
        this.c = context;
        wca wcaVar = new wca(true);
        this.e = wcaVar;
        wcaVar.a = new sza(this);
        this.n = a1bVar.s1.e();
    }

    @Override
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final TLObject E(int i) {
        wca wcaVar = this.e;
        int size = wcaVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) wcaVar.g.get(i);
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
        wca wcaVar = this.e;
        if (fh2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        wcaVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            wza[] wzaVarArr = this.s.b0;
            if (i >= wzaVarArr.length) {
                break;
            }
            if (wzaVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            nv3 nv3Var = Utilities.g;
            tza tzaVar = new tza(this, str, (byte) 0);
            this.f = tzaVar;
            nv3Var.c(tzaVar, 300L);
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
            a1b a1bVar = this.s;
            if (a1bVar.M0) {
                wza wzaVar = a1bVar.b0[0];
                if (wzaVar.y == 7 && wzaVar.h.getAdapter() != this) {
                    a1bVar.D1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        TLRPC.User b2;
        SpannableStringBuilder spannableStringBuilder;
        a1b a1bVar = this.s;
        e eVar = a1bVar.k1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(qh7.F1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        lvc.p(b2);
        wca wcaVar = this.e;
        wcaVar.g.size();
        String str = wcaVar.n;
        if (str != null) {
            String r = lvc.r(b2);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = cn.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new dx4(d7c.k6, a1bVar.u1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ww6 ww6Var = (ww6) view;
            ww6Var.setTag(Integer.valueOf(i));
            ww6Var.c(b2, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        a1b a1bVar = this.s;
        ww6 ww6Var = new ww6(9, 5, a1bVar.u1, this.c, true);
        f8c.h(d7c.X5, a1bVar.u1, ww6Var);
        ww6Var.setDelegate(new sza(this));
        return new vo9(ww6Var);
    }
}
