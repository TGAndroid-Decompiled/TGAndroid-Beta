package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class p43 implements RequestDelegate {
    public final byte a;
    public final r43 b;
    public final o61 c;

    public p43(r43 r43Var, o61 o61Var, byte b) {
        this.a = b;
        this.b = r43Var;
        this.c = o61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final o61 o61Var = this.c;
        final r43 r43Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        o61 o61Var2 = o61Var;
                        r43 r43Var2 = r43Var;
                        switch (b2) {
                            case 0:
                                o61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    r43Var2.S1 = groupcallstreamrtmpurl.url;
                                    r43Var2.T1 = groupcallstreamrtmpurl.key;
                                    r43Var2.U1 = new SpannableStringBuilder(r43Var2.T1);
                                    r43Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                o61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    r43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    r43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    r43Var2.U1 = new SpannableStringBuilder(r43Var2.T1);
                                    r43Var2.V1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        o61 o61Var2 = o61Var;
                        r43 r43Var2 = r43Var;
                        switch (b2) {
                            case 0:
                                o61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    r43Var2.S1 = groupcallstreamrtmpurl.url;
                                    r43Var2.T1 = groupcallstreamrtmpurl.key;
                                    r43Var2.U1 = new SpannableStringBuilder(r43Var2.T1);
                                    r43Var2.V1.O(true);
                                    return;
                                }
                                return;
                            default:
                                o61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    r43Var2.S1 = groupcallstreamrtmpurl2.url;
                                    r43Var2.T1 = groupcallstreamrtmpurl2.key;
                                    r43Var2.U1 = new SpannableStringBuilder(r43Var2.T1);
                                    r43Var2.V1.O(true);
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
