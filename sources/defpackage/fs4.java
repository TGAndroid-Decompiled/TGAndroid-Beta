package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class fs4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final ayb d;

    public fs4(int i, ayb aybVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = aybVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = eyb.p1(this.c, eyb.u0(this.b, this.d));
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
