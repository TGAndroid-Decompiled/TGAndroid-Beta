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
public final class rla extends qa9 {
    public final Context c;
    public final jz9 e;
    public qla f;
    public final TLRPC.Chat n;
    public final yma s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public rla(yma ymaVar, Context context) {
        this.s = ymaVar;
        this.c = context;
        jz9 jz9Var = new jz9(true);
        this.e = jz9Var;
        jz9Var.a = new pla(this);
        this.n = ymaVar.G1.e();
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
        return true;
    }

    public final TLObject E(int i) {
        jz9 jz9Var = this.e;
        int size = jz9Var.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) jz9Var.g.get(i);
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
        jz9 jz9Var = this.e;
        if (gd2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        jz9Var.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            tla[] tlaVarArr = this.s.n0;
            if (i >= tlaVarArr.length) {
                break;
            }
            if (tlaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            gp3 gp3Var = Utilities.g;
            qla qlaVar = new qla(this, str, (byte) 0);
            this.f = qlaVar;
            gp3Var.d(qlaVar, 300L);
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
            yma ymaVar = this.s;
            if (ymaVar.Y0) {
                tla tlaVar = ymaVar.n0[0];
                if (tlaVar.F == 7 && tlaVar.h.getAdapter() != this) {
                    ymaVar.z1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        yma ymaVar = this.s;
        e eVar = ymaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(a77.B1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        jfc.p(X1);
        jz9 jz9Var = this.e;
        jz9Var.g.size();
        String str = jz9Var.n;
        if (str != null) {
            String r = jfc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int z1 = hl.z1(r, str);
            if (z1 != -1) {
                spannableStringBuilder.setSpan(new kp4(xrb.q6, ymaVar.I1), z1, str.length() + z1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ul6 ul6Var = (ul6) view;
            ul6Var.setTag(Integer.valueOf(i));
            ul6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        yma ymaVar = this.s;
        ul6 ul6Var = new ul6(this.c, 9, 5, true, ymaVar.I1);
        vsb.h(xrb.d6, ymaVar.I1, ul6Var);
        ul6Var.setDelegate(new pla(this));
        return new ub9(ul6Var);
    }
}
