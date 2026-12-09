package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class tca extends aw3 {
    public final qm0 F;
    public final int G;
    public final yca H;

    public tca(yca ycaVar, Context context, hva hvaVar, String str, int i, iwb iwbVar, qm0 qm0Var, int i2) {
        super(context, hvaVar, str, true, i, iwbVar);
        this.H = ycaVar;
        this.F = qm0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        yca ycaVar = this.H;
        pa7 pa7Var = ycaVar.d2;
        TLRPC.MessageAction messageAction = ycaVar.c2;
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
        CharSequence[] charSequenceArr = {ycaVar.k2.getText()};
        tL_textWithEntities.entities = dy6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        pa7Var.M5();
        ycaVar.b2.h0(pa7Var, true);
        ycaVar.l2.O(true);
        ycaVar.W0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - bm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        qm0 qm0Var = this.F;
        qm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        qm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(16.0f), 0, bm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
