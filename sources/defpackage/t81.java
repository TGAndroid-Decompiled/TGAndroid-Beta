package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class t81 extends xsc {
    public o8 a;
    public final Context b;
    public final m45 c;
    public final e d;
    public final iua e;
    public final j91 f;

    public t81(j91 j91Var, Context context, m45 m45Var, e eVar, iua iuaVar) {
        this.f = j91Var;
        this.b = context;
        this.c = m45Var;
        this.d = eVar;
        this.e = iuaVar;
    }

    @Override
    public final void b(View view, int i, int i2) {
        j91 j91Var = this.f;
        eg9 a = j91Var.a(view);
        ArrayList arrayList = j91Var.f;
        a.setAdapter(((h91) arrayList.get(i)).c);
        if (((h91) arrayList.get(i)).b != 1 && ((h91) arrayList.get(i)).b != 4) {
            view.getContext();
            a.setLayoutManager(new ob6());
        } else {
            view.getContext();
            a.setLayoutManager(new bc5(3));
        }
        a.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        view.setTag(Integer.valueOf(((h91) arrayList.get(i)).b));
        if (this.e != null) {
            ((hg9) j91Var.n).L(view);
        }
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        eg9 eg9Var = new eg9(context, null);
        m45 m45Var = this.c;
        if (m45Var != null) {
            m45Var.b(eg9Var);
        }
        ve3 ve3Var = (ve3) eg9Var.getItemAnimator();
        ve3Var.C = false;
        ve3Var.m = false;
        eg9Var.setClipToPadding(false);
        if (i != 1 && i != 4 && m45Var != null) {
            eg9Var.setSections(false);
        }
        eg9Var.setCaptureSectionsDecoratorAllowed(true);
        j91 j91Var = this.f;
        if (i == 1) {
            eg9Var.setPadding(bm.M(2.0f), 0, 0, j91Var.w);
        } else {
            eg9Var.setPadding(0, 0, 0, j91Var.w);
        }
        eg9Var.setOnItemClickListener(new s81(this, eg9Var));
        eg9Var.setOnItemLongClickListener(new cf(this, eg9Var, this.d, (byte) 9));
        if (this.e == null) {
            return eg9Var;
        }
        return new i91(eg9Var, context);
    }

    @Override
    public final int e() {
        return this.f.f.size();
    }

    @Override
    public final int f(int i) {
        return ((h91) this.f.f.get(i)).b;
    }

    @Override
    public final CharSequence g(int i) {
        return ((h91) this.f.f.get(i)).a;
    }

    @Override
    public final int h(int i) {
        return ((h91) this.f.f.get(i)).b;
    }
}
