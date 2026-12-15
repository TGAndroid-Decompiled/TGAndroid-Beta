package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class gg1 extends fd6 {
    public final byte M;
    public final Object N;

    public gg1(byte b, Context context, Object obj) {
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
                Integer num = ((mvb) this.N).d;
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
                ((dj2) obj).f();
                return;
            case 3:
                mvb mvbVar = (mvb) obj;
                mvbVar.b();
                super.onDraw(canvas);
                mvbVar.a();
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
                        charSequence.setSpan(new es4(cyb.j7, ((hg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    dic[] dicVarArr = (dic[]) charSequence.getSpans(0, charSequence.length(), dic.class);
                    while (i < dicVarArr.length) {
                        charSequence.setSpan(new j41(this, (byte) 1), charSequence.getSpanStart(dicVarArr[i]), charSequence.getSpanEnd(dicVarArr[i]), 33);
                        charSequence.removeSpan(dicVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                sj1 sj1Var = (sj1) obj;
                if (charSequence != 0) {
                    charSequence = bm.V2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new es4(cyb.j7, sj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    dic[] dicVarArr2 = (dic[]) charSequence.getSpans(0, charSequence.length(), dic.class);
                    EditTextBoldCursor editTextBoldCursor = sj1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = sj1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < dicVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(dicVarArr2[i]), charSequence.getSpanEnd(dicVarArr2[i]), 33);
                        charSequence.removeSpan(dicVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(qy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public gg1(mvb mvbVar, Context context, cd6 cd6Var, yxb yxbVar) {
        super(context, cd6Var, yxbVar);
        this.M = (byte) 3;
        this.N = mvbVar;
    }

    public gg1(UndoView undoView, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
