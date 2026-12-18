package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class uw0 implements View.OnLongClickListener {
    public final ix0 a;

    public uw0(ix0 ix0Var) {
        this.a = ix0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            cm.f3(new Runnable(this) {
                public final uw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.sw0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            cm.f3(new Runnable(this) {
                public final uw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.sw0.run():void");
                }
            });
            return true;
        }
    }
}
