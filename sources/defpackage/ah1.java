package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class ah1 extends mi6 {
    public final byte P;
    public final Object Q;

    public ah1(byte b, Context context, Object obj) {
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
                Integer num = ((r3c) this.Q).d;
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
                ((gk2) obj).f();
                return;
            case 3:
                r3c r3cVar = (r3c) obj;
                r3cVar.b();
                super.onDraw(canvas);
                r3cVar.a();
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
                    charSequence = cm.V2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new bw4(j6c.j7, ((bh1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    wqc[] wqcVarArr = (wqc[]) charSequence.getSpans(0, charSequence.length(), wqc.class);
                    while (i < wqcVarArr.length) {
                        charSequence.setSpan(new a51(this, (byte) 1), charSequence.getSpanStart(wqcVarArr[i]), charSequence.getSpanEnd(wqcVarArr[i]), 33);
                        charSequence.removeSpan(wqcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                mk1 mk1Var = (mk1) obj;
                if (charSequence != 0) {
                    charSequence = cm.V2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new bw4(j6c.j7, mk1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    wqc[] wqcVarArr2 = (wqc[]) charSequence.getSpans(0, charSequence.length(), wqc.class);
                    EditTextBoldCursor editTextBoldCursor = mk1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = mk1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < wqcVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, str, (byte) 2), charSequence.getSpanStart(wqcVarArr2[i]), charSequence.getSpanEnd(wqcVarArr2[i]), 33);
                        charSequence.removeSpan(wqcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(m14.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public ah1(r3c r3cVar, Context context, ji6 ji6Var, f6c f6cVar) {
        super(context, ji6Var, f6cVar);
        this.P = (byte) 3;
        this.Q = r3cVar;
    }

    public ah1(UndoView undoView, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
