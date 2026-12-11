package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class gw0 implements View.OnLongClickListener {
    public final uw0 a;

    public gw0(uw0 uw0Var) {
        this.a = uw0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            am.f3(new Runnable(this) {
                public final gw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.ew0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            am.f3(new Runnable(this) {
                public final gw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.ew0.run():void");
                }
            });
            return true;
        }
    }
}
