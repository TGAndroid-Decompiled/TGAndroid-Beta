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
public final class vc8 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public vc8(qs8 qs8Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.c = qs8Var;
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
                sd8 sd8Var = (sd8) this.c;
                if (!this.b) {
                    sd8Var.B0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                ((kk8) this.c).e.t0.M.E(1 - (this.b ? 1 : 0));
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
                Activity parentActivity = ((b99) this.c).e.getParentActivity();
                if (z5) {
                    i = 2131746268;
                } else {
                    i = 2131746270;
                }
                g31.u(parentActivity, qo6.M0(i, null));
                return;
            case 6:
                i1a i1aVar = (i1a) this.c;
                m2a m2aVar = i1aVar.a;
                boolean z6 = !this.b;
                TLObject tLObject = i1aVar.K;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z6;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z6;
                }
                View view = m2aVar.Q;
                if (view != null) {
                    i1aVar.r.a = view;
                }
                i1aVar.r.f(-1, z6, true);
                View view2 = m2aVar.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 7:
                s3a s3aVar = (s3a) this.c;
                if (this.b) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                s3aVar.r0(str, false);
                return;
            case 8:
                x8a x8aVar = (x8a) this.c;
                boolean z7 = this.b;
                y8a y8aVar = x8aVar.S;
                if (z7) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                y8aVar.a0 = f;
                x8aVar.O = true;
                x8aVar.requestLayout();
                return;
            case 9:
                boolean z8 = this.b;
                q21 q21Var = ((l9a) this.c).e;
                boolean z9 = !z8;
                q21Var.getClass();
                if (z9) {
                    z2 = true;
                }
                q21Var.y = z2;
                return;
            case 10:
                nka nkaVar = (nka) this.c;
                if (!this.b) {
                    nkaVar.setVisibility(8);
                    return;
                }
                return;
            case 11:
                c4b c4bVar = (c4b) this.c;
                c4bVar.v("permission result: " + this.b);
                if (c4bVar.r()) {
                    c4bVar.d("permission_result", true);
                    return;
                } else {
                    c4bVar.u(null);
                    return;
                }
            case 12:
                b6b b6bVar = (b6b) this.c;
                boolean z10 = this.b;
                ArrayList arrayList = b6bVar.r;
                a6b a6bVar = b6bVar.n;
                if (a6bVar != null) {
                    a6bVar.Q(b6bVar.f, z10);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((a6b) arrayList.get(i5)).Q(b6bVar.f, z10);
                }
                return;
            case 13:
                c6b c6bVar = (c6b) this.c;
                boolean z11 = this.b;
                ArrayList arrayList2 = c6bVar.r;
                a6b a6bVar2 = c6bVar.n;
                if (a6bVar2 != null) {
                    a6bVar2.Q(c6bVar.c0, z11);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((a6b) arrayList2.get(i6)).Q(c6bVar.c0, z11);
                }
                return;
            case 14:
                iab iabVar = (iab) this.c;
                if (!this.b) {
                    iabVar.k2.setVisibility(8);
                    return;
                }
                return;
            case 15:
                geb gebVar = (geb) this.c;
                if (this.b) {
                    i2 = 2131750304;
                } else {
                    i2 = 2131750301;
                }
                gebVar.x2(gebVar.n3, an.X2(qo6.a0(null, null, i2, gebVar.r1())), true);
                return;
            case 16:
                boolean z12 = this.b;
                geb gebVar2 = ((lcb) this.c).c0;
                TL_stars.SavedStarGift w1 = gebVar2.w1(z12);
                if (w1 != null) {
                    gebVar2.f3 = true;
                    gebVar2.n2(w1, gebVar2.D2);
                } else {
                    TL_stars.TL_starGiftUnique x1 = gebVar2.x1(z12);
                    if (x1 != null) {
                        gebVar2.f3 = true;
                        gebVar2.m2(x1.slug, x1, gebVar2.D2);
                    }
                }
                gebVar2.T2 = -1;
                q51 q51Var = q51.x;
                if (q51Var != null) {
                    q51Var.c(0L, false);
                    return;
                }
                return;
            case 17:
                boolean z13 = this.b;
                zo4 zo4Var = (zo4) ((s26) ((qs8) this.c).b).f;
                zo4Var.getClass();
                ws5 ws5Var = (ws5) zo4Var.b;
                i4h.q(ws5Var.k);
                if (z13 && ws5Var.m == null) {
                    ws5Var.f();
                    return;
                }
                return;
            case 18:
                qub qubVar = (qub) this.c;
                if (!this.b) {
                    qubVar.k2.n1.setVisibility(8);
                    return;
                }
                return;
            case 19:
                nxd nxdVar = (nxd) this.c;
                boolean z14 = this.b;
                an.h3(new hxd(nxdVar, (byte) 1));
                wf2 wf2Var = nxdVar.O;
                if (wf2Var != null) {
                    wf2Var.setVisibility(0);
                    if (!z14) {
                        wf2 wf2Var2 = nxdVar.O;
                        int j2 = wf2Var2.j2(nxdVar.S);
                        mxd mxdVar = nxdVar.M;
                        CheckBoxBase[] checkBoxBaseArr2 = wf2Var2.n7;
                        if (checkBoxBaseArr2 != null && j2 >= 0 && j2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[j2]) != null && mxdVar != null && (checkBoxBaseArr = mxdVar.n7) != null && j2 >= 0 && j2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[j2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    wf2 wf2Var3 = nxdVar.O;
                    wf2Var3.i6 = -1;
                    wf2Var3.invalidate();
                }
                jw1 jw1Var = nxdVar.g0;
                if (jw1Var != null) {
                    an.h3(jw1Var);
                    nxdVar.g0 = null;
                    return;
                }
                return;
            case 20:
                ((jhe) this.c).a(null, Boolean.valueOf(this.b));
                return;
            case 21:
                ((wde) this.c).Q(this.b);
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
                boolean z15 = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    b8f b8fVar = zVar.R;
                    if (b8fVar != null) {
                        if (z15) {
                            if (b8fVar.n && b8fVar.m && !b8fVar.o) {
                                objArr = 1;
                            }
                            b8fVar.n();
                            if (objArr != null) {
                                if (b8fVar.d != null) {
                                    q7f.b(b8fVar, true);
                                    return;
                                } else {
                                    b8fVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - b8fVar.C > 60000) {
                            b8fVar.C = elapsedRealtime;
                            b8fVar.B = 0;
                        }
                        if (b8fVar.n) {
                            int i7 = b8fVar.B;
                            b8fVar.B = i7 + 1;
                            if (i7 < 2) {
                                z = true;
                            }
                        }
                        b8fVar.n();
                        if (b8fVar.d != null) {
                            q7f.b(b8fVar, z);
                        } else if (z) {
                            b8fVar.a();
                        }
                        if (!z) {
                            b8fVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public vc8(kk8 kk8Var, int i) {
        this.a = (byte) 1;
        this.c = kk8Var;
        this.b = i;
    }

    public vc8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
