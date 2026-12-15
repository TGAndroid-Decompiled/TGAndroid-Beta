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
public final class e10 implements w87 {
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

    public e10(Context context, m0 m0Var, y00 y00Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = y00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(smc.z(), null);
        this.d = handler;
        this.e = new c10(this);
        this.f = new uk(this, (byte) 2);
        li9 li9Var = b10.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new d10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(nva nvaVar, t7 t7Var) {
        boolean z;
        if (nvaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((at1) this.b).setCenterMenuVisible(z);
        ((ft1) this.c).s(this.a);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        ((ft1) this.c).v(rectF);
        return true;
    }

    public final void d(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        int i4;
        c8 c8Var = new c8(0, (cyb) this.r, ((at1) this.b).getContext(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.setMinimumWidth(bm.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = gyb.j7;
            i2 = i3;
        } else {
            i2 = gyb.y8;
            i3 = gyb.z8;
        }
        c8Var.c(i2, i3);
        if (z) {
            i4 = gyb.j7;
        } else {
            i4 = gyb.y8;
        }
        c8Var.i(0.12f, i4);
        c8Var.setOnClickListener(new fd1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, l3f.o(-1, 48));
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
        return ((sr1) this.n).K1();
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return (sr1) this.n;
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
    public final cyb getMenuResourcesProvider() {
        return (cyb) this.r;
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
    public final nva getOpenMenuOverlay() {
        if (this.a) {
            return (nva) this.d;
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
    public final rm0 k(nva nvaVar) {
        rm0 c = ((tm0) this.e).c(nvaVar, null, false);
        c.q((jm0) this.h);
        ft8.s(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final List m() {
        fya fyaVar;
        if (Build.VERSION.SDK_INT >= 32 && (fyaVar = (fya) this.n) != null) {
            return fyaVar.b();
        }
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    public final void n(b10 b10Var) {
        if (this.a && !b10Var.equals((b10) this.r)) {
            this.r = b10Var;
            v50 v50Var = (v50) ((m0) this.c).b;
            v50Var.f();
            b10 b10Var2 = v50Var.g;
            if (b10Var2 != null && !b10Var.equals(b10Var2)) {
                v50Var.g = b10Var;
                xe6 xe6Var = v50Var.e;
                if (xe6Var != null) {
                    xe6Var.e(-1, new g10((byte) 6));
                }
            }
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        li9 li9Var = b10.e;
        n(b10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (y00) this.w, (AudioDeviceInfo) this.s, m));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        m55 m55Var = (m55) this.f;
        if (m55Var != null) {
            m55Var.j(f);
        }
    }

    public e10(at1 at1Var, ft1 ft1Var, nva nvaVar, tm0 tm0Var, m55 m55Var, jm0 jm0Var, sr1 sr1Var, cyb cybVar) {
        this.b = at1Var;
        this.c = ft1Var;
        this.d = nvaVar;
        this.e = tm0Var;
        this.f = m55Var;
        this.h = jm0Var;
        this.n = sr1Var;
        this.r = cybVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(at1Var.getContext(), cybVar);
    }
}
