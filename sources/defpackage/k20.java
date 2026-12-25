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
public final class k20 implements kf7 {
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
        Handler handler = new Handler(swc.B(), null);
        this.d = handler;
        this.e = new i20(this);
        this.f = new vl(this, (byte) 2);
        zp9 zp9Var = h20.e;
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
    public final void b(e4b e4bVar, t7 t7Var) {
        boolean z;
        if (e4bVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((nu1) this.b).setCenterMenuVisible(z);
        ((su1) this.c).D(this.a);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        ((su1) this.c).H(rectF);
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
        c8 c8Var = new c8(0, (z6c) this.r, ((nu1) this.b).getContext(), false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        c8Var.setMinimumWidth(cn.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = d7c.j7;
            i2 = i3;
        } else {
            i2 = d7c.y8;
            i3 = d7c.z8;
        }
        c8Var.c(i2, i3);
        if (z) {
            i4 = d7c.j7;
        } else {
            i4 = d7c.y8;
        }
        c8Var.i(0.12f, i4);
        c8Var.setOnClickListener(new te1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, eff.o(-1, 48));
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
        return ((it1) this.n).i();
    }

    @Override
    public final zn0 getButtonsGlassColorProvider() {
        return (it1) this.n;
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
    public final zn0 getMenuGlassColorProvider() {
        return (zn0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((su1) this.c).a.Y;
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public final View getMenuLiftedView() {
        return null;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final z6c getMenuResourcesProvider() {
        return (z6c) this.r;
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
        return ((nu1) this.b).getContainer();
    }

    @Override
    public final e4b getOpenMenuOverlay() {
        if (this.a) {
            return (e4b) this.d;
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
    public final float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override
    public final ho0 m(e4b e4bVar) {
        ho0 c = ((jo0) this.e).c(e4bVar, null, false);
        c.q((zn0) this.h);
        k09.s(c, cn.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final List o() {
        y6b y6bVar;
        if (Build.VERSION.SDK_INT >= 32 && (y6bVar = (y6b) this.n) != null) {
            return y6bVar.b();
        }
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    public final void p(h20 h20Var) {
        if (this.a && !h20Var.equals((h20) this.r)) {
            this.r = h20Var;
            g70 g70Var = (g70) ((l0) this.c).b;
            g70Var.f();
            h20 h20Var2 = g70Var.g;
            if (h20Var2 != null && !h20Var.equals(h20Var2)) {
                g70Var.g = h20Var;
                il6 il6Var = g70Var.e;
                if (il6Var != null) {
                    il6Var.e(-1, new a00((byte) 8));
                }
            }
        }
    }

    public final void q() {
        List o = o();
        Context context = (Context) this.b;
        zp9 zp9Var = h20.e;
        p(h20.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (e20) this.w, (AudioDeviceInfo) this.s, o));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        gb5 gb5Var = (gb5) this.f;
        if (gb5Var != null) {
            gb5Var.l(f);
        }
    }

    public k20(nu1 nu1Var, su1 su1Var, e4b e4bVar, jo0 jo0Var, gb5 gb5Var, zn0 zn0Var, it1 it1Var, z6c z6cVar) {
        this.b = nu1Var;
        this.c = su1Var;
        this.d = e4bVar;
        this.e = jo0Var;
        this.f = gb5Var;
        this.h = zn0Var;
        this.n = it1Var;
        this.r = z6cVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(nu1Var.getContext(), z6cVar);
    }
}
