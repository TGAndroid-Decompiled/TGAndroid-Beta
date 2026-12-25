package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class iv2 extends Dialog implements kg6, yaa {
    public mg6 a;
    public final tz b;
    public final i78 c;

    public iv2(Context context, int i) {
        super(context, i);
        this.b = new tz(this);
        this.c = new i78(new dd2(this, (byte) 15));
    }

    public static final void b(iv2 iv2Var) {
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
    public final mg6 m() {
        mg6 mg6Var = this.a;
        if (mg6Var == null) {
            mg6 mg6Var2 = new mg6(this);
            this.a = mg6Var2;
            return mg6Var2;
        }
        return mg6Var;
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
            i78 i78Var = this.c;
            i78Var.getClass();
            i78Var.e = onBackInvokedDispatcher;
            i78Var.b(i78Var.g);
        }
        this.b.g(bundle);
        mg6 mg6Var = this.a;
        if (mg6Var == null) {
            mg6Var = new mg6(this);
            this.a = mg6Var;
        }
        mg6Var.e(ag6.ON_CREATE);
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
        mg6 mg6Var = this.a;
        if (mg6Var == null) {
            mg6Var = new mg6(this);
            this.a = mg6Var;
        }
        mg6Var.e(ag6.ON_RESUME);
    }

    @Override
    public void onStop() {
        mg6 mg6Var = this.a;
        if (mg6Var == null) {
            mg6Var = new mg6(this);
            this.a = mg6Var;
        }
        mg6Var.e(ag6.ON_DESTROY);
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
