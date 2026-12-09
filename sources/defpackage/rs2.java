package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class rs2 extends Dialog implements b96, s1a {
    public d96 a;
    public final oy b;
    public final oz7 c;

    public rs2(Context context, int i) {
        super(context, i);
        this.b = new oy(this);
        this.c = new oz7(new ab2(this, (byte) 15));
    }

    public static final void b(rs2 rs2Var) {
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
    public final np g() {
        return (np) this.b.d;
    }

    @Override
    public final d96 m() {
        d96 d96Var = this.a;
        if (d96Var == null) {
            d96 d96Var2 = new d96(this);
            this.a = d96Var2;
            return d96Var2;
        }
        return d96Var;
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
            oz7 oz7Var = this.c;
            oz7Var.getClass();
            oz7Var.e = onBackInvokedDispatcher;
            oz7Var.b(oz7Var.g);
        }
        this.b.g(bundle);
        d96 d96Var = this.a;
        if (d96Var == null) {
            d96Var = new d96(this);
            this.a = d96Var;
        }
        d96Var.e(r86.ON_CREATE);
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
        d96 d96Var = this.a;
        if (d96Var == null) {
            d96Var = new d96(this);
            this.a = d96Var;
        }
        d96Var.e(r86.ON_RESUME);
    }

    @Override
    public void onStop() {
        d96 d96Var = this.a;
        if (d96Var == null) {
            d96Var = new d96(this);
            this.a = d96Var;
        }
        d96Var.e(r86.ON_DESTROY);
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
