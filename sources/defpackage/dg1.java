package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class dg1 extends ud6 {
    public final byte M;
    public final Object N;

    public dg1(byte b, Context context, Object obj) {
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
                Integer num = ((wxb) this.N).d;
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
                wxb wxbVar = (wxb) obj;
                wxbVar.b();
                super.onDraw(canvas);
                wxbVar.a();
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
                    charSequence = bm.W2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new fs4(p0c.j7, ((eg1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    vkc[] vkcVarArr = (vkc[]) charSequence.getSpans(0, charSequence.length(), vkc.class);
                    while (i < vkcVarArr.length) {
                        charSequence.setSpan(new g41(this, (byte) 1), charSequence.getSpanStart(vkcVarArr[i]), charSequence.getSpanEnd(vkcVarArr[i]), 33);
                        charSequence.removeSpan(vkcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                pj1 pj1Var = (pj1) obj;
                if (charSequence != 0) {
                    charSequence = bm.W2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new fs4(p0c.j7, pj1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    vkc[] vkcVarArr2 = (vkc[]) charSequence.getSpans(0, charSequence.length(), vkc.class);
                    EditTextBoldCursor editTextBoldCursor = pj1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = pj1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < vkcVarArr2.length) {
                        charSequence.setSpan(new r1((Object) this, str, (byte) 2), charSequence.getSpanStart(vkcVarArr2[i]), charSequence.getSpanEnd(vkcVarArr2[i]), 33);
                        charSequence.removeSpan(vkcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(sy3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public dg1(wxb wxbVar, Context context, rd6 rd6Var, k0c k0cVar) {
        super(context, rd6Var, k0cVar);
        this.M = (byte) 3;
        this.N = wxbVar;
    }

    public dg1(UndoView undoView, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.M = (byte) 4;
        this.N = undoView;
    }
}
