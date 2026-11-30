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
public final class u65 implements View.OnClickListener {
    public final byte a;
    public final ha5 b;

    public u65(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = ha5Var.b2;
                    if (launchActivity != null) {
                        ha5Var.b2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ha5Var.b3.p();
                ha5Var.b2.t0(new ira());
                ha5Var.dismiss();
                return;
            case 2:
                dd2 dd2Var = ha5Var.T2;
                if (dd2Var != null && dd2Var.w) {
                    ha5Var.C1(ha5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                n85 n85Var = ha5Var.A1;
                if (n85Var.m()) {
                    n85Var.j();
                    return;
                } else {
                    n85Var.d();
                    return;
                }
            case 4:
                Editable text = ha5Var.A1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = ot6.d0(ha5Var.a).Y(new CharSequence[]{text}, true, true);
                ha5Var.u1(tL_textWithEntities);
                return;
            case 5:
                int G0 = ha5Var.G0();
                if (G0 > 0 && G0 != Integer.MAX_VALUE) {
                    ha5Var.J1.z0(0, G0, null);
                }
                mu3 mu3Var = ha5Var.A1.a;
                mu3Var.requestFocus();
                gl.F3(mu3Var);
                return;
            case 6:
                dd2 dd2Var2 = ha5Var.T2;
                if (dd2Var2 != null && !dd2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ha5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                ha5Var.b1(false);
                return;
            case 7:
                dd2 dd2Var3 = ha5Var.T2;
                if (dd2Var3 != null && dd2Var3.w) {
                    ha5Var.C1(ha5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                dd2 dd2Var4 = ha5Var.T2;
                if (dd2Var4 != null && dd2Var4.w) {
                    ha5Var.C1(ha5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = ha5Var.R3;
                j49 j49Var = ha5Var.w4;
                d85 d85Var = ha5Var.T3;
                i04 i04Var = d85Var.i0;
                if (d85Var.h0) {
                    gl.r(i04Var);
                }
                gl.e3(i04Var, 3000L);
                d85Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (ha5Var.x4 == 18) {
                        ha5Var.x4 = (byte) 39;
                        j49Var.K(39);
                        j49Var.start();
                    } else {
                        j49Var.I(0, false, false);
                        ha5Var.x4 = (byte) 18;
                        j49Var.K(18);
                        j49Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        hb5 hb5Var = (hb5) arrayList.get(i2);
                        ed2 ed2Var = hb5Var.x;
                        if (ed2Var.a.self && !ed2Var.b) {
                            db5 db5Var = hb5Var.a;
                            if (hb5Var.H0 == null) {
                                hb5Var.I0 = false;
                                ImageView imageView = hb5Var.x0;
                                if (imageView == null) {
                                    hb5Var.x0 = new ImageView(hb5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (db5Var.d.c.P) {
                                    Bitmap bitmap = db5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        hb5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    hb5Var.x0.setAlpha(0.0f);
                                } else {
                                    hb5Var.x0.setAlpha(1.0f);
                                }
                                if (hb5Var.x0.getParent() == null) {
                                    db5Var.addView(hb5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) hb5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                hb5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new cb5(hb5Var, (byte) 1));
                                hb5Var.H0.addListener(new fb5(hb5Var, (byte) 2));
                                hb5Var.H0.setDuration(400L);
                                hb5Var.H0.setInterpolator(t43.f);
                                hb5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (ha5Var.Z0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                ha5Var.n5 = Integer.valueOf(i);
                ha5Var.M1(true, true);
                ha5Var.n5 = null;
                gl.d3(new jw1(ha5Var, i, (byte) 1));
                return;
            case 11:
                r7 r7Var = ha5Var.b3;
                a8 a8Var = ha5Var.p3;
                a8 a8Var2 = ha5Var.q3;
                a8 a8Var3 = ha5Var.g3;
                dd2 dd2Var5 = ha5Var.T2;
                if (dd2Var5 != null && !ha5Var.T3.b) {
                    if (dd2Var5.b.join_muted) {
                        int i3 = pqb.Yg;
                        a8Var.d(pqb.w0(null, i3, false), pqb.w0(null, i3, false));
                        a8Var.setChecked(false);
                        int i4 = pqb.nh;
                        a8Var2.d(pqb.w0(null, i4, false), pqb.w0(null, i4, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i5 = pqb.nh;
                        a8Var.d(pqb.w0(null, i5, false), pqb.w0(null, i5, false));
                        a8Var.setChecked(true);
                        int i6 = pqb.Yg;
                        a8Var2.d(pqb.w0(null, i6, false), pqb.w0(null, i6, false));
                        a8Var2.setChecked(false);
                    }
                    ha5Var.e2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(2131232433);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = sc6.M0(2131743147, null);
                            }
                            a8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743144;
                            int i8 = 2131232436;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232434;
                                }
                                a8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743145;
                                }
                                a8Var3.setSubtext(sc6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(2131232438);
                                    a8Var3.setSubtext(sc6.M0(2131743143, null));
                                } else {
                                    a8Var3.setIcon(2131232436);
                                    a8Var3.setSubtext(sc6.M0(2131743144, null));
                                }
                            }
                        }
                    }
                    ha5Var.F1();
                    r7Var.U(null, null);
                    return;
                }
                return;
            default:
                pb5.g0 = false;
                ha5Var.dismiss();
                return;
        }
    }
}
