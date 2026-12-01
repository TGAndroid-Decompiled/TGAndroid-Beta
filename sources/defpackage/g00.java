package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.RectF;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class g00 implements t57 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public Object n;
    public Object r;
    public Object s;
    public Object w;

    public g00(Context context, m0 m0Var, a00 a00Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = a00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(jhc.z(), null);
        this.d = handler;
        this.e = new e00(this);
        this.f = new zj(this, (byte) 2);
        ce9 ce9Var = d00.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new f00(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(tqa tqaVar, r7 r7Var) {
        boolean z;
        if (tqaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((es1) this.b).setCenterMenuVisible(z);
        ((ks1) this.c).E(this.a);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        ((ks1) this.c).G(rectF);
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final void f(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        int i4;
        a8 a8Var = new a8(0, (ysb) this.r, ((es1) this.b).getContext(), false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        a8Var.setMinimumWidth(gl.M(232.0f));
        a8Var.j(str, i, null);
        if (z) {
            i3 = ctb.p7;
            i2 = i3;
        } else {
            i2 = ctb.E8;
            i3 = ctb.F8;
        }
        a8Var.c(i2, i3);
        if (z) {
            i4 = ctb.p7;
        } else {
            i4 = ctb.E8;
        }
        a8Var.h(0.12f, i4);
        a8Var.setOnClickListener(new fc1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, uxe.o(-1, 48));
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((yq1) this.n).K1();
    }

    @Override
    public final ml0 getButtonsGlassColorProvider() {
        return (yq1) this.n;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final ml0 getMenuGlassColorProvider() {
        return (ml0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((ks1) this.c).a.U;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final ysb getMenuResourcesProvider() {
        return (ysb) this.r;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return ((es1) this.b).getContainer();
    }

    @Override
    public final tqa getOpenMenuOverlay() {
        if (this.a) {
            return (tqa) this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override
    public final ul0 k(tqa tqaVar) {
        ul0 c = ((wl0) this.e).c(tqaVar, null, false);
        c.q((ml0) this.h);
        yo8.r(c, gl.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final List m() {
        lta ltaVar;
        if (Build.VERSION.SDK_INT >= 32 && (ltaVar = (lta) this.n) != null) {
            return ltaVar.b();
        }
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    public final void n(d00 d00Var) {
        if (this.a && !d00Var.equals((d00) this.r)) {
            this.r = d00Var;
            w40 w40Var = (w40) ((m0) this.c).b;
            w40Var.f();
            d00 d00Var2 = w40Var.g;
            if (d00Var2 != null && !d00Var.equals(d00Var2)) {
                w40Var.g = d00Var;
                ib6 ib6Var = w40Var.e;
                if (ib6Var != null) {
                    ib6Var.e(-1, new i00((byte) 6));
                }
            }
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        ce9 ce9Var = d00.e;
        n(d00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (a00) this.w, (AudioDeviceInfo) this.s, m));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        f25 f25Var = (f25) this.f;
        if (f25Var != null) {
            f25Var.k(f);
        }
    }

    public g00(es1 es1Var, ks1 ks1Var, tqa tqaVar, wl0 wl0Var, f25 f25Var, ml0 ml0Var, yq1 yq1Var, ysb ysbVar) {
        this.b = es1Var;
        this.c = ks1Var;
        this.d = tqaVar;
        this.e = wl0Var;
        this.f = f25Var;
        this.h = ml0Var;
        this.n = yq1Var;
        this.r = ysbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(es1Var.getContext(), ysbVar);
    }
}
