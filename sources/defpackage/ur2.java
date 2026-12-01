package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class ur2 extends Dialog implements k66, ly9 {
    public m66 a;
    public final px b;
    public final zv7 c;

    public ur2(Context context, int i) {
        super(context, i);
        this.b = new px(this);
        this.c = new zv7(new od2(this, (byte) 13));
    }

    public static final void b(ur2 ur2Var) {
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
    public final no g() {
        return (no) this.b.d;
    }

    @Override
    public final m66 m() {
        m66 m66Var = this.a;
        if (m66Var == null) {
            m66 m66Var2 = new m66(this);
            this.a = m66Var2;
            return m66Var2;
        }
        return m66Var;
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
            zv7 zv7Var = this.c;
            zv7Var.getClass();
            zv7Var.e = onBackInvokedDispatcher;
            zv7Var.b(zv7Var.g);
        }
        this.b.g(bundle);
        m66 m66Var = this.a;
        if (m66Var == null) {
            m66Var = new m66(this);
            this.a = m66Var;
        }
        m66Var.e(a66.ON_CREATE);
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
        m66 m66Var = this.a;
        if (m66Var == null) {
            m66Var = new m66(this);
            this.a = m66Var;
        }
        m66Var.e(a66.ON_RESUME);
    }

    @Override
    public void onStop() {
        m66 m66Var = this.a;
        if (m66Var == null) {
            m66Var = new m66(this);
            this.a = m66Var;
        }
        m66Var.e(a66.ON_DESTROY);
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
