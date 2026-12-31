package defpackage;

import android.os.Bundle;
public final class vq4 implements Runnable {
    public final byte a;
    public final l6f b;

    public vq4(l6f l6fVar, byte b) {
        this.a = b;
        this.b = l6fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l6f l6fVar = this.b;
        switch (b) {
            case 0:
                if (l6fVar.getParentLayout() != null) {
                    l6fVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", l6fVar.a);
                    wu1 wu1Var = new wu1(bundle);
                    wu1Var.Sa = true;
                    l6fVar.presentFragment(wu1Var);
                    return;
                }
                return;
            case 1:
                l6fVar.F0();
                l6fVar.K0();
                return;
            case 2:
                l6fVar.F0();
                return;
            case 3:
                l6fVar.a1(true);
                return;
            case 4:
                l6fVar.E0 = null;
                l6fVar.h1(true, false);
                return;
            case 5:
                l6fVar.finishPreviewFragment();
                return;
            default:
                l6fVar.R.postOnAnimation(new vq4(l6fVar, (byte) 2));
                return;
        }
    }
}
