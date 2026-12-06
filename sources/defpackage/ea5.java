package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.projection.MediaProjectionManager;
import android.text.Editable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ea5 implements View.OnClickListener {
    public final byte a;
    public final td5 b;

    public ea5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = td5Var.X1;
                    if (launchActivity != null) {
                        td5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                td5Var.X2.p();
                td5Var.X1.t0(new jwa());
                td5Var.dismiss();
                return;
            case 2:
                qe2 qe2Var = td5Var.P2;
                if (qe2Var != null && qe2Var.w) {
                    td5Var.w1(td5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                yb5 yb5Var = td5Var.w1;
                if (yb5Var.o()) {
                    yb5Var.k();
                    return;
                } else {
                    yb5Var.l();
                    return;
                }
            case 4:
                Editable text = td5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = yw6.d0(td5Var.a).Y(new CharSequence[]{text}, true, true);
                td5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = td5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    td5Var.F1.A0(0, A0, null);
                }
                yb5 yb5Var2 = td5Var.w1;
                mw3 mw3Var = yb5Var2.a;
                mw3Var.requestFocus();
                sw3 sw3Var = yb5Var2.Q;
                if (sw3Var != null) {
                    ((b32) ((in6) sw3Var).a).w(mw3Var);
                    return;
                } else {
                    ul.G3(mw3Var);
                    return;
                }
            case 6:
                qe2 qe2Var2 = td5Var.P2;
                if (qe2Var2 != null && !qe2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(td5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                td5Var.V0(false);
                return;
            case 7:
                qe2 qe2Var3 = td5Var.P2;
                if (qe2Var3 != null && qe2Var3.w) {
                    td5Var.w1(td5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                qe2 qe2Var4 = td5Var.P2;
                if (qe2Var4 != null && qe2Var4.w) {
                    td5Var.w1(td5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = td5Var.N3;
                d99 d99Var = td5Var.s4;
                ob5 ob5Var = td5Var.P3;
                lw3 lw3Var = ob5Var.i0;
                if (ob5Var.h0) {
                    ul.r(lw3Var);
                }
                ul.f3(lw3Var, 3000L);
                ob5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (td5Var.t4 == 18) {
                        td5Var.t4 = (byte) 39;
                        d99Var.L(39);
                        d99Var.start();
                    } else {
                        d99Var.J(0, false, false);
                        td5Var.t4 = (byte) 18;
                        d99Var.L(18);
                        d99Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        te5 te5Var = (te5) arrayList.get(i2);
                        re2 re2Var = te5Var.x;
                        if (re2Var.a.self && !re2Var.b) {
                            pe5 pe5Var = te5Var.a;
                            if (te5Var.H0 == null) {
                                te5Var.I0 = false;
                                ImageView imageView = te5Var.x0;
                                if (imageView == null) {
                                    te5Var.x0 = new ImageView(te5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (pe5Var.d.c.P) {
                                    Bitmap bitmap = pe5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        te5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    te5Var.x0.setAlpha(0.0f);
                                } else {
                                    te5Var.x0.setAlpha(1.0f);
                                }
                                if (te5Var.x0.getParent() == null) {
                                    pe5Var.addView(te5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) te5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                te5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new oe5(te5Var, (byte) 1));
                                te5Var.H0.addListener(new re5(te5Var, (byte) 2));
                                te5Var.H0.setDuration(400L);
                                te5Var.H0.setInterpolator(n63.f);
                                te5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (td5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                td5Var.j5 = Integer.valueOf(i);
                td5Var.G1(true, true);
                td5Var.j5 = null;
                ul.e3(new nx1(td5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = td5Var.X2;
                c8 c8Var = td5Var.l3;
                c8 c8Var2 = td5Var.m3;
                c8 c8Var3 = td5Var.c3;
                qe2 qe2Var5 = td5Var.P2;
                if (qe2Var5 != null && !td5Var.P3.b) {
                    if (qe2Var5.b.join_muted) {
                        int i3 = svb.Wg;
                        c8Var.d(svb.x0(null, i3, false), svb.x0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = svb.lh;
                        c8Var2.d(svb.x0(null, i4, false), svb.x0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = svb.lh;
                        c8Var.d(svb.x0(null, i5, false), svb.x0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = svb.Wg;
                        c8Var2.d(svb.x0(null, i6, false), svb.x0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    td5Var.a2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232433);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = fg6.M0(2131743097, null);
                            }
                            c8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743094;
                            int i8 = 2131232436;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232434;
                                }
                                c8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743095;
                                }
                                c8Var3.setSubtext(fg6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232438);
                                    c8Var3.setSubtext(fg6.M0(2131743093, null));
                                } else {
                                    c8Var3.setIcon(2131232436);
                                    c8Var3.setSubtext(fg6.M0(2131743094, null));
                                }
                            }
                        }
                    }
                    td5Var.z1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                af5.g0 = false;
                td5Var.dismiss();
                return;
        }
    }
}
