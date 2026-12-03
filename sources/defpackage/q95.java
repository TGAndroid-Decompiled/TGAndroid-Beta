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
public final class q95 implements View.OnClickListener {
    public final byte a;
    public final fd5 b;

    public q95(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = fd5Var.X1;
                    if (launchActivity != null) {
                        fd5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fd5Var.X2.p();
                fd5Var.X1.t0(new oua());
                fd5Var.dismiss();
                return;
            case 2:
                me2 me2Var = fd5Var.P2;
                if (me2Var != null && me2Var.w) {
                    fd5Var.w1(fd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                kb5 kb5Var = fd5Var.w1;
                if (kb5Var.o()) {
                    kb5Var.k();
                    return;
                } else {
                    kb5Var.l();
                    return;
                }
            case 4:
                Editable text = fd5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = iw6.d0(fd5Var.a).Y(new CharSequence[]{text}, true, true);
                fd5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = fd5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    fd5Var.F1.A0(0, A0, null);
                }
                kb5 kb5Var2 = fd5Var.w1;
                hw3 hw3Var = kb5Var2.a;
                hw3Var.requestFocus();
                nw3 nw3Var = kb5Var2.Q;
                if (nw3Var != null) {
                    ((x22) ((rfd) nw3Var).a).v(hw3Var);
                    return;
                } else {
                    pl.G3(hw3Var);
                    return;
                }
            case 6:
                me2 me2Var2 = fd5Var.P2;
                if (me2Var2 != null && !me2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(fd5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                fd5Var.V0(false);
                return;
            case 7:
                me2 me2Var3 = fd5Var.P2;
                if (me2Var3 != null && me2Var3.w) {
                    fd5Var.w1(fd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                me2 me2Var4 = fd5Var.P2;
                if (me2Var4 != null && me2Var4.w) {
                    fd5Var.w1(fd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = fd5Var.N3;
                l79 l79Var = fd5Var.s4;
                ab5 ab5Var = fd5Var.P3;
                gw3 gw3Var = ab5Var.i0;
                if (ab5Var.h0) {
                    pl.r(gw3Var);
                }
                pl.f3(gw3Var, 3000L);
                ab5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (fd5Var.t4 == 18) {
                        fd5Var.t4 = (byte) 39;
                        l79Var.L(39);
                        l79Var.start();
                    } else {
                        l79Var.J(0, false, false);
                        fd5Var.t4 = (byte) 18;
                        l79Var.L(18);
                        l79Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ge5 ge5Var = (ge5) arrayList.get(i2);
                        ne2 ne2Var = ge5Var.x;
                        if (ne2Var.a.self && !ne2Var.b) {
                            ce5 ce5Var = ge5Var.a;
                            if (ge5Var.H0 == null) {
                                ge5Var.I0 = false;
                                ImageView imageView = ge5Var.x0;
                                if (imageView == null) {
                                    ge5Var.x0 = new ImageView(ge5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (ce5Var.d.c.P) {
                                    Bitmap bitmap = ce5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        ge5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    ge5Var.x0.setAlpha(0.0f);
                                } else {
                                    ge5Var.x0.setAlpha(1.0f);
                                }
                                if (ge5Var.x0.getParent() == null) {
                                    ce5Var.addView(ge5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) ge5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ge5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new ae5(ge5Var, (byte) 1));
                                ge5Var.H0.addListener(new ee5(ge5Var, (byte) 2));
                                ge5Var.H0.setDuration(400L);
                                ge5Var.H0.setInterpolator(k63.f);
                                ge5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (fd5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                fd5Var.j5 = Integer.valueOf(i);
                fd5Var.G1(true, true);
                fd5Var.j5 = null;
                pl.e3(new jx1(fd5Var, i, (byte) 1));
                return;
            case 11:
                r7 r7Var = fd5Var.X2;
                a8 a8Var = fd5Var.l3;
                a8 a8Var2 = fd5Var.m3;
                a8 a8Var3 = fd5Var.c3;
                me2 me2Var5 = fd5Var.P2;
                if (me2Var5 != null && !fd5Var.P3.b) {
                    if (me2Var5.b.join_muted) {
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
                    fd5Var.a2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(2131232433);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = qf6.M0(2131743139, null);
                            }
                            a8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743136;
                            int i8 = 2131232436;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232434;
                                }
                                a8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743137;
                                }
                                a8Var3.setSubtext(qf6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(2131232438);
                                    a8Var3.setSubtext(qf6.M0(2131743135, null));
                                } else {
                                    a8Var3.setIcon(2131232436);
                                    a8Var3.setSubtext(qf6.M0(2131743136, null));
                                }
                            }
                        }
                    }
                    fd5Var.z1();
                    r7Var.U(null, null);
                    return;
                }
                return;
            default:
                ne5.g0 = false;
                fd5Var.dismiss();
                return;
        }
    }
}
