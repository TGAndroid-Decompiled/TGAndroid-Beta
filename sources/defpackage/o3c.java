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
public final class o3c implements e29 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public o3c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(o3c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        s35 s35Var = s35.e;
        Context context = frameLayout.getContext();
        int c = s35Var.c(context, t35.a);
        String b = ydd.b(context, c);
        String c2 = ydd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = s35Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new xe3(context, a));
        }
    }

    public final void a() {
        c(null);
        cy5 cy5Var = (cy5) this.c;
        if (cy5Var != null) {
            cy5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(ur9 ur9Var, ArrayList arrayList) {
        stb stbVar = (stb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vk9 vk9Var = (vk9) obj;
                n69 n69Var = new n69(ur9Var.getContext(), vk9Var, stbVar);
                n69Var.setPadding(ol.M(8.0f), 0, ol.M(12.0f), 0);
                n69Var.setBackground(xtb.Y(xtb.v0(xtb.i6, stbVar), 0, 0));
                n69Var.setOnClickListener(new uz4(this, ur9Var, vk9Var, (byte) 18));
                ((LinearLayout) this.d).addView(n69Var, tye.o(-1, 48));
            }
        }
    }

    public final void c(ur9 ur9Var) {
        ur9 ur9Var2 = (ur9) this.h;
        if (ur9Var2 != ur9Var) {
            if (ur9Var2 != null) {
                ur9Var2.setShowCommandBackground(false);
            }
            this.h = ur9Var;
            if (ur9Var != null) {
                ur9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(ur9 ur9Var, String str) {
        cy5 cy5Var;
        cy5 cy5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = vk9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(ur9Var);
        if (((ur9) this.f) == ur9Var && a.equals((ArrayList) this.e) && (cy5Var2 = (cy5) this.c) != null && cy5Var2.G()) {
            return;
        }
        if (((ur9) this.f) == ur9Var && (cy5Var = (cy5) this.c) != null && cy5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(ur9Var, a);
            ((cy5) this.c).R();
            return;
        }
        a();
        c(ur9Var);
        this.f = ur9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(ur9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(ur9Var, a);
        cy5 e = ((wk9) this.a).e(ur9Var.getEditText());
        e.b0 = true;
        e.s = (short) 0;
        e.t = false;
        e.r((LinearLayout) this.d, tye.o(220, -2));
        e.i0 = ol.M(240.0f);
        e.i = (byte) 3;
        e.d0(-ol.M(12.0f), 0.0f);
        e.p = new ua9(this, (byte) 10);
        e.o0 = true;
        if (e.G()) {
            e.F();
        }
        e.c0();
        this.c = e;
    }

    public final void f(mdd mddVar) {
        if (((ys9) this.b) != null) {
            mddVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(mddVar);
        gw8 gw8Var = (gw8) this.d;
        this.f = gw8Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (gw8Var != null && ((ys9) this.b) == null) {
            try {
                synchronized (to6.class) {
                    to6.a(context);
                }
                s7f a0 = jcf.a(context).a0(new zv7(context));
                if (a0 != null) {
                    ((gw8) this.f).y(new ys9((eu) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ys9) this.b).s((j45) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                h7d.k(e);
            } catch (l45 unused) {
            }
        }
    }

    @Override
    public final Object mo11get() {
        Object obj = new Object();
        rdf rdfVar = new rdf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((nz3) this.a).b;
        obj2.b = (bk7) ((e29) this.b).mo11get();
        obj2.c = (nx9) ((e29) this.c).mo11get();
        obj2.d = (no3) ((ys9) this.d).mo11get();
        obj2.e = (Executor) ((e29) this.e).mo11get();
        obj2.f = (nx9) ((e29) this.f).mo11get();
        obj2.g = obj;
        obj2.h = rdfVar;
        obj2.i = (nx9) ((e29) this.h).mo11get();
        return obj2;
    }

    public o3c(wk9 wk9Var, stb stbVar) {
        this.a = wk9Var;
        this.b = stbVar;
    }

    public o3c(nz3 nz3Var, e29 e29Var, e29 e29Var2, ys9 ys9Var, e29 e29Var3, e29 e29Var4, e29 e29Var5) {
        this.a = nz3Var;
        this.b = e29Var;
        this.c = e29Var2;
        this.d = ys9Var;
        this.e = e29Var3;
        this.f = e29Var4;
        this.h = e29Var5;
    }

    public o3c(eu euVar, Context context) {
        this.d = new gw8(this, (byte) 24);
        this.h = new ArrayList();
        this.e = euVar;
        this.a = context;
    }
}
