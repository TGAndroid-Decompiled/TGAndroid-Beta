package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class dx4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final z6c d;

    public dx4(int i, z6c z6cVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = z6cVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = d7c.q1(this.c, d7c.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public dx4(int i) {
        this(i, null);
    }
}
