package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class rq0 extends qb9 {
    public final byte c;
    public Object d;
    public Object e;
    public Object f;

    public rq0(q22 q22Var, Context context) {
        this.c = (byte) 2;
        this.f = q22Var;
        this.d = new ArrayList();
        this.e = context;
    }

    @Override
    public final void B(xb9 xb9Var) {
        switch (this.c) {
            case 1:
                ((qb9) this.d).B(new qz0(this, xb9Var));
                return;
            default:
                super.B(xb9Var);
                return;
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                return true;
            case 1:
                return ((qb9) this.d).D(rc9Var);
            case 2:
                if (rc9Var.f == 0) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final void E(ArrayList arrayList, boolean z) {
        rb9 rb9Var = ((b7f) this.f).r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = rb9Var.canScrollVertically(-1);
        f48.a(new p52(this, arrayList, (byte) 6), true).c(this);
        if (!canScrollVertically) {
            rb9Var.B0(0);
        }
    }

    public final void F(bm6 bm6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) this.f;
        arrayList3.clear();
        for (int i = 0; i < bm6Var.m(); i++) {
            qlb qlbVar = (qlb) bm6Var.n(i);
            for (int i2 = 0; i2 < qlbVar.commands.size(); i2++) {
                nlb nlbVar = qlbVar.commands.get(i2);
                if (nlbVar != null && nlbVar.command != null) {
                    arrayList.add("/" + nlbVar.command);
                    arrayList2.add(nlbVar.description);
                    arrayList3.add(Boolean.valueOf(nlbVar.ephemeral));
                }
            }
        }
        f();
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.d).size();
            case 1:
                return ((qb9) this.d).b() + 1;
            case 2:
                return ((ArrayList) this.d).size();
            default:
                return ((ArrayList) this.d).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 1:
                sz0 sz0Var = (sz0) this.f;
                if (sz0Var.I1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((qb9) this.d).d(i - (!sz0Var.I1 ? 1 : 0));
            case 2:
                return 0;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void t(defpackage.rc9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq0.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                Context context = viewGroup.getContext();
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.setPadding(pm.M(16.0f), pm.M(8.0f), pm.M(16.0f), pm.M(8.0f));
                ac acVar = new ac(context, (byte) 17);
                linearLayout.b = acVar;
                ws7.i(acVar);
                acVar.setTextSize(1, 16.0f);
                int i2 = ave.A6;
                bwe.X(acVar, i2, null);
                acVar.setTag(Integer.valueOf(i2));
                acVar.setMaxLines(2);
                acVar.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(acVar, g2i.q(-1, -2, 1.0f, 16, 0, 0, pm.M(8.0f), 0));
                TextView textView = new TextView(context);
                linearLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                int i3 = ave.s6;
                bwe.X(textView, i3, null);
                textView.setTag(Integer.valueOf(i3));
                linearLayout.addView(textView, g2i.p(-2, -2, 0.0f, 16));
                linearLayout.setLayoutParams(new dc9(-1, -2));
                return new rc9(linearLayout);
            case 1:
                if (i == -1000) {
                    return new rc9(new wb((sz0) this.f, (Context) this.e));
                }
                return ((qb9) this.d).x(viewGroup, i);
            case 2:
                p22 p22Var = new p22(this, (Context) this.e);
                p22Var.b = false;
                return new rc9(p22Var);
            default:
                a7f a7fVar = new a7f((b7f) this.f, viewGroup.getContext());
                a7fVar.setLayoutParams(new dc9(-1, -2));
                return new rc9(a7fVar);
        }
    }

    public rq0(sz0 sz0Var, qb9 qb9Var, Context context) {
        this.c = (byte) 1;
        this.f = sz0Var;
        this.d = qb9Var;
        this.e = context;
    }

    public rq0(b7f b7fVar) {
        this.c = (byte) 3;
        this.f = b7fVar;
        this.d = new ArrayList();
    }
}
