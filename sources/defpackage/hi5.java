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
public final class hi5 implements View.OnClickListener {
    public final byte a;
    public final ul5 b;

    public hi5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        ul5 ul5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = ul5Var.a2;
                    if (launchActivity != null) {
                        ul5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ul5Var.a3.p();
                ul5Var.a2.u0(new h7b());
                ul5Var.dismiss();
                return;
            case 2:
                dh2 dh2Var = ul5Var.S2;
                if (dh2Var != null && dh2Var.w) {
                    ul5Var.x1(ul5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                zj5 zj5Var = ul5Var.z1;
                if (zj5Var.o()) {
                    zj5Var.k();
                    return;
                } else {
                    zj5Var.l();
                    return;
                }
            case 4:
                Editable text = ul5Var.z1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = i57.e0(ul5Var.a).Z(new CharSequence[]{text}, true, true);
                ul5Var.p1(tL_textWithEntities);
                return;
            case 5:
                int B0 = ul5Var.B0();
                if (B0 > 0 && B0 != Integer.MAX_VALUE) {
                    ul5Var.I1.C0(0, B0, null);
                }
                zj5 zj5Var2 = ul5Var.z1;
                y04 y04Var = zj5Var2.a;
                y04Var.requestFocus();
                d14 d14Var = zj5Var2.T;
                if (d14Var != null) {
                    ((y42) ((wvd) d14Var).b).v(y04Var);
                    return;
                } else {
                    cn.I3(y04Var);
                    return;
                }
            case 6:
                dh2 dh2Var2 = ul5Var.S2;
                if (dh2Var2 != null && !dh2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ul5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                ul5Var.W0(false);
                return;
            case 7:
                dh2 dh2Var3 = ul5Var.S2;
                if (dh2Var3 != null && dh2Var3.w) {
                    ul5Var.x1(ul5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                dh2 dh2Var4 = ul5Var.S2;
                if (dh2Var4 != null && dh2Var4.w) {
                    ul5Var.x1(ul5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = ul5Var.Q3;
                vi9 vi9Var = ul5Var.v4;
                pj5 pj5Var = ul5Var.S3;
                x04 x04Var = pj5Var.l0;
                if (pj5Var.k0) {
                    cn.r(x04Var);
                }
                cn.h3(x04Var, 3000L);
                pj5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (ul5Var.w4 == 18) {
                        ul5Var.w4 = (byte) 39;
                        vi9Var.L(39);
                        vi9Var.start();
                    } else {
                        vi9Var.J(0, false, false);
                        ul5Var.w4 = (byte) 18;
                        vi9Var.L(18);
                        vi9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        um5 um5Var = (um5) arrayList.get(i2);
                        eh2 eh2Var = um5Var.x;
                        if (eh2Var.a.self && !eh2Var.b) {
                            qm5 qm5Var = um5Var.a;
                            if (um5Var.K0 == null) {
                                um5Var.L0 = false;
                                ImageView imageView = um5Var.A0;
                                if (imageView == null) {
                                    um5Var.A0 = new ImageView(um5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (qm5Var.d.c.S) {
                                    Bitmap bitmap = qm5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        um5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    um5Var.A0.setAlpha(0.0f);
                                } else {
                                    um5Var.A0.setAlpha(1.0f);
                                }
                                if (um5Var.A0.getParent() == null) {
                                    qm5Var.addView(um5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) um5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                um5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new pm5(um5Var, (byte) 1));
                                um5Var.K0.addListener(new sm5(um5Var, (byte) 2));
                                um5Var.K0.setDuration(400L);
                                um5Var.K0.setInterpolator(k93.f);
                                um5Var.K0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (ul5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                ul5Var.m5 = Integer.valueOf(i);
                ul5Var.H1(true, true);
                ul5Var.m5 = null;
                cn.g3(new iz1(ul5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = ul5Var.a3;
                c8 c8Var = ul5Var.o3;
                c8 c8Var2 = ul5Var.p3;
                c8 c8Var3 = ul5Var.f3;
                dh2 dh2Var5 = ul5Var.S2;
                if (dh2Var5 != null && !ul5Var.S3.b) {
                    if (dh2Var5.b.join_muted) {
                        int i3 = d7c.Qg;
                        c8Var.d(d7c.v0(null, i3, false), d7c.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = d7c.fh;
                        c8Var2.d(d7c.v0(null, i4, false), d7c.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = d7c.fh;
                        c8Var.d(d7c.v0(null, i5, false), d7c.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = d7c.Qg;
                        c8Var2.d(d7c.v0(null, i6, false), d7c.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    ul5Var.d2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232440);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = uo6.M0(2131742948, null);
                            }
                            c8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131742945;
                            int i8 = 2131232443;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232441;
                                }
                                c8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131742946;
                                }
                                c8Var3.setSubtext(uo6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232445);
                                    c8Var3.setSubtext(uo6.M0(2131742944, null));
                                } else {
                                    c8Var3.setIcon(2131232443);
                                    c8Var3.setSubtext(uo6.M0(2131742945, null));
                                }
                            }
                        }
                    }
                    ul5Var.A1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                bn5.j0 = false;
                ul5Var.dismiss();
                return;
        }
    }
}
