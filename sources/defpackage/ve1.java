package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class ve1 extends s76 {
    public final byte M;
    public final Object N;

    public ve1(byte b, Context context, Object obj) {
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
                Integer num = ((xnb) this.N).d;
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
                ((bh2) obj).f();
                return;
            case 3:
                xnb xnbVar = (xnb) obj;
                xnbVar.b();
                super.onDraw(canvas);
                xnbVar.a();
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
                        charSequence.setSpan(new fp4(pqb.p7, ((we1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    qac[] qacVarArr = (qac[]) charSequence.getSpans(0, charSequence.length(), qac.class);
                    while (i < qacVarArr.length) {
                        charSequence.setSpan(new b31(this, (byte) 1), charSequence.getSpanStart(qacVarArr[i]), charSequence.getSpanEnd(qacVarArr[i]), 33);
                        charSequence.removeSpan(qacVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                ii1 ii1Var = (ii1) obj;
                if (charSequence != 0) {
                    charSequence = gl.T2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new fp4(pqb.p7, ii1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    qac[] qacVarArr2 = (qac[]) charSequence.getSpans(0, charSequence.length(), qac.class);
                    EditTextBoldCursor editTextBoldCursor = ii1Var.y;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = ii1Var.y.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < qacVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(qacVarArr2[i]), charSequence.getSpanEnd(qacVarArr2[i]), 33);
                        charSequence.removeSpan(qacVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(yv3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public ve1(xnb xnbVar, Context context, p76 p76Var, kqb kqbVar) {
        super(context, p76Var, kqbVar);
        this.M = (byte) 3;
        this.N = xnbVar;
    }

    public ve1(UndoView undoView, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
