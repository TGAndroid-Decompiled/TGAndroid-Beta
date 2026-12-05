package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class oba extends sv3 {
    public final hm0 F;
    public final int G;
    public final tba H;

    public oba(tba tbaVar, Context context, bua buaVar, String str, int i, hvb hvbVar, hm0 hm0Var, int i2) {
        super(context, buaVar, str, true, i, hvbVar);
        this.H = tbaVar;
        this.F = hm0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tba tbaVar = this.H;
        e97 e97Var = tbaVar.d2;
        TLRPC.MessageAction messageAction = tbaVar.c2;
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
        CharSequence[] charSequenceArr = {tbaVar.k2.getText()};
        tL_textWithEntities.entities = sw6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        e97Var.M5();
        tbaVar.b2.i0(e97Var, true);
        tbaVar.l2.O(true);
        tbaVar.W0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = pl.M(10.0f);
        int measuredWidth = getMeasuredWidth() - pl.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        hm0 hm0Var = this.F;
        hm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        hm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(pl.M(16.0f), 0, pl.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
