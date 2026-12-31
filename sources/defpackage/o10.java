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
public final class o10 implements y57 {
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

    public o10(Context context, l0 l0Var, i10 i10Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = l0Var;
        this.w = i10Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(pjf.B(), null);
        this.d = handler;
        this.e = new m10(this);
        this.f = new il(this, (byte) 2);
        wd9 wd9Var = l10.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new n10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(yoa yoaVar, t7 t7Var) {
        boolean z;
        if (yoaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((as1) this.b).setCenterMenuVisible(z);
        ((gr1) this.c).K0(this.a);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        ((gr1) this.c).v1(rectF);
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
        c8 c8Var = new c8(0, (wue) this.r, ((as1) this.b).getContext(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setMinimumWidth(pm.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = ave.j7;
            i2 = i3;
        } else {
            i2 = ave.y8;
            i3 = ave.z8;
        }
        c8Var.c(i2, i3);
        if (z) {
            i4 = ave.j7;
        } else {
            i4 = ave.y8;
        }
        c8Var.i(0.12f, i4);
        c8Var.setOnClickListener(new sc1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, g2i.o(-1, 48));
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
        return ((ar1) this.n).j();
    }

    @Override
    public final um0 getButtonsGlassColorProvider() {
        return (ar1) this.n;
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
    public final um0 getMenuGlassColorProvider() {
        return (um0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((gr1) this.c).a.Y;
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
    public final wue getMenuResourcesProvider() {
        return (wue) this.r;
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
        return ((as1) this.b).getContainer();
    }

    @Override
    public final yoa getOpenMenuOverlay() {
        if (this.a) {
            return (yoa) this.d;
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
        zo6.b(this, rectF);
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
    public final cn0 m(yoa yoaVar) {
        cn0 c = ((en0) this.e).c(yoaVar, null, false);
        c.q((um0) this.h);
        qp8.s(c, pm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final List o() {
        rra rraVar;
        if (Build.VERSION.SDK_INT >= 32 && (rraVar = (rra) this.n) != null) {
            return rraVar.b();
        }
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    public final void p(l10 l10Var) {
        if (this.a && !l10Var.equals((l10) this.r)) {
            this.r = l10Var;
            k60 k60Var = (k60) ((l0) this.c).b;
            k60Var.f();
            l10 l10Var2 = k60Var.g;
            if (l10Var2 != null && !l10Var.equals(l10Var2)) {
                k60Var.g = l10Var;
                pb6 pb6Var = k60Var.e;
                if (pb6Var != null) {
                    pb6Var.e(-1, new fz((byte) 8));
                }
            }
        }
    }

    public final void q() {
        List o = o();
        Context context = (Context) this.b;
        wd9 wd9Var = l10.e;
        p(l10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (i10) this.w, (AudioDeviceInfo) this.s, o));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = (h45) this.f;
        if (h45Var != null) {
            h45Var.l(f);
        }
    }

    public o10(as1 as1Var, gr1 gr1Var, yoa yoaVar, en0 en0Var, h45 h45Var, um0 um0Var, ar1 ar1Var, wue wueVar) {
        this.b = as1Var;
        this.c = gr1Var;
        this.d = yoaVar;
        this.e = en0Var;
        this.f = h45Var;
        this.h = um0Var;
        this.n = ar1Var;
        this.r = wueVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(as1Var.getContext(), wueVar);
    }
}
