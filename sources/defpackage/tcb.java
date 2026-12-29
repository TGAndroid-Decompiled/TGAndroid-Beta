package defpackage;

import android.content.Context;
public final class tcb extends cg0 implements ax7 {
    public final int K;
    public int L;
    public String M;

    public tcb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        ex7.f(this.K).b(this, ex7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.K).n(this, ex7.A0);
    }

    public void setStickerNum(int i) {
        if (this.L != i) {
            this.L = i;
            v();
        }
    }

    public void setStickerPackName(String str) {
        this.M = str;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tcb.v():void");
    }
}
