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
public final class uc5 implements View.OnClickListener {
    public final byte a;
    public final jg5 b;

    public uc5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = jg5Var.X1;
                    if (launchActivity != null) {
                        jg5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                jg5Var.X2.p();
                jg5Var.X1.u0(new m0b());
                jg5Var.dismiss();
                return;
            case 2:
                ze2 ze2Var = jg5Var.P2;
                if (ze2Var != null && ze2Var.w) {
                    jg5Var.x1(jg5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                ne5 ne5Var = jg5Var.w1;
                if (ne5Var.o()) {
                    ne5Var.k();
                    return;
                } else {
                    ne5Var.l();
                    return;
                }
            case 4:
                Editable text = jg5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = uz6.e0(jg5Var.a).Z(new CharSequence[]{text}, true, true);
                jg5Var.p1(tL_textWithEntities);
                return;
            case 5:
                int B0 = jg5Var.B0();
                if (B0 > 0 && B0 != Integer.MAX_VALUE) {
                    jg5Var.F1.C0(0, B0, null);
                }
                ne5 ne5Var2 = jg5Var.w1;
                hx3 hx3Var = ne5Var2.a;
                hx3Var.requestFocus();
                mx3 mx3Var = ne5Var2.Q;
                if (mx3Var != null) {
                    ((u22) ((mnd) mx3Var).b).v(hx3Var);
                    return;
                } else {
                    bm.I3(hx3Var);
                    return;
                }
            case 6:
                ze2 ze2Var2 = jg5Var.P2;
                if (ze2Var2 != null && !ze2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(jg5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                jg5Var.W0(false);
                return;
            case 7:
                ze2 ze2Var3 = jg5Var.P2;
                if (ze2Var3 != null && ze2Var3.w) {
                    jg5Var.x1(jg5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                ze2 ze2Var4 = jg5Var.P2;
                if (ze2Var4 != null && ze2Var4.w) {
                    jg5Var.x1(jg5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = jg5Var.N3;
                cd9 cd9Var = jg5Var.s4;
                de5 de5Var = jg5Var.P3;
                gx3 gx3Var = de5Var.i0;
                if (de5Var.h0) {
                    bm.r(gx3Var);
                }
                bm.h3(gx3Var, 3000L);
                de5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (jg5Var.t4 == 18) {
                        jg5Var.t4 = (byte) 39;
                        cd9Var.L(39);
                        cd9Var.start();
                    } else {
                        cd9Var.J(0, false, false);
                        jg5Var.t4 = (byte) 18;
                        cd9Var.L(18);
                        cd9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        jh5 jh5Var = (jh5) arrayList.get(i2);
                        af2 af2Var = jh5Var.x;
                        if (af2Var.a.self && !af2Var.b) {
                            fh5 fh5Var = jh5Var.a;
                            if (jh5Var.H0 == null) {
                                jh5Var.I0 = false;
                                ImageView imageView = jh5Var.x0;
                                if (imageView == null) {
                                    jh5Var.x0 = new ImageView(jh5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (fh5Var.d.c.P) {
                                    Bitmap bitmap = fh5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        jh5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    jh5Var.x0.setAlpha(0.0f);
                                } else {
                                    jh5Var.x0.setAlpha(1.0f);
                                }
                                if (jh5Var.x0.getParent() == null) {
                                    fh5Var.addView(jh5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) jh5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                jh5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new eh5(jh5Var, (byte) 1));
                                jh5Var.H0.addListener(new hh5(jh5Var, (byte) 2));
                                jh5Var.H0.setDuration(400L);
                                jh5Var.H0.setInterpolator(a73.f);
                                jh5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (jg5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                jg5Var.j5 = Integer.valueOf(i);
                jg5Var.H1(true, true);
                jg5Var.j5 = null;
                bm.g3(new hx1(jg5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = jg5Var.X2;
                c8 c8Var = jg5Var.l3;
                c8 c8Var2 = jg5Var.m3;
                c8 c8Var3 = jg5Var.c3;
                ze2 ze2Var5 = jg5Var.P2;
                if (ze2Var5 != null && !jg5Var.P3.b) {
                    if (ze2Var5.b.join_muted) {
                        int i3 = p0c.Qg;
                        c8Var.d(p0c.v0(null, i3, false), p0c.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = p0c.fh;
                        c8Var2.d(p0c.v0(null, i4, false), p0c.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = p0c.fh;
                        c8Var.d(p0c.v0(null, i5, false), p0c.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = p0c.Qg;
                        c8Var2.d(p0c.v0(null, i6, false), p0c.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    jg5Var.a2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232439);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = wi6.M0(2131742976, null);
                            }
                            c8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131742973;
                            int i8 = 2131232442;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232440;
                                }
                                c8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131742974;
                                }
                                c8Var3.setSubtext(wi6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232444);
                                    c8Var3.setSubtext(wi6.M0(2131742972, null));
                                } else {
                                    c8Var3.setIcon(2131232442);
                                    c8Var3.setSubtext(wi6.M0(2131742973, null));
                                }
                            }
                        }
                    }
                    jg5Var.A1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                qh5.g0 = false;
                jg5Var.dismiss();
                return;
        }
    }
}
