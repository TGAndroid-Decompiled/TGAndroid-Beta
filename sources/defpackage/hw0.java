package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class hw0 implements View.OnLongClickListener {
    public final vw0 a;

    public hw0(vw0 vw0Var) {
        this.a = vw0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            bm.f3(new Runnable(this) {
                public final hw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.fw0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            bm.f3(new Runnable(this) {
                public final hw0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.fw0.run():void");
                }
            });
            return true;
        }
    }
}
