package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class ar2 extends Dialog implements k46, ew9 {
    public m46 a;
    public final qx b;
    public final qt7 c;

    public ar2(Context context, int i) {
        super(context, i);
        this.b = new qx(this);
        this.c = new qt7(new ee2(this, (byte) 11));
    }

    public static final void b(ar2 ar2Var) {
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
    public final oo g() {
        return (oo) this.b.d;
    }

    @Override
    public final m46 m() {
        m46 m46Var = this.a;
        if (m46Var == null) {
            m46 m46Var2 = new m46(this);
            this.a = m46Var2;
            return m46Var2;
        }
        return m46Var;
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
            qt7 qt7Var = this.c;
            qt7Var.getClass();
            qt7Var.e = onBackInvokedDispatcher;
            qt7Var.b(qt7Var.g);
        }
        this.b.g(bundle);
        m46 m46Var = this.a;
        if (m46Var == null) {
            m46Var = new m46(this);
            this.a = m46Var;
        }
        m46Var.e(a46.ON_CREATE);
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
        m46 m46Var = this.a;
        if (m46Var == null) {
            m46Var = new m46(this);
            this.a = m46Var;
        }
        m46Var.e(a46.ON_RESUME);
    }

    @Override
    public void onStop() {
        m46 m46Var = this.a;
        if (m46Var == null) {
            m46Var = new m46(this);
            this.a = m46Var;
        }
        m46Var.e(a46.ON_DESTROY);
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
