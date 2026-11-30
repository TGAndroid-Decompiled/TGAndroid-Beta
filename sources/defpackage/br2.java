package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class br2 extends Dialog implements n56, mx9 {
    public p56 a;
    public final qx b;
    public final yu7 c;

    public br2(Context context, int i) {
        super(context, i);
        this.b = new qx(this);
        this.c = new yu7(new fe2(this, (byte) 11));
    }

    public static final void b(br2 br2Var) {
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
    public final p56 m() {
        p56 p56Var = this.a;
        if (p56Var == null) {
            p56 p56Var2 = new p56(this);
            this.a = p56Var2;
            return p56Var2;
        }
        return p56Var;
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
            yu7 yu7Var = this.c;
            yu7Var.getClass();
            yu7Var.e = onBackInvokedDispatcher;
            yu7Var.b(yu7Var.g);
        }
        this.b.g(bundle);
        p56 p56Var = this.a;
        if (p56Var == null) {
            p56Var = new p56(this);
            this.a = p56Var;
        }
        p56Var.e(d56.ON_CREATE);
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
        p56 p56Var = this.a;
        if (p56Var == null) {
            p56Var = new p56(this);
            this.a = p56Var;
        }
        p56Var.e(d56.ON_RESUME);
    }

    @Override
    public void onStop() {
        p56 p56Var = this.a;
        if (p56Var == null) {
            p56Var = new p56(this);
            this.a = p56Var;
        }
        p56Var.e(d56.ON_DESTROY);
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
