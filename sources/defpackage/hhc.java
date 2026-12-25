package defpackage;

import org.telegram.ui.ActionBar.e;
public final class hhc implements Runnable {
    public final byte a;
    public final mhc b;

    public hhc(mhc mhcVar, byte b) {
        this.a = b;
        this.b = mhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                new a19((e) mhcVar, 11, false).show();
                return;
            default:
                mhcVar.e.requestFocus();
                cn.I3(mhcVar.e);
                return;
        }
    }
}
