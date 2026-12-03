package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class cc2 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public bc2 f;
    public final dc2 h;

    public cc2(dc2 dc2Var, Context context) {
        this.h = dc2Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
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
        dc2 dc2Var = this.h;
        if (!dc2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (dc2Var.b.getAdapter() == dc2Var.e) {
            dc2Var.d.c();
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
        vq3 vq3Var = Utilities.g;
        bc2 bc2Var = new bc2(this, str, (byte) 0);
        this.f = bc2Var;
        vq3Var.c(bc2Var, 300L);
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
        String K = oe2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        mn6 mn6Var = (mn6) pd9Var.a;
        mn6Var.setTag(Integer.valueOf(i));
        mn6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        mn6 mn6Var = new mn6(this.c, 6, 2, false, null);
        uub.h(wtb.d6, null, mn6Var);
        return new pd9(mn6Var);
    }
}
