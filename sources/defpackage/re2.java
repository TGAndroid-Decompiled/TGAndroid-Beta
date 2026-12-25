package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class re2 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public qe2 f;
    public final se2 h;

    public re2(se2 se2Var, Context context) {
        this.h = se2Var;
        this.c = context;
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
        if (vo9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        se2 se2Var = this.h;
        if (!se2Var.R) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (se2Var.b.getAdapter() == se2Var.e) {
            se2Var.d.c();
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
        nv3 nv3Var = Utilities.g;
        qe2 qe2Var = new qe2(this, str, (byte) 0);
        this.f = qe2Var;
        nv3Var.c(qe2Var, 300L);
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
    public final void t(vo9 vo9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = fh2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ww6 ww6Var = (ww6) vo9Var.a;
        ww6Var.setTag(Integer.valueOf(i));
        ww6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ww6 ww6Var = new ww6(6, 2, null, this.c, false);
        f8c.h(d7c.X5, null, ww6Var);
        return new vo9(ww6Var);
    }
}
