package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class at4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final wie d;

    public at4(int i, wie wieVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = wieVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = aje.q1(this.c, aje.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public at4(int i) {
        this(i, null);
    }
}
