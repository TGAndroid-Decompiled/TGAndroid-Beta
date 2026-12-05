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
public final class c5c implements l39 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public c5c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(c5c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        b45 b45Var = b45.e;
        Context context = frameLayout.getContext();
        int c = b45Var.c(context, c45.a);
        String b = mfd.b(context, c);
        String c2 = mfd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = b45Var.a(c, context, null);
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
        ny5 ny5Var = (ny5) this.c;
        if (ny5Var != null) {
            ny5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(zs9 zs9Var, ArrayList arrayList) {
        hvb hvbVar = (hvb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bm9 bm9Var = (bm9) obj;
                w79 w79Var = new w79(zs9Var.getContext(), bm9Var, hvbVar);
                w79Var.setPadding(pl.M(8.0f), 0, pl.M(12.0f), 0);
                w79Var.setBackground(lvb.Y(lvb.v0(lvb.i6, hvbVar), 0, 0));
                w79Var.setOnClickListener(new d05(this, zs9Var, bm9Var, (byte) 18));
                ((LinearLayout) this.d).addView(w79Var, j0f.o(-1, 48));
            }
        }
    }

    public final void c(zs9 zs9Var) {
        zs9 zs9Var2 = (zs9) this.h;
        if (zs9Var2 != zs9Var) {
            if (zs9Var2 != null) {
                zs9Var2.setShowCommandBackground(false);
            }
            this.h = zs9Var;
            if (zs9Var != null) {
                zs9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(zs9 zs9Var, String str) {
        ny5 ny5Var;
        ny5 ny5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = bm9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(zs9Var);
        if (((zs9) this.f) == zs9Var && a.equals((ArrayList) this.e) && (ny5Var2 = (ny5) this.c) != null && ny5Var2.G()) {
            return;
        }
        if (((zs9) this.f) == zs9Var && (ny5Var = (ny5) this.c) != null && ny5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(zs9Var, a);
            ((ny5) this.c).R();
            return;
        }
        a();
        c(zs9Var);
        this.f = zs9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(zs9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(zs9Var, a);
        ny5 d = ((cm9) this.a).d(zs9Var.getEditText());
        d.g0 = true;
        d.s = (short) 0;
        d.t = false;
        d.r((LinearLayout) this.d, j0f.o(220, -2));
        d.o0 = pl.M(240.0f);
        d.i = (byte) 3;
        d.d0(-pl.M(12.0f), 0.0f);
        d.p = new l79(this, (byte) 15);
        d.v0 = true;
        if (d.G()) {
            d.F();
        }
        d.c0();
        this.c = d;
    }

    public final void f(afd afdVar) {
        if (((du9) this.b) != null) {
            afdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(afdVar);
        e59 e59Var = (e59) this.d;
        this.f = e59Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (e59Var != null && ((du9) this.b) == null) {
            try {
                synchronized (ep6.class) {
                    ep6.a(context);
                }
                h9f a0 = bef.a(context).a0(new ix7(context));
                if (a0 != null) {
                    ((e59) this.f).N(new du9((fu) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((du9) this.b).r((s45) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                b8d.j(e);
            } catch (u45 unused) {
            }
        }
    }

    @Override
    public final Object mo4get() {
        Object obj = new Object();
        fff fffVar = new fff((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((su5) this.a).a;
        obj2.b = (mk7) ((l39) this.b).mo4get();
        obj2.c = (uy9) ((l39) this.c).mo4get();
        obj2.d = (oo3) ((du9) this.d).mo4get();
        obj2.e = (Executor) ((l39) this.e).mo4get();
        obj2.f = (uy9) ((l39) this.f).mo4get();
        obj2.g = obj;
        obj2.h = fffVar;
        obj2.i = (uy9) ((l39) this.h).mo4get();
        return obj2;
    }

    public c5c(cm9 cm9Var, hvb hvbVar) {
        this.a = cm9Var;
        this.b = hvbVar;
    }

    public c5c(su5 su5Var, l39 l39Var, l39 l39Var2, du9 du9Var, l39 l39Var3, l39 l39Var4, l39 l39Var5) {
        this.a = su5Var;
        this.b = l39Var;
        this.c = l39Var2;
        this.d = du9Var;
        this.e = l39Var3;
        this.f = l39Var4;
        this.h = l39Var5;
    }

    public c5c(fu fuVar, Context context) {
        this.d = new e59(this, (byte) 24);
        this.h = new ArrayList();
        this.e = fuVar;
        this.a = context;
    }
}
