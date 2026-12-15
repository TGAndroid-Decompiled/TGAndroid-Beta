package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.Executor;
public final class b8c implements c69 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public b8c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(b8c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        g65 g65Var = g65.e;
        Context context = frameLayout.getContext();
        int c = g65Var.c(context, h65.a);
        String b = jid.b(context, c);
        String c2 = jid.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = g65Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new tf3(context, a));
        }
    }

    public final void a() {
        c(null);
        v06 v06Var = (v06) this.c;
        if (v06Var != null) {
            v06Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(jv9 jv9Var, ArrayList arrayList) {
        cyb cybVar = (cyb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                io9 io9Var = (io9) obj;
                ia9 ia9Var = new ia9(jv9Var.getContext(), io9Var, cybVar);
                ia9Var.setPadding(bm.M(8.0f), 0, bm.M(12.0f), 0);
                ia9Var.setBackground(gyb.V(gyb.u0(gyb.c6, cybVar), 0, 0));
                ia9Var.setOnClickListener(new wx4(this, jv9Var, io9Var, (byte) 19));
                ((LinearLayout) this.d).addView(ia9Var, l3f.o(-1, 48));
            }
        }
    }

    public final void c(jv9 jv9Var) {
        jv9 jv9Var2 = (jv9) this.h;
        if (jv9Var2 != jv9Var) {
            if (jv9Var2 != null) {
                jv9Var2.setShowCommandBackground(false);
            }
            this.h = jv9Var;
            if (jv9Var != null) {
                jv9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(jv9 jv9Var, String str) {
        v06 v06Var;
        v06 v06Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = io9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(jv9Var);
        if (((jv9) this.f) == jv9Var && a.equals((ArrayList) this.e) && (v06Var2 = (v06) this.c) != null && v06Var2.G()) {
            return;
        }
        if (((jv9) this.f) == jv9Var && (v06Var = (v06) this.c) != null && v06Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(jv9Var, a);
            ((v06) this.c).R();
            return;
        }
        a();
        c(jv9Var);
        this.f = jv9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(jv9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(jv9Var, a);
        v06 d = ((jo9) this.a).d(jv9Var.getEditText());
        d.h0 = true;
        d.s = (short) 0;
        d.t = false;
        d.r((LinearLayout) this.d, l3f.o(220, -2));
        d.p0 = bm.M(240.0f);
        d.i = (byte) 3;
        d.d0(-bm.M(12.0f), 0.0f);
        d.p = new j49(this, (byte) 23);
        d.w0 = true;
        if (d.G()) {
            d.F();
        }
        d.c0();
        this.c = d;
    }

    public final void f(xhd xhdVar) {
        if (((en9) this.b) != null) {
            xhdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(xhdVar);
        u89 u89Var = (u89) this.d;
        this.f = u89Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (u89Var != null && ((en9) this.b) == null) {
            try {
                synchronized (pr6.class) {
                    pr6.a(context);
                }
                ecf a0 = bhf.a(context).a0(new kz7(context));
                if (a0 != null) {
                    ((u89) this.f).s(new en9((p7a) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((en9) this.b).s((x65) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                bbd.g(e);
            } catch (z65 unused) {
            }
        }
    }

    @Override
    public final Object mo22get() {
        Object obj = new Object();
        cif cifVar = new cif((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((pd3) this.a).b;
        obj2.b = (om7) ((c69) this.b).mo22get();
        obj2.c = (d1a) ((c69) this.c).mo22get();
        obj2.d = (lp3) ((en9) this.d).mo22get();
        obj2.e = (Executor) ((c69) this.e).mo22get();
        obj2.f = (d1a) ((c69) this.f).mo22get();
        obj2.g = obj;
        obj2.h = cifVar;
        obj2.i = (d1a) ((c69) this.h).mo22get();
        return obj2;
    }

    public b8c(jo9 jo9Var, cyb cybVar) {
        this.a = jo9Var;
        this.b = cybVar;
    }

    public b8c(pd3 pd3Var, c69 c69Var, c69 c69Var2, en9 en9Var, c69 c69Var3, c69 c69Var4, c69 c69Var5) {
        this.a = pd3Var;
        this.b = c69Var;
        this.c = c69Var2;
        this.d = en9Var;
        this.e = c69Var3;
        this.f = c69Var4;
        this.h = c69Var5;
    }

    public b8c(p7a p7aVar, Context context) {
        this.d = new u89(this, (byte) 22);
        this.h = new ArrayList();
        this.e = p7aVar;
        this.a = context;
    }
}
