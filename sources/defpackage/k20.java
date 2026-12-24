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
public final class k20 implements zf7 {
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

    public k20(Context context, l0 l0Var, e20 e20Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = l0Var;
        this.w = e20Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(ayc.B(), null);
        this.d = handler;
        this.e = new i20(this);
        this.f = new vl(this, (byte) 2);
        zq9 zq9Var = h20.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new j20(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(e5b e5bVar, t7 t7Var) {
        boolean z;
        if (e5bVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((pu1) this.b).setCenterMenuVisible(z);
        ((uu1) this.c).D(this.a);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        ((uu1) this.c).H(rectF);
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final void e(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        int i4;
        c8 c8Var = new c8(0, (h8c) this.r, ((pu1) this.b).getContext(), false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        c8Var.setMinimumWidth(cn.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = l8c.j7;
            i2 = i3;
        } else {
            i2 = l8c.y8;
            i3 = l8c.z8;
        }
        c8Var.c(i2, i3);
        if (z) {
            i4 = l8c.j7;
        } else {
            i4 = l8c.y8;
        }
        c8Var.i(0.12f, i4);
        c8Var.setOnClickListener(new ve1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, mgf.o(-1, 48));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((kt1) this.n).i();
    }

    @Override
    public final ao0 getButtonsGlassColorProvider() {
        return (kt1) this.n;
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
    public final ao0 getMenuGlassColorProvider() {
        return (ao0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((uu1) this.c).a.Y;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final h8c getMenuResourcesProvider() {
        return (h8c) this.r;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final int getMenuShiftX() {
        return 0;
    }

    @Override
    public final int getMenuShiftY() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return ((pu1) this.b).getContainer();
    }

    @Override
    public final e5b getOpenMenuOverlay() {
        if (this.a) {
            return (e5b) this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final boolean k(t7 t7Var) {
        return true;
    }

    @Override
    public final io0 l(e5b e5bVar) {
        io0 c = ((ko0) this.e).c(e5bVar, null, false);
        c.q((ao0) this.h);
        j19.s(c, cn.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean m() {
        return false;
    }

    public final List n() {
        x7b x7bVar;
        if (Build.VERSION.SDK_INT >= 32 && (x7bVar = (x7b) this.n) != null) {
            return x7bVar.b();
        }
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    public final void o(h20 h20Var) {
        if (this.a && !h20Var.equals((h20) this.r)) {
            this.r = h20Var;
            g70 g70Var = (g70) ((l0) this.c).b;
            g70Var.f();
            h20 h20Var2 = g70Var.g;
            if (h20Var2 != null && !h20Var.equals(h20Var2)) {
                g70Var.g = h20Var;
                kl6 kl6Var = g70Var.e;
                if (kl6Var != null) {
                    kl6Var.e(-1, new a00((byte) 8));
                }
            }
        }
    }

    public final void p() {
        List n = n();
        Context context = (Context) this.b;
        zq9 zq9Var = h20.e;
        o(h20.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (e20) this.w, (AudioDeviceInfo) this.s, n));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        ib5 ib5Var = (ib5) this.f;
        if (ib5Var != null) {
            ib5Var.l(f);
        }
    }

    public k20(pu1 pu1Var, uu1 uu1Var, e5b e5bVar, ko0 ko0Var, ib5 ib5Var, ao0 ao0Var, kt1 kt1Var, h8c h8cVar) {
        this.b = pu1Var;
        this.c = uu1Var;
        this.d = e5bVar;
        this.e = ko0Var;
        this.f = ib5Var;
        this.h = ao0Var;
        this.n = kt1Var;
        this.r = h8cVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(pu1Var.getContext(), h8cVar);
    }
}
