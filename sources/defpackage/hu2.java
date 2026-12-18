package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class hu2 extends Dialog implements ef6, kaa {
    public gf6 a;
    public final ty b;
    public final q68 c;

    public hu2(Context context, int i) {
        super(context, i);
        this.b = new ty(this);
        this.c = new q68(new og2(this, (byte) 12));
    }

    public static final void b(hu2 hu2Var) {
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
    public final pp g() {
        return (pp) this.b.d;
    }

    @Override
    public final gf6 m() {
        gf6 gf6Var = this.a;
        if (gf6Var == null) {
            gf6 gf6Var2 = new gf6(this);
            this.a = gf6Var2;
            return gf6Var2;
        }
        return gf6Var;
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
            q68 q68Var = this.c;
            q68Var.getClass();
            q68Var.e = onBackInvokedDispatcher;
            q68Var.b(q68Var.g);
        }
        this.b.g(bundle);
        gf6 gf6Var = this.a;
        if (gf6Var == null) {
            gf6Var = new gf6(this);
            this.a = gf6Var;
        }
        gf6Var.e(ue6.ON_CREATE);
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
        gf6 gf6Var = this.a;
        if (gf6Var == null) {
            gf6Var = new gf6(this);
            this.a = gf6Var;
        }
        gf6Var.e(ue6.ON_RESUME);
    }

    @Override
    public void onStop() {
        gf6 gf6Var = this.a;
        if (gf6Var == null) {
            gf6Var = new gf6(this);
            this.a = gf6Var;
        }
        gf6Var.e(ue6.ON_DESTROY);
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
