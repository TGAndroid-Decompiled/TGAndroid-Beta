package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
public final class hh1 extends wu1 {
    public final byte je = 0;
    public final KeyEvent.Callback ke;

    public hh1(j26 j26Var) {
        super(null);
        this.ke = j26Var;
    }

    @Override
    public final long a() {
        switch (this.je) {
            case 2:
                return 0L;
            default:
                return super.a();
        }
    }

    @Override
    public final boolean g8() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.g8();
        }
    }

    @Override
    public final Activity getParentActivity() {
        switch (this.je) {
            case 2:
                return pm.X(((j26) this.ke).getContext());
            default:
                return super.getParentActivity();
        }
    }

    @Override
    public final wue getResourceProvider() {
        switch (this.je) {
            case 2:
                return ((j26) this.ke).v1;
            default:
                return super.getResourceProvider();
        }
    }

    @Override
    public final s8d h() {
        switch (this.je) {
            case 2:
                return zhf.h(this.currentAccount).f();
            default:
                return super.h();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.isLightStatusBar();
        }
    }

    @Override
    public final void onFragmentDestroy() {
        switch (this.je) {
            case 0:
                super.onFragmentDestroy();
                sy0 sy0Var = (sy0) this.ke;
                sy0Var.U(null);
                sy0Var.show();
                return;
            default:
                super.onFragmentDestroy();
                return;
        }
    }

    @Override
    public final void setNavigationBarColor(int i) {
        switch (this.je) {
            case 1:
                return;
            default:
                super.setNavigationBarColor(i);
                return;
        }
    }

    @Override
    public final void va(boolean z) {
        switch (this.je) {
            case 1:
                ((ev1) this.ke).b(z);
                return;
            default:
                return;
        }
    }

    public hh1(Bundle bundle, sy0 sy0Var) {
        super(bundle);
        this.ke = sy0Var;
    }

    public hh1(ev1 ev1Var, Bundle bundle) {
        super(bundle);
        this.ke = ev1Var;
    }

    private final void ce(int i) {
    }
}
