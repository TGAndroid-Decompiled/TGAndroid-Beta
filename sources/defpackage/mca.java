package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class mca extends yv3 {
    public final rm0 F;
    public final int G;
    public final rca H;

    public mca(rca rcaVar, Context context, bva bvaVar, String str, int i, ewb ewbVar, rm0 rm0Var, int i2) {
        super(context, bvaVar, str, true, i, ewbVar);
        this.H = rcaVar;
        this.F = rm0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        rca rcaVar = this.H;
        ca7 ca7Var = rcaVar.d2;
        TLRPC.MessageAction messageAction = rcaVar.c2;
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
        CharSequence[] charSequenceArr = {rcaVar.k2.getText()};
        tL_textWithEntities.entities = rx6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        ca7Var.N5();
        rcaVar.b2.h0(ca7Var, true);
        rcaVar.l2.O(true);
        rcaVar.W0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = am.M(10.0f);
        int measuredWidth = getMeasuredWidth() - am.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        rm0 rm0Var = this.F;
        rm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        rm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(am.M(16.0f), 0, am.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
