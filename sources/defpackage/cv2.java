package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class cv2 extends Dialog implements fg6, qba {
    public hg6 a;
    public final rz b;
    public final a88 c;

    public cv2(Context context, int i) {
        super(context, i);
        this.b = new rz(this);
        this.c = new a88(new xc2(this, (byte) 15));
    }

    public static final void b(cv2 cv2Var) {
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
    public final nq g() {
        return (nq) this.b.d;
    }

    @Override
    public final hg6 m() {
        hg6 hg6Var = this.a;
        if (hg6Var == null) {
            hg6 hg6Var2 = new hg6(this);
            this.a = hg6Var2;
            return hg6Var2;
        }
        return hg6Var;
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
            a88 a88Var = this.c;
            a88Var.getClass();
            a88Var.e = onBackInvokedDispatcher;
            a88Var.b(a88Var.g);
        }
        this.b.g(bundle);
        hg6 hg6Var = this.a;
        if (hg6Var == null) {
            hg6Var = new hg6(this);
            this.a = hg6Var;
        }
        hg6Var.e(vf6.ON_CREATE);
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
        hg6 hg6Var = this.a;
        if (hg6Var == null) {
            hg6Var = new hg6(this);
            this.a = hg6Var;
        }
        hg6Var.e(vf6.ON_RESUME);
    }

    @Override
    public void onStop() {
        hg6 hg6Var = this.a;
        if (hg6Var == null) {
            hg6Var = new hg6(this);
            this.a = hg6Var;
        }
        hg6Var.e(vf6.ON_DESTROY);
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
