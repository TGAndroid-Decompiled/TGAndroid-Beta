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
public final class mj8 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public mj8(ap8 ap8Var, IOException iOException, boolean z) {
        this.a = (byte) 16;
        this.c = ap8Var;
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
                ((oj8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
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
                Activity parentActivity = ((h89) this.c).e.getParentActivity();
                if (z5) {
                    i = 2131746268;
                } else {
                    i = 2131746270;
                }
                k31.u(parentActivity, uo6.M0(i, null));
                return;
            case 5:
                o0a o0aVar = (o0a) this.c;
                s1a s1aVar = o0aVar.a;
                boolean z6 = !this.b;
                TLObject tLObject = o0aVar.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z6;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z6;
                }
                View view = s1aVar.Q;
                if (view != null) {
                    o0aVar.r.a = view;
                }
                o0aVar.r.f(-1, z6, true);
                View view2 = s1aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                y2a y2aVar = (y2a) this.c;
                if (this.b) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                y2aVar.r0(str, false);
                return;
            case 7:
                e8a e8aVar = (e8a) this.c;
                boolean z7 = this.b;
                f8a f8aVar = e8aVar.S;
                if (z7) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                f8aVar.a0 = f;
                e8aVar.O = true;
                e8aVar.requestLayout();
                return;
            case 8:
                boolean z8 = this.b;
                u21 u21Var = ((s8a) this.c).e;
                boolean z9 = !z8;
                u21Var.getClass();
                if (z9) {
                    z2 = true;
                }
                u21Var.y = z2;
                return;
            case 9:
                tja tjaVar = (tja) this.c;
                if (!this.b) {
                    tjaVar.setVisibility(8);
                    return;
                }
                return;
            case 10:
                k3b k3bVar = (k3b) this.c;
                k3bVar.v("permission result: " + this.b);
                if (k3bVar.r()) {
                    k3bVar.d("permission_result", true);
                    return;
                } else {
                    k3bVar.u(null);
                    return;
                }
            case 11:
                j5b j5bVar = (j5b) this.c;
                boolean z10 = this.b;
                ArrayList arrayList = j5bVar.r;
                i5b i5bVar = j5bVar.n;
                if (i5bVar != null) {
                    i5bVar.Q(j5bVar.f, z10);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((i5b) arrayList.get(i5)).Q(j5bVar.f, z10);
                }
                return;
            case 12:
                k5b k5bVar = (k5b) this.c;
                boolean z11 = this.b;
                ArrayList arrayList2 = k5bVar.r;
                i5b i5bVar2 = k5bVar.n;
                if (i5bVar2 != null) {
                    i5bVar2.Q(k5bVar.c0, z11);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((i5b) arrayList2.get(i6)).Q(k5bVar.c0, z11);
                }
                return;
            case 13:
                q9b q9bVar = (q9b) this.c;
                if (!this.b) {
                    q9bVar.k2.setVisibility(8);
                    return;
                }
                return;
            case 14:
                ndb ndbVar = (ndb) this.c;
                if (this.b) {
                    i2 = 2131750304;
                } else {
                    i2 = 2131750301;
                }
                ndbVar.x2(ndbVar.n3, cn.W2(uo6.a0(null, null, i2, ndbVar.r1())), true);
                return;
            case 15:
                boolean z12 = this.b;
                ndb ndbVar2 = ((ubb) this.c).c0;
                TL_stars.SavedStarGift w1 = ndbVar2.w1(z12);
                if (w1 != null) {
                    ndbVar2.f3 = true;
                    ndbVar2.n2(w1, ndbVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = ndbVar2.x1(z12);
                    if (x1 != null) {
                        ndbVar2.f3 = true;
                        ndbVar2.m2(x1.slug, x1, ndbVar2.D2);
                    }
                }
                ndbVar2.T2 = -1;
                u51 u51Var = u51.x;
                if (u51Var != null) {
                    u51Var.c(0L, false);
                    return;
                }
                return;
            case 16:
                boolean z13 = this.b;
                sp4 sp4Var = (sp4) ((w26) ((ap8) this.c).b).f;
                sp4Var.getClass();
                bt5 bt5Var = (bt5) sp4Var.b;
                tjf.q(bt5Var.k);
                if (z13 && bt5Var.m == null) {
                    bt5Var.f();
                    return;
                }
                return;
            case 17:
                ytb ytbVar = (ytb) this.c;
                if (!this.b) {
                    ytbVar.k2.n1.setVisibility(8);
                    return;
                }
                return;
            case 18:
                adc adcVar = (adc) this.c;
                boolean z14 = this.b;
                cn.g3(new scc(adcVar, (byte) 1));
                dg2 dg2Var = adcVar.O;
                if (dg2Var != null) {
                    dg2Var.setVisibility(0);
                    if (!z14) {
                        dg2 dg2Var2 = adcVar.O;
                        int i22 = dg2Var2.i2(adcVar.S);
                        ycc yccVar = adcVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = dg2Var2.n7;
                        if (checkBoxBaseArr2 != null && i22 >= 0 && i22 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[i22]) != null && yccVar != null && (checkBoxBaseArr = yccVar.n7) != null && i22 >= 0 && i22 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[i22]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    dg2 dg2Var3 = adcVar.O;
                    dg2Var3.i6 = -1;
                    dg2Var3.invalidate();
                }
                ow1 ow1Var = adcVar.g0;
                if (ow1Var != null) {
                    cn.g3(ow1Var);
                    adcVar.g0 = null;
                    return;
                }
                return;
            case 19:
                ((vwc) this.c).a(null, Boolean.valueOf(this.b));
                return;
            case 20:
                ((jtc) this.c).Q(this.b);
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
                    mnd mndVar = zVar.R;
                    if (mndVar != null) {
                        if (z15) {
                            if (mndVar.n && mndVar.m && !mndVar.o) {
                                objArr = 1;
                            }
                            mndVar.n();
                            if (objArr != null) {
                                if (mndVar.d != null) {
                                    cnd.b(mndVar, true);
                                    return;
                                } else {
                                    mndVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - mndVar.C > 60000) {
                            mndVar.C = elapsedRealtime;
                            mndVar.B = 0;
                        }
                        if (mndVar.n) {
                            int i7 = mndVar.B;
                            mndVar.B = i7 + 1;
                            if (i7 < 2) {
                                z = true;
                            }
                        }
                        mndVar.n();
                        if (mndVar.d != null) {
                            cnd.b(mndVar, z);
                        } else if (z) {
                            mndVar.a();
                        }
                        if (!z) {
                            mndVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mj8(oj8 oj8Var, int i) {
        this.a = (byte) 0;
        this.c = oj8Var;
        this.b = i;
    }

    public mj8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
