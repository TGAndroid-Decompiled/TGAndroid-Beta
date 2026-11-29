package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class n7a extends xu3 {
    public final jm0 F;
    public final int G;
    public final s7a H;

    public n7a(s7a s7aVar, Context context, rpa rpaVar, String str, int i, wqb wqbVar, jm0 jm0Var, int i2) {
        super(context, rpaVar, str, true, i, wqbVar);
        this.H = s7aVar;
        this.F = jm0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        s7a s7aVar = this.H;
        s67 s67Var = s7aVar.h2;
        TLRPC.MessageAction messageAction = s7aVar.g2;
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
        CharSequence[] charSequenceArr = {s7aVar.o2.getText()};
        tL_textWithEntities.entities = iu6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        s67Var.K5();
        s7aVar.f2.j0(s67Var, true);
        s7aVar.p2.O(true);
        s7aVar.c1(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int L = hm.L(10.0f);
        int measuredWidth = getMeasuredWidth() - hm.L(10.0f);
        int measuredHeight = getMeasuredHeight();
        jm0 jm0Var = this.F;
        jm0Var.setBounds(L, 0, measuredWidth, measuredHeight);
        jm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(hm.L(16.0f), 0, hm.L(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
