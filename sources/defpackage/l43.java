package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class l43 implements RequestDelegate {
    public final byte a;
    public final n43 b;
    public final l61 c;

    public l43(n43 n43Var, l61 l61Var, byte b) {
        this.a = b;
        this.b = n43Var;
        this.c = l61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final l61 l61Var = this.c;
        final n43 n43Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        l61 l61Var2 = l61Var;
                        n43 n43Var2 = n43Var;
                        switch (b2) {
                            case 0:
                                l61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    n43Var2.S1 = groupcallstreamrtmpurl.url;
                                    n43Var2.T1 = groupcallstreamrtmpurl.key;
                                    n43Var2.U1 = new SpannableStringBuilder(n43Var2.T1);
                                    n43Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                l61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    n43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    n43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    n43Var2.U1 = new SpannableStringBuilder(n43Var2.T1);
                                    n43Var2.V1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        l61 l61Var2 = l61Var;
                        n43 n43Var2 = n43Var;
                        switch (b2) {
                            case 0:
                                l61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    n43Var2.S1 = groupcallstreamrtmpurl.url;
                                    n43Var2.T1 = groupcallstreamrtmpurl.key;
                                    n43Var2.U1 = new SpannableStringBuilder(n43Var2.T1);
                                    n43Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                l61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    n43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    n43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    n43Var2.U1 = new SpannableStringBuilder(n43Var2.T1);
                                    n43Var2.V1.O(true);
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
