package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
public abstract class eu2 extends Activity implements ef6, i96 {
    public final gf6 a = new gf6(this);

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (c2d.d(decorView, keyEvent)) {
            return true;
        }
        return pdf.a(this, decorView, this, keyEvent);
    }

    @Override
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (c2d.d(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override
    public final boolean i(KeyEvent keyEvent) {
        keyEvent.getClass();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = rr9.b;
        pr9.b(this);
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        gf6 gf6Var = this.a;
        gf6Var.d("setCurrentState");
        gf6Var.f(ve6.c);
        super.onSaveInstanceState(bundle);
    }
}
