package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class rla extends cz3 {
    public final hn0 I;
    public final int J;
    public final wla K;

    public rla(wla wlaVar, Context context, l4b l4bVar, String str, int i, f6c f6cVar, hn0 hn0Var, int i2) {
        super(context, l4bVar, str, true, i, f6cVar);
        this.K = wlaVar;
        this.I = hn0Var;
        this.J = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        wla wlaVar = this.K;
        ug7 ug7Var = wlaVar.g2;
        TLRPC.MessageAction messageAction = wlaVar.f2;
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
        CharSequence[] charSequenceArr = {wlaVar.n2.getText()};
        tL_textWithEntities.entities = l47.d0(this.J).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        ug7Var.S5();
        wlaVar.e2.d0(ug7Var, true);
        wlaVar.o2.O(true);
        wlaVar.W0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = cm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - cm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        hn0 hn0Var = this.I;
        hn0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        hn0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cm.M(16.0f), 0, cm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
