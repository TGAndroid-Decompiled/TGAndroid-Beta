package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class lg1 extends od6 {
    public final byte P;
    public final Object Q;

    public lg1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((fje) this.Q).d;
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
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((oi2) obj).f();
                return;
            case 3:
                fje fjeVar = (fje) obj;
                fjeVar.b();
                super.onDraw(canvas);
                fjeVar.a();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String str;
        byte b = this.P;
        Object obj = this.Q;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = nm.X2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new bt4(yle.j7, ((mg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    s6f[] s6fVarArr = (s6f[]) charSequence.getSpans(0, charSequence.length(), s6f.class);
                    while (i < s6fVarArr.length) {
                        charSequence.setSpan(new s41(this, (byte) 1), charSequence.getSpanStart(s6fVarArr[i]), charSequence.getSpanEnd(s6fVarArr[i]), 33);
                        charSequence.removeSpan(s6fVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                vj1 vj1Var = (vj1) obj;
                if (charSequence != 0) {
                    charSequence = nm.X2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new bt4(yle.j7, vj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    s6f[] s6fVarArr2 = (s6f[]) charSequence.getSpans(0, charSequence.length(), s6f.class);
                    EditTextBoldCursor editTextBoldCursor = vj1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = vj1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < s6fVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, str, (byte) 2), charSequence.getSpanStart(s6fVarArr2[i]), charSequence.getSpanEnd(s6fVarArr2[i]), 33);
                        charSequence.removeSpan(s6fVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(oz3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public lg1(fje fjeVar, Context context, ld6 ld6Var, ule uleVar) {
        super(context, ld6Var, uleVar);
        this.P = (byte) 3;
        this.Q = fjeVar;
    }

    public lg1(UndoView undoView, Context context, ule uleVar) {
        super(context, uleVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
