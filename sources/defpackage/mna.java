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
public final class mna extends lc9 {
    public final Context c;
    public final c1a e;
    public lna f;
    public final TLRPC.Chat n;
    public final uoa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public mna(uoa uoaVar, Context context) {
        this.s = uoaVar;
        this.c = context;
        c1a c1aVar = new c1a(true);
        this.e = c1aVar;
        c1aVar.a = new kna(this);
        this.n = uoaVar.G1.f();
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final TLObject E(int i) {
        c1a c1aVar = this.e;
        int size = c1aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) c1aVar.g.get(i);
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
        c1a c1aVar = this.e;
        if (ne2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        c1aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            ona[] onaVarArr = this.s.n0;
            if (i >= onaVarArr.length) {
                break;
            }
            if (onaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            uq3 uq3Var = Utilities.g;
            lna lnaVar = new lna(this, str, (byte) 0);
            this.f = lnaVar;
            uq3Var.d(lnaVar, 300L);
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
            uoa uoaVar = this.s;
            if (uoaVar.Y0) {
                ona onaVar = uoaVar.n0[0];
                if (onaVar.F == 7 && onaVar.h.getAdapter() != this) {
                    uoaVar.z1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        uoa uoaVar = this.s;
        e eVar = uoaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(t87.B1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        mhc.p(X1);
        c1a c1aVar = this.e;
        c1aVar.g.size();
        String str = c1aVar.n;
        if (str != null) {
            String r = mhc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int z1 = ol.z1(r, str);
            if (z1 != -1) {
                spannableStringBuilder.setSpan(new ar4(xtb.q6, uoaVar.I1), z1, str.length() + z1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ln6 ln6Var = (ln6) view;
            ln6Var.setTag(Integer.valueOf(i));
            ln6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        uoa uoaVar = this.s;
        ln6 ln6Var = new ln6(this.c, 9, 5, true, uoaVar.I1);
        vub.h(xtb.d6, uoaVar.I1, ln6Var);
        ln6Var.setDelegate(new kna(this));
        return new pd9(ln6Var);
    }
}
