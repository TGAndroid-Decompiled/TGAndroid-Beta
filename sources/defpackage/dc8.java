package defpackage;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;
public final class dc8 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public dc8(q19 q19Var, IOException iOException, boolean z) {
        this.a = (byte) 16;
        this.c = q19Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        String str;
        float f;
        int i2;
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        int i3 = 8;
        int i4 = 0;
        r6 = null;
        r6 = null;
        Object[] objArr = null;
        r6 = false;
        boolean z = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ((fc8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z3 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!z3) {
                    photoViewer.Z0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                boolean z4 = this.b;
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.c).w4(z4, true);
                return;
            case 3:
                FrameLayout frameLayout = (FrameLayout) this.c;
                if (this.b) {
                    i4 = 4;
                }
                frameLayout.setVisibility(i4);
                return;
            case 4:
                boolean z5 = this.b;
                Activity parentActivity = ((i09) this.c).e.getParentActivity();
                if (z5) {
                    i = 2131746268;
                } else {
                    i = 2131746270;
                }
                e21.u(parentActivity, ki6.M0(i, null));
                return;
            case 5:
                bs9 bs9Var = (bs9) this.c;
                ft9 ft9Var = bs9Var.a;
                boolean z6 = !this.b;
                TLObject tLObject = bs9Var.K;
                if (tLObject instanceof hhc) {
                    ((hhc) tLObject).checked = z6;
                } else if (tLObject instanceof mhc) {
                    ((mhc) tLObject).checked = z6;
                }
                View view = ft9Var.Q;
                if (view != null) {
                    bs9Var.r.a = view;
                }
                bs9Var.r.f(-1, z6, true);
                View view2 = ft9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                ku9 ku9Var = (ku9) this.c;
                if (this.b) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                ku9Var.r0(str, false);
                return;
            case 7:
                jz9 jz9Var = (jz9) this.c;
                boolean z7 = this.b;
                kz9 kz9Var = jz9Var.S;
                if (z7) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                kz9Var.a0 = f;
                jz9Var.O = true;
                jz9Var.requestLayout();
                return;
            case 8:
                boolean z8 = this.b;
                o11 o11Var = ((wz9) this.c).e;
                boolean z9 = !z8;
                o11Var.getClass();
                if (z9) {
                    z2 = true;
                }
                o11Var.y = z2;
                return;
            case 9:
                jaa jaaVar = (jaa) this.c;
                if (!this.b) {
                    jaaVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                eta etaVar = (eta) this.c;
                etaVar.v("permission result: " + this.b);
                if (etaVar.r()) {
                    etaVar.d("permission_result", true);
                    return;
                } else {
                    etaVar.u(null);
                    return;
                }
            case 11:
                zua zuaVar = (zua) this.c;
                boolean z10 = this.b;
                ArrayList arrayList = zuaVar.r;
                yua yuaVar = zuaVar.n;
                if (yuaVar != null) {
                    yuaVar.R(zuaVar.f, z10);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((yua) arrayList.get(i5)).R(zuaVar.f, z10);
                }
                return;
            case 12:
                ava avaVar = (ava) this.c;
                boolean z11 = this.b;
                ArrayList arrayList2 = avaVar.r;
                yua yuaVar2 = avaVar.n;
                if (yuaVar2 != null) {
                    yuaVar2.R(avaVar.c0, z11);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((yua) arrayList2.get(i6)).R(avaVar.c0, z11);
                }
                return;
            case 13:
                gza gzaVar = (gza) this.c;
                if (!this.b) {
                    gzaVar.k2.setVisibility(8);
                    return;
                }
                return;
            case 14:
                c3b c3bVar = (c3b) this.c;
                if (this.b) {
                    i2 = 2131750304;
                } else {
                    i2 = 2131750301;
                }
                c3bVar.x2(c3bVar.n3, nm.X2(ki6.a0(null, null, i2, c3bVar.r1())), true);
                return;
            case 15:
                boolean z12 = this.b;
                c3b c3bVar2 = ((k1b) this.c).c0;
                dmc w1 = c3bVar2.w1(z12);
                if (w1 != null) {
                    c3bVar2.f3 = true;
                    c3bVar2.m2(w1, c3bVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = c3bVar2.x1(z12);
                    if (x1 != null) {
                        c3bVar2.f3 = true;
                        c3bVar2.n2(x1.slug, x1, c3bVar2.D2);
                    }
                }
                c3bVar2.T2 = -1;
                n41 n41Var = n41.x;
                if (n41Var != null) {
                    n41Var.c(0L, false);
                    return;
                }
                return;
            case 16:
                boolean z13 = this.b;
                yd3 yd3Var = (yd3) ((cx5) ((q19) this.c).b).f;
                yd3Var.getClass();
                hn5 hn5Var = (hn5) yd3Var.b;
                evh.q(hn5Var.k);
                if (z13 && hn5Var.m == null) {
                    hn5Var.f();
                    return;
                }
                return;
            case 17:
                bjb bjbVar = (bjb) this.c;
                if (!this.b) {
                    bjbVar.k2.n1.setVisibility(8);
                    return;
                }
                return;
            case 18:
                ooe ooeVar = (ooe) this.c;
                boolean z14 = this.b;
                nm.h3(new ioe(ooeVar, (byte) 1));
                od2 od2Var = ooeVar.O;
                if (od2Var != null) {
                    od2Var.setVisibility(0);
                    if (!z14) {
                        od2 od2Var2 = ooeVar.O;
                        int j2 = od2Var2.j2(ooeVar.S);
                        noe noeVar = ooeVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = od2Var2.n7;
                        if (checkBoxBaseArr2 != null && j2 >= 0 && j2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[j2]) != null && noeVar != null && (checkBoxBaseArr = noeVar.n7) != null && j2 >= 0 && j2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[j2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    od2 od2Var3 = ooeVar.O;
                    od2Var3.i6 = -1;
                    od2Var3.invalidate();
                }
                uu1 uu1Var = ooeVar.g0;
                if (uu1Var != null) {
                    nm.h3(uu1Var);
                    ooeVar.g0 = null;
                    return;
                }
                return;
            case 19:
                ((w7f) this.c).a(null, Boolean.valueOf(this.b));
                return;
            case 20:
                ((o4f) this.c).Q(this.b);
                return;
            case 21:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                return;
            case 22:
                ((VideoSource) this.c).lambda$setIsScreencast$1(this.b);
                return;
            case 23:
                ((VoIPService) this.c).lambda$startGroupCall$30(this.b);
                return;
            case 24:
                ((AudioManager) this.c).setSpeakerphoneOn(this.b);
                return;
            case 25:
                View view3 = (View) this.c;
                if (this.b) {
                    i3 = 0;
                }
                view3.setVisibility(i3);
                return;
            default:
                z zVar = (z) this.c;
                boolean z15 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    lyf lyfVar = zVar.R;
                    if (lyfVar != null) {
                        if (z15) {
                            if (lyfVar.n && lyfVar.m && !lyfVar.o) {
                                objArr = 1;
                            }
                            lyfVar.n();
                            if (objArr != null) {
                                if (lyfVar.d != null) {
                                    byf.b(lyfVar, true);
                                    return;
                                } else {
                                    lyfVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - lyfVar.C > 60000) {
                            lyfVar.C = elapsedRealtime;
                            lyfVar.B = 0;
                        }
                        if (lyfVar.n) {
                            int i7 = lyfVar.B;
                            lyfVar.B = i7 + 1;
                            if (i7 < 2) {
                                z = true;
                            }
                        }
                        lyfVar.n();
                        if (lyfVar.d != null) {
                            byf.b(lyfVar, z);
                        } else if (z) {
                            lyfVar.a();
                        }
                        if (!z) {
                            lyfVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dc8(fc8 fc8Var, int i) {
        this.a = (byte) 0;
        this.c = fc8Var;
        this.b = i;
    }

    public dc8(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
