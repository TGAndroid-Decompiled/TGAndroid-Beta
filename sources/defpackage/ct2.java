package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class ct2 extends Dialog implements x96, s2a {
    public z96 a;
    public final oy b;
    public final d08 c;

    public ct2(Context context, int i) {
        super(context, i);
        this.b = new oy(this);
        this.c = new d08(new pe2(this, (byte) 13));
    }

    public static final void b(ct2 ct2Var) {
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
    public final op g() {
        return (op) this.b.d;
    }

    @Override
    public final z96 m() {
        z96 z96Var = this.a;
        if (z96Var == null) {
            z96 z96Var2 = new z96(this);
            this.a = z96Var2;
            return z96Var2;
        }
        return z96Var;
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
            d08 d08Var = this.c;
            d08Var.getClass();
            d08Var.e = onBackInvokedDispatcher;
            d08Var.b(d08Var.g);
        }
        this.b.g(bundle);
        z96 z96Var = this.a;
        if (z96Var == null) {
            z96Var = new z96(this);
            this.a = z96Var;
        }
        z96Var.e(n96.ON_CREATE);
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
        z96 z96Var = this.a;
        if (z96Var == null) {
            z96Var = new z96(this);
            this.a = z96Var;
        }
        z96Var.e(n96.ON_RESUME);
    }

    @Override
    public void onStop() {
        z96 z96Var = this.a;
        if (z96Var == null) {
            z96Var = new z96(this);
            this.a = z96Var;
        }
        z96Var.e(n96.ON_DESTROY);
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
