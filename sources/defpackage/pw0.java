package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class pw0 implements View.OnLongClickListener {
    public final dx0 a;

    public pw0(dx0 dx0Var) {
        this.a = dx0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            nm.h3(new Runnable(this) {
                public final pw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.nw0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            nm.h3(new Runnable(this) {
                public final pw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.nw0.run():void");
                }
            });
            return true;
        }
    }
}
