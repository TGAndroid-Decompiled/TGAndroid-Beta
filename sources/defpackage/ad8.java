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
public final class ad8 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ad8(zp8 zp8Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = zp8Var;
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
                xd8 xd8Var = (xd8) this.c;
                if (!this.b) {
                    xd8Var.B0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                ((pk8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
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
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.c).w4(z4, true);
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
                Activity parentActivity = ((e99) this.c).e.getParentActivity();
                if (z5) {
                    i = 2131746265;
                } else {
                    i = 2131746267;
                }
                m31.u(parentActivity, xo6.M0(i, null));
                return;
            case 6:
                p1a p1aVar = (p1a) this.c;
                t2a t2aVar = p1aVar.a;
                boolean z6 = !this.b;
                TLObject tLObject = p1aVar.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z6;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z6;
                }
                View view = t2aVar.Q;
                if (view != null) {
                    p1aVar.r.a = view;
                }
                p1aVar.r.f(-1, z6, true);
                View view2 = t2aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 7:
                z3a z3aVar = (z3a) this.c;
                if (this.b) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                z3aVar.r0(str, false);
                return;
            case 8:
                e9a e9aVar = (e9a) this.c;
                boolean z7 = this.b;
                f9a f9aVar = e9aVar.S;
                if (z7) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                f9aVar.a0 = f;
                e9aVar.O = true;
                e9aVar.requestLayout();
                return;
            case 9:
                boolean z8 = this.b;
                w21 w21Var = ((s9a) this.c).e;
                boolean z9 = !z8;
                w21Var.getClass();
                if (z9) {
                    z2 = true;
                }
                w21Var.y = z2;
                return;
            case 10:
                uka ukaVar = (uka) this.c;
                if (!this.b) {
                    ukaVar.setVisibility(8);
                    return;
                }
                return;
            case 11:
                k4b k4bVar = (k4b) this.c;
                k4bVar.v("permission result: " + this.b);
                if (k4bVar.r()) {
                    k4bVar.d("permission_result", true);
                    return;
                } else {
                    k4bVar.u(null);
                    return;
                }
            case 12:
                i6b i6bVar = (i6b) this.c;
                boolean z10 = this.b;
                ArrayList arrayList = i6bVar.r;
                h6b h6bVar = i6bVar.n;
                if (h6bVar != null) {
                    h6bVar.Q(i6bVar.f, z10);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((h6b) arrayList.get(i5)).Q(i6bVar.f, z10);
                }
                return;
            case 13:
                j6b j6bVar = (j6b) this.c;
                boolean z11 = this.b;
                ArrayList arrayList2 = j6bVar.r;
                h6b h6bVar2 = j6bVar.n;
                if (h6bVar2 != null) {
                    h6bVar2.Q(j6bVar.c0, z11);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((h6b) arrayList2.get(i6)).Q(j6bVar.c0, z11);
                }
                return;
            case 14:
                pab pabVar = (pab) this.c;
                if (!this.b) {
                    pabVar.k2.setVisibility(8);
                    return;
                }
                return;
            case 15:
                meb mebVar = (meb) this.c;
                if (this.b) {
                    i2 = 2131750305;
                } else {
                    i2 = 2131750302;
                }
                mebVar.x2(mebVar.n3, cn.W2(xo6.a0(null, null, i2, mebVar.r1())), true);
                return;
            case 16:
                boolean z12 = this.b;
                meb mebVar2 = ((scb) this.c).c0;
                TL_stars.SavedStarGift w1 = mebVar2.w1(z12);
                if (w1 != null) {
                    mebVar2.f3 = true;
                    mebVar2.n2(w1, mebVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = mebVar2.x1(z12);
                    if (x1 != null) {
                        mebVar2.f3 = true;
                        mebVar2.m2(x1.slug, x1, mebVar2.D2);
                    }
                }
                mebVar2.T2 = -1;
                w51 w51Var = w51.x;
                if (w51Var != null) {
                    w51Var.c(0L, false);
                    return;
                }
                return;
            case 17:
                boolean z13 = this.b;
                up4 up4Var = (up4) ((a36) ((zp8) this.c).b).f;
                up4Var.getClass();
                ft5 ft5Var = (ft5) up4Var.b;
                alf.q(ft5Var.k);
                if (z13 && ft5Var.m == null) {
                    ft5Var.f();
                    return;
                }
                return;
            case 18:
                xub xubVar = (xub) this.c;
                if (!this.b) {
                    xubVar.k2.n1.setVisibility(8);
                    return;
                }
                return;
            case 19:
                kec kecVar = (kec) this.c;
                boolean z14 = this.b;
                cn.g3(new cec(kecVar, (byte) 1));
                eg2 eg2Var = kecVar.O;
                if (eg2Var != null) {
                    eg2Var.setVisibility(0);
                    if (!z14) {
                        eg2 eg2Var2 = kecVar.O;
                        int i22 = eg2Var2.i2(kecVar.S);
                        iec iecVar = kecVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = eg2Var2.n7;
                        if (checkBoxBaseArr2 != null && i22 >= 0 && i22 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[i22]) != null && iecVar != null && (checkBoxBaseArr = iecVar.n7) != null && i22 >= 0 && i22 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[i22]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    eg2 eg2Var3 = kecVar.O;
                    eg2Var3.i6 = -1;
                    eg2Var3.invalidate();
                }
                qw1 qw1Var = kecVar.g0;
                if (qw1Var != null) {
                    cn.g3(qw1Var);
                    kecVar.g0 = null;
                    return;
                }
                return;
            case 20:
                ((dyc) this.c).a(null, Boolean.valueOf(this.b));
                return;
            case 21:
                ((suc) this.c).Q(this.b);
                return;
            case 22:
                ((VideoCapturerDevice) this.c).lambda$new$0(this.b);
                return;
            case 23:
                VideoSource.g((VideoSource) this.c, this.b);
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
                boolean z15 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    wod wodVar = zVar.R;
                    if (wodVar != null) {
                        if (z15) {
                            if (wodVar.n && wodVar.m && !wodVar.o) {
                                objArr = 1;
                            }
                            wodVar.n();
                            if (objArr != null) {
                                if (wodVar.d != null) {
                                    kod.b(wodVar, true);
                                    return;
                                } else {
                                    wodVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - wodVar.C > 60000) {
                            wodVar.C = elapsedRealtime;
                            wodVar.B = 0;
                        }
                        if (wodVar.n) {
                            int i7 = wodVar.B;
                            wodVar.B = i7 + 1;
                            if (i7 < 2) {
                                z = true;
                            }
                        }
                        wodVar.n();
                        if (wodVar.d != null) {
                            kod.b(wodVar, z);
                        } else if (z) {
                            wodVar.a();
                        }
                        if (!z) {
                            wodVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ad8(pk8 pk8Var, int i) {
        this.a = (byte) 1;
        this.c = pk8Var;
        this.b = i;
    }

    public ad8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
