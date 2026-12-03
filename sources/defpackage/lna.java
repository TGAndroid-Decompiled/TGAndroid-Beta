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
public final class lna extends kc9 {
    public final Context c;
    public final b1a e;
    public kna f;
    public final TLRPC.Chat n;
    public final toa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public lna(toa toaVar, Context context) {
        this.s = toaVar;
        this.c = context;
        b1a b1aVar = new b1a(true);
        this.e = b1aVar;
        b1aVar.a = new jna(this);
        this.n = toaVar.G1.f();
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final TLObject E(int i) {
        b1a b1aVar = this.e;
        int size = b1aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) b1aVar.g.get(i);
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
        b1a b1aVar = this.e;
        if (ne2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        b1aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            nna[] nnaVarArr = this.s.n0;
            if (i >= nnaVarArr.length) {
                break;
            }
            if (nnaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            uq3 uq3Var = Utilities.g;
            kna knaVar = new kna(this, str, (byte) 0);
            this.f = knaVar;
            uq3Var.d(knaVar, 300L);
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
            toa toaVar = this.s;
            if (toaVar.Y0) {
                nna nnaVar = toaVar.n0[0];
                if (nnaVar.F == 7 && nnaVar.h.getAdapter() != this) {
                    toaVar.z1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        toa toaVar = this.s;
        e eVar = toaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(s87.B1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        lhc.p(X1);
        b1a b1aVar = this.e;
        b1aVar.g.size();
        String str = b1aVar.n;
        if (str != null) {
            String r = lhc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int z1 = ol.z1(r, str);
            if (z1 != -1) {
                spannableStringBuilder.setSpan(new zq4(wtb.q6, toaVar.I1), z1, str.length() + z1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = od9Var.a;
        if (view instanceof kn6) {
            kn6 kn6Var = (kn6) view;
            kn6Var.setTag(Integer.valueOf(i));
            kn6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        toa toaVar = this.s;
        kn6 kn6Var = new kn6(this.c, 9, 5, true, toaVar.I1);
        uub.h(wtb.d6, toaVar.I1, kn6Var);
        kn6Var.setDelegate(new jna(this));
        return new od9(kn6Var);
    }
}
