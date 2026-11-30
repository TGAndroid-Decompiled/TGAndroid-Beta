package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class fp4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final kqb d;

    public fp4(int i, kqb kqbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = kqbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = pqb.p1(this.c, pqb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public fp4(int i) {
        this(i, null);
    }
}
