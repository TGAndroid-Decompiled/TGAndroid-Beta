package defpackage;

import android.content.Context;
public final class qlb extends yg0 implements r28 {
    public final int K;
    public int L;
    public String M;

    public qlb(Context context, int i) {
        super(context);
        this.M = "tg_placeholders_android";
        this.K = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.A0) {
            if (this.M.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        v28.f(this.K).b(this, v28.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.K).n(this, v28.A0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qlb.v():void");
    }
}
