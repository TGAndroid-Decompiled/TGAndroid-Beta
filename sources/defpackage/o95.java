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
public final class o95 implements View.OnClickListener {
    public final byte a;
    public final dd5 b;

    public o95(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = dd5Var.X1;
                    if (launchActivity != null) {
                        dd5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dd5Var.X2.p();
                dd5Var.X1.t0(new nua());
                dd5Var.dismiss();
                return;
            case 2:
                le2 le2Var = dd5Var.P2;
                if (le2Var != null && le2Var.w) {
                    dd5Var.w1(dd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                ib5 ib5Var = dd5Var.w1;
                if (ib5Var.o()) {
                    ib5Var.k();
                    return;
                } else {
                    ib5Var.l();
                    return;
                }
            case 4:
                Editable text = dd5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = gw6.d0(dd5Var.a).Y(new CharSequence[]{text}, true, true);
                dd5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = dd5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    dd5Var.F1.A0(0, A0, null);
                }
                ib5 ib5Var2 = dd5Var.w1;
                gw3 gw3Var = ib5Var2.a;
                gw3Var.requestFocus();
                mw3 mw3Var = ib5Var2.Q;
                if (mw3Var != null) {
                    ((w22) ((rfd) mw3Var).a).v(gw3Var);
                    return;
                } else {
                    ol.F3(gw3Var);
                    return;
                }
            case 6:
                le2 le2Var2 = dd5Var.P2;
                if (le2Var2 != null && !le2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(dd5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                dd5Var.V0(false);
                return;
            case 7:
                le2 le2Var3 = dd5Var.P2;
                if (le2Var3 != null && le2Var3.w) {
                    dd5Var.w1(dd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                le2 le2Var4 = dd5Var.P2;
                if (le2Var4 != null && le2Var4.w) {
                    dd5Var.w1(dd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = dd5Var.N3;
                k79 k79Var = dd5Var.s4;
                ya5 ya5Var = dd5Var.P3;
                fw3 fw3Var = ya5Var.i0;
                if (ya5Var.h0) {
                    ol.r(fw3Var);
                }
                ol.e3(fw3Var, 3000L);
                ya5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (dd5Var.t4 == 18) {
                        dd5Var.t4 = (byte) 39;
                        k79Var.L(39);
                        k79Var.start();
                    } else {
                        k79Var.J(0, false, false);
                        dd5Var.t4 = (byte) 18;
                        k79Var.L(18);
                        k79Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ee5 ee5Var = (ee5) arrayList.get(i2);
                        me2 me2Var = ee5Var.x;
                        if (me2Var.a.self && !me2Var.b) {
                            ae5 ae5Var = ee5Var.a;
                            if (ee5Var.H0 == null) {
                                ee5Var.I0 = false;
                                ImageView imageView = ee5Var.x0;
                                if (imageView == null) {
                                    ee5Var.x0 = new ImageView(ee5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (ae5Var.d.c.P) {
                                    Bitmap bitmap = ae5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        ee5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    ee5Var.x0.setAlpha(0.0f);
                                } else {
                                    ee5Var.x0.setAlpha(1.0f);
                                }
                                if (ee5Var.x0.getParent() == null) {
                                    ae5Var.addView(ee5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) ee5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ee5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new yd5(ee5Var, (byte) 1));
                                ee5Var.H0.addListener(new ce5(ee5Var, (byte) 2));
                                ee5Var.H0.setDuration(400L);
                                ee5Var.H0.setInterpolator(j63.f);
                                ee5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (dd5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                dd5Var.j5 = Integer.valueOf(i);
                dd5Var.G1(true, true);
                dd5Var.j5 = null;
                ol.d3(new ix1(dd5Var, i, (byte) 1));
                return;
            case 11:
                r7 r7Var = dd5Var.X2;
                a8 a8Var = dd5Var.l3;
                a8 a8Var2 = dd5Var.m3;
                a8 a8Var3 = dd5Var.c3;
                le2 le2Var5 = dd5Var.P2;
                if (le2Var5 != null && !dd5Var.P3.b) {
                    if (le2Var5.b.join_muted) {
                        int i3 = wtb.Yg;
                        a8Var.d(wtb.w0(null, i3, false), wtb.w0(null, i3, false));
                        a8Var.setChecked(false);
                        int i4 = wtb.nh;
                        a8Var2.d(wtb.w0(null, i4, false), wtb.w0(null, i4, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i5 = wtb.nh;
                        a8Var.d(wtb.w0(null, i5, false), wtb.w0(null, i5, false));
                        a8Var.setChecked(true);
                        int i6 = wtb.Yg;
                        a8Var2.d(wtb.w0(null, i6, false), wtb.w0(null, i6, false));
                        a8Var2.setChecked(false);
                    }
                    dd5Var.a2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(2131232433);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = of6.M0(2131743141, null);
                            }
                            a8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743138;
                            int i8 = 2131232436;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232434;
                                }
                                a8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743139;
                                }
                                a8Var3.setSubtext(of6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(2131232438);
                                    a8Var3.setSubtext(of6.M0(2131743137, null));
                                } else {
                                    a8Var3.setIcon(2131232436);
                                    a8Var3.setSubtext(of6.M0(2131743138, null));
                                }
                            }
                        }
                    }
                    dd5Var.z1();
                    r7Var.U(null, null);
                    return;
                }
                return;
            default:
                le5.g0 = false;
                dd5Var.dismiss();
                return;
        }
    }
}
