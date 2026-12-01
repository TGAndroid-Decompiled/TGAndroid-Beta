package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class hf1 extends t96 {
    public final byte M;
    public final Object N;

    public hf1(byte b, Context context, Object obj) {
        super(context, null);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final int a() {
        switch (this.M) {
            case 4:
                return ((UndoView) this.N).a;
            default:
                return super.a();
        }
    }

    @Override
    public final int c() {
        switch (this.M) {
            case 3:
                Integer num = ((iqb) this.N).d;
                if (num != null) {
                    return num.intValue();
                }
                return super.c();
            default:
                return super.c();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((vh2) obj).f();
                return;
            case 3:
                iqb iqbVar = (iqb) obj;
                iqbVar.b();
                super.onDraw(canvas);
                iqbVar.a();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String str;
        byte b = this.M;
        Object obj = this.N;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = gl.T2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new gq4(zsb.p7, ((if1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    zcc[] zccVarArr = (zcc[]) charSequence.getSpans(0, charSequence.length(), zcc.class);
                    while (i < zccVarArr.length) {
                        charSequence.setSpan(new m31(this, (byte) 1), charSequence.getSpanStart(zccVarArr[i]), charSequence.getSpanEnd(zccVarArr[i]), 33);
                        charSequence.removeSpan(zccVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                ui1 ui1Var = (ui1) obj;
                if (charSequence != 0) {
                    charSequence = gl.T2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new gq4(zsb.p7, ui1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    zcc[] zccVarArr2 = (zcc[]) charSequence.getSpans(0, charSequence.length(), zcc.class);
                    EditTextBoldCursor editTextBoldCursor = ui1Var.y;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = ui1Var.y.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < zccVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(zccVarArr2[i]), charSequence.getSpanEnd(zccVarArr2[i]), 33);
                        charSequence.removeSpan(zccVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(yw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public hf1(iqb iqbVar, Context context, q96 q96Var, vsb vsbVar) {
        super(context, q96Var, vsbVar);
        this.M = (byte) 3;
        this.N = iqbVar;
    }

    public hf1(UndoView undoView, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
