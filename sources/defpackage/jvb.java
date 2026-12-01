package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class jvb extends d6 {
    public final uvb a;

    public jvb(uvb uvbVar) {
        this.a = uvbVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        uvb uvbVar = this.a;
        if (i == -1) {
            if (uvbVar.R0(true)) {
                uvbVar.P0(false);
            }
        } else if (i >= 1 && i <= 3) {
            uvbVar.d1(i, true);
        } else if (i == 4) {
            if (uvbVar.x) {
                etb.t1(false);
            }
            ctb ctbVar = uvbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = uvbVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            ctbVar.o = str2;
            ctbVar.p = uvbVar.n1;
            ctbVar.q = uvbVar.G1;
            if (((int) ctbVar.j) == 0) {
                ctbVar.j = 4294967296L;
            }
            if (((int) ctbVar.k) == 0) {
                ctbVar.k = 4294967296L;
            }
            if (((int) ctbVar.l) == 0) {
                ctbVar.l = 4294967296L;
            }
            if (((int) ctbVar.m) == 0) {
                ctbVar.m = 4294967296L;
            }
            uvbVar.b1();
            or7.e().n(uvbVar, or7.h4);
            etb.x1(uvbVar.g0, true, false, false, true, false);
            etb.o();
            or7.e().k(or7.w4, uvbVar.g0, Boolean.valueOf(uvbVar.h0), null, -1);
            uvbVar.finishFragment();
        } else if (i == 5) {
            if (uvbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (uvbVar.H1) {
                    sb.append("blur");
                }
                if (uvbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = uvbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) uvbVar).currentAccount;
                    sb2.append(fg7.s1(i2).N2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = m00.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof p1d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = uvbVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    p1d p1dVar = new p1d(str, uvbVar.b1, uvbVar.d1, uvbVar.e1, uvbVar.f1, uvbVar.j1, uvbVar.n1, uvbVar.G1);
                    p1dVar.g = tL_wallPaper2;
                    b = p1dVar.b();
                } else {
                    boolean z = r11.a;
                    return;
                }
                uvbVar.showDialog(new hvb(this, uvbVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (wja.R <= 3) {
                wja.R = 10;
                SharedPreferences.Editor edit = fg7.e1().edit();
                int i3 = wja.R + 1;
                wja.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean b2 = uvbVar.r1.b();
            mvb mvbVar = uvbVar.r1;
            if (mvbVar != null) {
                if (!mvbVar.A()) {
                    uvbVar.l1();
                    return;
                }
                uvbVar.r1.K(true);
                t69 t69Var = uvbVar.P1;
                t69Var.h = true;
                if (b2) {
                    t69Var.K(0);
                } else {
                    t69Var.K(36);
                }
                uvbVar.P1.start();
                if (uvbVar.O1) {
                    mvb mvbVar2 = uvbVar.r1;
                    float f = 0.0f;
                    if (mvbVar2 != null && mvbVar2.b()) {
                        uvbVar.T1.setVisibility(0);
                        uvbVar.T1.a(uvbVar.p1);
                    } else {
                        uvbVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = uvbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        uvbVar.R1.cancel();
                    }
                    float f2 = uvbVar.q1;
                    if (uvbVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    uvbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new nia(this, (byte) 27));
                    uvbVar.R1.addListener(new reb(this, (byte) 3));
                    uvbVar.R1.setDuration(250L);
                    uvbVar.R1.setInterpolator(q53.f);
                    uvbVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = uvbVar.D1;
            if ((obj2 instanceof q1d) && (file = ((q1d) obj2).e) != null) {
                rr6 rr6Var = new rr6(0, file.getAbsolutePath(), 0, false, 0, 0);
                rr6Var.b = false;
                rr6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(rr6Var);
                PhotoViewer.r0().T1(uvbVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new ivb(this, rr6Var), null);
            }
        }
    }
}
