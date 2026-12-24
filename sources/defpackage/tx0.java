package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class tx0 implements View.OnLongClickListener {
    public final hy0 a;

    public tx0(hy0 hy0Var) {
        this.a = hy0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            cn.g3(new Runnable(this) {
                public final tx0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.rx0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            cn.g3(new Runnable(this) {
                public final tx0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.rx0.run():void");
                }
            });
            return true;
        }
    }
}
