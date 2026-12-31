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
public final class gb5 implements View.OnClickListener {
    public final byte a;
    public final rd5 b;

    public gb5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                t7 t7Var = rd5Var.a3;
                c8 c8Var = rd5Var.o3;
                c8 c8Var2 = rd5Var.p3;
                c8 c8Var3 = rd5Var.f3;
                ed2 ed2Var = rd5Var.S2;
                if (ed2Var != null && !rd5Var.S3.b) {
                    if (ed2Var.b.join_muted) {
                        int i2 = ave.Qg;
                        c8Var.d(ave.v0(null, i2, false), ave.v0(null, i2, false));
                        c8Var.setChecked(false);
                        int i3 = ave.fh;
                        c8Var2.d(ave.v0(null, i3, false), ave.v0(null, i3, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i4 = ave.fh;
                        c8Var.d(ave.v0(null, i4, false), ave.v0(null, i4, false));
                        c8Var.setChecked(true);
                        int i5 = ave.Qg;
                        c8Var2.d(ave.v0(null, i5, false), ave.v0(null, i5, false));
                        c8Var2.setChecked(false);
                    }
                    rd5Var.d2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232440);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = rf6.M0(2131742911, null);
                            }
                            c8Var3.setSubtext(M0);
                        } else {
                            int i6 = 2131742908;
                            int i7 = 2131232443;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131232441;
                                }
                                c8Var3.setIcon(i7);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i6 = 2131742909;
                                }
                                c8Var3.setSubtext(rf6.M0(i6, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232445);
                                    c8Var3.setSubtext(rf6.M0(2131742907, null));
                                } else {
                                    c8Var3.setIcon(2131232443);
                                    c8Var3.setSubtext(rf6.M0(2131742908, null));
                                }
                            }
                        }
                    }
                    rd5Var.A1();
                    t7Var.V(null, null);
                    return;
                }
                return;
            case 1:
                we5.j0 = false;
                rd5Var.dismiss();
                return;
            case 2:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = rd5Var.a2;
                    if (launchActivity != null) {
                        rd5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                rd5Var.a3.p();
                rd5Var.a2.u0(new asa());
                rd5Var.dismiss();
                return;
            case 4:
                ed2 ed2Var2 = rd5Var.S2;
                if (ed2Var2 != null && ed2Var2.w) {
                    rd5Var.x1(rd5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 5:
                jc5 jc5Var = rd5Var.z1;
                if (jc5Var.o()) {
                    jc5Var.k();
                    return;
                } else {
                    jc5Var.l();
                    return;
                }
            case 6:
                Editable text = rd5Var.z1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = cw6.e0(rd5Var.a).Z(new CharSequence[]{text}, true, true);
                rd5Var.p1(tL_textWithEntities);
                return;
            case 7:
                int A0 = rd5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    rd5Var.I1.C0(0, A0, null);
                }
                jc5 jc5Var2 = rd5Var.z1;
                dw3 dw3Var = jc5Var2.a;
                dw3Var.requestFocus();
                iw3 iw3Var = jc5Var2.T;
                if (iw3Var != null) {
                    ((s12) ((jt2) iw3Var).b).v(dw3Var);
                    return;
                } else {
                    pm.J3(dw3Var);
                    return;
                }
            case 8:
                ed2 ed2Var3 = rd5Var.S2;
                if (ed2Var3 != null && !ed2Var3.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(rd5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                rd5Var.W0(false);
                return;
            case 9:
                ed2 ed2Var4 = rd5Var.S2;
                if (ed2Var4 != null && ed2Var4.w) {
                    rd5Var.x1(rd5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 10:
                ed2 ed2Var5 = rd5Var.S2;
                if (ed2Var5 != null && ed2Var5.w) {
                    rd5Var.x1(rd5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 11:
                ArrayList arrayList = rd5Var.Q3;
                a79 a79Var = rd5Var.v4;
                dc5 dc5Var = rd5Var.S3;
                bt3 bt3Var = dc5Var.l0;
                if (dc5Var.k0) {
                    pm.r(bt3Var);
                }
                pm.i3(bt3Var, 3000L);
                dc5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (rd5Var.w4 == 18) {
                        rd5Var.w4 = (byte) 39;
                        a79Var.L(39);
                        a79Var.start();
                    } else {
                        a79Var.J(0, false, false);
                        rd5Var.w4 = (byte) 18;
                        a79Var.L(18);
                        a79Var.start();
                    }
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        qe5 qe5Var = (qe5) arrayList.get(i8);
                        fd2 fd2Var = qe5Var.x;
                        if (fd2Var.a.self && !fd2Var.b) {
                            me5 me5Var = qe5Var.a;
                            if (qe5Var.K0 == null) {
                                qe5Var.L0 = false;
                                ImageView imageView = qe5Var.A0;
                                if (imageView == null) {
                                    qe5Var.A0 = new ImageView(qe5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (me5Var.d.c.S) {
                                    Bitmap bitmap = me5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        qe5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    qe5Var.A0.setAlpha(0.0f);
                                } else {
                                    qe5Var.A0.setAlpha(1.0f);
                                }
                                if (qe5Var.A0.getParent() == null) {
                                    me5Var.addView(qe5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) qe5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                qe5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new le5(qe5Var, (byte) 1));
                                qe5Var.K0.addListener(new oe5(qe5Var, (byte) 2));
                                qe5Var.K0.setDuration(400L);
                                qe5Var.K0.setInterpolator(t43.f);
                                qe5Var.K0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                if (rd5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                rd5Var.m5 = Integer.valueOf(i);
                rd5Var.H1(true, true);
                rd5Var.m5 = null;
                pm.h3(new hw1(rd5Var, i, (byte) 1));
                return;
        }
    }
}
