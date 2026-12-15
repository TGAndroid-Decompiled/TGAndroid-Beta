package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class gg1 extends gd6 {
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
                Integer num = ((ovb) this.N).d;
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
                ovb ovbVar = (ovb) obj;
                ovbVar.b();
                super.onDraw(canvas);
                ovbVar.a();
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
                        charSequence.setSpan(new fs4(eyb.j7, ((hg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    fic[] ficVarArr = (fic[]) charSequence.getSpans(0, charSequence.length(), fic.class);
                    while (i < ficVarArr.length) {
                        charSequence.setSpan(new j41(this, (byte) 1), charSequence.getSpanStart(ficVarArr[i]), charSequence.getSpanEnd(ficVarArr[i]), 33);
                        charSequence.removeSpan(ficVarArr[i]);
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
                        charSequence.setSpan(new fs4(eyb.j7, sj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    fic[] ficVarArr2 = (fic[]) charSequence.getSpans(0, charSequence.length(), fic.class);
                    EditTextBoldCursor editTextBoldCursor = sj1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = sj1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < ficVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(ficVarArr2[i]), charSequence.getSpanEnd(ficVarArr2[i]), 33);
                        charSequence.removeSpan(ficVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(ry3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public gg1(ovb ovbVar, Context context, dd6 dd6Var, ayb aybVar) {
        super(context, dd6Var, aybVar);
        this.M = (byte) 3;
        this.N = ovbVar;
    }

    public gg1(UndoView undoView, Context context, ayb aybVar) {
        super(context, aybVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
