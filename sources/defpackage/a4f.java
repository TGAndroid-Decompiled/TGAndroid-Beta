package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class a4f extends i8f {
    public String e;
    public String f;
    public ArrayList r;
    public String[] h = new String[0];
    public y3f[] n = new y3f[0];
    public final axe s = new axe(this, (byte) 11);

    public a4f(String str) {
        this.e = str;
    }

    @Override
    public final View createView(Context context) {
        Context context2;
        boolean z;
        setHasOwnBackground(true);
        if (LocalTranslate.g()) {
            String[] m0 = ske.m0(context, this.currentAccount);
            this.h = m0;
            this.n = new y3f[m0.length];
            String i = LocalTranslate.i(h2f.E0());
            int i2 = 0;
            while (true) {
                String[] strArr = this.h;
                if (i2 >= strArr.length) {
                    break;
                }
                String str = strArr[i2];
                y3f[] y3fVarArr = this.n;
                String[] u = qi6.u(str);
                if (i2 < this.h.length - 1) {
                    z = true;
                } else {
                    z = false;
                }
                Context context3 = context;
                y3f y3fVar = new y3f(context3, str, u, z, true);
                y3fVarArr[i2] = y3fVar;
                y3fVar.setChecked(str.equals(i));
                y3fVar.f0 = new z3f(this, str, (byte) 0);
                y3fVar.h0 = new lne(this, y3fVar, (byte) 19);
                y3fVar.setOnClickListener(new hge(this, str, (byte) 8));
                i2++;
                context = context3;
            }
            context2 = context;
            qi6.a(this.s);
            qi6.q();
        } else {
            context2 = context;
            this.r = x3f.p();
        }
        this.fragmentView = super.createView(context2);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        f8fVar.V();
        int i = 0;
        if (this.n.length > 0) {
            while (true) {
                y3f[] y3fVarArr = this.n;
                if (i >= y3fVarArr.length) {
                    break;
                }
                arrayList.add(v6f.j(i + 100, y3fVarArr[i]));
                i++;
            }
        } else if (this.r != null) {
            String E0 = h2f.E0();
            while (i < this.r.size()) {
                p3f p3fVar = (p3f) this.r.get(i);
                String str = p3fVar.b;
                String str2 = p3fVar.c;
                v6f v6fVar = new v6f(10);
                v6fVar.d = i + 100;
                v6fVar.m = str;
                v6fVar.o = str2;
                v6fVar.N(TextUtils.equals(p3fVar.a, E0));
                arrayList.add(v6fVar);
                i++;
            }
        }
        f8fVar.U();
        if (this.n.length > 0) {
            arrayList.add(v6f.E(fj6.M0(2131748368, null)));
        } else {
            arrayList.add(v6f.E(null));
        }
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131743368, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        int i;
        ArrayList arrayList = this.r;
        if (arrayList != null && (i = v6fVar.d) >= 100 && i - 100 < arrayList.size()) {
            h2f.P0(((p3f) this.r.get(v6fVar.d - 100)).a);
            this.a.j3.O(true);
            finishFragment();
        }
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void l0(String str) {
        y3f[] y3fVarArr;
        h2f.P0(str);
        String i = LocalTranslate.i(h2f.E0());
        for (y3f y3fVar : this.n) {
            y3fVar.setChecked(y3fVar.a.equals(i));
        }
        String[] u = qi6.u(str);
        if (qi6.b(u)) {
            this.f = null;
            finishFragment();
            return;
        }
        this.f = str;
        qi6.g(u, new yn9(this, str, (byte) 27));
        for (y3f y3fVar2 : this.n) {
            y3fVar2.e();
        }
    }

    @Override
    public final void onFragmentDestroy() {
        qi6.m.remove(this.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        int i;
        int J1;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && this.e != null && this.a != null) {
            int i2 = -1;
            int i3 = 0;
            while (true) {
                String[] strArr = this.h;
                if (i3 >= strArr.length) {
                    break;
                }
                if (strArr[i3].equals(this.e)) {
                    i2 = i3;
                }
                i3++;
            }
            this.e = null;
            if (i2 >= 0 && (J1 = this.a.J1((i = i2 + 100))) >= 0) {
                if (this.a.getLayoutManager() instanceof xb6) {
                    ((xb6) this.a.getLayoutManager()).g1(J1, nm.M(120.0f));
                }
                nm.i3(new o1f(this, i, (byte) 2), 200L);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
