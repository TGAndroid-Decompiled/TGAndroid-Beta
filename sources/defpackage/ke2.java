package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ke2 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public je2 f;
    public final le2 h;

    public ke2(le2 le2Var, Context context) {
        this.h = le2Var;
        this.c = context;
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        le2 le2Var = this.h;
        if (!le2Var.R) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (le2Var.b.getAdapter() == le2Var.e) {
            le2Var.d.c();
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
        jv3 jv3Var = Utilities.g;
        je2 je2Var = new je2(this, str, (byte) 0);
        this.f = je2Var;
        jv3Var.c(je2Var, 300L);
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
    public final void t(pp9 pp9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = yg2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        sw6 sw6Var = (sw6) pp9Var.a;
        sw6Var.setTag(Integer.valueOf(i));
        sw6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        sw6 sw6Var = new sw6(6, 2, null, this.c, false);
        qsd.h(ord.X5, null, sw6Var);
        return new pp9(sw6Var);
    }
}
