package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class cw0 implements View.OnLongClickListener {
    public final qw0 a;

    public cw0(qw0 qw0Var) {
        this.a = qw0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            bm.g3(new Runnable(this) {
                public final cw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.aw0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            bm.g3(new Runnable(this) {
                public final cw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.aw0.run():void");
                }
            });
            return true;
        }
    }
}
