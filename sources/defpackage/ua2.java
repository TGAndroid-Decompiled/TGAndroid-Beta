package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ua2 extends qa9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ta2 f;
    public final va2 h;

    public ua2(va2 va2Var, Context context) {
        this.h = va2Var;
        this.c = context;
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        va2 va2Var = this.h;
        if (!va2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (va2Var.b.getAdapter() == va2Var.e) {
            va2Var.d.c();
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
        gp3 gp3Var = Utilities.g;
        ta2 ta2Var = new ta2(this, str, (byte) 0);
        this.f = ta2Var;
        gp3Var.d(ta2Var, 300L);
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
    public final void t(ub9 ub9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = gd2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ul6 ul6Var = (ul6) ub9Var.a;
        ul6Var.setTag(Integer.valueOf(i));
        ul6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ul6 ul6Var = new ul6(this.c, 6, 2, false, null);
        vsb.h(xrb.d6, null, ul6Var);
        return new ub9(ul6Var);
    }
}
