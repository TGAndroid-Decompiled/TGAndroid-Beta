package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class bt4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final ule d;

    public bt4(int i, ule uleVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = uleVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = yle.q1(this.c, yle.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public bt4(int i) {
        this(i, null);
    }
}
