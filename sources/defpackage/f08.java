package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_acceptUrlAuth;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
public final class f08 implements Runnable {
    public final k0c E;
    public final boolean F;
    public final String G;
    public final vw0 H;
    public final l61 a;
    public final l61 b;
    public final TLRPC.TL_urlAuthResultRequest c;
    public final TL_wallet.inputTonConnectOauthSession[] d;
    public final TLMethod_messages_requestUrlAuth e;
    public final String[] f;
    public final kxb h;
    public final boolean[] n;
    public final boolean[] r;
    public final int[] s;
    public final boolean[] w;
    public final ry0 x;
    public final String y;

    public f08(l61 l61Var, l61 l61Var2, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, String[] strArr, kxb kxbVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, ry0 ry0Var, String str, k0c k0cVar, boolean z, String str2, vw0 vw0Var) {
        this.a = l61Var;
        this.b = l61Var2;
        this.c = tL_urlAuthResultRequest;
        this.d = inputtonconnectoauthsessionArr;
        this.e = tLMethod_messages_requestUrlAuth;
        this.f = strArr;
        this.h = kxbVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = ry0Var;
        this.y = str;
        this.E = k0cVar;
        this.F = z;
        this.G = str2;
        this.H = vw0Var;
    }

    @Override
    public final void run() {
        final l61 l61Var = this.a;
        if (!l61Var.R && !this.b.R) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = this.c;
            boolean z = tL_urlAuthResultRequest.request_wallet;
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = this.d;
            if (!z || inputtonconnectoauthsessionArr[0] != null) {
                boolean z2 = true;
                l61Var.setLoading(true);
                final TLMethod_messages_acceptUrlAuth tLMethod_messages_acceptUrlAuth = new TLMethod_messages_acceptUrlAuth();
                final TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = this.e;
                if (TLObject.hasFlag(tLMethod_messages_requestUrlAuth.flags, 2)) {
                    tLMethod_messages_acceptUrlAuth.flags |= 2;
                    tLMethod_messages_acceptUrlAuth.peer = tLMethod_messages_requestUrlAuth.peer;
                    tLMethod_messages_acceptUrlAuth.msg_id = tLMethod_messages_requestUrlAuth.msg_id;
                    tLMethod_messages_acceptUrlAuth.button_id = tLMethod_messages_requestUrlAuth.button_id;
                }
                if (TLObject.hasFlag(tLMethod_messages_requestUrlAuth.flags, 4)) {
                    tLMethod_messages_acceptUrlAuth.flags |= 4;
                    tLMethod_messages_acceptUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
                }
                String str = this.f[0];
                if (str != null) {
                    tLMethod_messages_acceptUrlAuth.match_code = str;
                }
                kxb kxbVar = this.h;
                if (kxbVar == null || !kxbVar.e.h) {
                    z2 = false;
                }
                tLMethod_messages_acceptUrlAuth.write_allowed = z2;
                tLMethod_messages_acceptUrlAuth.share_phone_number = this.n[0];
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                tLMethod_messages_acceptUrlAuth.tonconnect_session = inputtonconnectoauthsession;
                inputtonconnectoauthsessionArr[0] = null;
                if (this.r[0]) {
                    if (inputtonconnectoauthsession != null) {
                        Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                        return;
                    }
                    return;
                }
                final int[] iArr = this.s;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
                tc tcVar = new tc((byte) 0);
                final boolean[] zArr = this.w;
                final ry0 ry0Var = this.x;
                final String str2 = this.y;
                final k0c k0cVar = this.E;
                final boolean z3 = this.F;
                final String str3 = this.G;
                final vw0 vw0Var = this.H;
                connectionsManager.sendRequestTyped(tLMethod_messages_acceptUrlAuth, tcVar, new vpc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        CharSequence P2;
                        TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        l61.this.setLoading(false);
                        TLMethod_messages_acceptUrlAuth tLMethod_messages_acceptUrlAuth2 = tLMethod_messages_acceptUrlAuth;
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession2 = tLMethod_messages_acceptUrlAuth2.tonconnect_session;
                        if (inputtonconnectoauthsession2 != null) {
                            Arrays.fill(inputtonconnectoauthsession2.challenge_answer, (byte) 0);
                        }
                        zArr[0] = true;
                        ry0Var.dismiss();
                        if (tL_error != null) {
                            if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                                j41 a = h08.a();
                                String M0 = wi6.M0(2131753115, null);
                                String str4 = str2;
                                if (TextUtils.isEmpty(str4)) {
                                    P2 = wi6.M0(2131753116, null);
                                } else {
                                    P2 = bm.P2(p0c.u0(p0c.pj, k0cVar), wi6.a0(null, null, 2131753117, str4));
                                }
                                a.I(2131624012, M0, P2).j();
                                return;
                            }
                            h08.a().g0(tL_error, false);
                            return;
                        }
                        h08.b(z3, iArr[0], tLMethod_messages_requestUrlAuth, urlAuthResult, str3, tL_urlAuthResultRequest, null, tLMethod_messages_acceptUrlAuth2.share_phone_number, vw0Var);
                    }
                });
            }
        }
    }
}
