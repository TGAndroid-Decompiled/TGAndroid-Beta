package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class uf1 extends ya6 {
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
                Integer num = ((tsb) this.N).d;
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
                tsb tsbVar = (tsb) obj;
                tsbVar.b();
                super.onDraw(canvas);
                tsbVar.a();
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
                    charSequence = pl.U2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new jr4(lvb.p7, ((vf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    ofc[] ofcVarArr = (ofc[]) charSequence.getSpans(0, charSequence.length(), ofc.class);
                    while (i < ofcVarArr.length) {
                        charSequence.setSpan(new z31(this, (byte) 1), charSequence.getSpanStart(ofcVarArr[i]), charSequence.getSpanEnd(ofcVarArr[i]), 33);
                        charSequence.removeSpan(ofcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                hj1 hj1Var = (hj1) obj;
                if (charSequence != 0) {
                    charSequence = pl.U2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new jr4(lvb.p7, hj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    ofc[] ofcVarArr2 = (ofc[]) charSequence.getSpans(0, charSequence.length(), ofc.class);
                    EditTextBoldCursor editTextBoldCursor = hj1Var.y;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = hj1Var.y.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < ofcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(ofcVarArr2[i]), charSequence.getSpanEnd(ofcVarArr2[i]), 33);
                        charSequence.removeSpan(ofcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(ux3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public uf1(tsb tsbVar, Context context, va6 va6Var, hvb hvbVar) {
        super(context, va6Var, hvbVar);
        this.M = (byte) 3;
        this.N = tsbVar;
    }

    public uf1(UndoView undoView, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
