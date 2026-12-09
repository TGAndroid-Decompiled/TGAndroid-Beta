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
public final class d6c implements f59 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public d6c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(d6c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        l55 l55Var = l55.e;
        Context context = frameLayout.getContext();
        int c = l55Var.c(context, m55.a);
        String b = lgd.b(context, c);
        String c2 = lgd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = l55Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new if3(context, a));
        }
    }

    public final void a() {
        c(null);
        wz5 wz5Var = (wz5) this.c;
        if (wz5Var != null) {
            wz5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(fu9 fu9Var, ArrayList arrayList) {
        iwb iwbVar = (iwb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gn9 gn9Var = (gn9) obj;
                k99 k99Var = new k99(fu9Var.getContext(), gn9Var, iwbVar);
                k99Var.setPadding(bm.M(8.0f), 0, bm.M(12.0f), 0);
                k99Var.setBackground(nwb.Y(nwb.w0(nwb.i6, iwbVar), 0, 0));
                k99Var.setOnClickListener(new n15(this, fu9Var, gn9Var, (byte) 18));
                ((LinearLayout) this.d).addView(k99Var, k1f.o(-1, 48));
            }
        }
    }

    public final void c(fu9 fu9Var) {
        fu9 fu9Var2 = (fu9) this.h;
        if (fu9Var2 != fu9Var) {
            if (fu9Var2 != null) {
                fu9Var2.setShowCommandBackground(false);
            }
            this.h = fu9Var;
            if (fu9Var != null) {
                fu9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(fu9 fu9Var, String str) {
        wz5 wz5Var;
        wz5 wz5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = gn9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(fu9Var);
        if (((fu9) this.f) == fu9Var && a.equals((ArrayList) this.e) && (wz5Var2 = (wz5) this.c) != null && wz5Var2.G()) {
            return;
        }
        if (((fu9) this.f) == fu9Var && (wz5Var = (wz5) this.c) != null && wz5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(fu9Var, a);
            ((wz5) this.c).R();
            return;
        }
        a();
        c(fu9Var);
        this.f = fu9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(fu9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(fu9Var, a);
        wz5 e = ((hn9) this.a).e(fu9Var.getEditText());
        e.h0 = true;
        e.s = (short) 0;
        e.t = false;
        e.r((LinearLayout) this.d, k1f.o(220, -2));
        e.p0 = bm.M(240.0f);
        e.i = (byte) 3;
        e.d0(-bm.M(12.0f), 0.0f);
        e.p = new o39(this, (byte) 21);
        e.w0 = true;
        if (e.G()) {
            e.F();
        }
        e.c0();
        this.c = e;
    }

    public final void f(zfd zfdVar) {
        if (((kv9) this.b) != null) {
            zfdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(zfdVar);
        wl8 wl8Var = (wl8) this.d;
        this.f = wl8Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (wl8Var != null && ((kv9) this.b) == null) {
            try {
                synchronized (rq6.class) {
                    rq6.a(context);
                }
                gaf a0 = cff.a(context).a0(new uy7(context));
                if (a0 != null) {
                    ((wl8) this.f).P(new kv9((pu) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((kv9) this.b).s((c65) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                c9d.j(e);
            } catch (e65 unused) {
            }
        }
    }

    @Override
    public final Object mo9get() {
        Object obj = new Object();
        egf egfVar = new egf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((u9) this.a).a;
        obj2.b = (yl7) ((f59) this.b).mo9get();
        obj2.c = (a0a) ((f59) this.c).mo9get();
        obj2.d = (xo3) ((kv9) this.d).mo9get();
        obj2.e = (Executor) ((f59) this.e).mo9get();
        obj2.f = (a0a) ((f59) this.f).mo9get();
        obj2.g = obj;
        obj2.h = egfVar;
        obj2.i = (a0a) ((f59) this.h).mo9get();
        return obj2;
    }

    public d6c(hn9 hn9Var, iwb iwbVar) {
        this.a = hn9Var;
        this.b = iwbVar;
    }

    public d6c(u9 u9Var, f59 f59Var, f59 f59Var2, kv9 kv9Var, f59 f59Var3, f59 f59Var4, f59 f59Var5) {
        this.a = u9Var;
        this.b = f59Var;
        this.c = f59Var2;
        this.d = kv9Var;
        this.e = f59Var3;
        this.f = f59Var4;
        this.h = f59Var5;
    }

    public d6c(pu puVar, Context context) {
        this.d = new wl8(this, (byte) 28);
        this.h = new ArrayList();
        this.e = puVar;
        this.a = context;
    }
}
