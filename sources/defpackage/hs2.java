package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class hs2 extends Dialog implements f76, fz9 {
    public h76 a;
    public final dy b;
    public final tw7 c;

    public hs2(Context context, int i) {
        super(context, i);
        this.b = new dy(this);
        this.c = new tw7(new be2(this, (byte) 13));
    }

    public static final void b(hs2 hs2Var) {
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
    public final ap g() {
        return (ap) this.b.d;
    }

    @Override
    public final h76 m() {
        h76 h76Var = this.a;
        if (h76Var == null) {
            h76 h76Var2 = new h76(this);
            this.a = h76Var2;
            return h76Var2;
        }
        return h76Var;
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
            tw7 tw7Var = this.c;
            tw7Var.getClass();
            tw7Var.e = onBackInvokedDispatcher;
            tw7Var.b(tw7Var.g);
        }
        this.b.g(bundle);
        h76 h76Var = this.a;
        if (h76Var == null) {
            h76Var = new h76(this);
            this.a = h76Var;
        }
        h76Var.e(v66.ON_CREATE);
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
        h76 h76Var = this.a;
        if (h76Var == null) {
            h76Var = new h76(this);
            this.a = h76Var;
        }
        h76Var.e(v66.ON_RESUME);
    }

    @Override
    public void onStop() {
        h76 h76Var = this.a;
        if (h76Var == null) {
            h76Var = new h76(this);
            this.a = h76Var;
        }
        h76Var.e(v66.ON_DESTROY);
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
