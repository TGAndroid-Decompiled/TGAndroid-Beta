package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class n9a extends wu3 {
    public final ul0 F;
    public final int G;
    public final s9a H;

    public n9a(s9a s9aVar, Context context, sra sraVar, String str, int i, vsb vsbVar, ul0 ul0Var, int i2) {
        super(context, sraVar, str, true, i, vsbVar);
        this.H = s9aVar;
        this.F = ul0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        s9a s9aVar = this.H;
        z77 z77Var = s9aVar.d2;
        TLRPC.MessageAction messageAction = s9aVar.c2;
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
        CharSequence[] charSequenceArr = {s9aVar.k2.getText()};
        tL_textWithEntities.entities = nv6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        z77Var.K5();
        s9aVar.b2.i0(z77Var, true);
        s9aVar.l2.O(true);
        s9aVar.W0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = gl.M(10.0f);
        int measuredWidth = getMeasuredWidth() - gl.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        ul0 ul0Var = this.F;
        ul0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        ul0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(16.0f), 0, gl.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
