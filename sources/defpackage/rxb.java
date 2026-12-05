package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class rxb extends d6 {
    public final cyb a;

    public rxb(cyb cybVar) {
        this.a = cybVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        cyb cybVar = this.a;
        if (i == -1) {
            if (cybVar.R0(true)) {
                cybVar.P0(false);
            }
        } else if (i >= 1 && i <= 3) {
            cybVar.d1(i, true);
        } else if (i == 4) {
            if (cybVar.x) {
                lvb.t1(false);
            }
            jvb jvbVar = cybVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = cybVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            jvbVar.o = str2;
            jvbVar.p = cybVar.n1;
            jvbVar.q = cybVar.G1;
            if (((int) jvbVar.j) == 0) {
                jvbVar.j = 4294967296L;
            }
            if (((int) jvbVar.k) == 0) {
                jvbVar.k = 4294967296L;
            }
            if (((int) jvbVar.l) == 0) {
                jvbVar.l = 4294967296L;
            }
            if (((int) jvbVar.m) == 0) {
                jvbVar.m = 4294967296L;
            }
            cybVar.b1();
            rt7.e().n(cybVar, rt7.j4);
            lvb.x1(cybVar.g0, true, false, false, true, false);
            lvb.o();
            rt7.e().k(rt7.y4, cybVar.g0, Boolean.valueOf(cybVar.h0), null, -1);
            cybVar.finishFragment();
        } else if (i == 5) {
            if (cybVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (cybVar.H1) {
                    sb.append("blur");
                }
                if (cybVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = cybVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) cybVar).currentAccount;
                    sb2.append(kh7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = a10.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof d4d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = cybVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    d4d d4dVar = new d4d(str, cybVar.b1, cybVar.d1, cybVar.e1, cybVar.f1, cybVar.j1, cybVar.n1, cybVar.G1);
                    d4dVar.g = tL_wallPaper2;
                    b = d4dVar.b();
                } else {
                    boolean z = e21.a;
                    return;
                }
                cybVar.showDialog(new pxb(this, cybVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (tla.Q <= 3) {
                tla.Q = 10;
                SharedPreferences.Editor edit = kh7.e1().edit();
                int i3 = tla.Q + 1;
                tla.Q = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean b2 = cybVar.r1.b();
            uxb uxbVar = cybVar.r1;
            if (uxbVar != null) {
                if (!uxbVar.z()) {
                    cybVar.l1();
                    return;
                }
                cybVar.r1.K(true);
                u89 u89Var = cybVar.P1;
                u89Var.h = true;
                if (b2) {
                    u89Var.L(0);
                } else {
                    u89Var.L(36);
                }
                cybVar.P1.start();
                if (cybVar.O1) {
                    uxb uxbVar2 = cybVar.r1;
                    float f = 0.0f;
                    if (uxbVar2 != null && uxbVar2.b()) {
                        cybVar.T1.setVisibility(0);
                        cybVar.T1.a(cybVar.p1);
                    } else {
                        cybVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = cybVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        cybVar.R1.cancel();
                    }
                    float f2 = cybVar.q1;
                    if (cybVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    cybVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new wwb(this, (byte) 1));
                    cybVar.R1.addListener(new kcb(this, (byte) 7));
                    cybVar.R1.setDuration(250L);
                    cybVar.R1.setInterpolator(j63.f);
                    cybVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = cybVar.D1;
            if ((obj2 instanceof e4d) && (file = ((e4d) obj2).e) != null) {
                ws6 ws6Var = new ws6(0, file.getAbsolutePath(), 0, false, 0, 0);
                ws6Var.b = false;
                ws6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ws6Var);
                PhotoViewer.r0().T1(cybVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new qxb(this, ws6Var), null);
            }
        }
    }
}
