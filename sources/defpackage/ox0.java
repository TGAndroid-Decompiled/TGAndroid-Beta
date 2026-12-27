package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class ox0 implements View.OnLongClickListener {
    public final cy0 a;

    public ox0(cy0 cy0Var) {
        this.a = cy0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            an.h3(new Runnable(this) {
                public final ox0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mx0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            an.h3(new Runnable(this) {
                public final ox0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mx0.run():void");
                }
            });
            return true;
        }
    }
}
