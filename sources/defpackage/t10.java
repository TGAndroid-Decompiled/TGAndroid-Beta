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
public final class t10 implements y97 {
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

    public t10(Context context, l0 l0Var, n10 n10Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = l0Var;
        this.w = n10Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(lbf.B(), null);
        this.d = handler;
        this.e = new r10(this);
        this.f = new gl(this, (byte) 2);
        gj9 gj9Var = q10.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new s10(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z;
        if (pvaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((xs1) this.b).setCenterMenuVisible(z);
        ((wq1) this.c).D0(this.a);
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        ((wq1) this.c).L0(rectF);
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
        a8 a8Var = new a8(0, (ule) this.r, ((xs1) this.b).getContext(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setMinimumWidth(nm.M(232.0f));
        a8Var.k(str, i, null);
        if (z) {
            i3 = yle.j7;
            i2 = i3;
        } else {
            i2 = yle.y8;
            i3 = yle.z8;
        }
        a8Var.c(i2, i3);
        if (z) {
            i4 = yle.j7;
        } else {
            i4 = yle.y8;
        }
        a8Var.i(0.12f, i4);
        a8Var.setOnClickListener(new hd1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(a8Var, euh.o(-1, 48));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((ur1) this.n).l();
    }

    @Override
    public final an0 getButtonsGlassColorProvider() {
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
    public final an0 getMenuGlassColorProvider() {
        return (an0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((wq1) this.c).a.Y;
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
    public final ule getMenuResourcesProvider() {
        return (ule) this.r;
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
        return ((xs1) this.b).getContainer();
    }

    @Override
    public final pva getOpenMenuOverlay() {
        if (this.a) {
            return (pva) this.d;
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
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override
    public final in0 m(pva pvaVar) {
        in0 c = ((kn0) this.e).c(pvaVar, null, false);
        c.q((an0) this.h);
        nu8.s(c, nm.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final List o() {
        jya jyaVar;
        if (Build.VERSION.SDK_INT >= 32 && (jyaVar = (jya) this.n) != null) {
            return jyaVar.b();
        }
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    public final void p(q10 q10Var) {
        if (this.a && !q10Var.equals((q10) this.r)) {
            this.r = q10Var;
            p60 p60Var = (p60) ((l0) this.c).b;
            p60Var.f();
            q10 q10Var2 = p60Var.g;
            if (q10Var2 != null && !q10Var.equals(q10Var2)) {
                p60Var.g = q10Var;
                df6 df6Var = p60Var.e;
                if (df6Var != null) {
                    df6Var.e(-1, new jz((byte) 8));
                }
            }
        }
    }

    public final void q() {
        List o = o();
        Context context = (Context) this.b;
        gj9 gj9Var = q10.e;
        p(q10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (n10) this.w, (AudioDeviceInfo) this.s, o));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = (b75) this.f;
        if (b75Var != null) {
            b75Var.k(f);
        }
    }

    public t10(xs1 xs1Var, wq1 wq1Var, pva pvaVar, kn0 kn0Var, b75 b75Var, an0 an0Var, ur1 ur1Var, ule uleVar) {
        this.b = xs1Var;
        this.c = wq1Var;
        this.d = pvaVar;
        this.e = kn0Var;
        this.f = b75Var;
        this.h = an0Var;
        this.n = ur1Var;
        this.r = uleVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(xs1Var.getContext(), uleVar);
    }
}
