package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m68 implements Runnable {
    public final krd H;
    public final boolean I;
    public final String J;
    public final hy0 K;
    public final z71 a;
    public final z71 b;
    public final TLRPC.TL_urlAuthResultRequest c;
    public final k5c[] d;
    public final jad e;
    public final String[] f;
    public final lod h;
    public final boolean[] n;
    public final boolean[] r;
    public final int[] s;
    public final boolean[] w;
    public final d01 x;
    public final String y;

    public m68(z71 z71Var, z71 z71Var2, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, k5c[] k5cVarArr, jad jadVar, String[] strArr, lod lodVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, d01 d01Var, String str, krd krdVar, boolean z, String str2, hy0 hy0Var) {
        this.a = z71Var;
        this.b = z71Var2;
        this.c = tL_urlAuthResultRequest;
        this.d = k5cVarArr;
        this.e = jadVar;
        this.f = strArr;
        this.h = lodVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = d01Var;
        this.y = str;
        this.H = krdVar;
        this.I = z;
        this.J = str2;
        this.K = hy0Var;
    }

    @Override
    public final void run() {
        final z71 z71Var = this.a;
        if (!z71Var.U && !this.b.U) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = this.c;
            boolean z = tL_urlAuthResultRequest.request_wallet;
            k5c[] k5cVarArr = this.d;
            if (!z || k5cVarArr[0] != null) {
                boolean z2 = true;
                z71Var.setLoading(true);
                final ?? tLMethod = new TLMethod();
                final jad jadVar = this.e;
                if (TLObject.hasFlag(jadVar.flags, 2)) {
                    tLMethod.flags |= 2;
                    tLMethod.peer = jadVar.peer;
                    tLMethod.msg_id = jadVar.msg_id;
                    tLMethod.button_id = jadVar.button_id;
                }
                if (TLObject.hasFlag(jadVar.flags, 4)) {
                    tLMethod.flags |= 4;
                    tLMethod.url = jadVar.url;
                }
                String str = this.f[0];
                if (str != null) {
                    tLMethod.match_code = str;
                }
                lod lodVar = this.h;
                if (lodVar == null || !lodVar.e.h) {
                    z2 = false;
                }
                tLMethod.write_allowed = z2;
                tLMethod.share_phone_number = this.n[0];
                k5c k5cVar = k5cVarArr[0];
                tLMethod.tonconnect_session = k5cVar;
                k5cVarArr[0] = null;
                if (this.r[0]) {
                    if (k5cVar != null) {
                        Arrays.fill(k5cVar.challenge_answer, (byte) 0);
                        return;
                    }
                    return;
                }
                final int[] iArr = this.s;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
                oc ocVar = new oc((byte) 0);
                final boolean[] zArr = this.w;
                final d01 d01Var = this.x;
                final String str2 = this.y;
                final krd krdVar = this.H;
                final boolean z3 = this.I;
                final String str3 = this.J;
                final hy0 hy0Var = this.K;
                connectionsManager.sendRequestTyped(tLMethod, ocVar, new jhe() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        CharSequence Q2;
                        TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        z71.this.setLoading(false);
                        k3d k3dVar = tLMethod;
                        k5c k5cVar2 = k3dVar.tonconnect_session;
                        if (k5cVar2 != null) {
                            Arrays.fill(k5cVar2.challenge_answer, (byte) 0);
                        }
                        zArr[0] = true;
                        d01Var.dismiss();
                        if (tL_error != null) {
                            if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                                x51 a = o68.a();
                                String M0 = qo6.M0(2131753083, null);
                                String str4 = str2;
                                if (TextUtils.isEmpty(str4)) {
                                    Q2 = qo6.M0(2131753084, null);
                                } else {
                                    Q2 = an.Q2(ord.u0(ord.pj, krdVar), qo6.a0(null, null, 2131753085, str4));
                                }
                                a.I(2131624012, M0, Q2).j();
                                return;
                            }
                            o68.a().g0(tL_error, false);
                            return;
                        }
                        o68.b(z3, iArr[0], jadVar, urlAuthResult, str3, tL_urlAuthResultRequest, null, k3dVar.share_phone_number, hy0Var);
                    }
                });
            }
        }
    }
}
