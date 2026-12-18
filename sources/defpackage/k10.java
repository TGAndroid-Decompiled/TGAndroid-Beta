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
public final class k10 implements me7 {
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

    public k10(Context context, l0 l0Var, e10 e10Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = l0Var;
        this.w = e10Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(ovc.B(), null);
        this.d = handler;
        this.e = new i10(this);
        this.f = new vk(this, (byte) 2);
        hp9 hp9Var = h10.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new j10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(i3b i3bVar, t7 t7Var) {
        boolean z;
        if (i3bVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((st1) this.b).setCenterMenuVisible(z);
        ((xt1) this.c).D(this.a);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        ((xt1) this.c).J(rectF);
        return true;
    }

    public final void d(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        int i4;
        c8 c8Var = new c8(0, (f6c) this.r, ((st1) this.b).getContext(), false, false);
        c8Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        c8Var.setMinimumWidth(cm.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = j6c.j7;
            i2 = i3;
        } else {
            i2 = j6c.y8;
            i3 = j6c.z8;
        }
        c8Var.c(i2, i3);
        if (z) {
            i4 = j6c.j7;
        } else {
            i4 = j6c.y8;
        }
        c8Var.i(0.12f, i4);
        c8Var.setOnClickListener(new wd1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, zdf.o(-1, 48));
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
        return ((ms1) this.n).j();
    }

    @Override
    public final zm0 getButtonsGlassColorProvider() {
        return (ms1) this.n;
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
    public final zm0 getMenuGlassColorProvider() {
        return (zm0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((xt1) this.c).a.X;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final f6c getMenuResourcesProvider() {
        return (f6c) this.r;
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
        return ((st1) this.b).getContainer();
    }

    @Override
    public final i3b getOpenMenuOverlay() {
        if (this.a) {
            return (i3b) this.d;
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
    public final hn0 k(i3b i3bVar) {
        hn0 c = ((jn0) this.e).c(i3bVar, null, false);
        c.q((zm0) this.h);
        wz8.s(c, cm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final List m() {
        b6b b6bVar;
        if (Build.VERSION.SDK_INT >= 32 && (b6bVar = (b6b) this.n) != null) {
            return b6bVar.b();
        }
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    public final void n(h10 h10Var) {
        if (this.a && !h10Var.equals((h10) this.r)) {
            this.r = h10Var;
            g60 g60Var = (g60) ((l0) this.c).b;
            g60Var.f();
            h10 h10Var2 = g60Var.g;
            if (h10Var2 != null && !h10Var.equals(h10Var2)) {
                g60Var.g = h10Var;
                bk6 bk6Var = g60Var.e;
                if (bk6Var != null) {
                    bk6Var.e(-1, new xz((byte) 7));
                }
            }
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        hp9 hp9Var = h10.e;
        n(h10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (e10) this.w, (AudioDeviceInfo) this.s, m));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        z95 z95Var = (z95) this.f;
        if (z95Var != null) {
            z95Var.j(f);
        }
    }

    public k10(st1 st1Var, xt1 xt1Var, i3b i3bVar, jn0 jn0Var, z95 z95Var, zm0 zm0Var, ms1 ms1Var, f6c f6cVar) {
        this.b = st1Var;
        this.c = xt1Var;
        this.d = i3bVar;
        this.e = jn0Var;
        this.f = z95Var;
        this.h = zm0Var;
        this.n = ms1Var;
        this.r = f6cVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(st1Var.getContext(), f6cVar);
    }
}
