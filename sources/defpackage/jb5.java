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
public final class jb5 implements View.OnClickListener {
    public final byte a;
    public final xe5 b;

    public jb5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = xe5Var.X1;
                    if (launchActivity != null) {
                        xe5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xe5Var.X2.p();
                xe5Var.X1.t0(new zwa());
                xe5Var.dismiss();
                return;
            case 2:
                te2 te2Var = xe5Var.P2;
                if (te2Var != null && te2Var.w) {
                    xe5Var.w1(xe5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                dd5 dd5Var = xe5Var.w1;
                if (dd5Var.o()) {
                    dd5Var.k();
                    return;
                } else {
                    dd5Var.l();
                    return;
                }
            case 4:
                Editable text = xe5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = rx6.d0(xe5Var.a).Y(new CharSequence[]{text}, true, true);
                xe5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = xe5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    xe5Var.F1.A0(0, A0, null);
                }
                dd5 dd5Var2 = xe5Var.w1;
                pw3 pw3Var = dd5Var2.a;
                pw3Var.requestFocus();
                uw3 uw3Var = dd5Var2.Q;
                if (uw3Var != null) {
                    ((b32) ((xhd) uw3Var).a).w(pw3Var);
                    return;
                } else {
                    am.H3(pw3Var);
                    return;
                }
            case 6:
                te2 te2Var2 = xe5Var.P2;
                if (te2Var2 != null && !te2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xe5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                xe5Var.V0(false);
                return;
            case 7:
                te2 te2Var3 = xe5Var.P2;
                if (te2Var3 != null && te2Var3.w) {
                    xe5Var.w1(xe5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                te2 te2Var4 = xe5Var.P2;
                if (te2Var4 != null && te2Var4.w) {
                    xe5Var.w1(xe5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = xe5Var.N3;
                z99 z99Var = xe5Var.s4;
                tc5 tc5Var = xe5Var.P3;
                ow3 ow3Var = tc5Var.i0;
                if (tc5Var.h0) {
                    am.r(ow3Var);
                }
                am.g3(ow3Var, 3000L);
                tc5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (xe5Var.t4 == 18) {
                        xe5Var.t4 = (byte) 39;
                        z99Var.L(39);
                        z99Var.start();
                    } else {
                        z99Var.J(0, false, false);
                        xe5Var.t4 = (byte) 18;
                        z99Var.L(18);
                        z99Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        yf5 yf5Var = (yf5) arrayList.get(i2);
                        ue2 ue2Var = yf5Var.x;
                        if (ue2Var.a.self && !ue2Var.b) {
                            uf5 uf5Var = yf5Var.a;
                            if (yf5Var.H0 == null) {
                                yf5Var.I0 = false;
                                ImageView imageView = yf5Var.x0;
                                if (imageView == null) {
                                    yf5Var.x0 = new ImageView(yf5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (uf5Var.d.c.P) {
                                    Bitmap bitmap = uf5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        yf5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    yf5Var.x0.setAlpha(0.0f);
                                } else {
                                    yf5Var.x0.setAlpha(1.0f);
                                }
                                if (yf5Var.x0.getParent() == null) {
                                    uf5Var.addView(yf5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) yf5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                yf5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new sf5(yf5Var, (byte) 1));
                                yf5Var.H0.addListener(new wf5(yf5Var, (byte) 2));
                                yf5Var.H0.setDuration(400L);
                                yf5Var.H0.setInterpolator(r63.f);
                                yf5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (xe5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                xe5Var.j5 = Integer.valueOf(i);
                xe5Var.G1(true, true);
                xe5Var.j5 = null;
                am.f3(new nx1(xe5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = xe5Var.X2;
                c8 c8Var = xe5Var.l3;
                c8 c8Var2 = xe5Var.m3;
                c8 c8Var3 = xe5Var.c3;
                te2 te2Var5 = xe5Var.P2;
                if (te2Var5 != null && !xe5Var.P3.b) {
                    if (te2Var5.b.join_muted) {
                        int i3 = jwb.Wg;
                        c8Var.d(jwb.x0(null, i3, false), jwb.x0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = jwb.lh;
                        c8Var2.d(jwb.x0(null, i4, false), jwb.x0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = jwb.lh;
                        c8Var.d(jwb.x0(null, i5, false), jwb.x0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = jwb.Wg;
                        c8Var2.d(jwb.x0(null, i6, false), jwb.x0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    xe5Var.a2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232435);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = jh6.M0(2131743074, null);
                            }
                            c8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743071;
                            int i8 = 2131232438;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232436;
                                }
                                c8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743072;
                                }
                                c8Var3.setSubtext(jh6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232440);
                                    c8Var3.setSubtext(jh6.M0(2131743070, null));
                                } else {
                                    c8Var3.setIcon(2131232438);
                                    c8Var3.setSubtext(jh6.M0(2131743071, null));
                                }
                            }
                        }
                    }
                    xe5Var.z1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                fg5.g0 = false;
                xe5Var.dismiss();
                return;
        }
    }
}
