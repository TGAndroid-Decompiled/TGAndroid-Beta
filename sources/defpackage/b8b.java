package defpackage;

import android.os.Bundle;
public final class b8b extends hw1 {
    public final boolean Zd;
    public final k8b ae;

    public b8b(k8b k8bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ae = k8bVar;
        this.Zd = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.Zd) {
            this.ae.show();
        }
    }
}
