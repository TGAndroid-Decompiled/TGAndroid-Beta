package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class fs4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final cyb d;

    public fs4(int i, cyb cybVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = cybVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = gyb.p1(this.c, gyb.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public fs4(int i) {
        this(i, null);
    }
}
