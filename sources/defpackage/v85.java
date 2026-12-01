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
public final class v85 implements View.OnClickListener {
    public final byte a;
    public final jc5 b;

    public v85(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = jc5Var.X1;
                    if (launchActivity != null) {
                        jc5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                jc5Var.X2.p();
                jc5Var.X1.t0(new uta());
                jc5Var.dismiss();
                return;
            case 2:
                yd2 yd2Var = jc5Var.P2;
                if (yd2Var != null && yd2Var.w) {
                    jc5Var.w1(jc5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                pa5 pa5Var = jc5Var.w1;
                if (pa5Var.o()) {
                    pa5Var.k();
                    return;
                } else {
                    pa5Var.l();
                    return;
                }
            case 4:
                Editable text = jc5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = ov6.d0(jc5Var.a).Y(new CharSequence[]{text}, true, true);
                jc5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = jc5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    jc5Var.F1.A0(0, A0, null);
                }
                pa5 pa5Var2 = jc5Var.w1;
                nv3 nv3Var = pa5Var2.a;
                nv3Var.requestFocus();
                tv3 tv3Var = pa5Var2.Q;
                if (tv3Var != null) {
                    ((j22) ((red) tv3Var).a).w(nv3Var);
                    return;
                } else {
                    gl.F3(nv3Var);
                    return;
                }
            case 6:
                yd2 yd2Var2 = jc5Var.P2;
                if (yd2Var2 != null && !yd2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(jc5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                jc5Var.V0(false);
                return;
            case 7:
                yd2 yd2Var3 = jc5Var.P2;
                if (yd2Var3 != null && yd2Var3.w) {
                    jc5Var.w1(jc5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                yd2 yd2Var4 = jc5Var.P2;
                if (yd2Var4 != null && yd2Var4.w) {
                    jc5Var.w1(jc5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = jc5Var.N3;
                r69 r69Var = jc5Var.s4;
                fa5 fa5Var = jc5Var.P3;
                mv3 mv3Var = fa5Var.i0;
                if (fa5Var.h0) {
                    gl.r(mv3Var);
                }
                gl.e3(mv3Var, 3000L);
                fa5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (jc5Var.t4 == 18) {
                        jc5Var.t4 = (byte) 39;
                        r69Var.K(39);
                        r69Var.start();
                    } else {
                        r69Var.I(0, false, false);
                        jc5Var.t4 = (byte) 18;
                        r69Var.K(18);
                        r69Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ld5 ld5Var = (ld5) arrayList.get(i2);
                        zd2 zd2Var = ld5Var.x;
                        if (zd2Var.a.self && !zd2Var.b) {
                            hd5 hd5Var = ld5Var.a;
                            if (ld5Var.H0 == null) {
                                ld5Var.I0 = false;
                                ImageView imageView = ld5Var.x0;
                                if (imageView == null) {
                                    ld5Var.x0 = new ImageView(ld5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (hd5Var.d.c.P) {
                                    Bitmap bitmap = hd5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        ld5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    ld5Var.x0.setAlpha(0.0f);
                                } else {
                                    ld5Var.x0.setAlpha(1.0f);
                                }
                                if (ld5Var.x0.getParent() == null) {
                                    hd5Var.addView(ld5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) ld5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ld5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new fd5(ld5Var, (byte) 1));
                                ld5Var.H0.addListener(new jd5(ld5Var, (byte) 2));
                                ld5Var.H0.setDuration(400L);
                                ld5Var.H0.setInterpolator(q53.f);
                                ld5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (jc5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                jc5Var.j5 = Integer.valueOf(i);
                jc5Var.G1(true, true);
                jc5Var.j5 = null;
                gl.d3(new vw1(jc5Var, i, (byte) 1));
                return;
            case 11:
                r7 r7Var = jc5Var.X2;
                a8 a8Var = jc5Var.l3;
                a8 a8Var2 = jc5Var.m3;
                a8 a8Var3 = jc5Var.c3;
                yd2 yd2Var5 = jc5Var.P2;
                if (yd2Var5 != null && !jc5Var.P3.b) {
                    if (yd2Var5.b.join_muted) {
                        int i3 = ctb.Yg;
                        a8Var.d(ctb.w0(null, i3, false), ctb.w0(null, i3, false));
                        a8Var.setChecked(false);
                        int i4 = ctb.nh;
                        a8Var2.d(ctb.w0(null, i4, false), ctb.w0(null, i4, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i5 = ctb.nh;
                        a8Var.d(ctb.w0(null, i5, false), ctb.w0(null, i5, false));
                        a8Var.setChecked(true);
                        int i6 = ctb.Yg;
                        a8Var2.d(ctb.w0(null, i6, false), ctb.w0(null, i6, false));
                        a8Var2.setChecked(false);
                    }
                    jc5Var.a2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(2131232433);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = ve6.M0(2131743147, null);
                            }
                            a8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743144;
                            int i8 = 2131232436;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232434;
                                }
                                a8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743145;
                                }
                                a8Var3.setSubtext(ve6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(2131232438);
                                    a8Var3.setSubtext(ve6.M0(2131743143, null));
                                } else {
                                    a8Var3.setIcon(2131232436);
                                    a8Var3.setSubtext(ve6.M0(2131743144, null));
                                }
                            }
                        }
                    }
                    jc5Var.z1();
                    r7Var.U(null, null);
                    return;
                }
                return;
            default:
                sd5.g0 = false;
                jc5Var.dismiss();
                return;
        }
    }
}
