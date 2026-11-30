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
public final class m1c implements j09 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public m1c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(m1c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        z15 z15Var = z15.e;
        Context context = frameLayout.getContext();
        int c = z15Var.c(context, a25.a);
        String b = vbd.b(context, c);
        String c2 = vbd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = z15Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new kd3(context, a));
        }
    }

    public final void a() {
        c(null);
        jw5 jw5Var = (jw5) this.c;
        if (jw5Var != null) {
            jw5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(aq9 aq9Var, ArrayList arrayList) {
        trb trbVar = (trb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bj9 bj9Var = (bj9) obj;
                r49 r49Var = new r49(aq9Var.getContext(), bj9Var, trbVar);
                r49Var.setPadding(hl.M(8.0f), 0, hl.M(12.0f), 0);
                r49Var.setBackground(xrb.Y(xrb.v0(xrb.i6, trbVar), 0, 0));
                r49Var.setOnClickListener(new dy4(this, aq9Var, bj9Var, (byte) 18));
                ((LinearLayout) this.d).addView(r49Var, rwe.o(-1, 48));
            }
        }
    }

    public final void c(aq9 aq9Var) {
        aq9 aq9Var2 = (aq9) this.h;
        if (aq9Var2 != aq9Var) {
            if (aq9Var2 != null) {
                aq9Var2.setShowCommandBackground(false);
            }
            this.h = aq9Var;
            if (aq9Var != null) {
                aq9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(aq9 aq9Var, String str) {
        jw5 jw5Var;
        jw5 jw5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = bj9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(aq9Var);
        if (((aq9) this.f) == aq9Var && a.equals((ArrayList) this.e) && (jw5Var2 = (jw5) this.c) != null && jw5Var2.G()) {
            return;
        }
        if (((aq9) this.f) == aq9Var && (jw5Var = (jw5) this.c) != null && jw5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(aq9Var, a);
            ((jw5) this.c).R();
            return;
        }
        a();
        c(aq9Var);
        this.f = aq9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(aq9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(aq9Var, a);
        jw5 e = ((cj9) this.a).e(aq9Var.getEditText());
        e.b0 = true;
        e.s = (short) 0;
        e.t = false;
        e.r((LinearLayout) this.d, rwe.o(220, -2));
        e.i0 = hl.M(240.0f);
        e.i = (byte) 3;
        e.d0(-hl.M(12.0f), 0.0f);
        e.p = new j99(this, (byte) 7);
        e.o0 = true;
        if (e.G()) {
            e.F();
        }
        e.c0();
        this.c = e;
    }

    public final void f(jbd jbdVar) {
        if (((er9) this.b) != null) {
            jbdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(jbdVar);
        eb9 eb9Var = (eb9) this.d;
        this.f = eb9Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (eb9Var != null && ((er9) this.b) == null) {
            try {
                synchronized (cn6.class) {
                    cn6.a(context);
                }
                q5f a0 = eaf.a(context).a0(new eu7(context));
                if (a0 != null) {
                    ((eb9) this.f).g(new er9((st) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((er9) this.b).s((r25) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                p4d.k(e);
            } catch (t25 unused) {
            }
        }
    }

    @Override
    public final Object mo8get() {
        Object obj = new Object();
        obf obfVar = new obf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((rs5) this.a).a;
        obj2.b = (gi7) ((j09) this.b).mo8get();
        obj2.c = (uv9) ((j09) this.c).mo8get();
        obj2.d = (cn3) ((er9) this.d).mo8get();
        obj2.e = (Executor) ((j09) this.e).mo8get();
        obj2.f = (uv9) ((j09) this.f).mo8get();
        obj2.g = obj;
        obj2.h = obfVar;
        obj2.i = (uv9) ((j09) this.h).mo8get();
        return obj2;
    }

    public m1c(cj9 cj9Var, trb trbVar) {
        this.a = cj9Var;
        this.b = trbVar;
    }

    public m1c(rs5 rs5Var, j09 j09Var, j09 j09Var2, er9 er9Var, j09 j09Var3, j09 j09Var4, j09 j09Var5) {
        this.a = rs5Var;
        this.b = j09Var;
        this.c = j09Var2;
        this.d = er9Var;
        this.e = j09Var3;
        this.f = j09Var4;
        this.h = j09Var5;
    }

    public m1c(st stVar, Context context) {
        this.d = new eb9(this, (byte) 21);
        this.h = new ArrayList();
        this.e = stVar;
        this.a = context;
    }
}
