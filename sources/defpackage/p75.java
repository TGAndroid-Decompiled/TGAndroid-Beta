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
public final class p75 implements View.OnClickListener {
    public final byte a;
    public final db5 b;

    public p75(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = db5Var.b2;
                    if (launchActivity != null) {
                        db5Var.b2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                db5Var.b3.p();
                db5Var.b2.t0(new rra());
                db5Var.dismiss();
                return;
            case 2:
                be2 be2Var = db5Var.T2;
                if (be2Var != null && be2Var.w) {
                    db5Var.C1(db5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                i95 i95Var = db5Var.A1;
                if (i95Var.m()) {
                    i95Var.j();
                    return;
                } else {
                    i95Var.d();
                    return;
                }
            case 4:
                Editable text = db5Var.A1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = iu6.d0(db5Var.a).Y(new CharSequence[]{text}, true, true);
                db5Var.u1(tL_textWithEntities);
                return;
            case 5:
                int G0 = db5Var.G0();
                if (G0 > 0 && G0 != Integer.MAX_VALUE) {
                    db5Var.J1.y0(0, G0, null);
                }
                lv3 lv3Var = db5Var.A1.a;
                lv3Var.requestFocus();
                hm.E3(lv3Var);
                return;
            case 6:
                be2 be2Var2 = db5Var.T2;
                if (be2Var2 != null && !be2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(db5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                db5Var.b1(false);
                return;
            case 7:
                be2 be2Var3 = db5Var.T2;
                if (be2Var3 != null && be2Var3.w) {
                    db5Var.C1(db5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                be2 be2Var4 = db5Var.T2;
                if (be2Var4 != null && be2Var4.w) {
                    db5Var.C1(db5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = db5Var.R3;
                q49 q49Var = db5Var.w4;
                y85 y85Var = db5Var.T3;
                e14 e14Var = y85Var.i0;
                if (y85Var.h0) {
                    hm.r(e14Var);
                }
                hm.d3(e14Var, 3000L);
                y85Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (db5Var.x4 == 18) {
                        db5Var.x4 = (byte) 39;
                        q49Var.K(39);
                        q49Var.start();
                    } else {
                        q49Var.I(0, false, false);
                        db5Var.x4 = (byte) 18;
                        q49Var.K(18);
                        q49Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ec5 ec5Var = (ec5) arrayList.get(i2);
                        ce2 ce2Var = ec5Var.x;
                        if (ce2Var.a.self && !ce2Var.b) {
                            ac5 ac5Var = ec5Var.a;
                            if (ec5Var.H0 == null) {
                                ec5Var.I0 = false;
                                ImageView imageView = ec5Var.x0;
                                if (imageView == null) {
                                    ec5Var.x0 = new ImageView(ec5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (ac5Var.d.c.P) {
                                    Bitmap bitmap = ac5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        ec5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    ec5Var.x0.setAlpha(0.0f);
                                } else {
                                    ec5Var.x0.setAlpha(1.0f);
                                }
                                if (ec5Var.x0.getParent() == null) {
                                    ac5Var.addView(ec5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) ec5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ec5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new yb5(ec5Var, (byte) 1));
                                ec5Var.H0.addListener(new cc5(ec5Var, (byte) 2));
                                ec5Var.H0.setDuration(400L);
                                ec5Var.H0.setInterpolator(r53.f);
                                ec5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (db5Var.Z0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                db5Var.n5 = Integer.valueOf(i);
                db5Var.M1(true, true);
                db5Var.n5 = null;
                hm.c3(new jx1(db5Var, i, (byte) 1));
                return;
            case 11:
                r7 r7Var = db5Var.b3;
                a8 a8Var = db5Var.p3;
                a8 a8Var2 = db5Var.q3;
                a8 a8Var3 = db5Var.g3;
                be2 be2Var5 = db5Var.T2;
                if (be2Var5 != null && !db5Var.T3.b) {
                    if (be2Var5.b.join_muted) {
                        int i3 = brb.Yg;
                        a8Var.d(brb.w0(null, i3, false), brb.w0(null, i3, false));
                        a8Var.setChecked(false);
                        int i4 = brb.nh;
                        a8Var2.d(brb.w0(null, i4, false), brb.w0(null, i4, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i5 = brb.nh;
                        a8Var.d(brb.w0(null, i5, false), brb.w0(null, i5, false));
                        a8Var.setChecked(true);
                        int i6 = brb.Yg;
                        a8Var2.d(brb.w0(null, i6, false), brb.w0(null, i6, false));
                        a8Var2.setChecked(false);
                    }
                    db5Var.e2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(2131232431);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = nd6.M0(2131743123, null);
                            }
                            a8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743120;
                            int i8 = 2131232434;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232432;
                                }
                                a8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743121;
                                }
                                a8Var3.setSubtext(nd6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(2131232436);
                                    a8Var3.setSubtext(nd6.M0(2131743119, null));
                                } else {
                                    a8Var3.setIcon(2131232434);
                                    a8Var3.setSubtext(nd6.M0(2131743120, null));
                                }
                            }
                        }
                    }
                    db5Var.F1();
                    r7Var.U(null, null);
                    return;
                }
                return;
            default:
                mc5.g0 = false;
                db5Var.dismiss();
                return;
        }
    }
}
