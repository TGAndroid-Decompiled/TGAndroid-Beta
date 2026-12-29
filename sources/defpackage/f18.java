package defpackage;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;
public final class f18 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public f18(h39 h39Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.c = h39Var;
        this.b = z;
    }

    @Override
    public final void run() {
        Object[] objArr;
        ?? r5;
        String str;
        int i;
        String str2;
        float f;
        int i2;
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        int i3 = 4;
        Bitmap bitmap = null;
        int i4 = 8;
        boolean z = false;
        r9 = null;
        r9 = null;
        Object[] objArr2 = null;
        r9 = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                g18 g18Var = (g18) this.c;
                boolean z3 = this.b;
                try {
                    HashMap hashMap = (HashMap) g18Var.c.e;
                    if (!z3) {
                        str = "style.json";
                    } else {
                        str = "style-dark.json";
                    }
                    String str3 = (String) hashMap.get(str);
                    if (str3 == null) {
                        str3 = (String) hashMap.get("style.json");
                    }
                    ls6 ls6Var = new ls6(str3);
                    int M = nm.M(277.0f);
                    int M2 = nm.M(195.0f);
                    long[] jArr = new long[4];
                    long[] jArr2 = new long[2];
                    double[][][] dArr = g18.h;
                    int i5 = g18.n;
                    g18.n = i5 + 1;
                    double[][] dArr2 = dArr[i5 % 3];
                    int length = dArr2.length;
                    int i6 = 0;
                    while (i6 < length) {
                        try {
                            double[] dArr3 = dArr2[i6];
                            AtomicLong atomicLong = ds6.r;
                            long j = atomicLong.get();
                            long nanoTime = System.nanoTime();
                            int i7 = length;
                            int i8 = i6;
                            hs6.a(new npe(g18Var.c, ls6Var, nm.p), dArr3[0], dArr3[1], M, M2);
                            jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                            jArr2[0] = (atomicLong.get() - j) + jArr2[0];
                            npe npeVar = new npe(g18Var.c, ls6Var, nm.p);
                            long nanoTime2 = System.nanoTime();
                            hs6.a(npeVar, dArr3[0], dArr3[1], M, M2);
                            jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                            long nanoTime3 = System.nanoTime();
                            hs6.a(npeVar, dArr3[0], dArr3[1], M, M2);
                            jArr[2] = (System.nanoTime() - nanoTime3) + jArr[2];
                            long j2 = atomicLong.get();
                            long nanoTime4 = System.nanoTime();
                            bitmap = hs6.a(new npe(g18Var.c, ls6Var, nm.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
                            jArr[3] = (System.nanoTime() - nanoTime4) + jArr[3];
                            jArr2[1] = (atomicLong.get() - j2) + jArr2[1];
                            i6 = i8 + 1;
                            length = i7;
                        } catch (Throwable th) {
                            th = th;
                            r5 = 1;
                            ug4.g(th, r5);
                            nm.h3(new e18(g18Var, th, r5));
                            return;
                        }
                    }
                    int length2 = dArr2.length;
                    Locale locale = Locale.US;
                    Integer valueOf = Integer.valueOf(M);
                    Integer valueOf2 = Integer.valueOf(M2);
                    Bitmap bitmap2 = bitmap;
                    double d = length2;
                    r5 = 1;
                    try {
                        objArr = 1;
                        try {
                            String format = String.format(locale, "preview %dx%d, %d places:%n cold %.0f ms, %.0f KB%n disk %.0f ms, memory %.0f ms%n 600m away %.0f ms, %.0f KB", valueOf, valueOf2, Integer.valueOf(length2), Double.valueOf((jArr[0] / 1000000.0d) / d), Double.valueOf((jArr2[0] / 1024.0d) / d), Double.valueOf((jArr[1] / 1000000.0d) / d), Double.valueOf((jArr[2] / 1000000.0d) / d), Double.valueOf((jArr[3] / 1000000.0d) / d), Double.valueOf((jArr2[1] / 1024.0d) / d));
                            Log.i("OfflineMap", format.replace('\n', ' '));
                            nm.h3(new kh7(g18Var, format, bitmap2, (byte) 29));
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = objArr;
                            ug4.g(th, r5);
                            nm.h3(new e18(g18Var, th, r5));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        ug4.g(th, r5);
                        nm.h3(new e18(g18Var, th, r5));
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    objArr = 1;
                }
            case 1:
                q78 q78Var = (q78) this.c;
                if (!this.b) {
                    q78Var.B0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                ((yd8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
                return;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z4 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!z4) {
                    photoViewer.Z0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                boolean z5 = this.b;
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.c).w4(z5, true);
                return;
            case 5:
                FrameLayout frameLayout = (FrameLayout) this.c;
                if (!this.b) {
                    i3 = 0;
                }
                frameLayout.setVisibility(i3);
                return;
            case 6:
                boolean z6 = this.b;
                Activity parentActivity = ((z19) this.c).e.getParentActivity();
                if (z6) {
                    i = 2131746235;
                } else {
                    i = 2131746237;
                }
                f21.u(parentActivity, fj6.M0(i, null));
                return;
            case 7:
                tt9 tt9Var = (tt9) this.c;
                xu9 xu9Var = tt9Var.a;
                boolean z7 = !this.b;
                TLObject tLObject = tt9Var.K;
                if (tLObject instanceof zjc) {
                    ((zjc) tLObject).checked = z7;
                } else if (tLObject instanceof ekc) {
                    ((ekc) tLObject).checked = z7;
                }
                View view = xu9Var.Q;
                if (view != null) {
                    tt9Var.r.a = view;
                }
                tt9Var.r.f(-1, z7, true);
                View view2 = xu9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 8:
                ew9 ew9Var = (ew9) this.c;
                if (this.b) {
                    str2 = "shown after a change away";
                } else {
                    str2 = "shown, height differs";
                }
                ew9Var.r0(str2, false);
                return;
            case 9:
                c1a c1aVar = (c1a) this.c;
                boolean z8 = this.b;
                d1a d1aVar = c1aVar.S;
                if (z8) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                d1aVar.a0 = f;
                c1aVar.O = true;
                c1aVar.requestLayout();
                return;
            case 10:
                boolean z9 = this.b;
                p11 p11Var = ((p1a) this.c).e;
                boolean z10 = !z9;
                p11Var.getClass();
                if (z10) {
                    z = true;
                }
                p11Var.y = z;
                return;
            case 11:
                eca ecaVar = (eca) this.c;
                if (!this.b) {
                    ecaVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                yua yuaVar = (yua) this.c;
                yuaVar.v("permission result: " + this.b);
                if (yuaVar.r()) {
                    yuaVar.d("permission_result", true);
                    return;
                } else {
                    yuaVar.u(null);
                    return;
                }
            case 13:
                uwa uwaVar = (uwa) this.c;
                boolean z11 = this.b;
                ArrayList arrayList = uwaVar.r;
                twa twaVar = uwaVar.n;
                if (twaVar != null) {
                    twaVar.R(uwaVar.f, z11);
                }
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    ((twa) arrayList.get(i9)).R(uwaVar.f, z11);
                }
                return;
            case 14:
                vwa vwaVar = (vwa) this.c;
                boolean z12 = this.b;
                ArrayList arrayList2 = vwaVar.r;
                twa twaVar2 = vwaVar.n;
                if (twaVar2 != null) {
                    twaVar2.R(vwaVar.c0, z12);
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    ((twa) arrayList2.get(i10)).R(vwaVar.c0, z12);
                }
                return;
            case 15:
                a1b a1bVar = (a1b) this.c;
                if (!this.b) {
                    a1bVar.k2.setVisibility(8);
                    return;
                }
                return;
            case 16:
                v4b v4bVar = (v4b) this.c;
                if (this.b) {
                    i2 = 2131750304;
                } else {
                    i2 = 2131750301;
                }
                v4bVar.x2(v4bVar.n3, nm.X2(fj6.a0(null, null, i2, v4bVar.r1())), true);
                return;
            case 17:
                boolean z13 = this.b;
                v4b v4bVar2 = ((d3b) this.c).c0;
                voc w1 = v4bVar2.w1(z13);
                if (w1 != null) {
                    v4bVar2.f3 = true;
                    v4bVar2.m2(w1, v4bVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = v4bVar2.x1(z13);
                    if (x1 != null) {
                        v4bVar2.f3 = true;
                        v4bVar2.n2(x1.slug, x1, v4bVar2.D2);
                    }
                }
                v4bVar2.T2 = -1;
                o41 o41Var = o41.x;
                if (o41Var != null) {
                    o41Var.c(0L, false);
                    return;
                }
                return;
            case 18:
                boolean z14 = this.b;
                zd3 zd3Var = (zd3) ((xd1) ((h39) this.c).b).f;
                zd3Var.getClass();
                jn5 jn5Var = (jn5) zd3Var.b;
                wyh.q(jn5Var.k);
                if (z14 && jn5Var.m == null) {
                    jn5Var.f();
                    return;
                }
                return;
            case 19:
                wkb wkbVar = (wkb) this.c;
                if (!this.b) {
                    wkbVar.k2.n1.setVisibility(8);
                    return;
                }
                return;
            case 20:
                pre preVar = (pre) this.c;
                boolean z15 = this.b;
                nm.h3(new jre(preVar, (byte) 1));
                pd2 pd2Var = preVar.O;
                if (pd2Var != null) {
                    pd2Var.setVisibility(0);
                    if (!z15) {
                        pd2 pd2Var2 = preVar.O;
                        int l2 = pd2Var2.l2(preVar.S);
                        ore oreVar = preVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = pd2Var2.n7;
                        if (checkBoxBaseArr2 != null && l2 >= 0 && l2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[l2]) != null && oreVar != null && (checkBoxBaseArr = oreVar.n7) != null && l2 >= 0 && l2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[l2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    pd2 pd2Var3 = preVar.O;
                    pd2Var3.i6 = -1;
                    pd2Var3.invalidate();
                }
                vu1 vu1Var = preVar.g0;
                if (vu1Var != null) {
                    nm.h3(vu1Var);
                    preVar.g0 = null;
                    return;
                }
                return;
            case 21:
                ((nbf) this.c).a(null, Boolean.valueOf(this.b));
                return;
            case 22:
                ((f8f) this.c).Q(this.b);
                return;
            case 23:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                return;
            case 24:
                ((VideoSource) this.c).lambda$setIsScreencast$1(this.b);
                return;
            case 25:
                ((VoIPService) this.c).lambda$startGroupCall$30(this.b);
                return;
            case 26:
                ((AudioManager) this.c).setSpeakerphoneOn(this.b);
                return;
            case 27:
                View view3 = (View) this.c;
                if (this.b) {
                    i4 = 0;
                }
                view3.setVisibility(i4);
                return;
            default:
                z zVar = (z) this.c;
                boolean z16 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    f2g f2gVar = zVar.R;
                    if (f2gVar != null) {
                        if (z16) {
                            if (f2gVar.n && f2gVar.m && !f2gVar.o) {
                                objArr2 = 1;
                            }
                            f2gVar.n();
                            if (objArr2 != null) {
                                if (f2gVar.d != null) {
                                    v1g.b(f2gVar, true);
                                    return;
                                } else {
                                    f2gVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - f2gVar.C > 60000) {
                            f2gVar.C = elapsedRealtime;
                            f2gVar.B = 0;
                        }
                        if (f2gVar.n) {
                            int i11 = f2gVar.B;
                            f2gVar.B = i11 + 1;
                            if (i11 < 2) {
                                z2 = true;
                            }
                        }
                        f2gVar.n();
                        if (f2gVar.d != null) {
                            v1g.b(f2gVar, z2);
                        } else if (z2) {
                            f2gVar.a();
                        }
                        if (!z2) {
                            f2gVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public f18(yd8 yd8Var, int i) {
        this.a = (byte) 2;
        this.c = yd8Var;
        this.b = i;
    }

    public f18(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
