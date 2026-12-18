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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;
public final class lb8 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public lb8(pf9 pf9Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = pf9Var;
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
                ic8 ic8Var = (ic8) this.c;
                if (!this.b) {
                    ic8Var.B0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                ((cj8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
                return;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z3 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!z3) {
                    photoViewer.Z0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                boolean z4 = this.b;
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) this.c).r4(z4, true);
                return;
            case 4:
                FrameLayout frameLayout = (FrameLayout) this.c;
                if (this.b) {
                    i4 = 4;
                }
                frameLayout.setVisibility(i4);
                return;
            case 5:
                boolean z5 = this.b;
                Activity parentActivity = ((s79) this.c).f.getParentActivity();
                if (z5) {
                    i = 2131746310;
                } else {
                    i = 2131746312;
                }
                l21.u(parentActivity, on6.M0(i, null));
                return;
            case 6:
                yz9 yz9Var = (yz9) this.c;
                d1a d1aVar = yz9Var.a;
                boolean z6 = !this.b;
                TLObject tLObject = yz9Var.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z6;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z6;
                }
                View view = d1aVar.Q;
                if (view != null) {
                    yz9Var.r.a = view;
                }
                yz9Var.r.f(-1, z6, true);
                View view2 = d1aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 7:
                j2a j2aVar = (j2a) this.c;
                if (this.b) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                j2aVar.r0(str, false);
                return;
            case 8:
                q7a q7aVar = (q7a) this.c;
                boolean z7 = this.b;
                r7a r7aVar = q7aVar.S;
                if (z7) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r7aVar.a0 = f;
                q7aVar.O = true;
                q7aVar.requestLayout();
                return;
            case 9:
                boolean z8 = this.b;
                w11 w11Var = ((d8a) this.c).e;
                boolean z9 = !z8;
                w11Var.getClass();
                if (z9) {
                    z2 = true;
                }
                w11Var.y = z2;
                return;
            case 10:
                boolean z10 = this.b;
                e eVar = ((rca) this.c).K;
                if (z10) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                cja cjaVar = (cja) this.c;
                if (!this.b) {
                    cjaVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                l4b l4bVar = (l4b) this.c;
                boolean z11 = this.b;
                ArrayList arrayList = l4bVar.r;
                k4b k4bVar = l4bVar.n;
                if (k4bVar != null) {
                    k4bVar.Q(l4bVar.f, z11);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((k4b) arrayList.get(i5)).Q(l4bVar.f, z11);
                }
                return;
            case 13:
                m4b m4bVar = (m4b) this.c;
                boolean z12 = this.b;
                ArrayList arrayList2 = m4bVar.r;
                k4b k4bVar2 = m4bVar.n;
                if (k4bVar2 != null) {
                    k4bVar2.Q(m4bVar.c0, z12);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((k4b) arrayList2.get(i6)).Q(m4bVar.c0, z12);
                }
                return;
            case 14:
                t8b t8bVar = (t8b) this.c;
                if (!this.b) {
                    t8bVar.k2.setVisibility(8);
                    return;
                }
                return;
            case 15:
                pcb pcbVar = (pcb) this.c;
                if (this.b) {
                    i2 = 2131750351;
                } else {
                    i2 = 2131750348;
                }
                pcbVar.t2(pcbVar.l3, cm.V2(on6.a0(null, null, i2, pcbVar.p1())), true);
                return;
            case 16:
                boolean z13 = this.b;
                pcb pcbVar2 = ((wab) this.c).c0;
                TL_stars.SavedStarGift u1 = pcbVar2.u1(z13);
                if (u1 != null) {
                    pcbVar2.d3 = true;
                    pcbVar2.k2(u1, pcbVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique v1 = pcbVar2.v1(z13);
                    if (v1 != null) {
                        pcbVar2.d3 = true;
                        pcbVar2.j2(v1.slug, v1, pcbVar2.D2);
                    }
                }
                pcbVar2.T2 = -1;
                w41 w41Var = w41.x;
                if (w41Var != null) {
                    w41Var.c(0L, false);
                    return;
                }
                return;
            case 17:
                boolean z14 = this.b;
                br4 br4Var = (br4) ((t16) ((pf9) this.c).b).f;
                br4Var.getClass();
                yr5 yr5Var = (yr5) br4Var.b;
                nif.q(yr5Var.k);
                if (z14 && yr5Var.m == null) {
                    yr5Var.f();
                    return;
                }
                return;
            case 18:
                vsb vsbVar = (vsb) this.c;
                if (!this.b) {
                    vsbVar.i2.n1.setVisibility(8);
                    return;
                }
                return;
            case 19:
                ecc eccVar = (ecc) this.c;
                boolean z15 = this.b;
                cm.f3(new xbc(eccVar, (byte) 1));
                bf2 bf2Var = eccVar.O;
                if (bf2Var != null) {
                    bf2Var.setVisibility(0);
                    if (!z15) {
                        bf2 bf2Var2 = eccVar.O;
                        int f2 = bf2Var2.f2(eccVar.S);
                        ccc cccVar = eccVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = bf2Var2.n7;
                        if (checkBoxBaseArr2 != null && f2 >= 0 && f2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[f2]) != null && cccVar != null && (checkBoxBaseArr = cccVar.n7) != null && f2 >= 0 && f2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[f2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    bf2 bf2Var3 = eccVar.O;
                    bf2Var3.i6 = -1;
                    bf2Var3.invalidate();
                }
                sv1 sv1Var = eccVar.g0;
                if (sv1Var != null) {
                    cm.f3(sv1Var);
                    eccVar.g0 = null;
                    return;
                }
                return;
            case 20:
                ((rvc) this.c).a(null, Boolean.valueOf(this.b));
                return;
            case 21:
                ((ksc) this.c).Q(this.b);
                return;
            case 22:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                return;
            case 23:
                ((VideoSource) this.c).lambda$setIsScreencast$1(this.b);
                return;
            case 24:
                ((VoIPService) this.c).lambda$startGroupCall$30(this.b);
                return;
            case 25:
                ((AudioManager) this.c).setSpeakerphoneOn(this.b);
                return;
            case 26:
                View view3 = (View) this.c;
                if (this.b) {
                    i3 = 0;
                }
                view3.setVisibility(i3);
                return;
            default:
                z zVar = (z) this.c;
                boolean z16 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    hmd hmdVar = zVar.R;
                    if (hmdVar != null) {
                        if (z16) {
                            if (hmdVar.n && hmdVar.m && !hmdVar.o) {
                                objArr = 1;
                            }
                            hmdVar.n();
                            if (objArr != null) {
                                if (hmdVar.d != null) {
                                    wld.b(hmdVar, true);
                                    return;
                                } else {
                                    hmdVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - hmdVar.C > 60000) {
                            hmdVar.C = elapsedRealtime;
                            hmdVar.B = 0;
                        }
                        if (hmdVar.n) {
                            int i7 = hmdVar.B;
                            hmdVar.B = i7 + 1;
                            if (i7 < 2) {
                                z = true;
                            }
                        }
                        hmdVar.n();
                        if (hmdVar.d != null) {
                            wld.b(hmdVar, z);
                        } else if (z) {
                            hmdVar.a();
                        }
                        if (!z) {
                            hmdVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public lb8(cj8 cj8Var, int i) {
        this.a = (byte) 1;
        this.c = cj8Var;
        this.b = i;
    }

    public lb8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
