package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class uf1 extends ma6 {
    public final byte M;
    public final Object N;

    public uf1(byte b, Context context, Object obj) {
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
                Integer num = ((frb) this.N).d;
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
                ((ii2) obj).f();
                return;
            case 3:
                frb frbVar = (frb) obj;
                frbVar.b();
                super.onDraw(canvas);
                frbVar.a();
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
                    charSequence = ol.T2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new zq4(wtb.p7, ((vf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    ydc[] ydcVarArr = (ydc[]) charSequence.getSpans(0, charSequence.length(), ydc.class);
                    while (i < ydcVarArr.length) {
                        charSequence.setSpan(new y31(this, (byte) 1), charSequence.getSpanStart(ydcVarArr[i]), charSequence.getSpanEnd(ydcVarArr[i]), 33);
                        charSequence.removeSpan(ydcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                hj1 hj1Var = (hj1) obj;
                if (charSequence != 0) {
                    charSequence = ol.T2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new zq4(wtb.p7, hj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    ydc[] ydcVarArr2 = (ydc[]) charSequence.getSpans(0, charSequence.length(), ydc.class);
                    EditTextBoldCursor editTextBoldCursor = hj1Var.y;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = hj1Var.y.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < ydcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(ydcVarArr2[i]), charSequence.getSpanEnd(ydcVarArr2[i]), 33);
                        charSequence.removeSpan(ydcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(sx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public uf1(frb frbVar, Context context, ja6 ja6Var, rtb rtbVar) {
        super(context, ja6Var, rtbVar);
        this.M = (byte) 3;
        this.N = frbVar;
    }

    public uf1(UndoView undoView, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
