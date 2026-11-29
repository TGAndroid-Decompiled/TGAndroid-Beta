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
public final class u00 implements m47 {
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

    public u00(Context context, m0 m0Var, o00 o00Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = o00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(ifc.z(), null);
        this.d = handler;
        this.e = new s00(this);
        this.f = new al(this, (byte) 2);
        bc9 bc9Var = r00.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new t00(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(ooa ooaVar, r7 r7Var) {
        boolean z;
        if (ooaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((rs1) this.b).setCenterMenuVisible(z);
        ((xs1) this.c).d0(this.a);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        ((xs1) this.c).l0(rectF);
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void f(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        int i4;
        a8 a8Var = new a8(0, (wqb) this.r, ((rs1) this.b).getContext(), false, false);
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        a8Var.setMinimumWidth(hm.L(232.0f));
        a8Var.j(str, i, null);
        if (z) {
            i3 = brb.p7;
            i2 = i3;
        } else {
            i2 = brb.E8;
            i3 = brb.F8;
        }
        a8Var.c(i2, i3);
        if (z) {
            i4 = brb.p7;
        } else {
            i4 = brb.E8;
        }
        a8Var.h(0.12f, i4);
        a8Var.setOnClickListener(new tc1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, dve.o(-1, 48));
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((kr1) this.n).Q1();
    }

    @Override
    public final bm0 getButtonsGlassColorProvider() {
        return (kr1) this.n;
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
    public final bm0 getMenuGlassColorProvider() {
        return (bm0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((xs1) this.c).a.U;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final wqb getMenuResourcesProvider() {
        return (wqb) this.r;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return ((rs1) this.b).getContainer();
    }

    @Override
    public final ooa getOpenMenuOverlay() {
        if (this.a) {
            return (ooa) this.d;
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
    public final jm0 j(ooa ooaVar) {
        jm0 c = ((lm0) this.e).c(ooaVar, null, false);
        c.q((bm0) this.h);
        um8.r(c, hm.L(22.0f), 6.0f);
        return c;
    }

    public final List k() {
        ira iraVar;
        if (Build.VERSION.SDK_INT >= 32 && (iraVar = (ira) this.n) != null) {
            return iraVar.b();
        }
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    public final void l(r00 r00Var) {
        if (this.a && !r00Var.equals((r00) this.r)) {
            this.r = r00Var;
            m50 m50Var = (m50) ((m0) this.c).b;
            m50Var.f();
            r00 r00Var2 = m50Var.g;
            if (r00Var2 != null && !r00Var.equals(r00Var2)) {
                m50Var.g = r00Var;
                ca6 ca6Var = m50Var.e;
                if (ca6Var != null) {
                    ca6Var.e(-1, new w00((byte) 6));
                }
            }
        }
    }

    public final void m() {
        List k = k();
        Context context = (Context) this.b;
        bc9 bc9Var = r00.e;
        l(r00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (o00) this.w, (AudioDeviceInfo) this.s, k));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = (i15) this.f;
        if (i15Var != null) {
            i15Var.k(f);
        }
    }

    public u00(rs1 rs1Var, xs1 xs1Var, ooa ooaVar, lm0 lm0Var, i15 i15Var, bm0 bm0Var, kr1 kr1Var, wqb wqbVar) {
        this.b = rs1Var;
        this.c = xs1Var;
        this.d = ooaVar;
        this.e = lm0Var;
        this.f = i15Var;
        this.h = bm0Var;
        this.n = kr1Var;
        this.r = wqbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(rs1Var.getContext(), wqbVar);
    }
}
