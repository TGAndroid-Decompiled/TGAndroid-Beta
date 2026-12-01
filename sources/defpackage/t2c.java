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
public final class t2c implements m19 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public t2c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(t2c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        y25 y25Var = y25.e;
        Context context = frameLayout.getContext();
        int c = y25Var.c(context, z25.a);
        String b = ycd.b(context, c);
        String c2 = ycd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = y25Var.a(c, context, null);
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
        ix5 ix5Var = (ix5) this.c;
        if (ix5Var != null) {
            ix5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(dr9 dr9Var, ArrayList arrayList) {
        ysb ysbVar = (ysb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ek9 ek9Var = (ek9) obj;
                t59 t59Var = new t59(dr9Var.getContext(), ek9Var, ysbVar);
                t59Var.setPadding(gl.M(8.0f), 0, gl.M(12.0f), 0);
                t59Var.setBackground(ctb.Y(ctb.v0(ctb.i6, ysbVar), 0, 0));
                t59Var.setOnClickListener(new az4(this, dr9Var, ek9Var, (byte) 18));
                ((LinearLayout) this.d).addView(t59Var, uxe.o(-1, 48));
            }
        }
    }

    public final void c(dr9 dr9Var) {
        dr9 dr9Var2 = (dr9) this.h;
        if (dr9Var2 != dr9Var) {
            if (dr9Var2 != null) {
                dr9Var2.setShowCommandBackground(false);
            }
            this.h = dr9Var;
            if (dr9Var != null) {
                dr9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(dr9 dr9Var, String str) {
        ix5 ix5Var;
        ix5 ix5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = ek9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(dr9Var);
        if (((dr9) this.f) == dr9Var && a.equals((ArrayList) this.e) && (ix5Var2 = (ix5) this.c) != null && ix5Var2.G()) {
            return;
        }
        if (((dr9) this.f) == dr9Var && (ix5Var = (ix5) this.c) != null && ix5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(dr9Var, a);
            ((ix5) this.c).R();
            return;
        }
        a();
        c(dr9Var);
        this.f = dr9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(dr9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(dr9Var, a);
        ix5 b = ((fk9) this.a).b(dr9Var.getEditText());
        b.b0 = true;
        b.s = (short) 0;
        b.t = false;
        b.r((LinearLayout) this.d, uxe.o(220, -2));
        b.i0 = gl.M(240.0f);
        b.i = (byte) 3;
        b.d0(-gl.M(12.0f), 0.0f);
        b.p = new ba9(this, (byte) 9);
        b.o0 = true;
        if (b.G()) {
            b.F();
        }
        b.c0();
        this.c = b;
    }

    public final void f(mcd mcdVar) {
        if (((gs9) this.b) != null) {
            mcdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(mcdVar);
        ac9 ac9Var = (ac9) this.d;
        this.f = ac9Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (ac9Var != null && ((gs9) this.b) == null) {
            try {
                synchronized (ao6.class) {
                    ao6.a(context);
                }
                s6f a0 = ibf.a(context).a0(new iv7(context));
                if (a0 != null) {
                    ((ac9) this.f).y(new gs9((rt) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((gs9) this.b).o((p35) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                s5d.k(e);
            } catch (r35 unused) {
            }
        }
    }

    @Override
    public final Object mo15get() {
        Object obj = new Object();
        qcf qcfVar = new qcf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((pt5) this.a).a;
        obj2.b = (hj7) ((m19) this.b).mo15get();
        obj2.c = (ww9) ((m19) this.c).mo15get();
        obj2.d = (vn3) ((gs9) this.d).mo15get();
        obj2.e = (Executor) ((m19) this.e).mo15get();
        obj2.f = (ww9) ((m19) this.f).mo15get();
        obj2.g = obj;
        obj2.h = qcfVar;
        obj2.i = (ww9) ((m19) this.h).mo15get();
        return obj2;
    }

    public t2c(fk9 fk9Var, ysb ysbVar) {
        this.a = fk9Var;
        this.b = ysbVar;
    }

    public t2c(pt5 pt5Var, m19 m19Var, m19 m19Var2, gs9 gs9Var, m19 m19Var3, m19 m19Var4, m19 m19Var5) {
        this.a = pt5Var;
        this.b = m19Var;
        this.c = m19Var2;
        this.d = gs9Var;
        this.e = m19Var3;
        this.f = m19Var4;
        this.h = m19Var5;
    }

    public t2c(rt rtVar, Context context) {
        this.d = new ac9(this, (byte) 22);
        this.h = new ArrayList();
        this.e = rtVar;
        this.a = context;
    }
}
