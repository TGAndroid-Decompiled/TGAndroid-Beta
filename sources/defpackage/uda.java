package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class uda extends pw3 {
    public final rm0 F;
    public final int G;
    public final zda H;

    public uda(zda zdaVar, Context context, nwa nwaVar, String str, int i, ayb aybVar, rm0 rm0Var, int i2) {
        super(context, nwaVar, str, true, i, aybVar);
        this.H = zdaVar;
        this.F = rm0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        zda zdaVar = this.H;
        bb7 bb7Var = zdaVar.d2;
        TLRPC.MessageAction messageAction = zdaVar.c2;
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
        CharSequence[] charSequenceArr = {zdaVar.k2.getText()};
        tL_textWithEntities.entities = qy6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        bb7Var.P5();
        zdaVar.b2.e0(bb7Var, true);
        zdaVar.l2.O(true);
        zdaVar.W0(true);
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
