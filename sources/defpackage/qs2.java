package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class qs2 extends Dialog implements z86, j1a {
    public b96 a;
    public final ny b;
    public final bz7 c;

    public qs2(Context context, int i) {
        super(context, i);
        this.b = new ny(this);
        this.c = new bz7(new je2(this, (byte) 13));
    }

    public static final void b(qs2 qs2Var) {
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
    public final b96 m() {
        b96 b96Var = this.a;
        if (b96Var == null) {
            b96 b96Var2 = new b96(this);
            this.a = b96Var2;
            return b96Var2;
        }
        return b96Var;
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
            bz7 bz7Var = this.c;
            bz7Var.getClass();
            bz7Var.e = onBackInvokedDispatcher;
            bz7Var.b(bz7Var.g);
        }
        this.b.g(bundle);
        b96 b96Var = this.a;
        if (b96Var == null) {
            b96Var = new b96(this);
            this.a = b96Var;
        }
        b96Var.e(p86.ON_CREATE);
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
        b96 b96Var = this.a;
        if (b96Var == null) {
            b96Var = new b96(this);
            this.a = b96Var;
        }
        b96Var.e(p86.ON_RESUME);
    }

    @Override
    public void onStop() {
        b96 b96Var = this.a;
        if (b96Var == null) {
            b96Var = new b96(this);
            this.a = b96Var;
        }
        b96Var.e(p86.ON_DESTROY);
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
