package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class lc2 extends gf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public kc2 f;
    public final mc2 h;

    public lc2(mc2 mc2Var, Context context) {
        this.h = mc2Var;
        this.c = context;
    }

    @Override
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        mc2 mc2Var = this.h;
        if (!mc2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (mc2Var.b.getAdapter() == mc2Var.e) {
            mc2Var.d.c();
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
        dr3 dr3Var = Utilities.g;
        kc2 kc2Var = new kc2(this, str, (byte) 0);
        this.f = kc2Var;
        dr3Var.c(kc2Var, 300L);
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
    public final void t(ig9 ig9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = we2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        jp6 jp6Var = (jp6) ig9Var.a;
        jp6Var.setTag(Integer.valueOf(i));
        jp6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        jp6 jp6Var = new jp6(this.c, 6, 2, false, null);
        lxb.h(nwb.d6, null, jp6Var);
        return new ig9(jp6Var);
    }
}
