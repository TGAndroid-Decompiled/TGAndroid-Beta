package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class fx4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final h8c d;

    public fx4(int i, h8c h8cVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = h8cVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = l8c.q1(this.c, l8c.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public fx4(int i) {
        this(i, null);
    }
}
