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
public final class lc5 implements View.OnClickListener {
    public final byte a;
    public final xf5 b;

    public lc5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = xf5Var.X1;
                    if (launchActivity != null) {
                        xf5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xf5Var.X2.p();
                xf5Var.X1.t0(new oya());
                xf5Var.dismiss();
                return;
            case 2:
                ze2 ze2Var = xf5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    xf5Var.w1(xf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                de5 de5Var = xf5Var.w1;
                if (de5Var.o()) {
                    de5Var.k();
                    return;
                } else {
                    de5Var.l();
                    return;
                }
            case 4:
                Editable text = xf5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = sy6.d0(xf5Var.a).Y(new CharSequence[]{text}, true, true);
                xf5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = xf5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    xf5Var.F1.B0(0, A0, null);
                }
                de5 de5Var2 = xf5Var.w1;
                fx3 fx3Var = de5Var2.a;
                fx3Var.requestFocus();
                lx3 lx3Var = de5Var2.Q;
                if (lx3Var != null) {
                    ((b32) ((ekd) lx3Var).a).w(fx3Var);
                    return;
                } else {
                    bm.H3(fx3Var);
                    return;
                }
            case 6:
                ze2 ze2Var2 = xf5Var.P2;
                if (ze2Var2 != null && !ze2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xf5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                xf5Var.V0(false);
                return;
            case 7:
                ze2 ze2Var3 = xf5Var.P2;
                if (ze2Var3 != null && ze2Var3.w) {
                    xf5Var.w1(xf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                ze2 ze2Var4 = xf5Var.P2;
                if (ze2Var4 != null && ze2Var4.w) {
                    xf5Var.w1(xf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = xf5Var.N3;
                gb9 gb9Var = xf5Var.s4;
                td5 td5Var = xf5Var.P3;
                ex3 ex3Var = td5Var.i0;
                if (td5Var.h0) {
                    bm.r(ex3Var);
                }
                bm.g3(ex3Var, 3000L);
                td5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (xf5Var.t4 == 18) {
                        xf5Var.t4 = (byte) 39;
                        gb9Var.L(39);
                        gb9Var.start();
                    } else {
                        gb9Var.J(0, false, false);
                        xf5Var.t4 = (byte) 18;
                        gb9Var.L(18);
                        gb9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        yg5 yg5Var = (yg5) arrayList.get(i2);
                        af2 af2Var = yg5Var.x;
                        if (af2Var.a.self && !af2Var.b) {
                            ug5 ug5Var = yg5Var.a;
                            if (yg5Var.H0 == null) {
                                yg5Var.I0 = false;
                                ImageView imageView = yg5Var.x0;
                                if (imageView == null) {
                                    yg5Var.x0 = new ImageView(yg5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (ug5Var.d.c.P) {
                                    Bitmap bitmap = ug5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        yg5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    yg5Var.x0.setAlpha(0.0f);
                                } else {
                                    yg5Var.x0.setAlpha(1.0f);
                                }
                                if (yg5Var.x0.getParent() == null) {
                                    ug5Var.addView(yg5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) yg5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                yg5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new sg5(yg5Var, (byte) 1));
                                yg5Var.H0.addListener(new wg5(yg5Var, (byte) 2));
                                yg5Var.H0.setDuration(400L);
                                yg5Var.H0.setInterpolator(f73.f);
                                yg5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (xf5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                xf5Var.j5 = Integer.valueOf(i);
                xf5Var.G1(true, true);
                xf5Var.j5 = null;
                bm.f3(new ox1(xf5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = xf5Var.X2;
                c8 c8Var = xf5Var.l3;
                c8 c8Var2 = xf5Var.m3;
                c8 c8Var3 = xf5Var.c3;
                ze2 ze2Var5 = xf5Var.P2;
                if (ze2Var5 != null && !xf5Var.P3.b) {
                    if (ze2Var5.b.join_muted) {
                        int i3 = gyb.Qg;
                        c8Var.d(gyb.v0(null, i3, false), gyb.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = gyb.fh;
                        c8Var2.d(gyb.v0(null, i4, false), gyb.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = gyb.fh;
                        c8Var.d(gyb.v0(null, i5, false), gyb.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = gyb.Qg;
                        c8Var2.d(gyb.v0(null, i6, false), gyb.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    xf5Var.a2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232435);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = ki6.M0(2131743057, null);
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
                                c8Var3.setSubtext(ki6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232440);
                                    c8Var3.setSubtext(ki6.M0(2131743053, null));
                                } else {
                                    c8Var3.setIcon(2131232438);
                                    c8Var3.setSubtext(ki6.M0(2131743054, null));
                                }
                            }
                        }
                    }
                    xf5Var.z1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                fh5.g0 = false;
                xf5Var.dismiss();
                return;
        }
    }
}
