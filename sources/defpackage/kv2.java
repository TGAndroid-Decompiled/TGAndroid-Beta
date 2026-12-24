package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class kv2 extends Dialog implements ng6, yba {
    public pg6 a;
    public final tz b;
    public final f88 c;

    public kv2(Context context, int i) {
        super(context, i);
        this.b = new tz(this);
        this.c = new f88(new mg2(this, (byte) 14));
    }

    public static final void b(kv2 kv2Var) {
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
    public final pq g() {
        return (pq) this.b.d;
    }

    @Override
    public final pg6 m() {
        pg6 pg6Var = this.a;
        if (pg6Var == null) {
            pg6 pg6Var2 = new pg6(this);
            this.a = pg6Var2;
            return pg6Var2;
        }
        return pg6Var;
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
            f88 f88Var = this.c;
            f88Var.getClass();
            f88Var.e = onBackInvokedDispatcher;
            f88Var.b(f88Var.g);
        }
        this.b.g(bundle);
        pg6 pg6Var = this.a;
        if (pg6Var == null) {
            pg6Var = new pg6(this);
            this.a = pg6Var;
        }
        pg6Var.e(dg6.ON_CREATE);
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
        pg6 pg6Var = this.a;
        if (pg6Var == null) {
            pg6Var = new pg6(this);
            this.a = pg6Var;
        }
        pg6Var.e(dg6.ON_RESUME);
    }

    @Override
    public void onStop() {
        pg6 pg6Var = this.a;
        if (pg6Var == null) {
            pg6Var = new pg6(this);
            this.a = pg6Var;
        }
        pg6Var.e(dg6.ON_DESTROY);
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
