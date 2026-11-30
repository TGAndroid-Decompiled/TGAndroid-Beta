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
public final class uz implements s37 {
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

    public uz(Context context, m0 m0Var, nz nzVar, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = nzVar;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(xec.z(), null);
        this.d = handler;
        this.e = new sz(this);
        this.f = new zj(this, (byte) 2);
        rb9 rb9Var = rz.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new tz(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(foa foaVar, r7 r7Var) {
        boolean z;
        if (foaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((tr1) this.b).setCenterMenuVisible(z);
        ((zr1) this.c).f0(this.a);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        ((zr1) this.c).m0(rectF);
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void e(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        int i4;
        a8 a8Var = new a8(0, (kqb) this.r, ((tr1) this.b).getContext(), false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        a8Var.setMinimumWidth(gl.M(232.0f));
        a8Var.j(str, i, null);
        if (z) {
            i3 = pqb.p7;
            i2 = i3;
        } else {
            i2 = pqb.E8;
            i3 = pqb.F8;
        }
        a8Var.c(i2, i3);
        if (z) {
            i4 = pqb.p7;
        } else {
            i4 = pqb.E8;
        }
        a8Var.h(0.12f, i4);
        a8Var.setOnClickListener(new ub1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, que.o(-1, 48));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((mq1) this.n).Q1();
    }

    @Override
    public final bl0 getButtonsGlassColorProvider() {
        return (mq1) this.n;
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
    public final bl0 getMenuGlassColorProvider() {
        return (bl0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((zr1) this.c).a.U;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final kqb getMenuResourcesProvider() {
        return (kqb) this.r;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return ((tr1) this.b).getContainer();
    }

    @Override
    public final foa getOpenMenuOverlay() {
        if (this.a) {
            return (foa) this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final jl0 i(foa foaVar) {
        jl0 c = ((ll0) this.e).c(foaVar, null, false);
        c.q((bl0) this.h);
        km8.r(c, gl.M(22.0f), 6.0f);
        return c;
    }

    public final List j() {
        zqa zqaVar;
        if (Build.VERSION.SDK_INT >= 32 && (zqaVar = (zqa) this.n) != null) {
            return zqaVar.b();
        }
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    public final void k(rz rzVar) {
        if (this.a && !rzVar.equals((rz) this.r)) {
            this.r = rzVar;
            m40 m40Var = (m40) ((m0) this.c).b;
            m40Var.f();
            rz rzVar2 = m40Var.g;
            if (rzVar2 != null && !rzVar.equals(rzVar2)) {
                m40Var.g = rzVar;
                h96 h96Var = m40Var.e;
                if (h96Var != null) {
                    h96Var.e(-1, new wz((byte) 6));
                }
            }
        }
    }

    public final void l() {
        List j = j();
        Context context = (Context) this.b;
        rb9 rb9Var = rz.e;
        k(rz.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (nz) this.w, (AudioDeviceInfo) this.s, j));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        m05 m05Var = (m05) this.f;
        if (m05Var != null) {
            m05Var.k(f);
        }
    }

    public uz(tr1 tr1Var, zr1 zr1Var, foa foaVar, ll0 ll0Var, m05 m05Var, bl0 bl0Var, mq1 mq1Var, kqb kqbVar) {
        this.b = tr1Var;
        this.c = zr1Var;
        this.d = foaVar;
        this.e = ll0Var;
        this.f = m05Var;
        this.h = bl0Var;
        this.n = mq1Var;
        this.r = kqbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(tr1Var.getContext(), kqbVar);
    }
}
