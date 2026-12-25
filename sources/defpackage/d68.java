package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_acceptUrlAuth;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
public final class d68 implements Runnable {
    public final z6c H;
    public final boolean I;
    public final String J;
    public final ly0 K;
    public final d81 a;
    public final d81 b;
    public final TLRPC.TL_urlAuthResultRequest c;
    public final TL_wallet.inputTonConnectOauthSession[] d;
    public final TLMethod_messages_requestUrlAuth e;
    public final String[] f;
    public final a4c h;
    public final boolean[] n;
    public final boolean[] r;
    public final int[] s;
    public final boolean[] w;
    public final h01 x;
    public final String y;

    public d68(d81 d81Var, d81 d81Var2, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, String[] strArr, a4c a4cVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, h01 h01Var, String str, z6c z6cVar, boolean z, String str2, ly0 ly0Var) {
        this.a = d81Var;
        this.b = d81Var2;
        this.c = tL_urlAuthResultRequest;
        this.d = inputtonconnectoauthsessionArr;
        this.e = tLMethod_messages_requestUrlAuth;
        this.f = strArr;
        this.h = a4cVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = h01Var;
        this.y = str;
        this.H = z6cVar;
        this.I = z;
        this.J = str2;
        this.K = ly0Var;
    }

    @Override
    public final void run() {
        final d81 d81Var = this.a;
        if (!d81Var.U && !this.b.U) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = this.c;
            boolean z = tL_urlAuthResultRequest.request_wallet;
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = this.d;
            if (!z || inputtonconnectoauthsessionArr[0] != null) {
                boolean z2 = true;
                d81Var.setLoading(true);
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
                a4c a4cVar = this.h;
                if (a4cVar == null || !a4cVar.e.h) {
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
                oc ocVar = new oc((byte) 0);
                final boolean[] zArr = this.w;
                final h01 h01Var = this.x;
                final String str2 = this.y;
                final z6c z6cVar = this.H;
                final boolean z3 = this.I;
                final String str3 = this.J;
                final ly0 ly0Var = this.K;
                connectionsManager.sendRequestTyped(tLMethod_messages_acceptUrlAuth, ocVar, new vwc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        CharSequence P2;
                        TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        d81.this.setLoading(false);
                        TLMethod_messages_acceptUrlAuth tLMethod_messages_acceptUrlAuth2 = tLMethod_messages_acceptUrlAuth;
                        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession2 = tLMethod_messages_acceptUrlAuth2.tonconnect_session;
                        if (inputtonconnectoauthsession2 != null) {
                            Arrays.fill(inputtonconnectoauthsession2.challenge_answer, (byte) 0);
                        }
                        zArr[0] = true;
                        h01Var.dismiss();
                        if (tL_error != null) {
                            if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                                b61 a = f68.a();
                                String M0 = uo6.M0(2131753083, null);
                                String str4 = str2;
                                if (TextUtils.isEmpty(str4)) {
                                    P2 = uo6.M0(2131753084, null);
                                } else {
                                    P2 = cn.P2(d7c.u0(d7c.pj, z6cVar), uo6.a0(null, null, 2131753085, str4));
                                }
                                a.I(2131624012, M0, P2).j();
                                return;
                            }
                            f68.a().g0(tL_error, false);
                            return;
                        }
                        f68.b(z3, iArr[0], tLMethod_messages_requestUrlAuth, urlAuthResult, str3, tL_urlAuthResultRequest, null, tLMethod_messages_acceptUrlAuth2.share_phone_number, ly0Var);
                    }
                });
            }
        }
    }
}
