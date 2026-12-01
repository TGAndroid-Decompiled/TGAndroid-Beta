package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class hq4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final ysb d;

    public hq4(int i, ysb ysbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = ysbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = ctb.p1(this.c, ctb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public hq4(int i) {
        this(i, null);
    }
}
