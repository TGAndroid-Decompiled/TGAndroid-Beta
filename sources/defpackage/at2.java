package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class at2 extends Dialog implements ma6, p4a {
    public oa6 a;
    public final oy b;
    public final t18 c;

    public at2(Context context, int i) {
        super(context, i);
        this.b = new oy(this);
        this.c = new t18(new pe2(this, (byte) 13));
    }

    public static final void b(at2 at2Var) {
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
    public final oa6 m() {
        oa6 oa6Var = this.a;
        if (oa6Var == null) {
            oa6 oa6Var2 = new oa6(this);
            this.a = oa6Var2;
            return oa6Var2;
        }
        return oa6Var;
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
            t18 t18Var = this.c;
            t18Var.getClass();
            t18Var.e = onBackInvokedDispatcher;
            t18Var.b(t18Var.g);
        }
        this.b.g(bundle);
        oa6 oa6Var = this.a;
        if (oa6Var == null) {
            oa6Var = new oa6(this);
            this.a = oa6Var;
        }
        oa6Var.e(ca6.ON_CREATE);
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
        oa6 oa6Var = this.a;
        if (oa6Var == null) {
            oa6Var = new oa6(this);
            this.a = oa6Var;
        }
        oa6Var.e(ca6.ON_RESUME);
    }

    @Override
    public void onStop() {
        oa6 oa6Var = this.a;
        if (oa6Var == null) {
            oa6Var = new oa6(this);
            this.a = oa6Var;
        }
        oa6Var.e(ca6.ON_DESTROY);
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
