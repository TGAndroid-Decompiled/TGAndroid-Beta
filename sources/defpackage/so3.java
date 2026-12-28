package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public class so3 extends jf9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final wie h;

    public so3(int i, wie wieVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = wieVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final int b() {
        return sy6.e0(this.d).m1.size();
    }

    @Override
    public void t(kg9 kg9Var, int i) {
        tub tubVar;
        String str;
        sm5 sm5Var = (sm5) kg9Var.a;
        int i2 = this.d;
        tsc tscVar = (tsc) sy6.e0(i2).m1.get(i);
        new TLObject();
        cic cicVar = tscVar.peer;
        long j = cicVar.user_id;
        qzc qzcVar = null;
        if (j != 0) {
            qzcVar = gj7.w1(i2).b2(Long.valueOf(tscVar.peer.user_id));
            tubVar = null;
        } else {
            long j2 = cicVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                tubVar = gj7.w1(i2).O0(Long.valueOf(tscVar.peer.channel_id));
            } else {
                long j3 = cicVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    tubVar = gj7.w1(i2).O0(Long.valueOf(tscVar.peer.chat_id));
                } else {
                    j = 0;
                    tubVar = null;
                }
            }
        }
        sm5Var.setTag(Long.valueOf(j));
        if (qzcVar != null) {
            str = n6f.k(qzcVar, true);
        } else if (tubVar != null) {
            if (tubVar.monoforum) {
                str = kt4.i(i2, tubVar, false);
            } else {
                str = tubVar.title;
            }
        } else {
            str = "";
        }
        sm5Var.a(j, true, str);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        sm5 sm5Var = new sm5(this.h, this.c, this.e);
        if (this.f && !sm5Var.y) {
            sm5Var.y = true;
            yv7.f(sm5Var.h).h(sm5Var, yv7.o3, new en3(sm5Var, (byte) 18));
        }
        sm5Var.setLayoutParams(new wf9(nm.M(80.0f), nm.M(86.0f)));
        return new kg9(sm5Var);
    }
}
