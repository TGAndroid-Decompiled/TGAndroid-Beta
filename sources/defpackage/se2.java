package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class se2 extends to9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public re2 f;
    public final te2 h;

    public se2(te2 te2Var, Context context) {
        this.h = te2Var;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        te2 te2Var = this.h;
        if (!te2Var.R) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (te2Var.b.getAdapter() == te2Var.e) {
            te2Var.d.c();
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
        pv3 pv3Var = Utilities.g;
        re2 re2Var = new re2(this, str, (byte) 0);
        this.f = re2Var;
        pv3Var.c(re2Var, 300L);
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
    public final void t(vp9 vp9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = hh2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        yw6 yw6Var = (yw6) vp9Var.a;
        yw6Var.setTag(Integer.valueOf(i));
        yw6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        yw6 yw6Var = new yw6(6, 2, null, this.c, false);
        n9c.h(l8c.X5, null, yw6Var);
        return new vp9(yw6Var);
    }
}
