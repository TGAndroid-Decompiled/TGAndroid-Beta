package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class ina extends k04 {
    public final io0 I;
    public final int J;
    public final nna K;

    public ina(nna nnaVar, Context context, i6b i6bVar, String str, int i, h8c h8cVar, io0 io0Var, int i2) {
        super(context, i6bVar, str, true, i, h8cVar);
        this.K = nnaVar;
        this.I = io0Var;
        this.J = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        nna nnaVar = this.K;
        fi7 fi7Var = nnaVar.g2;
        TLRPC.MessageAction messageAction = nnaVar.f2;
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
        CharSequence[] charSequenceArr = {nnaVar.n2.getText()};
        tL_textWithEntities.entities = x57.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        fi7Var.Z5();
        nnaVar.e2.c0(fi7Var, true);
        nnaVar.o2.O(true);
        nnaVar.X0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(10.0f);
        int measuredWidth = getMeasuredWidth() - cn.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        io0 io0Var = this.I;
        io0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        io0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(cn.M(16.0f), 0, cn.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
