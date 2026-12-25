package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class sx0 implements View.OnLongClickListener {
    public final gy0 a;

    public sx0(gy0 gy0Var) {
        this.a = gy0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            cn.g3(new Runnable(this) {
                public final sx0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.qx0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            cn.g3(new Runnable(this) {
                public final sx0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.qx0.run():void");
                }
            });
            return true;
        }
    }
}
