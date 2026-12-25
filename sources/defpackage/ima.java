package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class ima extends i04 {
    public final ho0 I;
    public final int J;
    public final nma K;

    public ima(nma nmaVar, Context context, j5b j5bVar, String str, int i, z6c z6cVar, ho0 ho0Var, int i2) {
        super(context, j5bVar, str, true, i, z6cVar);
        this.K = nmaVar;
        this.I = ho0Var;
        this.J = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        nma nmaVar = this.K;
        qh7 qh7Var = nmaVar.g2;
        TLRPC.MessageAction messageAction = nmaVar.f2;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ((TLRPC.TL_messageActionStarGift) messageAction).message = tL_textWithEntities;
        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) messageAction;
            tL_messageActionGiftCode.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_messageActionGiftCode.message = tL_textWithEntities;
        } else if (messageAction instanceof TLRPC.TL_messageActionGiftPremium) {
            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium = (TLRPC.TL_messageActionGiftPremium) messageAction;
            tL_messageActionGiftPremium.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_messageActionGiftPremium.message = tL_textWithEntities;
        } else {
            return;
        }
        CharSequence[] charSequenceArr = {nmaVar.n2.getText()};
        tL_textWithEntities.entities = i57.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        qh7Var.Z5();
        nmaVar.e2.c0(qh7Var, true);
        nmaVar.o2.O(true);
        nmaVar.X0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(10.0f);
        int measuredWidth = getMeasuredWidth() - cn.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        ho0 ho0Var = this.I;
        ho0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        ho0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cn.M(16.0f), 0, cn.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
