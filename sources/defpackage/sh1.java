package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class sh1 extends pj6 {
    public final byte P;
    public final Object Q;

    public sh1(byte b, Context context, Object obj) {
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
                Integer num = ((xod) this.Q).d;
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
                ((al2) obj).f();
                return;
            case 3:
                xod xodVar = (xod) obj;
                xodVar.b();
                super.onDraw(canvas);
                xodVar.a();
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
                    charSequence = an.X2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new zw4(ord.j7, ((th1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    ice[] iceVarArr = (ice[]) charSequence.getSpans(0, charSequence.length(), ice.class);
                    while (i < iceVarArr.length) {
                        charSequence.setSpan(new u51(this, (byte) 1), charSequence.getSpanStart(iceVarArr[i]), charSequence.getSpanEnd(iceVarArr[i]), 33);
                        charSequence.removeSpan(iceVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                fl1 fl1Var = (fl1) obj;
                if (charSequence != 0) {
                    charSequence = an.X2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new zw4(ord.j7, fl1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    ice[] iceVarArr2 = (ice[]) charSequence.getSpans(0, charSequence.length(), ice.class);
                    EditTextBoldCursor editTextBoldCursor = fl1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = fl1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < iceVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, str, (byte) 2), charSequence.getSpanStart(iceVarArr2[i]), charSequence.getSpanEnd(iceVarArr2[i]), 33);
                        charSequence.removeSpan(iceVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(p24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public sh1(xod xodVar, Context context, mj6 mj6Var, krd krdVar) {
        super(context, mj6Var, krdVar);
        this.P = (byte) 3;
        this.Q = xodVar;
    }

    public sh1(UndoView undoView, Context context, krd krdVar) {
        super(context, krdVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
