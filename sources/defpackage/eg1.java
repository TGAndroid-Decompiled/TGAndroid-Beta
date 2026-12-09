package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class eg1 extends ic6 {
    public final byte M;
    public final Object N;

    public eg1(byte b, Context context, Object obj) {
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
                Integer num = ((wtb) this.N).d;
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
                ((ri2) obj).f();
                return;
            case 3:
                wtb wtbVar = (wtb) obj;
                wtbVar.b();
                super.onDraw(canvas);
                wtbVar.a();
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
                    charSequence = bm.V2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new rr4(nwb.p7, ((fg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    pgc[] pgcVarArr = (pgc[]) charSequence.getSpans(0, charSequence.length(), pgc.class);
                    while (i < pgcVarArr.length) {
                        charSequence.setSpan(new j41(this, (byte) 1), charSequence.getSpanStart(pgcVarArr[i]), charSequence.getSpanEnd(pgcVarArr[i]), 33);
                        charSequence.removeSpan(pgcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                rj1 rj1Var = (rj1) obj;
                if (charSequence != 0) {
                    charSequence = bm.V2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new rr4(nwb.p7, rj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    pgc[] pgcVarArr2 = (pgc[]) charSequence.getSpans(0, charSequence.length(), pgc.class);
                    EditTextBoldCursor editTextBoldCursor = rj1Var.y;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = rj1Var.y.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < pgcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(pgcVarArr2[i]), charSequence.getSpanEnd(pgcVarArr2[i]), 33);
                        charSequence.removeSpan(pgcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(dy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public eg1(wtb wtbVar, Context context, fc6 fc6Var, iwb iwbVar) {
        super(context, fc6Var, iwbVar);
        this.M = (byte) 3;
        this.N = wtbVar;
    }

    public eg1(UndoView undoView, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
