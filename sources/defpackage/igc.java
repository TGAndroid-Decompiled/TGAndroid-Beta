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
public final class igc implements uc9 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public igc(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(igc.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        ua5 ua5Var = ua5.e;
        Context context = frameLayout.getContext();
        int c = ua5Var.c(context, va5.a);
        String b = wsd.b(context, c);
        String c2 = wsd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = ua5Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new rh3(context, a));
        }
    }

    public final void a() {
        c(null);
        y56 y56Var = (y56) this.c;
        if (y56Var != null) {
            y56Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(g2a g2aVar, ArrayList arrayList) {
        f6c f6cVar = (f6c) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fv9 fv9Var = (fv9) obj;
                dh9 dh9Var = new dh9(g2aVar.getContext(), fv9Var, f6cVar);
                dh9Var.setPadding(cm.M(8.0f), 0, cm.M(12.0f), 0);
                dh9Var.setBackground(j6c.V(j6c.u0(j6c.c6, f6cVar), 0, 0));
                dh9Var.setOnClickListener(new i65(this, g2aVar, fv9Var, (byte) 18));
                ((LinearLayout) this.d).addView(dh9Var, zdf.o(-1, 48));
            }
        }
    }

    public final void c(g2a g2aVar) {
        g2a g2aVar2 = (g2a) this.h;
        if (g2aVar2 != g2aVar) {
            if (g2aVar2 != null) {
                g2aVar2.setShowCommandBackground(false);
            }
            this.h = g2aVar;
            if (g2aVar != null) {
                g2aVar.setShowCommandBackground(true);
            }
        }
    }

    public final void e(g2a g2aVar, String str) {
        y56 y56Var;
        y56 y56Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = fv9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(g2aVar);
        if (((g2a) this.f) == g2aVar && a.equals((ArrayList) this.e) && (y56Var2 = (y56) this.c) != null && y56Var2.G()) {
            return;
        }
        if (((g2a) this.f) == g2aVar && (y56Var = (y56) this.c) != null && y56Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(g2aVar, a);
            ((y56) this.c).R();
            return;
        }
        a();
        c(g2aVar);
        this.f = g2aVar;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(g2aVar.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(g2aVar, a);
        y56 c = ((gv9) this.a).c(g2aVar.getEditText());
        c.h0 = true;
        c.s = (short) 0;
        c.t = false;
        c.r((LinearLayout) this.d, zdf.o(220, -2));
        c.p0 = cm.M(240.0f);
        c.i = (byte) 3;
        c.d0(-cm.M(12.0f), 0.0f);
        c.p = new bb9(this, (byte) 24);
        c.w0 = true;
        if (c.G()) {
            c.F();
        }
        c.c0();
        this.c = c;
    }

    public final void f(ksd ksdVar) {
        if (((e29) this.b) != null) {
            ksdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(ksdVar);
        grd grdVar = (grd) this.d;
        this.f = grdVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (grdVar != null && ((e29) this.b) == null) {
            try {
                synchronized (jx6.class) {
                    jx6.f(context);
                }
                kmf a0 = rrf.a(context).a0(new l58(context));
                if (a0 != null) {
                    ((grd) this.f).a(new e29((gfa) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((e29) this.b).J((lb5) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                hpd.i(e);
            } catch (nb5 unused) {
            }
        }
    }

    @Override
    public final Object mo4get() {
        Object obj = new Object();
        ipf ipfVar = new ipf((byte) 29);
        ?? obj2 = new Object();
        obj2.a = (Context) ((v9) this.a).a;
        obj2.b = (fs7) ((uc9) this.b).mo4get();
        obj2.c = (p8a) ((uc9) this.c).mo4get();
        obj2.d = (re3) ((e29) this.d).mo4get();
        obj2.e = (Executor) ((uc9) this.e).mo4get();
        obj2.f = (p8a) ((uc9) this.f).mo4get();
        obj2.g = obj;
        obj2.h = ipfVar;
        obj2.i = (p8a) ((uc9) this.h).mo4get();
        return obj2;
    }

    public igc(gv9 gv9Var, f6c f6cVar) {
        this.a = gv9Var;
        this.b = f6cVar;
    }

    public igc(v9 v9Var, uc9 uc9Var, uc9 uc9Var2, e29 e29Var, uc9 uc9Var3, uc9 uc9Var4, uc9 uc9Var5) {
        this.a = v9Var;
        this.b = uc9Var;
        this.c = uc9Var2;
        this.d = e29Var;
        this.e = uc9Var3;
        this.f = uc9Var4;
        this.h = uc9Var5;
    }

    public igc(gfa gfaVar, Context context) {
        this.d = new grd(this, (byte) 0);
        this.h = new ArrayList();
        this.e = gfaVar;
        this.a = context;
    }
}
