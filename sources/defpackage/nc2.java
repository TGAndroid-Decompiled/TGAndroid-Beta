package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class nc2 extends ai9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public mc2 f;
    public final oc2 h;

    public nc2(oc2 oc2Var, Context context) {
        this.h = oc2Var;
        this.c = context;
    }

    @Override
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        oc2 oc2Var = this.h;
        if (!oc2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (oc2Var.b.getAdapter() == oc2Var.e) {
            oc2Var.d.c();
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
        wr3 wr3Var = Utilities.g;
        mc2 mc2Var = new mc2(this, str, (byte) 0);
        this.f = mc2Var;
        wr3Var.c(mc2Var, 300L);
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
    public final void t(cj9 cj9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = bf2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        xq6 xq6Var = (xq6) cj9Var.a;
        xq6Var.setTag(Integer.valueOf(i));
        xq6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        xq6 xq6Var = new xq6(6, 2, null, this.c, false);
        r1c.h(p0c.X5, null, xq6Var);
        return new cj9(xq6Var);
    }
}
