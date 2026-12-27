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
public final class ci5 implements View.OnClickListener {
    public final byte a;
    public final pl5 b;

    public ci5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = pl5Var.a2;
                    if (launchActivity != null) {
                        pl5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                pl5Var.a3.p();
                pl5Var.a2.u0(new z7b());
                pl5Var.dismiss();
                return;
            case 2:
                wg2 wg2Var = pl5Var.S2;
                if (wg2Var != null && wg2Var.w) {
                    pl5Var.x1(pl5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                uj5 uj5Var = pl5Var.z1;
                if (uj5Var.o()) {
                    uj5Var.k();
                    return;
                } else {
                    uj5Var.l();
                    return;
                }
            case 4:
                Editable text = pl5Var.z1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = q57.e0(pl5Var.a).Z(new CharSequence[]{text}, true, true);
                pl5Var.p1(tL_textWithEntities);
                return;
            case 5:
                int B0 = pl5Var.B0();
                if (B0 > 0 && B0 != Integer.MAX_VALUE) {
                    pl5Var.I1.C0(0, B0, null);
                }
                uj5 uj5Var2 = pl5Var.z1;
                v04 v04Var = uj5Var2.a;
                v04Var.requestFocus();
                a14 a14Var = uj5Var2.T;
                if (a14Var != null) {
                    ((t42) ((mgf) a14Var).b).v(v04Var);
                    return;
                } else {
                    an.J3(v04Var);
                    return;
                }
            case 6:
                wg2 wg2Var2 = pl5Var.S2;
                if (wg2Var2 != null && !wg2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pl5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                pl5Var.W0(false);
                return;
            case 7:
                wg2 wg2Var3 = pl5Var.S2;
                if (wg2Var3 != null && wg2Var3.w) {
                    pl5Var.x1(pl5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                wg2 wg2Var4 = pl5Var.S2;
                if (wg2Var4 != null && wg2Var4.w) {
                    pl5Var.x1(pl5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = pl5Var.Q3;
                qj9 qj9Var = pl5Var.v4;
                kj5 kj5Var = pl5Var.S3;
                u04 u04Var = kj5Var.l0;
                if (kj5Var.k0) {
                    an.r(u04Var);
                }
                an.i3(u04Var, 3000L);
                kj5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (pl5Var.w4 == 18) {
                        pl5Var.w4 = (byte) 39;
                        qj9Var.L(39);
                        qj9Var.start();
                    } else {
                        qj9Var.J(0, false, false);
                        pl5Var.w4 = (byte) 18;
                        qj9Var.L(18);
                        qj9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        pm5 pm5Var = (pm5) arrayList.get(i2);
                        xg2 xg2Var = pm5Var.x;
                        if (xg2Var.a.self && !xg2Var.b) {
                            lm5 lm5Var = pm5Var.a;
                            if (pm5Var.K0 == null) {
                                pm5Var.L0 = false;
                                ImageView imageView = pm5Var.A0;
                                if (imageView == null) {
                                    pm5Var.A0 = new ImageView(pm5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (lm5Var.d.c.S) {
                                    Bitmap bitmap = lm5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        pm5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    pm5Var.A0.setAlpha(0.0f);
                                } else {
                                    pm5Var.A0.setAlpha(1.0f);
                                }
                                if (pm5Var.A0.getParent() == null) {
                                    lm5Var.addView(pm5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) pm5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                pm5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new km5(pm5Var, (byte) 1));
                                pm5Var.K0.addListener(new nm5(pm5Var, (byte) 2));
                                pm5Var.K0.setDuration(400L);
                                pm5Var.K0.setInterpolator(d93.f);
                                pm5Var.K0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (pl5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                pl5Var.m5 = Integer.valueOf(i);
                pl5Var.H1(true, true);
                pl5Var.m5 = null;
                an.h3(new dz1(pl5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = pl5Var.a3;
                c8 c8Var = pl5Var.o3;
                c8 c8Var2 = pl5Var.p3;
                c8 c8Var3 = pl5Var.f3;
                wg2 wg2Var5 = pl5Var.S2;
                if (wg2Var5 != null && !pl5Var.S3.b) {
                    if (wg2Var5.b.join_muted) {
                        int i3 = ord.Qg;
                        c8Var.d(ord.v0(null, i3, false), ord.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = ord.fh;
                        c8Var2.d(ord.v0(null, i4, false), ord.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = ord.fh;
                        c8Var.d(ord.v0(null, i5, false), ord.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = ord.Qg;
                        c8Var2.d(ord.v0(null, i6, false), ord.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    pl5Var.d2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232440);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = qo6.M0(2131742948, null);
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
                                c8Var3.setSubtext(qo6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232445);
                                    c8Var3.setSubtext(qo6.M0(2131742944, null));
                                } else {
                                    c8Var3.setIcon(2131232443);
                                    c8Var3.setSubtext(qo6.M0(2131742945, null));
                                }
                            }
                        }
                    }
                    pl5Var.A1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                wm5.j0 = false;
                pl5Var.dismiss();
                return;
        }
    }
}
