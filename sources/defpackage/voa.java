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
public final class voa extends sd9 {
    public final Context c;
    public final j2a e;
    public uoa f;
    public final TLRPC.Chat n;
    public final bqa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public voa(bqa bqaVar, Context context) {
        this.s = bqaVar;
        this.c = context;
        j2a j2aVar = new j2a(true);
        this.e = j2aVar;
        j2aVar.a = new toa(this);
        this.n = bqaVar.G1.f();
    }

    @Override
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final TLObject E(int i) {
        j2a j2aVar = this.e;
        int size = j2aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) j2aVar.g.get(i);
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
        j2a j2aVar = this.e;
        if (ne2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        j2aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            xoa[] xoaVarArr = this.s.n0;
            if (i >= xoaVarArr.length) {
                break;
            }
            if (xoaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            vq3 vq3Var = Utilities.g;
            uoa uoaVar = new uoa(this, str, (byte) 0);
            this.f = uoaVar;
            vq3Var.c(uoaVar, 300L);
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
            bqa bqaVar = this.s;
            if (bqaVar.Y0) {
                xoa xoaVar = bqaVar.n0[0];
                if (xoaVar.F == 7 && xoaVar.h.getAdapter() != this) {
                    bqaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        bqa bqaVar = this.s;
        e eVar = bqaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(e97.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        bjc.p(X1);
        j2a j2aVar = this.e;
        j2aVar.g.size();
        String str = j2aVar.n;
        if (str != null) {
            String r = bjc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int A1 = pl.A1(r, str);
            if (A1 != -1) {
                spannableStringBuilder.setSpan(new jr4(lvb.q6, bqaVar.I1), A1, str.length() + A1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = ue9Var.a;
        if (view instanceof wn6) {
            wn6 wn6Var = (wn6) view;
            wn6Var.setTag(Integer.valueOf(i));
            wn6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        bqa bqaVar = this.s;
        wn6 wn6Var = new wn6(this.c, 9, 5, true, bqaVar.I1);
        jwb.h(lvb.d6, bqaVar.I1, wn6Var);
        wn6Var.setDelegate(new toa(this));
        return new ue9(wn6Var);
    }
}
