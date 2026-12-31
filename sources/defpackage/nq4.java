package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class nq4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final wue d;

    public nq4(int i, wue wueVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = wueVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = ave.q1(this.c, ave.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public nq4(int i) {
        this(i, null);
    }
}
