package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class es4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final yxb d;

    public es4(int i, yxb yxbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = yxbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = cyb.p1(this.c, cyb.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public es4(int i) {
        this(i, null);
    }
}
