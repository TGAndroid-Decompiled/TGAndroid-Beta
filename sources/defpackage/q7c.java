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
public final class q7c implements w59 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public q7c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(q7c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        b65 b65Var = b65.e;
        Context context = frameLayout.getContext();
        int c = b65Var.c(context, c65.a);
        String b = whd.b(context, c);
        String c2 = whd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = b65Var.a(c, context, null);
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
        q06 q06Var = (q06) this.c;
        if (q06Var != null) {
            q06Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(cv9 cv9Var, ArrayList arrayList) {
        rxb rxbVar = (rxb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                co9 co9Var = (co9) obj;
                ca9 ca9Var = new ca9(cv9Var.getContext(), co9Var, rxbVar);
                ca9Var.setPadding(bm.M(8.0f), 0, bm.M(12.0f), 0);
                ca9Var.setBackground(vxb.V(vxb.u0(vxb.c6, rxbVar), 0, 0));
                ca9Var.setOnClickListener(new rx4(this, cv9Var, co9Var, (byte) 19));
                ((LinearLayout) this.d).addView(ca9Var, x2f.o(-1, 48));
            }
        }
    }

    public final void c(cv9 cv9Var) {
        cv9 cv9Var2 = (cv9) this.h;
        if (cv9Var2 != cv9Var) {
            if (cv9Var2 != null) {
                cv9Var2.setShowCommandBackground(false);
            }
            this.h = cv9Var;
            if (cv9Var != null) {
                cv9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(cv9 cv9Var, String str) {
        q06 q06Var;
        q06 q06Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = co9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(cv9Var);
        if (((cv9) this.f) == cv9Var && a.equals((ArrayList) this.e) && (q06Var2 = (q06) this.c) != null && q06Var2.G()) {
            return;
        }
        if (((cv9) this.f) == cv9Var && (q06Var = (q06) this.c) != null && q06Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(cv9Var, a);
            ((q06) this.c).R();
            return;
        }
        a();
        c(cv9Var);
        this.f = cv9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(cv9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(cv9Var, a);
        q06 d = ((do9) this.a).d(cv9Var.getEditText());
        d.h0 = true;
        d.s = (short) 0;
        d.t = false;
        d.r((LinearLayout) this.d, x2f.o(220, -2));
        d.p0 = bm.M(240.0f);
        d.i = (byte) 3;
        d.d0(-bm.M(12.0f), 0.0f);
        d.p = new f49(this, (byte) 22);
        d.w0 = true;
        if (d.G()) {
            d.F();
        }
        d.c0();
        this.c = d;
    }

    public final void f(khd khdVar) {
        if (((ym9) this.b) != null) {
            khdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(khdVar);
        o89 o89Var = (o89) this.d;
        this.f = o89Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (o89Var != null && ((ym9) this.b) == null) {
            try {
                synchronized (kr6.class) {
                    kr6.a(context);
                }
                qbf a0 = ngf.a(context).a0(new ez7(context));
                if (a0 != null) {
                    ((o89) this.f).s(new ym9((j7a) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ym9) this.b).s((s65) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                oad.g(e);
            } catch (u65 unused) {
            }
        }
    }

    @Override
    public final Object mo21get() {
        Object obj = new Object();
        ohf ohfVar = new ohf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((pd3) this.a).b;
        obj2.b = (im7) ((w59) this.b).mo21get();
        obj2.c = (x0a) ((w59) this.c).mo21get();
        obj2.d = (jp3) ((ym9) this.d).mo21get();
        obj2.e = (Executor) ((w59) this.e).mo21get();
        obj2.f = (x0a) ((w59) this.f).mo21get();
        obj2.g = obj;
        obj2.h = ohfVar;
        obj2.i = (x0a) ((w59) this.h).mo21get();
        return obj2;
    }

    public q7c(do9 do9Var, rxb rxbVar) {
        this.a = do9Var;
        this.b = rxbVar;
    }

    public q7c(pd3 pd3Var, w59 w59Var, w59 w59Var2, ym9 ym9Var, w59 w59Var3, w59 w59Var4, w59 w59Var5) {
        this.a = pd3Var;
        this.b = w59Var;
        this.c = w59Var2;
        this.d = ym9Var;
        this.e = w59Var3;
        this.f = w59Var4;
        this.h = w59Var5;
    }

    public q7c(j7a j7aVar, Context context) {
        this.d = new o89(this, (byte) 22);
        this.h = new ArrayList();
        this.e = j7aVar;
        this.a = context;
    }
}
