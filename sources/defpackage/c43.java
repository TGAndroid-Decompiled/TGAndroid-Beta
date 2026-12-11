package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class c43 implements RequestDelegate {
    public final byte a;
    public final e43 b;
    public final l61 c;

    public c43(e43 e43Var, l61 l61Var, byte b) {
        this.a = b;
        this.b = e43Var;
        this.c = l61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final l61 l61Var = this.c;
        final e43 e43Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        l61 l61Var2 = l61Var;
                        e43 e43Var2 = e43Var;
                        switch (b2) {
                            case 0:
                                l61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e43Var2.S1 = groupcallstreamrtmpurl.url;
                                    e43Var2.T1 = groupcallstreamrtmpurl.key;
                                    e43Var2.U1 = new SpannableStringBuilder(e43Var2.T1);
                                    e43Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                l61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    e43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    e43Var2.U1 = new SpannableStringBuilder(e43Var2.T1);
                                    e43Var2.V1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        l61 l61Var2 = l61Var;
                        e43 e43Var2 = e43Var;
                        switch (b2) {
                            case 0:
                                l61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e43Var2.S1 = groupcallstreamrtmpurl.url;
                                    e43Var2.T1 = groupcallstreamrtmpurl.key;
                                    e43Var2.U1 = new SpannableStringBuilder(e43Var2.T1);
                                    e43Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                l61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    e43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    e43Var2.U1 = new SpannableStringBuilder(e43Var2.T1);
                                    e43Var2.V1.O(true);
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
