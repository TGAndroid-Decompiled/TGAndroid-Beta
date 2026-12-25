package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class sgd implements TextWatcher {
    public final byte a;
    public final Object b;

    public sgd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = this.a;
        String str2 = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                final tgd tgdVar = (tgd) obj;
                ArrayList arrayList = tgdVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = tgdVar.O;
                if (runnable != null) {
                    cn.r(runnable);
                    tgdVar.O = null;
                }
                if (tgdVar.I != 0) {
                    tgdVar.getConnectionsManager().cancelRequest(tgdVar.I, true);
                    tgdVar.I = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim)) {
                    str = trim;
                } else {
                    str = null;
                }
                tgdVar.y = str;
                if (str == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str2 = lowerCase;
                    }
                }
                tgdVar.H = str2;
                final int i = tgdVar.N + 1;
                tgdVar.N = i;
                if (!TextUtils.isEmpty(trim) && tgdVar.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                tgdVar.P = z;
                tgdVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                d81 d81Var = tgdVar.d0;
                if (d81Var != null) {
                    if (tgdVar.y != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d81Var.setEnabled(z2);
                }
                if (!TextUtils.isEmpty(trim) && tgdVar.y == null && tgdVar.H == null) {
                    tgdVar.q0(trim);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r4;
                            tgd tgdVar2 = tgdVar;
                            switch (b2) {
                                case 0:
                                    tgdVar2.n0(i, trim);
                                    return;
                                default:
                                    tgdVar2.O = null;
                                    wca wcaVar = tgdVar2.x;
                                    int i2 = i;
                                    wcaVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new twc(tgdVar2, i2, (byte) 7));
                                    return;
                            }
                        }
                    };
                    tgdVar.O = runnable2;
                    cn.h3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    tgdVar.a.j3.O(true);
                    final String str3 = tgdVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r4;
                                tgd tgdVar2 = tgdVar;
                                switch (b2) {
                                    case 0:
                                        tgdVar2.n0(i, str3);
                                        return;
                                    default:
                                        tgdVar2.O = null;
                                        wca wcaVar = tgdVar2.x;
                                        int i2 = i;
                                        wcaVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new twc(tgdVar2, i2, (byte) 7));
                                        return;
                                }
                            }
                        };
                        tgdVar.O = runnable3;
                        cn.h3(runnable3, 300L);
                    }
                }
                tgdVar.x0(true);
                return;
            case 1:
                ahd ahdVar = (ahd) obj;
                if (ahdVar.N && !TextUtils.equals(editable, ahdVar.O)) {
                    ahdVar.N = false;
                }
                ahdVar.z0();
                return;
            case 2:
                nhd nhdVar = (nhd) obj;
                if (nhdVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && nhdVar.b()) {
                    nhdVar.setError(false);
                }
                nhdVar.e();
                nhdVar.d();
                if (nhdVar.a.hasFocus()) {
                    nhdVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = nhdVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
            default:
                vv vvVar = (vv) obj;
                ImageView imageView = vvVar.N;
                if (editable.length() > 0 && vvVar.a0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                cn.T3(imageView, z3, true);
                String obj2 = editable.toString();
                o oVar = vvVar.F0;
                String lowerCase2 = obj2.toLowerCase();
                gs7 gs7Var = oVar.a1;
                if (gs7Var != null) {
                    cn.r(gs7Var);
                    oVar.a1 = null;
                }
                if (TextUtils.isEmpty(lowerCase2)) {
                    oVar.I.clear();
                    oVar.J = lowerCase2;
                    oVar.y0[0].c.H.clear();
                    oVar.b0(false);
                    boolean e = oVar.y0[0].e();
                    m[] mVarArr = oVar.y0;
                    if (e) {
                        if (mVarArr[0].getWebView() != null) {
                            gy0 webView = oVar.y0[0].getWebView();
                            webView.M = new zu(oVar, (byte) 7);
                            webView.findAllAsync("");
                            oVar.f0();
                        }
                    } else {
                        mVarArr[0].b.n1();
                        oVar.U(0);
                    }
                    oVar.b1 = -1;
                    return;
                }
                int i2 = oVar.b1 + 1;
                oVar.b1 = i2;
                if (oVar.y0[0].e()) {
                    oVar.b0(true);
                    if (oVar.y0[0].getWebView() != null) {
                        gy0 webView2 = oVar.y0[0].getWebView();
                        webView2.M = new zu(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase2);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                gs7 gs7Var2 = new gs7(oVar, lowerCase2, i2, (byte) 3);
                oVar.a1 = gs7Var2;
                cn.h3(gs7Var2, 400L);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }
}
