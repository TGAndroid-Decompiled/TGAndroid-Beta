package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class kv0 implements View.OnLongClickListener {
    public final yv0 a;

    public kv0(yv0 yv0Var) {
        this.a = yv0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            gl.d3(new Runnable(this) {
                public final kv0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.iv0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            gl.d3(new Runnable(this) {
                public final kv0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.iv0.run():void");
                }
            });
            return true;
        }
    }
}
