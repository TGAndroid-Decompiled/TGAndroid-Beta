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
public final class gc5 implements View.OnClickListener {
    public final byte a;
    public final sf5 b;

    public gc5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = sf5Var.X1;
                    if (launchActivity != null) {
                        sf5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                sf5Var.X2.p();
                sf5Var.X1.t0(new iya());
                sf5Var.dismiss();
                return;
            case 2:
                ze2 ze2Var = sf5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    sf5Var.w1(sf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                yd5 yd5Var = sf5Var.w1;
                if (yd5Var.o()) {
                    yd5Var.k();
                    return;
                } else {
                    yd5Var.l();
                    return;
                }
            case 4:
                Editable text = sf5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = my6.d0(sf5Var.a).Y(new CharSequence[]{text}, true, true);
                sf5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = sf5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    sf5Var.F1.B0(0, A0, null);
                }
                yd5 yd5Var2 = sf5Var.w1;
                cx3 cx3Var = yd5Var2.a;
                cx3Var.requestFocus();
                ix3 ix3Var = yd5Var2.Q;
                if (ix3Var != null) {
                    ((b32) ((rjd) ix3Var).a).v(cx3Var);
                    return;
                } else {
                    bm.H3(cx3Var);
                    return;
                }
            case 6:
                ze2 ze2Var2 = sf5Var.P2;
                if (ze2Var2 != null && !ze2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(sf5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                sf5Var.V0(false);
                return;
            case 7:
                ze2 ze2Var3 = sf5Var.P2;
                if (ze2Var3 != null && ze2Var3.w) {
                    sf5Var.w1(sf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                ze2 ze2Var4 = sf5Var.P2;
                if (ze2Var4 != null && ze2Var4.w) {
                    sf5Var.w1(sf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = sf5Var.N3;
                ab9 ab9Var = sf5Var.s4;
                od5 od5Var = sf5Var.P3;
                bx3 bx3Var = od5Var.i0;
                if (od5Var.h0) {
                    bm.r(bx3Var);
                }
                bm.g3(bx3Var, 3000L);
                od5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (sf5Var.t4 == 18) {
                        sf5Var.t4 = (byte) 39;
                        ab9Var.L(39);
                        ab9Var.start();
                    } else {
                        ab9Var.J(0, false, false);
                        sf5Var.t4 = (byte) 18;
                        ab9Var.L(18);
                        ab9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        tg5 tg5Var = (tg5) arrayList.get(i2);
                        af2 af2Var = tg5Var.x;
                        if (af2Var.a.self && !af2Var.b) {
                            pg5 pg5Var = tg5Var.a;
                            if (tg5Var.H0 == null) {
                                tg5Var.I0 = false;
                                ImageView imageView = tg5Var.x0;
                                if (imageView == null) {
                                    tg5Var.x0 = new ImageView(tg5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (pg5Var.d.c.P) {
                                    Bitmap bitmap = pg5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        tg5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    tg5Var.x0.setAlpha(0.0f);
                                } else {
                                    tg5Var.x0.setAlpha(1.0f);
                                }
                                if (tg5Var.x0.getParent() == null) {
                                    pg5Var.addView(tg5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) tg5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                tg5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new ng5(tg5Var, (byte) 1));
                                tg5Var.H0.addListener(new rg5(tg5Var, (byte) 2));
                                tg5Var.H0.setDuration(400L);
                                tg5Var.H0.setInterpolator(f73.f);
                                tg5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (sf5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                sf5Var.j5 = Integer.valueOf(i);
                sf5Var.G1(true, true);
                sf5Var.j5 = null;
                bm.f3(new nx1(sf5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = sf5Var.X2;
                c8 c8Var = sf5Var.l3;
                c8 c8Var2 = sf5Var.m3;
                c8 c8Var3 = sf5Var.c3;
                ze2 ze2Var5 = sf5Var.P2;
                if (ze2Var5 != null && !sf5Var.P3.b) {
                    if (ze2Var5.b.join_muted) {
                        int i3 = vxb.Qg;
                        c8Var.d(vxb.v0(null, i3, false), vxb.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = vxb.fh;
                        c8Var2.d(vxb.v0(null, i4, false), vxb.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = vxb.fh;
                        c8Var.d(vxb.v0(null, i5, false), vxb.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = vxb.Qg;
                        c8Var2.d(vxb.v0(null, i6, false), vxb.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    sf5Var.a2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232435);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = fi6.M0(2131743057, null);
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
                                c8Var3.setSubtext(fi6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232440);
                                    c8Var3.setSubtext(fi6.M0(2131743053, null));
                                } else {
                                    c8Var3.setIcon(2131232438);
                                    c8Var3.setSubtext(fi6.M0(2131743054, null));
                                }
                            }
                        }
                    }
                    sf5Var.z1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                ah5.g0 = false;
                sf5Var.dismiss();
                return;
        }
    }
}
