package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class e2f implements TextWatcher {
    public final byte a;
    public final Object b;

    public e2f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int b;
        sc8 sc8Var;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        byte b2 = this.a;
        String str2 = null;
        boolean z4 = false;
        Object obj = this.b;
        switch (b2) {
            case 0:
                pta ptaVar = ((TwoStepVerificationActivity) obj).c;
                if (editable.length() > 0) {
                    z4 = true;
                }
                ptaVar.a(z4, true);
                return;
            case 1:
                j7f j7fVar = (j7f) obj;
                String obj2 = j7fVar.O.getText().toString();
                k7f k7fVar = j7fVar.P;
                if (k7fVar.m1.getAdapter() == null) {
                    b = 0;
                } else {
                    b = k7fVar.m1.getAdapter().b();
                }
                k7fVar.C0(obj2);
                if (TextUtils.isEmpty(obj2) && (sc8Var = k7fVar.m1) != null) {
                    of9 adapter = sc8Var.getAdapter();
                    jf9 jf9Var = k7fVar.o1;
                    if (adapter != jf9Var) {
                        sc8 sc8Var2 = k7fVar.m1;
                        sc8Var2.a2 = false;
                        sc8Var2.b2 = false;
                        sc8Var2.setAdapter(jf9Var);
                        sc8 sc8Var3 = k7fVar.m1;
                        sc8Var3.a2 = true;
                        sc8Var3.b2 = false;
                        if (b == 0) {
                            k7fVar.F0(0);
                        }
                    }
                }
                k7fVar.t1.setVisibility(0);
                return;
            case 2:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (usersSelectActivity.c.length() != 0) {
                    o7f o7fVar = usersSelectActivity.h;
                    boolean z5 = o7fVar.n;
                    if (!z5) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z5) {
                            o7fVar.n = true;
                            o7fVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(ki6.M0(2131747736, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.R = false;
                usersSelectActivity.Q = false;
                o7f o7fVar2 = usersSelectActivity.h;
                if (o7fVar2.n) {
                    o7fVar2.n = false;
                    o7fVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(ki6.M0(2131747792, null));
                return;
            case 3:
                ykf ykfVar = (ykf) obj;
                ykfVar.n = editable.toString();
                nkf nkfVar = ykfVar.R;
                if (nkfVar != null) {
                    nkfVar.invalidate();
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                ((nrf) obj).K0();
                return;
            case 6:
                final wrf wrfVar = (wrf) obj;
                ArrayList arrayList = wrfVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = wrfVar.O;
                if (runnable != null) {
                    nm.r(runnable);
                    wrfVar.O = null;
                }
                if (wrfVar.I != 0) {
                    wrfVar.getConnectionsManager().cancelRequest(wrfVar.I, true);
                    wrfVar.I = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim)) {
                    str = trim;
                } else {
                    str = null;
                }
                wrfVar.y = str;
                if (str == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str2 = lowerCase;
                    }
                }
                wrfVar.H = str2;
                final int i = wrfVar.N + 1;
                wrfVar.N = i;
                if (!TextUtils.isEmpty(trim) && wrfVar.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                wrfVar.P = z;
                wrfVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                v61 v61Var = wrfVar.d0;
                if (v61Var != null) {
                    if (wrfVar.y != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v61Var.setEnabled(z2);
                }
                if (!TextUtils.isEmpty(trim) && wrfVar.y == null && wrfVar.H == null) {
                    wrfVar.r0(trim);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            wrf wrfVar2 = wrfVar;
                            switch (b3) {
                                case 0:
                                    wrfVar2.o0(i, trim);
                                    return;
                                default:
                                    wrfVar2.O = null;
                                    v3a v3aVar = wrfVar2.x;
                                    int i2 = i;
                                    v3aVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new u7f(wrfVar2, i2, (byte) 7));
                                    return;
                            }
                        }
                    };
                    wrfVar.O = runnable2;
                    nm.i3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    wrfVar.a.j3.O(true);
                    final String str3 = wrfVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                wrf wrfVar2 = wrfVar;
                                switch (b3) {
                                    case 0:
                                        wrfVar2.o0(i, str3);
                                        return;
                                    default:
                                        wrfVar2.O = null;
                                        v3a v3aVar = wrfVar2.x;
                                        int i2 = i;
                                        v3aVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new u7f(wrfVar2, i2, (byte) 7));
                                        return;
                                }
                            }
                        };
                        wrfVar.O = runnable3;
                        nm.i3(runnable3, 300L);
                    }
                }
                wrfVar.x0(true);
                return;
            case 7:
                dsf dsfVar = (dsf) obj;
                if (dsfVar.N && !TextUtils.equals(editable, dsfVar.O)) {
                    dsfVar.N = false;
                }
                dsfVar.z0();
                return;
            case 8:
                psf psfVar = (psf) obj;
                if (psfVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && psfVar.b()) {
                    psfVar.setError(false);
                }
                psfVar.e();
                psfVar.d();
                if (psfVar.a.hasFocus()) {
                    psfVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = psfVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
            default:
                fv fvVar = (fv) obj;
                ImageView imageView = fvVar.N;
                if (editable.length() > 0 && fvVar.a0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                nm.U3(imageView, z3, true);
                String obj3 = editable.toString();
                l lVar = fvVar.F0;
                String lowerCase2 = obj3.toLowerCase();
                ll7 ll7Var = lVar.a1;
                if (ll7Var != null) {
                    nm.r(ll7Var);
                    lVar.a1 = null;
                }
                if (TextUtils.isEmpty(lowerCase2)) {
                    lVar.I.clear();
                    lVar.J = lowerCase2;
                    lVar.y0[0].c.H.clear();
                    lVar.b0(false);
                    boolean e = lVar.y0[0].e();
                    k[] kVarArr = lVar.y0;
                    if (e) {
                        if (kVarArr[0].getWebView() != null) {
                            cx0 webView = lVar.y0[0].getWebView();
                            webView.M = new ju(lVar, (byte) 7);
                            webView.findAllAsync("");
                            lVar.f0();
                        }
                    } else {
                        kVarArr[0].b.n1();
                        lVar.U(0);
                    }
                    lVar.b1 = -1;
                    return;
                }
                int i2 = lVar.b1 + 1;
                lVar.b1 = i2;
                if (lVar.y0[0].e()) {
                    lVar.b0(true);
                    if (lVar.y0[0].getWebView() != null) {
                        cx0 webView2 = lVar.y0[0].getWebView();
                        webView2.M = new ju(lVar, (byte) 7);
                        webView2.findAllAsync(lowerCase2);
                        lVar.f0();
                        return;
                    }
                    return;
                }
                ll7 ll7Var2 = new ll7(lVar, lowerCase2, i2, (byte) 3);
                lVar.a1 = ll7Var2;
                nm.i3(ll7Var2, 400L);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return;
            case 4:
                ((omf) this.b).a(charSequence.toString());
                return;
            case 5:
            case 6:
            case 7:
            case 8:
            default:
                return;
        }
    }

    private final void a(Editable editable) {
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

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }
}
