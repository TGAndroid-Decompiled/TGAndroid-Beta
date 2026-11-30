package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class kp4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final trb d;

    public kp4(int i, trb trbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = trbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = xrb.p1(this.c, xrb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public kp4(int i) {
        this(i, null);
    }
}
