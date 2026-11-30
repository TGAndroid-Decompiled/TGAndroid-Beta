package defpackage;

import android.content.ClipData;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class n25 implements iz9, fd, zg2, r73, js5, ycc, lc1, OnSuccessListener, OnFailureListener, ha9, qu7, ga9, d94 {
    public final byte a;
    public final Object b;

    public n25(p25 p25Var, h22 h22Var) {
        this.a = (byte) 3;
        this.b = p25Var;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 28:
                ql6 ql6Var = (ql6) obj;
                ql6Var.setScaleX(hl.S1(1.0f, 1.019f, f));
                ql6Var.setScaleY(hl.S1(1.0f, 1.019f, f));
                return;
            default:
                ((lo6) obj).b0();
                return;
        }
    }

    @Override
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final ik6 D0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        h46 h46Var = (h46) this.b;
        os5 I0 = hl.I0(a7dVar, false);
        if (!h46Var.a.equals(I0)) {
            h46Var.a = I0;
            h46Var.requestLayout();
        }
        int childCount = h46Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hlc.b(h46Var.getChildAt(i), a7dVar);
        }
        return a7dVar;
    }

    @Override
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final ik6 Z0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void b() {
        hi5 hi5Var = (hi5) this.b;
        float progress = 1.0f - (hi5Var.w.getProgress() * 0.143f);
        de0 de0Var = hi5Var.a;
        de0Var.setScaleX(progress);
        de0Var.setScaleY(progress);
        hi5Var.invalidate();
    }

    @Override
    public final t73 createDataSource() {
        return ((r73) ((pdd) this.b).b).createDataSource();
    }

    @Override
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).j0(i, view);
    }

    @Override
    public final boolean e(bj4 bj4Var, int i, Bundle bundle) {
        iw2 iw2Var;
        hp hpVar = (hp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ls5) bj4Var.b).g();
                Parcelable parcelable = (Parcelable) ((ls5) bj4Var.b).k();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        ls5 ls5Var = (ls5) bj4Var.b;
        ClipData clipData = new ClipData(ls5Var.getDescription(), new ClipData.Item(ls5Var.e()));
        if (i2 >= 31) {
            iw2Var = new hw2(clipData, 2);
        } else {
            jw2 jw2Var = new jw2();
            jw2Var.b = clipData;
            jw2Var.c = (byte) 2;
            iw2Var = jw2Var;
        }
        iw2Var.c(ls5Var.h());
        iw2Var.setExtras(bundle);
        if (hlc.j(hpVar, iw2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void g() {
        float f;
        pf8 pf8Var = (pf8) this.b;
        TextView textView = pf8Var.o1;
        boolean a = pf8Var.v0.a();
        ImageView imageView = pf8Var.m1;
        imageView.animate().cancel();
        ViewPropertyAnimator animate = imageView.animate();
        float f2 = 0.6f;
        if (a) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        animate.alpha(f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        ViewPropertyAnimator animate2 = textView.animate();
        if (a) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override
    public final long get() {
        return ((pf8) ((h44) this.b).b).getCaptionsVideoPosition();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int Y;
        boolean[] zArr;
        wa6 wa6Var = (wa6) this.b;
        ArrayList arrayList = wa6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            qa6 qa6Var = (qa6) arrayList.get(i);
            int i3 = qa6Var.a;
            int i4 = qa6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && qa6Var.f) {
                    SharedPreferences e1 = ef7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    qia.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((pob) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (oa6.f()) {
                    wa6Var.e = e31.b0(wa6Var).M(new dh0(0.1f, xrb.w0(null, xrb.Y5, false)), xd6.M0(2131748615, null)).j();
                    return;
                } else if (qa6Var.a == 3 && Integer.bitCount(i4) > 1 && (!xd6.a0 ? f < view.getMeasuredWidth() - hl.M(75.0f) : f > hl.M(75.0f)) && (Y = wa6Var.Y(i4)) != -1) {
                    wa6Var.n[Y] = !zArr[Y];
                    wa6Var.c0();
                    wa6Var.b0();
                    return;
                } else {
                    if ((oa6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = oa6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    oa6.i = i2;
                    oa6.k();
                    wa6Var.c0();
                }
            }
            n05.f();
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((i16) this.b).n(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((j16) this.b).a((String) obj);
    }

    @Override
    public final void p(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                re5 re5Var = (re5) obj;
                te5 te5Var = re5Var.J;
                te5Var.t0(re5Var.I);
                if (re5Var.h == null && !re5Var.f.e() && re5Var.b() == 0) {
                    te5Var.s.e(false, true);
                }
                re5Var.f();
                return;
            default:
                kv5 kv5Var = (kv5) obj;
                ov5 ov5Var = kv5Var.n;
                ov5Var.K0(kv5Var.f - 1);
                if (kv5Var.h == null && !kv5Var.e.e() && kv5Var.b() <= 2) {
                    ov5Var.t1.e(false, true);
                }
                kv5Var.f();
                return;
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((ff5) obj).Y(true);
                return;
            case 13:
                ov5 ov5Var = (ov5) obj;
                ik6 ik6Var = ov5Var.Z1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < ik6Var.m(); i3++) {
                    arrayList.add(ef7.s1(ov5Var.a).X1(Long.valueOf(ik6Var.j(i3))));
                }
                ne5 ne5Var = ov5Var.f2;
                if (ne5Var != null) {
                    ne5Var.g(0, arrayList);
                }
                ov5Var.dismiss();
                return;
            case 16:
                ((fd8) obj).run();
                return;
            case 18:
                ((t06) obj).a.Z1.p();
                return;
            case 22:
                String str = LaunchActivity.C1;
                hl.g((StringBuilder) obj);
                return;
            case 25:
                nh6 nh6Var = (nh6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", nh6Var.J);
                bundle.putString("ephone", nh6Var.K);
                bundle.putString("phoneFormated", nh6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = nh6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = nh6Var.N;
                nh6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new fh6(nh6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 26:
                vh6 vh6Var = (vh6) obj;
                vh6Var.E.N1(vh6Var.s, vh6Var.w, vh6Var.x);
                return;
            default:
                ni6 ni6Var = (ni6) obj;
                ak6 ak6Var = ni6Var.H;
                ak6Var.A1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) ak6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new o35(ni6Var, (byte) 7), 10);
                return;
        }
    }

    public n25(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void f(ArrayList arrayList) {
    }

    private final void i(ArrayList arrayList) {
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
