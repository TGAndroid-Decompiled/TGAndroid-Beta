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
public final class n3c implements d29 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public n3c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(n3c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        r35 r35Var = r35.e;
        Context context = frameLayout.getContext();
        int c = r35Var.c(context, s35.a);
        String b = xdd.b(context, c);
        String c2 = xdd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = r35Var.a(c, context, null);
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
        by5 by5Var = (by5) this.c;
        if (by5Var != null) {
            by5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(tr9 tr9Var, ArrayList arrayList) {
        rtb rtbVar = (rtb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uk9 uk9Var = (uk9) obj;
                m69 m69Var = new m69(tr9Var.getContext(), uk9Var, rtbVar);
                m69Var.setPadding(ol.M(8.0f), 0, ol.M(12.0f), 0);
                m69Var.setBackground(wtb.Y(wtb.v0(wtb.i6, rtbVar), 0, 0));
                m69Var.setOnClickListener(new tz4(this, tr9Var, uk9Var, (byte) 18));
                ((LinearLayout) this.d).addView(m69Var, sye.o(-1, 48));
            }
        }
    }

    public final void c(tr9 tr9Var) {
        tr9 tr9Var2 = (tr9) this.h;
        if (tr9Var2 != tr9Var) {
            if (tr9Var2 != null) {
                tr9Var2.setShowCommandBackground(false);
            }
            this.h = tr9Var;
            if (tr9Var != null) {
                tr9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(tr9 tr9Var, String str) {
        by5 by5Var;
        by5 by5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = uk9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(tr9Var);
        if (((tr9) this.f) == tr9Var && a.equals((ArrayList) this.e) && (by5Var2 = (by5) this.c) != null && by5Var2.G()) {
            return;
        }
        if (((tr9) this.f) == tr9Var && (by5Var = (by5) this.c) != null && by5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(tr9Var, a);
            ((by5) this.c).R();
            return;
        }
        a();
        c(tr9Var);
        this.f = tr9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(tr9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(tr9Var, a);
        by5 e = ((vk9) this.a).e(tr9Var.getEditText());
        e.b0 = true;
        e.s = (short) 0;
        e.t = false;
        e.r((LinearLayout) this.d, sye.o(220, -2));
        e.i0 = ol.M(240.0f);
        e.i = (byte) 3;
        e.d0(-ol.M(12.0f), 0.0f);
        e.p = new ta9(this, (byte) 10);
        e.o0 = true;
        if (e.G()) {
            e.F();
        }
        e.c0();
        this.c = e;
    }

    public final void f(ldd lddVar) {
        if (((xs9) this.b) != null) {
            lddVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(lddVar);
        fw8 fw8Var = (fw8) this.d;
        this.f = fw8Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (fw8Var != null && ((xs9) this.b) == null) {
            try {
                synchronized (so6.class) {
                    so6.a(context);
                }
                r7f a0 = icf.a(context).a0(new yv7(context));
                if (a0 != null) {
                    ((fw8) this.f).y(new xs9((eu) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((xs9) this.b).s((i45) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                g7d.k(e);
            } catch (k45 unused) {
            }
        }
    }

    @Override
    public final Object mo11get() {
        Object obj = new Object();
        qdf qdfVar = new qdf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((nz3) this.a).b;
        obj2.b = (ak7) ((d29) this.b).mo11get();
        obj2.c = (mx9) ((d29) this.c).mo11get();
        obj2.d = (no3) ((xs9) this.d).mo11get();
        obj2.e = (Executor) ((d29) this.e).mo11get();
        obj2.f = (mx9) ((d29) this.f).mo11get();
        obj2.g = obj;
        obj2.h = qdfVar;
        obj2.i = (mx9) ((d29) this.h).mo11get();
        return obj2;
    }

    public n3c(vk9 vk9Var, rtb rtbVar) {
        this.a = vk9Var;
        this.b = rtbVar;
    }

    public n3c(nz3 nz3Var, d29 d29Var, d29 d29Var2, xs9 xs9Var, d29 d29Var3, d29 d29Var4, d29 d29Var5) {
        this.a = nz3Var;
        this.b = d29Var;
        this.c = d29Var2;
        this.d = xs9Var;
        this.e = d29Var3;
        this.f = d29Var4;
        this.h = d29Var5;
    }

    public n3c(eu euVar, Context context) {
        this.d = new fw8(this, (byte) 24);
        this.h = new ArrayList();
        this.e = euVar;
        this.a = context;
    }
}
