package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class ag1 extends db6 {
    public final byte M;
    public final Object N;

    public ag1(byte b, Context context, Object obj) {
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
                Integer num = ((atb) this.N).d;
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
                ((ni2) obj).f();
                return;
            case 3:
                atb atbVar = (atb) obj;
                atbVar.b();
                super.onDraw(canvas);
                atbVar.a();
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
                    charSequence = ul.U2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new lr4(svb.p7, ((bg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    vfc[] vfcVarArr = (vfc[]) charSequence.getSpans(0, charSequence.length(), vfc.class);
                    while (i < vfcVarArr.length) {
                        charSequence.setSpan(new e41(this, (byte) 1), charSequence.getSpanStart(vfcVarArr[i]), charSequence.getSpanEnd(vfcVarArr[i]), 33);
                        charSequence.removeSpan(vfcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                nj1 nj1Var = (nj1) obj;
                if (charSequence != 0) {
                    charSequence = ul.U2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new lr4(svb.p7, nj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    vfc[] vfcVarArr2 = (vfc[]) charSequence.getSpans(0, charSequence.length(), vfc.class);
                    EditTextBoldCursor editTextBoldCursor = nj1Var.y;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = nj1Var.y.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < vfcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(vfcVarArr2[i]), charSequence.getSpanEnd(vfcVarArr2[i]), 33);
                        charSequence.removeSpan(vfcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(yx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public ag1(atb atbVar, Context context, ab6 ab6Var, nvb nvbVar) {
        super(context, ab6Var, nvbVar);
        this.M = (byte) 3;
        this.N = atbVar;
    }

    public ag1(UndoView undoView, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
