package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class ms2 extends Dialog implements u76, x0a {
    public w76 a;
    public final jy b;
    public final jy7 c;

    public ms2(Context context, int i) {
        super(context, i);
        this.b = new jy(this);
        this.c = new jy7(new ge2(this, (byte) 13));
    }

    public static final void b(ms2 ms2Var) {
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
    public final gp g() {
        return (gp) this.b.d;
    }

    @Override
    public final w76 m() {
        w76 w76Var = this.a;
        if (w76Var == null) {
            w76 w76Var2 = new w76(this);
            this.a = w76Var2;
            return w76Var2;
        }
        return w76Var;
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
            jy7 jy7Var = this.c;
            jy7Var.getClass();
            jy7Var.e = onBackInvokedDispatcher;
            jy7Var.b(jy7Var.g);
        }
        this.b.g(bundle);
        w76 w76Var = this.a;
        if (w76Var == null) {
            w76Var = new w76(this);
            this.a = w76Var;
        }
        w76Var.e(k76.ON_CREATE);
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
        w76 w76Var = this.a;
        if (w76Var == null) {
            w76Var = new w76(this);
            this.a = w76Var;
        }
        w76Var.e(k76.ON_RESUME);
    }

    @Override
    public void onStop() {
        w76 w76Var = this.a;
        if (w76Var == null) {
            w76Var = new w76(this);
            this.a = w76Var;
        }
        w76Var.e(k76.ON_DESTROY);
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
