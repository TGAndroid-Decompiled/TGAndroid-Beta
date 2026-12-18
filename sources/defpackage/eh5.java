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
public final class eh5 implements View.OnClickListener {
    public final byte a;
    public final rk5 b;

    public eh5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        rk5 rk5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = rk5Var.a2;
                    if (launchActivity != null) {
                        rk5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rk5Var.a3.p();
                rk5Var.a2.t0(new k6b());
                rk5Var.dismiss();
                return;
            case 2:
                bg2 bg2Var = rk5Var.S2;
                if (bg2Var != null && bg2Var.w) {
                    rk5Var.w1(rk5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                wi5 wi5Var = rk5Var.z1;
                if (wi5Var.o()) {
                    wi5Var.k();
                    return;
                } else {
                    wi5Var.l();
                    return;
                }
            case 4:
                Editable text = rk5Var.z1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = l47.d0(rk5Var.a).Y(new CharSequence[]{text}, true, true);
                rk5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = rk5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    rk5Var.I1.C0(0, A0, null);
                }
                wi5 wi5Var2 = rk5Var.z1;
                sz3 sz3Var = wi5Var2.a;
                sz3Var.requestFocus();
                xz3 xz3Var = wi5Var2.T;
                if (xz3Var != null) {
                    ((d42) ((sud) xz3Var).b).v(sz3Var);
                    return;
                } else {
                    cm.H3(sz3Var);
                    return;
                }
            case 6:
                bg2 bg2Var2 = rk5Var.S2;
                if (bg2Var2 != null && !bg2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(rk5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                rk5Var.V0(false);
                return;
            case 7:
                bg2 bg2Var3 = rk5Var.S2;
                if (bg2Var3 != null && bg2Var3.w) {
                    rk5Var.w1(rk5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                bg2 bg2Var4 = rk5Var.S2;
                if (bg2Var4 != null && bg2Var4.w) {
                    rk5Var.w1(rk5Var.G1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = rk5Var.Q3;
                bi9 bi9Var = rk5Var.v4;
                mi5 mi5Var = rk5Var.S3;
                rz3 rz3Var = mi5Var.l0;
                if (mi5Var.k0) {
                    cm.r(rz3Var);
                }
                cm.g3(rz3Var, 3000L);
                mi5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (rk5Var.w4 == 18) {
                        rk5Var.w4 = (byte) 39;
                        bi9Var.L(39);
                        bi9Var.start();
                    } else {
                        bi9Var.J(0, false, false);
                        rk5Var.w4 = (byte) 18;
                        bi9Var.L(18);
                        bi9Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        rl5 rl5Var = (rl5) arrayList.get(i2);
                        cg2 cg2Var = rl5Var.x;
                        if (cg2Var.a.self && !cg2Var.b) {
                            nl5 nl5Var = rl5Var.a;
                            if (rl5Var.K0 == null) {
                                rl5Var.L0 = false;
                                ImageView imageView = rl5Var.A0;
                                if (imageView == null) {
                                    rl5Var.A0 = new ImageView(rl5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (nl5Var.d.c.S) {
                                    Bitmap bitmap = nl5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        rl5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    rl5Var.A0.setAlpha(0.0f);
                                } else {
                                    rl5Var.A0.setAlpha(1.0f);
                                }
                                if (rl5Var.A0.getParent() == null) {
                                    nl5Var.addView(rl5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) rl5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                rl5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new ml5(rl5Var, (byte) 1));
                                rl5Var.K0.addListener(new pl5(rl5Var, (byte) 2));
                                rl5Var.K0.setDuration(400L);
                                rl5Var.K0.setInterpolator(i83.f);
                                rl5Var.K0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (rk5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                rk5Var.m5 = Integer.valueOf(i);
                rk5Var.G1(true, true);
                rk5Var.m5 = null;
                cm.f3(new jy1(rk5Var, i, (byte) 1));
                return;
            case 11:
                t7 t7Var = rk5Var.a3;
                c8 c8Var = rk5Var.o3;
                c8 c8Var2 = rk5Var.p3;
                c8 c8Var3 = rk5Var.f3;
                bg2 bg2Var5 = rk5Var.S2;
                if (bg2Var5 != null && !rk5Var.S3.b) {
                    if (bg2Var5.b.join_muted) {
                        int i3 = j6c.Qg;
                        c8Var.d(j6c.v0(null, i3, false), j6c.v0(null, i3, false));
                        c8Var.setChecked(false);
                        int i4 = j6c.fh;
                        c8Var2.d(j6c.v0(null, i4, false), j6c.v0(null, i4, false));
                        c8Var2.setChecked(true);
                    } else {
                        int i5 = j6c.fh;
                        c8Var.d(j6c.v0(null, i5, false), j6c.v0(null, i5, false));
                        c8Var.setChecked(true);
                        int i6 = j6c.Qg;
                        c8Var2.d(j6c.v0(null, i6, false), j6c.v0(null, i6, false));
                        c8Var2.setChecked(false);
                    }
                    rk5Var.d2 = false;
                    t7Var.u(1);
                    t7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            c8Var3.setIcon(2131232439);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = on6.M0(2131743021, null);
                            }
                            c8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743018;
                            int i8 = 2131232442;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232440;
                                }
                                c8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743019;
                                }
                                c8Var3.setSubtext(on6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    c8Var3.setIcon(2131232444);
                                    c8Var3.setSubtext(on6.M0(2131743017, null));
                                } else {
                                    c8Var3.setIcon(2131232442);
                                    c8Var3.setSubtext(on6.M0(2131743018, null));
                                }
                            }
                        }
                    }
                    rk5Var.z1();
                    t7Var.U(null, null);
                    return;
                }
                return;
            default:
                yl5.j0 = false;
                rk5Var.dismiss();
                return;
        }
    }
}
