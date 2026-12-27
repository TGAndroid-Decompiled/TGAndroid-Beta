package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o63 implements RequestDelegate {
    public final byte a;
    public final q63 b;
    public final z71 c;

    public o63(q63 q63Var, z71 z71Var, byte b) {
        this.a = b;
        this.b = q63Var;
        this.c = z71Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final z71 z71Var = this.c;
        final q63 q63Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        z71 z71Var2 = z71Var;
                        q63 q63Var2 = q63Var;
                        switch (b2) {
                            case 0:
                                z71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof ipc)) {
                                    ipc ipcVar = (ipc) tLObject2;
                                    q63Var2.V1 = ipcVar.url;
                                    q63Var2.W1 = ipcVar.key;
                                    q63Var2.X1 = new SpannableStringBuilder(q63Var2.W1);
                                    q63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                z71Var2.setLoading(false);
                                if (tLObject2 instanceof ipc) {
                                    ipc ipcVar2 = (ipc) tLObject2;
                                    q63Var2.V1 = ipcVar2.url;
                                    q63Var2.W1 = ipcVar2.key;
                                    q63Var2.X1 = new SpannableStringBuilder(q63Var2.W1);
                                    q63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        z71 z71Var2 = z71Var;
                        q63 q63Var2 = q63Var;
                        switch (b2) {
                            case 0:
                                z71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof ipc)) {
                                    ipc ipcVar = (ipc) tLObject2;
                                    q63Var2.V1 = ipcVar.url;
                                    q63Var2.W1 = ipcVar.key;
                                    q63Var2.X1 = new SpannableStringBuilder(q63Var2.W1);
                                    q63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                z71Var2.setLoading(false);
                                if (tLObject2 instanceof ipc) {
                                    ipc ipcVar2 = (ipc) tLObject2;
                                    q63Var2.V1 = ipcVar2.url;
                                    q63Var2.W1 = ipcVar2.key;
                                    q63Var2.X1 = new SpannableStringBuilder(q63Var2.W1);
                                    q63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
