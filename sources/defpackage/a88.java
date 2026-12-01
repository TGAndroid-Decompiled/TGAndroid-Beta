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
public final class a88 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public a88(qu8 qu8Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = qu8Var;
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
                ((c88) obj).e.q0.J.E(1 - (z2 ? 1 : 0));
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
                ((ProfileActivity) obj).Y3(z2, true);
                return;
            case 3:
                FrameLayout frameLayout = (FrameLayout) obj;
                if (z2) {
                    i4 = 4;
                }
                frameLayout.setVisibility(i4);
                return;
            case 4:
                Activity parentActivity = ((ow8) obj).e.getParentActivity();
                if (z2) {
                    i = 2131746423;
                } else {
                    i = 2131746425;
                }
                y01.u(parentActivity, ve6.M0(i, null));
                return;
            case 5:
                vo9 vo9Var = (vo9) obj;
                zp9 zp9Var = vo9Var.a;
                boolean z3 = !z2 ? 1 : 0;
                TLObject tLObject = vo9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z3;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z3;
                }
                View view = zp9Var.Q;
                if (view != null) {
                    vo9Var.r.a = view;
                }
                vo9Var.r.f(-1, z3, true);
                View view2 = zp9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                gr9 gr9Var = (gr9) obj;
                if (z2) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                gr9Var.r0(str, false);
                return;
            case 7:
                is9 is9Var = (is9) obj;
                is9Var.O = z2;
                is9Var.P = is9Var.E();
                is9Var.Q = 0;
                is9Var.R = 0;
                is9Var.j.b("torch requested: enabled=" + z2 + ", available=" + is9Var.E() + ", cameraId=" + is9Var.o + ", facing=" + is9Var.F);
                is9Var.a();
                return;
            case 8:
                wv9 wv9Var = (wv9) obj;
                xv9 xv9Var = wv9Var.P;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xv9Var.X = f;
                wv9Var.L = true;
                wv9Var.requestLayout();
                return;
            case 9:
                j01 j01Var = ((lw9) obj).e;
                boolean z4 = !z2 ? 1 : 0;
                j01Var.getClass();
                if (z4) {
                    z = true;
                }
                j01Var.y = z;
                return;
            case 10:
                e eVar = ((t0a) obj).H;
                if (z2) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                d7a d7aVar = (d7a) obj;
                if (!z2) {
                    d7aVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                eoa eoaVar = (eoa) obj;
                if (!z2) {
                    eoaVar.p0.setVisibility(8);
                    return;
                }
                return;
            case 13:
                bla blaVar = (bla) obj;
                if (!z2) {
                    blaVar.W.t0.setVisibility(8);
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
                vra vraVar = (vra) obj;
                ArrayList arrayList = vraVar.r;
                ura uraVar = vraVar.n;
                if (uraVar != null) {
                    uraVar.L(vraVar.f, z2);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((ura) arrayList.get(i5)).L(vraVar.f, z2);
                }
                return;
            case 16:
                wra wraVar = (wra) obj;
                ArrayList arrayList2 = wraVar.r;
                ura uraVar2 = wraVar.n;
                if (uraVar2 != null) {
                    uraVar2.L(wraVar.o0, z2);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((ura) arrayList2.get(i6)).L(wraVar.o0, z2);
                }
                return;
            case 17:
                ewa ewaVar = (ewa) obj;
                if (!z2) {
                    ewaVar.h2.setVisibility(8);
                    return;
                }
                return;
            case 18:
                wza wzaVar = (wza) obj;
                if (z2) {
                    i2 = 2131750377;
                } else {
                    i2 = 2131750374;
                }
                wzaVar.p2(wzaVar.d3, gl.T2(ve6.a0(null, null, i2, wzaVar.n1())), true);
                return;
            case 19:
                wza wzaVar2 = ((fya) obj).W;
                TL_stars.SavedStarGift s1 = wzaVar2.s1(z2);
                if (s1 != null) {
                    wzaVar2.V2 = true;
                    wzaVar2.i2(s1, wzaVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = wzaVar2.t1(z2);
                    if (t1 != null) {
                        wzaVar2.V2 = true;
                        wzaVar2.h2(t1.slug, t1, wzaVar2.x2);
                    }
                }
                wzaVar2.L2 = -1;
                h31 h31Var = h31.x;
                if (h31Var != null) {
                    h31Var.c(0L, false);
                    return;
                }
                return;
            case 20:
                tq3 tq3Var = ((k7b) ((qu8) obj).b).e;
                tq3Var.getClass();
                vj5 vj5Var = (vj5) tq3Var.a;
                x1f.p(vj5Var.k);
                if (z2 && vj5Var.m == null) {
                    vj5Var.f();
                    return;
                }
                return;
            case 21:
                yfb yfbVar = (yfb) obj;
                if (!z2) {
                    yfbVar.u2.k1.setVisibility(8);
                    return;
                }
                return;
            case 22:
                oyb oybVar = (oyb) obj;
                gl.d3(new gyb(oybVar, (byte) 1));
                yc2 yc2Var = oybVar.L;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    if (!z2) {
                        yc2 yc2Var2 = oybVar.L;
                        int e2 = yc2Var2.e2(oybVar.P);
                        myb mybVar = oybVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yc2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && mybVar != null && (checkBoxBaseArr = mybVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yc2 yc2Var3 = oybVar.L;
                    yc2Var3.c6 = -1;
                    yc2Var3.invalidate();
                }
                hu1 hu1Var = oybVar.d0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    oybVar.d0 = null;
                    return;
                }
                return;
            case 23:
                ((lhc) obj).a(null, Boolean.valueOf(z2));
                return;
            case 24:
                ((oec) obj).Q(z2);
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

    public a88(c88 c88Var, int i) {
        this.a = (byte) 0;
        this.c = c88Var;
        this.b = i;
    }

    public a88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
