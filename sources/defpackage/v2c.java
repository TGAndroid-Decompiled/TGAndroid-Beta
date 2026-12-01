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
public final class v2c implements n19 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public v2c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(v2c.class.getSimpleName());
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
        String b = zcd.b(context, c);
        String c2 = zcd.c(context, c);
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

    public final void b(er9 er9Var, ArrayList arrayList) {
        atb atbVar = (atb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fk9 fk9Var = (fk9) obj;
                v59 v59Var = new v59(er9Var.getContext(), fk9Var, atbVar);
                v59Var.setPadding(gl.M(8.0f), 0, gl.M(12.0f), 0);
                v59Var.setBackground(etb.Y(etb.v0(etb.i6, atbVar), 0, 0));
                v59Var.setOnClickListener(new zy4(this, er9Var, fk9Var, (byte) 18));
                ((LinearLayout) this.d).addView(v59Var, vxe.o(-1, 48));
            }
        }
    }

    public final void c(er9 er9Var) {
        er9 er9Var2 = (er9) this.h;
        if (er9Var2 != er9Var) {
            if (er9Var2 != null) {
                er9Var2.setShowCommandBackground(false);
            }
            this.h = er9Var;
            if (er9Var != null) {
                er9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(er9 er9Var, String str) {
        hx5 hx5Var;
        hx5 hx5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = fk9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(er9Var);
        if (((er9) this.f) == er9Var && a.equals((ArrayList) this.e) && (hx5Var2 = (hx5) this.c) != null && hx5Var2.G()) {
            return;
        }
        if (((er9) this.f) == er9Var && (hx5Var = (hx5) this.c) != null && hx5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(er9Var, a);
            ((hx5) this.c).R();
            return;
        }
        a();
        c(er9Var);
        this.f = er9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(er9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(er9Var, a);
        hx5 e = ((gk9) this.a).e(er9Var.getEditText());
        e.b0 = true;
        e.s = (short) 0;
        e.t = false;
        e.r((LinearLayout) this.d, vxe.o(220, -2));
        e.i0 = gl.M(240.0f);
        e.i = (byte) 3;
        e.d0(-gl.M(12.0f), 0.0f);
        e.p = new v89(this, (byte) 11);
        e.o0 = true;
        if (e.G()) {
            e.F();
        }
        e.c0();
        this.c = e;
    }

    public final void f(ncd ncdVar) {
        if (((is9) this.b) != null) {
            ncdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(ncdVar);
        bc9 bc9Var = (bc9) this.d;
        this.f = bc9Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (bc9Var != null && ((is9) this.b) == null) {
            try {
                synchronized (zn6.class) {
                    zn6.a(context);
                }
                t6f a0 = jbf.a(context).a0(new jv7(context));
                if (a0 != null) {
                    ((bc9) this.f).y(new is9((rt) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((is9) this.b).o((o35) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                u5d.k(e);
            } catch (q35 unused) {
            }
        }
    }

    @Override
    public final Object mo14get() {
        Object obj = new Object();
        rcf rcfVar = new rcf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((ot5) this.a).a;
        obj2.b = (hj7) ((n19) this.b).mo14get();
        obj2.c = (xw9) ((n19) this.c).mo14get();
        obj2.d = (un3) ((is9) this.d).mo14get();
        obj2.e = (Executor) ((n19) this.e).mo14get();
        obj2.f = (xw9) ((n19) this.f).mo14get();
        obj2.g = obj;
        obj2.h = rcfVar;
        obj2.i = (xw9) ((n19) this.h).mo14get();
        return obj2;
    }

    public v2c(gk9 gk9Var, atb atbVar) {
        this.a = gk9Var;
        this.b = atbVar;
    }

    public v2c(ot5 ot5Var, n19 n19Var, n19 n19Var2, is9 is9Var, n19 n19Var3, n19 n19Var4, n19 n19Var5) {
        this.a = ot5Var;
        this.b = n19Var;
        this.c = n19Var2;
        this.d = is9Var;
        this.e = n19Var3;
        this.f = n19Var4;
        this.h = n19Var5;
    }

    public v2c(rt rtVar, Context context) {
        this.d = new bc9(this, (byte) 22);
        this.h = new ArrayList();
        this.e = rtVar;
        this.a = context;
    }
}
