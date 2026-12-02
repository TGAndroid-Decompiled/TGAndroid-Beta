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
public final class p95 implements View.OnClickListener {
    public final byte a;
    public final ed5 b;

    public p95(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = ed5Var.X1;
                    if (launchActivity != null) {
                        ed5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ed5Var.X2.p();
                ed5Var.X1.t0(new oua());
                ed5Var.dismiss();
                return;
            case 2:
                le2 le2Var = ed5Var.P2;
                if (le2Var != null && le2Var.w) {
                    ed5Var.w1(ed5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                jb5 jb5Var = ed5Var.w1;
                if (jb5Var.o()) {
                    jb5Var.k();
                    return;
                } else {
                    jb5Var.l();
                    return;
                }
            case 4:
                Editable text = ed5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = hw6.d0(ed5Var.a).Y(new CharSequence[]{text}, true, true);
                ed5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = ed5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    ed5Var.F1.A0(0, A0, null);
                }
                jb5 jb5Var2 = ed5Var.w1;
                gw3 gw3Var = jb5Var2.a;
                gw3Var.requestFocus();
                mw3 mw3Var = jb5Var2.Q;
                if (mw3Var != null) {
                    ((w22) ((sfd) mw3Var).a).v(gw3Var);
                    return;
                } else {
                    ol.F3(gw3Var);
                    return;
                }
            case 6:
                le2 le2Var2 = ed5Var.P2;
                if (le2Var2 != null && !le2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ed5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                ed5Var.V0(false);
                return;
            case 7:
                le2 le2Var3 = ed5Var.P2;
                if (le2Var3 != null && le2Var3.w) {
                    ed5Var.w1(ed5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                le2 le2Var4 = ed5Var.P2;
                if (le2Var4 != null && le2Var4.w) {
                    ed5Var.w1(ed5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = ed5Var.N3;
                l79 l79Var = ed5Var.s4;
                za5 za5Var = ed5Var.P3;
                fw3 fw3Var = za5Var.i0;
                if (za5Var.h0) {
                    ol.r(fw3Var);
                }
                ol.e3(fw3Var, 3000L);
                za5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (ed5Var.t4 == 18) {
                        ed5Var.t4 = (byte) 39;
                        l79Var.K(39);
                        l79Var.start();
                    } else {
                        l79Var.I(0, false, false);
                        ed5Var.t4 = (byte) 18;
                        l79Var.K(18);
                        l79Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        fe5 fe5Var = (fe5) arrayList.get(i2);
                        me2 me2Var = fe5Var.x;
                        if (me2Var.a.self && !me2Var.b) {
                            be5 be5Var = fe5Var.a;
                            if (fe5Var.H0 == null) {
                                fe5Var.I0 = false;
                                ImageView imageView = fe5Var.x0;
                                if (imageView == null) {
                                    fe5Var.x0 = new ImageView(fe5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (be5Var.d.c.P) {
                                    Bitmap bitmap = be5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        fe5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    fe5Var.x0.setAlpha(0.0f);
                                } else {
                                    fe5Var.x0.setAlpha(1.0f);
                                }
                                if (fe5Var.x0.getParent() == null) {
                                    be5Var.addView(fe5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) fe5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                fe5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new zd5(fe5Var, (byte) 1));
                                fe5Var.H0.addListener(new de5(fe5Var, (byte) 2));
                                fe5Var.H0.setDuration(400L);
                                fe5Var.H0.setInterpolator(j63.f);
                                fe5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (ed5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                ed5Var.j5 = Integer.valueOf(i);
                ed5Var.G1(true, true);
                ed5Var.j5 = null;
                ol.d3(new ix1(ed5Var, i, (byte) 1));
                return;
            case 11:
                r7 r7Var = ed5Var.X2;
                a8 a8Var = ed5Var.l3;
                a8 a8Var2 = ed5Var.m3;
                a8 a8Var3 = ed5Var.c3;
                le2 le2Var5 = ed5Var.P2;
                if (le2Var5 != null && !ed5Var.P3.b) {
                    if (le2Var5.b.join_muted) {
                        int i3 = xtb.Yg;
                        a8Var.d(xtb.w0(null, i3, false), xtb.w0(null, i3, false));
                        a8Var.setChecked(false);
                        int i4 = xtb.nh;
                        a8Var2.d(xtb.w0(null, i4, false), xtb.w0(null, i4, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i5 = xtb.nh;
                        a8Var.d(xtb.w0(null, i5, false), xtb.w0(null, i5, false));
                        a8Var.setChecked(true);
                        int i6 = xtb.Yg;
                        a8Var2.d(xtb.w0(null, i6, false), xtb.w0(null, i6, false));
                        a8Var2.setChecked(false);
                    }
                    ed5Var.a2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(2131232433);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = pf6.M0(2131743141, null);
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
                                a8Var3.setSubtext(pf6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(2131232438);
                                    a8Var3.setSubtext(pf6.M0(2131743137, null));
                                } else {
                                    a8Var3.setIcon(2131232436);
                                    a8Var3.setSubtext(pf6.M0(2131743138, null));
                                }
                            }
                        }
                    }
                    ed5Var.z1();
                    r7Var.U(null, null);
                    return;
                }
                return;
            default:
                me5.g0 = false;
                ed5Var.dismiss();
                return;
        }
    }
}
