package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class lr4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final nvb d;

    public lr4(int i, nvb nvbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = nvbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = svb.r1(this.c, svb.w0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public lr4(int i) {
        this(i, null);
    }
}
