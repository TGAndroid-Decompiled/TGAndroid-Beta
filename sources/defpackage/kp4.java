package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class kp4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final wqb d;

    public kp4(int i, wqb wqbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = wqbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = brb.p1(this.c, brb.v0(this.b, this.d));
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
