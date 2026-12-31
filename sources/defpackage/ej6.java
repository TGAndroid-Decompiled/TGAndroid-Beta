package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Locale;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ej6 extends iqa {
    public Bundle H;
    public boolean I;
    public GoogleSignInAccount J;
    public int K;
    public int L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public boolean R;
    public int S;
    public final boolean T;
    public final dj6 U;
    public boolean V;
    public final yi6 W;
    public final cj6 a;
    public final yi6 a0;
    public final TextView b;
    public final yi6 b0;
    public final ysa c;
    public boolean c0;
    public final TextView d;
    public final tl6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final ul6 w;
    public final d79 x;
    public boolean y;

    public ej6(defpackage.tl6 r30, android.content.Context r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej6.<init>(tl6, android.content.Context, boolean):void");
    }

    @Override
    public final void g() {
        if (this.L != 0) {
            pm.r(this.b0);
        }
    }

    @Override
    public String getHeaderName() {
        return rf6.M0(2131743032, null);
    }

    @Override
    public final void h(String str) {
        TLMethod<?> tLMethod;
        int i;
        if (!this.I) {
            pm.r(this.a0);
            cj6 cj6Var = this.a;
            cj6Var.e = true;
            vk2[] vk2VarArr = cj6Var.f;
            if (vk2VarArr != null) {
                for (vk2 vk2Var : vk2VarArr) {
                    vk2Var.C(0.0f);
                }
            }
            String code = cj6Var.getCode();
            int length = code.length();
            tl6 tl6Var = this.d0;
            if (length == 0 && this.J == null) {
                if (tl6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    cj6Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                for (vk2 vk2Var2 : cj6Var.f) {
                    vk2Var2.B(1.0f);
                }
                cj6Var.f[0].requestFocus();
                pm.F3(10.0f, cj6Var, new yi6(this, (byte) 1));
                return;
            }
            this.I = true;
            tl6Var.R1(0, true);
            if (tl6Var.J == 3) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.purpose = new ewb((byte) 0);
                ?? tLObject = new TLObject();
                tLObject.code = code;
                tLMethod2.verification = tLObject;
                tLMethod = tLMethod2;
            } else if (this.R) {
                ?? tLMethod3 = new TLMethod();
                ?? tLObject2 = new TLObject();
                tLObject2.phone_number = this.P;
                tLObject2.phone_code_hash = this.Q;
                tLMethod3.purpose = tLObject2;
                ?? tLObject3 = new TLObject();
                tLObject3.code = code;
                tLMethod3.verification = tLObject3;
                tLMethod = tLMethod3;
            } else {
                ?? tLMethod4 = new TLMethod();
                tLMethod4.phone_number = this.P;
                tLMethod4.phone_code_hash = this.Q;
                if (this.J != null) {
                    ?? tLObject4 = new TLObject();
                    tLObject4.token = this.J.b;
                    tLMethod4.email_verification = tLObject4;
                    tLMethod = tLMethod4;
                } else {
                    ?? tLObject5 = new TLObject();
                    tLObject5.code = code;
                    tLMethod4.email_verification = tLObject5;
                    tLMethod = tLMethod4;
                }
            }
            cj6Var.e = true;
            vk2[] vk2VarArr2 = cj6Var.f;
            if (vk2VarArr2 != null) {
                for (vk2 vk2Var3 : vk2VarArr2) {
                    vk2Var3.C(0.0f);
                }
            }
            i = ((e) tl6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vi6(this, code, (byte) 0), 10);
        }
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            pm.i3(new yi6(this, (byte) 8), tl6.G0);
        }
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.H = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailcode_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("emailcode_code", code);
        }
        Bundle bundle2 = this.H;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        vk2[] vk2VarArr;
        if (bundle != null) {
            this.H = bundle;
            this.P = bundle.getString("phoneFormated");
            this.Q = this.H.getString("phoneHash");
            this.M = this.H.getString("phone");
            this.N = this.H.getString("ephone");
            this.R = this.H.getBoolean("setup");
            this.S = this.H.getInt("length");
            this.O = this.H.getString("email");
            this.K = this.H.getInt("resetAvailablePeriod");
            this.L = this.H.getInt("resetPendingDate");
            tl6 tl6Var = this.d0;
            byte b = tl6Var.J;
            int i3 = 8;
            FrameLayout frameLayout = this.h;
            ysa ysaVar = this.c;
            if (b == 3) {
                ysaVar.setText(rf6.a0(null, null, 2131752065, this.O));
                pm.Y3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                ysaVar.setText(rf6.a0(null, null, 2131743031, this.O));
                pm.Y3(frameLayout, false, 1.0f, true, false);
            } else {
                pm.Y3(frameLayout, true, 1.0f, true, false);
                if (this.L == 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                this.n.setVisibility(i);
                if (this.L != 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                this.r.setVisibility(i2);
                if (this.L != 0) {
                    q();
                }
            }
            int i4 = this.S;
            cj6 cj6Var = this.a;
            cj6Var.b(i4, 1);
            for (vk2 vk2Var : cj6Var.f) {
                vk2Var.setShowSoftInputOnFocusCompat(pm.E1());
                vk2Var.addTextChangedListener(new ez4(this, (byte) 8));
                vk2Var.setOnFocusChangeListener(new au0(this, (byte) 6));
            }
            cj6Var.setText("");
            if (!this.R && tl6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i5 = lastIndexOf + 1;
                    obj.c = i5;
                    spannableStringBuilder.setSpan(new rte(obj, 0), indexOf, i5, 0);
                }
                ysaVar.setText(pm.n0(rf6.M0(2131752067, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i3 = 0;
            }
            this.w.setVisibility(i3);
            this.d.setVisibility(i3);
            tl6Var.d2(cj6Var.f[0]);
            cj6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                pm.i3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                pm.i3(this.b0, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.J != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            cj6 cj6Var = this.a;
            vk2[] vk2VarArr = cj6Var.f;
            if (i < vk2VarArr.length) {
                cj6Var.postDelayed(new w03(this, i, (byte) 20), i * 75);
                i++;
            } else {
                cj6Var.postDelayed(new b36(this, runnable, (byte) 28), (vk2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    public final void o() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.M);
        bundle.putString("ephone", this.N);
        bundle.putString("phoneFormated", this.P);
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = this.P;
        tLMethod.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(tLMethod, new xi6(this, bundle, tLMethod, (byte) 0), 10);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void p(boolean z) {
        boolean z2;
        float f;
        pm.W3(this.f, z);
        if (!z && this.d0.J != 3 && !this.T) {
            z2 = true;
        } else {
            z2 = false;
        }
        pm.W3(this.h, z2);
        ul6 ul6Var = this.w;
        if (ul6Var.getVisibility() != 8) {
            if (z) {
                f = 8.0f;
            } else {
                f = 16.0f;
            }
            ul6Var.setLayoutParams(g2i.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, f));
            ul6Var.requestLayout();
        }
    }

    public final void q() {
        String str;
        String a0;
        int currentTimeMillis = (int) (this.L - (System.currentTimeMillis() / 1000));
        int i = this.L;
        ac acVar = this.r;
        if (i > 0 && currentTimeMillis > 0) {
            int i2 = currentTimeMillis / 86400;
            int i3 = currentTimeMillis % 86400;
            int i4 = i3 / 3600;
            int i5 = i3 % 3600;
            int i6 = i5 / 60;
            int i7 = i5 % 60;
            if (i4 >= 16) {
                i2++;
            }
            if (i2 != 0) {
                a0 = rf6.a0(null, null, 2131748340, rf6.G(i2, "Days", new Object[0]));
            } else {
                if (i4 == 0) {
                    str = "";
                } else {
                    str = String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4));
                }
                StringBuilder sb = new StringBuilder(str);
                Locale locale = Locale.ROOT;
                sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
                sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
                a0 = rf6.a0(null, null, 2131748340, sb.toString());
            }
            String a02 = rf6.a0(null, null, 2131748339, a0);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
            int indexOf = a02.indexOf(42);
            int lastIndexOf = a02.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
                valueOf.setSpan(new nq4(ave.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
            }
            acVar.setText(valueOf);
            pm.i3(this.b0, 1000L);
            return;
        }
        acVar.setVisibility(0);
        acVar.setText(rf6.M0(2131748337, null));
        pm.i3(new yi6(this, (byte) 0), 1000L);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(ave.v0(null, ave.A6, false));
        int i = ave.x6;
        this.c.setTextColor(ave.v0(null, i, false));
        int i2 = ave.k6;
        this.d.setTextColor(ave.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(ave.v0(null, i2, false));
        this.n.setTextColor(ave.v0(null, i2, false));
        this.r.setTextColor(ave.v0(null, i, false));
        this.s.setTextColor(ave.v0(null, ave.k7, false));
        this.a.invalidate();
    }
}
