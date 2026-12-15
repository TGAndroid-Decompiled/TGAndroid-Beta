package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class tda extends ow3 {
    public final rm0 F;
    public final int G;
    public final yda H;

    public tda(yda ydaVar, Context context, mwa mwaVar, String str, int i, yxb yxbVar, rm0 rm0Var, int i2) {
        super(context, mwaVar, str, true, i, yxbVar);
        this.H = ydaVar;
        this.F = rm0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        yda ydaVar = this.H;
        ab7 ab7Var = ydaVar.d2;
        TLRPC.MessageAction messageAction = ydaVar.c2;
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
        CharSequence[] charSequenceArr = {ydaVar.k2.getText()};
        tL_textWithEntities.entities = py6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        ab7Var.P5();
        ydaVar.b2.e0(ab7Var, true);
        ydaVar.l2.O(true);
        ydaVar.W0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - bm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        rm0 rm0Var = this.F;
        rm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        rm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(16.0f), 0, bm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
