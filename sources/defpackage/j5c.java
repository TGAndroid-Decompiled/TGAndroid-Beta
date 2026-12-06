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
public final class j5c implements u39 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public j5c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(j5c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        h45 h45Var = h45.e;
        Context context = frameLayout.getContext();
        int c = h45Var.c(context, i45.a);
        String b = sfd.b(context, c);
        String c2 = sfd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = h45Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new df3(context, a));
        }
    }

    public final void a() {
        c(null);
        sy5 sy5Var = (sy5) this.c;
        if (sy5Var != null) {
            sy5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(kt9 kt9Var, ArrayList arrayList) {
        nvb nvbVar = (nvb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mm9 mm9Var = (mm9) obj;
                f89 f89Var = new f89(kt9Var.getContext(), mm9Var, nvbVar);
                f89Var.setPadding(ul.M(8.0f), 0, ul.M(12.0f), 0);
                f89Var.setBackground(svb.Y(svb.w0(svb.i6, nvbVar), 0, 0));
                f89Var.setOnClickListener(new j05(this, kt9Var, mm9Var, (byte) 18));
                ((LinearLayout) this.d).addView(f89Var, n0f.o(-1, 48));
            }
        }
    }

    public final void c(kt9 kt9Var) {
        kt9 kt9Var2 = (kt9) this.h;
        if (kt9Var2 != kt9Var) {
            if (kt9Var2 != null) {
                kt9Var2.setShowCommandBackground(false);
            }
            this.h = kt9Var;
            if (kt9Var != null) {
                kt9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(kt9 kt9Var, String str) {
        sy5 sy5Var;
        sy5 sy5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = mm9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(kt9Var);
        if (((kt9) this.f) == kt9Var && a.equals((ArrayList) this.e) && (sy5Var2 = (sy5) this.c) != null && sy5Var2.G()) {
            return;
        }
        if (((kt9) this.f) == kt9Var && (sy5Var = (sy5) this.c) != null && sy5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(kt9Var, a);
            ((sy5) this.c).R();
            return;
        }
        a();
        c(kt9Var);
        this.f = kt9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(kt9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(kt9Var, a);
        sy5 e = ((nm9) this.a).e(kt9Var.getEditText());
        e.h0 = true;
        e.s = (short) 0;
        e.t = false;
        e.r((LinearLayout) this.d, n0f.o(220, -2));
        e.p0 = ul.M(240.0f);
        e.i = (byte) 3;
        e.d0(-ul.M(12.0f), 0.0f);
        e.p = new u79(this, (byte) 15);
        e.w0 = true;
        if (e.G()) {
            e.F();
        }
        e.c0();
        this.c = e;
    }

    public final void f(gfd gfdVar) {
        if (((ou9) this.b) != null) {
            gfdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(gfdVar);
        n59 n59Var = (n59) this.d;
        this.f = n59Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (n59Var != null && ((ou9) this.b) == null) {
            try {
                synchronized (kp6.class) {
                    kp6.a(context);
                }
                m9f a0 = hef.a(context).a0(new px7(context));
                if (a0 != null) {
                    ((n59) this.f).O(new ou9((ku) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ou9) this.b).s((y45) obj);
                    }
                    arrayList.clear();
                }
            } catch (a55 unused) {
            } catch (RemoteException e) {
                i8d.j(e);
            }
        }
    }

    @Override
    public final Object mo0get() {
        Object obj = new Object();
        lff lffVar = new lff((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((ad3) this.a).b;
        obj2.b = (sk7) ((u39) this.b).mo0get();
        obj2.c = (fz9) ((u39) this.c).mo0get();
        obj2.d = (uo3) ((ou9) this.d).mo0get();
        obj2.e = (Executor) ((u39) this.e).mo0get();
        obj2.f = (fz9) ((u39) this.f).mo0get();
        obj2.g = obj;
        obj2.h = lffVar;
        obj2.i = (fz9) ((u39) this.h).mo0get();
        return obj2;
    }

    public j5c(nm9 nm9Var, nvb nvbVar) {
        this.a = nm9Var;
        this.b = nvbVar;
    }

    public j5c(ad3 ad3Var, u39 u39Var, u39 u39Var2, ou9 ou9Var, u39 u39Var3, u39 u39Var4, u39 u39Var5) {
        this.a = ad3Var;
        this.b = u39Var;
        this.c = u39Var2;
        this.d = ou9Var;
        this.e = u39Var3;
        this.f = u39Var4;
        this.h = u39Var5;
    }

    public j5c(ku kuVar, Context context) {
        this.d = new n59(this, (byte) 25);
        this.h = new ArrayList();
        this.e = kuVar;
        this.a = context;
    }
}
