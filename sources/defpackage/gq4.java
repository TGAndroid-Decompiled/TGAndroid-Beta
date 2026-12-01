package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class gq4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final vsb d;

    public gq4(int i, vsb vsbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = vsbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = zsb.p1(this.c, zsb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public gq4(int i) {
        this(i, null);
    }
}
