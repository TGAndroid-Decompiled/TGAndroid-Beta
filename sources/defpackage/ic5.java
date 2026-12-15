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
public final class ic5 implements View.OnClickListener {
    public final byte a;
    public final uf5 b;

    public ic5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = uf5Var.X1;
                    if (launchActivity != null) {
                        uf5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                uf5Var.X2.p();
                uf5Var.X1.t0(new lya());
                uf5Var.dismiss();
                return;
            case 2:
                ze2 ze2Var = uf5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    uf5Var.w1(uf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                ae5 ae5Var = uf5Var.w1;
                if (ae5Var.o()) {
                    ae5Var.k();
                    return;
                } else {
                    ae5Var.l();
                    return;
                }
            case 4:
                Editable text = uf5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = py6.d0(uf5Var.a).Y(new CharSequence[]{text}, true, true);
                uf5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = uf5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    uf5Var.F1.B0(0, A0, null);
                }
                ae5 ae5Var2 = uf5Var.w1;
                ex3 ex3Var = ae5Var2.a;
                ex3Var.requestFocus();
                kx3 kx3Var = ae5Var2.Q;
                if (kx3Var != null) {
                    ((b32) ((akd) kx3Var).a).w(ex3Var);
                    return;
                } else {
                    bm.H3(ex3Var);
                    return;
                }
            case 6:
                ze2 ze2Var2 = uf5Var.P2;
                if (ze2Var2 != null && !ze2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(uf5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                uf5Var.V0(false);
                return;
            case 7:
                ze2 ze2Var3 = uf5Var.P2;
                if (ze2Var3 != null && ze2Var3.w) {
                    uf5Var.w1(uf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                ze2 ze2Var4 = uf5Var.P2;
                if (ze2Var4 != null && ze2Var4.w) {
                    uf5Var.w1(uf5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = uf5Var.N3;
                db9 db9Var = uf5Var.s4;
                qd5 qd5Var = uf5Var.P3;
                dx3 dx3Var = qd5Var.i0;
                if (qd5Var.h0) {
                    bm.r(dx3Var);
                }
                bm.g3(dx3Var, 3000L);
                qd5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (uf5Var.t4 == 18) {
                        uf5Var.t4 = (byte) 39;
                        db9Var.L(39);
                        db9Var.start();
                    } else {
                        db9Var.J(0, false, false);
                        uf5Var.t4 = (byte) 18;
                        db9Var.L(18);
                        db9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        vg5 vg5Var = (vg5) arrayList.get(i2);
                        af2 af2Var = vg5Var.x;
                        if (af2Var.a.self && !af2Var.b) {
                            rg5 rg5Var = vg5Var.a;
                            if (vg5Var.H0 == null) {
                                vg5Var.I0 = false;
                                ImageView imageView = vg5Var.x0;
                                if (imageView == null) {
                                    vg5Var.x0 = new ImageView(vg5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (rg5Var.d.c.P) {
                                    Bitmap bitmap = rg5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        vg5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    vg5Var.x0.setAlpha(0.0f);
                                } else {
                                    vg5Var.x0.setAlpha(1.0f);
                                }
                                if (vg5Var.x0.getParent() == null) {
                                    rg5Var.addView(vg5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) vg5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                vg5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new pg5(vg5Var, (byte) 1));
                                vg5Var.H0.addListener(new tg5(vg5Var, (byte) 2));
                                vg5Var.H0.setDuration(400L);
                                vg5Var.H0.setInterpolator(f73.f);
                                vg5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (uf5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                uf5Var.j5 = Integer.valueOf(i);
                uf5Var.G1(true, true);
                uf5Var.j5 = null;
                bm.f3(new ox1(uf5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = uf5Var.X2;
                c8 c8Var = uf5Var.l3;
                c8 c8Var2 = uf5Var.m3;
                c8 c8Var3 = uf5Var.c3;
                ze2 ze2Var5 = uf5Var.P2;
                if (ze2Var5 != null && !uf5Var.P3.b) {
                    if (ze2Var5.b.join_muted) {
                        int i3 = cyb.Qg;
                        c8Var.d(cyb.v0(null, i3, false), cyb.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = cyb.fh;
                        c8Var2.d(cyb.v0(null, i4, false), cyb.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = cyb.fh;
                        c8Var.d(cyb.v0(null, i5, false), cyb.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = cyb.Qg;
                        c8Var2.d(cyb.v0(null, i6, false), cyb.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    uf5Var.a2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232435);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = hi6.M0(2131743057, null);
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
                                c8Var3.setSubtext(hi6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232440);
                                    c8Var3.setSubtext(hi6.M0(2131743053, null));
                                } else {
                                    c8Var3.setIcon(2131232438);
                                    c8Var3.setSubtext(hi6.M0(2131743054, null));
                                }
                            }
                        }
                    }
                    uf5Var.z1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                ch5.g0 = false;
                uf5Var.dismiss();
                return;
        }
    }
}
