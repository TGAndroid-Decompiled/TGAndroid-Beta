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
public final class bid implements TextWatcher {
    public final byte a;
    public final Object b;

    public bid(Object obj, byte b) {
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
                final cid cidVar = (cid) obj;
                ArrayList arrayList = cidVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = cidVar.O;
                if (runnable != null) {
                    cn.r(runnable);
                    cidVar.O = null;
                }
                if (cidVar.I != 0) {
                    cidVar.getConnectionsManager().cancelRequest(cidVar.I, true);
                    cidVar.I = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim)) {
                    str = trim;
                } else {
                    str = null;
                }
                cidVar.y = str;
                if (str == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str2 = lowerCase;
                    }
                }
                cidVar.H = str2;
                final int i = cidVar.N + 1;
                cidVar.N = i;
                if (!TextUtils.isEmpty(trim) && cidVar.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                cidVar.P = z;
                cidVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                f81 f81Var = cidVar.d0;
                if (f81Var != null) {
                    if (cidVar.y != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    f81Var.setEnabled(z2);
                }
                if (!TextUtils.isEmpty(trim) && cidVar.y == null && cidVar.H == null) {
                    cidVar.q0(trim);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r4;
                            cid cidVar2 = cidVar;
                            switch (b2) {
                                case 0:
                                    cidVar2.n0(i, trim);
                                    return;
                                default:
                                    cidVar2.O = null;
                                    wda wdaVar = cidVar2.x;
                                    int i2 = i;
                                    wdaVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new byc(cidVar2, i2, (byte) 7));
                                    return;
                            }
                        }
                    };
                    cidVar.O = runnable2;
                    cn.h3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    cidVar.a.j3.O(true);
                    final String str3 = cidVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r4;
                                cid cidVar2 = cidVar;
                                switch (b2) {
                                    case 0:
                                        cidVar2.n0(i, str3);
                                        return;
                                    default:
                                        cidVar2.O = null;
                                        wda wdaVar = cidVar2.x;
                                        int i2 = i;
                                        wdaVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new byc(cidVar2, i2, (byte) 7));
                                        return;
                                }
                            }
                        };
                        cidVar.O = runnable3;
                        cn.h3(runnable3, 300L);
                    }
                }
                cidVar.x0(true);
                return;
            case 1:
                jid jidVar = (jid) obj;
                if (jidVar.N && !TextUtils.equals(editable, jidVar.O)) {
                    jidVar.N = false;
                }
                jidVar.z0();
                return;
            case 2:
                wid widVar = (wid) obj;
                if (widVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && widVar.b()) {
                    widVar.setError(false);
                }
                widVar.e();
                widVar.d();
                if (widVar.a.hasFocus()) {
                    widVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = widVar.f;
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
                us7 us7Var = oVar.a1;
                if (us7Var != null) {
                    cn.r(us7Var);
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
                            hy0 webView = oVar.y0[0].getWebView();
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
                        hy0 webView2 = oVar.y0[0].getWebView();
                        webView2.M = new zu(oVar, (byte) 7);
                        webView2.findAllAsync(lowerCase2);
                        oVar.f0();
                        return;
                    }
                    return;
                }
                us7 us7Var2 = new us7(oVar, lowerCase2, i2, (byte) 3);
                oVar.a1 = us7Var2;
                cn.h3(us7Var2, 400L);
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
