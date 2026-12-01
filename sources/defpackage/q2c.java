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
public final class q2c implements j19 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public q2c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(q2c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        x25 x25Var = x25.e;
        Context context = frameLayout.getContext();
        int c = x25Var.c(context, y25.a);
        String b = vcd.b(context, c);
        String c2 = vcd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = x25Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ee3(context, a));
        }
    }

    public final void a() {
        c(null);
        hx5 hx5Var = (hx5) this.c;
        if (hx5Var != null) {
            hx5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(ar9 ar9Var, ArrayList arrayList) {
        vsb vsbVar = (vsb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bk9 bk9Var = (bk9) obj;
                q59 q59Var = new q59(ar9Var.getContext(), bk9Var, vsbVar);
                q59Var.setPadding(gl.M(8.0f), 0, gl.M(12.0f), 0);
                q59Var.setBackground(zsb.Y(zsb.v0(zsb.i6, vsbVar), 0, 0));
                q59Var.setOnClickListener(new zy4(this, ar9Var, bk9Var, (byte) 18));
                ((LinearLayout) this.d).addView(q59Var, rxe.o(-1, 48));
            }
        }
    }

    public final void c(ar9 ar9Var) {
        ar9 ar9Var2 = (ar9) this.h;
        if (ar9Var2 != ar9Var) {
            if (ar9Var2 != null) {
                ar9Var2.setShowCommandBackground(false);
            }
            this.h = ar9Var;
            if (ar9Var != null) {
                ar9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(ar9 ar9Var, String str) {
        hx5 hx5Var;
        hx5 hx5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = bk9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(ar9Var);
        if (((ar9) this.f) == ar9Var && a.equals((ArrayList) this.e) && (hx5Var2 = (hx5) this.c) != null && hx5Var2.G()) {
            return;
        }
        if (((ar9) this.f) == ar9Var && (hx5Var = (hx5) this.c) != null && hx5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(ar9Var, a);
            ((hx5) this.c).R();
            return;
        }
        a();
        c(ar9Var);
        this.f = ar9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(ar9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(ar9Var, a);
        hx5 b = ((ck9) this.a).b(ar9Var.getEditText());
        b.b0 = true;
        b.s = (short) 0;
        b.t = false;
        b.r((LinearLayout) this.d, rxe.o(220, -2));
        b.i0 = gl.M(240.0f);
        b.i = (byte) 3;
        b.d0(-gl.M(12.0f), 0.0f);
        b.p = new r89(this, (byte) 11);
        b.o0 = true;
        if (b.G()) {
            b.F();
        }
        b.c0();
        this.c = b;
    }

    public final void f(jcd jcdVar) {
        if (((ds9) this.b) != null) {
            jcdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(jcdVar);
        xb9 xb9Var = (xb9) this.d;
        this.f = xb9Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (xb9Var != null && ((ds9) this.b) == null) {
            try {
                synchronized (zn6.class) {
                    zn6.a(context);
                }
                p6f a0 = fbf.a(context).a0(new fv7(context));
                if (a0 != null) {
                    ((xb9) this.f).y(new ds9((rt) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ds9) this.b).o((o35) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                p5d.k(e);
            } catch (q35 unused) {
            }
        }
    }

    @Override
    public final Object mo14get() {
        Object obj = new Object();
        ncf ncfVar = new ncf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((ot5) this.a).a;
        obj2.b = (gj7) ((j19) this.b).mo14get();
        obj2.c = (tw9) ((j19) this.c).mo14get();
        obj2.d = (un3) ((ds9) this.d).mo14get();
        obj2.e = (Executor) ((j19) this.e).mo14get();
        obj2.f = (tw9) ((j19) this.f).mo14get();
        obj2.g = obj;
        obj2.h = ncfVar;
        obj2.i = (tw9) ((j19) this.h).mo14get();
        return obj2;
    }

    public q2c(ck9 ck9Var, vsb vsbVar) {
        this.a = ck9Var;
        this.b = vsbVar;
    }

    public q2c(ot5 ot5Var, j19 j19Var, j19 j19Var2, ds9 ds9Var, j19 j19Var3, j19 j19Var4, j19 j19Var5) {
        this.a = ot5Var;
        this.b = j19Var;
        this.c = j19Var2;
        this.d = ds9Var;
        this.e = j19Var3;
        this.f = j19Var4;
        this.h = j19Var5;
    }

    public q2c(rt rtVar, Context context) {
        this.d = new xb9(this, (byte) 22);
        this.h = new ArrayList();
        this.e = rtVar;
        this.a = context;
    }
}
