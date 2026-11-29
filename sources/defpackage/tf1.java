package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class tf1 extends n86 {
    public final byte M;
    public final Object N;

    public tf1(byte b, Context context, Object obj) {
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
                Integer num = ((job) this.N).d;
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
                ((ai2) obj).f();
                return;
            case 3:
                job jobVar = (job) obj;
                jobVar.b();
                super.onDraw(canvas);
                jobVar.a();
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
                    charSequence = hm.S2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new kp4(brb.p7, ((uf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    bbc[] bbcVarArr = (bbc[]) charSequence.getSpans(0, charSequence.length(), bbc.class);
                    while (i < bbcVarArr.length) {
                        charSequence.setSpan(new a41(this, (byte) 1), charSequence.getSpanStart(bbcVarArr[i]), charSequence.getSpanEnd(bbcVarArr[i]), 33);
                        charSequence.removeSpan(bbcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                gj1 gj1Var = (gj1) obj;
                if (charSequence != 0) {
                    charSequence = hm.S2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new kp4(brb.p7, gj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    bbc[] bbcVarArr2 = (bbc[]) charSequence.getSpans(0, charSequence.length(), bbc.class);
                    EditTextBoldCursor editTextBoldCursor = gj1Var.y;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = gj1Var.y.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < bbcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(bbcVarArr2[i]), charSequence.getSpanEnd(bbcVarArr2[i]), 33);
                        charSequence.removeSpan(bbcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(uw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public tf1(job jobVar, Context context, k86 k86Var, wqb wqbVar) {
        super(context, k86Var, wqbVar);
        this.M = (byte) 3;
        this.N = jobVar;
    }

    public tf1(UndoView undoView, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
