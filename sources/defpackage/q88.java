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
public final class q88 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public q88(u59 u59Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = u59Var;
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
                ((s88) obj).e.q0.J.D(1 - (z2 ? 1 : 0));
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
                Activity parentActivity = ((fx8) obj).e.getParentActivity();
                if (z2) {
                    i = 2131746418;
                } else {
                    i = 2131746420;
                }
                k11.u(parentActivity, of6.M0(i, null));
                return;
            case 5:
                mp9 mp9Var = (mp9) obj;
                qq9 qq9Var = mp9Var.a;
                boolean z3 = !z2 ? 1 : 0;
                TLObject tLObject = mp9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z3;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z3;
                }
                View view = qq9Var.Q;
                if (view != null) {
                    mp9Var.r.a = view;
                }
                mp9Var.r.f(-1, z3, true);
                View view2 = qq9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                wr9 wr9Var = (wr9) obj;
                if (z2) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                wr9Var.r0(str, false);
                return;
            case 7:
                zs9 zs9Var = (zs9) obj;
                zs9Var.O = z2;
                zs9Var.P = zs9Var.E();
                zs9Var.Q = 0;
                zs9Var.R = 0;
                zs9Var.j.b("torch requested: enabled=" + z2 + ", available=" + zs9Var.E() + ", cameraId=" + zs9Var.o + ", facing=" + zs9Var.F);
                zs9Var.a();
                return;
            case 8:
                mw9 mw9Var = (mw9) obj;
                nw9 nw9Var = mw9Var.P;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                nw9Var.X = f;
                mw9Var.L = true;
                mw9Var.requestLayout();
                return;
            case 9:
                v01 v01Var = ((ax9) obj).e;
                boolean z4 = !z2 ? 1 : 0;
                v01Var.getClass();
                if (z4) {
                    z = true;
                }
                v01Var.y = z;
                return;
            case 10:
                e eVar = ((k1a) obj).H;
                if (z2) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                s7a s7aVar = (s7a) obj;
                if (!z2) {
                    s7aVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                toa toaVar = (toa) obj;
                if (!z2) {
                    toaVar.p0.setVisibility(8);
                    return;
                }
                return;
            case 13:
                qla qlaVar = (qla) obj;
                if (!z2) {
                    qlaVar.W.t0.setVisibility(8);
                    return;
                }
                return;
            case 14:
                tla tlaVar = (tla) obj;
                if (!z2) {
                    tlaVar.x.t0.setVisibility(8);
                    return;
                }
                return;
            case 15:
                osa osaVar = (osa) obj;
                ArrayList arrayList = osaVar.r;
                nsa nsaVar = osaVar.n;
                if (nsaVar != null) {
                    nsaVar.M(osaVar.f, z2);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((nsa) arrayList.get(i5)).M(osaVar.f, z2);
                }
                return;
            case 16:
                psa psaVar = (psa) obj;
                ArrayList arrayList2 = psaVar.r;
                nsa nsaVar2 = psaVar.n;
                if (nsaVar2 != null) {
                    nsaVar2.M(psaVar.s0, z2);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((nsa) arrayList2.get(i6)).M(psaVar.s0, z2);
                }
                return;
            case 17:
                xwa xwaVar = (xwa) obj;
                if (!z2) {
                    xwaVar.h2.setVisibility(8);
                    return;
                }
                return;
            case 18:
                p0b p0bVar = (p0b) obj;
                if (z2) {
                    i2 = 2131750377;
                } else {
                    i2 = 2131750374;
                }
                p0bVar.p2(p0bVar.d3, ol.T2(of6.a0(null, null, i2, p0bVar.n1())), true);
                return;
            case 19:
                p0b p0bVar2 = ((yya) obj).W;
                TL_stars.SavedStarGift s1 = p0bVar2.s1(z2);
                if (s1 != null) {
                    p0bVar2.V2 = true;
                    p0bVar2.i2(s1, p0bVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = p0bVar2.t1(z2);
                    if (t1 != null) {
                        p0bVar2.V2 = true;
                        p0bVar2.h2(t1.slug, t1, p0bVar2.x2);
                    }
                }
                p0bVar2.L2 = -1;
                t31 t31Var = t31.x;
                if (t31Var != null) {
                    t31Var.c(0L, false);
                    return;
                }
                return;
            case 20:
                nz3 nz3Var = ((d8b) ((u59) obj).b).e;
                nz3Var.getClass();
                ok5 ok5Var = (ok5) nz3Var.b;
                v2f.p(ok5Var.k);
                if (z2 && ok5Var.m == null) {
                    ok5Var.f();
                    return;
                }
                return;
            case 21:
                rgb rgbVar = (rgb) obj;
                if (!z2) {
                    rgbVar.y2.k1.setVisibility(8);
                    return;
                }
                return;
            case 22:
                izb izbVar = (izb) obj;
                ol.d3(new azb(izbVar, (byte) 1));
                ld2 ld2Var = izbVar.L;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    if (!z2) {
                        ld2 ld2Var2 = izbVar.L;
                        int e2 = ld2Var2.e2(izbVar.P);
                        gzb gzbVar = izbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = ld2Var2.i7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && gzbVar != null && (checkBoxBaseArr = gzbVar.i7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    ld2 ld2Var3 = izbVar.L;
                    ld2Var3.f6 = -1;
                    ld2Var3.invalidate();
                }
                uu1 uu1Var = izbVar.d0;
                if (uu1Var != null) {
                    ol.d3(uu1Var);
                    izbVar.d0 = null;
                    return;
                }
                return;
            case 23:
                ((iic) obj).a(null, Boolean.valueOf(z2));
                return;
            case 24:
                ((kfc) obj).Q(z2);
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

    public q88(s88 s88Var, int i) {
        this.a = (byte) 0;
        this.c = s88Var;
        this.b = i;
    }

    public q88(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
