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
public final class q58 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public q58(t29 t29Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = t29Var;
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
                ((s58) obj).e.q0.J.F(1 - (z2 ? 1 : 0));
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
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
                Activity parentActivity = ((cu8) obj).e.getParentActivity();
                if (z2) {
                    i = 2131746423;
                } else {
                    i = 2131746425;
                }
                n01.u(parentActivity, sc6.M0(i, null));
                return;
            case 5:
                lm9 lm9Var = (lm9) obj;
                pn9 pn9Var = lm9Var.a;
                boolean z3 = !z2 ? 1 : 0;
                TLObject tLObject = lm9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z3;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z3;
                }
                View view = pn9Var.Q;
                if (view != null) {
                    lm9Var.r.a = view;
                }
                lm9Var.r.f(-1, z3, true);
                View view2 = pn9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                vo9 vo9Var = (vo9) obj;
                if (z2) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                vo9Var.p0(str, false);
                return;
            case 7:
                yp9 yp9Var = (yp9) obj;
                yp9Var.O = z2;
                yp9Var.P = yp9Var.E();
                yp9Var.Q = 0;
                yp9Var.R = 0;
                yp9Var.j.b("torch requested: enabled=" + z2 + ", available=" + yp9Var.E() + ", cameraId=" + yp9Var.o + ", facing=" + yp9Var.F);
                yp9Var.a();
                return;
            case 8:
                nt9 nt9Var = (nt9) obj;
                ot9 ot9Var = nt9Var.P;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ot9Var.X = f;
                nt9Var.L = true;
                nt9Var.requestLayout();
                return;
            case 9:
                yz0 yz0Var = ((au9) obj).e;
                boolean z4 = !z2 ? 1 : 0;
                yz0Var.getClass();
                if (z4) {
                    z = true;
                }
                yz0Var.y = z;
                return;
            case 10:
                e eVar = ((ky9) obj).H;
                if (z2) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                t4a t4aVar = (t4a) obj;
                if (!z2) {
                    t4aVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                sla slaVar = (sla) obj;
                if (!z2) {
                    slaVar.p0.setVisibility(8);
                    return;
                }
                return;
            case 13:
                pia piaVar = (pia) obj;
                if (!z2) {
                    piaVar.W.t0.setVisibility(8);
                    return;
                }
                return;
            case 14:
                tia tiaVar = (tia) obj;
                if (!z2) {
                    tiaVar.x.t0.setVisibility(8);
                    return;
                }
                return;
            case 15:
                jpa jpaVar = (jpa) obj;
                ArrayList arrayList = jpaVar.r;
                ipa ipaVar = jpaVar.n;
                if (ipaVar != null) {
                    ipaVar.K(jpaVar.f, z2);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((ipa) arrayList.get(i5)).K(jpaVar.f, z2);
                }
                return;
            case 16:
                kpa kpaVar = (kpa) obj;
                ArrayList arrayList2 = kpaVar.r;
                ipa ipaVar2 = kpaVar.n;
                if (ipaVar2 != null) {
                    ipaVar2.K(kpaVar.i0, z2);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((ipa) arrayList2.get(i6)).K(kpaVar.i0, z2);
                }
                return;
            case 17:
                sta staVar = (sta) obj;
                if (!z2) {
                    staVar.l2.setVisibility(8);
                    return;
                }
                return;
            case 18:
                kxa kxaVar = (kxa) obj;
                if (z2) {
                    i2 = 2131750377;
                } else {
                    i2 = 2131750374;
                }
                kxaVar.v2(kxaVar.h3, gl.T2(sc6.a0(null, null, i2, kxaVar.t1())), true);
                return;
            case 19:
                kxa kxaVar2 = ((tva) obj).W;
                TL_stars.SavedStarGift y1 = kxaVar2.y1(z2);
                if (y1 != null) {
                    kxaVar2.Z2 = true;
                    kxaVar2.o2(y1, kxaVar2.B2);
                } else {
                    TL_stars.TL_starGiftUnique z1 = kxaVar2.z1(z2);
                    if (z1 != null) {
                        kxaVar2.Z2 = true;
                        kxaVar2.n2(z1.slug, z1, kxaVar2.B2);
                    }
                }
                kxaVar2.P2 = -1;
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    w21Var.c(0L, false);
                    return;
                }
                return;
            case 20:
                e44 e44Var = ((z4b) ((t29) obj).b).e;
                e44Var.getClass();
                th5 th5Var = (th5) e44Var.b;
                yye.p(th5Var.k);
                if (z2 && th5Var.m == null) {
                    th5Var.f();
                    return;
                }
                return;
            case 21:
                ndb ndbVar = (ndb) obj;
                if (!z2) {
                    ndbVar.o2.k1.setVisibility(8);
                    return;
                }
                return;
            case 22:
                bwb bwbVar = (bwb) obj;
                gl.d3(new uvb(bwbVar, (byte) 1));
                ec2 ec2Var = bwbVar.L;
                if (ec2Var != null) {
                    ec2Var.setVisibility(0);
                    if (!z2) {
                        ec2 ec2Var2 = bwbVar.L;
                        int e2 = ec2Var2.e2(bwbVar.P);
                        zvb zvbVar = bwbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = ec2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && zvbVar != null && (checkBoxBaseArr = zvbVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    ec2 ec2Var3 = bwbVar.L;
                    ec2Var3.c6 = -1;
                    ec2Var3.invalidate();
                }
                vt1 vt1Var = bwbVar.d0;
                if (vt1Var != null) {
                    gl.d3(vt1Var);
                    bwbVar.d0 = null;
                    return;
                }
                return;
            case 23:
                ((zec) obj).a(null, Boolean.valueOf(z2));
                return;
            case 24:
                ((ccc) obj).Q(z2);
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

    public q58(s58 s58Var, int i) {
        this.a = (byte) 0;
        this.c = s58Var;
        this.b = i;
    }

    public q58(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
