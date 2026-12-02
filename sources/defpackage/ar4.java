package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class ar4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final stb d;

    public ar4(int i, stb stbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = stbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = xtb.p1(this.c, xtb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public ar4(int i) {
        this(i, null);
    }
}
