package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class ew0 implements View.OnLongClickListener {
    public final sw0 a;

    public ew0(sw0 sw0Var) {
        this.a = sw0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            pm.h3(new Runnable(this) {
                public final ew0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.cw0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            pm.h3(new Runnable(this) {
                public final ew0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.cw0.run():void");
                }
            });
            return true;
        }
    }
}
