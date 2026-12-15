package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class cs4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final rxb d;

    public cs4(int i, rxb rxbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = rxbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = vxb.p1(this.c, vxb.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public cs4(int i) {
        this(i, null);
    }
}
