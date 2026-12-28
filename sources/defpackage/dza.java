package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
public final class dza extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(int i, cza czaVar) {
        d3f M = d3f.M(dza.class);
        M.v = 1;
        M.A = i;
        M.H = czaVar;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        String str;
        eza ezaVar = (eza) view;
        cza czaVar = (cza) d3fVar.H;
        int i = d3fVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ezaVar.s = z2;
        cg0 cg0Var = ezaVar.d;
        TextView textView = ezaVar.e;
        m45 m45Var = ezaVar.c;
        ezaVar.w = czaVar;
        if (i == 0) {
            m45Var.d(null);
            m45Var.e(null);
            tpc tpcVar = czaVar.c;
            textView.setText(tpcVar.name);
            ezaVar.b(80, d3fVar.H, tpcVar.document, true);
            cg0Var.setColorFilter(null);
            m45Var.A = aje.xi;
            str = c3b.y1(tpcVar.rarity, numArr);
        } else if (i == 1) {
            rpc rpcVar = czaVar.a;
            xpc xpcVar = czaVar.b;
            m45Var.d(rpcVar);
            m45Var.e(xpcVar);
            m45Var.A = aje.X5;
            textView.setText(rpcVar.name);
            ezaVar.b(48, d3fVar.H, xpcVar.document, false);
            cg0Var.setColorFilter(new PorterDuffColorFilter(ro2.p(rpcVar.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = c3b.y1(rpcVar.rarity, numArr);
        } else if (i == 2) {
            rpc rpcVar2 = czaVar.a;
            xpc xpcVar2 = czaVar.b;
            m45Var.d(rpcVar2);
            m45Var.e(xpcVar2);
            m45Var.A = aje.X5;
            textView.setText(xpcVar2.name);
            ezaVar.b(64, d3fVar.H, xpcVar2.document, false);
            cg0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = c3b.y1(xpcVar2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            cke.X(textView, aje.d5, ezaVar.a);
        } else {
            cke.q(textView);
            textView.setTextColor(-1);
        }
        ezaVar.f.setText(str);
        ezaVar.h = numArr[0];
        ezaVar.a();
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new eza(context, wieVar);
    }
}
