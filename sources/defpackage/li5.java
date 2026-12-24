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
public final class li5 implements View.OnClickListener {
    public final byte a;
    public final yl5 b;

    public li5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = yl5Var.a2;
                    if (launchActivity != null) {
                        yl5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yl5Var.a3.p();
                yl5Var.a2.u0(new g8b());
                yl5Var.dismiss();
                return;
            case 2:
                fh2 fh2Var = yl5Var.S2;
                if (fh2Var != null && fh2Var.w) {
                    yl5Var.x1(yl5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                dk5 dk5Var = yl5Var.z1;
                if (dk5Var.o()) {
                    dk5Var.k();
                    return;
                } else {
                    dk5Var.l();
                    return;
                }
            case 4:
                Editable text = yl5Var.z1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = x57.e0(yl5Var.a).Z(new CharSequence[]{text}, true, true);
                yl5Var.p1(tL_textWithEntities);
                return;
            case 5:
                int B0 = yl5Var.B0();
                if (B0 > 0 && B0 != Integer.MAX_VALUE) {
                    yl5Var.I1.C0(0, B0, null);
                }
                dk5 dk5Var2 = yl5Var.z1;
                a14 a14Var = dk5Var2.a;
                a14Var.requestFocus();
                f14 f14Var = dk5Var2.T;
                if (f14Var != null) {
                    ((a52) ((fxd) f14Var).b).v(a14Var);
                    return;
                } else {
                    cn.I3(a14Var);
                    return;
                }
            case 6:
                fh2 fh2Var2 = yl5Var.S2;
                if (fh2Var2 != null && !fh2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(yl5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                yl5Var.W0(false);
                return;
            case 7:
                fh2 fh2Var3 = yl5Var.S2;
                if (fh2Var3 != null && fh2Var3.w) {
                    yl5Var.x1(yl5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                fh2 fh2Var4 = yl5Var.S2;
                if (fh2Var4 != null && fh2Var4.w) {
                    yl5Var.x1(yl5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = yl5Var.Q3;
                vj9 vj9Var = yl5Var.v4;
                tj5 tj5Var = yl5Var.S3;
                z04 z04Var = tj5Var.l0;
                if (tj5Var.k0) {
                    cn.r(z04Var);
                }
                cn.h3(z04Var, 3000L);
                tj5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (yl5Var.w4 == 18) {
                        yl5Var.w4 = (byte) 39;
                        vj9Var.L(39);
                        vj9Var.start();
                    } else {
                        vj9Var.J(0, false, false);
                        yl5Var.w4 = (byte) 18;
                        vj9Var.L(18);
                        vj9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ym5 ym5Var = (ym5) arrayList.get(i2);
                        gh2 gh2Var = ym5Var.x;
                        if (gh2Var.a.self && !gh2Var.b) {
                            um5 um5Var = ym5Var.a;
                            if (ym5Var.K0 == null) {
                                ym5Var.L0 = false;
                                ImageView imageView = ym5Var.A0;
                                if (imageView == null) {
                                    ym5Var.A0 = new ImageView(ym5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (um5Var.d.c.S) {
                                    Bitmap bitmap = um5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        ym5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    ym5Var.A0.setAlpha(0.0f);
                                } else {
                                    ym5Var.A0.setAlpha(1.0f);
                                }
                                if (ym5Var.A0.getParent() == null) {
                                    um5Var.addView(ym5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) ym5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ym5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new tm5(ym5Var, (byte) 1));
                                ym5Var.K0.addListener(new wm5(ym5Var, (byte) 2));
                                ym5Var.K0.setDuration(400L);
                                ym5Var.K0.setInterpolator(m93.f);
                                ym5Var.K0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (yl5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                yl5Var.m5 = Integer.valueOf(i);
                yl5Var.H1(true, true);
                yl5Var.m5 = null;
                cn.g3(new kz1(yl5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = yl5Var.a3;
                c8 c8Var = yl5Var.o3;
                c8 c8Var2 = yl5Var.p3;
                c8 c8Var3 = yl5Var.f3;
                fh2 fh2Var5 = yl5Var.S2;
                if (fh2Var5 != null && !yl5Var.S3.b) {
                    if (fh2Var5.b.join_muted) {
                        int i3 = l8c.Qg;
                        c8Var.d(l8c.v0(null, i3, false), l8c.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = l8c.fh;
                        c8Var2.d(l8c.v0(null, i4, false), l8c.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = l8c.fh;
                        c8Var.d(l8c.v0(null, i5, false), l8c.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = l8c.Qg;
                        c8Var2.d(l8c.v0(null, i6, false), l8c.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    yl5Var.d2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232440);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = xo6.M0(2131742945, null);
                            }
                            c8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131742942;
                            int i8 = 2131232443;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232441;
                                }
                                c8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131742943;
                                }
                                c8Var3.setSubtext(xo6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232445);
                                    c8Var3.setSubtext(xo6.M0(2131742941, null));
                                } else {
                                    c8Var3.setIcon(2131232443);
                                    c8Var3.setSubtext(xo6.M0(2131742942, null));
                                }
                            }
                        }
                    }
                    yl5Var.A1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                fn5.j0 = false;
                yl5Var.dismiss();
                return;
        }
    }
}
