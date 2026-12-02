package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class bc2 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ac2 f;
    public final cc2 h;

    public bc2(cc2 cc2Var, Context context) {
        this.h = cc2Var;
        this.c = context;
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
        if (pd9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        cc2 cc2Var = this.h;
        if (!cc2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (cc2Var.b.getAdapter() == cc2Var.e) {
            cc2Var.d.c();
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
        uq3 uq3Var = Utilities.g;
        ac2 ac2Var = new ac2(this, str, (byte) 0);
        this.f = ac2Var;
        uq3Var.d(ac2Var, 300L);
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
    public final void t(pd9 pd9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = ne2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ln6 ln6Var = (ln6) pd9Var.a;
        ln6Var.setTag(Integer.valueOf(i));
        ln6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ln6 ln6Var = new ln6(this.c, 6, 2, false, null);
        vub.h(xtb.d6, null, ln6Var);
        return new pd9(ln6Var);
    }
}
