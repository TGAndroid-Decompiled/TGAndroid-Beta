package defpackage;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.webrtc.VideoSource;
public final class b88 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public b88(ru8 ru8Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = ru8Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        String str;
        float f;
        String str2;
        int i2;
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        byte b = this.a;
        int i3 = 8;
        int i4 = 0;
        boolean z = false;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((d88) obj).e.q0.J.E(1 - (z2 ? 1 : 0));
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!z2) {
                    photoViewer.W0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).Z3(z2, true);
                return;
            case 3:
                FrameLayout frameLayout = (FrameLayout) obj;
                if (z2) {
                    i4 = 4;
                }
                frameLayout.setVisibility(i4);
                return;
            case 4:
                Activity parentActivity = ((pw8) obj).e.getParentActivity();
                if (z2) {
                    i = 2131746421;
                } else {
                    i = 2131746423;
                }
                y01.u(parentActivity, ue6.M0(i, null));
                return;
            case 5:
                xo9 xo9Var = (xo9) obj;
                bq9 bq9Var = xo9Var.a;
                boolean z3 = !z2 ? 1 : 0;
                TLObject tLObject = xo9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z3;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z3;
                }
                View view = bq9Var.Q;
                if (view != null) {
                    xo9Var.r.a = view;
                }
                xo9Var.r.f(-1, z3, true);
                View view2 = bq9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                hr9 hr9Var = (hr9) obj;
                if (z2) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                hr9Var.r0(str, false);
                return;
            case 7:
                ks9 ks9Var = (ks9) obj;
                ks9Var.O = z2;
                ks9Var.P = ks9Var.E();
                ks9Var.Q = 0;
                ks9Var.R = 0;
                ks9Var.j.b("torch requested: enabled=" + z2 + ", available=" + ks9Var.E() + ", cameraId=" + ks9Var.o + ", facing=" + ks9Var.F);
                ks9Var.a();
                return;
            case 8:
                xv9 xv9Var = (xv9) obj;
                yv9 yv9Var = xv9Var.P;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                yv9Var.X = f;
                xv9Var.L = true;
                xv9Var.requestLayout();
                return;
            case 9:
                j01 j01Var = ((mw9) obj).e;
                boolean z4 = !z2 ? 1 : 0;
                j01Var.getClass();
                if (z4) {
                    z = true;
                }
                j01Var.y = z;
                return;
            case 10:
                e eVar = ((v0a) obj).H;
                if (z2) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                e7a e7aVar = (e7a) obj;
                if (!z2) {
                    e7aVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                foa foaVar = (foa) obj;
                if (!z2) {
                    foaVar.p0.setVisibility(8);
                    return;
                }
                return;
            case 13:
                cla claVar = (cla) obj;
                if (!z2) {
                    claVar.W.t0.setVisibility(8);
                    return;
                }
                return;
            case 14:
                fla flaVar = (fla) obj;
                if (!z2) {
                    flaVar.x.t0.setVisibility(8);
                    return;
                }
                return;
            case 15:
                wra wraVar = (wra) obj;
                ArrayList arrayList = wraVar.r;
                vra vraVar = wraVar.n;
                if (vraVar != null) {
                    vraVar.M(wraVar.f, z2);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((vra) arrayList.get(i5)).M(wraVar.f, z2);
                }
                return;
            case 16:
                xra xraVar = (xra) obj;
                ArrayList arrayList2 = xraVar.r;
                vra vraVar2 = xraVar.n;
                if (vraVar2 != null) {
                    vraVar2.M(xraVar.o0, z2);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((vra) arrayList2.get(i6)).M(xraVar.o0, z2);
                }
                return;
            case 17:
                fwa fwaVar = (fwa) obj;
                if (!z2) {
                    fwaVar.h2.setVisibility(8);
                    return;
                }
                return;
            case 18:
                xza xzaVar = (xza) obj;
                if (z2) {
                    i2 = 2131750377;
                } else {
                    i2 = 2131750374;
                }
                xzaVar.p2(xzaVar.d3, gl.T2(ue6.a0(null, null, i2, xzaVar.n1())), true);
                return;
            case 19:
                xza xzaVar2 = ((gya) obj).W;
                TL_stars.SavedStarGift s1 = xzaVar2.s1(z2);
                if (s1 != null) {
                    xzaVar2.V2 = true;
                    xzaVar2.i2(s1, xzaVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = xzaVar2.t1(z2);
                    if (t1 != null) {
                        xzaVar2.V2 = true;
                        xzaVar2.h2(t1.slug, t1, xzaVar2.x2);
                    }
                }
                xzaVar2.L2 = -1;
                h31 h31Var = h31.x;
                if (h31Var != null) {
                    h31Var.c(0L, false);
                    return;
                }
                return;
            case 20:
                sq3 sq3Var = ((l7b) ((ru8) obj).b).e;
                sq3Var.getClass();
                uj5 uj5Var = (uj5) sq3Var.a;
                y1f.p(uj5Var.k);
                if (z2 && uj5Var.m == null) {
                    uj5Var.f();
                    return;
                }
                return;
            case 21:
                zfb zfbVar = (zfb) obj;
                if (!z2) {
                    zfbVar.u2.k1.setVisibility(8);
                    return;
                }
                return;
            case 22:
                qyb qybVar = (qyb) obj;
                gl.d3(new iyb(qybVar, (byte) 1));
                yc2 yc2Var = qybVar.L;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    if (!z2) {
                        yc2 yc2Var2 = qybVar.L;
                        int e2 = yc2Var2.e2(qybVar.P);
                        oyb oybVar = qybVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yc2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && oybVar != null && (checkBoxBaseArr = oybVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yc2 yc2Var3 = qybVar.L;
                    yc2Var3.c6 = -1;
                    yc2Var3.invalidate();
                }
                hu1 hu1Var = qybVar.d0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    qybVar.d0 = null;
                    return;
                }
                return;
            case 23:
                ((ohc) obj).a(null, Boolean.valueOf(z2));
                return;
            case 24:
                ((qec) obj).Q(z2);
                return;
            case 25:
                ((VideoCapturerDevice) obj).lambda$new$0(z2);
                return;
            case 26:
                ((VideoSource) obj).lambda$setIsScreencast$1(z2);
                return;
            case 27:
                ((VoIPService) obj).lambda$startGroupCall$30(z2);
                return;
            case 28:
                ((AudioManager) obj).setSpeakerphoneOn(z2);
                return;
            default:
                View view3 = (View) obj;
                if (z2) {
                    i3 = 0;
                }
                view3.setVisibility(i3);
                return;
        }
    }

    public b88(d88 d88Var, int i) {
        this.a = (byte) 0;
        this.c = d88Var;
        this.b = i;
    }

    public b88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
