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
public final class jc5 implements View.OnClickListener {
    public final byte a;
    public final vf5 b;

    public jc5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = vf5Var.X1;
                    if (launchActivity != null) {
                        vf5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vf5Var.X2.p();
                vf5Var.X1.t0(new mya());
                vf5Var.dismiss();
                return;
            case 2:
                ze2 ze2Var = vf5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    vf5Var.w1(vf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                be5 be5Var = vf5Var.w1;
                if (be5Var.o()) {
                    be5Var.k();
                    return;
                } else {
                    be5Var.l();
                    return;
                }
            case 4:
                Editable text = vf5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = qy6.d0(vf5Var.a).Y(new CharSequence[]{text}, true, true);
                vf5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = vf5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    vf5Var.F1.B0(0, A0, null);
                }
                be5 be5Var2 = vf5Var.w1;
                fx3 fx3Var = be5Var2.a;
                fx3Var.requestFocus();
                lx3 lx3Var = be5Var2.Q;
                if (lx3Var != null) {
                    ((b32) ((ckd) lx3Var).a).w(fx3Var);
                    return;
                } else {
                    bm.H3(fx3Var);
                    return;
                }
            case 6:
                ze2 ze2Var2 = vf5Var.P2;
                if (ze2Var2 != null && !ze2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(vf5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                vf5Var.V0(false);
                return;
            case 7:
                ze2 ze2Var3 = vf5Var.P2;
                if (ze2Var3 != null && ze2Var3.w) {
                    vf5Var.w1(vf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                ze2 ze2Var4 = vf5Var.P2;
                if (ze2Var4 != null && ze2Var4.w) {
                    vf5Var.w1(vf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = vf5Var.N3;
                eb9 eb9Var = vf5Var.s4;
                rd5 rd5Var = vf5Var.P3;
                ex3 ex3Var = rd5Var.i0;
                if (rd5Var.h0) {
                    bm.r(ex3Var);
                }
                bm.g3(ex3Var, 3000L);
                rd5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (vf5Var.t4 == 18) {
                        vf5Var.t4 = (byte) 39;
                        eb9Var.L(39);
                        eb9Var.start();
                    } else {
                        eb9Var.J(0, false, false);
                        vf5Var.t4 = (byte) 18;
                        eb9Var.L(18);
                        eb9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        wg5 wg5Var = (wg5) arrayList.get(i2);
                        af2 af2Var = wg5Var.x;
                        if (af2Var.a.self && !af2Var.b) {
                            sg5 sg5Var = wg5Var.a;
                            if (wg5Var.H0 == null) {
                                wg5Var.I0 = false;
                                ImageView imageView = wg5Var.x0;
                                if (imageView == null) {
                                    wg5Var.x0 = new ImageView(wg5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (sg5Var.d.c.P) {
                                    Bitmap bitmap = sg5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        wg5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    wg5Var.x0.setAlpha(0.0f);
                                } else {
                                    wg5Var.x0.setAlpha(1.0f);
                                }
                                if (wg5Var.x0.getParent() == null) {
                                    sg5Var.addView(wg5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) wg5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                wg5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new qg5(wg5Var, (byte) 1));
                                wg5Var.H0.addListener(new ug5(wg5Var, (byte) 2));
                                wg5Var.H0.setDuration(400L);
                                wg5Var.H0.setInterpolator(f73.f);
                                wg5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (vf5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                vf5Var.j5 = Integer.valueOf(i);
                vf5Var.G1(true, true);
                vf5Var.j5 = null;
                bm.f3(new ox1(vf5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = vf5Var.X2;
                c8 c8Var = vf5Var.l3;
                c8 c8Var2 = vf5Var.m3;
                c8 c8Var3 = vf5Var.c3;
                ze2 ze2Var5 = vf5Var.P2;
                if (ze2Var5 != null && !vf5Var.P3.b) {
                    if (ze2Var5.b.join_muted) {
                        int i3 = eyb.Qg;
                        c8Var.d(eyb.v0(null, i3, false), eyb.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = eyb.fh;
                        c8Var2.d(eyb.v0(null, i4, false), eyb.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = eyb.fh;
                        c8Var.d(eyb.v0(null, i5, false), eyb.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = eyb.Qg;
                        c8Var2.d(eyb.v0(null, i6, false), eyb.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    vf5Var.a2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232435);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = ii6.M0(2131743057, null);
                            }
                            c8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743054;
                            int i8 = 2131232438;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232436;
                                }
                                c8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743055;
                                }
                                c8Var3.setSubtext(ii6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232440);
                                    c8Var3.setSubtext(ii6.M0(2131743053, null));
                                } else {
                                    c8Var3.setIcon(2131232438);
                                    c8Var3.setSubtext(ii6.M0(2131743054, null));
                                }
                            }
                        }
                    }
                    vf5Var.z1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                dh5.g0 = false;
                vf5Var.dismiss();
                return;
        }
    }
}
