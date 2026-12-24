package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_aicompose_getToneExample;
public final class a0 implements View.OnClickListener {
    public final byte a;
    public final e0 b;

    public a0(e0 e0Var, byte b) {
        this.a = b;
        this.b = e0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e0 e0Var = this.b;
        switch (b) {
            case 0:
                e0Var.dismiss();
                return;
            default:
                TL_aicompose.AiComposeTone aiComposeTone = e0Var.R1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    int i = e0Var.b2 + 1;
                    e0Var.b2 = i;
                    TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = e0Var.c2;
                    if (i >= aicomposetoneexampleArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (aicomposetoneexampleArr[i] == null) {
                        TLMethod_aicompose_getToneExample tLMethod_aicompose_getToneExample = new TLMethod_aicompose_getToneExample();
                        tLMethod_aicompose_getToneExample.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        tLMethod_aicompose_getToneExample.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(tLMethod_aicompose_getToneExample, new oc((byte) 0), new c0(e0Var, i, (byte) 0));
                    }
                    e0Var.a2.O(true);
                    return;
                }
                return;
        }
    }
}
