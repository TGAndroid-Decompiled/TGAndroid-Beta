package defpackage;

import android.content.Context;
public final class imb extends vg0 implements a38 {
    public final int K;
    public int L;
    public String M;

    public imb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        e38.f(this.K).b(this, e38.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.K).n(this, e38.A0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.imb.v():void");
    }
}
