package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class u33 implements RequestDelegate {
    public final byte a;
    public final w33 b;
    public final b61 c;

    public u33(w33 w33Var, b61 b61Var, byte b) {
        this.a = b;
        this.b = w33Var;
        this.c = b61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final b61 b61Var = this.c;
        final w33 w33Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        b61 b61Var2 = b61Var;
                        w33 w33Var2 = w33Var;
                        switch (b2) {
                            case 0:
                                b61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w33Var2.S1 = groupcallstreamrtmpurl.url;
                                    w33Var2.T1 = groupcallstreamrtmpurl.key;
                                    w33Var2.U1 = new SpannableStringBuilder(w33Var2.T1);
                                    w33Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                b61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    w33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    w33Var2.U1 = new SpannableStringBuilder(w33Var2.T1);
                                    w33Var2.V1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        b61 b61Var2 = b61Var;
                        w33 w33Var2 = w33Var;
                        switch (b2) {
                            case 0:
                                b61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w33Var2.S1 = groupcallstreamrtmpurl.url;
                                    w33Var2.T1 = groupcallstreamrtmpurl.key;
                                    w33Var2.U1 = new SpannableStringBuilder(w33Var2.T1);
                                    w33Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                b61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    w33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    w33Var2.U1 = new SpannableStringBuilder(w33Var2.T1);
                                    w33Var2.V1.O(true);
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
