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
public final class t00 implements m67 {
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

    public t00(Context context, m0 m0Var, n00 n00Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = n00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(hic.z(), null);
        this.d = handler;
        this.e = new r00(this);
        this.f = new hk(this, (byte) 2);
        te9 te9Var = q00.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new s00(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(kra kraVar, r7 r7Var) {
        boolean z;
        if (kraVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((rs1) this.b).setCenterMenuVisible(z);
        ((xs1) this.c).v(this.a);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        ((xs1) this.c).z(rectF);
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
        a8 a8Var = new a8(0, (stb) this.r, ((rs1) this.b).getContext(), false, false);
        a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        a8Var.setMinimumWidth(ol.M(232.0f));
        a8Var.j(str, i, null);
        if (z) {
            i3 = xtb.p7;
            i2 = i3;
        } else {
            i2 = xtb.E8;
            i3 = xtb.F8;
        }
        a8Var.c(i2, i3);
        if (z) {
            i4 = xtb.p7;
        } else {
            i4 = xtb.E8;
        }
        a8Var.h(0.12f, i4);
        a8Var.setOnClickListener(new rc1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, tye.o(-1, 48));
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((lr1) this.n).Q1();
    }

    @Override
    public final yl0 getButtonsGlassColorProvider() {
        return (lr1) this.n;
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
    public final yl0 getMenuGlassColorProvider() {
        return (yl0) this.h;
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
    public final stb getMenuResourcesProvider() {
        return (stb) this.r;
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
    public final kra getOpenMenuOverlay() {
        if (this.a) {
            return (kra) this.d;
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
    public final gm0 k(kra kraVar) {
        gm0 c = ((im0) this.e).c(kraVar, null, false);
        c.q((yl0) this.h);
        op8.r(c, ol.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final List m() {
        fua fuaVar;
        if (Build.VERSION.SDK_INT >= 32 && (fuaVar = (fua) this.n) != null) {
            return fuaVar.b();
        }
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    public final void n(q00 q00Var) {
        if (this.a && !q00Var.equals((q00) this.r)) {
            this.r = q00Var;
            j50 j50Var = (j50) ((m0) this.c).b;
            j50Var.f();
            q00 q00Var2 = j50Var.g;
            if (q00Var2 != null && !q00Var.equals(q00Var2)) {
                j50Var.g = q00Var;
                cc6 cc6Var = j50Var.e;
                if (cc6Var != null) {
                    cc6Var.e(-1, new v00((byte) 6));
                }
            }
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        te9 te9Var = q00.e;
        n(q00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (n00) this.w, (AudioDeviceInfo) this.s, m));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        z25 z25Var = (z25) this.f;
        if (z25Var != null) {
            z25Var.k(f);
        }
    }

    public t00(rs1 rs1Var, xs1 xs1Var, kra kraVar, im0 im0Var, z25 z25Var, yl0 yl0Var, lr1 lr1Var, stb stbVar) {
        this.b = rs1Var;
        this.c = xs1Var;
        this.d = kraVar;
        this.e = im0Var;
        this.f = z25Var;
        this.h = yl0Var;
        this.n = lr1Var;
        this.r = stbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(rs1Var.getContext(), stbVar);
    }
}
