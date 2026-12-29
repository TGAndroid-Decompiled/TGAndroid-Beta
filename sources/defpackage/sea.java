package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class sea extends ex3 {
    public final in0 I;
    public final int J;
    public final xea K;

    public sea(xea xeaVar, Context context, uwa uwaVar, String str, int i, ule uleVar, in0 in0Var, int i2) {
        super(context, uwaVar, str, true, i, uleVar);
        this.K = xeaVar;
        this.I = in0Var;
        this.J = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xea xeaVar = this.K;
        dc7 dc7Var = xeaVar.g2;
        aec aecVar = xeaVar.f2;
        if (aecVar instanceof ugc) {
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ((ugc) aecVar).message = tL_textWithEntities;
        } else if (aecVar instanceof efc) {
            efc efcVar = (efc) aecVar;
            efcVar.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            efcVar.message = tL_textWithEntities;
        } else if (aecVar instanceof ffc) {
            ffc ffcVar = (ffc) aecVar;
            ffcVar.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ffcVar.message = tL_textWithEntities;
        } else {
            return;
        }
        CharSequence[] charSequenceArr = {xeaVar.n2.getText()};
        tL_textWithEntities.entities = zz6.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        dc7Var.b6();
        xeaVar.e2.e0(dc7Var, true);
        xeaVar.o2.O(true);
        xeaVar.X0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = nm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - nm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        in0 in0Var = this.I;
        in0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        in0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(nm.M(16.0f), 0, nm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
