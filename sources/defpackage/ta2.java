package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ta2 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public sa2 f;
    public final ua2 h;

    public ta2(ua2 ua2Var, Context context) {
        this.h = ua2Var;
        this.c = context;
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        ua2 ua2Var = this.h;
        if (!ua2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (ua2Var.b.getAdapter() == ua2Var.e) {
            ua2Var.d.c();
        }
        super.f();
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.d.clear();
            this.e.clear();
            super.f();
            return;
        }
        dp3 dp3Var = Utilities.g;
        sa2 sa2Var = new sa2(this, str, (byte) 0);
        this.f = sa2Var;
        dp3Var.d(sa2Var, 300L);
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = fd2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        qk6 qk6Var = (qk6) na9Var.a;
        qk6Var.setTag(Integer.valueOf(i));
        qk6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        qk6 qk6Var = new qk6(this.c, 6, 2, false, null);
        nrb.h(pqb.d6, null, qk6Var);
        return new na9(qk6Var);
    }
}
