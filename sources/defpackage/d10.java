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
public final class d10 implements v77 {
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

    public d10(Context context, m0 m0Var, x00 x00Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = x00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(nkc.z(), null);
        this.d = handler;
        this.e = new b10(this);
        this.f = new tk(this, (byte) 2);
        dh9 dh9Var = a10.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new c10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(zta ztaVar, t7 t7Var) {
        boolean z;
        if (ztaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((at1) this.b).setCenterMenuVisible(z);
        ((ft1) this.c).u(this.a);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        ((ft1) this.c).x(rectF);
        return true;
    }

    public final void d(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        int i4;
        c8 c8Var = new c8(0, (ewb) this.r, ((at1) this.b).getContext(), false, false);
        c8Var.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        c8Var.setMinimumWidth(am.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = jwb.p7;
            i2 = i3;
        } else {
            i2 = jwb.E8;
            i3 = jwb.F8;
        }
        c8Var.c(i2, i3);
        if (z) {
            i4 = jwb.p7;
        } else {
            i4 = jwb.E8;
        }
        c8Var.i(0.12f, i4);
        c8Var.setOnClickListener(new cd1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, b1f.o(-1, 48));
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((ur1) this.n).b2();
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return (ur1) this.n;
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
    public final jm0 getMenuGlassColorProvider() {
        return (jm0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((ft1) this.c).a.U;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final ewb getMenuResourcesProvider() {
        return (ewb) this.r;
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
        return ((at1) this.b).getContainer();
    }

    @Override
    public final zta getOpenMenuOverlay() {
        if (this.a) {
            return (zta) this.d;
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
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final rm0 k(zta ztaVar) {
        rm0 c = ((tm0) this.e).c(ztaVar, null, false);
        c.q((jm0) this.h);
        zr8.r(c, am.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final List m() {
        qwa qwaVar;
        if (Build.VERSION.SDK_INT >= 32 && (qwaVar = (qwa) this.n) != null) {
            return qwaVar.b();
        }
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    public final void n(a10 a10Var) {
        if (this.a && !a10Var.equals((a10) this.r)) {
            this.r = a10Var;
            u50 u50Var = (u50) ((m0) this.c).b;
            u50Var.f();
            a10 a10Var2 = u50Var.g;
            if (a10Var2 != null && !a10Var.equals(a10Var2)) {
                u50Var.g = a10Var;
                wd6 wd6Var = u50Var.e;
                if (wd6Var != null) {
                    wd6Var.e(-1, new f10((byte) 6));
                }
            }
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        dh9 dh9Var = a10.e;
        n(a10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (x00) this.w, (AudioDeviceInfo) this.s, m));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = (t45) this.f;
        if (t45Var != null) {
            t45Var.j(f);
        }
    }

    public d10(at1 at1Var, ft1 ft1Var, zta ztaVar, tm0 tm0Var, t45 t45Var, jm0 jm0Var, ur1 ur1Var, ewb ewbVar) {
        this.b = at1Var;
        this.c = ft1Var;
        this.d = ztaVar;
        this.e = tm0Var;
        this.f = t45Var;
        this.h = jm0Var;
        this.n = ur1Var;
        this.r = ewbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(at1Var.getContext(), ewbVar);
    }
}
