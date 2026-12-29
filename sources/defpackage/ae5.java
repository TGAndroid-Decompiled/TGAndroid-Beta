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
public final class ae5 implements View.OnClickListener {
    public final byte a;
    public final og5 b;

    public ae5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                r7 r7Var = og5Var.a3;
                a8 a8Var = og5Var.o3;
                a8 a8Var2 = og5Var.p3;
                a8 a8Var3 = og5Var.f3;
                oe2 oe2Var = og5Var.S2;
                if (oe2Var != null && !og5Var.S3.b) {
                    if (oe2Var.b.join_muted) {
                        int i2 = yle.Qg;
                        a8Var.d(yle.v0(null, i2, false), yle.v0(null, i2, false));
                        a8Var.setChecked(false);
                        int i3 = yle.fh;
                        a8Var2.d(yle.v0(null, i3, false), yle.v0(null, i3, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i4 = yle.fh;
                        a8Var.d(yle.v0(null, i4, false), yle.v0(null, i4, false));
                        a8Var.setChecked(true);
                        int i5 = yle.Qg;
                        a8Var2.d(yle.v0(null, i5, false), yle.v0(null, i5, false));
                        a8Var2.setChecked(false);
                    }
                    og5Var.d2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(2131232440);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = fj6.M0(2131742913, null);
                            }
                            a8Var3.setSubtext(M0);
                        } else {
                            int i6 = 2131742910;
                            int i7 = 2131232443;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131232441;
                                }
                                a8Var3.setIcon(i7);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i6 = 2131742911;
                                }
                                a8Var3.setSubtext(fj6.M0(i6, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(2131232445);
                                    a8Var3.setSubtext(fj6.M0(2131742909, null));
                                } else {
                                    a8Var3.setIcon(2131232443);
                                    a8Var3.setSubtext(fj6.M0(2131742910, null));
                                }
                            }
                        }
                    }
                    og5Var.A1();
                    r7Var.V(null, null);
                    return;
                }
                return;
            case 1:
                th5.j0 = false;
                og5Var.dismiss();
                return;
            case 2:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = og5Var.a2;
                    if (launchActivity != null) {
                        og5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                og5Var.a3.p();
                og5Var.a2.u0(new sya());
                og5Var.dismiss();
                return;
            case 4:
                oe2 oe2Var2 = og5Var.S2;
                if (oe2Var2 != null && oe2Var2.w) {
                    og5Var.x1(og5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 5:
                ef5 ef5Var = og5Var.z1;
                if (ef5Var.o()) {
                    ef5Var.k();
                    return;
                } else {
                    ef5Var.l();
                    return;
                }
            case 6:
                Editable text = og5Var.z1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = zz6.e0(og5Var.a).Z(new CharSequence[]{text}, true, true);
                og5Var.p1(tL_textWithEntities);
                return;
            case 7:
                int B0 = og5Var.B0();
                if (B0 > 0 && B0 != Integer.MAX_VALUE) {
                    og5Var.I1.C0(0, B0, null);
                }
                ef5 ef5Var2 = og5Var.z1;
                ux3 ux3Var = ef5Var2.a;
                ux3Var.requestFocus();
                zx3 zx3Var = ef5Var2.T;
                if (zx3Var != null) {
                    ((w22) ((kq6) zx3Var).b).v(ux3Var);
                    return;
                } else {
                    nm.J3(ux3Var);
                    return;
                }
            case 8:
                oe2 oe2Var3 = og5Var.S2;
                if (oe2Var3 != null && !oe2Var3.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(og5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                og5Var.W0(false);
                return;
            case 9:
                oe2 oe2Var4 = og5Var.S2;
                if (oe2Var4 != null && oe2Var4.w) {
                    og5Var.x1(og5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 10:
                oe2 oe2Var5 = og5Var.S2;
                if (oe2Var5 != null && oe2Var5.w) {
                    og5Var.x1(og5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 11:
                ArrayList arrayList = og5Var.Q3;
                ic9 ic9Var = og5Var.v4;
                ye5 ye5Var = og5Var.S3;
                ru3 ru3Var = ye5Var.l0;
                if (ye5Var.k0) {
                    nm.r(ru3Var);
                }
                nm.i3(ru3Var, 3000L);
                ye5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (og5Var.w4 == 18) {
                        og5Var.w4 = (byte) 39;
                        ic9Var.L(39);
                        ic9Var.start();
                    } else {
                        ic9Var.J(0, false, false);
                        og5Var.w4 = (byte) 18;
                        ic9Var.L(18);
                        ic9Var.start();
                    }
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        nh5 nh5Var = (nh5) arrayList.get(i8);
                        pe2 pe2Var = nh5Var.x;
                        if (pe2Var.a.self && !pe2Var.b) {
                            jh5 jh5Var = nh5Var.a;
                            if (nh5Var.K0 == null) {
                                nh5Var.L0 = false;
                                ImageView imageView = nh5Var.A0;
                                if (imageView == null) {
                                    nh5Var.A0 = new ImageView(nh5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (jh5Var.d.c.S) {
                                    Bitmap bitmap = jh5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        nh5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    nh5Var.A0.setAlpha(0.0f);
                                } else {
                                    nh5Var.A0.setAlpha(1.0f);
                                }
                                if (nh5Var.A0.getParent() == null) {
                                    jh5Var.addView(nh5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) nh5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                nh5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new ih5(nh5Var, (byte) 1));
                                nh5Var.K0.addListener(new lh5(nh5Var, (byte) 2));
                                nh5Var.K0.setDuration(400L);
                                nh5Var.K0.setInterpolator(i63.f);
                                nh5Var.K0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                if (og5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                og5Var.m5 = Integer.valueOf(i);
                og5Var.H1(true, true);
                og5Var.m5 = null;
                nm.h3(new jx1(og5Var, i, (byte) 1));
                return;
        }
    }
}
