package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class a33 implements RequestDelegate {
    public final byte a;
    public final c33 b;
    public final o51 c;

    public a33(c33 c33Var, o51 o51Var, byte b) {
        this.a = b;
        this.b = c33Var;
        this.c = o51Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final o51 o51Var = this.c;
        final c33 c33Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        o51 o51Var2 = o51Var;
                        c33 c33Var2 = c33Var;
                        switch (b2) {
                            case 0:
                                o51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    c33Var2.S1 = groupcallstreamrtmpurl.url;
                                    c33Var2.T1 = groupcallstreamrtmpurl.key;
                                    c33Var2.U1 = new SpannableStringBuilder(c33Var2.T1);
                                    c33Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                o51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    c33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    c33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    c33Var2.U1 = new SpannableStringBuilder(c33Var2.T1);
                                    c33Var2.V1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        o51 o51Var2 = o51Var;
                        c33 c33Var2 = c33Var;
                        switch (b2) {
                            case 0:
                                o51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    c33Var2.S1 = groupcallstreamrtmpurl.url;
                                    c33Var2.T1 = groupcallstreamrtmpurl.key;
                                    c33Var2.U1 = new SpannableStringBuilder(c33Var2.T1);
                                    c33Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                o51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    c33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    c33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    c33Var2.U1 = new SpannableStringBuilder(c33Var2.T1);
                                    c33Var2.V1.O(true);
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
