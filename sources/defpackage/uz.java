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
public final class uz implements u47 {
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
        Handler handler = new Handler(egc.z(), null);
        this.d = handler;
        this.e = new sz(this);
        this.f = new ak(this, (byte) 2);
        yc9 yc9Var = rz.e;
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
    public final void b(mpa mpaVar, r7 r7Var) {
        boolean z;
        if (mpaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((tr1) this.b).setCenterMenuVisible(z);
        ((zr1) this.c).d0(this.a);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        ((zr1) this.c).l0(rectF);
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
        a8 a8Var = new a8(0, (trb) this.r, ((tr1) this.b).getContext(), false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        a8Var.setMinimumWidth(hl.M(232.0f));
        a8Var.j(str, i, null);
        if (z) {
            i3 = xrb.p7;
            i2 = i3;
        } else {
            i2 = xrb.E8;
            i3 = xrb.F8;
        }
        a8Var.c(i2, i3);
        if (z) {
            i4 = xrb.p7;
        } else {
            i4 = xrb.E8;
        }
        a8Var.h(0.12f, i4);
        a8Var.setOnClickListener(new ub1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, rwe.o(-1, 48));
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
    public final trb getMenuResourcesProvider() {
        return (trb) this.r;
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
    public final mpa getOpenMenuOverlay() {
        if (this.a) {
            return (mpa) this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final jl0 i(mpa mpaVar) {
        jl0 c = ((ll0) this.e).c(mpaVar, null, false);
        c.q((bl0) this.h);
        tn8.r(c, hl.M(22.0f), 6.0f);
        return c;
    }

    public final List j() {
        hsa hsaVar;
        if (Build.VERSION.SDK_INT >= 32 && (hsaVar = (hsa) this.n) != null) {
            return hsaVar.b();
        }
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    public final void k(rz rzVar) {
        if (this.a && !rzVar.equals((rz) this.r)) {
            this.r = rzVar;
            m40 m40Var = (m40) ((m0) this.c).b;
            m40Var.f();
            rz rzVar2 = m40Var.g;
            if (rzVar2 != null && !rzVar.equals(rzVar2)) {
                m40Var.g = rzVar;
                ka6 ka6Var = m40Var.e;
                if (ka6Var != null) {
                    ka6Var.e(-1, new wz((byte) 6));
                }
            }
        }
    }

    public final void l() {
        List j = j();
        Context context = (Context) this.b;
        yc9 yc9Var = rz.e;
        k(rz.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (nz) this.w, (AudioDeviceInfo) this.s, j));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        h15 h15Var = (h15) this.f;
        if (h15Var != null) {
            h15Var.k(f);
        }
    }

    public uz(tr1 tr1Var, zr1 zr1Var, mpa mpaVar, ll0 ll0Var, h15 h15Var, bl0 bl0Var, mq1 mq1Var, trb trbVar) {
        this.b = tr1Var;
        this.c = zr1Var;
        this.d = mpaVar;
        this.e = ll0Var;
        this.f = h15Var;
        this.h = bl0Var;
        this.n = mq1Var;
        this.r = trbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(tr1Var.getContext(), trbVar);
    }
}
