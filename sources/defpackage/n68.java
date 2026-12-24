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
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
import org.webrtc.VideoSource;
public final class n68 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public n68(k59 k59Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.c = k59Var;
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
                l78 l78Var = (l78) this.c;
                if (!this.b) {
                    l78Var.y0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                ((ae8) this.c).e.q0.J.E(1 - (this.b ? 1 : 0));
                return;
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z3 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!z3) {
                    photoViewer.W0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                boolean z4 = this.b;
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) this.c).m4(z4, true);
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
                Activity parentActivity = ((n29) this.c).e.getParentActivity();
                if (z5) {
                    i = 2131746296;
                } else {
                    i = 2131746298;
                }
                s11.u(parentActivity, wi6.M0(i, null));
                return;
            case 6:
                wu9 wu9Var = (wu9) this.c;
                aw9 aw9Var = wu9Var.a;
                boolean z6 = !this.b;
                TLObject tLObject = wu9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z6;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z6;
                }
                View view = aw9Var.Q;
                if (view != null) {
                    wu9Var.r.a = view;
                }
                wu9Var.r.f(-1, z6, true);
                View view2 = aw9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 7:
                hx9 hx9Var = (hx9) this.c;
                if (this.b) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                hx9Var.r0(str, false);
                return;
            case 8:
                ky9 ky9Var = (ky9) this.c;
                boolean z7 = this.b;
                ky9Var.O = z7;
                ky9Var.P = ky9Var.F();
                ky9Var.Q = 0;
                ky9Var.R = 0;
                ky9Var.j.b("torch requested: enabled=" + z7 + ", available=" + ky9Var.F() + ", cameraId=" + ky9Var.o + ", facing=" + ky9Var.F);
                ky9Var.a();
                return;
            case 9:
                x1a x1aVar = (x1a) this.c;
                boolean z8 = this.b;
                y1a y1aVar = x1aVar.P;
                if (z8) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                y1aVar.X = f;
                x1aVar.L = true;
                x1aVar.requestLayout();
                return;
            case 10:
                boolean z9 = this.b;
                d11 d11Var = ((k2a) this.c).e;
                boolean z10 = !z9;
                d11Var.getClass();
                if (z10) {
                    z2 = true;
                }
                d11Var.y = z2;
                return;
            case 11:
                eda edaVar = (eda) this.c;
                if (!this.b) {
                    edaVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                swa swaVar = (swa) this.c;
                swaVar.v("permission result: " + this.b);
                if (swaVar.r()) {
                    swaVar.d("permission_result", true);
                    return;
                } else {
                    swaVar.u(null);
                    return;
                }
            case 13:
                oya oyaVar = (oya) this.c;
                boolean z11 = this.b;
                ArrayList arrayList = oyaVar.r;
                nya nyaVar = oyaVar.n;
                if (nyaVar != null) {
                    nyaVar.L(oyaVar.f, z11);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((nya) arrayList.get(i5)).L(oyaVar.f, z11);
                }
                return;
            case 14:
                pya pyaVar = (pya) this.c;
                boolean z12 = this.b;
                ArrayList arrayList2 = pyaVar.r;
                nya nyaVar2 = pyaVar.n;
                if (nyaVar2 != null) {
                    nyaVar2.L(pyaVar.W, z12);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((nya) arrayList2.get(i6)).L(pyaVar.W, z12);
                }
                return;
            case 15:
                u2b u2bVar = (u2b) this.c;
                if (!this.b) {
                    u2bVar.h2.setVisibility(8);
                    return;
                }
                return;
            case 16:
                o6b o6bVar = (o6b) this.c;
                if (this.b) {
                    i2 = 2131750338;
                } else {
                    i2 = 2131750335;
                }
                o6bVar.x2(o6bVar.k3, bm.W2(wi6.a0(null, null, i2, o6bVar.r1())), true);
                return;
            case 17:
                boolean z13 = this.b;
                o6b o6bVar2 = ((w4b) this.c).W;
                TL_stars.SavedStarGift w1 = o6bVar2.w1(z13);
                if (w1 != null) {
                    o6bVar2.c3 = true;
                    o6bVar2.n2(w1, o6bVar2.A2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = o6bVar2.x1(z13);
                    if (x1 != null) {
                        o6bVar2.c3 = true;
                        o6bVar2.m2(x1.slug, x1, o6bVar2.A2);
                    }
                }
                o6bVar2.Q2 = -1;
                b41 b41Var = b41.x;
                if (b41Var != null) {
                    b41Var.c(0L, false);
                    return;
                }
                return;
            case 18:
                boolean z14 = this.b;
                en4 en4Var = ((deb) ((k59) this.c).b).e;
                en4Var.getClass();
                rn5 rn5Var = (rn5) en4Var.b;
                vaf.p(rn5Var.k);
                if (z14 && rn5Var.m == null) {
                    rn5Var.f();
                    return;
                }
                return;
            case 19:
                bnb bnbVar = (bnb) this.c;
                if (!this.b) {
                    bnbVar.h2.k1.setVisibility(8);
                    return;
                }
                return;
            case 20:
                m6c m6cVar = (m6c) this.c;
                boolean z15 = this.b;
                bm.g3(new e6c(m6cVar, (byte) 1));
                yd2 yd2Var = m6cVar.L;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    if (!z15) {
                        yd2 yd2Var2 = m6cVar.L;
                        int i22 = yd2Var2.i2(m6cVar.P);
                        k6c k6cVar = m6cVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yd2Var2.k7;
                        if (checkBoxBaseArr2 != null && i22 >= 0 && i22 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[i22]) != null && k6cVar != null && (checkBoxBaseArr = k6cVar.k7) != null && i22 >= 0 && i22 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[i22]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yd2 yd2Var3 = m6cVar.L;
                    yd2Var3.f6 = -1;
                    yd2Var3.invalidate();
                }
                su1 su1Var = m6cVar.d0;
                if (su1Var != null) {
                    bm.g3(su1Var);
                    m6cVar.d0 = null;
                    return;
                }
                return;
            case 21:
                ((vpc) this.c).a(null, Boolean.valueOf(this.b));
                return;
            case 22:
                ((jmc) this.c).Q(this.b);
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
                    ffd ffdVar = zVar.R;
                    if (ffdVar != null) {
                        if (z16) {
                            if (ffdVar.n && ffdVar.m && !ffdVar.o) {
                                objArr = 1;
                            }
                            ffdVar.n();
                            if (objArr != null) {
                                if (ffdVar.d != null) {
                                    lif.d(ffdVar, true);
                                    return;
                                } else {
                                    ffdVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - ffdVar.C > 60000) {
                            ffdVar.C = elapsedRealtime;
                            ffdVar.B = 0;
                        }
                        if (ffdVar.n) {
                            int i7 = ffdVar.B;
                            ffdVar.B = i7 + 1;
                            if (i7 < 2) {
                                z = true;
                            }
                        }
                        ffdVar.n();
                        if (ffdVar.d != null) {
                            lif.d(ffdVar, z);
                        } else if (z) {
                            ffdVar.a();
                        }
                        if (!z) {
                            ffdVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public n68(ae8 ae8Var, int i) {
        this.a = (byte) 1;
        this.c = ae8Var;
        this.b = i;
    }

    public n68(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
