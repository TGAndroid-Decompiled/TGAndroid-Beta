package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class ns2 extends Dialog implements da6, a2a {
    public fa6 a;
    public final cz b;
    public final k08 c;

    public ns2(Context context, int i) {
        super(context, i);
        this.b = new cz(this);
        this.c = new k08(new va2(this, (byte) 15));
    }

    public static final void b(ns2 ns2Var) {
        super.onBackPressed();
    }

    public final void a() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(2131296731, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(2131296732, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(2131296733, this);
    }

    @Override
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        a();
        super.addContentView(view, layoutParams);
    }

    @Override
    public final aq g() {
        return (aq) this.b.d;
    }

    @Override
    public final fa6 m() {
        fa6 fa6Var = this.a;
        if (fa6Var == null) {
            fa6 fa6Var2 = new fa6(this);
            this.a = fa6Var2;
            return fa6Var2;
        }
        return fa6Var;
    }

    @Override
    public final void onBackPressed() {
        this.c.a();
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            k08 k08Var = this.c;
            k08Var.getClass();
            k08Var.e = onBackInvokedDispatcher;
            k08Var.b(k08Var.g);
        }
        this.b.g(bundle);
        fa6 fa6Var = this.a;
        if (fa6Var == null) {
            fa6Var = new fa6(this);
            this.a = fa6Var;
        }
        fa6Var.e(t96.ON_CREATE);
    }

    @Override
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        onSaveInstanceState.getClass();
        this.b.h(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override
    public final void onStart() {
        super.onStart();
        fa6 fa6Var = this.a;
        if (fa6Var == null) {
            fa6Var = new fa6(this);
            this.a = fa6Var;
        }
        fa6Var.e(t96.ON_RESUME);
    }

    @Override
    public void onStop() {
        fa6 fa6Var = this.a;
        if (fa6Var == null) {
            fa6Var = new fa6(this);
            this.a = fa6Var;
        }
        fa6Var.e(t96.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override
    public void setContentView(View view) {
        view.getClass();
        a();
        super.setContentView(view);
    }

    @Override
    public void setContentView(int i) {
        a();
        super.setContentView(i);
    }

    @Override
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        a();
        super.setContentView(view, layoutParams);
    }
}
