package defpackage;

import android.content.Context;
public final class adb extends mf0 implements qv7 {
    public final int H;
    public int I;
    public String J;

    public adb(Context context, int i) {
        super(context);
        this.J = "tg_placeholders_android";
        this.H = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.A0) {
            if (this.J.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        uv7.f(this.H).b(this, uv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.H).n(this, uv7.A0);
    }

    public void setStickerNum(int i) {
        if (this.I != i) {
            this.I = i;
            v();
        }
    }

    public void setStickerPackName(String str) {
        this.J = str;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.adb.v():void");
    }
}
