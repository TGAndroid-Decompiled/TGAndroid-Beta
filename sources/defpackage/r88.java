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
public final class r88 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public r88(v59 v59Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = v59Var;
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
                ((t88) obj).e.q0.J.D(1 - (z2 ? 1 : 0));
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
                Activity parentActivity = ((gx8) obj).e.getParentActivity();
                if (z2) {
                    i = 2131746418;
                } else {
                    i = 2131746420;
                }
                k11.u(parentActivity, pf6.M0(i, null));
                return;
            case 5:
                np9 np9Var = (np9) obj;
                rq9 rq9Var = np9Var.a;
                boolean z3 = !z2 ? 1 : 0;
                TLObject tLObject = np9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z3;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z3;
                }
                View view = rq9Var.Q;
                if (view != null) {
                    np9Var.r.a = view;
                }
                np9Var.r.f(-1, z3, true);
                View view2 = rq9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                xr9 xr9Var = (xr9) obj;
                if (z2) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                xr9Var.r0(str, false);
                return;
            case 7:
                at9 at9Var = (at9) obj;
                at9Var.O = z2;
                at9Var.P = at9Var.E();
                at9Var.Q = 0;
                at9Var.R = 0;
                at9Var.j.b("torch requested: enabled=" + z2 + ", available=" + at9Var.E() + ", cameraId=" + at9Var.o + ", facing=" + at9Var.F);
                at9Var.a();
                return;
            case 8:
                nw9 nw9Var = (nw9) obj;
                ow9 ow9Var = nw9Var.P;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ow9Var.X = f;
                nw9Var.L = true;
                nw9Var.requestLayout();
                return;
            case 9:
                v01 v01Var = ((bx9) obj).e;
                boolean z4 = !z2 ? 1 : 0;
                v01Var.getClass();
                if (z4) {
                    z = true;
                }
                v01Var.y = z;
                return;
            case 10:
                e eVar = ((l1a) obj).H;
                if (z2) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                t7a t7aVar = (t7a) obj;
                if (!z2) {
                    t7aVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                uoa uoaVar = (uoa) obj;
                if (!z2) {
                    uoaVar.p0.setVisibility(8);
                    return;
                }
                return;
            case 13:
                rla rlaVar = (rla) obj;
                if (!z2) {
                    rlaVar.W.t0.setVisibility(8);
                    return;
                }
                return;
            case 14:
                ula ulaVar = (ula) obj;
                if (!z2) {
                    ulaVar.x.t0.setVisibility(8);
                    return;
                }
                return;
            case 15:
                psa psaVar = (psa) obj;
                ArrayList arrayList = psaVar.r;
                osa osaVar = psaVar.n;
                if (osaVar != null) {
                    osaVar.M(psaVar.f, z2);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((osa) arrayList.get(i5)).M(psaVar.f, z2);
                }
                return;
            case 16:
                qsa qsaVar = (qsa) obj;
                ArrayList arrayList2 = qsaVar.r;
                osa osaVar2 = qsaVar.n;
                if (osaVar2 != null) {
                    osaVar2.M(qsaVar.s0, z2);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((osa) arrayList2.get(i6)).M(qsaVar.s0, z2);
                }
                return;
            case 17:
                ywa ywaVar = (ywa) obj;
                if (!z2) {
                    ywaVar.h2.setVisibility(8);
                    return;
                }
                return;
            case 18:
                q0b q0bVar = (q0b) obj;
                if (z2) {
                    i2 = 2131750377;
                } else {
                    i2 = 2131750374;
                }
                q0bVar.p2(q0bVar.d3, ol.T2(pf6.a0(null, null, i2, q0bVar.n1())), true);
                return;
            case 19:
                q0b q0bVar2 = ((zya) obj).W;
                TL_stars.SavedStarGift s1 = q0bVar2.s1(z2);
                if (s1 != null) {
                    q0bVar2.V2 = true;
                    q0bVar2.i2(s1, q0bVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = q0bVar2.t1(z2);
                    if (t1 != null) {
                        q0bVar2.V2 = true;
                        q0bVar2.h2(t1.slug, t1, q0bVar2.x2);
                    }
                }
                q0bVar2.L2 = -1;
                t31 t31Var = t31.x;
                if (t31Var != null) {
                    t31Var.c(0L, false);
                    return;
                }
                return;
            case 20:
                nz3 nz3Var = ((e8b) ((v59) obj).b).e;
                nz3Var.getClass();
                pk5 pk5Var = (pk5) nz3Var.b;
                w2f.p(pk5Var.k);
                if (z2 && pk5Var.m == null) {
                    pk5Var.f();
                    return;
                }
                return;
            case 21:
                sgb sgbVar = (sgb) obj;
                if (!z2) {
                    sgbVar.y2.k1.setVisibility(8);
                    return;
                }
                return;
            case 22:
                jzb jzbVar = (jzb) obj;
                ol.d3(new bzb(jzbVar, (byte) 1));
                ld2 ld2Var = jzbVar.L;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    if (!z2) {
                        ld2 ld2Var2 = jzbVar.L;
                        int e2 = ld2Var2.e2(jzbVar.P);
                        hzb hzbVar = jzbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = ld2Var2.i7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && hzbVar != null && (checkBoxBaseArr = hzbVar.i7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    ld2 ld2Var3 = jzbVar.L;
                    ld2Var3.f6 = -1;
                    ld2Var3.invalidate();
                }
                uu1 uu1Var = jzbVar.d0;
                if (uu1Var != null) {
                    ol.d3(uu1Var);
                    jzbVar.d0 = null;
                    return;
                }
                return;
            case 23:
                ((jic) obj).a(null, Boolean.valueOf(z2));
                return;
            case 24:
                ((lfc) obj).Q(z2);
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

    public r88(t88 t88Var, int i) {
        this.a = (byte) 0;
        this.c = t88Var;
        this.b = i;
    }

    public r88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
