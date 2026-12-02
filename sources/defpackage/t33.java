package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class t33 implements RequestDelegate {
    public final byte a;
    public final v33 b;
    public final a61 c;

    public t33(v33 v33Var, a61 a61Var, byte b) {
        this.a = b;
        this.b = v33Var;
        this.c = a61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a61 a61Var = this.c;
        final v33 v33Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        a61 a61Var2 = a61Var;
                        v33 v33Var2 = v33Var;
                        switch (b2) {
                            case 0:
                                a61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v33Var2.S1 = groupcallstreamrtmpurl.url;
                                    v33Var2.T1 = groupcallstreamrtmpurl.key;
                                    v33Var2.U1 = new SpannableStringBuilder(v33Var2.T1);
                                    v33Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                a61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    v33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    v33Var2.U1 = new SpannableStringBuilder(v33Var2.T1);
                                    v33Var2.V1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        a61 a61Var2 = a61Var;
                        v33 v33Var2 = v33Var;
                        switch (b2) {
                            case 0:
                                a61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v33Var2.S1 = groupcallstreamrtmpurl.url;
                                    v33Var2.T1 = groupcallstreamrtmpurl.key;
                                    v33Var2.U1 = new SpannableStringBuilder(v33Var2.T1);
                                    v33Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                a61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v33Var2.S1 = groupcallstreamrtmpurl2.url;
                                    v33Var2.T1 = groupcallstreamrtmpurl2.key;
                                    v33Var2.U1 = new SpannableStringBuilder(v33Var2.T1);
                                    v33Var2.V1.O(true);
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
