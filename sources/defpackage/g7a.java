package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class g7a extends yt3 {
    public final jl0 F;
    public final int G;
    public final l7a H;

    public g7a(l7a l7aVar, Context context, jpa jpaVar, String str, int i, kqb kqbVar, jl0 jl0Var, int i2) {
        super(context, jpaVar, str, true, i, kqbVar);
        this.H = l7aVar;
        this.F = jl0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        l7a l7aVar = this.H;
        y57 y57Var = l7aVar.h2;
        TLRPC.MessageAction messageAction = l7aVar.g2;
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
        CharSequence[] charSequenceArr = {l7aVar.o2.getText()};
        tL_textWithEntities.entities = ot6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        y57Var.K5();
        l7aVar.f2.i0(y57Var, true);
        l7aVar.p2.O(true);
        l7aVar.c1(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = gl.M(10.0f);
        int measuredWidth = getMeasuredWidth() - gl.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        jl0 jl0Var = this.F;
        jl0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        jl0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(16.0f), 0, gl.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
